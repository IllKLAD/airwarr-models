# -*- coding: utf-8 -*-
"""
Software renderer for Air Warr model previews.

Input is the JSON part tree dumped by tools/mcstubs (airwarr.tools.Dump) from the
GENERATED JAVA CLASS, so the preview shows exactly what the Java code builds.
Cube -> polygon -> UV mapping is a 1:1 port of net.minecraft.client.model.geom.ModelPart.Cube
(1.21.1); part transforms follow ModelPart.translateAndRotate (translate, then rotationZYX).
The whole model gets scale(-1, -1, 1) like the in-game renderer.
"""
import json
import math

import numpy as np
from PIL import Image, ImageDraw, ImageFont


# ------------------------------------------------------------------ geometry
def rot_zyx(xr, yr, zr):
    cx, sx = math.cos(xr), math.sin(xr)
    cy, sy = math.cos(yr), math.sin(yr)
    cz, sz = math.cos(zr), math.sin(zr)
    Rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    Ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Rz = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return Rz @ Ry @ Rx


def mat4(R=None, t=(0, 0, 0)):
    M = np.eye(4)
    if R is not None:
        M[:3, :3] = R
    M[:3, 3] = t
    return M


def cube_polys(u, v, x, y, z, w, h, d):
    """Port of ModelPart.Cube: returns list of (4 vertices, 4 uvs) in texture pixels."""
    f, f1, f2 = x, y, z
    f3, f4_, f5_ = x + w, y + h, z + d
    V = [None] * 8
    V[0] = (f, f1, f2)      # vertex
    V[1] = (f3, f1, f2)     # vertex1
    V[2] = (f3, f4_, f2)    # vertex2
    V[3] = (f, f4_, f2)     # vertex3
    V[4] = (f, f1, f5_)     # vertex4
    V[5] = (f3, f1, f5_)    # vertex5
    V[6] = (f3, f4_, f5_)   # vertex6
    V[7] = (f, f4_, f5_)    # vertex7
    a4 = u
    a5 = u + d
    a6 = u + d + w
    a7 = u + d + w + w
    a8 = u + d + w + d
    a9 = u + d + w + d + w
    b10 = v
    b11 = v + d
    b12 = v + d + h
    spec = [
        ((5, 4, 0, 1), a5, b10, a6, b11),   # DOWN  (minY: visually the top)
        ((2, 3, 7, 6), a6, b11, a7, b10),   # UP    (maxY: visually the bottom)
        ((0, 4, 7, 3), a4, b11, a5, b12),   # WEST
        ((1, 0, 3, 2), a5, b11, a6, b12),   # NORTH
        ((5, 1, 2, 6), a6, b11, a8, b12),   # EAST
        ((4, 5, 6, 7), a8, b11, a9, b12),   # SOUTH
    ]
    out = []
    for idx, u1, v1, u2, v2 in spec:
        verts = [V[i] for i in idx]
        uvs = [(u2, v1), (u1, v1), (u1, v2), (u2, v2)]
        out.append((verts, uvs))
    return out


def collect(tree, all_parts=False):
    """Walk the dumped tree -> list of quads (world px coords, Y up), uvs in pixels, cube centre.
    A node may carry 'tex_id' (scenes with several models); it is inherited by its children."""
    quads = []

    def walk(node, M, tid=0):
        tid = node.get('tex_id', tid)
        if not node['visible'] and not all_parts:
            return
        x, y, z, xr, yr, zr = node['pose']
        M2 = M @ mat4(None, (x, y, z)) @ mat4(rot_zyx(xr, yr, zr)) @ mat4(np.diag(node.get('scale', (1, 1, 1))))
        for ci, (u, v, cx, cy, cz, w, h, d) in enumerate(node['cubes']):
            centre = (M2 @ np.array([cx + w / 2, cy + h / 2, cz + d / 2, 1.0]))[:3]
            for verts, uvs in cube_polys(u, v, cx, cy, cz, w, h, d):
                P = np.array([list(p) + [1.0] for p in verts]) @ M2.T
                quads.append((P[:, :3], np.array(uvs, float), centre, (node['name'], ci, tid)))
        for c in node['children']:
            walk(c, M2, tid)

    base = mat4(np.diag([-1.0, -1.0, 1.0]))      # scale(-1, -1, 1)
    walk(tree['root'], base)
    return quads


