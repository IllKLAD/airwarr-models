# -*- coding: utf-8 -*-
"""
09 — underground 8-cell VLS silo (Air Warr).
Single source of truth: PARTS + BOXES -> VlsSiloModel.java, gen_vls_silo_texture.py, vls_silo.png.

Y = 0 is the ground surface; the silo goes 144 px (9 blocks) DOWN, i.e. to Y = +144 (scale(-1,-1,1) world).
Top plate 4 x 8 blocks = 64 x 128 px (X -32..+32, Z -64..+64).
Cell i: col = i % 2 -> X = COL_X_PX[col] = -+14.5, row = i / 2 -> Z = ROW_Z_PX[row] = -46.5, -15.5, 15.5, 46.5.

Assembly stages (setupAnim assemblyStage):
  1  underground open steel X-truss (posts, girts, braces) + grated plenum chamber at the bottom
  2  8 dark hollow octagonal launch tubes (8 walls each, brass bands), copper pipes, the stowed missiles
  3  surface plate: dark toothed outer frame, brass strip, plate grid with 8 octagonal openings, 8 hatches
     with steel arms, brass knuckles and handles, opening outwards 0 -> 105 deg
"""
import math

from awkit import *  # @kit-import

MODEL = Model('VlsSiloModel', 'vls_silo.png', 'gen_vls_silo_texture.py',
              title='Underground 8-cell VLS silo: surface plate with 8 hatches, X-truss, hollow launch tubes.')
M = MODEL
M.underground = True
M.ground_hole = (-32.0, 32.0, -64.0, 64.0)     # world X/Z of the pit the silo sits in (preview only)

COL_X = (-14.5, 14.5)
ROW_Z = (-46.5, -15.5, 15.5, 46.5)
HATCH_OPEN_DEG = 105.0
TUBE_TOP, TUBE_BOT = 2.0, 96.0           # hollow tube walls (Y down): 94 px deep shafts
PLENUM_TOP, PLENUM_BOT = 96.5, 144.0
TRUSS_TOP, TRUSS_BOT = 2.0, PLENUM_TOP
TUBE_IN, TUBE_T = 9.0, 0.5               # inner apothem and wall thickness of the octagonal tubes

# ----------------------------------------------------------------- materials
STEEL = Mat((92, 94, 98), 'metal', noise=4, rivets=True, spacing=7, dirt=0.1)
STEEL_P = STEEL.derive(rivets=False)
TRUSS = Mat((118, 120, 124), 'metal', noise=4, dirt=0.08)
DARK = Mat((52, 54, 58), 'metal', noise=4, rivets=True, spacing=6, dirt=0.1)
TUBE = Mat((50, 52, 56), 'metal', noise=4, dirt=0.05)
HATCH = Mat((150, 152, 154), 'metal', noise=4, rivets=False)
BRASS = Mat((212, 160, 58), 'brass', noise=7)
COPPER = Mat((192, 108, 62), 'brass', noise=6)
MISSILE = Mat((196, 198, 200), 'metal', noise=3)
MISSILE_N = Mat((236, 236, 232), 'metal', noise=3)

BANDS = d_bands('y', [(y, y + 2.0, (196, 148, 52)) for y in (10.0, 32.0, 54.0, 76.0)])


# ----------------------------------------------------------------- painters
def tube_inside(img, rng):
    """Inner wall of a launch tube: very dark, darker with depth (image y grows downwards)."""
    W, H = img.size
    a = np.array(img).astype(np.float32)
    a[..., :3] = a[..., :3] * 0.25 + 10
    a[..., :3] *= np.linspace(1.3, 0.35, H)[:, None, None]
    for x in (0, W - 1):
        a[:, x, :3] *= 1.5
    img.paste(Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), 'RGBA'))


