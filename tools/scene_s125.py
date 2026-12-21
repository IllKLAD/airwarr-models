# -*- coding: utf-8 -*-
"""
Scene check: four 5V27 missiles (model 03) on the S-125 5P73 launcher (model 02).

Both models are built from their generated Java classes (compile + run with the stubs), the missiles are
attached under the launcher's elev_pivot exactly as the mod should do it:
    (RAIL_X_PX[i], PIVOT_Y_PX, 0) -> xRot(pitch) -> y += MISSILE_AXIS_Y_PX - NevaMissileModel.AXIS_Y_PX
The script renders models/03_Neva_5V27_Missile/preview/on_launcher.png and checks that no missile cube
cuts into a launcher cube (interior sample points), at several pitches.

usage: python3 tools/scene_s125.py
"""
import copy
import os
import re
import sys
import tempfile

import numpy as np
from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import build  # noqa: E402
import preview  # noqa: E402

ROOT = os.path.dirname(HERE)
L_DIR = os.path.join(ROOT, 'models', '02_S125_Launcher')
M_DIR = os.path.join(ROOT, 'models', '03_Neva_5V27_Missile')


def java_const(path, name):
    src = open(path, encoding='utf-8').read()
    m = re.search(r'%s\s*=\s*\{([^}]*)\}' % name, src)
    if m:
        return [float(v.strip().rstrip('fF')) for v in m.group(1).split(',')]
    m = re.search(r'%s\s*=\s*(-?[0-9.]+)f' % name, src)
    return float(m.group(1))


def find(node, name):
    if node['name'] == name:
        return node
    for c in node['children']:
        r = find(c, name)
        if r:
            return r
    return None


def scene(launcher, missile, rail_x, seat_y, axis_y):
    t = copy.deepcopy(launcher)
    elev = find(t['root'], 'elev_pivot')
    for i, rx in enumerate(rail_x):
        mroot = copy.deepcopy(missile['root'])
        elev['children'].append({'name': 'missile_on_rail_%d' % i, 'pose': [rx, seat_y - axis_y, 0, 0, 0, 0],
                                 'visible': True, 'cubes': [], 'children': [mroot], 'tex_id': 1})
    return t


def interior_hits(tree, prefix='missile_on_rail'):
    """Missile cube interior points that lie inside a launcher cube (missile subtrees start with `prefix`)."""
    cubes_l, cubes_m = [], []

    def walk(node, M, is_m):
        if not node['visible']:
            return
        is_m = is_m or node['name'].startswith(prefix)
        x, y, z, xr, yr, zr = node['pose']
        M2 = M @ preview.mat4(None, (x, y, z)) @ preview.mat4(preview.rot_zyx(xr, yr, zr)) @ preview.mat4(np.diag(node.get('scale', (1, 1, 1))))
        for (u, v, cx, cy, cz, w, h, d) in node['cubes']:
            (cubes_m if is_m else cubes_l).append((M2, cx, cy, cz, w, h, d, node['name']))
        for c in node['children']:
            walk(c, M2, is_m)

    walk(tree['root'], np.eye(4), False)
    inv_l = [(np.linalg.inv(M), x, y, z, w, h, d, n) for (M, x, y, z, w, h, d, n) in cubes_l]
    hits = set()
    g = np.array([0.15, 0.5, 0.85])
    for (M, x, y, z, w, h, d, n) in cubes_m:
        pts = np.array([[x + a * w, y + b * h, z + c * d, 1.0] for a in g for b in g for c in g]) @ M.T
        for (Mi, lx, ly, lz, lw, lh, ld, ln) in inv_l:
            loc = pts @ Mi.T
            inside = ((loc[:, 0] > lx + 1e-3) & (loc[:, 0] < lx + lw - 1e-3) & (loc[:, 1] > ly + 1e-3) &
                      (loc[:, 1] < ly + lh - 1e-3) & (loc[:, 2] > lz + 1e-3) & (loc[:, 2] < lz + ld - 1e-3))
            if inside.any():
                hits.add((n, ln))
    return sorted(hits)


def main():
    l_java = os.path.join(L_DIR, 'S125LauncherModel.java')
    m_java = os.path.join(M_DIR, 'NevaMissileModel.java')
    b_java = os.path.join(M_DIR, 'NevaBoosterModel.java')
    rail_x = java_const(l_java, 'RAIL_X_PX')
    seat = java_const(l_java, 'MISSILE_AXIS_Y_PX')
    axis = java_const(m_java, 'AXIS_Y_PX')
    pitches = [0, 10, 20, 30, 40, 50, 60, 70]   # with missiles loaded the beam must stay <= 70 deg (booster fins reach the ring gear at 75)
    jobs = [('S125LauncherModel', {'p%d' % p: [3, 0, 0, p] for p in pitches}), ('NevaMissileModel', {'hero': []})]
    with tempfile.TemporaryDirectory() as wd:
        d = build.compile_and_dump([l_java, m_java, b_java], jobs, wd)
    missile = d['NevaMissileModel']['hero']
    bad = 0
    for p in pitches:
        sc = scene(d['S125LauncherModel']['p%d' % p], missile, rail_x, seat, axis)
        hits = interior_hits(sc)
        lo, _ = preview.bounds(sc)
        print('pitch %2d: %d missile/launcher interpenetrations, lowest point Y = %.2f px' % (p, len(hits), lo[1]))
        for h in hits:
            print('   ', h)
        bad += len(hits) + (lo[1] < -1e-3)
    tex = {0: Image.open(os.path.join(L_DIR, 's125_launcher.png')), 1: Image.open(os.path.join(M_DIR, 'neva_missile.png'))}
    sc = scene(d['S125LauncherModel']['p40'], missile, rail_x, seat, axis)
    ims = []
    _, fit = preview.render(sc, tex, -35, 18, size=(1000, 760), ss=1)
    for yaw, pitch, name in ((-35, 18, 'front 3/4'), (35, 18, 'front 3/4'), (-90, 6, 'side'), (150, 25, 'rear 3/4')):
        im, _ = preview.render(sc, tex, yaw, pitch, size=(1000, 760), fit=fit)
        ims.append(preview.label(im, '4x NevaMissileModel on S125LauncherModel, pitch 40  (%s, yaw %d)' % (name, yaw),
                                 size=18))
    out = os.path.join(M_DIR, 'preview', 'on_launcher.png')
    preview.grid(ims, 2).save(out)
    print('scene ->', out)
    if bad:
        raise SystemExit('scene check failed')


if __name__ == '__main__':
    main()
