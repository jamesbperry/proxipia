# Proxipia in the headless Newton

`bin/newton` drives a Newton in a headless Einstein. The program is shared, in
[`optickit`](https://github.com/jamesbperry/optickit), which is expected beside
this repository (or where `NEWTON_DEV` says). Its `docs/einstein-headless.md` covers building
the emulator and the general commands. `newton/newton.sh` here tells it about Proxipia and adds
`go`. This page is what is particular to Proxipia.

    bin/newton start
    bin/newton app                 # build, replace the installed copy, open
    bin/newton go https://example.com/
    bin/newton shot /tmp/x.png     # then look at it

The proxy must be running (`bin/proxy`). Proxipia's Newton lives in `~/.proxipia/einstein`.

- **`open`** taps through the Internet Enabler's slip, which comes up at every opening
  because the app releases its connection when it closes. `open` and `go` verify their own
  result; other commands only send.
- **`go URL`** loads a page and waits for it. It fails if the address bar and status line
  do not change (the app silently ignores a new address while a page is loading) or if
  the app finishes with an alert showing. If the app stops responding, run
  `bin/newton reopen`.
- **`wait`**: a page that is fetching an image, or the next part after a drag near the end of
  one, can hold still for a while, so sleep two or three seconds first.
- **Long pages.** The only way down is to drag a screen at a time
  (`drag 160 390 160 70 700`), and the app retains three parts, so you cannot always drag
  back to where you started. Prefer pages where the content of interest is near the top:
  `bin/site-snap URL FOLDER quick` writes the page as the Newton receives it to
  `outline.txt`.
- **Turned screens.** `open`, `close` and `go` work in either direction. The coordinates below
  and `newton/test-emulator.sh` are for portrait, so turn back when done.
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
`tools/newton_png.py crop SHOT.png 80 195 150 14 tools/ref/connect-slip.png`,
in `optickit`.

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
| Ethernet card slip: close | 247 177 |

In landscape the app is 434 wide beside the system buttons (which take x 0 to 45 when on
the left) and its bar is at y 309. With the buttons on the left the bar is mirrored: top
of page, Menu, Done on the left, then `<` `>`, Back and the close box on the right
(`ButtonBar` in `logic.ns`).
