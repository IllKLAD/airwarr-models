# -*- coding: utf-8 -*-
"""
06 — Mk 70 PDS: Mk 41 (4 cells) in a 40 ft container (Air Warr).
Single source of truth: PARTS + BOXES -> Mk70LauncherModel.java, gen_mk70_texture.py, mk70_launcher.png.

Container 9 x 3 x 3 blocks: X -24..+24, Y -48..0, Z -72..+72; the double doors are at the front (+Z).
Assembly stages (setupAnim assemblyStage):
  1  container: corrugated olive walls, armour patches, corner antennas, orange signs, inner ribs, 2 HVAC
     units, double doors door_left / door_right (0 -> 115 deg), work_lamp (emissive, renderEmissiveLamp)
  2  Mk 41 tower_assembly (4 hollow cells 2 x 2, cell_hatch_0..3) and the two exhaust_pipes
  3  roof_lid (0 -> 78 deg) with the two roof_struts, hydraulics_group at the back

Kinematics (all in setupAnim):
  tower_assembly.xRot = -90 deg * (1 - towerProgress)   (stowed: lying forward, cells facing the doors)
  roof_lid.xRot       = 78 deg * roofProgress          (hinge at the rear, the lid lifts and leans forward)
  exhaust_pipes: two big round (octagonal, hollow) gas uptake pipes on the tower's FRONT face at its base; they
  ride with the tower, so when it stands they stand in front of it and stick out above the container (as on the
  photo), and when it is stowed they lie under it (the floor has a slot for them)
  roof_extension: the roof is continued to the front end by a sliding section that rides on the lid; closed
  it covers Z 19..70.5, during the first EXT_LEAD of the deploy it slides back onto the lid (EXT_TRAVEL_PX)
  and then lifts with it, so the stowed container is closed all over
  each roof strut = a tube anchored on the tower + a rod anchored on the lid, both aimed at the other end
  with atan2 and telescoping, so both ends stay attached on every frame (zScale stretches them only if
  roofProgress and towerProgress are driven far apart).
"""
import math

from awkit import *  # @kit-import

MODEL = Model('Mk70LauncherModel', 'mk70_launcher.png', 'gen_mk70_texture.py',
              title='Mk 70 PDS: Mk 41 4-cell launcher in a 40 ft container with roof lid and erecting tower.')
M = MODEL

TOWER_PIVOT_Y, TOWER_PIVOT_Z = -23.0, -26.0
TOWER_HEIGHT = 84.0
ROOF_HINGE_Y, ROOF_HINGE_Z = -47.0, -69.0
CELL_X = (-8.5, 8.5, -8.5, 8.5)
CELL_Z = (8.5, 8.5, -8.5, -8.5)
ROOF_OPEN_DEG = 78.0
DOOR_OPEN_DEG = 115.0
HATCH_OPEN_DEG = 110.0
LID_LEN = 88.0
EXT_LEN = 70.5 - (-69.0 + LID_LEN)        # 51.5: roof extension in front of the lid
EXT_TRAVEL = EXT_LEN
EXT_LEAD = 0.12

# strut anchors: A on the tower's rear face (tower space), B under the lid (lid space)
STRUT_X = 13.0
A_Y, A_Z = -73.7, -16.5
B_Y, B_Z = 1.0, 82.0
STRUT_HALF = 18.0


def strut_ends(tower01, roof01):
    t = math.radians(-90.0 * (1.0 - tower01))
    r = math.radians(ROOF_OPEN_DEG * roof01)
    ay = TOWER_PIVOT_Y + math.cos(t) * A_Y - math.sin(t) * A_Z
    az = TOWER_PIVOT_Z + math.sin(t) * A_Y + math.cos(t) * A_Z
    by = ROOF_HINGE_Y + math.cos(r) * B_Y - math.sin(r) * B_Z
    bz = ROOF_HINGE_Z + math.sin(r) * B_Y + math.cos(r) * B_Z
    return (ay, az), (by, bz)


_d = []
for k in range(21):
    (ay, az), (by, bz) = strut_ends(k / 20.0, k / 20.0)
    _d.append(math.hypot(by - ay, bz - az))
STRUT_MIN, STRUT_MAX = min(_d), max(_d)
# synchronised deploy: the two halves always overlap and never need stretching
assert STRUT_MIN > STRUT_HALF and STRUT_MAX < 2 * STRUT_HALF, (STRUT_MIN, STRUT_MAX)

