package main

import (
	"crypto/x509"
	"log"
	"os"
	"path/filepath"
)

// loadRoots carrega as CAs dos diretorios legiveis no namespace do daemon.
// O pool do sistema pode falhar no Android; o transporte upstream usa este pool.
func loadRoots() *x509.CertPool {
	pool := x509.NewCertPool()
	dirs := []string{cacertsDir, "/system/etc/security/cacerts", "/apex/com.android.conscrypt/cacerts"}
	for _, dir := range dirs {
		entries, err := os.ReadDir(dir)
		if err != nil {
			log.Printf("root CAs: ReadDir %s: %v", dir, err)
			continue
		}
		n := 0
		for _, e := range entries {
			if e.IsDir() {
				continue
			}
			b, err := os.ReadFile(filepath.Join(dir, e.Name()))
			if err != nil {
				continue
			}
			if pool.AppendCertsFromPEM(b) {
				n++
			}
		}
		log.Printf("root CAs: %d certificados de %s", n, dir)
		if n > 10 {
			break
		}
	}
	return pool
}
