# Proxipia

A rendering proxy that makes the modern web readable on an Apple Newton MessagePad.
It runs on a Mac on the local network. The Newton's browser (Newt's Cape) asks it for
pages with the target URL in the path:

    http://my-mac:8080/https/www.foo.com/bar?baz=true

Proxipia loads the real page in an installed browser (Microsoft Edge or Google Chrome,
kept out of sight), lets its scripts run, reduces what is
visible to plain 1990s HTML, rewrites links and forms into the same path form, and converts
images to small 16-gray GIFs.

## Run

Needs a JDK. The scripts find Homebrew's OpenJDK by themselves; otherwise set `JAVA_HOME`.

    bin/proxy                  # proxy on http://127.0.0.1:8080/
    bin/sim --zoom 3           # Newton screen simulator, browsing through the proxy

The first `bin/proxy` run downloads Playwright's browsers (a few hundred MB, into
`~/Library/Caches/ms-playwright`).

Proxy options: `--host`, `--port`, `--newton-port`, `--viewport`, `--image-width`, `--chrome`.

### The browser the proxy reads through

    bin/proxy                    # Microsoft Edge; bin/proxy --chrome for Google Chrome

Every page loads in that installed browser, with a profile of its own, which the proxy
starts out of sight if it is not running. Sites treat it as an ordinary browser, where a
browser run by a program is often refused. The proxy has no browser of its own.
To sign in to a site, or to answer an "are you a person" check:

    bin/browser show             # bring its window up; sign in there
    bin/browser hide             # put it away again

`bin/browser edge` (or `chrome`) starts it by hand, with `--hidden` for out of sight. If a
site sends a check, the proxy says so in place of the page and opens the check in a new
tab, which shows the browser.

The proxy loads every page in one tab, the same one each time, and leaves it open there
as it would be with a person reading it, until the next page replaces it. The tab is
emptied after ten minutes with no request, and when the proxy stops. Pictures are drawn in
a second tab, which stays empty.

What this does and does not expose:

- The profile (`~/.proxipia/edge-profile`) is separate from your everyday browser. It holds
  only the sign-ins you make in that window, and the cookies of sites read through it.
- Cookies and passwords never leave the Mac: the Newton is sent text and pictures only.
  That text does travel unencrypted, so on an open network others can read what you read.
- Anyone who can reach the proxy can ask it for pages as you, on any site you are signed
  in to there. Add `--allow-client ADDR` (the Newton's address; repeatable) so that only
  this Mac and that address may connect.
- The browser's control port listens on this Mac only (127.0.0.1:9222; `--attach URL` if
  you moved it).

### Site scripts

The proxy treats every page the same way, which makes a newspaper's front page a flat list.
A site script lays one site's pages out by hand for the Newton. There are four:

- `sites/nytimes.js`: The New York Times, with its nameplate, serif type, and a shape each
  for the front page, section pages, articles and live coverage.
- `sites/wsj.js`: The Wall Street Journal, the same way (front page, sections, articles).
- `sites/npr.js`: NPR's front page, sections and stories.
- `sites/reddit.js`: any Reddit community as a feed of posts, and a post with its comments,
  replies set in under the comment they answer.

Any page a script does not recognise goes through the general extraction as before. A
script shows what the page was given: an article a site holds back for subscribers shows
as far as the page does.

A script is a JavaScript function that runs in the real page and returns plain HTML;
`SiteScripts.kt` describes the format. They are read afresh for every page, so one can be
changed while the proxy runs. Four tools are for writing and keeping them: `bin/site-snap URL FOLDER`
reads a page once and writes a picture of the real page, a likeness of the Newton's screen,
an outline of the result and the text it lacks; `bin/site-probe URL` prints how a page is
built; `bin/site-missing URL` lists only what is lacking; and `bin/site-check` reads the
pages each script names in its `@sample` lines and says which no longer come out right,
for when a site changes.

### A key between the Newton and the proxy

    bin/proxy --new-key          # once: prints a key like  k7mq-x3hf-2abc-9wzt-p4de

Write that key in the Newton app under Prefs > Key (dashes, spaces and capitals do not
matter). From then on the proxy's Newton port only carries out requests that prove the key,
and the app only sends a request to a proxy that has proved it first. Each side sends the
other a fresh random value, so nothing overheard can be used again. The key is kept in
`~/.proxipia/key`; `--no-key` runs without asking for it, and deleting the file ends it.

