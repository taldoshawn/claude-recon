#!/usr/bin/env bash
set -euo pipefail

SRC_RUN="${SRC_RUN:-50448639257}"
mkdir -p work report
gh run download "$SRC_RUN" -R taldoshawn/claude-recon -n jadx-full -D work/jadx
gh run download "$SRC_RUN" -R taldoshawn/claude-recon -n apktool-full -D work/apktool
du -sh work/jadx work/apktool

JCLAUDE=$(find work/jadx -type d -path '*/com/anthropic/claude' | head -1)
JSRC="${JCLAUDE%/com/anthropic/claude}"
SMALI=$(find work/apktool -type d -name smali | head -1)
ASRC="${SMALI%/smali}"
echo "JSRC=$JSRC"
echo "ASRC=$ASRC"
[ -n "$JSRC" ] && [ -d "$JSRC" ]
[ -n "$ASRC" ] && [ -d "$ASRC" ]

rm -rf decoded jadx-key
mkdir -p decoded/xml jadx-key
cp "$ASRC"/res/xml/*.xml decoded/xml/ 2>/dev/null || true
cp "$ASRC"/AndroidManifest.xml decoded/AndroidManifest.xml 2>/dev/null || true
if [ -f "$ASRC/res/values/strings.xml" ]; then cp "$ASRC/res/values/strings.xml" decoded/strings.xml; fi
{
  echo "== xml resource files";
  for f in "$ASRC"/res/xml/*.xml; do
    echo "### $(basename "$f")";
    head -40 "$f";
    echo;
  done
} > report/30-decoded-xml-dump.txt
if [ -f "$ASRC/res/values/public.xml" ]; then grep -E 'type="xml"' "$ASRC/res/values/public.xml" | head -80 > report/31-public-xml.txt || true; fi

PAT='api\.(anthropic|claude)\.com|api\.claude\.ai|chat_conversations|SseStreamException|text/event-stream|CertificatePinner|TrustManager|X509TrustManager|sslSocketFactory|hostnameVerifier|PlayIntegrity|StandardIntegrity|IntegrityManager|Attestation|anthropic-version|anthropic-beta|x-api-key|/completion"|OkHttpClient'
EXCL='/(android|androidx|kotlin|kotlinx|okhttp3|okio|retrofit2|coil3|com/google|com/squareup|com/datadog|com/plaid|com/bumptech|com/facebook|com/lyft|com/pvporbit|com/caverock|com/arkivanov|com/halilibo|com/connectrpc|com/agog|org|io|net|j\$|javax|java)/'

grep -rIlE "$PAT" "$JSRC" --include='*.java' 2>/dev/null | grep -vE "$EXCL" | head -700 > report/20-key-files-abs.txt || true
sed "s|^$JSRC/||" report/20-key-files-abs.txt > report/20-key-files.txt || true
wc -l report/20-key-files.txt
while IFS= read -r rel; do
  [ -f "$JSRC/$rel" ] || continue
  mkdir -p "jadx-key/$(dirname "$rel")"
  cp "$JSRC/$rel" "jadx-key/$rel"
done < report/20-key-files.txt

while IFS= read -r rel; do
  [ -f "$JSRC/$rel" ] || continue
  grep -nHE 'CertificatePinner|TrustManager|X509TrustManager|sslSocketFactory|hostnameVerifier|PlayIntegrity|IntegrityManager|StandardIntegrity|Attestation|api\.(anthropic|claude)\.com|api\.claude\.ai|x-api-key|anthropic-version|anthropic-beta|text/event-stream|SseStreamException|chat_conversations' "$JSRC/$rel" | sed "s|$JSRC/||" || true
done < report/20-key-files.txt | head -2000 > report/21-key-hits.txt || true
wc -l report/21-key-hits.txt

echo "== smali refs"
for pat in api.anthropic.com api.claude.ai OkHttpClient sslSocketFactory hostnameVerifier CertificatePinner TrustManager; do
  echo "## $pat"
  grep -rIl -- "$pat" "$ASRC" --include='*.smali' 2>/dev/null | sed "s|$ASRC/||" | head -40 || true
done > report/22-smali-refs.txt
cat report/22-smali-refs.txt

git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -A decoded jadx-key report 2>/dev/null || true
if git diff --cached --quiet; then
  echo "nada para commitar"
else
  git commit -m "extract: XMLs decodificados + classes-chave do artifact do run ${SRC_RUN}" || true
  git push || { git pull --rebase --autostash; git push; }
fi
