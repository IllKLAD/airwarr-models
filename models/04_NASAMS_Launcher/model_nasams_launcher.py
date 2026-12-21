# -*- coding: utf-8 -*-
"""
04 — NASAMS 6-canister launcher (Air Warr).
Single source of truth: PARTS + BOXES below -> NasamsLauncherModel.java, gen_nasams_texture.py, nasams_launcher.png.

Assembly stages (setupAnim assemblyStage):
  1  dark steel base frame on Y = 0 with brass trim, ladders, copper pipes, olive "NASAMS" cabinet and
     4 olive/brass outriggers standing on Y = 0
  2  rotating turntable (yaw) with slanted lift frames, axle, and the elevating cradle (pitch) driven by two
     hydraulic cylinders that re-aim and telescope with the pitch
  3  6 corrugated olive canisters (3 x 2) with wide brass frames, real hollow dark channels, 6 front and
     6 rear hinged lids, and the missiles inside (visible noses)

Canister i = row * 3 + col, centre in elevPivot space = (COL_X_PX[col], ROW_Y_PX[row], 0),
row 0 is the lower row (ROW_Y_PX[0] = -8), col 0 is COL_X_PX[0] = -13.2. Canisters run along Z from -35 to +35.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('NasamsLauncherModel', 'nasams_launcher.png', 'gen_nasams_texture.py',
              title='NASAMS launcher: 6 canisters (3 x 2) on a rotating, elevating cradle.')
M = MODEL

PIVOT_Y = -34.0
COL_X = (-13.2, 0.0, 13.2)
ROW_Y = (-8.0, -21.2)
HALF_LEN = 35.0
LID_OPEN_DEG = 105.0
LOAD_TRAVEL = 70.0

# ----------------------------------------------------------------- materials
STEEL = Mat((68, 70, 74), 'metal', noise=4, rivets=True, spacing=7, dirt=0.15, scratch=0.03)
STEEL_P = STEEL.derive(rivets=False)
STEEL_L = Mat((96, 98, 102), 'metal', noise=4, dirt=0.1)
DARK = Mat((44, 45, 48), 'metal', noise=3)
OLIVE = Mat((106, 118, 60), 'metal', noise=4, rivets=True, spacing=12, dirt=0.1, scratch=0.0)
OLIVE_P = OLIVE.derive(rivets=False)
BRASS = Mat((208, 158, 58), 'brass', noise=7)
BRASS_D = Mat((168, 122, 44), 'brass', noise=6)
COPPER = Mat((190, 112, 70), 'brass', noise=6)
LID = Mat((62, 64, 68), 'metal', noise=4)
CHANNEL = Mat((26, 27, 29), 'metal', noise=2, bevel=False, edge=False)
CHROME = Mat((180, 182, 184), 'metal', noise=3)
MISSILE = Mat((224, 224, 218), 'metal', noise=3)
MISSILE_N = Mat((150, 152, 150), 'metal', noise=3)

SEAM = (40, 42, 44)

# corrugation ribs and panel joints along the canister (part-local Z, continuous over all wall boxes)
# (the walls live in a zlong_part, where the canister's Z is the local Y axis)
RIBS = d_bands('y', [(z, z + 0.5, (90, 100, 50)) for z in [-33 + 2.5 * k for k in range(27)]] +
               [(-11.25, -10.75, (60, 66, 34)), (10.75, 11.25, (60, 66, 34))])


# ----------------------------------------------------------------- painters
def channel_inside(img, rng):
    """Inner wall of a canister channel: dark, darker towards the centre, faint guide rails."""
    W, H = img.size
    a = np.array(img).astype(np.float32)
    xx = np.abs(np.linspace(-1, 1, W))[None, :, None]
    a[..., :3] *= (0.55 + 0.45 * xx)
    for x in (1, W - 2):
        a[:, x, :3] = (52, 54, 58)
    img.paste(Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), 'RGBA'))


def lid_panel(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(36, 37, 40, 255))
    dr.rectangle([5, 5, W - 6, H - 6], outline=(112, 114, 118, 255))
    dr.rectangle([6, 6, W - 7, H - 7], outline=(40, 41, 44, 255))
    dr.line([W // 2 - 3, 1, W // 2 + 2, 1], fill=(200, 150, 60, 255))      # hinge


def lid_inside(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(36, 37, 40, 255))
    dr.rectangle([2, 2, W - 3, H - 3], outline=(56, 58, 62, 255))


def frame_brass(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(236, 196, 100, 255))
    if W > 4 and H > 4:
        dr.rectangle([1, 1, W - 2, H - 2], outline=(150, 104, 30, 255))


def nasams_label(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([1, H // 2 - 5, W - 2, H // 2 + 3], fill=(28, 26, 22, 255), outline=(150, 112, 40, 255))
    text_centered(img, ['NASAMS'], (255, 150, 50), y=H // 2 - 3)


def ladder(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(40, 41, 44, 255))
    dr.line([0, 0, 0, H - 1], fill=(150, 152, 156, 255))
    dr.line([W - 1, 0, W - 1, H - 1], fill=(150, 152, 156, 255))
    for y in range(2, H, 3):
        dr.line([1, y, W - 2, y], fill=(180, 140, 60, 255))


def grating(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(H):
        for x in range(W):
            if x % 4 == 0 or y % 4 == 0:
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.6), int(c[1] * 0.6), int(c[2] * 0.6), 255)


def cabinet_front(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([1, 1, W - 2, H - 2], outline=(60, 68, 34, 255))
    for k, x in enumerate((3, 7)):
        dr.ellipse([x, 2, x + 3, 5], fill=(210, 210, 204, 255), outline=(40, 40, 40, 255))
        dr.point([(x + 1, 3)], fill=(200, 40, 30, 255))
    dr.rectangle([W - 6, 3, W - 3, 4], fill=(220, 40, 30, 255))


def pipe(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(W):
        c = px[x, 0]
        px[x, 0] = tuple(min(255, int(v * 1.25)) for v in c[:3]) + (255,)


def ribs_ring(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for y in range(1, H, 3):
        dr.line([0, y, W - 1, y], fill=(48, 49, 52, 255))


def missile_nose(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(120, 122, 120, 255))
    dr.point([(W // 2, H // 2)], fill=(60, 60, 60, 255))


# =================================================================== PARTS
CYL_X = 6.0
CYL_A_Y, CYL_A_Z = -11.0, 10.0       # on the turntable deck
CYL_B_Y, CYL_B_Z = 2.0, 12.5         # lug on the cradle (elevPivot space)
CYL_BODY = 16.0
ROD_LEN = 17.0


def cyl_aim(pitch_rad):
    c, s_ = math.cos(pitch_rad), math.sin(pitch_rad)
    by = PIVOT_Y + c * CYL_B_Y - s_ * CYL_B_Z
    bz = s_ * CYL_B_Y + c * CYL_B_Z
    dy, dz = by - CYL_A_Y, bz - CYL_A_Z
    return math.atan2(-dy, dz), math.hypot(dy, dz)


M.part('base', 'root', field='base')
M.part('turret', 'root', field='turret')
M.part('elev_pivot', 'turret', pos=(0.0, PIVOT_Y, 0.0), field='elevPivot')
M.part('canisters', 'elev_pivot', field='canisters')

# =================================================================== STAGE 1: base frame
P = 'base'
M.box(P, (-20, -6, 16), (20, 0, 20), STEEL, {'front': d_hseams(2, SEAM)}, label='beam_front')
M.box(P, (-20, -6, -20), (20, 0, -16), STEEL, {'back': d_hseams(2, SEAM)}, label='beam_back')
M.box(P, (-20, -6, -16), (-16, 0, 16), STEEL, label='beam_left')
M.box(P, (16, -6, -16), (20, 0, 16), STEEL, label='beam_right')
M.box(P, (-20, -6.5, 19), (20, -6, 20), BRASS, label='trim_front')
M.box(P, (-20, -6.5, -20), (20, -6, -19), BRASS, label='trim_back')
M.box(P, (-20, -6.5, -19), (-19, -6, 19), BRASS, label='trim_left')
M.box(P, (19, -6.5, -19), (20, -6, 19), BRASS, label='trim_right')
M.box(P, (-16, -1, -16), (16, 0, 16), STEEL_P.derive(rgb=(58, 60, 64)), {'up': grating}, label='floor_grating')
# fixed pedestal (stepped disc)
M.box(P, (-9, -5, -9), (9, -1, 9), STEEL_L, {'up': d_bolts_ring(0.5, 0.5, 0.42, 16), 'sides': d_hseams(2, SEAM)},
      label='pedestal')
for sg in (-1, 1):
    a, b = sorted((sg * 9, sg * 11))
    M.box(P, (a, -4, -4), (b, -1, 4), STEEL_L, label='pedestal_tab_x')
    M.box(P, (-4, -4, a), (4, -1, b), STEEL_L, label='pedestal_tab_z')
# ladders on the beams
M.box(P, (-14, -6, 20), (-11, 0, 20.5), DARK, {'front': ladder}, label='ladder_front')
M.box(P, (4, -6, -20.5), (7, 0, -20), DARK, {'back': ladder}, label='ladder_back')
M.box(P, (-20.5, -6, 6), (-20, 0, 9), DARK, {'xneg': ladder}, label='ladder_left')
M.box(P, (20, -6, -9), (20.5, 0, -6), DARK, {'xpos': ladder}, label='ladder_right')
# olive cabinets, NASAMS label, copper pipes with brass valves
M.box(P, (2, -7, 9), (16, -1, 15), OLIVE, {'front': nasams_label, 'up': d_border((70, 80, 40))}, label='nasams_cabinet')
M.box(P, (-15, -6, -15), (-8, -1, -10), OLIVE, {'sides': cabinet_front}, label='control_cabinet')
M.box(P, (8, -5.5, -15), (15, -1, -10), OLIVE_P, {'sides': cabinet_front}, label='power_cabinet')
M.box(P, (-15, -2.5, 13), (2, -1.5, 14), COPPER, {'all': pipe}, label='pipe_front')
M.box(P, (13, -2.5, -9), (14, -1.5, 9), COPPER, {'all': pipe}, label='pipe_right')
M.box(P, (-16, -3, 12.5), (-14, -1, 14.5), BRASS, label='valve_front')
M.box(P, (12.5, -3, 5), (14.5, -1, 7), BRASS, label='valve_right')
# outriggers
for sx in (-1, 1):
    for sz in (-1, 1):
        tag = '%s%s' % ('l' if sx < 0 else 'r', 'b' if sz < 0 else 'f')
        cx, cz = 26.0 * sx, 26.0 * sz
        M.box(P, (cx - 3, -1, cz - 3), (cx + 3, 0, cz + 3), DARK, {'up': d_border((90, 92, 96))}, label='pad_' + tag)
        M.box(P, (cx - 1.5, -5, cz - 1.5), (cx + 1.5, -1, cz + 1.5), STEEL_L, label='jack_' + tag)
        M.box(P, (cx - 2, -17, cz - 2), (cx + 2, -5, cz + 2), OLIVE_P, label='post_' + tag)
        M.box(P, (cx - 2.5, -7, cz - 2.5), (cx + 2.5, -6, cz + 2.5), BRASS, {'sides': frame_brass}, label='ring_lo_' + tag)
        M.box(P, (cx - 2.5, -15, cz - 2.5), (cx + 2.5, -14, cz + 2.5), BRASS, {'sides': frame_brass}, label='ring_hi_' + tag)
        M.box(P, (cx - 2.5, -18, cz - 2.5), (cx + 2.5, -17, cz + 2.5), BRASS, label='cap_' + tag)
        M.bar('arm_' + tag, P, (sx * 20.0, -3.0, sz * 20.0), (sx * 24.6, -3.0, sz * 24.6), 2.0, STEEL, snap='ceil')
        M.bar('strut_' + tag, P, (sx * 24.4, -13.0, sz * 24.4), (sx * 20.0, -6.5, sz * 20.0), 1.0, STEEL, snap='ceil')

# =================================================================== STAGE 2: turntable + lift
T = 'turret'
M.box(T, (-8, -8, -8), (8, -5, 8), DARK, {'sides': ribs_ring}, label='slew_ring')
M.box(T, (-12.5, -10, -11), (12.5, -8, 11), STEEL, {'up': d_vseams(3, SEAM)}, label='turntable_deck')
M.box(T, (-6, -13, -10), (6, -10, -4), STEEL_L, {'sides': d_louvres(0.1, 0.2, 0.9, 0.8)}, label='hydraulic_pump')
M.box(T, (-10, -12, 4), (-7, -10, 7), BRASS, label='valve_block_l')
M.box(T, (7, -12, 4), (10, -10, 7), BRASS, label='valve_block_r')
M.box(T, (-7, -11, 5), (7, -10, 6), COPPER, {'all': pipe}, label='pipe_manifold')
M.box(T, (-23, -35, -1), (23, -33, 1), DARK, label='pivot_axle')
for sx in (-1, 1):
    tag = 'l' if sx < 0 else 'r'
    M.bar('lift_front_' + tag, T, (sx * 11.5, -10.0, 9.0), (sx * 21.5, -33.0, 0.6), 2.0, STEEL, snap='ceil')
    M.bar('lift_rear_' + tag, T, (sx * 11.5, -10.0, -9.0), (sx * 21.5, -33.0, -0.6), 2.0, STEEL, snap='ceil')
    M.bar('lift_tie_' + tag, T, (sx * 16.5, -21.5, 4.6), (sx * 16.5, -21.5, -4.6), 1.5, STEEL_L, snap='ceil')
    a, b = sorted((sx * 20.5, sx * 23.5))
    M.box(T, (a, -36.5, -2.5), (b, -31.5, 2.5), BRASS, {'sides': frame_brass}, label='bearing_' + tag)
    th0, L0 = cyl_aim(0.0)
    M.part('cyl_' + tag, T, pos=(sx * CYL_X, CYL_A_Y, CYL_A_Z), rot_rad=(th0, 0.0, 0.0), field='cyl' + tag.upper())
    M.box('cyl_' + tag, (-1.5, -1.5, -1.0), (1.5, 1.5, CYL_BODY), DARK.derive(rgb=(80, 82, 86)),
          {'sides': ribs_ring}, label='cyl_body_' + tag)
    M.box('cyl_' + tag, (-2.0, -2.0, -2.5), (2.0, 2.0, -1.0), BRASS_D, label='cyl_mount_' + tag)
    M.part('rod_' + tag, 'cyl_' + tag, pos=(0.0, 0.0, L0 - ROD_LEN), field='rod' + tag.upper())
    M.box('rod_' + tag, (-0.75, -0.75, 0.0), (0.75, 0.75, ROD_LEN), CHROME, label='cyl_rod_' + tag)
    M.box('rod_' + tag, (-1.25, -1.25, ROD_LEN - 0.75), (1.25, 1.25, ROD_LEN + 0.75), BRASS_D, label='rod_eye_' + tag)

# elevating cradle (elevPivot space; visible from stage 2)
E = 'elev_pivot'
for sx in (-1, 1):
    tag = 'l' if sx < 0 else 'r'
    a, b = sorted((sx * 8, sx * 11))
    cb = 'cradle_beam_' + tag
    M.zlong_part(cb, E)
    M.box_zl(cb, (a, -1.5, -31), (b, 1.5, 31), STEEL, {'x': d_rivet_cols([0.5], 6)}, label=cb)
    a, b = sorted((sx * 7.5, sx * 11.5))
    M.box(E, (a, -1, 31), (b, 2.5, 33), BRASS, {'sides': frame_brass}, label='cradle_end_front_' + tag)
    M.box(E, (a, -1, -33), (b, 2.5, -31), BRASS, {'sides': frame_brass}, label='cradle_end_rear_' + tag)
    a, b = sorted((sx * 5, sx * 7))
    M.box(E, (a, 0.75, 11.5), (b, 2.75, 13.5), BRASS_D, label='cyl_lug_' + tag)
for zc in (-26.0, -10.0, 10.0, 26.0):
    M.box(E, (-19.5, -1.25, zc - 1.5), (19.5, 0.75, zc + 1.5), STEEL_P, {'sides': d_rivet_rows([0.5], 5)},
          label='cradle_cross')

# =================================================================== STAGE 3: canisters, lids, missiles
C = 'canisters'
lid_fields, rear_fields, missile_fields = [], [], []
for r, ry in enumerate(ROW_Y):
    for c, cx in enumerate(COL_X):
        i = r * 3 + c
        can = 'canister_%d' % i
        M.part(can, C, pos=(cx, ry, 0.0))
        # four walls around a hollow channel (inner faces dark); built in a zlong_part to save UV space
        wl = can + '_walls'
        M.zlong_part(wl, can)
        M.box_zl(wl, (-6.25, -6.25, -33), (6.25, -4.75, 33), OLIVE, {'up': [RIBS], 'x': [RIBS], 'down': [channel_inside]},
                 label=can + '_top')
        M.box_zl(wl, (-6.25, 4.75, -33), (6.25, 6.25, 33), OLIVE, {'down': [RIBS], 'x': [RIBS], 'up': [channel_inside]},
                 label=can + '_bottom')
        M.box_zl(wl, (-6.25, -4.75, -33), (-4.75, 4.75, 33), OLIVE, {'xneg': [RIBS], 'xpos': [channel_inside]},
                 label=can + '_left')
        M.box_zl(wl, (4.75, -4.75, -33), (6.25, 4.75, 33), OLIVE, {'xpos': [RIBS], 'xneg': [channel_inside]},
                 label=can + '_right')
        # wide brass frames at both ends (front Z 33..35, rear Z -35..-33)
        for z0, z1, nm in ((33.0, 35.0, 'front'), (-35.0, -33.0, 'rear')):
            M.box(can, (-6.5, -6.5, z0), (6.5, -5.0, z1), BRASS, {'all': frame_brass}, label=can + '_frame_%s_t' % nm)
            M.box(can, (-6.5, 5.0, z0), (6.5, 6.5, z1), BRASS, {'all': frame_brass}, label=can + '_frame_%s_b' % nm)
            M.box(can, (-6.5, -5.0, z0), (-5.0, 5.0, z1), BRASS, {'all': frame_brass}, label=can + '_frame_%s_l' % nm)
            M.box(can, (5.0, -5.0, z0), (6.5, 5.0, z1), BRASS, {'all': frame_brass}, label=can + '_frame_%s_r' % nm)
        # hinged lids, flush inside the frames, hinge on the top inner edge
        lf = 'lid_front_%d' % i
        M.part(lf, can, pos=(0.0, -5.0, 35.0))
        M.box(lf, (-5.0, 0.0, -1.0), (5.0, 10.0, 0.0), LID, {'front': lid_panel, 'back': lid_inside}, label=lf)
        lr = 'lid_rear_%d' % i
        M.part(lr, can, pos=(0.0, -5.0, -35.0))
        M.box(lr, (-5.0, 0.0, 0.0), (5.0, 10.0, 1.0), LID, {'back': lid_panel, 'front': lid_inside}, label=lr)
        # the missile inside the channel (nose tip at Z = 28.5)
        ms = 'missile_%d' % i
        M.part(ms, can)
        mb = ms + '_body'
        M.zlong_part(mb, ms)
        M.box_zl(mb, (-1.5, -1.5, -20.0), (1.5, 1.5, 24.0), MISSILE, label=ms + '_body')
        M.box_zl(mb, (-1.0, -1.0, 24.0), (1.0, 1.0, 27.0), MISSILE_N, label=ms + '_nose')
        M.box_zl(mb, (-0.5, -0.5, 27.0), (0.5, 0.5, 28.5), MISSILE_N.derive(rgb=(110, 112, 110)),
                 {'front': missile_nose}, label=ms + '_tip')
        M.box_zl(mb, (-4.0, -0.25, -19.75), (4.0, 0.25, -15.75), MISSILE_N, label=ms + '_fins_h')
        M.box_zl(mb, (-0.25, -4.0, -19.5), (0.25, 4.0, -15.5), MISSILE_N, label=ms + '_fins_v')
        lid_fields.append(lf)
        rear_fields.append(lr)
        missile_fields.append(ms)

# =================================================================== Java contract


def _chain(name):
    out = []
    while name != 'root':
        out.append(name)
        name = M.parts[name].parent
    return 'root' + ''.join('.getChild("%s")' % n for n in reversed(out))


M.java_constants = '''    /** Elevation pivot height, model px (do not change: ground clicks and holograms use it). */
    public static final float PIVOT_Y_PX = -34.0f;
    /** Canister column centres (X) and row centres (Y, elevPivot space), model px. */
    public static final float[] COL_X_PX = {-13.2f, 0.0f, 13.2f};
    public static final float[] ROW_Y_PX = {-8.0f, -21.2f};
    /** Half length of a canister along Z (canisters run from -35 to +35 in elevPivot space). */
    public static final float CANISTER_HALF_LEN_PX = 35.0f;
    /** Canister index i = row * 3 + col (row 0 = lower row). */
    public static final int CANISTERS = 6;
    /** Lid opening angle at lidOpen01 = 1, degrees. */
    public static final float LID_OPEN_DEG = 105.0f;
    /** How far behind its rest position a missile starts when loadAnim01 = 0, px. */
    public static final float LOAD_TRAVEL_PX = 70.0f;

    // elevation cylinder geometry (turntable mount A, cradle lug B in elevPivot space), model px
    private static final float CYL_A_Y = %(ay)sf, CYL_A_Z = %(az)sf;
    private static final float CYL_B_Y = %(by)sf, CYL_B_Z = %(bz)sf;
    private static final float ROD_LEN = %(rod)sf;
''' % dict(ay=CYL_A_Y, az=CYL_A_Z, by=CYL_B_Y, bz=CYL_B_Z, rod=ROD_LEN)
M.java_fields_extra = '''    private final ModelPart[] frontLids = new ModelPart[CANISTERS];
    private final ModelPart[] rearLids = new ModelPart[CANISTERS];
    private final ModelPart[] missiles = new ModelPart[CANISTERS];'''
ctor = []
for i in range(6):
    ctor.append('        this.frontLids[%d] = %s;' % (i, _chain(lid_fields[i])))
    ctor.append('        this.rearLids[%d] = %s;' % (i, _chain(rear_fields[i])))
    ctor.append('        this.missiles[%d] = %s;' % (i, _chain(missile_fields[i])))
M.java_ctor_extra = '\n'.join(ctor)
M.java_setup_anim = '''    /**
     * Pure animation, no BlockEntity needed. Arrays may be null or shorter than 6 (missing entries = defaults).
     *
     * @param assemblyStage  1 base + outriggers, 2 turntable + lift + cradle, 3 canisters + lids + missiles
     * @param yawDeg         turntable yaw, degrees
     * @param pitchDeg       cradle elevation, degrees (positive = canister fronts go up); 0..50 keeps the
     *                       canister rears clear of the base frame
     * @param frontLidOpen01 per canister 0 = closed, 1 = open (LID_OPEN_DEG), default 0
     * @param rearLidOpen01  per canister 0 = closed, 1 = open, default 0
     * @param hasMissile     per canister: draw the missile inside, default false
     * @param loadAnim01     per canister loading progress: 0 = missile LOAD_TRAVEL_PX behind its place (being
     *                       pushed in from the rear), 1 = loaded / at rest (default 1)
     */
    public void setupAnim(int assemblyStage, float yawDeg, float pitchDeg, float[] frontLidOpen01, float[] rearLidOpen01,
                          boolean[] hasMissile, float[] loadAnim01) {
        this.base.visible = assemblyStage >= 1;
        this.turret.visible = assemblyStage >= 2;
        this.canisters.visible = assemblyStage >= 3;

        this.turret.yRot = (float) Math.toRadians(yawDeg);
        this.elevPivot.xRot = (float) Math.toRadians(pitchDeg);

        // lift cylinders: aim from the turntable mount A to the cradle lug B, slide the rod to reach B
        double p = Math.toRadians(pitchDeg);
        double by = PIVOT_Y_PX + Math.cos(p) * CYL_B_Y - Math.sin(p) * CYL_B_Z;
        double bz = Math.sin(p) * CYL_B_Y + Math.cos(p) * CYL_B_Z;
        double dy = by - CYL_A_Y;
        double dz = bz - CYL_A_Z;
        float aim = (float) Math.atan2(-dy, dz);
        float reach = (float) Math.sqrt(dy * dy + dz * dz) - ROD_LEN;
        this.cylL.xRot = aim;
        this.cylR.xRot = aim;
        this.rodL.z = reach;
        this.rodR.z = reach;

        float lidRad = (float) Math.toRadians(LID_OPEN_DEG);
        for (int i = 0; i < CANISTERS; i++) {
            this.frontLids[i].xRot = clamp01(at(frontLidOpen01, i, 0.0f)) * lidRad;
            this.rearLids[i].xRot = -clamp01(at(rearLidOpen01, i, 0.0f)) * lidRad;
            this.missiles[i].visible = hasMissile != null && i < hasMissile.length && hasMissile[i];
            this.missiles[i].z = -(1.0f - clamp01(at(loadAnim01, i, 1.0f))) * LOAD_TRAVEL_PX;
        }
    }

    private static float at(float[] a, int i, float def) {
        return a != null && i < a.length ? a[i] : def;
    }

    private static float clamp01(float v) {
        return v < 0.0f ? 0.0f : (v > 1.0f ? 1.0f : v);
    }
'''

POSES = {
    'hero': [3, 0, 35, None, None, None, None],
    'stage1': [1, 0, 0],
    'stage2': [2, 0, 20],
    'stage3': [3, 0, 35],
    'lids_open': [3, 30, 35, '1,1,1,0.5,0.5,0.5', '0,0,0,0,0,1', 'true,true,true,true,false,true', '1,1,1,1,1,0.4'],
    'max_pitch': [3, -40, 50, '1,1,1,1,1,1', '1,1,1,1,1,1', 'true,true,true,true,true,true', None],
}
