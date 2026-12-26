# Demo pages

Demonstrations of Proxipia, illustrated with the Newton's own screen. Every image is
captured from the app running in the headless emulator (`bin/newton`,
`tools/einstein-headless.md`); none are drawn or mocked up.

## Making one

    bin/newton start
    bin/newton open                          # or bin/newton app, after changing the app
    bin/newton go https://example.com/
    bin/newton shot /tmp/shots/one.png
    bin/newton drag 160 390 160 70 700       # one screen further down
    bin/newton wait; bin/newton shot /tmp/shots/two.png
    bin/newton sheet /tmp/shots/all.png /tmp/shots/*.png   # look at them together
    bin/newton double /tmp/shots/one.png docs/demo/img/topic-one.png
    tools/md2html.py docs/demo/topic.md      # topic.html beside it, to read in a browser
    bin/newton stop

- **Pictures** go in `img/`, named `topic-what.png`, at twice the screen's size
  (640 x 960, `bin/newton double`). In the page, `<img src="img/..." width="290">` sets
  three side by side and `width="300"` suits a table cell.
- **Look at every picture** before using it, and check each sentence against it. A command
  that says `ok` was sent; it does not mean the Newton did what you meant.
- **The key:** a picture of Settings shows the proxy's key. Paint over it (the field is at
  50,190 to 270,221 on the 320 x 480 screen) before the picture goes anywhere.
- **Choosing a page:** `bin/site-snap URL FOLDER quick` writes `outline.txt`, the page as
  the Newton gets it, without touching the Newton. Use it to find a page where what you
  want to show is within about ten screens of the top: there is no jump to the middle of
  a page, only one drag a screen.
- **Say how it was made.** Each page ends with the commands behind its pictures.
- The `.html` files are not kept in the repository (`.gitignore` here).

## What is known not to look right

- Characters outside the Newton's set are drawn as an empty box (the multiplication sign
  in "240 x 336", for one) or as "?" (other scripts).
- A narrow table column breaks words in the middle.
