#!/usr/bin/env bash
# Run the newt64 logic tests: each tests/*.newt with src/logic.ns in front of it.
# newt64 stops silently on an error, so a test passes only if it prints ALL PASSED.
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
NEWT64="${NEWT64:-$HOME/src/NEWT64/build/newt64}"
command -v "$NEWT64" >/dev/null 2>&1 || { echo "newt64 not found: set NEWT64=/path/to/newt64" >&2; exit 2; }
tmp="$(mktemp "${TMPDIR:-/tmp}/proxipia-test.XXXXXX")"
trap 'rm -f "$tmp"' EXIT
status=0
for t in "$here"/tests/*.newt; do
    cat "$here/src/logic.ns" "$t" > "$tmp"
    out="$("$NEWT64" --newton "$tmp" 2>&1 || true)"
    echo "$(basename "$t"): $out"
    case "$out" in *"ALL PASSED"*) ;; *) status=1 ;; esac
done
exit $status
