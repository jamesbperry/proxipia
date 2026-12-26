# Driving a Newton from the command line

`bin/newton` runs the Proxipia app in a headless build of the Einstein emulator. It can
install a package, tap and drag the pen, execute NewtonScript and save the screen as a
PNG. It requires no screen-recording or accessibility permissions, never takes focus, and
is independent of the Einstein desktop app and its Newton.

## Building the emulator

Einstein's source includes a headless front end (`EINSTEIN_FRONTEND=HEADLESS`, a console
with `install`, `ns` and `power`). `tools/einstein-headless.patch` adds what it lacks:

- `screenshot PATH`: the screen as a gray PNG, read from the display memory.
- `tap X Y [MS]` and `drag X1 Y1 X2 Y2 [MS]`: pen samples every 12 ms, as a digitizer sends.
- `key CODE`, `keydown CODE` and `keyup CODE`, and `netcard` to put the Ethernet card in
  its slot.
- `ns` accepts the whole line (it previously stopped at the first space).
- User-mode networking, so that the app can reach the proxy at 127.0.0.1.

    git clone https://github.com/pguyot/Einstein.git ~/src/Einstein
    cd ~/src/Einstein
    git checkout a3817cbf60476eb0ff497dc586e9a6f0f28d2147
    git apply /path/to/proxipia/tools/einstein-headless.patch
    cmake --preset headless -DCMAKE_BUILD_TYPE=Release -DCMAKE_OSX_DEPLOYMENT_TARGET=13.0
    cmake --build --preset headless -j 10

The deployment target matters: with the project's default (10.13), the current SDK's
headers produce warnings, and the build treats warnings as errors. The resulting binary is
`~/src/Einstein/build/headless/Einstein`; set `EINSTEIN_HEADLESS` to use another.

## The emulated Newton

Its data lives in `~/.proxipia/einstein` (override with `NEWTON_HOME`): a link to the ROM
(`~/Newton/Einstein/717006`, or `NEWTON_ROM`), `Einstein.rex` from the source tree, and
`flash`, the Newton's storage. On first start the flash is copied from the Einstein
desktop app's (`~/Library/Preferences/robowerk.com/einstein/internal.flash`), so the
headless Newton begins with the same Newton Internet Enabler configuration, settings and key.
From then on the two are independent. `bin/newton reset` takes a fresh copy.

## Usage

    bin/newton start
    bin/newton app                 # build, replace the installed copy, open
    bin/newton go https://example.com/
    bin/newton shot /tmp/x.png     # then look at it

If the app is already installed and unchanged, use `bin/newton open` instead of `app`.
The proxy must be running (`bin/proxy`).

**A command that prints nothing has only been sent.** `tap`, `drag` and `ns` cannot tell
whether the Newton did what you intended, so take a screenshot after any step that
matters. `open` and `go` are the two commands that verify their own result.

- **`open`** handles the system slips. Proxipia requests a connection from Newton Internet
  Enabler every time it opens, because it releases the connection when it closes, and the
  Enabler's slip then waits for a tap on Connect. `open` detects the slip on screen
  (`tools/newton-ref/connect-slip.png`), taps Connect, waits for it to dismiss, and closes
  the Ethernet card's slip if present. `close` dismisses a pending slip first: one left
  open reports "Not connected." to the next launch. Use these two commands rather than
  `ns ...:Open()`.
- **`go URL`** loads a page and waits for it. It fails if the address bar and status line
  do not change (the app silently ignores a new address while a page is loading) or if
  the app finishes with an alert showing. If the app stops responding, run
  `bin/newton reopen`.
- **`wait N`** returns when two captures half a second apart are identical. A page that is
  fetching an image, or the next part after a drag near the end of one, can be static for
  that long, so sleep two or three seconds before calling it.
- **Long pages.** The only way down is to drag a screen at a time
  (`drag 160 390 160 70 700`), and the app retains three parts, so you cannot always drag
  back to where you started. Prefer pages where the content of interest is near the top:
  `bin/site-snap URL FOLDER quick` writes the page as the Newton receives it to
  `outline.txt`.
