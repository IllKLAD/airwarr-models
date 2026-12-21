# -*- coding: utf-8 -*-
"""
02 — S-125 "Neva" launcher 5P73 (Air Warr).
Single source of truth: PARTS + BOXES below.  tools/build.py turns it into
S125LauncherModel.java, gen_s125_texture.py (standalone) and s125_launcher.png.

Assembly stages (setupAnim):
  1  round steel base plate on Y = 0 (16 radial plates, brass rays, "5П73" display)   base.yRot
  2  central rotating node: brass gears, column, trunnion, hydraulic cylinders        turret.yRot
  3  elevating beam: open steel X-truss + 4 rails at RAIL_X_PX with stirrups (бугелі)
     and front triangular frames; elevPivot at Y = PIVOT_Y_PX, xRot = pitch
The 5V27 missiles are a separate model (03); they sit on top of the rails.
In elevPivot space the rail top (guide) is at Y = -5.5 and the rails run along +Z from -19 to +30.
"""
import math

from awkit import *  # @kit-import

MODEL = Model('S125LauncherModel', 's125_launcher.png', 'gen_s125_texture.py',
              title='S-125 Neva 5P73 quadruple launcher (rails for four 5V27 missiles).')
M = MODEL

PIVOT_Y = -28.0
RAIL_X = (-26.4, -8.8, 8.8, 26.4)

# ----------------------------------------------------------------- materials
BASE = Mat((64, 66, 70), 'metal', noise=4, rivets=True, spacing=7, dirt=0.12, scratch=0.03)
BASE_P = BASE.derive(rivets=False)
HUB = Mat((78, 80, 84), 'metal', noise=4, dirt=0.1)
STEEL = Mat((104, 106, 110), 'metal', noise=4, rivets=False, dirt=0.1, scratch=0.03)
STEEL_R = STEEL.derive(rivets=True, spacing=8)
TRUSS = Mat((120, 122, 126), 'metal', noise=4, dirt=0.06)
DARKS = Mat((52, 54, 58), 'metal', noise=4)
BRASS = Mat((206, 156, 58), 'brass', noise=7)
BRASS_D = Mat((166, 120, 42), 'brass', noise=6)
BRONZE = Mat((150, 108, 52), 'brass', noise=6)
CHROME = Mat((178, 180, 182), 'metal', noise=3)
DISPLAY = Mat((40, 42, 46), 'metal', noise=3)

SEAM = (42, 43, 47)


