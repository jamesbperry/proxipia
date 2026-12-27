# Proxipia

**A web browser for the Apple Newton MessagePad that works with today's web.**

Proxipia is a native Newton app paired with a rendering proxy on a modern host machine. The
proxy loads each page in a full desktop browser, with JavaScript, sign-ins and current
TLS, then translates the page into a compact layout the Newton can draw: headings, text,
tables, links and 16-gray images.

<p>
<img src="docs/img/nytimes-arts.png" width="250" alt="The New York Times Arts section in Proxipia">
<img src="docs/img/wikipedia-apple-newton.png" width="250" alt="A Wikipedia article in Proxipia">
<img src="docs/img/npr-art-design.png" width="250" alt="NPR's Art &amp; Design section in Proxipia">
</p>

## Why?
I wanted a non-phone way to drink coffee and read the news.     
And because Newtons have been awesome since the '90s, but modern (and secure) websites are out of reach for these 
little guys and their cool 4MB of RAM.

## How it works

    MessagePad                      Host machine
    ┌──────────────┐   TCP 5450   ┌───────────┐  DevTools  ┌───────────────┐
    │ Proxipia app │ ───────────> │   Proxy   │ ─────────> │ Edge / Chrome │ ──> the web
    └──────────────┘ <─────────── └───────────┘ <───────── └───────────────┘
                      page blocks,              rendered page
                      16-gray images

- **The proxy** (Kotlin, JVM) drives an installed copy of Microsoft Edge or Google Chrome.
  After a page's scripts have run, it extracts the visible content as a sequence of simple
  blocks and dithers images for the Newton's display.
- **The app** (NewtonScript, Newton OS 2.1) receives pages as Newton data structures
  rather than HTML, so there is no parser on the device, and lays them out with native
  views.
