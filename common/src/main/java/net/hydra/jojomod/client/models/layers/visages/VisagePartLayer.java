package net.hydra.jojomod.client.models.layers.visages;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPlayerEntityAbstractClient;
import net.hydra.jojomod.access.IPlayerModel;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.ModStrayModels;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.FogCloneEntity;
import net.hydra.jojomod.entity.npcs.ZombieAesthetician;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.fates.powers.VampireFate;
import net.hydra.jojomod.fates.powers.ZombieFate;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.hydra.jojomod.item.BowlerHatItem;

public class VisagePartLayer<T extends LivingEntity, A extends HumanoidModel<T>> extends RenderLayer<T, A> {

    private final EntityRenderDispatcher dispatcher;
    public VisagePartLayer(EntityRendererProvider.Context context, LivingEntityRenderer<T, A> livingEntityRenderer) {
        super(livingEntityRenderer);
        this.dispatcher = context.getEntityRenderDispatcher();
    }

    protected boolean getRenderT(boolean $$1, boolean $$2, boolean $$3) {
        if ($$2 || $$1) {
            return true;
        } else {
            return $$3 ? true : false;
        }
    }
    float scale = 1;
    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, float var9, float var10) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null){
            T ogEnt = entity;
            if (entity instanceof FogCloneEntity fcg && fcg.player != null){
                entity = (T)fcg.player;
            }

            if (ClientUtil.getThrowFadePercent(entity,partialTicks) <= 0){
                return;
            }
            boolean $$18 = !entity.isInvisible();
            boolean $$19 = !$$18 && !entity.isInvisibleTo(minecraft.player);
            boolean $$20 = minecraft.shouldEntityAppearGlowing(entity);
            boolean $$21 = this.getRenderT($$18, $$19, $$20);
            if ($$21) {
                if (ClientUtil.isRenderingFlag(entity)){
                    renderBannerFlag(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                            entity.getMainHandItem());
                }
                ItemStack visage = null;
                if (entity instanceof Player play) {
                    IPlayerEntity pl = ((IPlayerEntity) play);
                    visage = pl.roundabout$getMaskSlot();
                    ShapeShifts shift = ShapeShifts.getShiftFromByte(pl.roundabout$getShapeShift());
                    if (shift == ShapeShifts.OVA) {
                        visage = ModItems.ENYA_OVA_MASK.getDefaultInstance();
                    } else if (shift == ShapeShifts.EERIE) {
                        visage = null;
                    }
                } else if (entity instanceof CloneEntity jnpc && !(entity instanceof FogCloneEntity) &&
                jnpc.getPlayer() != null) {
                    visage = jnpc.getVisage();
                } else if (entity instanceof JojoNPC jnpc) {
                    visage = jnpc.getBasis();
                } else if (entity instanceof ZombieAesthetician znpc) {
                    visage = znpc.getBasis();
                }

                // specifically to fix visage parts like hat trims and stuff appearing when disguised
                if (entity instanceof StandUser su && su.roundabout$isDisguised()) {
                    visage = null;
                }

                boolean isHurt = entity.hurtTime > 0;
                float r = isHurt ? 1.0F : 1.0F;
                float g = isHurt ? 0.6F : 1.0F;
                float b = isHurt ? 0.6F : 1.0F;
                StandUser user = ((StandUser) entity);

                if (user.roundabout$getStandPowers() instanceof PowersWalkingHeart PW && (PW.rendersInCombatMode() || PW.hasExtendedHeelsForWalking())){
                    if (user instanceof AbstractClientPlayer PE) {
                        renderRightHeelPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, PE.getSkinTextureLocation(),
                                r, g, b);
                        renderLeftHeelPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, PE.getSkinTextureLocation(),
                                r, g, b);
                    }
                }

                byte curse = user.roundabout$getLocacacaCurse();
                int muscle = user.roundabout$getZappedToID();
                //muscle = 100;
                if (muscle > -1) {
                    float scale = 1.055F;
                    float alpha = 0.6F;
                    float oscillation = Math.abs(((entity.tickCount % 10) + (partialTicks % 1)) - 5) * 0.04F;
                    alpha += oscillation;
                    if (entity.getMainArm() == HumanoidArm.RIGHT) {
                        if (curse != LocacacaCurseIndex.RIGHT_HAND && !HeatUtil.isArmsFrozen(entity)) {
                            if (getParentModel() instanceof PlayerModel<?> PM && ((IPlayerModel) PM).roundabout$getSlim()) {
                                renderRightArmSlim(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                        r, g, b, StandIcons.MUSCLE_SLIM, 0.01F, 0, 0, alpha);
                            } else {
                                renderRightArm(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                        r, g, b, StandIcons.MUSCLE, 0.01F, 0, 0, alpha);
                            }
                        }
                        if (curse != LocacacaCurseIndex.RIGHT_LEG && !HeatUtil.isLegsFrozen(entity)) {
                            renderRightLeg(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                    r, g, b, StandIcons.MUSCLE, 0.01F, 0, 0, alpha);
                        }
                    } else {
                        if (curse != LocacacaCurseIndex.LEFT_HAND && !HeatUtil.isArmsFrozen(entity)) {
                            if (getParentModel() instanceof PlayerModel<?> PM && ((IPlayerModel) PM).roundabout$getSlim()) {
                                renderLeftArmSlim(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                        r, g, b, StandIcons.MUSCLE_SLIM, -0.01F, 0, 0, alpha);
                            } else {
                                renderLeftArm(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                        r, g, b, StandIcons.MUSCLE, -0.01F, 0, 0, alpha);
                            }
                        }
                        if (curse != LocacacaCurseIndex.LEFT_LEG && !HeatUtil.isLegsFrozen(entity)) {
                            renderLeftLeg(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                    r, g, b, StandIcons.MUSCLE, -0.01F, 0, 0, alpha);
                        }
                    }
                }


                boolean hasWhiteAlbumOut =user.roundabout$getStandPowers() instanceof PowersWhiteAlbum pw && pw.renderHelmet();
                //int whiteAlbumTicks = user.roundabout$getWhiteAlbumVanishTicks();
                int whiteAlbumTicks = MainUtil.getWornStandVanishticksSafe(user, PowersWhiteAlbum.class);
                boolean hideExtraPartsWithSuit = false;
                boolean hideExtraPartsWithCenturyBoy = false;
                float heyFull = 0;
                byte skin = user.roundabout$getStandSkin();
                if (hasWhiteAlbumOut || whiteAlbumTicks > 0){
                    if (user.roundabout$getStandPowers() instanceof PowersWhiteAlbum) {
                        if (user.roundabout$getLastStandSkin() != skin){
                            user.roundabout$setLastStandSkin(skin);
                            whiteAlbumTicks = 0;
                            //user.roundabout$setWhiteAlbumVanishTicks(0);
                            user.roundabout$setCurrentStandVanishTicks(0);
                        }
                    }else {
                        skin = user.roundabout$getPreviousSkin();
                    }

                    float partialTicks2 = partialTicks % 1;
                    if (hasWhiteAlbumOut){
                        heyFull = whiteAlbumTicks+partialTicks2;
                        heyFull = Math.min(heyFull/10,1f);
                    } else {
                        heyFull = whiteAlbumTicks-partialTicks2;
                        heyFull = Math.max(heyFull/10,0);
                    }

                    if (heyFull > 0){
                        hideExtraPartsWithSuit = true;
                    }
                }

                boolean hasOasisOut = user.roundabout$getStandPowers() instanceof PowersOasis po && po.renderSuit();
                int oasisTicks = user.roundabout$getOasisVanishTicks();
                float fadeAmt = 0;
                byte oasisSkin = user.roundabout$getStandSkin();
                if (hasOasisOut || oasisTicks > 0){
                    if (user.roundabout$getLastStandSkin() != oasisSkin){
                        user.roundabout$setLastStandSkin(oasisSkin);
                        oasisTicks = 0;
                        user.roundabout$setOasisVanishTicks(0);
                    }

                    float partialTicks2 = partialTicks % 1;
                    if (hasOasisOut){
                        fadeAmt = oasisTicks+partialTicks2;
                        fadeAmt = Math.min(fadeAmt/10,1f);
                    } else {
                        fadeAmt = oasisTicks-partialTicks2;
                        fadeAmt = Math.max(fadeAmt/10,0);
                    }

                    if (fadeAmt > 0){
                        hideExtraPartsWithSuit = true;
                    }
                }

                boolean hasSilverChariotArmSummonOut = user.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PSC.getArmSummonActive();

                boolean hideTopHat = false;

                if (MainUtil.getWornStandVanishticksSafe(user, Powers20thCenturyBoy.class) > 0){
                    byte pos = MainUtil.getWornStandIdleSafe(user, Powers20thCenturyBoy.class);
                    if (!hideExtraPartsWithSuit) {
                        hideExtraPartsWithCenturyBoy = true; // so lower parts like magenta cloth dont get hidden, which would look off
                    }
                    if (pos == 0) {
                        hideExtraPartsWithSuit = true;
                    }
                    if (pos == 2) {
                        hideTopHat = true;
                    }

                }

                ItemStack hand = entity.getMainHandItem();
                ItemStack offHand = entity.getOffhandItem();
                if (visage != null && !visage.isEmpty()) {
                    boolean isBodyFrozen = HeatUtil.isBodyFrozen(entity);
                    if (visage.getItem() instanceof MaskItem MI) {
                        VisageData vd = MI.visageData.generateVisageData(entity);
                        String path = vd.getSkinPath();
                        boolean isHoldingBowlerHat = (hand.getItem() instanceof BowlerHatItem) || (offHand.getItem() instanceof BowlerHatItem);

                        boolean hasCTRactive = false;

                        if (((StandUser) entity).roundabout$getStandPowers() instanceof PowersCatchTheRainbow pctr){
                           if (pctr.hasStandActive(entity)){
                               hasCTRactive = true;
                           }else{
                               hasCTRactive = false;
                           }
                        }

                        boolean isCrouching = false;
                        if (entity instanceof Player PL) {
                            isCrouching = PL.isCrouching();
                        }
                        /*
                        VisageRenderContext renderContext = new VisageRenderContext(entity, partialTicks);

                        vd.render(renderContext, (HumanoidModel<LivingEntity>) getParentModel(), poseStack, bufferSource, packedLight, path, entity, xx, yy, zz, partialTicks, r, g, b);
                        */
                        if (vd.rendersBreast()) {
                            renderNormalBreast(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSmallBreast() && !hideExtraPartsWithSuit) {
                            renderSmallBreast(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersPonytail() && !isBodyFrozen
                        && !hideExtraPartsWithSuit) {
                            renderPonytail(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersBackpack() && !isBodyFrozen
                                && !hideExtraPartsWithSuit) {
                            renderBackpack(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersMagentaCloth() && !isBodyFrozen
                                && (!hideExtraPartsWithSuit || hideExtraPartsWithCenturyBoy)) {
                            renderMagentaCloth(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersBigHair() && !isHoldingBowlerHat && !isBodyFrozen
                                && !hideExtraPartsWithSuit) {
                            renderBigHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersExtraHair() && !isHoldingBowlerHat && !isBodyFrozen
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderExtraHairPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersExtraHairDetails() && !isHoldingBowlerHat && !isBodyFrozen
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderExtraHairDecorationPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersOyecomovaHat() && !isHoldingBowlerHat && !isBodyFrozen
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderOyecomovaHatPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersLucyHair() && !isBodyFrozen && !hideExtraPartsWithSuit) {
                            renderLucyHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDiegoLegs() && !isBodyFrozen && !HeatUtil.isLegsFrozen(entity) && !hideExtraPartsWithSuit) {
                            renderDiegoLeftLeg(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                            renderDiegoRightLeg(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDoppioHair() && !isBodyFrozen && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderDoppioHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersKosakuHair() && !isBodyFrozen && !hideExtraPartsWithSuit && !isHoldingBowlerHat && !hasCTRactive) {
                            renderKosakuHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersCioccolataHair() && !isBodyFrozen && !hideExtraPartsWithSuit && !isHoldingBowlerHat && !hasCTRactive) {
                            renderCioccolataHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersKakyoinHair() && !isHoldingBowlerHat && !isBodyFrozen
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderKakyoinHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDiegoHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderDiegoHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDiego2Hat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderDiego2Hat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersGyroHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderGyroHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersAnakissHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderAnakissHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersBlackmorePonytail() && !isBodyFrozen && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit) {
                            renderBlackmorePonytail(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSchoolHat() && !isBodyFrozen /*&& !MainUtil.isWearingEitherStoneMask(entity)*/ && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderSchoolHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDaiyaEars() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderDaiyaEars(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersNorisukeHair() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !hideExtraPartsWithSuit) {
                            renderNorisukeHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    path, r, g, b);
                        }
                        if (vd.rendersLaemBreasts() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit) {
                            renderLaemBreasts(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersLaemHolsters() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit) {
                            renderLaemHolsters(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersJohnnyHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit) {
                            renderJohnnyHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSpeedwagonFoundationHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderSpeedwagonFoundationHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersBasicHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderBasicHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSheriffHat() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderSheriffHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSpikeyHair() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderSpikeyHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDotHanHair() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderDotHanHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSandmanHair() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit) {
                            renderSandmanHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersJosukeDecals() && !isBodyFrozen) {
                            renderJosukeDecals(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersPolnareffDecals() && !isBodyFrozen) {
                            renderPolnareffDecals(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersDaiyaFluff() && !isBodyFrozen) {
                            if (!hideExtraPartsWithSuit) {
                                renderDaiyaFluff(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                        r, g, b);
                            }
                        }
                        if (visage.is(ModItems.RAT_MASK) && !isBodyFrozen) {
                            if (!hideExtraPartsWithSuit) {
                                renderRatHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                        r, g, b);
                                renderRatTail(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                        r, g, b);
                            }
                            renderRatLeftLeg(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                            renderRatRightLeg(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                            if (user instanceof AbstractClientPlayer PE) {
                                renderHead(poseStack, bufferSource, packedLight, entity, scale, scale, scale, partialTicks,
                                        r, g, b, ((IPlayerEntityAbstractClient)PE).roundabout$getTextureLocation2(), -0.01F, 0, 0, 1f);
                            }
                        }
                        if (vd.rendersTasselHat() && !isBodyFrozen && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderTasselHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersTimHat() && !isBodyFrozen && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            rendersTimHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersMagentaHat() && !isBodyFrozen && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            rendersMagentaHat(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b, hideTopHat);
                        }
                        if (vd.rendersLegCloakPart() && !isBodyFrozen && !hideExtraPartsWithSuit) {
                            renderLegCloakPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSteelBalls() && !isBodyFrozen && !hideExtraPartsWithSuit) {
                            renderSteelBallsPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSkirt() && !isBodyFrozen && !hideExtraPartsWithSuit && !isCrouching) {
                            renderSkirtPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersSkirt() && !isBodyFrozen && !hideExtraPartsWithSuit && isCrouching) {
                            renderSkirtCrouchingPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersAvdolHairPart() && !isBodyFrozen && !isHoldingBowlerHat
                                && !hideExtraPartsWithSuit && !hasCTRactive) {
                            renderAvdolHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersYasuhoBreastPart()  && !hideExtraPartsWithSuit) {
                            renderYasuhoBreastPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks, path,
                                    r, g, b);
                        }
                        if (vd.rendersPlayerBreastPart()) {
                            renderPlayerBreastPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    r, g, b);
                        }
                        if (vd.rendersPlayerSmallBreastPart() && !hideExtraPartsWithSuit) {
                            renderSmallPlayerBreastPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    r, g, b);
                        }
                        if(vd.renderJohngalliaHair() && !hideExtraPartsWithSuit && !hasCTRactive){
                            renderJohngalliaHairPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    r, g, b);
                        }
                        if(vd.renderJohngalliaTie() && !hideExtraPartsWithSuit){
                            renderJohngalliaTiePart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    r, g, b);
                        }
                        if(vd.renderPolpoNose() && !hideExtraPartsWithSuit){
                            renderPolpoNose(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    r, g, b);
                        }
                        if (vd.rendersGiornoHair() && !isBodyFrozen && !MainUtil.isWearingEitherStoneMask(entity) && !hideExtraPartsWithSuit) {
                            renderGiornoHair(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                    path, r, g, b);
                        }
                    }
                }

                if (hasWhiteAlbumOut || whiteAlbumTicks > 0){

                    if (user.roundabout$getStandPowers() instanceof PowersWhiteAlbum pw) {

                        String path = PowersWhiteAlbum.getSkinString(skin);
                        String path2 = path;
                        if (!ClientUtil.canSeeStands(ClientUtil.getPlayer())) {
                            path = "ice";
                            path2 = null;
                        }
                        if (pw.cracked){
                            path = "cracked/"+path;
                        }
                        poseStack.pushPose();
                        renderWhiteAlbumHeadPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, heyFull);
                        renderWhiteAlbumBodyPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, heyFull);
                        if (skin == PowersWhiteAlbum.YUKI && path2 != null && !pw.cracked) {
                            renderWhiteAlbumHeadPart(poseStack, bufferSource, 15728880, entity, xx, yy, zz,
                                    partialTicks, path+"_glowing", r, g, b, heyFull);
                            renderWhiteAlbumBodyPart(poseStack, bufferSource, 15728880, entity, xx, yy, zz,
                                    partialTicks, path+"_glowing", r, g, b, heyFull);
                        }
                        renderWhiteAlbumRightLegPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, heyFull);
                        renderWhiteAlbumLeftLegPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, heyFull);

                        if (getParentModel() instanceof PlayerModel<?> PM && ((IPlayerModel) PM).roundabout$getSlim()) {
                            renderWhiteAlbumSlimRightArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, heyFull);
                            renderWhiteAlbumSlimLeftArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, heyFull);
                        } else {
                            renderWhiteAlbumRightArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, heyFull);
                            renderWhiteAlbumLeftArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, heyFull);
                        }

                        if (entity instanceof Player player &&
                                ((IPlayerEntity)player).roundabout$GetPos2() == PlayerPosIndex.CHARGE_SHOT){
                            renderWhiteAlbumColdBlast(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b);
                        }

                        if (pw.hasSkatesActivated()) {
                            renderWhiteAlbumSkates(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, heyFull);
                        }

                        if (visage != null && visage.getItem() instanceof MaskItem MI) {
                            VisageData vd = MI.visageData.generateVisageData(entity);
                            if (vd.rendersBreast() ||
                                    vd.rendersPlayerBreastPart()) {
                                renderWhiteAlbumChestPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                        partialTicks, path, r, g, b, heyFull);
                            }
                        }
                        poseStack.popPose();
                    }
                }

                if (hasOasisOut || oasisTicks > 0){

                    if (user.roundabout$getStandPowers() instanceof PowersOasis po) {

                        String path = PowersOasis.getSkinString(oasisSkin);

                        poseStack.pushPose();
                        renderOasisHeadPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, fadeAmt);
                        renderOasisBodyPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, fadeAmt);

                        renderOasisRightLegPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, fadeAmt);
                        renderOasisLeftLegPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                partialTicks, path, r, g, b, fadeAmt);

                        if (getParentModel() instanceof PlayerModel<?> PM && ((IPlayerModel) PM).roundabout$getSlim()) {
                            renderOasisSlimRightArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, fadeAmt);
                            renderOasisSlimLeftArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, fadeAmt);
                        } else {
                            renderOasisRightArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, fadeAmt);
                            renderOasisLeftArmPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                    partialTicks, path, r, g, b, fadeAmt);
                        }

                        if (visage.getItem() instanceof MaskItem MI) {
                            VisageData vd = MI.visageData.generateVisageData(entity);
                            if (vd.rendersBreast() ||
                                    vd.rendersPlayerBreastPart()) {
                                renderOasisChestPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz,
                                        partialTicks, path, r, g, b, fadeAmt);
                            }
                        }
                        poseStack.popPose();
                    }
                }

                if (entity instanceof Player play) {
                    ClientUtil.pushPoseAndCooperate(poseStack, 46);
                    IPlayerEntity pl = ((IPlayerEntity) play);
                    byte pos2 = pl.roundabout$GetPos2();
                    if (pos2 == PlayerPosIndex.BARRAGE) {
                        renderBarrageArmsPart(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                    } else if (pos2 == PlayerPosIndex.BLOOD_SUCK){
                        renderHairVein(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                    } else if (pos2 == PlayerPosIndex.HAIR_EXTENSION || pos2 == PlayerPosIndex.HAIR_EXTENSION_2){
                        if (!isHurt){
                            r = pl.rdbt$getHairColorX();
                            g = pl.rdbt$getHairColorY();
                            b = pl.rdbt$getHairColorZ();

                            if (visage != null && !visage.isEmpty() && visage.getItem() instanceof MaskItem ME) {
                                VisageData vd = ME.visageData.generateVisageData(play);
                                if (vd != null && vd.isCharacterVisage()) {
                                    r = ((float) vd.getHairColor().getX()) / 255;
                                    g = ((float) vd.getHairColor().getY()) / 255;
                                    b = ((float) vd.getHairColor().getZ()) / 255;
                                }
                            }
                        }
                        renderVampireHairOne(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                        renderVampireHairTwo(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                        renderVampireHairFleshBud(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                    } else if (pos2 == PlayerPosIndex.HAIR_SPIKE || pos2 == PlayerPosIndex.HAIR_SPIKE_2){
                        if (!isHurt){
                            r = pl.rdbt$getHairColorX();
                            g = pl.rdbt$getHairColorY();
                            b = pl.rdbt$getHairColorZ();

                            if (visage != null && !visage.isEmpty() && visage.getItem() instanceof MaskItem ME) {
                                VisageData vd = ME.visageData.generateVisageData(play);
                                if (vd != null && vd.isCharacterVisage()) {
                                    r = ((float) vd.getHairColor().getX()) / 255;
                                    g = ((float) vd.getHairColor().getY()) / 255;
                                    b = ((float) vd.getHairColor().getZ()) / 255;
                                }
                            }
                        }

                        renderBodySpike(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                                r, g, b);
                    }
                    ClientUtil.popPoseAndCooperate(poseStack, 46);
                }


                r = isHurt ? 1.0F : 1.0F;
                g = isHurt ? 0.6F : 1.0F;
                b = isHurt ? 0.6F : 1.0F;

                if (ClientUtil.hasChangedArms(entity)) {

                    if (getParentModel() instanceof PlayerModel<?> pm) {
                        if(!((StandUser)entity).rdbt$hasRightHandGone()) {
                            pm.rightArm.visible = true;
                            pm.rightSleeve.visible = true;
                        }
                        if(!((StandUser)entity).rdbt$hasLeftHandGone()) {
                            pm.leftArm.visible = true;
                            pm.leftSleeve.visible = true;
                        }
                        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(ClientUtil.getChangedArmTexture(entity)));
                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.rightArm.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.rightSleeve.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);

                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.leftArm.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.leftSleeve.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);
                    }
                }


                if (ClientUtil.hasChangedLegs(entity)) {
                    if (getParentModel() instanceof PlayerModel<?> pm) {
                        pm.leftLeg.visible = true;
                        pm.leftPants.visible = true;
                        pm.rightPants.visible = true;
                        pm.rightLeg.visible = true;
                        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(ClientUtil.getChangedLegTexture(entity)));
                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.rightLeg.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.rightPants.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);
                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.leftLeg.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.leftPants.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);
                    }
                }
                if (ClientUtil.hasChangedBody(entity)) {
                    if (getParentModel() instanceof PlayerModel<?> pm) {
                        pm.body.visible = true;
                        pm.jacket.visible = true;
                        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(ClientUtil.getChangedBodyTexture(entity)));
                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.body.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.jacket.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);
                    }
                }
                if (ClientUtil.hasChangedHead(entity)) {
                    if (getParentModel() instanceof PlayerModel<?> pm) {
                        pm.head.visible = true;
                        pm.hat.visible = true;
                        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(ClientUtil.getChangedHeadTexture(entity)));
                        ClientUtil.pushPoseAndCooperate(poseStack, 46);
                        pm.head.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        pm.hat.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, r,
                                g, b, 1);
                        ClientUtil.popPoseAndCooperate(poseStack, 46);
                    }
                }


                //dibbo
                if (net.hydra.jojomod.client.models.layers.JJFPlayerArmsOverlay.shouldRender(ogEnt)) {
                    net.hydra.jojomod.client.models.layers.JJFPlayerArmsOverlay.render(
                            ogEnt, getParentModel(), poseStack, bufferSource, packedLight);
                }
                if (((StandUser)ogEnt).roundabout$getArmVanishTicks() > 0 ||
                        (((StandUser)ogEnt).roundabout$getStandPowers().hasHandsOut() && ClientUtil.inPowerInventory)){
                    renderKingCrimsonArms(poseStack, bufferSource, packedLight, (T) ogEnt, xx, yy, zz, partialTicks,
                            1,1,1);
                }

            }


            if (ClientUtil.rendersRipperEyes(entity)) {
                boolean isHurt = entity.hurtTime > 0;
                renderRipperEyes(poseStack, bufferSource, packedLight, entity, xx, yy, zz, partialTicks,
                        1, 1, 1);
            }

        }
    }

    public void renderRightLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                               float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().rightLeg.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,46);
            getParentModel().rightLeg.translateAndRotate(poseStack);
            ModStrayModels.RightLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,46);
        }
    }

    public void renderLeftLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                               float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().leftLeg.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,45);
            getParentModel().leftLeg.translateAndRotate(poseStack);
            ModStrayModels.LeftLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,45);
        }
    }
    public void renderRightArm(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                           float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().rightArm.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,27);
            getParentModel().rightArm.translateAndRotate(poseStack);
            ModStrayModels.RightArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,28);
        }
    }
    public void renderRightArmSlim(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                               float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().rightArm.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,29);
            getParentModel().rightArm.translateAndRotate(poseStack);
            ModStrayModels.RightArmSlim.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,29);
        }
    }
    public void renderLeftArm(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                               float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().leftArm.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,30);
            getParentModel().leftArm.translateAndRotate(poseStack);
            ModStrayModels.LeftArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,30);
        }
    }
    public void renderHead(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                              float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().head.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,30);
            getParentModel().head.translateAndRotate(poseStack);
            ModStrayModels.Head.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,30);
        }
    }
    public void renderLeftArmSlim(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                   float r, float g, float b, ResourceLocation RL, float xtrans, float ytrans, float ztrans, float alpha) {
        if (getParentModel().leftArm.visible) {
            ClientUtil.pushPoseAndCooperate(poseStack,31);
            getParentModel().leftArm.translateAndRotate(poseStack);
            ModStrayModels.LeftArmSlim.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, alpha, RL, xx, yy, zz, xtrans, ytrans, ztrans);
            ClientUtil.popPoseAndCooperate(poseStack,31);
        }
    }
    public void renderKingCrimsonArms(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                   float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,32);
        getParentModel().body.translateAndRotate(poseStack);
        poseStack.mulPose(Axis.XP.rotation(entity.getXRot() * Mth.DEG_TO_RAD));
        ModStrayModels.kingCrimsonArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, 1);
        ModStrayModels.killerQueenArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, 1);
        ModStrayModels.theWorldArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, 1);
        ModStrayModels.starPlatinumArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, 1);
        // ModStrayModels.silverChariotArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
        //         r, g, b, 1, 1);
        ClientUtil.popPoseAndCooperate(poseStack,32);
    }
    public void renderNormalBreast(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,32);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.ChestPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,32);
    }
    public void renderSmallBreast(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,33);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.SmallChestPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,33);
    }
    public void renderWhiteAlbumColdBlast(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                  float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,33);
        getParentModel().rightArm.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumCold.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,33);
    }
    public void renderBodySpike(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                  float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,33);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.bodySpikePart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,33);
    }
    public void renderHairVein(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,33);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.hairVeinPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,33);
    }
    public void renderPonytail(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,34);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.PonytailPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,34);
    }
    public void renderBackpack(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,34);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.BackpackPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,34);
    }
    public void renderMagentaCloth(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,34);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.magentaClothPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,34);
    }
    public void renderBigHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,35);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.BigHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,35);
    }
    public void renderKakyoinHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,35);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.KakyoinHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,35);
    }
    public void renderGyroHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.gyroHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderAnakissHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.anakissHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderBlackmorePonytail(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.blackmorePonytailPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderSchoolHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.SchoolHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }

    public void renderSteelBallsPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                     float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,42);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.steelBallsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,42);
    }
    public void renderSkirtPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                     float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,42);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.SkirtPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,42);
    }
    public void renderSkirtCrouchingPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,42);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.SkirtCrouchingPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,42);
    }
    public void renderYasuhoBreastPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                       float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.YasuhoBreastPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderDiegoHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.DiegoHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }

    public void renderKosakuHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.kosakuHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }

    public void renderCioccolataHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.cioccolataHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }

    public void renderDiego2Hat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.Diego2HatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderDoppioHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.DoppioHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderDaiyaEars(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.DaiyaEarsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderNorisukeHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.NorisukeHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderLaemBreasts(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.laemBreastsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderLaemHolsters(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack, 36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.laemHolstersPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack, 36);
    }
    public void renderJohnnyHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.JohnnyHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderRipperEyes(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        poseStack.translate(0,0,0.1);
        boolean yes = false;
        for (var i = 0; i < 80; i++) {
            ClientUtil.pushPoseAndCooperate(poseStack,36);
            if (yes) {
                poseStack.scale(1.01F, 1.01F, 1.01F);
            }
            ModStrayModels.ripperEyesPart.render(entity, partialTicks, poseStack, bufferSource, LightTexture.FULL_BRIGHT,
                    r, g, b, 0.8F);
            ClientUtil.popPoseAndCooperate(poseStack,36);
            poseStack.translate(0,0,-0.5);
            yes = !yes;
        }
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderSpeedwagonFoundationHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.SpeedwagonFoundationHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumBodyPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                          float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumBody.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumSkates(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                             float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumSkate.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumSkate.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumRightLegPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumRightLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumLeftLegPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                             float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumLeftLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumLeftArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                            float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftArm.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumLeftArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumSlimLeftArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                            float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftArm.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumSlimLeftArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumRightArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                            float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightArm.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumRightArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumSlimRightArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                                float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightArm.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumSlimRightArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumChestPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumChest.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderWhiteAlbumHeadPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                              float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.WhiteAlbumHead.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisBodyPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack, 36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.OasisBody.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack, 36);
    }
    public void renderOasisRightLegPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                             float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.OasisRightLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisLeftLegPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                            float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.OasisLeftLeg.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisLeftArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                            float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftArm.translateAndRotate(poseStack);
        ModStrayModels.OasisLeftArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisSlimLeftArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                                float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().leftArm.translateAndRotate(poseStack);
        ModStrayModels.OasisSlimLeftArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisRightArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                             float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightArm.translateAndRotate(poseStack);
        ModStrayModels.OasisRightArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisSlimRightArmPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                                 float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().rightArm.translateAndRotate(poseStack);
        ModStrayModels.OasisSlimRightArm.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisChestPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                          float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.OasisChest.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderOasisHeadPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b, float alpha) {

        ClientUtil.pushPoseAndCooperate(poseStack,36);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.OasisHead.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, alpha, path);
        ClientUtil.popPoseAndCooperate(poseStack,36);
    }
    public void renderBasicHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,37);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.BasicHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,37);
    }
    public void renderSheriffHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,37);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.sheriffHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,37);
    }

    public void renderSandmanHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.SandmanHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderDotHanHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.dotHanHair.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderSpikeyHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                               float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.SpikeyHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderLucyHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.LucyHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderVampireHairOne(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.VampireHairOne.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderVampireHairTwo(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                     float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.VampireHairTwo.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderVampireHairFleshBud(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                     float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,38);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.VampireHairFlesh.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,38);
    }
    public void renderAvdolHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,39);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.AvdolHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,39);
    }
    public void renderDaiyaFluff(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.DaiyaFluffPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderJosukeDecals(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.JosukeDecalsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderPolnareffDecals(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.polnareffDecalsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderRatTail(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.ratTailPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderRatRightLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.ratRightLegPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderRatLeftLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                  float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.ratLeftLegPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderDiegoRightLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                  float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.diegoRightLegPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderDiegoLeftLeg(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,40);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.diegoLeftLegPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,40);
    }
    public void renderRatHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,41);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.ratHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,41);
    }
    public void rendersTimHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,41);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.timHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,41);
    }
    public void rendersMagentaHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                              float r, float g, float b, boolean hideHat) {

        ClientUtil.pushPoseAndCooperate(poseStack,41);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.magentaHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path, hideHat);
        ClientUtil.popPoseAndCooperate(poseStack,41);
    }
    public void renderTasselHat(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                 float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,41);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.TasselHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,41);
    }
    public void renderLegCloakPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, String path,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,42);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.LegCloakPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path,-1*(Math.min(getParentModel().leftLeg.xRot,getParentModel().rightLeg.xRot)));

        ClientUtil.popPoseAndCooperate(poseStack,42);
    }
    public void renderRightHeelPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, ResourceLocation path,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,45);
        getParentModel().leftLeg.translateAndRotate(poseStack);
        ModStrayModels.LeftHeel.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);

        ClientUtil.popPoseAndCooperate(poseStack,45);
    }
    public void renderLeftHeelPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks, ResourceLocation path,
                                    float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,45);
        getParentModel().rightLeg.translateAndRotate(poseStack);
        ModStrayModels.RightHeel.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,45);
    }
    public void renderBarrageArmsPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                       float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,43);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.barrageArmsPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 0.8F);
        ClientUtil.popPoseAndCooperate(poseStack,43);
    }
    public void renderPlayerBreastPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                   float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,43);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.PlayerChestPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,43);
    }
    public void renderSmallPlayerBreastPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                       float r, float g, float b) {

        ClientUtil.pushPoseAndCooperate(poseStack,44);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.PlayerSmallChestPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1);
        ClientUtil.popPoseAndCooperate(poseStack,44);
    }
    public void renderBannerFlag(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                         ItemStack stack) {
        ClientUtil.pushPoseAndCooperate(poseStack,46);
        getParentModel().body.translateAndRotate(poseStack);
        // Move the banner attachment point upward

        // Move it forward relative to the player's facing direction
        poseStack.translate(0.0D, -0.2D, 0.0D);
        poseStack.translate(0.0D, 0.0D, -1.3D);


        // Tilt it forward
        poseStack.mulPose(Axis.XP.rotationDegrees(-66.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        float scale = 1;
        if (entity instanceof Player pl){
            float finish = ((IPlayerEntity)pl).rdbt$getFlagTicks()+(partialTicks%1);
            finish = Mth.clamp(finish,0,5) / 5F;
                scale = finish;
        }
        ModStrayModels.bannerFlag.roundabout$renderInSpot(stack,
                entity.position(),entity.level(),partialTicks, poseStack, bufferSource, packedLight,OverlayTexture.NO_OVERLAY,scale);
        ClientUtil.popPoseAndCooperate(poseStack,46);
    }
    public void renderJohngalliaHairPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,46);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.JohngalliaHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, "johngallia");
        ClientUtil.popPoseAndCooperate(poseStack,46);
    }
    public void  renderJohngalliaTiePart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,47);
        getParentModel().body.translateAndRotate(poseStack);
        ModStrayModels.JohngalliaTiePart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, "johngallia");
        ClientUtil.popPoseAndCooperate(poseStack,47);
    }
    public void  renderPolpoNose(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float xx, float yy, float zz, float partialTicks,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,50);
        getParentModel().head.translateAndRotate(poseStack);
        if(entity instanceof Player p && ((IFatePlayer)p).rdbt$getFatePowers() instanceof ZombieFate ZF && !ZF.isDisguised()){
            ModStrayModels.PolpoNosePart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, 1, "polpo_zombie");
        } else {
            ModStrayModels.PolpoNosePart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                    r, g, b, 1, "polpo");
        }
        ClientUtil.popPoseAndCooperate(poseStack,50);
    }

    public void  renderExtraHairPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity,
                                     float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,48);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.extraHairPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,48);
    }
    public void  renderExtraHairDecorationPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity,
                                     float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,49);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.extraHairDecorationPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,49);
    }
    public void  renderOyecomovaHatPart(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity,
                                     float xx, float yy, float zz, float partialTicks, String path,
                                         float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,49);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.oyecomovaHatPart.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, path);
        ClientUtil.popPoseAndCooperate(poseStack,49);
    }
    public void  renderGiornoHair(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity,
                                     float xx, float yy, float zz, float partialTicks, String path,
                                     float r, float g, float b) {
        ClientUtil.pushPoseAndCooperate(poseStack,48);
        getParentModel().head.translateAndRotate(poseStack);
        ModStrayModels.giornoHair.render(entity, partialTicks, poseStack, bufferSource, packedLight,
                r, g, b, 1, "giorno");
        ClientUtil.popPoseAndCooperate(poseStack,48);
    }
}
