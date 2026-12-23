// Runs in the page: returns what is visible as plain old HTML with absolute URLs.
(opts) => {
  opts = opts || {};
  const removed = new Set();
  for (const sel of opts.remove || []) {
    try { document.querySelectorAll(sel).forEach(e => removed.add(e)); } catch (e) { }
  }
  const phrases = (opts.text || []).map(p => p.toLowerCase()).filter(Boolean);
  const PHRASE_BLOCK_LIMIT = 1500;
  const bodyLength = document.body.textContent.length;

  const stable = n => !!n && n.length <= 40 && !/\d{3,}/.test(n) && /^[A-Za-z_][\w-]*$/.test(n);
  function selectorFor(el) {
    if (stable(el.id)) return '#' + el.id;
    const classes = [...el.classList].filter(stable).slice(0, 2);
    if (!classes.length) return null;
    let sel = el.tagName.toLowerCase() + classes.map(c => '.' + c).join('');
    for (let a = el.parentElement; a && a !== document.body; a = a.parentElement) {
      if (stable(a.id)) { sel = '#' + a.id + ' ' + sel; break; }
    }
    return sel;
  }
  function marker(el, ctx) {
    if (!opts.edit) return null;
    const length = el.textContent.length;
    if (ctx.markedLength >= 0 && length >= ctx.markedLength * 0.9) return null;
    if (length > bodyLength * 0.8) return null;
    if (el.getBoundingClientRect().height < 30) return null;
    if (length < 20 && !el.querySelector('img')) return null;
    const sel = selectorFor(el);
    if (!sel) return null;
    const label = sel.length > 28 ? sel.slice(0, 27) + '~' : sel;
    return { length, html: `<a data-rule="${attr(sel)}">[x ${esc(label)}]</a> ` };
  }

  const SKIP = new Set(['SCRIPT', 'STYLE', 'NOSCRIPT', 'TEMPLATE', 'IFRAME', 'OBJECT', 'EMBED', 'CANVAS',
    'VIDEO', 'AUDIO', 'SVG', 'HEAD', 'LINK', 'META', 'MAP', 'DIALOG', 'DATALIST']);
  const INLINE = { B: 'b', STRONG: 'b', I: 'i', EM: 'i', CODE: 'tt', KBD: 'tt', SAMP: 'tt', TT: 'tt', U: 'u', SUB: 'sub', SUP: 'sup' };
  const TEXT_INPUTS = new Set(['text', 'search', 'email', 'url', 'tel', 'number', '']);
  const BM = '\u0001'; // block boundary; becomes <br>

  const esc = s => String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
  const attr = s => esc(s).replace(/"/g, '&quot;');
  const isHttp = u => /^https?:\/\//i.test(u || '');
  const unblock = s => s.split(BM).join(' ').trim();

  function hidden(el) {
    if (el.hidden || el.getAttribute('aria-hidden') === 'true') return true;
    const cs = getComputedStyle(el);
    if (cs.display === 'none' || cs.visibility === 'hidden' || cs.visibility === 'collapse') return true;
    if (parseFloat(cs.opacity) === 0) return true;
    if (cs.display !== 'contents' && cs.overflow !== 'visible') {
      const r = el.getBoundingClientRect();
      if (r.width <= 1 && r.height <= 1) return true;
    }
    return false;
  }

  function children(el, ctx) {
    let nodes = el.shadowRoot ? el.shadowRoot.childNodes : el.childNodes;
    if (el.tagName === 'SLOT') {
      const assigned = el.assignedNodes({ flatten: true });
      if (assigned.length) nodes = assigned;
    }
    let s = '';
    for (const n of nodes) s += walk(n, ctx);
    return s;
  }

  function control(el, tag) {
    const name = el.name ? ` name="${attr(el.name)}"` : '';
    if (tag === 'INPUT') {
      const type = (el.getAttribute('type') || 'text').toLowerCase();
      if (type === 'hidden') return `<input type="hidden"${name} value="${attr(el.value)}">`;
      if (hidden(el)) return '';
      if (type === 'submit' || type === 'image') return `<input type="submit"${name} value="${attr(el.value || el.alt || 'Submit')}">`;
      if (type === 'checkbox' || type === 'radio')
        return `<input type="${type}"${name} value="${attr(el.value)}"${el.checked ? ' checked' : ''}>`;
      if (type === 'password') return `<input type="password"${name} size="20">`;
      if (type === 'button' || type === 'reset' || type === 'file') return '';
      const hint = !el.value && el.placeholder ? esc(el.placeholder) + ': ' : '';
      return `${hint}<input type="text"${name} value="${attr(el.value)}" size="20">`;
    }
    if (hidden(el)) return '';
    if (tag === 'BUTTON') {
      if (!el.form || (el.type && el.type !== 'submit')) return '';
      const label = (el.innerText || el.getAttribute('aria-label') || el.value || 'Submit').replace(/\s+/g, ' ').trim();
      return `<input type="submit"${name} value="${attr(label || 'Submit')}">`;
    }
    if (tag === 'SELECT') {
      let s = `<select${name}>`;
      for (const o of el.options)
        s += `<option value="${attr(o.value)}"${o.selected ? ' selected' : ''}>${esc(o.text.trim())}</option>`;
      return s + '</select>';
    }
    if (tag === 'TEXTAREA') return `<textarea${name} rows="4" cols="30">${esc(el.value)}</textarea>`;
    return '';
  }

  function walk(node, ctx) {
    if (node.nodeType === 3) return esc(ctx.pre ? node.nodeValue : node.nodeValue.replace(/\s+/g, ' '));
    if (node.nodeType !== 1) return '';
    const el = node;
    const tag = el.tagName.toUpperCase();
    if (SKIP.has(tag)) return '';
    if (tag === 'INPUT' || tag === 'BUTTON' || tag === 'SELECT' || tag === 'TEXTAREA') return control(el, tag);
    if (removed.has(el) || hidden(el)) return '';
    const display = getComputedStyle(el).display;
    const inline = display.startsWith('inline') || display === 'contents';
    if (phrases.length && !inline) {
      const text = el.textContent;
      if (text.length <= PHRASE_BLOCK_LIMIT) {
        const lower = text.toLowerCase();
        if (phrases.some(p => lower.includes(p))) return '';
      }
    }

    if (tag === 'BR') return '<br>';
    if (tag === 'HR') return BM + '<hr>' + BM;
    if (tag === 'IMG') {
      const src = el.currentSrc || el.src;
      const r = el.getBoundingClientRect();
      if (!isHttp(src) || r.width < 24 || r.height < 24) return '';
      return `<img src="${attr(src)}" alt="${attr(el.alt || '')}" data-w="${Math.round(r.width)}" data-h="${Math.round(r.height)}">`;
    }
    if (tag === 'A') {
      let inner = children(el, ctx).replace(/^[\s\u0001]+|[\s\u0001]+$/g, '');
      if (!unblock(inner)) inner = esc(el.getAttribute('aria-label') || el.title || '');
      if (!inner.trim()) return '';
      return isHttp(el.href) ? `<a href="${attr(el.href)}">${inner}</a>` : inner;
    }
    if (/^H[1-6]$/.test(tag)) {
      const inner = unblock(children(el, ctx));
      return inner ? `${BM}<${tag.toLowerCase()}>${inner}</${tag.toLowerCase()}>${BM}` : '';
    }
    if (tag === 'P') {
      const inner = children(el, ctx);
      return unblock(inner) ? `${BM}<p>${inner.trim()}</p>${BM}` : '';
    }
    if (tag === 'PRE') return `${BM}<pre>${children(el, { ...ctx, pre: true })}</pre>${BM}`;
    if (tag === 'UL' || tag === 'OL' || tag === 'BLOCKQUOTE') {
      const inner = children(el, ctx);
      const t = tag.toLowerCase();
      return unblock(inner) ? `${BM}<${t}>${inner}</${t}>${BM}` : '';
    }
    if (tag === 'LI') {
      const inner = children(el, ctx);
      if (!unblock(inner)) return '';
      const p = el.parentElement && el.parentElement.tagName;
      return p === 'UL' || p === 'OL' ? `<li>${inner}</li>` : BM + inner + BM;
    }
    // A table of data stays a table even where the site's narrow-screen styles stack its
    // cells (Wikipedia does); a table used only for layout, shown as blocks, is flattened.
    const dataTable = tag === 'TABLE' && (display.startsWith('table') ||
      /\b(wikitable|infobox)\b/.test(el.className || '') ||
      !!el.querySelector(':scope > tr > th, :scope > thead > tr > th, :scope > tbody > tr > th'));
    if (dataTable) {
      const inner = children(el, { ...ctx, table: true });
      return /<tr>/.test(inner) ? `${BM}<table border="1">${inner}</table>${BM}` : inner;
    }
    if (tag === 'TABLE') return BM + children(el, { ...ctx, table: false }) + BM;
    if (tag === 'TR') {
      const inner = children(el, ctx);
      if (ctx.table) return /<t[dh]>/.test(inner) ? `<tr>${inner}</tr>` : '';
      return BM + inner + BM;
    }
    if (tag === 'TD' || tag === 'TH') {
      const inner = children(el, { ...ctx, table: false });
      if (ctx.table) return `<${tag.toLowerCase()}>${inner.trim()}</${tag.toLowerCase()}>`;
      return inner + ' ';
    }
    if (tag === 'FORM') {
      const inner = children(el, ctx);
      if (!/<input|<select|<textarea/.test(inner)) return inner;
      const method = (el.getAttribute('method') || 'get').toLowerCase() === 'post' ? 'post' : 'get';
      return `${BM}<form action="${attr(el.action)}" method="${method}">${inner}</form>${BM}`;
    }
    if (INLINE[tag]) {
      const inner = children(el, ctx);
      return inner.trim() ? `<${INLINE[tag]}>${inner}</${INLINE[tag]}>` : inner;
    }
    if (inline) return children(el, ctx);
    const mark = marker(el, ctx);
    if (!mark) return BM + children(el, ctx) + BM;
    const inner = children(el, { ...ctx, markedLength: mark.length });
    return unblock(inner) ? BM + mark.html + inner + BM : '';
  }

  let html = walk(document.body, { pre: false, markedLength: -1 });
  const BLOCK = '(?:p|h[1-6]|ul|ol|li|blockquote|pre|table|tr|td|th|form|hr)';
  html = html.replace(/[ \t\r\n]*\u0001[\s\u0001]*/g, BM);
  html = html.replace(new RegExp(BM + '(?=</?' + BLOCK + '\\b)', 'g'), '');
  html = html.replace(new RegExp('(</?' + BLOCK + '\\b[^>]*>)' + BM, 'g'), '$1');
  html = html.replace(new RegExp('^' + BM + '+|' + BM + '+$', 'g'), '').split(BM).join('<br>\n');
  html = html.replace(/(<br>\s*){3,}/g, '<br>\n<br>\n');
  return { title: document.title || '', url: location.href, html };
}
