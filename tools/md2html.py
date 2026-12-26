#!/usr/bin/env python3
"""Render markdown pages to HTML beside them, for reading in a browser:

  tools/md2html.py docs/demo/some-page.md ...

It knows what the demo pages use: headings, paragraphs, indented code, tables, dash lists,
**bold**, *italic*, `code` and <img> tags. Nothing but Python itself is needed.
"""
import re,html,sys
def inline(t):
    parts=re.split(r'(<img [^>]*>|`[^`]+`)',t); o=[]
    for p in parts:
        if p.startswith('<img'): o.append(p)
        elif p.startswith('`') and len(p)>1: o.append('<code>'+html.escape(p[1:-1])+'</code>')
        else:
            p=html.escape(p,quote=False)
            p=re.sub(r'\*\*([^*]+)\*\*',r'<strong>\1</strong>',p)
            p=re.sub(r'\*([^*]+)\*',r'<em>\1</em>',p)
            o.append(p)
    return ''.join(o)
def convert(path,out):
    src=open(path).read().split('\n'); o=[]; i=0; n=len(src); title=''
    while i<n:
        l=src[i]
        if not l.strip(): i+=1; continue
        m=re.match(r'(#+) (.*)',l)
        if m:
            title=title or m.group(2); k=len(m.group(1)); o.append('<h%d>%s</h%d>'%(k,inline(m.group(2)),k)); i+=1; continue
        if l.startswith('    '):
            b=[]
            while i<n and (src[i].startswith('    ') or (not src[i].strip() and i+1<n and src[i+1].startswith('    '))): b.append(src[i][4:]); i+=1
            o.append('<pre>'+html.escape('\n'.join(b))+'</pre>'); continue
        if l.startswith('|'):
            rows=[]
            while i<n and src[i].startswith('|'): rows.append([c.strip() for c in src[i].strip().strip('|').split('|')]); i+=1
            h='<table><tr>'+''.join('<th>%s</th>'%inline(c) for c in rows[0])+'</tr>'
            for r in rows[2:]: h+='<tr>'+''.join('<td>%s</td>'%inline(c) for c in r)+'</tr>'
            o.append(h+'</table>'); continue
        if l.startswith('- '):
            items=[]
            while i<n and src[i].strip() and (src[i].startswith('- ') or src[i].startswith('  ')):
                if src[i].startswith('- '): items.append(src[i][2:])
                else: items[-1]+=' '+src[i].strip()
                i+=1
            o.append('<ul>%s</ul>'%''.join('<li>%s</li>'%inline(x) for x in items)); continue
        b=[]
        while i<n and src[i].strip() and not re.match(r'(#+ |\||- |    )',src[i]): b.append(src[i]); i+=1
        cls=' class="shots"' if b[0].startswith('<img') else ''
        o.append('<p%s>%s</p>'%(cls,inline(' '.join(b))))
    css='''body{font:16px/1.55 Georgia,serif;max-width:940px;margin:40px auto;padding:0 20px;color:#222;background:#f4f1ea}
h1{font-size:2.3em;line-height:1.15;margin-bottom:.2em}h2{margin-top:1.8em;border-bottom:2px solid #222;padding-bottom:.15em}h3{margin-top:1.4em}
img{image-rendering:pixelated;border:1px solid #888;box-shadow:0 3px 10px rgba(0,0,0,.25);background:#fff;max-width:100%}
p.shots{display:flex;gap:14px}p.shots img{flex:1;min-width:0;width:auto}
table{border-collapse:collapse;margin:1em 0}th,td{padding:6px 10px;border:1px solid #c9c3b5;vertical-align:top;text-align:left}th{background:#e7e2d6}
pre{background:#222;color:#eee;padding:12px 14px;overflow:auto;font:13px/1.45 Menlo,monospace;border-radius:4px}code{font:.88em Menlo,monospace;background:#e7e2d6;padding:1px 4px;border-radius:3px}'''
    open(out,'w').write('<!DOCTYPE html><html><head><meta charset="utf-8"><title>%s</title><style>%s</style></head><body>%s</body></html>'%(html.escape(title),css,'\n'.join(o)))
for a in sys.argv[1:]: convert(a,a[:-3]+'.html')
