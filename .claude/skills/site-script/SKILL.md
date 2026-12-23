---
name: site-script
description: Make a site read well on the Newton, or fix how one reads. Covers the cheap fixes (nothing, a clean-up rule) as well as a site script (sites/*.js), which lays a site's pages out by hand in place of the proxy's general extraction. Use when asked to make a site look better on the Newton, to "newton-ify" a site, or when a site that used to look good has gone plain.
---

# Making a site read well on the Newton

A page reaches the Newton as headings, paragraphs, lists, quotes, rules and pictures. The
proxy's general extraction makes those from any page. A **site script** is a JavaScript
function that runs in the real page, in the proxy's browser, and returns that plain HTML
itself, for the pages where the general extraction is not good enough.

Sites differ more than they are alike. Work from what the tools print about *this* site,
not from what another site did: the scripts in `sites/` are illustrations, and copying one's
selectors or layout to a new site is the commonest way to go wrong. Start from
`template.js` in this folder.

## First: does it need a script?

Take one page of each kind the site has (its front page, a listing, an article or thread)
and run `bin/site-snap URL FOLDER general` (without `quick` for the first kind of page, so
there is a `real.png` to look at). Read `outline.txt` against the real page and ask what a
reader uses there that the outline has lost or scattered: the facts that tell one item
from the next (scores, counts, dates, who), which thing is the lead, what belongs together.
The "text: N%" line does not answer this: it counts long lines, so a page can score 98%
with every count gone and each tag on a line of its own. Then choose the least that works,
per kind of page:

1. **Nothing.** The outline already reads in order with the title, the text and the
   pictures. Long articles, documentation and reference pages usually do.
2. **A clean-up rule.** The page is right except for some boxes: a consent notice, "skip to
   content" links, a sign-up panel. A rule removes them (`site##SELECTOR`, or
   `site##:text(a phrase)`, in `~/.proxipia/rules.txt`). Try one with `bin/site-snap URL
   FOLDER general quick 'rule=SELECTOR'` and check in the outline that it took nothing else
   with it. The rules file is the user's: propose the rule and let them add it, or ask.
3. **A script**, when order or weight is wrong: a page of things alike (stories, posts,
   results, rows) that came out as one lump, a wall of links, or stripped of what tells one
   item from the next; or a page whose identity (a nameplate, a lead picture) is lost.

A script for the listings and nothing for the articles is a common and good answer.

## The tools

The proxy must be running on this Mac (the user usually has it up). Give output folders in
the scratchpad. Every tool reads the page once.

- `bin/site-snap URL FOLDER [general] [quick] [script=FILE] [rule=RULE]` prints which script
  took the page and how long it ran, `SCRIPT FAILED` and why, counts, warnings (`!` lines)
  and the longest lines a reader sees that the Newton version lacks. A script that returns
  `null` is reported as having left the page alone, which is right for a page it should
  not take. It writes `outline.txt` (one line a block: kind, marks such as the number of
  links, how it begins), `page.html`, `missing.txt` (all the lacking lines), `seen.txt`
  (the real page's text) and, unless `quick`, `real.png` and `newton-N.png` (a likeness of
  the Newton's screen). `bin/site-missing URL` is the same with a long list and no files.
- `bin/site-probe URL` prints how the page is built: REPEATS and ROWS (what the page has
  many of, and the box around one), RUNNING TEXT (where paragraphs live), SCROLLING (whether
  more loads late), tags, test ids, classes, headings, logo candidates, data in the page.
  `bin/site-probe URL SELECTOR [COUNT [UP]]` prints the element tree of the first matches
  and what stands beside each. `bin/site-probe URL js:@FILE` prints the value of an
  expression kept in a file (it may use `h` and `await`, and return an object of several
  answers at once: each probe is a page load). `bin/site-probe helpers` lists the helpers.
- `bin/site-check [NAME]` reads every `@sample` page of the scripts and prints a line for
  each. Run it after changing a helper, and when a site has gone plain on the Newton.

Work in text, look in pictures. `quick` with `outline.txt` adds almost nothing to the
page's own load and is cheap to read; pictures cost several times more of both. Look at
`real.png` once at the start to learn what the page is, and at the likeness when the
outline already reads right, to judge weight and pictures.

`script=FILE` runs a draft from anywhere, so a script goes into `sites/` only when it works.

## Method

For each kind of page that needs a script:

1. **See the real page** (`bin/site-snap URL FOLDER general`, read `real.png`). Write down,
   in a line or two, what a reader recognises it by and the order things matter in. That
   is the specification; the rest is fetching.
2. **Probe.** Read REPEATS, ROWS and RUNNING TEXT first: they usually name the item and the
   body outright. REPEATS is built from links, so on a page of posts or comments it may
   lead with dates or addresses inside them; there ROWS names the item. Then print the tree of one item (`bin/site-probe URL 'ITEM' 1 0`) and of
   one that differs (the lead item, one without a picture). Take every selector from what
   the tree shows. A selector written from memory of how such sites are usually built is a
   guess, and a guess fails silently: the text is simply absent. When the tree ends with
   "more elements not shown", probe a selector further in. When the tree leaves a doubt
   (is this shown? which of two copies?), settle it with a `js:@FILE` expression.
3. **Write a draft** from `template.js`, in the scratchpad. Decide the kind of page by what
   it holds, and return `null` for anything unrecognised.
4. **Loop on `quick`**: snap with `script=`, read the summary and the top of `outline.txt`,
   fix, repeat. Clear `SCRIPT FAILED` first, then the `!` lines, then the missing list.
5. **Read the missing list as a list**, in `missing.txt`: the summary prints the longest
   lines, which are usually the cookie notice and the footer. Each line is a headline,
   summary or paragraph to fetch, or something left out on purpose (navigation, adverts,
   credits, footers, the later paragraphs of a post shown as an excerpt). The percentage
   only summarises; it is low on any page with a long footer or sidebar. It lists text a
   screen reader gets as well, and cannot see short facts: check those against the page.
6. **Look at the likeness** once the outline is right. Check weight (is the most important
   thing the biggest?), that pictures are the ones that matter, and that nothing reads as a
   wall.
7. **Try other pages of the same kind**: a second and third item, another section, one
   with no picture, a very long one, a very short one. This is where a script written
   against one page shows it.
8. **Move it into `sites/`** with its header lines: `@match` for what it takes, `@sample`
   for pages that are always there (front page, a listing), `@takes` for one of each other
   kind (an article), `@leaves` for addresses of the same site it must not take (accounts,
   search, tools). `./gradlew :proxy:test` checks all of them against every script.
9. **Tell the user** what to load on the Newton and what to look for. The likeness is drawn
   in Mac fonts; only they can see the real thing.

## Choosing what to hold on to

A script breaks when the site changes what it was holding on to. From steadiest to least:

- the page's own data, when it carries one (the probe's DATA IN THE PAGE and JSON-LD
  lines; attributes on custom elements), but only for what the reader's page also shows;
- meaning in the markup: `article`, `h1` to `h3`, `time`, `figure`, `figcaption`, `nav`,
  `[role]`, `[itemprop]`, `data-testid`, ids, address patterns in `href`;
- class names a person wrote (`headline`, `byline`, `comment`);
- position (the second `div`, the row after this one), which is sometimes all there is, as
  on pages built from tables; say so in a comment;
- never: class names a build made (`css-1x2y3z`, `sc-abc`) or that only style
  (`mx-auto`, `md:flex`, `text-gray-100`). The probe hides these.

Prefer one mark every item has and `h.card(mark, MARK)` for the box around it, over a
selector for the box itself: boxes change more than headlines do.

Accept less rather than hold on to something fragile. A listing with headline and summary
that lasts a year beats one with five more facts that lasts a month.

## Shapes of page

**Things alike** (front page, section, feed, search results, forum index). Walk the items
in page order. Give each the same parts in the same order: a small label if the page has
one, the headline as a link, a picture only if the page shows it wide, a summary, one line
of facts (who, when, how many replies) in italics. Rules between items. Weight follows the
page: the item the page leads with is `h1`, ones it gives a wide picture `h2`, the rest
`h3`; where the page treats all alike (a feed), so does the script. Section names between
groups are centred capitals, held back until an item follows so that an empty group leaves
no bare heading. Leave out repeats (compare addresses without their query). End with the
page's own "more" link when it has one.

**Running text** (article, post, entry, documentation). Where it came from (a small link
home), the title, a summary if there is one, the lead picture and caption, who and when,
then `h.flow(body, {skip, each})`. `skip` drops adverts and sign-up boxes; `each` handles
the site's own boxes (a related-story pointer becomes one "See also" line; return `''` to
drop one).

**Conversation** (comments, replies, a thread). The post first, then each top-level
comment after a rule with who and when in bold, and replies inside `<blockquote>`, which
sets them in from the margin; one level of indent is all the screen affords, so mark deeper
replies in words ("to NAME") or leave them out. Nesting may be in the markup, in an
attribute, or only in an indent: look at two comments of different depth. Text inside a
reply may have headings of its own, which `h.flow` makes `h3`: give each reply's own line
more weight than that (`h2`), or pass `headings: 'bold'`. Bold at body size is faint in
the likeness, so do not rely on it alone to mark where a reply begins.

**Long pages.** A Newton reader pages through four or five parts, not twenty. For a
thread or a feed, show the first of it (so many items, so many levels) and end with a line
saying what was shown of how much ("The first 10 of 34 answers are shown."). If the page's
own "more" link would skip what was cut, say that too or leave the link out. Do not cut an
article.

**The name of the place.** A nameplate or logo, where the site has one a reader would
know: `h.logo(el, width, {ink})`, full width and unlinked on the front page, small and
linked home elsewhere. A site with no mark a reader would miss gets its name as a centred
heading, which is always acceptable. Use `serif: true` only where the site itself is set in serif.

## Things that go wrong on any site

- **Text that is there and not found.** Facts in the row after the one matched, a summary
  in a sibling and not inside the link's box, content inside a shadow root (`h.all`
  reaches in; `querySelectorAll` does not) or another site's frame (out of reach). The
  tree view shows all of these.
- **Text that is found and not shown to the reader.** Pages keep hidden copies: a phone
  layout and a wide one, collapsed sections, text for screen readers, the rest of a
  paywalled article. Check `h.shown(el)`, and see "Only what the reader was given". The
  tree marks hidden boxes; a count of matches that is double what the page shows is the
  other sign.
- **What loads late.** If the probe's SCROLLING line says more arrives, `await
  h.scrolled(12)` first (the script must be `async`); about 150 ms a screen, so not for
  pages that do not need it. Pictures may keep their address in `data-src` until then.
- **Pictures.** One to a row, never beside text, so only those the page shows wide (200
  pixels or so) earn a row; thumbnails and avatars are left out. Where a picture server
  takes a size in the address, ask for about twice what the Newton shows, and check that
  the address exists before relying on it.
- **Doubles.** The same story in two places, a headline that is also its picture's link,
  a title repeated in a sticky bar. The warnings name them.
- **The page varies.** Signed in or out, a consent notice up or dismissed, an experiment.
  A script should give a sensible page in each state it meets, and `null` when it cannot.
- **It throws on the page you did not try.** Every `querySelector` can return nothing.
  `h.text(null)` is `''`; guard the rest.

## Only what the reader was given

A script shows what the page shows this reader, no more. Do not sign in, click through a
paywall or a consent notice, read text the page is hiding, or fetch what the page did not.
When a page stops early for people who are not signed in, show what there is and say so in
one line.

## What the Newton can show

Headings in three sizes, paragraphs, list items, quotes (set in from the margin), rules,
pictures in 16 grays, tables of a few columns, links, bold and italic. A block or picture
can be centred (`data-center`), a block set in serif (`data-serif`, or `serif: true` for
the page), and a heading's links left without underlines (`data-plain-links`, which
`page.head` sets). The screen is 320 pixels wide, 312 for a picture. The proxy cuts text
down to Latin characters: `·` and accents survive, typographic quotes and dashes become
plain ones, emoji go.

## Reference

- `template.js` here: the skeleton to start from. `probe.js`: what `bin/site-probe` runs.
- `bin/site-probe helpers`: the helpers (`h`), each with a line of explanation; their
  source is `SITE_HELPERS` in `proxy/.../Renderer.kt`. `SiteScripts.kt`: the file format and header lines. A script is read afresh
  for every page; a change to the helpers needs a rebuild and a restart of the proxy, then
  `bin/site-check`.
- `sites/*.js`, for how a particular problem was solved, once you know which problem you
  have: a nameplate drawn from a stylesheet and a check that a picture crop exists
  (`nytimes.js`); a note where a page stops for readers not signed in (`wsj.js`); a logo
  that is a picture file, and related links as one line (`npr.js`); facts read from custom
  elements' attributes, shadow roots, and replies set in (`reddit.js`).
