package airwarr.tools;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Builds a generated model exactly as the game would (createBodyLayer -> bakeRoot -> new Model(root)),
 * calls setupAnim with the given numbers and writes the resulting part tree as JSON.
 * usage: Dump <fqcn> <out.json> [setupAnim args...]
 */
public class Dump {
    public static void main(String[] a) throws Exception {
        Class<?> cls = Class.forName(a[0]);
        LayerDefinition layer = (LayerDefinition) cls.getMethod("createBodyLayer").invoke(null);
        ModelPart root = layer.bakeRoot();
        Object model = cls.getConstructor(ModelPart.class).newInstance(root);
        Method anim = null;
        for (Method m : cls.getMethods()) if (m.getName().equals("setupAnim")) anim = m;
        if (anim != null) {
            Class<?>[] pt = anim.getParameterTypes();
            Object[] args = new Object[pt.length];
            for (int i = 0; i < pt.length; i++) {
                String s = i + 2 < a.length ? a[i + 2] : "0";
                if (pt[i] == int.class) args[i] = (int) Double.parseDouble(s);
                else if (pt[i] == float.class) args[i] = Float.parseFloat(s);
                else if (pt[i] == boolean.class) args[i] = Boolean.parseBoolean(s);
                else if (pt[i] == double.class) args[i] = Double.parseDouble(s);
                else throw new IllegalArgumentException("unsupported setupAnim parameter " + pt[i]);
            }
            anim.invoke(model, args);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"tex\":[").append(layer.texWidth).append(',').append(layer.texHeight).append("],\"cubes\":")
          .append(root.cubeCount()).append(",\"root\":");
        root.dump("root", sb);
        sb.append('}');
        Files.writeString(Path.of(a[1]), sb.toString(), StandardCharsets.UTF_8);
    }
}
