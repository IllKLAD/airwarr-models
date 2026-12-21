# -*- coding: utf-8 -*-
"""
03 — 5V27 two-stage missile for the S-125 "Neva" (Air Warr).
One table, two Java classes, one shared texture (neva_missile.png):
  NevaMissileModel  - sustainer + child group "booster" (setBoosterVisible hides it)
  NevaBoosterModel  - the same booster boxes on their own (spent booster), same coordinates

Flight axis is +Z: nose tip at Z = +30, booster nozzle at Z = -26 (56 px long).
The axis lies at Y = AXIS_Y_PX, so the lowest booster fin tip touches Y = 0 when the missile lies on
the ground.  Wings, canards and booster fins are in the X configuration (45 deg), so the missile can
ride on a rail: the body bottom is AXIS_Y_PX + BODY_RADIUS_PX.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('NevaMissileModel', 'neva_missile.png', 'gen_neva_texture.py',
              title='5V27 missile (S-125 Neva): sustainer with a detachable booster group.')
M = MODEL

FIN_TIP = 11.0
AXIS_Y = -(FIN_TIP * math.cos(math.radians(45)) + 0.5 * math.sin(math.radians(45)))   # lowest fin corner on Y = 0

# ----------------------------------------------------------------- materials
SUS = Mat((206, 208, 211), 'metal', noise=4, rivets=True, spacing=6, dirt=0.06, scratch=0.02)
SUS_P = SUS.derive(rivets=False)
NOSE = Mat((74, 76, 80), 'metal', noise=4, dirt=0.05)
WING = Mat((214, 214, 210), 'metal', noise=4, rivets=False)
CANARD = Mat((88, 90, 95), 'metal', noise=4)
BST = Mat((84, 86, 90), 'metal', noise=5, rivets=True, spacing=6, dirt=0.15, scratch=0.03)
FIN = Mat((196, 196, 192), 'metal', noise=4, dirt=0.06)
EDGE = Mat((62, 64, 68), 'metal', noise=3)
NOZZLE = Mat((34, 34, 37), 'metal', noise=3)
COPPER = Mat((188, 110, 60), 'brass', noise=6)
BRASS = Mat((206, 156, 58), 'brass', noise=6)
GLOW = Mat((255, 150, 40), 'paint', noise=3, bevel=False)

RED = (192, 28, 28)
RING = (52, 54, 58)
SEAM = (150, 152, 156)

SUS_BANDS = d_zbands([(-5.0, -3.5, RED), (17.75, 19.25, RED), (15.75, 16.25, RING), (16.75, 17.25, RING),
                      (5.25, 5.5, SEAM)])
BST_BANDS = d_zbands([(-17.0, -16.75, (52, 54, 58)), (-12.5, -12.25, (52, 54, 58)), (-24.25, -23.75, (60, 62, 66))])


def fin_panel(img, rng):
    """Flat fin: dark edge on the outer border + inner panel line."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(70, 72, 76, 255))
    if W < 6 or H < 6:
        return
    dr.rectangle([2, 2, W - 3, H - 3], outline=(170, 170, 166, 255))
    for (x, y) in ((3, 3), (W - 4, 3), (3, H - 4), (W - 4, H - 4)):
        if 0 <= x < W and 0 <= y < H:
            dr.point([(x, y)], fill=(110, 110, 108, 255))


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(48, 48, 52, 255))
    dr.ellipse([0, 0, W - 1, H - 1], fill=(26, 26, 28, 255))
    dr.ellipse([2, 2, W - 3, H - 3], fill=(12, 10, 10, 255))
    dr.ellipse([W // 2 - 2, H // 2 - 2, W // 2 + 1, H // 2 + 1], fill=(60, 30, 18, 255))


def sustainer_nozzle(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(40, 40, 44, 255))
    dr.ellipse([1, 1, W - 2, H - 2], fill=(14, 12, 12, 255))


def glow_window(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(120, 70, 30, 255))
    if W >= 3 and H >= 3:
        dr.rectangle([1, 1, W - 2, H - 2], fill=(255, 168, 60, 255))


def antenna(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(90, 92, 96, 255))


# =================================================================== PARTS
M.part('missile', 'root', pos=(0.0, AXIS_Y, 0.0), field='missile')
M.part('booster', 'missile', field='booster')

# =================================================================== sustainer (octagonal body from 3 boxes)
S = 'missile'
body_deco = {'all': [SUS_BANDS]}
txt_deco = {'all': [SUS_BANDS, d_ztext('5В27', 0.5), d_ztext('С-125', 10.75)]}
M.box(S, (-2.5, -1.5, -6.0), (2.5, 1.5, 20.0), SUS, txt_deco, label='sustainer_wide')
M.box(S, (-1.5, -2.5, -5.75), (1.5, 2.5, 19.75), SUS, body_deco, label='sustainer_tall')
M.box(S, (-2.0, -2.0, -5.5), (2.0, 2.0, 19.5), SUS, body_deco, label='sustainer_core')
M.box(S, (-1.5, -1.5, -7.0), (1.5, 1.5, -6.0), NOZZLE, {'back': sustainer_nozzle}, label='sustainer_nozzle')
# nose: stepped cone with a probe
M.box(S, (-2.0, -2.0, 20.0), (2.0, 2.0, 24.0), NOSE, label='nose_1')
M.box(S, (-1.5, -1.5, 24.0), (1.5, 1.5, 26.5), NOSE, label='nose_2')
M.box(S, (-1.0, -1.0, 26.5), (1.0, 1.0, 28.5), NOSE.derive(rgb=(64, 66, 70)), label='nose_3')
M.box(S, (-0.5, -0.5, 28.5), (0.5, 0.5, 30.0), NOSE.derive(rgb=(50, 52, 56)), label='nose_probe')
# antenna fairings top / bottom
M.box(S, (-0.5, -3.0, 9.0), (0.5, -2.5, 13.0), SUS_P, {'sides': antenna}, label='antenna_top')
M.box(S, (-0.5, 2.5, 9.0), (0.5, 3.0, 13.0), SUS_P, {'sides': antenna}, label='antenna_bottom')
for k in range(4):
    ang = 45.0 + 90.0 * k
    w = 'wing_%d' % k
    M.part(w, S, rot_deg=(0.0, 0.0, ang))
    M.box(w, (-0.5, 2.0, -3.0), (0.5, 7.5, 5.0), WING, {'x': fin_panel}, label=w)
    M.box(w, (-0.5, 7.5, -2.0), (0.5, 8.5, 2.5), WING.derive(rgb=(200, 200, 196)), {'x': fin_panel}, label=w + '_tip')
    M.box(w, (-1.0, 2.5, -3.5), (1.0, 3.5, 5.5), SUS_P, label=w + '_root')
    c = 'canard_%d' % k
    M.part(c, S, rot_deg=(0.0, 0.0, ang))
    M.box(c, (-0.25, 1.5, 21.0), (0.25, 4.5, 23.5), CANARD, label=c)

# =================================================================== booster (child group)
B = 'booster'
M.box(B, (-3.5, -2.0, -24.5), (3.5, 2.0, -9.0), BST, {'all': [BST_BANDS]}, label='booster_wide')
M.box(B, (-2.0, -3.5, -24.0), (2.0, 3.5, -9.5), BST, {'all': [BST_BANDS]}, label='booster_tall')
M.box(B, (-3.0, -3.0, -24.25), (3.0, 3.0, -9.25), BST, {'all': [BST_BANDS]}, label='booster_core')
M.box(B, (-2.5, -2.5, -26.0), (2.5, 2.5, -24.5), NOZZLE, {'back': bore}, label='booster_nozzle')
M.box(B, (-3.0, -3.0, -25.5), (3.0, 3.0, -25.0), NOZZLE.derive(rgb=(58, 58, 62)), label='nozzle_flange')
M.box(B, (-0.5, -4.0, -23.0), (0.5, -3.5, -10.0), BST.derive(rivets=False), label='cable_duct')
# copper-brass interstage coupling with glowing inspection windows
M.box(B, (-2.5, -2.5, -8.5), (2.5, 2.5, -6.0), COPPER, {'sides': d_hseams(3, (120, 64, 30))}, label='coupling')
M.box(B, (-3.0, -3.0, -9.0), (3.0, 3.0, -8.0), BRASS, label='coupling_flange')
M.box(B, (2.5, -1.0, -7.75), (3.0, 1.0, -6.25), GLOW, {'xpos': glow_window}, label='window_r')
M.box(B, (-3.0, -1.0, -7.75), (-2.5, 1.0, -6.25), GLOW, {'xneg': glow_window}, label='window_l')
# nozzle flange bolts, side handling lugs, umbilical connectors on the coupling
for (bx, by) in ((2.75, 0.0), (-2.75, 0.0), (0.0, 2.75), (0.0, -2.75)):
    M.box(B, (bx - 0.25 - 0.25 * (bx != 0), by - 0.25 - 0.25 * (by != 0), -25.9),
          (bx + 0.25 + 0.25 * (bx != 0), by + 0.25 + 0.25 * (by != 0), -25.4), BRASS.derive(rgb=(150, 120, 70)),
          label='flange_bolt')
for sx in (-1, 1):
    a_, b_ = sorted((sx * 3.5, sx * 4.0))
    for zc in (-20.0, -13.0):
        M.box(B, (a_, -0.75, zc - 0.5), (b_, 0.75, zc + 0.5), EDGE, label='handling_lug')
    M.box(B, (sx * 1.5 - 0.5, -3.0, -8.0), (sx * 1.5 + 0.5, -2.5, -6.5), BRASS, label='umbilical')
for k in range(4):
    f = 'fin_%d' % k
    M.part(f, B, rot_deg=(0.0, 0.0, 45.0 + 90.0 * k))
    M.box(f, (-0.5, 3.0, -24.0), (0.5, 10.5, -15.0), FIN, {'x': fin_panel}, label=f)
    M.box(f, (-0.5, 10.5, -24.0), (0.5, FIN_TIP, -15.0), EDGE, label=f + '_edge')
    M.box(f, (-0.5, 3.0, -15.0), (0.5, FIN_TIP, -14.5), EDGE, label=f + '_lead_edge')
    M.box(f, (-1.0, 4.0, -23.5), (1.0, 5.0, -16.0), BST.derive(rivets=False), label=f + '_root')
    M.box(f, (-1.5, 4.5, -23.0), (1.5, 6.0, -21.0), EDGE, label=f + '_actuator')

# =================================================================== Java
M.java_constants = '''    /** Y of the flight axis (lowest booster fin tip touches Y = 0 when lying on the ground). */
    public static final float AXIS_Y_PX = %sf;
    /** Sustainer / booster body half-width (octagon), px. */
    public static final float BODY_RADIUS_PX = 2.5f;
    public static final float BOOSTER_RADIUS_PX = 3.5f;
    /** Nose tip and booster nozzle along the flight axis (+Z is forward), px. */
    public static final float NOSE_Z_PX = 30.0f;
    public static final float TAIL_Z_PX = -26.0f;
    /** Where the booster separates from the sustainer, px. */
    public static final float STAGE_JOINT_Z_PX = -6.0f;
''' % ('%.4f' % AXIS_Y)
M.java_extra = '''
    /** Shows or hides the booster group (hide it after separation and spawn a NevaBoosterModel instead). */
    public void setBoosterVisible(boolean visible) {
        this.booster.visible = visible;
    }
'''

BOOSTER = M.extract('booster', 'NevaBoosterModel',
                    title='5V27 booster stage on its own (spent booster), same coordinates as inside NevaMissileModel.')
BOOSTER.java_constants = '''    /** Same axis height as NevaMissileModel.AXIS_Y_PX. */
    public static final float AXIS_Y_PX = %sf;
''' % ('%.4f' % AXIS_Y)
BOOSTER.poses = {'hero': []}
EXTRA_MODELS = [BOOSTER]

POSES = {
    'hero': [],
    'sustainer_only': ['setBoosterVisible:false'],
}
