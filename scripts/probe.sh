#!/usr/bin/env bash
set -euo pipefail
mkdir -p work/jadx jadx-probe report
gh run download 50448639257 -R taldoshawn/claude-recon -n jadx-full -D work/jadx
JCLAUDE=$(find work/jadx -type d -path '*/com/anthropic/claude' | head -1)
JSRC="${JCLAUDE%/com/anthropic/claude}"
echo "JSRC=$JSRC"
for p in e32 f60 g04 d27 p92 c17 f3; do
  if [ -d "$JSRC/$p" ]; then mkdir -p "jadx-probe/pkg/$p"; cp -r "$JSRC/$p/." "jadx-probe/pkg/$p/"; fi
done
PAT='message_start|content_block_start|content_block_delta|message_delta|message_stop|completion_request_id|rendering_mode|retry_completion|chat_conversations|text/event-stream|SseStreamException|api\.anthropic\.com|api\.claude\.ai'
grep -rInE "$PAT" "$JSRC" --include='*.java' 2>/dev/null | sed "s|^$JSRC/||" > report/50-protocol-hits.txt || true
wc -l report/50-protocol-hits.txt
grep -rlE 'c84\.h|c84/h|e66\.c|e66/c|new fs\(|NativeChatCore' "$JSRC" --include='*.java' 2>/dev/null | sed "s|^$JSRC/||" | sort -u > report/51-callers.txt || true
wc -l report/51-callers.txt
while IFS= read -r rel; do
  mkdir -p "jadx-probe/hits/$(dirname "$rel")"
  cp "$JSRC/$rel" "jadx-probe/hits/$rel"
done < report/51-callers.txt
# also copy files with protocol hits
cut -d: -f1 report/50-protocol-hits.txt | sort -u > /tmp/protofiles.txt
while IFS= read -r rel; do
  [ -f "$JSRC/$rel" ] || continue
  case "$rel" in com/anthropic/*|com/google/*|androidx/*|kotlin/*|kotlinx/*|okhttp3/*|okio/*|retrofit2/*) continue;; esac
  mkdir -p "jadx-probe/proto/$(dirname "$rel")"
  cp "$JSRC/$rel" "jadx-probe/proto/$rel"
done < /tmp/protofiles.txt
find jadx-probe -type f | wc -l
du -sh jadx-probe report/50-protocol-hits.txt
git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -A jadx-probe report/50-protocol-hits.txt report/51-callers.txt
if git diff --cached --quiet; then echo nada; else git commit -m "probe: protocolo /completion, SSE e callers" && git push; fi
