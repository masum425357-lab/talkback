#!/usr/bin/env bash
set -uo pipefail

STATE="${1:-running}"
STEP="${2:-unknown}"
DETAIL="${3:-}"

APK=""
if [ "$STATE" = "succeeded" ]; then
  APK=$(find . -name '*.apk' -type f | head -n 1 || true)
fi

{
  echo '# Build status'
  echo ''
  echo '| Field | Value |'
  echo '|---|---|'
  echo "| State | $STATE |"
  echo "| Current step | $STEP |"
  echo "| Commit | \`${GITHUB_SHA:-unknown}\` |"
  echo "| Ref | \`${GITHUB_REF_NAME:-main}\` |"
  echo "| Updated (UTC) | $(date -u +%Y-%m-%dT%H:%M:%SZ) |"
  if [ -n "$APK" ]; then
    echo "| APK | \`$APK\` |"
  fi
  echo "| Run | https://github.com/${GITHUB_REPOSITORY:-masum425357-lab/talkback}/actions/runs/${GITHUB_RUN_ID:-unknown} |"
  echo ''
  echo '## What is happening'
  echo "$DETAIL"
  if [ -f build.log ]; then
    echo ''
    echo '## Build log tail (last 120 lines)'
    echo '```text'
    tail -n 120 build.log 2>/dev/null || true
    echo '```'
  fi
} > build-status.md

git config user.name 'github-actions[bot]'
git config user.email '41898282+github-actions[bot]@users.noreply.github.com'
git add build-status.md
if git diff --cached --quiet; then
  exit 0
fi
git commit -m "Build status: $STATE - $STEP [skip ci]" >/dev/null 2>&1 || true

BRANCH="${GITHUB_REF_NAME:-main}"
for i in 1 2 3; do
  if git pull --rebase --autostash origin "$BRANCH" >/dev/null 2>&1 && git push origin "HEAD:$BRANCH" >/dev/null 2>&1; then
    exit 0
  fi
  sleep 5
done
exit 0
