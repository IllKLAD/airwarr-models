# -*- coding: utf-8 -*-
"""
08 — GhostEye MR (RTX) radar on a 3-axle trailer (Air Warr).
Single source of truth: PARTS + BOXES -> GhostEyeMrModel.java, gen_ghosteye_texture.py, ghosteye_mr.png.

The trailer runs along Z (7 blocks: deck Z -54..+48, drawbar to Z +60); the AESA face looks to +Z at
antennaYawDeg = 0.
Assembly stages (setupAnim assemblyStage):
  1  trailer: chassis, deck, 6 grooved wheels on Y = 0, 4 olive outriggers with flat pads on Y = 0, drawbar + jack
  2  equipment: generator (front) and electronics (rear) modules, copper cooling pipes, brass drive gears
     (gearSpinRad), orange LED indicators (renderEmissiveLed), GHOSTEYE MR / RTX markings, rear comm mast
  3  turret (antennaYawDeg) with the tilted square AESA array, T/R module grid, side and rear cooling blocks
"""
import math

from awkit import *  # @kit-import

MODEL = Model('GhostEyeMrModel', 'ghosteye_mr.png', 'gen_ghosteye_texture.py',
              title='GhostEye MR (RTX) medium range radar on a 3-axle trailer.')
M = MODEL

DECK_TOP = -19.0
TURRET_Z = 2.0
ANT_TILT_DEG = 20.0
GEAR_RATIO = 1.6

# ----------------------------------------------------------------- materials
STEEL = Mat((70, 72, 74), 'metal', noise=4, rivets=True, spacing=7, dirt=0.15, scratch=0.03)
STEEL_P = STEEL.derive(rivets=False)
STEEL_L = Mat((120, 122, 124), 'metal', noise=4, dirt=0.1)
OLIVE = Mat((78, 92, 52), 'metal', noise=4, rivets=True, spacing=7, dirt=0.12)
OLIVE_P = OLIVE.derive(rivets=False)
DARKBOX = Mat((52, 54, 56), 'metal', noise=4, rivets=True, spacing=6, dirt=0.1)
TYRE = Mat((34, 34, 36), 'rubber', noise=3)
RIM = Mat((96, 98, 100), 'metal', noise=3)
BRASS = Mat((208, 158, 58), 'brass', noise=7)
BRASS_D = Mat((166, 120, 42), 'brass', noise=6)
COPPER = Mat((194, 112, 66), 'brass', noise=6)
TILE = Mat((176, 174, 166), 'metal', noise=3, rivets=False)
LED = Mat((255, 150, 40), 'paint', noise=2, bevel=False)
CONCRETE = Mat((140, 140, 136), 'metal', noise=4)

SEAM = (40, 42, 44)


# ----------------------------------------------------------------- painters
def tread(img, rng):
    """Grooved tyre tread on the rolling faces."""
    W, H = img.size
    px = img.load()
    for y in range(H):
        for x in range(W):
            if (x + 2 * y) % 5 < 2:
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.55), int(c[1] * 0.55), int(c[2] * 0.55), 255)


