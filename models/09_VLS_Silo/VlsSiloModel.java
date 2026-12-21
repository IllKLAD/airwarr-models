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
 * Underground 8-cell VLS silo: surface plate with 8 hatches, X-truss, hollow launch tubes.
 * Native Minecraft 1.21.1 (NeoForge 21.1.176) model: 188 cubes in 148 parts.
 * Texture: vls_silo.png, 1024x1024 PNG for a 512x512 UV space (every cube has its own UV island).
 * GENERATED from the BOXES table in gen_vls_silo_texture.py, do not edit by hand.
 *
 * Coordinates: Y = 0 is the ground, negative Y is UP, +Z is the front.
 * The renderer applies translate(0.5, 0.0, 0.5) and scale(-1, -1, 1).
 */
public class VlsSiloModel {
    public static final String TEXTURE_FILE = "vls_silo.png";
    /** Cell i: col = i % 2 -> COL_X_PX[col], row = i / 2 -> ROW_Z_PX[row] (Y = 0 is the ground, the silo goes to +144). */
    public static final float[] COL_X_PX = {-14.5f, 14.5f};
    public static final float[] ROW_Z_PX = {-46.5f, -15.5f, 15.5f, 46.5f};
    public static final int CELLS = 8;
    public static final float HATCH_OPEN_DEG = 105.0f;
    /** Launch tubes: inner apothem of the octagon and the depth range (Y down), px. */
    public static final float TUBE_INNER_PX = 9.0f;
    public static final float TUBE_TOP_Y_PX = 2.0f;
    public static final float TUBE_BOTTOM_Y_PX = 96.0f;
    public static final float DEPTH_PX = 144.0f;

    private final ModelPart root;
    private final ModelPart truss;
    private final ModelPart tubes;
    private final ModelPart top;
    private final ModelPart[] hatches = new ModelPart[CELLS];
    private final ModelPart[] missiles = new ModelPart[CELLS];

