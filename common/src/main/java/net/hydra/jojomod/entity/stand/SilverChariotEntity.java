package net.hydra.jojomod.entity.stand;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.client.SilverChariotAfterimageState;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.SilverChariotMountEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersManhattanTransfer;
import net.hydra.jojomod.stand.powers.PowersSilverChariot;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.*;

public class SilverChariotEntity extends FollowingStandEntity {
    public static final float eWidth = 0.6F;
    public static final float eHeight = 1.8F;

    public SilverChariotEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
    }

    public static final byte
            PART_3 = 1,
            PART_3_GREY = 2,
            PART_3_MANGA = 3,
            PART_5 = 4,
            AQUA = 5,
            AZURE = 6,
            BLUE = 7,
            CRYSTAL = 8,
            END_OF_THE_WORLD = 9,
            GENESIS_OF_THE_UNIVERSE = 10,
            JOJONIUM_A = 11,
            JOJONIUM_B = 12,
            JOJONIUM_C = 13,
            NIGHTMARE = 14,
            ORANGE = 15,
            PASSIONE = 16,
            PURPLE = 17,
            SANDY = 18,
            TURQUOISE = 19,
            YELLOW = 20,
            A_GO_GO = 21,
            ARCADE_A = 22,
            ARCADE_B = 23,
            ARCADE_C = 24,
            ARCADE_D = 25,
            ARCADE_E = 26,
            BLACK_A = 27,
            BLACK_B = 28,
            BLACK_C = 29,
            BLACK_D = 30,
            BLACK_E = 31,
            EOH_A = 32,
            EOH_B = 33,
            EOH_C = 34,
            EOH_D = 35,
            GIOGIO = 36,
            HFTF = 37,
            JOJOS_VENTURE = 38,
            SFC = 39,
            SUSHIRO_TAPESTRY = 40,
            PHARAOH = 41,
            ANUBIS_CHARIOT = 42;

    public boolean isPart5Skin() {
        byte skin = this.getSkin();
        return skin == PART_5 || skin == GIOGIO;
    }

    public static boolean isPart5Skin(byte skin) {
        return skin == PART_5 || skin == GIOGIO;
    }

    public boolean isRightHanded() {
        byte skin = this.getSkin();
        byte idle = this.getIdleAnimation();
        return !isPart5Skin(skin) && idle % 3 != 2;
    }

    private static final EntityDataAccessor<Boolean> IS_CARRYING_USER = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BOOLEAN
    );

    public void setIsCarryingUser(boolean isCarryingUser) {
        if (this.entityData.hasItem(IS_CARRYING_USER)) {
            this.entityData.set(IS_CARRYING_USER, isCarryingUser);
        }
    }

    public boolean getIsCarryingUser() {
        if (this.entityData.hasItem(IS_CARRYING_USER)) {
            return this.entityData.get(IS_CARRYING_USER);
        }
        return false;
    }

    private static final EntityDataAccessor<Byte> REMOTE_MODE = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BYTE
    );

    public static final byte
            REMOTE_MODE_NONE = 0,
            REMOTE_MODE_SELF_CARRY = 1,
            REMOTE_MODE_CONTROL = 2;

    public void setControlMode(boolean active) {
        if (active) setRemoteMode(REMOTE_MODE_CONTROL);
        else if (entityData.get(REMOTE_MODE) == REMOTE_MODE_CONTROL) setRemoteMode(REMOTE_MODE_NONE);
    }

    public void setSelfCarryMode(boolean active) {
        if (active) {
            setRemoteMode(REMOTE_MODE_SELF_CARRY);
            this.noGravityCarryTicks = 0;
        } else if (entityData.get(REMOTE_MODE) == REMOTE_MODE_SELF_CARRY) setRemoteMode(REMOTE_MODE_NONE);
    }

    private void setRemoteMode(byte remoteMode) {
        if (entityData.get(REMOTE_MODE) ==  remoteMode) {
            return;
        }
        entityData.set(REMOTE_MODE, remoteMode);
    }

    public boolean isControlModeActive() {
        return entityData.get(REMOTE_MODE) == REMOTE_MODE_CONTROL;
    }

    public boolean isSelfCarryModeActive() {
        return entityData.get(REMOTE_MODE) == REMOTE_MODE_SELF_CARRY;
    }

    private static final EntityDataAccessor<Boolean> IS_ARMOURED = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BOOLEAN
    );
    private static final EntityDataAccessor<Boolean> HAS_RAPIER = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BOOLEAN
    );

    public void setHasRapier(boolean hasRapier) {
        if (this.entityData.hasItem(HAS_RAPIER)) {
            this.entityData.set(HAS_RAPIER, hasRapier);
        }
    }

    public boolean getHasRapier() {
        if (this.entityData.hasItem(HAS_RAPIER)) {
            return this.entityData.get(HAS_RAPIER);
        }
        return true;
    }

    private static final EntityDataAccessor<Boolean> IS_DUAL_WIELDING = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BOOLEAN
    );

    public static final byte
            RIGHT_HAND = 1,
            LEFT_HAND = 2,
            DUAL_WIELD = 3;

    private static final EntityDataAccessor<Byte> ACTIVE_HAND = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.BYTE
    );

    public void setActiveHand(byte handValue) {
        if (this.entityData.hasItem(ACTIVE_HAND)) {
            this.entityData.set(ACTIVE_HAND, handValue);
        }
    }

    public byte getActiveHand() {
        if (this.entityData.hasItem(ACTIVE_HAND)) {
            return this.entityData.get(ACTIVE_HAND);
        }
        return RIGHT_HAND;
    }

    public void setArmoured(boolean armoured) {
        if (this.entityData.hasItem(IS_ARMOURED)) {
            this.entityData.set(IS_ARMOURED, armoured);
        }
    }

    public boolean getArmoured() {
        if (this.entityData.hasItem(IS_ARMOURED)) {
            return this.entityData.get(IS_ARMOURED);
        }
        return true;
    }

    private boolean armoured;
    private boolean isCarryingUser;
    private final int maxNoGravityCarryTicks = 200;
    private int noGravityCarryTicks = 0;

    public int getNoGravityCarryTicks() {
        return noGravityCarryTicks;
    }

    public int getMaxNoGravityCarryTicks() {
        return maxNoGravityCarryTicks;
    }

    public boolean isCarryingUser() {
        return isCarryingUser;
    }

    @Override
    public boolean standHasGravity() {
        // return isSelfCarryModeActive() && noGravityCarryTicks > maxNoGravityCarryTicks;
        // return entityData.get(REMOTE_MODE) == REMOTE_MODE_SELF_CARRY;
        return false;
    }

    /*
    @Override
    public boolean isNoGravity() {
        return !isSelfCarryModeActive() || noGravityCarryTicks < maxNoGravityCarryTicks;
    }
    */

    @Override
    public boolean isNoGravity() {
        return true;
    }

    private boolean controlDimensionsActive;

    public final AnimationState sc = new AnimationState();
    // public final AnimationState scBarrageCharge = new AnimationState();
    // public final AnimationState scBarrage = new AnimationState();
    public final AnimationState scBarrageDamage = new AnimationState();
    // public final AnimationState scGuard = new AnimationState();
    public final AnimationState scFallBrace = new AnimationState();
    public final AnimationState scPart3Pose = new AnimationState();
    public final AnimationState scPart5Pose = new AnimationState();
    public final AnimationState scIdleArmoured = new AnimationState();
    public final AnimationState scPart3PoseFake = new AnimationState();
    public final AnimationState scPart5PoseFake = new AnimationState();
    public final AnimationState scIdleArmouredFake = new AnimationState();
    public final AnimationState scIdleNotArmoured = new AnimationState();
    public final AnimationState scArmourShed = new AnimationState();
    public final AnimationState scToggleNotArmouredState = new AnimationState();
    public final AnimationState scToggleNoRapier = new AnimationState();
    public final AnimationState scToggleRightSword = new AnimationState();
    public final AnimationState scToggleLeftSword = new AnimationState();
    public final AnimationState scGuardRightStart = new AnimationState();
    public final AnimationState scGuardRightHit = new AnimationState();
    public final AnimationState scGuardRightBreak = new AnimationState();
    public final AnimationState scGuardLeftStart = new AnimationState();
    public final AnimationState scGuardLeftHit = new AnimationState();
    public final AnimationState scGuardLeftBreak = new AnimationState();
    public final AnimationState scRightBarrageWindup = new AnimationState();
    public final AnimationState scRightBarrage = new AnimationState();
    public final AnimationState scLeftBarrageWindup = new AnimationState();
    public final AnimationState scLeftBarrage = new AnimationState();
    public final AnimationState scRightCombo = new AnimationState();
    public final AnimationState scRightHit1 = new AnimationState();
    public final AnimationState scRightHit2 = new AnimationState();
    public final AnimationState scRightHit3 = new AnimationState();
    public final AnimationState scLeftCombo = new AnimationState();
    public final AnimationState scLeftHit1 = new AnimationState();
    public final AnimationState scLeftHit2 = new AnimationState();
    public final AnimationState scLeftHit3 = new AnimationState();
    public final AnimationState scHideRapiers = new AnimationState();
    public final AnimationState scRightRapierSpin = new AnimationState();
    public final AnimationState scLeftRapierSpin = new AnimationState();
    public final AnimationState scDualRapierSpin = new AnimationState();
    public final AnimationState scRightRapierSlash = new AnimationState();
    public final AnimationState scLeftRapierSlash = new AnimationState();
    // public final AnimationState scDualRapierSlash = new AnimationState();
    public final AnimationState scLeftStatueCutting = new AnimationState();
    public final AnimationState scRightStatueCutting = new AnimationState();
    public final AnimationState scRightRapierShotHold = new AnimationState();
    public final AnimationState scRightRapierShotRelease = new AnimationState();
    public final AnimationState scLeftRapierShotHold = new AnimationState();
    public final AnimationState scLeftRapierShotRelease = new AnimationState();
    public final AnimationState scLeftVault = new AnimationState();
    public final AnimationState scRightVault = new AnimationState();
    public final AnimationState scRightOffhandSwipe = new AnimationState();
    public final AnimationState scLeftOffhandSwipe = new AnimationState();
    public final AnimationState scUserCarry = new AnimationState();
    public final AnimationState scUserCarryIdle = new AnimationState();
    public final AnimationState scUserThrow = new AnimationState();
    public final AnimationState scArmIdle = new AnimationState();
    public final AnimationState scHideRightArm = new AnimationState();
    public final AnimationState scHideLeftArm = new AnimationState();
    public final AnimationState scMiningBarrageRight = new AnimationState();
    public final AnimationState scMiningBarrageLeft = new AnimationState();
    public final AnimationState scBarrageFinisherRight = new AnimationState();
    public final AnimationState scBarrageFinisherLeft = new AnimationState();
    public final AnimationState scRightSlabCutting = new AnimationState();
    public final AnimationState scLeftSlabCutting = new AnimationState();

    public static final byte
            SC_ = 40,
            SC_ARMOUR_SHED = 41,
            SC_RAPIER_SHOT_HOLD = 42,
            SC_RAPIER_SHOT_RELASE = 43,
            SC_FALL_BRACE = 44,
            SC_ARMOUR_SHED_GUARD_BROKEN = 45,
            SC_VAULT = 46,
            SC_USER_CARRY = 47,
            SC_USER_THROW = 48,
            SC_TOGGLE_ACTIVE_HAND = 49,
            SC_OFFHAND_WEAPON_SWIPE = 50,
            SC_TOGGLE_ARMOUR_OFF = 51,
            SC_TOGGLE_ARMOUR_ON = 52,
            SC_TOGGLE_NO_RAPIER = 53,
            SC_TOGGLE_RIGHT_RAPIER = 54,
            SC_TOGGLE_LEFT_RAPIER = 55,
            SC_GUARD_HIT = 56,
            SC_IDLE = 57,
            SC_ARM_SUMMON = 58,
            SC_RAPIER_SPIN = 59,
            SC_RAPIER_SLASH = 60,
            SC_STATUE_CUTTING = 61,
            SC_SLAB_CUTTING = 62,
            SC_USER_CARRY_IDLE = 63;

    public static final byte SC_UNARMOURED_IDLE_OFFSET = 3;

    @Override
    public void setupAnimationStates() {
        byte animationState = getAnimation();
        byte idle = getIdleAnimation();
        byte skin = getSkin();
        boolean isPart3Skin = skin != PART_5;
        boolean isPart5Skin = isPart5Skin();
        boolean isRightHanded = isRightHanded();
        byte activeHand = getActiveHand();
        boolean armoured = this.getArmoured();
        boolean selfCarryMode = this.isSelfCarryModeActive();

        if (this.getUser() != null) {
            if (animationState != BARRAGE) {
                this.scHideRapiers.startIfStopped(this.tickCount);
            } else {
                this.scHideRapiers.stop();
            }
            if (animationState == BARRAGE) {
                if (isRightHanded) {
                    this.scRightBarrage.startIfStopped(this.tickCount);
                } else {
                    this.scLeftBarrage.startIfStopped(this.tickCount);
                }
                // this.scHideRapiers.stop();
            } else {
                if (isRightHanded) {
                    this.scRightBarrage.stop();
                } else {
                    this.scLeftBarrage.stop();
                }
                // this.scHideRapiers.startIfStopped(this.tickCount);
            }
            if (animationState == MINING_BARRAGE) {
                if (isRightHanded) {
                    this.scMiningBarrageRight.startIfStopped(this.tickCount);
                } else {
                    this.scMiningBarrageLeft.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scMiningBarrageRight.stop();
                } else {
                    this.scMiningBarrageLeft.stop();
                }
            }
            if (animationState == BARRAGE_FINISHER) {
                if (isRightHanded) {
                    this.scBarrageFinisherRight.startIfStopped(this.tickCount);
                } else {
                    this.scBarrageFinisherLeft.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scBarrageFinisherRight.stop();
                } else {
                    this.scBarrageFinisherLeft.stop();
                }
            }

            /*
            if (animationState == IDLE && selfCarryMode) {
                this.scUserCarryIdle.startIfStopped(this.tickCount);
            } else {
                this.scUserCarryIdle.stop();
            }
            */
            if (animationState == IDLE && idle == 0) {
                this.scIdleArmoured.startIfStopped(this.tickCount);
            } else {
                this.scIdleArmoured.stop();
            }
            if (animationState == IDLE && idle == 1) {
                this.scPart3Pose.startIfStopped(this.tickCount);
            } else {
                this.scPart3Pose.stop();
            }
            if (animationState == IDLE && idle == 2) {
                this.scPart5Pose.startIfStopped(this.tickCount);
            } else {
                this.scPart5Pose.stop();
            }

            // Fake idle animations for unarmoured mode
            if (animationState == IDLE && idle == 3) {
                this.scToggleNotArmouredState.startIfStopped(this.tickCount);
                this.scIdleArmouredFake.startIfStopped(this.tickCount);
            } else {
                this.scPart3PoseFake.stop();
            }
            if (animationState == IDLE && idle == 4) {
                this.scToggleNotArmouredState.startIfStopped(this.tickCount);
                this.scPart3PoseFake.startIfStopped(this.tickCount);
            } else {
                this.scPart3PoseFake.stop();
            }
            if (animationState == IDLE && idle == 5) {
                this.scToggleNotArmouredState.startIfStopped(this.tickCount);
                this.scPart5PoseFake.startIfStopped(this.tickCount);
            } else {
                this.scPart3PoseFake.stop();
            }

            if (animationState == SC_) {

            } else {

            }

            if (animationState == SC_RAPIER_SPIN) {
                if (isRightHanded) {
                    this.scRightRapierSpin.startIfStopped(this.tickCount);
                } else {
                    this.scLeftRapierSpin.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightRapierSpin.stop();
                } else {
                    this.scLeftRapierSpin.stop();
                }
            }
            if (animationState == SC_RAPIER_SLASH) {
                if (isRightHanded) {
                    this.scRightRapierSlash.startIfStopped(this.tickCount);
                } else {
                    this.scLeftRapierSlash.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightRapierSlash.stop();
                } else {
                    this.scLeftRapierSlash.stop();
                }
            }
            if (animationState == SC_OFFHAND_WEAPON_SWIPE) {
                if (isRightHanded || isPart5Skin) {
                    this.scRightOffhandSwipe.startIfStopped(this.tickCount);
                    // this.scLeftOffhandSwipe.startIfStopped(this.tickCount);
                } else {
                    // this.scRightOffhandSwipe.startIfStopped(this.tickCount);
                    this.scLeftOffhandSwipe.startIfStopped(this.tickCount);
                }

                /*
                if (isPart3Skin) {
                    this.scRightOffhandSwipe.startIfStopped(this.tickCount);
                } else {
                    this.scRightOffhandSwipe.startIfStopped(this.tickCount);
                }
                */
            } else {
                if (isRightHanded || isPart5Skin) {
                    this.scRightOffhandSwipe.stop();
                    // this.scLeftOffhandSwipe.stop();
                } else {
                    // this.scRightOffhandSwipe.stop();
                    this.scLeftOffhandSwipe.stop();
                }
                // this.scRightOffhandSwipe.stop();
            }
            if (animationState == SC_ARM_SUMMON) {
                this.scArmIdle.startIfStopped(this.tickCount);
            } else {
                this.scArmIdle.stop();
            }
            if (animationState == SC_STATUE_CUTTING) {
                if (isRightHanded) {
                    this.scRightStatueCutting.startIfStopped(this.tickCount);
                } else {
                    this.scLeftStatueCutting.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightStatueCutting.stop();
                } else {
                    this.scLeftStatueCutting.stop();
                }
            }
            if (animationState == SC_SLAB_CUTTING) {
                if (isRightHanded) {
                    this.scRightSlabCutting.startIfStopped(this.tickCount);
                } else {
                    this.scLeftSlabCutting.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightSlabCutting.stop();
                } else {
                    this.scLeftSlabCutting.stop();
                }
            }
            if (animationState == SC_TOGGLE_ARMOUR_ON) {
                // this.scToggleNotArmouredState.stop();
            }

            if (animationState == SC_GUARD_HIT) {
                if (isRightHanded) {
                    this.scGuardRightHit.startIfStopped(this.tickCount);
                } else {
                    this.scGuardLeftHit.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scGuardRightHit.stop();
                } else {
                    this.scGuardLeftHit.stop();
                }
            }
            if (animationState == FIRST_PUNCH) {
                if (isRightHanded) {
                    this.scRightHit1.startIfStopped(this.tickCount);
                } else {
                    this.scLeftHit1.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightHit1.stop();
                } else {
                    this.scLeftHit1.stop();
                }
            }
            if (animationState == SECOND_PUNCH) {
                if (isRightHanded) {
                    this.scRightHit2.startIfStopped(this.tickCount);
                } else {
                    this.scLeftHit2.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightHit2.stop();
                } else {
                    this.scLeftHit2.stop();
                }
            }
            if (animationState == THIRD_PUNCH) {
                if (isRightHanded) {
                    this.scRightHit3.startIfStopped(this.tickCount);
                } else {
                    this.scLeftHit3.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightHit3.stop();
                } else {
                    this.scLeftHit3.stop();
                }
            }
            if (animationState == BLOCK) {
                if (isRightHanded) {
                    this.scGuardRightStart.startIfStopped(this.tickCount);
                } else {
                    this.scGuardLeftStart.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scGuardRightStart.stop();
                } else  {
                    this.scGuardLeftStart.stop();
                }
            }
            if (animationState == BARRAGE_CHARGE) {
                if (isRightHanded) {
                    this.scRightBarrageWindup.startIfStopped(this.tickCount);
                } else {
                    this.scLeftBarrageWindup.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightBarrageWindup.stop();
                } else {
                    this.scLeftBarrageWindup.stop();
                }
            }
            if (animationState == HURT_BY_BARRAGE) {
                this.scBarrageDamage.startIfStopped(this.tickCount);
            } else {
                this.scBarrageDamage.stop();
            }
            if (animationState == BROKEN_GUARD) {
                if (!armoured) {
                    this.scIdleNotArmoured.startIfStopped(this.tickCount);
                } else if (isRightHanded) {
                    this.scGuardRightBreak.startIfStopped(this.tickCount);
                } else {
                    this.scGuardLeftBreak.startIfStopped(this.tickCount);
                }
            } else {
                if (!armoured) {
                    this.scIdleNotArmoured.stop();
                } else if (isRightHanded) {
                    this.scGuardRightBreak.stop();
                } else {
                    this.scGuardLeftBreak.stop();
                }
            }

            if (animationState == SC_VAULT) {
                if (isRightHanded) {
                    this.scRightVault.startIfStopped(this.tickCount);
                } else {
                    this.scLeftVault.startIfStopped(this.tickCount);
                }
            } else {
                if (isRightHanded) {
                    this.scRightVault.stop();
                } else {
                    this.scLeftVault.stop();
                }
            }
            if (animationState == SC_USER_CARRY) {
                this.scUserCarry.startIfStopped(this.tickCount);
            } else {
                this.scUserCarry.stop();
            }
            if (animationState == SC_USER_CARRY_IDLE) {
                this.scUserCarryIdle.startIfStopped(this.tickCount);
            } else {
                this.scUserCarryIdle.stop();
            }
            if (animationState == SC_USER_THROW) {
                this.scUserThrow.startIfStopped(this.tickCount);
            } else {
                this.scUserThrow.stop();
            }

            if (animationState == SC_ARMOUR_SHED) {
                this.scArmourShed.startIfStopped(this.tickCount);
            } else {
                this.scArmourShed.stop();
            }
            if (animationState == SC_RAPIER_SHOT_HOLD) {
                if (isRightHanded) {
                    this.scRightRapierShotHold.startIfStopped(this.tickCount);
                } else {
                    this.scLeftRapierShotHold.startIfStopped(this.tickCount);
                }
            } else {
                this.scRightRapierShotHold.stop();
                this.scLeftRapierShotHold.stop();
            }
            if (animationState == SC_RAPIER_SHOT_RELASE) {
                if (isRightHanded) {
                    this.scRightRapierShotRelease.startIfStopped(this.tickCount);
                } else {
                    this.scLeftRapierShotRelease.startIfStopped(this.tickCount);
                }
                this.scToggleNoRapier.startIfStopped(this.tickCount);
            } else {
                this.scRightRapierShotRelease.stop();
                this.scLeftRapierShotRelease.stop();
            }

            /*
            if (isPart3Skin) {
                this.scToggleRightSword.start(this.tickCount);
                this.scToggleLeftSword.stop();
            } else {
                this.scToggleLeftSword.start(this.tickCount);
                this.scToggleRightSword.stop();
            }
            */

            if (animationState == IDLE && idle >= 0 && idle < 3) {
                if (!armoured) {
                    this.scToggleNotArmouredState.startIfStopped(this.tickCount);
                } else {
                    this.scToggleNotArmouredState.stop();
                }
            }
        } else {
            if(this.getBsGrabbed() != 0){
                this.grabbedStandByBlackSabbath.startIfStopped(this.tickCount);
            }
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(REMOTE_MODE, REMOTE_MODE_NONE);
        entityData.define(IS_ARMOURED, true);
        entityData.define(HAS_RAPIER, true);
        entityData.define(ACTIVE_HAND, RIGHT_HAND);
        // entityData.define(IS_FAKE, false);
        entityData.define(IS_DUAL_WIELDING, false);
        entityData.define(IS_CARRYING_USER, false);
        entityData.define(HELD_ITEM_SILVER_CHARIOT, ItemStack.EMPTY);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
    }

    private float controlStrafe;
    private float controlForward;

    private boolean controlBodyRotationActive;
    private float controlBodyYaw;

    public void setControlInput(float strafe, float forward) {
        controlStrafe = strafe;
        controlForward = forward;
    }

    public void clearControlInput() {
        controlStrafe = 0.0F;
        controlForward = 0.0F;
        xxa = 0.0F;
        zza = 0.0F;
        Vec3 velocity = getDeltaMovement();
        setDeltaMovement(0.0D, velocity.y, 0.0D);
    }

    @Override
    public boolean isRemoteControlled() {
        // return entityData.get(CONTROL_MODE) != CONTROL_MODE_NONE;
        // return super.isRemoteControlled();
        return entityData.get(REMOTE_MODE) == REMOTE_MODE_CONTROL;
        // return entityData.get(REMOTE_MODE) != REMOTE_MODE_NONE;
    }



    @Override
    public void travel(Vec3 vec3) {
        // TODO: Remove the teleporting camera for control mode when moving out of max range, as suggested by DOGael.
        /*
        super.travel(vec3);
        if (this.isControlledByLocalInstance()) {
            if (this.getUser() instanceof Player PE && this.level().isClientSide()) {
                C2SPacketUtil.updatePilot(this);
            }
        }
        */
        if (isRemoteControlled()) {
            if (level().isClientSide() && isControlledByLocalInstance()) {
                super.travel(vec3);
                C2SPacketUtil.updatePilot(this);
            } else {
                super.travel(Vec3.ZERO);
            }
        }
        super.travel(vec3);
    }

    @Override
    public void move(MoverType $$0, Vec3 $$1) {
        super.move($$0, $$1);
    }

    @Override
    public void moveRelative(float $$0, Vec3 $$1) {
        super.moveRelative($$0, $$1);
    }

    public Vec3 threatMovement(Vec3 vec3) {
        if ((getUser() != null) && (((StandUser) getUser()).roundabout$getStandPowers() instanceof PowersSilverChariot PSC)) {
            double nextX = getX() + vec3.x;
            double nextY = getY() + vec3.y;
            double nextZ = getZ() + vec3.z;
            int maxRange = PSC.getMaxPilotRange();
            double moveX = vec3.x;
            double moveY = vec3.y;
            double moveZ = vec3.z;

            if (moveX != 0 && Math.abs(nextX - getUser().getX()) > maxRange) {
                double stopX = Mth.clamp(nextX, getUser().getX() - maxRange, getUser().getX() + maxRange);
                moveX = Mth.clamp(stopX - getX(), Math.min(0.0D, moveX), Math.max(0.0D, moveX));
            }

            if (moveY != 0 && Math.abs(nextY - getUser().getY()) > maxRange) {
                double stopY = Mth.clamp(nextY, getUser().getY() - maxRange, getUser().getY() + maxRange);
                moveY = Mth.clamp(stopY - getY(), Math.min(0.0D, moveY), Math.max(0.0D, moveY));
            }

            if (moveZ != 0 && Math.abs(nextZ - getUser().getZ()) > maxRange) {
                double stopZ = Mth.clamp(nextZ, getUser().getZ() - maxRange, getUser().getZ() + maxRange);
                moveZ = Mth.clamp(stopZ - getZ(), Math.min(0.0D, moveZ), Math.max(0.0D, moveZ));
            }
        }
        return vec3;
    }

    private static Vec3 getInputVector(Vec3 p_20016_, float p_20017_, float p_20018_) {
        double d0 = p_20016_.lengthSqr();
        if (d0 < 1.0E-7D) {
            return Vec3.ZERO;
        } else {
            Vec3 vec3 = (d0 > 1.0D ? p_20016_.normalize() : p_20016_).scale((double)p_20017_);
            float f = Mth.sin(p_20018_ * ((float)Math.PI / 180F));
            float f1 = Mth.cos(p_20018_ * ((float)Math.PI / 180F));
            return new Vec3(vec3.x * (double)f1 - vec3.z * (double)f, vec3.y, vec3.z * (double)f1 + vec3.x * (double)f);
        }
    }

    // Custom mounting system for Silver Chariot to carry the user
    private Vec3 userOffsetFromStand;
    private Vec3 previousCarryPosition;
    private SilverChariotMountEntity mountedEntity;

    private final static Vec3 USER_CARRY_OFFSET = new Vec3(0.0D, 1.85D, 0.0D);

    public void mount() {
        if (this.isSelfCarryModeActive()) {
            return;
        }
        this.noGravityCarryTicks = 0;
        this.setSelfCarryMode(true);
    }

    public void dismount() {
        if (!this.isSelfCarryModeActive()) {
            return;
        }
        mountedEntity.discard();
        this.setSelfCarryMode(false);
    }

    private void updateSelfCarry() {
        Vec3 rotatedOffset = USER_CARRY_OFFSET.yRot(
                -this.getYRot() * Mth.DEG_TO_RAD
        );

        Vec3 carryPos = mountedEntity.position().add(rotatedOffset);

        if (previousCarryPosition == null) {
            previousCarryPosition = carryPos;
            return;
        }

        Vec3 delta = carryPos.subtract(previousCarryPosition);

        // this.getUser().absMoveTo(delta.x, delta.y, delta.z);

        previousCarryPosition = carryPos;
    }

    public static final int AFTERIMAGE_TICK_INTERVAL = ConfigManager.getClientConfig().silverChariotSettings.silverChariotTickIntervalBetweenAfterimage;
    public static final int AFTERIMAGE_MAX_AMOUNT = ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimagesMaxAmount;
    private int afterImageTicks = 0;
    private Deque<SilverChariotAfterimageState> silverChariotAfterimageStates = new ArrayDeque<>();
    private float alpha = 1.0F;

    @Override
    public void tick() {
        Vec3 oldPosition = this.position();

        if (this.level().isClientSide()) {
            afterImageTicks++;

            if (afterImageTicks >= AFTERIMAGE_TICK_INTERVAL) {
                this.addCurrentPositionAndRoationToQueue();
            }
            // afterImageTicks++;
            afterImageTicks = afterImageTicks % AFTERIMAGE_TICK_INTERVAL;
        }
        super.tick();

        if (this.isSelfCarryModeActive()) {
            if (this.onGround()) {
                this.noGravityCarryTicks = 0;
            } else {
                this.noGravityCarryTicks++;
            }
            // updateSelfCarry();
        }
    }

    public int getAfterImageTicks() {
        return afterImageTicks;
    }

    private void tickControlBodyRotation() {
        if (!controlBodyRotationActive) {
            controlBodyYaw = yBodyRot;
            controlBodyRotationActive = true;
        }
        double xMovement = getX() - xo;
        double zMovement = getZ() - zo;
        if (xMovement * xMovement + zMovement * zMovement > 0.0025D) {
            float movementYaw = (float) (Mth.atan2(zMovement, xMovement) * Mth.RAD_TO_DEG) - 90.0F;
            if (Math.abs(Mth.wrapDegrees(getYRot() - movementYaw)) > 95.0F) {
                movementYaw += 180.0F;
            }
            controlBodyYaw = Mth.rotLerp(0.3F, controlBodyYaw, movementYaw);
        }
        float headDifference = Mth.wrapDegrees(getYRot() - controlBodyYaw);
        if (Math.abs(headDifference) > 50.0F) {
            controlBodyYaw += headDifference - Math.copySign(50.0F, headDifference);
        }
        setYBodyRot(controlBodyYaw);
    }

    @Nullable
    public LivingEntity getControllingPassenger() {
        if (!this.getPassengers().isEmpty()) {
            Entity entity = this.getPassengers().get(0);
            if (entity instanceof LivingEntity) {
                return (LivingEntity) entity;
            }
        }

        return null;
    }

    @Override
    protected void tickRidden(Player $$0, Vec3 $$1) {
        super.tickRidden($$0, $$1);
    }

    @Override
    public double getMyRidingOffset() {
        return super.getMyRidingOffset();
    }

    @Override
    public void rideTick() {
        super.rideTick();
    }

    @Override
    protected void positionRider(Entity passenger, MoveFunction moveFunction) {
        if (passenger instanceof Player && this.level().isClientSide) {
            moveFunction.accept(
                    passenger,
                    this.getX(),
                    this.getY() + 1.85D,
                    this.getZ()
            );
        } else {
            super.positionRider(passenger, moveFunction);
        }
    }

    @Override
    protected void removePassenger(Entity $$0) {
        if (isSelfCarryModeActive()) {
            return;
        }
        super.removePassenger($$0);
    }

    @Override
    public double getPassengersRidingOffset() {
        return super.getPassengersRidingOffset();
    }

    @Override
    protected boolean couldAcceptPassenger() {
        return super.couldAcceptPassenger();
    }

    @Override
    protected boolean canAddPassenger(Entity $$0) {
        return super.canAddPassenger($$0);
    }

    @Override
    public boolean canBeHitByStands() {
        return this.isControlModeActive();
    }

    @Override
    public boolean canBreatheUnderwater() {
        return super.canBreatheUnderwater();
    }

    @Override
    protected Vec3 getRiddenInput(Player $$0, Vec3 $$1) {
        return super.getRiddenInput($$0, $$1);
    }

    @Override
    protected float getRiddenSpeed(Player $$0) {
        return super.getRiddenSpeed($$0);
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return !isRemoteControlled();
    }

    @Override
    public boolean fireImmune() {
        return !isRemoteControlled();
    }

    @Override
    public boolean skipAttackInteraction(Entity attacker) {
        return !isRemoteControlled() && super.skipAttackInteraction(attacker);
    }

    @Override
    public boolean hasNoPhysics() {
        return !isRemoteControlled();
    }

    @Override
    public boolean isPickable() {
        return isRemoteControlled() || super.isPickable();
    }

    @Override
    public boolean isAttackable() {
        return isRemoteControlled() || super.isAttackable();
    }

    private static final EntityDataAccessor<ItemStack> HELD_ITEM_SILVER_CHARIOT = SynchedEntityData.defineId(
            SilverChariotEntity.class, EntityDataSerializers.ITEM_STACK
    );

    public void setSilverChariotOffhandItem(ItemStack itemStack) {
        if (this.entityData.hasItem(SilverChariotEntity.HELD_ITEM_SILVER_CHARIOT)) {
            this.entityData.set(SilverChariotEntity.HELD_ITEM_SILVER_CHARIOT, itemStack);
        }
    }

    public ItemStack getSilverChariotOffhandItem() {
        if (this.entityData.hasItem(SilverChariotEntity.HELD_ITEM_SILVER_CHARIOT)) {
            return this.entityData.get(SilverChariotEntity.HELD_ITEM_SILVER_CHARIOT);
        }
        return ItemStack.EMPTY;
    }

    @Override
    public HumanoidArm getMainArm() {
        // return !this.isPart5Skin() ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
        return isRightHanded() ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
    }

    @Override
    public ItemStack getItemInHand(InteractionHand $$0) {
        return super.getItemInHand($$0);
    }

    @Override
    public void setItemInHand(InteractionHand $$0, ItemStack $$1) {
        super.setItemInHand($$0, $$1);
    }

    @Override
    public ItemStack getOffhandItem() {
        return super.getOffhandItem();
    }

    @Override
    public ItemStack getMainHandItem() {
        return super.getMainHandItem();
    }

    @Override
    public boolean lockPos() {
        return !isRemoteControlled();
    }

    @Override
    public boolean canBeHitByProjectile() {
        // if (this.getUserData(this.getUser()) != null) {
        // if (this.getUserData(this.getUser()).roundabout$getStandPowers() instanceof PowersSilverChariot PSC) {
        // if (isDesummoning) {
        //    return false;
        // }
        // }
        // }
        return isRemoteControlled() || super.canBeHitByProjectile();
    }

    @Override
    public boolean isControlledByLocalInstance() {
        LivingEntity user = getUser();
        if (user instanceof Player player) {
            if (((StandUser) player).roundabout$getStandPowers().isPiloting()) {
                LivingEntity controlled = ((StandUser) player).roundabout$getStandPowers().getPilotingStand();
                if (controlled != null && controlled.is(this)) {
                    return player.isLocalPlayer();
                }
            }
        }
        return super.isControlledByLocalInstance();
    }

    @Override
    protected float getFlyingSpeed() {
        // return 0.20F;
        return super.getFlyingSpeed();
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        if (!isControlModeActive() || !isAlive() || isRemoved()) return false;
        LivingEntity user = getUser();
        return user != null && user.canBeSeenAsEnemy();
    }

    @Override
    protected float getStandingEyeHeight(Pose $$0, EntityDimensions $$1) {
        if (isRemoteControlled()) {
            return 1.62F;
        }
        return super.getStandingEyeHeight($$0, $$1);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        // TODO: Silver Chariot should receive more damage while not armoured
        float amountNew = amount;
        if (!this.getArmoured()) {
            amountNew = amount * 1.20F;
        }
        if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)){
            discard();
            return false;
        }
        LivingEntity user = getUser();
        if (isRemoteControlled() && this.isSelfCarryModeActive() && user != null) {
            Vec3 userVelocity = user.getDeltaMovement();
            boolean damaged = user.hurt(withoutShieldBlocking(source), amountNew);
            user.setDeltaMovement(userVelocity);
            if (damaged) {
                hurtTime = 10;
                hurtDuration = 10;
                level().broadcastEntityEvent(this, (byte) 2);
                if (source.getEntity() instanceof Mob attacker && !source.isIndirect()) {
                    knockback(0.4F, attacker.getX() - getX(), attacker.getZ() - getZ());
                }
                hurtMarked = true;
            }
            return damaged;
        }
        return super.hurt(source, amountNew);
    }

    private DamageSource withoutShieldBlocking(DamageSource source) {
        return new DamageSource(source.typeHolder(), source.getDirectEntity(), source.getEntity()) {
            @Override
            @Nullable
            public Vec3 getSourcePosition() {
                return null;
            }
        };
    }

    @Override
    public boolean canBeAffected(MobEffectInstance $$0) {
        return isRemoteControlled() && super.canBeAffected($$0);
    }

    @Override
    public boolean isPushedByFluid() {
        return isRemoteControlled();
    }

    private Random rand = new Random();

    private void addCurrentPositionAndRoationToQueue() {
        this.silverChariotAfterimageStates.addFirst(
                new SilverChariotAfterimageState(
                        this.position(),
                        this.getXRot(),
                        this.getYRot(),
                        this.getDeltaMovement()
                )
        );

        while (silverChariotAfterimageStates.size() > AFTERIMAGE_MAX_AMOUNT) {
            this.silverChariotAfterimageStates.removeLast();
        }
    }

    @Override
    public boolean canRestrainWhileMounted() {
        return false;
    }

    public Deque<SilverChariotAfterimageState> getAfterimageStates() {
        return this.silverChariotAfterimageStates;
    }

    @Override
    public Vec3 getAttackOffset(LivingEntity standUser, byte ot) {
        return super.getAttackOffset(standUser, ot);
    }

    @Override
    public Vec3 getIdleOffset(LivingEntity standUser) {
        return super.getIdleOffset(standUser);
    }
}
