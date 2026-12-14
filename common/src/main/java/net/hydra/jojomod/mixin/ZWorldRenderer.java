package net.hydra.jojomod.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.access.IDayInterpolationClientLevelData;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.client.ClientEffectUtil;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.hydra.jojomod.stand.powers.PowersKingNothing;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import oshi.util.tuples.Pair;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Mixin(LevelRenderer.class)
public class ZWorldRenderer {
    /** Get rid of the animation jitter of stopped mobs and chests thru deltatick */

    @Shadow
    @Final
    private ClientLevel level;

    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    @Final
    private EntityRenderDispatcher entityRenderDispatcher;

    @Shadow
    private Frustum capturedFrustum;

    @Shadow
    private Frustum cullingFrustum;

    @Shadow
    @Final
    private Vector3d frustumPos = null;

    @Shadow
    @Final
    private RenderBuffers renderBuffers;

    @Shadow
    public boolean shouldShowEntityOutlines() {
        return false;
    }

    @Shadow
    public boolean isChunkCompiled(BlockPos p_202431_) {
        return false;
    }

    @Inject(method = "doesMobEffectBlockSky", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$doesMobEffectBlockSky(Camera $$0, CallbackInfoReturnable<Boolean> cir) {

    }

    @Inject(method = "renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$doNotDeltaTickEntityWhenTimeIsStopped1(Entity $$0, double $$1, double $$2, double $$3,
            float $$4, PoseStack $$5, MultiBufferSource $$6, CallbackInfo ci) {

        if (((TimeStop) level).inTimeStopRange($$0) && ((TimeStop) level).CanTimeStopEntity($$0)
                && !($$0 instanceof FishingHook)) {
            double $$7 = Mth.lerp((double) $$4, $$0.xOld, $$0.getX());
            double $$8 = Mth.lerp((double) $$4, $$0.yOld, $$0.getY());
            double $$9 = Mth.lerp((double) $$4, $$0.zOld, $$0.getZ());
            float $$10 = Mth.lerp($$4, $$0.yRotO, $$0.getYRot());
            $$4 = ((IEntityAndData) $$0).roundabout$getPreTSTick();
            this.entityRenderDispatcher
                    .render($$0, $$7 - $$1, $$8 - $$2, $$9 - $$3, $$10, $$4, $$5, $$6,
                            this.entityRenderDispatcher.getPackedLightCoords($$0, $$4));
            ci.cancel();
        } else {
            Minecraft mc = Minecraft.getInstance();
            ((IEntityAndData) $$0).roundabout$setPreTSTick(mc.getFrameTime());
        }
    }

    @ModifyVariable(method = "renderSnowAndRain(Lnet/minecraft/client/renderer/LightTexture;FDDD)V", at = @At(value = "HEAD"), ordinal = 0)
    private float roundabout$TSRainCancel(float $$1) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player != null) {
            if (((TimeStop) player.level()).inTimeStopRange(player)) {
                return this.minecraft.level.getRainLevel(((IEntityAndData) player).roundabout$getPreTSTick());
            }
        }
        return $$1;
    }

    @Inject(method = "renderClouds", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$renderClouds(PoseStack $$0, Matrix4f $$1, float $$2, double $$3, double $$4, double $$5,
            CallbackInfo ci) {

    }

    @ModifyVariable(method = "renderClouds(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FDDD)V", at = @At(value = "HEAD"), ordinal = 0)
    private float roundabout$TSCloudCancel(float $$2) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player != null) {
            if (((TimeStop) player.level()).inTimeStopRange(player)) {
                return ((IEntityAndData) player).roundabout$getPreTSTick();
            }
        }
        return $$2;
    }

    /** Interpolate Time during/after timestop or made in heaven */
    @Inject(method = "renderLevel", at = @At(value = "HEAD"), cancellable = true)
    private void roundaboutRenderLevel(PoseStack $$0, float $$1, long $$2, boolean $$3, Camera $$4,
            GameRenderer $$5, LightTexture $$6, Matrix4f $$7, CallbackInfo ci) {
        IDayInterpolationClientLevelData levelTimeData = ((IDayInterpolationClientLevelData) this.level.getLevelData());
        if (levelTimeData.roundabout$getRoundaboutInterpolatingDaytime()) {
            /*
             * If a timestop is active, don't tick through a MIH or instead interpolate back
             */
            if (!levelTimeData.roundabout$getRoundaboutTimeStopInitialized()) {
                long dayTime = levelTimeData.roundabout$getRoundaboutDayTimeMinecraft();
                long dayTimeOld = levelTimeData.roundabout$getRoundaboutDayTimeActual();
                long distance = dayTime - dayTimeOld;
                if (Math.abs(distance) > 1L) {
                    levelTimeData.roundabout$setRoundaboutDayTimeActual((long) (dayTimeOld
                            + $$1 * Math.min(distance, levelTimeData.roundabout$getInterpolationMaxStep())));
                    // levelTimeData.roundabout$setRoundaboutDayTimeActual((long)
                    // Mth.lerp((double)$$1, dayTimeOld, dayTime));
                } else {
                    levelTimeData.roundabout$setRoundaboutInterpolatingDaytime(false);
                }
            }
        }

    }

    @Inject(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/debug/DebugRenderer;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;DDD)V", shift = At.Shift.BEFORE))
    private void roundabout$renderPurpleBox(
            PoseStack poseStack,
            float partialTick,
            long finishTimeNano,
            boolean renderBlockOutline,
            Camera camera,
            GameRenderer gameRenderer,
            LightTexture lightTexture,
            Matrix4f projectionMatrix,
            CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.level == null) {
            return;
        }

        net.hydra.jojomod.client.JJFFieldRenderer.render(mc, camera, poseStack, partialTick);

        if (ClientUtil.getPlayer() != null
                && ((StandUser) ClientUtil.getPlayer()).roundabout$getStandPowers() instanceof PowersD4C pd4) {
            if (pd4.isInSelectionMode) {
                if (pd4.altStartBlockPos != null) {
                    if (pd4.altEndBlockPos != null) {
                        if (pd4.altBlockPhase == 2){
                            ClientEffectUtil.renderPurpleBox(
                                    poseStack,
                                    mc.renderBuffers().bufferSource(),
                                    camera,
                                    pd4.altStartBlockPos,
                                    pd4.altEndBlockPos,
                                    0.61F,  // R
                                    1.0F,  // G
                                    0.58F,  // B
                                    1.0F);   // A
                        } else {
                            ClientEffectUtil.renderPurpleBox(
                                    poseStack,
                                    mc.renderBuffers().bufferSource(),
                                    camera,
                                    pd4.altStartBlockPos,
                                    pd4.altEndBlockPos,
                                    1.0F,  // R
                                    0.68F,  // G
                                    0.94F,  // B
                                    1.0F);   // A
                        }
                    } else {
                        if (pd4.isInBlockMode) {
                            ClientEffectUtil.renderPurpleBox(
                                    poseStack,
                                    mc.renderBuffers().bufferSource(),
                                    camera,
                                    pd4.altStartBlockPos,
                                    pd4.altStartBlockPos,
                                    1.0F,  // R
                                    0.68F,  // G
                                    0.94F,  // B
                                    1.0F);   // A
                        }
                    }
                }
            } else {
                if (pd4.altBlockPos != null) {
                    ClientEffectUtil.renderPurpleBox(
                            poseStack,
                            mc.renderBuffers().bufferSource(),
                            camera,
                            pd4.altBlockPos,
                            pd4.altBlockPos,
                            0.7F,  // R
                            0.0F,  // G
                            1.0F,  // B
                            1.0F);   // A
                }
            }
        }
        // hijacking d4c's block highlight for diver down ore highlight
        if (ClientUtil.getPlayer() != null
                && ((StandUser) ClientUtil.getPlayer()).roundabout$getStandPowers() instanceof PowersDiverDown pdd) {
            if (pdd.isPiloting() && !pdd.detectedOres.isEmpty()) {
                for (BlockPos pos : pdd.detectedOres) {
                    ClientEffectUtil.highlightBlocksThroughWalls(
                            poseStack,
                            mc.renderBuffers().bufferSource(),
                            camera,
                            pos,
                            pos,
                            0.0F, // R
                            0.9F, // G
                            0.85F, // B (makes diver down's green/teal color for highlighting)
                            1.0F // A
                    );
                }
            }
        }

        if (ClientUtil.getPlayer() != null
                && ((StandUser) ClientUtil.getPlayer()).roundabout$getStandPowers() instanceof PowersBadCompany pbc) {
            if (pbc.selectedTank != null) {

                Vec2 rot = new Vec2((pbc.getSelf().getYHeadRot() % 360), pbc.getSelf().getXRot());

                Direction gdir = ((IGravityEntity) pbc.self).roundabout$getGravityDirection();
                Vec2 twoVecGrav = RotationUtil.rotPlayerToWorld(rot, gdir);

                Vec3 dir = DamageHandler.getRotationVector(twoVecGrav.y, (float) twoVecGrav.x).normalize();

                ClientEffectUtil.renderLine(
                        poseStack,
                        mc.renderBuffers().bufferSource(),
                        camera,
                        new Vector3f(1, 0.1f, 0.1f),
                        0.8f,
                        pbc.selectedTank.getEyePosition(1),
                        pbc.selectedTank.getEyePosition(1).add(dir.scale(pbc.selectedTank.getMaxShootDistance() + 0.1))
                        );

            }
        }

        // what is a mere president to the king?
        if (ClientUtil.getPlayer() != null
                && ((StandUser) ClientUtil.getPlayer()).roundabout$getStandPowers() instanceof PowersKingNothing pkn) {
            if (pkn.isTrackingItem() || pkn.isTrackingMemorizedScent()) {
                int hexColor = pkn.getVisualInfo().highlightColor();
                Set<BlockPos> alreadyRendered = new HashSet<>();
                Vector3f color = new Vector3f(((hexColor >> 16) & 0xFF) / 255.0F, ((hexColor >> 8) & 0xFF) / 255.0F,
                        (hexColor & 0xFF) / 255.0F);
                for (Pair<BlockPos, BlockPos> posPair : pkn.highlightBPosPairs) {
                    if (pkn.isxRayMode()) {
                        ClientEffectUtil.highlightBlocksThroughWalls(
                                poseStack,
                                mc.renderBuffers().bufferSource(),
                                camera,
                                posPair.getA(),
                                posPair.getB(),
                                color.x, // R
                                color.y, // G
                                color.z, // B (makes diver down's green/teal color for highlighting)
                                1.0F // A
                        );
                    }
                    ClientEffectUtil.renderPurpleBox(poseStack,
                            mc.renderBuffers().bufferSource(),
                            camera,
                            posPair.getA(),
                            posPair.getB(),
                            color.x,
                            color.y,
                            color.z,
                            1.0f);
                    alreadyRendered.add(posPair.getA());
                    alreadyRendered.add(posPair.getB());
                }
                for (BlockPos pos : pkn.highlightBPosses) {
                    if (alreadyRendered.contains(pos)) continue;
                    if (pkn.isxRayMode()) {
                        ClientEffectUtil.highlightBlocksThroughWalls(
                                poseStack,
                                mc.renderBuffers().bufferSource(),
                                camera,
                                pos,
                                pos,
                                color.x, // R
                                color.y, // G
                                color.z, // B (makes diver down's green/teal color for highlighting)
                                1.0F // A
                        );
                    }
                    ClientEffectUtil.renderPurpleBox(poseStack,
                            mc.renderBuffers().bufferSource(),
                            camera,
                            pos,
                            pos,
                            color.x,
                            color.y,
                            color.z,
                            1.0f);
                }
            }
        }
    }

    @Inject(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch()V", ordinal = 0, shift = At.Shift.BEFORE), locals = LocalCapture.CAPTURE_FAILHARD)
    private void roundabout$RenderLevelEntities(PoseStack $$0, float $$1, long $$2, boolean $$3, Camera $$4,
            GameRenderer $$5, LightTexture $$6, Matrix4f $$7, CallbackInfo ci) {
        /*
         * Vec3 vec3 = $$4.getPosition();
         * double d0 = vec3.x();
         * double d1 = vec3.y();
         * double d2 = vec3.z();
         * boolean flag = this.capturedFrustum != null;
         * Frustum frustum;
         * if (flag) {
         * frustum = this.capturedFrustum;
         * frustum.prepare(this.frustumPos.x, this.frustumPos.y, this.frustumPos.z);
         * } else {
         * frustum = this.cullingFrustum;
         * }
         * for(Entity entity : this.level.entitiesForRendering()) {
         * if (this.entityRenderDispatcher.shouldRender(entity, frustum, d0, d1, d2) ||
         * entity.hasIndirectPassenger(this.minecraft.player)) {
         * MultiBufferSource multibuffersource;
         * if (this.shouldShowEntityOutlines() &&
         * this.minecraft.shouldEntityAppearGlowing(entity)) {
         * multibuffersource = this.renderBuffers.outlineBufferSource();
         * } else {
         * multibuffersource = this.renderBuffers.bufferSource();
         * }
         * 
         * BlockPos blockpos = entity.blockPosition();
         * if ((this.level.isOutsideBuildHeight(blockpos.getY()) ||
         * this.isChunkCompiled(blockpos)) && (entity != $$4.getEntity() ||
         * $$4.isDetached() || $$4.getEntity() instanceof LivingEntity &&
         * ((LivingEntity)$$4.getEntity()).isSleeping()) && (!(entity instanceof
         * LocalPlayer) || $$4.getEntity() == entity || (entity == minecraft.player &&
         * !minecraft.player.isSpectator()))) {
         * SethanRenderer.renderEntity(this.entityRenderDispatcher, entity, d0, d1, d2,
         * $$1, $$0, multibuffersource);
         * }
         * }
         * }
         */
    }

    @Inject(method = "tick", at = @At(value = "HEAD"), cancellable = true)
    private void RoundaboutCancelRenderTicks(CallbackInfo ci) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player != null) {
            if (((TimeStop) player.level()).inTimeStopRange(player)) {
                ci.cancel();
            }
        }
    }
}
