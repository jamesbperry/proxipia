// SITE NAME: which kinds of page this lays out, and what a reader recognises each by.
// Copy to a draft, fill in what is in CAPITALS from what bin/site-probe prints, and delete
// the kinds of page the site does not have. Try it with bin/site-snap URL FOLDER script=FILE.
// @match ^https://www\.EXAMPLE\.com/
// @sample https://www.EXAMPLE.com/
// @leaves https://www.EXAMPLE.com/ACCOUNT
async (h) => {
  const page = h.page();

  // A page of running text (an article, a post, an entry): decided by what the page holds,
  // not by its address.
  const body = document.querySelector('BODY-SELECTOR');          // from RUNNING TEXT in the probe
  if (body && body.querySelectorAll('p').length >= 2) {
    const title = h.text(document.querySelector('h1'));
    page.add('<p>' + h.link(location.origin + '/', 'SITE NAME') + '</p>');
    page.head('h1', null, title);
    // In reading order: a summary, the lead picture and its caption, who and when.
    const when = document.querySelector('time');
    if (when) page.add('<p><i>' + h.esc(h.ago(when)) + '</i></p>');
    page.add(h.flow(body, {
      skip: 'ADVERT-AND-SIGN-UP-SELECTORS',
      // each: el => el.matches('SITE-OWN-BOX') ? '<p>...</p>' : undefined,   // '' drops it
    }));
    return { title, html: page.html() };
  }

  // A page of things alike (a front page, a section, a feed, results): one mark every item
  // has, walked in page order, the rest taken from the box around it.
  // await h.scrolled(12);                    // only if the probe's SCROLLING line says so
  const MARK = 'ITEM-MARK-SELECTOR';          // from REPEATS or ROWS in the probe
  const items = h.all(MARK);
  if (items.length >= 5) {
    page.head('h1', null, 'SITE NAME', true);
    const had = new Set();
    for (const mark of items) {
      const box = h.card(mark, MARK);
      const a = mark.matches('a[href]') ? mark : mark.querySelector('a[href]');
      if (!a || had.has(a.href.split('?')[0])) continue;
      had.add(a.href.split('?')[0]);
      page.rule();
      page.head('h3', a.href, h.text(a));
      const summary = h.text(box.querySelector('SUMMARY-SELECTOR'));
      if (summary) page.add('<p>' + h.esc(summary) + '</p>');
    }
    return { title: document.title, html: page.html() };
  }

  // Anything else is left to the general extraction, which beats a half-empty page.
  return null;
}
