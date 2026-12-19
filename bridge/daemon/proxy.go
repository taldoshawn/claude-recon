package main

import (
	"bytes"
	"io"
	"log"
	"net/http"
	"strings"
	"time"
)

type proxyServer struct {
	bridge   *bridge
	upstream *http.Client
	verbose  bool
}

func hostOnly(h string) string {
	if h == "" {
		return ""
	}
	if strings.HasPrefix(h, "[") {
		if i := strings.Index(h, "]"); i >= 0 {
			return h[1:i]
		}
		return h
	}
	if i := strings.LastIndex(h, ":"); i >= 0 && !strings.Contains(h[i+1:], ":") {
		return h[:i]
	}
	return h
}

func hopByHop(name string) bool {
	switch strings.ToLower(name) {
	case "connection", "proxy-connection", "keep-alive", "proxy-authenticate", "proxy-authorization",
		"te", "trailer", "transfer-encoding", "upgrade":
		return true
	}
	return false
}

func cleanHeaders(h http.Header) http.Header {
	out := make(http.Header, len(h))
	for k, vv := range h {
		if hopByHop(k) {
			continue
		}
		out[k] = append([]string(nil), vv...)
	}
	return out
}

func (s *proxyServer) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	host := hostOnly(r.Host)
	if host == "" {
		http.Error(w, "missing host", http.StatusBadRequest)
		return
	}
	if host == "localhost" || host == "::1" || strings.HasPrefix(host, "127.") {
		host = "api.anthropic.com"
		r.Host = host
	}
	if r.Method == http.MethodPost {
		if chatID, ok := matchStop(r.URL.Path); ok {
			s.bridge.cancel(chatID)
			w.Header().Set("Content-Type", "application/json")
			w.WriteHeader(http.StatusOK)
			_, _ = w.Write([]byte("{}"))
			return
		}
		if chatID, kind, ok := matchCompletion(r.URL.Path); ok {
			body, err := io.ReadAll(io.LimitReader(r.Body, 32<<20))
			_ = r.Body.Close()
			if err != nil {
				http.Error(w, "read body", http.StatusBadRequest)
				return
			}
			decoded := body
			if strings.Contains(strings.ToLower(r.Header.Get("Content-Encoding")), "gzip") {
				if d, err := gunzip(body); err == nil {
					decoded = d
				}
			}
			if s.bridge.handle(w, r, host, chatID, kind, body, decoded) {
				return
			}
			r.Body = io.NopCloser(bytes.NewReader(body))
			r.ContentLength = int64(len(body))
			s.forward(w, r, host)
			return
		}
	}
	s.forward(w, r, host)
}

func (s *proxyServer) forward(w http.ResponseWriter, r *http.Request, host string) {
	start := time.Now()
	body, err := io.ReadAll(io.LimitReader(r.Body, 64<<20))
	_ = r.Body.Close()
	if err != nil {
		http.Error(w, "read body", http.StatusBadRequest)
		return
	}
	target := "https://" + host + r.URL.RequestURI()
	upReq, err := http.NewRequestWithContext(r.Context(), r.Method, target, bytes.NewReader(body))
	if err != nil {
		http.Error(w, "build upstream", http.StatusBadGateway)
		return
	}
	upReq.Header = cleanHeaders(r.Header)
	upReq.Header.Del("Host")
	upReq.Header.Del("Content-Length")
	upReq.Header.Del("Expect")
	upReq.Host = r.Host

	resp, err := s.upstream.Do(upReq)
	if err != nil {
		log.Printf("upstream %s %s%s: %v", r.Method, host, r.URL.RequestURI(), err)
		http.Error(w, "upstream error", http.StatusBadGateway)
		return
	}
	defer resp.Body.Close()
	for k, vv := range cleanHeaders(resp.Header) {
		for _, v := range vv {
			w.Header().Add(k, v)
		}
	}
	w.WriteHeader(resp.StatusCode)
	flusher, _ := w.(http.Flusher)
	if flusher != nil {
		flusher.Flush()
	}
	buf := make([]byte, 32*1024)
	var total int64
	for {
		n, er := resp.Body.Read(buf)
		if n > 0 {
			wn, wer := w.Write(buf[:n])
			total += int64(wn)
			if wer != nil {
				break
			}
			if flusher != nil {
				flusher.Flush()
			}
		}
		if er != nil {
			break
		}
	}
	if s.verbose || r.Method != http.MethodGet || resp.StatusCode >= 400 {
		log.Printf("%s https://%s%s -> %d req=%d resp=%d dur=%dms", r.Method, host, r.URL.RequestURI(), resp.StatusCode, len(body), total, time.Since(start).Milliseconds())
	}
}
