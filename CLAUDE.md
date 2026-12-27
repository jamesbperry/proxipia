# Proxipia

A rendering proxy (Kotlin, `proxy/`), a Mac test window (`simulator/`), and a native Newton
browser app (`newton/`). See `README.md` for what each does and how to run it.

- Don't push unless told to. Commit only when asked.
- Proxy: `./gradlew build` builds and runs the tests. `bin/proxy` with no options serves
  the network and requires the key (made at the first start); `--local` is this machine
  with no key, `--unsecure` the network with no key. `--pair` makes a new key and gives it to a Newton
  that asks for it (`Pairing.kt`), once the code the Newton shows is typed at the proxy. `--development` opens the local web
  port that `bin/site-*` and the simulator need.

## Site scripts

`sites/*.js` lay particular sites out by hand for the Newton (`SiteScripts.kt`,
`SITE_HELPERS` in `Renderer.kt`). To make a site read better, or fix one that has gone
plain, use the `site-script` skill: it decides first between nothing, a clean-up rule and a
script. Tools: `bin/site-snap` (one page load: outline, warnings, missing text, pictures;
`quick`, `script=FILE` for a draft outside `sites/`, `rule=` to try a rule), `bin/site-probe`,
`bin/site-missing`, `bin/site-check` (every script's `@sample` pages). `SiteCheck.kt` makes
the outline, warnings and missing list. Scripts are read afresh per page (a change to the
helpers needs a rebuild and restart, then `bin/site-check`). A script's `@sample`, `@takes`
and `@leaves` lines are checked by `theScriptsInTheProjectTakeThePagesTheyAreFor`
(`NsofTest.kt`). A block's `f` slot (serif) and `a` slot (centred) in the wire format come
from site scripts.

## Newton app in NewtonScript

Targets Newton OS 2.1 on a MessagePad 2100 with Newton Internet Enabler.

The tools and the general knowledge are shared between Newton projects, in the
`optickit` repository, expected beside this one (`NEWTON_DEV` names it if not;
`bin/newton-dev.sh` finds it). For any NewtonScript work use its `newtonscript` skill: read
`language.md` and `toolchain.md` (what compiles and then fails on a Newton, newt64's
differences, machine code in packages) before writing code. Paths like `references/npr/` below
are inside that skill. Anything learned that is not about Proxipia belongs there, not here.

### Layout

- `newton/src/logic.ns`: everything with no views and no Newton OS calls, as one frame
  (`ProxLogic`). Uses only what both newt64 and a Newton have: no `NumberStr`, `Min`,
  `StringToNumber`, and `StrLen` in place of `Length` for strings.
- `newton/src/app.ns`: views and networking, in Einstein Toolkit format.
- `newton/src/mascot.ns`: the waiting mascot as a 16-gray bitmap, written by
  `bin/proxy --write-mascot` from `Mascot.kt`. While a page loads the app dims what is on
  screen (`Dim`, `DrawDim`: a pattern filled in `modeBic` from the app's own view, over the
  page view) and, when the load came from the address editor or the app opening, draws the
  mascot over it.
- `newton/native/sha1.c`, `newton/src/native.ns`: SHA-1's block function as machine code,
  which the package carries in `ProxLogic.nativeSha1`. `newton/native-build.sh` compiles the
  C and writes `native.ns`; run it after changing the C. `logic.ns` uses the machine
  code when the slot is there (`Sha1Blocks`) and its own NewtonScript otherwise, which is
  what newt64 tests.
- `newton/native/x25519.c`: X25519 for pairing, built the same way into
  `ProxLogic.nativeX25519(out, number, point)` (three 32-byte binary objects). There is no
  NewtonScript version: without the slot the app offers no Pair button. It uses 13-bit
  limbs so that every product fits the plain 32-bit multiply, since Einstein does not run
  the long ones.
- `newton/tests/*.newt`: newt64 tests for `logic.ns`. `newton/tests/native-check.ns` and
  `native-check-x25519.ns` are run on the Newton by `test-emulator.sh`: the first checks
  the SHA-1 machine code against the NewtonScript, the second X25519 against RFC 7748.
  Each is one line sent through `bin/newton ns`, which takes about 2000 characters at
  most: a longer one fails there as a syntax error (-48601), and crashes newt64.
- `newton/src/icon.png`: the icon in Extras (black, white, transparent); `build.sh` converts it.
- `newton/newton.sh`: tells the shared `bin/newton` about this app and adds `go`. `newton/ref/`
  has the pictures it and the emulator tests look for. A command that only makes sense for
  Proxipia goes here (`cmd_NAME`); one any app could use goes in `optickit`.

### Commands

- `newton/test.sh`: runs the logic tests. newt64 stops silently on an error and still exits 0,
  so a test passes only if it prints `ALL PASSED`.
- `newton/build.sh`: joins `logic.ns`, `native.ns`, `mascot.ns` and `app.ns` into `newton/build/Proxipia.ns` and writes
  `newton/build/Proxipia.pkg`.
- `newton/tests/probe.ns` is a probe app for the Newton or Einstein: it runs small pieces of
  code and lists which fail there. Build it like `build.sh` does, with `logic.ns` in front.
- newt64 is at `~/src/NEWT64/build/newt64` (the scripts default to it; override with `NEWT64`).

### What can be checked here, and what needs a Newton

- The app runs in Einstein, and you can run it yourself: `bin/newton` drives a headless
  Einstein with a Newton of its own (`start`, `app` to build, reinstall and open, `open`,
  `go URL`, `tap`, `drag`, `ns 'CODE'`, `wait`, `shot FILE.png`, `sheet`, then Read the
  PNG; `rotate landscape|portrait` and `buttons left|right` for the turned screen, which
  the bar's buttons follow through `ReorientToScreen` and `logic:ButtonBar`). After changing the app, check it there before reporting. Use `open`, `close` and
  `go`, not `ns` calls of the app's methods: they handle the Internet Enabler's Connect
  slip, which comes up at every open, and they fail aloud. `newton/EMULATOR.md` has
  the screen positions and the traps. The proxy must be running at
  127.0.0.1:5450.
- `newton/test-emulator.sh` checks opening and loading on that Newton, and that `open`,
  `go` and `close` end where the pen and keyboard do (`ALL PASSED`); run it after changing
  `bin/newton` or how the app connects, opens or closes. A new shortcut in `bin/newton`
  that stands in for something a person does needs a check there against the real input.
  Its one skipped check is a known app bug (a Connect slip outlives the app). `docs/demo/README.md` says how
  the demo pages are made.
- The user's own Einstein window (`~/Applications/Einstein.app`, ROM at
  `~/Newton/Einstein/717006`) is separate and only they can operate it; packages for them
  to install go in `~/Newton`. Look up error numbers in the skill's `errors.md` and
  `references/nie/nie-2.0/03-ref-constants-errors.md`.
- Pictures of the Advanced slip (Menu > Settings > Advanced) show the proxy's key: blank it out in anything meant to be shared.

### Rules

- Keep logic in `logic.ns` with a test; keep view templates thin.
- Developer signature: `TRH`. The app symbol is `'|Proxipia:TRH|`.

### The wire format

The app talks to the proxy's Newton port (default 5450), not to the web port. One text line
per request (`go PART TEXT`, `edit PART URL`, `img WIDTH URL`, or `img WIDTH,GAMMA URL` with
the gamma from the app's Prefs in tenths, 10 to 20); the reply is a decimal byte
count as eight ASCII digits, then that many bytes of Newton Streamed Object Format (the app
reads both by byte count; a text-line read of the length lost the bytes behind it). Part 0
asks for a page afresh: if a photograph comes early, the reply is the page's opening alone
(`part: 0`, the blocks up to that photograph; `NewtonPage.leadFrame`), the app fetches its
pictures and then asks for part 1, which comes from the same reading of the page and
begins with the same blocks (`Continue`, `ShowRest`, `KeepPictures`). Any other request
for part 1 reads the page again. The reply
goes out 2048 bytes at a time and the app sends a `+` line for each further piece: sent
whole, a 43 KB picture stalled just short of its end in Einstein. With a key (`SharedKey.kt`,
`~/.proxipia/key`) the app first sends `hello NONCE` and reads 56 bytes (the proxy's nonce
as 16 hex digits and a 40-digit HMAC-SHA1 tag), then sends `auth TAG REQUEST`; the hash is
written out in `logic.ns` (`Sha1`, `Hmac`, `Tag`), and the tests on both sides use the same
known values. The reply to an `auth` request has a 40-digit tag between its length and its
bytes (`SharedKey.replyTag`, `ReplyTag` in `logic.ns`): HMAC-SHA1 over the bytes, then
`reply`, both nonces, the length as eight digits and the request. The app checks it in
`GotAll` before it unflattens anything, which is the work the machine code is for. A
refusal is tagged too. App and proxy must change together when this does. The app's nonce
(`logic:Nonce`) starts with a count of the app's openings, kept in Prefs (`opens`) and
saved once per opening, and a count of requests since, so it never repeats.
Pairing is two more lines, taken without a key while the proxy is in pair mode
(`PairMath` and `Pairing` in `Pairing.kt`; `PairCommit`, `PairCode`, `PairOpen` in
`logic.ns`; the same known values in both sides' tests): `pair1 COMMIT`, a SHA-1 that
fixes the Newton's X25519 public value without showing it, answered by the proxy's public
value as 64 hex digits (zeros when it is not pairing); then `pair2 PUBLIC`, answered, once
the six-digit code both sides work out from the two values has been typed at the proxy,
by 121 characters: `K`, the key (40 characters, spaces after it) XORed with HMAC-SHA1
under the shared secret as 80 hex digits, and a 40-digit tag over those; or `N` and
zeros. The Newton's secret number comes from pen positions and their times in the Pair
slip's box (`Scribble`, `PoolAdd`, `PoolSecret`), since `Random` starts from the clock. newt64 has no `Bxor` (a Newton does), so the tests define one. The frames
are built in `NewtonPage.kt` and `Images.toNewtonBitmap` (a table is block kind 9 with `n`
columns, `w` column shares and `r` rows of cell blocks); block kinds and style bits there
must match the constants at the top of `logic.ns`.
