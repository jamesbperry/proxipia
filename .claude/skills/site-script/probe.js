// A probe, not a site script: bin/site-probe hands it to the proxy for one page and prints
// what it returns. It describes the page's structure so a site script can
// be written against it. SELECTOR and COUNT are filled in by bin/site-probe.
async (h) => {
  const SELECTOR = "__SELECTOR__", COUNT = __COUNT__, UP = __UP__;
  const lines = [];
  const say = s => lines.push(s);
  const short = (s, n) => { s = String(s || '').replace(/\s+/g, ' ').trim(); return s.length > n ? s.slice(0, n) + '…' : s; };
  // Class names that say nothing about what an element is: made by a build (css-1x2y3z), or
  // utility classes that only style it (mx-auto, md:flex, text-gray-100, relative).
  const UTILITY = /^-?(m|p)[xytblrse]?-|^(text|bg|font|flex|grid|gap|col|row|order|w|h|min|max|size|top|left|right|bottom|inset|z|leading|tracking|rounded|border|shadow|opacity|overflow|items|justify|content|self|place|space|divide|ring|transition|duration|ease|cursor|object|aspect|line-clamp|basis|grow|shrink|whitespace|break|align|float|clear|list|outline|fill|stroke|translate|scale|rotate|origin|animate|select|pointer-events|decoration|underline|sr|d|display|position|visibility)(-|$)|^(relative|absolute|fixed|sticky|static|block|inline|inline-block|inline-flex|hidden|visible|invisible|container|group|peer|uppercase|lowercase|capitalize|italic|truncate|antialiased|clearfix|row|col|active|show|fade|open|closed)$/;
  const hashed = c => /[:\/\[\]!]/.test(c) || UTILITY.test(c) || /^(css|sc|jsx|svelte)-|^_|__[A-Za-z0-9_-]{5,}$|^[a-z]{1,3}-?[0-9]/.test(c) || (/[0-9]/.test(c) && /^[A-Za-z0-9]{6,12}$/.test(c));
  const name = el => {
    let s = el.tagName.toLowerCase();
    if (el.id) s += '#' + short(el.id, 30);
    for (const a of ['data-testid', 'data-test-id', 'data-type', 'data-module', 'slot', 'role', 'itemprop', 'name'])
      if (el.getAttribute(a)) s += '[' + a + '=' + short(el.getAttribute(a), 40) + ']';
    const cls = [...el.classList].filter(c => !hashed(c)).slice(0, 3);
    if (cls.length) s += '.' + cls.join('.');
    return s;
  };
  const path = el => { const p = []; for (let e = el; e && e !== document.body && p.length < 7; e = e.parentElement || (e.getRootNode().host)) p.unshift(name(e)); return p.join(' > '); };
  const all = (sel, root) => { // through open shadow roots too
    const found = [...(root || document).querySelectorAll(sel)];
    for (const el of (root || document).querySelectorAll('*')) if (el.shadowRoot) found.push(...all(sel, el.shadowRoot));
    return found;
  };
  const tree = (el, depth, budget) => {
    if (budget.n-- <= 0) { budget.cut = (budget.cut || 0) + 1 + el.querySelectorAll('*').length; return; }
    // Its own words, with a mark where a child's words fall among them.
    const own = [...el.childNodes].map(n => n.nodeType === 3 ? n.textContent : n.nodeType === 1 && n.textContent.trim() && el.childNodes.length > 1 ? ' [' + n.tagName.toLowerCase() + '] ' : '').join('');
    const real = [...el.childNodes].some(n => n.nodeType === 3 && n.textContent.trim());
    let line = '  '.repeat(depth) + name(el);
    if (el.tagName === 'A') line += ' href=' + short(el.getAttribute('href'), 70);
    if (el.tagName === 'IMG') line += ' ' + Math.round(el.getBoundingClientRect().width) + 'x' + Math.round(el.getBoundingClientRect().height) + ' src=' + short(el.currentSrc || el.src, 90) + (el.alt ? ' alt=' + short(el.alt, 30) : '');
    if (el.tagName === 'TIME') line += ' datetime=' + el.getAttribute('datetime');
    for (const a of el.attributes || []) if (/^(post-title|author|score|comment-count|created-timestamp|permalink|content-href|post-type|depth|aria-label)$/.test(a.name)) line += ' ' + a.name + '=' + short(a.value, 60);
    if (real) line += '  "' + short(own, 70) + '"';
    // Hidden boxes (menus, tooltips, copies for another screen width) take one line each.
    if (!h.shown(el) && !el.shadowRoot) { const inside = el.querySelectorAll('*').length; say(line + '  (hidden' + (inside ? ', with ' + inside + ' inside' : '') + (el.textContent.trim() ? ': "' + short(el.textContent, 40) + '"' : '') + ')'); return; }
    say(line);
    if (el.shadowRoot) { say('  '.repeat(depth + 1) + '#shadow'); for (const k of el.shadowRoot.children) tree(k, depth + 2, budget); }
    for (const k of el.children) if (!/^(SCRIPT|STYLE|SVG|PATH|NOSCRIPT)$/i.test(k.tagName)) tree(k, depth + 1, budget);
  };
  const top = (items, n) => { const c = {}; for (const i of items) c[i] = (c[i] || 0) + 1; return Object.entries(c).sort((a, b) => b[1] - a[1]).slice(0, n).map(e => e[1] + ' ' + e[0]).join('\n  '); };

  say('URL ' + location.href); say('TITLE ' + document.title);
  if (SELECTOR.startsWith('js:')) {
    let v; try { v = await new (Object.getPrototypeOf(async function () {}).constructor)('h', 'return (' + SELECTOR.slice(3) + '\n)')(h); } catch (e) { v = 'ERROR ' + e; }
    say(typeof v === 'string' ? v : JSON.stringify(v, null, 1));
  } else if (SELECTOR) {
    const found = all(SELECTOR);
    say('SELECTOR ' + SELECTOR + ': ' + found.length + ' found');
    found.slice(0, COUNT).forEach((el, i) => { for (let u = 0; u < UP && el.parentElement; u++) el = el.parentElement; say(''); say('--- ' + (i + 1) + ': ' + path(el)); const budget = { n: 140 }; tree(el, 0, budget); if (budget.cut) say('  ... ' + budget.cut + ' more elements not shown: probe a selector further in');
      // What stands beside it: a table row's facts are often in the row after it.
      for (const [w, sib] of [['before', el.previousElementSibling], ['after', el.nextElementSibling]]) if (sib) say('  (' + w + ' it: ' + name(sib) + '  "' + short(sib.textContent, 80) + '")'); });
  } else {
    const els = all('*');
    say('ELEMENTS ' + els.length + ', text ' + document.body.innerText.length + ' chars, height ' + document.documentElement.scrollHeight);
    // What repeats: links with a headline's worth of text, grouped by where they sit. The
    // biggest groups are the page's stories, rows or posts; "card" is the box around one.
    const sel = el => { let s = el.tagName.toLowerCase(); const t = el.getAttribute('data-testid') || el.getAttribute('data-test-id'); if (t) return s + '[data-testid="' + t + '"]'; const c = [...el.classList].filter(c => !hashed(c))[0]; return c ? s + '.' + c : s; };
    const sig = a => { const p = []; for (let e = a; e && e !== document.body && p.length < 3; e = e.parentElement || e.getRootNode().host) p.unshift(sel(e)); return p.join(' > '); };
    const heads = all('a[href]').filter(a => h.shown(a) && h.text(a).length >= 25 && h.text(a).length <= 220);
    const groups = {};
    for (const a of heads) (groups[sig(a)] = groups[sig(a)] || []).push(a);
    const holds = (card, a) => { const bits = []; if (!card) return '?';
      const img = [...card.querySelectorAll('img')].map(i => Math.round(i.getBoundingClientRect().width)).filter(w => w > 0); if (img.length) bits.push('img ' + Math.max(...img) + ' wide');
      if (card.querySelector('time')) bits.push('time');
      const p = [...card.querySelectorAll('p, [class*="summary" i], [class*="desc" i], [class*="excerpt" i], [class*="dek" i]')].filter(e => !e.contains(a) && h.text(e).length > 40); if (p.length) bits.push('text in ' + sel(p[0]));
      const more = card.querySelectorAll('a[href]').length - 1; if (more > 0) bits.push(more + ' more links');
      return bits.join(', ') || 'the link alone'; };
    say('REPEATS (links with a headline\'s worth of text, by where they sit)');
    Object.entries(groups).sort((a, b) => b[1].length - a[1].length).slice(0, 8).forEach(([g, list]) => {
      if (list.length < 3) return;
      const set = new Set(list); let card = list[0];
      while (card.parentElement && card.parentElement !== document.body && ![...card.parentElement.querySelectorAll('a[href]')].some(x => x !== list[0] && set.has(x))) card = card.parentElement;
      say('  ' + list.length + ' x ' + g + '\n      "' + short(h.text(list[0]), 60) + '"\n      card: ' + name(card) + ' (' + holds(card, list[0]) + ')');
    });
    // Rows: children of one parent that are built alike and hold text (posts, comments,
    // results), whether or not they are links.
    const rows = [];
    for (const parent of els) { if (parent.children.length < 5) continue; const by = {};
      for (const k of parent.children) if (!/^(SCRIPT|STYLE|BR|OPTION|LI)$/.test(k.tagName)) (by[sel(k)] = by[sel(k)] || []).push(k);
      for (const [k, list] of Object.entries(by)) { if (list.length < 5) continue; const chars = list.slice(0, 40).reduce((n, e) => n + h.text(e).length, 0) / Math.min(40, list.length); if (chars >= 40) rows.push([list.length * Math.min(chars, 400), list.length + ' x ' + k + ' in ' + path(parent) + '  (about ' + Math.round(chars) + ' chars each)']); } }
    say('ROWS (children of one parent built alike)');
    rows.sort((a, b) => b[0] - a[0]).slice(0, 5).forEach(r => say('  ' + r[1]));
    // Where running text is: the elements that hold the most paragraphs directly.
    const homes = new Map();
    for (const p of all('p')) if (h.shown(p) && h.text(p).length > 80) { const k = p.parentElement; const v = homes.get(k) || [0, 0]; v[0]++; v[1] += h.text(p).length; homes.set(k, v); }
    say('RUNNING TEXT (elements holding paragraphs)');
    [...homes.entries()].sort((a, b) => b[1][1] - a[1][1]).slice(0, 4).forEach(([el, v]) => say('  ' + v[0] + ' paragraphs, ' + v[1] + ' chars: ' + path(el)));
    if (!homes.size) say('  none');
    // What a reader gets by scrolling: content that loads late.
    const before = [els.length, heads.length, document.documentElement.scrollHeight];
    await h.scrolled(12);
    const els2 = all('*'), heads2 = all('a[href]').filter(a => h.shown(a) && h.text(a).length >= 25 && h.text(a).length <= 220);
    say('SCROLLING 12 screens adds ' + (els2.length - before[0]) + ' elements and ' + (heads2.length - before[1]) + ' headline links; height ' + before[2] + ' -> ' + document.documentElement.scrollHeight + (els2.length - before[0] > els.length / 20 ? '  (use h.scrolled)' : '  (no need for h.scrolled)'));
    const lazy = all('img').filter(i => !i.currentSrc && (i.getAttribute('data-src') || i.getAttribute('data-lazy-src') || i.getAttribute('loading') === 'lazy')).length;
    if (lazy) say('  ' + lazy + ' pictures still have no address after scrolling (lazy: look for data-src)');
    say('TAGS\n  ' + top(els.map(e => e.tagName.toLowerCase()).filter(t => /^(article|section|main|nav|aside|header|footer|figure|figcaption|h[1-4]|time|img|picture|video|ul|ol|li|table|blockquote|p)$/.test(t) || t.includes('-')), 40));
    for (const a of ['data-testid', 'data-test-id', 'data-type', 'data-module', 'itemprop', 'role'])
      { const v = els.map(e => e.getAttribute(a)).filter(Boolean); if (v.length) say(a.toUpperCase() + '\n  ' + top(v.map(x => short(x, 50)), 30)); }
    say('IDS\n  ' + els.filter(e => e.id && !hashed(e.id) && !/[0-9]{3}/.test(e.id)).slice(0, 30).map(e => e.tagName.toLowerCase() + '#' + short(e.id, 40)).join(', '));
    say('CLASSES\n  ' + top(els.flatMap(e => [...e.classList]).filter(c => !hashed(c)), 50));
    say('HEADINGS (where each sits)');
    { const at = {}; for (const el of all('h1, h2, h3').filter(h.shown)) { const k = el.tagName + '  in ' + short(path(el.parentElement), 110); (at[k] = at[k] || []).push(el); }
      Object.entries(at).slice(0, 14).forEach(([k, list]) => say('  ' + (list.length > 1 ? list.length + ' x ' : '') + k + '  "' + short(list[0].textContent, 50) + '"')); }
    say('LOGOS'); all('header svg, a[href="/"] svg, a[href="/"] img, [class*="logo" i] svg, [class*="logo" i] img, img[alt*="logo" i]').slice(0, 8).forEach(el => { const r = el.getBoundingClientRect(); say('  ' + path(el) + ' ' + Math.round(r.width) + 'x' + Math.round(r.height)); });
    const ld = [...document.querySelectorAll('script[type="application/ld+json"]')].map(s => { try { const j = JSON.parse(s.textContent); return [].concat(j['@graph'] || j).map(x => x['@type']).join('/'); } catch (e) { return '?'; } });
    const state = ['__NEXT_DATA__', '__NUXT__', '__INITIAL_STATE__', '__APOLLO_STATE__', '__PRELOADED_STATE__', '__remixContext'].filter(k => window[k] || document.getElementById(k));
    if (state.length) say('DATA IN THE PAGE ' + state.join(', ') + ' (the page\'s own data: often easier and steadier than its elements)');
    const frames = all('iframe').filter(h.shown).length; if (frames) say('FRAMES ' + frames + ' shown (a script cannot read into another site\'s frame)');
    say('JSON-LD ' + (ld.join(', ') || 'none') + '; og:type ' + ((document.querySelector('meta[property="og:type"]') || {}).content || 'none'));
  }
  return { title: 'probe', html: '<pre>' + h.esc(lines.join('\n')) + '</pre>' };
}
