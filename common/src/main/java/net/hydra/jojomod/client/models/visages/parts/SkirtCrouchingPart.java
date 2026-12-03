package net.hydra.jojomod.client.models.visages.parts;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.PsuedoHierarchicalModel;
import net.hydra.jojomod.event.powers.TimeStop;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class SkirtCrouchingPart extends PsuedoHierarchicalModel {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
   private final ModelPart body;
    private final ModelPart Root;

    public SkirtCrouchingPart() {
        super(RenderType::entityTranslucent);

        this.Root = createBodyLayer().bakeRoot();
        this.body = Root.getChild("skirt");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition skirt = partdefinition.addOrReplaceChild("skirt", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 22.65F, 0.2F, 0.032f, 0f, 0f));

        PartDefinition cube_r1 = skirt.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 6).addBox(-4.0F, -2.0F, -1.0F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(0.0F, -12.25F, 1.85F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r2 = skirt.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 8).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(-3.85F, -12.25F, 0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r3 = skirt.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 0).addBox(-1.0F, -2.0F, -1.5F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(3.85F, -12.25F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r4 = skirt.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -2.0F, -1.0F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(0.0F, -12.25F, -1.85F, -0.3491F, 0.0F, 0.0F));

        PartDefinition layer = skirt.addOrReplaceChild("layer", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r5 = layer.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 24).addBox(-1.0F, -2.0F, -1.5F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(3.85F, -12.25F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r6 = layer.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 18).addBox(-4.0F, -2.0F, -1.0F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(0.0F, -12.25F, -1.85F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r7 = layer.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(20, 16).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(-3.85F, -12.25F, 0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r8 = layer.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -2.0F, -1.0F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(0.0F, -12.25F, 1.85F, 0.3491F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }
    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return Root;
    }

    @Override
    public void setupAnim(Entity var1, float pAgeInTicks) {

    }

    /**Idle 1 (byte 0) = head straight, idle 2 (byte 1) = head follow*/


    public ResourceLocation getTextureLocation(String path){
        return new ResourceLocation(Roundabout.MOD_ID, "textures/entity/visage/player_skirts/"+path+".png");
    }

    public void render(Entity context, PoseStack poseStack, MultiBufferSource bufferSource, int light, String path) {
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(path)));
        root().render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY);
    }
    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource,
                       int light, float r, float g, float b, float alpha, String path) {
        if (context instanceof LivingEntity LE) {
            this.root().getAllParts().forEach(ModelPart::resetPose);
            if (((TimeStop)context.level()).CanTimeStopEntity(context) || ClientUtil.checkIfGamePaused()){
                partialTicks = 0;
            }
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(getTextureLocation(path)));
            //The number at the end is inversely proportional so 2 is half speed
            root().render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, r, g, b, alpha);
        }
    }

}

