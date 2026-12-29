package net.hydra.jojomod.client.models.cmoon.renderers;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.cmoon.BlockMarkerShape;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.entity.cmoon.GravityGlyph;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public final class GravityGlyphRenderer extends EntityRenderer<GravityGlyph> {
    public GravityGlyphRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(GravityGlyph glyph, float yaw, float partial, PoseStack pose, MultiBufferSource buffers,
            int light) {
                float age = glyph.tickCount + partial;
                if (age >= glyph.life()) return;
                float progress = BlockMarkerShape.progress(age, glyph.life());
                float fade = BlockMarkerShape.fade(progress);
                pose.pushPose();
                pose.mulPose(glyph.face().getRotation());
                VertexConsumer vertices = buffers.getBuffer(RenderType.beaconBeam(getTextureLocation(glyph), true));
                Matrix4f matrix = pose.last().pose();
                for (int x = 0; x < BlockMarkerShape.PIXELS; x++) for (int z = 0; z < BlockMarkerShape.PIXELS; z++) {
                    float pulse = BlockMarkerShape.pulse(x, z, progress);
                    if (pulse < .002f) continue;
                    float left = x * BlockMarkerShape.CELL - .5f;
                    float front = z * BlockMarkerShape.CELL - .5f;
                    float right = left + BlockMarkerShape.CELL;
                    float back = front + BlockMarkerShape.CELL;
                    float red = .48f + pulse * .39f;
                    float green = .82f + pulse * .13f;
                    float alpha = pulse * .82f;
                    vertex(vertices, matrix, left, .004f, front, red, green, alpha);
                    vertex(vertices, matrix, left, .004f, back, red, green, alpha);
                    vertex(vertices, matrix, right, .004f, back, red, green, alpha);
                    vertex(vertices, matrix, right, .004f, front, red, green, alpha);
                }
                float rise = BlockMarkerShape.rise(progress);
                if (rise > 0) {
                    column(vertices, matrix, BlockMarkerShape.COLUMN_RADIUS, BlockMarkerShape.COLUMN_HEIGHT * rise, fade * rise * .16f);
                    column(vertices, matrix, .18f, BlockMarkerShape.COLUMN_HEIGHT * rise, fade * rise * .3f);
                    column(vertices, matrix, .1f, BlockMarkerShape.COLUMN_HEIGHT * rise, fade * rise * .6f);
                }
                pose.popPose();
                super.render(glyph, yaw, partial, pose, buffers, light);
            }

    private static void column(VertexConsumer v, Matrix4f m, float radius, float height, float alpha) {
        float[][] corners = {
            {-radius, -radius}, {-radius, radius}, {radius, radius}, {radius, -radius}
        };
        for (int side = 0; side < 4; side++) {
            float[] a = corners[side], b = corners[(side + 1) % 4];
            vertex(v, m, a[0], 0, a[1], .86f, .96f, alpha);
            vertex(v, m, b[0], 0, b[1], .86f, .96f, alpha);
            vertex(v, m, b[0], height, b[1], .86f, .96f, alpha * .36f);
            vertex(v, m, a[0], height, a[1], .86f, .96f, alpha * .36f);
        }
        for (float[] c : corners) vertex(v, m, c[0], height, c[1], .9f, 1f, alpha * .36f);
    }

    private static void vertex(VertexConsumer v, Matrix4f m, float x, float y, float z, float red, float green,
            float alpha) {
                v.vertex(m, x, y, z).color(red, green, .2f, alpha).uv(0, 0).uv2(15728880).normal(0, 1, 0).endVertex();
            }

    @Override
    public ResourceLocation getTextureLocation(GravityGlyph glyph) {
        return Roundabout.location("textures/entity/field_white.png");
    }
}
