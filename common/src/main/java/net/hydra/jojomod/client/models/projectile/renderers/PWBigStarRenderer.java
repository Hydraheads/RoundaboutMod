package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.PWBigMeteorModel;
import net.hydra.jojomod.client.models.projectile.PWBigStarModel;
import net.hydra.jojomod.client.models.projectile.PWStarModel;
import net.hydra.jojomod.client.models.stand.PlanetWavesExiledModel;
import net.hydra.jojomod.entity.projectile.PWBigMeteorEntity;
import net.hydra.jojomod.entity.projectile.PWBigStarEntity;
import net.hydra.jojomod.entity.projectile.PWStarEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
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

import static net.hydra.jojomod.client.models.projectile.renderers.PWBigMeteorRenderer.PW_BIG_METEOR_COSMIC_TEXTURE;

public class PWBigStarRenderer extends EntityRenderer<PWBigStarEntity>{
    private final PWBigStarModel model;

    public PWBigStarRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.model = new PWBigStarModel(ctx.bakeLayer(ModEntityRendererClient.PW_BIG_STAR_LAYER));
    }

    @Override
    public void render(PWBigStarEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        if (!ClientUtil.canSeeStands(Minecraft.getInstance().player)) {
            return;
        }

        if (((TimeStop) entity.level()).inTimeStopRange(entity)) {
            partialTick = 0;
        }

        poseStack.pushPose();
        poseStack.translate(0.0D, 0.30D, 0.0D);

        float yaw   = Mth.rotLerp(partialTick, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());

        poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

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
        float finalScale = 3.5f * (entity.getRenderSize() / 100);
        poseStack.scale(finalScale, finalScale, finalScale);

        ResourceLocation texture = getTextureLocation(entity);

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucent(texture));
        this.model.renderToBuffer(poseStack, consumer, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0f);

        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }



    public static final ResourceLocation PW_METEOR_EXILED_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/pw_star.png");

    @Override
    public ResourceLocation getTextureLocation(PWBigStarEntity entity) {
        LivingEntity user = entity.getUser();
        return PW_METEOR_EXILED_TEXTURE;
    }
}