def hub(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.ellipse([1, 1, W - 2, H - 2], fill=(110, 112, 114, 255), outline=(60, 60, 62, 255))
    dr.ellipse([W // 2 - 3, H // 2 - 3, W // 2 + 2, H // 2 + 2], fill=(200, 150, 60, 255))
    for i in range(6):
        a = 2 * math.pi * i / 6
        dr.point([(W / 2 + (W / 2 - 4) * math.cos(a), H / 2 + (H / 2 - 4) * math.sin(a))], fill=(220, 220, 214, 255))


def tyre_side(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(20, 20, 22, 255))


def label_ghosteye(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(40, 46, 30, 255), outline=(150, 150, 140, 255))
    text_centered(img, ['GHOSTEYE MR'], (232, 232, 226))


def rtx_side(img, rng):
    W, H = img.size
    d_louvres(0.06, 0.15, 0.3, 0.75)(img, rng)
    text_centered(img, ['RTX'], (236, 236, 230), scale=2, shadow=(20, 20, 20))


def vents(img, rng):
    d_louvres(0.1, 0.2, 0.45, 0.8)(img, rng)
    d_louvres(0.55, 0.2, 0.9, 0.8)(img, rng)


def aesa_face(img, rng):
    """AESA aperture: grid of T/R module tiles, olive corner tiles, brass border."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    n = 8
    tw, th = W / n, H / n
    for i in range(n):
        for j in range(n):
            x0, y0 = int(i * tw), int(j * th)
            x1, y1 = int((i + 1) * tw) - 1, int((j + 1) * th) - 1
            corner = (i in (0, n - 1)) and (j in (0, n - 1)) or (i in (0, n - 1) and j in (2, 5)) or (j in (0, n - 1) and i in (2, 5))
            if corner:
                dr.rectangle([x0, y0, x1, y1], fill=(92, 104, 56, 255), outline=(60, 66, 40, 255))
            else:
                g = 168 + int(rng.integers(-6, 7))
                dr.rectangle([x0, y0, x1, y1], fill=(g, g - 2, g - 8, 255), outline=(120, 118, 112, 255))
                if (i + j) % 3 == 0:
                    dr.rectangle([x0 + 2, y0 + 2, x1 - 2, y1 - 2], outline=(70, 70, 66, 255))
                    dr.rectangle([x0 + 4, y0 + 4, x1 - 4, y1 - 4], outline=(96, 96, 92, 255))
                dr.point([(x0 + 1, y0 + 1), (x1 - 1, y1 - 1)], fill=(220, 220, 214, 255))
    dr.rectangle([0, 0, W - 1, H - 1], outline=(196, 150, 60, 255))
    dr.rectangle([1, 1, W - 2, H - 2], outline=(150, 110, 40, 255))


def aesa_back(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for x in range(0, W, 12):
        dr.line([x, 0, x, H - 1], fill=SEAM + (255,))
    for y in range(0, H, 12):
        dr.line([0, y, W - 1, y], fill=SEAM + (255,))


def led_panel(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(30, 14, 6, 255))
    text_centered(img, ['88888'], (255, 150, 40))


def led_dot(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(255, 120, 30, 255))
    dr.point([(0, 0)], fill=(255, 220, 160, 255))


def gear_teeth(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(H):
        for x in range(W):
            if (x + y) % 3 == 0:
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.6), int(c[1] * 0.6), int(c[2] * 0.6), 255)


def gear_face(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.ellipse([2, 2, W - 3, H - 3], outline=(140, 100, 30, 255))
    dr.ellipse([W // 2 - 2, H // 2 - 2, W // 2 + 1, H // 2 + 1], fill=(70, 60, 40, 255))


def pipe_hl(img, rng):
    W, H = img.size
    px = img.load()
    for x in range(W):
        c = px[x, 0]
        px[x, 0] = tuple(min(255, int(v * 1.25)) for v in c[:3]) + (255,)


# =================================================================== PARTS
M.part('trailer', 'root', field='trailer')
M.part('equipment', 'root', field='equipment')
M.part('leds', 'root', field='leds')
M.part('turret', 'root', pos=(0.0, 0.0, TURRET_Z), field='turret')

# =================================================================== STAGE 1: trailer
P = 'trailer'
for sx in (-1, 1):
    a, b = sorted((sx * 6.0, sx * 10.0))
    cb = 'chassis_beam_' + ('l' if sx < 0 else 'r')
    M.zlong_part(cb, P)
    M.box_zl(cb, (a, -16.0, -54.0), (b, -12.0, 48.0), STEEL, {'x': d_rivet_cols([0.5], 6)}, label=cb)
dk = 'deck'
M.zlong_part(dk, P)
M.box_zl(dk, (-16.0, DECK_TOP, -54.0), (16.0, -16.0, 48.0), STEEL, {'up': d_vseams(4, SEAM)}, label='deck')
for zc in (-44.0, -20.0, 20.0, 40.0):
    M.box(P, (-9.5, -15.5, zc - 1.5), (9.5, -12.5, zc + 1.5), STEEL_P, label='cross_member')
# GHOSTEYE MR labels on both deck sides
M.box(P, (16.0, -19.0, 2.0), (16.5, -16.0, 26.0), OLIVE_P, {'xpos': label_ghosteye}, label='label_r')
M.box(P, (-16.5, -19.0, 2.0), (-16.0, -16.0, 26.0), OLIVE_P, {'xneg': label_ghosteye}, label='label_l')
# axles, wheels (radius 6, on Y = 0), fenders
for k, zc in enumerate((-48.0, -35.0, -22.0)):
    M.box(P, (-11.0, -7.0, zc - 1.0), (11.0, -5.0, zc + 1.0), STEEL_P, label='axle')
    M.box(P, (-8.0, -12.0, zc - 2.0), (-6.0, -7.0, zc + 2.0), STEEL_L, label='spring')
    M.box(P, (6.0, -12.0, zc - 2.0), (8.0, -7.0, zc + 2.0), STEEL_L, label='spring')
    for sx in (-1, 1):
        outer = 'xpos' if sx > 0 else 'xneg'
        # three boxes make a round-ish tyre; each one a bit narrower so their side faces never share a plane
        for (inset, y0, y1, hz, nm) in ((0.0, -12.0, 0.0, 2.5, 'tyre_tall'), (0.25, -9.5, -2.5, 6.0, 'tyre_long'),
                                        (0.5, -11.0, -1.0, 5.0, 'tyre_core')):
            a, b = sorted((sx * (11.0 + inset), sx * (14.0 - inset)))
            M.box(P, (a, y0, zc - hz), (b, y1, zc + hz), TYRE, {'y': tread, 'z': tread, 'x': tyre_side}, label=nm)
        ha, hb = sorted((sx * 14.0, sx * 14.5))
        M.box(P, (ha, -9.0, zc - 3.0), (hb, -3.0, zc + 3.0), RIM, {outer: hub}, label='hub')
for sx in (-1, 1):
    a, b = sorted((sx * 10.5, sx * 15.0))
    M.box(P, (a, -14.5, -55.0), (b, -12.5, -15.0), OLIVE_P, label='fender')
# outriggers (beams out of the deck, olive jacks, flat pads on Y = 0)
for sx in (-1, 1):
    for zc in (-52.0, 44.0):
        tag = '%s%s' % ('l' if sx < 0 else 'r', 'b' if zc < 0 else 'f')
        a, b = sorted((sx * 16.0, sx * 27.0))
        M.box(P, (a, -15.5, zc - 1.5), (b, -12.5, zc + 1.5), STEEL, label='outrigger_beam_' + tag)
        cx = sx * 28.0
        M.box(P, (cx - 2.0, -17.0, zc - 2.0), (cx + 2.0, -4.0, zc + 2.0), OLIVE, {'sides': d_hseams(3, (50, 58, 34))},
              label='outrigger_jack_' + tag)
        M.box(P, (cx - 1.25, -4.0, zc - 1.25), (cx + 1.25, -1.0, zc + 1.25), STEEL_L, label='outrigger_screw_' + tag)
        M.box(P, (cx - 3.5, -1.0, zc - 3.5), (cx + 3.5, 0.0, zc + 3.5), DARKBOX.derive(rivets=False), {'up': d_border((90, 92, 94))},
              label='outrigger_pad_' + tag)
        M.box(P, (cx - 2.5, -18.0, zc - 2.5), (cx + 2.5, -17.0, zc + 2.5), BRASS, label='outrigger_cap_' + tag)
# drawbar, hitch and front jack stand
M.bar('drawbar_l', P, (-9.0, -14.0, 48.0), (-1.0, -11.0, 60.0), 2.0, STEEL, snap='ceil')
M.bar('drawbar_r', P, (9.0, -14.0, 48.0), (1.0, -11.0, 60.0), 2.0, STEEL, snap='ceil')
M.box(P, (-2.0, -12.5, 58.5), (2.0, -9.5, 62.5), STEEL_L, label='hitch')
M.box(P, (-1.0, -9.5, 55.0), (1.0, -1.0, 57.0), STEEL_L, label='jack_stand')
M.box(P, (-2.5, -1.0, 53.5), (2.5, 0.0, 58.5), DARKBOX.derive(rivets=False), label='jack_foot')

# =================================================================== STAGE 2: equipment
E = 'equipment'
# generator module (front) and electronics module (rear)
M.box(E, (-15.0, -33.0, 26.0), (15.0, DECK_TOP, 48.0), DARKBOX, {'x': vents, 'front': vents, 'up': d_vseams(3, SEAM)},
      label='generator')
M.box(E, (-12.0, -37.0, 40.0), (-9.0, -33.0, 43.0), DARKBOX.derive(rivets=False), label='exhaust_l')
M.box(E, (-7.0, -37.0, 40.0), (-4.0, -33.0, 43.0), DARKBOX.derive(rivets=False), label='exhaust_r')
M.box(E, (-15.0, -33.0, -54.0), (15.0, DECK_TOP, -30.0), OLIVE, {'xpos': rtx_side, 'xneg': vents, 'back': vents},
      label='electronics')
M.box(E, (-14.0, -35.0, -52.0), (14.0, -33.0, -32.0), OLIVE_P, {'up': d_mesh(0.1, 0.1, 0.9, 0.9)}, label='electronics_roof')
# cooling units beside the turret
for sx in (-1, 1):
    a, b = sorted((sx * 9.0, sx * 15.0))
    M.box(E, (a, -27.0, -28.0), (b, DECK_TOP, -14.0), OLIVE, {'sides': vents}, label='cooler')
# copper cooling pipes (side runs + risers) with brass valves
for sx in (-1, 1):
    a, b = sorted((sx * 15.0, sx * 16.0))
    M.box(E, (a, -24.0, -30.0), (b, -23.0, 26.0), COPPER, {'all': pipe_hl}, label='pipe_side')
    M.box(E, (a, -31.0, 25.0), (b, -24.0, 26.0), COPPER, {'all': pipe_hl}, label='pipe_riser_f')
    M.box(E, (a, -31.0, -30.0), (b, -24.0, -29.0), COPPER, {'all': pipe_hl}, label='pipe_riser_r')
    a, b = sorted((sx * 14.5, sx * 16.5))
    M.box(E, (a, -25.0, 0.0), (b, -22.0, 3.0), BRASS, label='valve')
# brass drive gears (axis along X), spun by gearSpinRad
for sx in (-1, 1):
    tag = 'l' if sx < 0 else 'r'
    for (gx, gz, gy, r, nm, fld) in ((12.5, 17.0, -25.0, 3.5, 'gear_big', 'gearBig'),
                                     (12.6, 22.5, -26.5, 2.0, 'gear_small', 'gearSmall')):
        g = '%s_%s' % (nm, tag)
        M.part(g, E, pos=(sx * gx, gy, gz), field=fld + tag.upper())
        a, b = sorted((0.0, sx * 1.5))
        M.box(g, (a, -r, -r), (b, r, r), BRASS, {'x': gear_face, 'sides': gear_teeth}, label=g)
        M.part(g + '_teeth', g, rot_deg=(45.0, 0.0, 0.0))
        a2, b2 = sorted((sx * 0.25, sx * 1.25))
        M.box(g + '_teeth', (a2, -r, -r), (b2, r, r), BRASS_D, {'sides': gear_teeth}, label=g + '_teeth')
    a, b = sorted((sx * 9.0, sx * 12.5))
    M.box(E, (a, -29.0, 19.0), (b, -22.0, 25.0), STEEL_L, {'sides': vents}, label='drive_motor_' + tag)
# rear comm mast
M.box(E, (11.5, -58.0, -50.5), (12.5, -35.0, -49.5), STEEL_L, label='mast')
M.box(E, (8.5, -55.0, -50.25), (15.5, -54.5, -49.75), STEEL_L, label='mast_bar_hi')
M.box(E, (9.5, -49.0, -50.25), (14.5, -48.5, -49.75), STEEL_L, label='mast_bar_lo')
for xd in (9.0, 15.0):
    M.box(E, (xd - 0.25, -58.0, -50.25), (xd + 0.25, -55.0, -49.75), DARKBOX.derive(rivets=False), label='dipole')
M.box(E, (-13.0, -40.0, -45.0), (-12.5, -35.0, -44.5), DARKBOX.derive(rivets=False), label='whip')

# LED indicators (own part under root: drawn full-bright by renderEmissiveLed when the radar is active)
M.box('leds', (15.0, -31.0, -46.0), (15.5, -28.0, -36.0), LED, {'xpos': led_panel}, label='led_display')
for k, zc in enumerate((-34.0, -32.0)):
    M.box('leds', (15.0, -30.5, zc - 0.5), (15.5, -29.5, zc + 0.5), LED, {'xpos': led_dot}, label='led_dot')
M.box('leds', (-15.5, -30.5, -36.0), (-15.0, -29.5, -35.0), LED, {'xneg': led_dot}, label='led_dot_l')

# =================================================================== STAGE 3: turret + AESA
T = 'turret'
M.box(T, (-10.0, -22.0, -10.0), (10.0, DECK_TOP, 10.0), CONCRETE, {'sides': d_hseams(2, (90, 90, 88))}, label='slew_ring')
for sg in (-1, 1):
    a, b = sorted((sg * 10.0, sg * 11.5))
    M.box(T, (a, -21.5, -5.0), (b, DECK_TOP, 5.0), CONCRETE, label='slew_tab_x')
    M.box(T, (-5.0, -21.5, a), (5.0, DECK_TOP, b), CONCRETE, label='slew_tab_z')
M.box(T, (-9.0, -24.0, -9.0), (9.0, -22.0, 9.0), BRASS_D, {'sides': gear_teeth}, label='ring_gear')
M.box(T, (-11.0, -31.0, -8.0), (11.0, -24.0, 8.0), OLIVE, {'x': vents, 'back': vents}, label='turret_housing')
M.box(T, (-7.0, -35.0, -6.0), (7.0, -31.0, 6.0), STEEL, label='turret_top')
# brass diamond ornament on the front (rotated square)
M.part('diamond', T, pos=(0.0, -28.5, 8.0), rot_deg=(0.0, 0.0, 45.0))
M.box('diamond', (-3.0, -3.0, 0.0), (3.0, 3.0, 1.0), BRASS, {'front': d_border((120, 84, 22), 2)}, label='diamond')
# yoke arms and trunnion
for sx in (-1, 1):
    a, b = sorted((sx * 5.0, sx * 7.0))
    M.box(T, (a, -42.0, -3.0), (b, -35.0, 3.0), STEEL, label='yoke_arm')
M.box(T, (-8.0, -40.0, -1.0), (8.0, -38.0, 1.0), DARKBOX.derive(rivets=False), label='trunnion')
M.box(T, (6.0, -38.0, -7.0), (7.0, -31.0, -6.0), COPPER, label='turret_pipe')
# AESA array (tilted back ANT_TILT_DEG, face looking +Z)
A = 'aesa'
M.part(A, T, pos=(0.0, -39.0, 0.0), rot_deg=(ANT_TILT_DEG, 0.0, 0.0), field='aesa')
M.box(A, (-24.0, -48.0, 0.0), (24.0, 0.0, 3.0), TILE, {'front': aesa_face, 'back': aesa_back}, label='aesa_panel')
for (x0, x1, y0, y1) in ((-25.0, 25.0, -49.0, -48.0), (-25.0, 25.0, 0.0, 1.0), (-25.0, -24.0, -48.0, 0.0), (24.0, 25.0, -48.0, 0.0)):
    M.box(A, (x0, y0, -0.5), (x1, y1, 3.5), OLIVE_P, label='aesa_rim')
# cooling blocks on the sides and the back
for sx in (-1, 1):
    a, b = sorted((sx * 25.0, sx * 28.0))
    for (y0, y1) in ((-46.0, -36.0), (-34.0, -24.0), (-22.0, -12.0)):
        M.box(A, (a, y0, -3.0), (b, y1, 3.0), STEEL_L, {'sides': d_louvres(0.1, 0.15, 0.9, 0.85)}, label='aesa_side_cooler')
M.box(A, (-16.0, -38.0, -6.0), (16.0, -10.0, 0.0), DARKBOX, {'back': vents, 'x': vents}, label='aesa_back_cooler')
M.box(A, (-6.0, -6.0, -4.0), (6.0, 0.0, 0.0), STEEL, label='aesa_mount')

# =================================================================== Java
M.java_constants = '''    /** Deck top height, px; the turret turns about X = 0, Z = TURRET_Z_PX. */
    public static final float DECK_TOP_Y_PX = %(deck)sf;
    public static final float TURRET_Z_PX = %(tz)sf;
    /** The AESA array is tilted back by this angle; at antennaYawDeg = 0 its face looks to +Z. */
    public static final float ANTENNA_TILT_DEG = %(tilt)sf;
    /** Small gear turns this many times faster (and the other way) than the big one. */
    public static final float GEAR_RATIO = %(ratio)sf;

    /** LightTexture.FULL_BRIGHT, written out so the class needs no extra imports. */
    private static final int FULL_BRIGHT = 0xF000F0;
''' % dict(deck=DECK_TOP, tz=TURRET_Z, tilt=ANT_TILT_DEG, ratio=GEAR_RATIO)
M.java_fields_extra = '''    private boolean ledActive;'''
M.java_setup_anim = '''    /**
     * @param assemblyStage 1 trailer + wheels + outriggers, 2 generator / electronics + copper + gears + LEDs,
     *                      3 turret + AESA array
     * @param antennaYawDeg turret yaw, degrees (0 = the array looks to +Z)
     * @param gearSpinRad   drive gear angle, radians (pass an accumulating value to spin them)
     * @param radarActive   true: the LEDs are drawn full-bright by renderEmissiveLed (and skipped by renderToBuffer)
     */
    public void setupAnim(int assemblyStage, float antennaYawDeg, float gearSpinRad, boolean radarActive) {
        this.trailer.visible = assemblyStage >= 1;
        this.equipment.visible = assemblyStage >= 2;
        this.leds.visible = assemblyStage >= 2;
        this.turret.visible = assemblyStage >= 3;

        this.turret.yRot = (float) Math.toRadians(antennaYawDeg);
        this.gearBigL.xRot = gearSpinRad;
        this.gearBigR.xRot = gearSpinRad;
        this.gearSmallL.xRot = -gearSpinRad * GEAR_RATIO;
        this.gearSmallR.xRot = -gearSpinRad * GEAR_RATIO;
        this.ledActive = radarActive;
    }
'''
M.java_render_body = '''        // with the radar active the LEDs are drawn by renderEmissiveLed only
        boolean leds = this.leds.visible;
        if (this.ledActive) this.leds.visible = false;
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
        this.leds.visible = leds;'''
M.java_extra = '''
    /** The LED indicators alone at full brightness, only while the radar is active. */
    public void renderEmissiveLed(PoseStack poseStack, VertexConsumer vc, int packedOverlay) {
        if (this.ledActive && this.leds.visible) {
            this.leds.render(poseStack, vc, FULL_BRIGHT, packedOverlay);
        }
    }
'''

POSES = {
    'hero': [3, 0, 0, 'true'],
    'stage1': [1, 0, 0, 'false'],
    'stage2': [2, 0, 0, 'false'],
    'stage3': [3, 0, 0, 'false'],
    'yaw_90': [3, 90, 0.6, 'true'],
    'yaw_200': [3, 200, 1.2, 'true'],
}
