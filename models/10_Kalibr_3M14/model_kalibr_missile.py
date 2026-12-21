# -*- coding: utf-8 -*-
"""
10 — 3M-14 "Kalibr" cruise missile with its booster (Air Warr).
One table, two Java classes, one shared texture (kalibr_missile.png):
  KalibrMissileModel  - cruise missile + child group "booster"; setupAnim(wingDeployProgress, boosterAttached)
  KalibrBoosterModel  - the same booster boxes on their own (spent booster), same coordinates

Flight axis +Z: nose tip at Z = +28, cruise nozzle at Z = -22, booster nozzle at Z = -29.5 (57.5 px with the
booster, 50 px without).  The axis lies at Y = AXIS_Y_PX (lowest tail fin tip on Y = 0 when lying on the ground).
wingDeployProgress 0..1 swings the two thin straight wings out of the fuselage (stowed inside, pointing aft).
Stowed with the booster it fits a Mk 41 cell (model 06) and a VLS tube (model 09): body half-width 3,
tail and booster fins in the X configuration with a 7 px tip radius.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('KalibrMissileModel', 'kalibr_missile.png', 'gen_kalibr_texture.py',
              title='3M-14 Kalibr cruise missile with the booster group.')
M = MODEL

FIN_R = 7.0
AXIS_Y = -((FIN_R + 0.25) * math.cos(math.radians(45)))
WING_Z = -9.0
WING_Y = -1.0
WING_SPAN = 11.5

# ----------------------------------------------------------------- materials
SKIN = Mat((212, 214, 216), 'metal', noise=4, rivets=True, spacing=6, dirt=0.05, scratch=0.02)
NOSE = Mat((62, 62, 66), 'metal', noise=5, dirt=0.05)
TAIL = Mat((74, 74, 78), 'metal', noise=4, rivets=True, spacing=5)
WING = Mat((204, 206, 208), 'metal', noise=3)
FIN = Mat((88, 88, 92), 'metal', noise=3)
DARK = Mat((44, 44, 48), 'metal', noise=3)
BOOSTER = Mat((86, 78, 72), 'metal', noise=4, dirt=0.12)
RUST = Mat((120, 86, 60), 'metal', noise=4)

RINGS = d_zbands([(5.5, 6.0, (196, 40, 40)), (-14.0, -13.5, (196, 40, 40)),
                  (17.0, 17.5, (62, 62, 66)), (-16.0, -15.5, (62, 62, 66))])


def lower_panel(img, rng, b, face):
    """Thin dark panel line on the lower half of the sides (like the L-shaped line on the photo)."""
    if face not in ('xpos', 'xneg'):
        return
    W, H = img.size
    c = face_coords(b, face, W, H)
    a = np.array(img)
    m = (np.abs(c['y'] - 1.25) < 0.26) & (c['z'] > -15.0) & (c['z'] < 4.5)
    m |= (np.abs(c['z'] + 13.0) < 0.26) & (c['y'] > -0.5) & (c['y'] < 1.25)
    a[..., :3][m] = (70, 70, 74)
    img.paste(Image.fromarray(a, 'RGBA'))


lower_panel.box_aware = True


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(40, 40, 42, 255))
    dr.ellipse([0, 0, W - 1, H - 1], fill=(12, 10, 10, 255))


def wing_panel(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(150, 152, 156, 255))
    if W > 6 and H > 6:
        dr.line([2, H // 2, W - 3, H // 2], fill=(176, 178, 182, 255))


# =================================================================== PARTS
M.part('missile', 'root', pos=(0.0, AXIS_Y, 0.0), field='missile')
M.part('booster', 'missile', field='booster')
S = 'missile'

side = {'x': [RINGS, d_ztext('3М-14', 11.75, (24, 24, 26)), d_ztext('КАЛІБР', -1.0, (24, 24, 26)), lower_panel],
        'y': [RINGS], 'z': []}
M.box(S, (-3.0, -1.5, -16.0), (3.0, 1.5, 18.0), SKIN, side, label='body_wide')
M.box(S, (-1.5, -3.0, -15.75), (1.5, 3.0, 17.75), SKIN, {'all': [RINGS]}, label='body_tall')
M.box(S, (-2.5, -2.5, -15.5), (2.5, 2.5, 17.5), SKIN, {'all': [RINGS]}, label='body_core')
# faceted graphite cone
for i, (h, z0, z1) in enumerate(((2.5, 17.5, 21.0), (2.0, 21.0, 23.5), (1.5, 23.5, 25.5), (1.0, 25.5, 27.0),
                                  (0.5, 27.0, 28.0))):
    M.box(S, (-h, -h, z0), (h, h, z1), NOSE.derive(rgb=(66 - 4 * i, 66 - 4 * i, 70 - 4 * i)), label='nose_%d' % i)
# dark tail section and the cruise nozzle
M.box(S, (-2.5, -1.25, -21.0), (2.5, 1.25, -15.5), TAIL, label='tail_wide')
M.box(S, (-1.25, -2.5, -20.75), (1.25, 2.5, -15.25), TAIL, label='tail_tall')
M.box(S, (-2.0, -2.0, -20.5), (2.0, 2.0, -15.0), TAIL.derive(rgb=(66, 66, 70)), label='tail_core')
M.box(S, (-1.5, -1.5, -22.0), (1.5, 1.5, -21.0), DARK, {'back': bore}, label='nozzle')
M.box(S, (-0.25, -4.0, 6.0), (0.25, -3.0, 7.5), DARK, label='antenna')

# folding wings (stowed inside the fuselage pointing aft, deployed straight out)
for sx, tag, fld in ((1, 'r', 'wingR'), (-1, 'l', 'wingL')):
    w = 'wing_' + tag
    M.part(w, S, pos=(0.0, WING_Y - 0.3 * sx, WING_Z), rot_deg=(0.0, 90.0 * sx, 0.0), field=fld)
    a, b = sorted((0.0, sx * (WING_SPAN - 1.5)))
    M.box(w, (a, -0.25, -2.25), (b, 0.25, 2.25), WING, {'y': wing_panel}, label=w)
    a, b = sorted((sx * (WING_SPAN - 1.5), sx * WING_SPAN))
    M.box(w, (a, -0.25, -1.75), (b, 0.25, 1.75), WING.derive(rgb=(190, 192, 194)), label=w + '_tip')

# tail fins, X configuration
for k in range(4):
    f = 'tail_fin_%d' % k
    M.part(f, S, rot_deg=(0.0, 0.0, 45.0 + 90.0 * k))
    M.box(f, (-0.25, 2.0, -22.5), (0.25, 4.5, -17.0), FIN, label=f + '_root')
    M.box(f, (-0.25, 4.5, -22.25), (0.25, 6.0, -18.25), FIN, label=f + '_mid')
    M.box(f, (-0.25, 6.0, -22.0), (0.25, FIN_R, -19.5), FIN, label=f + '_tip')

# =================================================================== booster (child group)
B = 'booster'
M.box(B, (-2.75, -1.5, -28.5), (2.75, 1.5, -22.0), BOOSTER, label='booster_wide')
M.box(B, (-1.5, -2.75, -28.25), (1.5, 2.75, -22.25), BOOSTER, label='booster_tall')
M.box(B, (-2.25, -2.25, -28.0), (2.25, 2.25, -22.5), BOOSTER.derive(rgb=(78, 70, 64)), label='booster_core')
M.box(B, (-3.0, -3.0, -23.25), (3.0, 3.0, -22.75), RUST, label='booster_ring')
M.box(B, (-2.0, -2.0, -29.5), (2.0, 2.0, -28.5), DARK, {'back': bore}, label='booster_nozzle')
for k in range(4):
    f = 'booster_fin_%d' % k
    M.part(f, B, rot_deg=(0.0, 0.0, 45.0 * (2 * k + 1)))
    M.box(f, (-0.25, 2.5, -29.0), (0.25, 5.0, -25.0), DARK.derive(rgb=(70, 66, 62)), label=f)
    M.box(f, (-0.25, 5.0, -28.75), (0.25, 6.0, -26.25), DARK.derive(rgb=(64, 60, 58)), label=f + '_tip')
M.box(B, (-0.5, -3.25, -27.0), (0.5, -2.75, -25.5), RUST, label='booster_lug')

# =================================================================== Java
M.java_constants = '''    /** Y of the flight axis (lowest tail fin tip on Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = %(axis)sf;
    /** Nose tip, cruise nozzle and booster nozzle along the flight axis (+Z forward), px. */
    public static final float NOSE_Z_PX = 28.0f;
    public static final float TAIL_Z_PX = -22.0f;
    public static final float BOOSTER_TAIL_Z_PX = -29.5f;
    /** Body half-width and fin tip radius (X configuration): fits a Mk 41 cell and a VLS tube. */
    public static final float BODY_RADIUS_PX = 3.0f;
    public static final float FIN_RADIUS_PX = %(fin)sf;
''' % dict(axis='%.4f' % AXIS_Y, fin=FIN_R)
M.java_setup_anim = '''    /**
     * @param wingDeployProgress 0 = wings stowed inside the fuselage (pointing aft), 1 = wings straight out
     * @param boosterAttached    show the booster group (hide it after separation, spawn KalibrBoosterModel)
     */
    public void setupAnim(float wingDeployProgress, boolean boosterAttached) {
        float w = wingDeployProgress < 0.0f ? 0.0f : (wingDeployProgress > 1.0f ? 1.0f : wingDeployProgress);
        float swing = (float) Math.toRadians(90.0 * (1.0 - w));
        this.wingR.yRot = swing;
        this.wingL.yRot = -swing;
        this.booster.visible = boosterAttached;
    }
'''

BOOSTER = M.extract('booster', 'KalibrBoosterModel',
                    title='3M-14 booster on its own (spent booster), same coordinates as inside KalibrMissileModel.')
BOOSTER.java_constants = '''    /** Same axis height as KalibrMissileModel.AXIS_Y_PX. */
    public static final float AXIS_Y_PX = %sf;
''' % ('%.4f' % AXIS_Y)
BOOSTER.poses = {'hero': []}
BOOSTER.ground_contact = False
EXTRA_MODELS = [BOOSTER]

POSES = {
    'hero': [1, 'true'],
    'stowed': [0, 'true'],
    'half': [0.5, 'true'],
    'cruise_no_booster': [1, 'false'],
}
