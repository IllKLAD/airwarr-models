# airwarr-models

Нативные 3D-модели и текстуры для мода **Air Warr** (Minecraft 1.21.1, NeoForge 21.1.176, Java 21).
Одна папка = одна модель, делаются по одной.

Каждая модель строится из **одной таблицы кубов** (`BOXES`) в `model_*.py`. Из неё генерируется всё остальное:

| Файл | Что это |
|---|---|
| `XxxModel.java` | готовый класс `package com.airwarr.client.model;` (`MeshDefinition` / `CubeListBuilder` / `LayerDefinition`, без GeckoLib, без `extends Model`, без импортов других классов мода, только `PartPose.ZERO` / `offset` / `offsetAndRotation`) |
| `gen_*_texture.py` | **автономный** скрипт (нужны только Pillow + numpy): `python3 gen_*_texture.py` пишет PNG, с ключом `--java` заново пишет и `.java` |
| `*.png` | текстура 1024×1024 (`SCALE = 2`) для UV-пространства 512×512, у каждого куба свой UV-островок (зазор 2 px) |
| `preview/views_4.png` | рендер с 4 ракурсов |
| `preview/stages.png` | этапы сборки (`stage` 1…4) |
| `preview/poses.png` | дополнительные позы `setupAnim` (наведение, откат, поворот радара) |
| `preview/uv_layout.png` | текстура с контурами всех граней |
| `reference/` | исходное фото и `PROMPT.txt` |

## Прогресс

| # | Модель | Статус |
|---|---|---|
| 01 | Oerlikon Revolver Gun Mk3 | ✅ готово (146 кубов, 36 частей) |
| 02 | S-125 Launcher 5П73 | ✅ готово (156 кубов, 60 частей) |
| 03 | Neva 5V27 Missile + Booster | ✅ готово (`NevaMissileModel` 66 кубов, `NevaBoosterModel` 40 кубов, общая текстура) |
| 04 | NASAMS Launcher | ✅ готово (206 кубов, 60 частей, 12 крышек, ракеты в каналах) |
| 05 | AIM-120A AMRAAM | ✅ готово (44 куба, влезает в каналы NASAMS) |
| 06 | Mk 70 PDS (Mk 41 в контейнере) | ✅ готово (170 кубов, выдвижная секция крыши, 2 газоотводные трубы перед вежей, 4 фазы раскрытия) |
| 07 | BGM-109 Tomahawk + Mk 106 | ✅ готово (`TomahawkMissileModel` 46 кубов, `TomahawkBoosterModel` 13, крылья со стреловидностью вперёд 16°, влезает в ячейки Mk 41) |
| 08 | GhostEye MR (RTX) | ✅ готово (130 кубов, поворот ФАР 360° без пересечений, эмиссивные LED) |
| 09 | VLS Silo (подземная, 8 ячеек) | ✅ готово (188 кубов, полые восьмигранные трубы глубиной 94 px, уходит на 144 px под землю) |
| 10 | 3М-14 «Калибр» + бустер | ✅ готово (`KalibrMissileModel` 43 куба, `KalibrBoosterModel` 14, влезает в Mk 41 и VLS) |
| 11 | «Трембіта» + бустер | ✅ готово (`TrembitaMissileModel` 41 куб, `TrembitaBoosterModel` 7, две текстуры: боевая и `trembita_decoy.png`) |
| 12 | Trembita Launcher | ⏳ |
| 13 | Igla 9K38 Launcher | ⏳ |
| 14 | Igla 9M39 Missile | ⏳ |
| 15 | UAV Tablet | ⏳ |
| 16 | Air-raid Siren Pole | ⏳ |
| 17 | Air-raid Siren Speaker | ⏳ |
| 18 | QBOND 888 | ⏳ |
| 19 | FP-2 Drone | ⏳ |
| 20 | FP-5 Flamingo Missile | ⏳ |
| 21 | FP-5 Flamingo Launcher | ⏳ |
| 22 | SM-6 Missile (без фото) | ⏳ |
| 23 | Shahed-136 (без фото) | ⏳ |
| 24 | AD Command Desk 4×1 (без фото) | ⏳ |
| 25 | Command Table (без фото) | ⏳ |
| 26 | Repair Kit (без фото) | ⏳ |
| 27 | Orlan-10 (без фото) | ⏳ |

