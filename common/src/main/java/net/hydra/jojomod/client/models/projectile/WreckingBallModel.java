package net.hydra.jojomod.client.models.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.projectile.WreckingBallEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class WreckingBallModel<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart Root;
    private final ModelPart steel_ball;
    private final ModelPart satellites;

    public WreckingBallModel() {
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

    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource,
                       int light, float r, float g, float b, float sr, float sg, float sb, float alpha) {
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucentCull(getTextureLocation()));
        steel_ball.render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, r, g, b, alpha);

        boolean showSatellites = !(context instanceof WreckingBallEntity wb) || wb.getAttachedSatellites() > 0;
        if (showSatellites) {
            satellites.render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, sr, sg, sb, alpha);
        }
    }
}