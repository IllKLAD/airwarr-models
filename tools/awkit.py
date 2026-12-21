# -*- coding: utf-8 -*-
"""
awkit — shared kit for Air Warr native Minecraft models.

One model = one table of parts (PARTS) and boxes (BOXES).
From that single table the kit produces:
  * a unique, non-overlapping UV island per box (512x512 UV space, gutter 2 px),
  * a 1024x1024 PNG texture (SCALE = 2 texels per UV pixel), painted per face,
  * a ready Java class (MeshDefinition / CubeListBuilder / LayerDefinition).

Coordinate system (model space, as Minecraft sees it):
  Y = 0 is the ground, negative Y goes UP (-16 px = +1 block), +Z is the front.

Face names used for painting (as seen in game, renderer does scale(-1,-1,1)):
  'up'   - top face    (minY).  image x -> +X(model), image y -> towards -Z
  'down' - bottom face (maxY).  image x -> +X(model), image y -> towards -Z
  'back' - minZ face.           image x -> +X(model), image y -> down
  'front'- maxZ face.           image x -> -X(model), image y -> down
  'xneg' - minX face.           image x -> -Z,        image y -> down
  'xpos' - maxX face.           image x -> +Z,        image y -> down
Every side face is therefore painted "as seen from outside", text reads correctly.

This file is pure Python + Pillow + numpy; it gets inlined into every
model's standalone gen_*_texture.py.
"""
import math
import random

import numpy as np
from PIL import Image, ImageDraw

UV = 512          # LayerDefinition.create(mesh, 512, 512)
SCALE = 2         # 1024x1024 PNG
GUTTER = 2        # px between UV islands (in UV space)

FACES = ('up', 'down', 'xneg', 'xpos', 'back', 'front')
ALIAS = {
    'all': FACES,
    'sides': ('xneg', 'xpos', 'back', 'front'),
    'x': ('xneg', 'xpos'),
    'z': ('back', 'front'),
    'y': ('up', 'down'),
}


# --------------------------------------------------------------------------- #
#  Materials                                                                  #
# --------------------------------------------------------------------------- #
class Mat:
    """Base material.  style: metal | concrete | brass | rubber | wood | glass | paint | dark"""

    def __init__(self, rgb, style='metal', noise=7, edge=True, rivets=False,
                 streak=0.0, dirt=0.0, scratch=0.0, bevel=True, spacing=7):
        self.rgb = rgb
        self.style = style
        self.noise = noise
        self.edge = edge
        self.rivets = rivets
        self.streak = streak
        self.dirt = dirt
        self.scratch = scratch
        self.bevel = bevel
        self.spacing = spacing

    def derive(self, **kw):
        m = Mat(self.rgb)
        m.__dict__.update(self.__dict__)
        m.__dict__.update(kw)
        return m


def _clamp(a):
    return np.clip(a, 0, 255)


