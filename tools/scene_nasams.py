# -*- coding: utf-8 -*-
"""
Scene check: six AIM-120A (model 05) in the NASAMS launcher canisters (model 04).

Both models are built from their generated Java classes.  Each AmraamMissileModel is attached to a canister
part with y = -AXIS_Y_PX, i.e. in elevPivot space at (COL_X_PX[c], ROW_Y_PX[r] - AXIS_Y_PX, 0), the launcher's
own simplified missiles are switched off (hasMissile = false).  The script checks that no missile cube cuts
into a launcher cube with the lids closed and open, at several pitches, and renders
models/05_AIM120A_Missile/preview/in_nasams.png.

usage: python3 tools/scene_nasams.py
"""
import copy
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
L_DIR = os.path.join(ROOT, 'models', '04_NASAMS_Launcher')
M_DIR = os.path.join(ROOT, 'models', '05_AIM120A_Missile')
NO = 'false,false,false,false,false,false'


def scene(launcher, missile, axis, which=range(6)):
    t = copy.deepcopy(launcher)
    for i in which:
        can = find(t['root'], 'canister_%d' % i)
        can['children'].append({'name': 'amraam_in_canister_%d' % i, 'pose': [0, -axis, 0, 0, 0, 0], 'visible': True,
                                'cubes': [], 'children': [copy.deepcopy(missile['root'])], 'tex_id': 1})
    return t


def main():
    l_java = os.path.join(L_DIR, 'NasamsLauncherModel.java')
    m_java = os.path.join(M_DIR, 'AmraamMissileModel.java')
    axis = java_const(m_java, 'AXIS_Y_PX')
    poses = {}
    for p in (0, 20, 35, 50):
        poses['closed_%d' % p] = [3, 0, p, '0,0,0,0,0,0', '0,0,0,0,0,0', NO, None]
        poses['open_%d' % p] = [3, 0, p, '1,1,1,1,1,1', '1,1,1,1,1,1', NO, None]
    poses['show'] = [3, 25, 35, '1,1,1,1,1,1', '0,0,0,0,0,0', NO, None]
    poses['show_rear'] = [3, 25, 35, '0,0,0,0,0,0', '1,1,1,1,1,1', NO, None]
    with tempfile.TemporaryDirectory() as wd:
        d = build.compile_and_dump([l_java, m_java], [('NasamsLauncherModel', poses), ('AmraamMissileModel', {'hero': []})], wd)
    missile = d['AmraamMissileModel']['hero']
    bad = 0
    for name in poses:
        if name.startswith('show'):
            continue
        sc = scene(d['NasamsLauncherModel'][name], missile, axis)
        hits = interior_hits(sc, prefix='amraam_in_canister')
        lo, _ = preview.bounds(sc)
        print('%-9s: %d missile/launcher interpenetrations, lowest point Y = %.2f px' % (name, len(hits), lo[1]))
        for h in hits:
            print('   ', h)
        bad += len(hits) + (lo[1] < -1e-3)
    tex = {0: Image.open(os.path.join(L_DIR, 'nasams_launcher.png')), 1: Image.open(os.path.join(M_DIR, 'amraam_missile.png'))}
    front = scene(d['NasamsLauncherModel']['show'], missile, axis)
    rear = scene(d['NasamsLauncherModel']['show_rear'], missile, axis)
    _, fit = preview.render(front, tex, 35, 20, size=(1000, 760), ss=1)
    ims = []
    for tree, yaw, pitch, name in ((front, 35, 20, 'front lids open'), (front, -25, 33, 'looking down the channels'),
                                   (rear, 160, 20, 'rear lids open'), (front, -90, 8, 'side')):
        im, _ = preview.render(tree, tex, yaw, pitch, size=(1000, 760), fit=fit)
        ims.append(preview.label(im, '6x AmraamMissileModel in NasamsLauncherModel, pitch 35 (%s)' % name, size=18))
    out = os.path.join(M_DIR, 'preview', 'in_nasams.png')
    preview.grid(ims, 2).save(out)
    print('scene ->', out)
    if bad:
        raise SystemExit('scene check failed')


if __name__ == '__main__':
    main()
