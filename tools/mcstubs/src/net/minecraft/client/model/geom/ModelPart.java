package net.minecraft.client.model.geom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/** Stub with the same public API as Minecraft 1.21.1 ModelPart (subset) + JSON dump for previews. */
public final class ModelPart {
    public float x, y, z, xRot, yRot, zRot;
    public float xScale = 1.0F, yScale = 1.0F, zScale = 1.0F;
    public boolean visible = true;
    public boolean skipDraw;
    private final List<Cube> cubes;
    private final Map<String, ModelPart> children;

    public ModelPart(List<Cube> cubes, Map<String, ModelPart> children) {
        this.cubes = cubes;
        this.children = children;
    }

    public ModelPart getChild(String name) {
        ModelPart p = this.children.get(name);
        if (p == null) throw new NoSuchElementException("Can't find part " + name);
        return p;
    }

    public boolean hasChild(String name) {
        return this.children.containsKey(name);
    }

    public void setPos(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }

    public void setRotation(float xRot, float yRot, float zRot) { this.xRot = xRot; this.yRot = yRot; this.zRot = zRot; }

    public void loadPose(PartPose p) {
        this.x = p.x; this.y = p.y; this.z = p.z; this.xRot = p.xRot; this.yRot = p.yRot; this.zRot = p.zRot;
    }

    public void render(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        render(poseStack, buffer, packedLight, packedOverlay, -1);
    }

    public void render(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        if (!this.visible) return;
        for (ModelPart c : this.children.values()) c.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    public int cubeCount() {
        int n = cubes.size();
        for (ModelPart c : children.values()) n += c.cubeCount();
        return n;
    }

    public void dump(String name, StringBuilder sb) {
        sb.append("{\"name\":\"").append(name).append("\",\"pose\":[")
          .append(x).append(',').append(y).append(',').append(z).append(',')
          .append(xRot).append(',').append(yRot).append(',').append(zRot).append("],\"scale\":[")
          .append(xScale).append(',').append(yScale).append(',').append(zScale).append("],\"visible\":")
          .append(visible).append(",\"cubes\":[");
        for (int i = 0; i < cubes.size(); i++) {
            Cube c = cubes.get(i);
            if (i > 0) sb.append(',');
            sb.append('[').append(c.u).append(',').append(c.v).append(',').append(c.x).append(',').append(c.y)
              .append(',').append(c.z).append(',').append(c.w).append(',').append(c.h).append(',').append(c.d).append(']');
        }
        sb.append("],\"children\":[");
        boolean first = true;
        for (Map.Entry<String, ModelPart> e : children.entrySet()) {
            if (!first) sb.append(',');
            first = false;
            e.getValue().dump(e.getKey(), sb);
        }
        sb.append("]}");
    }

    public static final class Cube {
        public final int u, v;
        public final float x, y, z, w, h, d;

        public Cube(int u, int v, float x, float y, float z, float w, float h, float d) {
            this.u = u; this.v = v; this.x = x; this.y = y; this.z = z; this.w = w; this.h = h; this.d = d;
        }
    }

}
