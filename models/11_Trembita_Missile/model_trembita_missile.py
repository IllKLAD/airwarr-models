# -*- coding: utf-8 -*-
"""
11 — "Trembita" Ukrainian pulsejet cruise missile with its solid booster (Air Warr).
One table, two Java classes, two textures on the same UV layout:
  TrembitaMissileModel  - airframe + child group "booster"; setupAnim(boosterVisible)
  TrembitaBoosterModel  - the same booster boxes on their own (spent booster), same coordinates
  trembita_missile.png  - combat marking (ТРЕМБІТА / БОЙОВА ЧАСТИНА 20КГ / № 004-UA)
  trembita_decoy.png    - decoy marking (ПРИМАНКА / БЕЗ БЧ, yellow nose band)

Coordinates are fixed by the contract: the fuselage axis is Y = 0, Z -25..+25 (nose at +Z),
FUSELAGE_BELLY_Y_PX = 3.5, pulsejet nozzle at (Y -6.5, Z -25), booster nozzle at (Y 5.2, Z -25).
Tandem wings: front LOWER pair + rear UPPER pair, both with bright orange winglets turned up.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('TrembitaMissileModel', 'trembita_missile.png', 'gen_trembita_missile_texture.py',
              title='Trembita pulsejet cruise missile with the jettisonable solid booster.')
M = MODEL
M.free_floating = True
M.variants = ['trembita_decoy.png']

PJ_Y, PJ_Z = -6.5, -25.0
BST_Y, BST_Z = 5.2, -25.0
BELLY_Y = 3.5

# ----------------------------------------------------------------- materials
OLIVE = Mat((128, 130, 112), 'metal', noise=4, rivets=True, spacing=8, dirt=0.1, streak=0.1)
OLIVE_P = OLIVE.derive(rivets=False)
STEEL = Mat((122, 116, 108), 'metal', noise=5, dirt=0.05)
STEEL_D = Mat((84, 80, 76), 'metal', noise=4)
BOOST = Mat((92, 64, 52), 'metal', noise=5, dirt=0.1)
ORANGE = Mat((240, 150, 30), 'paint', noise=4)
WING = Mat((150, 152, 146), 'metal', noise=4, rivets=False)
DARK = Mat((40, 40, 42), 'metal', noise=3)

WHITE_TXT = (236, 236, 228)
HEAT = d_zbands([(-24.0, -20.0, (140, 84, 60)), (-14.0, -11.0, (150, 90, 62)), (-4.0, -1.5, (136, 86, 66)),
                 (4.0, 6.0, (146, 92, 64))])


def markings(img, rng, b, face):
    """Fuselage side texts in two rows (34 px of flat side = 68 texels per row): rear half + front half.
    Combat or decoy set depending on the texture variant."""
    if face not in ('xpos', 'xneg'):
        return
    decoy = M.variant == 'trembita_decoy.png'
    items = [('ТРЕМБІТА', -9.25, 0), ('№ 004-UA', -8.5, 6)]
    if decoy:
        items += [('ПРИМАНКА', 8.5, 0), ('БЕЗ БЧ', 8.5, 6)]
    else:
        items += [('БОЙОВА', 8.5, 0), ('ЧАСТИНА', 8.5, 6)]
    for text, zc, y in items:
        tw = text_width(text)
        cx = (zc - b.z) * SCALE if face == 'xpos' else (b.z + b.d - zc) * SCALE
        draw_text(img, int(round(cx - tw / 2)), y, text, WHITE_TXT)


def wing_stencil(img, rng, b, face):
    """'20КГ' stencilled on top of the front wings (the warhead mass does not fit the fuselage side)."""
    if face != 'up' or M.variant == 'trembita_decoy.png':
        return
    W, H = img.size
    text_centered(img, ['20КГ'], (60, 60, 54))


wing_stencil.box_aware = True


markings.box_aware = True


def decoy_band(img, rng, b, face):
    """Decoy: wide yellow ring behind the nose."""
    if M.variant != 'trembita_decoy.png':
        return
    d_zbands([(18.0, 20.0, (238, 200, 40))])(img, rng, b, face)


decoy_band.box_aware = True


def access_door(img, rng, b, face):
    if face not in ('xpos', 'xneg'):
        return
    W, H = img.size
    c = face_coords(b, face, W, H)
    a = np.array(img)
    m = ((np.abs(c['z'] - 3.5) < 0.26) | (np.abs(c['z'] - 6.0) < 0.26)) & (c['y'] > -2.5) & (c['y'] < 0.5)
    m |= ((np.abs(c['y'] + 2.5) < 0.26) | (np.abs(c['y'] - 0.5) < 0.26)) & (c['z'] > 3.5) & (c['z'] < 6.0)
    a[..., :3][m] = (80, 82, 70)
    img.paste(Image.fromarray(a, 'RGBA'))


access_door.box_aware = True


def seams(img, rng, b, face):
    d_zbands([(z, z + 0.25, (96, 98, 84)) for z in (-17.0, -6.0, 7.0, 17.0)])(img, rng, b, face)


seams.box_aware = True


def orange_tip(img, rng, b, face):
    """Orange outer end of a wing (the last 2.5 px of the span)."""
    W, H = img.size
    c = face_coords(b, face, W, H)
    if 'x' not in c:
        return
    a = np.array(img)
    m = np.abs(c['x']) > 12.5
    a[..., :3][m] = (240, 150, 30)
    img.paste(Image.fromarray(a, 'RGBA'))


orange_tip.box_aware = True


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(50, 46, 42, 255))
    dr.ellipse([0, 0, W - 1, H - 1], fill=(14, 12, 12, 255))


def intake(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(90, 86, 80, 255))
    dr.ellipse([1, 1, W - 2, H - 2], fill=(20, 18, 18, 255))


def rivet_ring(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(1, W, 3):
        px[x, H // 2] = (200, 196, 188, 255)


# =================================================================== PARTS
M.part('missile', 'root', field='missile')
M.part('booster', 'missile', field='booster')
S = 'missile'

# chamfered octagonal fuselage: wide + tall boxes (staggered ends), belly at Y = 3.5
fdeco = {'x': [seams, markings, decoy_band], 'y': [seams, decoy_band]}
M.box(S, (-3.5, -3.0, -17.0), (3.5, 3.0, 17.0), OLIVE, fdeco, label='fuselage_wide')
M.box(S, (-2.5, -3.5, -16.75), (2.5, BELLY_Y, 16.75), OLIVE, {'all': [seams, decoy_band]}, label='fuselage_tall')
# faceted nose (front) and tapered tail
for i, (hx, hy, z0, z1) in enumerate(((3.0, 2.75, 17.0, 20.0), (2.5, 2.25, 20.0, 22.5), (1.75, 1.5, 22.5, 24.0),
                                       (1.0, 1.0, 24.0, 25.0))):
    M.box(S, (-hx, -hy, z0), (hx, hy, z1), OLIVE_P.derive(rgb=(132 - 3 * i, 134 - 3 * i, 116 - 3 * i)), {'all': decoy_band},
          label='nose_%d' % i)
for i, (hx, hy, z0, z1) in enumerate(((3.0, 2.75, -20.0, -17.0), (2.25, 2.0, -22.0, -20.0))):
    M.box(S, (-hx, -hy, z0), (hx, hy, z1), OLIVE_P.derive(rgb=(120 - 6 * i, 122 - 6 * i, 106 - 6 * i)), label='tail_%d' % i)
M.box(S, (-0.25, -5.5, -21.5), (0.25, -2.5, -18.0), OLIVE_P, label='tail_fin')
M.box(S, (-0.25, -4.5, 14.0), (0.25, -3.0, 15.5), DARK, label='antenna')

# pulsejet on two pylons (axis Y = -6.5, nozzle exit at Z = -25)
P = 'pulsejet'
M.part(P, S, pos=(0.0, PJ_Y, 0.0))
pj = {'all': [HEAT]}
M.box(P, (-1.5, -1.0, -25.0), (1.5, 1.0, 1.0), STEEL, pj, label='pj_tube_wide')
M.box(P, (-1.0, -1.5, -24.75), (1.0, 1.5, 0.75), STEEL, pj, label='pj_tube_tall')
M.box(P, (-1.25, -1.25, -25.5), (1.25, 1.25, -24.5), DARK, {'back': bore}, label='pj_nozzle')
M.box(P, (-2.0, -2.0, 1.0), (2.0, 2.0, 2.0), STEEL_D, {'sides': rivet_ring}, label='pj_joint')
M.box(P, (-1.5, -1.0, 2.0), (1.5, 1.0, 8.0), STEEL, pj, label='pj_mid_wide')
M.box(P, (-1.0, -1.5, 2.25), (1.0, 1.5, 7.75), STEEL, pj, label='pj_mid_tall')
M.box(P, (-2.0, -2.0, 8.0), (2.0, 2.0, 10.0), STEEL, pj, label='pj_flare')
M.box(P, (-2.5, -2.0, 10.0), (2.5, 2.0, 15.0), STEEL, {'all': [HEAT, d_rivet_cols([0.1, 0.9], 3)]}, label='pj_bulb_wide')
M.box(P, (-2.0, -2.5, 10.25), (2.0, 2.5, 14.75), STEEL, label='pj_bulb_tall')
M.box(P, (-1.75, -1.75, 15.0), (1.75, 1.75, 16.5), STEEL_D, {'front': intake}, label='pj_intake')
for (z0, z1, top) in ((-9.0, -7.0, 1.5), (11.0, 13.0, 2.5)):
    M.box(S, (-0.75, PJ_Y + top, z0), (0.75, -3.0, z1), STEEL_D, label='pylon')

# tandem wings: front LOWER pair, rear UPPER pair, orange winglets turned up
for (wy, z0, z1, tag) in ((2.25, 8.0, 13.5, 'front'), (-3.25, -12.0, -6.5, 'rear')):
    for sx in (-1, 1):
        a, b = sorted((sx * 2.5, sx * 13.5))
        side = 'l' if sx < 0 else 'r'
        wdeco = {'y': [orange_tip]}
        if tag == 'front':
            wdeco['up'] = [orange_tip, wing_stencil]
        M.box(S, (a, wy, z0), (b, wy + 0.5, z1), WING, wdeco, label='wing_%s_%s' % (tag, side))
        a, b = sorted((sx * 13.5, sx * 15.0))
        M.box(S, (a, wy, z0 + 0.5), (b, wy + 0.5, z1 - 0.5), ORANGE, label='wing_tip_%s_%s' % (tag, side))
        a, b = sorted((sx * 15.0, sx * 15.5))
        M.box(S, (a, wy - 3.0, z0 + 0.5), (b, wy + 0.5, z1 - 1.5), ORANGE, label='winglet_%s_%s' % (tag, side))

# =================================================================== solid booster under the tail (child group)
B = 'booster'
M.box(B, (-1.75, BST_Y - 1.25, -21.0), (1.75, BST_Y + 1.25, 0.0), BOOST, {'all': [HEAT]}, label='booster_wide')
M.box(B, (-1.25, BST_Y - 1.75, -20.75), (1.25, BST_Y + 1.75, -0.25), BOOST, label='booster_tall')
M.box(B, (-1.25, BST_Y - 1.25, 0.0), (1.25, BST_Y + 1.25, 1.5), BOOST.derive(rgb=(100, 70, 56)), label='booster_dome')
M.box(B, (-1.0, BST_Y - 1.0, -22.0), (1.0, BST_Y + 1.0, -21.0), DARK, label='booster_throat')
M.box(B, (-1.75, BST_Y - 1.75, BST_Z), (1.75, BST_Y + 1.75, -22.0), DARK.derive(rgb=(58, 56, 54)), {'back': bore},
      label='booster_bell')
for zc in (-15.0, -4.0):
    M.box(B, (-2.0, BELLY_Y, zc - 0.5), (2.0, BELLY_Y + 4.0, zc + 0.5), STEEL_D, label='booster_strap')

# =================================================================== Java
M.java_constants = '''    public static final float PULSEJET_NOZZLE_Y_PX = -6.5f;
    public static final float PULSEJET_NOZZLE_Z_PX = -25.0f;
    public static final float BOOSTER_NOZZLE_Y_PX = 5.2f;
    public static final float BOOSTER_NOZZLE_Z_PX = -25.0f;
    public static final float FUSELAGE_BELLY_Y_PX = 3.5f;
    /** Same UV layout, decoy marking: bind this texture instead of TEXTURE_FILE for a decoy. */
    public static final String DECOY_TEXTURE_FILE = "trembita_decoy.png";
'''
M.java_setup_anim = '''    /** @param boosterVisible show the solid booster under the tail (hide it after separation). */
    public void setupAnim(boolean boosterVisible) {
        this.booster.visible = boosterVisible;
    }
'''

BOOSTER = M.extract('booster', 'TrembitaBoosterModel',
                    title='Trembita solid booster on its own (spent booster), same coordinates as inside TrembitaMissileModel.')
BOOSTER.java_constants = '''    public static final float BOOSTER_NOZZLE_Y_PX = 5.2f;
    public static final float BOOSTER_NOZZLE_Z_PX = -25.0f;
'''
BOOSTER.poses = {'hero': []}
BOOSTER.free_floating = True
EXTRA_MODELS = [BOOSTER]

POSES = {
    'hero': ['true'],
    'no_booster': ['false'],
}
