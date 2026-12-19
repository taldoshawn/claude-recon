package main

import (
	"encoding/json"
	"os"
	"sync"
)

type sessionStore struct {
	mu   sync.Mutex
	m    map[string]string
	path string
}

func loadSessions(path string) *sessionStore {
	s := &sessionStore{m: map[string]string{}, path: path}
	if b, err := os.ReadFile(path); err == nil {
		_ = json.Unmarshal(b, &s.m)
		if s.m == nil {
			s.m = map[string]string{}
		}
	}
	return s
}

func (s *sessionStore) get(chat string) string {
	s.mu.Lock()
	defer s.mu.Unlock()
	return s.m[chat]
}

func (s *sessionStore) saveLocked() {
	b, err := json.MarshalIndent(s.m, "", "  ")
	if err != nil {
		return
	}
	tmp := s.path + ".tmp"
	if err := os.WriteFile(tmp, b, 0600); err == nil {
		_ = os.Rename(tmp, s.path)
	}
}

func (s *sessionStore) set(chat, sid string) {
	s.mu.Lock()
	defer s.mu.Unlock()
	s.m[chat] = sid
	s.saveLocked()
}

func (s *sessionStore) del(chat string) {
	s.mu.Lock()
	defer s.mu.Unlock()
	delete(s.m, chat)
	s.saveLocked()
}