def hatch_top(img, rng):
    """Riveted grey hatch with an inner frame and a latch, as on the top photo."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(96, 98, 100, 255))
    dr.rectangle([2, 2, W - 3, H - 3], outline=(186, 188, 190, 255))
    for k in (0.25, 0.7):                       # brass hinge knuckles painted along the hinge edge
        y = int(H * k)
        dr.rectangle([0, y, 1, y + 5], fill=(214, 162, 60, 255))
        dr.rectangle([W - 2, y, W - 1, y + 5], fill=(214, 162, 60, 255))
    for x in range(4, W - 3, 6):
        for y in (4, H - 5):
            dr.point([(x, y)], fill=(80, 82, 84, 255))
    for y in range(4, H - 3, 6):
        for x in (4, W - 5):
            dr.point([(x, y)], fill=(80, 82, 84, 255))


def plate_top(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for x in range(0, W, 8):
        dr.line([x, 0, x, H - 1], fill=(70, 72, 76, 255))
    for y in range(0, H, 8):
        dr.point([(2, y + 2)], fill=(180, 180, 176, 255))


def brass_strip(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for x in range(0, W, 10):
        dr.line([x, 0, x, H - 1], fill=(170, 110, 40, 255))
        dr.point([(x + 4, H // 2)], fill=(250, 220, 150, 255))


def grating(img, rng):
    W, H = img.size
    px = img.load()
    for y in range(H):
        for x in range(W):
            if x % 4 == 0 or y % 4 == 0:
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.55), int(c[1] * 0.55), int(c[2] * 0.55), 255)


def plenum_side(img, rng):
    """Vertical slots with copper glow, like the base on the side photo."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for x in range(4, W - 4, 9):
        dr.rectangle([x, 4, x + 3, H - 5], fill=(30, 30, 32, 255))
        dr.line([x + 1, 6, x + 1, H - 7], fill=(170, 90, 50, 255))


def plenum_side_rot(img, rng):
    """Same slots for faces whose image is turned 90 deg (the long sides, built in a zlong_part)."""
    tmp = img.transpose(Image.ROTATE_90)
    plenum_side(tmp, rng)
    img.paste(tmp.transpose(Image.ROTATE_270))


def missile_nose(img, rng):
    W, H = img.size
    ImageDraw.Draw(img).rectangle([0, 0, W - 1, H - 1], fill=(240, 240, 236, 255))


# =================================================================== PARTS
M.part('truss', 'root', field='truss')
M.part('tubes', 'root', field='tubes')
M.part('top', 'root', field='top')

# =================================================================== STAGE 1: truss + plenum
T = 'truss'
XP, ZP = 29.0, 61.0           # truss planes
for sx in (-1, 1):
    for sz in (-1, 1):
        a, b = sorted((sx * (XP - 1), sx * (XP + 1)))
        c, d = sorted((sz * (ZP - 1), sz * (ZP + 1)))
        M.box(T, (a, TRUSS_TOP, c), (b, TRUSS_BOT, d), TRUSS, label='corner_post')
for sx in (-1, 1):
    a, b = sorted((sx * (XP - 1), sx * (XP + 1)))
    M.box(T, (a, TRUSS_TOP, -1.0), (b, TRUSS_BOT, 1.0), TRUSS, label='mid_post')
levels = (TRUSS_TOP, 49.0, TRUSS_BOT)
for li, yl in enumerate(levels):
    y0, y1 = yl - 0.75, yl + 0.75
    y0, y1 = max(y0, TRUSS_TOP), min(y1, TRUSS_BOT)
    if y1 - y0 < 1.5:     # top / bottom girts sit just inside the posts so their end faces never share a plane
        y0, y1 = (TRUSS_TOP + 0.5, TRUSS_TOP + 2.0) if li == 0 else (TRUSS_BOT - 2.0, TRUSS_BOT - 0.5)
    for sx in (-1, 1):
        a, b = sorted((sx * (XP - 0.75), sx * (XP + 0.75)))
        g = 'girt_x%d_%s' % (li, 'l' if sx < 0 else 'r')
        M.zlong_part(g, T)
        M.box_zl(g, (a, y0, -(ZP - 1)), (b, y1, ZP - 1), TRUSS, label=g)
    for sz in (-1, 1):
        c, d = sorted((sz * (ZP - 0.75), sz * (ZP + 0.75)))
        M.box(T, (-(XP - 1), y0, c), (XP - 1, y1, d), TRUSS, label='girt_z')
