package net.minecraft.client.model.geom.builders;

import net.minecraft.client.model.geom.ModelPart;

/** Stub with the same public API as Minecraft 1.21.1 LayerDefinition. */
public class LayerDefinition {
    private final MeshDefinition mesh;
    public final int texWidth, texHeight;

    private LayerDefinition(MeshDefinition mesh, int w, int h) { this.mesh = mesh; this.texWidth = w; this.texHeight = h; }

    public static LayerDefinition create(MeshDefinition mesh, int w, int h) { return new LayerDefinition(mesh, w, h); }

    public ModelPart bakeRoot() { return mesh.getRoot().bake(texWidth, texHeight); }
}
