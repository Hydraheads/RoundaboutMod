// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class YasuhoSkirtPart<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "yasuhoskirtpart"), "main");
	private final ModelPart skirt;
	private final ModelPart layer;

	public YasuhoSkirtPart(ModelPart root) {
		this.skirt = root.getChild("skirt");
		this.layer = this.skirt.getChild("layer");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition skirt = partdefinition.addOrReplaceChild("skirt", CubeListBuilder.create(), PartPose.offset(0.0F, 24.25F, 0.0F));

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
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		skirt.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}