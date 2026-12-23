package proxipia.proxy

import com.microsoft.playwright.Browser
import com.microsoft.playwright.BrowserContext
import com.microsoft.playwright.Page
import com.microsoft.playwright.Playwright
import com.microsoft.playwright.TimeoutError
import com.microsoft.playwright.options.LoadState
import com.microsoft.playwright.options.WaitUntilState
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.withContext
import java.util.concurrent.Executors

class RenderedPage(
    val url: String,
    val title: String,
    val html: String,
    // The site script that laid the page out, if one did.
    val by: String? = null,
    // A picture of the page as the browser drew it, when one was asked for.
    val shot: ByteArray? = null,
    // For working on site scripts: the page's text as a reader sees it, why a site script
    // failed if one did, and how long the script took.
    val seen: String? = null,
    val scriptError: String? = null,
    val scriptMillis: Long = 0,
)

// Pages are read through an installed Edge or Chrome that bin/browser starts with a profile
// of its own and a debugging port. Sites treat it as an ordinary browser, and the user can
// sign in to sites and answer "are you a person" checks in its window. The proxy attaches
// to it; it never starts a browser of its own.
// Playwright is thread-bound: every call runs on one thread.
class Renderer(
    private val viewportWidth: Int,
    // Where that browser listens.
    private val attachUrl: String,
    // Starts it when it is not running; returns whether it could.
    private val startBrowser: (() -> Boolean)? = null,
    private val sites: SiteScripts? = null,
    private val settleMillis: Double = 4000.0,
) : AutoCloseable {
    private val executor = Executors.newSingleThreadExecutor { r -> Thread(r, "playwright").apply { isDaemon = true } }
    private val dispatcher = executor.asCoroutineDispatcher()
    private val extractJs = requireNotNull(javaClass.getResource("/proxipia/extract.js")) { "extract.js missing" }.readText()

    private var playwright: Playwright? = null
    private var browser: Browser? = null
    private var context: BrowserContext? = null

    // The tab left open on a site's check, for the user to answer it in the window.
    private var checkPage: Page? = null
    private var renderTab: Page? = null
    private var pictureTab: Page? = null
    private var lastUsed = 0L
    private val idleTimer = java.util.Timer("proxipia-idle", true).apply {
        schedule(object : java.util.TimerTask() {
            override fun run() { runCatching { executor.submit { emptyIfIdle() } } }
        }, 15_000L, 15_000L)
    }

    private fun forget() {
        context = null
        browser = null
        renderTab = null
        pictureTab = null
        checkPage = null
    }

    private fun context(): BrowserContext {
        // The user may have quit the browser; look for it again.
        if (browser?.isConnected == false) forget()
        context?.let { return it }
        // Playwright is only used to talk to the installed browser: it needs none of its own.
        val pw = playwright ?: Playwright.create(
            Playwright.CreateOptions().setEnv(mapOf("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD" to "1")),
        ).also { playwright = it }
        val br = runCatching { pw.chromium().connectOverCDP(attachUrl) }.getOrNull()
            ?: (if (startBrowser?.invoke() == true) runCatching { pw.chromium().connectOverCDP(attachUrl) }.getOrNull() else null)
            ?: throw IllegalStateException("The proxy's browser is not running. Start it on the Mac with bin/browser.")
        browser = br
        return (br.contexts().firstOrNull() ?: br.newContext()).also { context = it }
    }

    // The tab to render a page in. The browser is the user's, on their screen: opening a
    // tab there shows it, even when it is hidden. So there is one tab for pages and one for
    // pictures, each used again every time. bin/browser starts with two empty tabs for this.
    private fun tab(): Page {
        context()
        lastUsed = System.currentTimeMillis()
        renderTab?.takeIf { !it.isClosed }?.let { return it }
        return emptyTab(pictureTab).also { renderTab = it }
    }

    // The tab to draw a picture in. It is not the page's tab: the page stays open there
    // while its pictures are fetched.
    private fun tabForPicture(): Page {
        context()
        pictureTab?.takeIf { !it.isClosed }?.let { return it }
        return emptyTab(renderTab).also { pictureTab = it }
    }

    // An empty tab other than the one given, or a new one opened in the background.
    private fun emptyTab(taken: Page?): Page {
        val ctx = context()
        ctx.pages().firstOrNull { !it.isClosed && it !== taken && it.url() == "about:blank" }?.let { return it }
        return try {
            ctx.waitForPage {
                browser!!.newBrowserCDPSession().send(
                    "Target.createTarget",
                    com.google.gson.JsonObject().apply { addProperty("url", "about:blank"); addProperty("background", true) },
                )
            }
        } catch (e: Exception) {
            ctx.newPage()
        }
    }

    // The page stays open in its tab after it has been read, as it would with a person
    // reading it. It is emptied when nothing has been asked for in a while, and when the
    // proxy stops.
    private fun emptyIfIdle() {
        val page = renderTab ?: return
        if (System.currentTimeMillis() - lastUsed < IDLE_MILLIS || page.isClosed || page.url() == "about:blank") return
        runCatching { page.navigate("about:blank") }
    }

    // Runs a piece of rendering. A failure may only mean that the user quit the browser
    // and started it again since the last page: look for it afresh and try once more.
    private fun <T> again(block: () -> T): T = try {
        block()
    } catch (e: com.microsoft.playwright.PlaywrightException) {
        forget()
        block()
    }

    suspend fun warmUp() = withContext(dispatcher) { context(); Unit }

    suspend fun render(
        url: String,
        removeSelectors: List<String> = emptyList(),
        removePhrases: List<String> = emptyList(),
        edit: Boolean = false,
        // For working on site scripts: leave them out, or take a picture of the page.
        general: Boolean = false,
        shot: Boolean = false,
        // A script to use whatever the address, in place of those in the sites folder.
        with: SiteScripts.Script? = null,
        seen: Boolean = false,
    ): RenderedPage = withContext(dispatcher) { again {
        runCatching { checkPage?.close() }
        checkPage = null
        val page = tab()
        run {
            page.setViewportSize(viewportWidth, 800)
            val response = page.navigate(url, Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED).setTimeout(30_000.0))
            try {
                page.waitForLoadState(LoadState.NETWORKIDLE, Page.WaitForLoadStateOptions().setTimeout(settleMillis))
            } catch (e: TimeoutError) {
            }
            if (isCheck(response?.status() ?: 200, page.content())) {
                val at = page.url()
                // Open the check again in a tab of its own for the user to answer. The tab
                // rendered in has a narrow fixed size that cannot be taken off again, and a
                // page laid out for the window gets cut off in it.
                checkPage = context().newPage().also {
                    runCatching { it.navigate(url, Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED).setTimeout(30_000.0)) }
                    it.bringToFront()
                }
                return@again RenderedPage(at, "A check for people", CHECK_MESSAGE)
            }
            if (edit) page.waitForTimeout(EDIT_EXTRA_WAIT_MILLIS)
            val options = mapOf("remove" to removeSelectors, "text" to removePhrases, "edit" to edit)
            val picture = if (shot) runCatching {
                page.screenshot(Page.ScreenshotOptions().setFullPage(true).setClip(0.0, 0.0, viewportWidth.toDouble(), SHOT_HEIGHT))
            }.getOrNull() else null
            val script = if (edit || general) null else with ?: sites?.forUrl(page.url())
            var scriptError: String? = null
            val started = System.currentTimeMillis()
            val bespoke = script?.let { s ->
                runCatching { page.evaluate("(() => { const h = $SITE_HELPERS; return (${s.source}\n)(h); })()") as? Map<*, *> }
                    .onFailure {
                        scriptError = it.message?.lineSequence()?.map { l -> l.trim() }?.filter { l -> l.isNotEmpty() && l != "Error {" }?.take(3)?.joinToString(" ")
                        log.warn("site script ${s.name} failed, using the general extraction: $scriptError")
                    }
                    .getOrNull()
                    ?.takeIf { (it["html"] as? String).orEmpty().isNotBlank() }
            }
            val scriptMillis = System.currentTimeMillis() - started
            if (script != null && bespoke == null && scriptError == null) scriptError = "$DECLINED ${script.name}"
            // A page may put off drawing what is off screen (content-visibility), and what is
            // not drawn has no innerText: draw it all for the moment it is read.
            val text = if (seen) runCatching {
                page.evaluate(
                    "(() => { const s = document.createElement('style'); s.textContent = '* { content-visibility: visible !important }'; " +
                        "document.head.appendChild(s); const t = document.body.innerText; s.remove(); return t; })()",
                ) as? String
            }.getOrNull() else null
            val result = bespoke ?: page.evaluate(extractJs, options) as Map<*, *>
            var html = result["html"] as? String ?: ""
            if (bespoke != null) {
                html = InlinePictures.takeOut(html)
                if (bespoke["serif"] == true) html = "<div data-serif=\"1\">$html</div>"
            }
            RenderedPage(
                url = result["url"] as? String ?: page.url(),
                title = result["title"] as? String ?: page.title(),
                html = html,
                by = if (bespoke != null) script?.name else null,
                shot = picture,
                seen = text,
                scriptError = scriptError,
                scriptMillis = if (script != null) scriptMillis else 0,
            )
        }
    } }

    suspend fun rasterize(imageUrl: String): ByteArray = withContext(dispatcher) {
        val page = tabForPicture()
        run {
            page.setContent(
                "<body style=\"margin:0;background:#fff\"><img id=\"i\" style=\"display:block;max-width:960px\"></body>",
            )
            page.evaluate(
                "u => new Promise((ok, fail) => { const i = document.getElementById('i'); " +
                    "i.onload = () => { if (i.naturalWidth < 600 && /^data:image\\/svg|\\.svg(\\?|$)/i.test(u)) " +
                    "i.style.width = Math.min(900, i.naturalWidth * 4) + 'px'; ok(true); }; " +
                    "i.onerror = () => fail(new Error('image failed to load')); i.src = u; })",
                imageUrl,
            )
            page.locator("#i").screenshot()
        }
    }

    companion object {
        const val EDIT_EXTRA_WAIT_MILLIS = 2000.0
        // Ten minutes, unless PROXIPIA_IDLE_SECONDS says otherwise.
        val IDLE_MILLIS = (System.getenv("PROXIPIA_IDLE_SECONDS")?.toLongOrNull() ?: 600L) * 1000L

        private val CHECK_STATUSES = setOf(401, 403, 429, 503)
        private val CHECK_MARKERS = listOf(
            "captcha-delivery.com", "challenges.cloudflare.com", "hcaptcha.com", "google.com/recaptcha", "px-captcha",
        )

        // Whether a site answered with an "are you a person" check in place of the page:
        // a refusal status together with one of the well-known check services.
        fun isCheck(status: Int, html: String): Boolean =
            status in CHECK_STATUSES && CHECK_MARKERS.any { html.contains(it) }

        private val log = org.slf4j.LoggerFactory.getLogger("proxipia.sites")
        const val SHOT_HEIGHT = 4000.0
        // Begins scriptError when a script returned null: it left the page alone, it did not fail.
        const val DECLINED = "declined:"

        // What a site script is handed as h.
        //   h.esc(text), h.attr(text)   text made safe for HTML, and for an attribute
        //   h.text(el)                  an element's text on one line, "" for none
        //   h.abs(address)              an address made absolute
        //   h.link(address, html)       a link; the html alone when there is no address
        //   h.img(el, width)            a picture block for an <img>, at that width if given
        //   h.picture(address, width, height, alt)   a picture block for any picture address
        //   h.svg(el, width)            a picture block for an <svg> drawn in the page
        //   h.shown(el)                 whether the element takes up room on the page (not: hidden
        //                               copies, closed sections, text only for screen readers)
        //   h.all(selector, root)       every match in page order, inside shadow roots too
        //   h.card(el, selector)        the whole card around a headline (see below)
        //   h.inline(el)                an element's text with links, bold and italics kept
        //   h.flow(el, {skip, each, width, headings})   running text and pictures in order: p, h3 for
        //                               every heading (headings: 'bold' makes them bold lines, for text
        //                               inside a reply), ul/ol, blockquote, pre, table, pictures with
        //                               captions. skip: selector to leave out. each(el): HTML to use for
        //                               an element, '' to drop it, undefined for the usual. The result
        //                               is a string with .paragraphs (how many it found)
        //   h.page()                    the page being made: add(html), rule(), label(text, centre) a
        //                               small bold capital line, head(tag, address or null, title,
        //                               centre) a heading, size() blocks so far, html()
        //   h.logo(el, width, {ink})    a nameplate from a drawing, picture or stylesheet
        //   h.backgrounds(el)           pictures stylesheets draw behind el, at any screen width
        //   h.ago(time)                 "7h", "3d", "Nov 22" from a <time> element or a date string
        //   h.count(n)                  1381 as "1.4K"
        //   await h.scrolled(screens)   scroll down and back, so what loads on the way is there
        // A block tag or picture may carry data-serif or data-center, and a block tag
        // data-plain-links for links with no underline; returning serif: true
        // with the html sets the whole page in the serif face.
        val SITE_HELPERS = """
            (() => {
              const esc = s => String(s == null ? '' : s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
              const attr = s => esc(s).replace(/"/g, '&quot;');
              // No address (null, '') is no address: not the page's own, which is what URL makes of it.
              const abs = u => { if (u === null || u === undefined || u === '') return ''; try { return new URL(u, location.href).href; } catch (e) { return ''; } };
              const text = el => el ? el.textContent.replace(/\s+/g, ' ').trim() : '';
              const picture = (src, w, hgt, alt) => /^(https?:|data:image\/)/.test(abs(src))
                ? '<img data-block="1" src="' + attr(abs(src)) + '" alt="' + attr(alt || '') + '" data-w="' + Math.round(w) + '" data-h="' + Math.round(hgt) + '">' : '';
              const img = (el, w) => {
                if (!el) return '';
                const r = el.getBoundingClientRect();
                const ratio = r.width > 0 ? r.height / r.width : (el.naturalWidth ? el.naturalHeight / el.naturalWidth : 0.66);
                const width = w || r.width || 300;
                return picture(el.currentSrc || el.src, width, width * ratio, el.alt);
              };
              const link = (u, html) => abs(u) ? '<a href="' + attr(abs(u)) + '">' + html + '</a>' : html;
              // A box with display: contents has no size of its own: it is shown if what it holds is.
              const shown = el => { if (!el) return false; const r = el.getBoundingClientRect(); if (r.width > 1 && r.height > 1) return true; return getComputedStyle(el).display === 'contents' && [...el.children].some(shown); };
              const svg = (el, w) => {
                if (!el) return '';
                const r = el.getBoundingClientRect();
                if (r.width < 1 || r.height < 1) return '';
                const copy = el.cloneNode(true);
                const drawn = Math.min(920, w * 3);
                copy.setAttribute('xmlns', 'http://www.w3.org/2000/svg');
                copy.setAttribute('width', drawn);
                copy.setAttribute('height', Math.round(drawn * r.height / r.width));
                return picture('data:image/svg+xml;charset=utf-8,' + encodeURIComponent(new XMLSerializer().serializeToString(copy)), w, w * r.height / r.width, '');
              };
              // Everything a selector matches, inside open shadow roots too, in page order.
              const all = (sel, root) => {
                const found = [];
                const visit = node => {
                  for (const el of node.querySelectorAll('*')) {
                    if (el.matches(sel)) found.push(el);
                    if (el.shadowRoot) visit(el.shadowRoot);
                  }
                };
                visit(root || document);
                return found;
              };
              // The whole card a headline belongs to: the largest thing around el that holds
              // no second match of sel.
              const card = (el, sel) => {
                let c = el;
                while (c.parentElement && c.parentElement !== document.body && c.parentElement.querySelectorAll(sel).length <= 1) c = c.parentElement;
                return c;
              };
              const SKIP = /^(SCRIPT|STYLE|NOSCRIPT|TEMPLATE|BUTTON|SVG|IFRAME|FORM|SELECT|INPUT|TEXTAREA)$/i;
              // Text with its links, bold and italics kept.
              const inline = el => [...el.childNodes].map(n => {
                if (n.nodeType === 3) return esc(n.textContent.replace(/\s+/g, ' '));
                if (n.nodeType !== 1 || SKIP.test(n.tagName)) return '';
                if (n.tagName === 'BR') return '<br>';
                const inner = inline(n);
                if (!inner.trim()) return inner;
                if (n.tagName === 'A' && n.getAttribute('href') && !/^(#|javascript:)/.test(n.getAttribute('href'))) return link(n.href, inner);
                if (n.tagName === 'EM' || n.tagName === 'I' || n.tagName === 'CITE') return '<i>' + inner + '</i>';
                if (n.tagName === 'STRONG' || n.tagName === 'B') return '<b>' + inner + '</b>';
                if (n.tagName === 'CODE') return '<code>' + inner + '</code>';
                return inner;
              }).join('');
              // Running text in the order it falls: paragraphs, subheadings, lists, quotes,
              // preformatted text and pictures with their captions. o.skip is a selector for
              // what to leave out, o.each(el) may return HTML to use for an element in place
              // of the usual, o.width is for pictures. The result has .paragraphs.
              const flow = (root, o) => {
                o = o || {};
                const width = o.width || 312, parts = [];
                let paragraphs = 0;
                const figure = n => {
                  const im = n.tagName === 'IMG' ? n : n.querySelector('img');
                  if (!im || !shown(im) || im.getBoundingClientRect().width < 90) return;
                  parts.push(img(im, width));
                  const cap = n.tagName === 'IMG' ? '' : text(n.querySelector('figcaption'));
                  if (cap) parts.push('<p><i>' + esc(cap) + '</i></p>');
                };
                // Text that stands straight in a container, with the links and emphasis
                // beside it, is a paragraph too: not every site wraps each one in <p>.
                const LOOSE = /^(A|B|I|EM|STRONG|CODE|U|SMALL|SUB|SUP|CITE|ABBR|FONT|SPAN|BR)$/;
                const BLOCKY = 'p, div, ul, ol, li, figure, img, picture, blockquote, pre, table, h1, h2, h3, h4, h5, h6, section, article';
                const walk = el => {
                  let run = '', words = false;
                  const end = () => { const s = run.replace(/^(\s|<br>)+|(\s|<br>)+$/g, ''); if (words && s) { parts.push('<p>' + s + '</p>'); paragraphs++; } run = ''; words = false; };
                  for (const n of el.childNodes) {
                    if (n.nodeType === 3) { if (n.textContent.trim()) words = true; run += esc(n.textContent.replace(/\s+/g, ' ')); continue; }
                    if (n.nodeType !== 1) continue;
                    const t = n.tagName;
                    if (SKIP.test(t) || /^(NAV|ASIDE|FOOTER)$/.test(t)) continue;
                    if (o.skip && n.matches(o.skip)) continue;
                    const own = o.each ? o.each(n) : undefined;
                    if (own !== undefined && own !== null) { end(); if (own) parts.push(own); continue; }
                    // A run needs words of its own, or one long stretch inside a span: a box of
                    // nothing but short spans is a label or a control, not a sentence.
                    if (LOOSE.test(t) && !n.querySelector(BLOCKY)) { if (n.textContent.trim().length >= 60) words = true; run += inline({ childNodes: [n] }); continue; }
                    end();
                    if (t === 'P') { const s = inline(n).trim(); if (s) { parts.push('<p>' + s + '</p>'); paragraphs++; } else if (n.querySelector('img')) figure(n); }
                    else if (/^H[1-6]$/.test(t)) { const s = inline(n).trim(); if (s) parts.push(o.headings === 'bold' ? '<p><b>' + s + '</b></p>' : '<h3>' + s + '</h3>'); }
                    else if (t === 'UL' || t === 'OL') { const items = [...n.children].filter(c => c.tagName === 'LI').map(li => inline(li).trim()).filter(Boolean); if (items.length) parts.push('<' + t + '>' + items.map(i => '<li>' + i + '</li>').join('') + '</' + t + '>'); }
                    else if (t === 'BLOCKQUOTE') { const ps = [...n.querySelectorAll('p')]; for (const q of (ps.length ? ps : [n])) { const s = inline(q).trim(); if (s) parts.push('<blockquote>' + s + '</blockquote>'); } }
                    else if (t === 'PRE') parts.push('<pre>' + esc(n.textContent) + '</pre>');
                    else if (t === 'HR') parts.push('<hr>');
                    else if (t === 'TABLE') parts.push(n.outerHTML);
                    else if (t === 'FIGURE' || t === 'IMG' || t === 'PICTURE') figure(n);
                    else walk(n);
                  }
                  end();
                };
                walk(root);
                const html = new String(parts.join('\n'));
                html.paragraphs = paragraphs;
                return html;
              };
              // The page being made. add() takes HTML; rule() draws a divider unless one was
              // just drawn; label() is a small capital line above a headline.
              const page = () => {
                const out = [];
                let ruled = true;
                const made = {
                  add: html => { if (html && String(html)) { out.push(String(html)); ruled = false; } return made; },
                  rule: () => { if (!ruled) { out.push('<hr>'); ruled = true; } return made; },
                  label: (s, centre) => { if (s) made.add('<p' + (centre ? ' data-center="1"' : '') + '><b>' + esc(String(s).toUpperCase()) + '</b></p>'); return made; },
                  head: (tag, href, title, centre) => made.add('<' + tag + ' data-plain-links="1"' + (centre ? ' data-center="1"' : '') + '>' + link(href, esc(title)) + '</' + tag + '>'),
                  size: () => out.length,
                  html: () => out.join('\n'),
                };
                return made;
              };
              // The pictures a stylesheet draws behind el, for every screen width, not only
              // this one: a phone page often shows a short mark where the wide page has the
              // full nameplate.
              const backgrounds = el => {
                const found = [];
                const scan = rules => {
                  for (const r of rules) {
                    if (r.selectorText && r.style) {
                      const m = /url\((["']?)(.*?)\1\)/.exec(r.style.backgroundImage || r.style.webkitMaskImage || '');
                      let mine = false;
                      try { mine = el.matches(r.selectorText); } catch (e) {}
                      if (m && mine) found.push(m[2].replace(/\\(.)/g, '$1'));
                    }
                    if (r.cssRules && r.cssRules.length) scan(r.cssRules);
                  }
                };
                for (const sheet of document.styleSheets) { try { scan(sheet.cssRules); } catch (e) {} }
                return found;
              };
              // A nameplate w wide from el: a drawing inside it, its picture, or what a
              // stylesheet draws behind it, whichever is widest for its height. o.ink draws a
              // vector one in solid black (for a mark that is white or coloured on the page).
              const logo = (el, w, o) => {
                if (!el) return '';
                o = o || {};
                const options = [];
                const r = el.getBoundingClientRect();
                const vector = url => {
                  let t = '';
                  try { t = /;base64,/.test(url.slice(0, 60)) ? atob(url.split(',')[1]) : decodeURIComponent(url.slice(url.indexOf(',') + 1)); } catch (e) { return; }
                  const open = /<svg[^>]*>/.exec(t);
                  if (!open) return;
                  const num = name => { const m = new RegExp('\\s' + name + '="([\\d.]+)').exec(open[0]); return m ? +m[1] : 0; };
                  const box = /viewBox="\s*[\d.-]+[\s,]+[\d.-]+[\s,]+([\d.]+)[\s,]+([\d.]+)/.exec(open[0]);
                  const sw = box ? +box[1] : num('width'), sh = box ? +box[2] : num('height');
                  if (!sw || !sh) return;
                  const drawn = Math.min(920, w * 3);
                  let tag = open[0].replace(/\s(width|height)="[^"]*"/g, '');
                  if (!box) tag = tag.replace('<svg', '<svg viewBox="0 0 ' + sw + ' ' + sh + '"');
                  tag = tag.replace('<svg', '<svg width="' + drawn + '" height="' + Math.round(drawn * sh / sw) + '"');
                  const ink = o.ink ? '<style>*{fill:#000 !important;color:#000 !important}</style>' : '';
                  options.push({ ratio: sh / sw, src: 'data:image/svg+xml;charset=utf-8,' + encodeURIComponent(t.replace(open[0], tag + ink)) });
                };
                const inner = el.tagName.toLowerCase() === 'svg' ? el : el.querySelector('svg');
                if (inner) { const b = inner.getBoundingClientRect(); if (b.width > 1 && b.height > 1) vector('data:image/svg+xml,' + encodeURIComponent(new XMLSerializer().serializeToString(inner).replace(/\s(width|height)="[^"]*"/, '').replace('<svg', '<svg width="' + b.width + '" height="' + b.height + '"'))); }
                const im = el.tagName === 'IMG' ? el : el.querySelector('img');
                if (im && (im.currentSrc || im.src)) { const b = im.getBoundingClientRect(); const ratio = b.width > 1 ? b.height / b.width : im.naturalWidth ? im.naturalHeight / im.naturalWidth : 0; if (ratio) options.push({ ratio, src: im.currentSrc || im.src }); }
                for (const url of backgrounds(el)) {
                  if (/^data:image\/svg/.test(url)) vector(url);
                  else if (r.width > 1 && r.height > 1) options.push({ ratio: r.height / r.width, src: url });
                }
                options.sort((a, b) => a.ratio - b.ratio);
                const best = options[0];
                return best ? picture(best.src, w, w * best.ratio, o.alt || '').replace('<img ', '<img data-center="1" ') : '';
              };
              // "7h", "3d", "Nov 22": how long ago a time was, as short as a feed shows it.
              const ago = when => {
                // A <time> element, by its datetime or failing that its words, or a date.
                if (when && when.getAttribute) when = when.getAttribute('datetime') || when.textContent;
                const then = new Date(when);
                if (isNaN(then)) return '';
                const mins = Math.max(0, (Date.now() - then) / 60000);
                if (mins < 60) return Math.round(mins) + 'm';
                if (mins < 60 * 24) return Math.round(mins / 60) + 'h';
                if (mins < 60 * 24 * 30) return Math.round(mins / 60 / 24) + 'd';
                return then.toLocaleDateString('en-US', then.getFullYear() === new Date().getFullYear() ? { month: 'short', day: 'numeric' } : { month: 'short', year: 'numeric' });
              };
              // 1381 as "1.4K".
              const count = n => { n = +n; return isNaN(n) ? '' : n >= 1e6 ? (n / 1e6).toFixed(1).replace(/\.0$/, '') + 'M' : n >= 1000 ? (n / 1000).toFixed(1).replace(/\.0$/, '') + 'K' : String(n); };
              // Scrolls down the page as a reader would, so that what a site loads on the way
              // is there, then back to the top. For a script to await before it reads a front
              // page or a feed; it costs screens times pause in time.
              const scrolled = async (screens, pause) => {
                const step = Math.max(300, innerHeight * 0.9);
                for (let n = 0, y = step; n < (screens || 12) && y < document.documentElement.scrollHeight; n++, y += step) {
                  scrollTo(0, y);
                  await new Promise(done => setTimeout(done, pause || 150));
                }
                scrollTo(0, 0);
                await new Promise(done => setTimeout(done, 150));
              };
              return { esc, attr, abs, text, picture, img, svg, link, shown, all, card, inline, flow, page, backgrounds, logo, ago, count, scrolled };
            })()
        """.trimIndent()

        const val CHECK_MESSAGE = "<h2>This site wants to check that a person is reading</h2>" +
            "<p>Answer the check in the proxy's browser window on the Mac, then load this page again.</p>"
    }

    override fun close() {
        executor.submit {
            idleTimer.cancel()
            // The browser is the user's: leave its window alone, but close the check and
            // empty the tabs used, which also lets the next run find them again.
            runCatching { checkPage?.close() }
            runCatching { renderTab?.takeIf { !it.isClosed }?.navigate("about:blank") }
            runCatching { pictureTab?.takeIf { !it.isClosed }?.navigate("about:blank") }
            runCatching { playwright?.close() }
        }.get()
        executor.shutdown()
    }
}

// Pictures a site script made in the page (a logo drawn as SVG, say) have no address of
// their own. Each is kept here and given one, which the picture requests then ask for.
object InlinePictures {
    const val PREFIX = "https://inline.proxipia.invalid/"
    private val kept = java.util.Collections.synchronizedMap(
        object : LinkedHashMap<String, String>(16, 0.75f, true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, String>) = size > 50
        },
    )
    private val DATA_SRC = Regex("""src="(data:image/[^"]+)"""")

    fun takeOut(html: String): String = DATA_SRC.replace(html) { m ->
        val data = m.groupValues[1].replace("&amp;", "&").replace("&quot;", "\"").replace("&lt;", "<").replace("&gt;", ">")
        val name = java.security.MessageDigest.getInstance("SHA-1").digest(data.toByteArray()).joinToString("") { "%02x".format(it) }
        kept[PREFIX + name] = data
        "src=\"$PREFIX$name\""
    }

    fun dataFor(url: String): String? = kept[url]
}
