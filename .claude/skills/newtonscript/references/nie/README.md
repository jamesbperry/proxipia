# Newton Internet Enabler (NIE) — developer reference

Apple's NewtonScript API documentation and DTS sample code for the Newton Internet
Enabler (TCP/IP stack for Newton OS 2.x). Everything here is extracted from the
original Apple developer distributions listed under "Sources"; nothing was written
from memory. Converted text is `pdftotext -layout` output, one fenced block per
page with `<!-- page 1-N (pdf page M) -->` markers, so code listings and option
frames keep their line breaks. Listings that span a page break continue in the
next page block.

Typos in the original are preserved (for example the `'iuss` example is labelled
`"iuds"`, and callback examples mix `stat` / `status`). Cross-check option frames
against the sample code under `samples/`, which is compilable source.

## Which version

- `nie-2.0/` — "Newton Internet Enabler", API guide for NIE 2.0 (Apple, October 1997).
  Superset of 1.1: adds `InetGrabLinkVerbose` / `InetReleaseLinkVerbose`,
  `RegInetLinkStatusChange`, IP-address utility functions, multicast/broadcast
  options, Ethernet/MacIP packet sizes, more link controller error codes.
- `nie-1.1/` — "Newton Internet Enabler", API guide for NIE 1.1 (Apple, December 1996).

Both have the same file layout:

| File | Contents |
|---|---|
| `00-front-matter-preface.md` | Title, copyright, table of contents, preface |
| `01-…about….md` | Overview: Inet tool layer, Link Controller, DNS interface (2.0: also "New to NIE 2.0") |
| `02-using-nie.md` | How-to: grab link, status display, instantiate/bind/connect endpoint, send/receive (TCP and UDP), disconnect, release link, power management, DNS, option table (2.0: packet sizes, status-change registration, multicast, checking NIE is loaded) |
| `03-ref-constants-errors.md` | Status symbols, kTCP/kUDP, all error codes with descriptions |
| `04-ref-events-params-callbacks.md` | Endpoint events, linkID/clientContext/clientCallback parameters, callback formats, status frame, link entry frame, login scripts, DNS results frame |
| `05-ref-link-controller-functions.md` | Inet* link controller functions |
| `06-ref-dns-…functions.md` | DNS* functions, InetGetErrorString, InetGetExceptionError (2.0: InetObjectToString) |
| `07-ref-options.md` | Option frames: iexp, ilid, ilpt, iprf, itrs, itsv, iuds, iuss (2.0: iexn, iumc, iubc) |
| `08-summary.md` | Error constant list, function prototypes (2.0: Internet Setup soup) |
| `09-index.md` | Index |

## samples/

Text files are converted from Mac Roman / CRLF to UTF-8 / LF with tabs expanded;
content is otherwise unchanged.