This says who is asking; it hides nothing. Pages still cross the network in the clear, and
the replies themselves are not checked, so someone in the middle of the connection could
still change them. The web port (8080) knows nothing of the key: keep it on this Mac, or
use `--allow-client`.

Simulator options: `--proxy URL`, `--zoom 1..8`, `--landscape`, `--url ADDRESS`.
`--snapshot FILE [--full]` writes a PNG of the screen without opening a window, and
`--selftest FILE [--click X,Y]` drives the real window and saves a picture of it.

## The Newton app

`newton/` holds a native browser for the MessagePad: it asks the proxy for pages as Newton
frames instead of HTML, so there is nothing to parse on the Newton. It needs Newton OS 2.1
and Newton Internet Enabler.

    newton/test.sh             # logic tests, run on the Mac with newt64
    newton/build.sh            # writes newton/build/Proxipia.pkg

`BUILD.md` has the full build instructions, including the build tool and its two fixes.
`RUNNING.md` covers running the proxy, its browser, the key and the app; `NETWORK.md`
covers the router and Wi-Fi for a real Newton.

Start the proxy with `--host 0.0.0.0` so the Newton can reach it, install the package, open
Proxipia on the Newton, tap **Prefs** and write the Mac's address (the port is 8081 unless
the proxy was started with `--newton-port`). Then tap the address bar at the top, write
an address or search words in the editor that opens, and tap **Go** or press Return.

In the Einstein emulator on the same Mac the address is 127.0.0.1, which is what a fresh
install starts with, and the proxy needs no `--host` option. Prefs also holds the
home page, which opens with the app; leave it empty to open with no page.

- Tap underlined text to follow a link. Pictures load into the page one by one after the
  text, in 16 grays; a gray box holds each one's place until it arrives.
- The address bar shows a lock for `https://` and shortens a long address: what follows
  the path goes first, then the start of the path. Its editor also keeps up to ten
  favorites: **Add to favorites** adds the address written there, tapping one goes to it,
  and the `x` beside it removes it.
- Tables are drawn as grids. One with more than five columns is wider than the screen:
  drag it sideways. Past twelve columns a table becomes lines of text.
- The **Drag** button at the bottom switches between **Drag**, where the page follows the
  pen, and **Page**, where only the scroll arrows move it. A tap follows a link in both.
- The scroll arrows move through the page. Long pages come in parts. With **Scroll through
  long pages** checked in Prefs (the default), the next part joins the page as you near
  its end, and at most three parts are kept on screen. Unchecked, `<` and `>` change part.
- **Log** lists what happened during the last requests.
- **Tidy** is clean-up mode: tap an `[x ...]` link to hide that block on that site from then on.
- Forms inside pages are not shown yet.

The app builds and its logic is tested, but it has not yet run on a Newton or in Einstein.

## The simulator

A window showing a 320 x 480 (or 480 x 320) screen in 16 grays, magnified by a whole
number so each Newton pixel stays a sharp square. The page is drawn by Swing's HTML 3.2
renderer, which like Newt's Cape runs no scripts and ignores the page's style sheets.
It is a stand-in, not an emulation: fonts, spacing and form controls differ from a Newton.

## Cleaning up pages

Every page ends with a **Clean up** link. It reloads the page with an `[x]` before each
block; tap one to hide that block on that site from then on. **Rules** lists what is hidden
and takes rules typed by hand: a CSS selector, or `:text(some phrase)`. Rules live in
`~/.proxipia/rules.txt`, one per line as `site##rule`.

## Layout

- `proxy/`: the proxy (Ktor server, Playwright, `extract.js` runs inside the page).
- `simulator/`: the test application (Swing).
- `newton/`: the Newton app (NewtonScript); `tools/` builds its package.

## Build and test

    ./gradlew build

The build uses JDK 27 and emits Java 21 bytecode, because Kotlin 2.4 cannot target 27.

## Not done yet

- Forms that post data (GET forms, such as search boxes, work).
- Picking out a page's main content automatically: everything visible is sent unless a clean-up rule hides it.
- Splitting long pages into parts.
- Buttons and menus that only work through scripts.
- Cookies do not survive a proxy restart.
- Nothing has been tried on a real Newton, in Einstein or in Newt's Cape.
