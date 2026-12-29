package net.hydra.jojomod.client.models.cmoon;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.util.cmoon.InversionDeform;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class InversionVertices implements VertexConsumer {
    private final VertexConsumer out;
    private final Matrix4f local, world;
    private final float height, progress, strength;

    public InversionVertices(VertexConsumer out, Matrix4f frame, float height, float progress, float strength) {
        this.out = out;
        world = new Matrix4f(frame);
        local = new Matrix4f(frame).invert();
        this.height = height;
        this.progress = progress;
        this.strength = strength;
    }

    public VertexConsumer vertex(double x, double y, double z) {
        Vector3f p = new Vector3f((float) x, (float) y, (float) z);
        local.transformPosition(p);
        var q = InversionDeform.point(p.x, p.y, p.z, height, progress, strength);
        p.set(q.x(), q.y(), q.z());
        world.transformPosition(p);
        out.vertex(p.x, p.y, p.z);
        return this;
    }

    public VertexConsumer color(int r, int g, int b, int a) {
        out.color(r, g, b, a);
        return this;
    }

    public VertexConsumer uv(float u, float v) {
        out.uv(u, v);
        return this;
    }

    public VertexConsumer overlayCoords(int u, int v) {
        out.overlayCoords(u, v);
        return this;
    }

    public VertexConsumer uv2(int u, int v) {
        out.uv2(u, v);
        return this;
    }

    public VertexConsumer normal(float x, float y, float z) {
        out.normal(x, y, z);
        return this;
    }

    public void endVertex() {
        out.endVertex();
    }

    public void defaultColor(int r, int g, int b, int a) {
        out.defaultColor(r, g, b, a);
    }

    public void unsetDefaultColor() {
        out.unsetDefaultColor();
    }
}
