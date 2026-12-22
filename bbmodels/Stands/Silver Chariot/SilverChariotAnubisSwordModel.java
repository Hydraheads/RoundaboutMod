// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class unknown<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "unknown"), "main");
	private final ModelPart sword;
	private final ModelPart blade;
	private final ModelPart tip;

	public unknown(ModelPart root) {
		this.sword = root.getChild("sword");
		this.blade = this.sword.getChild("blade");
		this.tip = this.blade.getChild("tip");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition sword = partdefinition.addOrReplaceChild("sword", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r1 = sword.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(70, 110).addBox(-1.0F, -0.6F, -1.25F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(88, 110).addBox(-4.0F, -0.6F, -3.25F, 8.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 118).addBox(-5.0F, -0.0714F, -4.1786F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r2 = sword.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, 0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.15F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r3 = sword.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, -0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.05F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

		PartDefinition blade = sword.addOrReplaceChild("blade", CubeListBuilder.create(), PartPose.offset(0.1F, 0.0F, -5.8167F));

		PartDefinition blade_r1 = blade.addOrReplaceChild("blade_r1", CubeListBuilder.create().texOffs(89, 83).addBox(-2.0F, 0.0F, 6.5F, 5.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -1.1F, -13.5929F, 0.0F, 0.0F, 1.5708F));

		PartDefinition tip = blade.addOrReplaceChild("tip", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -6.675F));

		PartDefinition tip_r1 = tip.addOrReplaceChild("tip_r1", CubeListBuilder.create().texOffs(85, 90).addBox(-2.0F, 0.0F, 2.5F, 5.0F, 0.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -0.6F, -13.5179F, 0.0F, 0.0F, 1.5708F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		sword.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}