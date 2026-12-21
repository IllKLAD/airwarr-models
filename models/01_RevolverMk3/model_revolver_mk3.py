# -*- coding: utf-8 -*-
"""
01 — Oerlikon Revolver Gun Mk3 (Air Warr).
Single source of truth: PARTS + BOXES below.  tools/build.py turns it into
RevolverMk3Model.java, gen_revolver_mk3_texture.py (standalone) and revolver_mk3.png.

Assembly stages (setupAnim):
  1  3x3 platform (X/Z -24..+24), brass corners, 4 feet on Y = 0, slewing ring
  2  split faceted turret, vents, red sign, copper handles, OERLIKON REVOLVER GUN MK3
  3  35 mm gun: cannon_pivot (0, -26.4, 0) + recoil_group (shroud, X-truss, cylinders,
     AHEAD coil, muzzle brake ending at Z = +69, axis Y = -0.75)
  4  radar + EO/IR head on the roof (radar_head yaw relative to turret)
"""
import math

from awkit import *  # @kit-import

MODEL = Model('RevolverMk3Model', 'revolver_mk3.png', 'gen_revolver_mk3_texture.py',
              title='Oerlikon Revolver Gun Mk3: 35 mm air defence turret on a 3x3 platform.')
M = MODEL

# ----------------------------------------------------------------- materials
STEEL = Mat((70, 72, 77), 'metal', noise=4, rivets=True, spacing=8, streak=0.12, dirt=0.16, scratch=0.04)
STEEL_P = STEEL.derive(rivets=False)
STEEL_IN = Mat((50, 51, 55), 'metal', noise=5, dirt=0.25)
GUN = Mat((86, 88, 93), 'metal', noise=4, rivets=True, spacing=9, dirt=0.12, scratch=0.04)
GUN_P = GUN.derive(rivets=False)
BARREL = Mat((50, 51, 54), 'metal', noise=4)
TRUSS = Mat((60, 62, 66), 'metal', noise=5, bevel=True)
PANEL = Mat((156, 154, 148), 'concrete', noise=6, dirt=0.12)
PANEL_D = Mat((128, 127, 122), 'concrete', noise=6, dirt=0.15)
FRAME = Mat((84, 84, 86), 'metal', noise=6, dirt=0.2)
DECK = Mat((120, 120, 118), 'concrete', noise=6)
BRASS = Mat((212, 160, 58), 'brass', noise=8)
BRASS_D = Mat((170, 124, 44), 'brass', noise=7)
COPPER = Mat((186, 104, 58), 'brass', noise=6)
RUBBER = Mat((40, 40, 43), 'rubber', noise=4)
RED = Mat((178, 34, 30), 'paint', noise=5)
DISH = Mat((182, 182, 176), 'metal', noise=5)
GLASS = Mat((48, 118, 226), 'glass', noise=3, bevel=False)
DARK = Mat((34, 35, 38), 'metal', noise=3)

WHITE = (226, 228, 230)
BLACK = (22, 22, 24)
SEAM = (38, 39, 43)


