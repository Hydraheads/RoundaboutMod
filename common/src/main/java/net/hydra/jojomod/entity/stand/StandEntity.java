package net.hydra.jojomod.entity.stand;

import net.hydra.jojomod.block.ZipperSpaceBlock;
import net.hydra.jojomod.block.ZipperSpaceBlockEntity;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.ILivingEntityAccess;
import net.hydra.jojomod.access.NoVibrationEntity;
import net.hydra.jojomod.access.IStickyFingersDismemberment;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.entity.KingCrimsonCloneEntity;
import net.hydra.jojomod.entity.objects.GrabbedMobSoul;
import net.hydra.jojomod.entity.projectile.IronBallEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersManhattanTransfer;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.UUID;

public abstract class StandEntity extends Mob implements NoVibrationEntity {
    /**The entity code for a stand. Not to be confused with StandPowers, which contain
     * the actual ability data of stands, this code exists more for the physical
     * entities.*/

    /**MaxFade and FADE_OUT control a stand become less and less transparent as it is
     * summoned. When a stand completely fades out, it despawns.*/
    public final int MaxFade = 8;

    /**Disable this for a stand with its own movement or positioning unless you want it to freeze in the air*/
    public boolean lockPos(){
        return true;
    }
    public float fadePercent =0F;
    protected static final EntityDataAccessor<Integer> FADE_PERCENT = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Byte> FADE_OUT = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.BYTE);
    protected static final EntityDataAccessor<Integer> MELT_LEVEL = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.INT);



    /**USER_ID is the mob id of the stand's user. Needs to be stored as an int,
     * because clients do not have access to UUIDS.*/
    protected static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.INT);


    /**The animation number playing on the entity. The number is technically arbitrary,
     * as this file defines what each value plays on a per stand basis and can be overridden.*/
    protected static final EntityDataAccessor<Byte> ANIMATION = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.BYTE);
    protected static final EntityDataAccessor<Byte> IDLE_ANIMATION = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.BYTE);

    /**When stands grab and throw items, for instance, they hold this*/
    protected static final EntityDataAccessor<ItemStack> HELD_ITEM = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.ITEM_STACK);
    protected static final EntityDataAccessor<Byte> SKIN = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.BYTE);

    //For Black Sabbath soul grab. Don't use it anywhere else.
    protected static final EntityDataAccessor<Integer> BS_GRABBED = SynchedEntityData.defineId(StandEntity.class,
            EntityDataSerializers.INT);

    public boolean canAcquireHeldItem = false;

    /**This rotation data is for the model rotating when you look certain directions,
     * punch, etc. As it is dynamically calculated, it has to be stored somewhere.*/
    public float bodyRotationX =0;
    public float bodyRotationY =0;
    public float headRotationX =0;
    public float headRotationY =0;
    public float standRotationX =0;
    public float standRotationY =0;
    public float standRotationZ =0;

    /**isDisplay could theoretically be data set on a stand to not be
     * faded out if it doesnt have a user. It is not
     * worked on much yet.*/
    private boolean isDisplay;

    /**Like UserID and FollowingID, but for the actual entity data.*/
    @Nullable
    public LivingEntity User;

    /**No sculker noises*/
    @Override
    public boolean getVibration(){
        return false;
    }

    @Override
    public boolean isAffectedByPotions() {
        return false;
    }

    /**Prevents stands from getting effects at all*/
    @Override
    public boolean canBeAffected(MobEffectInstance $$0){
        return false;
    }

    public void setUser(LivingEntity StandSet){
        this.User = StandSet;
        int standSetId = -1;
        if (StandSet != null){
            standSetId = StandSet.getId();
        }
        this.entityData.set(USER_ID, standSetId);

        this.setFollowing(StandSet);
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    @Override
    public boolean isInvisible() {
        if (getUser() instanceof IStickyFingersDismemberment zipperState
                && zipperState.roundabout$isInZipperDimension()) {
            return true;
        }
        if (PowerTypes.isExistentiallyElsewhere(getUser())) {
            if (!(this.level().isClientSide() && (ClientUtil.isPlayer(getUser())
            || !PowerTypes.isInADifferentExistence(getUser(),ClientUtil.getPlayer())))) {
                return true;
            }
        }
        return super.isInvisible();
    }
    public void setFollowing(LivingEntity StandSet){
    }

    public static final byte
            IDLE = 0,
            FIRST_PUNCH = 1,
            SECOND_PUNCH = 2,
            THIRD_PUNCH = 3,
            BLOCK = 10,
            BARRAGE_CHARGE = 11,
            BARRAGE = 12,
            BARRAGE_FINISHER = 13,
            HURT_BY_BARRAGE = 14,
            BROKEN_GUARD = 15,
            MINING_BARRAGE = 16,
            LEAP = 17,
            LEAP_END = 18,
            TIME_STOP = 30,
            TIME_STOP_RELEASE = 31,
            BLOCK_GRAB = 32,
            BLOCK_THROW = 33,
            ITEM_GRAB = 34,
            ITEM_THROW = 35,
            BLOCK_RETRACT = 36,
            ITEM_RETRACT = 37,
            ENTITY_GRAB = 38,
            KICK_BARRAGE_WINDUP = 42,
            KICK_BARRAGE_END = 43,
            IMPALE = 81,
            KICK_BARRAGE = 80,
            FINAL_ATTACK_WINDUP = 85,
            FINAL_ATTACK = 86,
            PHASE_GRAB = 87;

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState idleAnimationState2 = new AnimationState();
    public final AnimationState idleAnimationState3 = new AnimationState();
    public final AnimationState idleAnimationState4 = new AnimationState();
    public final AnimationState idleAnimationStarPlat1 = new AnimationState();
    public final AnimationState idleAnimationStarPlat2 = new AnimationState();
    public final AnimationState idleAnimationMagRed1 = new AnimationState();
    public final AnimationState idleAnimationMagRed2 = new AnimationState();
    public final AnimationState idleAnimationTheWorld1 = new AnimationState();
    public final AnimationState idleAnimationTheWorld2 = new AnimationState();
    public final AnimationState idleAnimationKillerQueen1 = new AnimationState();
    public final AnimationState idleAnimationKillerQueen2 = new AnimationState();
    public final AnimationState idleAnimationPurpleHaze1 = new AnimationState();
    public final AnimationState idleAnimationPurpleHaze2 = new AnimationState();
    public final AnimationState idleAnimationKingCrimson1 = new AnimationState();
    public final AnimationState idleAnimationKingCrimson2 = new AnimationState();
    public final AnimationState idleAnimationWhiteSnake1 = new AnimationState();
    public final AnimationState idleAnimationWhiteSnake2 = new AnimationState();
    public final AnimationState idleAnimationDiverDown1 = new AnimationState();
    public final AnimationState idleAnimationDiverDown2 = new AnimationState();
    public final AnimationState idleAnimationD4C1 = new AnimationState();
    public final AnimationState idleAnimationD4C2 = new AnimationState();
    public final AnimationState idleAnimationSoftAndWet1 = new AnimationState();
    public final AnimationState idleAnimationSoftAndWet2 = new AnimationState();
    public final AnimationState idleAnimationKneel = new AnimationState();
    public final AnimationState idleAnimationBrave = new AnimationState();
    public final AnimationState idleAnimationReborn = new AnimationState();
    public final AnimationState idleAnimationPatriot = new AnimationState();
    public final AnimationState idleAnimationRelaxed = new AnimationState();
    public final AnimationState idleAnimationCrazyDiamond1 = new AnimationState();
    public final AnimationState idleAnimationCrazyDiamond2 = new AnimationState();
    public final AnimationState idleAnimationGoldenExperience1 = new AnimationState();
    public final AnimationState idleAnimationGoldenExperience2 = new AnimationState();
    public final AnimationState idleAnimationStickyFingers1 = new AnimationState();
    public final AnimationState idleAnimationStickyFingers2 = new AnimationState();
    public final AnimationState punchState1 = new AnimationState();
    public final AnimationState punchState2 = new AnimationState();
    public final AnimationState punchState3 = new AnimationState();
    public final AnimationState blockAnimationState = new AnimationState();
    public final AnimationState blockLoinAnimationState = new AnimationState();
    public final AnimationState barrageChargeAnimationState = new AnimationState();
    public final AnimationState barrageAnimationState = new AnimationState();
    public final AnimationState miningBarrageAnimationState = new AnimationState();
    public final AnimationState barrageEndAnimationState = new AnimationState();
    public final AnimationState barrageHurtAnimationState = new AnimationState();
    public final AnimationState brokenBlockAnimationState = new AnimationState();
    public final AnimationState standLeapAnimationState = new AnimationState();
    public final AnimationState standLeapEndAnimationState = new AnimationState();
    public final AnimationState grabbedStandByBlackSabbath = new AnimationState();

    public boolean turned = false;
    /**Override this to define animations. Above are animation states defined.*/
    public void setupAnimationStates() {
        tryHardTimeEraseRendering();
            byte idle = getIdleAnimation();
            byte animation = getAnimation();

            if(this.getBsGrabbed() != 0 && !(this instanceof GrabbedMobSoul)){
                this.grabbedStandByBlackSabbath.startIfStopped(this.tickCount);
                if(this instanceof MagiciansRedEntity mr){
                    if (mr.emitsFlameCycle() && !isInWaterOrRain()){
                        mr.cycleFlames.startIfStopped(this.tickCount);
                        mr.hideFlames.stop();
                    } else {
                        mr.cycleFlames.stop();
                        mr.hideFlames.startIfStopped(this.tickCount);
                    }
                } else if (this instanceof KillerQueenEntity kq){
                    kq.hideBubble.startIfStopped(this.tickCount);
                }
                return;
            }
            if (idle == 1 && animation == IDLE) {
                this.idleAnimationState2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationState2.stop();
            }
            if (idle == 0 && animation == IDLE) {
                this.idleAnimationState.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationState.stop();
            }
            if (idle == 2 && animation == IDLE) {
                this.idleAnimationState3.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationState3.stop();
            }
            if (idle == 3 && animation == IDLE) {
                this.idleAnimationState4.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationState4.stop();
            }
            if (idle == 4 && animation == IDLE) {
                this.idleAnimationStarPlat1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationStarPlat1.stop();
            }
            if (idle == 5 && animation == IDLE) {
                this.idleAnimationStarPlat2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationStarPlat2.stop();
            }
            if (idle == 6 && animation == IDLE) {
                this.idleAnimationMagRed1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationMagRed1.stop();
            }
            if (idle == 7 && animation == IDLE) {
                this.idleAnimationMagRed2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationMagRed2.stop();
            }
            if (idle == 8 && animation == IDLE) {
                this.idleAnimationTheWorld1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationTheWorld1.stop();
            }
            if (idle == 9 && animation == IDLE) {
                this.idleAnimationTheWorld2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationTheWorld2.stop();
            }
            if (idle == 10 && animation == IDLE) {
                this.idleAnimationKillerQueen1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationKillerQueen1.stop();
            }
            if (idle == 11 && animation == IDLE) {
                this.idleAnimationKillerQueen2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationKillerQueen2.stop();
            }
            if (idle == 12 && animation == IDLE) {
                this.idleAnimationPurpleHaze1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationPurpleHaze1.stop();
            }
            if (idle == 13 && animation == IDLE) {
                this.idleAnimationPurpleHaze2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationPurpleHaze2.stop();
            }
            if (idle == 14 && animation == IDLE) {
                this.idleAnimationKingCrimson1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationKingCrimson1.stop();
            }
            if (idle == 15 && animation == IDLE) {
                this.idleAnimationKingCrimson2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationKingCrimson2.stop();
            }
            if (idle == 16 && animation == IDLE) {
                this.idleAnimationWhiteSnake1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationWhiteSnake1.stop();
            }
            if (idle == 17 && animation == IDLE) {
                this.idleAnimationWhiteSnake2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationWhiteSnake2.stop();
            }
            if (idle == 18 && animation == IDLE) {
                this.idleAnimationDiverDown1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationDiverDown1.stop();
            }
            if (idle == 19 && animation == IDLE) {
                this.idleAnimationDiverDown2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationDiverDown2.stop();
            }
            if (idle == 20 && animation == IDLE) {
                this.idleAnimationD4C1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationD4C1.stop();
            }
            if (idle == 21 && animation == IDLE) {
                this.idleAnimationD4C2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationD4C2.stop();
            }
            if (idle == 22 && animation == IDLE) {
                this.idleAnimationSoftAndWet1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationSoftAndWet1.stop();
            }
            if (idle == 23 && animation == IDLE) {
                this.idleAnimationSoftAndWet2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationSoftAndWet2.stop();
            }
            if (idle == 24 && animation == IDLE) {
                this.idleAnimationKneel.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationKneel.stop();
            }
            if (idle == 25 && animation == IDLE) {
                this.idleAnimationBrave.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationBrave.stop();
            }
            if (idle == 26 && animation == IDLE) {
                this.idleAnimationReborn.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationReborn.stop();
            }
            if (idle == 27 && animation == IDLE) {
                this.idleAnimationPatriot.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationPatriot.stop();
            }
            if (idle == 28 && animation == IDLE) {
                this.idleAnimationRelaxed.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationRelaxed.stop();
            }
            if (idle == 29 && animation == IDLE) {
                this.idleAnimationCrazyDiamond1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationCrazyDiamond1.stop();
            }
            if (idle == 30 && animation == IDLE) {
                this.idleAnimationCrazyDiamond2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationCrazyDiamond2.stop();
            }
            if (idle == 31 && animation == IDLE) {
                this.idleAnimationGoldenExperience1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationGoldenExperience1.stop();
            }
            if (idle == 32 && animation == IDLE) {
                this.idleAnimationGoldenExperience2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationGoldenExperience2.stop();
            }
            if (idle == 33 && animation == IDLE) {
                this.idleAnimationStickyFingers1.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationStickyFingers1.stop();
            }
            if (idle == 34 && animation == IDLE) {
                this.idleAnimationStickyFingers2.startIfStopped(this.tickCount);
            } else {
                this.idleAnimationStickyFingers2.stop();
            }


            if (animation == FIRST_PUNCH)
                this.punchState1.startIfStopped(this.tickCount);
            else
                this.punchState1.stop();

            if (animation == SECOND_PUNCH)
                this.punchState2.startIfStopped(this.tickCount);
            else
                this.punchState2.stop();

            if (animation == THIRD_PUNCH)
                this.punchState3.startIfStopped(this.tickCount);
            else
                this.punchState3.stop();

            if (animation == BLOCK)
                this.blockAnimationState.startIfStopped(this.tickCount);
            else
                this.blockAnimationState.stop();

            if (animation == BARRAGE_CHARGE)
              this.barrageChargeAnimationState.startIfStopped(this.tickCount);
            else
                this.barrageChargeAnimationState.stop();

            if (animation == BARRAGE)
                this.barrageAnimationState.startIfStopped(this.tickCount);
            else
                this.barrageAnimationState.stop();

            if (animation == BARRAGE_FINISHER)
                this.barrageEndAnimationState.startIfStopped(this.tickCount);
            else
                this.barrageEndAnimationState.stop();

            if (animation == HURT_BY_BARRAGE)
                this.barrageHurtAnimationState.startIfStopped(this.tickCount);
            else
                this.barrageHurtAnimationState.stop();

            if (animation == BROKEN_GUARD)
                this.brokenBlockAnimationState.startIfStopped(this.tickCount);
            else
                this.brokenBlockAnimationState.stop();

            if (animation == MINING_BARRAGE)
                this.miningBarrageAnimationState.startIfStopped(this.tickCount);
            else
                this.miningBarrageAnimationState.stop();

            if (animation == LEAP)
                this.standLeapAnimationState.startIfStopped(this.tickCount);
            else
                this.standLeapAnimationState.stop();

            if (animation == LEAP_END)
                this.standLeapEndAnimationState.startIfStopped(this.tickCount);
            else
                this.standLeapEndAnimationState.stop();

    }

    public boolean firstRenderFrame = true;

    public boolean forceVisible = false;

    ///  if the stand should be hurt without transfering damage to the user (can use this so someone can kill your stand but not yourself)
        public boolean canStandBeHurt() {return false;}

    public final void setAnimation(byte animation) {
        this.entityData.set(ANIMATION, animation);
    }

    public final void setIdleAnimation(byte animation) {
        this.entityData.set(IDLE_ANIMATION, animation);
    }

    public final void setSkin(byte skin) {
        this.entityData.set(SKIN, skin);
    }

    /// if it is able to be grabed by star platinum and the world mob grab
    public boolean canBeGrabed() {return false;}

    public boolean dismountOnHit(){
        return true;
    }

    public boolean canRestrainWhileMounted(){
        return true;
    }

    public final void setHeldItem(ItemStack stack) {
        this.entityData.set(HELD_ITEM, stack);
    }

    public byte getMaxFade() {
        return MaxFade;
    }

    public final void setFadeOut(Byte FadeOut) {
        this.entityData.set(FADE_OUT, FadeOut);
    } //sets leaning direction
    public int getFadeOut() {
        return this.entityData.get(FADE_OUT);
    }

    //For Black Sabbath soul grab. Don't use it anywhere else.
    public final void setBsGrabbed(Integer grabbed) {
        this.entityData.set(BS_GRABBED, grabbed);
    }
    public int getBsGrabbed() {
        return this.entityData.get(BS_GRABBED);
    }

    public final void setMeltLevel(int FadeOut) {
        this.entityData.set(MELT_LEVEL, FadeOut);
    } //sets leaning direction
    public int getMeltLevel() {
        return this.entityData.get(MELT_LEVEL);
    }

    public final void setFadePercent(Integer FadeOut) {
        this.entityData.set(FADE_PERCENT, FadeOut);
    } //sets leaning direction
    public int getFadePercent() {
        return this.entityData.get(FADE_PERCENT);
    }


    public boolean fireImmune() {
        return true;
    }

    public final byte getAnimation() {
        return this.entityData.get(ANIMATION);
    }

    public final byte getIdleAnimation() {
        return this.entityData.get(IDLE_ANIMATION);
    }

    public final ItemStack getHeldItem() {
        return this.entityData.get(HELD_ITEM);
    }

    public final byte getSkin() {
        return this.entityData.get(SKIN);
    }

    public final boolean getNeedsUser() {
        return true;
    }

    public float getBodyRotationX() {
        return this.bodyRotationX;
    }
    public float getBodyRotationY() {
        return this.bodyRotationY;
    }

    public void setBodyRotationX(float bodRot) {
        this.bodyRotationX = bodRot;
    }
    public void setBodyRotationY(float bodRot) {
        this.bodyRotationY = bodRot;
    }
    public float getHeadRotationX() {
        return this.headRotationX;
    }
    public float getHeadRotationY() {
        return this.headRotationY;
    }

    public void setHeadRotationX(float bodRot) {
        this.headRotationX = bodRot;
    }
    public void setHeadRotationY(float bodRot) {
        this.headRotationY = bodRot;
    }
    public float getStandRotationX() {
        return this.standRotationX;
    }
    public float getStandRotationY() {
        return this.standRotationY;
    }
    public float getStandRotationZ() {
        return this.standRotationZ;
    }

    public void setStandRotationX(float bodRot) {
        this.standRotationX = bodRot;
    }
    public void setStandRotationY(float bodRot) {
        this.standRotationY = bodRot;
    }
    public void setStandRotationZ(float bodRot) {
        this.standRotationZ = bodRot;
    }

    public Vec3 getBonusOffset() {
        return Vec3.ZERO;
    }

    public void playerSetProperties(Player PE) {
    }


    /**
     * These functions tell the game if the stand's user is Swimming, Crawling, or Elytra Flying.
     * Currently used for idle animation variants.
     *
     */
    @Override
    public boolean isSwimming() {
        if (this.getUser() != null) {
            return this.getUser().isSwimming();
        } else {
            return false;
        }
    }

    @Override
    public boolean isVisuallyCrawling() {
        if (this.getUser() != null) {
            return this.getUser().isVisuallyCrawling();
        } else {
            return false;
        }
    }

    @Override
    public boolean isFallFlying() {
        if (this.getUser() != null) {
            return (this.getUser()).isFallFlying();
        } else {
            return false;
        }
    }

    public boolean getDisplay() {
        return this.isDisplay;
    }

    public void setDisplay(boolean display) {
        this.isDisplay = display;
    }


    /**
     * Controls the visibility of stands, specifically their fading in or out when summoned.
     * Potentially can be used to make stand blink on the verge of death?
     *
     * see StandRenderer#getStandOpacity
     * <p>
     * When a stand hits negative opacity, it automatically despawns
     * @see #TickDown
     */
    public void incFadeOut(byte inc) {
        this.setFadeOut((byte) (this.getFadeOut()+inc));
    }

    /**
     * These are not components as they are simpler variables to store/load than entities.
     * It would be nice if move forward were to be less packet intensive.
     */
    @Override
    protected void defineSynchedData() {
        if (!this.entityData.hasItem(FADE_OUT)) {
            super.defineSynchedData();
            this.entityData.define(FADE_OUT, (byte) 0);
            this.entityData.define(FADE_PERCENT, 100);
            this.entityData.define(USER_ID, -1);
            this.entityData.define(ANIMATION, (byte) 0);
            this.entityData.define(IDLE_ANIMATION, (byte) 0);
            this.entityData.define(HELD_ITEM, ItemStack.EMPTY);
            this.entityData.define(SKIN, (byte) 0);
            this.entityData.define(MELT_LEVEL, 0);
            this.entityData.define(BS_GRABBED, 0);
        }
    }


    /**
     * Initialize Stands
     */
    protected StandEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
        //FadeOut = 10;
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }


    public boolean hasUser() {
        return this.getUser() != null;
    } //returns IF stand has a master


    public StandUser getUserData(LivingEntity User) {
        return ((StandUser) User);
    }


    /**
     * Sets stand User, the mob who "owns" the stand
     */
    public void setMaster(LivingEntity Master) {
        this.setUser(Master);
    }

    /**
     * Sets stand User, the mob who "owns" the stand
     */
    public LivingEntity getUser() {
        if (this.level().isClientSide){
            return (LivingEntity) this.level().getEntity(this.entityData.get(USER_ID));
        } else {
            return this.User;
        }
    }


    public boolean canBeSeenAsEnemy() {
        return false;
    }

    public UUID validationUUID = null;
    public void validateUUID(){
        if (!this.level().isClientSide) {
            if (this.getUser() != null && this.getUser() instanceof Player PE) {
                if (validationUUID == null) {
                    validationUUID = PE.getUUID();
                } else {
                    Player ZE = this.level().getPlayerByUUID(validationUUID);
                    if (ZE != null){
                        if (!ZE.is(PE) || ZE.getId() != PE.getId()){
                            this.discard();
                        }
                    }
                }
            }
        }
    }

    /**
     * When this is called, sets the User's owned stand to this one. Both the Stand and the User store
     * each other, and this is for setting the User's storage.
     *
     * @see net.hydra.jojomod.event.powers.StandUser#roundabout$setStand
     */
    public boolean startStandRiding(LivingEntity entity, boolean force) {
        ((StandUser) entity).roundabout$setStand(this);
        return true;
    }


    public boolean redirectKnockbackToUser(){
        return false;
    }

    /** Stand does not take damage under normal circumstances.*/
    public boolean hurt(DamageSource source, float amount) {
        if(canStandBeHurt()) {
           return super.hurt(source, amount);
        } else {
            if (this.getUser() != null && MainUtil.isStandDamage(source)) {
                    return this.getUser().hurt(source, amount);
            }

            if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)) {
                discard();
                return false;
            }
        }

        return false;
    }

    public float blackSabbathGrabOffset(){
       return 1.5f;
    }

    @Override
    public boolean isInvulnerable() {
        return false;
    }
    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }
    @Override
    public boolean isAttackable() {
        return false;
    }
    @Override
    public boolean skipAttackInteraction(Entity $$0) {
        return true;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean canCollideWith(Entity $$0) {
        return false;
    }

    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    public boolean hasNoPhysics(){
        return !isRemoteControlled();
    }

    @Override
    public void push(Entity $$0) {
        if(this instanceof BlackSabbathEntity bs && (bs.getStrafing() || bs.getGrabbing() != 0) && !bs.getUnrender()){
            super.push($$0);
        }
    }

    @Override
    protected void pushEntities() {
        if(this instanceof BlackSabbathEntity bs && (bs.getStrafing() || bs.getGrabbing() != 0) && !bs.getUnrender()){
            super.pushEntities();
        }
    }
    @Override
    public void doPush(Entity $$0) {
        if(this instanceof BlackSabbathEntity bs && (bs.getStrafing() || bs.getGrabbing() != 0) && !bs.getUnrender()){
            super.doPush($$0);
        }
    }

    public void forceTick(){

    }
    /** This happens every tick. Basic stand movement/fade code, also see vex code for turning on noclip.*/
    @Override
    public void tick() {
        validateUUID();
        this.noPhysics = hasNoPhysics();
        super.tick();

            if (this.level().isClientSide()){
                setupAnimationStates();
            } else {
                if (getUser() != null && getUser().hasEffect(ModEffects.STAND_MELTING)){
                    MobEffectInstance mei = getUser().getEffect(ModEffects.STAND_MELTING);
                    if (mei != null){
                        setMeltLevel(mei.getAmplifier()+1);
                    }
                } else {
                    setMeltLevel(0);
                }
            }

            if ((this.isAlive() && !this.dead || forceVisible) && !forceDespawnSet){
                if (this.getNeedsUser() && !this.forceVisible) {
                    LivingEntity userEntity = this.getUser();
                    if (userEntity != null && !userEntity.isRemoved()) {
                        StandUser user = this.getUserData(userEntity);
                        boolean userActive = PowerTypes.hasStandActive(userEntity);
                        LivingEntity thisStand = user.roundabout$getStand();
                        if (isValid(userActive,thisStand, userEntity)) {

                            //Make it fade in
                            if (this.getFadeOut() < MaxFade) {
                                if (!this.level().isClientSide()) {
                                    this.incFadeOut((byte) 1);
                                }
                            }

                            if (!this.level().isClientSide() && (((StandUser)this.getUser()).roundabout$getStandDisc().isEmpty() ||
                            ((StandUser)this.getUser()).roundabout$getStandDisc().is(ModItems.STAND_DISC))){
                                if(!(this instanceof GrabbedMobSoul)) {
                                    this.discard();
                                }
                            }
                        } else {
                            handleTickDownIfDupe(thisStand);
                        }
                    } else {
                        if(getBsGrabbed() == 0) {
                            TickDown();
                        }
                    }
                } else {
                    if (!this.getNeedsUser()){
                        if (this.getFadeOut() < MaxFade) {
                            if (!this.level().isClientSide()) {
                                this.incFadeOut((byte) 1);
                            }
                        }
                    } else {
                        this.setFadeOut(this.getMaxFade());
                    }
                }
            } else {
                TickDown();
            }
        //this.noClip = false;
        this.setNoGravity(!standHasGravity());
        // Most stands have no physics and can pass through the passage without
        // triggering block collision callbacks. Enforce the rule every server tick.
        if (!this.level().isClientSide()) {
            ejectFromZipperPassage();
        }
    } // Happens every tick

    private void ejectFromZipperPassage() {
        AABB bounds = this.getBoundingBox().inflate(0.05D);
        BlockPos min = BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ);
        BlockPos max = BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (!(this.level().getBlockState(pos).getBlock() instanceof ZipperSpaceBlock)
                    || !(this.level().getBlockEntity(pos) instanceof ZipperSpaceBlockEntity space)) {
                continue;
            }

            Direction face = space.getEntranceFace();
            BlockPos mouth = pos;
            for (int i = 0; i < 8
                    && this.level().getBlockState(mouth).getBlock() instanceof ZipperSpaceBlock; i++) {
                mouth = mouth.relative(face);
            }
            double x = mouth.getX() + 0.5D + face.getStepX() * (this.getBbWidth() * 0.5D + 0.15D);
            double y = face == Direction.UP ? mouth.getY()
                    : face == Direction.DOWN ? mouth.getY() - this.getBbHeight() : mouth.getY();
            double z = mouth.getZ() + 0.5D + face.getStepZ() * (this.getBbWidth() * 0.5D + 0.15D);
            this.teleportTo(x, y, z);
            this.setDeltaMovement(Vec3.ZERO);
            this.hurtMarked = true;
            return;
        }
    }


    public boolean standHasGravity(){
        return false;
    }


    public boolean validatePowers(LivingEntity user){
        return (((StandUser)user).roundabout$getStandPowers() instanceof StandPowers);
    }

    public boolean needsActive(){
        return true;
    }
    public boolean isValid(boolean userActive, LivingEntity thisStand, LivingEntity userEntity){
        return (userEntity.isAlive() && !userEntity.isRemoved() && (!needsActive() || userActive) && (thisStand != null && thisStand.is(this))) || this.getBsGrabbed() != 0;
    }
    public void handleTickDownIfDupe(LivingEntity thisStand){

        if (thisStand != null && !thisStand.is(this) && thisStand instanceof StandEntity SE &&
                SE.getFadeOut() >= 1 && this.getFadeOut() > 1){
            this.setFadeOut((byte) 1);
            TickDown();
        }
        TickDown();
    }

    public boolean forceDespawnSet = false;
    public void forceDespawn(boolean despawn){
        forceDespawnSet = despawn;
    }

    /** Makes the stand fade out every tick, eventually despawning.*/
    public void TickDown(){
        var currFade = this.getFadeOut();
        if (!this.level().isClientSide()) {
            if (currFade >= 0) {
                MainUtil.ejectInFront(this);
                this.incFadeOut((byte) -1);
                if (!this.getHeldItem().isEmpty()) {
                    if (this.canAcquireHeldItem) {
                        double $$3 = this.getEyeY() - 0.3F;
                        ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), $$3, this.getZ(), this.getHeldItem());
                        $$4.setPickUpDelay(40);
                        $$4.setThrower(this.getUUID());
                        this.level().addFreshEntity($$4);
                        this.setHeldItem(ItemStack.EMPTY);
                    }
                }
                else if(this instanceof ManhattanTransferEntity ME){
                    if (ME.getUser() != null && ME.getUserData(ME.getUser()).roundabout$getStandPowers() instanceof PowersManhattanTransfer PM) {
                        if (ME.hasItem) {
                            if(ME.distanceTo(ME.getUser()) > 16) {
                                for (int i = 1; i < 2; i++) {
                                    ME.getUser().level().playSound(null, ME.getUser().blockPosition(), ModSounds.BULLET_RICOCHET_EVENT, SoundSource.PLAYERS, 1.0F, (ME.random.nextFloat() * 0.2F + 0.7F));
                                }
                            }
                        }
                    }
                    ME.shootHattan();
                    ME.hasItem = false;
                    ME.setHeldItemManhattan(ItemStack.EMPTY);
                }else if (this instanceof BlackSabbathEntity BE){
                    BE.killSoul();
                }
            }
            if (currFade < 0) {
                if (!this.getPassengers().isEmpty()){
                    this.ejectPassengers();
                }
                this.discard();
            }
        }
    }


    /**Stands like harvest and survivor do not qualify as a "singular entity", so they will not despawn off
     * of conditions like pressing the summoning key again */
    public boolean isASingularEntity(){
        return true;
    }

    @Override
    @javax.annotation.Nullable
    public Entity changeDimension(ServerLevel $$0) {
        if (this.level() instanceof ServerLevel && !this.isRemoved()) {

            ejectPassengers();
            if (!this.getHeldItem().isEmpty()) {
                if (this.canAcquireHeldItem) {
                    double $$3 = this.getEyeY() - 0.3F;
                    ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), $$3, this.getZ(), this.getHeldItem().copy());
                    $$4.setPickUpDelay(40);
                    $$4.setThrower(this.getUUID());
                    this.level().addFreshEntity($$4);
                    this.setHeldItem(ItemStack.EMPTY);
                    discard();
                    return null;
                }
            } else if (this instanceof FollowingStandEntity){
                discard();
                return null;
            } else if(this instanceof ManhattanTransferEntity ME){
                if(!ME.getHeldItemManhattan().isEmpty()){
                    if (this.canAcquireHeldItem) {
                        double $$3 = this.getEyeY() - 0.3F;
                        ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), $$3, this.getZ(), ME.getHeldItemManhattan().copy());
                        $$4.setPickUpDelay(40);
                        $$4.setThrower(this.getUUID());
                        this.level().addFreshEntity($$4);
                        ME.setHeldItemManhattan(ItemStack.EMPTY);
                    } else if (ME.getHeldItemManhattan().is(Items.IRON_INGOT)){
                        double $$3 = this.getEyeY() - 0.3F;
                        IronBallEntity $$7 = new IronBallEntity(ME.level(), ME, ME.getHeldItemManhattan());
                        $$7.shootFromRotation(ME, ME.getXRot(), ME.getYRot(), -3.0F, 0.025F, 0.0F);
                        $$7.setPos(ME.position());
                        $$7.setOwner(ME.getUser());
                        ME.level().addFreshEntity($$7);
                    }
                }
            } else if (this instanceof BlackSabbathEntity BE){
                BE.killSoul();
            }
            discard();
        }
        return null;
    }

    @Override
    public void remove(Entity.RemovalReason $$0) {
        MainUtil.ejectInFront(this);
        if (!this.getHeldItem().isEmpty()) {
            if (this.canAcquireHeldItem) {

                    double $$3 = this.getEyeY() - 0.3F;
                    ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), $$3, this.getZ(), this.getHeldItem().copy());
                    $$4.setPickUpDelay(40);
                    $$4.setThrower(this.getUUID());
                    this.level().addFreshEntity($$4);
                    this.setHeldItem(ItemStack.EMPTY);
            }
        }
        else if(this instanceof ManhattanTransferEntity ME){
            if(!ME.getHeldItemManhattan().isEmpty()){
                if(this.canAcquireHeldItem) {
                    double $$3 = this.getEyeY() - 0.3F;
                    ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), $$3, this.getZ(), ME.getHeldItemManhattan().copy());
                    $$4.setPickUpDelay(40);
                    $$4.setThrower(this.getUUID());
                    this.level().addFreshEntity($$4);
                    ME.setHeldItemManhattan(ItemStack.EMPTY);
                } else if (ME.getHeldItemManhattan().is(Items.IRON_INGOT)){
                    double $$3 = this.getEyeY() - 0.3F;
                    IronBallEntity $$7 = new IronBallEntity(ME.level(), ME, ME.getHeldItemManhattan());
                    $$7.setPos(ME.position());
                    $$7.shootFromRotation(ME, ME.getXRot(), ME.getYRot(), -3.0F, 0.025F, 0.0F);
                    $$7.setOwner(ME.getUser());
                    ME.level().addFreshEntity($$7);
                }
            }
        }
        super.remove($$0);
    }

    @Override
    public boolean isNoGravity() {
        return getBsGrabbed() != 0;
    }

    public boolean canBeHitByStands(){
        return true;
    }
    public boolean isRemoteControlled(){
        Entity ent = this.getUser();
        if (ent != null) {
            if (ent instanceof Player PE) {
                StandUser user = ((StandUser) PE);
                StandPowers powers = user.roundabout$getStandPowers();
                if (powers.isPiloting()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double $$0) {
        return false;
    }

    @Override
    public boolean causeFallDamage(float $$0, float $$1, DamageSource $$2) {
        return false;
    }
    @Override
    protected void playBlockFallSound() {
    }
    @Override
    protected void checkFallDamage(double $$0, boolean $$1, BlockState $$2, BlockPos $$3) {
    }
    @Override
    public void addAdditionalSaveData(CompoundTag $$0){
            $$0.putBoolean("roundabout.AcquireHeldItem",this.canAcquireHeldItem);
            CompoundTag compoundtag = new CompoundTag();
            $$0.put("roundabout.HeldItem",this.getHeldItem().save(compoundtag));
        super.addAdditionalSaveData($$0);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0){
        this.canAcquireHeldItem = $$0.getBoolean("roundabout.AcquireHeldItem");
        CompoundTag compoundtag = $$0.getCompound("roundabout.HeldItem");
        ItemStack itemstack = ItemStack.of(compoundtag);
        this.setHeldItem(itemstack);
        super.readAdditionalSaveData($$0);
    }

    public boolean isTechnicallyInWall() {
        float $$0 = this.getDimensions(this.getPose()).width * 0.8F;
        AABB $$1 = AABB.ofSize(this.getEyePosition(), (double)$$0, 1.0E-6, (double)$$0);
        return BlockPos.betweenClosedStream($$1)
                .anyMatch(
                        $$1x -> {
                            BlockState $$2 = this.level().getBlockState($$1x);
                            return !$$2.isAir()
                                    && $$2.isSuffocating(this.level(), $$1x)
                                    && Shapes.joinIsNotEmpty(
                                    $$2.getCollisionShape(this.level(), $$1x).move((double)$$1x.getX(), (double)$$1x.getY(), (double)$$1x.getZ()),
                                    Shapes.create($$1),
                                    BooleanOp.AND
                            );
                        }
                );
    }
    public boolean isTechnicallyInImpassableWall() {
        float $$0 = this.getDimensions(this.getPose()).width * 0.8F;
        AABB $$1 = AABB.ofSize(this.getEyePosition(), (double)$$0, 1.0E-6, (double)$$0);
        return BlockPos.betweenClosedStream($$1)
                .anyMatch(
                        $$1x -> {
                            BlockState $$2 = this.level().getBlockState($$1x);
                            return !$$2.isAir() && !($$2.getBlock() instanceof IronBarsBlock) &&
                            !($$2.getBlock() instanceof FenceBlock) &&
                            !($$2.getBlock() instanceof FenceGateBlock) &&
                                    !($$2.getBlock() instanceof SlabBlock) &&
                                    !($$2.getBlock() instanceof AnvilBlock) &&
                                    !($$2.getBlock() instanceof BellBlock) &&
                                    !($$2.getBlock() instanceof RodBlock)
                                    && $$2.isSuffocating(this.level(), $$1x)
                                    && Shapes.joinIsNotEmpty(
                                    $$2.getCollisionShape(this.level(), $$1x).move((double)$$1x.getX(), (double)$$1x.getY(), (double)$$1x.getZ()),
                                    Shapes.create($$1),
                                    BooleanOp.AND
                            );
                        }
                );
    }

    public boolean forceVisualRotation(){
        return false;
    }

    public boolean ignoreTridentSpin(){
        return true;
    }

    /** Uses rotation to grab a point in front of an entity, with DR being an optional pitch offset*/
    public Vec3 FrontVectors(Entity standUser, double dr, float distance) {

        Vec3 vec3d = new Vec3(standUser.getX(),standUser.getY(),standUser.getZ());
        Vec3 vec3d2 = DamageHandler.getRotationVector(standUser.getXRot(), (float) (standUser.getYRot()+dr));
        return vec3d.add(vec3d2.x * distance, vec3d2.y * distance, vec3d2.z * distance);
    }

    /**Ensures that no matter where the stand is passively configured to rest, an appropriate yaw
     * position is returned. Useful for stand rotation in attack animations*/
    public double getPunchYaw(double Yaw, double multi){
        if (Yaw < 90){return Yaw*multi;}
        else if (Yaw <= 180){return (180-Yaw)*multi;}
        else if (Yaw <= 270){return -((Yaw-180)*multi);}
        else{return -((360-Yaw)*multi);}
    }

    /** Builds Minecraft entity attributes like speed and health.
     * Admittedly, I think these numbers are arbitrary given how stands work.
     * The most notable thing about a stand is its hitbox size but that's factored in */
    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
                0.2F).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    public boolean startRiding(Entity $$0) {
        if (!($$0 instanceof Boat) && !($$0 instanceof Minecart)){
            return this.startRiding($$0, $$0 instanceof StandEntity && canBeGrabed());
        }
        return false;
    }

    public float getLookYaw(double maxDistance){
        Vec3 pointVec = DamageHandler.getRayPoint(this.getUser(), maxDistance);
        if (pointVec != null) {
            double d = pointVec.x - this.getX();
            double e = pointVec.y - this.getY();
            double f = pointVec.z - this.getZ();
            double g = Math.sqrt(d * d + f * f);
            return (Mth.wrapDegrees((float) ((Mth.atan2(e, g) * 57.2957763671875))));
        } else {
            return 0;
        }
    }

    //For people with nasa space shuttle eyes complaining about perfect rotations on stands on time erase
    public void tryHardTimeEraseRendering(){

    }

    public boolean standCanShowName() {
        return false;
    }

    public boolean shouldShowName() {
        if (!standCanShowName() || ClientUtil.isPlayer(getUser()) || MainUtil.getEntityIsTrulyInvisible(this)
                || !(ClientUtil.getPlayer() != null && ClientUtil.getPlayer().hasLineOfSight(this))
        ) {
            return super.shouldShowName();
        }

        return ConfigManager.getClientConfig().generalSettings.standShowName;
    }
}
