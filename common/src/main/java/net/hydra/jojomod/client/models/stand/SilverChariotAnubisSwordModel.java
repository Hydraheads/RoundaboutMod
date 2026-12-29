package net.hydra.jojomod.client.models.stand;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.ModStrayModels;
import net.hydra.jojomod.client.models.PsuedoHierarchicalModel;
import net.hydra.jojomod.client.models.layers.SilverChariotArmsLayer;
import net.hydra.jojomod.client.models.layers.animations.SilverChariotArmSummonFirstPersonAnimations;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.stand.powers.PowersSilverChariot;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Quaternionf;

public class SilverChariotAnubisSwordModel extends PsuedoHierarchicalModel {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    private final ModelPart sword;

    public SilverChariotAnubisSwordModel() {
        super(RenderType::entityTranslucent);

        this.sword = createBodyLayer().bakeRoot();

        ModStrayModels.SILVER_CHARIOT_ANUBIS_SWORD = this;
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
    public void renderToBuffer(PoseStack $$0, VertexConsumer $$1, int $$2, int $$3, float $$4, float $$5, float $$6, float $$7) {
        sword.render($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
    }

    @Override
    public ModelPart root() {
        return sword;
    }

    private static final ResourceLocation PART_3 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/silver_chariot.png");
    private static final ResourceLocation PART_3_GREY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/anime_silver_chariot.png");
    private static final ResourceLocation PART_3_MANGA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/manga_silver_chariot.png");
    private static final ResourceLocation PART_5 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/part_5_silver_chariot.png");
    private static final ResourceLocation AQUA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/aqua_silver_chariot.png");
    private static final ResourceLocation AZURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/azure_silver_chariot.png");
    private static final ResourceLocation BLUE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/blue_silver_chariot.png");
    private static final ResourceLocation CRYSTAL = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/crystal_silver_chariot.png");
    private static final ResourceLocation END_OF_THE_WORLD = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/end_of_the_world_silver_chariot.png");
    private static final ResourceLocation GENESIS_OF_THE_UNIVERSE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/genesis_of_the_universe_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_a_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_b_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_c_silver_chariot.png");
    private static final ResourceLocation NIGHTMARE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/nightmare_silver_chariot.png");
    private static final ResourceLocation ORANGE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/orange_silver_chariot.png");
    private static final ResourceLocation PASSIONE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/passione_silver_chariot.png");
    private static final ResourceLocation PURPLE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/purple_silver_chariot.png");
    private static final ResourceLocation SANDY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sandy_silver_chariot.png");
    private static final ResourceLocation TURQUOISE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/turquoise_silver_chariot.png");
    private static final ResourceLocation YELLOW = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/yellow_silver_chariot.png");
    private static final ResourceLocation A_GO_GO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/a_go_go_silver_chariot.png");
    private static final ResourceLocation ARCADE_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_a_silver_chariot.png");
    private static final ResourceLocation ARCADE_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_b_silver_chariot.png");
    private static final ResourceLocation ARCADE_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_c_silver_chariot.png");
    private static final ResourceLocation ARCADE_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_d_silver_chariot.png");
    private static final ResourceLocation ARCADE_E = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_e_silver_chariot.png");
    private static final ResourceLocation BLACK_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_a_silver_chariot.png");
    private static final ResourceLocation BLACK_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_b_silver_chariot.png");
    private static final ResourceLocation BLACK_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_c_silver_chariot.png");
    private static final ResourceLocation BLACK_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_d_silver_chariot.png");
    private static final ResourceLocation BLACK_E = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_e_silver_chariot.png");
    private static final ResourceLocation EOH_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_a_silver_chariot.png");
    private static final ResourceLocation EOH_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_b_silver_chariot.png");
    private static final ResourceLocation EOH_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_c_silver_chariot.png");
    private static final ResourceLocation EOH_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_d_silver_chariot.png");
    private static final ResourceLocation GIOGIO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/giogio_silver_chariot.png");
    private static final ResourceLocation HFTF = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/hftf_silver_chariot.png");
    private static final ResourceLocation JOJOS_VENTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojos_venture_silver_chariot.png");
    private static final ResourceLocation SFC = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sfc_silver_chariot.png");
    private static final ResourceLocation SUSHIRO_TAPESTRY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sushiro_tapestry_silver_chariot.png");
    private static final ResourceLocation PHARAOH = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/pharaoh_silver_chariot.png");
    private static final ResourceLocation ANUBIS_CHARIOT = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/anubis_silver_chariot.png");

    public ResourceLocation getTextureLocation(byte skin) {
        return ANUBIS_CHARIOT;
    }

    @Override
    public void setupAnim(Entity var1, float ageInTicks) {

    }

    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int light, float rr, float gg, float bb, float v) {
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(getTextureLocation((byte)0)));
        root().render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY);
    }

    public void render(Entity context, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource,
                       int light, float r, float g, float b, float alpha, byte skin) {
        if (context instanceof LivingEntity LE) {
            this.root().getAllParts().forEach(ModelPart::resetPose);
            if (((TimeStop)context.level()).CanTimeStopEntity(context) || ClientUtil.checkIfGamePaused()){
                partialTicks = 0;
            }
            StandUser user = ((StandUser) LE);
        }

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(getTextureLocation(skin)));
        root().render(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, r, g, b, alpha);
    }

    public static float getRotateX() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordRotateX;
    }

    public static float getRotateY() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordRotateY;
    }

    public static float getRotateZ() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordRotateZ;
    }

    public static float getTranslateX() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordTranslateX;
    }

    public static float getTranslateY() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordTranslateY;
    }

    public static float getTranslateZ() {
        return ConfigManager.getClientConfig().silverChariotSettings.swordTranslateZ;
    }

    public static float getLeftTranslateX() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftTranslateX;
    }

    public static float getLeftTranslateY() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftTranslateY;
    }

    public static float getLeftTranslateZ() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftTranslateZ;
    }

    public static float getLeftScaleX() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftScaleX;
    }

    public static float getLeftScaleY() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftScaleY;
    }

    public static float getLeftScaleZ() {
        return ConfigManager.getClientConfig().silverChariotSettings.leftScaleZ;
    }

    public void renderFirstPerson(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, LivingEntity entity, float partialTicks) {
        if (((IEntityAndData) entity).roundabout$getTrueInvisibility() > -1 && !ClientUtil.checkIfClientCanSeeInvisAchtung()) return;
        if (!ClientUtil.canSeeStands(ClientUtil.getPlayer())) return;
        this.root().getAllParts().forEach(ModelPart::resetPose);

        if (((TimeStop)entity.level()).CanTimeStopEntity(entity) || ClientUtil.checkIfGamePaused()){
            partialTicks = 0;
        }

        float alpha = 1F;
        byte skin = (byte) 0;

        StandUser user = ((StandUser) entity);

        if (!(user.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PowerTypes.isUsingStand(entity) && (PowerTypes.hasHandsActive(entity) || PSC.getArmSummonActive()))) return;

        int ticks = MainUtil.getWornStandVanishticksSafe(user, PowersSilverChariot.class);

        float alphaTicks = SilverChariotArmsLayer.getTicks(entity, partialTicks);

        // poseStack.translate(0,0,-1.27); // -forward
        // poseStack.translate(0.85,0,0); // +left
        // poseStack.translate(0,-0.3 - (0.2) ,0); //  +up
        poseStack.translate(getTranslateX(), getTranslateY(), getTranslateZ());
        poseStack.rotateAround(new Quaternionf().fromAxisAngleDeg(1,0,0,getRotateX()),0,0,0); // positive towards camera
        poseStack.rotateAround(new Quaternionf().fromAxisAngleDeg(0,1,0,getRotateY()),0,0,0); // around Y axis
        poseStack.rotateAround(new Quaternionf().fromAxisAngleDeg(0,0,1,getRotateZ()),0,0,0); // around Y axis
        poseStack.scale(1F, 1F, 1F);

        boolean isRightHanded = entity.getMainArm() == HumanoidArm.RIGHT;

        // if (user.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PowerTypes.isUsingStand(entity) && (PowerTypes.hasHandsActive(entity) || PSC.getArmSummonActive())) {
        // skin = MainUtil.getWornStandSkinSafe(user, PowersSilverChariot.class);
        skin = user.roundabout$getStandSkin();

        AnimationDefinition animDefi = PSC.getArmSummonFirstPersonAnimation((StandUser) entity);

        if (animDefi != null) {
            user.roundabout$getWornStandAnimation().startIfStopped(entity.tickCount);
            this.animate(user.roundabout$getWornStandAnimation(), animDefi, partialTicks, 1F);
        }

        if (isRightHanded) {

        } else {

        }

        /*
        byte anim = user.roundabout$getStandAnimation();

        user.roundabout$getWornStandAnimation().startIfStopped(entity.tickCount);
        if (anim == StandPowers.GUARD || anim == PowerIndex.GUARD) {
            this.animate(user.roundabout$getWornStandAnimation(), SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonGuard, entity.tickCount, 1f);
        } else if (anim == StandPowers.PUNCH_RIGHT || anim == StandPowers.PUNCH_LEFT || anim == PowerIndex.ATTACK) {
            this.animate(user.roundabout$getWornStandAnimation(), SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonAttack, entity.tickCount, 1.5f);
        }
        */

        if (entity.getMainArm() == HumanoidArm.LEFT) { // I need to rotate it slightly inwards in order to make it better
            // poseStack.scale(1, -1, 1);
            poseStack.scale(getLeftScaleX(), getLeftScaleY(), getLeftScaleZ());
            // poseStack.translate(0.1, 0, 2);
            poseStack.translate(getLeftTranslateX(), getLeftTranslateY(), getLeftTranslateZ());
        } else {

        }

        render(entity,skin,poseStack,bufferSource,packedLight,alpha);
        // }
    }

    private void render(Entity entity, byte skin, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, float alpha) {
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(getTextureLocation(skin)));
        root().render(poseStack,consumer,packedLight,OverlayTexture.NO_OVERLAY,1,1,1,alpha);
        StandUser SU = (StandUser) entity;
    }
}
