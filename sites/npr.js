// NPR: the logo, then the front page as a run of stories under their topics, a section the
// same way, and a story as headline, byline, photograph and text. The general extraction
// takes anything else (podcast pages, the player, interactives).
//
// @match ^https://www\.npr\.org/(\?.*)?$
// @match ^https://www\.npr\.org/sections/[^/]+/?(\?.*)?$
// @match ^https://www\.npr\.org/(sections/[^/]+/)?\d{4}/\d\d/\d\d/
// @sample https://www.npr.org/
// @sample https://www.npr.org/sections/politics/
// @takes https://www.npr.org/2026/12/22/nx-s1-6088752/red-cross-dc-hq-trump-library
// @leaves https://www.npr.org/podcasts/510355/considerthis
(h) => {
  const page = h.page();

  // The logo: full size on the front page, smaller and a way home everywhere else.
  const logo = (width, home) => {
    const picture = h.logo(document.querySelector('.navigation__home a, header a[href="/"]'), width, { alt: 'NPR' });
    const plate = picture || '<h2 data-center="1">NPR</h2>';
    page.add(home ? h.link('https://www.npr.org/', plate) : plate);
  };

  // A photograph NPR serves through its resizer, asked for at the width the Newton shows.
  const sized = (img, width) => {
    const r = img.getBoundingClientRect();
    const shape = r.width > 1 && r.height > 1 ? r.height / r.width : img.naturalWidth ? img.naturalHeight / img.naturalWidth : 9 / 16;
    const src = (img.currentSrc || img.src).replace(/\/resize\/\d+(x\d+!?)?\//, '/resize/' + width * 2 + '/');
    return h.picture(src, width, width * shape, img.alt);
  };

  // The photograph a card shows. A card carries two crops and hides one.
  const cardPicture = card => [...card.querySelectorAll('figure img, .item-image img')].find(h.shown);

  const front = () => {
    logo(96, false);
    page.add('<hr>');
    const seen = new Set();
    let stories = 0;
    for (const part of document.querySelectorAll('#contentWrap > *')) {
      const cards = [...part.querySelectorAll('article.c-promo-card')];
      if (!cards.length) continue;
      const name = h.text(part.querySelector(':scope > .area__title'));
      if (name) { page.rule(); page.add('<h3 data-center="1">' + h.esc(name.toUpperCase()) + '</h3><hr>'); }
      for (const card of cards) {
        const a = card.querySelector('h2 a[href]');
        const title = h.text(a);
        if (!a || !title || seen.has(a.href) || /^Sign up|newsletter$/i.test(title)) continue;
        seen.add(a.href);
        stories++;
        const img = cardPicture(card);
        const big = img && img.getBoundingClientRect().width >= 250;
        // A story with a wide photograph starts a new run; the ones beside it follow on.
        if (big && stories > 1 && !name) page.rule();
        page.label([...card.querySelectorAll('.c-promo-card__meta > *')].map(h.text).filter(Boolean).join(' \u00b7 '));
        page.head(stories === 1 ? 'h1' : big ? 'h2' : 'h3', a.href, title);
        if (big) page.add(sized(img, 312));
        const teaser = card.querySelector(':scope > p');
        if (teaser && (big || h.shown(teaser)) && h.text(teaser)) page.add('<p>' + h.esc(h.text(teaser)) + '</p>');
        // The stories filed under this one.
        const under = [...card.querySelectorAll('.c-promo-card__spike-title a[href]')].filter(s => h.text(s) && !seen.has(s.href));
        if (under.length) page.add('<ul>' + under.map(s => { seen.add(s.href); return '<li>' + h.link(s.href, h.esc(h.text(s))) + '</li>'; }).join('') + '</ul>');
      }
    }
    // The listener's own station's headlines, which the page adds once it knows the station.
    const local = [...document.querySelectorAll('#local-news-stories-mount li.local-story a[href]')].filter(a => h.text(a));
    if (local.length) {
      page.rule();
      page.add('<h3 data-center="1">LOCAL HEADLINES</h3>');
      const station = h.text(document.querySelector('#local-news-stories-mount .station-name, #local-news-stories-mount h3 ~ * a, #local-news-stories-mount a[href*="station"]'));
      if (station) page.add('<p data-center="1"><i>' + h.esc(station) + '</i></p>');
      page.add('<hr><ul>' + local.map(a => '<li>' + h.link(a.href, h.esc(h.text(a))) + '</li>').join('') + '</ul>');
    }
    return stories >= 8 ? 'NPR' : null;
  };

  // A section: its name, the featured stories, then the rest with the day each ran.
  const section = () => {
    const name = h.text(document.querySelector('header.contentheader h1, h1'));
    const items = [...document.querySelectorAll('#featured article.item, #overflow article.item, #main-section article.item')];
    if (!name || items.length < 4) return null;
    logo(72, true);
    page.add('<h1 data-center="1">' + h.esc(name) + '</h1><hr>');
    const seen = new Set();
    let count = 0;
    for (const item of items) {
      const a = item.querySelector('h2.title a[href], h2 a[href]');
      const title = h.text(a);
      if (!a || !title || seen.has(a.href)) continue;
      seen.add(a.href);
      if (count++) page.rule();
      page.label(h.text(item.querySelector('.slug')));
      page.head(count === 1 ? 'h1' : 'h2', a.href, title);
      const img = cardPicture(item);
      if (img && count <= 3) page.add(sized(img, 312));
      const teaser = item.querySelector('p.teaser');
      if (teaser) {
        const when = h.text(teaser.querySelector('time'));
        const text = h.text(teaser).replace(when, '').replace(/^\s*[\u2022\u00b7]\s*/, '').trim();
        if (text) page.add('<p>' + (when ? '<i>' + h.esc(when.replace(/\s*[\u2022\u00b7]\s*$/, '')) + '</i> \u00b7 ' : '') + h.esc(text) + '</p>');
      }
    }
    return count >= 4 ? name + ' : NPR' : null;
  };

  // A photograph in a story, with its caption and who took it.
  const figure = wrap => {
    const img = wrap.querySelector('img');
    if (!img || !h.shown(img)) return '';
    const caption = wrap.querySelector('.caption p');
    let words = '';
    if (caption) {
      const copy = caption.cloneNode(true);
      copy.querySelectorAll('b').forEach(b => b.remove());
      words = h.text(copy);
    }
    const credit = h.text(wrap.querySelector('span.credit, .credit'));
    const under = [words, credit].filter(Boolean).join(' \u2014 ');
    return sized(img, 312) + (under ? '\n<p><i>' + h.esc(under) + '</i></p>' : '');
  };

  const story = () => {
    const body = document.querySelector('#storytext');
    const title = h.text(document.querySelector('article.story .storytitle h1, article.story h1'));
    if (!body || !title) return null;
    logo(72, true);
    page.add('<hr>');
    page.label(h.text(document.querySelector('article.story .slug-wrap .slug')));
    page.add('<h1>' + h.esc(title) + '</h1>');
    const names = [...document.querySelectorAll('#storybyline .byline__name')].map(h.text).filter(Boolean);
    if (names.length) page.add('<p><b>By ' + h.esc(names.join(', ')) + '</b></p>');
    const time = document.querySelector('#story-meta time');
    const when = time ? [h.text(time.querySelector('.date')), h.text(time.querySelector('.time'))].filter(Boolean).join(', ') : '';
    const length = h.text(document.querySelector('article.story .audio-module-duration, article.story .audio-module-listen-duration')).replace(/[^\d:]/g, '');
    const facts = [when, length ? 'Heard on air, ' + length : ''].filter(Boolean).join(' \u00b7 ');
    if (facts) page.add('<p>' + h.esc(facts) + '</p>');
    page.rule();
    const text = h.flow(body, {
      skip: '.ad-wrap, .resaudio, .bucketwrap.video, .enlarge-options, .enlarge_measure, .enlarge_html, .transcript-toggle, #end-of-story-recommendations-mount, .tags, .newsletter-acquisition, .callout-end-of-story-mount-piano-wrap',
      each: el => {
        if (el.matches('.bucketwrap.image, .bucketwrap.imagecarousel, .graphic-wrapper')) return figure(el);
        if (el.matches('.bucketwrap.internallink')) {
          // A story NPR points to along the way: kept, as one line.
          const a = el.querySelector('h3:not(.slug) a[href]');
          return a ? '<p><i>See also:</i> ' + h.link(a.href, h.esc(h.text(a))) + '</p>' : '';
        }
        if (el.matches('.bucketwrap.pullquote, .pullquote')) return '<blockquote>' + h.esc(h.text(el)) + '</blockquote>';
        if (el.matches('.bucketwrap') && !h.text(el)) return '';
        return undefined;
      },
    });
    page.add(text);
    return text.paragraphs >= 2 ? title + ' : NPR' : null;
  };

  const path = location.pathname;
  const title = path === '/' ? front() : /^\/sections\/[^/]+\/?$/.test(path) ? section() : story();
  return title ? { title, html: page.html() } : null;
}
