package net.hydra.jojomod.mixin;

import com.google.common.base.MoreObjects;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.heaven.GreenBabyCarry;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.AccessLoweringRenderer;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.ModStrayModels;
import net.hydra.jojomod.client.models.layers.anubis.AnubisLayer;
import net.hydra.jojomod.client.models.stand.JusticeModel;
import net.hydra.jojomod.client.models.stand.renderers.JusticeBaseRenderer;
import net.hydra.jojomod.client.models.stand.renderers.JusticeRenderer;
import net.hydra.jojomod.client.models.stand.renderers.StandRenderer;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.ItemTransform;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.item.*;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemInHandRenderer.class)
public abstract class ZItemInHandRenderer {

    @Shadow
    private void applyItemArmTransform(PoseStack poseStack, HumanoidArm humanoidArm, float f) {
    }
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    public void renderItem(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, boolean bl, PoseStack poseStack, MultiBufferSource multiBufferSource, int i) {
    }

    @Shadow @Final private EntityRenderDispatcher entityRenderDispatcher;

    @Shadow protected abstract void renderPlayerArm(PoseStack $$0, MultiBufferSource $$1, int $$2, float $$3, float $$4, HumanoidArm $$5);

    @Shadow private float oMainHandHeight;

    @Shadow private float mainHandHeight;

    @Shadow
    protected abstract void applyItemArmAttackTransform(PoseStack $$0, HumanoidArm $$1, float $$2);

    @Shadow
    private static boolean isChargedCrossbow(ItemStack $$0) {
        return false;
    }

    @Shadow
    protected abstract void renderArmWithItem(AbstractClientPlayer $$0, float $$1, float $$2, InteractionHand $$3, float $$4, ItemStack $$5, float $$6, PoseStack $$7, MultiBufferSource $$8, int $$9);

    @Shadow
    private ItemStack mainHandItem;

    @Shadow
    private ItemStack offHandItem;

