package net.hydra.jojomod.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.ILevelRenderer;
import net.hydra.jojomod.client.*;
import net.hydra.jojomod.entity.KingCrimsonCloneEntity;
import net.hydra.jojomod.entity.TimeSkipSnapshot;
import net.hydra.jojomod.entity.objects.GrabbedMobSoul;
import net.hydra.jojomod.entity.projectile.CinderellaVisageDisplayEntity;
import net.hydra.jojomod.entity.projectile.CrossfireHurricaneEntity;
import net.hydra.jojomod.entity.projectile.PWBigMeteorEntity;
import net.hydra.jojomod.entity.projectile.PWMeteorEntity;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.hydra.jojomod.entity.stand.KingCrimsonEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.stand.SurvivorEntity;
import net.hydra.jojomod.entity.substand.LifeTrackerEntity;
import net.hydra.jojomod.event.TerrainFragments;
import net.hydra.jojomod.event.index.AnubisMemory;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.stand.powers.Powers200Balloons;
import net.hydra.jojomod.stand.powers.PowersAnubis;
import net.hydra.jojomod.stand.powers.PowersKingCrimson;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.client.shader.RPostShaderRegistry;
import net.zetalasis.client.shader.callback.RenderCallbackRegistry;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;
import java.util.Iterator;

@Mixin(LevelRenderer.class)
public abstract class ZLevelRenderer implements ILevelRenderer {

    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Nullable
    private ClientLevel level;
    @Shadow
    @Final
    private RenderBuffers renderBuffers;

    @Shadow
    protected abstract void renderHitOutline(PoseStack $$0, VertexConsumer $$1, Entity $$2, double $$3, double $$4, double $$5, BlockPos $$6, BlockState $$7);

    @Shadow
    @Final
    private EntityRenderDispatcher entityRenderDispatcher;

    @Shadow
    @Nullable
    public abstract RenderTarget entityTarget();

    @Shadow protected abstract void renderEntity(Entity $$0, double $$1, double $$2, double $$3, float $$4, PoseStack $$5, MultiBufferSource $$6);

    @Shadow private boolean captureFrustum;
    @Shadow @Nullable private Frustum capturedFrustum;
    @Shadow @Final private Vector3d frustumPos;
    @Shadow private Frustum cullingFrustum;

    @Shadow protected abstract boolean shouldShowEntityOutlines();

    @Shadow public abstract boolean isChunkCompiled(BlockPos $$0);

    @Shadow @Nullable private ViewArea viewArea;

    @Shadow
    protected abstract boolean doesMobEffectBlockSky(Camera $$0);

    @Shadow
    protected abstract void renderEndSky(PoseStack $$0);