# ------------------------------------------------------------------ camera
class Camera:
    def __init__(self, yaw_deg, pitch_deg, target, scale, size):
        self.W, self.H = size
        yaw, pitch = math.radians(yaw_deg), math.radians(pitch_deg)
        # camera looks from direction (sin yaw, *, cos yaw) toward target
        fwd = -np.array([math.sin(yaw) * math.cos(pitch), math.sin(pitch), math.cos(yaw) * math.cos(pitch)])
        up0 = np.array([0.0, 1.0, 0.0])
        right = np.cross(fwd, up0)
        right /= np.linalg.norm(right)
        up = np.cross(right, fwd)
        self.fwd, self.right, self.up = fwd, right, up
        self.target = np.array(target, float)
        self.scale = scale

    def project(self, P):
        d = P - self.target
        sx = d @ self.right * self.scale + self.W / 2
        sy = -(d @ self.up) * self.scale + self.H / 2
        depth = d @ self.fwd
        return np.stack([sx, sy, depth], -1)


# ------------------------------------------------------------------ raster
def raster_tri(buf_c, buf_z, p, uvz, shade_k, tex, texW, texH, mode='tex', const_col=None):
    H, W = buf_z.shape
    xs, ys = p[:, 0], p[:, 1]
    x0, x1 = int(max(0, math.floor(xs.min()))), int(min(W - 1, math.ceil(xs.max())))
    y0, y1 = int(max(0, math.floor(ys.min()))), int(min(H - 1, math.ceil(ys.max())))
    if x1 < x0 or y1 < y0:
        return
    (ax, ay), (bx, by), (cx, cy) = p[0, :2], p[1, :2], p[2, :2]
    den = (by - cy) * (ax - cx) + (cx - bx) * (ay - cy)
    if abs(den) < 1e-9:
        return
    gx, gy = np.meshgrid(np.arange(x0, x1 + 1) + 0.5, np.arange(y0, y1 + 1) + 0.5)
    l0 = ((by - cy) * (gx - cx) + (cx - bx) * (gy - cy)) / den
    l1 = ((cy - ay) * (gx - cx) + (ax - cx) * (gy - cy)) / den
    l2 = 1 - l0 - l1
    eps = -1e-6
    m = (l0 >= eps) & (l1 >= eps) & (l2 >= eps)
    if not m.any():
        return
    z = l0 * p[0, 2] + l1 * p[1, 2] + l2 * p[2, 2]
    zb = buf_z[y0:y1 + 1, x0:x1 + 1]
    m &= z < zb
    if not m.any():
        return
    if mode == 'tex':
        u = l0 * uvz[0, 0] + l1 * uvz[1, 0] + l2 * uvz[2, 0]
        v = l0 * uvz[0, 1] + l1 * uvz[1, 1] + l2 * uvz[2, 1]
        tu = np.clip((u * texW).astype(int), 0, texW - 1)
        tv = np.clip((v * texH).astype(int), 0, texH - 1)
        col = tex[tv, tu]
        m &= col[..., 3] > 25          # cutout
        if not m.any():
            return
        rgb = col[..., :3].astype(np.float32) * shade_k
    else:
        rgb = np.broadcast_to(np.array(const_col, np.float32), m.shape + (3,))
    cb = buf_c[y0:y1 + 1, x0:x1 + 1]
    cb[m] = rgb[m]
    zb[m] = z[m]


LIGHT0 = np.array([0.2, 1.0, -0.7])
LIGHT0 /= np.linalg.norm(LIGHT0)
LIGHT1 = np.array([-0.2, 1.0, 0.7])
LIGHT1 /= np.linalg.norm(LIGHT1)


def mc_light(n):
    """Approximation of Minecraft's entity diffuse lighting (two lights, 0.4 ambient)."""
    a = max(0.0, n @ LIGHT0) * 0.6 + max(0.0, n @ LIGHT1) * 0.6
    return min(1.0, 0.4 + a)


