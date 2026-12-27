#!/usr/bin/env bash
# Compile native/sha1.c and native/x25519.c for the Newton's processor and write the machine
# code into src/native.ns, as function objects the package carries. Run it after changing
# anything in newton/native; native.ns is kept in the repository, so building the package
# needs no C compiler.
#
# Needs a clang that can make big-endian ARMv4 code (Apple's can) and python3.
# Usage: newton/native-build.sh        CLANG=/path/to/clang to use another compiler
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
. "$here/../bin/newton-dev.sh"
native="$here/native"
out="$here/src/native.ns"
compile="$NEWTON_DEV/tools/native-compile.sh"
tmp="$(mktemp -d "${TMPDIR:-/tmp}/proxipia-native.XXXXXX")"
trap 'rm -rf "$tmp"' EXIT

# The same C on this machine first, against known values.
for name in sha1 x25519; do
    "${CLANG:-clang}" -O2 -Wall -Wextra -o "$tmp/host-test" "$native/${name}_test.c"
    result="$("$tmp/host-test")"
    echo "${name}_test: $result"
    case "$result" in *"ALL PASSED"*) ;; *) exit 1 ;; esac
done

# SHA-1 runs on every reply, so it is built for speed; X25519 runs twice in a pairing and
# is built small (a quarter of the size).
"$compile" "$native/sha1.c" Sha1Blocks 4 ProxLogic.nativeSha1 -O2 > "$tmp/native.ns"
"$compile" "$native/x25519.c" X25519 3 ProxLogic.nativeX25519 -Os >> "$tmp/native.ns"
mv "$tmp/native.ns" "$out"
echo "Wrote $out"
