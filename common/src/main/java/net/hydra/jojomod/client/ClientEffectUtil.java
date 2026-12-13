package net.hydra.jojomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.hydra.jojomod.access.ITrailedEntity;
import net.hydra.jojomod.event.TerrainFragments;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.*;

import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class ClientEffectUtil {
    public static final List<TrailRenderer.LingeringTrail> lingeringTrails = new ArrayList<>();

    public static void renderLine(PoseStack poseStack,
                                  MultiBufferSource buffer,
                                  Camera camera,
                                  Vector3f color, float alpha, Vec3 start, Vec3 end) {

        Vec3 cameraPos = camera.getPosition();

        poseStack.pushPose();

        poseStack.translate(
                -cameraPos.x,
                -cameraPos.y,
                -cameraPos.z
        );

        VertexConsumer vertexConsumer =
                buffer.getBuffer(RenderType.lines());


        Matrix4f $$15 = poseStack.last().pose();
        Matrix3f $$16 = poseStack.last().normal();


        vertexConsumer.vertex($$15, (float)start.x(), (float)start.y(), (float)start.z()).color(color.x, color.y, color.z, alpha).normal($$16, 1.0F, 0.0F, 0.0F).endVertex();
        vertexConsumer.vertex($$15, (float)end.x(), (float)end.y(), (float)end.z()).color(color.x, color.y, color.z, alpha).normal($$16, 1.0F, 0.0F, 0.0F).endVertex();

        poseStack.popPose();

    }

    public static void spawnTerrainFragment(LocalPlayer player) {
        if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().generalSettings != null &&
                !ConfigManager.getClientConfig().generalSettings.timeEraseBlocks){
            return;
        }
        if (player != null && (((TimeStop) player.level()).inTimeStopRange(player))){
            return;
        }
        Level level = player.level();
        RandomSource random = level.random;

        int radius = 30;

        int x = Mth.floor(player.getX()) + random.nextInt(radius * 2 + 1) - radius;
        int z = Mth.floor(player.getZ()) + random.nextInt(radius * 2 + 1) - radius;

        int y = Mth.floor(player.getY()) + 20;

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(x, y, z);

        while (pos.getY() > level.getMinBuildHeight()) {

            BlockState state = level.getBlockState(pos);

            if (level.getBlockState(pos.above()).isSolid()) {
                pos.move(Direction.DOWN);
                continue;
            }

            if (!state.isAir()
                    && state.getRenderShape() == RenderShape.MODEL
                    && state.getFluidState().isEmpty()
                    && state.isSolidRender(level, pos)) {

                TerrainFragments fragment = new TerrainFragments();

                fragment.state = state;

                fragment.pos = Vec3.atCenterOf(pos).add(
                        random.nextDouble() * 0.4 - 0.2,
                        0.05,
                        random.nextDouble() * 0.4 - 0.2
                );

                fragment.prevPos = fragment.pos;

                fragment.velocity = new Vec3(
                        random.nextGaussian() * 0.01,
                        0.04 + random.nextDouble() * 0.02,
                        random.nextGaussian() * 0.01
                );

                fragment.rotX = random.nextFloat() * 360F;
                fragment.rotY = random.nextFloat() * 360F;
                fragment.rotZ = random.nextFloat() * 360F;

                fragment.prevRotX = fragment.rotX;
                fragment.prevRotY = fragment.rotY;
                fragment.prevRotZ = fragment.rotZ;

                fragment.rotSpeedX = random.nextFloat() * 4F - 2F;
                fragment.rotSpeedY = random.nextFloat() * 4F - 2F;
                fragment.rotSpeedZ = random.nextFloat() * 4F - 2F;

                fragment.prevScale = 1;
                fragment.scale = 1;

                fragment.age = 0;
                fragment.maxAge = 50 + random.nextInt(30);

                terrainFragments.add(fragment);
                return;
            }

            pos.move(Direction.DOWN);
        }
    }

    public static void renderPurpleBox(
            PoseStack poseStack,
            MultiBufferSource buffer,
            Camera camera,
            BlockPos pos1,
            BlockPos pos2,
            float r,
            float g,
            float b,
            float a
    ) {
        int minX = Math.min(pos1.getX(), pos2.getX());
        int minY = Math.min(pos1.getY(), pos2.getY());
        int minZ = Math.min(pos1.getZ(), pos2.getZ());

        int maxX = Math.max(pos1.getX(), pos2.getX());
        int maxY = Math.max(pos1.getY(), pos2.getY());
        int maxZ = Math.max(pos1.getZ(), pos2.getZ());

        AABB box = new AABB(
                minX - 0.004,
                minY - 0.004,
                minZ - 0.004,
                maxX + 1.004,
                maxY + 1.004,
                maxZ + 1.004
        );

        Vec3 cameraPos = camera.getPosition();

        poseStack.pushPose();

        poseStack.translate(
                -cameraPos.x,
                -cameraPos.y,
                -cameraPos.z
        );

        // Make the lines thicker
        //RenderSystem.lineWidth(4.0F);

        VertexConsumer vertexConsumer =
                buffer.getBuffer(RenderType.lines());

        LevelRenderer.renderLineBox(
                poseStack,
                vertexConsumer,
                box,
                r,  // R
                g,  // G
                b,  // B
                a   // A
        );

        poseStack.popPose();

        // IMPORTANT: restore the default line width
        RenderSystem.lineWidth(1.0F);
    }

    public static final List<TerrainFragments> terrainFragments = new ArrayList<>();
    public static void updateTerrainFragments() {
        if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().generalSettings != null &&
                !ConfigManager.getClientConfig().generalSettings.timeEraseBlocks){
            return;
        }
        Player player = ClientUtil.getPlayer();
        if (player != null && (((TimeStop) player.level()).inTimeStopRange(player))){
            return;
        }

        Iterator<TerrainFragments> it = terrainFragments.iterator();

        while (it.hasNext()) {

            TerrainFragments frag = it.next();

            frag.prevPos = frag.pos;

            frag.prevRotX = frag.rotX;
            frag.prevRotY = frag.rotY;
            frag.prevRotZ = frag.rotZ;

            frag.velocity = frag.velocity.add(0, 0.005, 0);

            frag.pos = frag.pos.add(frag.velocity);

            frag.rotX += frag.rotSpeedX;
            frag.rotY += frag.rotSpeedY;
            frag.rotZ += frag.rotSpeedZ;
            frag.prevScale = frag.scale;

            if (ClientUtil.isUsingTimeErase && frag.age < frag.maxAge) {
                frag.scale = 1.0F;
            } else {
                frag.scale = Math.max(0.0F, frag.scale - 0.05F);
            }
            frag.age++;

            if (frag.scale <= 0) {
                it.remove();
            }
        }
    }

    /**
     * Renders wireframe boxes that render through walls and solid ground.
     * Batches all boxes into a single draw call for high performance.
     * Could be used for something like ore detection, or marking a block through walls for later.
     */
    public static void highlightBlocksThroughWalls(
            PoseStack poseStack,
            MultiBufferSource buffer,
            Camera camera,
            BlockPos pos1,
            BlockPos pos2,
            float r, float g, float b, float a
    ) {
        if (pos1 == null || pos2 == null) return;

        Vec3 cameraPos = camera.getPosition();
        poseStack.pushPose();
        poseStack.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
        Matrix4f matrix = poseStack.last().pose();

        // Disables depth testing so lines render through all solid ground/blocks
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.lineWidth(5F);

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder bufferBuilder = tesselator.getBuilder();
        bufferBuilder.begin(VertexFormat.Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);

        boolean pos1IsMinX = pos1.getX() < pos2.getX();
        boolean pos1IsMinY = pos1.getY() < pos2.getY();
        boolean pos1IsMinZ = pos1.getZ() < pos2.getZ();

        float x0 = (pos1IsMinX ? pos1 : pos2).getX();
        float y0 = (pos1IsMinY ? pos1 : pos2).getY();
        float z0 = (pos1IsMinZ ? pos1 : pos2).getZ();
        float x1 = (!pos1IsMinX ? pos1 : pos2).getX() + 1.0F;
        float y1 = (!pos1IsMinY ? pos1 : pos2).getY() + 1.0F;
        float z1 = (!pos1IsMinZ ? pos1 : pos2).getZ() + 1.0F;

        // Bottom 4 edges
        bufferBuilder.vertex(matrix, x0, y0, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y0, z0).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y0, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y0, z1).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y0, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y0, z1).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x0, y0, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y0, z0).color(r, g, b, a).endVertex();

        // Top 4 edges
        bufferBuilder.vertex(matrix, x0, y1, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y1, z0).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y1, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y1, z1).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y1, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y1, z1).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x0, y1, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y1, z0).color(r, g, b, a).endVertex();

        // Vertical 4 edges
        bufferBuilder.vertex(matrix, x0, y0, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y1, z0).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y0, z0).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y1, z0).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x1, y0, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x1, y1, z1).color(r, g, b, a).endVertex();

        bufferBuilder.vertex(matrix, x0, y0, z1).color(r, g, b, a).endVertex();
        bufferBuilder.vertex(matrix, x0, y1, z1).color(r, g, b, a).endVertex();

        tesselator.end();

        // Restore OpenGL state
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        poseStack.popPose();
    }

    public static void detachTrail(Entity entity, List<Vec3> points, int maxAge) {
        if (entity instanceof ITrailedEntity trailed && !trailed.roundabout$shouldRecordTrail()) return;
        if (points == null || points.size() < 2 || maxAge <= 0) return;
        int light = LevelRenderer.getLightColor(entity.level(), entity.blockPosition());
        TrailRenderer.Settings settings = TrailRenderer.getSettingsFor(entity);
        lingeringTrails.add(new TrailRenderer.LingeringTrail(new ArrayList<>(points), settings, light, maxAge));
    }

    public static void updateLingeringTrails() {
        if (lingeringTrails.isEmpty()) return;

        Iterator<TrailRenderer.LingeringTrail> it = lingeringTrails.iterator();
        while (it.hasNext()) {
            TrailRenderer.LingeringTrail trail = it.next();
            if (!trail.points.isEmpty()) {
                trail.points.remove(0);
            }
            if (trail.points.size() < 2) {
                it.remove();
            }
        }
    }

    public static void renderLingeringTrails(
            PoseStack poseStack,
            MultiBufferSource buffer,
            Camera camera,
            float partialTick
    ) {
        if (lingeringTrails.isEmpty()) return;

        Vec3 cameraPos = camera.getPosition();
        for (TrailRenderer.LingeringTrail trail : lingeringTrails) {
            poseStack.pushPose();
            TrailRenderer.drawTrailRaw(
                    cameraPos,
                    trail.points,
                    poseStack.last(),
                    trail.packedLight,
                    0.0f,
                    trail.settings,
                    buffer
            );
            poseStack.popPose();
        }

        if (buffer instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(ModRenderTypes.TRAIL_RENDER_TYPE);
        }
    }
}
