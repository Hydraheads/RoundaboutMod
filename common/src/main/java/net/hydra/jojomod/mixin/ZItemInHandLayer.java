package net.hydra.jojomod.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPlayerModel;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.heaven.GreenBabyCarry;
import net.hydra.jojomod.client.models.heaven.GreenBabyFusionPose;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.client.models.layers.anubis.AnubisLayer;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.index.PlayerPosIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.StandUserClient;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransform;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandLayer.class)
public class ZItemInHandLayer<T extends LivingEntity, M extends EntityModel<T> & ArmedModel> extends RenderLayer<T, M> {
    public ZItemInHandLayer(RenderLayerParent<T, M> $$0) {
        super($$0);
    }

    @Unique
    public boolean roundabout$ModifyEntity;
    @Unique
    public @Nullable ItemStack roundabout$RenderMainHand;
    @Unique
    public @Nullable ItemStack roundabout$RenderOffHand;
    @Unique
    public boolean dominant$Hand;
    @Unique
    public Entity stored$Ent;
    @Unique
    private float rdbt$ageInTicks = 0.0F;

    @Inject(method = "render", at = @At(value = "HEAD"),cancellable = true)
    public void roundabout$Render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9, CallbackInfo ci){
        stored$Ent = entity;
        IEntityAndData entityAndData = ((IEntityAndData) entity);
        StandUserClient userClient = ((StandUserClient) entity);
        if (entityAndData.roundabout$getTrueInvisibility() > -1 && !ClientUtil.checkIfClientCanSeeInvisAchtung() && ClientNetworking.getAppropriateConfig() != null &&
        ClientNetworking.getAppropriateConfig().achtungSettings != null &&
                ClientNetworking.getAppropriateConfig().achtungSettings.hidesHeldItems && !ClientUtil.checkIfClientCanSeeMobsForWindVision()){
            ci.cancel();
            return;
        }
        if (entityAndData.roundabout$getTrueInvisibilityManhattan() < 1 && ClientUtil.checkIfClientCanSeeMobsForWindVision()){
            ci.cancel();
            return;
        }
        if (((StandUser)entity).roundabout$getStandPowers() instanceof Powers20thCenturyBoy CB && CB.invincibleState && PowerTypes.isUsingStand(entity)) {
            ci.cancel();
            return;
        }
        if (((StandUser)entity).roundabout$getStandPowers() instanceof PowersCatchTheRainbow PCR && PCR.ctrDodgeTicks != 0 && PowerTypes.isUsingStand(entity)) {
            ci.cancel();
            return;
        }
        if (((StandUser) entity).roundabout$getStandPowers() instanceof PowersSilverChariot PSC && (PSC.getArmSummonActive() || PowerTypes.hasHandsActive(entity)) && PowerTypes.isUsingStand(entity)) {
            ci.cancel();
            return;
        }


        dominant$Hand = entity.getMainArm() == HumanoidArm.RIGHT;
        if (entity instanceof Player) {
            roundabout$ModifyEntity = ((TimeStop) entity.level()).CanTimeStopEntity(entity) || ClientUtil.getScreenFreeze();
            if (roundabout$ModifyEntity) {
                if (userClient.roundabout$getRoundaboutRenderMainHand() == null){
                    userClient.roundabout$setRoundaboutRenderMainHand(entity.getMainHandItem().copy());
                }
                if (userClient.roundabout$getRoundaboutRenderOffHand() == null){
                    userClient.roundabout$setRoundaboutRenderOffHand(entity.getOffhandItem().copy());
                }
                roundabout$RenderMainHand = userClient.roundabout$getRoundaboutRenderMainHand();
                roundabout$RenderOffHand = userClient.roundabout$getRoundaboutRenderOffHand();
            } else {
                if (userClient.roundabout$getRoundaboutRenderOffHand() != null){
                    userClient.roundabout$setRoundaboutRenderOffHand(null);
                } else if (userClient.roundabout$getRoundaboutRenderMainHand() != null){
                    userClient.roundabout$setRoundaboutRenderMainHand(null);
                }
            }
        } else {
            roundabout$ModifyEntity = false;
        }

        LivingEntity host = entity;
        if ( ((StandUser)host).roundabout$getStandPowers() instanceof PowersRatt) {
            if ( ((StandUser)host).roundabout$getStandPowers().scopeLevel != 0  ) {
                ci.cancel();
            }
        }
        if (entity instanceof JojoNPC jnpc && jnpc.host != null && ((StandUser)jnpc.host).roundabout$getEffectiveCombatMode()){
            host = jnpc.host;
        }



        if (host != null && ((StandUser)host).roundabout$getEffectiveCombatMode() && !host.isUsingItem()){
            boolean bl = true;
            if (((StandUser)host).roundabout$getStandPowers() instanceof PowersAnubis PA) {
                if (AnubisLayer.shouldShowItem(host)) {
                    bl = false;
                }
            }


            if (bl) {
                ci.cancel();
                return;
            }
        }

        if (entity instanceof Player pl && PlayerPosIndex.isHidingHeldItem(((IPlayerEntity)pl).roundabout$GetPos2())){
            ci.cancel();
            return;
        }
    }

    @ModifyVariable(method = "render", at = @At(value = "STORE"), ordinal = 0)
    public ItemStack roundabout$Render2(ItemStack it){
        if (stored$Ent instanceof Player) {
            EquipmentSlot es;
            if (!dominant$Hand) {
                es = EquipmentSlot.MAINHAND;
                ItemStack newStack = MainUtil.xHandCancelItem(es, stored$Ent, it);
                if (!newStack.equals(it)){
                    return newStack;
                }
            } else {
                es = EquipmentSlot.OFFHAND;
                ItemStack newStack = MainUtil.xHandCancelItem(es, stored$Ent, it);
                if (!newStack.equals(it)){
                    return newStack;
                }
            }
        }


        if (roundabout$ModifyEntity) {
            if (!dominant$Hand) {
                if (roundabout$RenderMainHand != null) {
                    return roundabout$RenderMainHand;
                }
            } else {
                if (roundabout$RenderOffHand != null) {
                    return roundabout$RenderOffHand;
                }
            }
        }
        return it;
    }

    @ModifyVariable(method = "render", at = @At(value = "STORE"), ordinal = 1)
    public ItemStack roundabout$Render3(ItemStack it){

        if (stored$Ent instanceof Player) {
            EquipmentSlot es;
            if (dominant$Hand) {
                es = EquipmentSlot.MAINHAND;
                ItemStack newStack = MainUtil.xHandCancelItem(es, stored$Ent, it);
                if (!newStack.equals(it)){
                    return newStack;
                }
            } else {
                es = EquipmentSlot.OFFHAND;
                ItemStack newStack = MainUtil.xHandCancelItem(es, stored$Ent, it);
                if (!newStack.equals(it)){
                    return newStack;
                }
            }
        }

        if (roundabout$ModifyEntity) {
            if (dominant$Hand) {
                if (roundabout$RenderMainHand != null) {
                    return roundabout$RenderMainHand;
                }
            } else {
                if (roundabout$RenderOffHand != null) {
                    return roundabout$RenderOffHand;
                }
            }
        }
        return it;
    }

    // GE item disguise
    @ModifyArg(method = "renderArmWithItem", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;"
            + "Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Z"
            + "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"), index = 1)
    private ItemStack roundabout$disguisePlayerThirdPersonItem(ItemStack stack) {
        ItemStack fake = PowersGoldExperience.getDisguisedDisplayStack(stack);
        return fake.isEmpty() ? stack : fake;
    }

    @Inject(method = "renderArmWithItem", at = @At("HEAD"), cancellable = true)
    private void roundabout$renderCarriedGreenBaby(LivingEntity entity, ItemStack stack, ItemDisplayContext display,
            HumanoidArm arm, PoseStack pose, MultiBufferSource buffers, int light, CallbackInfo ci) {
        if (stack.is(ModItems.GREEN_BABY) && entity instanceof Player player && getParentModel() instanceof PlayerModel<?> model) {
            boolean slim = ((IPlayerModel) model).roundabout$getSlim();
            if (HeavenPlan.isFusing(player)) {
                GreenBabyFusionPose.renderBaby(player, model, slim, pose, buffers, light);
                ci.cancel();
            } else if (GreenBabyCarry.carryingHand(player) != null) {
                GreenBabyCarry.renderBaby(model, slim, pose, buffers, light);
                ci.cancel();
            }
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rdbt$ageInTicks(
            PoseStack poseStack, MultiBufferSource buffer, int packedLight,
            T livingEntity, float limbSwing, float limbSwingAmount,
            float partialTicks, float ageInTicks, float netHeadYaw,
            float headPitch, CallbackInfo ci
    ) {
        this.rdbt$ageInTicks = ageInTicks;
    }

    @Inject(
            method = "renderArmWithItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
            )
    )
    private void rdbt$spinPrimedItemThirdPerson(
            LivingEntity entity, ItemStack stack, ItemDisplayContext displayContext,
            HumanoidArm arm, PoseStack poseStack, MultiBufferSource buffer,
            int packedLight, CallbackInfo ci
    ) {
        if (!(entity instanceof Player player) || stack.isEmpty() || arm != player.getMainArm()) {
            return;
        }
        SpinGeneralPowers spinPowers = null;
        if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp) {
            spinPowers = sp;
        }
        if (spinPowers != null && spinPowers.isPrimingItem()) {
            ItemStack fake = PowersGoldExperience.getDisguisedDisplayStack(stack);
            ItemStack displayStack = fake.isEmpty() ? stack : fake;
            float angle = this.rdbt$ageInTicks * 70.0F;
            boolean leftHand = arm == HumanoidArm.LEFT;
            rdbt$applyCenteredSpin(entity, displayStack, displayContext, leftHand, poseStack, angle);
        }
    }

    @Unique
    private static void rdbt$applyCenteredSpin(
            LivingEntity entity, ItemStack stack, ItemDisplayContext displayContext,
            boolean leftHand, PoseStack poseStack, float angle
    ) {
        BakedModel model = Minecraft.getInstance().getItemRenderer()
                .getModel(stack, entity.level(), entity, entity.getId() + displayContext.ordinal());
        ItemTransform transform = model.getTransforms().getTransform(displayContext);
        if (transform == ItemTransform.NO_TRANSFORM) {
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
            return;
        }

        float tx = leftHand ? -transform.translation.x() : transform.translation.x();
        float ty = transform.translation.y();
        float tz = transform.translation.z();
        float rx = transform.rotation.x();
        float ry = leftHand ? -transform.rotation.y() : transform.rotation.y();
        float rz = leftHand ? -transform.rotation.z() : transform.rotation.z();

        Quaternionf displayRot = new Quaternionf().rotationXYZ(
                rx * Mth.DEG_TO_RAD,
                ry * Mth.DEG_TO_RAD,
                rz * Mth.DEG_TO_RAD
        );
        Quaternionf inverseDisplayRot = new Quaternionf(displayRot).conjugate();

        poseStack.translate(tx, ty, tz);
        poseStack.mulPose(displayRot);
        poseStack.mulPose(Axis.YP.rotationDegrees(angle));
        poseStack.mulPose(inverseDisplayRot);
        poseStack.translate(-tx, -ty, -tz);
    }

    @Shadow
    protected void renderArmWithItem(LivingEntity $$0, ItemStack $$1, ItemDisplayContext $$2, HumanoidArm $$3, PoseStack $$4, MultiBufferSource $$5, int $$6){
    }
    @Shadow
    public void render(PoseStack var1, MultiBufferSource var2, int var3, T var4, float var5, float var6, float var7, float var8, float var9, float var10) {
    }
}
