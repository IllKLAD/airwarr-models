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
 * GhostEye MR (RTX) medium range radar on a 3-axle trailer.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 130 cubes in 19 parts.
 * Texture: ghosteye_mr.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_ghosteye_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class GhostEyeMrModel {
    public static final String TEXTURE_FILE = "ghosteye_mr.png";
    /** Deck top height, px; the turret turns about X = 0, Z = TURRET_Z_PX. */
    public static final float DECK_TOP_Y_PX = -19.0f;
    public static final float TURRET_Z_PX = 2.0f;
    /** The AESA array is tilted back by this angle; at antennaYawDeg = 0 its face looks to +Z. */
    public static final float ANTENNA_TILT_DEG = 20.0f;
    /** Small gear turns this many times faster (and the other way) than the big one. */
    public static final float GEAR_RATIO = 1.6f;

    /** LightTexture.FULL_BRIGHT, written out so the class needs no extra imports. */
    private static final int FULL_BRIGHT = 0xF000F0;

    private final ModelPart root;
    private final ModelPart trailer;
    private final ModelPart equipment;
    private final ModelPart leds;
    private final ModelPart turret;
    private final ModelPart gearBigL;
    private final ModelPart gearSmallL;
    private final ModelPart gearBigR;
    private final ModelPart gearSmallR;
    private final ModelPart aesa;
    private boolean ledActive;

    public GhostEyeMrModel(ModelPart root) {
        this.root = root;
        this.trailer = root.getChild("trailer");
        this.equipment = root.getChild("equipment");
        this.leds = root.getChild("leds");
        this.turret = root.getChild("turret");
        this.gearBigL = root.getChild("equipment").getChild("gear_big_l");
        this.gearSmallL = root.getChild("equipment").getChild("gear_small_l");
        this.gearBigR = root.getChild("equipment").getChild("gear_big_r");
        this.gearSmallR = root.getChild("equipment").getChild("gear_small_r");
        this.aesa = root.getChild("turret").getChild("aesa");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition trailer = root.addOrReplaceChild("trailer", CubeListBuilder.create()
                .texOffs(28, 237).addBox(-9.5F, -15.5F, -45.5F, 19.0F, 3.0F, 3.0F) // cross_member
                .texOffs(74, 237).addBox(-9.5F, -15.5F, -21.5F, 19.0F, 3.0F, 3.0F) // cross_member
                .texOffs(120, 237).addBox(-9.5F, -15.5F, 18.5F, 19.0F, 3.0F, 3.0F) // cross_member
                .texOffs(166, 237).addBox(-9.5F, -15.5F, 38.5F, 19.0F, 3.0F, 3.0F) // cross_member
                .texOffs(0, 152).addBox(16.0F, -19.0F, 2.0F, 0.5F, 3.0F, 24.0F) // label_r
                .texOffs(51, 152).addBox(-16.5F, -19.0F, 2.0F, 0.5F, 3.0F, 24.0F) // label_l
                .texOffs(224, 246).addBox(-11.0F, -7.0F, -49.0F, 22.0F, 2.0F, 2.0F) // axle
                .texOffs(191, 222).addBox(-8.0F, -12.0F, -50.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(205, 222).addBox(6.0F, -12.0F, -50.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(488, 181).addBox(-14.0F, -12.0F, -50.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(230, 181).addBox(-13.75F, -9.5F, -54.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(74, 181).addBox(-13.5F, -11.0F, -53.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(57, 222).addBox(-14.5F, -9.0F, -51.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(0, 203).addBox(11.0F, -12.0F, -50.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(261, 181).addBox(11.25F, -9.5F, -54.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(100, 181).addBox(11.5F, -11.0F, -53.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(72, 222).addBox(14.0F, -9.0F, -51.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(274, 246).addBox(-11.0F, -7.0F, -36.0F, 22.0F, 2.0F, 2.0F) // axle
                .texOffs(219, 222).addBox(-8.0F, -12.0F, -37.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(233, 222).addBox(6.0F, -12.0F, -37.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(18, 203).addBox(-14.0F, -12.0F, -37.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(292, 181).addBox(-13.75F, -9.5F, -41.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(126, 181).addBox(-13.5F, -11.0F, -40.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(87, 222).addBox(-14.5F, -9.0F, -38.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(36, 203).addBox(11.0F, -12.0F, -37.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(323, 181).addBox(11.25F, -9.5F, -41.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(152, 181).addBox(11.5F, -11.0F, -40.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(102, 222).addBox(14.0F, -9.0F, -38.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(324, 246).addBox(-11.0F, -7.0F, -23.0F, 22.0F, 2.0F, 2.0F) // axle
                .texOffs(247, 222).addBox(-8.0F, -12.0F, -24.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(261, 222).addBox(6.0F, -12.0F, -24.0F, 2.0F, 5.0F, 4.0F) // spring
                .texOffs(54, 203).addBox(-14.0F, -12.0F, -24.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(354, 181).addBox(-13.75F, -9.5F, -28.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(178, 181).addBox(-13.5F, -11.0F, -27.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(117, 222).addBox(-14.5F, -9.0F, -25.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(72, 203).addBox(11.0F, -12.0F, -24.5F, 3.0F, 12.0F, 5.0F) // tyre_tall
                .texOffs(385, 181).addBox(11.25F, -9.5F, -28.0F, 2.5F, 7.0F, 12.0F) // tyre_long
                .texOffs(204, 181).addBox(11.5F, -11.0F, -27.0F, 2.0F, 10.0F, 10.0F) // tyre_core
                .texOffs(132, 222).addBox(14.0F, -9.0F, -25.0F, 0.5F, 6.0F, 6.0F) // hub
                .texOffs(0, 108).addBox(-15.0F, -14.5F, -55.0F, 4.5F, 2.0F, 40.0F) // fender
                .texOffs(91, 108).addBox(10.5F, -14.5F, -55.0F, 4.5F, 2.0F, 40.0F) // fender
                .texOffs(212, 237).addBox(-27.0F, -15.5F, -53.5F, 11.0F, 3.0F, 3.0F) // outrigger_beam_lb
                .texOffs(90, 203).addBox(-30.0F, -17.0F, -54.0F, 4.0F, 13.0F, 4.0F) // outrigger_jack_lb
                .texOffs(442, 237).addBox(-29.25F, -4.0F, -53.25F, 2.5F, 3.0F, 2.5F) // outrigger_screw_lb
                .texOffs(275, 222).addBox(-31.5F, -1.0F, -55.5F, 7.0F, 1.0F, 7.0F) // outrigger_pad_lb
                .texOffs(332, 237).addBox(-30.5F, -18.0F, -54.5F, 5.0F, 1.0F, 5.0F) // outrigger_cap_lb
                .texOffs(242, 237).addBox(-27.0F, -15.5F, 42.5F, 11.0F, 3.0F, 3.0F) // outrigger_beam_lf
                .texOffs(108, 203).addBox(-30.0F, -17.0F, 42.0F, 4.0F, 13.0F, 4.0F) // outrigger_jack_lf
                .texOffs(454, 237).addBox(-29.25F, -4.0F, 42.75F, 2.5F, 3.0F, 2.5F) // outrigger_screw_lf
                .texOffs(305, 222).addBox(-31.5F, -1.0F, 40.5F, 7.0F, 1.0F, 7.0F) // outrigger_pad_lf
                .texOffs(354, 237).addBox(-30.5F, -18.0F, 41.5F, 5.0F, 1.0F, 5.0F) // outrigger_cap_lf
                .texOffs(272, 237).addBox(16.0F, -15.5F, -53.5F, 11.0F, 3.0F, 3.0F) // outrigger_beam_rb
                .texOffs(126, 203).addBox(26.0F, -17.0F, -54.0F, 4.0F, 13.0F, 4.0F) // outrigger_jack_rb
                .texOffs(466, 237).addBox(26.75F, -4.0F, -53.25F, 2.5F, 3.0F, 2.5F) // outrigger_screw_rb
                .texOffs(335, 222).addBox(24.5F, -1.0F, -55.5F, 7.0F, 1.0F, 7.0F) // outrigger_pad_rb
                .texOffs(376, 237).addBox(25.5F, -18.0F, -54.5F, 5.0F, 1.0F, 5.0F) // outrigger_cap_rb
                .texOffs(302, 237).addBox(16.0F, -15.5F, 42.5F, 11.0F, 3.0F, 3.0F) // outrigger_beam_rf
                .texOffs(144, 203).addBox(26.0F, -17.0F, 42.0F, 4.0F, 13.0F, 4.0F) // outrigger_jack_rf
                .texOffs(478, 237).addBox(26.75F, -4.0F, 42.75F, 2.5F, 3.0F, 2.5F) // outrigger_screw_rf
                .texOffs(365, 222).addBox(24.5F, -1.0F, 40.5F, 7.0F, 1.0F, 7.0F) // outrigger_pad_rf
                .texOffs(398, 237).addBox(25.5F, -18.0F, 41.5F, 5.0F, 1.0F, 5.0F) // outrigger_cap_rf
                .texOffs(475, 222).addBox(-2.0F, -12.5F, 58.5F, 4.0F, 3.0F, 4.0F) // hitch
                .texOffs(147, 222).addBox(-1.0F, -9.5F, 55.0F, 2.0F, 8.5F, 2.0F) // jack_stand
                .texOffs(420, 237).addBox(-2.5F, -1.0F, 53.5F, 5.0F, 1.0F, 5.0F) // jack_foot
                , PartPose.ZERO);
        PartDefinition equipment = root.addOrReplaceChild("equipment", CubeListBuilder.create()
                .texOffs(292, 108).addBox(-15.0F, -33.0F, 26.0F, 30.0F, 14.0F, 22.0F) // generator
                .texOffs(0, 237).addBox(-12.0F, -37.0F, 40.0F, 3.0F, 4.0F, 3.0F) // exhaust_l
                .texOffs(14, 237).addBox(-7.0F, -37.0F, 40.0F, 3.0F, 4.0F, 3.0F) // exhaust_r
                .texOffs(182, 108).addBox(-15.0F, -33.0F, -54.0F, 30.0F, 14.0F, 24.0F) // electronics
                .texOffs(268, 152).addBox(-14.0F, -35.0F, -52.0F, 28.0F, 2.0F, 20.0F) // electronics_roof
                .texOffs(366, 152).addBox(-15.0F, -27.0F, -28.0F, 6.0F, 8.0F, 14.0F) // cooler
                .texOffs(408, 152).addBox(9.0F, -27.0F, -28.0F, 6.0F, 8.0F, 14.0F) // cooler
                .texOffs(108, 0).addBox(-16.0F, -24.0F, -30.0F, 1.0F, 1.0F, 56.0F) // pipe_side
                .texOffs(445, 222).addBox(-16.0F, -31.0F, 25.0F, 1.0F, 7.0F, 1.0F) // pipe_riser_f
                .texOffs(451, 222).addBox(-16.0F, -31.0F, -30.0F, 1.0F, 7.0F, 1.0F) // pipe_riser_r
                .texOffs(490, 237).addBox(-16.5F, -25.0F, 0.0F, 2.0F, 3.0F, 3.0F) // valve
                .texOffs(224, 0).addBox(15.0F, -24.0F, -30.0F, 1.0F, 1.0F, 56.0F) // pipe_side
                .texOffs(457, 222).addBox(15.0F, -31.0F, 25.0F, 1.0F, 7.0F, 1.0F) // pipe_riser_f
                .texOffs(463, 222).addBox(15.0F, -31.0F, -30.0F, 1.0F, 7.0F, 1.0F) // pipe_riser_r
                .texOffs(502, 237).addBox(14.5F, -25.0F, 0.0F, 2.0F, 3.0F, 3.0F) // valve
                .texOffs(483, 203).addBox(-12.5F, -29.0F, 19.0F, 3.5F, 7.0F, 6.0F) // drive_motor_l
                .texOffs(0, 222).addBox(9.0F, -29.0F, 19.0F, 3.5F, 7.0F, 6.0F) // drive_motor_r
                .texOffs(102, 152).addBox(11.5F, -58.0F, -50.5F, 1.0F, 23.0F, 1.0F) // mast
                .texOffs(485, 246).addBox(8.5F, -55.0F, -50.25F, 7.0F, 0.5F, 0.5F) // mast_bar_hi
                .texOffs(0, 254).addBox(9.5F, -49.0F, -50.25F, 5.0F, 0.5F, 0.5F) // mast_bar_lo
                .texOffs(462, 246).addBox(8.75F, -58.0F, -50.25F, 0.5F, 3.0F, 0.5F) // dipole
                .texOffs(466, 246).addBox(14.75F, -58.0F, -50.25F, 0.5F, 3.0F, 0.5F) // dipole
                .texOffs(0, 246).addBox(-13.0F, -40.0F, -45.0F, 0.5F, 5.0F, 0.5F) // whip
                , PartPose.ZERO);
        root.addOrReplaceChild("leds", CubeListBuilder.create()
                .texOffs(460, 203).addBox(15.0F, -31.0F, -46.0F, 0.5F, 3.0F, 10.0F) // led_display
                .texOffs(470, 246).addBox(15.0F, -30.5F, -34.5F, 0.5F, 1.0F, 1.0F) // led_dot
                .texOffs(475, 246).addBox(15.0F, -30.5F, -32.5F, 0.5F, 1.0F, 1.0F) // led_dot
                .texOffs(480, 246).addBox(-15.5F, -30.5F, -36.0F, 0.5F, 1.0F, 1.0F) // led_dot_l
                , PartPose.ZERO);
        PartDefinition turret = root.addOrReplaceChild("turret", CubeListBuilder.create()
                .texOffs(108, 152).addBox(-10.0F, -22.0F, -10.0F, 20.0F, 3.0F, 20.0F) // slew_ring
                .texOffs(410, 203).addBox(-11.5F, -21.5F, -5.0F, 1.5F, 2.5F, 10.0F) // slew_tab_x
                .texOffs(412, 246).addBox(-5.0F, -21.5F, -11.5F, 10.0F, 2.5F, 1.5F) // slew_tab_z
                .texOffs(435, 203).addBox(10.0F, -21.5F, -5.0F, 1.5F, 2.5F, 10.0F) // slew_tab_x
                .texOffs(437, 246).addBox(-5.0F, -21.5F, 10.0F, 10.0F, 2.5F, 1.5F) // slew_tab_z
                .texOffs(0, 181).addBox(-9.0F, -24.0F, -9.0F, 18.0F, 2.0F, 18.0F) // ring_gear
                .texOffs(190, 152).addBox(-11.0F, -31.0F, -8.0F, 22.0F, 7.0F, 16.0F) // turret_housing
                .texOffs(162, 203).addBox(-7.0F, -35.0F, -6.0F, 14.0F, 4.0F, 12.0F) // turret_top
                .texOffs(21, 222).addBox(-7.0F, -42.0F, -3.0F, 2.0F, 7.0F, 6.0F) // yoke_arm
                .texOffs(39, 222).addBox(5.0F, -42.0F, -3.0F, 2.0F, 7.0F, 6.0F) // yoke_arm
                .texOffs(374, 246).addBox(-8.0F, -40.0F, -1.0F, 16.0F, 2.0F, 2.0F) // trunnion
                .texOffs(469, 222).addBox(6.0F, -38.0F, -7.0F, 1.0F, 7.0F, 1.0F) // turret_pipe
                , PartPose.offset(0.0F, 0.0F, 2.0F));
        trailer.addOrReplaceChild("chassis_beam_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10.0F, -54.0F, 12.0F, 4.0F, 102.0F, 4.0F) // chassis_beam_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        trailer.addOrReplaceChild("chassis_beam_r", CubeListBuilder.create()
                .texOffs(18, 0).addBox(6.0F, -54.0F, 12.0F, 4.0F, 102.0F, 4.0F) // chassis_beam_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        trailer.addOrReplaceChild("deck", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-16.0F, -54.0F, 16.0F, 32.0F, 102.0F, 3.0F) // deck
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        trailer.addOrReplaceChild("drawbar_l", CubeListBuilder.create()
                .texOffs(416, 181).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 15.0F) // drawbar_l
                , PartPose.offsetAndRotation(-9.0F, -14.0F, 48.0F, -0.2051F, 0.588F, 0.0F));
        trailer.addOrReplaceChild("drawbar_r", CubeListBuilder.create()
                .texOffs(452, 181).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 15.0F) // drawbar_r
                , PartPose.offsetAndRotation(9.0F, -14.0F, 48.0F, -0.2051F, -0.588F, 0.0F));
        PartDefinition gearBigL = equipment.addOrReplaceChild("gear_big_l", CubeListBuilder.create()
                .texOffs(336, 203).addBox(-1.5F, -3.5F, -3.5F, 1.5F, 7.0F, 7.0F) // gear_big_l
                , PartPose.offset(-12.5F, -25.0F, 17.0F));
        gearBigL.addOrReplaceChild("gear_big_l_teeth", CubeListBuilder.create()
                .texOffs(374, 203).addBox(-1.25F, -3.5F, -3.5F, 1.0F, 7.0F, 7.0F) // gear_big_l_teeth
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));
        PartDefinition gearSmallL = equipment.addOrReplaceChild("gear_small_l", CubeListBuilder.create()
                .texOffs(395, 222).addBox(-1.5F, -2.0F, -2.0F, 1.5F, 4.0F, 4.0F) // gear_small_l
                , PartPose.offset(-12.6F, -26.5F, 22.5F));
        gearSmallL.addOrReplaceChild("gear_small_l_teeth", CubeListBuilder.create()
                .texOffs(421, 222).addBox(-1.25F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F) // gear_small_l_teeth
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));
        PartDefinition gearBigR = equipment.addOrReplaceChild("gear_big_r", CubeListBuilder.create()
                .texOffs(355, 203).addBox(0.0F, -3.5F, -3.5F, 1.5F, 7.0F, 7.0F) // gear_big_r
                , PartPose.offset(12.5F, -25.0F, 17.0F));
        gearBigR.addOrReplaceChild("gear_big_r_teeth", CubeListBuilder.create()
                .texOffs(392, 203).addBox(0.25F, -3.5F, -3.5F, 1.0F, 7.0F, 7.0F) // gear_big_r_teeth
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));
        PartDefinition gearSmallR = equipment.addOrReplaceChild("gear_small_r", CubeListBuilder.create()
                .texOffs(408, 222).addBox(0.0F, -2.0F, -2.0F, 1.5F, 4.0F, 4.0F) // gear_small_r
                , PartPose.offset(12.6F, -26.5F, 22.5F));
        gearSmallR.addOrReplaceChild("gear_small_r_teeth", CubeListBuilder.create()
                .texOffs(433, 222).addBox(0.25F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F) // gear_small_r_teeth
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));
        turret.addOrReplaceChild("diamond", CubeListBuilder.create()
                .texOffs(493, 222).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 1.0F) // diamond
                , PartPose.offsetAndRotation(0.0F, -28.5F, 8.0F, 0.0F, 0.0F, 0.7854F));
        turret.addOrReplaceChild("aesa", CubeListBuilder.create()
                .texOffs(364, 0).addBox(-24.0F, -48.0F, 0.0F, 48.0F, 48.0F, 3.0F) // aesa_panel
                .texOffs(4, 246).addBox(-25.0F, -49.0F, -0.5F, 50.0F, 1.0F, 4.0F) // aesa_rim
                .texOffs(114, 246).addBox(-25.0F, 0.0F, -0.5F, 50.0F, 1.0F, 4.0F) // aesa_rim
                .texOffs(340, 0).addBox(-25.0F, -48.0F, -0.5F, 1.0F, 48.0F, 4.0F) // aesa_rim
                .texOffs(352, 0).addBox(24.0F, -48.0F, -0.5F, 1.0F, 48.0F, 4.0F) // aesa_rim
                .texOffs(216, 203).addBox(-28.0F, -46.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(236, 203).addBox(-28.0F, -34.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(256, 203).addBox(-28.0F, -22.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(276, 203).addBox(25.0F, -46.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(296, 203).addBox(25.0F, -34.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(316, 203).addBox(25.0F, -22.0F, -3.0F, 3.0F, 10.0F, 6.0F) // aesa_side_cooler
                .texOffs(398, 108).addBox(-16.0F, -38.0F, -6.0F, 32.0F, 28.0F, 6.0F) // aesa_back_cooler
                .texOffs(157, 222).addBox(-6.0F, -6.0F, -4.0F, 12.0F, 6.0F, 4.0F) // aesa_mount
                , PartPose.offsetAndRotation(0.0F, -39.0F, 0.0F, 0.3491F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
     * @param assemblyStage 1 trailer + wheels + outriggers, 2 generator / electronics + copper + gears + LEDs,
     *                      3 turret + AESA array
     * @param antennaYawDeg turret yaw, degrees (0 = the array looks to +Z)
     * @param gearSpinRad   drive gear angle, radians (pass an accumulating value to spin them)
     * @param radarActive   true: the LEDs are drawn full-bright by renderEmissiveLed (and skipped by renderToBuffer)
     */
    public void setupAnim(int assemblyStage, float antennaYawDeg, float gearSpinRad, boolean radarActive) {
        this.trailer.visible = assemblyStage >= 1;
        this.equipment.visible = assemblyStage >= 2;
        this.leds.visible = assemblyStage >= 2;
        this.turret.visible = assemblyStage >= 3;

        this.turret.yRot = (float) Math.toRadians(antennaYawDeg);
        this.gearBigL.xRot = gearSpinRad;
        this.gearBigR.xRot = gearSpinRad;
        this.gearSmallL.xRot = -gearSpinRad * GEAR_RATIO;
        this.gearSmallR.xRot = -gearSpinRad * GEAR_RATIO;
        this.ledActive = radarActive;
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        // with the radar active the LEDs are drawn by renderEmissiveLed only
        boolean leds = this.leds.visible;
        if (this.ledActive) this.leds.visible = false;
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
        this.leds.visible = leds;
    }

    public ModelPart root() {
        return this.root;
    }

    /** The LED indicators alone at full brightness, only while the radar is active. */
    public void renderEmissiveLed(PoseStack poseStack, VertexConsumer vc, int packedOverlay) {
        if (this.ledActive && this.leds.visible) {
            this.leds.render(poseStack, vc, FULL_BRIGHT, packedOverlay);
        }
    }
}