def render(tree, tex_img, yaw, pitch, size=(900, 700), fit=None, ss=2, ground=True, sun=(0.45, 1.0, 0.3), ground_hole=None):
    quads = collect(tree)
    texs = tex_img if isinstance(tex_img, dict) else {0: tex_img}
    texs = {k: np.array(v.convert('RGBA')) for k, v in texs.items()}
    tw, th = tree['tex']
    W, H = size[0] * ss, size[1] * ss
    pts = np.concatenate([q[0] for q in quads]) if quads else np.zeros((1, 3))
    if fit is None:
        lo, hi = pts.min(0), pts.max(0)
        lo[1] = min(lo[1], 0)
        target = (lo + hi) / 2
        radius = np.linalg.norm(hi - lo) / 2 + 4
        scale = min(W, H) / (2 * radius) * 0.98
    else:
        target, scale = fit
        scale *= ss
    cam = Camera(yaw, pitch, target, scale, (W, H))
    buf_z = np.full((H, W), np.inf, np.float32)
    # sky
    gy = np.linspace(0, 1, H)[:, None, None]
    buf_c = (np.array([150, 190, 235], np.float32) * (1 - gy) + np.array([222, 236, 250], np.float32) * gy) * np.ones((H, W, 3), np.float32)
    # ground plane (y = 0) with block grid
    if ground:
        sxg, syg = np.meshgrid(np.arange(W) + 0.5, np.arange(H) + 0.5)
        a = (sxg - W / 2) / scale
        b = -(syg - H / 2) / scale
        base = target + a[..., None] * cam.right + b[..., None] * cam.up
        f = cam.fwd
        if abs(f[1]) > 1e-6:
            t = -base[..., 1] / f[1]
            P = base + t[..., None] * f
            depth = t
            ok = depth > -1e5
            gxw, gzw = P[..., 0], P[..., 2]
            if ground_hole is not None:       # an excavated pit (underground models): no ground over the footprint
                hx0, hx1, hz0, hz1 = ground_hole
                ok &= ~((gxw > hx0) & (gxw < hx1) & (gzw > hz0) & (gzw < hz1))
            # model origin is at the centre of a block: block borders at +-8, +-24 ... px
            fx = np.mod(gxw + 8, 16)
            fz = np.mod(gzw + 8, 16)
            line = (np.minimum(fx, 16 - fx) < 0.25 / scale * 16 + 0.18) | (np.minimum(fz, 16 - fz) < 0.25 / scale * 16 + 0.18)
            chk = ((np.floor((gxw + 8) / 16) + np.floor((gzw + 8) / 16)) % 2 == 0)
            col = np.where(chk[..., None], np.array([126, 158, 96], np.float32), np.array([118, 150, 90], np.float32))
            col = np.where(line[..., None], col * 0.72, col)
            dist = np.hypot(gxw - target[0], gzw - target[2])
            fade = np.clip((dist - 140) / 160, 0, 1)[..., None]
            col = col * (1 - fade) + buf_c * fade
            buf_c[ok] = col[ok]
            buf_z[ok] = depth[ok] + 1e-3
            # shadows: project quads on ground along the sun
            sunv = np.array(sun, float)
            sunv /= np.linalg.norm(sunv)
            shadow = Image.new('L', (W, H), 0)
            sd = ImageDraw.Draw(shadow)
            for Pq, _, _, _ in quads:
                if Pq[:, 1].max() < 0.05:
                    continue
                S = Pq - (Pq[:, 1:2] / sunv[1]) * sunv[None, :]
                pr = cam.project(S)
                sd.polygon([tuple(p) for p in pr[:, :2]], fill=255)
            sh = np.array(shadow) > 0
            ground_px = ok & sh
            buf_c[ground_px] *= 0.62
    for Pq, uvs, centre, key in quads:
        tex = texs[key[2]]
        texH_px, texW_px = tex.shape[:2]
        pr = cam.project(Pq)
        n = np.cross(Pq[1] - Pq[0], Pq[3] - Pq[0])
        nn = np.linalg.norm(n)
        if nn < 1e-9:
            n = np.cross(Pq[2] - Pq[1], Pq[0] - Pq[1])
            nn = np.linalg.norm(n)
            if nn < 1e-9:
                continue
        n /= nn
        fc = Pq.mean(0)
        if (fc - centre) @ n < 0:
            n = -n
        if n @ cam.fwd > 1e-6:          # back face (Minecraft culls these)
            continue
        k = mc_light(n)
        uvn = uvs / np.array([tw, th], float)
        for tri in ((0, 1, 2), (0, 2, 3)):
            raster_tri(buf_c, buf_z, pr[list(tri)], uvn[list(tri)], k, tex, texW_px, texH_px)
    img = Image.fromarray(np.clip(buf_c, 0, 255).astype(np.uint8), 'RGB')
    if ss > 1:
        img = img.resize(size, Image.LANCZOS)
    return img, (target, scale / ss)


def label(img, text, pos=(10, 8), size=22):
    d = ImageDraw.Draw(img)
    try:
        font = ImageFont.truetype('/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf', size)
    except Exception:
        font = ImageFont.load_default()
    x, y = pos
    for dx, dy in ((1, 1), (2, 2)):
        d.text((x + dx, y + dy), text, fill=(20, 20, 20), font=font)
    d.text((x, y), text, fill=(255, 255, 255), font=font)
    return img


