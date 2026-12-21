# -*- coding: utf-8 -*-
"""
05 — AIM-120A AMRAAM missile (Air Warr), fired from the NASAMS launcher (model 04).

Flight axis +Z: nose tip at Z = +28, nozzle at Z = -18.5 (46.5 px).  The axis lies at Y = AXIS_Y_PX, so the
lowest fin tip touches Y = 0 when the missile lies on the ground.  Mid wings and tail fins are in the X
configuration (45 deg): the missile fits a NASAMS canister channel (inner half-width 4.75 px), the fins use
the channel's diagonals.  Placed in a canister: (COL_X_PX[c], ROW_Y_PX[r] - AXIS_Y_PX, 0) in elevPivot space.

Sections, nose to tail (painted along Z on one body, so they join without seams):
white radome -> blue-grey section -> dark ribbed metal section -> dark clamp -> white body with blue-grey
bands and the AIM-120A marking -> 4 thin trapezoid mid wings, 4 tail fins, dark nozzle.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('AmraamMissileModel', 'amraam_missile.png', 'gen_amraam_texture.py',
              title='AIM-120A AMRAAM missile (NASAMS).')
M = MODEL

FIN_R = 5.5                       # fin tip radius (X configuration)
AXIS_Y = -((FIN_R + 0.25) * math.cos(math.radians(45)))

# ----------------------------------------------------------------- materials
WHITE = Mat((228, 230, 228), 'metal', noise=3, rivets=False, dirt=0.03, bevel=True)
FIN = Mat((150, 152, 156), 'metal', noise=3)
FIN_D = Mat((92, 94, 98), 'metal', noise=3)
DARK = Mat((58, 60, 64), 'metal', noise=3)
NOZZLE = Mat((36, 36, 38), 'metal', noise=2)
CLAMP = Mat((62, 64, 68), 'metal', noise=3)

BLUE = (150, 170, 188)
BLUE_D = (110, 128, 146)
DARK_B = (66, 68, 72)
METAL_A = (96, 98, 104)
METAL_B = (122, 124, 130)

BODY_BANDS = d_zbands(
    [(-15.75, -15.25, BLUE_D), (2.25, 2.5, DARK_B)] +
    [(4.0 + 0.5 * k, 4.5 + 0.5 * k, METAL_A if k % 2 == 0 else METAL_B) for k in range(17)] +   # ribbed section 4..12.5
    [(12.5, 19.5, BLUE), (19.5, 20.0, DARK_B)]
)


def nose_tip(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(206, 208, 206, 255))


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(44, 44, 46, 255))
    dr.ellipse([0, 0, W - 1, H - 1], fill=(14, 12, 12, 255))


def fin_face(img, rng):
    """Thin grey fin with a darker leading edge band."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(96, 98, 102, 255))


def wing_lead(img, rng, b, face):
    """Darker leading edge (front 25% of the chord, part-local Z)."""
    W, H = img.size
    c = face_coords(b, face, W, H)
    if 'z' not in c:
        return
    a = np.array(img)
    m = c['z'] > b.z + b.d * 0.72
    a[..., :3][m] = (a[..., :3][m] * 0.62).astype(np.uint8)
    img.paste(Image.fromarray(a, 'RGBA'))


wing_lead.box_aware = True


# =================================================================== PARTS
M.part('missile', 'root', pos=(0.0, AXIS_Y, 0.0), field='missile')
S = 'missile'

# body: two boxes (wide + tall) make a chamfered octagon; ends staggered so no end faces share a plane
body = {'all': [BODY_BANDS]}
M.box(S, (-1.75, -1.5, -17.0), (1.75, 1.5, 22.5), WHITE,
      {'all': [BODY_BANDS, d_ztext('AIM-120A', -6.0, (30, 30, 34))]}, label='body_wide')
M.box(S, (-1.0, -1.75, -16.75), (1.0, 1.75, 22.25), WHITE, body, label='body_tall')
# radome: stepped cone
for i, (h, z0, z1) in enumerate(((1.25, 22.0, 24.5), (1.0, 24.5, 26.0), (0.75, 26.0, 27.0), (0.5, 27.0, 27.5),
                                  (0.25, 27.5, 28.0))):
    M.box(S, (-h, -h, z0), (h, h, z1), WHITE.derive(rgb=(232 - 6 * i, 234 - 6 * i, 232 - 6 * i)),
          {'front': nose_tip} if i == 4 else None, label='radome_%d' % i)
