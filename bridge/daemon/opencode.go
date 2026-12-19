package main

import (
	"bufio"
	"bytes"
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log"
	"net"
	"net/http"
	"net/url"
	"os"
	"strconv"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

type ocCredentials struct {
	base     string
	password string
}

func envValue(env []byte, key string) string {
	prefix := key + "="
	for _, part := range strings.Split(string(env), "\x00") {
		if strings.HasPrefix(part, prefix) {
			return strings.TrimPrefix(part, prefix)
		}
	}
	return ""
}

func probeOpencode(ctx context.Context, base, pw string) error {
	cctx, cancel := context.WithTimeout(ctx, 2*time.Second)
	defer cancel()
	req, err := http.NewRequestWithContext(cctx, "GET", base+"/api/session", nil)
	if err != nil {
		return err
	}
	req.SetBasicAuth("opencode", pw)
	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		return err
	}
	defer resp.Body.Close()
	_, _ = io.Copy(io.Discard, io.LimitReader(resp.Body, 4096))
	if resp.StatusCode != 200 {
		return fmt.Errorf("status %d", resp.StatusCode)
	}
	return nil
}

func discoverOpencode(ctx context.Context) (ocCredentials, error) {
	entries, err := os.ReadDir("/proc")
	if err != nil {
		return ocCredentials{}, err
	}
	type candidate struct {
		ports []int
		pw    string
	}
	var cands []candidate
	var allPorts []int
	seenPort := map[int]bool{}
	for _, s := range readListenSockets() {
		if seenPort[s.port] {
			continue
		}
		seenPort[s.port] = true
		allPorts = append(allPorts, s.port)
	}
	seenPw := map[string]bool{}
	for _, e := range entries {
		pid, err := strconv.Atoi(e.Name())
		if err != nil || pid <= 1 {
			continue
		}
		env, err := os.ReadFile(fmt.Sprintf("/proc/%d/environ", pid))
		if err != nil {
			continue
		}
		pw := envValue(env, "OPENCODE_PASSWORD")
		if pw == "" {
			continue
		}
		inodes := socketInodes(pid)
		var ports []int
		for _, s := range readListenSockets() {
			if inodes[s.inode] {
				ports = append(ports, s.port)
			}
		}
		cands = append(cands, candidate{ports: ports, pw: pw})
		seenPw[pw] = true
	}
	try := func(port int, pw string) (ocCredentials, bool) {
		for _, host := range []string{"127.0.0.1", "[::1]"} {
			base := fmt.Sprintf("http://%s:%d", host, port)
			if err := probeOpencode(ctx, base, pw); err == nil {
				log.Printf("opencode discovered port=%d host=%s", port, host)
				return ocCredentials{base: base, password: pw}, true
			}
		}
		return ocCredentials{}, false
	}
	for _, c := range cands {
		for _, port := range c.ports {
			if cred, ok := try(port, c.pw); ok {
				return cred, nil
			}
		}
	}
	// Fallback: any listening port with any password found in the environment.
	for pw := range seenPw {
		for _, port := range allPorts {
			if cred, ok := try(port, pw); ok {
				return cred, nil
			}
		}
	}
	return ocCredentials{}, errors.New("opencode server not found")
}

type opencode struct {
	mu        sync.Mutex
	base      string
	password  string
	workspace string
	client    *http.Client
}

func newOpencode(workspace string) *opencode {
	tr := &http.Transport{
		DialContext:           (&net.Dialer{Timeout: 5 * time.Second}).DialContext,
		ResponseHeaderTimeout: 60 * time.Second,
		DisableCompression:    true,
		MaxIdleConns:          8,
		IdleConnTimeout:       30 * time.Second,
	}
	return &opencode{workspace: workspace, client: &http.Client{Transport: tr}}
}

func (o *opencode) creds(ctx context.Context) (string, string, error) {
	o.mu.Lock()
	defer o.mu.Unlock()
	if o.base != "" {
		return o.base, o.password, nil
	}
	c, err := discoverOpencode(ctx)
	if err != nil {
		return "", "", err
	}
	o.base, o.password = c.base, c.password
	return o.base, o.password, nil
}

func (o *opencode) invalidate() {
	o.mu.Lock()
	o.base = ""
	o.password = ""
	o.mu.Unlock()
}

func (o *opencode) request(ctx context.Context, method, path string, body []byte) (*http.Response, error) {
	base, pw, err := o.creds(ctx)
	if err != nil {
		return nil, err
	}
	var rdr io.Reader
	if body != nil {
		rdr = bytes.NewReader(body)
	}
	req, err := http.NewRequestWithContext(ctx, method, base+path, rdr)
	if err != nil {
		return nil, err
	}
	req.SetBasicAuth("opencode", pw)
	if body != nil {
		req.Header.Set("Content-Type", "application/json")
	}
	resp, err := o.client.Do(req)
	if err != nil {
		o.invalidate()
		return nil, err
	}
	if resp.StatusCode == 401 || resp.StatusCode == 403 {
		_, _ = io.Copy(io.Discard, io.LimitReader(resp.Body, 4096))
		resp.Body.Close()
		o.invalidate()
		return nil, fmt.Errorf("opencode auth status %d", resp.StatusCode)
	}
	return resp, nil
}

func (o *opencode) createSession(ctx context.Context) (string, error) {
	body, _ := json.Marshal(map[string]any{
		"title":    "Claude Bridge",
		"location": map[string]string{"directory": o.workspace},
	})
	resp, err := o.request(ctx, "POST", "/api/session", body)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()
	data, _ := io.ReadAll(io.LimitReader(resp.Body, 1<<20))
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return "", fmt.Errorf("create session status %d: %s", resp.StatusCode, preview(string(data), 200))
	}
	var out struct {
		Data struct {
			ID string `json:"id"`
		} `json:"data"`
	}
	if err := json.Unmarshal(data, &out); err != nil {
		return "", err
	}
	if out.Data.ID == "" {
		return "", fmt.Errorf("create session empty id: %s", preview(string(data), 200))
	}
	return out.Data.ID, nil
}

