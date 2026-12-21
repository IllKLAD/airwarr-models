package com.airwarr.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * NASAMS launcher: 6 canisters (3 x 2) on a rotating, elevating cradle.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 206 cubes in 60 parts.
 * Texture: nasams_launcher.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_nasams_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class NasamsLauncherModel {
    public static final String TEXTURE_FILE = "nasams_launcher.png";
    /** Elevation pivot height, model px (do not change: ground clicks and holograms use it). */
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
    private static final float CYL_A_Y = -11.0f, CYL_A_Z = 10.0f;
    private static final float CYL_B_Y = 2.0f, CYL_B_Z = 12.5f;
    private static final float ROD_LEN = 17.0f;

    private final ModelPart root;
    private final ModelPart base;
    private final ModelPart turret;
    private final ModelPart elevPivot;
    private final ModelPart canisters;
    private final ModelPart cylL;
    private final ModelPart rodL;
    private final ModelPart cylR;
    private final ModelPart rodR;
    private final ModelPart[] frontLids = new ModelPart[CANISTERS];
    private final ModelPart[] rearLids = new ModelPart[CANISTERS];
    private final ModelPart[] missiles = new ModelPart[CANISTERS];

    public NasamsLauncherModel(ModelPart root) {
        this.root = root;
        this.base = root.getChild("base");
        this.turret = root.getChild("turret");
        this.elevPivot = root.getChild("turret").getChild("elev_pivot");
        this.canisters = root.getChild("turret").getChild("elev_pivot").getChild("canisters");
        this.cylL = root.getChild("turret").getChild("cyl_l");
        this.rodL = root.getChild("turret").getChild("cyl_l").getChild("rod_l");
        this.cylR = root.getChild("turret").getChild("cyl_r");
        this.rodR = root.getChild("turret").getChild("cyl_r").getChild("rod_r");
        this.frontLids[0] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_0").getChild("lid_front_0");
        this.rearLids[0] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_0").getChild("lid_rear_0");
        this.missiles[0] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_0").getChild("missile_0");
        this.frontLids[1] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_1").getChild("lid_front_1");
        this.rearLids[1] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_1").getChild("lid_rear_1");
        this.missiles[1] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_1").getChild("missile_1");
        this.frontLids[2] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_2").getChild("lid_front_2");
        this.rearLids[2] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_2").getChild("lid_rear_2");
        this.missiles[2] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_2").getChild("missile_2");
        this.frontLids[3] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_3").getChild("lid_front_3");
        this.rearLids[3] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_3").getChild("lid_rear_3");
        this.missiles[3] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_3").getChild("missile_3");
        this.frontLids[4] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_4").getChild("lid_front_4");
        this.rearLids[4] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_4").getChild("lid_rear_4");
        this.missiles[4] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_4").getChild("missile_4");
        this.frontLids[5] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_5").getChild("lid_front_5");
        this.rearLids[5] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_5").getChild("lid_rear_5");
        this.missiles[5] = root.getChild("turret").getChild("elev_pivot").getChild("canisters").getChild("canister_5").getChild("missile_5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition base = root.addOrReplaceChild("base", CubeListBuilder.create()
                .texOffs(260, 228).addBox(-20.0F, -6.0F, 16.0F, 40.0F, 6.0F, 4.0F) // beam_front
                .texOffs(350, 228).addBox(-20.0F, -6.0F, -20.0F, 40.0F, 6.0F, 4.0F) // beam_back
                .texOffs(422, 78).addBox(-20.0F, -6.0F, -16.0F, 4.0F, 6.0F, 32.0F) // beam_left
                .texOffs(0, 148).addBox(16.0F, -6.0F, -16.0F, 4.0F, 6.0F, 32.0F) // beam_right
                .texOffs(0, 280).addBox(-20.0F, -6.5F, 19.0F, 40.0F, 0.5F, 1.0F) // trim_front
                .texOffs(84, 280).addBox(-20.0F, -6.5F, -20.0F, 40.0F, 0.5F, 1.0F) // trim_back
                .texOffs(262, 78).addBox(-20.0F, -6.5F, -19.0F, 1.0F, 0.5F, 38.0F) // trim_left
                .texOffs(342, 78).addBox(19.0F, -6.5F, -19.0F, 1.0F, 0.5F, 38.0F) // trim_right
                .texOffs(74, 148).addBox(-16.0F, -1.0F, -16.0F, 32.0F, 1.0F, 32.0F) // floor_grating
                .texOffs(96, 188).addBox(-9.0F, -5.0F, -9.0F, 18.0F, 4.0F, 18.0F) // pedestal
                .texOffs(216, 228).addBox(-11.0F, -4.0F, -4.0F, 2.0F, 3.0F, 8.0F) // pedestal_tab_x
                .texOffs(172, 261).addBox(-4.0F, -4.0F, -11.0F, 8.0F, 3.0F, 2.0F) // pedestal_tab_z
                .texOffs(238, 228).addBox(9.0F, -4.0F, -4.0F, 2.0F, 3.0F, 8.0F) // pedestal_tab_x
                .texOffs(194, 261).addBox(-4.0F, -4.0F, 9.0F, 8.0F, 3.0F, 2.0F) // pedestal_tab_z
                .texOffs(398, 241).addBox(-14.0F, -6.0F, 20.0F, 3.0F, 6.0F, 0.5F) // ladder_front
                .texOffs(407, 241).addBox(4.0F, -6.0F, -20.5F, 3.0F, 6.0F, 0.5F) // ladder_back
                .texOffs(220, 241).addBox(-20.5F, -6.0F, 6.0F, 0.5F, 6.0F, 3.0F) // ladder_left
                .texOffs(229, 241).addBox(20.0F, -6.0F, -9.0F, 0.5F, 6.0F, 3.0F) // ladder_right
                .texOffs(0, 214).addBox(2.0F, -7.0F, 9.0F, 14.0F, 6.0F, 6.0F) // nasams_cabinet
                .texOffs(440, 228).addBox(-15.0F, -6.0F, -15.0F, 7.0F, 5.0F, 5.0F) // control_cabinet
                .texOffs(466, 228).addBox(8.0F, -5.5F, -15.0F, 7.0F, 4.5F, 5.0F) // power_cabinet
                .texOffs(168, 280).addBox(-15.0F, -2.5F, 13.0F, 17.0F, 1.0F, 1.0F) // pipe_front
                .texOffs(320, 188).addBox(13.0F, -2.5F, -9.0F, 1.0F, 1.0F, 18.0F) // pipe_right
                .texOffs(352, 274).addBox(-16.0F, -3.0F, 12.5F, 2.0F, 2.0F, 2.0F) // valve_front
                .texOffs(362, 274).addBox(12.5F, -3.0F, 5.0F, 2.0F, 2.0F, 2.0F) // valve_right
                .texOffs(238, 241).addBox(-29.0F, -1.0F, -29.0F, 6.0F, 1.0F, 6.0F) // pad_lb
                .texOffs(342, 241).addBox(-27.5F, -5.0F, -27.5F, 3.0F, 4.0F, 3.0F) // jack_lb
                .texOffs(438, 188).addBox(-28.0F, -17.0F, -28.0F, 4.0F, 12.0F, 4.0F) // post_lb
                .texOffs(416, 241).addBox(-28.5F, -7.0F, -28.5F, 5.0F, 1.0F, 5.0F) // ring_lo_lb
                .texOffs(438, 241).addBox(-28.5F, -15.0F, -28.5F, 5.0F, 1.0F, 5.0F) // ring_hi_lb
                .texOffs(460, 241).addBox(-28.5F, -18.0F, -28.5F, 5.0F, 1.0F, 5.0F) // cap_lb
                .texOffs(264, 241).addBox(-29.0F, -1.0F, 23.0F, 6.0F, 1.0F, 6.0F) // pad_lf
                .texOffs(356, 241).addBox(-27.5F, -5.0F, 24.5F, 3.0F, 4.0F, 3.0F) // jack_lf
                .texOffs(456, 188).addBox(-28.0F, -17.0F, 24.0F, 4.0F, 12.0F, 4.0F) // post_lf
                .texOffs(482, 241).addBox(-28.5F, -7.0F, 23.5F, 5.0F, 1.0F, 5.0F) // ring_lo_lf
                .texOffs(0, 253).addBox(-28.5F, -15.0F, 23.5F, 5.0F, 1.0F, 5.0F) // ring_hi_lf
                .texOffs(22, 253).addBox(-28.5F, -18.0F, 23.5F, 5.0F, 1.0F, 5.0F) // cap_lf
                .texOffs(290, 241).addBox(23.0F, -1.0F, -29.0F, 6.0F, 1.0F, 6.0F) // pad_rb
                .texOffs(370, 241).addBox(24.5F, -5.0F, -27.5F, 3.0F, 4.0F, 3.0F) // jack_rb
                .texOffs(474, 188).addBox(24.0F, -17.0F, -28.0F, 4.0F, 12.0F, 4.0F) // post_rb
                .texOffs(44, 253).addBox(23.5F, -7.0F, -28.5F, 5.0F, 1.0F, 5.0F) // ring_lo_rb
                .texOffs(66, 253).addBox(23.5F, -15.0F, -28.5F, 5.0F, 1.0F, 5.0F) // ring_hi_rb
                .texOffs(88, 253).addBox(23.5F, -18.0F, -28.5F, 5.0F, 1.0F, 5.0F) // cap_rb
                .texOffs(316, 241).addBox(23.0F, -1.0F, 23.0F, 6.0F, 1.0F, 6.0F) // pad_rf
                .texOffs(384, 241).addBox(24.5F, -5.0F, 24.5F, 3.0F, 4.0F, 3.0F) // jack_rf
                .texOffs(492, 188).addBox(24.0F, -17.0F, 24.0F, 4.0F, 12.0F, 4.0F) // post_rf
                .texOffs(110, 253).addBox(23.5F, -7.0F, 23.5F, 5.0F, 1.0F, 5.0F) // ring_lo_rf
                .texOffs(132, 253).addBox(23.5F, -15.0F, 23.5F, 5.0F, 1.0F, 5.0F) // ring_hi_rf
                .texOffs(154, 253).addBox(23.5F, -18.0F, 23.5F, 5.0F, 1.0F, 5.0F) // cap_rf
                , PartPose.ZERO);
        PartDefinition turret = root.addOrReplaceChild("turret", CubeListBuilder.create()
                .texOffs(254, 188).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 3.0F, 16.0F) // slew_ring
                .texOffs(0, 188).addBox(-12.5F, -10.0F, -11.0F, 25.0F, 2.0F, 22.0F) // turntable_deck
                .texOffs(102, 241).addBox(-6.0F, -13.0F, -10.0F, 12.0F, 3.0F, 6.0F) // hydraulic_pump
                .texOffs(330, 261).addBox(-10.0F, -12.0F, 4.0F, 3.0F, 2.0F, 3.0F) // valve_block_l
                .texOffs(344, 261).addBox(7.0F, -12.0F, 4.0F, 3.0F, 2.0F, 3.0F) // valve_block_r
                .texOffs(206, 280).addBox(-7.0F, -11.0F, 5.0F, 14.0F, 1.0F, 1.0F) // pipe_manifold
                .texOffs(0, 268).addBox(-23.0F, -35.0F, -1.0F, 46.0F, 2.0F, 2.0F) // pivot_axle
                .texOffs(66, 241).addBox(-23.5F, -36.5F, -2.5F, 3.0F, 5.0F, 5.0F) // bearing_l
                .texOffs(84, 241).addBox(20.5F, -36.5F, -2.5F, 3.0F, 5.0F, 5.0F) // bearing_r
                , PartPose.ZERO);
        PartDefinition elevPivot = turret.addOrReplaceChild("elev_pivot", CubeListBuilder.create()
                .texOffs(176, 253).addBox(-11.5F, -1.0F, 31.0F, 4.0F, 3.5F, 2.0F) // cradle_end_front_l
                .texOffs(190, 253).addBox(-11.5F, -1.0F, -33.0F, 4.0F, 3.5F, 2.0F) // cradle_end_rear_l
                .texOffs(392, 274).addBox(-7.0F, 0.75F, 11.5F, 2.0F, 2.0F, 2.0F) // cyl_lug_l
                .texOffs(204, 253).addBox(7.5F, -1.0F, 31.0F, 4.0F, 3.5F, 2.0F) // cradle_end_front_r
                .texOffs(218, 253).addBox(7.5F, -1.0F, -33.0F, 4.0F, 3.5F, 2.0F) // cradle_end_rear_r
                .texOffs(402, 274).addBox(5.0F, 0.75F, 11.5F, 2.0F, 2.0F, 2.0F) // cyl_lug_r
                .texOffs(258, 253).addBox(-19.5F, -1.25F, -27.5F, 39.0F, 2.0F, 3.0F) // cradle_cross
                .texOffs(344, 253).addBox(-19.5F, -1.25F, -11.5F, 39.0F, 2.0F, 3.0F) // cradle_cross
                .texOffs(0, 261).addBox(-19.5F, -1.25F, 8.5F, 39.0F, 2.0F, 3.0F) // cradle_cross
                .texOffs(86, 261).addBox(-19.5F, -1.25F, 24.5F, 39.0F, 2.0F, 3.0F) // cradle_cross
                , PartPose.offset(0.0F, -34.0F, 0.0F));
        PartDefinition canisters = elevPivot.addOrReplaceChild("canisters", CubeListBuilder.create(), PartPose.ZERO);
        base.addOrReplaceChild("arm_lb", CubeListBuilder.create()
                .texOffs(140, 241).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F) // arm_lb
                , PartPose.offsetAndRotation(-20.0F, -3.0F, -20.0F, 0.0F, -2.3562F, 0.0F));
        base.addOrReplaceChild("strut_lb", CubeListBuilder.create()
                .texOffs(492, 228).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F) // strut_lb
                , PartPose.offsetAndRotation(-24.4F, -13.0F, -24.4F, -0.8072F, 0.7854F, 0.0F));
        base.addOrReplaceChild("arm_lf", CubeListBuilder.create()
                .texOffs(160, 241).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F) // arm_lf
                , PartPose.offsetAndRotation(-20.0F, -3.0F, 20.0F, 0.0F, -0.7854F, 0.0F));
        base.addOrReplaceChild("strut_lf", CubeListBuilder.create()
                .texOffs(0, 241).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F) // strut_lf
                , PartPose.offsetAndRotation(-24.4F, -13.0F, 24.4F, -0.8072F, 2.3562F, 0.0F));
        base.addOrReplaceChild("arm_rb", CubeListBuilder.create()
                .texOffs(180, 241).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F) // arm_rb
                , PartPose.offsetAndRotation(20.0F, -3.0F, -20.0F, 0.0F, 2.3562F, 0.0F));
        base.addOrReplaceChild("strut_rb", CubeListBuilder.create()
                .texOffs(22, 241).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F) // strut_rb
                , PartPose.offsetAndRotation(24.4F, -13.0F, -24.4F, -0.8072F, -0.7854F, 0.0F));
        base.addOrReplaceChild("arm_rf", CubeListBuilder.create()
                .texOffs(200, 241).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F) // arm_rf
                , PartPose.offsetAndRotation(20.0F, -3.0F, 20.0F, 0.0F, 0.7854F, 0.0F));
        base.addOrReplaceChild("strut_rf", CubeListBuilder.create()
                .texOffs(44, 241).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F) // strut_rf
                , PartPose.offsetAndRotation(24.4F, -13.0F, 24.4F, -0.8072F, -2.3562F, 0.0F));
        turret.addOrReplaceChild("lift_front_l", CubeListBuilder.create()
                .texOffs(204, 148).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 26.5F) // lift_front_l
                , PartPose.offsetAndRotation(-11.5F, -10.0F, 9.0F, 1.0544F, -2.2695F, 0.0F));
        turret.addOrReplaceChild("lift_rear_l", CubeListBuilder.create()
                .texOffs(263, 148).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 26.5F) // lift_rear_l
                , PartPose.offsetAndRotation(-11.5F, -10.0F, -9.0F, 1.0544F, -0.8721F, 0.0F));
        turret.addOrReplaceChild("lift_tie_l", CubeListBuilder.create()
                .texOffs(372, 214).addBox(-0.75F, -0.75F, 0.0F, 1.5F, 1.5F, 9.5F) // lift_tie_l
                , PartPose.offsetAndRotation(-16.5F, -21.5F, 4.6F, 0.0F, 3.1416F, 0.0F));
        PartDefinition cylL = turret.addOrReplaceChild("cyl_l", CubeListBuilder.create()
                .texOffs(170, 188).addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 17.0F) // cyl_body_l
                .texOffs(232, 253).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 4.0F, 1.5F) // cyl_mount_l
                , PartPose.offsetAndRotation(-6.0F, -11.0F, 10.0F, 1.4523F, 0.0F, 0.0F));
        cylL.addOrReplaceChild("rod_l", CubeListBuilder.create()
                .texOffs(360, 188).addBox(-0.75F, -0.75F, 0.0F, 1.5F, 1.5F, 17.0F) // cyl_rod_l
                .texOffs(372, 274).addBox(-1.25F, -1.25F, 16.25F, 2.5F, 2.5F, 1.5F) // rod_eye_l
                , PartPose.offset(0.0F, 0.0F, 4.1483F));
        turret.addOrReplaceChild("lift_front_r", CubeListBuilder.create()
                .texOffs(322, 148).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 26.5F) // lift_front_r
                , PartPose.offsetAndRotation(11.5F, -10.0F, 9.0F, 1.0544F, 2.2695F, 0.0F));
        turret.addOrReplaceChild("lift_rear_r", CubeListBuilder.create()
                .texOffs(381, 148).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 26.5F) // lift_rear_r
                , PartPose.offsetAndRotation(11.5F, -10.0F, -9.0F, 1.0544F, 0.8721F, 0.0F));
        turret.addOrReplaceChild("lift_tie_r", CubeListBuilder.create()
                .texOffs(396, 214).addBox(-0.75F, -0.75F, 0.0F, 1.5F, 1.5F, 9.5F) // lift_tie_r
                , PartPose.offsetAndRotation(16.5F, -21.5F, 4.6F, 0.0F, 3.1416F, 0.0F));
        PartDefinition cylR = turret.addOrReplaceChild("cyl_r", CubeListBuilder.create()
                .texOffs(212, 188).addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 17.0F) // cyl_body_r
                .texOffs(245, 253).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 4.0F, 1.5F) // cyl_mount_r
                , PartPose.offsetAndRotation(6.0F, -11.0F, 10.0F, 1.4523F, 0.0F, 0.0F));
        cylR.addOrReplaceChild("rod_r", CubeListBuilder.create()
                .texOffs(399, 188).addBox(-0.75F, -0.75F, 0.0F, 1.5F, 1.5F, 17.0F) // cyl_rod_r
                .texOffs(382, 274).addBox(-1.25F, -1.25F, 16.25F, 2.5F, 2.5F, 1.5F) // rod_eye_r
                , PartPose.offset(0.0F, 0.0F, 4.1483F));
        elevPivot.addOrReplaceChild("cradle_beam_l", CubeListBuilder.create()
                .texOffs(150, 78).addBox(-11.0F, -31.0F, -1.5F, 3.0F, 62.0F, 3.0F) // cradle_beam_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        elevPivot.addOrReplaceChild("cradle_beam_r", CubeListBuilder.create()
                .texOffs(164, 78).addBox(8.0F, -31.0F, -1.5F, 3.0F, 62.0F, 3.0F) // cradle_beam_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister0 = canisters.addOrReplaceChild("canister_0", CubeListBuilder.create()
                .texOffs(98, 268).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_0_frame_front_t
                .texOffs(130, 268).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_0_frame_front_b
                .texOffs(156, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_0_frame_front_l
                .texOffs(165, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_0_frame_front_r
                .texOffs(162, 268).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_0_frame_rear_t
                .texOffs(194, 268).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_0_frame_rear_b
                .texOffs(174, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_0_frame_rear_l
                .texOffs(183, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_0_frame_rear_r
                , PartPose.offset(-13.2F, -8.0F, 0.0F));
        canister0.addOrReplaceChild("canister_0_walls", CubeListBuilder.create()
                .texOffs(288, 0).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_0_top
                .texOffs(318, 0).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_0_bottom
                .texOffs(0, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_0_left
                .texOffs(24, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_0_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister0.addOrReplaceChild("lid_front_0", CubeListBuilder.create()
                .texOffs(420, 214).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_0
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister0.addOrReplaceChild("lid_rear_0", CubeListBuilder.create()
                .texOffs(444, 214).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_0
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile0 = canister0.addOrReplaceChild("missile_0", CubeListBuilder.create(), PartPose.ZERO);
        missile0.addOrReplaceChild("missile_0_body", CubeListBuilder.create()
                .texOffs(178, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_0_body
                .texOffs(358, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_0_nose
                .texOffs(412, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_0_tip
                .texOffs(216, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_0_fins_h
                .texOffs(42, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_0_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister1 = canisters.addOrReplaceChild("canister_1", CubeListBuilder.create()
                .texOffs(226, 268).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_1_frame_front_t
                .texOffs(258, 268).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_1_frame_front_b
                .texOffs(192, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_1_frame_front_l
                .texOffs(201, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_1_frame_front_r
                .texOffs(290, 268).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_1_frame_rear_t
                .texOffs(322, 268).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_1_frame_rear_b
                .texOffs(210, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_1_frame_rear_l
                .texOffs(219, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_1_frame_rear_r
                , PartPose.offset(0.0F, -8.0F, 0.0F));
        canister1.addOrReplaceChild("canister_1_walls", CubeListBuilder.create()
                .texOffs(348, 0).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_1_top
                .texOffs(378, 0).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_1_bottom
                .texOffs(48, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_1_left
                .texOffs(72, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_1_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister1.addOrReplaceChild("lid_front_1", CubeListBuilder.create()
                .texOffs(468, 214).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_1
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister1.addOrReplaceChild("lid_rear_1", CubeListBuilder.create()
                .texOffs(0, 228).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_1
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile1 = canister1.addOrReplaceChild("missile_1", CubeListBuilder.create(), PartPose.ZERO);
        missile1.addOrReplaceChild("missile_1_body", CubeListBuilder.create()
                .texOffs(192, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_1_body
                .texOffs(368, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_1_nose
                .texOffs(418, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_1_tip
                .texOffs(235, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_1_fins_h
                .texOffs(61, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_1_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister2 = canisters.addOrReplaceChild("canister_2", CubeListBuilder.create()
                .texOffs(354, 268).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_2_frame_front_t
                .texOffs(386, 268).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_2_frame_front_b
                .texOffs(228, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_2_frame_front_l
                .texOffs(237, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_2_frame_front_r
                .texOffs(418, 268).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_2_frame_rear_t
                .texOffs(450, 268).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_2_frame_rear_b
                .texOffs(246, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_2_frame_rear_l
                .texOffs(255, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_2_frame_rear_r
                , PartPose.offset(13.2F, -8.0F, 0.0F));
        canister2.addOrReplaceChild("canister_2_walls", CubeListBuilder.create()
                .texOffs(408, 0).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_2_top
                .texOffs(438, 0).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_2_bottom
                .texOffs(96, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_2_left
                .texOffs(120, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_2_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister2.addOrReplaceChild("lid_front_2", CubeListBuilder.create()
                .texOffs(24, 228).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_2
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister2.addOrReplaceChild("lid_rear_2", CubeListBuilder.create()
                .texOffs(48, 228).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_2
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile2 = canister2.addOrReplaceChild("missile_2", CubeListBuilder.create(), PartPose.ZERO);
        missile2.addOrReplaceChild("missile_2_body", CubeListBuilder.create()
                .texOffs(206, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_2_body
                .texOffs(378, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_2_nose
                .texOffs(424, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_2_tip
                .texOffs(254, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_2_fins_h
                .texOffs(80, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_2_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister3 = canisters.addOrReplaceChild("canister_3", CubeListBuilder.create()
                .texOffs(482, 268).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_3_frame_front_t
                .texOffs(0, 274).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_3_frame_front_b
                .texOffs(264, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_3_frame_front_l
                .texOffs(273, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_3_frame_front_r
                .texOffs(32, 274).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_3_frame_rear_t
                .texOffs(64, 274).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_3_frame_rear_b
                .texOffs(282, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_3_frame_rear_l
                .texOffs(291, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_3_frame_rear_r
                , PartPose.offset(-13.2F, -21.2F, 0.0F));
        canister3.addOrReplaceChild("canister_3_walls", CubeListBuilder.create()
                .texOffs(468, 0).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_3_top
                .texOffs(0, 78).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_3_bottom
                .texOffs(144, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_3_left
                .texOffs(168, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_3_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister3.addOrReplaceChild("lid_front_3", CubeListBuilder.create()
                .texOffs(72, 228).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_3
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister3.addOrReplaceChild("lid_rear_3", CubeListBuilder.create()
                .texOffs(96, 228).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_3
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile3 = canister3.addOrReplaceChild("missile_3", CubeListBuilder.create(), PartPose.ZERO);
        missile3.addOrReplaceChild("missile_3_body", CubeListBuilder.create()
                .texOffs(220, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_3_body
                .texOffs(388, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_3_nose
                .texOffs(430, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_3_tip
                .texOffs(273, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_3_fins_h
                .texOffs(99, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_3_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister4 = canisters.addOrReplaceChild("canister_4", CubeListBuilder.create()
                .texOffs(96, 274).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_4_frame_front_t
                .texOffs(128, 274).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_4_frame_front_b
                .texOffs(300, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_4_frame_front_l
                .texOffs(309, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_4_frame_front_r
                .texOffs(160, 274).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_4_frame_rear_t
                .texOffs(192, 274).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_4_frame_rear_b
                .texOffs(318, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_4_frame_rear_l
                .texOffs(327, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_4_frame_rear_r
                , PartPose.offset(0.0F, -21.2F, 0.0F));
        canister4.addOrReplaceChild("canister_4_walls", CubeListBuilder.create()
                .texOffs(30, 78).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_4_top
                .texOffs(60, 78).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_4_bottom
                .texOffs(192, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_4_left
                .texOffs(216, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_4_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister4.addOrReplaceChild("lid_front_4", CubeListBuilder.create()
                .texOffs(120, 228).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_4
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister4.addOrReplaceChild("lid_rear_4", CubeListBuilder.create()
                .texOffs(144, 228).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_4
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile4 = canister4.addOrReplaceChild("missile_4", CubeListBuilder.create(), PartPose.ZERO);
        missile4.addOrReplaceChild("missile_4_body", CubeListBuilder.create()
                .texOffs(234, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_4_body
                .texOffs(398, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_4_nose
                .texOffs(436, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_4_tip
                .texOffs(292, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_4_fins_h
                .texOffs(118, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_4_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition canister5 = canisters.addOrReplaceChild("canister_5", CubeListBuilder.create()
                .texOffs(224, 274).addBox(-6.5F, -6.5F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_5_frame_front_t
                .texOffs(256, 274).addBox(-6.5F, 5.0F, 33.0F, 13.0F, 1.5F, 2.0F) // canister_5_frame_front_b
                .texOffs(336, 214).addBox(-6.5F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_5_frame_front_l
                .texOffs(345, 214).addBox(5.0F, -5.0F, 33.0F, 1.5F, 10.0F, 2.0F) // canister_5_frame_front_r
                .texOffs(288, 274).addBox(-6.5F, -6.5F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_5_frame_rear_t
                .texOffs(320, 274).addBox(-6.5F, 5.0F, -35.0F, 13.0F, 1.5F, 2.0F) // canister_5_frame_rear_b
                .texOffs(354, 214).addBox(-6.5F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_5_frame_rear_l
                .texOffs(363, 214).addBox(5.0F, -5.0F, -35.0F, 1.5F, 10.0F, 2.0F) // canister_5_frame_rear_r
                , PartPose.offset(13.2F, -21.2F, 0.0F));
        canister5.addOrReplaceChild("canister_5_walls", CubeListBuilder.create()
                .texOffs(90, 78).addBox(-6.25F, -33.0F, 4.75F, 12.5F, 66.0F, 1.5F) // canister_5_top
                .texOffs(120, 78).addBox(-6.25F, -33.0F, -6.25F, 12.5F, 66.0F, 1.5F) // canister_5_bottom
                .texOffs(240, 0).addBox(-6.25F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_5_left
                .texOffs(264, 0).addBox(4.75F, -33.0F, -4.75F, 1.5F, 66.0F, 9.5F) // canister_5_right
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        canister5.addOrReplaceChild("lid_front_5", CubeListBuilder.create()
                .texOffs(168, 228).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 10.0F, 1.0F) // lid_front_5
                , PartPose.offset(0.0F, -5.0F, 35.0F));
        canister5.addOrReplaceChild("lid_rear_5", CubeListBuilder.create()
                .texOffs(192, 228).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 10.0F, 1.0F) // lid_rear_5
                , PartPose.offset(0.0F, -5.0F, -35.0F));
        PartDefinition missile5 = canister5.addOrReplaceChild("missile_5", CubeListBuilder.create(), PartPose.ZERO);
        missile5.addOrReplaceChild("missile_5_body", CubeListBuilder.create()
                .texOffs(248, 78).addBox(-1.5F, -20.0F, -1.5F, 3.0F, 44.0F, 3.0F) // missile_5_body
                .texOffs(408, 261).addBox(-1.0F, 24.0F, -1.0F, 2.0F, 3.0F, 2.0F) // missile_5_nose
                .texOffs(442, 274).addBox(-0.5F, 27.0F, -0.5F, 1.0F, 1.5F, 1.0F) // missile_5_tip
                .texOffs(311, 261).addBox(-4.0F, -19.75F, -0.25F, 8.0F, 4.0F, 0.5F) // missile_5_fins_h
                .texOffs(137, 214).addBox(-0.25F, -19.5F, -4.0F, 0.5F, 4.0F, 8.0F) // missile_5_fins_v
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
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

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
