package main

import (
	"bufio"
	"context"
	"fmt"
	"log"
	"os"
	"os/exec"
	"path/filepath"
	"strconv"
	"strings"
	"syscall"
	"time"
)

func readCmdline(pid int) string {
	b, err := os.ReadFile(fmt.Sprintf("/proc/%d/cmdline", pid))
	if err != nil {
		return ""
	}
	return strings.TrimRight(strings.ReplaceAll(string(b), "\x00", " "), " ")
}

func readComm(pid int) string {
	b, err := os.ReadFile(fmt.Sprintf("/proc/%d/comm", pid))
	if err != nil {
		return ""
	}
	return strings.TrimSpace(string(b))
}

func firstField(s string) string {
	if i := strings.IndexByte(s, ' '); i >= 0 {
		return s[:i]
	}
	return s
}

func findPids(match func(pid int, cmd, comm string) bool) []int {
	entries, err := os.ReadDir("/proc")
	if err != nil {
		return nil
	}
	var out []int
	for _, e := range entries {
		pid, err := strconv.Atoi(e.Name())
		if err != nil || pid <= 1 || pid == os.Getpid() {
			continue
		}
		if match(pid, readCmdline(pid), readComm(pid)) {
			out = append(out, pid)
		}
	}
	return out
}

func claudePids() []int {
	entries, err := os.ReadDir("/proc")
	if err != nil {
		return nil
	}
	var out []int
	for _, e := range entries {
		pid, err := strconv.Atoi(e.Name())
		if err != nil || pid <= 1 {
			continue
		}
		comm := readComm(pid)
		if !strings.HasPrefix(comm, "com.anthropic.c") && !strings.Contains(strings.ToLower(comm), "claude") {
			continue
		}
		cmd := readCmdline(pid)
		first := firstField(cmd)
		if first == "com.anthropic.claude" || strings.HasPrefix(first, "com.anthropic.claude:") {
			out = append(out, pid)
		}
	}
	return out
}

func killMitmObserver() {
	pids := findPids(func(pid int, cmd, comm string) bool {
		return strings.Contains(cmd, "mitm_observer") || strings.Contains(comm, "mitm_observer")
	})
	for _, pid := range pids {
		log.Printf("killing old observer pid=%d", pid)
		_ = syscall.Kill(pid, syscall.SIGTERM)
	}
	if len(pids) > 0 {
		time.Sleep(300 * time.Millisecond)
		for _, pid := range pids {
			_ = syscall.Kill(pid, syscall.SIGKILL)
		}
	}
}

func killPid(pid int, wait time.Duration) {
	if pid <= 1 || pid == os.Getpid() {
		return
	}
	_ = syscall.Kill(pid, syscall.SIGTERM)
	deadline := time.Now().Add(wait)
	for time.Now().Before(deadline) {
		if syscall.Kill(pid, 0) != nil {
			return
		}
		time.Sleep(100 * time.Millisecond)
	}
	_ = syscall.Kill(pid, syscall.SIGKILL)
}

func stopDaemon() {
	pid := readPid()
	if pid > 1 && pid != os.Getpid() {
		killPid(pid, 2*time.Second)
		log.Printf("stopped daemon pid=%d", pid)
	}
	_ = os.Remove(pidFile)
}

type listenSock struct {
	inode uint64
	port  int
	addr  string
}

func readListenSockets() []listenSock {
	var out []listenSock
	for _, path := range []string{"/proc/net/tcp", "/proc/net/tcp6"} {
		f, err := os.Open(path)
		if err != nil {
			continue
		}
		sc := bufio.NewScanner(f)
		first := true
		for sc.Scan() {
			if first {
				first = false
				continue
			}
			fields := strings.Fields(sc.Text())
			if len(fields) < 10 || fields[3] != "0A" {
				continue
			}
			parts := strings.Split(fields[1], ":")
			if len(parts) != 2 {
				continue
			}
			port, err := strconv.ParseInt(parts[1], 16, 32)
			if err != nil {
				continue
			}
			inode, err := strconv.ParseUint(fields[9], 10, 64)
			if err != nil {
				continue
			}
			out = append(out, listenSock{inode: inode, port: int(port), addr: parts[0]})
		}
		_ = f.Close()
	}
	return out
}

func socketInodes(pid int) map[uint64]bool {
	out := map[uint64]bool{}
	dir := fmt.Sprintf("/proc/%d/fd", pid)
	entries, err := os.ReadDir(dir)
	if err != nil {
		return out
	}
	for _, e := range entries {
		link, err := os.Readlink(filepath.Join(dir, e.Name()))
		if err != nil {
			continue
		}
		if strings.HasPrefix(link, "socket:[") && strings.HasSuffix(link, "]") {
			if n, err := strconv.ParseUint(link[8:len(link)-1], 10, 64); err == nil {
				out[n] = true
			}
		}
	}
	return out
}

func pidForSocketInode(inode uint64) int {
	entries, err := os.ReadDir("/proc")
	if err != nil {
		return 0
	}
	for _, e := range entries {
		pid, err := strconv.Atoi(e.Name())
		if err != nil || pid <= 1 {
			continue
		}
		if socketInodes(pid)[inode] {
			return pid
		}
	}
	return 0
}

func pidOnPort(port int) int {
	for _, s := range readListenSockets() {
		if s.port == port {
			if pid := pidForSocketInode(s.inode); pid > 0 {
				return pid
			}
		}
	}
	return 0
}

func mountPresent(mountinfo, dst, marker string) bool {
	found := false
	for _, line := range strings.Split(mountinfo, "\n") {
		f := strings.Fields(line)
		if len(f) < 5 || f[4] != dst {
			continue
		}
		found = strings.Contains(f[3], marker)
	}
	return found
}

func mountClaude(last map[string]string) {
	for _, pid := range claudePids() {
		b, err := os.ReadFile(fmt.Sprintf("/proc/%d/mountinfo", pid))
		if err != nil {
			continue
		}
		mi := string(b)
		targets := []struct{ src, dst, marker string }{
			{cacertsDir, "/apex/com.android.conscrypt/cacerts", "mitm/cacerts"},
			{cacertsDir, "/system/etc/security/cacerts", "mitm/cacerts"},
			{hostsFile, "/system/etc/hosts", "mitm/hosts"},
		}
		for _, t := range targets {
			if mountPresent(mi, t.dst, t.marker) {
				continue
			}
			key := fmt.Sprintf("%d:%s", pid, t.dst)
			args := []string{"-t", strconv.Itoa(pid), "-m", "--", "mount", "--bind", t.src, t.dst}
			out, err := exec.Command("nsenter", args...).CombinedOutput()
			if err != nil {
				msg := strings.TrimSpace(string(out))
				if last[key] != msg {
					log.Printf("mount pid=%d %s: %v (%s)", pid, t.dst, err, msg)
					last[key] = msg
				}
				continue
			}
			delete(last, key)
			log.Printf("mounted %s -> pid=%d %s", t.src, pid, t.dst)
		}
	}
}

func mountLoop(ctx context.Context) {
	last := map[string]string{}
	ticker := time.NewTicker(1500 * time.Millisecond)
	defer ticker.Stop()
	for {
		mountClaude(last)
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
		}
	}
}
