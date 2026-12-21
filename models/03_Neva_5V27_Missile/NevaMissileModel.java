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
 * 5V27 missile (S-125 Neva): sustainer with a detachable booster group.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 66 cubes in 14 parts.
 * Texture: neva_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_neva_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class NevaMissileModel {
    public static final String TEXTURE_FILE = "neva_missile.png";
    /** Y of the flight axis (lowest booster fin tip touches Y = 0 when lying on the ground). */
    public static final float AXIS_Y_PX = -8.1317f;
    /** Sustainer / booster body half-width (octagon), px. */
    public static final float BODY_RADIUS_PX = 2.5f;
    public static final float BOOSTER_RADIUS_PX = 3.5f;
    /** Nose tip and booster nozzle along the flight axis (+Z is forward), px. */
    public static final float NOSE_Z_PX = 30.0f;
    public static final float TAIL_Z_PX = -26.0f;
    /** Where the booster separates from the sustainer, px. */
    public static final float STAGE_JOINT_Z_PX = -6.0f;

    private final ModelPart root;
    private final ModelPart missile;
    private final ModelPart booster;

    public NevaMissileModel(ModelPart root) {
        this.root = root;
        this.missile = root.getChild("missile");
        this.booster = root.getChild("missile").getChild("booster");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition missile = root.addOrReplaceChild("missile", CubeListBuilder.create()
                .texOffs(59, 0).addBox(-2.5F, -1.5F, -6.0F, 5.0F, 3.0F, 26.0F) // sustainer_wide
                .texOffs(0, 0).addBox(-1.5F, -2.5F, -5.75F, 3.0F, 5.0F, 25.5F) // sustainer_tall
                .texOffs(123, 0).addBox(-2.0F, -2.0F, -5.5F, 4.0F, 4.0F, 25.0F) // sustainer_core
                .texOffs(24, 45).addBox(-1.5F, -1.5F, -7.0F, 3.0F, 3.0F, 1.0F) // sustainer_nozzle
                .texOffs(288, 33).addBox(-2.0F, -2.0F, 20.0F, 4.0F, 4.0F, 4.0F) // nose_1
                .texOffs(369, 33).addBox(-1.5F, -1.5F, 24.0F, 3.0F, 3.0F, 2.5F) // nose_2
                .texOffs(34, 45).addBox(-1.0F, -1.0F, 26.5F, 2.0F, 2.0F, 2.0F) // nose_3
                .texOffs(56, 45).addBox(-0.5F, -0.5F, 28.5F, 1.0F, 1.0F, 1.5F) // nose_probe
                .texOffs(466, 33).addBox(-0.5F, -3.0F, 9.0F, 1.0F, 0.5F, 4.0F) // antenna_top
                .texOffs(478, 33).addBox(-0.5F, 2.5F, 9.0F, 1.0F, 0.5F, 4.0F) // antenna_bottom
                , PartPose.offset(0.0F, -8.1317F, 0.0F));
        PartDefinition booster = missile.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(266, 0).addBox(-3.5F, -2.0F, -24.5F, 7.0F, 4.0F, 15.5F) // booster_wide
                .texOffs(183, 0).addBox(-2.0F, -3.5F, -24.0F, 4.0F, 7.0F, 14.5F) // booster_tall
                .texOffs(222, 0).addBox(-3.0F, -3.0F, -24.25F, 6.0F, 6.0F, 15.0F) // booster_core
                .texOffs(339, 33).addBox(-2.5F, -2.5F, -26.0F, 5.0F, 5.0F, 1.5F) // booster_nozzle
                .texOffs(354, 33).addBox(-3.0F, -3.0F, -25.5F, 6.0F, 6.0F, 0.5F) // nozzle_flange
                .texOffs(401, 0).addBox(-0.5F, -4.0F, -23.0F, 1.0F, 0.5F, 13.0F) // cable_duct
                .texOffs(306, 33).addBox(-2.5F, -2.5F, -8.5F, 5.0F, 5.0F, 2.5F) // coupling
                .texOffs(323, 33).addBox(-3.0F, -3.0F, -9.0F, 6.0F, 6.0F, 1.0F) // coupling_flange
                .texOffs(44, 45).addBox(2.5F, -1.0F, -7.75F, 0.5F, 2.0F, 1.5F) // window_r
                .texOffs(50, 45).addBox(-3.0F, -1.0F, -7.75F, 0.5F, 2.0F, 1.5F) // window_l
                .texOffs(105, 45).addBox(2.25F, -0.25F, -25.9F, 1.0F, 0.5F, 0.5F) // flange_bolt
                .texOffs(110, 45).addBox(-3.25F, -0.25F, -25.9F, 1.0F, 0.5F, 0.5F) // flange_bolt
                .texOffs(97, 45).addBox(-0.25F, 2.25F, -25.9F, 0.5F, 1.0F, 0.5F) // flange_bolt
                .texOffs(101, 45).addBox(-0.25F, -3.25F, -25.9F, 0.5F, 1.0F, 0.5F) // flange_bolt
                .texOffs(63, 45).addBox(-4.0F, -0.75F, -20.5F, 0.5F, 1.5F, 1.0F) // handling_lug
                .texOffs(68, 45).addBox(-4.0F, -0.75F, -13.5F, 0.5F, 1.5F, 1.0F) // handling_lug
                .texOffs(83, 45).addBox(-2.0F, -3.0F, -8.0F, 1.0F, 0.5F, 1.5F) // umbilical
                .texOffs(73, 45).addBox(3.5F, -0.75F, -20.5F, 0.5F, 1.5F, 1.0F) // handling_lug
                .texOffs(78, 45).addBox(3.5F, -0.75F, -13.5F, 0.5F, 1.5F, 1.0F) // handling_lug
                .texOffs(90, 45).addBox(1.0F, -3.0F, -8.0F, 1.0F, 0.5F, 1.5F) // umbilical
                , PartPose.ZERO);
        missile.addOrReplaceChild("wing_0", CubeListBuilder.create()
                .texOffs(431, 0).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 5.5F, 8.0F) // wing_0
                .texOffs(382, 33).addBox(-0.5F, 7.5F, -2.0F, 1.0F, 1.0F, 4.5F) // wing_0_tip
                .texOffs(0, 33).addBox(-1.0F, 2.5F, -3.5F, 2.0F, 1.0F, 9.0F) // wing_0_root
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("canard_0", CubeListBuilder.create()
                .texOffs(434, 33).addBox(-0.25F, 1.5F, 21.0F, 0.5F, 3.0F, 2.5F) // canard_0
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("wing_1", CubeListBuilder.create()
                .texOffs(451, 0).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 5.5F, 8.0F) // wing_1
                .texOffs(395, 33).addBox(-0.5F, 7.5F, -2.0F, 1.0F, 1.0F, 4.5F) // wing_1_tip
                .texOffs(24, 33).addBox(-1.0F, 2.5F, -3.5F, 2.0F, 1.0F, 9.0F) // wing_1_root
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("canard_1", CubeListBuilder.create()
                .texOffs(442, 33).addBox(-0.25F, 1.5F, 21.0F, 0.5F, 3.0F, 2.5F) // canard_1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("wing_2", CubeListBuilder.create()
                .texOffs(471, 0).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 5.5F, 8.0F) // wing_2
                .texOffs(408, 33).addBox(-0.5F, 7.5F, -2.0F, 1.0F, 1.0F, 4.5F) // wing_2_tip
                .texOffs(48, 33).addBox(-1.0F, 2.5F, -3.5F, 2.0F, 1.0F, 9.0F) // wing_2_root
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("canard_2", CubeListBuilder.create()
                .texOffs(450, 33).addBox(-0.25F, 1.5F, 21.0F, 0.5F, 3.0F, 2.5F) // canard_2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("wing_3", CubeListBuilder.create()
                .texOffs(491, 0).addBox(-0.5F, 2.0F, -3.0F, 1.0F, 5.5F, 8.0F) // wing_3
                .texOffs(421, 33).addBox(-0.5F, 7.5F, -2.0F, 1.0F, 1.0F, 4.5F) // wing_3_tip
                .texOffs(72, 33).addBox(-1.0F, 2.5F, -3.5F, 2.0F, 1.0F, 9.0F) // wing_3_root
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        missile.addOrReplaceChild("canard_3", CubeListBuilder.create()
                .texOffs(458, 33).addBox(-0.25F, 1.5F, 21.0F, 0.5F, 3.0F, 2.5F) // canard_3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        booster.addOrReplaceChild("fin_0", CubeListBuilder.create()
                .texOffs(313, 0).addBox(-0.5F, 3.0F, -24.0F, 1.0F, 7.5F, 9.0F) // fin_0
                .texOffs(96, 33).addBox(-0.5F, 10.5F, -24.0F, 1.0F, 0.5F, 9.0F) // fin_0_edge
                .texOffs(268, 33).addBox(-0.5F, 3.0F, -15.0F, 1.0F, 8.0F, 0.5F) // fin_0_lead_edge
                .texOffs(184, 33).addBox(-1.0F, 4.0F, -23.5F, 2.0F, 1.0F, 7.5F) // fin_0_root
                .texOffs(490, 33).addBox(-1.5F, 4.5F, -23.0F, 3.0F, 1.5F, 2.0F) // fin_0_actuator
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        booster.addOrReplaceChild("fin_1", CubeListBuilder.create()
                .texOffs(335, 0).addBox(-0.5F, 3.0F, -24.0F, 1.0F, 7.5F, 9.0F) // fin_1
                .texOffs(118, 33).addBox(-0.5F, 10.5F, -24.0F, 1.0F, 0.5F, 9.0F) // fin_1_edge
                .texOffs(273, 33).addBox(-0.5F, 3.0F, -15.0F, 1.0F, 8.0F, 0.5F) // fin_1_lead_edge
                .texOffs(205, 33).addBox(-1.0F, 4.0F, -23.5F, 2.0F, 1.0F, 7.5F) // fin_1_root
                .texOffs(502, 33).addBox(-1.5F, 4.5F, -23.0F, 3.0F, 1.5F, 2.0F) // fin_1_actuator
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        booster.addOrReplaceChild("fin_2", CubeListBuilder.create()
                .texOffs(357, 0).addBox(-0.5F, 3.0F, -24.0F, 1.0F, 7.5F, 9.0F) // fin_2
                .texOffs(140, 33).addBox(-0.5F, 10.5F, -24.0F, 1.0F, 0.5F, 9.0F) // fin_2_edge
                .texOffs(278, 33).addBox(-0.5F, 3.0F, -15.0F, 1.0F, 8.0F, 0.5F) // fin_2_lead_edge
                .texOffs(226, 33).addBox(-1.0F, 4.0F, -23.5F, 2.0F, 1.0F, 7.5F) // fin_2_root
                .texOffs(0, 45).addBox(-1.5F, 4.5F, -23.0F, 3.0F, 1.5F, 2.0F) // fin_2_actuator
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        booster.addOrReplaceChild("fin_3", CubeListBuilder.create()
                .texOffs(379, 0).addBox(-0.5F, 3.0F, -24.0F, 1.0F, 7.5F, 9.0F) // fin_3
                .texOffs(162, 33).addBox(-0.5F, 10.5F, -24.0F, 1.0F, 0.5F, 9.0F) // fin_3_edge
                .texOffs(283, 33).addBox(-0.5F, 3.0F, -15.0F, 1.0F, 8.0F, 0.5F) // fin_3_lead_edge
                .texOffs(247, 33).addBox(-1.0F, 4.0F, -23.5F, 2.0F, 1.0F, 7.5F) // fin_3_root
                .texOffs(12, 45).addBox(-1.5F, 4.5F, -23.0F, 3.0F, 1.5F, 2.0F) // fin_3_actuator
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        return LayerDefinition.create(mesh, 512, 512);
    }



    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }

    /** Shows or hides the booster group (hide it after separation and spawn a NevaBoosterModel instead). */
    public void setBoosterVisible(boolean visible) {
        this.booster.visible = visible;
    }
}
