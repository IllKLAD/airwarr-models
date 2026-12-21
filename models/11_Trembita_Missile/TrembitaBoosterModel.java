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
 * Trembita solid booster on its own (spent booster), same coordinates as inside TrembitaMissileModel.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 7 cubes in 1 parts.
 * Texture: trembita_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_trembita_missile_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class TrembitaBoosterModel {
    public static final String TEXTURE_FILE = "trembita_missile.png";
    public static final float BOOSTER_NOZZLE_Y_PX = 5.2f;
    public static final float BOOSTER_NOZZLE_Z_PX = -25.0f;

    private final ModelPart root;
    private final ModelPart booster;

    public TrembitaBoosterModel(ModelPart root) {
        this.root = root;
        this.booster = root.getChild("booster");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(280, 0).addBox(-1.75F, 3.95F, -21.0F, 3.5F, 2.5F, 21.0F) // booster_wide
                .texOffs(331, 0).addBox(-1.25F, 3.45F, -20.75F, 2.5F, 3.5F, 20.5F) // booster_tall
                .texOffs(350, 43).addBox(-1.25F, 3.95F, 0.0F, 2.5F, 2.5F, 1.5F) // booster_dome
                .texOffs(395, 43).addBox(-1.0F, 4.2F, -22.0F, 2.0F, 2.0F, 1.0F) // booster_throat
                .texOffs(0, 43).addBox(-1.75F, 3.45F, -25.0F, 3.5F, 3.5F, 3.0F) // booster_bell
                .texOffs(326, 43).addBox(-2.0F, 3.5F, -15.5F, 4.0F, 4.0F, 1.0F) // booster_strap
                .texOffs(338, 43).addBox(-2.0F, 3.5F, -4.5F, 4.0F, 4.0F, 1.0F) // booster_strap
                , PartPose.ZERO);
        return LayerDefinition.create(mesh, 512, 512);
    }



    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
