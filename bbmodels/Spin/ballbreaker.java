// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class unknown<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "unknown"), "main");
	private final ModelPart stand;
	private final ModelPart stand2;
	private final ModelPart head;
	private final ModelPart head2;
	private final ModelPart hat;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart torso;
	private final ModelPart upper_chest;
	private final ModelPart upper_chest_only;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart lower_chest;
	private final ModelPart lower_torso;
	private final ModelPart legs;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	private final ModelPart body3;
	private final ModelPart body4;
	private final ModelPart torso2;
	private final ModelPart upper_chest2;
	private final ModelPart upper_chest_only2;
	private final ModelPart lower_chest2;
	private final ModelPart lower_torso2;
	private final ModelPart torso3;
	private final ModelPart upper_chest3;
	private final ModelPart upper_chest_only3;
	private final ModelPart lower_chest3;
	private final ModelPart lower_torso3;

	public unknown(ModelPart root) {
		this.stand = root.getChild("stand");
		this.stand2 = this.stand.getChild("stand2");
		this.head = this.stand2.getChild("head");
		this.head2 = this.head.getChild("head2");
		this.hat = this.head2.getChild("hat");
		this.body = this.stand2.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.torso = this.body2.getChild("torso");
		this.upper_chest = this.torso.getChild("upper_chest");
		this.upper_chest_only = this.upper_chest.getChild("upper_chest_only");
		this.right_arm = this.upper_chest.getChild("right_arm");
		this.left_arm = this.upper_chest.getChild("left_arm");
		this.lower_chest = this.torso.getChild("lower_chest");
		this.lower_torso = this.lower_chest.getChild("lower_torso");
		this.legs = this.body2.getChild("legs");
		this.right_leg = this.legs.getChild("right_leg");
		this.left_leg = this.legs.getChild("left_leg");
		this.body3 = root.getChild("body3");
		this.body4 = root.getChild("body4");
		this.torso2 = root.getChild("torso2");
		this.upper_chest2 = root.getChild("upper_chest2");
		this.upper_chest_only2 = root.getChild("upper_chest_only2");
		this.lower_chest2 = root.getChild("lower_chest2");
		this.lower_torso2 = root.getChild("lower_torso2");
		this.torso3 = root.getChild("torso3");
		this.upper_chest3 = root.getChild("upper_chest3");
		this.upper_chest_only3 = root.getChild("upper_chest_only3");
		this.lower_chest3 = root.getChild("lower_chest3");
		this.lower_torso3 = root.getChild("lower_torso3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 0.0F));

		PartDefinition head = stand2.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.15F, 0.0F));

		PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 7).addBox(-3.0F, -5.85F, -3.25F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 19).addBox(-3.0F, -5.85F, -3.25F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition hat = head2.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, 0.0F, -1.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(24, 15).addBox(-6.0F, 0.0F, -6.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.2F))
		.texOffs(24, 15).mirror().addBox(1.0F, 0.0F, -6.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(0.0F, -4.85F, 0.0F));

		PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = body2.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition upper_chest = torso.addOrReplaceChild("upper_chest", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 0.0F));

		PartDefinition upper_chest_only = upper_chest.addOrReplaceChild("upper_chest_only", CubeListBuilder.create().texOffs(24, 7).addBox(-3.0F, 0.0F, -1.75F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(24, 27).addBox(-3.0F, 0.0F, -1.75F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, -4.0F, 0.0F));

		PartDefinition right_arm = upper_chest.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(24, 35).addBox(-3.0F, 0.25F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.1F))
		.texOffs(12, 31).addBox(-3.0F, 0.25F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -4.25F, -0.25F));

		PartDefinition left_arm = upper_chest.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 35).mirror().addBox(0.0F, 0.25F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.1F)).mirror(false)
		.texOffs(12, 31).mirror().addBox(0.0F, 0.25F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(3.0F, -4.25F, -0.25F));

		PartDefinition lower_chest = torso.addOrReplaceChild("lower_chest", CubeListBuilder.create(), PartPose.offset(0.0F, -10.0F, 0.0F));

		PartDefinition lower_torso = lower_chest.addOrReplaceChild("lower_torso", CubeListBuilder.create().texOffs(46, 0).addBox(-2.0F, 1.175F, -1.75F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 0).addBox(-2.0F, 0.175F, -1.75F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition legs = body2.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 4.0F, 0.0F));

		PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(36, 35).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 31).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offset(-1.5F, 4.0F, 0.0F));

		PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(36, 35).mirror().addBox(-1.5F, 0.0F, -1.75F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 31).mirror().addBox(-1.5F, 0.0F, -1.75F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offset(1.5F, 4.0F, 0.0F));

		PartDefinition body3 = partdefinition.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offset(2.0F, 9.0F, 0.0F));

		PartDefinition body4 = partdefinition.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso2 = partdefinition.addOrReplaceChild("torso2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition upper_chest2 = partdefinition.addOrReplaceChild("upper_chest2", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

		PartDefinition upper_chest_only2 = partdefinition.addOrReplaceChild("upper_chest_only2", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition lower_chest2 = partdefinition.addOrReplaceChild("lower_chest2", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition lower_torso2 = partdefinition.addOrReplaceChild("lower_torso2", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

		PartDefinition torso3 = partdefinition.addOrReplaceChild("torso3", CubeListBuilder.create(), PartPose.offset(-1.0F, 16.0F, 0.0F));

		PartDefinition upper_chest3 = partdefinition.addOrReplaceChild("upper_chest3", CubeListBuilder.create(), PartPose.offset(-0.0086F, 12.1305F, 0.0F));

		PartDefinition upper_chest_only3 = partdefinition.addOrReplaceChild("upper_chest_only3", CubeListBuilder.create(), PartPose.offset(-0.0086F, 8.1305F, 0.0F));

		PartDefinition lower_chest3 = partdefinition.addOrReplaceChild("lower_chest3", CubeListBuilder.create(), PartPose.offset(-0.0086F, 6.1305F, 0.0F));

		PartDefinition lower_torso3 = partdefinition.addOrReplaceChild("lower_torso3", CubeListBuilder.create(), PartPose.offset(-0.0086F, 12.1305F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		stand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		torso2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		upper_chest2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		upper_chest_only2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_chest2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_torso2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		torso3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		upper_chest3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		upper_chest_only3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_chest3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_torso3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}