def handle_slot(img, rng):
    """Dark horizontal grip slot in the middle-top of a drawer panel."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    cx, cy = W // 2, max(2, H // 3)
    dr.rectangle([cx - 3, cy, cx + 2, cy + 1], fill=(30, 30, 32, 255))
    dr.line([cx - 3, cy + 2, cx + 2, cy + 2], fill=(190, 188, 182, 255))


def forklift_pockets(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for fx in (0.28, 0.72):
        cx = int(fx * W)
        dr.rectangle([cx - 7, 1, cx + 6, H - 2], fill=(18, 18, 20, 255))
        dr.line([cx - 7, 1, cx + 6, 1], fill=(60, 60, 62, 255))


def lifting_eye(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    cx, cy = W // 2, int(H * 0.55)
    dr.rectangle([cx - 2, cy - 3, cx + 1, cy + 3], fill=(40, 30, 14, 255))
    dr.rectangle([cx - 1, cy - 2, cx, cy + 2], fill=(14, 12, 10, 255))
    dr.line([0, 3, W - 1, 3], fill=(150, 108, 34, 255))


def corner_top(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([2, 2, W - 3, H - 3], outline=(176, 128, 40, 255))
    for (x, y) in ((3, 3), (W - 4, 3), (3, H - 4), (W - 4, H - 4)):
        dr.point([(x, y)], fill=(250, 220, 140, 255))
        dr.point([(x + 1, y + 1)], fill=(110, 76, 20, 255))


def bolt_ring(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    r = min(W, H) / 2 - 2
    dr.ellipse([W / 2 - r, H / 2 - r, W / 2 + r, H / 2 + r], outline=(60, 60, 62, 255))
    for i in range(24):
        a = 2 * math.pi * i / 24
        x, y = int(W / 2 + (r - 2) * math.cos(a)), int(H / 2 + (r - 2) * math.sin(a))
        dr.point([(x, y)], fill=(205, 205, 200, 255))
        dr.point([(x + 1, y + 1)], fill=(30, 30, 32, 255))


def gear_teeth(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(W):
        if x % 3 == 0:
            for y in range(H):
                px[x, y] = (36, 36, 38, 255)


def deck_plates(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for k in (1, 2):
        dr.line([int(k * W / 3), 0, int(k * W / 3), H - 1], fill=(92, 92, 90, 255))
        dr.line([0, int(k * H / 3), W - 1, int(k * H / 3)], fill=(92, 92, 90, 255))
    # small warning sign + hatch like on the photo
    dr.rectangle([int(W * 0.72), int(H * 0.86), int(W * 0.72) + 7, int(H * 0.86) + 4], fill=(230, 230, 226, 255))
    dr.rectangle([int(W * 0.72) + 2, int(H * 0.86) + 1, int(W * 0.72) + 5, int(H * 0.86) + 3], fill=(190, 30, 28, 255))


def label_plate(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(44, 45, 49, 255))
    text_centered(img, ['OERLIKON', 'REVOLVER', 'GUN MK3'], WHITE, gap=1, shadow=(14, 14, 16))
    # bracket marks next to the last line, like on the photo
    y = H - 3
    dr.line([1, y - 3, 1, y], fill=(160, 162, 166, 255))
    dr.line([1, y, 4, y], fill=(160, 162, 166, 255))
    dr.line([W - 2, y - 3, W - 2, y], fill=(160, 162, 166, 255))
    dr.line([W - 5, y, W - 2, y], fill=(160, 162, 166, 255))


def red_sign(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(232, 232, 228, 255))
    dr.rectangle([1, 1, W - 2, H - 2], fill=(186, 30, 28, 255))
    dr.line([2, H // 2, W - 3, H // 2], fill=(240, 240, 236, 255))


def hatch(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([1, 1, W - 2, H - 2], outline=(36, 37, 40, 255))
    dr.rectangle([2, 2, W - 3, H - 3], outline=(104, 106, 110, 255))
    dr.rectangle([W // 2 - 2, H // 2, W // 2 + 1, H // 2], fill=(28, 28, 30, 255))
    for (x, y) in ((3, 3), (W - 4, 3), (3, H - 4), (W - 4, H - 4)):
        dr.point([(x, y)], fill=(200, 200, 196, 255))


def muzzle_slots(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for k in range(3):
        x = int(W * (0.12 + 0.28 * k))
        dr.rectangle([x, 2, x + max(2, W // 8), H - 3], fill=(18, 18, 20, 255))


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(60, 61, 64, 255))
    dr.ellipse([1, 1, W - 2, H - 2], fill=(34, 34, 36, 255))
    dr.ellipse([W // 2 - 2, H // 2 - 2, W // 2 + 1, H // 2 + 1], fill=(8, 8, 9, 255))


def coil_rings(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(W):
        for y in range(H):
            if x % 2 == 0:
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.7), int(c[1] * 0.7), int(c[2] * 0.7), 255)


def dish_bowl(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for i, c in enumerate([(128, 128, 124), (150, 150, 146), (172, 172, 168), (196, 196, 192)]):
        k = i * min(W, H) / 9
        dr.ellipse([k, k, W - 1 - k, H - 1 - k], fill=c + (255,))
    for a in range(0, 360, 45):
        r = min(W, H) / 2 - 1
        x = W / 2 + r * 0.8 * math.cos(math.radians(a))
        y = H / 2 + r * 0.8 * math.sin(math.radians(a))
        dr.line([W / 2, H / 2, x, y], fill=(140, 140, 136, 255))


def eo_side(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for y in range(2, H - 2, 3):
        dr.line([2, y, W - 3, y], fill=(52, 54, 58, 255))
    dr.rectangle([W - 5, 2, W - 3, 4], fill=(40, 120, 230, 255))


def vent_mesh_small(img, rng):
    d_mesh(0.15, 0.2, 0.85, 0.8)(img, rng)


def wear_bottom(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(max(0, H - 3), H):
        for x in range(W):
            c = px[x, y]
            px[x, y] = (int(c[0] * 0.8), int(c[1] * 0.78), int(c[2] * 0.75), 255)


# =================================================================== PARTS
M.part('platform', 'root', field='platform')
M.part('turret', 'root', field='turret')
M.part('turret_body', 'turret', field='turretBody')
M.part('cannon_pivot', 'turret', pos=(0.0, -26.4, 0.0), field='cannonPivot')
M.part('recoil_group', 'cannon_pivot', field='recoilGroup')
M.part('radar_mount', 'turret', field='radarMount')
M.part('radar_head', 'radar_mount', pos=(13.0, -35.5, -6.0), field='radarHead')

# =================================================================== STAGE 1: platform
P = 'platform'
for sx in (-1, 1):
    for sz in (-1, 1):
        cx, cz = 20.5 * sx, 20.5 * sz
        M.box(P, (cx - 3, -1, cz - 3), (cx + 3, 0, cz + 3), RUBBER, label='foot_pad')
        M.box(P, (cx - 2, -3, cz - 2), (cx + 2, -1, cz + 2), FRAME.derive(rgb=(62, 62, 64)), label='foot_post')
        M.box(P, (cx - 3.5, -13, cz - 3.5), (cx + 3.5, -3, cz + 3.5), BRASS,
              {'sides': lifting_eye, 'up': corner_top}, label='brass_corner')
M.box(P, (-22.5, -5.5, -22.5), (22.5, -3.5, 22.5), FRAME, {'sides': forklift_pockets}, label='base_frame')
M.box(P, (-23, -11.5, -23), (23, -5.5, 23), PANEL_D, {'sides': d_vseams(4, (96, 95, 92))}, label='platform_slab')
for side in ('front', 'back', 'xneg', 'xpos'):
    for (a, b) in ((-16.5, -6), (-5, 5), (6, 16.5)):
        deco = {side: [handle_slot, d_border((104, 103, 99))]}
        if side == 'front':
            M.box(P, (a, -11, 23), (b, -6, 23.5), PANEL, deco, label='drawer_f')
        elif side == 'back':
            M.box(P, (a, -11, -23.5), (b, -6, -23), PANEL, deco, label='drawer_b')
        elif side == 'xneg':
            M.box(P, (-23.5, -11, a), (-23, -6, b), PANEL, deco, label='drawer_w')
        else:
            M.box(P, (23, -11, a), (23.5, -6, b), PANEL, deco, label='drawer_e')
M.box(P, (-22, -12, -22), (22, -11.5, 22), DECK, {'up': deck_plates}, label='deck_plate')
# fixed bearing ring (stepped disc)
M.box(P, (-11, -13.5, -11), (11, -12, 11), FRAME, {'up': bolt_ring, 'sides': gear_teeth}, label='bearing_core')
for sg in (-1, 1):
    a, b = sorted((sg * 11, sg * 13.5))
    M.box(P, (a, -13, -5), (b, -12, 5), FRAME, {'sides': gear_teeth}, label='bearing_tab_x')
    M.box(P, (-5, -13, a), (5, -12, b), FRAME, {'sides': gear_teeth}, label='bearing_tab_z')
# small deck boxes seen on the photo
M.box(P, (15, -13, 10), (19, -12, 14), STEEL_P, {'up': hatch}, label='deck_box')
M.box(P, (-19, -12.5, 14), (-14, -12, 18), RED, {'up': red_sign}, label='deck_sign')

# =================================================================== STAGE 2: turret body
T = 'turret_body'
# rotating ring
M.box(T, (-11, -15, -11), (11, -13.5, 11), STEEL_IN, {'sides': d_rivet_rows([0.5], 4)}, label='turret_ring')
for sg in (-1, 1):
    a, b = sorted((sg * 11, sg * 12.5))
    M.box(T, (a, -14.5, -5), (b, -13.5, 5), STEEL_IN, label='turret_ring_tab_x')
    M.box(T, (-5, -14.5, a), (5, -13.5, b), STEEL_IN, label='turret_ring_tab_z')
# slot floor and rear wall between the halves
M.box(T, (-6, -16, -11), (6, -15, 11), STEEL_IN, label='slot_floor')
M.box(T, (-6, -31, -14), (6, -23.5, -12.5), STEEL_P, {'back': [d_louvres(0.15, 0.2, 0.85, 0.8)]}, label='slot_rear_wall')
M.box(T, (-7, -28, -1.5), (7, -25, 1.5), DARK, label='trunnion_axle')

YT, YM, YB = -32.0, -23.5, -15.0     # top, middle ridge, bottom of the hexagonal profile
ZC, ZP = 11.0, 19.0                  # core half-length, ridge (prow) half-length

for s in (-1, 1):
    def X(a, b):
        return (min(s * a, s * b), max(s * a, s * b))
    out_face = 'xpos' if s > 0 else 'xneg'
    in_face = 'xneg' if s > 0 else 'xpos'
    x0, x1 = X(6, 21)
    core_deco = {
        out_face: [d_hseams(2, SEAM), d_rivet_rows([0.06, 0.94], 5)],
        in_face: [wear_bottom],
        'up': [d_vseams(2, SEAM), d_rivet_rows([0.5], 6)],
    }
    tag = 'L' if s < 0 else 'R'
    M.box(T, (x0, YT, -ZC), (x1, YB, ZC), STEEL, core_deco, label='half_core_' + tag)
    # text label, vents, red sign, copper handles on the outer side
    lx0, lx1 = X(21, 21.5)
    M.box(T, (lx0, -27, -10), (lx1, -17.5, 10), STEEL_P, {out_face: label_plate}, label='label_' + tag)
    for (za, zb) in ((-9, -3), (3, 9)):
        M.box(T, (lx0, -31, za), (lx1, -28, zb), STEEL_P, {out_face: d_louvres(0.05, 0.08, 0.95, 0.92)},
              label='vent_' + tag)
    M.box(T, (lx0, -31, -2), (lx1, -28, 2), RED, {out_face: red_sign}, label='sign_' + tag)
    hx0, hx1 = X(21, 22)
    for zc in (-6.0, 6.0):
        M.box(T, (hx0, -16.5, zc - 2.5), (hx1, -15.5, zc + 2.5), COPPER, label='handle_' + tag)
    # faceted prow and stern: rotated plates + hidden fill
    px0, px1 = X(6.25, 20.75)       # upper plates
    lx0_, lx1_ = X(6.5, 20.5)       # lower plates (different inset: no coplanar side faces at the ridge)
    fx0, fx1 = X(6.75, 20.25)       # hidden fills
    for sz, nm in ((1, 'front'), (-1, 'back')):
        up_deco = {'up': [hatch] if sz > 0 else [d_rivet_rows([0.2, 0.8], 5)]}
        lo_deco = {'down': [d_louvres(0.12, 0.15, 0.88, 0.85)]}
        M.slab_x('%s_upper_%s' % (nm, tag), T, (YT, sz * ZC), (YM, sz * ZP), px0, px1, 2.5,
                 (YM, sz * ZC), STEEL, up_deco)
        M.slab_x('%s_lower_%s' % (nm, tag), T, (YB, sz * ZC), (YM, sz * ZP), lx0_, lx1_, 2.5,
                 (YM, sz * ZC), STEEL, lo_deco)
        za, zb = sorted((sz * 11, sz * 14))
        M.box(T, (fx0, -28.5, za), (fx1, -18.5, zb), STEEL_IN, label='fill_a_%s_%s' % (nm, tag))
        za, zb = sorted((sz * 14, sz * 16.5))
        M.box(T, (fx0, -26, za), (fx1, -21, zb), STEEL_IN, label='fill_b_%s_%s' % (nm, tag))

# roof hatch on the left half, antenna whip at the back
M.box(T, (-18, -32.5, -8), (-10, -32, 2), STEEL_P, {'up': hatch}, label='roof_hatch')
M.box(T, (-18.5, -33.5, -9.5), (-16.5, -31.5, -7.5), DARK, label='antenna_base')
M.box(T, (-17.75, -43.5, -8.75), (-17.25, -33.5, -8.25), DARK, label='antenna_whip')

# =================================================================== STAGE 3: cannon (local to cannon_pivot)
C = 'cannon_pivot'
M.box(C, (-5, -6, -10), (5, 4, 8), GUN,
      {'up': [d_vseams(2, SEAM)], 'x': [d_rect(0.55, 0.2, 0.85, 0.55, (54, 56, 60), outline=SEAM)],
       'back': [d_mesh(0.2, 0.25, 0.8, 0.75)]}, label='receiver')
M.box(C, (-3.5, -8, -7), (3.5, -6, 3), GUN_P, {'up': vent_mesh_small, 'x': vent_mesh_small}, label='feeder_housing')
M.box(C, (-6, -2, -2), (-5, 2, 2), BRASS_D, label='trunnion_L')
M.box(C, (5, -2, -2), (6, 2, 2), BRASS_D, label='trunnion_R')

R = 'recoil_group'
# wedge shroud: central box + tapered top/bottom plates + hidden fills
M.box(R, (-4.5, -3.5, 8), (4.5, 1.5, 50), GUN,
      {'x': [d_rivet_rows([0.15, 0.85], 6), d_rect(0.08, 0.35, 0.16, 0.65, (40, 41, 44))],
       'front': [d_rect(0.2, 0.2, 0.8, 0.8, (40, 41, 44))]}, label='shroud_core')
M.slab_x('shroud_top', R, (-6.0, 8.0), (-3.5, 50.0), -4.25, 4.25, 1.5, (0.0, 8.0), GUN,
         {'up': [d_rivet_rows([0.15, 0.85], 6), d_vseams(3, SEAM)]}, snap='floor')
M.slab_x('shroud_bottom', R, (4.0, 8.0), (1.5, 50.0), -4.25, 4.25, 1.5, (0.0, 8.0), GUN_P, snap='floor')
M.box(R, (-4, -4.5, 8), (4, -3.5, 30), GUN_P, label='shroud_fill_top')
M.box(R, (-4, 1.5, 8), (4, 2.5, 30), GUN_P, label='shroud_fill_bottom')
# barrel, AHEAD coil, muzzle brake (tip at Z = 69, axis Y = -0.75)
M.box(R, (-1.25, -2.0, 46), (1.25, 0.5, 61), BARREL, label='barrel')
M.box(R, (-2.25, -3.0, 52.5), (2.25, 1.5, 53), BRASS_D, label='coil_ring_rear')
M.box(R, (-2, -2.75, 53), (2, 1.25, 57.5), COPPER, {'sides': coil_rings}, label='ahead_coil')
M.box(R, (-2.25, -3.0, 57.5), (2.25, 1.5, 58), BRASS_D, label='coil_ring_front')
M.box(R, (-2, -2.75, 61), (2, 1.25, 69), BARREL.derive(rgb=(58, 59, 62)),
      {'x': muzzle_slots, 'up': muzzle_slots, 'down': muzzle_slots, 'front': bore}, label='muzzle_brake')
# two hydraulic recoil cylinders underneath (+Y) and their lug
for sx in (-1, 1):
    a, b = sorted((sx * 1.5, sx * 3.5))
    M.box(R, (a, 4, -8), (b, 6, 10), DARK.derive(rgb=(70, 72, 76)), {'sides': d_hseams(2, (40, 40, 44))},
          label='recoil_cylinder')
    a, b = sorted((sx * 2.0, sx * 3.0))
    M.box(R, (a, 4.5, 10), (b, 5.5, 14), DISH, label='piston_rod')
M.box(R, (-4, 3, 14), (4, 6, 15.5), GUN_P, label='cylinder_lug')

# open triangular X-truss under the shroud
y16 = 4.0 - 2.5 * (16.0 - 8.0) / 42.0
slope = math.atan2(2.5, 42.0)
M.part('truss', R, pos=(0.0, y16, 16.0), rot_rad=(slope, 0.0, 0.0))
M.box('truss', (-3.75, -0.5, 0), (-2.75, 0.5, 32), TRUSS, label='chord_L')
M.box('truss', (2.75, -0.5, 0), (3.75, 0.5, 32), TRUSS, label='chord_R')
M.box('truss', (-0.75, 5.5, -0.75), (0.75, 7, 32.75), TRUSS, label='chord_bottom')
dx, dy = 3.5, 6.25
phi = math.atan2(dx, dy)
for s, tag in ((1, 'r'), (-1, 'l')):
    side = 'truss_' + tag
    M.part(side, 'truss', pos=(s * 3.5, 0.0, 0.0), rot_rad=(0.0, 0.0, s * phi))
    for k in range(5):
        zk = 8.0 * k
        dz = 0.0 if s > 0 else 0.05     # keeps the two posts' faces out of one plane where they meet
        M.box(side, (-0.5, 0, zk - 0.5 + dz), (0.5, 7, zk + 0.5 + dz), TRUSS, label='post_%s%d' % (tag, k))
    for k in range(4):
        zk = 8.0 * k
        th_a = math.atan2(-7.0, 8.0)
        th_b = math.atan2(-7.0, -8.0)
        M.part('%s_da%d' % (side, k), side, pos=(0.0, 0.0, zk), rot_rad=(th_a, 0.0, 0.0))
        M.box('%s_da%d' % (side, k), (-0.6, -0.5, 0), (0.4, 0.5, 10.5), TRUSS, label='diag')
        M.part('%s_db%d' % (side, k), side, pos=(0.0, 0.0, zk + 8.0), rot_rad=(th_b, 0.0, 0.0))
        M.box('%s_db%d' % (side, k), (-0.4, -0.5, 0), (0.6, 0.5, 10.5), TRUSS, label='diag')

# =================================================================== STAGE 4: radar & EO/IR
RM = 'radar_mount'
M.box(RM, (9.5, -34, -9.5), (16.5, -32, -2.5), BRASS, {'sides': d_rivet_rows([0.5], 3)}, label='radar_pedestal')
M.box(RM, (11, -35.5, -8), (15, -34, -4), BRASS_D, label='radar_collar')

H = 'radar_head'
M.box(H, (-3, -1, -3), (3, 0, 3), DARK.derive(rgb=(64, 66, 70)), {'up': bolt_ring}, label='turntable')
M.box(H, (-1.5, -7.5, -1.5), (1.5, -1, 1.5), BRASS, label='column')
M.box(H, (-3, -9, -3.5), (3, -7.5, -1.5), BRASS, label='fork_base')
for sx in (-1, 1):
    a, b = sorted((sx * 1.5, sx * 3))
    M.box(H, (a, -13, -3.5), (b, -9, -1.5), BRASS, label='fork_prong')
cxd, cyd = -9.5, -11.5
M.box(H, (-8, cyd - 0.75, -3.25), (6.5, cyd + 0.75, -1.75), DARK, label='elevation_axle')
M.box(H, (cxd - 1.5, cyd - 1.5, -3.5), (cxd + 1.5, cyd + 1.5, -1.5), BRASS, label='dish_hub')
M.box(H, (cxd - 4, cyd - 4, -1.5), (cxd + 4, cyd + 4, -0.5), DISH, {'front': dish_bowl}, label='dish_bowl')
for (a, b, c, d) in ((-3, 3, -5.5, -4), (-3, 3, 4, 5.5), (-5.5, -4, -3, 3), (4, 5.5, -3, 3)):
    M.box(H, (cxd + a, cyd + c, -1.5), (cxd + b, cyd + d, 1), DISH.derive(rgb=(166, 166, 160)), label='dish_rim')
for (a, c) in ((-4.5, -4.5), (3, -4.5), (-4.5, 3), (3, 3)):
    M.box(H, (cxd + a, cyd + c, -1), (cxd + a + 1.5, cyd + c + 1.5, 1), DISH.derive(rgb=(160, 160, 154)),
          label='dish_corner')
M.box(H, (cxd - 0.75, cyd - 0.75, -0.5), (cxd + 0.75, cyd + 0.75, 3), DARK, label='feed_horn')
M.box(H, (6, -14.5, -4), (12, -8.5, 3), STEEL_P.derive(rgb=(92, 94, 100)), {'x': eo_side, 'up': d_mesh(0.2, 0.2, 0.8, 0.6)},
      label='eo_ir_box')
M.box(H, (7, -13.5, 3), (10, -10.5, 3.5), GLASS, {'front': d_lens((44, 120, 236))}, label='eo_lens_main')
M.box(H, (10.5, -13.5, 3), (11.5, -12.5, 3.5), GLASS, {'front': d_lens((70, 170, 255))}, label='eo_lens_ir')
M.box(H, (7.5, -15.5, -2.5), (10.5, -14.5, 1.5), DARK, label='eo_top_rail')

# =================================================================== Java animation contract
M.java_setup_anim = '''    /**
     * @param stage          assembly stage 0..4 (1 platform, 2 turret, 3 gun, 4 radar/EO)
     * @param turretYawDeg   turret yaw in degrees
     * @param barrelPitchDeg gun elevation in degrees (positive = up)
     * @param radarYawDeg    absolute radar yaw in degrees (the head is counter-rotated by the turret yaw)
     * @param recoilProgress 0..1, the recoil group slides back by up to 4.2 px
     */
    public void setupAnim(int stage, float turretYawDeg, float barrelPitchDeg, float radarYawDeg, float recoilProgress) {
        this.platform.visible = stage >= 1;
        this.turretBody.visible = stage >= 2;
        this.cannonPivot.visible = stage >= 3;
        this.radarMount.visible = stage >= 4;

        this.turret.yRot = (float) Math.toRadians(turretYawDeg);
        this.cannonPivot.xRot = (float) Math.toRadians(barrelPitchDeg);
        this.recoilGroup.z = -recoilProgress * 4.2f;
        this.radarHead.yRot = (float) Math.toRadians(radarYawDeg - turretYawDeg);
    }
'''

# =================================================================== previews
# setupAnim argument lists for the renders made by tools/build.py
POSES = {
    'hero': [4, 0, 35, 25, 0],
    'stage1': [1, 0, 0, 0, 0],
    'stage2': [2, 0, 0, 0, 0],
    'stage3': [3, 0, 20, 0, 0],
    'stage4': [4, 0, 20, 0, 0],
    'level': [4, 0, 0, 0, 0],
    'aim': [4, 40, 60, 100, 1],
}
