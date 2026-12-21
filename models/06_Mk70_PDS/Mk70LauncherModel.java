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
 * Mk 70 PDS: Mk 41 4-cell launcher in a 40 ft container with roof lid and erecting tower.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 153 cubes in 42 parts.
 * Texture: mk70_launcher.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_mk70_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class Mk70LauncherModel {
    public static final String TEXTURE_FILE = "mk70_launcher.png";
    public static final float TOWER_PIVOT_Y_PX = -23.0f;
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
    public static final float ROOF_OPEN_DEG = 78.0f;
    public static final float DOOR_OPEN_DEG = 115.0f;
    public static final float HATCH_OPEN_DEG = 110.0f;
    public static final float PIPE_RISE_PX = 30.0f;

    /** LightTexture.FULL_BRIGHT, written out so the class needs no extra imports. */
    private static final int FULL_BRIGHT = 0xF000F0;
    // roof strut anchors: A on the tower (tower space), B under the lid (lid space); each strut = 2 halves
    private static final float STRUT_A_Y = -73.7f, STRUT_A_Z = -16.5f;
    private static final float STRUT_B_Y = 1.0f, STRUT_B_Z = 82.0f;
    private static final float STRUT_HALF_PX = 18.0f;

    private final ModelPart root;
    private final ModelPart container;
    private final ModelPart workLamp;
    private final ModelPart towerAssembly;
    private final ModelPart exhaustPipes;
    private final ModelPart roofGroup;
    private final ModelPart roofLid;
    private final ModelPart roofStruts;
    private final ModelPart hydraulicsGroup;
    private final ModelPart doorLeft;
    private final ModelPart doorRight;
    private final ModelPart[] cellHatches = new ModelPart[4];
    private final ModelPart[] strutTubes = new ModelPart[2];
    private final ModelPart[] strutRods = new ModelPart[2];

    public Mk70LauncherModel(ModelPart root) {
        this.root = root;
        this.container = root.getChild("container");
        this.workLamp = root.getChild("work_lamp");
        this.towerAssembly = root.getChild("tower_assembly");
        this.exhaustPipes = root.getChild("exhaust_pipes");
        this.roofGroup = root.getChild("roof_group");
        this.roofLid = root.getChild("roof_group").getChild("roof_lid");
        this.roofStruts = root.getChild("roof_group").getChild("roof_struts");
        this.hydraulicsGroup = root.getChild("roof_group").getChild("hydraulics_group");
        this.doorLeft = root.getChild("container").getChild("door_left");
        this.doorRight = root.getChild("container").getChild("door_right");
        this.cellHatches[0] = root.getChild("tower_assembly").getChild("cell_hatch_0");
        this.cellHatches[1] = root.getChild("tower_assembly").getChild("cell_hatch_1");
        this.cellHatches[2] = root.getChild("tower_assembly").getChild("cell_hatch_2");
        this.cellHatches[3] = root.getChild("tower_assembly").getChild("cell_hatch_3");
        this.strutTubes[0] = root.getChild("roof_group").getChild("roof_struts").getChild("strut_tube_l");
        this.strutRods[0] = root.getChild("roof_group").getChild("roof_struts").getChild("strut_rod_l");
        this.strutTubes[1] = root.getChild("roof_group").getChild("roof_struts").getChild("strut_tube_r");
        this.strutRods[1] = root.getChild("roof_group").getChild("roof_struts").getChild("strut_rod_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition container = root.addOrReplaceChild("container", CubeListBuilder.create()
                .texOffs(504, 181).addBox(-24.0F, -48.0F, -72.0F, 1.5F, 48.0F, 1.5F) // corner_post
                .texOffs(471, 436).addBox(-23.25F, -58.0F, -71.25F, 0.5F, 10.0F, 0.5F) // antenna
                .texOffs(465, 186).addBox(-24.0F, -48.0F, 70.5F, 1.5F, 48.0F, 1.5F) // corner_post
                .texOffs(475, 436).addBox(-23.25F, -58.0F, 70.75F, 0.5F, 10.0F, 0.5F) // antenna
                .texOffs(160, 187).addBox(-22.5F, -46.0F, -50.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(166, 187).addBox(-22.5F, -46.0F, -15.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(172, 187).addBox(-22.5F, -46.0F, 19.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(178, 187).addBox(-22.5F, -46.0F, 44.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(40, 387).addBox(-24.5F, -42.0F, 27.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(63, 387).addBox(-24.5F, -42.0F, 1.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(86, 387).addBox(-24.5F, -42.0F, -25.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(155, 446).addBox(-24.5F, -34.0F, 60.0F, 0.5F, 4.0F, 3.0F) // orange_sign
                .texOffs(0, 187).addBox(22.5F, -48.0F, -72.0F, 1.5F, 48.0F, 1.5F) // corner_post
                .texOffs(321, 437).addBox(22.75F, -58.0F, -71.25F, 0.5F, 10.0F, 0.5F) // antenna
                .texOffs(8, 187).addBox(22.5F, -48.0F, 70.5F, 1.5F, 48.0F, 1.5F) // corner_post
                .texOffs(325, 437).addBox(22.75F, -58.0F, 70.75F, 0.5F, 10.0F, 0.5F) // antenna
                .texOffs(363, 196).addBox(21.5F, -46.0F, -50.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(369, 196).addBox(21.5F, -46.0F, -15.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(375, 196).addBox(21.5F, -46.0F, 19.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(298, 228).addBox(21.5F, -46.0F, 44.5F, 1.0F, 44.0F, 1.0F) // inner_rib
                .texOffs(109, 387).addBox(24.0F, -42.0F, 27.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(162, 408).addBox(24.0F, -42.0F, 1.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(185, 408).addBox(24.0F, -42.0F, -25.0F, 0.5F, 10.0F, 10.0F) // armour_square
                .texOffs(164, 446).addBox(24.0F, -34.0F, 60.0F, 0.5F, 4.0F, 3.0F) // orange_sign
                .texOffs(16, 187).addBox(-22.5F, -46.0F, -72.0F, 45.0F, 44.0F, 1.5F) // rear_wall
                .texOffs(354, 452).addBox(-22.5F, -48.0F, -72.0F, 45.0F, 2.0F, 1.5F) // rear_top_rail
                .texOffs(89, 455).addBox(-22.5F, -2.0F, -72.0F, 45.0F, 2.0F, 1.5F) // rear_sill
                .texOffs(238, 461).addBox(-22.5F, -48.0F, -70.5F, 45.0F, 1.5F, 1.5F) // rear_roof_strip
                .texOffs(111, 448).addBox(-3.0F, -34.0F, -72.5F, 6.0F, 4.0F, 0.5F) // orange_sign_rear
                .texOffs(240, 455).addBox(-22.5F, -48.0F, 70.5F, 45.0F, 2.0F, 1.5F) // front_top_rail
                .texOffs(354, 458).addBox(-22.5F, -2.0F, 70.5F, 45.0F, 2.0F, 1.5F) // front_sill
                .texOffs(448, 384).addBox(-20.0F, -26.0F, -29.5F, 3.0F, 24.0F, 7.0F) // tower_bearing
                .texOffs(470, 384).addBox(17.0F, -26.0F, -29.5F, 3.0F, 24.0F, 7.0F) // tower_bearing
                .texOffs(366, 384).addBox(-22.5F, -20.0F, 55.0F, 5.5F, 18.0F, 14.0F) // hvac_body
                .texOffs(482, 418).addBox(-22.0F, -24.0F, 57.0F, 4.5F, 4.0F, 10.0F) // hvac_top
                .texOffs(495, 450).addBox(-21.5F, -8.0F, 69.0F, 3.5F, 4.0F, 1.0F) // hvac_pipe
                .texOffs(407, 384).addBox(17.0F, -20.0F, 55.0F, 5.5F, 18.0F, 14.0F) // hvac_body
                .texOffs(482, 434).addBox(17.5F, -24.0F, 57.0F, 4.5F, 4.0F, 10.0F) // hvac_top
                .texOffs(343, 452).addBox(18.0F, -8.0F, 69.0F, 3.5F, 4.0F, 1.0F) // hvac_pipe
                , PartPose.ZERO);
        root.addOrReplaceChild("work_lamp", CubeListBuilder.create()
                .texOffs(89, 448).addBox(-3.0F, -45.5F, 64.0F, 6.0F, 1.0F, 4.0F) // work_lamp
                , PartPose.ZERO);
        PartDefinition towerAssembly = root.addOrReplaceChild("tower_assembly", CubeListBuilder.create()
                .texOffs(317, 0).addBox(-15.5F, -84.0F, 1.5F, 1.0F, 82.0F, 14.0F) // cell0_wall_x
                .texOffs(349, 0).addBox(-2.5F, -84.0F, 1.5F, 1.0F, 82.0F, 14.0F) // cell0_wall_x
                .texOffs(186, 145).addBox(-14.5F, -84.0F, 1.5F, 12.0F, 82.0F, 1.0F) // cell0_wall_z
                .texOffs(214, 145).addBox(-14.5F, -84.0F, 14.5F, 12.0F, 82.0F, 1.0F) // cell0_wall_z
                .texOffs(366, 418).addBox(-15.5F, -2.0F, 1.5F, 14.0F, 2.0F, 14.0F) // cell0_bottom
                .texOffs(381, 0).addBox(1.5F, -84.0F, 1.5F, 1.0F, 82.0F, 14.0F) // cell1_wall_x
                .texOffs(413, 0).addBox(14.5F, -84.0F, 1.5F, 1.0F, 82.0F, 14.0F) // cell1_wall_x
                .texOffs(242, 145).addBox(2.5F, -84.0F, 1.5F, 12.0F, 82.0F, 1.0F) // cell1_wall_z
                .texOffs(270, 145).addBox(2.5F, -84.0F, 14.5F, 12.0F, 82.0F, 1.0F) // cell1_wall_z
                .texOffs(424, 418).addBox(1.5F, -2.0F, 1.5F, 14.0F, 2.0F, 14.0F) // cell1_bottom
                .texOffs(445, 0).addBox(-15.5F, -84.0F, -15.5F, 1.0F, 82.0F, 14.0F) // cell2_wall_x
                .texOffs(477, 0).addBox(-2.5F, -84.0F, -15.5F, 1.0F, 82.0F, 14.0F) // cell2_wall_x
                .texOffs(476, 185).addBox(-14.5F, -84.0F, -15.5F, 12.0F, 82.0F, 1.0F) // cell2_wall_z
                .texOffs(381, 186).addBox(-14.5F, -84.0F, -2.5F, 12.0F, 82.0F, 1.0F) // cell2_wall_z
                .texOffs(288, 419).addBox(-15.5F, -2.0F, -15.5F, 14.0F, 2.0F, 14.0F) // cell2_bottom
                .texOffs(317, 98).addBox(1.5F, -84.0F, -15.5F, 1.0F, 82.0F, 14.0F) // cell3_wall_x
                .texOffs(349, 98).addBox(14.5F, -84.0F, -15.5F, 1.0F, 82.0F, 14.0F) // cell3_wall_x
                .texOffs(409, 186).addBox(2.5F, -84.0F, -15.5F, 12.0F, 82.0F, 1.0F) // cell3_wall_z
                .texOffs(437, 186).addBox(2.5F, -84.0F, -2.5F, 12.0F, 82.0F, 1.0F) // cell3_wall_z
                .texOffs(0, 429).addBox(1.5F, -2.0F, -15.5F, 14.0F, 2.0F, 14.0F) // cell3_bottom
                .texOffs(0, 457).addBox(-16.5F, -86.0F, -16.5F, 33.0F, 2.0F, 2.0F) // top_frame_x
                .texOffs(0, 448).addBox(-16.5F, -86.0F, -2.5F, 33.0F, 2.0F, 5.0F) // top_frame_x
                .texOffs(72, 461).addBox(-16.5F, -86.0F, 14.5F, 33.0F, 2.0F, 2.0F) // top_frame_x
                .texOffs(111, 432).addBox(-16.5F, -86.0F, -14.5F, 2.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(261, 437).addBox(-16.5F, -86.0F, 2.5F, 2.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(399, 436).addBox(-2.5F, -86.0F, -14.5F, 5.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(435, 436).addBox(-2.5F, -86.0F, 2.5F, 5.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(291, 437).addBox(14.5F, -86.0F, -14.5F, 2.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(194, 445).addBox(14.5F, -86.0F, 2.5F, 2.0F, 2.0F, 12.0F) // top_frame_z
                .texOffs(476, 98).addBox(-16.5F, -84.0F, -16.5F, 1.0F, 84.0F, 1.0F) // post
                .texOffs(482, 98).addBox(-16.5F, -84.0F, 15.5F, 1.0F, 84.0F, 1.0F) // post
                .texOffs(300, 349).addBox(-16.5F, -21.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(366, 349).addBox(-16.5F, -42.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(432, 349).addBox(-16.5F, -63.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(173, 446).addBox(-18.0F, -1.5F, -1.5F, 1.5F, 3.0F, 3.0F) // trunnion
                .texOffs(488, 98).addBox(15.5F, -84.0F, -16.5F, 1.0F, 84.0F, 1.0F) // post
                .texOffs(494, 98).addBox(15.5F, -84.0F, 15.5F, 1.0F, 84.0F, 1.0F) // post
                .texOffs(0, 352).addBox(15.5F, -21.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(66, 352).addBox(15.5F, -42.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(300, 384).addBox(15.5F, -63.75F, -15.5F, 1.0F, 1.5F, 31.0F) // girt
                .texOffs(78, 448).addBox(16.5F, -1.5F, -1.5F, 1.5F, 3.0F, 3.0F) // trunnion
                .texOffs(471, 450).addBox(-14.5F, -75.0F, -17.5F, 3.0F, 2.5F, 2.0F) // strut_lug_tower
                .texOffs(483, 450).addBox(11.5F, -75.0F, -17.5F, 3.0F, 2.5F, 2.0F) // strut_lug_tower
                , PartPose.offsetAndRotation(0.0F, -23.0F, -26.0F, -1.5708F, 0.0F, 0.0F));
        root.addOrReplaceChild("exhaust_pipes", CubeListBuilder.create()
                .texOffs(498, 270).addBox(-22.0F, -28.0F, -7.5F, 1.0F, 26.0F, 5.0F) // pipe_wall
                .texOffs(498, 303).addBox(-18.0F, -28.0F, -7.5F, 1.0F, 26.0F, 5.0F) // pipe_wall
                .texOffs(498, 369).addBox(-21.0F, -28.0F, -7.5F, 3.0F, 26.0F, 1.0F) // pipe_wall
                .texOffs(132, 385).addBox(-21.0F, -28.0F, -3.5F, 3.0F, 26.0F, 1.0F) // pipe_wall
                .texOffs(335, 459).addBox(-22.5F, -28.5F, -8.0F, 6.0F, 1.0F, 0.5F) // pipe_lip
                .texOffs(498, 336).addBox(17.0F, -28.0F, -7.5F, 1.0F, 26.0F, 5.0F) // pipe_wall
                .texOffs(132, 352).addBox(21.0F, -28.0F, -7.5F, 1.0F, 26.0F, 5.0F) // pipe_wall
                .texOffs(142, 386).addBox(18.0F, -28.0F, -7.5F, 3.0F, 26.0F, 1.0F) // pipe_wall
                .texOffs(152, 386).addBox(18.0F, -28.0F, -3.5F, 3.0F, 26.0F, 1.0F) // pipe_wall
                .texOffs(144, 461).addBox(16.5F, -28.5F, -8.0F, 6.0F, 1.0F, 0.5F) // pipe_lip
                , PartPose.ZERO);
        PartDefinition roofGroup = root.addOrReplaceChild("roof_group", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition roofLid = roofGroup.addOrReplaceChild("roof_lid", CubeListBuilder.create()
                .texOffs(449, 452).addBox(-14.5F, 1.5F, 80.5F, 3.0F, 1.0F, 3.0F) // strut_lug_lid
                .texOffs(224, 456).addBox(11.5F, 1.5F, 80.5F, 3.0F, 1.0F, 3.0F) // strut_lug_lid
                , PartPose.offset(0.0F, -47.0F, -69.0F));
        PartDefinition roofStruts = roofGroup.addOrReplaceChild("roof_struts", CubeListBuilder.create(), PartPose.ZERO);
        roofGroup.addOrReplaceChild("hydraulics_group", CubeListBuilder.create()
                .texOffs(126, 448).addBox(-20.0F, -48.5F, -70.0F, 4.0F, 3.0F, 2.0F) // lid_hinge
                .texOffs(329, 448).addBox(16.0F, -48.5F, -70.0F, 4.0F, 3.0F, 2.0F) // lid_hinge
                .texOffs(246, 386).addBox(-11.0F, -6.0F, -66.0F, 3.0F, 4.0F, 16.0F) // hyd_cylinder
                .texOffs(240, 445).addBox(-10.5F, -5.5F, -50.0F, 2.0F, 3.0F, 4.0F) // hyd_rod
                .texOffs(329, 437).addBox(-16.0F, -7.0F, -56.0F, 3.0F, 5.0F, 4.0F) // hyd_valve
                .texOffs(0, 387).addBox(8.0F, -6.0F, -66.0F, 3.0F, 4.0F, 16.0F) // hyd_cylinder
                .texOffs(141, 446).addBox(8.5F, -5.5F, -50.0F, 2.0F, 3.0F, 4.0F) // hyd_rod
                .texOffs(224, 445).addBox(13.0F, -7.0F, -56.0F, 3.0F, 5.0F, 4.0F) // hyd_valve
                .texOffs(0, 409).addBox(-6.0F, -10.0F, -68.0F, 12.0F, 8.0F, 10.0F) // hyd_pump
                .texOffs(449, 458).addBox(-15.0F, -3.0F, -55.0F, 30.0F, 1.0F, 1.0F) // hyd_pipe_x
                .texOffs(109, 414).addBox(-0.5F, -3.5F, -58.0F, 1.0F, 1.5F, 14.0F) // hyd_pipe_z
                , PartPose.ZERO);
        container.addOrReplaceChild("side_wall_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-24.0F, -70.5F, 2.0F, 1.5F, 141.0F, 44.0F) // side_wall_l
                .texOffs(281, 0).addBox(-24.0F, -70.5F, 46.0F, 1.5F, 141.0F, 2.0F) // top_rail_l
                .texOffs(290, 0).addBox(-24.0F, -70.5F, 0.0F, 1.5F, 141.0F, 2.0F) // bottom_rail_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        container.addOrReplaceChild("armour_diamond_l0", CubeListBuilder.create()
                .texOffs(492, 398).addBox(-24.5F, -4.5F, -4.5F, 0.5F, 9.0F, 9.0F) // armour_diamond_l0
                , PartPose.offsetAndRotation(0.0F, -19.0F, 20.0F, 0.7854F, 0.0F, 0.0F));
        container.addOrReplaceChild("armour_diamond_l1", CubeListBuilder.create()
                .texOffs(46, 409).addBox(-24.5F, -4.5F, -4.5F, 0.5F, 9.0F, 9.0F) // armour_diamond_l1
                , PartPose.offsetAndRotation(0.0F, -19.0F, -7.0F, 0.7854F, 0.0F, 0.0F));
        container.addOrReplaceChild("side_wall_r", CubeListBuilder.create()
                .texOffs(93, 0).addBox(22.5F, -70.5F, 2.0F, 1.5F, 141.0F, 44.0F) // side_wall_r
                .texOffs(299, 0).addBox(22.5F, -70.5F, 46.0F, 1.5F, 141.0F, 2.0F) // top_rail_r
                .texOffs(308, 0).addBox(22.5F, -70.5F, 0.0F, 1.5F, 141.0F, 2.0F) // bottom_rail_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        container.addOrReplaceChild("armour_diamond_r0", CubeListBuilder.create()
                .texOffs(67, 409).addBox(24.0F, -4.5F, -4.5F, 0.5F, 9.0F, 9.0F) // armour_diamond_r0
                , PartPose.offsetAndRotation(0.0F, -19.0F, 20.0F, 0.7854F, 0.0F, 0.0F));
        container.addOrReplaceChild("armour_diamond_r1", CubeListBuilder.create()
                .texOffs(88, 409).addBox(24.0F, -4.5F, -4.5F, 0.5F, 9.0F, 9.0F) // armour_diamond_r1
                , PartPose.offsetAndRotation(0.0F, -19.0F, -7.0F, 0.7854F, 0.0F, 0.0F));
        container.addOrReplaceChild("floor", CubeListBuilder.create()
                .texOffs(186, 0).addBox(-22.5F, -70.5F, 0.5F, 45.0F, 141.0F, 1.5F) // floor
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        container.addOrReplaceChild("door_left", CubeListBuilder.create()
                .texOffs(111, 187).addBox(0.0F, -46.0F, -1.0F, 22.5F, 44.0F, 1.0F) // door_left
                .texOffs(304, 228).addBox(4.5F, -45.0F, 0.0F, 1.0F, 42.0F, 0.5F) // door_left_lockbar
                .texOffs(309, 228).addBox(14.5F, -45.0F, 0.0F, 1.0F, 42.0F, 0.5F) // door_left_lockbar
                .texOffs(254, 445).addBox(9.0F, -26.0F, 0.0F, 1.0F, 4.0F, 1.0F) // door_left_handle
                , PartPose.offset(-22.5F, 0.0F, 72.0F));
        container.addOrReplaceChild("door_right", CubeListBuilder.create()
                .texOffs(314, 196).addBox(-22.5F, -46.0F, -1.0F, 22.5F, 44.0F, 1.0F) // door_right
                .texOffs(184, 230).addBox(-5.5F, -45.0F, 0.0F, 1.0F, 42.0F, 0.5F) // door_right_lockbar
                .texOffs(189, 230).addBox(-15.5F, -45.0F, 0.0F, 1.0F, 42.0F, 0.5F) // door_right_lockbar
                .texOffs(184, 446).addBox(-10.0F, -26.0F, 0.0F, 1.0F, 4.0F, 1.0F) // door_right_handle
                , PartPose.offset(22.5F, 0.0F, 72.0F));
        towerAssembly.addOrReplaceChild("cell_hatch_0", CubeListBuilder.create()
                .texOffs(208, 429).addBox(-6.5F, -1.0F, -12.5F, 13.0F, 1.0F, 12.5F) // cell_hatch_0
                , PartPose.offset(-8.5F, -86.0F, 14.5F));
        towerAssembly.addOrReplaceChild("cell_hatch_1", CubeListBuilder.create()
                .texOffs(141, 430).addBox(-6.5F, -1.0F, -12.5F, 13.0F, 1.0F, 12.5F) // cell_hatch_1
                , PartPose.offset(8.5F, -86.0F, 14.5F));
        towerAssembly.addOrReplaceChild("cell_hatch_2", CubeListBuilder.create()
                .texOffs(58, 432).addBox(-6.5F, -1.0F, 0.0F, 13.0F, 1.0F, 12.5F) // cell_hatch_2
                , PartPose.offset(-8.5F, -86.0F, -14.5F));
        towerAssembly.addOrReplaceChild("cell_hatch_3", CubeListBuilder.create()
                .texOffs(346, 436).addBox(-6.5F, -1.0F, 0.0F, 13.0F, 1.0F, 12.5F) // cell_hatch_3
                , PartPose.offset(8.5F, -86.0F, -14.5F));
        towerAssembly.addOrReplaceChild("brace_l0_a", CubeListBuilder.create()
                .texOffs(194, 230).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l0_a
                , PartPose.offsetAndRotation(-16.0F, -0.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l0_b", CubeListBuilder.create()
                .texOffs(16, 235).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l0_b
                , PartPose.offsetAndRotation(-16.0F, -0.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l1_a", CubeListBuilder.create()
                .texOffs(91, 235).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l1_a
                , PartPose.offsetAndRotation(-16.0F, -21.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l1_b", CubeListBuilder.create()
                .texOffs(194, 269).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l1_b
                , PartPose.offsetAndRotation(-16.0F, -21.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l2_a", CubeListBuilder.create()
                .texOffs(314, 271).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l2_a
                , PartPose.offsetAndRotation(-16.0F, -42.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l2_b", CubeListBuilder.create()
                .texOffs(389, 271).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l2_b
                , PartPose.offsetAndRotation(-16.0F, -42.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l3_a", CubeListBuilder.create()
                .texOffs(0, 274).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l3_a
                , PartPose.offsetAndRotation(-16.0F, -63.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_l3_b", CubeListBuilder.create()
                .texOffs(75, 274).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_l3_b
                , PartPose.offsetAndRotation(-16.0F, -63.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r0_a", CubeListBuilder.create()
                .texOffs(150, 308).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r0_a
                , PartPose.offsetAndRotation(16.0F, -0.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r0_b", CubeListBuilder.create()
                .texOffs(225, 308).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r0_b
                , PartPose.offsetAndRotation(16.0F, -0.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r1_a", CubeListBuilder.create()
                .texOffs(300, 310).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r1_a
                , PartPose.offsetAndRotation(16.0F, -21.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r1_b", CubeListBuilder.create()
                .texOffs(375, 310).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r1_b
                , PartPose.offsetAndRotation(16.0F, -21.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r2_a", CubeListBuilder.create()
                .texOffs(0, 313).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r2_a
                , PartPose.offsetAndRotation(16.0F, -42.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r2_b", CubeListBuilder.create()
                .texOffs(75, 313).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r2_b
                , PartPose.offsetAndRotation(16.0F, -42.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r3_a", CubeListBuilder.create()
                .texOffs(150, 347).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r3_a
                , PartPose.offsetAndRotation(16.0F, -63.75F, -15.0F, 0.5764F, 0.0F, 0.0F));
        towerAssembly.addOrReplaceChild("brace_r3_b", CubeListBuilder.create()
                .texOffs(225, 347).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 35.5F) // brace_r3_b
                , PartPose.offsetAndRotation(16.0F, -63.75F, 15.0F, 0.5764F, 3.1416F, 0.0F));
        roofLid.addOrReplaceChild("roof_lid_plate", CubeListBuilder.create()
                .texOffs(381, 98).addBox(-22.5F, 0.0F, -0.5F, 45.0F, 84.0F, 1.5F) // roof_lid
                .texOffs(504, 98).addBox(-14.0F, 2.0F, -1.5F, 2.0F, 80.0F, 1.0F) // lid_stiffener
                .texOffs(298, 145).addBox(-1.0F, 2.0F, -1.5F, 2.0F, 80.0F, 1.0F) // lid_stiffener
                .texOffs(306, 145).addBox(12.0F, 2.0F, -1.5F, 2.0F, 80.0F, 1.0F) // lid_stiffener
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        roofStruts.addOrReplaceChild("strut_tube_l", CubeListBuilder.create()
                .texOffs(162, 386).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 18.0F) // strut_tube_l
                , PartPose.offsetAndRotation(-13.0F, -39.5F, 47.7F, 2.9564F, 0.0F, 0.0F));
        roofStruts.addOrReplaceChild("strut_rod_l", CubeListBuilder.create()
                .texOffs(208, 408).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 18.0F) // strut_rod_l
                , PartPose.offsetAndRotation(-13.0F, -46.0F, 13.0F, -0.1852F, 0.0F, 0.0F));
        roofStruts.addOrReplaceChild("strut_tube_r", CubeListBuilder.create()
                .texOffs(204, 386).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 18.0F) // strut_tube_r
                , PartPose.offsetAndRotation(13.0F, -39.5F, 47.7F, 2.9564F, 0.0F, 0.0F));
        roofStruts.addOrReplaceChild("strut_rod_r", CubeListBuilder.create()
                .texOffs(248, 408).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 18.0F) // strut_rod_r
                , PartPose.offsetAndRotation(13.0F, -46.0F, 13.0F, -0.1852F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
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
        this.exhaustPipes.y = -PIPE_RISE_PX * tower;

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

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        // everything except the work lamp; the lamp is drawn by renderEmissiveLamp at full brightness
        boolean lamp = this.workLamp.visible;
        this.workLamp.visible = false;
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
        this.workLamp.visible = lamp;
    }

    public ModelPart root() {
        return this.root;
    }

    /** The work lamp alone at full brightness (use an emissive / eyes render type). */
    public void renderEmissiveLamp(PoseStack poseStack, VertexConsumer vc, int packedOverlay) {
        if (this.workLamp.visible) {
            this.workLamp.render(poseStack, vc, FULL_BRIGHT, packedOverlay);
        }
    }
}
