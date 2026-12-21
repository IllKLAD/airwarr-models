# -*- coding: utf-8 -*-
"""
07 — BGM-109 Tomahawk with the Mk 106 booster (Air Warr).
One table, two Java classes, one shared texture (tomahawk_missile.png):
  TomahawkMissileModel  - cruise missile + child group "booster";  setupAnim(wingDeploy, boosterAttached)
  TomahawkBoosterModel  - the same booster boxes on their own (spent booster), same coordinates

Flight axis +Z: nose tip at Z = +25, missile nozzle at Z = -22, booster nozzle at Z = -29 (54 px with booster,
47 px without).  The axis lies at Y = AXIS_Y_PX (lowest tail fin tip on Y = 0 when lying on the ground).

wingDeploy 0..1:
  * the two orange wings swing out of the fuselage (stowed inside the body, pointing aft) to a FORWARD sweep
    of 16 deg (tips towards the nose, as on the real BGM-109 - the requested correction of the photo)
  * the dark ventral air intake slides down out of the belly
Stowed (wingDeploy = 0, booster attached) the missile fits a Mk 41 cell (12 x 12 px inner, model 06):
body half-width 3, tail fins in the X configuration with a 8 px tip radius.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('TomahawkMissileModel', 'tomahawk_missile.png', 'gen_tomahawk_texture.py',
              title='BGM-109 Tomahawk cruise missile with the Mk 106 booster group.')
M = MODEL

FIN_R = 8.0
AXIS_Y = -((FIN_R + 0.25) * math.cos(math.radians(45)))
WING_Z = 3.0
WING_SWEEP_DEG = 16.0
INTAKE_DROP = 2.75

# ----------------------------------------------------------------- materials
SKIN = Mat((192, 194, 196), 'metal', noise=4, rivets=True, spacing=6, dirt=0.05, scratch=0.02)
WHITE = Mat((236, 236, 232), 'metal', noise=3, rivets=False)
ORANGE = Mat((222, 92, 44), 'metal', noise=4, rivets=True, spacing=5)
ORANGE_D = Mat((186, 68, 40), 'metal', noise=4, rivets=True, spacing=5)
INTAKE = Mat((82, 86, 92), 'metal', noise=3)
DARK = Mat((46, 46, 50), 'metal', noise=3)
BOOSTER = Mat((70, 72, 76), 'metal', noise=4, dirt=0.1)
RUST = Mat((126, 84, 56), 'metal', noise=4)

STRIPE = d_bands('z', [(-17.5, 14.0, (214, 82, 44))])
SEAMS = d_zbands([(-10.25, -10.0, (120, 122, 126)), (5.75, 6.0, (120, 122, 126)), (16.0, 16.25, (120, 122, 126))])
BELLY = d_zbands([(-30.0, 30.0, (120, 132, 146))])          # blue-grey underside


def access_panel(img, rng, b, face):
    """Long access panel with two latches on the forward side faces (like on the photo)."""
    if face not in ('xpos', 'xneg'):
        return
    W, H = img.size
    c = face_coords(b, face, W, H)
    a = np.array(img)
    m = (c['z'] > 9.5) & (c['z'] < 19.5)
    zz = c['z']
    edge = m & ((np.abs(zz - 9.6) < 0.3) | (np.abs(zz - 19.4) < 0.3))
    a[..., :3][edge] = (a[..., :3][edge] * 0.6).astype(np.uint8)
    for zl in (11.0, 18.0):
        k = (np.abs(zz - zl) < 0.3)
        rows = np.arange(H)[:, None] * np.ones((1, W))
        k &= (np.abs(rows - (H - 2)) < 0.6)
        a[..., :3][k] = (40, 40, 42)
    img.paste(Image.fromarray(a, 'RGBA'))


access_panel.box_aware = True


def nose_cap(img, rng):
    W, H = img.size
    ImageDraw.Draw(img).rectangle([0, 0, W - 1, H - 1], fill=(244, 244, 240, 255))


def intake_mouth(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(70, 72, 78, 255))
    dr.rectangle([1, 1, W - 2, H - 2], fill=(12, 12, 14, 255))


def bore(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(40, 40, 42, 255))
    dr.ellipse([0, 0, W - 1, H - 1], fill=(12, 10, 10, 255))


def fin_rivets(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(150, 56, 32, 255))
    for x in range(2, W - 1, 4):
        for y in range(2, H - 1, 4):
            dr.point([(x, y)], fill=(250, 170, 130, 255))


# =================================================================== PARTS
M.part('missile', 'root', pos=(0.0, AXIS_Y, 0.0), field='missile')
M.part('booster', 'missile', field='booster')
S = 'missile'

# fuselage: faceted cylinder (wide + tall + core boxes, ends staggered)
side = {'x': [SEAMS, d_ztext('TOMAHAWK', 13.0, (26, 26, 28)), access_panel], 'up': [SEAMS, STRIPE], 'down': [SEAMS, BELLY]}
M.box(S, (-3.0, -1.5, -18.0), (3.0, 1.5, 22.0), SKIN, side, label='body_wide')
M.box(S, (-1.5, -3.0, -17.75), (1.5, 3.0, 21.75), SKIN, {'up': [SEAMS, STRIPE], 'down': [SEAMS, BELLY], 'x': [SEAMS]},
      label='body_tall')
M.box(S, (-2.5, -2.5, -17.5), (2.5, 2.5, 21.5), SKIN, {'up': [SEAMS, STRIPE], 'down': [SEAMS, BELLY], 'x': [SEAMS]},
      label='body_core')
# rounded white nose
M.box(S, (-2.0, -2.0, 21.5), (2.0, 2.0, 23.5), WHITE, label='nose_1')
M.box(S, (-1.5, -1.5, 23.5), (1.5, 1.5, 24.5), WHITE, label='nose_2')
M.box(S, (-1.0, -1.0, 24.5), (1.0, 1.0, 25.0), WHITE, {'front': nose_cap}, label='nose_3')
# orange tail cone and the cruise nozzle
M.box(S, (-2.5, -1.25, -21.0), (2.5, 1.25, -17.5), ORANGE, label='tail_cone_wide')
M.box(S, (-1.25, -2.5, -20.75), (1.25, 2.5, -17.25), ORANGE, label='tail_cone_tall')
M.box(S, (-2.0, -2.0, -20.5), (2.0, 2.0, -17.0), ORANGE_D, label='tail_cone_core')
M.box(S, (-1.5, -1.5, -22.0), (1.5, 1.5, -21.0), DARK, {'back': bore}, label='nozzle')
M.box(S, (-1.75, -1.75, -21.75), (1.75, 1.75, -21.25), RUST, label='nozzle_ring')
# small dorsal antenna and belly sensor
M.box(S, (-0.25, -4.0, 12.0), (0.25, -3.0, 13.5), DARK, label='antenna')
M.box(S, (-0.75, 3.0, 17.0), (0.75, 3.5, 19.0), INTAKE, label='belly_sensor')

# ventral air intake (slides down with wingDeploy)
M.part('intake', S, field='intake')
M.box('intake', (-1.75, 0.25, -16.0), (1.75, 2.75, -9.0), INTAKE, {'front': intake_mouth}, label='intake_duct')
M.box('intake', (-1.0, 0.75, -18.0), (1.0, 2.25, -16.0), INTAKE.derive(rgb=(70, 74, 80)), label='intake_fairing')

# wings: pivot on the axis; stowed inside the fuselage pointing aft, deployed with 16 deg forward sweep
for sx, tag, fld in ((1, 'r', 'wingR'), (-1, 'l', 'wingL')):
    w = 'wing_' + tag
    stowed = 90.0 if sx > 0 else -90.0
    M.part(w, S, pos=(0.0, -0.3 if sx > 0 else 0.3, WING_Z), rot_deg=(0.0, stowed, 0.0), field=fld)
    for (r0, r1, c) in ((0.0, 5.0, 2.75), (5.0, 10.0, 2.25), (10.0, 13.0, 1.5)):
        a, b = sorted((sx * r0, sx * r1))
        M.box(w, (a, -0.25, -c), (b, 0.25, c), ORANGE, {'y': fin_rivets}, label=w + '_%d' % int(r0))

# tail fins, X configuration
for k in range(4):
    f = 'tail_fin_%d' % k
    M.part(f, S, rot_deg=(0.0, 0.0, 45.0 + 90.0 * k))
    M.box(f, (-0.25, 2.0, -23.5), (0.25, 5.0, -18.0), ORANGE_D, {'x': fin_rivets}, label=f + '_root')
    M.box(f, (-0.25, 5.0, -23.25), (0.25, 6.5, -19.25), ORANGE_D, {'x': fin_rivets}, label=f + '_mid')
    M.box(f, (-0.25, 6.5, -23.0), (0.25, FIN_R, -20.5), ORANGE_D, {'x': fin_rivets}, label=f + '_tip')

# =================================================================== Mk 106 booster (child group)
B = 'booster'
M.box(B, (-2.75, -1.5, -28.0), (2.75, 1.5, -22.0), BOOSTER, label='booster_wide')
M.box(B, (-1.5, -2.75, -27.75), (1.5, 2.75, -22.25), BOOSTER, label='booster_tall')
M.box(B, (-2.25, -2.25, -27.5), (2.25, 2.25, -22.5), BOOSTER.derive(rgb=(62, 64, 68)), label='booster_core')
M.box(B, (-3.0, -3.0, -23.25), (3.0, 3.0, -22.75), RUST, label='booster_ring_front')
M.box(B, (-3.0, -3.0, -26.75), (3.0, 3.0, -26.25), RUST, label='booster_ring_rear')
M.box(B, (-2.0, -2.0, -29.0), (2.0, 2.0, -28.0), DARK, {'back': bore}, label='booster_nozzle')
M.box(B, (-2.5, -2.5, -28.75), (2.5, 2.5, -28.25), RUST.derive(rgb=(100, 70, 50)), label='booster_nozzle_ring')
for (vx, vy) in ((1.25, 0.0), (-1.25, 0.0), (0.0, 1.25), (0.0, -1.25)):
    w_ = 0.25 if vx else 1.0
    h_ = 1.0 if vx else 0.25
    M.box(B, (vx - w_, vy - h_, -29.5), (vx + w_, vy + h_, -29.0), DARK.derive(rgb=(90, 90, 92)), label='jet_vane')
M.box(B, (-0.5, -3.25, -26.0), (0.5, -2.75, -24.5), RUST, label='booster_lug')
M.box(B, (-0.5, 2.75, -26.0), (0.5, 3.25, -24.5), RUST, label='booster_lug_low')

# =================================================================== Java
M.java_constants = '''    /** Y of the flight axis (lowest tail fin tip on Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = %(axis)sf;
    /** Nose tip, cruise nozzle and booster nozzle along the flight axis (+Z forward), px. */
    public static final float NOSE_Z_PX = 25.0f;
    public static final float TAIL_Z_PX = -22.0f;
    public static final float BOOSTER_TAIL_Z_PX = -29.5f;
    /** Body half-width and tail fin tip radius (X configuration): fits a 12 x 12 px Mk 41 cell. */
    public static final float BODY_RADIUS_PX = 3.0f;
    public static final float FIN_RADIUS_PX = %(fin)sf;
    /** Wing sweep when deployed (forward, towards the nose) and the intake drop, at wingDeploy = 1. */
    public static final float WING_SWEEP_DEG = %(sweep)sf;
    public static final float INTAKE_DROP_PX = %(drop)sf;
''' % dict(axis='%.4f' % AXIS_Y, fin=FIN_R, sweep=WING_SWEEP_DEG, drop=INTAKE_DROP)
M.java_setup_anim = '''    /**
     * @param wingDeploy      0 = wings stowed inside the fuselage + intake retracted, 1 = wings out with a
     *                        16 deg forward sweep + intake down
     * @param boosterAttached show the Mk 106 booster group (hide it after separation, spawn TomahawkBoosterModel)
     */
    public void setupAnim(float wingDeploy, boolean boosterAttached) {
        float w = wingDeploy < 0.0f ? 0.0f : (wingDeploy > 1.0f ? 1.0f : wingDeploy);
        // stowed: +-90 deg (pointing aft inside the body); deployed: -+16 deg (tips swept forward)
        float swing = (float) Math.toRadians(90.0 - (90.0 + WING_SWEEP_DEG) * w);
        this.wingR.yRot = swing;
        this.wingL.yRot = -swing;
        this.intake.y = INTAKE_DROP_PX * w;
        this.booster.visible = boosterAttached;
    }
'''

BOOSTER = M.extract('booster', 'TomahawkBoosterModel',
                    title='Mk 106 booster on its own (spent booster), same coordinates as inside TomahawkMissileModel.')
BOOSTER.java_constants = '''    /** Same axis height as TomahawkMissileModel.AXIS_Y_PX. */
    public static final float AXIS_Y_PX = %sf;
''' % ('%.4f' % AXIS_Y)
BOOSTER.poses = {'hero': []}
BOOSTER.ground_contact = False     # same coordinates as inside the missile: floats at the missile's axis height
EXTRA_MODELS = [BOOSTER]

POSES = {
    'hero': [1, 'true'],
    'stowed': [0, 'true'],
    'half': [0.5, 'true'],
    'cruise_no_booster': [1, 'false'],
}
