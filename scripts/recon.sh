#!/usr/bin/env bash
set -euo pipefail

XAPK_URL="${XAPK_URL:-https://androidpot.net/apps/com.anthropic.claude/download/26121151/file?arch=arm64}"
XAPK_SHA256="${XAPK_SHA256:-92bbbac52244b44c4edfb64428003c28359c7444f7f3b251d2f07f5c1b4b8681}"
BASE_SHA256="${BASE_SHA256:-a78f523d68514b3cce1ebc1b52f8def4dfe267f2ca789d08b7353fa796e24998}"
ARM64_SHA256="${ARM64_SHA256:-081c3936cf65569a32e47608849dd380ac12f29f5effb564f308e22f576a06ee}"

rm -rf work report jadx-app smali-app
mkdir -p work report

echo "== baixar xapk"
curl -fL --retry 3 --retry-delay 2 -A 'Mozilla/5.0' -o work/claude.xapk "$XAPK_URL"
ls -l work/claude.xapk
XAPK_SHA_NOW=$(sha256sum work/claude.xapk | cut -d' ' -f1)
echo "xapk sha=$XAPK_SHA_NOW expected=$XAPK_SHA256"
unzip -q -o work/claude.xapk -d work/xapk
find work/xapk -type f -printf '%s %p\n' | sort -rn

BASE=$(find work/xapk -type f -name '*.apk' -printf '%s %p\n' | sort -rn | head -1 | cut -d' ' -f2-)
BASE_SHA_NOW=$(sha256sum "$BASE" | cut -d' ' -f1)
echo "base=$BASE sha=$BASE_SHA_NOW expected=$BASE_SHA256"

ARM=""
while IFS= read -r f; do
  s=$(sha256sum "$f" | cut -d' ' -f1)
  if [ "$s" = "$ARM64_SHA256" ]; then ARM="$f"; fi
done < <(find work/xapk -type f -name '*.apk')
echo "arm=$ARM"

echo "== ferramentas"
curl -fsSL https://api.github.com/repos/iBotPeaches/Apktool/releases/latest -o work/apktool_rel.json
APKTOOL_URL=$(jq -r '.assets[].browser_download_url' work/apktool_rel.json | grep -E '/apktool_[^/]+\.jar$' | head -1 || true)
echo "apktool=$APKTOOL_URL"
curl -fL -o work/apktool.jar "$APKTOOL_URL"

curl -fsSL https://api.github.com/repos/skylot/jadx/releases/latest -o work/jadx_rel.json
JADX_URL=$(jq -r '.assets[].browser_download_url' work/jadx_rel.json | grep -E '/jadx-[^/]+\.zip$' | grep -v gui | head -1 || true)
echo "jadx=$JADX_URL"
curl -fL -o work/jadx.zip "$JADX_URL"
mkdir -p work/jadx-bin
unzip -q -o work/jadx.zip -d work/jadx-bin
JADX=$(find work/jadx-bin -type f -name jadx | head -1)
chmod +x "$JADX"
echo "JADX=$JADX"
java -version 2>&1 | head -2

echo "== apktool decode"
if ! java -jar work/apktool.jar d -f -o work/apktool "$BASE" > work/apktool.log 2>&1; then
  echo "APKTOOL_FAILED"; tail -60 work/apktool.log || true
fi
tail -5 work/apktool.log || true

echo "== jadx decode"
"$JADX" -d work/jadx --no-res --threads-count 4 "$BASE" > work/jadx.log 2>&1 || echo "JADX_NONZERO"
tail -30 work/jadx.log || true
du -sh work/jadx work/apktool 2>/dev/null || true

