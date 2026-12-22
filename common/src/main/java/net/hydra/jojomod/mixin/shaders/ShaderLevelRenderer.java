package net.hydra.jojomod.mixin.shaders;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.TimeStopInstance;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.stand.powers.PowersTheWorld;
import net.hydra.jojomod.stand.powers.presets.TWAndSPSharedPowers;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.client.shader.RPostShaderRegistry;
import net.zetalasis.client.shader.TimestopShaderManager;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class ShaderLevelRenderer {
    @Shadow @Nullable private ClientLevel level;

    @Inject(method = "renderLevel", at = {
            @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/Lighting;setupLevel(Lorg/joml/Matrix4f;)V", shift = At.Shift.AFTER),
            @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/Lighting;setupNetherLevel(Lorg/joml/Matrix4f;)V", shift = At.Shift.AFTER)
    })
    private void roundabout$renderShaders2(PoseStack $$0, float partialTick, long $$2, boolean $$3, Camera $$4, GameRenderer $$5, LightTexture $$6, Matrix4f $$7, CallbackInfo ci){
        roundabout$setDepthbuffer();

        if (Minecraft.getInstance().player == null)
            return;

        ClientConfig clientConfig = ConfigManager.getClientConfig();
        if (clientConfig != null && clientConfig.timeStopSettings != null) {
            if (ConfigManager.getClientConfig().timeStopSettings.advancedTimeStopShader) {
                roundabout$drawTSShader(partialTick);
            }
        }
    }

    @Unique
    private void roundabout$drawTSShader(float partialTick){
        ImmutableList<TimeStopInstance> listTs = ImmutableList.copyOf(((TimeStop) Minecraft.getInstance().player.level()).rdbt$getTimeStoppingEntitiesClient());
        if (!listTs.isEmpty()) {
            for (int i = listTs.size() - 1; i >= 0; --i) {
                TimeStopInstance tinstance = listTs.get(i);
                if (tinstance != null) {
                    Vec3 color = Vec3.ZERO;
                    //Determine the bubble's radius so it grows but only on full size time stops
                    float radius = ClientNetworking.getAppropriateConfig().timeStopSettings.blockRangeNegativeOneIsInfinite;
                    if (radius < 0){radius = 100000;}
                    float radius2 = radius;
                    float maxRadius = radius;
                    boolean full = false;
                    boolean full2 = false;
                    boolean subBubble = false;
                    boolean colorless = true;
                    boolean leg2 = false;
                    int maxDuration = ClientNetworking.getAppropriateConfig().timeStopSettings.maxTimeStopTicksStarPlatinum;

                    if (level != null) {
                        Entity ent = level.getEntity(tinstance.id);
                        if (ent instanceof LivingEntity LE) {
                            if (((StandUser)LE).roundabout$getStandPowers() instanceof PowersTheWorld){
                                maxDuration = ClientNetworking.getAppropriateConfig().timeStopSettings.maxTimeStopTicksTheWorld;
                            }
                        }
                    }

                    if (tinstance.firstDuration >= maxDuration){
                        subBubble = true;
                        radius = Math.min(((tinstance.durationInterpolation) + partialTick)*(maxRadius/16.66f), maxRadius);
                        radius2 = Math.min(((tinstance.durationInterpolation) + partialTick)*(maxRadius/16.66f), maxRadius*2);
                        if (radius >= 24){
                            full = true;
                        }
                        if (radius2 > maxRadius){
                            radius2 = maxRadius - (radius2-maxRadius);
                            leg2 = true;
                        }
                        if (radius2 >= 24){
                            full2 = true;
                        }
                        colorless = false;
                    } else {
                        full = true;
                    }

                    // Determine the position of bubble precisely with interpolation
                    Vec3 locationVec = new Vec3(tinstance.x, tinstance.y, tinstance.z);
                    if (level != null){
                        Entity ent = level.getEntity(tinstance.id);
                        if (ent != null){
                            Vec3 pos = ent.getEyePosition(partialTick).subtract(ent.getPosition(partialTick)).scale(0.5);
                            pos = pos.add(ent.getPosition(partialTick));
                            locationVec = new Vec3(pos.x(),pos.y(),pos.z());

                            if (ent instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers()
                                    instanceof TWAndSPSharedPowers tp){
                                color = tp.getTSColor();
                                if (color.equals(new Vec3(1,1,1))){
                                    double t = radius2 / maxRadius;
                                    t = Mth.clamp(t, 0.0, 1.0);// smoothstep easing
                                    t = t * t * (3.0 - 2.0 * t);
                                    if (leg2){
                                        color = new Vec3(1.5f-t,1.5f,0.5f);
                                    } else {
                                        color = new Vec3(0.5f,0.5f+t,1.5f-t);
                                    }
                                }
                                if (color.equals(Vec3.ZERO)){
                                    colorless = true;
                                }
                            }
                        }
                    }

                    if (radius2 > 0 && !colorless && subBubble) {
                        TimestopShaderManager.renderBubble(new TimestopShaderManager.Bubble(
                                new Vec3(locationVec.x, locationVec.y, locationVec.z),
                                radius2,
                                maxRadius,
                                color,
                                (full2),
                                0.8f
                        ));
                    }
                    float gop = 0;
                    if (colorless && radius < maxRadius)
                        gop = 0.8f;
                    TimestopShaderManager.renderBubble(new TimestopShaderManager.Bubble(
                            new Vec3(locationVec.x, locationVec.y, locationVec.z),
                            radius,
                            maxRadius,
                            new Vec3(1., 1., 1.),
                            full,
                            gop
                    ));

                }
            }
        }
    }

    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V",
            shift = At.Shift.AFTER))
    private void roundabout$captureAtaxiaSky(PoseStack poseStack, float partialTick, long finishNanoTime,
                                             boolean renderBlockOutline, Camera camera, GameRenderer gameRenderer,
                                             LightTexture lightTexture, Matrix4f projectionMatrix, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !mc.player.hasEffect(ModEffects.ATAXIA)) {
            return;
        }

        RenderTarget main = mc.getMainRenderTarget();
        if (RPostShaderRegistry.ATAXIA_SKY_BUFFER == null) {
            RPostShaderRegistry.ATAXIA_SKY_BUFFER = new TextureTarget(main.width, main.height, false, Minecraft.ON_OSX);
        } else if (RPostShaderRegistry.ATAXIA_SKY_BUFFER.width != main.width || RPostShaderRegistry.ATAXIA_SKY_BUFFER.height != main.height) {
            RPostShaderRegistry.ATAXIA_SKY_BUFFER.resize(main.width, main.height, Minecraft.ON_OSX);
        }

        GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, main.frameBufferId);
        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, RPostShaderRegistry.ATAXIA_SKY_BUFFER.frameBufferId);
        GL30.glBlitFramebuffer(0, 0, main.width, main.height, 0, 0, main.width, main.height,
                GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST);
        main.bindWrite(false);
    }

    // This must ALWAYS be run at the beginning of every frame, so we don't clutter up the OpenGL State.
    @Unique
    private void roundabout$setDepthbuffer()
    {
        if (TimestopShaderManager.TIMESTOP_DEPTH_BUFFER != null) {
            TimestopShaderManager.TIMESTOP_DEPTH_BUFFER.clear(Minecraft.ON_OSX);
            TimestopShaderManager.TIMESTOP_DEPTH_BUFFER.copyDepthFrom(Minecraft.getInstance().getMainRenderTarget());
            Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
        }
    }

    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V",
            shift = At.Shift.BEFORE))
    private void roundabout$clearAtaxiaHorizon(PoseStack poseStack, float partialTick, long finishNanoTime,
                                               boolean renderBlockOutline, Camera camera, GameRenderer gameRenderer,
                                               LightTexture lightTexture, Matrix4f projectionMatrix, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && mc.level != null && mc.player.hasEffect(ModEffects.ATAXIA)) {
            float[] fog = com.mojang.blaze3d.systems.RenderSystem.getShaderFogColor();
            com.mojang.blaze3d.systems.RenderSystem.clearColor(fog[0], fog[1], fog[2], 1.0F);
            com.mojang.blaze3d.systems.RenderSystem.clear(GL11.GL_COLOR_BUFFER_BIT, Minecraft.ON_OSX);
        }
    }

    @WrapOperation(method = "renderSky", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;drawWithShader(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V",
            ordinal = 1))
    private void roundabout$skipVoidPlaneDuringAtaxia(VertexBuffer instance, Matrix4f modelView, Matrix4f projection, ShaderInstance shader, Operation<Void> original) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && mc.player.hasEffect(ModEffects.ATAXIA)) {
            return;
        }
        original.call(instance, modelView, projection, shader);
    }
}
