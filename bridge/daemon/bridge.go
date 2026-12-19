package main

import (
	"bytes"
	"compress/gzip"
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log"
	"net/http"
	"regexp"
	"strings"
	"sync"
	"time"
)

var (
	completionRe = regexp.MustCompile(`^(?:/api)?(?:/v1)?/organizations/([^/]+)/chat_conversations/([^/]+)/(completion|retry_completion)/?package main

import (
	"bytes"
	"compress/gzip"
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log"
	"net/http"
	"regexp"
	"strings"
	"sync"
	"time"
)

var (
	)
	stopRe       = regexp.MustCompile(`^(?:/api)?(?:/v1)?/organizations/([^/]+)/chat_conversations/([^/]+)/stop_response/?package main

import (
	"bytes"
	"compress/gzip"
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log"
	"net/http"
	"regexp"
	"strings"
	"sync"
	"time"
)

var (
	completionRe = regexp.MustCompile(`^(?:/api)?(?:/v1)?/organizations/([^/]+)/chat_conversations/([^/]+)/(completion|retry_completion)/?package main

import (
	"bytes"
	"compress/gzip"
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log"
	"net/http"
	"regexp"
	"strings"
	"sync"
	"time"
)

var (
	)
	)
)

func matchCompletion(path string) (chatID, kind string, ok bool) {
	m := completionRe.FindStringSubmatch(path)
	if m == nil {
		return "", "", false
	}
	return m[2], m[3], true
}

func matchStop(path string) (chatID string, ok bool) {
	m := stopRe.FindStringSubmatch(path)
	if m == nil {
		return "", false
	}
	return m[2], true
}

type activeTurn struct {
	cancel context.CancelFunc
	done   chan struct{}
}

type bridge struct {
	api   *opencode
	hub   *eventHub
	store *sessionStore
	mu    sync.Mutex
	turns map[string]*activeTurn
}

func newBridge(api *opencode, hub *eventHub, store *sessionStore) *bridge {
	return &bridge{api: api, hub: hub, store: store, turns: map[string]*activeTurn{}}
}

func (b *bridge) cancel(chatID string) {
	b.mu.Lock()
	t := b.turns[chatID]
	b.mu.Unlock()
	if t != nil {
		t.cancel()
	}
}

func (b *bridge) ensureSession(ctx context.Context, chatID string) (string, error) {
	if sid := b.store.get(chatID); sid != "" {
		return sid, nil
	}
	sid, err := b.api.createSession(ctx)
	if err != nil {
		return "", err
	}
	b.store.set(chatID, sid)
	log.Printf("opencode session created chat=%s sid=%s", chatID, sid)
	return sid, nil
}

func randomHex(n int) string {
	b := make([]byte, n)
	if _, err := rand.Read(b); err != nil {
		return fmt.Sprintf("%x", time.Now().UnixNano())
	}
	return hex.EncodeToString(b)
}

func gunzip(b []byte) ([]byte, error) {
	zr, err := gzip.NewReader(bytes.NewReader(b))
	if err != nil {
		return nil, err
	}
	defer zr.Close()
	return io.ReadAll(io.LimitReader(zr, 64<<20))
}

func preview(s string, n int) string {
	s = strings.ReplaceAll(s, "\n", "\\n")
	s = strings.ReplaceAll(s, "\r", "\\r")
	r := []rune(s)
	if len(r) > n {
		return string(r[:n]) + "..."
	}
	return string(r)
}

func truncate(s string, n int) string {
	if len(s) <= n {
		return s
	}
	return s[:n] + "..."
}

func errorPayload(typ, msg string) map[string]any {
	return map[string]any{
		"type":  "error",
		"error": map[string]any{"type": typ, "message": msg},
	}
}

func sendJSONError(w http.ResponseWriter, status int, msg string) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	_ = json.NewEncoder(w).Encode(errorPayload("api_error", msg))
}

func (b *bridge) handle(w http.ResponseWriter, r *http.Request, host, chatID, kind string, raw, decoded []byte) bool {
	var req struct {
		Prompt                  string          `json:"prompt"`
		Model                   string          `json:"model"`
		ParentMessageUUID       string          `json:"parent_message_uuid"`
		CreateConversationParam json.RawMessage `json:"create_conversation_params"`
	}
	if err := json.Unmarshal(decoded, &req); err != nil || strings.TrimSpace(req.Prompt) == "" {
		log.Printf("completion passthrough host=%s chat=%s kind=%s body=%d preview=%q", host, chatID, kind, len(decoded), preview(string(decoded), 200))
		return false
	}
	created := len(req.CreateConversationParam) > 0
	log.Printf("completion start host=%s chat=%s kind=%s create=%v prompt=%d preview=%q", host, chatID, kind, created, len(req.Prompt), preview(req.Prompt, 300))

	ctx := r.Context()
	turnCtx, cancel := context.WithCancel(ctx)

	b.mu.Lock()
	prev := b.turns[chatID]
	b.mu.Unlock()
	if prev != nil {
		prev.cancel()
		select {
		case <-prev.done:
		case <-time.After(2 * time.Second):
		}
	}
	turn := &activeTurn{cancel: cancel, done: make(chan struct{})}
	b.mu.Lock()
	b.turns[chatID] = turn
	b.mu.Unlock()

	finished := false
	prompted := false
	sid := ""
	defer func() {
		cancel()
		b.mu.Lock()
		if b.turns[chatID] == turn {
			delete(b.turns, chatID)
		}
		b.mu.Unlock()
		if prompted && !finished {
			ictx, icancel := context.WithTimeout(context.Background(), 2*time.Second)
			b.api.interrupt(ictx, sid)
			icancel()
		}
		close(turn.done)
	}()

	b.hub.waitConnected(turnCtx, 4*time.Second)

	var events <-chan ocEvent
	unsub := func() {}
	var err error
	for attempt := 0; attempt < 2; attempt++ {
		if attempt > 0 {
			unsub()
			b.store.del(chatID)
		}
		sid, err = b.ensureSession(turnCtx, chatID)
		if err != nil {
			break
		}
		events, unsub = b.hub.subscribe(sid)
		err = b.api.prompt(turnCtx, sid, req.Prompt)
		if errors.Is(err, errSessionNotFound) && attempt == 0 {
			continue
		}
		break
	}
	defer unsub()
	if err != nil {
		if turnCtx.Err() != nil {
			return true
		}
		log.Printf("completion prompt failed chat=%s: %v", chatID, err)
		sendJSONError(w, 502, "opencode: "+err.Error())
		return true
	}
	prompted = true

	flusher, ok := w.(http.Flusher)
	if !ok {
		sendJSONError(w, 500, "streaming unsupported")
		return true
	}
	w.Header().Set("Content-Type", "text/event-stream; charset=utf-8")
	w.Header().Set("Cache-Control", "no-cache, no-transform")
	w.Header().Set("Connection", "keep-alive")
	w.Header().Set("X-Accel-Buffering", "no")
	w.WriteHeader(200)
	flusher.Flush()

	send := func(event string, v any) bool {
		bts, err := json.Marshal(v)
		if err != nil {
			return false
		}
		if _, err := fmt.Fprintf(w, "event: %s\ndata: %s\n\n", event, bts); err != nil {
			return false
		}
		flusher.Flush()
		return true
	}

	model := req.Model
	if model == "" {
		model = "claude-sonnet-4-5"
	}
	msgID := "msg_" + randomHex(12)
	if !send("message_start", map[string]any{
		"type": "message_start",
		"message": map[string]any{
			"id":            msgID,
			"type":          "message",
			"role":          "assistant",
			"model":         model,
			"content":       []any{},
			"stop_reason":   nil,
			"stop_sequence": nil,
			"usage":         map[string]any{"input_tokens": 0, "output_tokens": 0},
		},
	}) {
		return true
	}
	if !send("content_block_start", map[string]any{
		"type":          "content_block_start",
		"index":         0,
		"content_block": map[string]any{"type": "text", "text": ""},
	}) {
		return true
	}

	started := false
	gotText := false
	outChars := 0
	promptAt := time.Now()
	finishReason := "end_turn"
	deadline := time.NewTimer(10 * time.Minute)
	defer deadline.Stop()
	ping := time.NewTicker(10 * time.Second)
	defer ping.Stop()

loop:
	for {
		select {
		case <-turnCtx.Done():
			return true
		case <-deadline.C:
			send("error", errorPayload("api_error", "tempo esgotado aguardando o opencode"))
			return true
		case <-ping.C:
			if !send("ping", map[string]any{"type": "ping"}) {
				return true
			}
		case ev, open := <-events:
			if !open {
				send("error", errorPayload("api_error", "stream de eventos do opencode encerrou"))
				return true
			}
			switch ev.Type {
			case "session.execution.started":
				started = true
			case "session.text.delta":
				var d struct {
					Delta string `json:"delta"`
				}
				if json.Unmarshal(ev.Data, &d) == nil && d.Delta != "" {
					started = true
					gotText = true
					outChars += len([]rune(d.Delta))
					if !send("content_block_delta", map[string]any{
						"type":  "content_block_delta",
						"index": 0,
						"delta": map[string]any{"type": "text_delta", "text": d.Delta},
					}) {
						return true
					}
				}
			case "session.execution.succeeded":
				if !started && !gotText && time.Since(promptAt) < 2*time.Second {
					continue
				}
				finishReason = "end_turn"
				break loop
			case "session.execution.failed":
				if !started && !gotText && time.Since(promptAt) < 2*time.Second {
					continue
				}
				log.Printf("opencode execution failed chat=%s sid=%s data=%s", chatID, sid, preview(string(ev.Data), 400))
				send("error", errorPayload("api_error", "opencode: falha na execução"))
				return true
			case "session.execution.interrupted":
				if !started && !gotText && time.Since(promptAt) < 2*time.Second {
					continue
				}
				finishReason = "user_canceled"
				break loop
			}
		}
	}

	send("content_block_stop", map[string]any{"type": "content_block_stop", "index": 0})
	send("message_delta", map[string]any{
		"type":  "message_delta",
		"delta": map[string]any{"stop_reason": finishReason, "stop_sequence": nil},
		"usage": map[string]any{"output_tokens": outChars/4 + 1},
	})
	send("message_stop", map[string]any{"type": "message_stop"})
	finished = true
	log.Printf("completion done chat=%s sid=%s chars=%d reason=%s", chatID, sid, outChars, finishReason)
	return true
}