- **`rotate landscape|portrait`** turns the screen through Extras > Rotate (Right, and
  Left to return), and **`buttons left|right`** moves the system buttons in landscape.
  Both check the result and print it, as does `screen`. Screenshots and pen coordinates
  follow the screen as turned (480 x 320 in landscape). `open`, `close` and `go` work in
  either: they find the system slips wherever they sit. The coordinates below and
  `newton/test-emulator.sh` are for portrait, so turn back when done.
- **`type TEXT`** sends key presses as a Newton keyboard would (US layout), holding Shift
  for capitals and symbols. Tap the target field first. `keydown CODE` and `keyup CODE`
  hold and release a single key; Shift is 56.
- **`ns`** returns no value. To inspect one, display it on screen and capture it.
- **`sheet`** places screenshots side by side for review, and **`double`** enlarges one.
  Both need only Python.
- `NEWTON_TRACE=FOLDER bin/newton open` saves every screen that `open` examined.
- The headless Newton starts with the Einstein app's settings, so the home page set there
  loads on every `open`. Screenshots of Settings > Advanced show the key: redact it before sharing.

## The test suite

    newton/test-emulator.sh        # ends with ALL PASSED; takes about two minutes

It verifies that:

- a plain launch is blocked by the Connect slip (so the reference image is still valid);
- `open` leaves no slip behind;
- `go` then loads example.com;
- both still hold after a close and reopen;
- closing with the slip showing leaves nothing behind; and
- the SHA-1 machine code in the package matches the NewtonScript implementation.

The suite needs the proxy and network access. If the Internet Enabler configuration or
the slip's appearance changes, step 1 fails; regenerate the reference with
`tools/newton_png.py crop SHOT.png 80 195 150 14 tools/newton-ref/connect-slip.png`.

`open`, `go` and `close` call the app's methods directly, which is not how a person uses
it. The suite therefore also launches the app from Extras with the pen, enters an address
in the editor with key presses, taps Go and taps the close box, and requires each to end
on the same screen as its shortcut. Any new shortcut needs an equivalent check.

One check is known to fail and is skipped (`NEWTON_KNOWN_FAILURES=1` runs it): closing the
app with its close box while the Connect slip is showing leaves the slip behind. This is a
bug in the app, which `bin/newton close` works around. `open` and `close` report on
standard error whenever they dismiss a slip or an alert, and save a capture of the alert.

## Screen coordinates

In Newton pixels, for Proxipia as it opens (320 x 480):

| What | Where |
|---|---|
| Address bar (opens the editor) | 160 29 |
| Reload arrow | 302 29 |
| Back, Done (clean-up mode only), Menu, top of page | 45, 204, 249, 285 at y 422 |
| Menu: Clean up, Drag to scroll, Settings, Log | x 180 at y 377, 390, 409, 422 |
| The app's close box | 308 424 |
| Scroll arrows, up and down | 309 446, 309 466 |
| Address editor: Go, Clear, Add to favorites | 30, 72, 147 at y 79 |
| Address editor: favorites, first to third | y 112, 129, 147 (name at x 60, its `x` at x 300) |
| Address editor: close box | 312 172 |
| Settings: close box (keeps), Cancel, Pair, Advanced | 269 249, 72 241, 122 241, 180 241 |
| Advanced slip: the key field, Save, Cancel | 160 176; 70 209, 120 209 |
| Pair slip: Pair, Cancel; the box to scribble in | 70 241, 120 241; x 50 to 270, y 152 to 224 |
| Settings: Lighten slider | x 50 (1.0) to 266 (2.0) at y 217; a drag must start on the knob |
| An alert's close box | 246 275 |
| Connect slip: Connect, close | 217 279, 257 279 |

In landscape the app is 434 wide beside the system buttons (which take x 0 to 45 when on
the left) and its bar is at y 309. With the buttons on the left the bar is mirrored: top
of page, Menu, Done on the left, then `<` `>`, Back and the close box on the right
(`ButtonBar` in `logic.ns`).
| Ethernet card slip: close | 247 177 |
