#!/usr/bin/env bash
# Checks, on the headless Newton, that bin/newton can still open Proxipia and load a page,
# and that its shortcuts end where a person's pen and keyboard end.
# It needs the headless emulator (docs/einstein-headless.md in optickit), the proxy running on this Mac
# and the network. It starts the Newton if it is not running and leaves it as it found it.
#
#   1. Opened with nothing done about it, the app is stopped by the Internet Enabler's
#      Connect slip. If this fails, the slip has moved or changed (or no longer comes up) and
#      tools/ref/connect-slip.png there no longer says anything: the later steps would
#      then pass without bin/newton open having been tested.
#   2. bin/newton open leaves no Connect slip and no card slip on screen.
#   3. bin/newton go then loads a page: example.com's first line is on screen.
#   4. All of that holds a second time, after close and open (the slip comes back each time).
#   5. bin/newton close, with the Connect slip still up, leaves no slip behind, and the app
#      opens and loads a page after it.
#   6. The shortcuts against the real thing. bin/newton open, go and close call the app's
#      methods; a person taps Extras and the icon, writes in the address editor and taps Go,
#      and taps the close box. Each pair must leave the same screen.
#   7. Known to fail, so not run: see the note at it. NEWTON_KNOWN_FAILURES=1 runs it.
#   8. The machine code for SHA-1 in the package (src/native.ns) gives what the NewtonScript
#      version gives, and refuses arguments it should not take (tests/native-check.ns).
#   9. The machine code for X25519, which pairing uses, gives the values in RFC 7748 and
#      refuses arguments it should not take (tests/native-check-x25519.ns).
# Prints ALL PASSED, or what failed and the screenshot to look at.
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
. "$here/../bin/newton-dev.sh"
n="$here/../bin/newton"; png="$NEWTON_DEV/tools/newton_png.py"
work="$(mktemp -d)"; failed=0
was_running=0; "$n" status | grep -q '^Running' && was_running=1

# A reference picture: Proxipia's own, or a system slip from the shared tools.
ref() { if [ -f "$here/ref/$1" ]; then echo "$here/ref/$1"; else echo "$NEWTON_DEV/tools/ref/$1"; fi; }

pass() { echo "ok    $1"; }
fail() { echo "FAIL  $1"; failed=1; }

check() { # check NAME yes|no REF X Y: is that reference on the screen?
    "$n" shot "$work/$1.png" > /dev/null
    if "$png" match "$work/$1.png" "$(ref "$3")" "$4" "$5"; then got=yes; else got=no; fi
    if [ "$got" = "$2" ]; then pass "$1"; else fail "$1 (see $work/$1.png)"; fi
}

same() { # same NAME A B X Y W H: do two saved screens agree there?
    if "$png" same "$work/$2.png" "$work/$3.png" "$4" "$5" "$6" "$7"; then pass "$1"; else
        "$n" sheet "$work/$1.png" "$work/$2.png" "$work/$3.png"
        fail "$1 (the two side by side: $work/$1.png)"
    fi
}

# A page with pictures can hold still between two of them: wait, and wait again.
rest() { sleep 4; "$n" wait 60; sleep 3; "$n" wait 30; }
keep() { "$n" shot "$work/$1.png" > /dev/null; }
slip_up() { "$n" shot "$work/.slip.png" > /dev/null; "$png" match "$work/.slip.png" "$(ref connect-slip.png)" 80 195; }

# What a person does, with the pen and a keyboard and nothing else.
pen_open() {
    "$n" tap 20 455; sleep 3            # Extras
    "$n" tap 225 295                    # Proxipia's icon
    local i=0; until slip_up; do i=$((i + 1)); [ $i -gt 20 ] && return 1; sleep 0.5; done
    "$n" tap 217 279                    # Connect
    i=0; while slip_up; do i=$((i + 1)); [ $i -gt 60 ] && return 1; sleep 0.5; done
}
pen_go() {
    "$n" tap 160 29; sleep 2            # the address bar opens its editor
    "$n" tap 72 79; sleep 1             # Clear
    "$n" type "$1"
    "$n" tap 30 79                      # Go
}
pen_close() { "$n" tap 308 424; sleep 3; }

"$n" start > /dev/null || { echo "FAIL  the headless Newton did not start"; exit 1; }
"$n" close

"$n" ns 'GetRoot().|Proxipia:TRH|:Open()'; sleep 6
check "1-plain-open-shows-the-connect-slip" yes connect-slip.png 80 195
"$n" close 2> /dev/null

for round in first second; do
    "$n" open || fail "$round: bin/newton open"
    check "2-$round-open-leaves-no-connect-slip" no connect-slip.png 80 195
    check "2-$round-open-leaves-no-card-slip" no card-slip-title.png 105 73
    rest; keep "shortcut-open"
    "$n" go https://example.com/ || fail "$round: bin/newton go"
    check "3-$round-page-loaded" yes example-heading.png 6 62
    rest; keep "shortcut-go"
    "$n" close; keep "shortcut-close"
done

"$n" ns 'GetRoot().|Proxipia:TRH|:Open()'; sleep 6
"$n" close 2> /dev/null
check "5-close-leaves-no-connect-slip" no connect-slip.png 80 195
"$n" open || fail "open after a close with the slip up"
"$n" go https://example.com/ || fail "go after a close with the slip up"
check "5-page-loaded-after-it" yes example-heading.png 6 62
"$n" close

pen_open || fail "6: opening with the pen (Extras, icon, Connect)"
rest; keep "pen-open"
same "6-open-by-pen-ends-as-bin-newton-open" pen-open shortcut-open 0 0 320 480
pen_go https://example.com/
rest; keep "pen-go"
same "6-go-by-pen-and-keys-ends-as-bin-newton-go" pen-go shortcut-go 0 0 320 480
pen_close; keep "pen-close"
# Under the app is the Notepad, with a clock in its top line: compare below that.
same "6-close-by-pen-ends-as-bin-newton-close" pen-close shortcut-close 0 20 320 460

# Known app bug: closing Proxipia while the Connect slip is up leaves the slip on screen,
# and it answers "Not connected." into the next opening. bin/newton close hides this by
# putting the slip away first. Not run until the app is fixed (ViewQuitScript).
if [ "${NEWTON_KNOWN_FAILURES:-}" = 1 ]; then
    "$n" tap 20 455; sleep 3; "$n" tap 225 295; sleep 6
    pen_close
    check "7-close-box-with-the-slip-up-leaves-no-slip" no connect-slip.png 80 195
    "$n" close 2> /dev/null
else
    echo "skip  7-close-box-with-the-slip-up-leaves-no-slip (known app bug; NEWTON_KNOWN_FAILURES=1 runs it)"
fi

"$n" ns "$(cat "$here/tests/native-check.ns")"; sleep 15
check "8-machine-code-sha1-agrees-with-newtonscript" yes native-sha1-agrees.png 70 169
"$n" tap 246 275; sleep 1               # the alert's close box

"$n" ns "$(cat "$here/tests/native-check-x25519.ns")"; sleep 12
check "9-machine-code-x25519-gives-the-rfc-values" yes native-x25519-agrees.png 70 169
"$n" tap 246 275; sleep 1

[ $was_running = 1 ] || "$n" stop > /dev/null
if [ $failed = 0 ]; then rm -rf "$work"; echo "ALL PASSED"; else echo "FAILED"; exit 1; fi
