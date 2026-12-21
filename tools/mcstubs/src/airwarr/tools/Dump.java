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
        // tokens "method:value" call a one-argument method (e.g. setBoosterVisible:false); the rest go to setupAnim
        java.util.List<String> pos = new java.util.ArrayList<>();
        for (int i = 2; i < a.length; i++) {
            int c = a[i].indexOf(':');
            if (c > 0) {
                String name = a[i].substring(0, c), val = a[i].substring(c + 1);
                Method m1 = null;
                for (Method m : cls.getMethods()) if (m.getName().equals(name) && m.getParameterCount() == 1) m1 = m;
                if (m1 == null) throw new IllegalArgumentException("no method " + name);
                m1.invoke(model, parse(m1.getParameterTypes()[0], val));
            } else {
                pos.add(a[i]);
            }
        }
        Method anim = null;
        for (Method m : cls.getMethods()) if (m.getName().equals("setupAnim")) anim = m;
        if (anim != null) {
            Class<?>[] pt = anim.getParameterTypes();
            Object[] args = new Object[pt.length];
            for (int i = 0; i < pt.length; i++) {
                String s = i < pos.size() ? pos.get(i) : (pt[i].isArray() ? "null" : "0");
                args[i] = parse(pt[i], s);
            }
            anim.invoke(model, args);
        }
        dump(layer, root, a[1]);
    }

    static Object parse(Class<?> t, String s) {
        if (t.isArray() && (s.equals("None") || s.equals("null"))) return null;
        if (t == float[].class) {
            String[] p = s.split(",");
            float[] r = new float[p.length];
            for (int i = 0; i < p.length; i++) r[i] = Float.parseFloat(p[i].trim());
            return r;
        }
        if (t == boolean[].class) {
            String[] p = s.split(",");
            boolean[] r = new boolean[p.length];
            for (int i = 0; i < p.length; i++) r[i] = Boolean.parseBoolean(p[i].trim());
            return r;
        }
        if (t == int.class) return (int) Double.parseDouble(s);
        if (t == float.class) return Float.parseFloat(s);
        if (t == boolean.class) return Boolean.parseBoolean(s);
        if (t == double.class) return Double.parseDouble(s);
        throw new IllegalArgumentException("unsupported parameter " + t);
    }

    static void dump(LayerDefinition layer, ModelPart root, String out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"tex\":[").append(layer.texWidth).append(',').append(layer.texHeight).append("],\"cubes\":")
          .append(root.cubeCount()).append(",\"root\":");
        root.dump("root", sb);
        sb.append('}');
        Files.writeString(Path.of(out), sb.toString(), StandardCharsets.UTF_8);
    }
}