def paint_base(W, H, mat, rng):
    """Returns float array H x W x 3 for one face."""
    base = np.array(mat.rgb, dtype=np.float32)
    img = np.ones((H, W, 3), np.float32) * base
    nz = rng.normal(0, 1, (H, W, 1)).astype(np.float32) * mat.noise
    img += nz
    if mat.style == 'metal':
        # faint vertical brushing + large soft blotches
        col = rng.normal(0, 1, (1, W, 1)).astype(np.float32) * (mat.noise * 0.45)
        img += col
    elif mat.style == 'concrete':
        coarse = rng.normal(0, 1, (max(1, H // 3 + 1), max(1, W // 3 + 1), 1)).astype(np.float32)
        coarse = np.repeat(np.repeat(coarse, 3, 0), 3, 1)[:H, :W] * (mat.noise * 0.6)
        img += coarse
    elif mat.style == 'brass':
        # smooth polished brass: soft vertical gradient, faint horizontal polish lines
        img = np.ones((H, W, 3), np.float32) * base + rng.normal(0, 1, (H, W, 1)).astype(np.float32) * (mat.noise * 0.45)
        yy = np.linspace(0, 1, H, dtype=np.float32)[:, None, None]
        img *= (1.10 - 0.20 * yy)
        img += rng.normal(0, 1, (H, 1, 1)).astype(np.float32) * 4
    elif mat.style == 'wood':
        rows = np.sin(np.arange(H, dtype=np.float32)[:, None, None] * 1.7 +
                      rng.normal(0, 0.5, (H, 1, 1)).astype(np.float32)) * 9
        img += rows
        for x in range(0, W, 8):
            img[:, x:x + 1] *= 0.72
    elif mat.style == 'glass':
        yy = np.linspace(0, 1, H, dtype=np.float32)[:, None, None]
        img *= (1.25 - 0.45 * yy)
    if mat.streak > 0:
        # rain streaks from the top
        for _ in range(int(W * mat.streak)):
            x = rng.integers(0, W)
            ln = rng.integers(max(1, H // 4), H + 1)
            img[:ln, x] *= 0.9
    if mat.dirt > 0 and H > 3:
        g = np.linspace(0, 1, H, dtype=np.float32)[:, None, None] ** 2
        img *= (1 - mat.dirt * g)
    if mat.scratch > 0:
        for _ in range(int(W * H * mat.scratch / 40) + 0):
            x = rng.integers(0, W)
            y = rng.integers(0, H)
            ln = rng.integers(2, 6)
            for k in range(ln):
                xx, yy2 = x + k, y + (k // 2)
                if xx < W and yy2 < H:
                    img[yy2, xx] = img[yy2, xx] * 0.6 + 0.4 * 200
    if mat.bevel and W >= 3 and H >= 3:
        img[0, :] *= 1.14
        img[:, 0] *= 1.08
        img[-1, :] *= 0.74
        img[:, -1] *= 0.82
    if mat.edge and W >= 6 and H >= 6:
        img[1, 1:-1] *= 0.97
    if mat.rivets and W >= 8 and H >= 8:
        sp = mat.spacing
        pts = []
        for x in range(2, W - 2, sp):
            pts += [(x, 2), (x, H - 3)]
        for y in range(2 + sp, H - 3, sp):
            pts += [(2, y), (W - 3, y)]
        for (x, y) in pts:
            img[y, x] = img[y, x] * 0.5 + np.array([220, 220, 215]) * 0.5
            if y + 1 < H and x + 1 < W:
                img[y + 1, x + 1] *= 0.55
    return _clamp(img)


# --------------------------------------------------------------------------- #
#  Pixel font 3x5 (+ wide M/N/W)                                              #
# --------------------------------------------------------------------------- #
FONT = {
    'A': ["010", "101", "111", "101", "101"], 'B': ["110", "101", "110", "101", "110"],
    'C': ["011", "100", "100", "100", "011"], 'D': ["110", "101", "101", "101", "110"],
    'E': ["111", "100", "110", "100", "111"], 'F': ["111", "100", "110", "100", "100"],
    'G': ["011", "100", "101", "101", "011"], 'H': ["101", "101", "111", "101", "101"],
    'I': ["111", "010", "010", "010", "111"], 'J': ["001", "001", "001", "101", "010"],
    'K': ["101", "101", "110", "101", "101"], 'L': ["100", "100", "100", "100", "111"],
    'M': ["10001", "11011", "10101", "10001", "10001"], 'N': ["1001", "1101", "1011", "1001", "1001"],
    'O': ["0110", "1001", "1001", "1001", "0110"], 'P': ["110", "101", "110", "100", "100"],
    'Q': ["0110", "1001", "1001", "1010", "0101"], 'R': ["110", "101", "110", "101", "101"],
    'S': ["011", "100", "010", "001", "110"], 'T': ["111", "010", "010", "010", "010"],
    'U': ["101", "101", "101", "101", "111"], 'V': ["101", "101", "101", "101", "010"],
    'W': ["10001", "10001", "10101", "11011", "10001"], 'X': ["101", "101", "010", "101", "101"],
    'Y': ["101", "101", "010", "010", "010"], 'Z': ["111", "001", "010", "100", "111"],
    '0': ["111", "101", "101", "101", "111"], '1': ["010", "110", "010", "010", "111"],
    '2': ["110", "001", "010", "100", "111"], '3': ["110", "001", "010", "001", "110"],
    '4': ["101", "101", "111", "001", "001"], '5': ["111", "100", "110", "001", "110"],
    '6': ["011", "100", "111", "101", "111"], '7': ["111", "001", "001", "010", "010"],
    '8': ["111", "101", "111", "101", "111"], '9': ["111", "101", "111", "001", "110"],
    '-': ["000", "000", "111", "000", "000"], '/': ["001", "001", "010", "100", "100"],
    '.': ["0", "0", "0", "0", "1"], ':': ["0", "1", "0", "1", "0"], ' ': ["00", "00", "00", "00", "00"],
    '+': ["000", "010", "111", "010", "000"], '!': ["1", "1", "1", "0", "1"],
    # Cyrillic
    'П': ["111", "101", "101", "101", "101"], 'Л': ["0111", "0101", "0101", "0101", "1101"],
    'Д': ["0110", "0110", "1010", "1111", "1001"], 'Г': ["111", "100", "100", "100", "100"],
    'И': ["1001", "1011", "1101", "1001", "1001"], 'Б': ["111", "100", "110", "101", "110"],
    'У': ["101", "101", "011", "001", "110"], 'Ф': ["010", "111", "111", "010", "010"],
    'Я': ["011", "101", "011", "101", "101"], 'Ж': ["10101", "10101", "01110", "10101", "10101"],
    'Ш': ["10101", "10101", "10101", "10101", "11111"], 'Ц': ["1010", "1010", "1010", "1111", "0001"],
    'Ч': ["101", "101", "011", "001", "001"], 'Ы': ["10001", "10001", "11101", "10101", "11101"],
}
for _lat, _cyr in zip('ABCEHKMOPTXI', 'АВСЕНКМОРТХІ'):
    FONT[_cyr] = FONT[_lat]
FONT['Ї'] = ["101", "010", "010", "010", "111"]
FONT['Й'] = ["0110", "1001", "1011", "1101", "1001"]
FONT['З'] = ["110", "001", "010", "001", "110"]
FONT['№'] = ["1001011", "1101011", "1011000", "1001011", "1001000"]
FONT['Є'] = ["011", "100", "110", "100", "011"]


def text_width(s):
    return sum(len(FONT[c][0]) + 1 for c in s.upper()) - 1


def draw_text(img, x, y, s, rgb, scale=1):
    """Draw pixel text into PIL image at texel (x,y)."""
    px = img.load()
    W, H = img.size
    cx = x
    for c in s.upper():
        g = FONT.get(c, FONT[' '])
        for r, row in enumerate(g):
            for k, bit in enumerate(row):
                if bit == '1':
                    for a in range(scale):
                        for b in range(scale):
                            X, Y = cx + k * scale + a, y + r * scale + b
                            if 0 <= X < W and 0 <= Y < H:
                                px[X, Y] = tuple(rgb) + (255,)
        cx += (len(g[0]) + 1) * scale


def text_centered(img, lines, rgb, y=None, gap=2, scale=1, shadow=None):
    W, H = img.size
    th = len(lines) * 5 * scale + (len(lines) - 1) * gap
    y0 = (H - th) // 2 if y is None else y
    for i, s in enumerate(lines):
        tw = text_width(s) * scale
        x0 = (W - tw) // 2
        yy = y0 + i * (5 * scale + gap)
        if shadow:
            draw_text(img, x0 + 1, yy + 1, s, shadow, scale)
        draw_text(img, x0, yy, s, rgb, scale)


# --------------------------------------------------------------------------- #
#  Decorators (each: f(img, rng) -> None, img is face-sized RGBA PIL image)   #
# --------------------------------------------------------------------------- #
def shade(c, k):
    return tuple(int(max(0, min(255, v * k))) for v in c[:3])


def d_rect(x0, y0, x1, y1, rgb, rel=True, outline=None):
    """Fill rectangle; coordinates are fractions of face size when rel=True."""
    def f(img, rng):
        W, H = img.size
        if rel:
            a, b, c, d = int(round(x0 * W)), int(round(y0 * H)), int(round(x1 * W)) - 1, int(round(y1 * H)) - 1
        else:
            a, b, c, d = x0, y0, x1 - 1, y1 - 1
        dr = ImageDraw.Draw(img)
        if c >= a and d >= b:
            dr.rectangle([a, b, c, d], fill=tuple(rgb) + (255,), outline=(tuple(outline) + (255,)) if outline else None)
    return f


def d_louvres(x0, y0, x1, y1, n=None, dark=(28, 29, 32), light=(120, 122, 126), frame=(40, 41, 44)):
    """Horizontal ventilation slats inside a relative rectangle."""
    def f(img, rng):
        W, H = img.size
        a, b, c, d = int(x0 * W), int(y0 * H), int(x1 * W) - 1, int(y1 * H) - 1
        dr = ImageDraw.Draw(img)
        dr.rectangle([a, b, c, d], fill=frame + (255,))
        y = b + 1
        while y + 1 <= d - 1:
            dr.line([a + 1, y, c - 1, y], fill=light + (255,))
            dr.line([a + 1, y + 1, c - 1, y + 1], fill=dark + (255,))
            y += 3
    return f


def d_vgrille(x0, y0, x1, y1, dark=(26, 27, 30), light=(110, 112, 116)):
    """Vertical slots grille."""
    def f(img, rng):
        W, H = img.size
        a, b, c, d = int(x0 * W), int(y0 * H), int(x1 * W) - 1, int(y1 * H) - 1
        dr = ImageDraw.Draw(img)
        dr.rectangle([a, b, c, d], fill=(48, 49, 52, 255))
        x = a + 1
        while x + 1 <= c - 1:
            dr.line([x, b + 1, x, d - 1], fill=dark + (255,))
            dr.line([x + 1, b + 1, x + 1, d - 1], fill=light + (255,))
            x += 3
    return f


def d_mesh(x0, y0, x1, y1, dark=(22, 23, 26), light=(88, 90, 94), frame=(40, 41, 44)):
    """Perforated grille: framed plate with a regular grid of round-ish holes (not a checkerboard)."""
    def f(img, rng):
        W, H = img.size
        a, b, c, d = int(x0 * W), int(y0 * H), int(x1 * W), int(y1 * H)
        px = img.load()
        for y in range(b, d):
            for x in range(a, c):
                edge = x in (a, c - 1) or y in (b, d - 1)
                if edge:
                    px[x, y] = frame + (255,)
                elif (x - a) % 3 == 1 and (y - b) % 3 == 1:
                    px[x, y] = dark + (255,)
                elif (x - a) % 3 == 2 and (y - b) % 3 == 2:
                    px[x, y] = tuple(min(255, v + 30) for v in light) + (255,)
                else:
                    px[x, y] = light + (255,)
    return f


def d_text(lines, rgb=(222, 224, 228), shadow=(20, 20, 22), y=None, gap=2, scale=1):
    def f(img, rng):
        text_centered(img, lines, rgb, y=y, gap=gap, scale=scale, shadow=shadow)
    return f


def d_border(rgb, width=1):
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        for i in range(width):
            dr.rectangle([i, i, W - 1 - i, H - 1 - i], outline=tuple(rgb) + (255,))
    return f


def d_hseams(n, rgb=(34, 35, 38)):
    """n-1 horizontal seams splitting face in n panels."""
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        for i in range(1, n):
            y = int(i * H / n)
            dr.line([0, y, W - 1, y], fill=rgb + (255,))
    return f


def d_vseams(n, rgb=(34, 35, 38), highlight=None):
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        for i in range(1, n):
            x = int(i * W / n)
            dr.line([x, 0, x, H - 1], fill=rgb + (255,))
            if highlight:
                dr.line([x + 1, 0, x + 1, H - 1], fill=highlight + (255,))
    return f


def d_rivet_rows(rows, spacing=5, light=(200, 200, 196), dark=(30, 30, 32), rel=True):
    """Rows of rivets at given relative y positions."""
    def f(img, rng):
        W, H = img.size
        px = img.load()
        for ry in rows:
            y = int(ry * H) if rel else ry
            for x in range(2, W - 2, spacing):
                if 0 <= y < H:
                    px[x, y] = light + (255,)
                    if y + 1 < H and x + 1 < W:
                        px[x + 1, y + 1] = dark + (255,)
    return f


def d_rivet_cols(cols, spacing=5, light=(200, 200, 196), dark=(30, 30, 32)):
    def f(img, rng):
        W, H = img.size
        px = img.load()
        for rx in cols:
            x = int(rx * W)
            for y in range(2, H - 2, spacing):
                if 0 <= x < W:
                    px[x, y] = light + (255,)
                    if y + 1 < H and x + 1 < W:
                        px[x + 1, y + 1] = dark + (255,)
    return f


def d_stripes(rgb1, rgb2, width=3, diagonal=True):
    def f(img, rng):
        W, H = img.size
        px = img.load()
        for y in range(H):
            for x in range(W):
                k = ((x + y) if diagonal else x) // width
                px[x, y] = (rgb1 if k % 2 == 0 else rgb2) + (255,)
    return f


def d_bolts_ring(cx, cy, r, n, light=(190, 190, 186), dark=(25, 25, 28)):
    def f(img, rng):
        W, H = img.size
        px = img.load()
        for i in range(n):
            a = 2 * math.pi * i / n
            x = int(cx * W + r * W * math.cos(a))
            y = int(cy * H + r * H * math.sin(a))
            if 0 <= x < W and 0 <= y < H:
                px[x, y] = light + (255,)
                if x + 1 < W and y + 1 < H:
                    px[x + 1, y + 1] = dark + (255,)
    return f


def d_disc(cx, cy, r, rgb, ring=None):
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        R = r * min(W, H)
        dr.ellipse([cx * W - R, cy * H - R, cx * W + R - 1, cy * H + R - 1], fill=tuple(rgb) + (255,),
                   outline=(tuple(ring) + (255,)) if ring else None)
    return f


def d_concentric(rgbs):
    """Concentric squares/rings from outside to centre (dish, lens, bore)."""
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        n = len(rgbs)
        for i, c in enumerate(rgbs):
            k = i / n
            a, b = k * W / 2, k * H / 2
            dr.ellipse([a, b, W - 1 - a, H - 1 - b], fill=tuple(c) + (255,))
    return f


def d_lens(rgb=(40, 110, 220)):
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        if W < 4 or H < 4:
            dr.rectangle([0, 0, W - 1, H - 1], fill=tuple(rgb) + (255,))
            dr.point([(0, 0)], fill=(210, 235, 255, 255))
            return
        dr.rectangle([0, 0, W - 1, H - 1], fill=(30, 32, 36, 255))
        dr.ellipse([1, 1, W - 2, H - 2], fill=shade(rgb, 0.55) + (255,))
        if W > 5 and H > 5:
            dr.ellipse([2, 2, W - 3, H - 3], fill=tuple(rgb) + (255,))
        if W > 4 and H > 4:
            dr.point([(3, 3), (4, 3), (3, 4)], fill=(210, 235, 255, 255))
    return f


def d_noise_spots(count, rgb, size=1):
    def f(img, rng):
        W, H = img.size
        dr = ImageDraw.Draw(img)
        for _ in range(count):
            x = int(rng.integers(0, W))
            y = int(rng.integers(0, H))
            dr.rectangle([x, y, x + size - 1, y + size - 1], fill=tuple(rgb) + (255,))
    return f


def d_custom(fn):
    return fn


def face_coords(b, face, W, H):
    """Part-local coordinates of every texel centre of a face: returns dict axis -> 2D array (H, W)."""
    S = SCALE
    i = (np.arange(W) + 0.5) / S
    j = (np.arange(H) + 0.5) / S
    I, J = np.meshgrid(i, j)
    x0, y0, z0 = b.x, b.y, b.z
    x1, y1, z1 = b.x + b.w, b.y + b.h, b.z + b.d
    if face in ('up', 'down'):
        return {'x': x0 + I, 'z': z1 - J}
    if face == 'xneg':
        return {'z': z1 - I, 'y': y0 + J}
    if face == 'xpos':
        return {'z': z0 + I, 'y': y0 + J}
    if face == 'back':
        return {'x': x0 + I, 'y': y0 + J}
    return {'x': x1 - I, 'y': y0 + J}       # front


def d_bands(axis, bands):
    """Like d_zbands, along any part-local axis ('x', 'y' or 'z')."""
    def f(img, rng, b, face):
        W, H = img.size
        c = face_coords(b, face, W, H)
        if axis not in c:
            return
        a = np.array(img)
        for (za, zb, rgb) in bands:
            m = (c[axis] >= za) & (c[axis] < zb)
            if m.any():
                base = a[..., :3][m].astype(np.float32)
                tint = np.array(rgb, np.float32)
                lum = base.mean(-1, keepdims=True) / 160.0
                a[..., :3][m] = np.clip(tint * (0.75 + 0.25 * lum), 0, 255).astype(np.uint8)
        img.paste(Image.fromarray(a, 'RGBA'))
    f.box_aware = True
    return f


def d_zbands(bands):
    """Paint rings around a body along Z: bands = [(z0, z1, rgb), ...] in part-local Z.  Works on every
    face whose texels vary with Z, so a ring continues seamlessly over several boxes."""
    def f(img, rng, b, face):
        W, H = img.size
        c = face_coords(b, face, W, H)
        if 'z' not in c:
            return
        a = np.array(img)
        for (za, zb, rgb) in bands:
            m = (c['z'] >= za) & (c['z'] < zb)
            if m.any():
                base = a[..., :3][m].astype(np.float32)
                tint = np.array(rgb, np.float32)
                lum = base.mean(-1, keepdims=True) / 160.0
                a[..., :3][m] = np.clip(tint * (0.75 + 0.25 * lum), 0, 255).astype(np.uint8)
        img.paste(Image.fromarray(a, 'RGBA'))
    f.box_aware = True
    return f


def d_ztext(text, zc, rgb=(20, 20, 22), yc=None, faces=('xpos', 'xneg')):
    """Text centred at part-local Z = zc on the side faces (reads correctly from both sides)."""
    def f(img, rng, b, face):
        if face not in faces:
            return
        W, H = img.size
        tw = text_width(text)
        if face == 'xpos':
            cx = (zc - b.z) * SCALE
        elif face == 'xneg':
            cx = (b.z + b.d - zc) * SCALE
        else:
            return
        x0 = int(round(cx - tw / 2))
        y0 = (H - 5) // 2 if yc is None else int(round((yc - b.y) * SCALE - 2.5))
        draw_text(img, x0, y0, text, rgb)
    f.box_aware = True
    return f


# --------------------------------------------------------------------------- #
#  Model table                                                                #
# --------------------------------------------------------------------------- #
def _half(v):
    """Snap to multiples of 0.5 (dimensions must be whole texels at SCALE=2)."""
    return round(v * 2) / 2.0


class Part:
    def __init__(self, name, parent, pos=(0.0, 0.0, 0.0), rot=(0.0, 0.0, 0.0), field=None):
        self.name = name
        self.parent = parent
        self.pos = tuple(float(v) for v in pos)
        self.rot = tuple(float(v) for v in rot)   # radians (x, y, z)
        self.field = field


class Box:
    def __init__(self, part, x, y, z, w, h, d, mat, deco, label):
        self.part = part
        self.x, self.y, self.z = x, y, z
        self.w, self.h, self.d = w, h, d
        self.mat = mat
        self.deco = deco
        self.label = label
        self.u = self.v = None

    @property
    def island(self):
        return (2 * (self.d + self.w), self.d + self.h)

    def face_rects(self):
        """UV-space rectangles (u0, v0, u1, v1) for each face, as Minecraft maps them."""
        u, v, w, h, d = self.u, self.v, self.w, self.h, self.d
        return {
            'up': (u + d, v, u + d + w, v + d),
            'down': (u + d + w, v, u + d + 2 * w, v + d),
            'xneg': (u, v + d, u + d, v + d + h),
            'back': (u + d, v + d, u + d + w, v + d + h),
            'xpos': (u + d + w, v + d, u + 2 * d + w, v + d + h),
            'front': (u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h),
        }


class Model:
    def __init__(self, class_name, texture, script, title=''):
        self.class_name = class_name
        self.texture = texture
        self.script = script
        self.title = title
        self.parts = {}
        self.order = []
        self.boxes = []
        self.part('root', None)
        self.java_fields = []        # extra field lines
        self.java_setup_anim = ''    # full setupAnim method source
        self.java_extra = ''         # extra methods
        self.java_constants = ''     # extra public constants (inserted after TEXTURE_FILE)
        self.java_fields_extra = ''  # extra field declarations
        self.java_render_body = ''   # replaces the body of renderToBuffer when set
        self.variants = []           # extra texture files painted on the same UV layout (painters read self.variant)
        self.variant = None
        self.java_ctor_extra = ''    # extra constructor statements (e.g. filling ModelPart arrays)

    # ----- parts -----
    def part(self, name, parent, pos=(0, 0, 0), rot_deg=(0, 0, 0), field=None, rot_rad=None):
        assert name not in self.parts, name
        if rot_rad is None:
            rot_rad = tuple(math.radians(a) for a in rot_deg)
        p = Part(name, parent, pos, rot_rad, field)
        self.parts[name] = p
        self.order.append(name)
        return name

    # ----- boxes -----
    def box(self, part, p0, p1, mat, deco=None, label=None):
        """Axis aligned box in PART-LOCAL coordinates from corner p0 to corner p1."""
        x0, x1 = sorted((p0[0], p1[0]))
        y0, y1 = sorted((p0[1], p1[1]))
        z0, z1 = sorted((p0[2], p1[2]))
        w, h, d = x1 - x0, y1 - y0, z1 - z0
        for dim in (w, h, d):
            assert abs(dim * 2 - round(dim * 2)) < 1e-6, ('dimension must be a multiple of 0.5', label, w, h, d)
            assert dim >= 0
        assert part in self.parts, part
        b = Box(part, x0, y0, z0, w, h, d, mat, self._deco(deco), label or ('%s_%d' % (part, len(self.boxes))))
        self.boxes.append(b)
        return b

    def boxd(self, part, origin, dims, mat, deco=None, label=None):
        x, y, z = origin
        w, h, d = dims
        return self.box(part, (x, y, z), (x + w, y + h, z + d), mat, deco, label)

    @staticmethod
    def _deco(deco):
        out = {f: [] for f in FACES}
        if not deco:
            return out
        for k, fs in deco.items():
            if callable(fs):
                fs = [fs]
            for face in ALIAS.get(k, (k,)):
                out[face].extend(fs)
        return out

    def slab_x(self, name, parent, a, b, x0, x1, thick, inside, mat, deco=None, snap='ceil'):
        """A plate whose long axis runs in the Y/Z plane from point a=(y,z) to b=(y,z).
        It is a part rotated about X.  Thickness grows towards point `inside`=(y,z).
        Returns (part_name, length)."""
        dy, dz = b[0] - a[0], b[1] - a[1]
        ln = math.hypot(dy, dz)
        L = (math.ceil(ln * 2 - 1e-6) if snap == 'ceil' else math.floor(ln * 2 + 1e-6)) / 2.0
        th = math.atan2(-dy, dz)                 # Rx(th) * (0,0,1) == (0, dy, dz)/ln
        ny, nz = math.cos(th), math.sin(th)      # local +Y in parent space
        side = (inside[0] - a[0]) * ny + (inside[1] - a[1]) * nz
        self.part(name, parent, (0.0, a[0], a[1]), rot_rad=(th, 0.0, 0.0))
        y0, y1 = (0.0, thick) if side > 0 else (-thick, 0.0)
        self.box(name, (x0, y0, 0.0), (x1, y1, L), mat, deco, label=name)
        return name, L

    def bar(self, name, parent, p0, p1, size, mat, deco=None, snap='floor', shift=(0.0, 0.0), size_y=None, axis='z'):
        """Square bar from point p0 towards p1 (parent-local coordinates), as a rotated part.
        axis='z': local +Z runs along the bar, `shift` moves it in local X/Y (to keep crossing bars apart).
        axis='y': local +Y runs along the bar (a much smaller UV island for long bars), `shift` is local X/Z."""
        dx, dy, dz = (p1[0] - p0[0], p1[1] - p0[1], p1[2] - p0[2])
        ln = math.sqrt(dx * dx + dy * dy + dz * dz)
        L = (math.ceil(ln * 2 - 1e-6) if snap == 'ceil' else math.floor(ln * 2 + 1e-6)) / 2.0
        if axis == 'y':
            # Ry(yaw) * Rx(pitch) * (0, 1, 0) == (sin p sin yaw, cos p, sin p cos yaw) == d / |d|
            pitch = math.acos(max(-1.0, min(1.0, dy / ln)))
            yaw = math.atan2(dx, dz) if abs(dx) + abs(dz) > 1e-9 else 0.0
            self.part(name, parent, tuple(p0), rot_rad=(pitch, yaw, 0.0))
            sz = size if size_y is None else size_y
            self.box(name, (-size / 2 + shift[0], 0.0, -sz / 2 + shift[1]), (size / 2 + shift[0], L, sz / 2 + shift[1]),
                     mat, deco, label=name)
            return name, L
        pitch = math.asin(max(-1.0, min(1.0, -dy / ln)))
        yaw = math.atan2(dx, dz)
        self.part(name, parent, tuple(p0), rot_rad=(pitch, yaw, 0.0))
        sy = size if size_y is None else size_y
        self.box(name, (-size / 2 + shift[0], -sy / 2 + shift[1], 0.0), (size / 2 + shift[0], sy / 2 + shift[1], L),
                 mat, deco, label=name)
        return name, L

    def extract(self, part, class_name, title=''):
        """A second model made of one subtree of this model; it SHARES the Box objects, so both models use
        the same UV islands and the same texture.  The subtree root is attached to the new root with the
        accumulated pose (translations only)."""
        sub = Model(class_name, self.texture, self.script, title=title)
        chain, n = [], part
        while n != 'root':
            chain.append(self.parts[n])
            n = self.parts[n].parent
        for p in chain[1:]:
            assert all(abs(r) < 1e-12 for r in p.rot), 'extract(): ancestors must not be rotated'
        pos = tuple(sum(p.pos[i] for p in chain) for i in range(3))
        top = self.parts[part]
        sub.part(part, 'root', pos=pos, rot_rad=top.rot, field=top.field)
        keep = {part}
        for name in self.order:
            p = self.parts[name]
            if name != part and p.parent in keep:
                keep.add(name)
                sub.part(name, p.parent, pos=p.pos, rot_rad=p.rot, field=p.field)
        sub.boxes = [b for b in self.boxes if b.part in keep]
        sub.shared_layout = True
        return sub

    # ----- long-along-Z boxes: build them in a part rotated 90 deg about X (saves UV space) -----
    ZL_FACE = {'up': 'front', 'down': 'back', 'xneg': 'xneg', 'xpos': 'xpos', 'front': 'down', 'back': 'up',
               'sides': ('xneg', 'xpos', 'front', 'back'), 'all': FACES, 'x': ('xneg', 'xpos'),
               'y': ('front', 'back'), 'z': ('up', 'down')}

    def zlong_part(self, name, parent, pos=(0.0, 0.0, 0.0)):
        """A helper part rotated +90 deg about X: local (x, Y, Z) shows up in the parent as (x, -Z, Y).
        A box that is long along the parent's Z is long along local Y here, and a Minecraft UV island of
        2*(d+w) x (d+h) is far smaller when the long side is h instead of d."""
        return self.part(name, parent, pos=pos, rot_deg=(90.0, 0.0, 0.0))

    def box_zl(self, part, p0, p1, mat, deco=None, label=None):
        """Box given in the PARENT's coordinates of a zlong_part; face names in `deco` are the parent's too."""
        x0, x1 = sorted((p0[0], p1[0]))
        y0, y1 = sorted((p0[1], p1[1]))
        z0, z1 = sorted((p0[2], p1[2]))
        d2 = {}
        for k, v in (deco or {}).items():
            tgt = self.ZL_FACE[k]
            for t in (tgt if isinstance(tgt, tuple) else (tgt,)):
                d2.setdefault(t, [])
                d2[t] += v if isinstance(v, list) else [v]
        return self.box(part, (x0, z0, -y1), (x1, z1, -y0), mat, d2, label)

    # ----- UV layout -----
    def layout(self):
        """Every box gets its own island.  Shelf packing first (keeps earlier models' layouts stable); if that
        does not fit into 512x512, skyline packing.  Asserts 0 overlaps and 0 islands outside 512x512."""
        if not self._layout_shelf():
            self._layout_skyline()
        self.check_uv()

    def _layout_shelf(self):
        items = sorted(self.boxes, key=lambda b: (-math.ceil(b.island[1]), -math.ceil(b.island[0])))
        x = y = 0
        shelf_h = 0
        for b in items:
            iw = int(math.ceil(b.island[0] - 1e-9))
            ih = int(math.ceil(b.island[1] - 1e-9))
            if x + iw > UV:
                x = 0
                y += shelf_h + GUTTER
                shelf_h = 0
            b.u, b.v = x, y
            x += iw + GUTTER
            shelf_h = max(shelf_h, ih)
        return all(b.v + b.island[1] <= UV for b in self.boxes)

    def _layout_skyline(self):
        """Tallest first, each island at the lowest spot where it fits."""
        items = sorted(self.boxes, key=lambda b: (-math.ceil(b.island[1]), -math.ceil(b.island[0])))
        sky = np.zeros(UV, dtype=np.int32)          # first free row per column (gutter included)
        for b in items:
            iw = int(math.ceil(b.island[0] - 1e-9))
            ih = int(math.ceil(b.island[1] - 1e-9))
            span = iw + GUTTER
            best = None
            for x in range(0, UV - iw + 1):
                y = int(sky[x:min(UV, x + span)].max())
                if best is None or y < best[1]:
                    best = (x, y)
            x, y = best
            b.u, b.v = x, y
            sky[x:min(UV, x + span)] = y + ih + GUTTER

    def check_uv(self):
        rects = []
        for b in self.boxes:
            iw, ih = b.island
            r = (b.u, b.v, b.u + iw, b.v + ih)
            assert r[0] >= 0 and r[1] >= 0 and r[2] <= UV and r[3] <= UV, ('UV island out of 512x512', b.label, r)
            assert float(b.u).is_integer() and float(b.v).is_integer(), ('texOffs must be integer', b.label)
            rects.append((r, b.label))
        overlaps = 0
        for i in range(len(rects)):
            a, la = rects[i]
            for j in range(i + 1, len(rects)):
                c, lc = rects[j]
                if (a[0] < c[2] + GUTTER and c[0] < a[2] + GUTTER and
                        a[1] < c[3] + GUTTER and c[1] < a[3] + GUTTER):
                    overlaps += 1
                    print('UV OVERLAP', la, lc, a, c)
        assert overlaps == 0, '%d UV overlaps' % overlaps
        return True

    def uv_usage(self):
        used = max(b.v + b.island[1] for b in self.boxes)
        return used

    # ----- texture -----
    def paint(self, seed=1234, variant=None):
        S = SCALE
        self.skipped_deco = []
        self.variant = variant
        tex = Image.new('RGBA', (UV * S, UV * S), (0, 0, 0, 0))
        for i, b in enumerate(self.boxes):
            rng = np.random.default_rng(seed + i * 7919)
            for face, (u0, v0, u1, v1) in b.face_rects().items():
                W = int(round((u1 - u0) * S))
                H = int(round((v1 - v0) * S))
                if W <= 0 or H <= 0:
                    continue
                arr = paint_base(W, H, b.mat, rng)
                img = Image.fromarray(arr.astype(np.uint8), 'RGB').convert('RGBA')
                for fn in b.deco[face]:
                    try:
                        if getattr(fn, 'box_aware', False):
                            fn(img, rng, b, face)
                        else:
                            fn(img, rng)
                    except ValueError:
                        # a pattern that does not fit a tiny face: keep the base material there
                        self.skipped_deco.append((b.label, face, getattr(fn, '__name__', '?')))
                tex.paste(img, (int(round(u0 * S)), int(round(v0 * S))))
        tex = dilate(tex, 2)
        self.variant = None
        return tex

    # ----- Java -----
    def emit_java(self, package='com.airwarr.client.model'):
        return JavaEmitter(self, package).source()


def _shift(a, dy, dx):
    """Shift without wrap-around (zeros come in at the border)."""
    out = np.zeros_like(a)
    H, W = a.shape[:2]
    ys, yd = (slice(0, H - dy), slice(dy, H)) if dy >= 0 else (slice(-dy, H), slice(0, H + dy))
    xs, xd = (slice(0, W - dx), slice(dx, W)) if dx >= 0 else (slice(-dx, W), slice(0, W + dx))
    out[yd, xd] = a[ys, xs]
    return out


def dilate(img, n):
    """Bleed island colours into transparent gutter (prevents dark seams at distance)."""
    a = np.array(img)
    for _ in range(n):
        alpha = a[..., 3] > 0
        out = a.copy()
        for dy, dx in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            sh = _shift(a, dy, dx)
            sh_alpha = _shift(alpha, dy, dx)
            m = (~alpha) & sh_alpha & (out[..., 3] == 0)
            out[m] = sh[m]
        a = out
    return Image.fromarray(a, 'RGBA')


# --------------------------------------------------------------------------- #
#  Java emitter                                                               #
# --------------------------------------------------------------------------- #
def jf(v):
    v = float(v)
    if abs(v) < 5e-5:
        v = 0.0
    s = ('%.4f' % v).rstrip('0')
    if s.endswith('.'):
        s += '0'
    if s == '-0.0':
        s = '0.0'
    return s + 'F'


def camel(name):
    parts = name.split('_')
    return parts[0] + ''.join(p[:1].upper() + p[1:] for p in parts[1:])


class JavaEmitter:
    def __init__(self, model, package):
        self.m = model
        self.package = package

    def pose(self, p):
        x, y, z = p.pos
        rx, ry, rz = p.rot
        if abs(rx) < 1e-7 and abs(ry) < 1e-7 and abs(rz) < 1e-7:
            if abs(x) < 1e-7 and abs(y) < 1e-7 and abs(z) < 1e-7:
                return 'PartPose.ZERO'
            return 'PartPose.offset(%s, %s, %s)' % (jf(x), jf(y), jf(z))
        return 'PartPose.offsetAndRotation(%s, %s, %s, %s, %s, %s)' % (jf(x), jf(y), jf(z), jf(rx), jf(ry), jf(rz))

    def body_layer(self):
        m = self.m
        out = []
        out.append('        MeshDefinition mesh = new MeshDefinition();')
        out.append('        PartDefinition root = mesh.getRoot();')
        by_part = {}
        for b in m.boxes:
            by_part.setdefault(b.part, []).append(b)
        has_children = {p.parent for p in m.parts.values() if p.parent}
        for name in m.order:
            if name == 'root':
                assert not by_part.get('root'), 'put boxes into a named part, not root'
                continue
            p = m.parts[name]
            pv = 'root' if p.parent == 'root' else camel(p.parent)
            boxes = by_part.get(name, [])
            decl = ('PartDefinition %s = ' % camel(name)) if name in has_children else ''
            if not boxes:
                out.append('        %s%s.addOrReplaceChild("%s", CubeListBuilder.create(), %s);' % (
                    decl, pv, name, self.pose(p)))
                continue
            out.append('        %s%s.addOrReplaceChild("%s", CubeListBuilder.create()' % (decl, pv, name))
            for b in boxes:
                out.append('                .texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s) // %s' % (
                    b.u, b.v, jf(b.x), jf(b.y), jf(b.z), jf(b.w), jf(b.h), jf(b.d), b.label))
            out.append('                , %s);' % self.pose(p))
        out.append('        return LayerDefinition.create(mesh, %d, %d);' % (UV, UV))
        return '\n'.join(out)

    def path(self, name):
        chain = []
        while name != 'root':
            chain.append(name)
            name = self.m.parts[name].parent
        return list(reversed(chain))

    def source(self):
        m = self.m
        fields = [p for p in (m.parts[n] for n in m.order) if p.field]
        field_lines = '\n'.join('    private final ModelPart %s;' % p.field for p in fields)
        ctor = []
        if m.java_fields_extra:
            field_lines += '\n' + m.java_fields_extra.rstrip()
        for p in fields:
            chain = self.path(p.name)
            expr = 'root' + ''.join('.getChild("%s")' % c for c in chain)
            ctor.append('        this.%s = %s;' % (p.field, expr))
        if m.java_ctor_extra:
            ctor.append(m.java_ctor_extra.rstrip())
        n_boxes = len(m.boxes)
        n_parts = len(m.order) - 1
        src = '''package %(pkg)s;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * %(title)s
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: %(nb)d cubes in %(np)d parts.
 * Texture: %(tex)s, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in %(script)s, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class %(cls)s {
    public static final String TEXTURE_FILE = "%(tex)s";
%(consts)s
    private final ModelPart root;
%(fields)s

    public %(cls)s(ModelPart root) {
        this.root = root;
%(ctor)s
    }

    public static LayerDefinition createBodyLayer() {
%(body)s
    }

%(anim)s

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
%(render)s
    }

    public ModelPart root() {
        return this.root;
    }
%(extra)s}
''' % dict(pkg=self.package, title=m.title, nb=n_boxes, np=n_parts, tex=m.texture, script=m.script,
           cls=m.class_name, fields=field_lines, ctor='\n'.join(ctor), body=self.body_layer(),
           anim=m.java_setup_anim.rstrip(), extra=m.java_extra, consts=m.java_constants,
           render=(m.java_render_body.rstrip() or '        this.root.render(poseStack, buffer, packedLight, packedOverlay);'))
        return src


def rot180(fn):
    """Paint with fn, then rotate the face image 180 deg (for faces whose texture runs upside down)."""
    def f(img, rng):
        tmp = img.rotate(180)
        fn(tmp, rng)
        img.paste(tmp.rotate(180))
    return f


def flip_x(fn):
    """Paint with fn, then mirror horizontally (for faces whose texture is mirrored when seen in game)."""
    def f(img, rng):
        tmp = img.transpose(Image.FLIP_LEFT_RIGHT)
        fn(tmp, rng)
        img.paste(tmp.transpose(Image.FLIP_LEFT_RIGHT))
    return f
