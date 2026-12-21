package net.minecraft.client.model.geom.builders;

import net.minecraft.client.model.geom.PartPose;

/** Stub with the same public API as Minecraft 1.21.1 MeshDefinition. */
public class MeshDefinition {
    private final PartDefinition root = new PartDefinition(CubeListBuilder.create(), PartPose.ZERO);

    public PartDefinition getRoot() { return root; }
}