| Path | What it is | From |
|---|---|---|
| `nie11-README.txt` | NIE 1.1 developer release notes, known limitations | NIEDVLPR.EXE `n11read.txt` |
| `nie11-include/InetConstants.txt` | NTK include file: kTCP/kUDP, `kGetEndpointConfigOptions`, `kINetBindOptions`, `kTCPConnectOptions`, `kTCPListenOptions`, UDP options, IP string helpers | NIEDVLPR.EXE `incldfls/intcnstn.txt` |
| `nie11-include/InetErrors.txt` | NTK include file: `kGetInetErrorStr`, `kGetExceptionError` | NIEDVLPR.EXE `incldfls/inetrrrs.txt` |
| `nie11-thumb-7/thumb.txt` | DTS sample "Thumb" v7: Finger client over TCP (grab link, DNS, instantiate, bind, connect, I/O, disconnect, release) as a protoFSM state machine; NTK text export of the whole project | NIEDVLPR.EXE `samplecd/thumb-7/` |
| `nie11-commsfsm-5/commsfsm.txt` | DTS sample "Comms FSM" v5: whole endpoint lifecycle as an FSM (not NIE specific) | NIEDVLPR.EXE |
| `nie11-altered-states/`, `nie11-protofsm-6/README-protoFSM.txt` | protoFSM example and documentation | NIEDVLPR.EXE |
| `nie11-simple-setup-template/` | How to build an Internet Setup link template package | NIEDVLPR.EXE |
| `nie10-nettest/` | NIE 1.0 "NetTest" sample text sources: Inet option builders, constants, errors (main layout is binary and not included) | NIEGOODS.ZIP |
| `nie10-thumb-4/THUMB.TXT` | Thumb v4 for NIE 1.0 | NIEGOODS.ZIP |
| `nie10-isp-template/TEMPLATS.TXT` | ISP template sample for NIE 1.0 | NIEGOODS.ZIP |
| `nie20-README.txt` | NIE 2.0 "Developer Goodies" readme: new and deprecated calls | nie2devin.zip |
| `nie20-docs/NIE-public-platform-API.txt` | NTK platform-file definitions: argument counts and help strings for every NIE 2.0 global function | nie2devin.zip `NIEPBAPI.TXT` |
| `nie20-docs/UnitFSM-documentation.txt` | Documentation for the unitFSM proto shipped with NIE 2.0 | nie2devin.zip `UNTFSMDC.TXT` |
| `nie20-thumb-11/*.LYT.strings.txt` | DTS sample "Thumb" v11 for NIE 2.0. The distribution has only binary NTK layout (NSOF) files, no text export; these are the UTF-16 string runs (method source, slot values) dumped in file order. `THMBNDPN.LYT.strings.txt` has the endpoint option frames; `THUMBFSM.LYT.strings.txt` the link/DNS/I-O state machine | nie2devin.zip `THUMB-11/` |
| `nie20-nettime-3/` | DTS sample "RFC 868 NetTime" v3 (uses RegInetLinkStatusChange): string dumps of layouts plus text files | nie2devin.zip `NETTIME3/` |

## secondary/

| File | What it is | Source URL |
|---|---|---|
| `develop29-using-nie-to-create-a-web-server.md` | Ray Rischpater, "Using Newton Internet Enabler to Create a Web Server", *develop* issue 29 (March 1997); text rendition of the HTML mirror. Shows a TCP listen-side server (nHTTPd) | https://gferrara.github.io/apple-develop-articles/1997/march_97_using_newton_internet_enabler_to_create_a_web_server.html |

## source/ — originals, as downloaded or extracted

| File | What it is | Source URL |
|---|---|---|
| `nie11api.pdf` | NIE 1.1 API guide (105 pages), extracted from NIEDVLPR.EXE | (inside next row) |
| `NIEDVLPR.EXE` | "NIE 1.1 Developer" distribution for Windows; a zip containing a second zip named `DATA` with the PDF, include files and samples | http://www.unna.org/unna/apple/development/NIE1.x/NIEDVLPR.EXE |
| `NIEGOODS.ZIP` | "NIE Developer Goodies" for NIE 1.0 (same zip-in-zip layout) | http://www.unna.org/unna/apple/development/NIE1.x/NIEGOODS.ZIP |
| `NIE2API.PDF` | NIE 2.0 API guide (124 pages), extracted from nie2devin.zip | (inside next row) |
| `nie2devin.zip` | "NIE 2.0 Developer Goodies" for Windows: zip holding `nie2devin.exe`, an Installer VISE self-extractor. Its payload is raw deflate with each byte pair swapped; file table is in the catalog near the end of the stub | http://www.unna.org/unna/development/nie2devin.zip |
| `develop29-rischpater-nie-web-server.html` | Original HTML of the article in `secondary/` | see above |

Not downloaded: the Mac versions of the same kits in
http://www.unna.org/view.php?/apple/development/NIE1.x (`NIE_1.1_Developer.sea.hqx`,
`NIE_Developer_Goodies.sea.hqx`), and the end-user guides
(`http://www.unna.org/unna/apple/software/Internet/NIE2/nie20_ug.pdf`).
