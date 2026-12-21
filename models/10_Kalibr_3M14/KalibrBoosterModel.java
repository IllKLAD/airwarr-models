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
 * 3M-14 booster on its own (spent booster), same coordinates as inside KalibrMissileModel.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 14 cubes in 5 parts.
 * Texture: kalibr_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_kalibr_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class KalibrBoosterModel {
    public static final String TEXTURE_FILE = "kalibr_missile.png";
    /** Same axis height as KalibrMissileModel.AXIS_Y_PX. */
    public static final float AXIS_Y_PX = -5.1265f;

    private final ModelPart root;
    private final ModelPart booster;

    public KalibrBoosterModel(ModelPart root) {
        this.root = root;
        this.booster = root.getChild("booster");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition booster = root.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(273, 0).addBox(-2.75F, -1.5F, -28.5F, 5.5F, 3.0F, 6.5F) // booster_wide
                .texOffs(235, 0).addBox(-1.5F, -2.75F, -28.25F, 3.0F, 5.5F, 6.0F) // booster_tall
                .texOffs(299, 0).addBox(-2.25F, -2.25F, -28.0F, 4.5F, 4.5F, 5.5F) // booster_core
                .texOffs(455, 0).addBox(-3.0F, -3.0F, -23.25F, 6.0F, 6.0F, 0.5F) // booster_ring
                .texOffs(118, 42).addBox(-2.0F, -2.0F, -29.5F, 4.0F, 4.0F, 1.0F) // booster_nozzle
                .texOffs(243, 42).addBox(-0.5F, -3.25F, -27.0F, 1.0F, 0.5F, 1.5F) // booster_lug
                , PartPose.offset(0.0F, -5.1265F, 0.0F));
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



    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
