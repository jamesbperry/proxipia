#!/usr/bin/env bash
# Compile newton/native/sha1.c and x25519.c for the Newton's processor and write the machine code into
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
for name in sha1 x25519; do
    "$CLANG" -O2 -Wall -Wextra -o "$tmp/host-test" "$native/${name}_test.c"
    result="$("$tmp/host-test")"
    echo "${name}_test: $result"
    case "$result" in *"ALL PASSED"*) ;; *) exit 1 ;; esac
done

# For the Newton: a StrongARM, which is ARMv4 with the high byte first. Nothing may be
# called from outside the file, so the compiler is told there is no library to lean on.
# SHA-1 runs on every reply, so it is built for speed; X25519 runs twice in a pairing and
# is built small (a quarter of the size).
for name in sha1 x25519; do
    if [ "$name" = sha1 ]; then level=-O2; else level=-Os; fi
    "$CLANG" --target=armebv4-none-eabi -mcpu=strongarm "$level" -Wall -Wextra \
        -ffreestanding -fno-builtin -fno-jump-tables -fno-unwind-tables -fno-asynchronous-unwind-tables \
        -c "$native/$name.c" -o "$tmp/$name.o"
done

python3 "$here/native-blob.py" "$tmp/sha1.o" Sha1Blocks 4 nativeSha1 > "$tmp/native.ns"
python3 "$here/native-blob.py" "$tmp/x25519.o" X25519 3 nativeX25519 >> "$tmp/native.ns"
mv "$tmp/native.ns" "$out"
echo "Wrote $out"
