package net.hydra.jojomod.client.models.cmoon;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.util.cmoon.LightCollapse;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class LightCollapseVertices implements VertexConsumer {
    private final VertexConsumer out;
    private final Matrix4f local, world;
    private final float progress, height;
    private final Vertex[] quad = new Vertex[4];
    private int count;
    private Vector3f position;
    private int r = 255, g = 255, b = 255, a = 255, overlayU, overlayV, lightU, lightV;
    private float u, v;

    private record Vertex(Vector3f position, int r, int g, int b, int a, float u, float v, int overlayU, int overlayV,
            int lightU, int lightV) {}

    public LightCollapseVertices(VertexConsumer out, Matrix4f frame, float progress) {
        this(out, frame, progress, 1);
    }

    public LightCollapseVertices(VertexConsumer out, Matrix4f frame, float progress, float height) {
        this.out = out;
        this.height = height;
        world = new Matrix4f(frame);
        local = new Matrix4f(frame).invert();
        this.progress = progress;
    }

    public VertexConsumer vertex(double x, double y, double z) {
        position = local.transformPosition(new Vector3f((float) x, (float) y, (float) z));
        return this;
    }

    public VertexConsumer color(int r, int g, int b, int a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        return this;
    }

    public VertexConsumer uv(float u, float v) {
        this.u = u;
        this.v = v;
        return this;
    }

    public VertexConsumer overlayCoords(int u, int v) {
        overlayU = u;
        overlayV = v;
        return this;
    }

    public VertexConsumer uv2(int u, int v) {
        lightU = u;
        lightV = v;
        return this;
    }

    public VertexConsumer normal(float x, float y, float z) {
        return this;
    }

    public void endVertex() {
        quad[count++] = new Vertex(position, r, g, b, a, u, v, overlayU, overlayV, lightU, lightV);
        if (count < 4) return;
        int steps = LightCollapse.SUBDIVISIONS;
        for (int row = 0; row < steps; row++) for (int col = 0; col < steps; col++) {
            float x0 = (float) col / steps, x1 = (float) (col + 1) / steps;
            float y0 = (float) row / steps, y1 = (float) (row + 1) / steps;
            Vector3f p0 = deformed(x0, y0), p1 = deformed(x1, y0), p2 = deformed(x1, y1), p3 = deformed(x0, y1);
            Vector3f normal = new Vector3f(p1).sub(p0).cross(new Vector3f(p3).sub(p0));
            if (normal.lengthSquared() > 1e-15f) normal.normalize();
            else normal.set(0, 1, 0);
            emit(x0, y0, p0, normal);
            emit(x1, y0, p1, normal);
            emit(x1, y1, p2, normal);
            emit(x0, y1, p3, normal);
        }
        count = 0;
    }

    private Vector3f deformed(float x, float y) {
        Vector3f p = new Vector3f();
        for (int i = 0; i < 4; i++) p.fma(weight(i, x, y), quad[i].position());
        var q = LightCollapse.point(p.x, p.y, p.z, progress, height);
        return world.transformPosition(p.set(q.x(), q.y(), q.z()));
    }

    private static float weight(int i, float x, float y) {
        return switch (i) {
            case 0 -> (1 - x) * (1 - y);
            case 1 -> x * (1 - y);
            case 2 -> x * y;
            default -> (1 - x) * y;
        };
    }

    private void emit(float x, float y, Vector3f p, Vector3f normal) {
        float cr = 0, cg = 0, cb = 0, ca = 0, tu = 0, tv = 0;
        for (int i = 0; i < 4; i++) {
            float w = weight(i, x, y);
            var vertex = quad[i];
            cr += w * vertex.r();
            cg += w * vertex.g();
            cb += w * vertex.b();
            ca += w * vertex.a();
            tu += w * vertex.u();
            tv += w * vertex.v();
        }
        var first = quad[0];
        out.vertex(p.x, p.y, p.z).color(Math.round(cr), Math.round(cg), Math.round(cb), Math.round(ca)).uv(tu, tv)
                .overlayCoords(first.overlayU(), first.overlayV()).uv2(first.lightU(), first.lightV())
                .normal(normal.x, normal.y, normal.z).endVertex();
    }

    public void defaultColor(int r, int g, int b, int a) {
        color(r, g, b, a);
    }

    public void unsetDefaultColor() {
        color(255, 255, 255, 255);
    }
}
