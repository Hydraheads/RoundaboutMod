package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.PWMeteorModel;
import net.hydra.jojomod.client.models.projectile.PWStarModel;
import net.hydra.jojomod.entity.projectile.PWMeteorEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.stand.powers.PowersPlanetWaves;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class PWMeteorRenderer extends EntityRenderer<PWMeteorEntity> {
    private final PWMeteorModel model;

    public PWMeteorRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.model = new PWMeteorModel(ctx.bakeLayer(ModEntityRendererClient.PW_METEOR_LAYER));
    }

    @Override
    public void render(PWMeteorEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        if (!ClientUtil.canSeeStands(Minecraft.getInstance().player)) {
            return;
        }

        if (((TimeStop) entity.level()).inTimeStopRange(entity)) {
            partialTick = 0;
        }

        poseStack.pushPose();

        poseStack.translate(0.0D, 0.0D, 0.0D);

        float yaw   = Mth.rotLerp(partialTick, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());

        poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

        this.model.setLayerRotation((float) Math.toRadians(90.0F), 0.0F, -2.5F, 0.0F);

        float scale = entity.getMeteorScale();
        float rsize = 100;
        if(entity.getShouldShrink()){
            if (entity.getRenderSize() > 0) {
                entity.setRenderSize(Math.max((float) (entity.getLastRenderSize() - (partialTick)), 0));
            }
        } else {
            if (entity.getRenderSize() < 100) {
                entity.setRenderSize(Math.min((float) (entity.getLastRenderSize() + (partialTick)), rsize));
            }
        }
        float finalScale = 2.4f * (entity.getRenderSize() / 100);

        poseStack.scale(finalScale, finalScale, finalScale);

        ResourceLocation texture = getTextureLocation(entity);
        float alpha = (texture == PW_METEOR_COMET_TEXTURE) ? 1.0F : 0.4F;

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucent(texture));
        this.model.renderToBuffer(poseStack, consumer, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, alpha);


        this.model.renderToBuffer(
                poseStack,
                consumer,
                15728880,
                OverlayTexture.NO_OVERLAY,
                1.0F,
                1.0F,
                1.0F,
                0.4f
        );

        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }


    public static final ResourceLocation PW_METEOR_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor.png");
    public static final ResourceLocation PW_METEOR_BLUE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_blue.png");
    public static final ResourceLocation PW_METEOR_GREEN_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_green.png");
    public static final ResourceLocation PW_METEOR_PURPLE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_purple.png");
    public static final ResourceLocation PW_METEOR_WATER_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_water.png");
    public static final ResourceLocation PW_METEOR_WHITE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_white.png");
    public static final ResourceLocation PW_METEOR_COMET_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_comet.png");
    public static final ResourceLocation PW_METEOR_GRAPE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_meteor_grape.png");
    public static final ResourceLocation PW_METEOR_EXILED_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_star.png");

    @Override
    public ResourceLocation getTextureLocation(PWMeteorEntity entity) {
        LivingEntity user = entity.getUser();
       // if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersPlanetWaves PPW) {

            int sft = entity.getSkin();

            if (sft == 3 || sft == 12) {
                return PW_METEOR_BLUE_TEXTURE;
            } else if (sft == 4) {
                return PW_METEOR_PURPLE_TEXTURE;
            } else if (sft == 5) {
                return PW_METEOR_GREEN_TEXTURE;
            } else if (sft == 6 || sft == 11 || sft == 9) {
                return PW_METEOR_WATER_TEXTURE;
            } else if (sft == 7) {
                return PW_METEOR_COMET_TEXTURE;
            } else if (sft == 8) {
                return PW_METEOR_GRAPE_TEXTURE;
            } else if (sft == 10){
                return PW_METEOR_EXILED_TEXTURE;
            }

      //  }
        return PW_METEOR_TEXTURE;
    }
}
