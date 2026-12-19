#!/usr/bin/env bash
set -euo pipefail
SRC_RUN="${SRC_RUN:-50448639257}"
mkdir -p work/jadx jadx-key2 report
gh run download "$SRC_RUN" -R taldoshawn/claude-recon -n jadx-full -D work/jadx
JCLAUDE=$(find work/jadx -type d -path '*/com/anthropic/claude' | head -1)
JSRC="${JCLAUDE%/com/anthropic/claude}"
echo "JSRC=$JSRC"
for p in c84 e66 d71 f93 f92 i22 p69 p70 p93 q13 h29 j82 k08 f94 f89 d08 j10 f4 b96 e87 d28 j04 k67 d37 g51 q80; do
  if [ -d "$JSRC/$p" ]; then
    mkdir -p "jadx-key2/$p"
    cp -r "$JSRC/$p/." "jadx-key2/$p/"
  fi
done
find jadx-key2 -type f | sort > report/40-key2-files.txt
wc -l report/40-key2-files.txt
du -sh jadx-key2
git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -A jadx-key2 report/40-key2-files.txt
if git diff --cached --quiet; then echo "nada"; else git commit -m "curate2: pacotes c84/e66/d71/f93/f92/i22/p69/p70/p93/q13/h29/j82/j10" && git push; fi