- **[A shared key](#security)** adds mutual authentication and integrity verification
  between the app and the proxy. A MessagePad gets it by [pairing](#if-using-a-real-messagepad-quick-pairing):
  nobody writes it out. Einstein on the same machine needs none.
- **[Site scripts](#site-scripts)** are optional per-site layouts. Three are included, and
  the tooling to generate more is part of the repository.

## Requirements

- **Proxy Host:** a recent JDK, and Microsoft Edge or Google Chrome. macOS only for now: the
  proxy is portable JVM code, but the launcher scripts in `bin/` are macOS-specific.
- **Newton or Newton Emulator:** a MessagePad 2000 or 2100 with Newton OS 2.1, Newton Internet Enabler and a
  network card; or the [Einstein](https://github.com/pguyot/Einstein) emulator configured
  the same way.

## Quick start

1. Download the Newton app: `Proxipia.pkg` from the newest release on the
   [Releases](https://github.com/jamesbperry/proxipia/releases) page, and install it on the
   Newton, removing any earlier version first. Or if using Einstein emulator, drag the .pkg onto the window.
2. Clone this repo so you have the proxy application (and other goodies)

       git clone https://github.com/jamesbperry/proxipia.git
       cd proxipia

3. Start the proxy and connect to it. An emulated Newton on the same machine needs no
   setup; a real Newton must be paired with the proxy.

| | In Einstein, same machine | On a MessagePad                                                         |
|---|---|-------------------------------------------------------------------------|
| Start the proxy with | `bin/proxy --local` | `bin/proxy --pair` the first time, `bin/proxy` after that               |
| Who can connect | This machine only | Anyone on the network who has the key                                   |
| Key | None | Made by `--pair` and sent to the Newton (advanced: or entered manually) |
| On the Newton | Tap **Connect** | Enter address and port, tap **Pair**, type six digits at the proxy      |

### If using Einstein Emulator: Local Mode

1. Start the proxy:

       bin/proxy --local

2. Open Proxipia. It detects Einstein and offers **Local Mode**, already checked. Tap
   **Connect**.

There is no address, key or pairing: the proxy accepts connections from this machine
only. To use Einstein with a keyed proxy instead, uncheck Local Mode and follow the
MessagePad steps.

### If using a real MessagePad: Quick Pairing

The Newton has to be on a network that reaches the host. [`NETWORK.md`](NETWORK.md)
documents one way to connect its 802.11b card to a modern network.

1. Start the proxy in [pairing](#pairing) mode. It regenerates its key and prints its address and port:

       bin/proxy --pair

2. Open Proxipia. In the first-run slip, write the **Proxy address** and **Port**, and
   tap **Pair**.
3. Scribble in the box until it says "That is enough", and tap **Pair**.
4. The Newton shows six digits. Enter them into the proxy's terminal.

<p>
<img src="docs/img/pairing-code.png" width="250" alt="Proxipia's Pair slip showing a six-digit pairing code">
</p>

The key arrives securely and the home page loads. From then on start the proxy with
plain `bin/proxy`: it keeps the key, and the Newton keeps its copy.

**To pair again** (a new key, a reinstalled app, or the app saying the proxy does not have
its key), start the proxy with `--pair` and tap **Menu > Settings > Pair** on the Newton.
Every start with `--pair` makes a new key, so if there's a previous one, it is replaced.
## Using the app

It behaves like a browser... mostly. What is specific to Proxipia:

- **Scrolling.** Use the Newton's scroll arrows. With **Menu > Drag to scroll** checked,
  the pen also drags the page, including sideways across wide tables. The up arrow in the
  button bar jumps to the top.
- **Long pages** arrive in parts. By default the next part is appended as you approach
  the end; **Settings > Scroll through long pages** switches to `<` and `>` buttons.
- **Text size.** The slider beside Menu has five steps, from 9-point to 14-point body
  text.
- **Rotation.** The app follows Extras > Rotate; with the system buttons on the left, its
  button bar is mirrored.
- **Settings > Lighten pictures** adjusts image gamma from 1.0 to 2.0. Photographs tend to
  render dark on the Newton's display; the setting applies to images loaded afterwards.
- **Menu > Clean up** hides unwanted parts of a site. See [Clean-up rules](#clean-up-rules).

## Running the proxy

    bin/proxy [options]

| Option | Effect                                                                                                   |
|---|----------------------------------------------------------------------------------------------------------|
| *(none)* | Accept connections from the network, and require the key. For a MessagePad already paired.               |
| `--pair` | The same, and first make a new key and give it to the Newton app. See [Pairing](#pairing).               |
| `--local` | Accept connections from the local machine only, with no key. For Einstein.                               |
| `--unsecure` | Accept connections from the network with no key. This is probably a bad idea. See [Security](#security). |
| `--allow-client ADDR` | Accept connections only from the local machine and `ADDR`. Repeatable.                                   |
| `--host ADDR` | Listen on one address instead of all of them.                                                            |
| `--new-key` | Replace the key with a new one and print it, to be written on the Newton by hand.                        |
| `--development` | Also open the local web port that the [site-script tools](#clauding-your-own) use.                        |
| `--chrome` | Use Google Chrome instead of Microsoft Edge.                                                             |
| `--port N` | Serve the app on a port other than 5450.                                                                 |

`bin/proxy --help` lists the rest.

### The browser

The proxy uses an installed browser because sites treat it as a human visitor, whereas
headless browsers are often assumed to be unwelcome bots and blocked. It launches the
browser in the background with a dedicated profile (`~/.proxipia/edge-profile` or
`chrome-profile`) that shares nothing with your everyday browsing.

To read subscriber content, sign in once in that browser. Sessions persist.

    bin/browser show             # bring the window forward
    bin/browser hide             # return it to the background

When a site presents a bot challenge, the Newton shows a notice in place of the page and
the proxy brings the browser forward with the challenge open. Complete it, hide the
browser, and reload.

## Security

On the network, the proxy requires a shared key, which restricts it to your Newton and
protects replies from tampering. The Newton gets the key by [pairing](#pairing). The key
is stored in `~/.proxipia/key`, and provides:

- **Mutual authentication.** Each side proves it holds the key before the other proceeds.
- **Reply integrity.** Every reply carries an HMAC-SHA1 tag over its content and the
  request it answers. The app verifies it before using any part of the reply.
- **Replay protection.** Each exchange uses fresh nonces from both sides.

`bin/proxy --local`, for Einstein, uses no key and accepts connections from the local
machine only.

### Pairing

`bin/proxy --pair` makes a new key and hands it to the app, so that only the proxy's
address and port are ever written on the Newton. The steps are in
[Quick start](#if-using-a-real-messagepad-quick-pairing). What happens underneath:

- **The key is never sent in the clear.** The two sides agree on a secret by X25519, and
  the key travels hidden under it, so reading the network during pairing does not give
  the key away. This matters because a MessagePad's 802.11b card needs an open network.
- **The six digits catch someone in between.** They are worked out from both sides' public
  values. Anyone standing between the Newton and the proxy would make the two differ, and
  can make them match only once in a million tries.
- **The scribble is the Newton's randomness.** Its secret number is made from where the
  pen went in the box and when.
- **Pair mode is short.** It ends after one Newton has the key, after three wrong codes, or
  after ten minutes, and the proxy serves as usual from then on.
- **Each `--pair` start replaces the key,** whether or not a Newton goes on to pair. A
  Newton paired before has to pair again.

### Writing the key by hand

Pairing is not required. `bin/proxy --new-key` makes a key and prints it, in the form
`k7mq-x3hf-2abc-9wzt-p4de`; a first start without `--pair` does the same. Write it on the
Newton under **Menu > Settings > Advanced**, or in the first-run slip. Dashes, spaces and
case are ignored.

What to keep in mind:

- **Nothing is encrypted.** Pages travel to the Newton in the clear, so on open Wi-Fi
  anyone in range can read them, subscriber content included.
- **Access to the proxy is access to your sign-ins.** Anyone who can issue requests can
  read any site you are signed in to in its browser. `--allow-client` narrows that
  further to one address. Credentials themselves never leave the host.
- **`--unsecure` removes the key on a network port.** Use it only on a network you fully
  control, together with `--allow-client`. `--local` also runs without a key, but accepts
  connections from the local machine only.
- **`--development` opens a port outside the key.** The site-script tools use it
  ([`BUILD.md`](BUILD.md)). It accepts connections from the local machine only.
- **The app and the proxy must be built from the same version.**

## Site scripts

Some sites lose a little aesthetic in translation. Claude can help with that. There's a skill for letting Claude rip 
on a chosen website and generating a site-specific layout. Proxipia knows to look for site-specific layouts and 
apply them. The [before and after](docs/demo/nytimes-before-after.md) can be quite different.

| No special handling                                                                                                     | With `sites/nytimes.js` |
|-------------------------------------------------------------------------------------------------------------------------|---|
| <img src="docs/demo/img/nyt-front-without-1.png" width="290" alt="The New York Times front page without a site script"> | <img src="docs/demo/img/nyt-front-with-1.png" width="290" alt="The New York Times front page with its site script"> |

This repo has some site scripts that are ready to use:

| Script | Coverage                                                          |
|---|-------------------------------------------------------------------|
| [`sites/nytimes.js`](sites/nytimes.js) | The New York Times: front page, sections, articles, live coverage |
| [`sites/wsj.js`](sites/wsj.js) | The Wall Street Journal: front page, sections, articles           |
| [`sites/npr.js`](sites/npr.js) | NPR: front page, sections, stories, catalogues                    |

### Mobile view notsoez?
The proxy should probably request mobile view by default and have the site-specific transforms run atop that.
This started as a way to experiment with developing shareable Claude skills (while improving readability), so a bit of 
extra challenge
was welcome for that purpose.

### Clauding your own

Have Claude write scripts for the sites you read. A script is a single JavaScript file in `sites/`: a
function that runs inside the live page and returns simplified HTML. Scripts are reloaded
on every request, so you can edit one and refresh on the Newton without restarting the
proxy. Pages that no script claims fall through to the general extraction. Scripts work
with what the page delivers to you as a reader and do not bypass paywalls.

The tools need the proxy started with `--development`:

| Tool | Purpose |
|---|---|
| `bin/site-probe URL` | Analyses a page's structure: repeating elements, where the body text lives, stable attributes to select on. |
| `bin/site-snap URL FOLDER` | Renders a page once and writes an outline of the Newton output, the text it is missing, a screenshot of the original and a preview of the Newton screen. |
| `bin/site-missing URL` | Lists only the text the Newton output is missing. |
| `bin/site-check` | Re-runs every script against its sample pages and reports regressions. |

Start from the [template](.claude/skills/site-script/template.js). The
[guide](.claude/skills/site-script/SKILL.md) beside it covers the method: deciding whether
a site needs a script at all, choosing selectors that survive redesigns, and common
pitfalls. It is packaged as a Claude Code skill, so Claude Code can also write or repair a
script in this repository by following it.

## Clean-up rules

When a page only needs a few elements removed, such as a cookie banner, choose
**Menu > Clean up**. The page reloads with an `[x]` beside each block; tapping one hides
that block on that site permanently. Tap **Done** to finish.

Rules are stored in `~/.proxipia/rules.txt`, one per line as `site##rule`, where a rule is
a CSS selector or `:text(some phrase)`.

Was this in response to Wikipedia's donate banner in particular? No comment.   
Is it still relevant? Also no comment. Initially this 
project used a headless browser (nope) but now that requests go through a desktop 
browser-with-profile, ad blocking extensions can probably supersede Proxipia's own clean-up.

## Limitations

- **No forms.** You cannot post, comment or use a page's own search box.
- **No script-driven controls.** Buttons and menus that depend on JavaScript are inert.

## Troubleshooting

[`TROUBLESHOOTING.md`](TROUBLESHOOTING.md) explains each message the app can display and
how to resolve it.

## Development

| Path | Contents |
|---|---|
| `proxy/` | The proxy (Kotlin) |
| `newton/` | The Newton app (NewtonScript) |
| `sites/` | Site scripts |
| `simulator/` | A desktop preview window for the proxy's development port |
| `bin/`, `tools/` | Launchers, build tools and test tools |

    ./gradlew build              # build the proxy and run its tests
    newton/test.sh               # run the app's logic tests
    newton/test-emulator.sh      # test the app end to end in a headless Einstein

### Building the Newton app (optional)

The app is built with [`optickit`](https://github.com/jamesbperry/optickit), my Newton
development tools, cloned beside this repository, and a patched
[newt64](https://github.com/jamesbperry/optickit/blob/master/docs/newt64.md) compiler:

    git clone https://github.com/jamesbperry/optickit.git ../optickit
    newton/build.sh              # writes newton/build/Proxipia.pkg

The emulator test and `bin/newton` need `optickit` too. The proxy does not.

### More documentation

- [`BUILD.md`](BUILD.md): building each component, the newt64 patches, NewtonScript
  pitfalls.
- [`newton/EMULATOR.md`](newton/EMULATOR.md): `bin/newton`, which drives a
  headless Einstein from the command line.
- [`NETWORK.md`](NETWORK.md): a worked example of putting a MessagePad on modern Wi-Fi.

Our new frenemy/overlord Claude helped out a lot with the grunt work on this.
The design and architecture are manmade.
