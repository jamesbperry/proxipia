# Running Proxipia

How to run the proxy on the Mac, set up the browser it reads through, share a key with the
Newton app, and use the app. For building, see `BUILD.md`; for the router and Wi-Fi, see
`NETWORK.md`.

All commands are run from the project folder (`cd ~/claude-me/proxipia`).

## The short version

    bin/proxy                                # Newton in the Einstein emulator on this Mac
    bin/proxy --host 0.0.0.0 --allow-client ROUTER_ADDRESS    # a real Newton

Then in the Newton app: Prefs, the Mac's address, port 8081, the key, then close Prefs.

## 1. Starting and stopping the proxy

    bin/proxy [options]

It listens on two ports: **8081** for the Newton app and **8080** for ordinary old
browsers. The first start builds it, which takes a little while.

Stop it with Ctrl-C in its terminal. If it runs somewhere you cannot reach:

    kill $(lsof -nP -t -iTCP:8081 -sTCP:LISTEN)

Only one proxy can use the ports at a time. A second one fails to start until the first
has stopped.

The options you are likely to need:

| Option | What it does |
|---|---|
| `--chrome` | Read pages through Google Chrome in place of Microsoft Edge (section 2) |
| `--host 0.0.0.0` | Let other devices on the network reach the proxy. Without it, only this Mac can |
| `--allow-client ADDR` | Only this Mac and that address may connect. Repeatable |
| `--new-key` | Make a new key for the Newton app and print it (section 3) |
| `--no-key` | Do not ask for the key this time |
| `--newton-port N`, `--port N` | Other ports than 8081 and 8080 |

`bin/proxy --help` lists the rest.

## 2. The browser the proxy reads through

Every page loads in your installed Microsoft Edge, or in Google Chrome with `--chrome`,
running with **a profile of its own**. Sites treat it as an ordinary browser, and it keeps
the sign-ins you make in it. The proxy has no browser of its own: a browser run by a
program is refused by some sites outright, the New York Times among them.

- The proxy starts that browser by itself, **hidden**, if it is not running.
- The profile is in `~/.proxipia/edge-profile` (or `chrome-profile`). It is separate from
  your everyday browser: none of your usual sign-ins, cookies or history are in it.

### Signing in to a site

    bin/browser show             # bring the window up
    bin/browser hide             # put it away again

With the window up, open a new tab, sign in to the site, and hide the window. The sign-in
stays in the profile across restarts.

Other forms: `bin/browser edge` starts it by hand in a window, `bin/browser edge --hidden`
starts it out of sight, and `chrome` in place of `edge` uses Chrome. A hidden browser still
has its icon in the Dock; clicking that shows the window too.

### "Are you a person" checks

When a site answers with a check, the Newton shows "This site wants to check that a person
is reading", and the proxy opens the check in a new tab, which brings the browser window
up. Answer it there, hide the window, and load the page again on the Newton.

### What happens in the browser

- Pages load in **one tab**, the same one every time, and pictures in a second. No tabs
  come and go, and the browser is never brought to the front.
- The page **stays open** in its tab after it has been read, until the next page replaces
  it. The tab is emptied after ten minutes with no request, and when the proxy stops.
  Closing the app on the Newton does not empty it.
- If you quit the browser, the proxy starts it again at the next request.

## 3. The key between the Newton and the proxy

Once:

    bin/proxy --new-key

It prints a key such as `k7mq-x3hf-2abc-9wzt-p4de` and keeps running. Write that key in
the Newton app under **Prefs > Key**. Dashes, spaces and capitals do not matter.

From then on:

- The proxy only carries out requests from an app that proves it has the key.
- The app only sends a request to a proxy that has proved it first.
- Each side sends the other a fresh random value every time, so a request someone
  overheard cannot be sent again.

Day to day:

- **The key is kept in `~/.proxipia/key`**, readable only by you. `cat ~/.proxipia/key`
  shows it again.
- **Start the proxy without `--new-key` after the first time.** Plain `bin/proxy`
  picks the key up. `--new-key` replaces it, and the Newton then needs the new one.
- The proxy says which it is doing as it starts: "the Newton port asks for the key in ..."
  or "asks for no key".
- `--no-key` runs once without asking for it. Deleting the file ends it for good.
- An app with **no key** in Prefs works with a proxy that has none, exactly as before.

What the Newton says when the two do not match:

| Message on the Newton | Meaning |
|---|---|
| "This proxy asks for a key, and the request did not have the right one." | The proxy has a key; the app has none, or a different one |
| "The proxy does not have the key written in Prefs. Nothing was sent to it." | The app has a key; the proxy has none, or a different one |

