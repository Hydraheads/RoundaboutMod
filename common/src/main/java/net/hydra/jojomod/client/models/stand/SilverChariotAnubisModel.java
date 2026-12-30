package net.hydra.jojomod.client.models.stand;

// Made with Blockbench 5.1.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.client.models.stand.animations.SilverChariotAnimations;
import net.hydra.jojomod.client.models.stand.animations.SilverChariotAnubisAnimations;
import net.hydra.jojomod.client.models.stand.animations.StandAnimations;
import net.hydra.jojomod.client.models.stand.renderers.SilverChariotBaseRenderer;
import net.hydra.jojomod.client.models.substand.zsabbathsouls.animations.MobSoulAnimation;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.stand.powers.PowersSilverChariot;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Vector3f;

public class SilverChariotAnubisModel<T extends SilverChariotEntity> extends StandModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    // public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "unknown"), "main");
    // private final ModelPart stand;
    private final ModelPart stand2;
    // private final ModelPart head;
    private final ModelPart head2;
    private final ModelPart head_armor;
    // private final ModelPart body;
    private final ModelPart body2;
    private final ModelPart torso;
    private final ModelPart upper_chest;
    private final ModelPart upper_chest_only;
    private final ModelPart chest_armor;
    private final ModelPart right_arm;
    private final ModelPart upper_right_arm;
    private final ModelPart right_elbow;
    private final ModelPart right_elbow_ARMOR;
    private final ModelPart right_shoulder_ARMOR;
    private final ModelPart lower_right_arm;
    private final ModelPart right_sword;
    private final ModelPart right_blade;
    private final ModelPart right_tip;
    private final ModelPart right_wrist_ARMOR;
    private final ModelPart right_offhand_item;
    private final ModelPart left_arm;
    private final ModelPart upper_left_arm;
    private final ModelPart left_elbow;
    private final ModelPart left_elbow_ARMOR;
    private final ModelPart left_shoulder_ARMOR;
    private final ModelPart lower_left_arm;
    private final ModelPart left_sword;
    private final ModelPart left_blade;
    private final ModelPart left_tip;
    private final ModelPart left_wrist_ARMOR;
    private final ModelPart left_offhand_item;
    private final ModelPart lower_chest;
    private final ModelPart lower_torso;
    private final ModelPart lower_armor;
    private final ModelPart lower_armor2;
    private final ModelPart lower_tubes;
    private final ModelPart legs;
    private final ModelPart right_leg;
    private final ModelPart upper_right_leg;
    private final ModelPart right_leg_ARMOR;
    private final ModelPart lower_right_leg;
    private final ModelPart right_foot_ARMOR;
    private final ModelPart left_leg;
    private final ModelPart upper_left_leg;
    private final ModelPart left_leg_ARMOR;
    private final ModelPart lower_left_leg;
    private final ModelPart left_foot_ARMOR;
    private final ModelPart BAM;
    private final ModelPart RightArmBAM;
    private final ModelPart LeftArmBAM;
    private final ModelPart RightArmBAM2;
    private final ModelPart LeftArmBAM4;
    private final ModelPart RightArmBAM3;
    private final ModelPart LeftArmBAM3;

    // private final StandPowers power = new PowersSilverChariot(null);
    private final Vector3f animationVectorCache = new Vector3f();
    public float controlHeadYaw;
    public float controlHeadPitch;

    public SilverChariotAnubisModel(ModelPart root) {
        this.stand = root.getChild("stand");
        this.stand2 = this.stand.getChild("stand2");
        this.head = this.stand2.getChild("head");
        this.head2 = this.head.getChild("head2");
        this.head_armor = this.head2.getChild("head_armor");
        this.body = this.stand2.getChild("body");
        this.body2 = this.body.getChild("body2");
        this.torso = this.body2.getChild("torso");
        this.upper_chest = this.torso.getChild("upper_chest");
        this.upper_chest_only = this.upper_chest.getChild("upper_chest_only");
        this.chest_armor = this.upper_chest_only.getChild("chest_armor");
        this.right_arm = this.upper_chest.getChild("right_arm");
        this.upper_right_arm = this.right_arm.getChild("upper_right_arm");
        this.right_elbow = this.upper_right_arm.getChild("right_elbow");
        this.right_elbow_ARMOR = this.right_elbow.getChild("right_elbow_ARMOR");
        this.right_shoulder_ARMOR = this.upper_right_arm.getChild("right_shoulder_ARMOR");
        this.lower_right_arm = this.right_arm.getChild("lower_right_arm");
        this.right_sword = this.lower_right_arm.getChild("right_sword");
        this.right_blade = this.right_sword.getChild("right_blade");
        this.right_tip = this.right_blade.getChild("right_tip");
        this.right_wrist_ARMOR = this.lower_right_arm.getChild("right_wrist_ARMOR");
        this.right_offhand_item = this.lower_right_arm.getChild("right_offhand_item");
        this.left_arm = this.upper_chest.getChild("left_arm");
        this.upper_left_arm = this.left_arm.getChild("upper_left_arm");
        this.left_elbow = this.upper_left_arm.getChild("left_elbow");
        this.left_elbow_ARMOR = this.left_elbow.getChild("left_elbow_ARMOR");
        this.left_shoulder_ARMOR = this.upper_left_arm.getChild("left_shoulder_ARMOR");
        this.lower_left_arm = this.left_arm.getChild("lower_left_arm");
        this.left_sword = this.lower_left_arm.getChild("left_sword");
        this.left_blade = this.left_sword.getChild("left_blade");
        this.left_tip = this.left_blade.getChild("left_tip");
        this.left_wrist_ARMOR = this.lower_left_arm.getChild("left_wrist_ARMOR");
        this.left_offhand_item = this.lower_left_arm.getChild("left_offhand_item");
        this.lower_chest = this.torso.getChild("lower_chest");
        this.lower_torso = this.lower_chest.getChild("lower_torso");
        this.lower_armor = this.lower_torso.getChild("lower_armor");
        this.lower_armor2 = this.lower_armor.getChild("lower_armor2");
        this.lower_tubes = this.lower_armor.getChild("lower_tubes");
        this.legs = this.body2.getChild("legs");
        this.right_leg = this.legs.getChild("right_leg");
        this.upper_right_leg = this.right_leg.getChild("upper_right_leg");
        this.right_leg_ARMOR = this.upper_right_leg.getChild("right_leg_ARMOR");
        this.lower_right_leg = this.right_leg.getChild("lower_right_leg");
        this.right_foot_ARMOR = this.lower_right_leg.getChild("right_foot_ARMOR");
        this.left_leg = this.legs.getChild("left_leg");
        this.upper_left_leg = this.left_leg.getChild("upper_left_leg");
        this.left_leg_ARMOR = this.upper_left_leg.getChild("left_leg_ARMOR");
        this.lower_left_leg = this.left_leg.getChild("lower_left_leg");
        this.left_foot_ARMOR = this.lower_left_leg.getChild("left_foot_ARMOR");
        this.BAM = this.stand2.getChild("BAM");
        this.RightArmBAM = this.BAM.getChild("RightArmBAM");
        this.LeftArmBAM = this.BAM.getChild("LeftArmBAM");
        this.RightArmBAM2 = this.BAM.getChild("RightArmBAM2");
        this.LeftArmBAM4 = this.BAM.getChild("LeftArmBAM4");
        this.RightArmBAM3 = this.BAM.getChild("RightArmBAM3");
        this.LeftArmBAM3 = this.BAM.getChild("LeftArmBAM3");

        this.leftHand = this.left_offhand_item;
        this.rightHand = this.right_offhand_item;
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, 0.0F));

        PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 0.0F));

        PartDefinition head = stand2.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.15F, 0.0F));

        PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(64, 0).addBox(-4.0F, -7.85F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.001F))
                .texOffs(64, 16).addBox(-4.0F, -7.85F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-0.25F))
                .texOffs(106, 18).addBox(-1.5F, -2.675F, -7.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-4.0F, -7.85F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head_armor = head2.addOrReplaceChild("head_armor", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.25F))
                .texOffs(0, 16).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.01F))
                .texOffs(106, 25).addBox(-1.5F, 1.325F, -7.6F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -3.85F, 0.0F));

        PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition torso = body2.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition upper_chest = torso.addOrReplaceChild("upper_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition upper_chest_only = upper_chest.addOrReplaceChild("upper_chest_only", CubeListBuilder.create().texOffs(66, 33).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(91, 33).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.14F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition chest_armor = upper_chest_only.addOrReplaceChild("chest_armor", CubeListBuilder.create().texOffs(0, 33).addBox(-4.0F, -3.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, -3.0F, 0.0F));

        PartDefinition right_arm = upper_chest.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-4.0F, -5.25F, 0.0F));

        PartDefinition upper_right_arm = right_arm.addOrReplaceChild("upper_right_arm", CubeListBuilder.create().texOffs(34, 29).addBox(-3.0F, -0.85F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(34, 17).addBox(-3.0F, -0.85F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.1F, 0.0F));

        PartDefinition right_elbow = upper_right_arm.addOrReplaceChild("right_elbow", CubeListBuilder.create().texOffs(56, 88).addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 4.65F, 2.5F));

        PartDefinition right_elbow_ARMOR = right_elbow.addOrReplaceChild("right_elbow_ARMOR", CubeListBuilder.create().texOffs(26, 36).addBox(0.0F, -0.5F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 1.0F));

        PartDefinition right_shoulder_ARMOR = upper_right_arm.addOrReplaceChild("right_shoulder_ARMOR", CubeListBuilder.create().texOffs(19, 51).mirror().addBox(-1.0F, -2.0F, -2.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.2F)).mirror(false)
                .texOffs(0, 44).mirror().addBox(-0.1F, -3.8F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(21, 61).mirror().addBox(-1.0F, 1.4F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(-3.2F, 0.15F, 0.0F));

        PartDefinition lower_right_arm = right_arm.addOrReplaceChild("lower_right_arm", CubeListBuilder.create().texOffs(34, 40).addBox(-1.0F, -0.25F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(34, 51).addBox(-1.0F, 0.75F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.205F))
                .texOffs(114, 57).addBox(-1.0F, 1.75F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.15F))
                .texOffs(119, 64).addBox(0.0F, 1.75F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 5.5F, 0.0F));

        PartDefinition right_sword = lower_right_arm.addOrReplaceChild("right_sword", CubeListBuilder.create(), PartPose.offset(0.5F, 4.75F, 0.0667F));

        PartDefinition cube_r1 = right_sword.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(70, 110).addBox(-1.0F, -0.6F, -1.25F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(88, 110).addBox(-4.0F, -0.6F, -3.25F, 8.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(60, 118).addBox(-5.0F, -0.0714F, -4.1786F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition cube_r2 = right_sword.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, 0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.15F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition cube_r3 = right_sword.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, -0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.05F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition right_blade = right_sword.addOrReplaceChild("right_blade", CubeListBuilder.create(), PartPose.offset(0.1F, 0.0F, -5.8167F));

        PartDefinition blade_r1 = right_blade.addOrReplaceChild("blade_r1", CubeListBuilder.create().texOffs(89, 83).addBox(-2.0F, 0.0F, 6.5F, 5.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -1.1F, -13.5929F, 0.0F, 0.0F, 1.5708F));

        PartDefinition right_tip = right_blade.addOrReplaceChild("right_tip", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -6.675F));

        PartDefinition tip_r1 = right_tip.addOrReplaceChild("tip_r1", CubeListBuilder.create().texOffs(85, 90).addBox(-2.0F, 0.0F, 2.5F, 5.0F, 0.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -0.6F, -13.5179F, 0.0F, 0.0F, 1.5708F));

        PartDefinition right_wrist_ARMOR = lower_right_arm.addOrReplaceChild("right_wrist_ARMOR", CubeListBuilder.create().texOffs(0, 44).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.26F)), PartPose.offset(0.5F, 3.25F, 0.0F));

        PartDefinition right_offhand_item = lower_right_arm.addOrReplaceChild("right_offhand_item", CubeListBuilder.create(), PartPose.offset(0.5F, 5.25F, 0.0F));

        PartDefinition left_arm = upper_chest.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(4.0F, -5.25F, 0.0F));

        PartDefinition upper_left_arm = left_arm.addOrReplaceChild("upper_left_arm", CubeListBuilder.create().texOffs(49, 29).addBox(0.0F, -0.75F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(49, 17).addBox(0.0F, -0.75F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_elbow = upper_left_arm.addOrReplaceChild("left_elbow", CubeListBuilder.create().texOffs(56, 88).mirror().addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.5F, 4.75F, 2.5F));

        PartDefinition left_elbow_ARMOR = left_elbow.addOrReplaceChild("left_elbow_ARMOR", CubeListBuilder.create().texOffs(26, 36).mirror().addBox(0.0F, -0.5F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, 1.0F));

        PartDefinition left_shoulder_ARMOR = upper_left_arm.addOrReplaceChild("left_shoulder_ARMOR", CubeListBuilder.create().texOffs(19, 51).addBox(-1.0F, -2.0F, -2.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.2F))
                .texOffs(0, 44).addBox(0.1F, -3.8F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(21, 61).addBox(-1.0F, 1.4F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offset(3.2F, 0.25F, 0.0F));

        PartDefinition lower_left_arm = left_arm.addOrReplaceChild("lower_left_arm", CubeListBuilder.create().texOffs(49, 40).addBox(-2.0F, -0.25F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(49, 51).addBox(-2.0F, 0.75F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.205F)), PartPose.offset(2.0F, 5.5F, 0.0F));

        PartDefinition left_sword = lower_left_arm.addOrReplaceChild("left_sword", CubeListBuilder.create(), PartPose.offset(-0.5F, 4.75F, 0.0667F));

        PartDefinition cube_r4 = left_sword.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(70, 110).addBox(-1.0F, -0.6F, -1.25F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(88, 110).addBox(-4.0F, -0.6F, -3.25F, 8.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(60, 118).addBox(-5.0F, -0.0714F, -4.1786F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition cube_r5 = left_sword.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, 0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.15F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition cube_r6 = left_sword.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(91, 114).addBox(-0.5F, -0.6F, -2.75F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.05F, -0.5F, -2.6595F, 0.0F, 0.0F, -1.5708F));

        PartDefinition left_blade = left_sword.addOrReplaceChild("left_blade", CubeListBuilder.create(), PartPose.offset(0.1F, 0.0F, -5.8167F));

        PartDefinition blade_r2 = left_blade.addOrReplaceChild("blade_r2", CubeListBuilder.create().texOffs(89, 83).addBox(-2.0F, 0.0F, 6.5F, 5.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -1.1F, -13.5929F, 0.0F, 0.0F, 1.5708F));

        PartDefinition left_tip = left_blade.addOrReplaceChild("left_tip", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -6.675F));

        PartDefinition tip_r2 = left_tip.addOrReplaceChild("tip_r2", CubeListBuilder.create().texOffs(85, 90).addBox(-2.0F, 0.0F, 2.5F, 5.0F, 0.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -0.6F, -13.5179F, 0.0F, 0.0F, 1.5708F));

        PartDefinition left_wrist_ARMOR = lower_left_arm.addOrReplaceChild("left_wrist_ARMOR", CubeListBuilder.create().texOffs(14, 44).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.26F)), PartPose.offset(-0.5F, 3.25F, 0.0F));

        PartDefinition left_offhand_item = lower_left_arm.addOrReplaceChild("left_offhand_item", CubeListBuilder.create(), PartPose.offset(-0.5F, 5.25F, 0.0F));

        PartDefinition lower_chest = torso.addOrReplaceChild("lower_chest", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition lower_torso = lower_chest.addOrReplaceChild("lower_torso", CubeListBuilder.create().texOffs(79, 44).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.05F))
                .texOffs(65, 43).addBox(-1.5F, -7.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition lower_armor = lower_torso.addOrReplaceChild("lower_armor", CubeListBuilder.create(), PartPose.offset(0.0F, -1.5F, 0.0F));

        PartDefinition lower_armor2 = lower_armor.addOrReplaceChild("lower_armor2", CubeListBuilder.create().texOffs(0, 60).addBox(-3.0F, -15.0F, -2.0F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, 13.5F, 0.0F));

        PartDefinition lower_tubes = lower_armor.addOrReplaceChild("lower_tubes", CubeListBuilder.create().texOffs(0, 68).addBox(-3.0F, -15.8F, -2.0F, 7.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 10.5F, 0.0F));

        PartDefinition legs = body2.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, -1.0F, 0.0F));

        PartDefinition upper_right_leg = right_leg.addOrReplaceChild("upper_right_leg", CubeListBuilder.create().texOffs(32, 61).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(43, 88).mirror().addBox(-2.0F, 6.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.26F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition right_leg_ARMOR = upper_right_leg.addOrReplaceChild("right_leg_ARMOR", CubeListBuilder.create().texOffs(0, 76).addBox(-2.0F, -3.7F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 2.525F, 0.0001F));

        PartDefinition lower_right_leg = right_leg.addOrReplaceChild("lower_right_leg", CubeListBuilder.create().texOffs(35, 74).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(119, 64).addBox(-0.5F, 3.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(112, 71).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, 7.0F, 0.0F));

        PartDefinition right_foot_ARMOR = lower_right_leg.addOrReplaceChild("right_foot_ARMOR", CubeListBuilder.create().texOffs(0, 88).addBox(-4.0F, -7.0F, -1.9998F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.205F)), PartPose.offset(2.0F, 6.0F, 0.0F));

        PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.0F, -1.0F, 0.0F));

        PartDefinition upper_left_leg = left_leg.addOrReplaceChild("upper_left_leg", CubeListBuilder.create().texOffs(49, 61).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(43, 88).addBox(-2.0F, 6.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.26F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_leg_ARMOR = upper_left_leg.addOrReplaceChild("left_leg_ARMOR", CubeListBuilder.create().texOffs(17, 76).addBox(-2.0F, -3.425F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 2.25F, 0.0002F));

        PartDefinition lower_left_leg = left_leg.addOrReplaceChild("lower_left_leg", CubeListBuilder.create().texOffs(52, 74).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(119, 64).mirror().addBox(-0.5F, 3.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(112, 71).mirror().addBox(-2.0F, 3.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.15F)).mirror(false), PartPose.offset(0.0F, 7.0F, 0.0F));

        PartDefinition left_foot_ARMOR = lower_left_leg.addOrReplaceChild("left_foot_ARMOR", CubeListBuilder.create().texOffs(17, 88).addBox(-2.0F, -2.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.205F)), PartPose.offset(0.0F, 1.5F, 0.0001F));

        PartDefinition BAM = stand2.addOrReplaceChild("BAM", CubeListBuilder.create(), PartPose.offset(0.0F, -17.0F, -4.0F));

        PartDefinition RightArmBAM = BAM.addOrReplaceChild("RightArmBAM", CubeListBuilder.create().texOffs(1, 111).addBox(-0.5F, -2.5F, -0.9667F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F))
                .texOffs(0, 109).addBox(0.0F, -2.5F, -15.2667F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.25F, -9.75F, 1.2667F));

        PartDefinition LeftArmBAM = BAM.addOrReplaceChild("LeftArmBAM", CubeListBuilder.create().texOffs(1, 111).mirror().addBox(-0.5F, -2.5F, -0.9667F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F)).mirror(false)
                .texOffs(0, 109).mirror().addBox(0.0F, -2.5F, -15.2667F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(12.25F, -9.75F, 1.2667F));

        PartDefinition RightArmBAM2 = BAM.addOrReplaceChild("RightArmBAM2", CubeListBuilder.create().texOffs(0, 109).addBox(0.25F, -3.0F, -14.0F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(1, 111).addBox(-0.25F, -3.0F, 0.3F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F)), PartPose.offset(-14.5F, -2.75F, 0.0F));

        PartDefinition LeftArmBAM4 = BAM.addOrReplaceChild("LeftArmBAM4", CubeListBuilder.create().texOffs(0, 109).mirror().addBox(-0.25F, -3.0F, -14.0F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(1, 111).mirror().addBox(-0.75F, -3.0F, 0.3F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F)).mirror(false), PartPose.offset(14.5F, -2.75F, 0.0F));

        PartDefinition RightArmBAM3 = BAM.addOrReplaceChild("RightArmBAM3", CubeListBuilder.create().texOffs(1, 111).addBox(0.875F, -0.75F, 0.3F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F))
                .texOffs(0, 109).addBox(1.375F, -0.75F, -14.0F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-13.625F, 0.75F, 0.0F));

        PartDefinition LeftArmBAM3 = BAM.addOrReplaceChild("LeftArmBAM3", CubeListBuilder.create().texOffs(1, 111).mirror().addBox(-1.875F, -0.75F, 0.3F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.35F)).mirror(false)
                .texOffs(0, 109).mirror().addBox(-1.375F, -0.75F, -14.0F, 0.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(13.625F, 0.75F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    protected ModelPart getArm(HumanoidArm p_102852_) {
        return p_102852_ == HumanoidArm.LEFT ? this.leftHand : this.rightHand;
    }

    @Override
    public void translateToHand(HumanoidArm p_103778_, PoseStack p_103779_, float zshift, float yshift, float xshift) {
        super.translateToHand(p_103778_, p_103779_, zshift, yshift, xshift);
    }

    public void renderArmsOnlyForUserInFirstPersonControlMode() {
        stand.skipDraw = true;
        stand2.skipDraw = true;
        head.visible = false;
        // head.skipDraw = true;
        // head2.skipDraw = true;
        // head_armor.skipDraw = true;

        body.skipDraw = true;
        body2.skipDraw = true;
        torso.skipDraw = true;
        // upper_chest.skipDraw = true;
        // upper_chest_only.skipDraw = true;
        upper_chest_only.visible = false;
        // chest_armor.skipDraw = true;

        // lower_chest.skipDraw = true;
        // lower_torso.skipDraw = true;
        // lower_armor.skipDraw = true;
        lower_chest.visible = false;
        // legs.skipDraw = true;
        legs.visible = false;

        // BAM.skipDraw = true;
        BAM.visible = false;

        right_arm.skipDraw = false;
        left_arm.skipDraw = false;
    }

    public void resetSkipDraw() {
        stand.skipDraw = false;
        stand2.skipDraw = false;
        head.visible = true;
        // head.skipDraw = false;
        // head2.skipDraw = false;
        // head_armor.skipDraw = false;

        body.skipDraw = false;
        body2.skipDraw = false;
        torso.skipDraw = false;
        // upper_chest.skipDraw = false;
        // upper_chest_only.skipDraw = false;
        upper_chest_only.visible = true;
        // chest_armor.skipDraw = false;

        // lower_chest.skipDraw = false;
        // lower_torso.skipDraw = false;
        // lower_armor.skipDraw = false;
        lower_chest.visible = true;
        // legs.skipDraw = false;
        legs.visible = true;

        // BAM.skipDraw = false;
        BAM.visible = true;

        right_arm.skipDraw = false;
        left_arm.skipDraw = false;
    }

    public void rightSwordOn() {
        this.right_sword.visible = true;
    }

    public void rightSwordOff() {
        this.right_sword.visible = false;
    }

    public void leftSwordOn() {
        this.left_sword.visible = true;
    }

    public void leftSwordOff() {
        this.left_sword.visible = false;
    }

    public void rightBladeOn() {
        this.right_blade.visible = true;
    }

    public void rightBladeOff() {
        this.right_blade.visible = false;
    }

    public void leftBladeOn() {
        this.left_blade.visible = true;
    }

    public void leftBladeOff() {
        this.left_blade.visible = false;
    }

    public void bamOn() {
        this.BAM.visible = true;
    }

    public void bamOff() {
        this.BAM.visible = false;
    }

    public ModelPart getRightArm() {
        return this.right_arm;
    }

    public ModelPart getLeftArm() {
        return this.left_arm;
    }

    PowersSilverChariot powers = new PowersSilverChariot(null);

    @Override
    public void setupAnim(T pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        Minecraft minecraft = Minecraft.getInstance();
        super.setupAnim(pEntity, pLimbSwing, pLimbSwingAmount, pAgeInTicks, pNetHeadYaw, pHeadPitch);
        controlHeadYaw = pNetHeadYaw;
        controlHeadPitch = pHeadPitch;
        defaultModifiers(pEntity);
        float windupLength = 1/((float) powers.getBarrageWindup() / 20f);
        float partial = 1.4f;
        float full = 1.16666f;
        if (pEntity.getMeltLevel() > 0){
            partial = 1.4f - Math.min(0.5f,0.9f*((float) pEntity.getMeltLevel()));
            full = 1.16666f - Math.min(0.5f,0.07f*((float) pEntity.getMeltLevel()));
        }

        // Make stand body not visible for the user while in control mode and in first person
		/*
		this.head.visible = !(pEntity.isRemoteControlled()
				&& pEntity.getUser() == minecraft.player
				&& minecraft.options.getCameraType().isFirstPerson());
		*/

		/*
		if ((pEntity.isRemoteControlled()
				&& pEntity.getUser() == minecraft.player
				&& minecraft.options.getCameraType().isFirstPerson())) {
			this.renderArmsOnlyForUserInFirstPersonControlMode();
		} else {
			resetSkipDraw();
		}
		*/

        // if (!pEntity.isPart5Skin()) {
		/*
		if (pEntity.isRightHanded()) {
			this.right_sword.visible = true;
			this.left_sword.visible = false;
		} else {
			this.right_sword.visible = false;
			// this.left_sword.visible = true;
			if (pEntity.isPart5Skin() && pEntity.getAnimation() == SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE) {
				this.left_sword.visible = false;
			} else {
				this.left_sword.visible = true;
			}
		}

		if (pEntity.getHasRapier()) {
			this.right_blade.visible = true;
			this.left_blade.visible = true;
		} else {
			this.right_blade.visible = false;
			this.left_blade.visible = false;
		}
		*/

		/*
		if (((StandUser) pEntity.getUser()).roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PSC.onCooldown(PowersSilverChariot.SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
			this.right_blade.visible = false;
			this.left_blade.visible = false;
		} else {
			this.right_blade.visible = true;
			this.left_blade.visible = true;
		}
		*/

        this.animate(pEntity.scFallBrace, SilverChariotAnimations.FallBrace(), pAgeInTicks, 1f);
        this.animate(pEntity.scGuardLeftBreak, SilverChariotAnubisAnimations.LeftGuardBreak(), pAgeInTicks, 2.4f);
        this.animate(pEntity.scGuardLeftStart, SilverChariotAnubisAnimations.LeftGuardStart(), pAgeInTicks, 1f);
        this.animate(pEntity.scGuardLeftHit, SilverChariotAnubisAnimations.LeftGuardHit(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scGuardRightBreak, SilverChariotAnubisAnimations.RightGuardBreak(), pAgeInTicks, 2.4f);
        this.animate(pEntity.scGuardRightStart, SilverChariotAnubisAnimations.RightGuardStart(), pAgeInTicks, 1f);
        this.animate(pEntity.scGuardRightHit, SilverChariotAnubisAnimations.RightGuardHit(), pAgeInTicks, 1f);
        this.animate(pEntity.scBarrageDamage, StandAnimations.BARRAGEDAMAGE, pAgeInTicks, 2.5f);
        this.animate(pEntity.scLeftHit1, SilverChariotAnimations.LeftHit1(), pAgeInTicks, partial);
        this.animate(pEntity.scLeftHit2, SilverChariotAnimations.LeftHit2(), pAgeInTicks, full);
        this.animate(pEntity.scLeftHit3, SilverChariotAnimations.LeftHit3(), pAgeInTicks, full);
        this.animate(pEntity.scLeftBarrageWindup, SilverChariotAnimations.LeftBarrageWindup(), pAgeInTicks, windupLength);
        this.animate(pEntity.scLeftBarrage, SilverChariotAnimations.LeftBarrage(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scRightHit1, SilverChariotAnimations.RightHit1(), pAgeInTicks, partial);
        this.animate(pEntity.scRightHit2, SilverChariotAnimations.RightHit2(), pAgeInTicks, full);
        this.animate(pEntity.scRightHit3, SilverChariotAnimations.RightHit3(), pAgeInTicks, full);
        this.animate(pEntity.scRightBarrageWindup, SilverChariotAnimations.RightBarrageWindup(), pAgeInTicks, 1f);
        this.animate(pEntity.scRightBarrage, SilverChariotAnimations.RightBarrage(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scIdleArmoured, SilverChariotAnimations.Idle(), pAgeInTicks, 1f);
        this.animate(pEntity.scIdleNotArmoured, SilverChariotAnimations.IdleArmorless(), pAgeInTicks, 1f);
        this.animate(pEntity.scPart3Pose, SilverChariotAnimations.Part3Pose(), pAgeInTicks, 1f);
        this.animate(pEntity.scPart5Pose, SilverChariotAnimations.Part5Pose(), pAgeInTicks, 1f);
        this.animate(pEntity.scIdleArmouredFake, SilverChariotAnimations.Idle(), pAgeInTicks, 1f);
        this.animate(pEntity.scPart3PoseFake, SilverChariotAnimations.Part3Pose(), pAgeInTicks, 1f);
        this.animate(pEntity.scPart5PoseFake, SilverChariotAnimations.Part5Pose(), pAgeInTicks, 1f);
        this.animate(pEntity.scToggleRightSword, SilverChariotAnimations.RightSword(), pAgeInTicks, 1f);
        this.animate(pEntity.scToggleLeftSword, SilverChariotAnimations.LeftSword(), pAgeInTicks, 1f);
        this.animate(pEntity.scHideRapiers, StandAnimations.HIDE_FISTS, pAgeInTicks, 1f);
        this.animate(pEntity.scToggleNotArmouredState, SilverChariotAnimations.Armorless(), pAgeInTicks, 1f);
        this.animate(pEntity.scRightVault, SilverChariotAnimations.RightVault(), pAgeInTicks, 1.8f);
        this.animate(pEntity.scLeftVault, SilverChariotAnimations.LeftVault(), pAgeInTicks, 1.8f);
        this.animate(pEntity.scRightRapierSpin, SilverChariotAnimations.RightRapierSpin(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scLeftRapierSpin, SilverChariotAnimations.LeftRapierSpin(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scRightRapierSlash, SilverChariotAnimations.RightRapierSlash(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scLeftRapierSlash, SilverChariotAnimations.LeftRapierSlash(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scRightSlabCutting, SilverChariotAnimations.RightHit2(), pAgeInTicks, 1.4f);
        this.animate(pEntity.scLeftSlabCutting, SilverChariotAnimations.LeftHit2(), pAgeInTicks, 1.4f);
        this.animate(pEntity.scRightOffhandSwipe, SilverChariotAnimations.RightOffhandSwipe(), pAgeInTicks, 1.4f);
        this.animate(pEntity.scLeftOffhandSwipe, SilverChariotAnimations.LeftOffhandSwipe(), pAgeInTicks, 1.4f);
        this.animate(pEntity.scUserCarry, SilverChariotAnimations.UserCarry(), pAgeInTicks, 1.3f);
        this.animate(pEntity.scUserCarryIdle, SilverChariotAnimations.CarryIdle(), pAgeInTicks, 1f);
        this.animate(pEntity.scUserThrow, SilverChariotAnimations.UserThrow(), pAgeInTicks, 1.8f);
        this.animate(pEntity.scArmIdle, SilverChariotAnimations.ArmIdle(), pAgeInTicks, 1f);
        this.animate(pEntity.scRightRapierShotHold, SilverChariotAnimations.RightSwordShotHOLD_AIM(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scRightRapierShotRelease, SilverChariotAnimations.RightSwordShotRELEASE_TAP(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scLeftRapierShotHold, SilverChariotAnimations.LeftSwordShotHOLD_AIM(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scLeftRapierShotRelease, SilverChariotAnimations.LeftSwordShotRELEASE_TAP(), pAgeInTicks, 1.5f);
        this.animate(pEntity.scRightStatueCutting, SilverChariotAnimations.RightStatueCutting(), pAgeInTicks, 2.5f);
        this.animate(pEntity.scLeftStatueCutting, SilverChariotAnimations.LeftStatueCutting(), pAgeInTicks, 2.5f);
        this.animate(pEntity.scHideRightArm, SilverChariotAnimations.HideRightArm(), pAgeInTicks, 1f);
        this.animate(pEntity.scHideLeftArm, SilverChariotAnimations.HideLeftArm(), pAgeInTicks, 1f);
        this.animate(pEntity.scMiningBarrageRight, SilverChariotAnimations.RightBarrage(), pAgeInTicks, 1.65f);
        this.animate(pEntity.scMiningBarrageLeft, SilverChariotAnimations.LeftBarrage(), pAgeInTicks, 1.65f);
        this.animate(pEntity.scBarrageFinisherRight, SilverChariotAnimations.RightHit3(), pAgeInTicks, 2.2f);
        this.animate(pEntity.scBarrageFinisherLeft, SilverChariotAnimations.LeftHit3(), pAgeInTicks, 2.2f);
        this.animate(pEntity.scArmourShed, SilverChariotAnimations.ArmorShed(), pAgeInTicks, 1f);
        this.animate(pEntity.grabbedStandByBlackSabbath, MobSoulAnimation.grabbed_humanoid_stand,  pAgeInTicks, 1f);
        if (!pEntity.getArmoured() && shouldOscillate()) {
            float time = (pEntity.tickCount + pAgeInTicks) * SilverChariotBaseRenderer.unarmouredOscillationSpeed();
            float minAlpha = 0.35F;
            float maxAlpha = 0.85F;
            float alphaRange = maxAlpha - minAlpha;
            float afterimageAlpha = minAlpha +
                    (Mth.sin(time) + 1.0F) / 2.0F * alphaRange;
            this.setAlpha(afterimageAlpha);
        }
    }

    public static boolean shouldOscillate() {
        return ConfigManager.getClientConfig().silverChariotSettings.enableUnarmouredOscillations;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        // stand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        if (alpha < 0F) {
            stand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, -alpha);
            return;
        }
        super.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return stand;
    }

    @Override
    public void rotateStand(T mobEntity, ModelPart stand, float tickDelta) {
        if (!mobEntity.isRemoteControlled()) {
            super.rotateStand(mobEntity, stand, tickDelta);
            return;
        }
        mobEntity.setStandRotationX(0.0F);
        mobEntity.setStandRotationY(0.0F);
        mobEntity.setStandRotationZ(0.0F);
        setStandRotations(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void rotateHead(T entity, ModelPart head, float tickDelta) {
        // super.rotateHead(entity, head, tickDelta);
        if (!entity.isRemoteControlled()) {
            super.rotateHead(entity, head, tickDelta);
            return;
        }
        float pitch = Mth.clamp(controlHeadPitch, -90.0F, 90.0F) * Mth.DEG_TO_RAD;
        float yaw = Mth.clamp(Mth.wrapDegrees(controlHeadYaw), -85.0F, 85.0F) * Mth.DEG_TO_RAD;
        setHeadRotations(pitch, yaw);
    }

    @Override
    public void rotateBody(T entity, ModelPart body, float tickDelta) {
        // super.rotateBody(entity, body, tickDelta);
        if (!entity.isRemoteControlled()) {
            super.rotateBody(entity, body, tickDelta);
            return;
        }
        entity.setBodyRotationX(0.0F);
        entity.setBodyRotationY(0.0F);
        setBodyRotations(0.0F, 0.0F);
    }
}
