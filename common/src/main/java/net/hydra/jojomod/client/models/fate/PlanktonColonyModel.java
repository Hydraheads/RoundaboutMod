package net.hydra.jojomod.client.models.fate;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.client.models.visages.PlayerLikeModel;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class PlanktonColonyModel<T extends JojoNPC> extends PlayerLikeModel<T> {
	private final ModelPart stand;
	private final ModelPart stand2;
	private final ModelPart Head;
	private final ModelPart head2;
	private final ModelPart headvariant1;
	private final ModelPart button;
	private final ModelPart headvariant2;
	private final ModelPart button2;
	private final ModelPart Body;
	private final ModelPart body2;
	private final ModelPart torso;
	private final ModelPart upper_chest;
	private final ModelPart upper_chest_only;
	private final ModelPart right_arm;
	private final ModelPart upper_right_arm;
	private final ModelPart lower_right_arm;
	private final ModelPart upper_right_arm2;
	private final ModelPart left_arm;
	private final ModelPart upper_left_arm;
	private final ModelPart lower_left_arm;
	private final ModelPart lower_chest;
	private final ModelPart lower_torso;
	private final ModelPart legs;
	private final ModelPart right_leg;
	private final ModelPart upper_right_leg;
	private final ModelPart lower_right_leg;
	private final ModelPart right_leg_variant_1;
	private final ModelPart right_leg_variant_2;
	private final ModelPart left_leg;
	private final ModelPart upper_left_leg;
	private final ModelPart lower_left_leg;
	private final ModelPart left_leg_variant_1;
	private final ModelPart left_leg_variant_2;

	public PlanktonColonyModel(ModelPart root) {
		this.stand = root.getChild("stand");
		this.stand2 = this.stand.getChild("stand2");
		this.Head = this.stand2.getChild("head");
		head = this.stand2.getChild("head");
		this.head2 = this.head.getChild("head2");
		this.headvariant1 = this.head2.getChild("headvariant1");
		this.button = this.headvariant1.getChild("button");
		this.headvariant2 = this.head2.getChild("headvariant2");
		this.button2 = this.headvariant2.getChild("button2");
		this.Body = this.stand2.getChild("body");
		body = this.stand2.getChild("body");
		this.body2 = this.Body.getChild("body2");
		this.torso = this.body2.getChild("torso");
		this.upper_chest = this.torso.getChild("upper_chest");
		this.upper_chest_only = this.upper_chest.getChild("upper_chest_only");
		this.right_arm = this.upper_chest.getChild("right_arm");
		// rightArm = this.upper_chest.getChild("right_arm");
		this.upper_right_arm = this.right_arm.getChild("upper_right_arm");
		this.lower_right_arm = this.right_arm.getChild("lower_right_arm");
		rightArm = this.right_arm.getChild("lower_right_arm");
		this.upper_right_arm2 = this.right_arm.getChild("upper_right_arm2");
		this.left_arm = this.upper_chest.getChild("left_arm");
		// leftArm = this.upper_chest.getChild("left_arm");
		this.upper_left_arm = this.left_arm.getChild("upper_left_arm");
		this.lower_left_arm = this.left_arm.getChild("lower_left_arm");
		leftArm = this.left_arm.getChild("lower_left_arm");
		this.lower_chest = this.torso.getChild("lower_chest");
		this.lower_torso = this.lower_chest.getChild("lower_torso");
		this.legs = this.body2.getChild("legs");
		this.right_leg = this.legs.getChild("right_leg");
		rightLeg = this.legs.getChild("right_leg");
		this.upper_right_leg = this.right_leg.getChild("upper_right_leg");
		this.lower_right_leg = this.right_leg.getChild("lower_right_leg");
		this.right_leg_variant_1 = this.lower_right_leg.getChild("right_leg_variant_1");
		this.right_leg_variant_2 = this.lower_right_leg.getChild("right_leg_variant_2");
		this.left_leg = this.legs.getChild("left_leg");
		leftLeg = this.legs.getChild("left_leg");
		this.upper_left_leg = this.left_leg.getChild("upper_left_leg");
		this.lower_left_leg = this.left_leg.getChild("lower_left_leg");
		this.left_leg_variant_1 = this.lower_left_leg.getChild("left_leg_variant_1");
		this.left_leg_variant_2 = this.lower_left_leg.getChild("left_leg_variant_2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 0.0F));

		PartDefinition head = stand2.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.15F, 0.0F));

		PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition headvariant1 = head2.addOrReplaceChild("headvariant1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 11.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 19).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 11.0F, 8.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, 0.15F, 0.0F));

		PartDefinition button = headvariant1.addOrReplaceChild("button", CubeListBuilder.create().texOffs(34, 50).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
		.texOffs(42, 50).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, 4.0F));

		PartDefinition headvariant2 = head2.addOrReplaceChild("headvariant2", CubeListBuilder.create().texOffs(32, 64).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-0.01F))
		.texOffs(56, 65).addBox(-3.0F, -10.0F, -2.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.15F))
		.texOffs(0, 64).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.149F)), PartPose.offset(0.0F, 0.15F, 0.0F));

		PartDefinition button2 = headvariant2.addOrReplaceChild("button2", CubeListBuilder.create().texOffs(34, 50).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
		.texOffs(42, 50).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 4.0F));

		PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = body2.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition upper_chest = torso.addOrReplaceChild("upper_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition upper_chest_only = upper_chest.addOrReplaceChild("upper_chest_only", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(32, 10).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_arm = upper_chest.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-3.0F, -5.25F, 0.0F));

		PartDefinition upper_right_arm = right_arm.addOrReplaceChild("upper_right_arm", CubeListBuilder.create().texOffs(46, 20).addBox(-4.0F, -0.75F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(0, 38).addBox(-4.0F, -0.75F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_right_arm = right_arm.addOrReplaceChild("lower_right_arm", CubeListBuilder.create().texOffs(32, 31).addBox(-2.0F, -0.25F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(28, 41).addBox(-2.0F, 0.75F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.21F)), PartPose.offset(-2.0F, 5.5F, 0.0F));

		PartDefinition upper_right_arm2 = right_arm.addOrReplaceChild("upper_right_arm2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_arm = upper_chest.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(3.0F, -5.25F, 0.0F));

		PartDefinition upper_left_arm = left_arm.addOrReplaceChild("upper_left_arm", CubeListBuilder.create().texOffs(46, 20).mirror().addBox(1.0F, -0.75F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false)
		.texOffs(0, 38).mirror().addBox(1.0F, -0.75F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_left_arm = left_arm.addOrReplaceChild("lower_left_arm", CubeListBuilder.create().texOffs(32, 31).mirror().addBox(-1.0F, -0.25F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(28, 41).mirror().addBox(-1.0F, 0.75F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.21F)).mirror(false), PartPose.offset(2.0F, 5.5F, 0.0F));

		PartDefinition lower_chest = torso.addOrReplaceChild("lower_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition lower_torso = lower_chest.addOrReplaceChild("lower_torso", CubeListBuilder.create().texOffs(26, 50).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 47).addBox(-3.0F, -6.0F, 0.0F, 6.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(46, 28).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.1F))
		.texOffs(46, 32).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition legs = body2.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

		PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, -1.0F, 0.0F));

		PartDefinition upper_right_leg = right_leg.addOrReplaceChild("upper_right_leg", CubeListBuilder.create().texOffs(0, 48).addBox(-2.0F, -2.25F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.203F))
		.texOffs(14, 38).addBox(-2.0F, 1.0F, -1.9999F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_right_leg = right_leg.addOrReplaceChild("lower_right_leg", CubeListBuilder.create().texOffs(32, 20).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition right_leg_variant_1 = lower_right_leg.addOrReplaceChild("right_leg_variant_1", CubeListBuilder.create().texOffs(42, 41).addBox(-4.0F, -5.0001F, -1.9998F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.201F)), PartPose.offset(2.0F, 6.0F, 0.0F));

		PartDefinition right_leg_variant_2 = lower_right_leg.addOrReplaceChild("right_leg_variant_2", CubeListBuilder.create().texOffs(42, 53).addBox(-2.0F, 0.9999F, -1.9998F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.201F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.0F, -1.0F, 0.0F));

		PartDefinition upper_left_leg = left_leg.addOrReplaceChild("upper_left_leg", CubeListBuilder.create().texOffs(0, 48).mirror().addBox(1.0F, -2.25F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.203F)).mirror(false)
		.texOffs(14, 38).mirror().addBox(-1.0F, 1.0F, -1.9999F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_left_leg = left_leg.addOrReplaceChild("lower_left_leg", CubeListBuilder.create().texOffs(32, 20).mirror().addBox(-1.0F, -1.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition left_leg_variant_1 = lower_left_leg.addOrReplaceChild("left_leg_variant_1", CubeListBuilder.create().texOffs(42, 41).mirror().addBox(1.0F, -5.0001F, -1.9998F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.201F)).mirror(false), PartPose.offset(-2.0F, 6.0F, 0.0F));

		PartDefinition left_leg_variant_2 = lower_left_leg.addOrReplaceChild("left_leg_variant_2", CubeListBuilder.create().texOffs(42, 53).mirror().addBox(-1.0F, 0.9999F, -1.9998F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.201F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 80, 80);
	}

	@Override
	public void setupAnim(JojoNPC entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		stand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return playerlike;
	}
}