# ----------------------------------------------------------------- painters
def plate_top(img, rng):
    """Radial steel plate: seam across, rivets, chamfer line at the rim."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.line([0, int(H * 0.45), W - 1, int(H * 0.45)], fill=SEAM + (255,))
    dr.line([0, 1, W - 1, 1], fill=(118, 120, 124, 255))
    dr.line([0, 2, W - 1, 2], fill=(36, 37, 40, 255))


def brass_ray(img, rng):
    """Brass triangle ray at the outer rim (top row of the image = outer edge) + orange glow line."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    tip = int(H * 0.24)
    m = W // 5
    dr.polygon([(m, 1), (W - 1 - m, 1), (W // 2, tip)], fill=(176, 128, 44, 255), outline=(226, 184, 90, 255))
    dr.line([W // 2, tip, W // 2, int(H * 0.5)], fill=(214, 112, 38, 255))
    dr.line([0, 1, W - 1, 1], fill=(120, 122, 126, 255))


def hub_top(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    r = min(W, H) / 2 - 1
    cx, cy = W / 2, H / 2
    dr.ellipse([cx - r, cy - r, cx + r, cy + r], outline=(214, 166, 64, 255), width=2)
    dr.ellipse([cx - r + 2, cy - r + 2, cx + r - 2, cy + r - 2], outline=(120, 86, 24, 255))
    for i in range(20):
        a = 2 * math.pi * i / 20
        x, y = int(cx + (r - 6) * math.cos(a)), int(cy + (r - 6) * math.sin(a))
        dr.point([(x, y)], fill=(210, 210, 206, 255))
        dr.point([(x + 1, y + 1)], fill=(30, 30, 32, 255))


def gear_teeth(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(W):
        if x % 3 == 2:
            for y in range(H):
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.45), int(c[1] * 0.45), int(c[2] * 0.45), 255)


def gear_top(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    cx, cy = W / 2, H / 2
    r = min(W, H) / 2 - 2
    dr.ellipse([cx - r, cy - r, cx + r, cy + r], outline=(132, 94, 28, 255))
    for i in range(6):
        a = 2 * math.pi * i / 6
        dr.line([cx, cy, cx + r * 0.85 * math.cos(a), cy + r * 0.85 * math.sin(a)], fill=(150, 108, 34, 255))
    dr.ellipse([cx - 3, cy - 3, cx + 2, cy + 2], fill=(60, 60, 62, 255))


def display_5p73(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(30, 31, 34, 255))
    dr.rectangle([1, 1, W - 2, H - 2], fill=(16, 14, 12, 255), outline=(70, 72, 76, 255))
    text_centered(img, ['5П73'], (255, 150, 50))


def cylinder_ribs(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(H):
        if y % 4 == 0:
            for x in range(W):
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.7), int(c[1] * 0.7), int(c[2] * 0.7), 255)


def rail_side(img, rng):
    """Rail web: lightening holes along the length."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for x in range(4, W - 6, 10):
        dr.rectangle([x, 1, x + 5, H - 2], fill=(46, 47, 50, 255))
        dr.line([x, H - 2, x + 5, H - 2], fill=(150, 152, 156, 255))


def guide_top(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(H):
        for x in range(W):
            if x == W // 2:
                px[x, y] = (40, 40, 42, 255)


def brass_plate(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([1, 1, W - 2, H - 2], outline=(120, 84, 22, 255))
    dr.line([2, H // 2, W - 3, H // 2], fill=(140, 98, 28, 255))
    for (x, y) in ((2, 2), (W - 3, 2), (2, H - 3), (W - 3, H - 3)):
        dr.point([(x, y)], fill=(250, 220, 150, 255))


def cabinet(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([1, 1, W - 2, H - 2], outline=SEAM + (255,))
    dr.line([W // 2, 2, W // 2, H - 3], fill=SEAM + (255,))
    dr.point([(W // 2 - 2, H // 2), (W // 2 + 2, H // 2)], fill=(210, 160, 60, 255))


def chord_side(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(0, W, 6):
        if H > 1:
            px[x, 0] = (190, 190, 186, 255)


# elevation cylinder geometry (model px): A on the turret, B on the beam (elev_pivot space)
CYL_X = 8.0
CYL_A_Y, CYL_A_Z = -7.5, 10.0
CYL_B_Y, CYL_B_Z = 5.5, 2.75
CYL_BODY = 13.0
ROD_LEN = 12.0


def cyl_aim(pitch_rad):
    """xRot that points a cylinder from A to B, and the A-B distance, for a beam pitch."""
    c, s_ = math.cos(pitch_rad), math.sin(pitch_rad)
    by = PIVOT_Y + c * CYL_B_Y - s_ * CYL_B_Z
    bz = s_ * CYL_B_Y + c * CYL_B_Z
    dy, dz = by - CYL_A_Y, bz - CYL_A_Z
    return math.atan2(-dy, dz), math.hypot(dy, dz)


# =================================================================== PARTS
M.part('base', 'root', field='base')
M.part('turret', 'base', field='turret')
M.part('elev_pivot', 'turret', pos=(0.0, PIVOT_Y, 0.0), field='elevPivot')

# =================================================================== STAGE 1: base plate
R_OUT = 28.0
HALF_W = 5.75                     # 2 * 28 * tan(11.25 deg) = 11.14 -> 11.5 px wide plates
for k in range(16):
    seg = 'plate_%02d' % k
    M.part(seg, 'base', rot_deg=(0.0, 22.5 * k, 0.0))
    if k % 2 == 0:
        M.box(seg, (-HALF_W, -2.0, 0.0), (HALF_W, 0.0, R_OUT), BASE, {'up': plate_top}, label=seg)
    else:
        M.box(seg, (-HALF_W, -1.5, 0.0), (HALF_W, 0.0, R_OUT), BASE_P, {'up': brass_ray}, label=seg)
# central hub (covers the inner overlap of the radial plates)
M.box('base', (-12.5, -3.5, -12.5), (12.5, 0.0, 12.5), HUB, {'up': hub_top}, label='hub_core')
for sg in (-1, 1):
    a, b = sorted((sg * 12.5, sg * 15.0))
    M.box('base', (a, -3.0, -7.0), (b, 0.0, 7.0), HUB, {'sides': d_rivet_rows([0.5], 4)}, label='hub_tab_x')
    M.box('base', (-7.0, -3.0, a), (7.0, 0.0, b), HUB, {'sides': d_rivet_rows([0.5], 4)}, label='hub_tab_z')
# "5П73" display console on the front plate, tilted up 30 deg
M.part('display', 'base', pos=(0.0, -2.0, 22.0), rot_deg=(30.0, 0.0, 0.0))
M.box('display', (-5.0, -5.0, -1.5), (5.0, 0.0, 0.0), DISPLAY, {'front': display_5p73}, label='display_5p73')
M.box('base', (-3.0, -3.5, 19.0), (3.0, -2.0, 22.5), DARKS, label='display_stand')
# small equipment cabinets on four plates
for k, ang in enumerate((45.0, 135.0, 225.0, 315.0)):
    cab = 'cabinet_%d' % k
    M.part(cab, 'base', rot_deg=(0.0, ang, 0.0))
    M.box(cab, (-3.0, -6.0, 18.0), (3.0, -2.0, 22.0), STEEL_R.derive(rgb=(92, 94, 98)),
          {'sides': cabinet}, label=cab)

# =================================================================== STAGE 2: rotating node
T = 'turret'
M.box(T, (-10.0, -5.0, -10.0), (10.0, -3.5, 10.0), DARKS, {'sides': d_rivet_rows([0.5], 4)}, label='slew_disc')
for sg in (-1, 1):
    a, b = sorted((sg * 10.0, sg * 11.5))
    M.box(T, (a, -4.5, -4.5), (b, -3.5, 4.5), DARKS, label='slew_tab_x')
    M.box(T, (-4.5, -4.5, a), (4.5, -3.5, b), DARKS, label='slew_tab_z')
# big brass ring gear + two pinions with drive motors
M.box(T, (-8.0, -6.5, -8.0), (8.0, -5.0, 8.0), BRONZE, {'sides': gear_teeth, 'up': gear_top}, label='ring_gear')
for sg in (-1, 1):
    a, b = sorted((sg * 8.0, sg * 9.5))
    M.box(T, (a, -6.0, -4.0), (b, -5.0, 4.0), BRONZE, {'sides': gear_teeth}, label='ring_gear_tab_x')
    M.box(T, (-4.0, -6.0, a), (4.0, -5.0, b), BRONZE, {'sides': gear_teeth}, label='ring_gear_tab_z')
    a, b = sorted((sg * 9.5, sg * 14.5))
    M.box(T, (a, -7.0, -2.5), (b, -5.0, 2.5), BRASS_D, {'sides': gear_teeth, 'up': gear_top}, label='pinion')
    a, b = sorted((sg * 10.5, sg * 13.5))
    M.box(T, (a, -10.5, -1.5), (b, -7.0, 1.5), DARKS, {'sides': cylinder_ribs}, label='drive_motor')
# column, trunnion yoke, axle
M.box(T, (-4.5, -8.0, -4.5), (4.5, -6.5, 4.5), BRASS_D, label='column_collar')
M.box(T, (-3.0, -22.5, -3.0), (3.0, -8.0, 3.0), STEEL_R, {'sides': d_hseams(3, SEAM)}, label='column')
M.box(T, (-6.0, -24.0, -3.5), (6.0, -22.5, 3.5), STEEL, label='yoke_plate')
for sg in (-1, 1):
    a, b = sorted((sg * 4.0, sg * 6.0))
    M.box(T, (a, -31.0, -2.5), (b, -24.0, 2.5), STEEL_R, {'x': d_disc(0.5, 0.42, 0.22, (70, 72, 76), (40, 40, 44))},
          label='yoke_cheek')
M.box(T, (-6.5, -29.0, -1.0), (6.5, -27.0, 1.0), DARKS, label='trunnion_axle')
# elevation hydraulic cylinders: from the slew disc (A, fixed in the turret) to the beam (B, rotates with pitch).
# setupAnim re-aims the bodies and slides the rods, so they telescope with the elevation.
for sg, tag in ((-1, 'l'), (1, 'r')):
    th0, L0 = cyl_aim(0.0)
    M.part('cyl_%s' % tag, T, pos=(sg * CYL_X, CYL_A_Y, CYL_A_Z), rot_rad=(th0, 0.0, 0.0),
           field='cyl' + tag.upper())
    M.box('cyl_%s' % tag, (-1.25, -1.25, -1.0), (1.25, 1.25, CYL_BODY), DARKS.derive(rgb=(78, 80, 84)),
          {'sides': cylinder_ribs, 'back': d_disc(0.5, 0.5, 0.35, (40, 40, 44))}, label='cyl_body_' + tag)
    M.box('cyl_%s' % tag, (-1.75, -1.75, -2.5), (1.75, 1.75, -1.0), BRASS_D, label='cyl_mount_' + tag)
    M.part('rod_%s' % tag, 'cyl_%s' % tag, pos=(0.0, 0.0, L0 - ROD_LEN), field='rod' + tag.upper())
    M.box('rod_%s' % tag, (-0.5, -0.5, 0.0), (0.5, 0.5, ROD_LEN), CHROME, label='cyl_rod_' + tag)
    M.box('rod_%s' % tag, (-1.0, -1.0, ROD_LEN - 0.5), (1.0, 1.0, ROD_LEN + 0.5), BRASS_D, label='rod_eye_' + tag)

# =================================================================== STAGE 3: elevating beam + rails
E = 'elev_pivot'
M.box(E, (-3.0, -2.5, -3.0), (3.0, 2.5, 3.0), STEEL_R, label='beam_hub')
for sg in (-1, 1):
    tag = 'l' if sg < 0 else 'r'
    a, b = sorted((sg * 6.5, sg * 32.0))
    for (y0, y1) in ((-2.0, -0.5), (4.0, 5.5)):
        for (z0, z1) in ((2.0, 3.5), (-3.5, -2.0)):
            M.box(E, (a, y0, z0), (b, y1, z1), TRUSS, {'sides': chord_side}, label='chord_' + tag)
    # posts on front and back planes
    posts = (6.5, 14.5, 22.5, 30.5)
    for p in posts:
        a, b = sorted((sg * p, sg * (p + 1.5)))
        for (z0, z1) in ((2.0, 3.5), (-3.5, -2.0)):
            M.box(E, (a, -0.5, z0), (b, 4.0, z1), TRUSS, label='post_' + tag)
    # X diagonals in every bay, front and back planes
    for i in range(3):
        xa, xb = posts[i] + 1.5, posts[i + 1]
        for zc, pl in ((2.75, 'f'), (-2.75, 'b')):
            M.bar('diag_%s%d%s_a' % (tag, i, pl), E, (sg * xa, -0.5, zc + 0.05), (sg * xb, 4.0, zc + 0.05), 1.0, TRUSS,
                  snap='ceil')
            M.bar('diag_%s%d%s_b' % (tag, i, pl), E, (sg * xa, 4.0, zc - 0.05), (sg * xb, -0.5, zc - 0.05), 1.0, TRUSS,
                  snap='ceil')

for ri, r in enumerate(RAIL_X):
    tag = 'rail%d' % ri
    M.box(E, (r - 2.0, -5.0, -18.0), (r + 2.0, -2.0, 30.0), STEEL_R, {'x': rail_side}, label=tag)
    M.box(E, (r - 0.5, -5.5, -16.0), (r + 0.5, -5.0, 29.0), DARKS.derive(rgb=(140, 142, 146)), {'up': guide_top},
          label=tag + '_guide')
    M.box(E, (r - 2.5, -5.5, -19.0), (r + 2.5, -1.0, -16.0), DARKS, {'back': d_rect(0.25, 0.3, 0.75, 0.7, (200, 150, 60))},
          label=tag + '_rear_block')
    # stirrups (бугелі): brass saddle + two posts
    for zb in (7.0, 20.0):
        M.box(E, (r - 2.5, -6.0, zb - 1.5), (r + 2.5, -5.0, zb + 1.5), BRASS, {'up': brass_plate}, label=tag + '_saddle')
        for sx in (-1, 1):
            a, b = sorted((r + sx * 2.5, r + sx * 3.5))
            M.box(E, (a, -10.0, zb - 1.0), (b, -2.0, zb + 1.0), STEEL, label=tag + '_stirrup_post')
    # brass side panel (as on the photo)
    M.box(E, (r + 2.0, -5.0, 10.0), (r + 2.5, -2.0, 15.0), BRASS, {'x': brass_plate}, label=tag + '_brass_panel')
    # front triangular frame
    # (big enough for the 5V27 nose to pass through it: apex above the missile, legs clear of the body)
    M.box(E, (r - 4.5, -4.0, 27.5), (r + 4.5, -3.0, 28.5), STEEL, label=tag + '_frame_base')
    M.bar(tag + '_frame_l', E, (r - 4.5, -3.5, 27.95), (r, -15.0, 27.95), 1.0, STEEL, snap='floor')
    M.bar(tag + '_frame_r', E, (r + 4.5, -3.5, 28.05), (r, -15.0, 28.05), 1.0, STEEL, snap='floor')

# =================================================================== Java contract
M.java_constants = '''    /** Elevation pivot height in model pixels (5V27 missiles use the same pivot). */
    public static final float PIVOT_Y_PX = -28.0f;
    /** X of the four rails in model pixels. */
    public static final float[] RAIL_X_PX = {-26.4f, -8.8f, 8.8f, 26.4f};
    /** Top of the rail guide in elevPivot space, px. */
    public static final float RAIL_TOP_Y_PX = -5.5f;
    /** Where a 5V27 flight axis lies in elevPivot space (its booster rests on the guide), px.
     *  Missile placement: (RAIL_X_PX[i], PIVOT_Y_PX, 0) -> xRot(pitch) -> y += MISSILE_AXIS_Y_PX - NevaMissileModel.AXIS_Y_PX. */
    public static final float MISSILE_AXIS_Y_PX = -9.0f;

    // elevation cylinder geometry (turret mount A, beam lug B in elevPivot space), model px
    private static final float CYL_A_Y = -7.5f, CYL_A_Z = 10.0f;
    private static final float CYL_B_Y = 5.5f, CYL_B_Z = 2.75f;
    private static final float ROD_LEN = 12.0f;
'''
M.java_setup_anim = '''    /**
     * @param stage       assembly stage 0..3 (1 base plate, 2 rotating node, 3 elevating beam with rails)
     * @param baseYawDeg  yaw of the whole launcher in degrees
     * @param turretYawDeg yaw of the rotating node relative to the base, degrees
     * @param pitchDeg    elevation of the beam in degrees (positive = rails go up at the front, +Z);
     *                    with four 5V27 loaded keep it at 0..70 (at 75 the booster fins reach the ring gear)
     */
    public void setupAnim(int stage, float baseYawDeg, float turretYawDeg, float pitchDeg) {
        this.base.visible = stage >= 1;
        this.turret.visible = stage >= 2;
        this.elevPivot.visible = stage >= 3;

        this.base.yRot = (float) Math.toRadians(baseYawDeg);
        this.turret.yRot = (float) Math.toRadians(turretYawDeg);
        this.elevPivot.xRot = (float) Math.toRadians(pitchDeg);

        // elevation cylinders: aim from the turret mount A to the beam lug B, slide the rod to reach B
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
    }
'''

POSES = {
    'hero': [3, 0, 0, 40],
    'stage1': [1, 0, 0, 0],
    'stage2': [2, 0, 0, 0],
    'stage3': [3, 0, 0, 20],
    'level': [3, 0, 0, 0],
    'steep': [3, 0, 60, 75],
}
