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
 * S-125 Neva 5P73 quadruple launcher (rails for four 5V27 missiles).
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 156 cubes in 60 parts.
 * Texture: s125_launcher.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_s125_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class S125LauncherModel {
    public static final String TEXTURE_FILE = "s125_launcher.png";
    /** Elevation pivot height in model pixels (5V27 missiles use the same pivot). */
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

    private final ModelPart root;
    private final ModelPart base;
    private final ModelPart turret;
    private final ModelPart elevPivot;
    private final ModelPart cylL;
    private final ModelPart rodL;
    private final ModelPart cylR;
    private final ModelPart rodR;

    public S125LauncherModel(ModelPart root) {
        this.root = root;
        this.base = root.getChild("base");
        this.turret = root.getChild("base").getChild("turret");
        this.elevPivot = root.getChild("base").getChild("turret").getChild("elev_pivot");
        this.cylL = root.getChild("base").getChild("turret").getChild("cyl_l");
        this.rodL = root.getChild("base").getChild("turret").getChild("cyl_l").getChild("rod_l");
        this.cylR = root.getChild("base").getChild("turret").getChild("cyl_r");
        this.rodR = root.getChild("base").getChild("turret").getChild("cyl_r").getChild("rod_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition base = root.addOrReplaceChild("base", CubeListBuilder.create()
                .texOffs(243, 165).addBox(-12.5F, -3.5F, -12.5F, 25.0F, 3.5F, 25.0F) // hub_core
                .texOffs(66, 197).addBox(-15.0F, -3.0F, -7.0F, 2.5F, 3.0F, 14.0F) // hub_tab_x
                .texOffs(123, 242).addBox(-7.0F, -3.0F, -15.0F, 14.0F, 3.0F, 2.5F) // hub_tab_z
                .texOffs(101, 197).addBox(12.5F, -3.0F, -7.0F, 2.5F, 3.0F, 14.0F) // hub_tab_x
                .texOffs(158, 242).addBox(-7.0F, -3.0F, 12.5F, 14.0F, 3.0F, 2.5F) // hub_tab_z
                .texOffs(321, 242).addBox(-3.0F, -3.5F, 19.0F, 6.0F, 1.5F, 3.5F) // display_stand
                , PartPose.ZERO);
        PartDefinition turret = base.addOrReplaceChild("turret", CubeListBuilder.create()
                .texOffs(345, 165).addBox(-10.0F, -5.0F, -10.0F, 20.0F, 1.5F, 20.0F) // slew_disc
                .texOffs(80, 217).addBox(-11.5F, -4.5F, -4.5F, 1.5F, 1.0F, 9.0F) // slew_tab_x
                .texOffs(484, 252).addBox(-4.5F, -4.5F, -11.5F, 9.0F, 1.0F, 1.5F) // slew_tab_z
                .texOffs(103, 217).addBox(10.0F, -4.5F, -4.5F, 1.5F, 1.0F, 9.0F) // slew_tab_x
                .texOffs(0, 258).addBox(-4.5F, -4.5F, 10.0F, 9.0F, 1.0F, 1.5F) // slew_tab_z
                .texOffs(0, 197).addBox(-8.0F, -6.5F, -8.0F, 16.0F, 1.5F, 16.0F) // ring_gear
                .texOffs(294, 217).addBox(-9.5F, -6.0F, -4.0F, 1.5F, 1.0F, 8.0F) // ring_gear_tab_x
                .texOffs(23, 258).addBox(-4.0F, -6.0F, -9.5F, 8.0F, 1.0F, 1.5F) // ring_gear_tab_z
                .texOffs(51, 242).addBox(-14.5F, -7.0F, -2.5F, 5.0F, 2.0F, 5.0F) // pinion
                .texOffs(95, 242).addBox(-13.5F, -10.5F, -1.5F, 3.0F, 3.5F, 3.0F) // drive_motor
                .texOffs(315, 217).addBox(8.0F, -6.0F, -4.0F, 1.5F, 1.0F, 8.0F) // ring_gear_tab_x
                .texOffs(44, 258).addBox(-4.0F, -6.0F, 8.0F, 8.0F, 1.0F, 1.5F) // ring_gear_tab_z
                .texOffs(73, 242).addBox(9.5F, -7.0F, -2.5F, 5.0F, 2.0F, 5.0F) // pinion
                .texOffs(109, 242).addBox(10.5F, -10.5F, -1.5F, 3.0F, 3.5F, 3.0F) // drive_motor
                .texOffs(16, 217).addBox(-4.5F, -8.0F, -4.5F, 9.0F, 1.5F, 9.0F) // column_collar
                .texOffs(427, 165).addBox(-3.0F, -22.5F, -3.0F, 6.0F, 14.5F, 6.0F) // column
                .texOffs(254, 217).addBox(-6.0F, -24.0F, -3.5F, 12.0F, 1.5F, 7.0F) // yoke_plate
                .texOffs(486, 197).addBox(-6.0F, -31.0F, -2.5F, 2.0F, 7.0F, 5.0F) // yoke_cheek
                .texOffs(0, 217).addBox(4.0F, -31.0F, -2.5F, 2.0F, 7.0F, 5.0F) // yoke_cheek
                .texOffs(366, 242).addBox(-6.5F, -29.0F, -1.0F, 13.0F, 2.0F, 2.0F) // trunnion_axle
                , PartPose.ZERO);
        PartDefinition elevPivot = turret.addOrReplaceChild("elev_pivot", CubeListBuilder.create()
                .texOffs(54, 217).addBox(-3.0F, -2.5F, -3.0F, 6.0F, 5.0F, 6.0F) // beam_hub
                .texOffs(36, 252).addBox(-32.0F, -2.0F, 2.0F, 25.5F, 1.5F, 1.5F) // chord_l
                .texOffs(92, 252).addBox(-32.0F, -2.0F, -3.5F, 25.5F, 1.5F, 1.5F) // chord_l
                .texOffs(148, 252).addBox(-32.0F, 4.0F, 2.0F, 25.5F, 1.5F, 1.5F) // chord_l
                .texOffs(204, 252).addBox(-32.0F, 4.0F, -3.5F, 25.5F, 1.5F, 1.5F) // chord_l
                .texOffs(193, 242).addBox(-8.0F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(201, 242).addBox(-8.0F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(209, 242).addBox(-16.0F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(217, 242).addBox(-16.0F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(225, 242).addBox(-24.0F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(233, 242).addBox(-24.0F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(241, 242).addBox(-32.0F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(249, 242).addBox(-32.0F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_l
                .texOffs(260, 252).addBox(6.5F, -2.0F, 2.0F, 25.5F, 1.5F, 1.5F) // chord_r
                .texOffs(316, 252).addBox(6.5F, -2.0F, -3.5F, 25.5F, 1.5F, 1.5F) // chord_r
                .texOffs(372, 252).addBox(6.5F, 4.0F, 2.0F, 25.5F, 1.5F, 1.5F) // chord_r
                .texOffs(428, 252).addBox(6.5F, 4.0F, -3.5F, 25.5F, 1.5F, 1.5F) // chord_r
                .texOffs(257, 242).addBox(6.5F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(265, 242).addBox(6.5F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(273, 242).addBox(14.5F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(281, 242).addBox(14.5F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(289, 242).addBox(22.5F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(297, 242).addBox(22.5F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(305, 242).addBox(30.5F, -0.5F, 2.0F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(313, 242).addBox(30.5F, -0.5F, -3.5F, 1.5F, 4.5F, 1.5F) // post_r
                .texOffs(0, 0).addBox(-28.4F, -5.0F, -18.0F, 4.0F, 3.0F, 48.0F) // rail0
                .texOffs(0, 53).addBox(-26.9F, -5.5F, -16.0F, 1.0F, 0.5F, 45.0F) // rail0_guide
                .texOffs(408, 231).addBox(-28.9F, -5.5F, -19.0F, 5.0F, 4.5F, 3.0F) // rail0_rear_block
                .texOffs(398, 242).addBox(-28.9F, -6.0F, 5.5F, 5.0F, 1.0F, 3.0F) // rail0_saddle
                .texOffs(126, 217).addBox(-29.9F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail0_stirrup_post
                .texOffs(134, 217).addBox(-23.9F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail0_stirrup_post
                .texOffs(416, 242).addBox(-28.9F, -6.0F, 18.5F, 5.0F, 1.0F, 3.0F) // rail0_saddle
                .texOffs(142, 217).addBox(-29.9F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail0_stirrup_post
                .texOffs(150, 217).addBox(-23.9F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail0_stirrup_post
                .texOffs(480, 231).addBox(-24.4F, -5.0F, 10.0F, 0.5F, 3.0F, 5.0F) // rail0_brass_panel
                .texOffs(81, 258).addBox(-30.9F, -4.0F, 27.5F, 9.0F, 1.0F, 1.0F) // rail0_frame_base
                .texOffs(106, 0).addBox(-10.8F, -5.0F, -18.0F, 4.0F, 3.0F, 48.0F) // rail1
                .texOffs(94, 53).addBox(-9.3F, -5.5F, -16.0F, 1.0F, 0.5F, 45.0F) // rail1_guide
                .texOffs(426, 231).addBox(-11.3F, -5.5F, -19.0F, 5.0F, 4.5F, 3.0F) // rail1_rear_block
                .texOffs(434, 242).addBox(-11.3F, -6.0F, 5.5F, 5.0F, 1.0F, 3.0F) // rail1_saddle
                .texOffs(158, 217).addBox(-12.3F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail1_stirrup_post
                .texOffs(166, 217).addBox(-6.3F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail1_stirrup_post
                .texOffs(452, 242).addBox(-11.3F, -6.0F, 18.5F, 5.0F, 1.0F, 3.0F) // rail1_saddle
                .texOffs(174, 217).addBox(-12.3F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail1_stirrup_post
                .texOffs(182, 217).addBox(-6.3F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail1_stirrup_post
                .texOffs(493, 231).addBox(-6.8F, -5.0F, 10.0F, 0.5F, 3.0F, 5.0F) // rail1_brass_panel
                .texOffs(103, 258).addBox(-13.3F, -4.0F, 27.5F, 9.0F, 1.0F, 1.0F) // rail1_frame_base
                .texOffs(212, 0).addBox(6.8F, -5.0F, -18.0F, 4.0F, 3.0F, 48.0F) // rail2
                .texOffs(188, 53).addBox(8.3F, -5.5F, -16.0F, 1.0F, 0.5F, 45.0F) // rail2_guide
                .texOffs(444, 231).addBox(6.3F, -5.5F, -19.0F, 5.0F, 4.5F, 3.0F) // rail2_rear_block
                .texOffs(470, 242).addBox(6.3F, -6.0F, 5.5F, 5.0F, 1.0F, 3.0F) // rail2_saddle
                .texOffs(190, 217).addBox(5.3F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail2_stirrup_post
                .texOffs(198, 217).addBox(11.3F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail2_stirrup_post
                .texOffs(488, 242).addBox(6.3F, -6.0F, 18.5F, 5.0F, 1.0F, 3.0F) // rail2_saddle
                .texOffs(206, 217).addBox(5.3F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail2_stirrup_post
                .texOffs(214, 217).addBox(11.3F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail2_stirrup_post
                .texOffs(0, 242).addBox(10.8F, -5.0F, 10.0F, 0.5F, 3.0F, 5.0F) // rail2_brass_panel
                .texOffs(125, 258).addBox(4.3F, -4.0F, 27.5F, 9.0F, 1.0F, 1.0F) // rail2_frame_base
                .texOffs(318, 0).addBox(24.4F, -5.0F, -18.0F, 4.0F, 3.0F, 48.0F) // rail3
                .texOffs(282, 53).addBox(25.9F, -5.5F, -16.0F, 1.0F, 0.5F, 45.0F) // rail3_guide
                .texOffs(462, 231).addBox(23.9F, -5.5F, -19.0F, 5.0F, 4.5F, 3.0F) // rail3_rear_block
                .texOffs(0, 252).addBox(23.9F, -6.0F, 5.5F, 5.0F, 1.0F, 3.0F) // rail3_saddle
                .texOffs(222, 217).addBox(22.9F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail3_stirrup_post
                .texOffs(230, 217).addBox(28.9F, -10.0F, 6.0F, 1.0F, 8.0F, 2.0F) // rail3_stirrup_post
                .texOffs(18, 252).addBox(23.9F, -6.0F, 18.5F, 5.0F, 1.0F, 3.0F) // rail3_saddle
                .texOffs(238, 217).addBox(22.9F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail3_stirrup_post
                .texOffs(246, 217).addBox(28.9F, -10.0F, 19.0F, 1.0F, 8.0F, 2.0F) // rail3_stirrup_post
                .texOffs(13, 242).addBox(28.4F, -5.0F, 10.0F, 0.5F, 3.0F, 5.0F) // rail3_brass_panel
                .texOffs(147, 258).addBox(21.9F, -4.0F, 27.5F, 9.0F, 1.0F, 1.0F) // rail3_frame_base
                , PartPose.offset(0.0F, -28.0F, 0.0F));
        base.addOrReplaceChild("plate_00", CubeListBuilder.create()
                .texOffs(376, 53).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_00
                , PartPose.ZERO);
        base.addOrReplaceChild("plate_01", CubeListBuilder.create()
                .texOffs(0, 101).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_01
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 0.0F));
        base.addOrReplaceChild("plate_02", CubeListBuilder.create()
                .texOffs(81, 101).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_02
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        base.addOrReplaceChild("plate_03", CubeListBuilder.create()
                .texOffs(162, 101).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_03
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.1781F, 0.0F));
        base.addOrReplaceChild("plate_04", CubeListBuilder.create()
                .texOffs(243, 101).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_04
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        base.addOrReplaceChild("plate_05", CubeListBuilder.create()
                .texOffs(324, 101).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_05
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.9635F, 0.0F));
        base.addOrReplaceChild("plate_06", CubeListBuilder.create()
                .texOffs(405, 101).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_06
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        base.addOrReplaceChild("plate_07", CubeListBuilder.create()
                .texOffs(0, 133).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_07
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.7489F, 0.0F));
        base.addOrReplaceChild("plate_08", CubeListBuilder.create()
                .texOffs(81, 133).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_08
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        base.addOrReplaceChild("plate_09", CubeListBuilder.create()
                .texOffs(162, 133).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_09
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.5343F, 0.0F));
        base.addOrReplaceChild("plate_10", CubeListBuilder.create()
                .texOffs(243, 133).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_10
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        base.addOrReplaceChild("plate_11", CubeListBuilder.create()
                .texOffs(324, 133).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_11
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.3197F, 0.0F));
        base.addOrReplaceChild("plate_12", CubeListBuilder.create()
                .texOffs(405, 133).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_12
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        base.addOrReplaceChild("plate_13", CubeListBuilder.create()
                .texOffs(0, 165).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_13
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.1051F, 0.0F));
        base.addOrReplaceChild("plate_14", CubeListBuilder.create()
                .texOffs(81, 165).addBox(-5.75F, -2.0F, 0.0F, 11.5F, 2.0F, 28.0F) // plate_14
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        base.addOrReplaceChild("plate_15", CubeListBuilder.create()
                .texOffs(162, 165).addBox(-5.75F, -1.5F, 0.0F, 11.5F, 1.5F, 28.0F) // plate_15
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.8905F, 0.0F));
        base.addOrReplaceChild("display", CubeListBuilder.create()
                .texOffs(26, 242).addBox(-5.0F, -5.0F, -1.5F, 10.0F, 5.0F, 1.5F) // display_5p73
                , PartPose.offsetAndRotation(0.0F, -2.0F, 22.0F, 0.5236F, 0.0F, 0.0F));
        base.addOrReplaceChild("cabinet_0", CubeListBuilder.create()
                .texOffs(320, 231).addBox(-3.0F, -6.0F, 18.0F, 6.0F, 4.0F, 4.0F) // cabinet_0
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        base.addOrReplaceChild("cabinet_1", CubeListBuilder.create()
                .texOffs(342, 231).addBox(-3.0F, -6.0F, 18.0F, 6.0F, 4.0F, 4.0F) // cabinet_1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        base.addOrReplaceChild("cabinet_2", CubeListBuilder.create()
                .texOffs(364, 231).addBox(-3.0F, -6.0F, 18.0F, 6.0F, 4.0F, 4.0F) // cabinet_2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        base.addOrReplaceChild("cabinet_3", CubeListBuilder.create()
                .texOffs(386, 231).addBox(-3.0F, -6.0F, 18.0F, 6.0F, 4.0F, 4.0F) // cabinet_3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        PartDefinition cylL = turret.addOrReplaceChild("cyl_l", CubeListBuilder.create()
                .texOffs(136, 197).addBox(-1.25F, -1.25F, -1.0F, 2.5F, 2.5F, 14.0F) // cyl_body_l
                .texOffs(342, 242).addBox(-1.75F, -1.75F, -2.5F, 3.5F, 3.5F, 1.5F) // cyl_mount_l
                , PartPose.offsetAndRotation(-8.0F, -7.5F, 10.0F, 2.021F, 0.0F, 0.0F));
        cylL.addOrReplaceChild("rod_l", CubeListBuilder.create()
                .texOffs(206, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // cyl_rod_l
                .texOffs(65, 258).addBox(-1.0F, -1.0F, 11.5F, 2.0F, 2.0F, 1.0F) // rod_eye_l
                , PartPose.offset(0.0F, 0.0F, 4.6602F));
        PartDefinition cylR = turret.addOrReplaceChild("cyl_r", CubeListBuilder.create()
                .texOffs(171, 197).addBox(-1.25F, -1.25F, -1.0F, 2.5F, 2.5F, 14.0F) // cyl_body_r
                .texOffs(354, 242).addBox(-1.75F, -1.75F, -2.5F, 3.5F, 3.5F, 1.5F) // cyl_mount_r
                , PartPose.offsetAndRotation(8.0F, -7.5F, 10.0F, 2.021F, 0.0F, 0.0F));
        cylR.addOrReplaceChild("rod_r", CubeListBuilder.create()
                .texOffs(234, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // cyl_rod_r
                .texOffs(73, 258).addBox(-1.0F, -1.0F, 11.5F, 2.0F, 2.0F, 1.0F) // rod_eye_r
                , PartPose.offset(0.0F, 0.0F, 4.6602F));
        elevPivot.addOrReplaceChild("diag_l0f_a", CubeListBuilder.create()
                .texOffs(336, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l0f_a
                , PartPose.offsetAndRotation(-8.0F, -0.5F, 2.8F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l0f_b", CubeListBuilder.create()
                .texOffs(356, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l0f_b
                , PartPose.offsetAndRotation(-8.0F, 4.0F, 2.7F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l0b_a", CubeListBuilder.create()
                .texOffs(376, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l0b_a
                , PartPose.offsetAndRotation(-8.0F, -0.5F, -2.7F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l0b_b", CubeListBuilder.create()
                .texOffs(396, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l0b_b
                , PartPose.offsetAndRotation(-8.0F, 4.0F, -2.8F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l1f_a", CubeListBuilder.create()
                .texOffs(416, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l1f_a
                , PartPose.offsetAndRotation(-16.0F, -0.5F, 2.8F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l1f_b", CubeListBuilder.create()
                .texOffs(436, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l1f_b
                , PartPose.offsetAndRotation(-16.0F, 4.0F, 2.7F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l1b_a", CubeListBuilder.create()
                .texOffs(456, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l1b_a
                , PartPose.offsetAndRotation(-16.0F, -0.5F, -2.7F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l1b_b", CubeListBuilder.create()
                .texOffs(476, 217).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l1b_b
                , PartPose.offsetAndRotation(-16.0F, 4.0F, -2.8F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l2f_a", CubeListBuilder.create()
                .texOffs(0, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l2f_a
                , PartPose.offsetAndRotation(-24.0F, -0.5F, 2.8F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l2f_b", CubeListBuilder.create()
                .texOffs(20, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l2f_b
                , PartPose.offsetAndRotation(-24.0F, 4.0F, 2.7F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l2b_a", CubeListBuilder.create()
                .texOffs(40, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l2b_a
                , PartPose.offsetAndRotation(-24.0F, -0.5F, -2.7F, -0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_l2b_b", CubeListBuilder.create()
                .texOffs(60, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_l2b_b
                , PartPose.offsetAndRotation(-24.0F, 4.0F, -2.8F, 0.6055F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r0f_a", CubeListBuilder.create()
                .texOffs(80, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r0f_a
                , PartPose.offsetAndRotation(8.0F, -0.5F, 2.8F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r0f_b", CubeListBuilder.create()
                .texOffs(100, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r0f_b
                , PartPose.offsetAndRotation(8.0F, 4.0F, 2.7F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r0b_a", CubeListBuilder.create()
                .texOffs(120, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r0b_a
                , PartPose.offsetAndRotation(8.0F, -0.5F, -2.7F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r0b_b", CubeListBuilder.create()
                .texOffs(140, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r0b_b
                , PartPose.offsetAndRotation(8.0F, 4.0F, -2.8F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r1f_a", CubeListBuilder.create()
                .texOffs(160, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r1f_a
                , PartPose.offsetAndRotation(16.0F, -0.5F, 2.8F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r1f_b", CubeListBuilder.create()
                .texOffs(180, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r1f_b
                , PartPose.offsetAndRotation(16.0F, 4.0F, 2.7F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r1b_a", CubeListBuilder.create()
                .texOffs(200, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r1b_a
                , PartPose.offsetAndRotation(16.0F, -0.5F, -2.7F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r1b_b", CubeListBuilder.create()
                .texOffs(220, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r1b_b
                , PartPose.offsetAndRotation(16.0F, 4.0F, -2.8F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r2f_a", CubeListBuilder.create()
                .texOffs(240, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r2f_a
                , PartPose.offsetAndRotation(24.0F, -0.5F, 2.8F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r2f_b", CubeListBuilder.create()
                .texOffs(260, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r2f_b
                , PartPose.offsetAndRotation(24.0F, 4.0F, 2.7F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r2b_a", CubeListBuilder.create()
                .texOffs(280, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r2b_a
                , PartPose.offsetAndRotation(24.0F, -0.5F, -2.7F, -0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("diag_r2b_b", CubeListBuilder.create()
                .texOffs(300, 231).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F) // diag_r2b_b
                , PartPose.offsetAndRotation(24.0F, 4.0F, -2.8F, 0.6055F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail0_frame_l", CubeListBuilder.create()
                .texOffs(262, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail0_frame_l
                , PartPose.offsetAndRotation(-30.9F, -3.5F, 27.95F, 1.1978F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail0_frame_r", CubeListBuilder.create()
                .texOffs(290, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail0_frame_r
                , PartPose.offsetAndRotation(-21.9F, -3.5F, 28.05F, 1.1978F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail1_frame_l", CubeListBuilder.create()
                .texOffs(318, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail1_frame_l
                , PartPose.offsetAndRotation(-13.3F, -3.5F, 27.95F, 1.1978F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail1_frame_r", CubeListBuilder.create()
                .texOffs(346, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail1_frame_r
                , PartPose.offsetAndRotation(-4.3F, -3.5F, 28.05F, 1.1978F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail2_frame_l", CubeListBuilder.create()
                .texOffs(374, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail2_frame_l
                , PartPose.offsetAndRotation(4.3F, -3.5F, 27.95F, 1.1978F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail2_frame_r", CubeListBuilder.create()
                .texOffs(402, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail2_frame_r
                , PartPose.offsetAndRotation(13.3F, -3.5F, 28.05F, 1.1978F, -1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail3_frame_l", CubeListBuilder.create()
                .texOffs(430, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail3_frame_l
                , PartPose.offsetAndRotation(21.9F, -3.5F, 27.95F, 1.1978F, 1.5708F, 0.0F));
        elevPivot.addOrReplaceChild("rail3_frame_r", CubeListBuilder.create()
                .texOffs(458, 197).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 12.0F) // rail3_frame_r
                , PartPose.offsetAndRotation(30.9F, -3.5F, 28.05F, 1.1978F, -1.5708F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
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

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