echo "== libs"
mkdir -p work/libs
if [ -n "$ARM" ]; then
  unzip -q -o "$ARM" 'lib/arm64-v8a/*.so' -d work/arm64
  cp work/arm64/lib/arm64-v8a/*.so work/libs/ 2>/dev/null || true
fi
ls -l work/libs || true

echo "== relatorios"
SRC=work/jadx/sources
{
  echo "run=${GITHUB_RUN_ID:-local} commit=${GITHUB_SHA:-local} date=$(date -u +%FT%TZ)"
  echo "xapk_sha=$XAPK_SHA_NOW expected=$XAPK_SHA256"
  echo "base=$BASE"
  echo "base_sha=$BASE_SHA_NOW expected=$BASE_SHA256"
  echo "arm=$ARM"
  echo "jadx_size=$(du -sb work/jadx 2>/dev/null | cut -f1) apktool_size=$(du -sb work/apktool 2>/dev/null | cut -f1)"
  echo "java=$(java -version 2>&1 | head -1)"
  echo "apktool_asset=$APKTOOL_URL"
  echo "jadx_asset=$JADX_URL"
} > report/00-summary.txt

find "$SRC" -mindepth 1 -maxdepth 2 -type d 2>/dev/null | sed "s|$SRC/||" | sort > report/01-top-packages.txt || true
if [ -d "$SRC/com/anthropic" ]; then
  {
    echo "java_files=$(find "$SRC/com/anthropic" -name '*.java' | wc -l)"
    echo "bytes=$(du -sb "$SRC/com/anthropic" | cut -f1)"
  } > report/02-app-size.txt
  mkdir -p jadx-app/com
  cp -r "$SRC/com/anthropic" jadx-app/com/anthropic
fi

grep -rhoE 'https?://[A-Za-z0-9._~:/?#@!$&*+,;=%-]+' "$SRC" --include='*.java' 2>/dev/null | sed 's/[");,]*$//' | sort -u > report/03-urls-jadx.txt || true
grep -rhoE '"/(api|v1)/[A-Za-z0-9_/{}.%:-]+' "$SRC" --include='*.java' 2>/dev/null | tr -d '"' | sort -u > report/04-paths-jadx.txt || true

grep -rInE 'api\.(anthropic|claude)\.com|api\.claude\.ai|chat_conversations|v1/messages' "$SRC" --include='*.java' 2>/dev/null | sed "s|$SRC/||" > report/05-endpoint-refs.txt || true
grep -rInE 'api\.(anthropic|claude)\.com|api\.claude\.ai|chat_conversations|v1/messages' "$SRC/com/anthropic" --include='*.java' 2>/dev/null | sed "s|$SRC/||" > report/05b-endpoint-refs-app.txt || true

grep -rInE 'CertificatePinner|certificatePinner|TrustManager|X509TrustManager|HostnameVerifier|sslSocketFactory|SSLContext|TrustKit|network_security_config|cleartextTrafficPermitted' "$SRC/com/anthropic" --include='*.java' 2>/dev/null | sed "s|$SRC/||" > report/06-tls-app.txt || true
grep -rInE 'PlayIntegrity|IntegrityManager|StandardIntegrity|SafetyNet|Attestation|AppCheck|FirebaseAppCheck' "$SRC/com/anthropic" --include='*.java' 2>/dev/null | sed "s|$SRC/||" > report/07-integrity-app.txt || true
grep -rIlE 'com/google/android/play/core/integrity|PlayIntegrity' "$SRC" --include='*.java' 2>/dev/null | sed "s|$SRC/||" | head -100 > report/08-integrity-files.txt || true

grep -rInE 'text/event-stream|EventSource|chat_conversations|/completion|append_message|"completion"' "$SRC/com/anthropic" --include='*.java' 2>/dev/null | sed "s|$SRC/||" > report/09-stream-app.txt || true

: > report/10-urls-libs.txt
for f in work/libs/*.so; do
  [ -f "$f" ] || continue
  b=$(basename "$f")
  grep -a -o -E 'https?://[A-Za-z0-9._~:/?#@!$&*+,;=%-]{4,160}' "$f" | sort -u | sed "s|^|$b |" >> report/10-urls-libs.txt || true
done
grep -a -o -E 'api\.anthropic\.com|api\.claude\.ai|claude\.ai|/v1/messages|anthropic-version' work/libs/*.so 2>/dev/null | sed 's|work/libs/||' | sort | uniq -c | sort -rn > report/11-libs-endpoints.txt || true

if [ -d work/apktool ]; then
  cp work/apktool/AndroidManifest.xml report/AndroidManifest.xml 2>/dev/null || true
  find work/apktool/res/xml -name '*.xml' 2>/dev/null | sed 's|work/apktool/||' | head -80 > report/12-xml-res-list.txt || true
  for x in network_security_config data_extraction_rules backup_rules; do
    if [ -f "work/apktool/res/xml/$x.xml" ]; then cp "work/apktool/res/xml/$x.xml" "report/$x.xml"; fi
  done
  grep -nE 'networkSecurityConfig|usesCleartextTraffic|android:debuggable|extractNativeLibs|allowBackup' report/AndroidManifest.xml > report/13-manifest-flags.txt 2>/dev/null || true
  : > report/14-smali-refs.txt
  for pat in api.anthropic.com api.claude.ai chat_conversations CertificatePinner TrustManager; do
    echo "## $pat" >> report/14-smali-refs.txt
    grep -rIl -- "$pat" work/apktool --include='*.smali' 2>/dev/null | sed 's|work/apktool/||' | head -60 >> report/14-smali-refs.txt || true
  done
  for d in work/apktool/smali work/apktool/smali_classes*; do
    [ -d "$d/com/anthropic" ] || continue
    mkdir -p "smali-app/$(basename "$d")/com"
    cp -r "$d/com/anthropic" "smali-app/$(basename "$d")/com/"
  done
fi

echo "== commit"
git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -A report jadx-app smali-app 2>/dev/null || true
if git diff --cached --quiet; then
  echo "nada para commitar"
else
  git commit -m "recon: Claude 1.261211.51 run ${GITHUB_RUN_ID:-local}" || true
  git push || { git pull --rebase --autostash; git push; }
fi
