// Reddit: a community as a feed of posts (title, who and when, the picture, the opening of
// the text), and a post as its title, pictures and text with the comments under it, replies
// set in from the comment they answer. Any community, not one in particular. The general
// extraction takes the rest (the home feed, search, user pages).
//
// @match ^https://www\.reddit\.com/r/[^/]+/?(\?.*)?$
// @match ^https://www\.reddit\.com/r/[^/]+/(hot|new|top|rising|best)/?(\?.*)?$
// @match ^https://www\.reddit\.com/r/[^/]+/comments/
// @sample https://www.reddit.com/r/VintageApple/
// @sample https://www.reddit.com/r/VintageApple/new/
// @takes https://www.reddit.com/r/VintageApple/comments/1yradwo/hi_i_am_building_a_copland_os/
// @leaves https://www.reddit.com/
// @leaves https://www.reddit.com/user/someone/
async (h) => {
  const page = h.page();
  const plural = (n, word) => h.count(n) + ' ' + word + (+n === 1 ? '' : 's');
  const facts = parts => parts.filter(Boolean).join(' \u00b7 ');

  // Who posted, how long ago, and how it has been received.
  const credit = post => facts([
    'u/' + post.getAttribute('author'),
    h.ago(post.getAttribute('created-timestamp')),
    plural(post.getAttribute('score') || 0, 'point'),
    plural(post.getAttribute('comment-count') || 0, 'comment'),
  ]);

  // A post's pictures, largest first seen, each once. Reddit loads them as the reader
  // scrolls, so one not yet loaded is taken from where the page says it will come from.
  const pictures = (post, most) => {
    const media = post.querySelector('[slot="post-media-container"]');
    if (!media) return [];
    const seen = new Set(), found = [];
    for (const img of media.querySelectorAll('img')) {
      const src = img.currentSrc || img.src || img.getAttribute('data-lazy-src') || (img.getAttribute('srcset') || img.getAttribute('data-lazy-srcset') || '').split(/[\s,]+/)[0];
      if (!/^https:\/\/(preview|i|external-preview)\.redd\.it\//.test(src)) continue;
      const key = src.split('?')[0].replace(/^.*-/, '').replace(/^.*\//, '');
      if (seen.has(key)) continue;
      seen.add(key);
      const r = img.getBoundingClientRect();
      const w = +img.getAttribute('width') || r.width, hgt = +img.getAttribute('height') || r.height;
      const shape = w > 1 && hgt > 1 ? Math.min(1.4, hgt / w) : 0.75;
      found.push(h.picture(src, 312, 312 * shape, img.alt));
      if (found.length >= most) break;
    }
    return found;
  };

  // How a post's text opens: the feed shows a few lines, not the whole.
  const opening = el => {
    const text = h.text(el);
    return text ? '<p>' + h.esc(text.length > 280 ? text.slice(0, 280).replace(/\s+\S*$/, '') + '\u2026' : text) + '</p>' : '';
  };

  const community = () => {
    const head = document.querySelector('shreddit-subreddit-header');
    const name = head ? head.getAttribute('prefixed-name') : (/^\/(r\/[^/]+)/.exec(location.pathname) || [])[1];
    return { name, home: 'https://www.reddit.com/' + name + '/', head };
  };

  const feed = () => {
    const posts = h.all('shreddit-post').filter(p => p.getAttribute('post-title') && !p.hasAttribute('promoted'));
    const c = community();
    if (!c.name || posts.length < 3) return null;
    page.add('<h1 data-center="1">' + h.esc(c.name) + '</h1>');
    const about = c.head && (c.head.getAttribute('display-name') || '').trim();
    if (about && about.toLowerCase() !== c.name.slice(2).toLowerCase()) page.add('<p data-center="1"><i>' + h.esc(about) + '</i></p>');
    page.add('<p data-center="1">' + ['Hot', 'New', 'Top'].map(s => h.link(c.home + s.toLowerCase() + '/', s)).join(' \u00b7 ') + '</p>');
    for (const post of posts) {
      page.rule();
      const flair = h.text(post.querySelector('shreddit-post-flair'));
      const kind = post.getAttribute('post-type');
      page.label(facts([flair, kind === 'video' ? 'Video' : '']));
      page.head('h2', h.abs(post.getAttribute('permalink')), post.getAttribute('post-title'));
      const shots = pictures(post, 1);
      page.add(shots[0]);
      const more = post.querySelectorAll('gallery-carousel li').length;
      page.add(opening(post.querySelector('[slot="text-body"] [id$="-post-rtjson-content"], [slot="text-body"]')));
      if (kind === 'crosspost') {
        // The post it was carried over from: where, its own title, and how it opens.
        const from = post.querySelector('[slot="post-media-container"] a[href*="/comments/"]');
        const sub = from && (/\/(r\/[^/]+)\//.exec(from.getAttribute('href')) || [])[1];
        const theirs = from ? h.text(from) : '';
        if (from) page.add('<p><i>From ' + h.esc(sub || 'another community') + (theirs && theirs !== post.getAttribute('post-title') ? ':</i> ' + h.link(from.href, h.esc(theirs)) : '</i>') + '</p>');
        page.add(opening(post.querySelector('[slot="post-media-container"] [id$="-post-rtjson-content"]')));
      } else if (kind === 'link') {
        const to = post.getAttribute('content-href');
        if (to) page.add('<p>' + h.link(to, h.esc(post.getAttribute('domain') || to)) + '</p>');
      }
      page.add('<p><i>' + h.esc(facts([credit(post), more > 1 ? more + ' pictures' : ''])) + '</i></p>');
    }
    return c.name;
  };

  const thread = () => {
    const post = h.all('shreddit-post')[0];
    const c = community();
    if (!post || !post.getAttribute('post-title') || !c.name) return null;
    const title = post.getAttribute('post-title');
    const op = post.getAttribute('author');
    page.add('<p data-center="1"><b>' + h.link(c.home, h.esc(c.name)) + '</b></p><hr>');
    page.label(h.text(post.querySelector('shreddit-post-flair')));
    page.add('<h1>' + h.esc(title) + '</h1>');
    page.add('<p><i>' + h.esc(credit(post)) + '</i></p>');
    for (const shot of pictures(post, 8)) page.add(shot);
    const body = post.querySelector('[slot="text-body"] [id$="-post-rtjson-content"]');
    if (body) page.add(h.flow(body));
    const kind = post.getAttribute('post-type');
    if (kind === 'link') { const to = post.getAttribute('content-href'); if (to) page.add('<p>' + h.link(to, h.esc(post.getAttribute('domain') || to)) + '</p>'); }
    if (kind === 'crosspost') {
      const from = post.querySelector('[slot="post-media-container"] a[href*="/comments/"]');
      if (from) page.add('<p><i>Crossposted from ' + h.link(from.href, h.esc(h.text(from) || 'another community')) + '</i></p>');
    }

    const comments = h.all('shreddit-comment');
    const by = new Map(comments.map(cm => [cm.getAttribute('thingid'), cm.getAttribute('author')]));
    let shown = 0;
    for (const cm of comments) {
      const text = document.getElementById(cm.getAttribute('thingid') + '-comment-rtjson-content');
      const author = cm.getAttribute('author');
      if (!text || !author || !h.text(text)) continue;
      if (!shown++) { page.rule(); page.add('<h3 data-center="1">' + h.esc(plural(post.getAttribute('comment-count') || comments.length, 'comment').toUpperCase()) + '</h3>'); }
      const depth = +cm.getAttribute('depth') || 0;
      const to = depth >= 2 ? by.get(cm.getAttribute('parentid')) : '';
      const line = '<b>' + h.esc(author) + '</b>' + (author === op ? ' (OP)' : '') + (to ? ' to ' + h.esc(to) : '') +
        ' \u00b7 ' + h.esc(facts([plural(cm.getAttribute('score') || 0, 'point'), h.ago(cm.getAttribute('created'))]));
      const said = h.flow(text, { width: 280 });
      if (depth === 0) {
        page.rule();
        page.add('<p>' + line + '</p>');
        page.add(said);
      } else {
        // A reply: set in, under the comment it answers.
        page.add('<blockquote>' + line + '</blockquote>');
        page.add(String(said).replace(/<(\/?)(p|h3|li)>/g, '<$1blockquote>').replace(/<\/?[uo]l>/g, ''));
      }
    }
    const total = +post.getAttribute('comment-count') || 0;
    if (shown && total > shown) { page.rule(); page.add('<p data-center="1"><i>' + shown + ' of ' + h.count(total) + ' comments are on this page.</i></p>'); }
    return title + ' : ' + c.name;
  };

  // A feed loads its next posts, and a post more of its comments, as a reader scrolls.
  await h.scrolled(/\/comments\//.test(location.pathname) ? 8 : 14);
  const title = /\/comments\//.test(location.pathname) ? thread() : feed();
  return title ? { title, html: page.html() } : null;
}
