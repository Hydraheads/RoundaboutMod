package net.hydra.jojomod.client.cmoon;

import com.mojang.blaze3d.vertex.*;
import net.hydra.jojomod.util.gravity.cmoon.FieldFoldProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class FieldFolds extends RenderType {
    private FieldFolds() {
        super("unused", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 256, false, false, () -> {},
                () -> {});
    }

    private static final RenderType FOLDS = create("cmoon_spatial_folds", DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.QUADS, 65536, false, false, CompositeState.builder()
            .setShaderState(POSITION_COLOR_SHADER).setTransparencyState(TRANSLUCENT_TRANSPARENCY)
            .setDepthTestState(LEQUAL_DEPTH_TEST).setWriteMaskState(COLOR_WRITE).setCullState(NO_CULL)
            .setOutputState(MAIN_TARGET).createCompositeState(false));

    public static void draw(LivingEntity owner, Matrix4f view, float partial, float strength) {
        if (strength <= .001f) return;
        var mc = Minecraft.getInstance();
        Vec3 feet = owner.getBoundingBox().getCenter().add(owner.getPosition(partial).subtract(owner.position()))
                .subtract(mc.gameRenderer.getMainCamera().getPosition()).add(0, -owner.getBbHeight() / 2, 0);
        float ticks = owner.level().getGameTime() + partial;
        var buffers = mc.renderBuffers().bufferSource();
        var vertices = buffers.getBuffer(FOLDS);
        for (int ribbon = 0; ribbon < FieldFoldProfile.RIBBONS; ribbon++)
            for (int segment = 0; segment < FieldFoldProfile.SEGMENTS; segment++)
                for (int lane = 0; lane < FieldFoldProfile.LANES; lane++) {
                    float u = segment / (float) FieldFoldProfile.SEGMENTS;
                    float next = (segment + 1) / (float) FieldFoldProfile.SEGMENTS;
                    float a = -1 + 2 * lane / (float) FieldFoldProfile.LANES;
                    float b = -1 + 2 * (lane + 1) / (float) FieldFoldProfile.LANES;
                    vertex(vertices, view, feet, ribbon, u, a, ticks, owner.getBbHeight(), strength);
                    vertex(vertices, view, feet, ribbon, next, a, ticks, owner.getBbHeight(), strength);
                    vertex(vertices, view, feet, ribbon, next, b, ticks, owner.getBbHeight(), strength);
                    vertex(vertices, view, feet, ribbon, u, b, ticks, owner.getBbHeight(), strength);
                }
        buffers.endBatch(FOLDS);
    }

    private static void vertex(VertexConsumer vertices, Matrix4f view, Vec3 feet, int ribbon, float u, float across,
            float ticks, float height, float strength) {
                var p = FieldFoldProfile.sample(ribbon, u, across, ticks, height);
                boolean shadow = across < -.5f;
                int shade = shadow ? 32 : 228;
                float opacity = p.alpha() * strength * (shadow ? .4f : 1);
                vertices.vertex(view, (float) feet.x + p.x(), (float) feet.y + p.y(), (float) feet.z + p.z())
                        .color(shade, shade, shade, Math.round(255 * opacity)).endVertex();
            }
}
