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
 * Mk 106 booster on its own (spent booster), same coordinates as inside TomahawkMissileModel.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 13 cubes in 1 parts.
 * Texture: tomahawk_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_tomahawk_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class TomahawkBoosterModel {
    public static final String TEXTURE_FILE = "tomahawk_missile.png";
    /** Same axis height as TomahawkMissileModel.AXIS_Y_PX. */
    public static final float AXIS_Y_PX = -5.8336f;

    private final ModelPart root;
    private final ModelPart booster;

    public TomahawkBoosterModel(ModelPart root) {
        this.root = root;
        this.booster = root.getChild("booster");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("booster", CubeListBuilder.create()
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
                , PartPose.offset(0.0F, -5.8336F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }



    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