# ----------------------------------------------------------------- materials
OLIVE = Mat((118, 122, 98), 'metal', noise=4, rivets=False, dirt=0.12, streak=0.2, scratch=0.02)
OLIVE_IN = Mat((78, 80, 70), 'metal', noise=4, dirt=0.1)
STEEL = Mat((124, 126, 124), 'metal', noise=4, rivets=True, spacing=5, dirt=0.1)
STEEL_D = Mat((70, 72, 74), 'metal', noise=4, rivets=True, spacing=6, dirt=0.1)
FRAME = Mat((82, 84, 80), 'metal', noise=4, dirt=0.15)
TOWER = Mat((176, 178, 180), 'metal', noise=4, rivets=True, spacing=7, dirt=0.08)
TOWER_D = Mat((84, 86, 90), 'metal', noise=4, rivets=True, spacing=7)
CELL_IN = Mat((24, 25, 27), 'metal', noise=2, bevel=False, edge=False)
HATCH = Mat((222, 222, 218), 'metal', noise=3)
LID = Mat((66, 68, 72), 'metal', noise=4, rivets=True, spacing=7, dirt=0.08)
PIPE = Mat((56, 58, 62), 'metal', noise=3)
STACK = Mat((132, 134, 138), 'metal', noise=4, dirt=0.15, streak=0.3)
BRASS = Mat((206, 156, 58), 'brass', noise=6)
COPPER = Mat((190, 112, 70), 'brass', noise=6)
ORANGE = Mat((236, 120, 30), 'paint', noise=3)
LAMP = Mat((255, 214, 120), 'paint', noise=2, bevel=False)
DARK = Mat((40, 41, 44), 'metal', noise=3)

SEAM = (54, 56, 50)
# corrugation of the long walls: walls are built in a zlong_part, container Z = local Y there
CORR = d_bands('y', [(z, z + 1.0, (96, 100, 78)) for z in [-70.5 + 2.0 * k for k in range(71)]])


# ----------------------------------------------------------------- painters
def cell_inside(img, rng):
    """Inside of a shaft: dark steel, darker towards the bottom (image y grows towards the cell bottom)."""
    W, H = img.size
    a = np.array(img).astype(np.float32)
    a[..., :3] = a[..., :3] * 0.18 + 18
    yy = np.linspace(1.15, 0.45, H)[:, None, None]
    a[..., :3] *= yy
    for x in (1, W - 2):
        a[:, x, :3] *= 1.6
    img.paste(Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), 'RGBA'))


def cell_bottom(img, rng):
    W, H = img.size
    ImageDraw.Draw(img).rectangle([0, 0, W - 1, H - 1], fill=(8, 8, 9, 255))


