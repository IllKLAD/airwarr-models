package net.minecraft.client.model.geom.builders;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;

import java.util.LinkedHashMap;
import java.util.Map;

/** Stub with the same public API as Minecraft 1.21.1 PartDefinition (subset). */
public class PartDefinition {
    private final CubeListBuilder cubes;
    private final PartPose pose;
    private final Map<String, PartDefinition> children = new LinkedHashMap<>();

    PartDefinition(CubeListBuilder cubes, PartPose pose) { this.cubes = cubes; this.pose = pose; }

    public PartDefinition addOrReplaceChild(String name, CubeListBuilder cubes, PartPose pose) {
        if (children.containsKey(name)) throw new IllegalStateException("duplicate part " + name);
        PartDefinition p = new PartDefinition(cubes, pose);
        children.put(name, p);
        return p;
    }

    public PartDefinition getChild(String name) { return children.get(name); }

    public ModelPart bake(int texW, int texH) {
        Map<String, ModelPart> baked = new LinkedHashMap<>();
        for (Map.Entry<String, PartDefinition> e : children.entrySet()) baked.put(e.getKey(), e.getValue().bake(texW, texH));
        ModelPart p = new ModelPart(new java.util.ArrayList<>(cubes.cubes), baked);
        p.loadPose(pose);
        return p;
    }
}
