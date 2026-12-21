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
 * AIM-120A AMRAAM missile (NASAMS).
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 44 cubes in 9 parts.
 * Texture: amraam_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_amraam_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class AmraamMissileModel {
    public static final String TEXTURE_FILE = "amraam_missile.png";
    /** Y of the flight axis (lowest fin tip touches Y = 0 when lying on the ground), px. */
    public static final float AXIS_Y_PX = -4.0659f;
    /** Body half-width and fin tip radius (X configuration), px. */
    public static final float BODY_RADIUS_PX = 1.75f;
    public static final float FIN_RADIUS_PX = 5.5f;
    /** Nose tip and nozzle along the flight axis (+Z is forward), px. */
    public static final float NOSE_Z_PX = 28.0f;
    public static final float TAIL_Z_PX = -18.5f;

    private final ModelPart root;
    private final ModelPart missile;

    public AmraamMissileModel(ModelPart root) {
        this.root = root;
        this.missile = root.getChild("missile");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition missile = root.addOrReplaceChild("missile", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.75F, -1.5F, -17.0F, 3.5F, 3.0F, 39.5F) // body_wide
                .texOffs(88, 0).addBox(-1.0F, -1.75F, -16.75F, 2.0F, 3.5F, 39.0F) // body_tall
                .texOffs(429, 0).addBox(-1.25F, -1.25F, 22.0F, 2.5F, 2.5F, 2.5F) // radome_0
                .texOffs(461, 0).addBox(-1.0F, -1.0F, 24.5F, 2.0F, 2.0F, 1.5F) // radome_1
                .texOffs(81, 45).addBox(-0.75F, -0.75F, 26.0F, 1.5F, 1.5F, 1.0F) // radome_2
                .texOffs(114, 45).addBox(-0.5F, -0.5F, 27.0F, 1.0F, 1.0F, 0.5F) // radome_3
                .texOffs(119, 45).addBox(-0.25F, -0.25F, 27.5F, 0.5F, 0.5F, 0.5F) // radome_4
                .texOffs(372, 0).addBox(-2.0F, -2.0F, 2.5F, 4.0F, 4.0F, 1.5F) // clamp
                .texOffs(68, 45).addBox(-2.25F, -0.75F, 2.75F, 4.5F, 1.5F, 1.0F) // clamp_bolts
                .texOffs(470, 0).addBox(-1.5F, -1.5F, -17.5F, 3.0F, 3.0F, 0.5F) // nozzle_ring
                .texOffs(479, 0).addBox(-1.25F, -1.25F, -18.5F, 2.5F, 2.5F, 1.0F) // nozzle
                .texOffs(100, 45).addBox(-0.5F, -2.25F, 5.0F, 1.0F, 0.5F, 1.5F) // lug_front
                .texOffs(107, 45).addBox(-0.5F, -2.25F, -9.0F, 1.0F, 0.5F, 1.5F) // lug_rear
                .texOffs(172, 0).addBox(-0.25F, -2.25F, -7.5F, 0.5F, 0.5F, 12.5F) // raceway
                .texOffs(88, 45).addBox(-2.25F, -0.5F, 15.0F, 0.5F, 1.0F, 1.5F) // antenna_bump
                .texOffs(488, 0).addBox(-2.25F, -0.5F, -16.0F, 0.5F, 1.0F, 3.0F) // actuator_side
                .texOffs(441, 0).addBox(-0.5F, -2.25F, -16.0F, 1.0F, 0.5F, 3.0F) // actuator_vert
                .texOffs(94, 45).addBox(1.75F, -0.5F, 15.0F, 0.5F, 1.0F, 1.5F) // antenna_bump
                .texOffs(497, 0).addBox(1.75F, -0.5F, -16.0F, 0.5F, 1.0F, 3.0F) // actuator_side
                .texOffs(451, 0).addBox(-0.5F, 1.75F, -16.0F, 1.0F, 0.5F, 3.0F) // actuator_vert
                , PartPose.offset(0.0F, -4.0659F, 0.0F));
        missile.addOrReplaceChild("wing_0", CubeListBuilder.create()
                .texOffs(200, 0).addBox(-0.25F, 1.5F, 3.5F, 0.5F, 1.5F, 6.5F) // wing_0_root
                .texOffs(320, 0).addBox(-0.25F, 3.0F, 3.75F, 0.5F, 1.5F, 5.0F) // wing_0_mid
                .texOffs(0, 45).addBox(-0.25F, 4.5F, 4.0F, 0.5F, 1.0F, 3.0F) // wing_0_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("tail_0", CubeListBuilder.create()
                .texOffs(264, 0).addBox(-0.25F, 1.5F, -16.9F, 0.5F, 1.5F, 5.5F) // tail_0_root
                .texOffs(385, 0).addBox(-0.25F, 3.0F, -16.75F, 0.5F, 1.5F, 4.0F) // tail_0_mid
                .texOffs(36, 45).addBox(-0.25F, 4.5F, -16.5F, 0.5F, 1.0F, 2.5F) // tail_0_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        missile.addOrReplaceChild("wing_1", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-0.25F, 1.5F, 3.5F, 0.5F, 1.5F, 6.5F) // wing_1_root
                .texOffs(333, 0).addBox(-0.25F, 3.0F, 3.75F, 0.5F, 1.5F, 5.0F) // wing_1_mid
                .texOffs(9, 45).addBox(-0.25F, 4.5F, 4.0F, 0.5F, 1.0F, 3.0F) // wing_1_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("tail_1", CubeListBuilder.create()
                .texOffs(278, 0).addBox(-0.25F, 1.5F, -16.9F, 0.5F, 1.5F, 5.5F) // tail_1_root
                .texOffs(396, 0).addBox(-0.25F, 3.0F, -16.75F, 0.5F, 1.5F, 4.0F) // tail_1_mid
                .texOffs(44, 45).addBox(-0.25F, 4.5F, -16.5F, 0.5F, 1.0F, 2.5F) // tail_1_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));
        missile.addOrReplaceChild("wing_2", CubeListBuilder.create()
                .texOffs(232, 0).addBox(-0.25F, 1.5F, 3.5F, 0.5F, 1.5F, 6.5F) // wing_2_root
                .texOffs(346, 0).addBox(-0.25F, 3.0F, 3.75F, 0.5F, 1.5F, 5.0F) // wing_2_mid
                .texOffs(18, 45).addBox(-0.25F, 4.5F, 4.0F, 0.5F, 1.0F, 3.0F) // wing_2_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("tail_2", CubeListBuilder.create()
                .texOffs(292, 0).addBox(-0.25F, 1.5F, -16.9F, 0.5F, 1.5F, 5.5F) // tail_2_root
                .texOffs(407, 0).addBox(-0.25F, 3.0F, -16.75F, 0.5F, 1.5F, 4.0F) // tail_2_mid
                .texOffs(52, 45).addBox(-0.25F, 4.5F, -16.5F, 0.5F, 1.0F, 2.5F) // tail_2_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.927F));
        missile.addOrReplaceChild("wing_3", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-0.25F, 1.5F, 3.5F, 0.5F, 1.5F, 6.5F) // wing_3_root
                .texOffs(359, 0).addBox(-0.25F, 3.0F, 3.75F, 0.5F, 1.5F, 5.0F) // wing_3_mid
                .texOffs(27, 45).addBox(-0.25F, 4.5F, 4.0F, 0.5F, 1.0F, 3.0F) // wing_3_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        missile.addOrReplaceChild("tail_3", CubeListBuilder.create()
                .texOffs(306, 0).addBox(-0.25F, 1.5F, -16.9F, 0.5F, 1.5F, 5.5F) // tail_3_root
                .texOffs(418, 0).addBox(-0.25F, 3.0F, -16.75F, 0.5F, 1.5F, 4.0F) // tail_3_mid
                .texOffs(60, 45).addBox(-0.25F, 4.5F, -16.5F, 0.5F, 1.0F, 2.5F) // tail_3_tip
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.4978F));
        return LayerDefinition.create(mesh, 512, 512);
    }



    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
