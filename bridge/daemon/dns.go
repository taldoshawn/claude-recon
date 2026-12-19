package main

import (
	"context"
	"crypto/tls"
	"encoding/binary"
	"encoding/json"
	"fmt"
	"io"
	"net"
	"net/http"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

type dnsCacheEntry struct {
	ips []net.IP
	exp time.Time
}

type dohEndpoint struct {
	url    string
	ip     string
	sni    string
	client *http.Client
}

type dnsResolver struct {
	mu    sync.Mutex
	cache map[string]dnsCacheEntry
	doh   []dohEndpoint
	udp   []string
}

func newDNSResolver() *dnsResolver {
	mk := func(ip, sni string) *http.Client {
		tr := &http.Transport{
			DialContext: func(ctx context.Context, network, addr string) (net.Conn, error) {
				d := &net.Dialer{Timeout: 5 * time.Second}
				return d.DialContext(ctx, "tcp", net.JoinHostPort(ip, "443"))
			},
			TLSClientConfig:    &tls.Config{ServerName: sni, MinVersion: tls.VersionTLS12},
			ForceAttemptHTTP2:  true,
			MaxIdleConns:       2,
			IdleConnTimeout:    60 * time.Second,
			DisableCompression: true,
		}
		return &http.Client{Transport: tr, Timeout: 6 * time.Second}
	}
	return &dnsResolver{
		cache: map[string]dnsCacheEntry{},
		doh: []dohEndpoint{
			{url: "https://cloudflare-dns.com/dns-query", ip: "1.1.1.1", sni: "cloudflare-dns.com", client: mk("1.1.1.1", "cloudflare-dns.com")},
			{url: "https://dns.google/resolve", ip: "8.8.8.8", sni: "dns.google", client: mk("8.8.8.8", "dns.google")},
		},
		udp: []string{"10.10.10.10:53", "192.168.2.1:53", "8.8.8.8:53", "1.1.1.1:53"},
	}
}

func (r *dnsResolver) resolve(ctx context.Context, host string) ([]net.IP, error) {
	if ip := net.ParseIP(host); ip != nil {
		return []net.IP{ip}, nil
	}
	r.mu.Lock()
	if e, ok := r.cache[host]; ok && time.Now().Before(e.exp) {
		ips := e.ips
		r.mu.Unlock()
		return ips, nil
	}
	r.mu.Unlock()

	var ips []net.IP
	var lastErr error
	for _, ep := range r.doh {
		ips, lastErr = dohQuery(ctx, ep, host, "A")
		if len(ips) == 0 {
			ips, lastErr = dohQuery(ctx, ep, host, "AAAA")
		}
		if len(ips) > 0 {
			break
		}
	}
	if len(ips) == 0 {
		for _, server := range r.udp {
			for _, qt := range []uint16{1, 28} {
				got, err := queryUDP(ctx, server, host, qt)
				if err == nil && len(got) > 0 {
					ips = append(ips, got...)
				}
				if err != nil {
					lastErr = err
				}
				if len(ips) > 0 {
					break
				}
			}
			if len(ips) > 0 {
				break
			}
		}
	}
	if len(ips) == 0 {
		if lastErr == nil {
			lastErr = fmt.Errorf("dns: no records for %s", host)
		}
		return nil, lastErr
	}
	r.mu.Lock()
	r.cache[host] = dnsCacheEntry{ips: ips, exp: time.Now().Add(5 * time.Minute)}
	r.mu.Unlock()
	return ips, nil
}

func (r *dnsResolver) DialContext(ctx context.Context, network, addr string) (net.Conn, error) {
	host, port, err := net.SplitHostPort(addr)
	if err != nil {
		return nil, err
	}
	ips, err := r.resolve(ctx, host)
	if err != nil {
		return nil, err
	}
	var last error
	d := &net.Dialer{Timeout: 10 * time.Second}
	for _, ip := range ips {
		if strings.HasSuffix(network, "4") && ip.To4() == nil {
			continue
		}
		if strings.HasSuffix(network, "6") && ip.To4() != nil {
			continue
		}
		c, derr := d.DialContext(ctx, network, net.JoinHostPort(ip.String(), port))
		if derr == nil {
			return c, nil
		}
		last = derr
	}
	if last == nil {
		last = fmt.Errorf("no usable address for %s", host)
	}
	return nil, last
}

func dohQuery(ctx context.Context, ep dohEndpoint, host, qtype string) ([]net.IP, error) {
	u := ep.url + "?name=" + host + "&type=" + qtype
	req, err := http.NewRequestWithContext(ctx, "GET", u, nil)
	if err != nil {
		return nil, err
	}
	req.Header.Set("Accept", "application/dns-json")
	resp, err := ep.client.Do(req)
	if err != nil {
		return nil, err
	}
	defer resp.Body.Close()
	if resp.StatusCode != 200 {
		_, _ = io.Copy(io.Discard, io.LimitReader(resp.Body, 4096))
		return nil, fmt.Errorf("doh %s status %d", ep.ip, resp.StatusCode)
	}
	var out struct {
		Status int `json:"Status"`
		Answer []struct {
			Type int    `json:"type"`
			Data string `json:"data"`
		} `json:"Answer"`
	}
	if err := json.NewDecoder(io.LimitReader(resp.Body, 1<<20)).Decode(&out); err != nil {
		return nil, err
	}
	if out.Status != 0 {
		return nil, fmt.Errorf("doh %s status %d", ep.ip, out.Status)
	}
	var ips []net.IP
	for _, a := range out.Answer {
		if a.Type != 1 && a.Type != 28 {
			continue
		}
		if ip := net.ParseIP(a.Data); ip != nil {
			ips = append(ips, ip)
		}
	}
	return ips, nil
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

func queryUDP(ctx context.Context, server, host string, qtype uint16) ([]net.IP, error) {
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

	d := net.Dialer{Timeout: 2 * time.Second}
	conn, err := d.DialContext(ctx, "udp", server)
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

var dnsSeq uint32
