package net.hydra.jojomod.client.hud;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public final class HeavenFusionHud {
    private static final float HUD_FADE_TICKS = 8;
    private static float hudOpacity = 1;
    private static boolean fading;

    private HeavenFusionHud() {}

    public static boolean drawDuringFusion(float age, Runnable draw) {
        float progress = Mth.clamp(age / HUD_FADE_TICKS, 0, 1);
        if (progress >= 1) {
            return false;
        }
        hudOpacity = 1 - progress * progress * (3 - 2 * progress);
        fading = true;
        try {
            draw.run();
        } finally {
            hudOpacity = 1;
            fading = false;
        }
        return true;
    }

    public static boolean isFading() {
        return fading;
    }

    public static void drawOverlay(int width, int height, double guiScale, Runnable draw) {
        Matrix4f projection = new Matrix4f(RenderSystem.getProjectionMatrix());
        VertexSorting sorting = RenderSystem.getVertexSorting();
        float[] color = RenderSystem.getShaderColor().clone();
        int[] viewport = new int[4];
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
        boolean clipped = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        int[] scissor = new int[4];
        if (clipped) GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, scissor);

        var modelView = RenderSystem.getModelViewStack();
        modelView.pushPose();
        try {
            // Draw across the whole window independently of the world camera and other HUD layers
            modelView.setIdentity();
            modelView.translate(0, 0, -11000);
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0, (float) (width / guiScale),
                    (float) (height / guiScale), 0, 1000, 21000), VertexSorting.ORTHOGRAPHIC_Z);
            RenderSystem.viewport(0, 0, width, height);
            RenderSystem.disableScissor();
            RenderSystem.setShaderColor(1, 1, 1, 1);
            draw.run();
        } finally {
            modelView.popPose();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(projection, sorting);
            RenderSystem.setShaderColor(color[0], color[1], color[2], color[3]);
            RenderSystem.viewport(viewport[0], viewport[1], viewport[2], viewport[3]);
            if (clipped) {
                RenderSystem.enableScissor(scissor[0], scissor[1], scissor[2], scissor[3]);
            } else {
                RenderSystem.disableScissor();
            }
        }
    }

    public static void renderProgress(GuiGraphics graphics, HeavenCutsceneState fusion, float age) {
        int width = 182;
        int x = (graphics.guiWidth() - width) / 2;
        int y = graphics.guiHeight() - 29;
        boolean password = fusion.roundabout$isShortFusion();
        int completed = HeavenFusionLyrics.completedPhrases(password, age);
        if (password) {
            graphics.blit(StandIcons.JOJO_ICONS_3, x, y, 0, completed == 0 ? 40 : 45, width, 5);
            return;
        }
        graphics.blit(StandIcons.JOJO_ICONS_3, x, y, 0, 30, width, 5);
        if (completed > 0) {
            int filled = width * completed / HeavenFusionLyrics.phraseCount(false);
            graphics.blit(StandIcons.JOJO_ICONS_3, x, y, 0, 35, filled, 5);
        }
    }

    public static int fadeText(int color) {
        if (hudOpacity == 1) {
            return color;
        }
        int alpha = (color & 0xFC000000) == 0 ? 255 : color >>> 24;
        return (color & 0xFFFFFF) | (Math.max(4, Math.round(alpha * hudOpacity)) << 24);
    }
}
