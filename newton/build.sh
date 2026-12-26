#!/usr/bin/env bash
# Build the Proxipia Newton package: joins src/logic.ns, src/native.ns, src/mascot.ns and src/app.ns into
# build/Proxipia.ns (which Einstein's Toolkit can also open), then makes build/Proxipia.pkg.
# Usage: newton/build.sh [out.pkg]
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
export NEWT64="${NEWT64:-$HOME/src/NEWT64/build/newt64}"
mkdir -p "$here/build"
# Newton OS only accepts pop-handlers as 07 00 07; an unpatched newt64 emits 07 00 01, and
# every try block then fails on the Newton with -48805. See CLAUDE.md.
# The output is kept in a variable: piped straight into grep -q, newt64 can be cut off
# when grep stops reading early, which pipefail then counts as a failure.
probe="$("$NEWT64" -b -e 'try nil onexception |evt.ex| do nil' 2>&1 || true)"
case "$probe" in *"07 0007"*) fixed=1 ;; *) fixed=0 ;; esac
if [ "$fixed" != 1 ]; then
    echo "This newt64 lacks the pop-handlers fix; packages it builds fail on a Newton." >&2
    exit 1
fi
# The same newt64 must also give an if without an else the value nil when its condition is
# false; upstream leaves the stack empty there, which is a bus error on the Newton.
probe="$("$NEWT64" -b -e 'f := func(i) if i then 3' 2>&1 || true)"
case "$probe" in *"// NIL"*) ;; *)
    echo "This newt64 lacks the if-without-else fix; packages it builds fail on a Newton." >&2
    exit 1 ;;
esac
cat "$here/src/logic.ns" "$here/src/native.ns" "$here/src/mascot.ns" "$here/src/app.ns" > "$here/build/Proxipia.ns"
pkg="${1:-$here/build/Proxipia.pkg}"
out="$("$here/../tools/newton-build.sh" "$here/build/Proxipia.ns" "$pkg" 2>&1 || true)"
echo "$out"
case "$out" in *"Wrote package"*) ;; *) echo "Build failed." >&2; exit 1 ;; esac
