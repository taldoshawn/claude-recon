package main

import (
	"bytes"
	"compress/gzip"
	"context"
	"crypto/tls"
	"encoding/binary"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"log"
	"net"
	"net/http"
	"os"
	"path/filepath"
	"regexp"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

var (
	chatRe = regexp.MustCompile("/chat_conversations/([^/?#]+)")
	orgRe  = regexp.MustCompile("/organizations/([^/?#]+)")
	dnsSeq uint32
)

type proxy struct {
	out    string
	seq    int64
	client *http.Client
	logMu  sync.Mutex
}

type reqMeta struct {
	ID         int64       `json:"id"`
	Time       string      `json:"time"`
	Method     string      `json:"method"`
	Host       string      `json:"host"`
	Path       string      `json:"path"`
	Query      string      `json:"query"`
	Proto      string      `json:"proto"`
	RemoteAddr string      `json:"remote_addr"`
	OrgID      string      `json:"org_id,omitempty"`
	ChatID     string      `json:"chat_id,omitempty"`
	Headers    http.Header `json:"headers"`
	BodyLen    int         `json:"body_len"`
	DecodedLen int         `json:"decoded_len"`
}

type respMeta struct {
	ID         int64       `json:"id"`
	Status     int         `json:"status"`
	Headers    http.Header `json:"headers"`
	Bytes      int64       `json:"bytes"`
	DurationMs int64       `json:"duration_ms"`
	Error      string      `json:"error,omitempty"`
	Decoded    bool        `json:"decoded,omitempty"`
}

type summary struct {
	ID          int64  `json:"id"`
	Time        string `json:"time"`
	Method      string `json:"method"`
	Host        string `json:"host"`
	URI         string `json:"uri"`
	Status      int    `json:"status"`
	ReqBytes    int    `json:"req_bytes"`
	RespBytes   int64  `json:"resp_bytes"`
	DurationMs  int64  `json:"duration_ms"`
	ContentType string `json:"content_type,omitempty"`
	Error       string `json:"error,omitempty"`
}

func cloneHeader(h http.Header) http.Header {
	out := make(http.Header, len(h))
	for k, vv := range h {
		out[k] = append([]string(nil), vv...)
	}
	return out
}

func hopByHop(name string) bool {
	switch strings.ToLower(name) {
	case "connection", "proxy-connection", "keep-alive", "proxy-authenticate", "proxy-authorization", "te", "trailer", "transfer-encoding", "upgrade":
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

func maybeGunzip(data []byte) ([]byte, bool) {
	zr, err := gzip.NewReader(bytes.NewReader(data))
	if err != nil {
		return nil, false
	}
	defer zr.Close()
	out, err := io.ReadAll(io.LimitReader(zr, 64<<20))
	if err != nil {
		return nil, false
	}
	return out, true
}

func writeFile(path string, b []byte) {
	_ = os.WriteFile(path, b, 0644)
}

func sanitize(s string) string {
	var b strings.Builder
	for _, r := range s {
		if (r >= 'a' && r <= 'z') || (r >= 'A' && r <= 'Z') || (r >= '0' && r <= '9') || r == '.' || r == '-' || r == '_' {
			b.WriteRune(r)
		} else {
			b.WriteByte('_')
		}
	}
	if b.Len() == 0 {
		return "host"
	}
	return b.String()
}

func (p *proxy) appendSummary(s summary) {
	b, err := json.Marshal(s)
	if err != nil {
		return
	}
	p.logMu.Lock()
	defer p.logMu.Unlock()
	f, err := os.OpenFile(filepath.Join(p.out, "requests.log"), os.O_CREATE|os.O_APPEND|os.O_WRONLY, 0644)
	if err != nil {
		return
	}
	defer f.Close()
	_, _ = f.Write(append(b, '\n'))
}

func (p *proxy) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	start := time.Now()
	id := atomic.AddInt64(&p.seq, 1)
	host := r.Host
	if h, _, err := net.SplitHostPort(host); err == nil && h != "" {
		host = h
	}
	if host == "" {
		host = "unknown"
	}
	dir := filepath.Join(p.out, fmt.Sprintf("%04d-%s-%s", id, start.Format("150405"), sanitize(host)))
	_ = os.MkdirAll(dir, 0755)

	body, readErr := io.ReadAll(io.LimitReader(r.Body, 64<<20))
	_ = r.Body.Close()
	if readErr != nil {
		log.Printf("req %d body read: %v", id, readErr)
	}

	decoded, decodedOK := []byte(nil), false
	if strings.Contains(strings.ToLower(r.Header.Get("Content-Encoding")), "gzip") {
		if d, ok := maybeGunzip(body); ok {
			decoded, decodedOK = d, true
		}
	}

	meta := reqMeta{
		ID:         id,
		Time:       start.Format(time.RFC3339Nano),
		Method:     r.Method,
		Host:       host,
		Path:       r.URL.Path,
		Query:      r.URL.RawQuery,
		Proto:      r.Proto,
		RemoteAddr: r.RemoteAddr,
		Headers:    cloneHeader(r.Header),
		BodyLen:    len(body),
	}
	if decodedOK {
		meta.DecodedLen = len(decoded)
	}
	if m := orgRe.FindStringSubmatch(r.URL.Path); len(m) > 1 {
		meta.OrgID = m[1]
	}
	if m := chatRe.FindStringSubmatch(r.URL.Path); len(m) > 1 {
		meta.ChatID = m[1]
	}
	jb, _ := json.MarshalIndent(meta, "", "  ")
	writeFile(filepath.Join(dir, "request.json"), jb)
	writeFile(filepath.Join(dir, "request.body"), body)
	if decodedOK {
		writeFile(filepath.Join(dir, "request.body.decoded"), decoded)
	}

	target := "https://" + host + r.URL.RequestURI()
	ctx, cancel := context.WithTimeout(context.Background(), 15*time.Minute)
	defer cancel()

	status := http.StatusBadGateway
	respHeaders := http.Header{}
	var respBytes int64
	var respErr string
	var respContentType string

	upReq, err := http.NewRequestWithContext(ctx, r.Method, target, bytes.NewReader(body))
	if err != nil {
		respErr = err.Error()
		log.Printf("req %d build upstream: %v", id, err)
		http.Error(w, "upstream request error: "+respErr, http.StatusBadGateway)
	} else {
		upReq.Header = cleanHeaders(r.Header)
		upReq.Header.Del("Host")
		upReq.Header.Del("Content-Length")
		upReq.Host = r.Host
		resp, err := p.client.Do(upReq)
		if err != nil {
			respErr = err.Error()
			log.Printf("req %d %s %s%s upstream err: %v", id, r.Method, host, r.URL.RequestURI(), err)
			http.Error(w, "upstream error: "+respErr, http.StatusBadGateway)
		} else {
			defer resp.Body.Close()
			status = resp.StatusCode
			respHeaders = cleanHeaders(resp.Header)
			respContentType = resp.Header.Get("Content-Type")
			for k, vv := range respHeaders {
				for _, v := range vv {
					w.Header().Add(k, v)
				}
			}
			w.WriteHeader(resp.StatusCode)
			flusher, _ := w.(http.Flusher)
			if flusher != nil {
				flusher.Flush()
			}

			f, ferr := os.Create(filepath.Join(dir, "response.body"))
			if ferr != nil {
				log.Printf("req %d create response file: %v", id, ferr)
			}
			buf := make([]byte, 32*1024)
			clientAlive := true
			var upstreamReadErr error
			for {
				n, er := resp.Body.Read(buf)
				if n > 0 {
					respBytes += int64(n)
					if f != nil {
						_, _ = f.Write(buf[:n])
					}
					if clientAlive {
						if _, wer := w.Write(buf[:n]); wer != nil {
							clientAlive = false
						} else if flusher != nil {
							flusher.Flush()
						}
					}
				}
				if er != nil {
					if er != io.EOF {
						upstreamReadErr = er
					}
					break
				}
			}
			if f != nil {
				_ = f.Sync()
				_ = f.Close()
			}
			if upstreamReadErr != nil {
				respErr = upstreamReadErr.Error()
				log.Printf("req %d upstream read: %v", id, upstreamReadErr)
			}
			if strings.Contains(strings.ToLower(resp.Header.Get("Content-Encoding")), "gzip") {
				rawPath := filepath.Join(dir, "response.body")
				if st, serr := os.Stat(rawPath); serr == nil && st.Size() <= 64<<20 {
					if raw, rerr := os.ReadFile(rawPath); rerr == nil {
						if d, ok := maybeGunzip(raw); ok {
							writeFile(filepath.Join(dir, "response.body.decoded"), d)
						}
					}
				}
			}
		}
	}

	dur := time.Since(start)
	rm := respMeta{
		ID:         id,
		Status:     status,
		Headers:    respHeaders,
		Bytes:      respBytes,
		DurationMs: dur.Milliseconds(),
		Error:      respErr,
	}
	if _, serr := os.Stat(filepath.Join(dir, "response.body.decoded")); serr == nil {
		rm.Decoded = true
	}
	rb, _ := json.MarshalIndent(rm, "", "  ")
	writeFile(filepath.Join(dir, "response.json"), rb)

	p.appendSummary(summary{
		ID:          id,
		Time:        start.Format(time.RFC3339),
		Method:      r.Method,
		Host:        host,
		URI:         r.URL.RequestURI(),
		Status:      status,
		ReqBytes:    len(body),
		RespBytes:   respBytes,
		DurationMs:  dur.Milliseconds(),
		ContentType: respContentType,
		Error:       respErr,
	})
	log.Printf("req %d %s https://%s%s%s -> %d req=%d resp=%d dur=%dms err=%q", id, r.Method, host, r.URL.Path, querySuffix(r.URL.RawQuery), status, len(body), respBytes, dur.Milliseconds(), respErr)
}

func querySuffix(q string) string {
	if q == "" {
		return ""
	}
	return "?" + q
}

func parseDNSServers(dnsFlag string) []string {
	var servers []string
	for _, s := range strings.Split(dnsFlag, ",") {
		s = strings.TrimSpace(s)
		if s == "" {
			continue
		}
		if !strings.Contains(s, ":") {
			s += ":53"
		}
		servers = append(servers, s)
	}
	if len(servers) == 0 {
		servers = []string{"10.10.10.10:53"}
	}
	return servers
}

type upstreamDialer struct {
	servers []string
}

func (u *upstreamDialer) DialContext(ctx context.Context, network, addr string) (net.Conn, error) {
	host, port, err := net.SplitHostPort(addr)
	if err != nil {
		return nil, err
	}
	var ips []net.IP
	if ip := net.ParseIP(host); ip != nil {
		ips = []net.IP{ip}
	} else {
		ips, err = resolveHost(host, u.servers)
		if err != nil {
			return nil, err
		}
	}
	var last error
	d := &net.Dialer{}
	for _, ip := range ips {
		c, derr := d.DialContext(ctx, network, net.JoinHostPort(ip.String(), port))
		if derr == nil {
			return c, nil
		}
		last = derr
	}
	if last == nil {
		last = fmt.Errorf("no addresses for %s", host)
	}
	return nil, last
}

func encodeQName(name string) ([]byte, error) {
	name = strings.TrimSuffix(name, ".")
	var b []byte
	for _, lbl := range strings.Split(name, ".") {
		if len(lbl) == 0 || len(lbl) > 63 {
			return nil, fmt.Errorf("bad dns label for %q", name)
		}
		b = append(b, byte(len(lbl)))
		b = append(b, lbl...)
	}
	b = append(b, 0)
	return b, nil
}

func skipName(msg []byte, off int) (int, error) {
	for {
		if off >= len(msg) {
			return 0, fmt.Errorf("short dns name")
		}
		l := int(msg[off])
		if l == 0 {
			return off + 1, nil
		}
		if l&0xC0 == 0xC0 {
			if off+1 >= len(msg) {
				return 0, fmt.Errorf("short dns ptr")
			}
			return off + 2, nil
		}
		if l&0xC0 != 0 {
			return 0, fmt.Errorf("bad dns label")
		}
		off += 1 + l
		if off > len(msg) {
			return 0, fmt.Errorf("short dns label")
		}
	}
}

func queryDNS(server, host string, qtype uint16) ([]net.IP, error) {
	qname, err := encodeQName(host)
	if err != nil {
		return nil, err
	}
	id := uint16(atomic.AddUint32(&dnsSeq, 1))
	q := make([]byte, 12)
	binary.BigEndian.PutUint16(q[0:2], id)
	binary.BigEndian.PutUint16(q[2:4], 0x0100)
	binary.BigEndian.PutUint16(q[4:6], 1)
	q = append(q, qname...)
	q = append(q, byte(qtype>>8), byte(qtype), 0, 1)

	conn, err := net.DialTimeout("udp", server, 1500*time.Millisecond)
	if err != nil {
		return nil, err
	}
	defer conn.Close()
	_ = conn.SetDeadline(time.Now().Add(2 * time.Second))
	if _, err := conn.Write(q); err != nil {
		return nil, err
	}
	buf := make([]byte, 2048)
	n, err := conn.Read(buf)
	if err != nil {
		return nil, err
	}
	resp := buf[:n]
	if len(resp) < 12 {
		return nil, fmt.Errorf("short dns response")
	}
	if binary.BigEndian.Uint16(resp[0:2]) != id {
		return nil, fmt.Errorf("dns id mismatch")
	}
	flags := binary.BigEndian.Uint16(resp[2:4])
	if flags&0x8000 == 0 {
		return nil, fmt.Errorf("dns not a response")
	}
	if rcode := flags & 0xF; rcode != 0 {
		return nil, fmt.Errorf("dns rcode %d", rcode)
	}
	qd := int(binary.BigEndian.Uint16(resp[4:6]))
	an := int(binary.BigEndian.Uint16(resp[6:8]))
	off := 12
	for i := 0; i < qd; i++ {
		off, err = skipName(resp, off)
		if err != nil {
			return nil, err
		}
		off += 4
		if off > len(resp) {
			return nil, fmt.Errorf("short dns question")
		}
	}
	var ips []net.IP
	for i := 0; i < an; i++ {
		off, err = skipName(resp, off)
		if err != nil {
			return nil, err
		}
		if off+10 > len(resp) {
			return nil, fmt.Errorf("short dns rr")
		}
		typ := binary.BigEndian.Uint16(resp[off : off+2])
		class := binary.BigEndian.Uint16(resp[off+2 : off+4])
		rdlen := int(binary.BigEndian.Uint16(resp[off+8 : off+10]))
		off += 10
		if off+rdlen > len(resp) {
			return nil, fmt.Errorf("short dns rdata")
		}
		if class == 1 {
			if typ == 1 && rdlen == 4 {
				ips = append(ips, net.IPv4(resp[off], resp[off+1], resp[off+2], resp[off+3]))
			}
			if typ == 28 && rdlen == 16 {
				ip := make(net.IP, 16)
				copy(ip, resp[off:off+16])
				ips = append(ips, ip)
			}
		}
		off += rdlen
	}
	return ips, nil
}

func resolveHost(host string, servers []string) ([]net.IP, error) {
	var last error
	for _, s := range servers {
		for _, qt := range []uint16{1, 28} {
			ips, err := queryDNS(s, host, qt)
			if err == nil && len(ips) > 0 {
				return ips, nil
			}
			if err != nil {
				last = err
			}
		}
	}
	if last == nil {
		last = fmt.Errorf("dns: no records for %s", host)
	}
	return nil, last
}

func main() {
	listen := flag.String("listen", "127.0.0.1:443", "listen address")
	certFile := flag.String("cert", "/data/local/tmp/mitm/server.crt", "server certificate")
	keyFile := flag.String("key", "/data/local/tmp/mitm/server.key", "server key")
	out := flag.String("out", "/data/local/tmp/mitm_logs", "log output directory")
	dns := flag.String("dns", "10.10.10.10:53,192.168.2.1:53,8.8.8.8:53", "comma-separated DNS servers")
	flag.Parse()

	if err := os.MkdirAll(*out, 0755); err != nil {
		log.Fatalf("mkdir out: %v", err)
	}
	cert, err := tls.LoadX509KeyPair(*certFile, *keyFile)
	if err != nil {
		log.Fatalf("load cert/key: %v", err)
	}
	ud := &upstreamDialer{servers: parseDNSServers(*dns)}
	tr := &http.Transport{
		DialContext:           ud.DialContext,
		TLSHandshakeTimeout:   15 * time.Second,
		ResponseHeaderTimeout: 90 * time.Second,
		DisableCompression:    true,
		MaxIdleConns:          64,
		IdleConnTimeout:       90 * time.Second,
		TLSClientConfig:       &tls.Config{MinVersion: tls.VersionTLS12},
	}
	p := &proxy{out: *out, client: &http.Client{Transport: tr}}
	srv := &http.Server{
		Handler:           p,
		ReadHeaderTimeout: 15 * time.Second,
		ErrorLog:          log.Default(),
	}
	tlsCfg := &tls.Config{
		Certificates: []tls.Certificate{cert},
		NextProtos:   []string{"http/1.1"},
		MinVersion:   tls.VersionTLS12,
		GetConfigForClient: func(chi *tls.ClientHelloInfo) (*tls.Config, error) {
			log.Printf("tls hello sni=%q from=%s", chi.ServerName, chi.Conn.RemoteAddr())
			return nil, nil
		},
	}
	ln, err := tls.Listen("tcp", *listen, tlsCfg)
	if err != nil {
		log.Fatalf("listen %s: %v", *listen, err)
	}
	log.Printf("listening %s out=%s dns=%s", *listen, *out, *dns)
	if err := srv.Serve(ln); err != nil && err != http.ErrServerClosed {
		log.Fatal(err)
	}
}