def grid(images, cols, bg=(30, 30, 34)):
    w, h = images[0].size
    rows = (len(images) + cols - 1) // cols
    out = Image.new('RGB', (w * cols, h * rows), bg)
    for i, im in enumerate(images):
        out.paste(im, ((i % cols) * w, (i // cols) * h))
    return out


def load_tree(path):
    with open(path, encoding='utf-8') as f:
        return json.load(f)


# ------------------------------------------------------------------ checks
def _clip(subject, clipper):
    """Sutherland-Hodgman for convex polygons in 2D."""
    def inside(p, a, b):
        return (b[0] - a[0]) * (p[1] - a[1]) - (b[1] - a[1]) * (p[0] - a[0]) >= -1e-9

    def inter(p, q, a, b):
        x1, y1, x2, y2 = p[0], p[1], q[0], q[1]
        x3, y3, x4, y4 = a[0], a[1], b[0], b[1]
        den = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4)
        if abs(den) < 1e-12:
            return q
        t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / den
        return (x1 + t * (x2 - x1), y1 + t * (y2 - y1))

    out = subject
    for i in range(len(clipper)):
        a, b = clipper[i], clipper[(i + 1) % len(clipper)]
        inp, out = out, []
        if not inp:
            break
        s = inp[-1]
        for e in inp:
            if inside(e, a, b):
                if not inside(s, a, b):
                    out.append(inter(s, e, a, b))
                out.append(e)
            elif inside(s, a, b):
                out.append(inter(s, e, a, b))
            s = e
    return out


def _area(poly):
    return 0.5 * abs(sum(poly[i][0] * poly[(i + 1) % len(poly)][1] - poly[(i + 1) % len(poly)][0] * poly[i][1]
                         for i in range(len(poly))))


def _ccw(poly):
    s = sum(poly[i][0] * poly[(i + 1) % len(poly)][1] - poly[(i + 1) % len(poly)][0] * poly[i][1]
            for i in range(len(poly)))
    return poly if s > 0 else list(reversed(poly))


def collect_cubes(tree):
    """World matrix + dims of every visible cube (for occlusion tests)."""
    out = []

    def walk(node, M):
        if not node['visible']:
            return
        x, y, z, xr, yr, zr = node['pose']
        M2 = M @ mat4(None, (x, y, z)) @ mat4(rot_zyx(xr, yr, zr)) @ mat4(np.diag(node.get('scale', (1, 1, 1))))
        Minv = np.linalg.inv(M2)
        for (u, v, cx, cy, cz, w, h, d) in node['cubes']:
            out.append((Minv, cx, cy, cz, w, h, d))
        for c in node['children']:
            walk(c, M2)

    walk(tree['root'], mat4(np.diag([-1.0, -1.0, 1.0])))
    return out


def _occluded(p, n, cubes, eps=0.02):
    """A face point is invisible if just in front of it there is the inside of another cube, or the ground."""
    q = p + n * eps
    if q[1] < 0.0 and n[1] < -0.9:
        return True
    q4 = np.array([q[0], q[1], q[2], 1.0])
    for (Minv, x, y, z, w, h, d) in cubes:
        l = Minv @ q4
        if x + 1e-4 < l[0] < x + w - 1e-4 and y + 1e-4 < l[1] < y + h - 1e-4 and z + 1e-4 < l[2] < z + d - 1e-4:
            return True
    return False


def zfight_check(tree, min_area=0.01):
    """Coplanar, same-facing, overlapping faces of different cubes => Z-fighting.
    Overlaps that are completely buried inside another cube (or face the ground at Y = 0) are invisible and skipped.
    Returns list of hits."""
    quads = collect(tree)
    cubes = collect_cubes(tree)
    info = []
    for i, (P, _, c, key) in enumerate(quads):
        n = np.cross(P[1] - P[0], P[3] - P[0])
        nn = np.linalg.norm(n)
        if nn < 1e-9:
            continue
        n /= nn
        if (P.mean(0) - c) @ n < 0:
            n = -n
        info.append((i, n, float(n @ P[0]), P, key))
    hits = []
    for a in range(len(info)):
        ia, na, da, Pa, ca = info[a]
        for b in range(a + 1, len(info)):
            ib, nb, db, Pb, cb = info[b]
            if ca == cb:
                continue
            if na @ nb < 0.9999 or abs(da - db) > 1e-3:
                continue
            # 2D basis on the plane
            e1 = Pa[1] - Pa[0]
            e1 /= np.linalg.norm(e1)
            e2 = np.cross(na, e1)
            A = _ccw([(p @ e1, p @ e2) for p in Pa])
            B = _ccw([(p @ e1, p @ e2) for p in Pb])
            inter = _clip(A, B)
            if len(inter) >= 3 and _area(inter) > min_area:
                c2 = np.mean(np.array(inter), 0)
                pts2 = [c2] + [c2 + 0.85 * (np.array(v) - c2) for v in inter]
                visible = False
                for (s1, s2) in pts2:
                    p3 = e1 * s1 + e2 * s2 + na * da
                    if not _occluded(p3, na, cubes):
                        visible = True
                        break
                if visible:
                    hits.append((ca, cb, _area(inter)))
    return hits


def bounds(tree):
    quads = collect(tree)
    P = np.concatenate([q[0] for q in quads])
    return P.min(0), P.max(0)
