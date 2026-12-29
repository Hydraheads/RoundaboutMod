package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.Roundabout;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class SpaceRefraction extends RenderType {
    private SpaceRefraction() {
        super("unused", DefaultVertexFormat.POSITION_COLOR_TEX, VertexFormat.Mode.QUADS, 256, false, false, () -> {},
                () -> {});
    }

    private static ShaderInstance shader;
    private static final RefractionScene scene = new RefractionScene();
    private static final List<Mesh> pending = new ArrayList<>();

    private record Point(float x, float y, float z, float alpha) {}

    private record Mesh(Matrix4f view, List<Point> vertices, boolean chromatic) {}

    private record ScreenBounds(float left, float bottom, float right, float top) {
        ScreenBounds union(ScreenBounds other) {
            return new ScreenBounds(Math.min(left, other.left), Math.min(bottom, other.bottom),
                    Math.max(right, other.right), Math.max(top, other.top));
        }
    }

    private static final ScreenBounds FULL_SCREEN = new ScreenBounds(-1, -1, 1, 1);

    private static final RenderType TYPE = create("cmoon_refraction", DefaultVertexFormat.POSITION_COLOR_TEX,
            VertexFormat.Mode.QUADS, 65536, false, false, CompositeState.builder()
            .setShaderState(new ShaderStateShard(() -> shader)).setTransparencyState(TRANSLUCENT_TRANSPARENCY)
            .setDepthTestState(LEQUAL_DEPTH_TEST).setWriteMaskState(COLOR_WRITE).setCullState(NO_CULL)
            .setOutputState(MAIN_TARGET).createCompositeState(false));

    private static final RenderType OWNER_FIELD = create("cmoon_owner_refraction",
            DefaultVertexFormat.POSITION_COLOR_TEX, VertexFormat.Mode.QUADS, 256, false, false, CompositeState.builder()
            .setShaderState(new ShaderStateShard(() -> shader)).setTransparencyState(TRANSLUCENT_TRANSPARENCY)
            .setDepthTestState(NO_DEPTH_TEST).setWriteMaskState(COLOR_WRITE).setCullState(NO_CULL)
            .setOutputState(MAIN_TARGET).createCompositeState(false));

    private static final RenderType FALLBACK = create("cmoon_aura_fallback", DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.QUADS, 16384, false, false, CompositeState.builder()
            .setShaderState(POSITION_COLOR_SHADER).setTransparencyState(TRANSLUCENT_TRANSPARENCY)
            .setDepthTestState(LEQUAL_DEPTH_TEST).setWriteMaskState(COLOR_WRITE).setCullState(NO_CULL)
            .setOutputState(MAIN_TARGET).createCompositeState(false));

    public static VertexConsumer auraBuffer(Matrix4f localFromView, float eyeX, float eyeY, float eyeZ) {
        shader.safeGetUniform("AuraLocalFromView").set(localFromView);
        shader.safeGetUniform("AuraEye").set(eyeX, eyeY, eyeZ);
        shader.safeGetUniform("MaskMode").set(2f);
        return Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(TYPE);
    }

    public static VertexConsumer fallbackBuffer() {
        return Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(FALLBACK);
    }

    public static void finishFallback() {
        Minecraft.getInstance().renderBuffers().bufferSource().endBatch(FALLBACK);
        pending.clear();
    }

    public interface ShaderRegistrar {
        void register(ResourceLocation id, VertexFormat format, Consumer<ShaderInstance> loaded) throws IOException;
    }

    public static void shaders(ShaderRegistrar registrar) {
        shader = null;
        scene.reset();
        try {
            registrar.register(Roundabout.location("c_moon_space_refraction"), DefaultVertexFormat.POSITION_COLOR_TEX,
                    loaded -> shader = loaded);
        } catch (IOException exception) {
            Roundabout.LOGGER
                    .warn("Refraction shader unavailable; refraction disabled: {}", exception.getMessage());
        }
    }

    public static VertexConsumer capture() {
        return new Capture();
    }

    private static final class Capture implements VertexConsumer {
        final List<Point> vertices = new ArrayList<>();
        final Matrix4f view = new Matrix4f(RenderSystem.getModelViewMatrix());
        float x, y, z, a = 1;

        public VertexConsumer vertex(double x, double y, double z) {
            this.x = (float) x;
            this.y = (float) y;
            this.z = (float) z;
            return this;
        }

        public VertexConsumer color(int r, int g, int b, int a) {
            this.a = a / 255f;
            return this;
        }

        public VertexConsumer uv(float u, float v) {
            return this;
        }

        public VertexConsumer overlayCoords(int u, int v) {
            return this;
        }

        public VertexConsumer uv2(int u, int v) {
            return this;
        }

        public VertexConsumer normal(float x, float y, float z) {
            return this;
        }

        public void endVertex() {
            if (vertices.size() < 65536) vertices.add(new Point(x, y, z, a));
        }

        public void defaultColor(int r, int g, int b, int a) {
            this.a = a / 255f;
        }

        public void unsetDefaultColor() {}
    }

    public static void submit(VertexConsumer consumer) {
        submit(consumer, false);
    }

    public static void submitChromatic(VertexConsumer consumer) {
        submit(consumer, true);
    }

    private static void submit(VertexConsumer consumer, boolean chromatic) {
        if (consumer instanceof Capture c && !c.vertices.isEmpty() && pending.size() < 64) {
            pending.add(new Mesh(c.view, c.vertices, chromatic));
        }
    }

    public static void clear() {
        pending.clear();
    }

    public static boolean hasMobs() {
        return !pending.isEmpty();
    }

    static RefractionScene.Capture begin(float time, boolean needsDepth, boolean needsColorOnly) {
        if (shader == null || !RefractionCompatibility.allowed()) {
            return RefractionScene.Capture.UNAVAILABLE;
        }
        var main = Minecraft.getInstance().getMainRenderTarget();
        RefractionScene.Capture capture = scene.capture(main, needsDepth, needsColorOnly);
        if (capture != RefractionScene.Capture.UNAVAILABLE) {
            int color = scene.colorTexture();
            shader.setSampler("SceneColor", color);
            shader.setSampler("SceneDepth", capture == RefractionScene.Capture.COLOR_AND_DEPTH ? scene.depthTexture() : color);
            shader.safeGetUniform("ScreenSize").set((float) main.width, (float) main.height);
            shader.safeGetUniform("WarpTime").set(time);
        }
        return capture;
    }

    private static ScreenBounds screenBounds(Matrix4f projection, Vector3f center, float radius) {
        if (center.z - radius >= 0) {
            return null;
        }
        if (center.z + radius >= -0.01f) {
            return FULL_SCREEN;
        }
        float left = 1, right = -1, bottom = 1, top = -1;
        Vector4f corner = new Vector4f();
        for (int i = 0; i < 8; i++) {
            corner.set(center.x + ((i & 1) == 0 ? -radius : radius),
                    center.y + ((i & 2) == 0 ? -radius : radius),
                    center.z + ((i & 4) == 0 ? -radius : radius), 1).mul(projection);
            if (corner.w <= 0 || !Float.isFinite(corner.w)) {
                return FULL_SCREEN;
            }
            float x = corner.x / corner.w;
            float y = corner.y / corner.w;
            left = Math.min(left, x);
            right = Math.max(right, x);
            bottom = Math.min(bottom, y);
            top = Math.max(top, y);
        }
        return right <= -1 || left >= 1 || top <= -1 || bottom >= 1 ? null
                : new ScreenBounds(Math.max(-1, left), Math.max(-1, bottom), Math.min(1, right), Math.min(1, top));
    }

    private static void drawScreenQuad(ScreenBounds bounds) {
        var buffers = Minecraft.getInstance().renderBuffers().bufferSource();
        var vertices = buffers.getBuffer(OWNER_FIELD);
        vertices.vertex(bounds.left, bounds.bottom, 0).color(1f, 1f, 1f, 1f).uv(0, 0).endVertex();
        vertices.vertex(bounds.right, bounds.bottom, 0).color(1f, 1f, 1f, 1f).uv(0, 0).endVertex();
        vertices.vertex(bounds.right, bounds.top, 0).color(1f, 1f, 1f, 1f).uv(0, 0).endVertex();
        vertices.vertex(bounds.left, bounds.top, 0).color(1f, 1f, 1f, 1f).uv(0, 0).endVertex();
        buffers.endBatch(OWNER_FIELD);
    }

    public static void drawOwnerField(Matrix4f localFromView, Matrix4f projection, Vector3f center, Vector3f radii,
            float strength) {
        float radius = Math.max(radii.x, Math.max(radii.y, radii.z));
        ScreenBounds bounds = screenBounds(projection, center, radius);
        if (strength <= 0 || bounds == null) {
            return;
        }
        shader.safeGetUniform("MaskMode").set(3f);
        shader.safeGetUniform("AuraLocalFromView").set(localFromView);
        shader.safeGetUniform("FieldInverseProjection").set(new Matrix4f(projection).invert());
        shader.safeGetUniform("FieldProjection").set(projection);
        shader.safeGetUniform("FieldCenterView").set(center.x, center.y, center.z);
        shader.safeGetUniform("FieldRadii").set(radii.x, radii.y, radii.z);
        shader.safeGetUniform("FieldStrength").set(strength);
        drawScreenQuad(bounds);
    }

    public static void drawBoundaryField(Matrix4f projection, List<GravityBoundary.Sphere> spheres) {
        ScreenBounds bounds = null;
        for (var sphere : spheres) {
            ScreenBounds projected = screenBounds(projection, sphere.center(), sphere.radius());
            if (projected != null) {
                bounds = bounds == null ? projected : bounds.union(projected);
            }
        }
        if (bounds == null) {
            return;
        }
        shader.safeGetUniform("MaskMode").set(4f);
        shader.safeGetUniform("FieldInverseProjection").set(new Matrix4f(projection).invert());
        shader.safeGetUniform("FieldProjection").set(projection);
        int count = Math.min(GravityBoundary.MAX_FIELDS, spheres.size());
        shader.safeGetUniform("BoundaryCount").set((float) count);
        for (int i = 0; i < GravityBoundary.MAX_FIELDS; i++) {
            var sphere = i < count ? spheres.get(i) : null;
            var center = sphere == null ? new Vector3f() : sphere.center();
            shader.safeGetUniform("BoundarySphere" + i)
                    .set(center.x, center.y, center.z, sphere == null ? 0 : sphere.radius());
            shader.safeGetUniform("BoundaryFade" + i).set(sphere == null ? 0f : sphere.strength());
        }
        drawScreenQuad(bounds);
    }

    public static VertexConsumer fieldBuffer() {
        shader.safeGetUniform("MaskMode").set(0f);
        return Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(TYPE);
    }

    public static void finishFields() {
        Minecraft.getInstance().renderBuffers().bufferSource().endBatch(TYPE);
    }

    public static void drawMobs() {
        var buffers = Minecraft.getInstance().renderBuffers().bufferSource();
        var mv = RenderSystem.getModelViewStack();
        try {
            for (Mesh mesh : pending) {
                shader.safeGetUniform("MaskMode").set(mesh.chromatic ? 5f : 1f);
                mv.pushPose();
                try {
                    mv.last().pose().set(mesh.view);
                    RenderSystem.applyModelViewMatrix();
                    var v = buffers.getBuffer(TYPE);
                    for (Point p : mesh.vertices)
                        v.vertex(p.x, p.y, p.z).color(1f, 1f, 1f, p.alpha).uv(.5f, .5f).endVertex();
                    buffers.endBatch(TYPE);
                } finally {
                    mv.popPose();
                    RenderSystem.applyModelViewMatrix();
                }
            }
        } finally {
            pending.clear();
        }
    }
}
