#!/usr/bin/env bash
set -euo pipefail
rm -rf work/certs dist
mkdir -p work/certs dist
C=work/certs

openssl genrsa -out "$C/ca.key" 2048 2>/dev/null
openssl req -x509 -new -key "$C/ca.key" -sha256 -days 3650 \
  -subj "/CN=olliE Local MITM CA/O=olliE" \
  -addext "basicConstraints=critical,CA:TRUE,pathlen:0" \
  -addext "keyUsage=critical,keyCertSign,cRLSign" \
  -out "$C/ca.crt"

openssl genrsa -out "$C/server.key" 2048 2>/dev/null
openssl req -new -key "$C/server.key" -subj "/CN=api.anthropic.com" -out "$C/server.csr"
cat > "$C/ext.cnf" <<'EOF'
basicConstraints=CA:FALSE
keyUsage=digitalSignature,keyEncipherment
extendedKeyUsage=serverAuth
subjectAltName=DNS:api.anthropic.com,DNS:api.claude.ai,DNS:claude.ai,DNS:a.claude.ai,DNS:a-api.anthropic.com,DNS:a-cdn.claude.ai,DNS:*.anthropic.com,DNS:*.claude.ai
EOF
openssl x509 -req -in "$C/server.csr" -CA "$C/ca.crt" -CAkey "$C/ca.key" -CAcreateserial \
  -out "$C/server.crt" -days 825 -sha256 -extfile "$C/ext.cnf" 2>/dev/null

HASH=$(openssl x509 -in "$C/ca.crt" -subject_hash_old -noout)
echo "CA hash old: $HASH"

( cd mitm && CGO_ENABLED=0 GOOS=linux GOARCH=arm64 go build -trimpath -ldflags="-s -w" -o ../dist/mitm_observer . )
cp "$C/ca.crt" dist/ca.crt
cp "$C/ca.crt" "dist/ca-${HASH}.0"
cp "$C/server.crt" dist/server.crt
cp "$C/server.key" dist/server.key
echo "$HASH" > dist/CA_HASH.txt
echo "0" > dist/CA_INDEX.txt
openssl x509 -in dist/ca.crt -noout -fingerprint -sha256 >> dist/CA_HASH.txt
sha256sum dist/* > dist/SHA256SUMS
ls -l dist
file dist/mitm_observer

git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add dist
if git diff --cached --quiet; then
  echo "dist unchanged"
else
  git commit -m "mitm: observer arm64 + CA/cert (CI)"
  git push
fi