# X braces: long sides 2 bays x 3 levels, short sides 1 bay x 3 levels
k = 0
for li in range(2):
    ya, yb = levels[li] + 0.75, levels[li + 1] - 0.75
    for sx in (-1, 1):
        for (za, zb) in ((-(ZP - 1), -1.0), (1.0, ZP - 1)):
            M.bar('brace_long_%d' % k, T, (sx * XP, ya, za), (sx * XP, yb, zb), 1.0, TRUSS, shift=(0.1, 0.0), axis='y')
            M.bar('brace_long_%d' % (k + 1), T, (sx * XP, ya, zb), (sx * XP, yb, za), 1.0, TRUSS, shift=(0.1, 0.0), axis='y')   # yaw differs by 180 deg -> opposite model offset
            k += 2
    for sz in (-1, 1):
        M.bar('brace_short_%d' % k, T, (-(XP - 1), ya, sz * ZP), (XP - 1, yb, sz * ZP), 1.0, TRUSS, shift=(0.1, 0.0), axis='y')
        M.bar('brace_short_%d' % (k + 1), T, (XP - 1, ya, sz * ZP), (-(XP - 1), yb, sz * ZP), 1.0, TRUSS, shift=(0.1, 0.0), axis='y')   # yaw differs by 180 deg -> opposite model offset
        k += 2
pl = 'plenum'
M.zlong_part(pl, T)
M.box_zl(pl, (-30.0, PLENUM_TOP, -62.0), (30.0, PLENUM_BOT, 62.0), DARK,
         {'up': grating, 'x': plenum_side_rot, 'z': plenum_side}, label='plenum')

