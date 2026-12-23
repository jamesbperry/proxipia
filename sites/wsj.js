// The Wall Street Journal: the full nameplate over the front page or a section, with each
// story's label, headline, photograph, summary and the stories filed under it; an article
// as headline, summary, photograph, byline and text. It shows what the page was given: when
// the Journal holds an article back for subscribers, the opening is all there is to show.
// The general extraction takes anything else (live coverage, market data, video).
//
// @match ^https://www\.wsj\.com/(\?.*)?$
// @match ^https://www\.wsj\.com/(?!livecoverage|market-data|video|podcasts|client|subscribe|search|news/author)[a-z0-9-]+(/[a-z0-9-]+)*/?(\?.*)?$
// @sample https://www.wsj.com/
// @sample https://www.wsj.com/tech
// @takes https://www.wsj.com/health/healthcare/autism-therapy-workers-aba-training-c5345358
// @leaves https://www.wsj.com/livecoverage/stock-market-today
// @leaves https://www.wsj.com/market-data/stocks
async (h) => {
  const page = h.page();
  const HEAD = 'a[data-testid="flexcard-headline"]';
  const plain = url => url.split('?')[0].split('#')[0];

  // The phone page shows the short "WSJ" mark; the stylesheet also has the full nameplate,
  // which h.logo prefers because it is the widest.
  const nameplate = (width, home) => {
    const mark = document.querySelector('header h1 a, header a[aria-label*="Logo"], header a[href="https://www.wsj.com/"]');
    let picture = h.logo(mark, width, { ink: true, alt: 'The Wall Street Journal' });
    // Some pages (Opinion) have only the short mark, which is nearly square: draw it small.
    const size = /data-w="(\d+)" data-h="(\d+)"/.exec(picture);
    if (size && size[2] / size[1] > 0.3) picture = h.logo(mark, 64, { ink: true, alt: 'WSJ' });
    const plate = picture || '<h2 data-center="1">The Wall Street Journal</h2>';
    page.add(home ? h.link('https://www.wsj.com/', plate) : plate);
  };

  // A photograph from the Journal's picture server, asked for at twice the width shown.
  const sized = (img, width) => {
    const r = img.getBoundingClientRect();
    const shape = r.width > 1 && r.height > 1 ? r.height / r.width : 2 / 3;
    let src = img.currentSrc || img.src;
    if (/^https:\/\/images\.wsj\.net\/im-\d+/.test(src)) src = plain(src) + '?width=' + width * 2 + '&height=' + Math.round(width * 2 * shape);
    return h.picture(src, width, width * shape, '');
  };

  // The front page and the section pages are built from the same cards.
  const front = () => {
    const heads = h.all(HEAD, document.querySelector('main') || document).filter(a => a.href && h.text(a));
    if (heads.length < 5) return null;
    const name = location.pathname === '/' ? '' : h.text(document.querySelector('main h1'));
    nameplate(name ? 200 : 296, !!name);
    if (name) page.add('<h1 data-center="1">' + h.esc(name) + '</h1>');
    page.add('<hr>');
    const seen = new Set();
    const order = h.all(HEAD + ', h2', document.querySelector('main') || document);
    let part = '', stories = 0;
    for (const el of order) {
      if (el.tagName === 'H2') {
        // A part of the page (Opinion, Sports...), kept until a story follows it.
        const t = h.text(el);
        if (t && t.length < 40 && stories && h.shown(el) && !el.closest('nav, footer')) part = t;
        continue;
      }
      const title = h.text(el);
      if (!title || seen.has(plain(el.href))) continue;
      seen.add(plain(el.href));
      stories++;
      const card = h.card(el, HEAD + ', h2');
      const img = [...card.querySelectorAll('picture img, img')].find(i => h.shown(i) && i.getBoundingClientRect().width >= 200);
      if (part) { page.rule(); page.add('<h3 data-center="1">' + h.esc(part.toUpperCase()) + '</h3><hr>'); part = ''; }
      else if (stories > 1) page.rule();
      page.label(h.text(card.querySelector('[data-testid="flashline"], [data-testid="content-tag"]')));
      page.head(stories === 1 ? 'h1' : img ? 'h2' : 'h3', el.href, title);
      if (img) page.add(sized(img, 312));
      const summary = h.text(card.querySelector('[data-testid="flexcard-text"]'));
      if (summary) page.add('<p>' + h.esc(summary) + '</p>');
      const by = h.text(card.querySelector('[data-testid="byline"]'));
      if (by) page.add('<p><i>' + h.esc(by) + '</i></p>');
      // The stories filed under this one.
      const under = [...card.querySelectorAll('ul[role="list"] li a[href]')].filter(a => h.text(a) && !seen.has(plain(a.href)));
      if (under.length) page.add('<ul>' + under.map(a => { seen.add(plain(a.href)); return '<li>' + h.link(a.href, h.esc(h.text(a))) + '</li>'; }).join('') + '</ul>');
    }
    return stories >= 5 ? (name ? name + ' - WSJ' : 'The Wall Street Journal') : null;
  };

  const article = () => {
    const body = document.querySelector('main article section, article section');
    const title = h.text(document.querySelector('main h1, article h1'));
    if (!body || !title) return null;
    nameplate(200, true);
    page.add('<hr>');
    const top = document.querySelector('[data-testid="big-top"]') || document.querySelector('main');
    page.label(h.text(document.querySelector('main [data-testid="flashline"], main nav.breadcrumb li:last-child')));
    page.add('<h1>' + h.esc(title) + '</h1>');
    const dek = h.text(top.querySelector('h2, [data-testid="dek-block"]'));
    if (dek) page.add('<p><i>' + h.esc(dek) + '</i></p>');
    const lead = [...top.querySelectorAll('picture img, figure img')].find(i => h.shown(i) && !i.closest('article section') && i.getBoundingClientRect().width >= 200);
    if (lead) {
      page.add(sized(lead, 312));
      const caption = h.text(top.querySelector('[data-testid="big-top-caption"], figcaption'));
      if (caption) page.add('<p><i>' + h.esc(caption) + '</i></p>');
    }
    const names = [...new Set(h.all('main [data-testid="author-link"]').map(h.text).filter(Boolean))];
    if (names.length) page.add('<p><b>By ' + h.esc(names.length > 2 ? names.slice(0, -1).join(', ') + ' and ' + names[names.length - 1] : names.join(' and ')) + '</b></p>');
    const when = h.text(document.querySelector('main [data-testid="timestamp-text"]'));
    if (when) page.add('<p>' + h.esc(when) + '</p>');
    page.rule();
    const text = h.flow(body, {
      skip: '[data-testid="ad-container"], [class*="adWrapper"], [class*="uds-ad"], [data-testid="byline"], [data-testid="timestamp-text"]',
      each: el => {
        if (el.matches('p, h2, h3, h4, h5, h6') && !el.checkVisibility({ opacityProperty: true, visibilityProperty: true })) return '';
        if (el.matches('[data-type="image"]')) {
          const shot = [...el.querySelectorAll('img')].find(i => h.shown(i) && i.getBoundingClientRect().width >= 200);
          const words = h.text(el);
          return shot ? sized(shot, 312) + (words ? '\n<p><i>' + h.esc(words) + '</i></p>' : '') : '';
        }
        if (!el.matches('[data-type="inset"]')) return undefined;
        // An inset: the Journal's own summary, a photograph, or something (a chart, a
        // video, a sign-up) that has nothing to show here.
        const points = [...el.querySelectorAll('[data-testid="accordion-content"] li')].map(h.text).filter(Boolean);
        if (points.length) return '<p><b>' + h.esc(h.text(el.querySelector('[data-testid="accordion-control"]')) || 'Summary') + '</b></p>\n<ul>' + points.map(p => '<li>' + h.esc(p) + '</li>').join('') + '</ul>\n<hr>';
        const img = [...el.querySelectorAll('picture img, figure img')].find(i => h.shown(i) && i.getBoundingClientRect().width >= 200);
        if (!img) return '';
        const caption = h.text(el.querySelector('figcaption'));
        return sized(img, 312) + (caption ? '\n<p><i>' + h.esc(caption) + '</i></p>' : '');
      },
    });
    if (text.paragraphs < 2) return null;
    page.add(text);
    // The page says so itself when it stops early; this passes that on.
    if (!document.querySelector('article .paywall') && document.querySelector('.snippet-logo, [class*="snippet-promotion"], [id*="cx-snippet"]')) {
      page.rule();
      page.add('<p data-center="1"><i>The Journal shows the rest of this article to subscribers who are signed in.</i></p>');
    }
    return title + ' - WSJ';
  };

  const paragraphs = document.querySelectorAll('article p[data-testid="paragraph"], article p[data-type="paragraph"]').length;
  // The front page fills in its lower parts as a reader scrolls to them.
  if (paragraphs < 2) await h.scrolled(24);
  const title = paragraphs >= 2 ? article() : front();
  return title ? { title, html: page.html(), serif: true } : null;
}
