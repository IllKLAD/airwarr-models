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
 * 3M-14 Kalibr cruise missile with the booster group.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 43 cubes in 12 parts.
 * Texture: kalibr_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_kalibr_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class KalibrMissileModel {
    public static final String TEXTURE_FILE = "kalibr_missile.png";
    /** Y of the flight axis (lowest tail fin tip on Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = -5.1265f;
    /** Nose tip, cruise nozzle and booster nozzle along the flight axis (+Z forward), px. */
    public static final float NOSE_Z_PX = 28.0f;
    public static final float TAIL_Z_PX = -22.0f;
    public static final float BOOSTER_TAIL_Z_PX = -29.5f;
    /** Body half-width and fin tip radius (X configuration): fits a Mk 41 cell and a VLS tube. */
    public static final float BODY_RADIUS_PX = 3.0f;
    public static final float FIN_RADIUS_PX = 7.0f;

    private final ModelPart root;
    private final ModelPart missile;
    private final ModelPart booster;
    private final ModelPart wingR;
    private final ModelPart wingL;

    public KalibrMissileModel(ModelPart root) {
        this.root = root;
        this.missile = root.getChild("missile");
        this.booster = root.getChild("missile").getChild("booster");
        this.wingR = root.getChild("missile").getChild("wing_r");
        this.wingL = root.getChild("missile").getChild("wing_l");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition missile = root.addOrReplaceChild("missile", CubeListBuilder.create()
                .texOffs(153, 0).addBox(-3.0F, -1.5F, -16.0F, 6.0F, 3.0F, 34.0F) // body_wide
                .texOffs(0, 0).addBox(-1.5F, -3.0F, -15.75F, 3.0F, 6.0F, 33.5F) // body_tall
                .texOffs(75, 0).addBox(-2.5F, -2.5F, -15.5F, 5.0F, 5.0F, 33.0F) // body_core
                .texOffs(342, 0).addBox(-2.5F, -2.5F, 17.5F, 5.0F, 5.0F, 3.5F) // nose_0
                .texOffs(440, 0).addBox(-2.0F, -2.0F, 21.0F, 4.0F, 4.0F, 2.5F) // nose_1
                .texOffs(106, 42).addBox(-1.5F, -1.5F, 23.5F, 3.0F, 3.0F, 2.0F) // nose_2
                .texOffs(164, 42).addBox(-1.0F, -1.0F, 25.5F, 2.0F, 2.0F, 1.5F) // nose_3
                .texOffs(250, 42).addBox(-0.5F, -0.5F, 27.0F, 1.0F, 1.0F, 1.0F) // nose_4
                .texOffs(361, 0).addBox(-2.5F, -1.25F, -21.0F, 5.0F, 2.5F, 5.5F) // tail_wide
                .texOffs(255, 0).addBox(-1.25F, -2.5F, -20.75F, 2.5F, 5.0F, 5.5F) // tail_tall
                .texOffs(321, 0).addBox(-2.0F, -2.0F, -20.5F, 4.0F, 4.0F, 5.5F) // tail_core
                .texOffs(154, 42).addBox(-1.5F, -1.5F, -22.0F, 3.0F, 3.0F, 1.0F) // nozzle
                .texOffs(237, 42).addBox(-0.25F, -4.0F, 6.0F, 0.5F, 1.0F, 1.5F) // antenna
                , PartPose.offset(0.0F, -5.1265F, 0.0F));
        PartDefinition booster = missile.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(273, 0).addBox(-2.75F, -1.5F, -28.5F, 5.5F, 3.0F, 6.5F) // booster_wide
                .texOffs(235, 0).addBox(-1.5F, -2.75F, -28.25F, 3.0F, 5.5F, 6.0F) // booster_tall
                .texOffs(299, 0).addBox(-2.25F, -2.25F, -28.0F, 4.5F, 4.5F, 5.5F) // booster_core
                .texOffs(455, 0).addBox(-3.0F, -3.0F, -23.25F, 6.0F, 6.0F, 0.5F) // booster_ring
                .texOffs(118, 42).addBox(-2.0F, -2.0F, -29.5F, 4.0F, 4.0F, 1.0F) // booster_nozzle
                .texOffs(243, 42).addBox(-0.5F, -3.25F, -27.0F, 1.0F, 0.5F, 1.5F) // booster_lug
                , PartPose.ZERO);
        missile.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(44, 42).addBox(0.0F, -0.25F, -2.25F, 10.0F, 0.5F, 4.5F) // wing_r
                .texOffs(130, 42).addBox(10.0F, -0.25F, -1.75F, 1.5F, 0.5F, 3.5F) // wing_r_tip
                , PartPose.offsetAndRotation(0.0F, -1.3F, -9.0F, 0.0F, 1.5708F, 0.0F));
        missile.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(75, 42).addBox(-10.0F, -0.25F, -2.25F, 10.0F, 0.5F, 4.5F) // wing_l
                .texOffs(142, 42).addBox(-11.5F, -0.25F, -1.75F, 1.5F, 0.5F, 3.5F) // wing_l_tip
                , PartPose.offsetAndRotation(0.0F, -0.7F, -9.0F, 0.0F, -1.5708F, 0.0F));
        missile.addOrReplaceChild("tail_fin_0", CubeListBuilder.create()
                .texOffs(384, 0).addBox(-0.25F, 2.0F, -22.5F, 0.5F, 2.5F, 5.5F) // tail_fin_0_root
                .texOffs(0, 42).addBox(-0.25F, 4.5F, -22.25F, 0.5F, 1.5F, 4.0F) // tail_fin_0_mid
                .texOffs(173, 42).addBox(-0.25F, 6.0F, -22.0F, 0.5F, 1.0F, 2.5F) // tail_fin_0_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("tail_fin_1", CubeListBuilder.create()
                .texOffs(398, 0).addBox(-0.25F, 2.0F, -22.5F, 0.5F, 2.5F, 5.5F) // tail_fin_1_root
                .texOffs(11, 42).addBox(-0.25F, 4.5F, -22.25F, 0.5F, 1.5F, 4.0F) // tail_fin_1_mid
                .texOffs(181, 42).addBox(-0.25F, 6.0F, -22.0F, 0.5F, 1.0F, 2.5F) // tail_fin_1_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("tail_fin_2", CubeListBuilder.create()
                .texOffs(412, 0).addBox(-0.25F, 2.0F, -22.5F, 0.5F, 2.5F, 5.5F) // tail_fin_2_root
                .texOffs(22, 42).addBox(-0.25F, 4.5F, -22.25F, 0.5F, 1.5F, 4.0F) // tail_fin_2_mid
                .texOffs(189, 42).addBox(-0.25F, 6.0F, -22.0F, 0.5F, 1.0F, 2.5F) // tail_fin_2_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("tail_fin_3", CubeListBuilder.create()
                .texOffs(426, 0).addBox(-0.25F, 2.0F, -22.5F, 0.5F, 2.5F, 5.5F) // tail_fin_3_root
                .texOffs(33, 42).addBox(-0.25F, 4.5F, -22.25F, 0.5F, 1.5F, 4.0F) // tail_fin_3_mid
                .texOffs(197, 42).addBox(-0.25F, 6.0F, -22.0F, 0.5F, 1.0F, 2.5F) // tail_fin_3_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        booster.addOrReplaceChild("booster_fin_0", CubeListBuilder.create()
                .texOffs(470, 0).addBox(-0.25F, 2.5F, -29.0F, 0.5F, 2.5F, 4.0F) // booster_fin_0
                .texOffs(205, 42).addBox(-0.25F, 5.0F, -28.75F, 0.5F, 1.0F, 2.5F) // booster_fin_0_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        booster.addOrReplaceChild("booster_fin_1", CubeListBuilder.create()
                .texOffs(481, 0).addBox(-0.25F, 2.5F, -29.0F, 0.5F, 2.5F, 4.0F) // booster_fin_1
                .texOffs(213, 42).addBox(-0.25F, 5.0F, -28.75F, 0.5F, 1.0F, 2.5F) // booster_fin_1_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        booster.addOrReplaceChild("booster_fin_2", CubeListBuilder.create()
                .texOffs(492, 0).addBox(-0.25F, 2.5F, -29.0F, 0.5F, 2.5F, 4.0F) // booster_fin_2
                .texOffs(221, 42).addBox(-0.25F, 5.0F, -28.75F, 0.5F, 1.0F, 2.5F) // booster_fin_2_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        booster.addOrReplaceChild("booster_fin_3", CubeListBuilder.create()
                .texOffs(503, 0).addBox(-0.25F, 2.5F, -29.0F, 0.5F, 2.5F, 4.0F) // booster_fin_3
                .texOffs(229, 42).addBox(-0.25F, 5.0F, -28.75F, 0.5F, 1.0F, 2.5F) // booster_fin_3_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
     * @param wingDeployProgress 0 = wings stowed inside the fuselage (pointing aft), 1 = wings straight out
     * @param boosterAttached    show the booster group (hide it after separation, spawn KalibrBoosterModel)
     */
    public void setupAnim(float wingDeployProgress, boolean boosterAttached) {
        float w = wingDeployProgress < 0.0f ? 0.0f : (wingDeployProgress > 1.0f ? 1.0f : wingDeployProgress);
        float swing = (float) Math.toRadians(90.0 * (1.0 - w));
        this.wingR.yRot = swing;
        this.wingL.yRot = -swing;
        this.booster.visible = boosterAttached;
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