# =================================================================== STAGE 2: tubes, copper, missiles
U = 'tubes'
missile_parts = []
for i in range(8):
    cx, cz = COL_X[i % 2], ROW_Z[i // 2]
    tb = 'tube_%d' % i
    M.part(tb, U, pos=(cx, 0.0, cz))
    half = (TUBE_IN + TUBE_T) * math.tan(math.radians(22.5)) + 0.1
    half = math.ceil(half * 4) / 4.0            # 4.25: covers the outer octagon corner
    for w in range(8):
        wn = '%s_wall%d' % (tb, w)
        M.part(wn, tb, rot_deg=(0.0, 45.0 * w, 0.0))
        y0, y1 = (TUBE_TOP, TUBE_BOT) if w % 2 == 0 else (TUBE_TOP + 0.5, TUBE_BOT + 0.5)   # staggered ends
        M.box(wn, (-half, y0, TUBE_IN), (half, y1, TUBE_IN + TUBE_T), TUBE,
              {'back': [tube_inside], 'front': [BANDS]}, label=wn)
    # the stowed missile (white nose under the hatch)
    ms = 'missile_%d' % i
    M.part(ms, tb)
    M.box(ms, (-3.0, 14.0, -3.0), (3.0, 54.0, 3.0), MISSILE, {'sides': d_bands('y', [(18.0, 22.0, (214, 82, 44))])},
          label=ms + '_body')
    M.box(ms, (-2.0, 9.0, -2.0), (2.0, 14.0, 2.0), MISSILE_N, {'up': missile_nose}, label=ms + '_nose')
    missile_parts.append(ms)
for zc in (-31.0, 0.0, 31.0):
    M.box(U, (-0.75, TUBE_TOP, zc - 0.75), (0.75, TRUSS_BOT, zc + 0.75), COPPER, label='copper_pipe')
mf = 'manifold'
M.zlong_part(mf, U)
M.box_zl(mf, (-1.5, 92.0, -58.0), (1.5, 95.0, 58.0), BRASS, label='brass_manifold')

# =================================================================== STAGE 3: surface plate + hatches
P = 'top'
# outer dark toothed frame (64 x 128) and studs
for sx in (-1, 1):
    a, b = sorted((sx * 29.0, sx * 32.0))
    fr = 'frame_' + ('l' if sx < 0 else 'r')
    M.zlong_part(fr, P)
    M.box_zl(fr, (a, -2.0, -64.0), (b, 2.0, 64.0), DARK, label=fr)
for sz in (-1, 1):
    c, d = sorted((sz * 61.0, sz * 64.0))
    M.box(P, (-29.0, -2.0, c), (29.0, 2.0, d), DARK, label='frame_end')
for (sx, sz) in ((-1, -1), (-1, 1), (1, -1), (1, 1)):
    for zc in (sz * 30.0, sz * 62.5):
        if abs(zc) > 60:
            M.box(P, (sx * 15.0 - 1.0, -3.0, zc - 1.0), (sx * 15.0 + 1.0, -2.0, zc + 1.0), STEEL_P, label='stud_end')
        else:
            M.box(P, (sx * 30.5 - 1.0, -3.0, zc - 1.0), (sx * 30.5 + 1.0, -2.0, zc + 1.0), STEEL_P, label='stud_side')
# brass strip
for sx in (-1, 1):
    a, b = sorted((sx * 27.0, sx * 29.0))
    bs = 'brass_strip_' + ('l' if sx < 0 else 'r')
    M.zlong_part(bs, P)
    M.box_zl(bs, (a, -1.5, -61.0), (b, 2.0, 61.0), BRASS, {'up': brass_strip}, label=bs)
for sz in (-1, 1):
    c, d = sorted((sz * 59.0, sz * 61.0))
    M.box(P, (-27.0, -1.5, c), (27.0, 2.0, d), BRASS, {'up': brass_strip}, label='brass_strip_end')
# plate grid around 8 openings (20 x 20 each)
for (x0, x1) in ((-27.0, -24.5), (-4.5, 4.5), (24.5, 27.0)):
    gb = 'grid_z_%d' % int(x0)
    M.zlong_part(gb, P)
    M.box_zl(gb, (x0, -1.0, -59.0), (x1, 2.0, 59.0), STEEL, {'up': plate_top}, label=gb)
for (z0, z1) in ((-59.0, -56.5), (-36.5, -25.5), (-5.5, 5.5), (25.5, 36.5), (56.5, 59.0)):
    for (x0, x1) in ((-24.5, -4.5), (4.5, 24.5)):
        gx = 'grid_x_%d_%d' % (int(z0), int(x0))
        M.zlong_part(gx, P)
        M.box_zl(gx, (x0, -1.0, z0), (x1, 2.0, z1), STEEL, {'up': plate_top}, label='grid_x')
# hatches: hinge on the outer X edge, open outwards
hatch_parts = []
for i in range(8):
    col, row = i % 2, i // 2
    cx, cz = COL_X[col], ROW_Z[row]
    sx = -1 if col == 0 else 1
    hn = 'hatch_%d' % i
    M.part(hn, P, pos=(sx * 25.0, -1.0, cz))
    a, b = sorted((0.0, -sx * 21.0))
    hp = hn + '_plate'
    M.zlong_part(hp, hn)                     # thin plate: thickness on the local Z axis -> half the UV area
    M.box_zl(hp, (a, -1.0, -10.5), (b, 0.0, 10.5), HATCH, {'up': hatch_top}, label=hn)
    for zo in (-6.0, 6.0):
        a2, b2 = sorted((0.0, -sx * 7.0))
        M.box(hn, (a2, -1.5, zo - 1.0), (b2, -1.0, zo + 1.0), STEEL_P.derive(rgb=(170, 172, 174)), label=hn + '_arm')
    a3, b3 = sorted((-sx * 17.0, -sx * 18.0))
    M.box(hn, (a3, -2.0, -2.0), (b3, -1.0, 2.0), STEEL_P.derive(rgb=(200, 202, 204)), label=hn + '_handle')
    hatch_parts.append(hn)

# =================================================================== Java


def _chain(name):
    out = []
    while name != 'root':
        out.append(name)
        name = M.parts[name].parent
    return 'root' + ''.join('.getChild("%s")' % n for n in reversed(out))


M.java_constants = '''    /** Cell i: col = i %% 2 -> COL_X_PX[col], row = i / 2 -> ROW_Z_PX[row] (Y = 0 is the ground, the silo goes to +144). */
    public static final float[] COL_X_PX = {-14.5f, 14.5f};
    public static final float[] ROW_Z_PX = {-46.5f, -15.5f, 15.5f, 46.5f};
    public static final int CELLS = 8;
    public static final float HATCH_OPEN_DEG = %(hatch)sf;
    /** Launch tubes: inner apothem of the octagon and the depth range (Y down), px. */
    public static final float TUBE_INNER_PX = %(tin)sf;
    public static final float TUBE_TOP_Y_PX = %(tt)sf;
    public static final float TUBE_BOTTOM_Y_PX = %(tb)sf;
    public static final float DEPTH_PX = 144.0f;
''' % dict(hatch=HATCH_OPEN_DEG, tin=TUBE_IN, tt=TUBE_TOP, tb=TUBE_BOT)
M.java_fields_extra = '''    private final ModelPart[] hatches = new ModelPart[CELLS];
    private final ModelPart[] missiles = new ModelPart[CELLS];'''
ctor = []
for i in range(8):
    ctor.append('        this.hatches[%d] = %s;' % (i, _chain(hatch_parts[i])))
    ctor.append('        this.missiles[%d] = %s;' % (i, _chain(missile_parts[i])))
M.java_ctor_extra = '\n'.join(ctor)
M.java_setup_anim = '''    /**
     * Pure animation, no BlockEntity needed. Arrays may be null or shorter than 8.
     *
     * @param assemblyStage 1 underground truss + plenum, 2 tubes + copper / brass (+ missiles), 3 surface plate + hatches
     * @param hatchOpen01   per cell 0 closed .. 1 open (HATCH_OPEN_DEG, outwards)
     * @param hasMissile    per cell: draw the stowed missile in the tube
     */
    public void setupAnim(int assemblyStage, float[] hatchOpen01, boolean[] hasMissile) {
        this.truss.visible = assemblyStage >= 1;
        this.tubes.visible = assemblyStage >= 2;
        this.top.visible = assemblyStage >= 3;
        float open = (float) Math.toRadians(HATCH_OPEN_DEG);
        for (int i = 0; i < CELLS; i++) {
            float h = hatchOpen01 != null && i < hatchOpen01.length ? hatchOpen01[i] : 0.0f;
            h = h < 0.0f ? 0.0f : (h > 1.0f ? 1.0f : h);
            // col 0 hinges on -X and swings out to -X, col 1 mirrored
            this.hatches[i].zRot = (i % 2 == 0 ? -1.0f : 1.0f) * h * open;
            this.missiles[i].visible = hasMissile != null && i < hasMissile.length && hasMissile[i];
        }
    }
'''

POSES = {
    'hero': [3, '1,1,0,0,0,0,0,0', 'true,true,true,true,true,true,true,true'],
    'stage1': [1, None, None],
    'stage2': [2, None, 'true,true,true,true,true,true,true,true'],
    'stage3': [3, None, 'true,true,true,true,true,true,true,true'],
    'open_mixed': [3, '1,0.5,0,1,0.25,0,1,1', 'true,false,true,true,false,true,true,true'],
    'all_open_empty': [3, '1,1,1,1,1,1,1,1', None],
}
