package net.minecraft.client.model.geom.builders;

import net.minecraft.client.model.geom.ModelPart;

import java.util.ArrayList;
import java.util.List;

/** Stub with the same public API as Minecraft 1.21.1 CubeListBuilder (subset). */
public class CubeListBuilder {
    final List<ModelPart.Cube> cubes = new ArrayList<>();
    private int u, v;

    public static CubeListBuilder create() { return new CubeListBuilder(); }

    public CubeListBuilder texOffs(int u, int v) { this.u = u; this.v = v; return this; }

    public CubeListBuilder addBox(float x, float y, float z, float w, float h, float d) {
        cubes.add(new ModelPart.Cube(u, v, x, y, z, w, h, d));
        return this;
    }

    public CubeListBuilder addBox(float x, float y, float z, float w, float h, float d, CubeDeformation def) {
        return addBox(x, y, z, w, h, d);
    }
}
