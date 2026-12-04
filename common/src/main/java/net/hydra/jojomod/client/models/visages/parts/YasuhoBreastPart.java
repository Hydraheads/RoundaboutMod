package net.hydra.jojomod.client.models.visages.parts;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.PsuedoHierarchicalModel;
import net.hydra.jojomod.event.powers.TimeStop;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class YasuhoBreastPart extends PsuedoHierarchicalModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart breast;
	private final ModelPart hair;
	private final ModelPart Root;

	public YasuhoBreastPart() {
		super(RenderType::entityTranslucent);

		this.Root = createBodyLayer().bakeRoot();
		this.breast = Root.getChild("breast");
		this.hair = Root.getChild("hair");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition breast = partdefinition.addOrReplaceChild("breast", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition shirt_chest_r1 = breast.addOrReplaceChild("shirt_chest_r1", CubeListBuilder.create().texOffs(0, 8).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, -2.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition chest_r1 = breast.addOrReplaceChild("chest_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.4F, -1.75F, -0.5672F, 0.0F, 0.0F));

		PartDefinition hair = partdefinition.addOrReplaceChild("hair", CubeListBuilder.create(), PartPose.offset(1.0F, -0.15F, 0.0F));

		PartDefinition hair_r1 = hair.addOrReplaceChild("hair_r1", CubeListBuilder.create().texOffs(16, 21).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(16, 16).addBox(-11.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 3.0F, 3.75F, 0.2618F, 0.0F, 0.0F));

		PartDefinition hairclip_r1 = hair.addOrReplaceChild("hairclip_r1", CubeListBuilder.create().texOffs(24, 20).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
		.texOffs(24, 8).addBox(-10.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(3.5F, 1.25F, 2.75F, 0.2618F, 0.0F, 0.0F));

		PartDefinition hair_r2 = hair.addOrReplaceChild("hair_r2", CubeListBuilder.create().texOffs(8, 21).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.75F, 2.3571F, 4.9906F, 0.3591F, 0.1624F, -0.4068F));

		PartDefinition hairclip_r2 = hair.addOrReplaceChild("hairclip_r2", CubeListBuilder.create().texOffs(24, 16).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(1.0F, 1.0574F, 3.4519F, 0.3591F, 0.1624F, -0.4068F));

		PartDefinition hair_r3 = hair.addOrReplaceChild("hair_r3", CubeListBuilder.create().texOffs(0, 21).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.75F, 2.3571F, 4.9906F, 0.3591F, -0.1624F, 0.4068F));

		PartDefinition hairclip_r3 = hair.addOrReplaceChild("hairclip_r3", CubeListBuilder.create().texOffs(24, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(-3.0F, 1.0574F, 3.4519F, 0.3591F, -0.1624F, 0.4068F));

		PartDefinition hair_r4 = hair.addOrReplaceChild("hair_r4", CubeListBuilder.create().texOffs(8, 16).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-10.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.1619F, -2.4484F, -0.3054F, 0.0F, 0.0F));

		PartDefinition hairclip_r4 = hair.addOrReplaceChild("hairclip_r4", CubeListBuilder.create().texOffs(24, 4).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
		.texOffs(24, 0).addBox(-9.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(3.0F, 1.1921F, -2.8759F, -0.3054F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		breast.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hair.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return Root;
	}

	@Override
	public void setupAnim(Entity var1, float pAgeInTicks) {
	}

	public ResourceLocation getTextureLocation(String path){
		return new ResourceLocation(Roundabout.MOD_ID, "textures/entity/visage/player_breasts/"+path+".png");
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