    @Inject(method = "renderHandsWithItems", at = @At(value = "HEAD"), cancellable = true)
    public<T extends LivingEntity, M extends EntityModel<T>>
    void roundabout$renderHandsWithItems(float partialTick, PoseStack poseStack, MultiBufferSource.BufferSource bufferSource,
                                         LocalPlayer localPlayer, int light, CallbackInfo ci) {
        if (localPlayer != null){
            if (HeavenPlan.isFusing(localPlayer)) {
                GreenBabyCarry.renderFirstPerson(localPlayer, 0, poseStack, bufferSource, light);
                bufferSource.endBatch();
                ci.cancel();
                return;
            }
            boolean fp = Minecraft.getInstance().options.getCameraType().isFirstPerson();
            StandUser user = ((StandUser)localPlayer);
            StandPowers powers = user.roundabout$getStandPowers();
            if (user.roundabout$getStand() instanceof StarPlatinumEntity SE){
                if (fp && SE.getScoping()){
                    ci.cancel();
                    return;
                }
            }
            if (user.roundabout$getStandPowers() instanceof PowersRatt) {
                if (user.roundabout$getStandPowers().scopeLevel != 0) {
                    ci.cancel();
                    return;
                }
            }
            if (((IPowersPlayer) localPlayer).rdbt$getPowers() instanceof SpinGeneralPowers spin && spin.isPilotingBall()) {
                ci.cancel();
                return;
            }

           // if (user.roundabout$getStandPowers() instanceof PowersGreenDay PGD ) {
           //     if (!PGD.HasMainArm || !(PGD.Main_arm == null)) {
           //         ci.cancel();
           //         return;
           //     }
           // }

            if (user.roundabout$getStandPowers() instanceof PowersEmperor emperor && user.roundabout$getCombatMode() && !emperor.emperorZoomActive()) {

                poseStack.pushPose();
                poseStack.translate(0.3, -0.25, -0.7);
                poseStack.mulPose(Axis.XP.rotationDegrees(290.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(135.0F));
                poseStack.mulPose(Axis.ZP.rotationDegrees(-30.0F));
                poseStack.scale(0.9F, 0.9F, 0.9F);
                ModStrayModels.EMPEROR_MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation(Roundabout.MOD_ID, "textures/stand/emperor/emperor_anime.png"))), light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
                poseStack.popPose();

                poseStack.scale(0.0F, 0.0F, 0.0F);

            } else if (user.roundabout$getStandPowers() instanceof PowersEmperor emperor && user.roundabout$getCombatMode() && emperor.emperorZoomActive()){
                ci.cancel();
            }


            if (powers.isPiloting()){
                LivingEntity stand = powers.getPilotingStand();
                float aan = localPlayer.getAttackAnim(partialTick);
                InteractionHand hando = MoreObjects.firstNonNull(localPlayer.swingingArm, InteractionHand.MAIN_HAND);
                float sev = Mth.lerp(partialTick, localPlayer.xRotO, localPlayer.getXRot());
                float nine = Mth.lerp(partialTick, localPlayer.xBobO, localPlayer.xBob);
                float ten = Mth.lerp(partialTick, localPlayer.yBobO, localPlayer.yBob);
                poseStack.mulPose(Axis.XP.rotationDegrees((localPlayer.getViewXRot(partialTick) - nine) * 0.1F));
                poseStack.mulPose(Axis.YP.rotationDegrees((localPlayer.getViewYRot(partialTick) - ten) * 0.1F));
                if (stand != null) {
                    EntityRenderDispatcher $$7 = Minecraft.getInstance().getEntityRenderDispatcher();
                    EntityRenderer<? super T> ER = $$7.getRenderer(stand);
                    EntityRenderer<? super T> P = $$7.getRenderer(localPlayer);
                    if (ER instanceof StandRenderer<?>) {
                        Model ml = ((StandRenderer<?>) ER).getModel();
                        if (ml instanceof JusticeModel<?> sm) {
                            if (ER instanceof JusticeRenderer zr && stand instanceof JusticeEntity skl && P instanceof PlayerRenderer PR) {


                                /** I can't for the life of me get decipher these values enough to put the hands onscreen
                                 * Wasted 6 hours, if anyone else wants to try getting justice
                                 * to render its hands in first person pilot mode be my guest
                                 **/

                                /**
                                float $$11 = hando == InteractionHand.MAIN_HAND ? aan : 0.0F;
                                float $$12 = 1.0F - Mth.lerp($$0, oMainHandHeight, this.mainHandHeight);
                                this.roundabout$renderJusticeArmWithItem(
                                        $$3, $$0, sev, InteractionHand.MAIN_HAND, $$11, $$12, $$1, $$2, $$4,skl);

                                float $$13 = hando == InteractionHand.OFF_HAND ? aan : 0.0F;
                                float $$14 = 1.0F - Mth.lerp($$0, this.oOffHandHeight, this.offHandHeight);
                                this.roundabout$renderJusticeArmWithItem(
                                        $$3, $$0, sev, InteractionHand.OFF_HAND, $$13, $$14, $$1, $$2, $$4,skl);
                                 **/

                            }
                        }
                    }
                }
                ci.cancel();
            }

        }
    }
    @Inject(method = "renderHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V", shift = At.Shift.BEFORE), cancellable = true)
    public<T extends LivingEntity, M extends EntityModel<T>>
    void roundabout$renderHandsWithItemsX(float partialTick, PoseStack poseStack, MultiBufferSource.BufferSource bufferSource,
                                         LocalPlayer localPlayer, int light, CallbackInfo ci) {

        //We can render any model here in first person
        ClientUtil.renderFirstPersonModelParts(localPlayer,partialTick,poseStack, bufferSource, light);
    }

    @Unique
    private<T extends StandEntity>  void roundabout$renderJusticeArm(PoseStack $$0, MultiBufferSource $$1, int $$2,
                                                                     float $$3, float $$4, HumanoidArm $$5, JusticeEntity JE) {
        boolean $$6 = $$5 != HumanoidArm.LEFT;
        float $$7 = $$6 ? 1.0F : -1.0F;
        float $$8 = Mth.sqrt($$4);
        float $$9 = -0.3F * Mth.sin($$8 * (float) Math.PI);
        float $$10 = 0.4F * Mth.sin($$8 * (float) (Math.PI * 2));
        float $$11 = -0.4F * Mth.sin($$4 * (float) Math.PI);
        $$0.translate($$7 * ($$9 + 0.64000005F), $$10 + -0.6F + $$3 * -0.6F, $$11 + -0.71999997F);
        $$0.mulPose(Axis.YP.rotationDegrees($$7 * 45.0F));
        float $$12 = Mth.sin($$4 * $$4 * (float) Math.PI);
        float $$13 = Mth.sin($$8 * (float) Math.PI);
        $$0.mulPose(Axis.YP.rotationDegrees($$7 * $$13 * 70.0F));
        $$0.mulPose(Axis.ZP.rotationDegrees($$7 * $$12 * -20.0F));
        AbstractClientPlayer $$14 = this.minecraft.player;
        RenderSystem.setShaderTexture(0, $$14.getSkinTextureLocation());
        $$0.translate($$7 * -1.0F, 3.6F, 3.5F);
        $$0.mulPose(Axis.ZP.rotationDegrees($$7 * 120.0F));
        $$0.mulPose(Axis.XP.rotationDegrees(200.0F));
        $$0.mulPose(Axis.YP.rotationDegrees($$7 * -135.0F));
        $$0.translate($$7 * 5.6F, 0.0F, 0.0F);
        JusticeBaseRenderer $$15 = (JusticeBaseRenderer)this.entityRenderDispatcher.<JusticeEntity>getRenderer(JE);
        if ($$6) {
            $$15.renderRightHand($$0, $$1, $$2, JE);
        } else {
            $$15.renderLeftHand($$0, $$1, $$2, JE);
        }
    }
    @Inject(method = "tick", at = @At(value = "HEAD"), cancellable = true)
    public void roundabout$tick(CallbackInfo ci) {
    }
    @Inject(method = "isChargedCrossbow", at = @At(value = "HEAD"), cancellable = true, require = 0)
    private static void roundabout$charge(ItemStack $$0, CallbackInfoReturnable<Boolean> cir) {
        if ($$0.is(ModItems.IRON_BALL_CROSSBOW) && IronBallCrossbowItem.isCharged($$0)){
            cir.setReturnValue(true);
        }
    }

    @Unique
    public boolean rdbt$returnToZero = false;
    @Inject(method = "renderArmWithItem", at = @At(value = "HEAD"), cancellable = true, require = 0)
    public void roundabout$renderArmWithItemAbstractClientPlayer(AbstractClientPlayer abstractClientPlayer,
                                                                 float partialTick, float g,
                                                                 InteractionHand interactionHand, float h,
                                                                 ItemStack itemStack, float attackProg,
                                                                 PoseStack poseStack,
                                                                 MultiBufferSource multiBufferSource,
                                                                 int j, CallbackInfo ci) {
        if (abstractClientPlayer.isScoping()) {
            return;
        }

        if (((StandUser)abstractClientPlayer).roundabout$getStandPowers() instanceof Powers20thCenturyBoy PCB && PCB.invincibleState) {
            ci.cancel();
            return;
        }

        if (((StandUser)abstractClientPlayer).roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PSC.isRenderingArms) {
            ci.cancel();
            return;
        }

        if (((StandUser)abstractClientPlayer).roundabout$getStandPowers() instanceof PowersCatchTheRainbow PCR && PCR.ctrDodgeTicks != 0) {
            ci.cancel();
            return;
        }

        if (ClientUtil.isRenderingFlag(abstractClientPlayer)) {

            ItemStack renderedStack = this.mainHandItem;

            // Still rendering the old item.
            // Don't cancel yet; let vanilla lower it normally.
            if (renderedStack == null || !(renderedStack.getItem() instanceof BannerItem)) {
                return;
            }

            // ItemInHandRenderer has finished the switch.
            // Now suppress the first-person arms/items.
            ci.cancel();
            return;
        }

        StandUser standUser = (StandUser) abstractClientPlayer;

        if (standUser.roundabout$getStandPowers() instanceof PowersGreenDay) {
            if (!((PowersGreenDay)standUser.roundabout$getStandPowers()).HasMainArm && interactionHand == InteractionHand.MAIN_HAND){
                ci.cancel();
                return;
            }
        }

        if (standUser.roundabout$getStandPowers() instanceof PowersGreenDay) {
            if (!((PowersGreenDay)standUser.roundabout$getStandPowers()).HasOffHand && interactionHand == InteractionHand.OFF_HAND){
                ci.cancel();
                return;
            }
        }

        if (standUser.roundabout$getStandPowers() instanceof PowersCatchTheRainbow) {
            if (!((PowersCatchTheRainbow)standUser.roundabout$getStandPowers()).HasOffHand && interactionHand == InteractionHand.OFF_HAND){
                ci.cancel();
                return;
            }
        }

        if (standUser.roundabout$getStandPowers() instanceof PowersSilverChariot PSC) {
            if (PowerTypes.hasStandActive(abstractClientPlayer) && (PSC.hasHandsOut() || PSC.getArmSummonActive())) {
                ci.cancel();
                return;
            }
        }

        boolean emperorFP =
                standUser.roundabout$getStandPowers() instanceof PowersEmperor
                        && standUser.roundabout$getCombatMode();

        if (standUser.roundabout$getStandPowers().hasHandsOut() &&
                standUser.roundabout$getStandAnimation() == StandPowers.GUARD){
            ci.cancel();
            return;
        }
        if (emperorFP ||
                (abstractClientPlayer != null &&
                        standUser.roundabout$getEffectiveCombatMode() &&
                        !abstractClientPlayer.isUsingItem())
                || AnubisLayer.shouldRender(abstractClientPlayer) != null
                || abstractClientPlayer.getItemInHand(interactionHand).is(ModItems.ANUBIS_ITEM)) {

            if (emperorFP) {
                ci.cancel();
                return;
            }
        }


        byte posByte2 = ((IPlayerEntity) abstractClientPlayer).roundabout$GetPoseEmote();
        byte posByte3 = ((StandUser) abstractClientPlayer).roundabout$getStandAnimation();

        if (abstractClientPlayer != null && ((StandUser)abstractClientPlayer).roundabout$getEffectiveCombatMode() && !abstractClientPlayer.isUsingItem() ||
                AnubisLayer.shouldRender(abstractClientPlayer) != null || abstractClientPlayer.getItemInHand(interactionHand).is(ModItems.ANUBIS_ITEM) ||
                posByte2 == 35 || posByte3 == StandPowers.HEEL_RAISE) {
            ((AccessLoweringRenderer)this).rdbt$assertSelf();

            if (PowerTypes.isBrawling(abstractClientPlayer) || posByte2 == 35){
                boolean $$10 = interactionHand == InteractionHand.MAIN_HAND;
                if ($$10){
                    poseStack.pushPose();


                    InteractionHand hand = abstractClientPlayer.swingingArm;
                    InteractionHand hand2 = hand;
                    if (hand2 == InteractionHand.MAIN_HAND){
                        hand2 =  InteractionHand.OFF_HAND;
                    } else {
                        hand2 =  InteractionHand.MAIN_HAND;
                    }

                    HumanoidArm $$11 = $$10 ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();
                    float $$5 = abstractClientPlayer.getAttackAnim(partialTick);
                    float hd = hand == InteractionHand.MAIN_HAND ? $$5 : 0.0F;
                    float xd = 1.0F - Mth.lerp(partialTick, this.oMainHandHeight, this.mainHandHeight);
                    this.renderPlayerArm(poseStack, multiBufferSource, j, xd, hd, $$11);
                    abstractClientPlayer.setMainArm(abstractClientPlayer.getMainArm().getOpposite());
                    poseStack.popPose();


                    abstractClientPlayer.swingingArm = hand2;
                    poseStack.pushPose();

                    hd = hand2 == InteractionHand.MAIN_HAND ? $$5 : 0.0F;
                    xd = 1.0F - Mth.lerp(partialTick, this.oMainHandHeight, this.mainHandHeight);
                    this.renderPlayerArm(poseStack, multiBufferSource, j, xd, hd, $$11.getOpposite());
                    abstractClientPlayer.setMainArm(abstractClientPlayer.getMainArm().getOpposite());
                    abstractClientPlayer.swingingArm = hand;
                    ci.cancel();
                    poseStack.popPose();
                }
            } else {
                ClientUtil.pushPoseAndCooperate(poseStack,4);
                boolean $$10 = interactionHand == InteractionHand.MAIN_HAND;
                HumanoidArm humarm = $$10 ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();
                if ($$10 && !abstractClientPlayer.isInvisible()) {
                    this.renderPlayerArm(poseStack, multiBufferSource, j, attackProg, h, humarm);
                }
                ClientUtil.popPoseAndCooperate(poseStack,4);
                ci.cancel();
                return;
            }
        } else {
            if (!abstractClientPlayer.isUsingItem()) {
                EquipmentSlot es;
                es = interactionHand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
                if (!rdbt$returnToZero) {
                    ItemStack newStack = MainUtil.xHandCancelItem(es, abstractClientPlayer, itemStack);
                    if (!newStack.equals(itemStack)) {
                        rdbt$returnToZero = true;
                        renderArmWithItem(abstractClientPlayer, partialTick, g, interactionHand, h, newStack, attackProg, poseStack, multiBufferSource, j);
                        ci.cancel();
                        return;
                    }
                }
            }
        }


        InteractionHand carryingHand = GreenBabyCarry.carryingHand(abstractClientPlayer);
        if (carryingHand != null) {
            ItemStack rendered = carryingHand == InteractionHand.MAIN_HAND ? mainHandItem : offHandItem;
            if (rendered.is(ModItems.GREEN_BABY)) {
                if (interactionHand == carryingHand && itemStack.is(ModItems.GREEN_BABY)) {
                    GreenBabyCarry.renderFirstPerson(abstractClientPlayer, attackProg, poseStack, multiBufferSource, j);
                }
                ci.cancel();
                return;
            }
        }

        if (!itemStack.isEmpty()) {

            if (itemStack.is(ModItems.IRON_BALL_CROSSBOW)){
                poseStack.pushPose();
                boolean $$10 = interactionHand == InteractionHand.MAIN_HAND;
                HumanoidArm $$11 = $$10 ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();


                boolean $$12 = IronBallCrossbowItem.isCharged(itemStack);
                boolean $$13 = $$11 == HumanoidArm.RIGHT;
                int $$14 = $$13 ? 1 : -1;
                if (abstractClientPlayer.isUsingItem() && abstractClientPlayer.getUseItemRemainingTicks() > 0 && abstractClientPlayer.getUsedItemHand() == interactionHand) {
                    this.applyItemArmTransform(poseStack, $$11, attackProg);
                    poseStack.translate((float)$$14 * -0.4785682F, -0.094387F, 0.05731531F);
                    poseStack.mulPose(Axis.XP.rotationDegrees(-11.935F));
                    poseStack.mulPose(Axis.YP.rotationDegrees((float)$$14 * 65.3F));
                    poseStack.mulPose(Axis.ZP.rotationDegrees((float)$$14 * -9.785F));
                    float $$15 = (float)itemStack.getUseDuration() - ((float)this.minecraft.player.getUseItemRemainingTicks() - partialTick + 1.0F);
                    float $$16 = $$15 / (float)IronBallCrossbowItem.getChargeDuration(itemStack);
                    if ($$16 > 1.0F) {
                        $$16 = 1.0F;
                    }

                    if ($$16 > 0.1F) {
                        float $$17 = Mth.sin(($$15 - 0.1F) * 1.3F);
                        float $$18 = $$16 - 0.1F;
                        float $$19 = $$17 * $$18;
                        poseStack.translate($$19 * 0.0F, $$19 * 0.004F, $$19 * 0.0F);
                    }

                    poseStack.translate($$16 * 0.0F, $$16 * 0.0F, $$16 * 0.04F);
                    poseStack.scale(1.0F, 1.0F, 1.0F + $$16 * 0.2F);
                    poseStack.mulPose(Axis.YN.rotationDegrees((float)$$14 * 45.0F));
                } else {
                    float $$20 = -0.4F * Mth.sin(Mth.sqrt(h) * (float)Math.PI);
                    float $$21 = 0.2F * Mth.sin(Mth.sqrt(h) * ((float)Math.PI * 2F));
                    float $$22 = -0.2F * Mth.sin(h * (float)Math.PI);
                    poseStack.translate((float)$$14 * $$20, $$21, $$22);
                    this.applyItemArmTransform(poseStack, $$11, attackProg);
                    this.applyItemArmAttackTransform(poseStack, $$11, h);
                    if ($$12 && h < 0.001F && $$10) {
                        poseStack.translate((float)$$14 * -0.641864F, 0.0F, 0.0F);
                        poseStack.mulPose(Axis.YP.rotationDegrees((float)$$14 * 10.0F));
                    }
                }

                this.renderItem(abstractClientPlayer, itemStack, $$13 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !$$13, poseStack, multiBufferSource, j);


                poseStack.popPose();
                ci.cancel();
                return;
            }

            float shakeMod = 0F;
            if (abstractClientPlayer.isUsingItem() && abstractClientPlayer.getUseItemRemainingTicks() > 0 && abstractClientPlayer.getUsedItemHand() == interactionHand) {

                boolean bl = interactionHand == InteractionHand.MAIN_HAND;
                HumanoidArm humanoidArm = bl ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();
                boolean bl2;
                boolean bl3 = bl2 = humanoidArm == HumanoidArm.RIGHT;
                int q = bl2 ? 1 : -1;
                if ((itemStack.getUseAnimation() == UseAnim.SPEAR &&
                        (itemStack.is(ModItems.KNIFE) || itemStack.is(ModItems.KNIFE_BUNDLE)
                                || itemStack.is(ModItems.MATCH) || itemStack.is(ModItems.MATCH_BUNDLE)))
                        || itemStack.getItem() instanceof GlaiveItem || itemStack.is(ModItems.BANANA_PEEL)) {

                    float knifeTime = 10f;
                    if (itemStack.is(ModItems.KNIFE) || itemStack.is(ModItems.MATCH)) {
                        knifeTime = 5F;
                    } else if (itemStack.getItem() instanceof GlaiveItem) {
                        knifeTime = 14F;
                    }
                    float kT2 = (float) (knifeTime * 0.1);
                    float kT3 = (float) (knifeTime * 0.01);

                    ci.cancel();
                    ClientUtil.pushPoseAndCooperate(poseStack,10);

                    this.applyItemArmTransform(poseStack, humanoidArm, attackProg);
                    poseStack.translate((float) q * -0.3f, 0.25, 0.15731531f);
                    if (itemStack.is(ModItems.KNIFE) || itemStack.is(ModItems.KNIFE_BUNDLE)) {
                        poseStack.mulPose(Axis.XP.rotationDegrees(-55.0f));
                    } else if (itemStack.getItem() instanceof GlaiveItem) {
                        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0f));
                    } else {
                        poseStack.mulPose(Axis.XP.rotationDegrees(-10.0f));
                    }
                    poseStack.mulPose(Axis.YP.rotationDegrees((float) q * 35.3f));
                    poseStack.mulPose(Axis.ZP.rotationDegrees((float) q * -9.785f));
                    float r = (float) itemStack.getUseDuration() - ((float) this.minecraft.player.getUseItemRemainingTicks() - partialTick + kT2);
                    float l = r / knifeTime;
                    if (l > kT2) {
                        l = kT2;
                    }
                    if (l > kT3) {
                        float m = Mth.sin((r - kT3) * 1.3f);
                        float n = l - kT3;
                        float o = m * n;
                        poseStack.translate(o * 0.0f, o * 0.004f, o * 0.0f);
                    }
                    if (itemStack.is(ModItems.KNIFE_BUNDLE) || itemStack.is(ModItems.MATCH_BUNDLE) || itemStack.getItem() instanceof GlaiveItem) {
                        l /= 2;
                    }
                    if (itemStack.getItem() instanceof GlaiveItem) {
                        poseStack.translate(0.0f, l * -0.4, l * 0.1f);
                    } else {
                        poseStack.translate(0.0f, 0.0f, l * 0.2f);
                    }
                    poseStack.scale(1.0f, 1.0f, 1.0f + l * 0.2f);
                    poseStack.mulPose(Axis.YN.rotationDegrees((float) q * 45.0f));
                    this.renderItem(abstractClientPlayer, itemStack, bl2 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND :
                            ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl2, poseStack, multiBufferSource, j);
                    ClientUtil.popPoseAndCooperate(poseStack,10);
                } else if (itemStack.getUseAnimation() == UseAnim.BOW && itemStack.getItem() instanceof SacrificialDaggerItem) {
                    ci.cancel();
                    ClientUtil.pushPoseAndCooperate(poseStack,11);
                    this.applyItemArmTransform(poseStack, humanoidArm, attackProg);
                    poseStack.translate((float) q * -0.3f, 0.25, 0.15731531f);
                    float knifeTime = 5f;
                    float kT2 = (float) (knifeTime * 0.1);
                    float kT3 = (float) (knifeTime * 0.01);
                    poseStack.mulPose(Axis.XP.rotationDegrees(30.0f));
                    poseStack.mulPose(Axis.YP.rotationDegrees((float) q * -35.3f));
                    poseStack.mulPose(Axis.ZP.rotationDegrees((float) q * -9.785f));
                    float r = (float) itemStack.getUseDuration() - ((float) this.minecraft.player.getUseItemRemainingTicks() - partialTick + kT2);
                    float l = r / knifeTime;
                    l/=2;
                    if (l > kT2) {
                        l = kT2;
                    }
                    if (l > kT3) {
                        float m = Mth.sin((r - kT3) * 1.3f);
                        float n = l - kT3;
                        float o = m * n;
                        poseStack.translate(o * 0.0f, o * 0.004f, o * 0.0f);
                    }
                    poseStack.translate(0.0f, l * -0.6, l * -0.1f);
                    poseStack.scale(1.0f, 1.0f, 1.0f);
                    poseStack.mulPose(Axis.YN.rotationDegrees((float) q * 45.0f));
                    this.renderItem(abstractClientPlayer, itemStack, bl2 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND :
                            ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl2, poseStack, multiBufferSource, j);
                    ClientUtil.popPoseAndCooperate(poseStack,11);
                    // Stand Arrow First Person rendering
                } else if (itemStack.getUseAnimation() == UseAnim.BOW && itemStack.getItem() instanceof StandArrowItem) {
                    ci.cancel();
                    ClientUtil.pushPoseAndCooperate(poseStack,11);
                    this.applyItemArmTransform(poseStack, humanoidArm, attackProg);
                    poseStack.translate((float) q * -0.3f, 0.25, 0.15731531f);
                    float knifeTime = 5f;
                    float kT2 = (float) (knifeTime * 0.1);
                    float kT3 = (float) (knifeTime * 0.01);
                    poseStack.mulPose(Axis.XP.rotationDegrees(30.0f));
                    poseStack.mulPose(Axis.YP.rotationDegrees((float) q * -35.3f));
                    poseStack.mulPose(Axis.ZP.rotationDegrees((float) q * -9.785f));
                    float r = (float) itemStack.getUseDuration() - ((float) this.minecraft.player.getUseItemRemainingTicks() - partialTick + kT2);
                    float l = r / knifeTime;
                    if (l > kT2) {
                        l = kT2;
                    }
                    if (l > kT3) {
                        float m = Mth.sin((r - kT3) * 1.3f);
                        float n = l - kT3;
                        float o = m * n;
                        poseStack.translate(o * 0.0f, o * 0.004f, o * 0.0f);
                    }
                    poseStack.translate(0.0f, l * -0.6, l * -0.1f);
                    poseStack.scale(1.0f, 1.0f, 1.0f);
                    poseStack.mulPose(Axis.YN.rotationDegrees((float) q * 45.0f));
                    this.renderItem(abstractClientPlayer, itemStack, bl2 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND :
                            ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl2, poseStack, multiBufferSource, j);
                    ClientUtil.popPoseAndCooperate(poseStack,11);
                }
            } else {
                if (itemStack.getItem() instanceof StandArrowItem SI){
                    boolean standsCanUse = false;
                    if (((StandUser)abstractClientPlayer).roundabout$getStandPowers() != null) {
                        standsCanUse = ((StandUser)abstractClientPlayer).roundabout$getStandPowers().shouldStandArrowShake();
                    }
                    LivingEntity ME =  MainUtil.homeOnWorthy(abstractClientPlayer.level(),abstractClientPlayer.position(),5);
                    if (standsCanUse) {
                        shakeMod = 1;
                    } else if(ME != null && SI.isWorthinessType(itemStack,ME)) {
                        shakeMod = (5-Math.min(5,ME.distanceTo(abstractClientPlayer)))/5;
                    }
                }
            }

            if (shakeMod != 0.0F) {
                boolean bl = interactionHand == InteractionHand.MAIN_HAND;
                HumanoidArm humanoidArm = bl ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();
                boolean bl2 = humanoidArm == HumanoidArm.RIGHT;
                int q = bl2 ? 1 : -1;
                ci.cancel();
                ClientUtil.pushPoseAndCooperate(poseStack,12);

                this.applyItemArmTransform(poseStack, humanoidArm, attackProg);
                poseStack.translate((float) q * -0.28f, 0.15, 0.1);
                float knifeTime = 5f;
                float kT2 = (float) (knifeTime * 0.1);
                float r = (-partialTick + kT2);
                poseStack.scale(1.0f, 1.0f, 1.0f);
                poseStack.mulPose(Axis.XP.rotationDegrees(-30.0f-Math.abs(20F*(r*shakeMod))-(14F*shakeMod)));
                this.renderItem(abstractClientPlayer, itemStack, bl2 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND :
                        ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl2, poseStack, multiBufferSource, j);
                ClientUtil.popPoseAndCooperate(poseStack,12);
            }
        }
    }

    @Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private void rdbt$spinPrimedItemFirstPerson(
            AbstractClientPlayer player, float partialTicks, float pitch,
            InteractionHand hand, float swingProgress, ItemStack stack,
            float equippedProgress, PoseStack poseStack, MultiBufferSource buffer,
            int combinedLight, CallbackInfo ci
    ) {
        if (hand != InteractionHand.MAIN_HAND || stack.isEmpty()) {
            return;
        }
        SpinGeneralPowers spinPowers = null;
        if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp) {
            spinPowers = sp;
        }
        if (spinPowers != null && spinPowers.isPrimingItem()) {
            float angle = (player.tickCount + partialTicks) * 70.0F;
            boolean leftHand = player.getMainArm() == HumanoidArm.LEFT;
            ItemDisplayContext displayContext = leftHand
                    ? ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                    : ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
            rdbt$applyCenteredSpin(player, stack, displayContext, leftHand, poseStack, angle);
        }
    }

    @Unique
    private void rdbt$applyCenteredSpin(
            LivingEntity entity, ItemStack stack, ItemDisplayContext displayContext,
            boolean leftHand, PoseStack poseStack, float angle
    ) {
        BakedModel model = this.minecraft.getItemRenderer()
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
}
