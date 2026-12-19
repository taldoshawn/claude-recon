package main

import (
	"embed"
	"fmt"
	"log"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
)

//go:embed assets/ca.crt assets/server.crt assets/server.key assets/hosts
var embedded embed.FS

const (
	workDir        = "/data/local/tmp/claudebridge"
	mitmDir        = "/data/local/tmp/mitm"
	caFile         = mitmDir + "/ca.crt"
	serverCertFile = mitmDir + "/server.crt"
	serverKeyFile  = mitmDir + "/server.key"
	hostsFile      = mitmDir + "/hosts"
	cacertsDir     = mitmDir + "/cacerts"
	caHashFile     = cacertsDir + "/cecd198d.0"
	pidFile        = workDir + "/daemon.pid"
	logFile        = workDir + "/daemon.log"
	sessionsFile   = workDir + "/sessions.json"
	workspaceDir   = workDir + "/workspace"
)

func readAsset(name string) []byte {
	b, err := embedded.ReadFile("assets/" + name)
	if err != nil {
		log.Fatalf("asset %s: %v", name, err)
	}
	return b
}

func prepareAssets() error {
	for _, d := range []string{workDir, mitmDir, cacertsDir, workspaceDir} {
		if err := os.MkdirAll(d, 0755); err != nil {
			return fmt.Errorf("mkdir %s: %w", d, err)
		}
	}
	if err := os.Chmod(workspaceDir, 0777); err != nil {
		log.Printf("chmod workspace: %v", err)
	}

	ca := readAsset("ca.crt")
	writes := []struct {
		path string
		data []byte
		mode os.FileMode
	}{
		{caFile, ca, 0644},
		{serverCertFile, readAsset("server.crt"), 0644},
		{serverKeyFile, readAsset("server.key"), 0600},
		{hostsFile, readAsset("hosts"), 0644},
		{caHashFile, ca, 0644},
	}
	for _, w := range writes {
		if err := os.WriteFile(w.path, w.data, w.mode); err != nil {
			return fmt.Errorf("write %s: %w", w.path, err)
		}
		if err := os.Chmod(w.path, w.mode); err != nil {
			log.Printf("chmod %s: %v", w.path, err)
		}
	}

	ensureCacerts()
	chcon()
	return nil
}

func ensureCacerts() {
	entries, _ := os.ReadDir(cacertsDir)
	n := 0
	for _, e := range entries {
		if !e.IsDir() {
			n++
		}
	}
	if n >= 10 {
		return
	}
	dstSt, _ := os.Stat(cacertsDir)
	for _, src := range []string{"/apex/com.android.conscrypt/cacerts", "/system/etc/security/cacerts"} {
		st, err := os.Stat(src)
		if err != nil || !st.IsDir() {
			continue
		}
		if dstSt != nil && os.SameFile(st, dstSt) {
			continue
		}
		list, err := os.ReadDir(src)
		if err != nil {
			continue
		}
		copied := 0
		for _, e := range list {
			if e.IsDir() {
				continue
			}
			b, err := os.ReadFile(filepath.Join(src, e.Name()))
			if err != nil {
				continue
			}
			if err := os.WriteFile(filepath.Join(cacertsDir, e.Name()), b, 0644); err == nil {
				copied++
			}
		}
		if copied > 10 {
			log.Printf("copied %d system CAs from %s", copied, src)
			break
		}
	}
	// our CA wins regardless of what the copy did
	_ = os.WriteFile(caHashFile, readAsset("ca.crt"), 0644)
}

func chcon() {
	run := func(args ...string) {
		out, err := exec.Command("chcon", args...).CombinedOutput()
		if err != nil {
			log.Printf("chcon %v: %v (%s)", args, err, strings.TrimSpace(string(out)))
		}
	}
	run("-R", "u:object_r:system_security_cacerts_file:s0", cacertsDir)
	run("u:object_r:system_file:s0", hostsFile)
}
