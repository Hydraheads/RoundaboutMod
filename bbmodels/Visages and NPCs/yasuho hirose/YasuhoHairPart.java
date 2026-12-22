// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class YasuhoHairPart<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "yasuhohairpart"), "main");
	private final ModelPart hair;

	public YasuhoHairPart(ModelPart root) {
		this.hair = root.getChild("hair");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition hair = partdefinition.addOrReplaceChild("hair", CubeListBuilder.create(), PartPose.offset(1.0F, -0.15F, 0.0F));

		PartDefinition hair_r1 = hair.addOrReplaceChild("hair_r1", CubeListBuilder.create().texOffs(8, 0).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(8, 10).addBox(-10.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.0F, 4.75F, 0.2618F, 0.0F, 0.0F));

		PartDefinition hairclip_r1 = hair.addOrReplaceChild("hairclip_r1", CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
		.texOffs(16, 12).addBox(-9.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(3.0F, 1.25F, 3.75F, 0.2618F, 0.0F, 0.0F));

		PartDefinition hair_r2 = hair.addOrReplaceChild("hair_r2", CubeListBuilder.create().texOffs(8, 5).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 10).addBox(-6.5F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, 0.3571F, 6.2406F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hairclip_r2 = hair.addOrReplaceChild("hairclip_r2", CubeListBuilder.create().texOffs(16, 4).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
		.texOffs(16, 8).addBox(-5.5F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(1.25F, -0.9426F, 4.7019F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hair_r3 = hair.addOrReplaceChild("hair_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 5).addBox(-10.0F, -2.0F, -1.0F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.1619F, -2.4484F, -0.3054F, 0.0F, 0.0F));

		PartDefinition hairclip_r3 = hair.addOrReplaceChild("hairclip_r3", CubeListBuilder.create().texOffs(0, 15).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
		.texOffs(8, 15).addBox(-9.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(3.0F, 1.1921F, -2.8759F, -0.3054F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		hair.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}