def hatch_top(img, rng):
    """White hatch with a shallow pyramid (diagonals) like on the top photo."""
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(150, 150, 146, 255))
    dr.line([1, 1, W - 2, H - 2], fill=(188, 188, 184, 255))
    dr.line([W - 2, 1, 1, H - 2], fill=(188, 188, 184, 255))
    dr.rectangle([W // 2 - 2, H // 2 - 2, W // 2 + 1, H // 2 + 1], fill=(240, 240, 236, 255))


def tower_cladding(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for y in range(0, H, 42):
        dr.line([0, y, W - 1, y], fill=(60, 62, 66, 255))
    dr.line([W // 2, 0, W // 2, H - 1], fill=(60, 62, 66, 255))


def door_panel(img, rng):
    """Container door: vertical corrugation, two louvre vents, lock-bar shadows."""
    W, H = img.size
    px = img.load()
    for x in range(W):
        if x % 4 < 2:
            for y in range(H):
                c = px[x, y]
                px[x, y] = (int(c[0] * 0.86), int(c[1] * 0.86), int(c[2] * 0.86), 255)
    d_louvres(0.2, 0.06, 0.8, 0.2)(img, rng)
    d_louvres(0.2, 0.8, 0.8, 0.94)(img, rng)


def hvac_front(img, rng):
    W, H = img.size
    d_mesh(0.1, 0.1, 0.9, 0.55)(img, rng)
    dr = ImageDraw.Draw(img)
    dr.rectangle([2, int(H * 0.65), W - 3, H - 3], outline=(150, 100, 60, 255))


def orange_sign(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], fill=(240, 130, 34, 255), outline=(60, 40, 20, 255))
    if W > 3 and H > 4:
        dr.line([1, H // 2, W - 2, H // 2], fill=(30, 30, 30, 255))


def armour_bolts(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    dr.rectangle([0, 0, W - 1, H - 1], outline=(78, 80, 78, 255))
    for (x, y) in ((2, 2), (W - 3, 2), (2, H - 3), (W - 3, H - 3), (W // 2, 2), (W // 2, H - 3)):
        dr.point([(x, y)], fill=(200, 200, 196, 255))


def lid_panels(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for y in range(0, H, 24):
        dr.line([0, y, W - 1, y], fill=(48, 50, 54, 255))
    dr.line([W // 2, 0, W // 2, H - 1], fill=(48, 50, 54, 255))


def floor_plates(img, rng):
    W, H = img.size
    dr = ImageDraw.Draw(img)
    for y in range(0, H, 20):
        dr.line([0, y, W - 1, y], fill=(50, 52, 48, 255))


def stack_rim(img, rng):
    W, H = img.size
    ImageDraw.Draw(img).rectangle([0, 0, W - 1, H - 1], fill=(206, 208, 212, 255))


def pipe_inside(img, rng):
    W, H = img.size
    ImageDraw.Draw(img).rectangle([0, 0, W - 1, H - 1], fill=(20, 20, 22, 255))


# =================================================================== PARTS
M.part('container', 'root', field='container')
M.part('work_lamp', 'root', field='workLamp')
M.part('tower_assembly', 'root', pos=(0.0, TOWER_PIVOT_Y, TOWER_PIVOT_Z), rot_deg=(-90.0, 0.0, 0.0), field='towerAssembly')

M.part('roof_group', 'root', field='roofGroup')
M.part('roof_lid', 'roof_group', pos=(0.0, ROOF_HINGE_Y, ROOF_HINGE_Z), field='roofLid')
M.part('roof_struts', 'roof_group', field='roofStruts')
M.part('hydraulics_group', 'roof_group', field='hydraulicsGroup')

# =================================================================== STAGE 1: container
C = 'container'
for sx, tag in ((-1, 'l'), (1, 'r')):
    a, b = sorted((sx * 22.5, sx * 24.0))
    wl = 'side_wall_' + tag
    M.zlong_part(wl, C)
    outer = 'xpos' if sx > 0 else 'xneg'
    inner = 'xneg' if sx > 0 else 'xpos'
    M.box_zl(wl, (a, -46.0, -70.5), (b, -2.0, 70.5), OLIVE, {outer: [CORR], inner: [d_bands('y', [(z, z + 1.0, (66, 68, 58)) for z in range(-70, 70, 4)])]},
             label=wl)
    M.box_zl(wl, (a, -48.0, -70.5), (b, -46.0, 70.5), FRAME, label='top_rail_' + tag)
    M.box_zl(wl, (a, -2.0, -70.5), (b, 0.0, 70.5), FRAME, label='bottom_rail_' + tag)
    for sz in (-1, 1):
        za, zb = sorted((sz * 70.5, sz * 72.0))
        M.box(C, (a, -48.0, za), (b, 0.0, zb), FRAME, {'sides': d_rivet_cols([0.5], 5)}, label='corner_post')
        M.box(C, (sx * 23.0 - 0.25, -58.0, sz * 71.0 - 0.25), (sx * 23.0 + 0.25, -48.0, sz * 71.0 + 0.25), DARK,
              label='antenna')
    # inner ribs (frames)
    ia, ib = sorted((sx * 21.5, sx * 22.5))
    for zc in (-50.0, -15.0, 20.0, 45.0):
        M.box(C, (ia, -46.0, zc - 0.5), (ib, -2.0, zc + 0.5), OLIVE_IN, label='inner_rib')
    # armour: square plates (upper row) and diamond plates (lower row), orange sign
    pa, pb = sorted((sx * 24.0, sx * 24.5))
    for zc in (32.0, 6.0, -20.0):
        M.box(C, (pa, -42.0, zc - 5.0), (pb, -32.0, zc + 5.0), STEEL, {outer: armour_bolts}, label='armour_square')
    for k, zc in enumerate((20.0, -7.0)):
        dm = 'armour_diamond_%s%d' % (tag, k)
        M.part(dm, C, pos=(0.0, -19.0, zc), rot_deg=(45.0, 0.0, 0.0))
        M.box(dm, (pa, -4.5, -4.5), (pb, 4.5, 4.5), STEEL, {outer: armour_bolts}, label=dm)
    M.box(C, (pa, -34.0, 60.0), (pb, -30.0, 63.0), ORANGE, {outer: orange_sign}, label='orange_sign')
# rear wall, rails and sill, fixed rear roof strip
M.box(C, (-22.5, -46.0, -72.0), (22.5, -2.0, -70.5), OLIVE, {'back': d_vseams(12, (84, 88, 68))}, label='rear_wall')
M.box(C, (-22.5, -48.0, -72.0), (22.5, -46.0, -70.5), FRAME, label='rear_top_rail')
M.box(C, (-22.5, -2.0, -72.0), (22.5, 0.0, -70.5), FRAME, label='rear_sill')
M.box(C, (-22.5, -48.0, -70.5), (22.5, -46.5, -69.0), FRAME, label='rear_roof_strip')
M.box(C, (-3.0, -34.0, -72.5), (3.0, -30.0, -72.0), ORANGE, {'back': orange_sign}, label='orange_sign_rear')
# front frame
M.box(C, (-22.5, -48.0, 70.5), (22.5, -46.0, 72.0), FRAME, label='front_top_rail')
M.box(C, (-22.5, -2.0, 70.5), (22.5, 0.0, 72.0), FRAME, label='front_sill')
# floor
fl = 'floor'
M.zlong_part(fl, C)
FLOOR = OLIVE_IN.derive(rgb=(70, 72, 66))
for (x0, x1, z0, z1, nm) in ((-22.5, -11.5, -70.5, 70.5, 'floor_l'), (11.5, 22.5, -70.5, 70.5, 'floor_r'),
                             (-11.5, 11.5, -70.5, -26.5, 'floor_rear'), (-11.5, 11.5, 10.5, 70.5, 'floor_front')):
    M.box_zl(fl, (x0, -2.0, z0), (x1, -0.5, z1), FLOOR, {'up': floor_plates}, label=nm)
# slot under the stowed tower where the exhaust pipes lie (dark bottom)
M.box_zl(fl, (-11.5, -0.5, -26.5), (11.5, 0.0, 10.5), DARK, label='pipe_slot')
# tower trunnion bearings
for sx in (-1, 1):
    a, b = sorted((sx * 17.0, sx * 20.0))
    M.box(C, (a, -26.0, -29.5), (b, -2.0, -22.5), BRASS, {'sides': d_hseams(3, (140, 100, 30))}, label='tower_bearing')
# HVAC units at the front corners (copper + steel)
for sx in (-1, 1):
    a, b = sorted((sx * 17.0, sx * 22.5))
    M.box(C, (a, -20.0, 55.0), (b, -2.0, 69.0), STEEL, {'front': hvac_front, 'sides': d_louvres(0.1, 0.1, 0.9, 0.5)},
          label='hvac_body')
    M.box(C, (a + 0.5, -24.0, 57.0), (b - 0.5, -20.0, 67.0), COPPER, {'up': d_mesh(0.15, 0.15, 0.85, 0.85)}, label='hvac_top')
    M.box(C, (a + 1.0, -8.0, 69.0), (b - 1.0, -4.0, 70.0), COPPER, label='hvac_pipe')
# double doors (hinges on the corner posts' inner edges)
for sx, tag, fld in ((-1, 'left', 'doorLeft'), (1, 'right', 'doorRight')):
    dn = 'door_' + tag
    M.part(dn, C, pos=(sx * 22.5, 0.0, 72.0), field=fld)
    a, b = sorted((0.0, -sx * 22.5))
    M.box(dn, (a, -46.0, -1.0), (b, -2.0, 0.0), OLIVE, {'front': door_panel, 'back': d_vseams(6, (70, 72, 62))}, label=dn)
    for xo in (5.0, 15.0):
        xc = -sx * xo
        M.box(dn, (xc - 0.5, -45.0, 0.0), (xc + 0.5, -3.0, 0.5), FRAME, label=dn + '_lockbar')
    M.box(dn, (-sx * 9.5 - 0.5, -26.0, 0.0), (-sx * 9.5 + 0.5, -22.0, 1.0), BRASS, label=dn + '_handle')
# work lamp (separate part under root so it can be drawn full-bright on its own)
M.box('work_lamp', (-3.0, -45.5, 64.0), (3.0, -44.5, 68.0), LAMP, label='work_lamp')

# =================================================================== STAGE 2: Mk 41 tower (local: vertical, pivot at its base)
T = 'tower_assembly'
for i, (cx, cz) in enumerate(zip(CELL_X, CELL_Z)):
    # thin walls of a hollow shaft; the outer faces of the outer walls are the tower's skin
    for (x0, x1, side) in ((cx - 7, cx - 6, 'xneg'), (cx + 6, cx + 7, 'xpos')):
        outer = abs((x0 + x1) / 2.0) > abs(cx)
        deco = {('xpos' if side == 'xneg' else 'xneg'): [cell_inside]}
        if outer:
            deco[side] = [d_rivet_rows([0.1, 0.35, 0.6, 0.85], 4)]
        M.box(T, (x0, -84.0, cz - 7), (x1, -2.0, cz + 7), TOWER_D if outer else TOWER, deco, label='cell%d_wall_x' % i)
    for (z0, z1, side) in ((cz - 7, cz - 6, 'back'), (cz + 6, cz + 7, 'front')):
        outer = abs((z0 + z1) / 2.0) > abs(cz)
        deco = {('front' if side == 'back' else 'back'): [cell_inside]}
        if outer:
            deco[side] = [tower_cladding]
        M.box(T, (cx - 6, -84.0, z0), (cx + 6, -2.0, z1), TOWER_D if outer else TOWER, deco, label='cell%d_wall_z' % i)
    M.box(T, (cx - 7, -2.0, cz - 7), (cx + 7, 0.0, cz + 7), DARK, {'up': cell_bottom}, label='cell%d_bottom' % i)
# open top frame (grid) around the four cells
for (z0, z1) in ((-16.5, -14.5), (-2.5, 2.5), (14.5, 16.5)):
    M.box(T, (-16.5, -86.0, z0), (16.5, -84.0, z1), TOWER, label='top_frame_x')
for (x0, x1) in ((-16.5, -14.5), (-2.5, 2.5), (14.5, 16.5)):
    for (z0, z1) in ((-14.5, -2.5), (2.5, 14.5)):
        M.box(T, (x0, -86.0, z0), (x1, -84.0, z1), TOWER, label='top_frame_z')
# hatches: hinge on the outer edge, the plate covers the cell opening
hatch_parts = []
for i, (cx, cz) in enumerate(zip(CELL_X, CELL_Z)):
    hn = 'cell_hatch_%d' % i
    sz = 1 if cz > 0 else -1
    M.part(hn, T, pos=(cx, -86.0, sz * 14.5))
    z0, z1 = sorted((0.0, -sz * 12.5))
    M.box(hn, (-6.5, -1.0, z0), (6.5, 0.0, z1), HATCH, {'up': hatch_top}, label=hn)
    hatch_parts.append(hn)
# side lattice: corner posts, girts and X braces on both side planes (x = +-16)
for sx in (-1, 1):
    tag = 'l' if sx < 0 else 'r'
    a, b = sorted((sx * 15.5, sx * 16.5))
    for sz in (-1, 1):
        za, zb = sorted((sz * 15.5, sz * 16.5))
        M.box(T, (a, -84.0, za), (b, 0.0, zb), TOWER, label='post')
    for yc in (-21.0, -42.0, -63.0):
        M.box(T, (a, yc - 0.75, -15.5), (b, yc + 0.75, 15.5), TOWER, label='girt')
    for k in range(4):
        y0, y1 = -21.0 * k - 0.75, -21.0 * (k + 1) + 0.75
        M.bar('brace_%s%d_a' % (tag, k), T, (sx * 16.0, y0, -15.0), (sx * 16.0, y1, 15.0), 1.0, TOWER, snap='floor',
              shift=(0.1, 0.0))
        M.bar('brace_%s%d_b' % (tag, k), T, (sx * 16.0, y0, 15.0), (sx * 16.0, y1, -15.0), 1.0, TOWER, snap='floor',
              shift=(0.1, 0.0))
    # trunnion stub in the bearing
    a, b = sorted((sx * 16.5, sx * 18.0))
    M.box(T, (a, -1.5, -1.5), (b, 1.5, 1.5), DARK, label='trunnion')
# strut lugs on the rear face near the top
for sx in (-1, 1):
    M.box(T, (sx * STRUT_X - 1.5, -75.0, -17.5), (sx * STRUT_X + 1.5, -72.5, -15.5), BRASS, label='strut_lug_tower')

# exhaust pipes (gas uptakes): two big hollow pipes on the tower's front face at its base (tower space: they stand
# in front of the tower from its base up to 36 px, i.e. Y -23 .. -59 when it is vertical).  Cross-section
# 10 (X) x 6 (Z) with chamfered corners; they must stay above local y = 0 and within local z <= 22.5, otherwise
# they would swing through the floor while the tower erects.
M.part('exhaust_pipes', 'tower_assembly', field='exhaustPipes')
P = 'exhaust_pipes'
PCZ = 19.5
for sx in (-1, 1):
    cx = sx * 6.0
    tag = 'l' if sx < 0 else 'r'
    rings = d_bands('y', [(y, y + 1.0, (70, 72, 76)) for y in (-33.0, -22.0, -11.0)])
    flats = (((cx - 3.0, PCZ + 2.5), (cx + 3.0, PCZ + 3.0), 'back'), ((cx - 3.0, PCZ - 3.0), (cx + 3.0, PCZ - 2.5), 'front'),
             ((cx + 4.5, PCZ - 1.0), (cx + 5.0, PCZ + 1.0), 'xneg'), ((cx - 5.0, PCZ - 1.0), (cx - 4.5, PCZ + 1.0), 'xpos'))
    for k, ((x0, z0), (x1, z1), inner) in enumerate(flats):
        outer = {'back': 'front', 'front': 'back', 'xneg': 'xpos', 'xpos': 'xneg'}[inner]
        M.box(P, (x0, -36.0, z0), (x1, 0.0, z1), STACK, {inner: [pipe_inside], outer: [rings], 'up': [stack_rim]},
              label='pipe_%s_flat%d' % (tag, k))
    for k, (dx, dz, ang) in enumerate(((4.0, 2.0, 45.0), (-4.0, 2.0, -45.0), (4.0, -2.0, 135.0), (-4.0, -2.0, -135.0))):
        cn = 'pipe_%s_chamfer%d' % (tag, k)
        M.part(cn, P, pos=(cx + dx, 0.0, PCZ + dz), rot_deg=(0.0, ang, 0.0))
        M.box(cn, (-1.5, -35.5, -0.5), (1.5, -0.5, 0.0), STACK, {'back': [pipe_inside], 'front': [rings], 'up': [stack_rim]},
              label=cn)
    for yb in (-30.0, -6.0):
        M.box(P, (cx - 1.0, yb - 1.0, 15.5), (cx + 1.0, yb + 1.0, 16.5), BRASS, label='pipe_bracket_' + tag)

# =================================================================== STAGE 3: roof lid, struts, hydraulics
L = 'roof_lid'
lz = 'roof_lid_plate'
M.zlong_part(lz, L)
M.box_zl(lz, (-22.5, -1.0, 0.0), (22.5, 0.5, LID_LEN), LID, {'up': lid_panels, 'down': d_vseams(3, (50, 52, 56))},
         label='roof_lid')
for xc in (-STRUT_X, 0.0, STRUT_X):
    M.box_zl(lz, (xc - 1.0, 0.5, 2.0), (xc + 1.0, 1.5, LID_LEN - 2.0), LID.derive(rivets=False), label='lid_stiffener')
for sx in (-1, 1):
    M.box(L, (sx * STRUT_X - 1.5, 1.5, B_Z - 1.5), (sx * STRUT_X + 1.5, 2.5, B_Z + 1.5), BRASS, label='strut_lug_lid')
    a, b = sorted((sx * 16.0, sx * 20.0))
    M.box('hydraulics_group', (a, -48.5, -70.0), (b, -45.5, -68.0), BRASS, label='lid_hinge')

# roof extension: continues the lid to the front end; it rides on top of the lid (lid space) and slides back
# onto it (EXT_TRAVEL) before the lid lifts
M.part('roof_extension', L, field='roofExtension')
ez = 'roof_extension_plate'
M.zlong_part(ez, 'roof_extension')
M.box_zl(ez, (-24.0, -2.5, LID_LEN), (24.0, -1.0, LID_LEN + EXT_LEN), LID, {'up': lid_panels, 'down': d_vseams(3, (50, 52, 56))},
         label='roof_extension')
for xc in (-14.0, 14.0):
    M.box_zl(ez, (xc - 1.5, -3.0, LID_LEN + EXT_LEN - 3.0), (xc + 1.5, -2.5, LID_LEN + EXT_LEN - 1.0), BRASS,
             label='roof_extension_handle')

strut_tubes, strut_rods = [], []
(ay0, az0), (by0, bz0) = strut_ends(0.0, 0.0)
for sx, tag in ((-1, 'l'), (1, 'r')):
    tn, rn = 'strut_tube_' + tag, 'strut_rod_' + tag
    aim = math.atan2(-(by0 - ay0), bz0 - az0)
    back = math.atan2(by0 - ay0, -(bz0 - az0))
    M.part(tn, 'roof_struts', pos=(sx * STRUT_X, ay0, az0), rot_rad=(aim, 0.0, 0.0))
    M.box(tn, (-1.0, -1.0, 0.0), (1.0, 1.0, STRUT_HALF), STEEL_D.derive(rivets=False), label=tn)
    M.part(rn, 'roof_struts', pos=(sx * STRUT_X, by0, bz0), rot_rad=(back, 0.0, 0.0))
    M.box(rn, (-0.5, -0.5, 0.0), (0.5, 0.5, STRUT_HALF), STEEL.derive(rivets=False, rgb=(170, 172, 174)), label=rn)
    strut_tubes.append(tn)
    strut_rods.append(rn)

H = 'hydraulics_group'
for sx in (-1, 1):
    a, b = sorted((sx * 8.0, sx * 11.0))
    M.box(H, (a, -6.0, -66.0), (b, -2.0, -50.0), BRASS, {'sides': d_hseams(2, (140, 100, 30))}, label='hyd_cylinder')
    a, b = sorted((sx * 8.5, sx * 10.5))
    M.box(H, (a, -5.5, -50.0), (b, -2.5, -46.0), STEEL.derive(rivets=False, rgb=(176, 178, 180)), label='hyd_rod')
    a, b = sorted((sx * 13.0, sx * 16.0))
    M.box(H, (a, -7.0, -56.0), (b, -2.0, -52.0), BRASS, label='hyd_valve')
M.box(H, (-6.0, -10.0, -68.0), (6.0, -2.0, -58.0), STEEL, {'sides': d_louvres(0.1, 0.2, 0.9, 0.8)}, label='hyd_pump')
M.box(H, (-15.0, -3.0, -55.0), (15.0, -2.0, -54.0), COPPER, label='hyd_pipe_x')
M.box(H, (-0.5, -3.5, -58.0), (0.5, -2.0, -44.0), COPPER, label='hyd_pipe_z')

# =================================================================== Java contract


def _chain(name):
    out = []
    while name != 'root':
        out.append(name)
        name = M.parts[name].parent
    return 'root' + ''.join('.getChild("%s")' % n for n in reversed(out))


M.java_constants = '''    public static final float TOWER_PIVOT_Y_PX = -23.0f;
    public static final float TOWER_PIVOT_Z_PX = -26.0f;
    public static final float TOWER_HEIGHT_PX = 84.0f;
    public static final float ROOF_HINGE_Y_PX = -47.0f;
    public static final float ROOF_HINGE_Z_PX = -69.0f;
    /** Cell centres in tower space (tower vertical, pivot at its base centre). */
    public static final float[] CELL_X_PX = {-8.5f, 8.5f, -8.5f, 8.5f};
    public static final float[] CELL_Z_PX = {8.5f, 8.5f, -8.5f, -8.5f};
    /** Inner size of a cell shaft (12 x 12 px) and its depth from the top frame to the black bottom. */
    public static final float CELL_INNER_PX = 12.0f;
    public static final float CELL_DEPTH_PX = 84.0f;
    public static final float ROOF_OPEN_DEG = %(roof)sf;
    public static final float DOOR_OPEN_DEG = %(door)sf;
    public static final float HATCH_OPEN_DEG = %(hatch)sf;
    /** Roof extension: how far it slides back onto the lid, and the share of the deploy (max of roof / tower) it takes. */
    public static final float EXT_TRAVEL_PX = %(ext)sf;
    public static final float EXT_LEAD = %(lead)sf;

    /** LightTexture.FULL_BRIGHT, written out so the class needs no extra imports. */
    private static final int FULL_BRIGHT = 0xF000F0;
    // roof strut anchors: A on the tower (tower space), B under the lid (lid space); each strut = 2 halves
    private static final float STRUT_A_Y = %(ay)sf, STRUT_A_Z = %(az)sf;
    private static final float STRUT_B_Y = %(by)sf, STRUT_B_Z = %(bz)sf;
    private static final float STRUT_HALF_PX = %(half)sf;
''' % dict(roof=ROOF_OPEN_DEG, door=DOOR_OPEN_DEG, hatch=HATCH_OPEN_DEG, ext=EXT_TRAVEL, lead=EXT_LEAD, ay=A_Y, az=A_Z, by=B_Y, bz=B_Z,
           half=STRUT_HALF)
M.java_fields_extra = '''    private final ModelPart[] cellHatches = new ModelPart[4];
    private final ModelPart[] strutTubes = new ModelPart[2];
    private final ModelPart[] strutRods = new ModelPart[2];'''
ctor = []
for i in range(4):
    ctor.append('        this.cellHatches[%d] = %s;' % (i, _chain(hatch_parts[i])))
for i in range(2):
    ctor.append('        this.strutTubes[%d] = %s;' % (i, _chain(strut_tubes[i])))
    ctor.append('        this.strutRods[%d] = %s;' % (i, _chain(strut_rods[i])))
M.java_ctor_extra = '\n'.join(ctor)
M.java_setup_anim = '''    /**
     * Pure animation, no BlockEntity needed.
     *
     * @param assemblyStage 1 container + doors + lamp, 2 Mk 41 tower + exhaust pipes, 3 roof lid + struts + hydraulics
     * @param doorProgress  0 closed .. 1 open (DOOR_OPEN_DEG)
     * @param roofProgress  0 closed .. 1 open (ROOF_OPEN_DEG); drive it together with towerProgress
     * @param towerProgress 0 stowed (lying forward, cells towards the doors) .. 1 vertical; also raises the pipes
     * @param hatchProgress per cell 0 closed .. 1 open (HATCH_OPEN_DEG), may be null / shorter than 4
     */
    public void setupAnim(int assemblyStage, float doorProgress, float roofProgress, float towerProgress, float[] hatchProgress) {
        this.container.visible = assemblyStage >= 1;
        this.workLamp.visible = assemblyStage >= 1;
        this.towerAssembly.visible = assemblyStage >= 2;
        this.exhaustPipes.visible = assemblyStage >= 2;
        this.roofGroup.visible = assemblyStage >= 3;

        float door = clamp01(doorProgress);
        float roof = clamp01(roofProgress);
        float tower = clamp01(towerProgress);
        float doorRad = (float) Math.toRadians(DOOR_OPEN_DEG) * door;
        this.doorLeft.yRot = -doorRad;
        this.doorRight.yRot = doorRad;

        float t = (float) Math.toRadians(-90.0 * (1.0 - tower));
        float r = (float) Math.toRadians(ROOF_OPEN_DEG * roof);
        this.towerAssembly.xRot = t;
        this.roofLid.xRot = r;

        // the roof extension slides back onto the lid first (done after EXT_LEAD of the deploy), then lifts with it
        this.roofExtension.z = -EXT_TRAVEL_PX * clamp01(Math.max(roof, tower) / EXT_LEAD);

        float hatchRad = (float) Math.toRadians(HATCH_OPEN_DEG);
        for (int i = 0; i < 4; i++) {
            float h = clamp01(hatchProgress != null && i < hatchProgress.length ? hatchProgress[i] : 0.0f);
            // hatches of the front cells (z > 0) hinge on +Z and open with a negative xRot, the rear ones mirrored
            this.cellHatches[i].xRot = (CELL_Z_PX[i] > 0.0f ? -1.0f : 1.0f) * h * hatchRad;
        }

        // roof struts: A rides on the tower, B on the lid; each half is aimed at the other end (atan2)
        double ay = TOWER_PIVOT_Y_PX + Math.cos(t) * STRUT_A_Y - Math.sin(t) * STRUT_A_Z;
        double az = TOWER_PIVOT_Z_PX + Math.sin(t) * STRUT_A_Y + Math.cos(t) * STRUT_A_Z;
        double by = ROOF_HINGE_Y_PX + Math.cos(r) * STRUT_B_Y - Math.sin(r) * STRUT_B_Z;
        double bz = ROOF_HINGE_Z_PX + Math.sin(r) * STRUT_B_Y + Math.cos(r) * STRUT_B_Z;
        double dy = by - ay;
        double dz = bz - az;
        float len = (float) Math.sqrt(dy * dy + dz * dz);
        float stretch = Math.max(1.0f, len / (2.0f * STRUT_HALF_PX));
        for (int i = 0; i < 2; i++) {
            ModelPart tube = this.strutTubes[i];
            ModelPart rod = this.strutRods[i];
            tube.y = (float) ay;
            tube.z = (float) az;
            tube.xRot = (float) Math.atan2(-dy, dz);
            tube.zScale = stretch;
            rod.y = (float) by;
            rod.z = (float) bz;
            rod.xRot = (float) Math.atan2(dy, -dz);
            rod.zScale = stretch;
        }
    }

    private static float clamp01(float v) {
        return v < 0.0f ? 0.0f : (v > 1.0f ? 1.0f : v);
    }
'''
M.java_render_body = '''        // everything except the work lamp; the lamp is drawn by renderEmissiveLamp at full brightness
        boolean lamp = this.workLamp.visible;
        this.workLamp.visible = false;
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
        this.workLamp.visible = lamp;'''
M.java_extra = '''
    /** The work lamp alone at full brightness (use an emissive / eyes render type). */
    public void renderEmissiveLamp(PoseStack poseStack, VertexConsumer vc, int packedOverlay) {
        if (this.workLamp.visible) {
            this.workLamp.render(poseStack, vc, FULL_BRIGHT, packedOverlay);
        }
    }
'''

POSES = {
    'hero': [3, 0, 1, 1, None],
    'stage1': [1, 0, 0, 0, None],
    'stage2': [2, 0, 0, 0.55, None],
    'stage3': [3, 0, 1, 1, None],
    'phase1_stowed': [3, 0, 0, 0, None],
    'phase2_doors_hatch': [3, 1, 0, 0, '1,1,0,0'],
    'phase2b_roof_sliding': [3, 0, 0.06, 0.06, None],
    'phase3_half': [3, 1, 0.5, 0.5, None],
    'phase4_deployed': [3, 1, 1, 1, '1,1,1,1'],
}
