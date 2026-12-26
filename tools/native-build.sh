#!/usr/bin/env bash
# Compile newton/native/sha1.c for the Newton's processor and write the machine code into
# newton/src/native.ns, as a function object the package carries. Run it after changing
# anything in newton/native; native.ns is kept in the repository, so building the package
# needs no C compiler.
#
# Needs a clang that can make big-endian ARMv4 code (Apple's can) and python3.
# Usage: tools/native-build.sh        CLANG=/path/to/clang to use another compiler
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
native="$here/../newton/native"
out="$here/../newton/src/native.ns"
CLANG="${CLANG:-clang}"
tmp="$(mktemp -d "${TMPDIR:-/tmp}/proxipia-native.XXXXXX")"
trap 'rm -rf "$tmp"' EXIT

# The same C on this machine first, against known values.
"$CLANG" -O2 -Wall -Wextra -o "$tmp/host-test" "$native/sha1_test.c"
result="$("$tmp/host-test")"
echo "sha1_test: $result"
case "$result" in *"ALL PASSED"*) ;; *) exit 1 ;; esac

# For the Newton: a StrongARM, which is ARMv4 with the high byte first. Nothing may be
# called from outside the file, so the compiler is told there is no library to lean on.
"$CLANG" --target=armebv4-none-eabi -mcpu=strongarm -O2 -Wall -Wextra \
    -ffreestanding -fno-builtin -fno-jump-tables -fno-unwind-tables -fno-asynchronous-unwind-tables \
    -c "$native/sha1.c" -o "$tmp/sha1.o"

python3 "$here/native-blob.py" "$tmp/sha1.o" Sha1Blocks 4 nativeSha1 > "$tmp/native.ns"
mv "$tmp/native.ns" "$out"
echo "Wrote $out"
