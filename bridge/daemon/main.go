package main

import (
	"context"
	"crypto/tls"
	"flag"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
	"os/exec"
	"os/signal"
	"strconv"
	"strings"
	"syscall"
	"time"
)

func setupLogging() {
	if st, err := os.Stat(logFile); err == nil && st.Size() > 4<<20 {
		_ = os.Rename(logFile, logFile+".1")
	}
	f, err := os.OpenFile(logFile, os.O_CREATE|os.O_APPEND|os.O_WRONLY, 0600)
	if err != nil {
		log.SetOutput(os.Stderr)
		return
	}
	log.SetOutput(io.MultiWriter(os.Stderr, f))
	log.SetFlags(log.LstdFlags | log.Lmicroseconds)
}

func readPid() int {
	b, err := os.ReadFile(pidFile)
	if err != nil {
		return 0
	}
	pid, err := strconv.Atoi(strings.TrimSpace(string(b)))
	if err != nil {
		return 0
	}
	return pid
}

func writePid() {
	_ = os.WriteFile(pidFile, []byte(strconv.Itoa(os.Getpid())), 0600)
}

func removePid() {
	if readPid() == os.Getpid() {
		_ = os.Remove(pidFile)
	}
}

const daemonEnv = "CLAUBRIDGE_DAEMON"

func spawnDetached(args []string) {
	exe, err := os.Executable()
	if err != nil {
		fmt.Fprintf(os.Stderr, "claudebridge: executable path: %v\n", err)
		os.Exit(1)
	}
	cmd := exec.Command(exe, args...)
	cmd.Env = append(os.Environ(), daemonEnv+"=1")
	if devnull, err := os.OpenFile(os.DevNull, os.O_RDWR, 0); err == nil {
		cmd.Stdin = devnull
		cmd.Stdout = devnull
		cmd.Stderr = devnull
	}
	cmd.SysProcAttr = &syscall.SysProcAttr{Setsid: true}
	if err := cmd.Start(); err != nil {
		fmt.Fprintf(os.Stderr, "claudebridge: spawn daemon: %v\n", err)
		os.Exit(1)
	}
	exited := make(chan error, 1)
	go func() { exited <- cmd.Wait() }()
	deadline := time.Now().Add(8 * time.Second)
	for {
		select {
		case err := <-exited:
			fmt.Fprintf(os.Stderr, "claudebridge: daemon exited during startup: %v\n", err)
			os.Exit(1)
		case <-time.After(150 * time.Millisecond):
			if readPid() == cmd.Process.Pid {
				fmt.Printf("claudebridge: daemon started pid=%d\n", cmd.Process.Pid)
				return
			}
			if time.Now().After(deadline) {
				fmt.Printf("claudebridge: daemon spawning timed out, pid=%d alive\n", cmd.Process.Pid)
				return
			}
		}
	}
}

func main() {
	stop := flag.Bool("stop", false, "stop the running daemon")
	verbose := flag.Bool("verbose", false, "log every proxied request")
	foreground := flag.Bool("foreground", false, "run in foreground instead of detaching")
	flag.Parse()

	if *stop {
		stopDaemon()
		return
	}
	if os.Getenv(daemonEnv) != "1" && !*foreground {
		args := make([]string, 0, len(os.Args)-1)
		for _, a := range os.Args[1:] {
			if a == "--foreground" || a == "-foreground" {
				continue
			}
			args = append(args, a)
		}
		spawnDetached(args)
		return
	}
	if os.Geteuid() != 0 {
		fmt.Fprintln(os.Stderr, "claudebridge: must run as root")
		os.Exit(1)
	}
	_ = os.MkdirAll(workDir, 0755)
	setupLogging()
	log.Printf("claudebridge starting pid=%d", os.Getpid())

	if pid := readPid(); pid > 1 && pid != os.Getpid() {
		log.Printf("stopping previous daemon pid=%d", pid)
		killPid(pid, 2*time.Second)
	}
	killMitmObserver()

	if err := prepareAssets(); err != nil {
		log.Printf("assets: %v", err)
		os.Exit(1)
	}
	cert, err := tls.LoadX509KeyPair(serverCertFile, serverKeyFile)
	if err != nil {
		log.Printf("cert/key: %v", err)
		os.Exit(1)
	}

	ctx, cancel := context.WithCancel(context.Background())
	defer cancel()
	go mountLoop(ctx)

	res := newDNSResolver()
	upTr := &http.Transport{
		DialContext:           res.DialContext,
		TLSHandshakeTimeout:   15 * time.Second,
		ResponseHeaderTimeout: 120 * time.Second,
		DisableCompression:    true,
		MaxIdleConns:          64,
		IdleConnTimeout:       90 * time.Second,
		TLSClientConfig:       &tls.Config{MinVersion: tls.VersionTLS12},
	}
	upstream := &http.Client{
		Transport: upTr,
		CheckRedirect: func(req *http.Request, via []*http.Request) error {
			return http.ErrUseLastResponse
		},
	}

	api := newOpencode(workspaceDir)
	hub := newEventHub(api)
	go hub.run(ctx)

	br := newBridge(api, hub, loadSessions(sessionsFile))
	handler := &proxyServer{bridge: br, upstream: upstream, verbose: *verbose}
	httpSrv := &http.Server{
		Handler:           handler,
		ReadHeaderTimeout: 20 * time.Second,
		IdleTimeout:       120 * time.Second,
		ErrorLog:          log.Default(),
	}
	tlsCfg := &tls.Config{
		Certificates: []tls.Certificate{cert},
		NextProtos:   []string{"http/1.1"},
		MinVersion:   tls.VersionTLS12,
	}
	ln, err := tls.Listen("tcp", "127.0.0.1:443", tlsCfg)
	if err != nil {
		if pid := pidOnPort(443); pid > 0 {
			log.Printf("port 443 held by pid=%d cmd=%q", pid, readCmdline(pid))
		}
		log.Printf("listen 127.0.0.1:443: %v", err)
		os.Exit(1)
	}
	writePid()
	log.Printf("listening on 127.0.0.1:443")

	sig := make(chan os.Signal, 1)
	signal.Notify(sig, syscall.SIGTERM, syscall.SIGINT)
	go func() {
		s := <-sig
		log.Printf("signal %v, shutting down", s)
		cancel()
		_ = httpSrv.Close()
	}()

	err = httpSrv.Serve(ln)
	removePid()
	if err != nil && err != http.ErrServerClosed {
		log.Printf("serve: %v", err)
		os.Exit(1)
	}
	log.Printf("stopped")
}
