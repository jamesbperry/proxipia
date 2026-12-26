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

Targets Newton OS 2.1 on a MessagePad 2100 with Newton Internet Enabler. For any NewtonScript
work, use the `newtonscript` skill (`.claude/skills/newtonscript/`): a language cheat sheet and
Apple's manuals split by chapter, including the Internet Enabler guides in `references/nie/`.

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
- `newton/native/sha1.c`, `newton/src/native.ns`: SHA-1's block function as machine code
  (big-endian ARMv4), which the package carries as a function object of class
  `BinCFunction` in `ProxLogic.nativeSha1`. `tools/native-build.sh` compiles the C with
  clang and writes `native.ns`; run it after changing the C. `logic.ns` uses the machine
  code when the slot is there (`Sha1Blocks`) and its own NewtonScript otherwise, which is
  what newt64 tests. The code must stand alone (no calls out, no data outside the
  function, no `BX`): `tools/native-blob.py` refuses anything else. It gets each
  argument as a pointer to a pointer to the Ref and reads objects by their headers, as
  the comments in `sha1.c` say; that layout is from Apple's `objects.h`, not from the
  manuals in the skill.
- `newton/native/x25519.c`: X25519 for pairing, built the same way into
  `ProxLogic.nativeX25519(out, number, point)` (three 32-byte binary objects). There is no
  NewtonScript version: without the slot the app offers no Pair button. It uses 13-bit
  limbs so that every product fits the plain 32-bit multiply: Einstein does not run the
  long multiplies (UMULL and its kin), which a StrongARM has, and `native-blob.py` refuses
  them. The compiler also makes one out of a loop whose turns it can count by dividing, so
  a refusal there means rewriting the loop. `native-blob.py` fills in calls between
  functions of the same file; anything else that needs relocating it still refuses.
- `newton/tests/*.newt`: newt64 tests for `logic.ns`. `newton/tests/native-check.ns` and
  `native-check-x25519.ns` are run on the Newton by `test-emulator.sh`: the first checks
  the SHA-1 machine code against the NewtonScript, the second X25519 against RFC 7748.
  Each is one line sent through `bin/newton ns`, which takes about 2000 characters at
  most: a longer one fails there as a syntax error (-48601), and crashes newt64.
- `tools/newton-build.sh`, `tools/toolkit/`: package builder (prelude, `AddStepForm` and
  `StepDeclare`, epilogue).

### Commands

- `newton/test.sh`: runs the logic tests. newt64 stops silently on an error and still exits 0,
  so a test passes only if it prints `ALL PASSED`.
- `newton/build.sh`: joins `logic.ns`, `native.ns`, `mascot.ns` and `app.ns` into `newton/build/Proxipia.ns` and writes
  `newton/build/Proxipia.pkg`.
- The local newt64 is patched (`src/newt_core/NewtBC.c`, `NBCGenCodeEnv`): upstream emits
  pop-handlers as `07 00 01`, and Newton OS only accepts `07 00 07`, so every
  `try ... onexception` failed on the Newton with -48805 (unknown bytecode). A fresh clone
  needs the same one-line fix. -48805 is missing from Apple's error table.
- A second local newt64 patch (`NBCGenIfThenElse`, same file): upstream compiles an `if`
  without an `else`, where its value is used (last expression of a method, right side of
  `:=`), to push nothing when the condition is false. newt64 tolerates that; the Newton
  reports `evt.ex.abt.bus` a little later. `build.sh` refuses to build without both patches.
- Still unpatched: a bare `return;` and an empty function body also return with nothing on
  the stack. Write `return nil;` and give every function a value.
- Top-level `name := value` variables (such as `kAppSymbol`) exist only during the build.
  Code that runs on the Newton must use `constant` or a literal, or it fails with -48807.
- `vfPen(n)`, `vfInset(n)` and the other functions in `prelude.ns` also exist only during the
  build: fine in a template's slot value, an undefined function (-48808) inside a method.
- `<<` and `>>` compile to calls of `shiftLeft` and `shiftRight`, which a Newton does not
  have (-48808). newt64 also does not fold a constant's expression, so a `constant` defined
  with a shift failed wherever a method used it: `vVisible` in the page's divider did. The
  shift-defined constants in `tools/toolkit/prelude.ns` are now written as numbers; never use
  a shift in code for the Newton (multiply or `div` instead).
- Known and not understood: the same source can fail in Einstein depending on where
  newt64 happens to put things in the package. With a function's literals lying across a
  4 KB boundary of the package file (seen with `Layout`'s, the fourth literal first on
  the new page), the first page shown after opening failed with -48411 ("expected a
  function", the value a view) in `ShowReply` at "page laid out". Later calls worked, and
  the literals read back right. Moving everything by 40 bytes cured it; the same crossing
  one page later failed again, and with the sixth literal first on the page it worked.
  Whether a MessagePad does the same is not known. If a build fails oddly in Einstein and
  the source looks right, add a few bytes anywhere in the source and try again before
  hunting further.
- `newton/tests/probe.ns` is a probe app for the Newton or Einstein: it runs small pieces of
  code and lists which fail there. Build it like `build.sh` does, with `logic.ns` in front.
- newt64 is at `~/src/NEWT64/build/newt64` (both scripts default to it; override with `NEWT64`).
- In newt64, `P(x)` prints any object and `Print(x)` prints a string. `"\n"` is 10 there and 13
  on a Newton. `ReadPkg(LoadBinary(path))` reads a built package back; it shows negative
  integers as large positive ones.

### What can be checked here, and what needs a Newton

- newt64 runs the language only. The build runs the top level of the script, so it catches
  syntax errors and unknown names in templates; code inside methods is only compiled.
- The app runs in Einstein, and you can run it yourself: `bin/newton` drives a headless
  Einstein with a Newton of its own (`start`, `app` to build, reinstall and open, `open`,
  `go URL`, `tap`, `drag`, `ns 'CODE'`, `wait`, `shot FILE.png`, `sheet`, then Read the
  PNG; `rotate landscape|portrait` and `buttons left|right` for the turned screen, which
  the bar's buttons follow through `ReorientToScreen` and `logic:ButtonBar`). After changing the app, check it there before reporting. Use `open`, `close` and
  `go`, not `ns` calls of the app's methods: they handle the Internet Enabler's Connect
  slip, which comes up at every open, and they fail aloud. `tools/einstein-headless.md` has
  the build, the screen positions and the traps. The proxy must be running at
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

- Before using a Newton proto, function, method or special slot, find its entry in the
  *Newton Programmer's Reference* (`references/npr/`) or the Internet Enabler guide
  (`references/nie/nie-2.0/`); do not rely on memory. If no book has it, say it is unverified.
- Keep logic in `logic.ns` with a test; keep view templates thin.
- Never use desktop-only functions in code that runs on the Newton (newt64's file I/O,
  `MakeBinaryFromHex`, `MakePkg`, `SaveBinary`, `MakeNSOF`, `MakeIconFromFile`).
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
