#!/usr/bin/env bash
# Build the Proxipia Newton package: joins src/logic.ns, src/native.ns, src/mascot.ns and src/app.ns into
# build/Proxipia.ns (which Einstein's Toolkit can also open), then makes build/Proxipia.pkg
# with the shared package builder.
# Usage: newton/build.sh [out.pkg]
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
. "$here/../bin/newton-dev.sh"
mkdir -p "$here/build"
{
    cat "$here/src/logic.ns" "$here/src/native.ns" "$here/src/mascot.ns" "$here/src/app.ns"
    # The icon in Extras, drawn in text.
    "$NEWTON_DEV/tools/newton-icon.py" "$here/src/icon.txt"
} > "$here/build/Proxipia.ns"
"$NEWTON_DEV/tools/newton-build.sh" "$here/build/Proxipia.ns" "${1:-$here/build/Proxipia.pkg}"
