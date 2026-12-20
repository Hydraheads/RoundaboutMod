package net.hydra.jojomod.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/** Small, shared raised-metal mesh drawn over one auto-tile zipper cell. */
final class ZipperHardwareModel {
    private static final ResourceLocation WHITE = new ResourceLocation(
            "minecraft", "textures/block/white_concrete.png");
    private static final RenderType METAL_TYPE = RenderType.entityCutoutNoCull(WHITE);
    private static final RenderType GLOW_TYPE = RenderType.entityTranslucent(WHITE);
    private static final int TEETH_PER_SIDE = 6;
    private static final float FRONT_Z = 0.052F;
    private static final float BACK_Z = 0.030F;

    private ZipperHardwareModel() { }

    static void render(PoseStack poseStack, MultiBufferSource buffers, int connectionMask,
                       float openedAmount, float animationTime, int packedLight) {
        float open = Mth.clamp(openedAmount, 0.0F, 1.0F);
        float separation = 0.026F + open * 0.12F;
        VertexConsumer consumer = buffers.getBuffer(METAL_TYPE);
        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();

        boolean vertical = (connectionMask & (1 | 16)) != 0 || (connectionMask & (4 | 64)) == 0;
        boolean horizontal = (connectionMask & (4 | 64)) != 0;
        if (vertical) {
            for (int i = 0; i < TEETH_PER_SIDE; i++) {
                float y = -0.39F + (i + 0.5F) * (0.78F / TEETH_PER_SIDE);
                float stagger = (i & 1) == 0 ? 0.0F : 0.008F;
                int toothColor = toothColor(animationTime, i, open);
                drawTooth(consumer, matrix, normal, -separation, y + stagger,
                        -separation + 0.043F, y + stagger + 0.092F, toothColor, packedLight);
                drawTooth(consumer, matrix, normal, separation - 0.043F, y - stagger,
                        separation, y - stagger + 0.092F, toothColor, packedLight);
            }
        }
        if (horizontal) {
            for (int i = 0; i < TEETH_PER_SIDE; i++) {
                float x = -0.39F + (i + 0.5F) * (0.78F / TEETH_PER_SIDE);
                float stagger = (i & 1) == 0 ? 0.0F : 0.008F;
                int toothColor = toothColor(animationTime, i, open);
                drawTooth(consumer, matrix, normal, x + stagger, -separation,
                        x + stagger + 0.092F, -separation + 0.043F, toothColor, packedLight);
                drawTooth(consumer, matrix, normal, x - stagger, separation - 0.043F,
                        x - stagger + 0.092F, separation, toothColor, packedLight);
            }
        }
        if (open > 0.08F) {
            drawInnerPulse(buffers.getBuffer(GLOW_TYPE), matrix, normal, vertical, horizontal,
                    separation, animationTime, open);
        }
    }

    private static void drawTooth(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                                  float x0, float y0, float x1, float y1, int toothColor, int light) {
        // Gold top face and darker exposed edges add a little depth while staying in the pixel-art palette.
        quad(consumer, matrix, normal, x0, y0, FRONT_Z, x1, y0, FRONT_Z, x1, y1, FRONT_Z, x0, y1, FRONT_Z,
                toothColor, 0, 0, 1, light);
        quad(consumer, matrix, normal, x0, y0, BACK_Z, x0, y0, FRONT_Z, x1, y0, FRONT_Z, x1, y0, BACK_Z,
                shade(toothColor, 0.62F), 0, 1, 0, light);
    }

    private static int toothColor(float animationTime, int tooth, float open) {
        float wave = Math.max(0.0F, Mth.sin(animationTime * (0.13F + open * 0.10F) - tooth * 0.95F));
        float glint = wave * wave * (0.12F + open * 0.32F);
        int red = Mth.clamp(Math.round(205.0F + 50.0F * glint), 0, 255);
        int green = Mth.clamp(Math.round(137.0F + 80.0F * glint), 0, 255);
        int blue = Mth.clamp(Math.round(42.0F + 100.0F * glint), 0, 255);
        return 0xFF000000 | (red << 16) | (green << 8) | blue;
    }

    private static int shade(int color, float factor) {
        int red = Math.round(((color >> 16) & 255) * factor);
        int green = Math.round(((color >> 8) & 255) * factor);
        int blue = Math.round((color & 255) * factor);
        return 0xFF000000 | (red << 16) | (green << 8) | blue;
    }

    private static void drawInnerPulse(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                                       boolean vertical, boolean horizontal, float separation,
                                       float animationTime, float open) {
        float pulse = 0.5F + 0.5F * Mth.sin(animationTime * 0.17F);
        int alpha = Mth.clamp(Math.round((18.0F + 30.0F * pulse) * open), 0, 64);
        float halfGap = Math.max(0.008F, separation - 0.048F);
        if (vertical) {
            glowQuad(consumer, matrix, normal, -halfGap, -0.39F, halfGap, 0.39F, alpha);
        }
        if (horizontal) {
            glowQuad(consumer, matrix, normal, -0.39F, -halfGap, 0.39F, halfGap, alpha);
        }
    }

    private static void glowQuad(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                                 float x0, float y0, float x1, float y1, int alpha) {
        float z = 0.036F;
        int light = 15728880;
        glowVertex(consumer, matrix, normal, x0, y0, z, 0, 1, alpha, light);
        glowVertex(consumer, matrix, normal, x1, y0, z, 1, 1, alpha, light);
        glowVertex(consumer, matrix, normal, x1, y1, z, 1, 0, alpha, light);
        glowVertex(consumer, matrix, normal, x0, y1, z, 0, 0, alpha, light);
    }

    private static void glowVertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                                   float x, float y, float z, float u, float v, int alpha, int light) {
        consumer.vertex(matrix, x, y, z).color(126, 65, 222, alpha).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(normal, 0, 0, 1).endVertex();
    }

    private static void quad(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                             float x0, float y0, float z0, float x1, float y1, float z1,
                             float x2, float y2, float z2, float x3, float y3, float z3,
                             int color, float nx, float ny, float nz, int light) {
        int red = (color >> 16) & 255;
        int green = (color >> 8) & 255;
        int blue = color & 255;
        vertex(consumer, matrix, normal, x0, y0, z0, 0, 1, red, green, blue, nx, ny, nz, light);
        vertex(consumer, matrix, normal, x1, y1, z1, 1, 1, red, green, blue, nx, ny, nz, light);
        vertex(consumer, matrix, normal, x2, y2, z2, 1, 0, red, green, blue, nx, ny, nz, light);
        vertex(consumer, matrix, normal, x3, y3, z3, 0, 0, red, green, blue, nx, ny, nz, light);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                               float x, float y, float z, float u, float v,
                               int red, int green, int blue, float nx, float ny, float nz, int light) {
        consumer.vertex(matrix, x, y, z).color(red, green, blue, 255).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(normal, nx, ny, nz).endVertex();
    }
}
