#!/usr/bin/env bash
# Build a Newton package (.pkg) from an Einstein-Toolkit-style NewtonScript file,
# using the newt64 command-line tool instead of Einstein's Toolkit window.
#
# It does what the Toolkit does when you press Build: load tools/toolkit/prelude.ns
# (Newton 2.1 constants and a default package header), run your script, then write
# the package. Your script sets newt.theForm, kAppName, kAppSymbol and kAppLabel,
# exactly as in the Toolkit's sample scripts.
#
# Usage:  tools/newton-build.sh src/MyApp.ns [out.pkg]
#         NEWT64=/path/to/newt64 tools/newton-build.sh src/MyApp.ns
#
# The package goes next to the script (MyApp.pkg) unless you name another path.
# Toolkit-only functions such as MakeIconFromFile do not exist in plain newt64.
#
# AddStepForm and StepDeclare come from tools/toolkit/toolkit-ext.ns.
set -euo pipefail

if [ $# -lt 1 ]; then
    echo "usage: $0 script.ns [out.pkg]" >&2
    exit 2
fi

here="$(cd "$(dirname "$0")" && pwd)"
src_dir="$(cd "$(dirname "$1")" && pwd)"
src="$src_dir/$(basename "$1")"
out="${2:-${src%.*}.pkg}"
out_dir="$(mkdir -p "$(dirname "$out")" && cd "$(dirname "$out")" && pwd)"
out="$out_dir/$(basename "$out")"

NEWT64="${NEWT64:-newt64}"
if ! command -v "$NEWT64" >/dev/null 2>&1; then
    echo "newt64 not found. Build it (see CLAUDE.md) or set NEWT64=/path/to/newt64" >&2
    exit 2
fi

tmp="$(mktemp "${TMPDIR:-/tmp}/newton-build.XXXXXX")"
trap 'rm -f "$tmp"' EXIT

{
    cat "$here/toolkit/prelude.ns"
    printf '\n'
    cat "$here/toolkit/toolkit-ext.ns"
    printf '\nnewt.pkgPath := "%s";\n' "$out"
    printf 'newt.buildOK := nil;\n'
    printf 'try begin\n#line 0\n'
    cat "$src"
    printf '\n'
    cat "$here/toolkit/epilogue.ns"
} > "$tmp"

# The Toolkit runs scripts from the script's own folder, so relative paths work the same way.
cd "$src_dir"
"$NEWT64" "$tmp"