    public VlsSiloModel(ModelPart root) {
        this.root = root;
        this.truss = root.getChild("truss");
        this.tubes = root.getChild("tubes");
        this.top = root.getChild("top");
        this.hatches[0] = root.getChild("top").getChild("hatch_0");
        this.missiles[0] = root.getChild("tubes").getChild("tube_0").getChild("missile_0");
        this.hatches[1] = root.getChild("top").getChild("hatch_1");
        this.missiles[1] = root.getChild("tubes").getChild("tube_1").getChild("missile_1");
        this.hatches[2] = root.getChild("top").getChild("hatch_2");
        this.missiles[2] = root.getChild("tubes").getChild("tube_2").getChild("missile_2");
        this.hatches[3] = root.getChild("top").getChild("hatch_3");
        this.missiles[3] = root.getChild("tubes").getChild("tube_3").getChild("missile_3");
        this.hatches[4] = root.getChild("top").getChild("hatch_4");
        this.missiles[4] = root.getChild("tubes").getChild("tube_4").getChild("missile_4");
        this.hatches[5] = root.getChild("top").getChild("hatch_5");
        this.missiles[5] = root.getChild("tubes").getChild("tube_5").getChild("missile_5");
        this.hatches[6] = root.getChild("top").getChild("hatch_6");
        this.missiles[6] = root.getChild("tubes").getChild("tube_6").getChild("missile_6");
        this.hatches[7] = root.getChild("top").getChild("hatch_7");
        this.missiles[7] = root.getChild("tubes").getChild("tube_7").getChild("missile_7");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition truss = root.addOrReplaceChild("truss", CubeListBuilder.create()
                .texOffs(389, 0).addBox(-30.0F, 2.0F, -62.0F, 2.0F, 94.5F, 2.0F) // corner_post
                .texOffs(399, 0).addBox(-30.0F, 2.0F, 60.0F, 2.0F, 94.5F, 2.0F) // corner_post
                .texOffs(409, 0).addBox(28.0F, 2.0F, -62.0F, 2.0F, 94.5F, 2.0F) // corner_post
                .texOffs(419, 0).addBox(28.0F, 2.0F, 60.0F, 2.0F, 94.5F, 2.0F) // corner_post
                .texOffs(429, 0).addBox(-30.0F, 2.0F, -1.0F, 2.0F, 94.5F, 2.0F) // mid_post
                .texOffs(439, 0).addBox(28.0F, 2.0F, -1.0F, 2.0F, 94.5F, 2.0F) // mid_post
                .texOffs(318, 487).addBox(-28.0F, 2.5F, -61.75F, 56.0F, 1.5F, 1.5F) // girt_z
                .texOffs(318, 492).addBox(-28.0F, 2.5F, 60.25F, 56.0F, 1.5F, 1.5F) // girt_z
                .texOffs(0, 494).addBox(-28.0F, 48.25F, -61.75F, 56.0F, 1.5F, 1.5F) // girt_z
                .texOffs(117, 495).addBox(-28.0F, 48.25F, 60.25F, 56.0F, 1.5F, 1.5F) // girt_z
                .texOffs(234, 497).addBox(-28.0F, 94.5F, -61.75F, 56.0F, 1.5F, 1.5F) // girt_z
                .texOffs(351, 497).addBox(-28.0F, 94.5F, 60.25F, 56.0F, 1.5F, 1.5F) // girt_z
                , PartPose.ZERO);
        PartDefinition tubes = root.addOrReplaceChild("tubes", CubeListBuilder.create()
                .texOffs(449, 0).addBox(-0.75F, 2.0F, -31.75F, 1.5F, 94.5F, 1.5F) // copper_pipe
                .texOffs(457, 0).addBox(-0.75F, 2.0F, -0.75F, 1.5F, 94.5F, 1.5F) // copper_pipe
                .texOffs(465, 0).addBox(-0.75F, 2.0F, 30.25F, 1.5F, 94.5F, 1.5F) // copper_pipe
                , PartPose.ZERO);
        PartDefinition top = root.addOrReplaceChild("top", CubeListBuilder.create()
                .texOffs(254, 478).addBox(-29.0F, -2.0F, -64.0F, 58.0F, 4.0F, 3.0F) // frame_end
                .texOffs(378, 478).addBox(-29.0F, -2.0F, 61.0F, 58.0F, 4.0F, 3.0F) // frame_end
                .texOffs(220, 500).addBox(-31.5F, -3.0F, -31.0F, 2.0F, 1.0F, 2.0F) // stud_side
                .texOffs(230, 502).addBox(-16.0F, -3.0F, -63.5F, 2.0F, 1.0F, 2.0F) // stud_end
                .texOffs(240, 502).addBox(-31.5F, -3.0F, 29.0F, 2.0F, 1.0F, 2.0F) // stud_side
                .texOffs(250, 502).addBox(-16.0F, -3.0F, 61.5F, 2.0F, 1.0F, 2.0F) // stud_end
                .texOffs(260, 502).addBox(29.5F, -3.0F, -31.0F, 2.0F, 1.0F, 2.0F) // stud_side
                .texOffs(270, 502).addBox(14.0F, -3.0F, -63.5F, 2.0F, 1.0F, 2.0F) // stud_end
                .texOffs(280, 502).addBox(29.5F, -3.0F, 29.0F, 2.0F, 1.0F, 2.0F) // stud_side
                .texOffs(290, 502).addBox(14.0F, -3.0F, 61.5F, 2.0F, 1.0F, 2.0F) // stud_end
                .texOffs(84, 478).addBox(-27.0F, -1.5F, -61.0F, 54.0F, 3.5F, 2.0F) // brass_strip_end
                .texOffs(0, 486).addBox(-27.0F, -1.5F, 59.0F, 54.0F, 3.5F, 2.0F) // brass_strip_end
                , PartPose.ZERO);
        truss.addOrReplaceChild("girt_x0_l", CubeListBuilder.create()
                .texOffs(275, 0).addBox(-29.75F, -60.0F, -4.0F, 1.5F, 120.0F, 1.5F) // girt_x0_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("girt_x0_r", CubeListBuilder.create()
                .texOffs(283, 0).addBox(28.25F, -60.0F, -4.0F, 1.5F, 120.0F, 1.5F) // girt_x0_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("girt_x1_l", CubeListBuilder.create()
                .texOffs(291, 0).addBox(-29.75F, -60.0F, -49.75F, 1.5F, 120.0F, 1.5F) // girt_x1_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("girt_x1_r", CubeListBuilder.create()
                .texOffs(299, 0).addBox(28.25F, -60.0F, -49.75F, 1.5F, 120.0F, 1.5F) // girt_x1_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("girt_x2_l", CubeListBuilder.create()
                .texOffs(307, 0).addBox(-29.75F, -60.0F, -96.0F, 1.5F, 120.0F, 1.5F) // girt_x2_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("girt_x2_r", CubeListBuilder.create()
                .texOffs(315, 0).addBox(28.25F, -60.0F, -96.0F, 1.5F, 120.0F, 1.5F) // girt_x2_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_0", CubeListBuilder.create()
                .texOffs(463, 292).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_0
                , PartPose.offsetAndRotation(-29.0F, 2.75F, -60.0F, 0.9139F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_1", CubeListBuilder.create()
                .texOffs(435, 293).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_1
                , PartPose.offsetAndRotation(-29.0F, 2.75F, -1.0F, 0.9139F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_2", CubeListBuilder.create()
                .texOffs(369, 317).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_2
                , PartPose.offsetAndRotation(-29.0F, 2.75F, 1.0F, 0.9139F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_3", CubeListBuilder.create()
                .texOffs(297, 318).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_3
                , PartPose.offsetAndRotation(-29.0F, 2.75F, 60.0F, 0.9139F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_4", CubeListBuilder.create()
                .texOffs(303, 318).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_4
                , PartPose.offsetAndRotation(29.0F, 2.75F, -60.0F, 0.9139F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_5", CubeListBuilder.create()
                .texOffs(240, 322).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_5
                , PartPose.offsetAndRotation(29.0F, 2.75F, -1.0F, 0.9139F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_6", CubeListBuilder.create()
                .texOffs(246, 322).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_6
                , PartPose.offsetAndRotation(29.0F, 2.75F, 1.0F, 0.9139F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_7", CubeListBuilder.create()
                .texOffs(60, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_7
                , PartPose.offsetAndRotation(29.0F, 2.75F, 60.0F, 0.9139F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_short_8", CubeListBuilder.create()
                .texOffs(114, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_8
                , PartPose.offsetAndRotation(-28.0F, 2.75F, -61.0F, 0.8885F, 1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_9", CubeListBuilder.create()
                .texOffs(120, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_9
                , PartPose.offsetAndRotation(28.0F, 2.75F, -61.0F, 0.8885F, -1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_10", CubeListBuilder.create()
                .texOffs(126, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_10
                , PartPose.offsetAndRotation(-28.0F, 2.75F, 61.0F, 0.8885F, 1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_11", CubeListBuilder.create()
                .texOffs(132, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_11
                , PartPose.offsetAndRotation(28.0F, 2.75F, 61.0F, 0.8885F, -1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_long_12", CubeListBuilder.create()
                .texOffs(66, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_12
                , PartPose.offsetAndRotation(-29.0F, 49.75F, -60.0F, 0.9086F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_13", CubeListBuilder.create()
                .texOffs(72, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_13
                , PartPose.offsetAndRotation(-29.0F, 49.75F, -1.0F, 0.9086F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_14", CubeListBuilder.create()
                .texOffs(78, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_14
                , PartPose.offsetAndRotation(-29.0F, 49.75F, 1.0F, 0.9086F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_15", CubeListBuilder.create()
                .texOffs(84, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_15
                , PartPose.offsetAndRotation(-29.0F, 49.75F, 60.0F, 0.9086F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_16", CubeListBuilder.create()
                .texOffs(90, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_16
                , PartPose.offsetAndRotation(29.0F, 49.75F, -60.0F, 0.9086F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_17", CubeListBuilder.create()
                .texOffs(96, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_17
                , PartPose.offsetAndRotation(29.0F, 49.75F, -1.0F, 0.9086F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_long_18", CubeListBuilder.create()
                .texOffs(102, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_18
                , PartPose.offsetAndRotation(29.0F, 49.75F, 1.0F, 0.9086F, 0.0F, 0.0F));
        truss.addOrReplaceChild("brace_long_19", CubeListBuilder.create()
                .texOffs(108, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 74.5F, 1.0F) // brace_long_19
                , PartPose.offsetAndRotation(29.0F, 49.75F, 60.0F, 0.9086F, 3.1416F, 0.0F));
        truss.addOrReplaceChild("brace_short_20", CubeListBuilder.create()
                .texOffs(138, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_20
                , PartPose.offsetAndRotation(-28.0F, 49.75F, -61.0F, 0.8831F, 1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_21", CubeListBuilder.create()
                .texOffs(144, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_21
                , PartPose.offsetAndRotation(28.0F, 49.75F, -61.0F, 0.8831F, -1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_22", CubeListBuilder.create()
                .texOffs(150, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_22
                , PartPose.offsetAndRotation(-28.0F, 49.75F, 61.0F, 0.8831F, 1.5708F, 0.0F));
        truss.addOrReplaceChild("brace_short_23", CubeListBuilder.create()
                .texOffs(156, 368).addBox(-0.4F, 0.0F, -0.5F, 1.0F, 72.0F, 1.0F) // brace_short_23
                , PartPose.offsetAndRotation(28.0F, 49.75F, 61.0F, 0.8831F, -1.5708F, 0.0F));
        truss.addOrReplaceChild("plenum", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-30.0F, -62.0F, -144.0F, 60.0F, 124.0F, 47.5F) // plenum
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition tube0 = tubes.addOrReplaceChild("tube_0", CubeListBuilder.create(), PartPose.offset(-14.5F, 0.0F, -46.5F));
        tube0.addOrReplaceChild("tube_0_wall0", CubeListBuilder.create()
                .texOffs(473, 0).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall0
                , PartPose.ZERO);
        tube0.addOrReplaceChild("tube_0_wall1", CubeListBuilder.create()
                .texOffs(493, 0).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall2", CubeListBuilder.create()
                .texOffs(473, 97).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall3", CubeListBuilder.create()
                .texOffs(493, 97).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall4", CubeListBuilder.create()
                .texOffs(449, 98).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall5", CubeListBuilder.create()
                .texOffs(389, 99).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall6", CubeListBuilder.create()
                .texOffs(409, 99).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube0.addOrReplaceChild("tube_0_wall7", CubeListBuilder.create()
                .texOffs(429, 99).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_0_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube0.addOrReplaceChild("missile_0", CubeListBuilder.create()
                .texOffs(162, 368).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_0_body
                .texOffs(469, 460).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_0_nose
                , PartPose.ZERO);
        PartDefinition tube1 = tubes.addOrReplaceChild("tube_1", CubeListBuilder.create(), PartPose.offset(14.5F, 0.0F, -46.5F));
        tube1.addOrReplaceChild("tube_1_wall0", CubeListBuilder.create()
                .texOffs(323, 123).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall0
                , PartPose.ZERO);
        tube1.addOrReplaceChild("tube_1_wall1", CubeListBuilder.create()
                .texOffs(343, 123).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall2", CubeListBuilder.create()
                .texOffs(363, 123).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall3", CubeListBuilder.create()
                .texOffs(275, 124).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall4", CubeListBuilder.create()
                .texOffs(295, 124).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall5", CubeListBuilder.create()
                .texOffs(249, 128).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall6", CubeListBuilder.create()
                .texOffs(217, 134).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube1.addOrReplaceChild("tube_1_wall7", CubeListBuilder.create()
                .texOffs(0, 174).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_1_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube1.addOrReplaceChild("missile_1", CubeListBuilder.create()
                .texOffs(463, 388).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_1_body
                .texOffs(487, 460).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_1_nose
                , PartPose.ZERO);
        PartDefinition tube2 = tubes.addOrReplaceChild("tube_2", CubeListBuilder.create(), PartPose.offset(-14.5F, 0.0F, -15.5F));
        tube2.addOrReplaceChild("tube_2_wall0", CubeListBuilder.create()
                .texOffs(20, 174).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall0
                , PartPose.ZERO);
        tube2.addOrReplaceChild("tube_2_wall1", CubeListBuilder.create()
                .texOffs(40, 174).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall2", CubeListBuilder.create()
                .texOffs(60, 174).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall3", CubeListBuilder.create()
                .texOffs(80, 174).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall4", CubeListBuilder.create()
                .texOffs(100, 174).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall5", CubeListBuilder.create()
                .texOffs(120, 174).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall6", CubeListBuilder.create()
                .texOffs(140, 174).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube2.addOrReplaceChild("tube_2_wall7", CubeListBuilder.create()
                .texOffs(160, 174).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_2_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube2.addOrReplaceChild("missile_2", CubeListBuilder.create()
                .texOffs(435, 389).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_2_body
                .texOffs(398, 462).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_2_nose
                , PartPose.ZERO);
        PartDefinition tube3 = tubes.addOrReplaceChild("tube_3", CubeListBuilder.create(), PartPose.offset(14.5F, 0.0F, -15.5F));
        tube3.addOrReplaceChild("tube_3_wall0", CubeListBuilder.create()
                .texOffs(180, 174).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall0
                , PartPose.ZERO);
        tube3.addOrReplaceChild("tube_3_wall1", CubeListBuilder.create()
                .texOffs(469, 194).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall2", CubeListBuilder.create()
                .texOffs(489, 194).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall3", CubeListBuilder.create()
                .texOffs(449, 195).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall4", CubeListBuilder.create()
                .texOffs(383, 196).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall5", CubeListBuilder.create()
                .texOffs(403, 196).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall6", CubeListBuilder.create()
                .texOffs(423, 196).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube3.addOrReplaceChild("tube_3_wall7", CubeListBuilder.create()
                .texOffs(315, 220).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_3_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube3.addOrReplaceChild("missile_3", CubeListBuilder.create()
                .texOffs(375, 390).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_3_body
                .texOffs(106, 467).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_3_nose
                , PartPose.ZERO);
        PartDefinition tube4 = tubes.addOrReplaceChild("tube_4", CubeListBuilder.create(), PartPose.offset(-14.5F, 0.0F, 15.5F));
        tube4.addOrReplaceChild("tube_4_wall0", CubeListBuilder.create()
                .texOffs(335, 220).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall0
                , PartPose.ZERO);
        tube4.addOrReplaceChild("tube_4_wall1", CubeListBuilder.create()
                .texOffs(355, 220).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall2", CubeListBuilder.create()
                .texOffs(269, 221).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall3", CubeListBuilder.create()
                .texOffs(289, 221).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall4", CubeListBuilder.create()
                .texOffs(237, 225).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall5", CubeListBuilder.create()
                .texOffs(200, 231).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall6", CubeListBuilder.create()
                .texOffs(0, 271).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube4.addOrReplaceChild("tube_4_wall7", CubeListBuilder.create()
                .texOffs(20, 271).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_4_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube4.addOrReplaceChild("missile_4", CubeListBuilder.create()
                .texOffs(401, 390).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_4_body
                .texOffs(124, 467).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_4_nose
                , PartPose.ZERO);
        PartDefinition tube5 = tubes.addOrReplaceChild("tube_5", CubeListBuilder.create(), PartPose.offset(14.5F, 0.0F, 15.5F));
        tube5.addOrReplaceChild("tube_5_wall0", CubeListBuilder.create()
                .texOffs(40, 271).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall0
                , PartPose.ZERO);
        tube5.addOrReplaceChild("tube_5_wall1", CubeListBuilder.create()
                .texOffs(60, 271).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall2", CubeListBuilder.create()
                .texOffs(80, 271).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall3", CubeListBuilder.create()
                .texOffs(100, 271).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall4", CubeListBuilder.create()
                .texOffs(120, 271).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall5", CubeListBuilder.create()
                .texOffs(140, 271).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall6", CubeListBuilder.create()
                .texOffs(160, 271).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube5.addOrReplaceChild("tube_5_wall7", CubeListBuilder.create()
                .texOffs(180, 271).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_5_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube5.addOrReplaceChild("missile_5", CubeListBuilder.create()
                .texOffs(297, 414).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_5_body
                .texOffs(142, 467).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_5_nose
                , PartPose.ZERO);
        PartDefinition tube6 = tubes.addOrReplaceChild("tube_6", CubeListBuilder.create(), PartPose.offset(-14.5F, 0.0F, 46.5F));
        tube6.addOrReplaceChild("tube_6_wall0", CubeListBuilder.create()
                .texOffs(469, 291).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall0
                , PartPose.ZERO);
        tube6.addOrReplaceChild("tube_6_wall1", CubeListBuilder.create()
                .texOffs(489, 291).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall2", CubeListBuilder.create()
                .texOffs(443, 292).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall3", CubeListBuilder.create()
                .texOffs(375, 293).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall4", CubeListBuilder.create()
                .texOffs(395, 293).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall5", CubeListBuilder.create()
                .texOffs(415, 293).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall6", CubeListBuilder.create()
                .texOffs(309, 317).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube6.addOrReplaceChild("tube_6_wall7", CubeListBuilder.create()
                .texOffs(329, 317).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_6_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube6.addOrReplaceChild("missile_6", CubeListBuilder.create()
                .texOffs(323, 414).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_6_body
                .texOffs(48, 470).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_6_nose
                , PartPose.ZERO);
        PartDefinition tube7 = tubes.addOrReplaceChild("tube_7", CubeListBuilder.create(), PartPose.offset(14.5F, 0.0F, 46.5F));
        tube7.addOrReplaceChild("tube_7_wall0", CubeListBuilder.create()
                .texOffs(349, 317).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall0
                , PartPose.ZERO);
        tube7.addOrReplaceChild("tube_7_wall1", CubeListBuilder.create()
                .texOffs(257, 318).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall2", CubeListBuilder.create()
                .texOffs(277, 318).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall3", CubeListBuilder.create()
                .texOffs(220, 322).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall4", CubeListBuilder.create()
                .texOffs(200, 328).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall5", CubeListBuilder.create()
                .texOffs(0, 368).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.927F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall6", CubeListBuilder.create()
                .texOffs(20, 368).addBox(-4.25F, 2.0F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 4.7124F, 0.0F));
        tube7.addOrReplaceChild("tube_7_wall7", CubeListBuilder.create()
                .texOffs(40, 368).addBox(-4.25F, 2.5F, 9.0F, 8.5F, 94.0F, 0.5F) // tube_7_wall7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 5.4978F, 0.0F));
        tube7.addOrReplaceChild("missile_7", CubeListBuilder.create()
                .texOffs(349, 414).addBox(-3.0F, 14.0F, -3.0F, 6.0F, 40.0F, 6.0F) // missile_7_body
                .texOffs(66, 470).addBox(-2.0F, 9.0F, -2.0F, 4.0F, 5.0F, 4.0F) // missile_7_nose
                , PartPose.ZERO);
        tubes.addOrReplaceChild("manifold", CubeListBuilder.create()
                .texOffs(375, 0).addBox(-1.5F, -58.0F, -95.0F, 3.0F, 116.0F, 3.0F) // brass_manifold
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("frame_l", CubeListBuilder.create()
                .texOffs(217, 0).addBox(-32.0F, -64.0F, -2.0F, 3.0F, 128.0F, 4.0F) // frame_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("frame_r", CubeListBuilder.create()
                .texOffs(233, 0).addBox(29.0F, -64.0F, -2.0F, 3.0F, 128.0F, 4.0F) // frame_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("brass_strip_l", CubeListBuilder.create()
                .texOffs(249, 0).addBox(-29.0F, -61.0F, -2.0F, 2.0F, 122.0F, 3.5F) // brass_strip_l
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("brass_strip_r", CubeListBuilder.create()
                .texOffs(262, 0).addBox(27.0F, -61.0F, -2.0F, 2.0F, 122.0F, 3.5F) // brass_strip_r
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_z_-27", CubeListBuilder.create()
                .texOffs(349, 0).addBox(-27.0F, -59.0F, -2.0F, 2.5F, 118.0F, 3.0F) // grid_z_-27
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_z_-4", CubeListBuilder.create()
                .texOffs(323, 0).addBox(-4.5F, -59.0F, -2.0F, 9.0F, 118.0F, 3.0F) // grid_z_-4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_z_24", CubeListBuilder.create()
                .texOffs(362, 0).addBox(24.5F, -59.0F, -2.0F, 2.5F, 118.0F, 3.0F) // grid_z_24
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-59_-24", CubeListBuilder.create()
                .texOffs(198, 479).addBox(-24.5F, -59.0F, -2.0F, 20.0F, 2.5F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-59_4", CubeListBuilder.create()
                .texOffs(114, 486).addBox(4.5F, -59.0F, -2.0F, 20.0F, 2.5F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-36_-24", CubeListBuilder.create()
                .texOffs(421, 460).addBox(-24.5F, -36.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-36_4", CubeListBuilder.create()
                .texOffs(254, 462).addBox(4.5F, -36.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-5_-24", CubeListBuilder.create()
                .texOffs(302, 462).addBox(-24.5F, -5.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_-5_4", CubeListBuilder.create()
                .texOffs(350, 462).addBox(4.5F, -5.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_25_-24", CubeListBuilder.create()
                .texOffs(206, 463).addBox(-24.5F, 25.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_25_4", CubeListBuilder.create()
                .texOffs(0, 465).addBox(4.5F, 25.5F, -2.0F, 20.0F, 11.0F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_56_-24", CubeListBuilder.create()
                .texOffs(162, 487).addBox(-24.5F, 56.5F, -2.0F, 20.0F, 2.5F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        top.addOrReplaceChild("grid_x_56_4", CubeListBuilder.create()
                .texOffs(210, 487).addBox(4.5F, 56.5F, -2.0F, 20.0F, 2.5F, 3.0F) // grid_x
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch0 = top.addOrReplaceChild("hatch_0", CubeListBuilder.create()
                .texOffs(468, 487).addBox(0.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_0_arm
                .texOffs(468, 492).addBox(0.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_0_arm
                .texOffs(502, 471).addBox(17.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_0_handle
                , PartPose.offset(-25.0F, -1.0F, -46.5F));
        hatch0.addOrReplaceChild("hatch_0_plate", CubeListBuilder.create()
                .texOffs(240, 415).addBox(0.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_0
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch1 = top.addOrReplaceChild("hatch_1", CubeListBuilder.create()
                .texOffs(488, 492).addBox(-7.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_1_arm
                .texOffs(468, 497).addBox(-7.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_1_arm
                .texOffs(502, 478).addBox(-18.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_1_handle
                , PartPose.offset(25.0F, -1.0F, -46.5F));
        hatch1.addOrReplaceChild("hatch_1_plate", CubeListBuilder.create()
                .texOffs(162, 425).addBox(-21.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_1
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch2 = top.addOrReplaceChild("hatch_2", CubeListBuilder.create()
                .texOffs(488, 497).addBox(0.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_2_arm
                .texOffs(0, 499).addBox(0.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_2_arm
                .texOffs(502, 485).addBox(17.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_2_handle
                , PartPose.offset(-25.0F, -1.0F, -15.5F));
        hatch2.addOrReplaceChild("hatch_2_plate", CubeListBuilder.create()
                .texOffs(461, 436).addBox(0.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_2
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch3 = top.addOrReplaceChild("hatch_3", CubeListBuilder.create()
                .texOffs(20, 499).addBox(-7.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_3_arm
                .texOffs(40, 499).addBox(-7.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_3_arm
                .texOffs(258, 487).addBox(-18.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_3_handle
                , PartPose.offset(25.0F, -1.0F, -15.5F));
        hatch3.addOrReplaceChild("hatch_3_plate", CubeListBuilder.create()
                .texOffs(375, 438).addBox(-21.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_3
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch4 = top.addOrReplaceChild("hatch_4", CubeListBuilder.create()
                .texOffs(60, 499).addBox(0.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_4_arm
                .texOffs(80, 499).addBox(0.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_4_arm
                .texOffs(270, 487).addBox(17.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_4_handle
                , PartPose.offset(-25.0F, -1.0F, 15.5F));
        hatch4.addOrReplaceChild("hatch_4_plate", CubeListBuilder.create()
                .texOffs(208, 439).addBox(0.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_4
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch5 = top.addOrReplaceChild("hatch_5", CubeListBuilder.create()
                .texOffs(100, 500).addBox(-7.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_5_arm
                .texOffs(120, 500).addBox(-7.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_5_arm
                .texOffs(282, 487).addBox(-18.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_5_handle
                , PartPose.offset(25.0F, -1.0F, 15.5F));
        hatch5.addOrReplaceChild("hatch_5_plate", CubeListBuilder.create()
                .texOffs(114, 443).addBox(-21.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_5
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch6 = top.addOrReplaceChild("hatch_6", CubeListBuilder.create()
                .texOffs(140, 500).addBox(0.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_6_arm
                .texOffs(160, 500).addBox(0.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_6_arm
                .texOffs(294, 487).addBox(17.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_6_handle
                , PartPose.offset(-25.0F, -1.0F, 46.5F));
        hatch6.addOrReplaceChild("hatch_6_plate", CubeListBuilder.create()
                .texOffs(60, 446).addBox(0.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_6
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition hatch7 = top.addOrReplaceChild("hatch_7", CubeListBuilder.create()
                .texOffs(180, 500).addBox(-7.0F, -1.5F, -7.0F, 7.0F, 0.5F, 2.0F) // hatch_7_arm
                .texOffs(200, 500).addBox(-7.0F, -1.5F, 5.0F, 7.0F, 0.5F, 2.0F) // hatch_7_arm
                .texOffs(306, 487).addBox(-18.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F) // hatch_7_handle
                , PartPose.offset(25.0F, -1.0F, 46.5F));
        hatch7.addOrReplaceChild("hatch_7_plate", CubeListBuilder.create()
                .texOffs(160, 449).addBox(-21.0F, -10.5F, 0.0F, 21.0F, 21.0F, 1.0F) // hatch_7
                , PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /**
     * Pure animation, no BlockEntity needed. Arrays may be null or shorter than 8.
     *
     * @param assemblyStage 1 underground truss + plenum, 2 tubes + copper / brass (+ missiles), 3 surface plate + hatches
     * @param hatchOpen01   per cell 0 closed .. 1 open (HATCH_OPEN_DEG, outwards)
     * @param hasMissile    per cell: draw the stowed missile in the tube
     */
    public void setupAnim(int assemblyStage, float[] hatchOpen01, boolean[] hasMissile) {
        this.truss.visible = assemblyStage >= 1;
        this.tubes.visible = assemblyStage >= 2;
        this.top.visible = assemblyStage >= 3;
        float open = (float) Math.toRadians(HATCH_OPEN_DEG);
        for (int i = 0; i < CELLS; i++) {
            float h = hatchOpen01 != null && i < hatchOpen01.length ? hatchOpen01[i] : 0.0f;
            h = h < 0.0f ? 0.0f : (h > 1.0f ? 1.0f : h);
            // col 0 hinges on -X and swings out to -X, col 1 mirrored
            this.hatches[i].zRot = (i % 2 == 0 ? -1.0f : 1.0f) * h * open;
            this.missiles[i].visible = hasMissile != null && i < hasMissile.length && hasMissile[i];
        }
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay);
    }

    public ModelPart root() {
        return this.root;
    }
}
