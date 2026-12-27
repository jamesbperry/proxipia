# Troubleshooting

Setup and everyday use are covered in the [README](README.md). This page covers what to do
when a page fails to load or renders incorrectly.

## Start with the logs

- **In the app, tap Menu, then Log.** It records each step of recent requests, including the
  underlying error when one occurs. In Einstein, File > Screenshot saves a copy.
- **On the host, check the proxy's output.** The proxy logs every request, the size of the
  reply and the time taken. To capture it to a file:

      bin/proxy 2>&1 | tee proxy.log

## Messages shown by the app

| Message | Cause | Resolution |
|---|---|---|
| "This proxy asks for a key, and the request did not have the right one." | The proxy requires its key, and the app has none or a different one. | Compare the contents of `~/.proxipia/key` with **Menu > Settings > Key**. |
| "The proxy does not have the key written in Settings. Nothing was sent to it." | The app has a key, and the proxy uses a different one, or none because it was started with `--local` or `--unsecure`. | Confirm that the proxy printed "the Newton port asks for the key in ..." at startup, or clear the key in Settings. |
| "The reply was not the proxy's own, or was changed on the way. It was not used." | The reply failed its integrity check. Either it was modified in transit, or the app and the proxy were built from different versions. | Update and restart the proxy, install the app from the same version ([Releases](https://github.com/jamesbperry/proxipia/releases), or build it), then retry. |
| "This site wants to check that a person is reading" | The site returned a bot challenge. | The proxy has opened the challenge in its browser. Complete it, run `bin/browser hide`, and reload the page. |
| A blank page, or "(This page has no text.)" | The site returned something other than the expected page. | Run `bin/browser show` and open the same URL in a new tab to see what the site is serving. |
| "The proxy's browser is not running" | The proxy could not launch Edge or Chrome. | Run `bin/browser edge --hidden` (or `chrome`) manually and read its output. |
| "Newton Internet Enabler is not installed." | The app could not find Newton Internet Enabler. | Install it. In Einstein, Help > Install Essentials includes it. |

## Other problems

**The Newton cannot reach the proxy.** With `--local` the proxy accepts connections only
from the local machine. If you use `--allow-client`, the address must be
the one the host actually sees: behind a travel router, that is the router's address, not
the Newton's (see [`NETWORK.md`](NETWORK.md)). macOS may also prompt once to allow Java to
accept incoming connections.

**The proxy fails to start with "address already in use".** Another instance is running.
Stop it:

    kill $(lsof -nP -t -iTCP:5450 -sTCP:LISTEN)

**A site shows you as signed out.** Run `bin/browser show`, sign in again, then
`bin/browser hide`.

**A site that used to render well now looks plain.** The site has changed its markup and
its script no longer matches. `bin/site-check` reports which scripts are affected.

**The browser's icon stays in the Dock.** This is expected: a hidden browser keeps its
Dock icon, and clicking it shows the window. If you quit the browser, the proxy relaunches
it on the next request.

**The app will not install over an existing copy.** Delete the existing copy first.
[`BUILD.md`](BUILD.md) describes this and other installation issues.