AN/TPY-2 уже готов в моде, здесь его нет.

### Ракеты 5В27 на пусковой 5П73

`tools/scene_s125.py` собирает обе модели из их Java-классов, ставит 4 ракеты на направляющие и проверяет,
что ракеты ни во что не врезаются (углы 0…70°). Результат: `models/03_Neva_5V27_Missile/preview/on_launcher.png`.
Посадка ракеты в моде (в пространстве модели пусковой, после поворотов base/turret):

```
translate(RAIL_X_PX[i], PIVOT_Y_PX, 0)  ->  xRot(pitch)  ->  translate(0, MISSILE_AXIS_Y_PX - NevaMissileModel.AXIS_Y_PX, 0)
```

С ракетами угол подъёма держать в пределах 0…70°: на 75° стабилизаторы бустера касаются зубчатого венца.

### AIM-120A в контейнерах NASAMS

`tools/scene_nasams.py` ставит 6 `AmraamMissileModel` в каналы `NasamsLauncherModel` (встроенные упрощённые
ракеты выключены) и проверяет, что они ничего не задевают при закрытых и открытых крышках на 0…50°.
Результат: `models/05_AIM120A_Missile/preview/in_nasams.png`. Посадка в контейнер `i = row * 3 + col`
(в пространстве `elevPivot`): `(COL_X_PX[col], ROW_Y_PX[row] - AmraamMissileModel.AXIS_Y_PX, 0)`.

### Tomahawk в ячейках Mk 41 (Mk 70)

`tools/scene_mk70.py` ставит 4 сложенных `TomahawkMissileModel` (с бустером) в ячейки `Mk70LauncherModel` носом вверх
и проверяет, что они ничего не задевают, пока вежа поднимается (0…100 %). Результат:
`models/07_Tomahawk_Missile/preview/in_mk70.png`. Посадка в ячейку `i` (пространство `tower_assembly`):
`(CELL_X_PX[i], -57, CELL_Z_PX[i] - TomahawkMissileModel.AXIS_Y_PX)` с `xRot = +90°`.

### Tomahawk в шахте VLS

`tools/scene_vls.py` ставит 8 сложенных `TomahawkMissileModel` в трубы `VlsSiloModel` (встроенные ракеты выключены)
и проверяет их при закрытых и открытых люках. Результат: `models/07_Tomahawk_Missile/preview/in_vls.png`.
Посадка в трубу `i`: `(COL_X_PX[i % 2], 29, ROW_Z_PX[i / 2] - TomahawkMissileModel.AXIS_Y_PX)` с `xRot = +90°`
(нос на Y = +4, на 6 px ниже люка).

Оба скрипта принимают другую ракету аргументами, например
`python3 tools/scene_vls.py 10_Kalibr_3M14 KalibrMissileModel` и `python3 tools/scene_mk70.py 10_Kalibr_3M14 KalibrMissileModel`
(результаты: `models/10_Kalibr_3M14/preview/in_vls.png`, `in_mk70.png`).

## Сборка и проверки

```
python3 tools/build.py models/01_RevolverMk3
```

`tools/build.py` при каждой сборке:

1. раскладывает UV и проверяет (`assert`): 0 перекрытий, 0 выходов за 512×512, у каждого куба свой островок;
2. пишет `.png`, `.java` и автономный `gen_*_texture.py`, потом запускает этот скрипт отдельно и сверяет, что PNG и Java совпадают байт в байт;
3. компилирует `.java` (`javac --release 21 -Xlint:all -Werror`) с заглушками API Minecraft 1.21.1 из `tools/mcstubs`;
4. запускает класс так же, как игра (`createBodyLayer()` → `bakeRoot()` → `new XxxModel(root)` → `setupAnim(...)`), и выгружает дерево частей;
5. проверяет на этом дереве: модель стоит на `Y = 0`, ни в одной позе ничего не уходит ниже земли, нет совпадающих перекрывающихся граней (Z-fighting);
6. рендерит превью **из того, что построил Java-код**. Рендерер `tools/preview.py` повторяет 1:1 раскладку граней `ModelPart.Cube`, порядок поворотов `translateAndRotate` (ZYX) и `scale(-1, -1, 1)`.

Координаты: `Y = 0` это земля, отрицательный `Y` идёт вверх (−16 px = +1 блок), `+Z` вперёд, `+X` вправо.
