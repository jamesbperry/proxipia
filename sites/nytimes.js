// The New York Times, laid out as a newspaper: the nameplate, serif type, and each kind of
// page (front page, section, article, live coverage) in its own shape. The general extraction takes any page this does not recognise.
//
// @match ^https://www\.nytimes\.com/(\?.*)?$
// @match ^https://www\.nytimes\.com/section/
// @match ^https://www\.nytimes\.com/\d{4}/\d\d/\d\d/.+\.html
// @match ^https://www\.nytimes\.com/live/\d{4}/\d\d/\d\d/
// @sample https://www.nytimes.com/
// @sample https://www.nytimes.com/section/technology
// @takes https://www.nytimes.com/live/2026/12/22/us/some-story
// @takes https://www.nytimes.com/2026/12/22/us/some-story.html
// @leaves https://www.nytimes.com/games/wordle
async (h) => {
  const out = [];
  let lastWasRule = true;
  const push = html => { if (html) { out.push(html); lastWasRule = false; } };
  const rule = () => { if (!lastWasRule) { out.push('<hr>'); lastWasRule = true; } };

  // The nameplate: full size on the front page, smaller and a way home everywhere else.
  const nameplate = (width, home) => {
    const logo = document.querySelector('a[data-testid="masthead-mobile-logo"] svg, [data-testid="masthead-logo"] svg, header a[href="/"] svg');
    const picture = h.svg(logo, width).replace('<img ', '<img data-center="1" ');
    const plate = picture || '<h2 data-center="1">The New York Times</h2>';
    out.push(home ? '<a href="https://www.nytimes.com/">' + plate + '</a>' : plate);
  };

  // The Times serves every photograph in several crops. Its phone pages use square ones;
  // these suit the screen better.
  const crop = (img, name) => {
    const src = (img.currentSrc || img.src || '').split('?')[0];
    if (!/^https:\/\/static01\.nyt\.com\/.+\.jpg$/.test(src)) return '';
    return src.replace(/-[A-Za-z0-9]+(-v\d+)?\.jpg$/, '-' + name + '$1.jpg');
  };
  // Not every photograph has every crop, so each one asked for is tried in the page first;
  // settle() then puts in the crop, or the photograph as the page had it.
  const tried = [];
  const photo = (img, width) => {
    const src = crop(img, 'mediumThreeByTwo440');
    if (!src) return '';
    const r = img.getBoundingClientRect();
    const own = h.picture(img.currentSrc || img.src, width, r.width > 1 && r.height > 1 ? width * r.height / r.width : width, img.alt);
    const loads = new Promise(done => {
      const probe = new Image();
      probe.onload = () => done(probe.naturalWidth > 1);
      probe.onerror = () => done(false);
      setTimeout(() => done(false), 4000);
      probe.src = src;
    });
    tried.push(loads.then(ok => ok ? h.picture(src, width, width * 2 / 3, img.alt) : own));
    return '\u0000' + (tried.length - 1) + '\u0000';
  };
  const settle = async html => {
    const pictures = await Promise.all(tried);
    return html.replace(/\u0000(\d+)\u0000/g, (m, n) => pictures[+n]);
  };
  const headline = (tag, a, title) => '<' + tag + ' data-plain-links="1">' + h.link(a.href, h.esc(title)) + '</' + tag + '>';

  // Text with its links, bold and italics kept.
  const inline = el => [...el.childNodes].map(n => {
    if (n.nodeType === 3) return h.esc(n.textContent);
    if (n.nodeType !== 1) return '';
    const inner = inline(n);
    if (n.tagName === 'A' && n.href) return h.link(n.href, inner);
    if (n.tagName === 'EM' || n.tagName === 'I') return '<i>' + inner + '</i>';
    if (n.tagName === 'STRONG' || n.tagName === 'B') return '<b>' + inner + '</b>';
    return inner;
  }).join('');

  // A photograph at its own shape, with its caption and credit under it.
  const figure = fig => {
    const img = fig.querySelector('img');
    if (!img) return;
    const r = img.getBoundingClientRect();
    const src = img.currentSrc || img.src;
    const ratio = r.width > 1 && r.height > 1 ? r.height / r.width : 2 / 3;
    push(h.picture(src, 312, 312 * ratio, img.alt));
    const caption = h.text(fig.querySelector('figcaption')).replace(/^Image\s*/, '').replace(/Image?Credit\.{0,3}|Credit\.{0,3}/, ' ');
    if (caption) push('<p><i>' + h.esc(caption.replace(/\s+/g, ' ').trim()) + '</i></p>');
  };

  // Running text: paragraphs, subheadings, lists, quotes and photographs in the order they
  // fall, leaving out anything inside what skip matches. Returns how many paragraphs.
  const flow = (container, skip) => {
    let paragraphs = 0;
    for (const el of container.querySelectorAll('p, h2, h3, figure, blockquote, li')) {
      if (el.closest('aside, [data-testid="StandardAd"], [data-testid*="newsletter"], [id*="ad-"]' + (skip ? ', ' + skip : ''))) continue;
      if (el.tagName !== 'FIGURE' && el.parentElement.closest('figure, blockquote, li')) continue;
      if (el.tagName === 'FIGURE') figure(el);
      else if (el.tagName === 'P') { if (h.text(el)) { push('<p>' + inline(el) + '</p>'); paragraphs++; } }
      else if (el.tagName === 'LI') { if (h.text(el)) push('<li>' + inline(el) + '</li>'); }
      else if (el.tagName === 'BLOCKQUOTE') push('<blockquote>' + h.esc(h.text(el)) + '</blockquote>');
      else if (h.text(el)) push('<h3>' + h.esc(h.text(el)) + '</h3>');
    }
    return paragraphs;
  };

  // "Dec. 22, 2026, 5:58 p.m. ET" and "23 minutes ago" as "5:58 p.m. ET · 23 minutes ago".
  const clock = time => time ? [...time.querySelectorAll('span')].map(h.text)
    .filter(t => t && !/^Updated/.test(t)).map(t => t.replace(/^.*\d{4},\s*/, '')).join(' \u00b7 ') : '';

  const front = () => {
    nameplate(232, false);
    const date = h.text(document.querySelector('[data-testid="todays-date"]'));
    if (date) out.push('<p data-center="1"><i>' + h.esc(date) + '</i></p>');
    out.push('<hr>');
    const seen = new Set();
    let picture = null, label = '', byline = '', section = '', stories = 0;
    // The page's sections sit one inside another; the outermost hold everything once.
    const nodes = [...document.querySelectorAll('[data-testid="programming-node"]')]
      .filter(n => !n.parentElement.closest('[data-testid="programming-node"]'));
    const wanted = 'nav, figure img, p.indicate-hover, p.summary-class, hr, span[class*="statusLabel"], p[class*="opinionByline"], h2';
    for (const node of nodes) {
      for (const el of node.querySelectorAll(wanted)) {
        if (el.closest('[data-testid="StandardAd"]')) continue;
        if (el.tagName === 'NAV') {
          // A topic strip: its name, then the stories filed under it.
          const title = h.text(el.querySelector('p'));
          const links = [...el.querySelectorAll('li a')].map(a => h.link(a.href, h.esc(h.text(a)))).join(' \u00b7 ');
          if (title && links) { rule(); push('<p><b>' + h.esc(title.toUpperCase()) + '</b> ' + links + '</p>'); }
        } else if (el.tagName === 'IMG') {
          picture = el;
        } else if (el.tagName === 'HR') {
          rule();
        } else if (el.tagName === 'SPAN') {
          if (!label && !el.children.length && h.text(el).length < 24) label = h.text(el);
        } else if (el.tagName === 'H2') {
          // A part of the page: Opinion, More News and the like. It is kept until a story
          // follows, so a part still to load leaves no bare name.
          const parts = [];
          const walker = document.createTreeWalker(el, NodeFilter.SHOW_TEXT);
          while (walker.nextNode()) { const t = walker.currentNode.textContent.replace(/\s+/g, ' ').trim(); if (t) parts.push(t); }
          const name = parts.join(': ');
          if (name && name.length < 60 && !el.closest('nav')) section = name;
        } else if (/opinionByline/.test(el.className)) {
          byline = h.text(el);
        } else if (el.classList.contains('indicate-hover')) {
          const a = el.closest('a[href]');
          const title = h.text(el);
          if (!a || !title || seen.has(a.href)) { picture = null; label = ''; byline = ''; continue; }
          seen.add(a.href);
          stories++;
          const lead = picture || /featureHeadline|newsLetterSpacing/.test(el.className);
          if (section) { rule(); out.push('<h3 data-center="1">' + h.esc(section.toUpperCase()) + '</h3><hr>'); section = ''; lastWasRule = true; }
          if (picture) rule();
          if (label) push('<p><b>' + h.esc(label.toUpperCase()) + '</b></p>');
          if (byline) push('<p><i>' + h.esc(byline) + '</i></p>');
          push(headline(stories === 1 ? 'h1' : lead ? 'h2' : 'h3', a, title));
          if (picture) push(photo(picture, 312));
          picture = null; label = ''; byline = '';
        } else if (el.classList.contains('summary-class')) {
          const text = h.text(el);
          if (text) push('<p>' + h.esc(text) + '</p>');
        }
      }
    }
    return stories >= 5 ? 'The New York Times' : null;
  };

  // A section: its name under the nameplate, the highlighted stories, then the latest.
  const section = () => {
    const name = h.text(document.querySelector('h1'));
    const stories = [...document.querySelectorAll('#collection-highlights-container article, #stream-panel li article')];
    if (!name || stories.length < 3) return null;
    nameplate(150, true);
    out.push('<h1 data-center="1">' + h.esc(name) + '</h1><hr>');
    const seen = new Set();
    let latest = false, count = 0;
    for (const story of stories) {
      const a = story.querySelector('h3 a[href], a[href]');
      const title = h.text(story.querySelector('h3'));
      if (!a || !title || seen.has(a.href)) continue;
      seen.add(a.href);
      count++;
      if (!latest && story.closest('#stream-panel')) { latest = true; rule(); out.push('<h3 data-center="1">LATEST</h3><hr>'); lastWasRule = true; }
      else if (count > 1) rule();
      push(headline(count === 1 ? 'h1' : latest ? 'h3' : 'h2', a, title));
      const img = story.querySelector('figure img, img');
      if (count === 1 && img) push(photo(img, 312));
      const paragraphs = [...story.querySelectorAll('p')];
      const summary = paragraphs.find(p => !p.querySelector('[itemprop="name"], [data-testid="todays-date"]'));
      if (summary) push('<p>' + h.esc(h.text(summary)) + '</p>');
      const authors = [...story.querySelectorAll('[itemprop="name"]')].map(h.text).filter(Boolean);
      const when = h.text(story.querySelector('[data-testid="todays-date"]'));
      const credit = [authors.length ? 'By ' + authors.join(', ') : '', when].filter(Boolean).join(' \u00b7 ');
      if (credit) push('<p><i>' + h.esc(credit) + '</i></p>');
    }
    return name + ' - The New York Times';
  };

  // An article: headline, summary, the lead photograph and its caption, who wrote it and
  // when, then the text with its photographs where they fall.
  const article = () => {
    const body = document.querySelector('section[name="articleBody"]');
    const title = h.text(document.querySelector('h1[data-testid="headline"], article h1'));
    if (!body || !title) return null;
    nameplate(150, true);
    out.push('<hr>');
    push('<h1>' + h.esc(title) + '</h1>');
    const summary = h.text(document.querySelector('#article-summary'));
    if (summary) push('<p><i>' + h.esc(summary) + '</i></p>');
    const lead = document.querySelector('article header figure, header figure');
    if (lead) figure(lead);
    const authors = [...new Set([...document.querySelectorAll('article header [itemprop="name"], article header a[href*="/by/"], [class*="byline"] a[href*="/by/"]')].map(h.text).filter(Boolean))];
    const when = h.text(document.querySelector('article time, time'));
    if (authors.length) push('<p><b>By ' + h.esc(authors.join(', ')) + '</b></p>');
    if (when) push('<p>' + h.esc(when) + '</p>');
    rule();
    const paragraphs = flow(body, '');
    return paragraphs >= 2 ? title + ' - The New York Times' : null;
  };

  // Live coverage: the headline and what it is about, then each update, newest first, under
  // the time it was filed and who filed it.
  const live = () => {
    const feed = document.querySelector('#live-feed-items');
    const title = h.text(document.querySelector('article h1, h1'));
    if (!feed || !title) return null;
    nameplate(150, true);
    out.push('<hr>');
    const head = document.querySelector('article header');
    const updated = clock(head && head.querySelector('time'));
    push('<p><b>LIVE</b>' + (updated ? ' \u00b7 Updated ' + h.esc(updated) : '') + '</p>');
    push('<h1>' + h.esc(title) + '</h1>');
    const summary = h.text(head && head.querySelector('h1 ~ p'));
    if (summary) push('<p><i>' + h.esc(summary) + '</i></p>');
    const lead = head && head.querySelector('figure');
    if (lead) figure(lead);
    let updates = 0;
    for (const item of feed.querySelectorAll('[data-testid="live-blog-post"], [data-testid="reporter-update"]')) {
      if (item.parentElement.closest('[data-testid="live-blog-post"], [data-testid="reporter-update"]')) continue;
      rule();
      const byline = item.querySelector('[data-testid="live-blog-byline"]');
      const names = byline ? [...byline.querySelectorAll('p a')].map(h.text).filter(Boolean).join(', ') : '';
      const tagline = h.text(item.querySelector('[data-testid="lb-byline-tagline"]'));
      const when = clock(item.querySelector('time'));
      const pinned = item.classList.contains('pinned-post');
      const stamp = [pinned ? 'PINNED' : '', when].filter(Boolean).join(' \u00b7 ');
      if (stamp) push('<p><b>' + h.esc(stamp) + '</b></p>');
      const heading = item.querySelector('h3, h2');
      if (heading && h.text(heading)) push('<h2>' + h.esc(h.text(heading)) + '</h2>');
      if (names) push('<p><i>' + h.esc(names + (tagline ? ', ' + tagline.charAt(0).toLowerCase() + tagline.slice(1) : '')) + '</i></p>');
      heading && heading.setAttribute('data-proxipia-done', '1');
      if (flow(item, '[data-testid="live-blog-byline"], [data-proxipia-done]')) updates++;
    }
    return updates >= 1 ? title + ' - The New York Times' : null;
  };

  const path = location.pathname;
  // The front page and the sections fill in their lower parts as a reader scrolls to them.
  if (path === '/' || path.startsWith('/section/')) await h.scrolled(24);
  const title = path === '/' ? front() : path.startsWith('/section/') ? section() : path.startsWith('/live/') ? live() : article();
  return title ? settle(out.join('\n')).then(html => ({ title, html, serif: true })) : null;
}
