#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ERRORS=0
fail() { printf 'ERROR: %s\n' "$1" >&2; ERRORS=$((ERRORS + 1)); }

# Check no committed APKs or .idea
if [ -d "$ROOT_DIR/.idea" ]; then
  fail ".idea/ must not exist in repository"
fi
while IFS= read -r -d '' apk; do
  fail "Committed APK found: ${apk#"$ROOT_DIR"/}"
done < <(find "$ROOT_DIR" -name '*.apk' -print0)

# Validate scripts
for script in "$ROOT_DIR"/scripts/*.sh; do
  [ -x "$script" ] || fail "${script#"$ROOT_DIR"/} is not executable"
  bash -n "$script" || fail "${script#"$ROOT_DIR"/} failed bash -n"
done

# Validate docs frontmatter
REQUIRED_KEYS=(title description status owner updated tags source_of_truth_for)
for doc in "$ROOT_DIR"/docs/*.md; do
  rel="${doc#"$ROOT_DIR"/}"
  [ "$(head -n 1 "$doc")" = "---" ] || { fail "$rel missing YAML frontmatter"; continue; }
  fm="$(awk 'NR==1{next} /^---$/{exit} {print}' "$doc")"
  for key in "${REQUIRED_KEYS[@]}"; do
    printf '%s\n' "$fm" | grep -qE "^${key}:[[:space:]]*.+" || fail "$rel missing key: $key"
  done
done

# Validate AndroidManifest.xml is well-formed XML
python3 - "$ROOT_DIR/app/src/main/AndroidManifest.xml" <<'PY'
import sys, xml.etree.ElementTree as ET
ET.parse(sys.argv[1])
PY

[ "$ERRORS" -eq 0 ] || exit 1
printf 'OK: verified authentica layout, docs, scripts, and AndroidManifest.xml.\n'
