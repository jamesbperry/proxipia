// NPR's front page, sections and stories; the general extraction takes the rest.
// Books We Love (apps.npr.org/best-books) is one page that redraws itself as the part of
// the address after the # changes, so the script waits for the view the address names.
//
// @match ^https://www\.npr\.org/(\?.*)?$
// @match ^https://www\.npr\.org/sections/[^/]+/?(\?.*)?$
// @match ^https://www\.npr\.org/(sections/[^/]+/)?\d{4}/\d\d/\d\d/
// @sample https://www.npr.org/
// @sample https://www.npr.org/sections/politics/
// @takes https://www.npr.org/2026/12/22/nx-s1-6088752/red-cross-dc-hq-trump-library
// @leaves https://www.npr.org/podcasts/510355/considerthis
// @match ^https://apps\.npr\.org/best-books/(index\.html)?(\?[^#]*)?(#.*)?$
// @sample https://apps.npr.org/best-books/
// @takes https://apps.npr.org/best-books/#view=covers&year=2026
// @takes https://apps.npr.org/best-books/#year=2026&book=174
// @leaves https://apps.npr.org/best-books/about.html
async (h) => {
  const page = h.page();

  const logo = (width, home) => {
    const picture = h.logo(document.querySelector('.navigation__home a, header a[href="/"]'), width, { alt: 'NPR' });
    const plate = picture || '<h2 data-center="1">NPR</h2>';
    page.add(home ? h.link('https://www.npr.org/', plate) : plate);
  };

  // NPR's resizer serves the width asked for.
  const sized = (img, width) => {
    const r = img.getBoundingClientRect();
    const shape = r.width > 1 && r.height > 1 ? r.height / r.width : img.naturalWidth ? img.naturalHeight / img.naturalWidth : 9 / 16;
    const src = (img.currentSrc || img.src).replace(/\/resize\/\d+(x\d+!?)?\//, '/resize/' + width * 2 + '/');
    return h.picture(src, width, width * shape, img.alt);
  };

  // A card carries two crops and hides one.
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
    // The local station's headlines: added once the page knows the station.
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

  // ---- Books We Love ----

  const books = async () => {
    const here = location.origin + location.pathname;
    const at = hash => here + (hash.startsWith('#') ? hash : '#' + hash);
    // The kinds of book last chosen persist until a fresh load, and no address clears them:
    // a query the site ignores makes a different address, so a fresh load.
    const whole = hash => here + '?all#' + hash;
    const asked = new URLSearchParams(location.hash.slice(1));
    const shelf = document.querySelector('section.catalog');
    const one = document.querySelector('.book-detail-wrap');
    const picks = document.querySelector('.reviewer-detail-wrap');
    if (!shelf || !one || !picks) return null;
    const want = asked.get('book') ? one : asked.get('reviewer') ? picks : shelf;
    // The view is drawn a moment after the address changes, and controls are greyed while a
    // year is fetched: wait until the view is up and has stopped changing.
    let before = '', still = 0;
    for (let n = 0; n < 50 && still < 3; n++) {
      await new Promise(done => setTimeout(done, 100));
      const now = h.shown(want) && !document.querySelector('fieldset.years input:disabled') ? want.textContent.length + ':' + want.querySelectorAll('.hidden').length : '';
      still = now && now === before ? still + 1 : 0;
      before = now;
    }
    if (!h.shown(want)) return null;

    const year = (document.querySelector('fieldset.years input:checked') || {}).value || asked.get('year') || '';
    const plate = home => {
      const name = '<h2 data-center="1" data-plain-links="1">' + (home ? h.link(whole('view=covers&year=' + year), 'Books We Love') : 'Books We Love') + '</h2>';
      page.add(home ? name : '<h1 data-center="1">Books We Love</h1><p data-center="1"><i>Great reads, thoughtfully curated by NPR</i></p>');
      page.add('<hr>');
    };
    // Covers are drawn small: the shelf has hundreds.
    const cover = (img, width) => {
      if (!img || !img.getAttribute('src')) return '';
      const w = +img.getAttribute('width') || img.naturalWidth, t = +img.getAttribute('height') || img.naturalHeight;
      const r = img.getBoundingClientRect();
      const shape = w && t ? t / w : r.width > 1 && r.height > 1 ? r.height / r.width : 1.5;
      return h.picture(img.src, width, width * shape, img.alt || '');
    };

    if (want === one) {
      const title = h.text(one.querySelector('h2.title'));
      if (!title) return null;
      plate(true);
      page.add('<h1>' + h.esc(title) + '</h1>');
      const author = h.text(one.querySelector('h3.author'));
      if (author) page.add('<p><b>by ' + h.esc(author) + '</b></p>');
      page.add(cover(one.querySelector('img.cover'), 140));
      for (const part of one.querySelectorAll('.book-detail > div:not(.book-top)')) {
        for (const p of part.querySelectorAll(':scope > p')) if (h.text(p)) page.add('<p>' + h.inline(p) + '</p>');
        const who = part.querySelector('.reviewer');
        if (who) {
          const copy = who.cloneNode(true);
          const more = copy.querySelector('.picks a[href]');
          copy.querySelectorAll('.picks').forEach(x => x.remove());
          const line = h.text(copy).replace(/\s+,/g, ',').replace(/^[\u2014-]\s*/, '');
          const moreAt = who.querySelector('.picks a[href]');
          page.add('<p><i>\u2014 ' + h.esc(line) + '</i>' + (moreAt && more ? ' \u00b7 ' + h.link(moreAt.href, h.esc(h.text(moreAt))) : '') + '</p>');
        }
      }
      const related = [...one.querySelectorAll('ul.links a[href]')].filter(a => h.shown(a) && h.text(a));
      if (related.length) page.add('<ul>' + related.map(a => '<li>' + h.link(a.href, h.esc(h.text(a))) + '</li>').join('') + '</ul>');
      const tags = [...one.querySelectorAll('ul.tags a[href]')].filter(a => h.text(a));
      if (tags.length) page.add('<p><i>More like it:</i> ' + tags.map(a => h.link(a.href, h.esc(h.text(a)))).join(' \u00b7 ') + '</p>');
      const get = [...one.querySelectorAll('ul.get-this-book a[href]')].filter(a => h.shown(a) && h.text(a));
      if (get.length) page.add('<p><i>Get this book:</i> ' + get.map(a => h.link(a.href, h.esc(h.text(a)))).join(' \u00b7 ') + '</p>');
      page.rule();
      // "Back to shelf" is left out: it loads the shelf afresh, from the top and in another
      // order. The Newton's Back button shows it as it was left.
      const turn = [one.querySelector('.book-nav .previous a[href]'), one.querySelector('.book-nav .next a[href]')]
        .filter(a => a && h.text(a)).map(a => h.link(a.href, h.esc(h.text(a).replace(/[\u2039\u203a]/g, '').trim())));
      if (turn.length) page.add('<p data-center="1">' + turn.join(' \u00b7 ') + '</p>');
      return title + ' : Books We Love : NPR';
    }

    const titles = (items, most) => {
      let shown = 0;
      for (const li of items) {
        const a = li.querySelector('a[href]');
        const title = h.text(li.querySelector('.title'));
        if (!a || !title) continue;
        if (shown++ >= most) continue;
        page.add('<p data-plain-links="1"><b>' + h.link(a.href, h.esc(title)) + '</b> <i>' + h.esc(h.text(li.querySelector('.author'))) + '</i></p>');
      }
      return shown;
    };

    if (want === picks) {
      const name = h.text(picks.querySelector('h2'));
      if (!name) return null;
      plate(true);
      page.add('<h1>' + h.esc(name) + '</h1>');
      const about = picks.querySelector('.reviewer-title a[href]');
      const count = h.text(picks.querySelector('.reviewer-detail > h3'));
      page.add('<p>' + [count ? '<i>' + h.esc(count) + '</i>' : '', about ? h.link(about.href, h.esc(h.text(about))) : h.esc(h.text(picks.querySelector('.reviewer-title')))].filter(Boolean).join(' \u00b7 ') + '</p>');
      page.rule();
      const all = titles(picks.querySelectorAll('.reviewer-books li'), 100);
      if (all > 100) page.add('<p><i>The first 100 of ' + all + ' are shown.</i></p>');
      return name + ' : Books We Love : NPR';
    }

    plate(false);
    const list = h.shown(shelf.querySelector('.catalog-list'));
    const chosen = [...document.querySelectorAll('#filters fieldset.tags input:checked')];
    const label = input => input.labels && input.labels[0] ? h.text(input.labels[0]) : input.value;
    const view = (y, tags, as) => {
      const hash = 'view=' + (as || (list ? 'list' : 'covers')) + '&year=' + y;
      return tags.length ? at(hash + '&tags=' + tags.map(t => encodeURIComponent(t).replace(/%20/g, '+')).join('%7C')) : whole(hash);
    };
    const years = [...document.querySelectorAll('fieldset.years input')].map(i => i.value).filter(Boolean);
    if (years.length) page.add('<p data-center="1">' + years.map(y => y === year ? '<b>' + y + '</b>' : h.link(view(y, []), y)).join(' \u00b7 ') + '</p><hr>');

    const items = list
      ? [...shelf.querySelectorAll('.catalog-list li')].filter(h.shown)
      : [...shelf.querySelectorAll('ul.catalog-covers li.book-container')].filter(li => !li.classList.contains('hidden') && h.shown(li));
    if (!items.length && !chosen.length) return null;
    const total = items.length;
    const what = chosen.length ? chosen.map(label).join(' + ') : 'All the books of ' + year;
    page.add('<h3 data-center="1">' + h.esc(what.toUpperCase()) + '</h3>');
    const other = h.link(view(year, chosen.map(i => i.value), list ? 'covers' : 'list'), list ? 'Show covers' : 'Show as a list');
    page.add('<p data-center="1"><i>' + total + (total === 1 ? ' book' : ' books') + '</i> \u00b7 ' + other + (chosen.length ? ' \u00b7 ' + h.link(view(year, []), 'All books') : '') + '</p><hr>');

    const MOST = list ? 100 : 24;
    if (list) titles(items, MOST);
    else {
      let n = 0;
      for (const li of items) {
        if (n++ >= MOST) break;
        const a = li.querySelector('a.cover-link[href]');
        const title = h.text(li.querySelector('.cover-text b'));
        if (!a || !title) continue;
        if (n > 1) page.rule();
        const copy = li.querySelector('.cover-text').cloneNode(true);
        copy.querySelectorAll('b').forEach(b => b.remove());
        page.add(h.link(a.href, cover(li.querySelector('img.cover'), 120)));
        page.head('h3', a.href, title);
        if (h.text(copy)) page.add('<p><i>' + h.esc(h.text(copy)) + '</i></p>');
      }
    }
    page.rule();
    if (total > MOST) {
      page.add('<p><i>The first ' + MOST + ' of ' + total + ' books are shown.</i> ' +
        (list ? 'Choose a kind of book for a shorter shelf:' : other + ' for more of them, or choose a kind of book:') + '</p>');
    } else page.add('<p>Kinds of book:</p>');
    const kinds = [...document.querySelectorAll('#filters fieldset.tags input[type="checkbox"]')].filter(i => i.value && !i.checked);
    if (kinds.length) page.add('<p>' + kinds.map(i => h.link(view(year, [i.value]), h.esc(label(i)))).join(' \u00b7 ') + '</p>');
    const out = [...document.querySelectorAll('header.hero ul.outbound a[href]')].filter(a => h.text(a));
    if (out.length) { page.rule(); page.add('<p data-center="1">' + out.map(a => h.link(a.href, h.esc(h.text(a)))).join(' \u00b7 ') + '</p>'); }
    return (chosen.length ? what + ' : ' : '') + 'Books We Love ' + year + ' : NPR';
  };

  if (location.hostname === 'apps.npr.org') {
    const title = await books();
    return title ? { title, html: page.html() } : null;
  }

  const path = location.pathname;
  const title = path === '/' ? front() : /^\/sections\/[^/]+\/?$/.test(path) ? section() : story();
  return title ? { title, html: page.html() } : null;
}