# dark clamp ring between the white body and the metal section
M.box(S, (-2.0, -2.0, 2.5), (2.0, 2.0, 4.0), CLAMP, {'sides': d_vseams(4, (40, 40, 44))}, label='clamp')
M.box(S, (-2.25, -0.75, 2.75), (2.25, 0.75, 3.75), CLAMP.derive(rgb=(80, 82, 86)), label='clamp_bolts')
# nozzle with a ring
M.box(S, (-1.5, -1.5, -17.5), (1.5, 1.5, -17.0), DARK, label='nozzle_ring')
M.box(S, (-1.25, -1.25, -18.5), (1.25, 1.25, -17.5), NOZZLE, {'back': bore}, label='nozzle')
# umbilical raceway and hanger lugs on top, antenna bumps, tail actuator fairings
M.box(S, (-0.5, -2.25, 5.0), (0.5, -1.75, 6.5), DARK, label='lug_front')
M.box(S, (-0.5, -2.25, -9.0), (0.5, -1.75, -7.5), DARK, label='lug_rear')
M.box(S, (-0.25, -2.25, -7.5), (0.25, -1.75, 5.0), WHITE.derive(rgb=(200, 202, 200)), label='raceway')
for sx in (-1, 1):
    a, b = sorted((sx * 1.75, sx * 2.25))
    M.box(S, (a, -0.5, 15.0), (b, 0.5, 16.5), WHITE.derive(rgb=(170, 186, 200)), label='antenna_bump')
    M.box(S, (a, -0.5, -16.0), (b, 0.5, -13.0), DARK, label='actuator_side')
    a, b = sorted((sx * 1.75, sx * 2.25))
    M.box(S, (-0.5, a, -16.0), (0.5, b, -13.0), DARK, label='actuator_vert')

# wings (mid, trapezoid) and tail fins, X configuration
for k in range(4):
    ang = 45.0 + 90.0 * k
    w = 'wing_%d' % k
    M.part(w, S, rot_deg=(0.0, 0.0, ang))
    # swept trapezoid from three plates: root, middle, tip (leading edge sweeps back)
    M.box(w, (-0.25, 1.5, 3.5), (0.25, 3.0, 10.0), FIN, {'x': [fin_face, wing_lead]}, label=w + '_root')
    M.box(w, (-0.25, 3.0, 3.75), (0.25, 4.5, 8.75), FIN, {'x': [fin_face, wing_lead]}, label=w + '_mid')
    M.box(w, (-0.25, 4.5, 4.0), (0.25, FIN_R, 7.0), FIN, {'x': [fin_face, wing_lead]}, label=w + '_tip')
    t = 'tail_%d' % k
    M.part(t, S, rot_deg=(0.0, 0.0, ang))
    M.box(t, (-0.25, 1.5, -16.9), (0.25, 3.0, -11.4), FIN_D, {'x': [fin_face, wing_lead]}, label=t + '_root')
    M.box(t, (-0.25, 3.0, -16.75), (0.25, 4.5, -12.75), FIN_D, {'x': [fin_face, wing_lead]}, label=t + '_mid')
    M.box(t, (-0.25, 4.5, -16.5), (0.25, FIN_R, -14.0), FIN_D, {'x': [fin_face]}, label=t + '_tip')

# =================================================================== Java
M.java_constants = '''    /** Y of the flight axis (lowest fin tip touches Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = %sf;
    /** Body half-width and fin tip radius (X configuration), px. */
    public static final float BODY_RADIUS_PX = 1.75f;
    public static final float FIN_RADIUS_PX = %sf;
    /** Nose tip and nozzle along the flight axis (+Z is forward), px. */
    public static final float NOSE_Z_PX = 28.0f;
    public static final float TAIL_Z_PX = -18.5f;
''' % ('%.4f' % AXIS_Y, FIN_R)

POSES = {'hero': []}