    @Override
    @Unique
    public ViewArea roundabout$getViewArea(){
        return viewArea;
    }
    @Unique
    public boolean roundabout$recurse = false;
    @Inject(method = "renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V",
            at = @At(value = "HEAD"),
            cancellable = true)
    private void roundabout$renderEntity(Entity entity, double cameraX, double cameraY, double cameraZ, float partialTick, PoseStack stack, MultiBufferSource buffer, CallbackInfo ci) {



        if (entity != null){
            IEntityAndData entityAndData = ((IEntityAndData)entity);
            entityAndData.roundabout$setExclusiveLayers(true);

            if (ClientUtil.timeSkipTicker > -1){
                Player cli = ClientUtil.getPlayer();
                if (cli != null && cli.is(entity) && cli.isPassenger()){
                    Entity rv = cli.getRootVehicle();
                    if (rv != null) {
                        rv.positionRider(entity);
                    }
                }
            }

            if (ClientUtil.isUsingTimeErase) {
                if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().generalSettings != null &&
                        ConfigManager.getClientConfig().generalSettings.timeEraseRedProjections){
                    if (entity instanceof LivingEntity lv){
                    Player pl = ClientUtil.getPlayer();
                        if (pl != null && ((StandUser) pl).roundabout$getStandPowers()
                                instanceof PowersKingCrimson pkc && pl.getId() != entity.getId() &&
                                !(((StandUser)pl).roundabout$getStand() instanceof KingCrimsonEntity kce &&
                                kce.getId() == entity.getId()) &&
                                !(entity instanceof KingCrimsonEntity kce2 &&
                                        kce2.getUser() instanceof KingCrimsonCloneEntity kcce2 && kcce2.getPlayer() != null &&
                                        kcce2.getPlayer().getId() == pl.getId())
                                &&
                                !((entity instanceof KingCrimsonCloneEntity kcce && kcce.getPlayer() != null &&
                                        kcce.getPlayer().getId() == pl.getId()))
                        ) {
                            if (!entity.isPassenger()) {
                                ClientUtil.setThrowFadeToTheEther(0.35F);
                                ClientUtil.forceFade = true;
                                ClientUtil.forceFade2 = 0.35F;
                                Vec3 forward = entity.getForward().scale(entity.getBbWidth() * 1.5F);
                                double $$7 = Mth.lerp((double) partialTick, entity.xOld, entity.getX());
                                double $$8 = Mth.lerp((double) partialTick, entity.yOld, entity.getY());
                                double $$9 = Mth.lerp((double) partialTick, entity.zOld, entity.getZ());
                                float $$10 = Mth.lerp(partialTick, entity.yRotO, entity.getYRot());
                                if (entity instanceof LivingEntity LE) {
                                    LE.hurtTime += 2;
                                }
                                this.entityRenderDispatcher.render(entity, ($$7 + forward.x) - cameraX,
                                        ($$8 + forward.y) - cameraY, ($$9 + forward.z) - cameraZ, $$10, partialTick, stack, buffer, this.entityRenderDispatcher.getPackedLightCoords(entity, partialTick));
                                ClientUtil.forceFade = false;
                                ClientUtil.forceFade2 = 1F;
                                if (entity instanceof LivingEntity LE) {
                                    LE.hurtTime -= 2;
                                }
                            }
                        }
                    }
                }
            } else if (ClientUtil.isUsingEpitaph()){

                boolean alternateEpitaph = false;
                if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().generalSettings != null &&
                        ConfigManager.getClientConfig().generalSettings.alternateEpitaph){
                    alternateEpitaph = true;
                }
                if (MainUtil.isGravityNormal(entity)) {
                    Player pl = ClientUtil.getPlayer();
                    if (pl != null && ((StandUser) pl).roundabout$getStandPowers()
                            instanceof PowersKingCrimson pkc && pl.getId() != entity.getId()) {
                        TimeSkipSnapshot skip = pkc.epitaph.get(entity.getId());
                        TimeSkipSnapshot renderSkip = skip;

                        if (entity.isPassenger()) {
                            Entity vehicle = entity.getVehicle();

                            if (vehicle != null) {
                                TimeSkipSnapshot vehicleSkip = pkc.epitaph.get(vehicle.getId());

                                if (vehicleSkip != null) {
                                    // Vehicle moved by this amount
                                    Vec3 delta = vehicleSkip.position.subtract(vehicle.position());

                                    // Create a synthetic snapshot for the passenger
                                    renderSkip = new TimeSkipSnapshot(
                                            entity.getId(),
                                            entity.position().add(delta),
                                            entity.getXRot(),
                                            vehicleSkip.yRot
                                    );
                                }
                            }
                        }

                        if (renderSkip != null) {
                            float progress = Mth.clamp(
                                    (ClientUtil.getGameTimeStart() + (partialTick % 1)) / 6.0F,
                                    0.0F,
                                    1.0F
                            );
                            double $$7 = renderSkip.position.x;
                            double $$8 = renderSkip.position.y;
                            double $$9 = renderSkip.position.z;
                            float renderYaw = renderSkip.yRot;
                            if (progress < 1) {
                                double x = Mth.lerp(partialTick, entity.xOld, entity.getX());
                                double y = Mth.lerp(partialTick, entity.yOld, entity.getY());
                                double z = Mth.lerp(partialTick, entity.zOld, entity.getZ());

                                $$7 = Mth.lerp(progress, x, $$7);
                                $$8 = Mth.lerp(progress, y, $$8);
                                $$9 = Mth.lerp(progress, z, $$9);
                                if (skip != null) {
                                    renderYaw = Mth.rotLerp(progress, entity.yRotO, skip.yRot);
                                } else {
                                    renderYaw = Mth.rotLerp(progress, entity.yRotO, entity.getYRot());
                                }
                            }


                            if (entity instanceof LivingEntity LE) {
                                float oldBody = LE.yBodyRot;
                                float oldBodyO = LE.yBodyRotO;
                                float oldHead = LE.yHeadRot;
                                float oldHeadO = LE.yHeadRotO;
                                float oldYaw = entity.getYRot();
                                float oldYawO = entity.yRotO;
                                float headOffset = Mth.wrapDegrees(LE.yHeadRot - LE.yBodyRot);
                                float headOffsetO = Mth.wrapDegrees(LE.yHeadRotO - LE.yBodyRotO);

                                LE.yBodyRot = renderYaw;
                                LE.yBodyRotO = renderYaw;
                                LE.yHeadRot = renderYaw + headOffset;
                                LE.yHeadRotO = renderYaw + headOffsetO;

                                entity.setYRot(renderYaw);
                                entity.yRotO = renderYaw;

                                if (alternateEpitaph){
                                    ClientUtil.setThrowFadeToTheEther(0.5F);
                                    ClientUtil.forceFade = true;
                                    ClientUtil.forceFade2 = 0.5F;
                                    LE.hurtTime+=2;
                                }
                                this.entityRenderDispatcher.render(entity, $$7 - cameraX, $$8 - cameraY, $$9 - cameraZ, renderYaw, partialTick, stack, buffer, this.entityRenderDispatcher.getPackedLightCoords(entity, partialTick));

                                if (alternateEpitaph){
                                    LE.hurtTime-=2;
                                }
                                LE.yBodyRot = oldBody;
                                LE.yBodyRotO = oldBodyO;
                                LE.yHeadRot = oldHead;
                                LE.yHeadRotO = oldHeadO;
                                entity.setYRot(oldYaw);
                                entity.yRotO = oldYawO;
                            } else {

                                if (alternateEpitaph){
                                    ClientUtil.forceFade = true;
                                    ClientUtil.forceFade2 = 0.2F;
                                }
                                this.entityRenderDispatcher.render(entity, $$7 - cameraX, $$8 - cameraY, $$9 - cameraZ, renderYaw, partialTick, stack, buffer, this.entityRenderDispatcher.getPackedLightCoords(entity, partialTick));
                            }

                        }
                        ((IEntityAndData) entity).roundabout$setExclusiveLayers(false);
                        if (!ClientUtil.isPlayer(entity) && !(entity instanceof StandEntity SE &&
                                SE.getUser() != null && SE.getUser().getId() == pl.getId())) {
                            if (!(entity.getPassengers() != null && entity.hasPassenger(ClientUtil.getPlayer()))) {
                                if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().generalSettings != null &&
                                        ConfigManager.getClientConfig().generalSettings.epitaphSeePresentEntitiesAndParticles ||
                                        alternateEpitaph) {
                                    if (!alternateEpitaph) {
                                        ClientUtil.setThrowFadeToTheEther(0.2F);
                                        ClientUtil.forceFade = true;
                                        ClientUtil.forceFade2 = 0.2F;
                                    } else {
                                        ClientUtil.setThrowFadeToTheEther(1F);
                                        ClientUtil.forceFade = false;
                                    }
                                    double $$7 = Mth.lerp((double) partialTick, entity.xOld, entity.getX());
                                    double $$8 = Mth.lerp((double) partialTick, entity.yOld, entity.getY());
                                    double $$9 = Mth.lerp((double) partialTick, entity.zOld, entity.getZ());
                                    float $$10 = Mth.lerp(partialTick, entity.yRotO, entity.getYRot());
                                    this.entityRenderDispatcher.render(entity, $$7 - cameraX, $$8 - cameraY, $$9 - cameraZ, $$10, partialTick, stack, buffer, this.entityRenderDispatcher.getPackedLightCoords(entity, partialTick));
                                    ClientUtil.forceFade = false;
                                    ClientUtil.forceFade2 = 1F;
                                }

                                ci.cancel();
                                return;
                            }
                        }
                    }
                }
            }
            if (!roundabout$recurse) {

                if (entity.level().isClientSide()) {
                    if (entity instanceof CinderellaVisageDisplayEntity pre) {
                        ClientUtil.preRenderCinderellaMask(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    } else if (entity instanceof SurvivorEntity pre) {
                        ClientUtil.preRenderSurvivor(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    } else if (entity instanceof CrossfireHurricaneEntity pre) {
                        ClientUtil.preRenderCrossfire(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    } else if (entity instanceof PWMeteorEntity pre) {
                        ClientUtil.preRenderPWMeteor(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    } else if (entity instanceof PWBigMeteorEntity pre) {
                        ClientUtil.preRenderPWBigMeteor(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    }  else if (entity instanceof LifeTrackerEntity pre) {
                        ClientUtil.preRenderLifeTracker(pre, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                    } else if(entity instanceof BlackSabbathEntity bs){
                        if(!bs.getHunting()) {
                            ClientUtil.preRenderFloatSabbath(bs, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                        }
                    } else if (entity instanceof StandEntity se) {
                        if(se.getBsGrabbed() != 0 || se instanceof GrabbedMobSoul) {
                            Entity e = level.getEntity(se.getBsGrabbed());
                            if(e instanceof BlackSabbathEntity bs) {
                                ClientUtil.preRenderGrabbedSoul(bs, se,null, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                            }
                        }
                    } else if(entity instanceof LivingEntity LE) {
                        //200 BALLOONS GRAB
                        if(((StandUser)LE).roundabout$getStandPowers() instanceof Powers200Balloons PBS && PBS.getGrabbedVictim() != null){
                            if(LE instanceof Player P){
                                ClientUtil.preRender200BalloonGrabbedMob(P, PBS.getGrabbedVictim(), cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                            }
                        }

                        //ALLAY AND VEX CHECK FOR BS
                        if (entity instanceof Allay || entity instanceof Vex) {
                            Entity e = this.level.getEntity(((StandUser) entity).roundabout$getGrabberSabbath());
                            if (e instanceof BlackSabbathEntity bs) {
                                ClientUtil.preRenderGrabbedSoul(bs, null, entity, cameraX, cameraY, cameraZ, partialTick, stack, buffer);
                            }
                        }
                    }
                }
                //ci.cancel();
                //((IEntityAndData) entity).roundabout$setExclusiveLayers(false);
            }
        }
    }
    @Inject(method = "renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V",
            at = @At(value = "TAIL"))
    private void roundabout$renderEntityEnd(Entity $$0, double $$1, double $$2, double $$3, float $$4, PoseStack $$5, MultiBufferSource $$6, CallbackInfo ci) {
        if ($$0 != null){
            ((IEntityAndData)$$0).roundabout$setExclusiveLayers(false);
        }
    }

    @Unique
    public void rdbt$renderTerrainFragments(
            PoseStack poseStack,
            MultiBufferSource buffer,
            Camera camera,
            float partialTick
    ) {
        Player pl = Minecraft.getInstance().player;
        if (pl != null && (((TimeStop) pl.level()).inTimeStopRange(pl))){
            partialTick = 0;
        }

        Minecraft mc = Minecraft.getInstance();
        BlockRenderDispatcher dispatcher = mc.getBlockRenderer();

        Vec3 cam = camera.getPosition();

        Iterator<TerrainFragments> it = ClientEffectUtil.terrainFragments.iterator();

        while (it.hasNext()) {
            TerrainFragments frag = it.next();

            if (frag.scale <= 0) {
                it.remove();
                continue;
            }

            poseStack.pushPose();

            // Interpolated position
            double x = Mth.lerp(partialTick, frag.prevPos.x, frag.pos.x) - cam.x;
            double y = Mth.lerp(partialTick, frag.prevPos.y, frag.pos.y) - cam.y;
            double z = Mth.lerp(partialTick, frag.prevPos.z, frag.pos.z) - cam.z;
            float scale = Mth.lerp(partialTick, frag.prevScale, frag.scale);


            poseStack.translate(x, y, z);

            // Rotate the chunk
            float rx = Mth.lerp(partialTick, frag.prevRotX, frag.rotX);
            float ry = Mth.lerp(partialTick, frag.prevRotY, frag.rotY);
            float rz = Mth.lerp(partialTick, frag.prevRotZ, frag.rotZ);

            poseStack.mulPose(Axis.XP.rotationDegrees(rx));
            poseStack.mulPose(Axis.YP.rotationDegrees(ry));
            poseStack.mulPose(Axis.ZP.rotationDegrees(rz));

            // Center rotation
            poseStack.translate(-0.5, -0.5, -0.5);
            poseStack.scale(scale,scale,scale);

            dispatcher.renderSingleBlock(
                    frag.state,
                    poseStack,
                    buffer,
                    LightTexture.FULL_BRIGHT,
                    OverlayTexture.NO_OVERLAY
            );

            poseStack.popPose();
        }
    }

    @Unique
    public void rdbt$renderRTZBlockFragments(
            PoseStack poseStack,
            MultiBufferSource buffer,
            Camera camera,
            float partialTick
    ) {
        if (!ClientUtil.isUnderRTZ() || ClientUtil.rtzBlockFragments.isEmpty()) return;

        Minecraft mc = Minecraft.getInstance();
        BlockRenderDispatcher dispatcher = mc.getBlockRenderer();
        Vec3 cam = camera.getPosition();

        float progress = Mth.clamp((ClientUtil.rtzTicks + (partialTick % 1.0F)) / (float) ClientUtil.RTZ_DURATION, 0.0F, 1.0F);

        float scatterFactor;
        if (progress < 0.25F) {
            float t = progress / 0.25F;
            scatterFactor = 1.0F - (1.0F - t) * (1.0F - t);
        } else if (progress < 0.72F) {
            float drift = (progress - 0.25F) / 0.47F;
            scatterFactor = 1.0F + Mth.sin(drift * (float) Math.PI) * 0.12F;
        } else {
            float t = (progress - 0.72F) / 0.28F;
            float eased = t * t * (3.0F - 2.0F * t);
            scatterFactor = 1.0F - eased;
        }

        for (ClientUtil.RTZBlockFragment frag : ClientUtil.rtzBlockFragments) {
            poseStack.pushPose();

            double x = Mth.lerp(scatterFactor, frag.originPos.x, frag.scatteredPos.x) - cam.x;
            double y = Mth.lerp(scatterFactor, frag.originPos.y, frag.scatteredPos.y) - cam.y;
            double z = Mth.lerp(scatterFactor, frag.originPos.z, frag.scatteredPos.z) - cam.z;

            poseStack.translate(x, y, z);

            poseStack.mulPose(Axis.XP.rotationDegrees(frag.spinX * scatterFactor));
            poseStack.mulPose(Axis.YP.rotationDegrees(frag.spinY * scatterFactor));
            poseStack.mulPose(Axis.ZP.rotationDegrees(frag.spinZ * scatterFactor));

            float scale = Mth.lerp(Math.min(scatterFactor, 1.0F), 1.0F, 0.78F);
            poseStack.scale(scale, scale, scale);
            poseStack.translate(-0.5, -0.5, -0.5);

            dispatcher.renderSingleBlock(
                    frag.state,
                    poseStack,
                    buffer,
                    frag.packedLight,
                    OverlayTexture.NO_OVERLAY
            );

            poseStack.popPose();
        }
    }

    @Inject(method = "renderClouds",
            at = @At(value = "HEAD"),cancellable = true)
    private void roundabout$renderClouds(PoseStack $$0, Matrix4f $$1, float $$2, double $$3, double $$4, double $$5, CallbackInfo ci) {
        if (ClientUtil.isUsingTimeErase || ClientUtil.isUnderRTZ()
                || GERNetherIllusionHelper.active || GERNetherIllusionHelper.endActive) {
            ci.cancel();
        }
    }
    @Inject(method = "renderEndSky",
            at = @At(value = "HEAD"),cancellable = true)
    private void roundabout$renderEndSky(PoseStack $$0, CallbackInfo ci) {
        if (ClientUtil.renderTimeErase() || ClientUtil.isUnderRTZ()) {
            ci.cancel();
        }
    }


        @Inject(method = "renderSky",
            at = @At(value = "RETURN"),cancellable = true)
    private void roundabout$renderSky(PoseStack $$0, Matrix4f $$1, float $$2, Camera $$3, boolean $$4, Runnable $$5, CallbackInfo ci) {


        if (ClientUtil.renderTimeErase()) {
            if (!$$4) {
                FogType $$6 = $$3.getFluidInCamera();
                if ($$6 != FogType.POWDER_SNOW && $$6 != FogType.LAVA && !this.doesMobEffectBlockSky($$3)) {

                    float alpha = (float) ClientUtil.renderTimeEraseTime();
                    float dblcheck = $$2 % 1;
                    if (ClientUtil.isUsingTimeErase) {
                        alpha = Math.min(alpha + dblcheck, ClientUtil.fadeTime);
                    } else {
                        alpha = Math.max(alpha - dblcheck, 0);
                    }
                    alpha /= (float) ClientUtil.fadeTime;
                    alpha = Mth.clamp(alpha, 0, 1F);


                    RenderSystem.enableBlend();
                    RenderSystem.depthMask(false);
                    RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
                    Tesselator tess = Tesselator.getInstance();
                    BufferBuilder bufferBuilder = tess.getBuilder();
                    RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[0]);

                    for (int integer = 0; integer < 6; ++integer) {
                        $$0.pushPose();
                        //Time erase rotates to the camera and then slowly drifts
                        //float yaw = $$3.getYRot();
                        //float spin = (ClientUtil.clientTicker + ($$2%1)) * 0.1F;
                        //$$0.mulPose(Axis.YP.rotationDegrees(-yaw - spin));
                        float spin = (ClientUtil.clientTicker + ($$2 % 1)) * 0.1F;
                        $$0.mulPose(Axis.YP.rotationDegrees(spin));

                        $$0.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
                        $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                        if (integer == 0) {
                            $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[0]);
                        }

                        if (integer == 1) {
                            $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-90.0F));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[1]);
                        }

                        if (integer == 2) {
                            $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[2]);
                        }
                        if (integer == 3) {
                            $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(0));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[3]);
                        }

                        if (integer == 4) {
                            $$0.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[4]);
                        }

                        if (integer == 5) {
                            $$0.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(-90.0F));
                            RenderSystem.setShaderTexture(0, StandIcons.SKYBOX[5]);
                        }

                        Matrix4f stack = $$0.last().pose();
                        bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                        bufferBuilder.vertex(stack, -100.0F, -100.0F, -100.0F).uv(0.0F, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                        bufferBuilder.vertex(stack, -100.0F, -100.0F, 100.0F).uv(0.0F, 1).color(1F, 1F, 1F, alpha).endVertex();
                        bufferBuilder.vertex(stack, 100.0F, -100.0F, 100.0F).uv(1, 1).color(1F, 1F, 1F, alpha).endVertex();
                        bufferBuilder.vertex(stack, 100.0F, -100.0F, -100.0F).uv(1, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                        BufferUploader.drawWithShader(bufferBuilder.end());
                        $$0.popPose();
                    }

                    RenderSystem.depthMask(true);
                    RenderSystem.disableBlend();
                }
            }
        }

            if (ClientUtil.isUnderRTZ()) {
                if (!$$4) {
                    FogType $$6 = $$3.getFluidInCamera();
                    if ($$6 != FogType.POWDER_SNOW && $$6 != FogType.LAVA && !this.doesMobEffectBlockSky($$3)) {

                        float rtzProgress = (ClientUtil.rtzTicks + ($$2 % 1)) / (float) ClientUtil.RTZ_DURATION;
                        float alpha = Mth.clamp(Math.min(rtzProgress * 6.0F, (1.0F - rtzProgress) * 6.0F), 0.0F, 1.0F);

                        RenderSystem.enableBlend();
                        RenderSystem.depthMask(false);
                        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
                        Tesselator tess = Tesselator.getInstance();
                        BufferBuilder bufferBuilder = tess.getBuilder();
                        RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[0]);

                        for (int integer = 0; integer < 6; ++integer) {
                            $$0.pushPose();
                            //Time erase rotates to the camera and then slowly drifts
                            //float yaw = $$3.getYRot();
                            //float spin = (ClientUtil.clientTicker + ($$2%1)) * 0.1F;
                            //$$0.mulPose(Axis.YP.rotationDegrees(-yaw - spin));
                            float spin = (ClientUtil.clientTicker + ($$2 % 1)) * 0.8F;
                            $$0.mulPose(Axis.YP.rotationDegrees(spin));

                            $$0.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
                            $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                            if (integer == 0) {
                                $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[0]);
                            }

                            if (integer == 1) {
                                $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[1]);
                            }

                            if (integer == 2) {
                                $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[2]);
                            }
                            if (integer == 3) {
                                $$0.mulPose(com.mojang.math.Axis.XP.rotationDegrees(0));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[3]);
                            }

                            if (integer == 4) {
                                $$0.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[4]);
                            }

                            if (integer == 5) {
                                $$0.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(-90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_SKYBOX[5]);
                            }

                            Matrix4f stack = $$0.last().pose();
                            bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                            bufferBuilder.vertex(stack, -100.0F, -100.0F, -100.0F).uv(0.0F, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, -100.0F, -100.0F, 100.0F).uv(0.0F, 1).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, 100.0F, -100.0F, 100.0F).uv(1, 1).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, 100.0F, -100.0F, -100.0F).uv(1, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                            BufferUploader.drawWithShader(bufferBuilder.end());
                            $$0.popPose();
                        }

                        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
                        float starSpin = (ClientUtil.clientTicker + ($$2 % 1)) * 2.2F;
                        for (int integer = 0; integer < 6; ++integer) {
                            $$0.pushPose();
                            $$0.mulPose(Axis.YP.rotationDegrees(starSpin));
                            $$0.mulPose(Axis.YP.rotationDegrees(-90.0F));
                            $$0.mulPose(Axis.XP.rotationDegrees(90.0F));

                            if (integer == 0) {
                                $$0.mulPose(Axis.XP.rotationDegrees(90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[0]);
                            } else if (integer == 1) {
                                $$0.mulPose(Axis.XP.rotationDegrees(-90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[1]);
                            } else if (integer == 2) {
                                $$0.mulPose(Axis.XP.rotationDegrees(180.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[2]);
                            } else if (integer == 3) {
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[3]);
                            } else if (integer == 4) {
                                $$0.mulPose(Axis.ZP.rotationDegrees(90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[4]);
                            } else if (integer == 5) {
                                $$0.mulPose(Axis.ZP.rotationDegrees(-90.0F));
                                RenderSystem.setShaderTexture(0, StandIcons.RTZ_STAR_SKYBOX[5]);
                            }

                            Matrix4f stack = $$0.last().pose();
                            bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                            bufferBuilder.vertex(stack, -98.0F, -98.0F, -98.0F).uv(0.0F, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, -98.0F, -98.0F, 98.0F).uv(0.0F, 1).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, 98.0F, -98.0F, 98.0F).uv(1, 1).color(1F, 1F, 1F, alpha).endVertex();
                            bufferBuilder.vertex(stack, 98.0F, -98.0F, -98.0F).uv(1, 0.0F).color(1F, 1F, 1F, alpha).endVertex();
                            BufferUploader.drawWithShader(bufferBuilder.end());
                            $$0.popPose();
                        }

                        RenderSystem.defaultBlendFunc();
                        RenderSystem.depthMask(true);
                        RenderSystem.disableBlend();
                    }
                }
            }

        MultiBufferSource.BufferSource buffer = this.renderBuffers.bufferSource();

        rdbt$renderTerrainFragments(
                $$0,
                buffer,
                $$3,
                $$2
        );

        buffer.endBatch();
    }

    @Inject(method = "renderLevel(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch()V", ordinal = 1, shift = At.Shift.BEFORE),
            cancellable = true)
    private void roundabout$shouldOutline(PoseStack poseStack, float $$1, long $$2, boolean $$3,
                                          Camera camera, GameRenderer gameRenderer, LightTexture $$6,
                                          Matrix4f matrix4f, CallbackInfo ci) {
        LivingEntity player = Minecraft.getInstance().player;
        if (player != null) {
            StandUser sus = ((StandUser) player);
            StandPowers powers = sus.roundabout$getStandPowers();
            if (powers.isPiloting()) {
                LivingEntity piloting = powers.getPilotingStand();
                if (piloting != null && piloting.isAlive() && !piloting.isRemoved()) {
                    MultiBufferSource.BufferSource $$20 = this.renderBuffers.bufferSource();
                    if (this.minecraft.level != null) {
                        double d0 = powers.getPilotPlaceRange();
                        HitResult $$47 = piloting.pick(d0, $$1, false);
                        if ($$47.getType() == HitResult.Type.BLOCK) {
                            BlockPos $$48 = ((BlockHitResult) $$47).getBlockPos();
                            BlockState $$49 = this.level.getBlockState($$48);
                            if (!$$49.isAir() && this.level.getWorldBorder().isWithinBounds($$48)) {
                                Vec3 $$9 = camera.getPosition();
                                double $$10 = $$9.x();
                                double $$11 = $$9.y();
                                double $$12 = $$9.z();
                                VertexConsumer $$50 = $$20.getBuffer(RenderType.lines());
                                this.renderHitOutline(poseStack, $$50, camera.getEntity(), $$10, $$11, $$12, $$48, $$49);
                            }
                        }
                    }
                }
            }
        }
    }



    @Inject(method = "renderLevel(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
            at = @At(value = "INVOKE",target="Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch()V",ordinal=0,shift = At.Shift.BEFORE))
    private void roundabout$renderLevelGhostEntities(PoseStack $$0, float $$1, long $$2, boolean $$3,
                                            Camera $$4, GameRenderer $$5, LightTexture $$6,
                                            Matrix4f $$7, CallbackInfo ci) {


        /**Render phantom mandom images
        if (ClientUtil.checkIfClientCanSeePastLocations()) {

            Vec3 $$9 = $$4.getPosition();
            double $$10 = $$9.x();
            double $$11 = $$9.y();
            double $$12 = $$9.z();


            boolean $$14 = this.capturedFrustum != null;
            Frustum $$15;
            if ($$14) {
                $$15 = this.capturedFrustum;
                $$15.prepare(this.frustumPos.x, this.frustumPos.y, this.frustumPos.z);
            } else {
                $$15 = this.cullingFrustum;
            }
            boolean $$19 = false;
            MultiBufferSource.BufferSource $$20 = this.renderBuffers.bufferSource();
            for (Entity entity : this.level.entitiesForRendering()) {
                if (this.entityRenderDispatcher.shouldRender(entity, $$15, $$10, $$11, $$12) || entity.hasIndirectPassenger(this.minecraft.player)) {
                    BlockPos $$22 = entity.blockPosition();
                    if ((this.level.isOutsideBuildHeight($$22.getY()) || this.isChunkCompiled($$22))) {
                        if (entity.tickCount == 0) {
                            entity.xOld = entity.getX();
                            entity.yOld = entity.getY();
                            entity.zOld = entity.getZ();
                        }

                        MultiBufferSource $$24;
                            $$24 = $$20;

                        if (entity != null) {
                            ArrayDeque<SavedSecond> secondQue = ((IEntityAndData) entity).roundabout$getSecondQue();
                            if (secondQue != null && !secondQue.isEmpty()) {
                                SavedSecond sec = secondQue.getLast();

                                float xrot = entity.getXRot();
                                float yrot = entity.getYRot();
                                float headrot = entity.getYHeadRot();
                                double x = entity.getX();
                                double y = entity.getY();
                                double z = entity.getZ();
                                double xOld = entity.xOld;
                                double yOld = entity.yOld;
                                double zOld = entity.zOld;
                                Pose pose = entity.getPose();
                                Vec3 deltamov = entity.getDeltaMovement();
                                float walkdistance = entity.walkDist;

                                entity.setPosRaw(sec.position.x,sec.position.y,sec.position.z);
                                entity.xOld = sec.position.x;
                                entity.yOld = sec.position.y;
                                entity.zOld = sec.position.z;
                                entity.setXRot(sec.rotationVec.x);
                                entity.setYRot(sec.rotationVec.y);
                                entity.setYHeadRot(sec.headYRotation);
                                entity.setPose(Pose.STANDING);
                                ((IEntityAndData)entity).roundabout$setDeltaMovementRaw(Vec3.ZERO);
                                entity.walkDist = 0;

                                float bodyRot = 0;
                                if (entity instanceof LivingEntity LE){
                                    bodyRot = LE.yBodyRot;
                                    entity.setYBodyRot(sec.rotationVec.y);
                                }

                                ClientUtil.isMakingRenderingSeeThrough = true;
                                ClientUtil.lastRenderedMobTickCount = entity.tickCount;
                                renderEntity(entity, $$10,$$11,$$12, 1, $$0, $$24);
                                ClientUtil.isMakingRenderingSeeThrough = false;


                                entity.setPose(pose);
                                entity.setPosRaw(x, y, z);
                                entity.xOld = xOld;
                                entity.yOld = yOld;
                                entity.zOld = zOld;
                                entity.setYRot(yrot);
                                entity.setXRot(xrot);
                                entity.setYHeadRot(headrot);
                                ((IEntityAndData)entity).roundabout$setDeltaMovementRaw(deltamov);
                                entity.walkDist = walkdistance;
                                if (entity instanceof LivingEntity LE){
                                    entity.setYBodyRot(bodyRot);
                                }
                            }
                        }
                    }
                }
            }
        }
         */
    }

    @Inject(method = "renderLevel(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
            at = @At(value = "HEAD"))
    private void roundabout$renderLevelHead(PoseStack $$0, float $$1, long $$2, boolean $$3,
                                            Camera $$4, GameRenderer $$5, LightTexture $$6,
                                            Matrix4f $$7, CallbackInfo ci) {

        ClientUtil.mirrorCycles = 0;

        roundabout$renderAnubisMemory($$1);
    }


    @Unique
    private void roundabout$renderAnubisMemory(float partial) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            Player P = mc.player;
            StandUser SU = (StandUser) P;
            if (SU.roundabout$getStandPowers() instanceof PowersAnubis PA && P.getUUID().equals(PA.getSelf().getUUID()) ) {
                if (SU.roundabout$getUniqueStandModeToggle() && PA.lastPartialTick != partial) {

                    AnubisMemory memory = PA.getUsedMemory();
                    if (memory != null) {
                        if (memory.memory_type != AnubisMemory.INPUTS) {
                            if (!memory.rots.isEmpty()) {
                                int time = PA.getMaxPlayTime() - PA.playTime;
                                for (int i = 2; i < memory.rots.size(); i++) {
                                    Vec3 rot = memory.rots.get(i);
                                    Vec3 pRot = memory.rots.get(i - 1);
                                    if (time == rot.x) {

                                        float extraTicks = 0;
                                        if (PA.lastTick < time) {
                                            extraTicks = (1 - PA.lastPartialTick);
                                            PA.lastPartialTick = 0;
                                            PA.lastTick = time;
                                        }
                                        float dT = partial - PA.lastPartialTick;
                                        PA.lastPartialTick = partial;


                                        float dx = (float) (P.getXRot() + rot.y * dT + pRot.y * extraTicks);
                                        float dy = (float) (P.getYRot() + rot.z * dT + pRot.z * extraTicks);

                                        P.setXRot(dx);
                                        P.setYRot(dy < -360 ? 720 + dy : dy % 720);

                                    } else if (time < rot.x) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "renderLevel(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch()V",ordinal = 0,shift = At.Shift.BEFORE))
    private void roundabout$renderLevelLead(PoseStack $$0, float partialTick, long $$2, boolean $$3,
                                        Camera $$4, GameRenderer $$5, LightTexture $$6,
                                        Matrix4f matrix, CallbackInfo ci) {

        Player player = Minecraft.getInstance().player;

        if (player != null){
            if (ClientUtil.isUsingEpitaph()){
                if (((StandUser)player).roundabout$getStandPowers()
                        instanceof PowersKingCrimson pkc && pkc.isGuarding()){
                    TimeSkipSnapshot skip = pkc.epitaph.get(player.getId());
                    if (skip != null && !player.isPassenger()){
                        float progress = Mth.clamp(
                                (ClientUtil.getGameTimeStart() + (partialTick%1)) / 6.0F,
                                0.0F,
                                1.0F
                        );
                        double $$7 = skip.position.x;
                        double $$8 = skip.position.y;
                        double $$9 = skip.position.z;
                        float renderYaw = skip.yRot;
                        if (progress < 1){
                            double x = Mth.lerp(partialTick, player.xOld, player.getX());
                            double y = Mth.lerp(partialTick, player.yOld, player.getY());
                            double z = Mth.lerp(partialTick, player.zOld, player.getZ());

                            $$7 = Mth.lerp(progress, x, $$7);
                            $$8 = Mth.lerp(progress, y, $$8);
                            $$9 = Mth.lerp(progress, z, $$9);
                            renderYaw = Mth.rotLerp(progress, player.yRotO, skip.yRot);
                        }



                            float oldBody = player.yBodyRot;
                            float oldBodyO = player.yBodyRotO;
                            float oldHead = player.yHeadRot;
                            float oldHeadO = player.yHeadRotO;
                            float oldYaw = player.getYRot();
                            float oldYawO = player.yRotO;
                            float headOffset = Mth.wrapDegrees(player.yHeadRot - player.yBodyRot);
                            float headOffsetO = Mth.wrapDegrees(player.yHeadRotO - player.yBodyRotO);

                        player.yBodyRot = renderYaw;
                        player.yBodyRotO = renderYaw;
                        player.yHeadRot = renderYaw + headOffset;
                        player.yHeadRotO = renderYaw + headOffsetO;

                        player.setYRot(renderYaw);
                        player.yRotO = renderYaw;
                        Vec3 cameraPos = $$4.getPosition();

                        MultiBufferSource.BufferSource $$20 = this.renderBuffers.bufferSource();
                        this.entityRenderDispatcher.render(player, $$7 - cameraPos.x,
                                $$8 - cameraPos.y,$$9 - cameraPos.z, renderYaw, partialTick,
                                $$0,$$20, this.entityRenderDispatcher.getPackedLightCoords(player,
                                        partialTick));

                        player.yBodyRot = oldBody;
                        player.yBodyRotO = oldBodyO;
                        player.yHeadRot = oldHead;
                        player.yHeadRotO = oldHeadO;
                        player.setYRot(oldYaw);
                        player.yRotO = oldYawO;

                    }
                    ((IEntityAndData)player).roundabout$setExclusiveLayers(false);
                }
            }
            if (player instanceof LocalPlayer lp && !ClientUtil.rtzAfterimages.isEmpty()) {
                Vec3 cameraPos = $$4.getPosition();
                MultiBufferSource.BufferSource bufferSource = this.renderBuffers.bufferSource();

                float oldBody = lp.yBodyRot;
                float oldBodyO = lp.yBodyRotO;
                float oldHead = lp.yHeadRot;
                float oldHeadO = lp.yHeadRotO;
                float oldYaw = lp.getYRot();
                float oldYawO = lp.yRotO;
                float oldPitch = lp.getXRot();
                float oldPitchO = lp.xRotO;

                for (ClientUtil.RTZAfterimage img : ClientUtil.rtzAfterimages) {
                    if (img.age < 2) continue;
                    if (lp.distanceToSqr(img.x, img.y, img.z) < 0.64D) continue;

                    float lifeProgress = Mth.clamp((img.age + partialTick) / (float) img.maxAge, 0.0F, 1.0F);
                    float alpha = (1.0F - lifeProgress) * 0.55F;
                    if (alpha <= 0.01F) continue;

                    ClientUtil.setThrowFadeToTheEther(alpha);
                    ClientUtil.forceFade = true;
                    ClientUtil.forceFade2 = alpha;

                    lp.yBodyRot = img.bodyRot;
                    lp.yBodyRotO = img.bodyRot;
                    lp.yHeadRot = img.headRot;
                    lp.yHeadRotO = img.headRot;
                    lp.setYRot(img.yRot);
                    lp.yRotO = img.yRot;
                    lp.setXRot(img.xRot);
                    lp.xRotO = img.xRot;

                    this.entityRenderDispatcher.render(
                            lp,
                            img.x - cameraPos.x,
                            img.y - cameraPos.y,
                            img.z - cameraPos.z,
                            img.yRot,
                            partialTick,
                            $$0,
                            bufferSource,
                            LightTexture.FULL_BRIGHT
                    );
                }

                ClientUtil.forceFade = false;
                ClientUtil.forceFade2 = 1.0F;
                ClientUtil.setThrowFadeToTheEther(1.0F);

                lp.yBodyRot = oldBody;
                lp.yBodyRotO = oldBodyO;
                lp.yHeadRot = oldHead;
                lp.yHeadRotO = oldHeadO;
                lp.setYRot(oldYaw);
                lp.yRotO = oldYawO;
                lp.setXRot(oldPitch);
                lp.xRotO = oldPitchO;
            }
        }

        if (player != null && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            Vec3 $$9 = $$4.getPosition();
            double $$10 = $$9.x();
            double $$11 = $$9.y();
            double $$12 = $$9.z();
            MultiBufferSource.BufferSource $$20 = this.renderBuffers.bufferSource();
            //ClientUtil.renderFirstPersonModelParts($$4.getEntity(), $$10, $$11, $$12, partialTick, $$0, (MultiBufferSource) $$20, rdbt$getPackedLightCoords(player,partialTick));
            this.roundabout$renderStringOnPlayer(player, $$10, $$11, $$12, partialTick, $$0, (MultiBufferSource) $$20);
        }
        ClientEffectUtil.renderLingeringTrails($$0, this.renderBuffers.bufferSource(), $$4, partialTick);
        OzonBabyPhantom.render(
                $$0,
                this.renderBuffers.bufferSource(),
                partialTick
        );
    }

    @Inject(method = "renderLevel(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
            at = @At(value = "TAIL"))
    private void roundabout$renderLevel(PoseStack $$0, float partialTick, long $$2, boolean $$3,
                                        Camera $$4, GameRenderer $$5, LightTexture $$6,
                                        Matrix4f $$7, CallbackInfo ci) {
        RenderCallbackRegistry.roundabout$LEVEL_RENDER_FINISH(partialTick);

    }
    public final int rdbt$getPackedLightCoords(LivingEntity $$0, float $$1) {
        BlockPos $$2 = BlockPos.containing($$0.getLightProbePosition($$1));
        return LightTexture.pack(this.rdbt$getBlockLightLevel($$0, $$2), this.rdbt$getSkyLightLevel($$0, $$2));
    }
    protected int rdbt$getSkyLightLevel(LivingEntity $$0, BlockPos $$1) {
        return $$0.level().getBrightness(LightLayer.SKY, $$1);
    }

    protected int rdbt$getBlockLightLevel(LivingEntity $$0, BlockPos $$1) {
        return $$0.isOnFire() ? 15 : $$0.level().getBrightness(LightLayer.BLOCK, $$1);
    }

    @Unique
    public void roundabout$renderStringOnPlayer(Player $$0, double $$1, double $$2, double $$3, float $$4, PoseStack $$5, MultiBufferSource $$6) {

        Entity entity = ((StandUser) $$0).roundabout$getBoundTo();
        if (entity != null) {
            ClientUtil.roundabout$renderBound($$0, $$4, $$5, $$6, entity, 1.93F);
        }

    }
    /**This is also where  red bind and other string-like moves will be rendered*/

    @Inject(method = "addParticleInternal(Lnet/minecraft/core/particles/ParticleOptions;ZZDDDDDD)Lnet/minecraft/client/particle/Particle;", at=@At("HEAD"), cancellable = true)
    private void roundabout$addParticle(ParticleOptions $$0, boolean $$1, boolean $$2, double $$3, double $$4, double $$5, double $$6, double $$7, double $$8, CallbackInfoReturnable<Particle> cir)
    {
        if (Minecraft.getInstance().player == null)
            return;
    }

    @Inject(method = "renderChunkLayer", at = @At("HEAD"), cancellable = true)
    private void roundabout$renderChunkLayer(RenderType renderType, PoseStack matrices, double cameraX, double cameraY, double cameraZ, Matrix4f positionMatrix, CallbackInfo ci)
    {
        if (renderType == RenderType.solid())
        {
            RPostShaderRegistry.InverseProjectionMatrix.identity();
            RPostShaderRegistry.InverseProjectionMatrix.mul(positionMatrix);
            RPostShaderRegistry.InverseProjectionMatrix.mul(matrices.last().pose());
            RPostShaderRegistry.InverseProjectionMatrix.invert();
        }
        if (ClientUtil.isUnderRTZ() && !ClientUtil.rtzSkyboxOnlyUser && ClientUtil.rtzTicks >= 4 && ClientUtil.rtzTicks < ClientUtil.RTZ_DURATION - 4) {
            //look at TimeStopBlockEntityRenderDispatcher for block entities
            ci.cancel();
        }
    }

    @Inject(method = "renderSky", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$cancelNetherIllusionSky(PoseStack $$0, Matrix4f $$1, float $$2, Camera $$3, boolean $$4, Runnable $$5, CallbackInfo ci) {
        if (GERNetherIllusionHelper.endActive) {
            this.renderEndSky($$0);
            ci.cancel();
        } else if (GERNetherIllusionHelper.active) {
            ci.cancel();
        }
    }

    @Inject(method = "renderLevel", at = @At("TAIL"))
    private void roundabout$renderGoldenRatio(
            PoseStack poseStack,
            float partialTick,
            long finishNanoTime,
            boolean renderBlockOutline,
            Camera camera,
            GameRenderer gameRenderer,
            LightTexture lightTexture,
            Matrix4f projectionMatrix,
            CallbackInfo ci
    ) {
        GoldenRatioClient.render(poseStack, camera, partialTick);
    }
}
