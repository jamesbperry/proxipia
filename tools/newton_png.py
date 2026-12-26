#!/usr/bin/env python3
"""Work on screenshots from bin/newton, with nothing but Python's own library.

  newton_png.py crop IN X Y W H OUT      cut a rectangle out
  newton_png.py match IN REF X Y         exit 0 if REF is what IN shows at X,Y
  newton_png.py same A B X Y W H         exit 0 if A and B agree in that rectangle
  newton_png.py find IN REF              print X Y of the first place IN shows REF, or exit 1
  newton_png.py size IN                  print its width and height
  newton_png.py double IN OUT [N]        each pixel N times as large (default 2), kept sharp
  newton_png.py sheet OUT IN...          the pictures side by side, to look at several at once

It reads and writes 8-bit gray PNGs, which is what the emulator's screenshot command makes.
"""
import struct
import sys
import zlib


def read(path):
    data = open(path, "rb").read()
    if data[:8] != b"\x89PNG\r\n\x1a\n":
        raise SystemExit(f"{path}: not a PNG")
    pos, idat, w, h = 8, b"", 0, 0
    while pos < len(data):
        n, kind = struct.unpack(">I4s", data[pos:pos + 8])
        body = data[pos + 8:pos + 8 + n]
        if kind == b"IHDR":
            w, h, depth, color = struct.unpack(">IIBB", body[:10])
            if (depth, color) != (8, 0):
                raise SystemExit(f"{path}: only 8-bit gray PNGs are read here")
        elif kind == b"IDAT":
            idat += body
        pos += 12 + n
    raw = zlib.decompress(idat)
    rows, prev = [], bytes(w)
    for y in range(h):
        f = raw[y * (w + 1)]
        line = bytearray(raw[y * (w + 1) + 1:(y + 1) * (w + 1)])
        if f == 1:
            for x in range(1, w):
                line[x] = (line[x] + line[x - 1]) & 255
        elif f == 2:
            for x in range(w):
                line[x] = (line[x] + prev[x]) & 255
        elif f == 3:
            for x in range(w):
                line[x] = (line[x] + ((line[x - 1] if x else 0) + prev[x]) // 2) & 255
        elif f == 4:
            for x in range(w):
                a, b, c = (line[x - 1] if x else 0), prev[x], (prev[x - 1] if x else 0)
                p = a + b - c
                pa, pb, pc = abs(p - a), abs(p - b), abs(p - c)
                line[x] = (line[x] + (a if pa <= pb and pa <= pc else b if pb <= pc else c)) & 255
        rows.append(bytes(line))
        prev = rows[-1]
    return w, h, rows


def write(path, rows):
    def chunk(kind, body):
        return struct.pack(">I", len(body)) + kind + body + struct.pack(">I", zlib.crc32(kind + body))
    w, h = len(rows[0]), len(rows)
    raw = b"".join(b"\0" + r for r in rows)
    open(path, "wb").write(b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 0, 0, 0, 0))
                           + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b""))


def crop(rows, x, y, w, h):
    return [r[x:x + w] for r in rows[y:y + h]]


def main(a):
    if len(a) < 2:
        raise SystemExit(__doc__)
    cmd = a[1]
    if cmd == "crop" and len(a) == 8:
        _, _, rows = read(a[2])
        write(a[7], crop(rows, *map(int, a[3:7])))
    elif cmd == "match" and len(a) == 6:
        _, _, rows = read(a[2])
        w, h, ref = read(a[3])
        sys.exit(0 if crop(rows, int(a[4]), int(a[5]), w, h) == ref else 1)
    elif cmd == "same" and len(a) == 8:
        box = list(map(int, a[4:8]))
        sys.exit(0 if crop(read(a[2])[2], *box) == crop(read(a[3])[2], *box) else 1)
    elif cmd == "find" and len(a) == 4:
        W, H, rows = read(a[2])
        w, h, ref = read(a[3])
        for y in range(H - h + 1):
            x = rows[y].find(ref[0])
            while x >= 0:
                if all(rows[y + i][x:x + w] == ref[i] for i in range(1, h)):
                    print(x, y)
                    sys.exit(0)
                x = rows[y].find(ref[0], x + 1)
        sys.exit(1)
    elif cmd == "size" and len(a) == 3:
        w, h, _ = read(a[2])
        print(w, h)
    elif cmd == "double" and len(a) in (4, 5):
        n = int(a[4]) if len(a) == 5 else 2
        _, _, rows = read(a[2])
        out = []
        for r in rows:
            wide = bytes(b for b in r for _ in range(n))
            out.extend([wide] * n)
        write(a[3], out)
    elif cmd == "sheet" and len(a) >= 4:
        pics = [read(p) for p in a[3:]]
        height = max(h for _, h, _ in pics)
        out = [b""] * height
        for w, h, rows in pics:
            for y in range(height):
                out[y] += (rows[y] if y < h else b"\xff" * w) + b"\x80\x80"
        write(a[2], out)
    else:
        raise SystemExit(__doc__)


if __name__ == "__main__":
    main(sys.argv)
