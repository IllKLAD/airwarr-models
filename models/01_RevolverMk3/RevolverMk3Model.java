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
 * Oerlikon Revolver Gun Mk3: 35 mm air defence turret on a 3x3 platform.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 146 cubes in 36 parts.
 * Texture: revolver_mk3.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_revolver_mk3_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class RevolverMk3Model {
    public static final String TEXTURE_FILE = "revolver_mk3.png";

    private final ModelPart root;
    private final ModelPart platform;
    private final ModelPart turret;
    private final ModelPart turretBody;
    private final ModelPart cannonPivot;
    private final ModelPart recoilGroup;
    private final ModelPart radarMount;
    private final ModelPart radarHead;

    public RevolverMk3Model(ModelPart root) {
        this.root = root;
        this.platform = root.getChild("platform");
        this.turret = root.getChild("turret");
        this.turretBody = root.getChild("turret").getChild("turret_body");
        this.cannonPivot = root.getChild("turret").getChild("cannon_pivot");
        this.recoilGroup = root.getChild("turret").getChild("cannon_pivot").getChild("recoil_group");
        this.radarMount = root.getChild("turret").getChild("radar_mount");
        this.radarHead = root.getChild("turret").getChild("radar_mount").getChild("radar_head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("platform", CubeListBuilder.create()
                .texOffs(398, 218).addBox(-23.5F, -1.0F, -23.5F, 6.0F, 1.0F, 6.0F) // foot_pad
                .texOffs(226, 229).addBox(-22.5F, -3.0F, -22.5F, 4.0F, 2.0F, 4.0F) // foot_post
                .texOffs(0, 168).addBox(-24.0F, -13.0F, -24.0F, 7.0F, 10.0F, 7.0F) // brass_corner
                .texOffs(424, 218).addBox(-23.5F, -1.0F, 17.5F, 6.0F, 1.0F, 6.0F) // foot_pad
                .texOffs(244, 229).addBox(-22.5F, -3.0F, 18.5F, 4.0F, 2.0F, 4.0F) // foot_post
                .texOffs(30, 168).addBox(-24.0F, -13.0F, 17.0F, 7.0F, 10.0F, 7.0F) // brass_corner
                .texOffs(450, 218).addBox(17.5F, -1.0F, -23.5F, 6.0F, 1.0F, 6.0F) // foot_pad
                .texOffs(262, 229).addBox(18.5F, -3.0F, -22.5F, 4.0F, 2.0F, 4.0F) // foot_post
                .texOffs(60, 168).addBox(17.0F, -13.0F, -24.0F, 7.0F, 10.0F, 7.0F) // brass_corner
                .texOffs(476, 218).addBox(17.5F, -1.0F, 17.5F, 6.0F, 1.0F, 6.0F) // foot_pad
                .texOffs(280, 229).addBox(18.5F, -3.0F, 18.5F, 4.0F, 2.0F, 4.0F) // foot_post
                .texOffs(90, 168).addBox(17.0F, -13.0F, 17.0F, 7.0F, 10.0F, 7.0F) // brass_corner
                .texOffs(186, 0).addBox(-22.5F, -5.5F, -22.5F, 45.0F, 2.0F, 45.0F) // base_frame
                .texOffs(0, 0).addBox(-23.0F, -11.5F, -23.0F, 46.0F, 6.0F, 46.0F) // platform_slab
                .texOffs(84, 229).addBox(-16.5F, -11.0F, 23.0F, 10.5F, 5.0F, 0.5F) // drawer_f
                .texOffs(180, 229).addBox(-5.0F, -11.0F, 23.0F, 10.0F, 5.0F, 0.5F) // drawer_f
                .texOffs(108, 229).addBox(6.0F, -11.0F, 23.0F, 10.5F, 5.0F, 0.5F) // drawer_f
                .texOffs(132, 229).addBox(-16.5F, -11.0F, -23.5F, 10.5F, 5.0F, 0.5F) // drawer_b
                .texOffs(203, 229).addBox(-5.0F, -11.0F, -23.5F, 10.0F, 5.0F, 0.5F) // drawer_b
                .texOffs(156, 229).addBox(6.0F, -11.0F, -23.5F, 10.5F, 5.0F, 0.5F) // drawer_b
                .texOffs(120, 168).addBox(-23.5F, -11.0F, -16.5F, 0.5F, 5.0F, 10.5F) // drawer_w
                .texOffs(162, 187).addBox(-23.5F, -11.0F, -5.0F, 0.5F, 5.0F, 10.0F) // drawer_w
                .texOffs(144, 168).addBox(-23.5F, -11.0F, 6.0F, 0.5F, 5.0F, 10.5F) // drawer_w
                .texOffs(168, 168).addBox(23.0F, -11.0F, -16.5F, 0.5F, 5.0F, 10.5F) // drawer_e
                .texOffs(185, 187).addBox(23.0F, -11.0F, -5.0F, 0.5F, 5.0F, 10.0F) // drawer_e
                .texOffs(192, 168).addBox(23.0F, -11.0F, 6.0F, 0.5F, 5.0F, 10.5F) // drawer_e
                .texOffs(0, 54).addBox(-22.0F, -12.0F, -22.0F, 44.0F, 0.5F, 44.0F) // deck_plate
                .texOffs(0, 142).addBox(-11.0F, -13.5F, -11.0F, 22.0F, 1.5F, 22.0F) // bearing_core
                .texOffs(363, 204).addBox(-13.5F, -13.0F, -5.0F, 2.5F, 1.0F, 10.0F) // bearing_tab_x
                .texOffs(24, 238).addBox(-5.0F, -13.0F, -13.5F, 10.0F, 1.0F, 2.5F) // bearing_tab_z
                .texOffs(390, 204).addBox(11.0F, -13.0F, -5.0F, 2.5F, 1.0F, 10.0F) // bearing_tab_x
                .texOffs(51, 238).addBox(-5.0F, -13.0F, 11.0F, 10.0F, 1.0F, 2.5F) // bearing_tab_z
                .texOffs(431, 229).addBox(15.0F, -13.0F, 10.0F, 4.0F, 1.0F, 4.0F) // deck_box
                .texOffs(411, 229).addBox(-19.0F, -12.5F, 14.0F, 5.0F, 0.5F, 4.0F) // deck_sign
                , PartPose.ZERO);
        PartDefinition turret = root.addOrReplaceChild("turret", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition turretBody = turret.addOrReplaceChild("turret_body", CubeListBuilder.create()
                .texOffs(90, 142).addBox(-11.0F, -15.0F, -11.0F, 22.0F, 1.5F, 22.0F) // turret_ring
                .texOffs(417, 204).addBox(-12.5F, -14.5F, -5.0F, 1.5F, 1.0F, 10.0F) // turret_ring_tab_x
                .texOffs(223, 238).addBox(-5.0F, -14.5F, -12.5F, 10.0F, 1.0F, 1.5F) // turret_ring_tab_z
                .texOffs(442, 204).addBox(11.0F, -14.5F, -5.0F, 1.5F, 1.0F, 10.0F) // turret_ring_tab_x
                .texOffs(248, 238).addBox(-5.0F, -14.5F, 11.0F, 10.0F, 1.0F, 1.5F) // turret_ring_tab_z
                .texOffs(180, 142).addBox(-6.0F, -16.0F, -11.0F, 12.0F, 1.0F, 22.0F) // slot_floor
                .texOffs(30, 218).addBox(-6.0F, -31.0F, -14.0F, 12.0F, 7.5F, 1.5F) // slot_rear_wall
                .texOffs(48, 229).addBox(-7.0F, -28.0F, -1.5F, 14.0F, 3.0F, 3.0F) // trunnion_axle
                .texOffs(384, 54).addBox(-21.0F, -32.0F, -11.0F, 15.0F, 17.0F, 22.0F) // half_core_L
                .texOffs(284, 101).addBox(-21.5F, -27.0F, -10.0F, 0.5F, 9.5F, 20.0F) // label_L
                .texOffs(98, 218).addBox(-21.5F, -31.0F, -9.0F, 0.5F, 3.0F, 6.0F) // vent_L
                .texOffs(113, 218).addBox(-21.5F, -31.0F, 3.0F, 0.5F, 3.0F, 6.0F) // vent_L
                .texOffs(26, 229).addBox(-21.5F, -31.0F, -2.0F, 0.5F, 3.0F, 4.0F) // sign_L
                .texOffs(316, 229).addBox(-22.0F, -16.5F, -8.5F, 1.0F, 1.0F, 5.0F) // handle_L
                .texOffs(330, 229).addBox(-22.0F, -16.5F, 3.5F, 1.0F, 1.0F, 5.0F) // handle_L
                .texOffs(208, 187).addBox(-20.25F, -28.5F, 11.0F, 13.5F, 10.0F, 3.0F) // fill_a_front_L
                .texOffs(178, 218).addBox(-20.25F, -26.0F, 14.0F, 13.5F, 5.0F, 2.5F) // fill_b_front_L
                .texOffs(243, 187).addBox(-20.25F, -28.5F, -14.0F, 13.5F, 10.0F, 3.0F) // fill_a_back_L
                .texOffs(212, 218).addBox(-20.25F, -26.0F, -16.5F, 13.5F, 5.0F, 2.5F) // fill_b_back_L
                .texOffs(0, 101).addBox(6.0F, -32.0F, -11.0F, 15.0F, 17.0F, 22.0F) // half_core_R
                .texOffs(327, 101).addBox(21.0F, -27.0F, -10.0F, 0.5F, 9.5F, 20.0F) // label_R
                .texOffs(128, 218).addBox(21.0F, -31.0F, -9.0F, 0.5F, 3.0F, 6.0F) // vent_R
                .texOffs(143, 218).addBox(21.0F, -31.0F, 3.0F, 0.5F, 3.0F, 6.0F) // vent_R
                .texOffs(37, 229).addBox(21.0F, -31.0F, -2.0F, 0.5F, 3.0F, 4.0F) // sign_R
                .texOffs(344, 229).addBox(21.0F, -16.5F, -8.5F, 1.0F, 1.0F, 5.0F) // handle_R
                .texOffs(358, 229).addBox(21.0F, -16.5F, 3.5F, 1.0F, 1.0F, 5.0F) // handle_R
                .texOffs(278, 187).addBox(6.75F, -28.5F, 11.0F, 13.5F, 10.0F, 3.0F) // fill_a_front_R
                .texOffs(246, 218).addBox(6.75F, -26.0F, 14.0F, 13.5F, 5.0F, 2.5F) // fill_b_front_R
                .texOffs(313, 187).addBox(6.75F, -28.5F, -14.0F, 13.5F, 10.0F, 3.0F) // fill_a_back_R
                .texOffs(280, 218).addBox(6.75F, -26.0F, -16.5F, 13.5F, 5.0F, 2.5F) // fill_b_back_R
                .texOffs(325, 204).addBox(-18.0F, -32.5F, -8.0F, 8.0F, 0.5F, 10.0F) // roof_hatch
                .texOffs(134, 238).addBox(-18.5F, -33.5F, -9.5F, 2.0F, 2.0F, 2.0F) // antenna_base
                .texOffs(467, 204).addBox(-17.75F, -43.5F, -8.75F, 0.5F, 10.0F, 0.5F) // antenna_whip
                , PartPose.ZERO);
        PartDefinition cannonPivot = turret.addOrReplaceChild("cannon_pivot", CubeListBuilder.create()
                .texOffs(370, 101).addBox(-5.0F, -6.0F, -10.0F, 10.0F, 10.0F, 18.0F) // receiver
                .texOffs(376, 187).addBox(-3.5F, -8.0F, -7.0F, 7.0F, 2.0F, 10.0F) // feeder_housing
                .texOffs(314, 218).addBox(-6.0F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F) // trunnion_L
                .texOffs(326, 218).addBox(5.0F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F) // trunnion_R
                , PartPose.offset(0.0F, -26.4F, 0.0F));
        PartDefinition recoilGroup = cannonPivot.addOrReplaceChild("recoil_group", CubeListBuilder.create()
                .texOffs(368, 0).addBox(-4.5F, -3.5F, 8.0F, 9.0F, 5.0F, 42.0F) // shroud_core
                .texOffs(250, 142).addBox(-4.0F, -4.5F, 8.0F, 8.0F, 1.0F, 22.0F) // shroud_fill_top
                .texOffs(312, 142).addBox(-4.0F, 1.5F, 8.0F, 8.0F, 1.0F, 22.0F) // shroud_fill_bottom
                .texOffs(458, 142).addBox(-1.25F, -2.0F, 46.0F, 2.5F, 2.5F, 15.0F) // barrel
                .texOffs(465, 229).addBox(-2.25F, -3.0F, 52.5F, 4.5F, 4.5F, 0.5F) // coil_ring_rear
                .texOffs(79, 218).addBox(-2.0F, -2.75F, 53.0F, 4.0F, 4.0F, 4.5F) // ahead_coil
                .texOffs(477, 229).addBox(-2.25F, -3.0F, 57.5F, 4.5F, 4.5F, 0.5F) // coil_ring_front
                .texOffs(412, 187).addBox(-2.0F, -2.75F, 61.0F, 4.0F, 4.0F, 8.0F) // muzzle_brake
                .texOffs(374, 142).addBox(-3.5F, 4.0F, -8.0F, 2.0F, 2.0F, 18.0F) // recoil_cylinder
                .texOffs(489, 229).addBox(-3.0F, 4.5F, 10.0F, 1.0F, 1.0F, 4.0F) // piston_rod
                .texOffs(416, 142).addBox(1.5F, 4.0F, -8.0F, 2.0F, 2.0F, 18.0F) // recoil_cylinder
                .texOffs(501, 229).addBox(2.0F, 4.5F, 10.0F, 1.0F, 1.0F, 4.0F) // piston_rod
                .texOffs(390, 229).addBox(-4.0F, 3.0F, 14.0F, 8.0F, 3.0F, 1.5F) // cylinder_lug
                , PartPose.ZERO);
        PartDefinition radarMount = turret.addOrReplaceChild("radar_mount", CubeListBuilder.create()
                .texOffs(0, 218).addBox(9.5F, -34.0F, -9.5F, 7.0F, 2.0F, 7.0F) // radar_pedestal
                .texOffs(298, 229).addBox(11.0F, -35.5F, -8.0F, 4.0F, 1.5F, 4.0F) // radar_collar
                , PartPose.ZERO);
        radarMount.addOrReplaceChild("radar_head", CubeListBuilder.create()
                .texOffs(0, 229).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 1.0F, 6.0F) // turntable
                .texOffs(471, 204).addBox(-1.5F, -7.5F, -1.5F, 3.0F, 6.5F, 3.0F) // column
                .texOffs(116, 238).addBox(-3.0F, -9.0F, -3.5F, 6.0F, 1.5F, 2.0F) // fork_base
                .texOffs(372, 229).addBox(-3.0F, -13.0F, -3.5F, 1.5F, 4.0F, 2.0F) // fork_prong
                .texOffs(381, 229).addBox(1.5F, -13.0F, -3.5F, 1.5F, 4.0F, 2.0F) // fork_prong
                .texOffs(189, 238).addBox(-8.0F, -12.25F, -3.25F, 14.5F, 1.5F, 1.5F) // elevation_axle
                .texOffs(0, 238).addBox(-11.0F, -13.0F, -3.5F, 3.0F, 3.0F, 2.0F) // dish_hub
                .texOffs(59, 218).addBox(-13.5F, -15.5F, -1.5F, 8.0F, 8.0F, 1.0F) // dish_bowl
                .texOffs(78, 238).addBox(-12.5F, -17.0F, -1.5F, 6.0F, 1.5F, 2.5F) // dish_rim
                .texOffs(97, 238).addBox(-12.5F, -7.5F, -1.5F, 6.0F, 1.5F, 2.5F) // dish_rim
                .texOffs(158, 218).addBox(-15.0F, -14.5F, -1.5F, 1.5F, 6.0F, 2.5F) // dish_rim
                .texOffs(168, 218).addBox(-5.5F, -14.5F, -1.5F, 1.5F, 6.0F, 2.5F) // dish_rim
                .texOffs(144, 238).addBox(-14.0F, -16.0F, -1.0F, 1.5F, 1.5F, 2.0F) // dish_corner
                .texOffs(153, 238).addBox(-6.5F, -16.0F, -1.0F, 1.5F, 1.5F, 2.0F) // dish_corner
                .texOffs(162, 238).addBox(-14.0F, -8.5F, -1.0F, 1.5F, 1.5F, 2.0F) // dish_corner
                .texOffs(171, 238).addBox(-6.5F, -8.5F, -1.0F, 1.5F, 1.5F, 2.0F) // dish_corner
                .texOffs(12, 238).addBox(-10.25F, -12.25F, -0.5F, 1.5F, 1.5F, 3.5F) // feed_horn
                .texOffs(348, 187).addBox(6.0F, -14.5F, -4.0F, 6.0F, 6.0F, 7.0F) // eo_ir_box
                .texOffs(180, 238).addBox(7.0F, -13.5F, 3.0F, 3.0F, 3.0F, 0.5F) // eo_lens_main
                .texOffs(273, 238).addBox(10.5F, -13.5F, 3.0F, 1.0F, 1.0F, 0.5F) // eo_lens_ir
                .texOffs(449, 229).addBox(7.5F, -15.5F, -2.5F, 3.0F, 1.0F, 4.0F) // eo_top_rail
                , PartPose.offset(13.0F, -35.5F, -6.0F));
        turretBody.addOrReplaceChild("front_upper_L", CubeListBuilder.create()
                .texOffs(216, 168).addBox(-20.75F, 0.0F, 0.0F, 14.5F, 2.5F, 12.0F) // front_upper_L
                , PartPose.offsetAndRotation(0.0F, -32.0F, 11.0F, -0.8157F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("front_lower_L", CubeListBuilder.create()
                .texOffs(436, 168).addBox(-20.5F, -2.5F, 0.0F, 14.0F, 2.5F, 12.0F) // front_lower_L
                , PartPose.offsetAndRotation(0.0F, -15.0F, 11.0F, 0.8157F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("back_upper_L", CubeListBuilder.create()
                .texOffs(271, 168).addBox(-20.75F, -2.5F, 0.0F, 14.5F, 2.5F, 12.0F) // back_upper_L
                , PartPose.offsetAndRotation(0.0F, -32.0F, -11.0F, -2.3259F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("back_lower_L", CubeListBuilder.create()
                .texOffs(0, 187).addBox(-20.5F, 0.0F, 0.0F, 14.0F, 2.5F, 12.0F) // back_lower_L
                , PartPose.offsetAndRotation(0.0F, -15.0F, -11.0F, 2.3259F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("front_upper_R", CubeListBuilder.create()
                .texOffs(326, 168).addBox(6.25F, 0.0F, 0.0F, 14.5F, 2.5F, 12.0F) // front_upper_R
                , PartPose.offsetAndRotation(0.0F, -32.0F, 11.0F, -0.8157F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("front_lower_R", CubeListBuilder.create()
                .texOffs(54, 187).addBox(6.5F, -2.5F, 0.0F, 14.0F, 2.5F, 12.0F) // front_lower_R
                , PartPose.offsetAndRotation(0.0F, -15.0F, 11.0F, 0.8157F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("back_upper_R", CubeListBuilder.create()
                .texOffs(381, 168).addBox(6.25F, -2.5F, 0.0F, 14.5F, 2.5F, 12.0F) // back_upper_R
                , PartPose.offsetAndRotation(0.0F, -32.0F, -11.0F, -2.3259F, 0.0F, 0.0F));
        turretBody.addOrReplaceChild("back_lower_R", CubeListBuilder.create()
                .texOffs(108, 187).addBox(6.5F, 0.0F, 0.0F, 14.0F, 2.5F, 12.0F) // back_lower_R
                , PartPose.offsetAndRotation(0.0F, -15.0F, -11.0F, 2.3259F, 0.0F, 0.0F));
        recoilGroup.addOrReplaceChild("shroud_top", CubeListBuilder.create()
                .texOffs(178, 54).addBox(-4.25F, 0.0F, 0.0F, 8.5F, 1.5F, 42.0F) // shroud_top
                , PartPose.offsetAndRotation(0.0F, -6.0F, 8.0F, -0.0595F, 0.0F, 0.0F));
        recoilGroup.addOrReplaceChild("shroud_bottom", CubeListBuilder.create()
                .texOffs(281, 54).addBox(-4.25F, -1.5F, 0.0F, 8.5F, 1.5F, 42.0F) // shroud_bottom
                , PartPose.offsetAndRotation(0.0F, 4.0F, 8.0F, 0.0595F, 0.0F, 0.0F));
        PartDefinition truss = recoilGroup.addOrReplaceChild("truss", CubeListBuilder.create()
                .texOffs(148, 101).addBox(-3.75F, -0.5F, 0.0F, 1.0F, 1.0F, 32.0F) // chord_L
                .texOffs(216, 101).addBox(2.75F, -0.5F, 0.0F, 1.0F, 1.0F, 32.0F) // chord_R
                .texOffs(76, 101).addBox(-0.75F, 5.5F, -0.75F, 1.5F, 1.5F, 33.5F) // chord_bottom
                , PartPose.offsetAndRotation(0.0F, 3.5238F, 16.0F, 0.0595F, 0.0F, 0.0F));
        PartDefinition trussR = truss.addOrReplaceChild("truss_r", CubeListBuilder.create()
                .texOffs(344, 218).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 7.0F, 1.0F) // post_r0
                .texOffs(350, 218).addBox(-0.5F, 0.0F, 7.5F, 1.0F, 7.0F, 1.0F) // post_r1
                .texOffs(356, 218).addBox(-0.5F, 0.0F, 15.5F, 1.0F, 7.0F, 1.0F) // post_r2
                .texOffs(362, 218).addBox(-0.5F, 0.0F, 23.5F, 1.0F, 7.0F, 1.0F) // post_r3
                .texOffs(368, 218).addBox(-0.5F, 0.0F, 31.5F, 1.0F, 7.0F, 1.0F) // post_r4
                , PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5105F));
        trussR.addOrReplaceChild("truss_r_da0", CubeListBuilder.create()
                .texOffs(438, 187).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7188F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_db0", CubeListBuilder.create()
                .texOffs(463, 187).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -2.4228F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_da1", CubeListBuilder.create()
                .texOffs(488, 187).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -0.7188F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_db1", CubeListBuilder.create()
                .texOffs(0, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, -2.4228F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_da2", CubeListBuilder.create()
                .texOffs(25, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, -0.7188F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_db2", CubeListBuilder.create()
                .texOffs(50, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 24.0F, -2.4228F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_da3", CubeListBuilder.create()
                .texOffs(75, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 24.0F, -0.7188F, 0.0F, 0.0F));
        trussR.addOrReplaceChild("truss_r_db3", CubeListBuilder.create()
                .texOffs(100, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 32.0F, -2.4228F, 0.0F, 0.0F));
        PartDefinition trussL = truss.addOrReplaceChild("truss_l", CubeListBuilder.create()
                .texOffs(374, 218).addBox(-0.5F, 0.0F, -0.45F, 1.0F, 7.0F, 1.0F) // post_l0
                .texOffs(338, 218).addBox(-0.5F, 0.0F, 7.55F, 1.0F, 7.0F, 1.0F) // post_l1
                .texOffs(380, 218).addBox(-0.5F, 0.0F, 15.55F, 1.0F, 7.0F, 1.0F) // post_l2
                .texOffs(386, 218).addBox(-0.5F, 0.0F, 23.55F, 1.0F, 7.0F, 1.0F) // post_l3
                .texOffs(392, 218).addBox(-0.5F, 0.0F, 31.55F, 1.0F, 7.0F, 1.0F) // post_l4
                , PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5105F));
        trussL.addOrReplaceChild("truss_l_da0", CubeListBuilder.create()
                .texOffs(125, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7188F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_db0", CubeListBuilder.create()
                .texOffs(150, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -2.4228F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_da1", CubeListBuilder.create()
                .texOffs(175, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -0.7188F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_db1", CubeListBuilder.create()
                .texOffs(200, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, -2.4228F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_da2", CubeListBuilder.create()
                .texOffs(225, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 16.0F, -0.7188F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_db2", CubeListBuilder.create()
                .texOffs(250, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 24.0F, -2.4228F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_da3", CubeListBuilder.create()
                .texOffs(275, 204).addBox(-0.6F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 24.0F, -0.7188F, 0.0F, 0.0F));
        trussL.addOrReplaceChild("truss_l_db3", CubeListBuilder.create()
                .texOffs(300, 204).addBox(-0.4F, -0.5F, 0.0F, 1.0F, 1.0F, 10.5F) // diag
                , PartPose.offsetAndRotation(0.0F, 0.0F, 32.0F, -2.4228F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
     * @param stage          assembly stage 0..4 (1 platform, 2 turret, 3 gun, 4 radar/EO)
     * @param turretYawDeg   turret yaw in degrees
     * @param barrelPitchDeg gun elevation in degrees (positive = up)
     * @param radarYawDeg    absolute radar yaw in degrees (the head is counter-rotated by the turret yaw)
     * @param recoilProgress 0..1, the recoil group slides back by up to 4.2 px
     */
    public void setupAnim(int stage, float turretYawDeg, float barrelPitchDeg, float radarYawDeg, float recoilProgress) {
        this.platform.visible = stage >= 1;
        this.turretBody.visible = stage >= 2;
        this.cannonPivot.visible = stage >= 3;
        this.radarMount.visible = stage >= 4;

        this.turret.yRot = (float) Math.toRadians(turretYawDeg);
        this.cannonPivot.xRot = (float) Math.toRadians(barrelPitchDeg);
        this.recoilGroup.z = -recoilProgress * 4.2f;
        this.radarHead.yRot = (float) Math.toRadians(radarYawDeg - turretYawDeg);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
