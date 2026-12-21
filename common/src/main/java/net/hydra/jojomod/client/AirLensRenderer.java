package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.client.AirLensClientRender;
import net.hydra.jojomod.entity.AirLensEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.client.shader.RCoreShader;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AirLensRenderer extends EntityRenderer<AirLensEntity> {
    private static final ResourceLocation EMPTY_TEXTURE = new ResourceLocation("roundabout", "textures/misc/empty.png");

    private record SubSphere(
            double ox, double oy, double oz,
            float radius,
            float strength,
            float biasX,
            float biasY,
            boolean outward
    ) {}

    public AirLensRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(AirLensEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (RCoreShader.roundabout$airLensProgram == null) {
            return;
        }

        if (bufferSource instanceof MultiBufferSource.BufferSource batch) {
            batch.endBatch();
        }

        float r = entity.getEffectiveRadius(partialTick);
        if (r <= 0.001F) {
            return;
        }

        // overlapping spheres with different distortion values
        List<SubSphere> spheres = new ArrayList<>(3);
        spheres.add(new SubSphere(
                -r * 0.18, r * 0.05, -r * 0.12,
                r * 0.72F,
                0.45F,
                0.38F, 0.58F,
                true
        ));
        spheres.add(new SubSphere(
                r * 0.24, -r * 0.08, r * 0.16,
                r * 0.58F,
                0.80F,
                0.64F, 0.40F,
                false
        ));
        spheres.add(new SubSphere(
                r * 0.04, r * 0.16, -r * 0.20,
                r * 0.46F,
                0.95F,
                0.45F, 0.68F,
                true
        ));

        // sort farthest-to-nearest so closer spheres refract the distorted image of spheres behind them
        Vec3 camPos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Vec3 basePos = entity.getPosition(partialTick);
        spheres.sort(Comparator.comparingDouble((SubSphere s) ->
                camPos.distanceToSqr(basePos.x + s.ox, basePos.y + s.oy, basePos.z + s.oz)
        ).reversed());

        for (SubSphere sphere : spheres) {
            AirLensClientRender.recaptureScene();
            renderSingleSphere(poseStack, bufferSource, sphere);
        }
    }

    private void renderSingleSphere(PoseStack poseStack, MultiBufferSource bufferSource, SubSphere sphere) {
        poseStack.pushPose();
        poseStack.translate(sphere.ox, sphere.oy, sphere.oz);
        poseStack.scale(sphere.radius, sphere.radius, sphere.radius);

        int cr = Mth.clamp((int) (sphere.strength * 255.0F), 0, 255);
        int cg = Mth.clamp((int) (sphere.biasX * 255.0F), 0, 255);
        int cb = Mth.clamp((int) (sphere.biasY * 255.0F), 0, 255);
        int ca = sphere.outward ? 255 : 0;

        VertexConsumer consumer = bufferSource.getBuffer(AirLensClientRender.getRenderType());
        Matrix4f pose = poseStack.last().pose();

        int stacks = 16;
        int slices = 24;
        for (int i = 0; i < stacks; i++) {
            float phi0 = (float) (Math.PI * i / stacks);
            float phi1 = (float) (Math.PI * (i + 1) / stacks);

            for (int j = 0; j < slices; j++) {
                float theta0 = (float) (2.0 * Math.PI * j / slices);
                float theta1 = (float) (2.0 * Math.PI * (j + 1) / slices);

                emitSphereVertex(consumer, pose, phi0, theta0, cr, cg, cb, ca);
                emitSphereVertex(consumer, pose, phi1, theta0, cr, cg, cb, ca);
                emitSphereVertex(consumer, pose, phi1, theta1, cr, cg, cb, ca);
                emitSphereVertex(consumer, pose, phi0, theta1, cr, cg, cb, ca);
            }
        }

        poseStack.popPose();

        if (bufferSource instanceof MultiBufferSource.BufferSource batch) {
            batch.endBatch(AirLensClientRender.getRenderType());
        }
    }

    private static void emitSphereVertex(VertexConsumer consumer, Matrix4f pose, float phi, float theta, int r, int g, int b, int a) {
        float nx = Mth.sin(phi) * Mth.cos(theta);
        float ny = Mth.cos(phi);
        float nz = Mth.sin(phi) * Mth.sin(theta);
        float u = theta / (float) (2.0 * Math.PI);
        float v = phi / (float) Math.PI;

        consumer.vertex(pose, nx, ny, nz)
                .color(r, g, b, a)
                .uv(u, v)
                .endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(AirLensEntity entity) {
        return EMPTY_TEXTURE;
    }
}