var errSessionNotFound = errors.New("opencode session not found")

func (o *opencode) prompt(ctx context.Context, sid, text string) error {
	body, _ := json.Marshal(map[string]any{"text": text})
	resp, err := o.request(ctx, "POST", "/api/session/"+url.PathEscape(sid)+"/prompt", body)
	if err != nil {
		return err
	}
	defer resp.Body.Close()
	data, _ := io.ReadAll(io.LimitReader(resp.Body, 1<<20))
	if resp.StatusCode == 404 {
		return errSessionNotFound
	}
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return fmt.Errorf("prompt status %d: %s", resp.StatusCode, preview(string(data), 300))
	}
	return nil
}

func (o *opencode) interrupt(ctx context.Context, sid string) {
	cctx, cancel := context.WithTimeout(ctx, 5*time.Second)
	defer cancel()
	resp, err := o.request(cctx, "POST", "/api/session/"+url.PathEscape(sid)+"/interrupt", []byte("{}"))
	if err != nil {
		log.Printf("interrupt %s: %v", sid, err)
		return
	}
	_, _ = io.Copy(io.Discard, io.LimitReader(resp.Body, 4096))
	resp.Body.Close()
}

type ocEvent struct {
	Type string          `json:"type"`
	Data json.RawMessage `json:"data"`
}

type hubSub struct {
	ch     chan ocEvent
	closed bool
}

type eventHub struct {
	api       *opencode
	mu        sync.Mutex
	subs      map[string]map[*hubSub]struct{}
	connected atomic.Bool
}

func newEventHub(api *opencode) *eventHub {
	return &eventHub{api: api, subs: map[string]map[*hubSub]struct{}{}}
}

func (h *eventHub) run(ctx context.Context) {
	for {
		if ctx.Err() != nil {
			return
		}
		if err := h.stream(ctx); err != nil {
			log.Printf("event stream: %v", err)
		}
		h.connected.Store(false)
		h.api.invalidate()
		select {
		case <-ctx.Done():
			return
		case <-time.After(1500 * time.Millisecond):
		}
	}
}

func (h *eventHub) stream(ctx context.Context) error {
	base, pw, err := h.api.creds(ctx)
	if err != nil {
		return err
	}
	req, err := http.NewRequestWithContext(ctx, "GET", base+"/api/event", nil)
	if err != nil {
		return err
	}
	req.SetBasicAuth("opencode", pw)
	req.Header.Set("Accept", "text/event-stream")
	req.Header.Set("Cache-Control", "no-cache")
	client := &http.Client{Transport: &http.Transport{
		DialContext:           (&net.Dialer{Timeout: 5 * time.Second}).DialContext,
		ResponseHeaderTimeout: 15 * time.Second,
		DisableCompression:    true,
		MaxIdleConns:          2,
	}}
	resp, err := client.Do(req)
	if err != nil {
		return err
	}
	defer resp.Body.Close()
	if resp.StatusCode != 200 {
		data, _ := io.ReadAll(io.LimitReader(resp.Body, 512))
		return fmt.Errorf("status %d: %s", resp.StatusCode, preview(string(data), 200))
	}
	h.connected.Store(true)
	log.Printf("opencode event stream connected: %s", base)
	sc := bufio.NewScanner(resp.Body)
	sc.Buffer(make([]byte, 64*1024), 8*1024*1024)
	for sc.Scan() {
		line := sc.Text()
		if !strings.HasPrefix(line, "data:") {
			continue
		}
		payload := strings.TrimSpace(strings.TrimPrefix(line, "data:"))
		if payload == "" || strings.HasPrefix(payload, ":") {
			continue
		}
		var ev ocEvent
		if err := json.Unmarshal([]byte(payload), &ev); err != nil {
			continue
		}
		var meta struct {
			SessionID string `json:"sessionID"`
		}
		_ = json.Unmarshal(ev.Data, &meta)
		if meta.SessionID == "" {
			continue
		}
		h.broadcast(meta.SessionID, ev)
	}
	if err := sc.Err(); err != nil {
		return err
	}
	return nil
}

func (h *eventHub) broadcast(sid string, ev ocEvent) {
	h.mu.Lock()
	defer h.mu.Unlock()
	set := h.subs[sid]
	for sub := range set {
		if sub.closed {
			continue
		}
		select {
		case sub.ch <- ev:
		default:
			sub.closed = true
			close(sub.ch)
			delete(set, sub)
		}
	}
}

func (h *eventHub) subscribe(sid string) (<-chan ocEvent, func()) {
	sub := &hubSub{ch: make(chan ocEvent, 512)}
	h.mu.Lock()
	if h.subs[sid] == nil {
		h.subs[sid] = map[*hubSub]struct{}{}
	}
	h.subs[sid][sub] = struct{}{}
	h.mu.Unlock()
	return sub.ch, func() {
		h.mu.Lock()
		defer h.mu.Unlock()
		if set := h.subs[sid]; set != nil {
			if _, ok := set[sub]; ok {
				delete(set, sub)
				if !sub.closed {
					sub.closed = true
					close(sub.ch)
				}
			}
		}
	}
}

func (h *eventHub) waitConnected(ctx context.Context, d time.Duration) bool {
	deadline := time.Now().Add(d)
	for time.Now().Before(deadline) {
		if h.connected.Load() {
			return true
		}
		select {
		case <-ctx.Done():
			return false
		case <-time.After(50 * time.Millisecond):
		}
	}
	return h.connected.Load()
}
