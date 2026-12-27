# Finds the shared Newton tools and sets NEWTON_DEV to their folder. Source this.
# They are expected beside this project; set NEWTON_DEV if they are somewhere else.
NEWTON_DEV="${NEWTON_DEV:-$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)/optickit}"
if [ ! -x "$NEWTON_DEV/bin/newton" ]; then
    echo "The Newton tools are not at $NEWTON_DEV. Get them with:" >&2
    echo "    git clone https://github.com/jamesbperry/optickit.git \"$NEWTON_DEV\"" >&2
    echo "or set NEWTON_DEV to where they are." >&2
    exit 1
fi
export NEWTON_DEV
