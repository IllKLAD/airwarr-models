# -*- coding: utf-8 -*-
"""
Scene check: eight BGM-109 Tomahawk (model 07, wings stowed, booster attached) in the launch tubes of the
underground VLS silo (model 09).

Both models are built from their generated Java classes; the silo's own simplified missiles are switched off.
Each missile stands nose up in tube i:  pose (COL_X_PX[i % 2], 29, ROW_Z_PX[i / 2] - AXIS_Y_PX), xRot = +90 deg
(nose tip at Y = +4, 6 px under the hatch, booster nozzle at Y = +58.5).  The script checks that no missile cube
cuts into a silo cube with the hatches closed and open, and renders models/07_Tomahawk_Missile/preview/in_vls.png.

usage: python3 tools/scene_vls.py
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
from scene_s125 import interior_hits, java_const  # noqa: E402

ROOT = os.path.dirname(HERE)
S_DIR = os.path.join(ROOT, 'models', '09_VLS_Silo')
# optional args: <missile model folder> <MissileClass> (default: the Tomahawk)
M_DIR = os.path.join(ROOT, 'models', sys.argv[1] if len(sys.argv) > 2 else '07_Tomahawk_Missile')
M_CLASS = sys.argv[2] if len(sys.argv) > 2 else 'TomahawkMissileModel'
SEAT_Y = 29.0


def scene(silo, missile, axis, cols, rows):
    t = copy.deepcopy(silo)
    for i in range(8):
        t['root']['children'].append({'name': 'tomahawk_in_tube_%d' % i,
                                      'pose': [cols[i % 2], SEAT_Y, rows[i // 2] - axis, math.radians(90.0), 0, 0],
                                      'visible': True, 'cubes': [], 'children': [copy.deepcopy(missile['root'])],
                                      'tex_id': 1})
    return t


def main():
    s_java = os.path.join(S_DIR, 'VlsSiloModel.java')
    m_java = os.path.join(M_DIR, M_CLASS + '.java')
    b_java = [os.path.join(M_DIR, f) for f in os.listdir(M_DIR) if f.endswith('.java') and f != M_CLASS + '.java']
    axis = java_const(m_java, 'AXIS_Y_PX')
    cols = java_const(s_java, 'COL_X_PX')
    rows = java_const(s_java, 'ROW_Z_PX')
    no = ','.join(['false'] * 8)
    poses = {'closed': [3, None, no], 'open': [3, ','.join(['1'] * 8), no],
             'show': [3, '1,1,1,1,0,0,1,0.6', no]}
    with tempfile.TemporaryDirectory() as wd:
        d = build.compile_and_dump([s_java, m_java] + b_java,
                                   [('VlsSiloModel', poses), (M_CLASS, {'stowed': [0, 'true']})], wd)
    missile = d[M_CLASS]['stowed']
    bad = 0
    for name in ('closed', 'open'):
        sc = scene(d['VlsSiloModel'][name], missile, axis, cols, rows)
        hits = interior_hits(sc, prefix='tomahawk_in_tube')
        print('hatches %-6s: %d missile/silo interpenetrations' % (name, len(hits)))
        for h in hits:
            print('   ', h)
        bad += len(hits)
    tex = {0: Image.open(os.path.join(S_DIR, 'vls_silo.png')), 1: Image.open([os.path.join(M_DIR, f) for f in os.listdir(M_DIR) if f.endswith('.png')][0])}
    sc = scene(d['VlsSiloModel']['show'], missile, axis, cols, rows)
    ims = []
    for yaw, pitch, fit, ground, name in ((35, 24, None, False, 'cutaway'),
                                          (20, 72, ((-2, -40, 14), 11), False, 'looking into the tubes'),
                                          (-90, 6, None, False, 'side cutaway'),
                                          (35, 35, None, True, 'in the world (pit)')):
        if fit is None:
            im, _ = preview.render(sc, tex, yaw, pitch, size=(1000, 760), ground=ground,
                                   ground_hole=(-32, 32, -64, 64))
        else:
            im, _ = preview.render(sc, tex, yaw, pitch, size=(1000, 760), fit=fit, ground=ground)
        ims.append(preview.label(im, '8x %s (stowed) in VlsSiloModel: %s' % (M_CLASS, '%s') % name, size=18))
    out = os.path.join(M_DIR, 'preview', 'in_vls.png')
    preview.grid(ims, 2).save(out)
    print('scene ->', out)
    if bad:
        raise SystemExit('scene check failed')


if __name__ == '__main__':
    main()
