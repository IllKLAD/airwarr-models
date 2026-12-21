# -*- coding: utf-8 -*-
"""
Scene check: four BGM-109 Tomahawk (model 07, wings stowed, booster attached) in the Mk 41 cells of the
Mk 70 launcher (model 06).

Both models are built from their generated Java classes.  Each missile is attached to tower_assembly (tower
space: vertical, pivot at the tower base) nose up:
    pose (CELL_X_PX[i], -57, CELL_Z_PX[i] - TomahawkMissileModel.AXIS_Y_PX), xRot = +90 deg
so the nose tip sits 2 px under the top frame and the booster nozzle 25 px above the cell bottom.  The script
checks that no missile cube cuts into a launcher cube while the tower erects (0..100 %), and renders
models/07_Tomahawk_Missile/preview/in_mk70.png.

usage: python3 tools/scene_mk70.py
"""
import copy
import math
import os
import sys
import tempfile

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import build  # noqa: E402
import preview  # noqa: E402
from scene_s125 import find, interior_hits, java_const  # noqa: E402

ROOT = os.path.dirname(HERE)
L_DIR = os.path.join(ROOT, 'models', '06_Mk70_PDS')
# optional args: <missile model folder> <MissileClass> (default: the Tomahawk)
M_DIR = os.path.join(ROOT, 'models', sys.argv[1] if len(sys.argv) > 2 else '07_Tomahawk_Missile')
M_CLASS = sys.argv[2] if len(sys.argv) > 2 else 'TomahawkMissileModel'
SEAT_Y = -57.0


def scene(launcher, missile, axis, cx, cz):
    t = copy.deepcopy(launcher)
    tower = find(t['root'], 'tower_assembly')
    for i in range(4):
        tower['children'].append({'name': 'tomahawk_in_cell_%d' % i,
                                  'pose': [cx[i], SEAT_Y, cz[i] - axis, math.radians(90.0), 0, 0], 'visible': True,
                                  'cubes': [], 'children': [copy.deepcopy(missile['root'])], 'tex_id': 1})
    return t


def main():
    l_java = os.path.join(L_DIR, 'Mk70LauncherModel.java')
    m_java = os.path.join(M_DIR, M_CLASS + '.java')
    b_java = [os.path.join(M_DIR, f) for f in os.listdir(M_DIR) if f.endswith('.java') and f != M_CLASS + '.java']
    axis = java_const(m_java, 'AXIS_Y_PX')
    cx = java_const(l_java, 'CELL_X_PX')
    cz = java_const(l_java, 'CELL_Z_PX')
    poses = {'t%d' % k: [3, 0, k / 10.0, k / 10.0, None] for k in range(0, 11, 2)}
    poses['show_up'] = [3, 1, 1, 1, '1,1,1,1']
    poses['show_stowed'] = [3, 1, 0, 0, '1,1,1,1']
    with tempfile.TemporaryDirectory() as wd:
        d = build.compile_and_dump([l_java, m_java] + b_java,
                                   [('Mk70LauncherModel', poses), (M_CLASS, {'stowed': [0, 'true']})], wd)
    missile = d[M_CLASS]['stowed']
    bad = 0
    for name in poses:
        if name.startswith('show'):
            continue
        sc = scene(d['Mk70LauncherModel'][name], missile, axis, cx, cz)
        hits = interior_hits(sc, prefix='tomahawk_in_cell')
        lo, _ = preview.bounds(sc)
        print('tower %3d%%: %d missile/launcher interpenetrations, lowest point Y = %.2f px' % (
            int(name[1:]) * 10, len(hits), lo[1]))
        for h in hits:
            print('   ', h)
        bad += len(hits) + (lo[1] < -1e-3)
    tex = {0: Image.open(os.path.join(L_DIR, 'mk70_launcher.png')), 1: Image.open([os.path.join(M_DIR, f) for f in os.listdir(M_DIR) if f.endswith('.png')][0])}
    up = scene(d['Mk70LauncherModel']['show_up'], missile, axis, cx, cz)
    st = scene(d['Mk70LauncherModel']['show_stowed'], missile, axis, cx, cz)
    ims = []
    for tree, yaw, pitch, tgt, sc_, name in (
            (up, -60, 25, None, None, 'deployed, hatches open'),
            (up, 20, 70, (0, 105, -26), 14, 'deployed, looking into the cells'),
            (st, 10, 8, (0, 22, 62), 13, 'stowed, doors + hatches open'),
            (up, -90, 8, None, None, 'side, deployed')):
        if tgt is None:
            im, _ = preview.render(tree, tex, yaw, pitch, size=(1000, 760))
        else:
            im, _ = preview.render(tree, tex, yaw, pitch, size=(1000, 760), fit=(tgt, sc_))
        ims.append(preview.label(im, '4x %s (stowed) in Mk70LauncherModel: %s' % (M_CLASS, '%s') % name, size=18))
    out = os.path.join(M_DIR, 'preview', 'in_mk70.png')
    preview.grid(ims, 2).save(out)
    print('scene ->', out)
    if bad:
        raise SystemExit('scene check failed')


if __name__ == '__main__':
    main()
