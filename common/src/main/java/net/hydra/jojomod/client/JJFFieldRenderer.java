package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.event.powers.jumpingJackFlash.ZeroGravityAccess;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class JJFFieldRenderer {
    private static final RenderType SHELL = layer("field");
    private static final RenderType WISP = layer("air_wisp");
    private static final int RINGS = 12;
    private static final int SIDES = 32;
    private static final Vec3[][] SPHERE = makeSphere();

    private static RenderType layer(String name) {
        return RenderType.entityTranslucent(new ResourceLocation("roundabout",
                "textures/entity/jumping_jack_flash/" + name + ".png"));
    }

    private static Vec3[][] makeSphere() {
        Vec3[][] points = new Vec3[RINGS + 1][SIDES + 1];
        for (int row = 0; row <= RINGS; row++) {
            double latitude = Math.PI * row / RINGS - Math.PI / 2;
            for (int col = 0; col <= SIDES; col++) {
                double longitude = Math.PI * col / SIDES * 2;
                points[row][col] = new Vec3(Math.cos(latitude) * Math.cos(longitude),
                        Math.sin(latitude), Math.cos(latitude) * Math.sin(longitude));
            }
        }
        return points;
    }

    public static void render(Minecraft mc, Camera camera, PoseStack poses, float partialTick) {
        if (mc.level == null) return;
        Vec3 eye = camera.getPosition();
        var buffers = mc.renderBuffers().bufferSource();
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof ZeroGravityAccess access)) continue;
            float radius = access.jjf$getFieldVisual();
            if (radius == 0 || entity.distanceToSqr(eye) > 64 * 64) continue;
            Vec3 offset = entity.getPosition(partialTick).subtract(eye);
            int light = mc.getEntityRenderDispatcher().getPackedLightCoords(entity, partialTick);
            poses.pushPose();
            poses.translate(offset.x, offset.y, offset.z);
            if (radius > 0) {
                poses.pushPose();
                poses.scale(radius, radius, radius);
                drawShell(poses.last(), buffers.getBuffer(SHELL), light);
                poses.popPose();
            }
            if (entity != camera.getEntity() || camera.isDetached()) {
                float phase = ((entity.tickCount + partialTick + (entity.getId() & 31)) % 36) / 36;
                double angle = entity.getId() * 2.4 + phase * 1.6;
                double distance = entity.getBbWidth() * 0.55 + 0.1;
                poses.translate(Math.cos(angle) * distance, entity.getBbHeight() * (0.25 + phase * 0.7),
                        Math.sin(angle) * distance);
                poses.mulPose(camera.rotation());
                float size = (float) Math.sin(Math.PI * phase) * 0.26F;
                poses.scale(size, size, size);
                drawSprite(poses.last(), buffers.getBuffer(WISP), light);
            }
            poses.popPose();
        }
    }

    private static void drawShell(PoseStack.Pose pose, VertexConsumer out, int light) {
        for (int row = 0; row < RINGS; row++) {
            for (int col = 0; col < SIDES; col++) {
                shellVertex(pose, out, light, row, col);
                shellVertex(pose, out, light, row + 1, col);
                shellVertex(pose, out, light, row + 1, col + 1);
                shellVertex(pose, out, light, row, col + 1);
            }
        }
    }

    private static void shellVertex(PoseStack.Pose pose, VertexConsumer out, int light, int row, int col) {
        Vec3 p = SPHERE[row][col];
        vertex(pose, out, light, (float) p.x, (float) p.y, (float) p.z,
                col / 4F, row / 3F, (float) p.x, (float) p.y, (float) p.z);
    }

    public static void drawSprite(PoseStack.Pose pose, VertexConsumer out, int light) {
        vertex(pose, out, light, -0.5F, -0.5F, 0, 0, 1, 0, 1, 0);
        vertex(pose, out, light, 0.5F, -0.5F, 0, 1, 1, 0, 1, 0);
        vertex(pose, out, light, 0.5F, 0.5F, 0, 1, 0, 0, 1, 0);
        vertex(pose, out, light, -0.5F, 0.5F, 0, 0, 0, 0, 1, 0);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer out, int light, float x, float y,
                               float z, float u, float v, float nx, float ny, float nz) {
        out.vertex(pose.pose(), x, y, z).color(255, 255, 255, 255).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light)
                .normal(pose.normal(), nx, ny, nz).endVertex();
    }
}
