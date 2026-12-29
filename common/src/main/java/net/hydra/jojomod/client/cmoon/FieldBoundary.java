package net.hydra.jojomod.client.cmoon;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.cmoon.FieldAuraView;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;

public final class FieldBoundary {
    private static final FieldAuraView frameView = new FieldAuraView();
    private static Object world;
    private static Matrix4f projection;

    public static boolean shadersEnabled() {
        return !Boolean.FALSE.equals(ConfigManager.getClientConfig().renderCMoonShaders);
    }

    public static void tick() {
        if (shadersEnabled()) {
            FieldDistortion.tick();
            GravityBoundary.tick();
        }
        var level = Minecraft.getInstance().level;
        if (world != level) {
            world = level;
            frameView.clear();
            projection = null;
            SpaceRefraction.clear();
        }
    }

    public static void capture(Matrix4f pose, Matrix4f proj) {
        if (!shadersEnabled()) {
            return;
        }
        frameView.capture(pose);
        projection = new Matrix4f(proj);
    }

    public static void render(Camera camera, float partialTick, Matrix4f proj) {
        var view = frameView.take();
        var mc = Minecraft.getInstance();
        if (mc.level == null || !shadersEnabled()) {
            SpaceRefraction.clear();
            return;
        }
        if (view == null) {
            view = FieldAuraView.cameraView(camera.rotation());
            projection = new Matrix4f(proj);
        }
        boolean models = SpaceRefraction.hasMobs();
        boolean fields = FieldDistortion.hasVisible() || GravityBoundary.hasVisible();
        if (!models && !fields) return;
        var modelView = RenderSystem.getModelViewStack();
        modelView.pushPose();
        modelView.setIdentity();
        RenderSystem.applyModelViewMatrix();
        try {
            var capture = SpaceRefraction.begin(mc.level.getGameTime() + partialTick, fields, models);
            boolean refractingFields = capture == RefractionScene.Capture.COLOR_AND_DEPTH;
            if (capture != RefractionScene.Capture.UNAVAILABLE) {
                if (refractingFields && projection != null) {
                    GravityBoundary.draw(view, projection, partialTick);
                    FieldDistortion.draw(view, projection, partialTick);
                }
                SpaceRefraction.drawMobs();
            } else SpaceRefraction.finishFallback();
            if (projection != null) FieldDistortion.drawFolds(view, projection, partialTick, refractingFields);
        } finally {
            modelView.popPose();
            RenderSystem.applyModelViewMatrix();
        }
    }
}