The key says who is asking. It does not hide anything: see section 6.

## 4. The Newton app

Install `newton/build/Proxipia.pkg` (`BUILD.md` covers building and installing, and
deleting the old copy first).

### Prefs

| Line | What to write |
|---|---|
| Mac address | The Mac's address on the network. In Einstein: 127.0.0.1 |
| Port | 8081 |
| Home page | The page that opens with the app. Empty for none |
| Key | The proxy's key, if it has one |
| Scroll through long pages | On: a long page grows as you scroll. Off: `<` and `>` buttons |
| Lighten pictures | A slider from 1.0 to 2.0. Photographs come out dark on the Newton's screen; higher makes their mid-tones lighter, 1.0 leaves them as they are. It applies to pictures loaded from then on |

Closing Prefs with its close box keeps what you wrote; **Cancel** closes it and keeps
nothing. A fresh install starts with the address 127.0.0.1, which is right for Einstein.

### Getting around

- **Address bar:** tap it to open the editor. Write an address or search words, then tap
  Go or press Return. A lock stands for `https://`, and long addresses are shortened.
- **Favorites:** in the editor. **Add to favorites** adds the address written there,
  tapping one goes to it, and the `x` beside it removes it. There is room for ten.
- **The looped arrow** beside the address bar loads the current address again, or stops a page that is
  loading.
- **Links:** tap underlined text. A picture that is a link can be tapped too.
- **Scrolling:** the arrows at the bottom right of the Newton's screen. With the **Drag**
  button showing "Drag", the page also follows the pen, sideways as well for wide tables.
  Tap the button to switch to "Page", where only the arrows scroll.
- **Back** goes to the page before. **Tidy** opens clean-up mode, for hiding parts of a
  site you never want to see.
- **Log** shows every step of the last request. It is the first thing to look at, or to
  send a picture of, when something fails.

## 5. Two ways to run it

### In the Einstein emulator, on the same Mac

    bin/proxy

In the app: Prefs, the address 127.0.0.1 (what a fresh install starts with), the key, then
close Prefs. Nothing leaves the Mac,
so `--host` and `--allow-client` are not needed.

### A real Newton, through the travel router

    bin/proxy --host 0.0.0.0 --allow-client ROUTER_ADDRESS

- `ROUTER_ADDRESS` is the **travel router's** address on your home network, not the
  Newton's. The router passes the Newton's requests on under its own address, so that is
  what the Mac sees. `NETWORK.md` shows how to find it.
- macOS may ask once whether Java may accept incoming connections. Allow it.
- In the app's Prefs, write the Mac's address on the home network.

This has not been tried with the real Newton yet. The app has only run in Einstein.

## 6. What is and is not protected

- **Your everyday browser** is untouched. The proxy's browser has its own profile.
- **Cookies and passwords never leave the Mac.** The Newton is sent text and pictures.
- **The page text travels in the clear.** On an open Wi-Fi network, anyone in range can
  read what you read, subscriber articles included.
- **With a key**, nobody without it can use the proxy's Newton port, and a captured
  request cannot be replayed.
- **The replies are not checked.** Someone able to sit in the middle of the connection
  could still alter a page on its way to the Newton.
- **The web port (8080) knows nothing of the key.** Without `--host` it is only reachable
  from this Mac. With `--host 0.0.0.0`, use `--allow-client`, which covers both ports.
- **Everything read from the Newton leaves cookies in the proxy's profile**, and anyone
  who gets past the key can read any site you have signed in to there.

## 7. When it goes wrong

**The Newton shows an empty page, or "This page has no text".** Run `bin/browser show`
and open the same address in a new tab there, to see what the site is sending.

**"This site wants to check that a person is reading".** See "Are you a person" checks in
section 2.

**A site shows you as signed out.** `bin/browser show`, sign in again, `bin/browser hide`.

**"The proxy's browser is not running".** The proxy could not start it. Run
`bin/browser edge --hidden` by hand and read what it prints.

**The proxy will not start: address already in use.** Another proxy is running. Stop it
with the `kill` line in section 1.

**A key message on the Newton.** See the table in section 3. Check that the proxy's start
messages say it asks for the key, and compare `cat ~/.proxipia/key` with Prefs.

**Anything else on the Newton.** Tap **Log**. Each step of the last request is there,
with the real error if one occurred. In Einstein, File > Screenshot saves a picture of it.

**What the proxy saw.** It prints each request, the size of the reply and how long it
took. To keep that in a file: `bin/proxy 2>&1 | tee ~/Newton/proxy.log`.
