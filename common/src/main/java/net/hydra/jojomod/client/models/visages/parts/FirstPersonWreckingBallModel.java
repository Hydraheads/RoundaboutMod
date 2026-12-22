package net.hydra.jojomod.client.models.visages.parts;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.index.Poses;
import net.hydra.jojomod.item.WreckingBallItem;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class FirstPersonWreckingBallModel<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart Root;
    private final ModelPart steel_ball;
    private final ModelPart satellites;

    public FirstPersonWreckingBallModel() {
        this.Root = createBodyLayer().bakeRoot();
        this.steel_ball = this.Root.getChild("steel_ball");
        this.satellites = this.Root.getChild("satellites");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("steel_ball",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 6).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)),
                PartPose.offset(0.0F, 22.5F, 0.0F));

        partdefinition.addOrReplaceChild("satellites",
                CubeListBuilder.create()
                        .texOffs(0, 12).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)),
                PartPose.offset(0.0F, 22.5F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        steel_ball.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        satellites.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return Root;
    }

    public ResourceLocation getTextureLocation() {
        return new ResourceLocation(Roundabout.MOD_ID, "textures/item/wrecking_ball.png");
    }

    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int light, float r, float g, float b, float heyFull) {
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucentCull(getTextureLocation()));
        root().render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, r, g, b, heyFull);
    }

    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int light) {
        if (context instanceof LivingEntity LE) {
            IPlayerEntity ipe = ((IPlayerEntity) LE);
            this.root().getAllParts().forEach(ModelPart::resetPose);
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(getTextureLocation()));

            ItemStack useStack = LE.getUseItem();
            int color = useStack.getItem() instanceof WreckingBallItem wb
                    ? wb.getColor(useStack)
                    : WreckingBallItem.DEFAULT_COLOR;
            float r = ((color >> 16) & 0xFF) / 255.0F;
            float g = ((color >> 8) & 0xFF) / 255.0F;
            float b = (color & 0xFF) / 255.0F;

            int satColor = useStack.getItem() instanceof WreckingBallItem wb
                    ? wb.getSatelliteColor(useStack)
                    : WreckingBallItem.DEFAULT_SATELLITE_COLOR;
            float sr = ((satColor >> 16) & 0xFF) / 255.0F;
            float sg = ((satColor >> 8) & 0xFF) / 255.0F;
            float sb = (satColor & 0xFF) / 255.0F;

            if (LE instanceof Player player) {
                boolean mainHandRight = player.getMainArm() == HumanoidArm.RIGHT;
                if (mainHandRight) {
                    this.animate(ipe.roundabout$getItemAnimation(), Poses.STEEL_BALL_MODEL_AIM.ad, partialTicks, 1f);
                } else {
                    this.animate(ipe.roundabout$getItemAnimation(), Poses.STEEL_BALL_MODEL_AIM_LEFT.ad, partialTicks, 1f);
                }
            }
            this.satellites.copyFrom(this.steel_ball);

            steel_ball.render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, r, g, b, 1.0F);
            satellites.render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, sr, sg, sb, 1.0F);
        }
    }
}