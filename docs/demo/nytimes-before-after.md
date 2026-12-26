# The New York Times, on a 1997 Newton

**The same two pages, with and without Proxipia's site script for the Times.**

Proxipia loads a modern web page in a desktop browser on a host machine and translates it
into a layout a MessagePad can draw. By default it treats every page the same way: all
visible content, in document order. The result is complete, but for a newspaper it is a
flat list.

A *site script* (`sites/nytimes.js`) lays out one site's pages deliberately. The
comparison below shows the effect. Every image is the Newton's own screen at twice its
size, captured on 23 December 2026 from a Newton driven entirely from the command line.
Each row shows three screens: the top of the page, then two pen drags further down.

## The front page

### Without the script

<img src="img/nyt-front-without-1.png" width="290"> <img src="img/nyt-front-without-2.png" width="290"> <img src="img/nyt-front-without-3.png" width="290">

"Skip to content", "GIVE THE TIMES", a photograph before the headline it belongs to, a
comment count standing alone as "186", and a photo timeline unrolled into bullets. All of
the text is present, but nothing about it reads as a newspaper.

### With the script

<img src="img/nyt-front-with-1.png" width="290"> <img src="img/nyt-front-with-2.png" width="290"> <img src="img/nyt-front-with-3.png" width="290">

The nameplate and the date. A kicker, a headline in serif type, its photograph, its
summary. Related links run together on one line under a rule. Secondary headlines read as
headlines. It reads as a front page.

## An article

### Without the script

<img src="img/nyt-art-without-1.png" width="290"> <img src="img/nyt-art-without-2.png" width="290"> <img src="img/nyt-art-without-3.png" width="290">

The headline starts two thirds of the way down the first screen, under the site's
navigation. The audio player's "Listen · 10:18 min" appears twice. The caption and credit
run together.

### With the script

<img src="img/nyt-art-with-1.png" width="290"> <img src="img/nyt-art-with-2.png" width="290"> <img src="img/nyt-art-with-3.png" width="290">

Nameplate, headline, the summary in italics, the photograph at full width with its caption
in italics beneath, byline in bold, date, a rule, and then the article in serif type.

## Side by side

| | Without | With |
|---|---|---|
| First thing on screen | "Skip to contentSkip to site index" | The Times nameplate |
| Front page headline | Underlined link text, below its picture | Large serif type, above its picture |
| Related links | One bullet each | One line, separated by dots |
| Article headline | Two thirds down the first screen | At the top |
| Body type | The Newton's system font | Serif |
| Caption and credit | Plain, run together | Italic, under the picture |

## How the comparison was made

The Newton here is the Einstein emulator running headless. The app was built and
installed, and the pages opened, scrolled and captured, with a single tool:

    bin/newton start
    bin/newton app
    bin/newton ns 'GetRoot().|Proxipia:TRH|:Go("https://www.nytimes.com/")'
    bin/newton wait 90                      # until the screen stops changing
    bin/newton shot front-1.png
    bin/newton drag 160 390 160 70 700      # scroll: the page follows the pen
    bin/newton shot front-2.png
    bin/newton tap 140 198                  # tap a headline to open the article

For the "without" images the script was temporarily removed while the same pages were
reloaded (the proxy re-reads `sites/` on every request), then restored. The article is the one
the tap on the front page opened. `tools/einstein-headless.md` describes the emulator.
