package net.hydra.jojomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GoldenRatioClient {
    private static final List<ResourceLocation> GOLDEN_RATIO_FRAMES = List.of(
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio0.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio1.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio2.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio3.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio4.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio5.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio6.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio7.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio8.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio9.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio10.png")
    );

    private static final float TEX_ASPECT = 1.0F;
    private static final float SPOT_HALF_WIDTH = 0.5F;
    private static final float SIZE_SCALE = 0.5F;
    private static final double SURFACE_MARGIN = 0.2D;

    private static final double SCAN_RANGE = 16.0D;
    private static final double FOCUS_CONE_DOT = 0.99D;
    private static final int CHARGE_TICKS = 16;

    private static final List<Integer> SPOTS = new ArrayList<>();
    private static final Set<Integer> SCANNED_ENTITIES = new HashSet<>();
    private static int focusedEntityId = -1;
    private static int focusTicks = 0;
    private static int prevFocusTicks = 0;
    private static int lastActiveTick = -1;

    private static boolean isGoldenRatioEntity(Entity entity) {
        return MainUtil.SPIN_GOLDEN_RATIO.contains(entity.getType());
    }

    // checks for existing golden ratio stuff then lets the player scan them
    public static void tick(Player player) {
        lastActiveTick = player.tickCount;
        SPOTS.clear();

        AABB box = player.getBoundingBox().inflate(SCAN_RANGE);
        List<LivingEntity> candidates = player.level().getEntitiesOfClass(
                LivingEntity.class,
                box,
                e -> e != player && e.isAlive() && !e.isRemoved()
                        && isGoldenRatioEntity(e)
                        && player.hasLineOfSight(e)
        );

        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        int bestId = -1;
        double bestDot = FOCUS_CONE_DOT;

        for (LivingEntity target : candidates) {
            SPOTS.add(target.getId());

            Vec3 center = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
            Vec3 toTarget = center.subtract(eyePos);
            if (toTarget.lengthSqr() < 1.0E-6D) {
                continue;
            }
            double dot = look.dot(toTarget.normalize());
            if (dot > bestDot) {
                bestDot = dot;
                bestId = target.getId();
            }
        }

        if (bestId == -1) {
            focusedEntityId = -1;
            focusTicks = 0;
            prevFocusTicks = 0;
        } else if (bestId != focusedEntityId) {
            focusedEntityId = bestId;
            int startTicks = SCANNED_ENTITIES.contains(bestId) ? CHARGE_TICKS : 0;
            focusTicks = startTicks;
            prevFocusTicks = startTicks;
        } else if (SCANNED_ENTITIES.contains(bestId)) {
            focusTicks = CHARGE_TICKS;
            prevFocusTicks = CHARGE_TICKS;
        } else {
            prevFocusTicks = focusTicks;
            focusTicks = Math.min(CHARGE_TICKS, focusTicks + 1);
            if (focusTicks >= CHARGE_TICKS) {
                SCANNED_ENTITIES.add(bestId);
            }
        }

        SCANNED_ENTITIES.removeIf(id -> {
            Entity e = player.level().getEntity(id);
            return e == null || !e.isAlive() || e.isRemoved();
        });
    }

    public static void clear() {
        SPOTS.clear();
        focusedEntityId = -1;
        focusTicks = 0;
        prevFocusTicks = 0;
        SCANNED_ENTITIES.clear();
    }

    public static void render(PoseStack poseStack, Camera camera, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || SPOTS.isEmpty()) {
            return;
        }

        int dt = mc.player.tickCount - lastActiveTick;
        if (dt < 0 || dt > 2) {
            clear();
            return;
        }

        Vec3 camPos = camera.getPosition();
        float ageTicks = mc.player.tickCount + partialTick;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        for (int entityId : SPOTS) {
            Entity entity = mc.level.getEntity(entityId);
            if (entity == null || entity.isRemoved()) {
                continue;
            }

            double ex = Mth.lerp(partialTick, entity.xo, entity.getX());
            double ey = Mth.lerp(partialTick, entity.yo, entity.getY()) + entity.getBbHeight() * 0.5D;
            double ez = Mth.lerp(partialTick, entity.zo, entity.getZ());

            double dx = camPos.x - ex;
            double dy = camPos.y - ey;
            double dz = camPos.z - ez;
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dist > 1.0E-4D) {
                double invDist = 1.0D / dist;
                double nx = dx * invDist;
                double ny = dy * invDist;
                double nz = dz * invDist;

                double bbHalfW = entity.getBbWidth() * 0.5D;
                double bbHalfH = entity.getBbHeight() * 0.5D;
                double surfaceOffset = (Math.abs(nx) + Math.abs(nz)) * bbHalfW
                        + Math.abs(ny) * bbHalfH
                        + SURFACE_MARGIN;
                double pull = Math.min(surfaceOffset, Math.max(0.0D, dist - 0.25D));

                ex += nx * pull;
                ey += ny * pull;
                ez += nz * pull;
            }

            boolean focused = (entityId == focusedEntityId);
            boolean scanned = SCANNED_ENTITIES.contains(entityId);
            float progress = scanned
                    ? 1.0F
                    : (focused
                    ? Mth.clamp(Mth.lerp(partialTick, prevFocusTicks, focusTicks) / (float) CHARGE_TICKS, 0.0F, 1.0F)
                    : 0.0F);

            int frameIndex = (scanned || focused) ? getFrameIndex(progress) : 0;
            RenderSystem.setShaderTexture(0, GOLDEN_RATIO_FRAMES.get(frameIndex));

            poseStack.pushPose();
            poseStack.translate(ex - camPos.x, ey - camPos.y, ez - camPos.z);
            poseStack.mulPose(camera.rotation());
            drawQuad(poseStack.last().pose(), progress, focused || scanned, ageTicks, getSpotHalfWidth(entity));
            poseStack.popPose();
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static int getFrameIndex(float progress) {
        int lastIndex = GOLDEN_RATIO_FRAMES.size() - 1;
        if (lastIndex <= 0) {
            return 0;
        }
        return Mth.clamp((int) (progress * lastIndex), 0, lastIndex);
    }

    // scales the ratio based on the entity
    private static float getSpotHalfWidth(Entity entity) {
        float maxDim = Math.max(entity.getBbWidth(), entity.getBbHeight());
        return Math.max(SPOT_HALF_WIDTH, maxDim * SIZE_SCALE);
    }

    private static void emitQuadVertex(BufferBuilder buffer, Matrix4f matrix,
                                       float qx, float qy, float halfW, float halfH,
                                       float r, float g, float b, float a) {
        float u = 0.5F - qx * 0.5F;
        float v = 0.5F - qy * 0.5F;
        buffer.vertex(matrix, qx * halfW, qy * halfH, 0.0F)
                .uv(u, v)
                .color(r, g, b, a)
                .endVertex();
    }

    private static void emitFullQuad(BufferBuilder buffer, Matrix4f matrix,
                                     float halfW, float halfH,
                                     float r, float g, float b, float a) {
        emitQuadVertex(buffer, matrix, 1.0F, 1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, 1.0F, -1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, -1.0F, halfW, halfH, r, g, b, a);

        emitQuadVertex(buffer, matrix, 1.0F, 1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, -1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, 1.0F, halfW, halfH, r, g, b, a);
    }

    private static void drawQuad(Matrix4f matrix, float progress, boolean focused, float ageTicks, float baseHalfWidth) {
        float scale = (focused && progress >= 1.0F) ? 1.0F : (focused ? Mth.lerp(progress, 0.95F, 1.0F) : 0.9F);
        float halfW = baseHalfWidth * scale;
        float halfH = (baseHalfWidth / TEX_ASPECT) * scale;

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.getBuilder();
        buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
        emitFullQuad(buffer, matrix, halfW, halfH, 1.0F, 1.0F, 1.0F, 1.0F);
        tesselator.end();
    }

    public static boolean hasScannedEntity() {
        return !SCANNED_ENTITIES.isEmpty();
    }
}