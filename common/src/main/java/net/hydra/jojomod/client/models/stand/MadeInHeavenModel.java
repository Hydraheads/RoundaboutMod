// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
package net.hydra.jojomod.client.models.stand;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.entity.stand.MadeInHeavenEntity;
import net.hydra.jojomod.stand.powers.PowersKillerQueen;
import net.hydra.jojomod.stand.powers.PowersMadeInHeaven;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class MadeInHeavenModel<T extends MadeInHeavenEntity> extends StandModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	// public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "made_in_heaven"), "main");
	//public final ModelPart stand;
	public final ModelPart stand2;
//	public final ModelPart head;
	public final ModelPart head2;
//	public final ModelPart body;
	public final ModelPart body2;
	public final ModelPart torso;
	public final ModelPart upper_chest;
	public final ModelPart upper_chest_only;
	public final ModelPart right_arm;
	public final ModelPart upper_right_arm;
	public final ModelPart lower_right_arm;
	public final ModelPart left_arm;
	public final ModelPart upper_left_arm;
	public final ModelPart lower_left_arm;
	public final ModelPart lower_chest;
	public final ModelPart lower_torso;
	public final ModelPart honse;
	public final ModelPart wire;
	public final ModelPart Head3;
	public final ModelPart legs;
	public final ModelPart right_leg;
	public final ModelPart upper_right_leg;
	public final ModelPart lower_right_leg;
	public final ModelPart left_leg;
	public final ModelPart upper_left_leg;
	public final ModelPart lower_left_leg;

	public MadeInHeavenModel(ModelPart root) {
		this.stand = root.getChild("stand");
		this.stand2 = this.stand.getChild("stand2");
		this.head = this.stand2.getChild("head");
		this.head2 = this.head.getChild("head2");
		this.body = this.stand2.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.torso = this.body2.getChild("torso");
		this.upper_chest = this.torso.getChild("upper_chest");
		this.upper_chest_only = this.upper_chest.getChild("upper_chest_only");
		this.right_arm = this.upper_chest.getChild("right_arm");
		this.upper_right_arm = this.right_arm.getChild("upper_right_arm");
		this.lower_right_arm = this.right_arm.getChild("lower_right_arm");
		this.left_arm = this.upper_chest.getChild("left_arm");
		this.upper_left_arm = this.left_arm.getChild("upper_left_arm");
		this.lower_left_arm = this.left_arm.getChild("lower_left_arm");
		this.lower_chest = this.torso.getChild("lower_chest");
		this.lower_torso = this.lower_chest.getChild("lower_torso");
		this.honse = this.lower_chest.getChild("honse");
		this.wire = this.honse.getChild("wire");
		this.Head3 = this.honse.getChild("Head3");
		this.legs = this.honse.getChild("legs");
		this.right_leg = this.legs.getChild("right_leg");
		this.upper_right_leg = this.right_leg.getChild("upper_right_leg");
		this.lower_right_leg = this.right_leg.getChild("lower_right_leg");
		this.left_leg = this.legs.getChild("left_leg");
		this.upper_left_leg = this.left_leg.getChild("upper_left_leg");
		this.lower_left_leg = this.left_leg.getChild("lower_left_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 0.0F));

		PartDefinition head = stand2.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.15F, 0.0F));

		PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(42, 0).addBox(-4.0F, -8.85F, -4.0F, 8.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(42, 17).addBox(-4.0F, -8.85F, -4.0F, 8.0F, 9.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = body2.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition upper_chest = torso.addOrReplaceChild("upper_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition upper_chest_only = upper_chest.addOrReplaceChild("upper_chest_only", CubeListBuilder.create().texOffs(0, 69).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition upper_chest_r1 = upper_chest_only.addOrReplaceChild("upper_chest_r1", CubeListBuilder.create().texOffs(78, 88).addBox(-11.0F, -10.0F, 0.0F, 22.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 3.25F, -0.3927F, 0.0F, 0.0F));

		PartDefinition right_arm = upper_chest.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-4.0F, -5.25F, 0.0F));

		PartDefinition upper_right_arm = right_arm.addOrReplaceChild("upper_right_arm", CubeListBuilder.create().texOffs(24, 77).addBox(-4.0F, -0.85F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(56, 78).addBox(-4.0F, -0.85F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.1F, 0.0F));

		PartDefinition lower_right_arm = right_arm.addOrReplaceChild("lower_right_arm", CubeListBuilder.create().texOffs(40, 77).addBox(-2.0F, -0.25F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(72, 78).addBox(-2.0F, 0.75F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.21F)), PartPose.offset(-2.0F, 5.5F, 0.0F));

		PartDefinition left_arm = upper_chest.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(4.0F, -5.25F, 0.0F));

		PartDefinition upper_left_arm = left_arm.addOrReplaceChild("upper_left_arm", CubeListBuilder.create().texOffs(56, 78).mirror().addBox(0.0F, -0.85F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false)
		.texOffs(24, 77).mirror().addBox(0.0F, -0.85F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.1F, 0.0F));

		PartDefinition lower_left_arm = left_arm.addOrReplaceChild("lower_left_arm", CubeListBuilder.create().texOffs(40, 77).mirror().addBox(-2.0F, -0.25F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(72, 78).mirror().addBox(-2.0F, 0.75F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.21F)).mirror(false), PartPose.offset(2.0F, 5.5F, 0.0F));

		PartDefinition lower_chest = torso.addOrReplaceChild("lower_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition lower_torso = lower_chest.addOrReplaceChild("lower_torso", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition honse = lower_chest.addOrReplaceChild("honse", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 10.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 59).addBox(-6.0F, 2.0F, -2.0F, 12.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(58, 68).addBox(-6.0F, 2.0F, -2.0F, 12.0F, 5.0F, 5.0F, new CubeDeformation(0.2F))
		.texOffs(0, 21).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 10.0F, 11.0F, new CubeDeformation(0.202F)), PartPose.offset(0.0F, 5.0F, -1.0F));

		PartDefinition wire = honse.addOrReplaceChild("wire", CubeListBuilder.create().texOffs(36, 51).addBox(0.0F, -9.0F, -8.0F, 0.0F, 15.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, 11.0F));

		PartDefinition Head3 = honse.addOrReplaceChild("Head3", CubeListBuilder.create().texOffs(86, 54).addBox(-2.0F, -0.0603F, -14.2238F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(74, 22).addBox(-3.0F, -7.0603F, -15.2238F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.2F))
		.texOffs(0, 79).addBox(-2.0F, -0.0603F, -14.2238F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(74, 10).addBox(-3.0F, -7.0603F, -15.2238F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(24, 69).addBox(0.5F, -7.0603F, -18.2238F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(58, 51).addBox(-2.0F, -7.0603F, -10.2238F, 4.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 42).addBox(-1.0F, -8.0603F, -16.2238F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(41, 31).addBox(0.0F, -9.0603F, -17.2238F, 0.0F, 3.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(24, 69).mirror().addBox(-2.5F, -7.0603F, -18.2238F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 6.25F, -4.5F, -0.6545F, 0.0F, 0.0F));

		PartDefinition legs = honse.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

		PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-2.75F, 8.0F, 1.0F));

		PartDefinition upper_right_leg = right_leg.addOrReplaceChild("upper_right_leg", CubeListBuilder.create().texOffs(86, 45).addBox(-2.0F, -1.0F, -1.9999F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_right_leg = right_leg.addOrReplaceChild("lower_right_leg", CubeListBuilder.create().texOffs(74, 34).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(16, 87).addBox(-2.0F, 3.9999F, -1.9998F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.201F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.75F, 8.0F, 1.0F));

		PartDefinition upper_left_leg = left_leg.addOrReplaceChild("upper_left_leg", CubeListBuilder.create().texOffs(86, 45).mirror().addBox(-2.0F, -1.0F, -1.9999F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_left_leg = left_leg.addOrReplaceChild("lower_left_leg", CubeListBuilder.create().texOffs(74, 34).mirror().addBox(-2.0F, -2.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(16, 87).mirror().addBox(-2.0F, 3.9999F, -1.9998F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.201F)).mirror(false), PartPose.offset(0.0F, 6.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}


	PowersMadeInHeaven Power = new PowersMadeInHeaven(null);

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		defaultModifiers(entity);
		defaultAnimations(entity, ageInTicks, 1/((float) Power.getBarrageWindup() /20));
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		super.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}}