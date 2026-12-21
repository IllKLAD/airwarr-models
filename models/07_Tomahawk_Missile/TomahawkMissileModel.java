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
 * BGM-109 Tomahawk cruise missile with the Mk 106 booster group.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 46 cubes in 9 parts.
 * Texture: tomahawk_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_tomahawk_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class TomahawkMissileModel {
    public static final String TEXTURE_FILE = "tomahawk_missile.png";
    /** Y of the flight axis (lowest tail fin tip on Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = -5.8336f;
    /** Nose tip, cruise nozzle and booster nozzle along the flight axis (+Z forward), px. */
    public static final float NOSE_Z_PX = 25.0f;
    public static final float TAIL_Z_PX = -22.0f;
    public static final float BOOSTER_TAIL_Z_PX = -29.5f;
    /** Body half-width and tail fin tip radius (X configuration): fits a 12 x 12 px Mk 41 cell. */
    public static final float BODY_RADIUS_PX = 3.0f;
    public static final float FIN_RADIUS_PX = 8.0f;
    /** Wing sweep when deployed (forward, towards the nose) and the intake drop, at wingDeploy = 1. */
    public static final float WING_SWEEP_DEG = 16.0f;
    public static final float INTAKE_DROP_PX = 2.75f;

    private final ModelPart root;
    private final ModelPart missile;
    private final ModelPart booster;
    private final ModelPart intake;
    private final ModelPart wingR;
    private final ModelPart wingL;

    public TomahawkMissileModel(ModelPart root) {
        this.root = root;
        this.missile = root.getChild("missile");
        this.booster = root.getChild("missile").getChild("booster");
        this.intake = root.getChild("missile").getChild("intake");
        this.wingR = root.getChild("missile").getChild("wing_r");
        this.wingL = root.getChild("missile").getChild("wing_l");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition missile = root.addOrReplaceChild("missile", CubeListBuilder.create()
                .texOffs(177, 0).addBox(-3.0F, -1.5F, -18.0F, 6.0F, 3.0F, 40.0F) // body_wide
                .texOffs(0, 0).addBox(-1.5F, -3.0F, -17.75F, 3.0F, 6.0F, 39.5F) // body_tall
                .texOffs(87, 0).addBox(-2.5F, -2.5F, -17.5F, 5.0F, 5.0F, 39.0F) // body_core
                .texOffs(42, 48).addBox(-2.0F, -2.0F, 21.5F, 4.0F, 4.0F, 2.0F) // nose_1
                .texOffs(195, 48).addBox(-1.5F, -1.5F, 23.5F, 3.0F, 3.0F, 1.0F) // nose_2
                .texOffs(276, 48).addBox(-1.0F, -1.0F, 24.5F, 2.0F, 2.0F, 0.5F) // nose_3
                .texOffs(23, 48).addBox(-2.5F, -1.25F, -21.0F, 5.0F, 2.5F, 3.5F) // tail_cone_wide
                .texOffs(359, 0).addBox(-1.25F, -2.5F, -20.75F, 2.5F, 5.0F, 3.5F) // tail_cone_tall
                .texOffs(429, 0).addBox(-2.0F, -2.0F, -20.5F, 4.0F, 4.0F, 3.5F) // tail_cone_core
                .texOffs(205, 48).addBox(-1.5F, -1.5F, -22.0F, 3.0F, 3.0F, 1.0F) // nozzle
                .texOffs(215, 48).addBox(-1.75F, -1.75F, -21.75F, 3.5F, 3.5F, 0.5F) // nozzle_ring
                .texOffs(283, 48).addBox(-0.25F, -4.0F, 12.0F, 0.5F, 1.0F, 1.5F) // antenna
                .texOffs(267, 48).addBox(-0.75F, 3.0F, 17.0F, 1.5F, 0.5F, 2.0F) // belly_sensor
                , PartPose.offset(0.0F, -5.8336F, 0.0F));
        missile.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(334, 0).addBox(-2.75F, -1.5F, -28.0F, 5.5F, 3.0F, 6.0F) // booster_wide
                .texOffs(271, 0).addBox(-1.5F, -2.75F, -27.75F, 3.0F, 5.5F, 5.5F) // booster_tall
                .texOffs(313, 0).addBox(-2.25F, -2.25F, -27.5F, 4.5F, 4.5F, 5.0F) // booster_core
                .texOffs(446, 0).addBox(-3.0F, -3.0F, -23.25F, 6.0F, 6.0F, 0.5F) // booster_ring_front
                .texOffs(461, 0).addBox(-3.0F, -3.0F, -26.75F, 6.0F, 6.0F, 0.5F) // booster_ring_rear
                .texOffs(155, 48).addBox(-2.0F, -2.0F, -29.0F, 4.0F, 4.0F, 1.0F) // booster_nozzle
                .texOffs(56, 48).addBox(-2.5F, -2.5F, -28.75F, 5.0F, 5.0F, 0.5F) // booster_nozzle_ring
                .texOffs(289, 48).addBox(1.0F, -1.0F, -29.5F, 0.5F, 2.0F, 0.5F) // jet_vane
                .texOffs(293, 48).addBox(-1.5F, -1.0F, -29.5F, 0.5F, 2.0F, 0.5F) // jet_vane
                .texOffs(311, 48).addBox(-1.0F, 1.0F, -29.5F, 2.0F, 0.5F, 0.5F) // jet_vane
                .texOffs(318, 48).addBox(-1.0F, -1.5F, -29.5F, 2.0F, 0.5F, 0.5F) // jet_vane
                .texOffs(297, 48).addBox(-0.5F, -3.25F, -26.0F, 1.0F, 0.5F, 1.5F) // booster_lug
                .texOffs(304, 48).addBox(-0.5F, 2.75F, -26.0F, 1.0F, 0.5F, 1.5F) // booster_lug_low
                , PartPose.ZERO);
        missile.addOrReplaceChild("intake", CubeListBuilder.create()
                .texOffs(290, 0).addBox(-1.75F, 0.25F, -16.0F, 3.5F, 2.5F, 7.0F) // intake_duct
                .texOffs(225, 48).addBox(-1.0F, 0.75F, -18.0F, 2.0F, 1.5F, 2.0F) // intake_fairing
                , PartPose.ZERO);
        missile.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(476, 0).addBox(0.0F, -0.25F, -2.75F, 5.0F, 0.5F, 5.5F) // wing_r_0
                .texOffs(113, 48).addBox(5.0F, -0.25F, -2.25F, 5.0F, 0.5F, 4.5F) // wing_r_5
                .texOffs(167, 48).addBox(10.0F, -0.25F, -1.5F, 3.0F, 0.5F, 3.0F) // wing_r_10
                , PartPose.offsetAndRotation(0.0F, -0.3F, 3.0F, 0.0F, 1.5708F, 0.0F));
        missile.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-5.0F, -0.25F, -2.75F, 5.0F, 0.5F, 5.5F) // wing_l_0
                .texOffs(134, 48).addBox(-10.0F, -0.25F, -2.25F, 5.0F, 0.5F, 4.5F) // wing_l_5
                .texOffs(181, 48).addBox(-13.0F, -0.25F, -1.5F, 3.0F, 0.5F, 3.0F) // wing_l_10
                , PartPose.offsetAndRotation(0.0F, 0.3F, 3.0F, 0.0F, -1.5708F, 0.0F));
        missile.addOrReplaceChild("tail_fin_0", CubeListBuilder.create()
                .texOffs(373, 0).addBox(-0.25F, 2.0F, -23.5F, 0.5F, 3.0F, 5.5F) // tail_fin_0_root
                .texOffs(69, 48).addBox(-0.25F, 5.0F, -23.25F, 0.5F, 1.5F, 4.0F) // tail_fin_0_mid
                .texOffs(235, 48).addBox(-0.25F, 6.5F, -23.0F, 0.5F, 1.5F, 2.5F) // tail_fin_0_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("tail_fin_1", CubeListBuilder.create()
                .texOffs(387, 0).addBox(-0.25F, 2.0F, -23.5F, 0.5F, 3.0F, 5.5F) // tail_fin_1_root
                .texOffs(80, 48).addBox(-0.25F, 5.0F, -23.25F, 0.5F, 1.5F, 4.0F) // tail_fin_1_mid
                .texOffs(243, 48).addBox(-0.25F, 6.5F, -23.0F, 0.5F, 1.5F, 2.5F) // tail_fin_1_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("tail_fin_2", CubeListBuilder.create()
                .texOffs(401, 0).addBox(-0.25F, 2.0F, -23.5F, 0.5F, 3.0F, 5.5F) // tail_fin_2_root
                .texOffs(91, 48).addBox(-0.25F, 5.0F, -23.25F, 0.5F, 1.5F, 4.0F) // tail_fin_2_mid
                .texOffs(251, 48).addBox(-0.25F, 6.5F, -23.0F, 0.5F, 1.5F, 2.5F) // tail_fin_2_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("tail_fin_3", CubeListBuilder.create()
                .texOffs(415, 0).addBox(-0.25F, 2.0F, -23.5F, 0.5F, 3.0F, 5.5F) // tail_fin_3_root
                .texOffs(102, 48).addBox(-0.25F, 5.0F, -23.25F, 0.5F, 1.5F, 4.0F) // tail_fin_3_mid
                .texOffs(259, 48).addBox(-0.25F, 6.5F, -23.0F, 0.5F, 1.5F, 2.5F) // tail_fin_3_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
     * @param wingDeploy      0 = wings stowed inside the fuselage + intake retracted, 1 = wings out with a
     *                        16 deg forward sweep + intake down
     * @param boosterAttached show the Mk 106 booster group (hide it after separation, spawn TomahawkBoosterModel)
     */
    public void setupAnim(float wingDeploy, boolean boosterAttached) {
        float w = wingDeploy < 0.0f ? 0.0f : (wingDeploy > 1.0f ? 1.0f : wingDeploy);
        // stowed: +-90 deg (pointing aft inside the body); deployed: -+16 deg (tips swept forward)
        float swing = (float) Math.toRadians(90.0 - (90.0 + WING_SWEEP_DEG) * w);
        this.wingR.yRot = swing;
        this.wingL.yRot = -swing;
        this.intake.y = INTAKE_DROP_PX * w;
        this.booster.visible = boosterAttached;
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
