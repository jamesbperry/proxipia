#!/usr/bin/env python3
"""The key presses for a text, for bin/newton type: one line a character, the Newton key
code and 1 if Shift is held. The layout is the US keyboard's; position in each string is
the key code, and ~ marks a code that is not a character key."""
import sys

PLAIN = "asdfhgzxcv~bqweryt123465=97-80]ou[ip~lj'k;\\,/nm.~ `"
SHIFT = 'ASDFHGZXCV~BQWERYT!@#$^%+(&_*)}OU{IP~LJ"K:|<?NM>~~'
TILDE = 50  # the ` key, with Shift

for ch in sys.argv[1]:
    if ch == "~":
        print(TILDE, 1)
    elif ch in PLAIN:
        print(PLAIN.index(ch), 0)
    elif ch in SHIFT:
        print(SHIFT.index(ch), 1)
    else:
        sys.exit(f'bin/newton type has no key for "{ch}".')
