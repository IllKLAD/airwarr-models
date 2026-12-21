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
 * Trembita pulsejet cruise missile with the jettisonable solid booster.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 41 cubes in 3 parts.
 * Texture: trembita_missile.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_trembita_missile_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class TrembitaMissileModel {
    public static final String TEXTURE_FILE = "trembita_missile.png";
    public static final float PULSEJET_NOZZLE_Y_PX = -6.5f;
    public static final float PULSEJET_NOZZLE_Z_PX = -25.0f;
    public static final float BOOSTER_NOZZLE_Y_PX = 5.2f;
    public static final float BOOSTER_NOZZLE_Z_PX = -25.0f;
    public static final float FUSELAGE_BELLY_Y_PX = 3.5f;
    /** Same UV layout, decoy marking: bind this texture instead of TEXTURE_FILE for a decoy. */
    public static final String DECOY_TEXTURE_FILE = "trembita_decoy.png";

    private final ModelPart root;
    private final ModelPart missile;
    private final ModelPart booster;

    public TrembitaMissileModel(ModelPart root) {
        this.root = root;
        this.missile = root.getChild("missile");
        this.booster = root.getChild("missile").getChild("booster");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition missile = root.addOrReplaceChild("missile", CubeListBuilder.create()
                .texOffs(79, 0).addBox(-3.5F, -3.0F, -17.0F, 7.0F, 6.0F, 34.0F) // fuselage_wide
                .texOffs(0, 0).addBox(-2.5F, -3.5F, -16.75F, 5.0F, 7.0F, 33.5F) // fuselage_tall
                .texOffs(420, 0).addBox(-3.0F, -2.75F, 17.0F, 6.0F, 5.5F, 3.0F) // nose_0
                .texOffs(497, 0).addBox(-2.5F, -2.25F, 20.0F, 5.0F, 4.5F, 2.5F) // nose_1
                .texOffs(290, 43).addBox(-1.75F, -1.5F, 22.5F, 3.5F, 3.0F, 1.5F) // nose_2
                .texOffs(387, 43).addBox(-1.0F, -1.0F, 24.0F, 2.0F, 2.0F, 1.0F) // nose_3
                .texOffs(440, 0).addBox(-3.0F, -2.75F, -20.0F, 6.0F, 5.5F, 3.0F) // tail_0
                .texOffs(205, 43).addBox(-2.25F, -2.0F, -22.0F, 4.5F, 4.0F, 2.0F) // tail_1
                .texOffs(15, 43).addBox(-0.25F, -5.5F, -21.5F, 0.5F, 3.0F, 3.5F) // tail_fin
                .texOffs(403, 43).addBox(-0.25F, -4.5F, 14.0F, 0.5F, 1.5F, 1.5F) // antenna
                .texOffs(369, 43).addBox(-0.75F, -5.0F, -9.0F, 1.5F, 2.0F, 2.0F) // pylon
                .texOffs(378, 43).addBox(-0.75F, -4.0F, 11.0F, 1.5F, 1.0F, 2.0F) // pylon
                .texOffs(65, 43).addBox(-13.5F, 2.25F, 8.0F, 11.0F, 0.5F, 5.5F) // wing_front_l
                .texOffs(234, 43).addBox(-15.0F, 2.25F, 8.5F, 1.5F, 0.5F, 4.5F) // wing_tip_front_l
                .texOffs(25, 43).addBox(-15.5F, -0.75F, 8.5F, 0.5F, 3.5F, 3.5F) // winglet_front_l
                .texOffs(100, 43).addBox(2.5F, 2.25F, 8.0F, 11.0F, 0.5F, 5.5F) // wing_front_r
                .texOffs(248, 43).addBox(13.5F, 2.25F, 8.5F, 1.5F, 0.5F, 4.5F) // wing_tip_front_r
                .texOffs(35, 43).addBox(15.0F, -0.75F, 8.5F, 0.5F, 3.5F, 3.5F) // winglet_front_r
                .texOffs(135, 43).addBox(-13.5F, -3.25F, -12.0F, 11.0F, 0.5F, 5.5F) // wing_rear_l
                .texOffs(262, 43).addBox(-15.0F, -3.25F, -11.5F, 1.5F, 0.5F, 4.5F) // wing_tip_rear_l
                .texOffs(45, 43).addBox(-15.5F, -6.25F, -11.5F, 0.5F, 3.5F, 3.5F) // winglet_rear_l
                .texOffs(170, 43).addBox(2.5F, -3.25F, -12.0F, 11.0F, 0.5F, 5.5F) // wing_rear_r
                .texOffs(276, 43).addBox(13.5F, -3.25F, -11.5F, 1.5F, 0.5F, 4.5F) // wing_tip_rear_r
                .texOffs(55, 43).addBox(15.0F, -6.25F, -11.5F, 0.5F, 3.5F, 3.5F) // winglet_rear_r
                , PartPose.ZERO);
        missile.addOrReplaceChild("booster", CubeListBuilder.create()
                .texOffs(280, 0).addBox(-1.75F, 3.95F, -21.0F, 3.5F, 2.5F, 21.0F) // booster_wide
                .texOffs(331, 0).addBox(-1.25F, 3.45F, -20.75F, 2.5F, 3.5F, 20.5F) // booster_tall
                .texOffs(350, 43).addBox(-1.25F, 3.95F, 0.0F, 2.5F, 2.5F, 1.5F) // booster_dome
                .texOffs(395, 43).addBox(-1.0F, 4.2F, -22.0F, 2.0F, 2.0F, 1.0F) // booster_throat
                .texOffs(0, 43).addBox(-1.75F, 3.45F, -25.0F, 3.5F, 3.5F, 3.0F) // booster_bell
                .texOffs(326, 43).addBox(-2.0F, 3.5F, -15.5F, 4.0F, 4.0F, 1.0F) // booster_strap
                .texOffs(338, 43).addBox(-2.0F, 3.5F, -4.5F, 4.0F, 4.0F, 1.0F) // booster_strap
                , PartPose.ZERO);
        missile.addOrReplaceChild("pulsejet", CubeListBuilder.create()
                .texOffs(220, 0).addBox(-1.5F, -1.0F, -25.0F, 3.0F, 2.0F, 26.0F) // pj_tube_wide
                .texOffs(163, 0).addBox(-1.0F, -1.5F, -24.75F, 2.0F, 3.0F, 25.5F) // pj_tube_tall
                .texOffs(360, 43).addBox(-1.25F, -1.25F, -25.5F, 2.5F, 2.5F, 1.0F) // pj_nozzle
                .texOffs(302, 43).addBox(-2.0F, -2.0F, 1.0F, 4.0F, 4.0F, 1.0F) // pj_joint
                .texOffs(477, 0).addBox(-1.5F, -1.0F, 2.0F, 3.0F, 2.0F, 6.0F) // pj_mid_wide
                .texOffs(460, 0).addBox(-1.0F, -1.5F, 2.25F, 2.0F, 3.0F, 5.5F) // pj_mid_tall
                .texOffs(220, 43).addBox(-2.0F, -2.0F, 8.0F, 4.0F, 4.0F, 2.0F) // pj_flare
                .texOffs(398, 0).addBox(-2.5F, -2.0F, 10.0F, 5.0F, 4.0F, 5.0F) // pj_bulb_wide
                .texOffs(379, 0).addBox(-2.0F, -2.5F, 10.25F, 4.0F, 5.0F, 4.5F) // pj_bulb_tall
                .texOffs(314, 43).addBox(-1.75F, -1.75F, 15.0F, 3.5F, 3.5F, 1.5F) // pj_intake
                , PartPose.offset(0.0F, -6.5F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /** @param boosterVisible show the solid booster under the tail (hide it after separation). */
    public void setupAnim(boolean boosterVisible) {
        this.booster.visible = boosterVisible;
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
