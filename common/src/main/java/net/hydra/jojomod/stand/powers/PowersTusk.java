package net.hydra.jojomod.stand.powers;

import com.google.common.collect.BiMap;
import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.KeyboardPilotInput;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.models.layers.animations.TuskAnimations;
import net.hydra.jojomod.entity.BlockWallEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.pathfinding.TuskHoleEntity;
import net.hydra.jojomod.entity.projectile.ReturningObjectEntity;
import net.hydra.jojomod.entity.projectile.ThrownObjectEntity;
import net.hydra.jojomod.entity.projectile.TuskNailEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.stand.TuskEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.mixin.access.AccessAxeItem;
import net.hydra.jojomod.networking.ServerToClientPackets;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import oshi.util.tuples.Pair;

import java.util.*;

public class PowersTusk extends NewDashPreset {
    public PowersTusk(LivingEntity self) {
        super(self);
    }


    public static final byte
        SYNC_NAILS = PowerIndex.FALL_BRACE_FINISH,

     //   SHOOT_MODE = PowerIndex.ATTACK,
        CHARGE_NAILS = PowerIndex.SNEAK_ATTACK_CHARGE,
        FIRE_NAIL = PowerIndex.SNEAK_ATTACK,
        FIRE_BOTH_NAILS = PowerIndex.EXTRA_2,
        FIRE_EXTRA_NAILS = PowerIndex.RANGED_BARRAGE,
        CHARGE_NAIL = 52,

        SPIN_LAUNCH = PowerIndex.POWER_1,
        SHOCKWAVE = PowerIndex.POWER_2,
        SLASH = PowerIndex.POWER_1_SNEAK,
        LEAP_CHARGE = PowerIndex.RANGED_BARRAGE_CHARGE,


        TARGET = PowerIndex.POWER_1_BONUS,
        DRILL = PowerIndex.POWER_2_SNEAK,
        DRILL_FINISH = PowerIndex.POWER_2_SNEAK_EXTRA,
        BRUSHING = PowerIndex.POWER_2_BLOCK,
        BRIDGE = 53,

        WARP = PowerIndex.BARRAGE_CHARGE_2,
        GRAB = PowerIndex.EXTRA_2_FINISH,
        FLATTEN = PowerIndex.RANGED_BARRAGE_2,
        PILOT = PowerIndex.BOUNCE,
        PILOT_EXIT = 60,

        ADVANCE = 54,
        ADVANCE_BARRAGE = 55,
        REVERSE = 56,
        WALL_BREAK = 57,
        WALL_BREAK_2 = 61,
        DEATH_NAIL = 58,
        DEATH_PUNCH = 59,
        STRIPPING = 60,
        CHANGE_DESTRUCTION = 62;

    public static final byte
        MINING = 2,
        SHOCKWAVE_SOUND = 3,
        CHARGE_SOUND_2 = 4;

    public static final int flattenTime = 40;
    private int flattenCameraTicks = 0;
    public int getFlattenCameraTicks() {
        return flattenCameraTicks;
    }

    @Override
    protected Byte getSummonSound() {return SoundIndex.SUMMON_SOUND;}
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        switch (soundChoice) {
            case PowersTusk.MINING -> {return ModSounds.TUSK_SAW_MINE_EVENT;}
            case PowersTusk.SHOCKWAVE_SOUND -> {return ModSounds.TUSK_SHOCKWAVE_EVENT;}
            case PowersTusk.CHARGE_SOUND_2 -> {return ModSounds.TUSK_2_CHARGE_EVENT;}
            case SoundIndex.BARRAGE_CRY_SOUND -> {return ModSounds.TUSK_ORA_RUSH_EVENT;}
            case PowersTusk.ADVANCE -> {return ModSounds.TUSK_ADVANCE_EVENT;}
            case PowersTusk.ADVANCE_BARRAGE -> {return ModSounds.STAND_BARRAGE_WINDUP_EVENT;}
            case SoundIndex.SUMMON_SOUND -> {
                return switch (this.getAct()) {
                    case 2 ->  ModSounds.TUSK_2_SUMMON_EVENT;
                    case 3 ->  ModSounds.TUSK_3_SUMMON_EVENT;
                    case 4 ->  ModSounds.TUSK_4_SUMMON_EVENT;
                    default ->  ModSounds.TUSK_1_SUMMON_EVENT;

                };
            }
        }

        return super.getSoundFromByte(soundChoice);
    }

    public static final int ACT_ONE_CD = 6 *20;
    public static final int ACT_TWO_CD = 60 *20;
    public static final int CHARGE_MIN = 10;
    public static final int CHARGE_MAX = 35;

    private static final int NAIL_LAUNCH_DELAY = 12;
    private static final int TOE_COOLDOWN = 300;

    @Override
    public StandEntity getNewStandEntity() {
        return switch (act) {
            case 2 -> ModEntities.TUSK_A2.create(this.getSelf().level());
            case 3 -> ModEntities.TUSK_A3.create(this.getSelf().level());
            case 4 -> ModEntities.TUSK_A4.create(this.getSelf().level());
            default -> ModEntities.TUSK_A1.create(this.getSelf().level());
        };
    }

    @Override
    public boolean canSummonStandAsEntity() {
        return  (!(this.getSelf() instanceof Player) || canExecuteMoveWithLevel(2))
                && this.getActivePower() != PowersTusk.DEATH_NAIL
                && this.getActivePower() != PowersTusk.DEATH_PUNCH
                && this.getActivePower() != PowersTusk.WALL_BREAK
                && (this.deathShot == null || this.deathShot.isRemoved()) ;
    }

    @Override
    public boolean rendersPlayer() {
        return !this.canSummonStandAsEntity();
    }

    @Override public int getDisplayPowerInventoryYOffset() {return this.getAct() < 3 ? 20 : 0;}
    @Override public int getDisplayPowerInventoryScale() {return this.getAct() == 4 ? 24 : 30;}
    @Override public boolean hasPassiveCombatMode() {return true;}
    @Override public boolean canCombatModeUse(Item item) {return true;}
    public boolean isShooting(HumanoidArm arm) {
        byte animation = this.getStandUserSelf().roundabout$getStandAnimation();
        if (animation == PowersTusk.CHARGE_NAIL
                || animation == PowersTusk.CHARGE_NAILS
                || animation == PowersTusk.FIRE_BOTH_NAILS
                || animation == PowersTusk.FIRE_NAIL
                || animation == PowersTusk.SHOCKWAVE
                || animation == PowersTusk.SPIN_LAUNCH
                || animation == PowersTusk.DRILL
                || animation == PowersTusk.DRILL_FINISH
                || animation == PowersTusk.BRUSHING
                || animation == PowersTusk.SLASH) {
            if (renderBothArms()) {
                return true;
            }
            return arm == this.getSelf().getMainArm();
        }
        return false;
    }
    @Override public boolean interceptAttack() {return true;}
    @Override public boolean clickRelease() {return isCharging();}
    @Override public byte getActivePowerPhaseMax() {return 2;}

    @Override public boolean isMiningStand() {return (this.getAct() < 3) && this.hasNail() && !this.isInHole() && !this.isCharging() && isHoldingSneak() ;}
    @Override public boolean canUseMiningStand() {return super.canUseMiningStand() && this.hasNail();}

    @Override public float getAxeMiningSpeed() {return this.getAct() == 1 ? 25.0F : 10.0F;}
    @Override public float getSwordMiningSpeed() {return this.getAct() == 1 ? 40F : 10.0F;}
    @Override public float getShovelMiningSpeed() {return this.getAct() == 1 ? 4.0F : 17.0F;}
    @Override public float getPickMiningSpeed() {return this.getAct() == 1 ? 0.1F : 4F;}




    ArrayList<CooldownInstance> nailCooldowns = new ArrayList<>();
    public int getUsedNails() {return nailCooldowns.size();}
    public int getMaxActiveNails() {return 10-getUsedNails();}

    private int[] convertCDToArray() {
        int[] ret = new int[nailCooldowns.size()];
        for(int i=0;i<ret.length;i++) {
            ret[i] = nailCooldowns.get(i).time;
        }
        return ret;
    }
    private void convertArrayToCD(int[] array) {
        ArrayList<CooldownInstance> ret = new ArrayList<>();
        for(int i : array) {
            ret.add(new CooldownInstance(i,i > ACT_ONE_CD ? ACT_TWO_CD : ACT_ONE_CD ));
        }
        this.nailCooldowns = ret;
    }

    private int getMainHandNails() {return Math.min(5, getMaxActiveNails() );}
    private int getOffHandNails() {return Math.max(0,getMaxActiveNails()-5);}
    public int getLeftHandNails() {return this.getSelf().getMainArm() == HumanoidArm.RIGHT ? getOffHandNails() : getMainHandNails();}
    public int getRightHandNails() {return this.getSelf().getMainArm() == HumanoidArm.RIGHT ? getMainHandNails() : getOffHandNails();}


    public boolean hasNail() {return getMaxActiveNails() > 0;}


    private void addNailCooldown(int time) {
        if (this.nailCooldowns.size() < 10) {
            this.nailCooldowns.add(new CooldownInstance(time,time));
        }

    }

    private void expendNails() {
        if (this.nailCharge > 0) {
            if (this.getAct() == 1) {
                for (int i=0;i<this.nailCharge;i++) {
                  this.addNailCooldown(ACT_ONE_CD);
                }
            }
        } else {
            if (this.getAct() > 1) {
                this.addNailCooldown(ACT_TWO_CD);
            }
        }
        if (!isClient()) {
            this.saveDiscAndSync();
        }
    }

    private void tickNails() {
        for (int i=0;i<this.nailCooldowns.size();i++) {
            CooldownInstance cd = this.nailCooldowns.get(i);
            if (cd.time <= 1) {
                this.nailCooldowns.remove(cd);
            } else {
                cd.time -= 1;
            }
        }
    }
    public void tickNailsFaster(int bonus) {
        for (int i=0;i<this.nailCooldowns.size();i++) {
            CooldownInstance cd = this.nailCooldowns.get(i);
            if (cd.time <= bonus-1) {
                this.nailCooldowns.remove(cd);
            } else if (cd.maxTime > ACT_ONE_CD) {
                cd.time -= bonus;
            }
        }
    }

    @Override
    public void refreshCooldowns() {
        this.nailCooldowns = new ArrayList<>();
        super.refreshCooldowns();
    }


    public boolean renderBothArms() {
        return (this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.CHARGE_NAILS
                || this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.FIRE_BOTH_NAILS)
                && !this.getSelf().isUsingItem();
    }

    private int act = 1;
    public int getAct() {return this.act;}
    public void setAct(int a,boolean summon) {
        if (a != this.act) {
            this.setPowerNone();
            this.nailCharge = 0;
            this.act = Mth.clamp(a, 1, 4);
            ConfigManager.saveClientConfig();

            if (summon && !isClient() && !this.getSelf().isRemoved() && this.getSelf().isAlive()) {
                this.getStandUserSelf().roundabout$removeStandOut();
                this.getStandUserSelf().roundabout$summonStand(this.getSelf().level(), true, true);
            }
        }
    }
    public boolean isFastSpin() {
        return this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.DRILL
                || this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.BRUSHING
                || this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.CHARGE_NAIL;
    }


    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (slot == 1) {
            switch (this.getAct()) {
                case 1 -> {
                    if (!hasNail() || this.isCharging()) {return true;}
                    if (this.isHoldingSneak()) {
                        if (this.getSelf() instanceof Player P) {
                            IPlayerEntity IPE = (IPlayerEntity) P;
                            return (!canLaunchItem(IPE.roundabout$getForRealMainHand()) && !canLaunchItem(IPE.roundabout$getForRealOffHand())) || !hasNail();
                        }
                    }
                }
                case 2 -> {
                    if (isCharging()) {
                        return !canBridge();
                    } else if (!isBrushable()) {
                        return getHoleTarget() == null;
                    }
                }
                case 3 -> {
                    return !canFlatten();
                }
                case 4 -> {
                    return this.getStandEntity(this.getSelf()) == null || !this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING);
                }
            }
        } else if (slot == 2) {
            if (this.getAct() == 3 && isInHole()) {
                return !canGrab();
            }
        } else if (slot == 3) {
            if (this.getAct() == 3 && this.isInHole() && this.getPilotingStand() instanceof TuskHoleEntity) {
                return !this.canWarpHoles();
            } else if (isHoldingSneak()) {
                return !hasNail() || this.nailCharge > 5 || this.getActivePower() == PowersTusk.FLATTEN;
            }
        } else if (slot == 4) {
            return (this.getActivePower() == PowersTusk.FLATTEN && !isInHole()) || !this.canSummonStandAsEntity() ;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }


    @Override
    public boolean setPowerOther(int move, int lastMove) {

        switch (move) {

            case PowersTusk.CHANGE_DESTRUCTION -> {
                this.getStandUserSelf().roundabout$setUniqueStandModeToggle(!this.getStandUserSelf().roundabout$getUniqueStandModeToggle());
            }
            case PowersTusk.CHARGE_NAILS -> {
                this.getSelf().level().playSound(null, this.getSelf().blockPosition(), ModSounds.TUSK_1_CHARGE_EVENT, SoundSource.PLAYERS, 0.9F, 0.8f + nailCharge * 0.15F);
                setAttackTimeDuring(0);
                this.setActivePower(PowersTusk.CHARGE_NAILS);
                this.nailCharge += 1;
                if (nailCharge == 6) {
                    this.setAnimation(PowersTusk.CHARGE_NAILS);
                } else if (nailCharge < 6) {
                    this.setAnimation(PowersTusk.CHARGE_NAIL,false);
                }
            }
            case FIRE_NAIL -> {
                if (!isPiloting()) {
                    expendNails();
                }

                if (isPacketPlayer()) {
                    if (this.getAct() == 1 && this.nailCharge > 5) {
                        this.setAnimation(PowersTusk.FIRE_BOTH_NAILS);
                    } else if (!isInHole()) {
                        this.setAnimation(PowersTusk.FIRE_NAIL);
                    }
                }

                if (!isClient()) {
                    Vec3 vec3 = this.getSelf().getViewVector(0);
                    if (this.getAct() > 1) {
                        this.shootNail(this.getAttackTimeDuring());
                        if (!this.getSelf().onGround()) {
                            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), Math.max(getChargeScale(this.getAttackTimeDuring()), 0.4) * 0.6F, vec3.x, vec3.y, vec3.z);
                        }
                    } else {
                        shootNailBurst();
                    }
                } else {
                    if (this.getAct() == 3 && isInHole()) {
                        this.shootNail(this.getAttackTimeDuring());
                    }
                }

                if (!this.isClient() && !isPiloting() && this.getSelf().level() instanceof ServerLevel SL) {
                    Vec3 look = this.getSelf().getLookAngle().normalize();
                    Vec3 pos = this.getSelf().getEyePosition().add(look.scale(0.8F)).add(0, -0.15, 0); // x=forward, z=vertical
                    spawnMuzzleFlash(SL,pos);
                }

                nailFireDelay = this.getAct() == 1 ? 7 : 2;
                nailCharge = 0;
                this.setActivePower(PowersTusk.FIRE_NAIL);
                this.setAttackTimeDuring(-5);
            }
            case PowersTusk.FIRE_EXTRA_NAILS -> {
                nailFireDelay = 5;
                this.setCooldown(PowerIndex.SKILL_EXTRA, TOE_COOLDOWN);
                if (!isClient()) {
                    shootNailBurst(true);
                } else {
                    Vec3 look = getSelf().getLookAngle().multiply(1, 0, 1).normalize();
                    MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.5, look.x, -1, look.z);
                }
            }

            case PowersTusk.CHARGE_NAIL -> {
                if (!isInHole()) {
                    this.setAnimation(PowersTusk.CHARGE_NAIL);
                }
                if (this.getActivePower() != PowersTusk.CHARGE_NAIL) {
                    this.playStandUserOnlySoundsIfNearby(PowersTusk.CHARGE_SOUND_2, 30, false, false);
                    this.setAttackTimeDuring(1);
                }
                this.setActivePower(PowersTusk.CHARGE_NAIL);
            }

            case PowersTusk.SLASH -> setPowerSlash();

            case PowersTusk.SPIN_LAUNCH -> spinLaunch();

            case PowersTusk.SHOCKWAVE -> {
                this.setAnimation(PowersTusk.SHOCKWAVE);
                setAttackTimeDuring(0);
                this.setActivePower(PowersTusk.SHOCKWAVE);
                this.setCooldown(PowerIndex.SKILL_1, 140);
                this.playStandUserOnlySoundsIfNearby(PowersTusk.SHOCKWAVE_SOUND, 20, false, false);
            }

            case PowersTusk.DRILL -> startDrilling();
            case PowersTusk.DRILL_FINISH -> endDrilling();

            case PowersTusk.BRUSHING -> {
                this.setActivePower(PowersTusk.BRUSHING);
                this.setAnimation(PowersTusk.BRUSHING);
                this.setAttackTimeDuring(0);
                playStandUserOnlySoundsIfNearby(PowersTusk.MINING, 27, false,true);
            }

            case PowersTusk.BRIDGE -> bridgeLaunch();

            case PowersTusk.WARP -> {
                if (this.getPilotingStand() != null) {
                    this.setActivePower(PowersTusk.WARP);
                    this.setAttackTime(0);
                    this.setCooldown(PowerIndex.GLOBAL_DASH, 120);
                    this.setAnimation(PowersTusk.WARP);
                    if (!isClient()) {
                        Vec3 pos = this.getPilotingStand().getPosition(0);
                        this.getSelf().teleportTo(pos.x, pos.y, pos.z);
                    } else {
                        Entity cam = Minecraft.getInstance().cameraEntity;;
                        if (cam != null) {
                            this.getSelf().setYRot(getPilotingStand().getYRot());
                            this.getSelf().setXRot(getPilotingStand().getXRot());
                        }
                    }
                    this.setPiloting(0);
                    this.getSelf().level().playSound(null, this.getSelf().blockPosition(), ModSounds.TUSK_WARP_EVENT, SoundSource.PLAYERS, 1F, 1F);
                }
            }

            case PowersTusk.FLATTEN -> {
                if (this.getActivePower() != PowersTusk.FLATTEN) {
                    this.getSelf().level().playSound(null, this.getSelf().blockPosition(), ModSounds.TUSK_FLATTEN_EVENT, SoundSource.PLAYERS, 1F, 1F);

                    if (isInHole()) {
                        this.setCooldown(PowerIndex.SKILL_1, 140);
                    } else {
                        addNailCooldown(ACT_TWO_CD);
                        if (!isClient()) {
                            TuskHoleEntity tuskHoleEntity = new TuskHoleEntity(this.getSelf().level(), this.getSelf());
                            tuskHoleEntity.setPos(this.getSelf().getPosition(0));
                            this.getSelf().level().addFreshEntity(tuskHoleEntity);
                        }
                    }

                    this.setActivePower(PowersTusk.FLATTEN);
                    this.setAnimation(PowersTusk.FLATTEN);
                    this.setAttackTime(0);
                    this.setAttackTimeDuring(0);
                } else {
                    this.setAttackTimeDuring(PowersTusk.flattenTime+1); // automatically triggers the end of flattening
                    this.updateUniqueMoves();
                }
            }

            case PowersTusk.PILOT -> {
                this.setAnimation(PowersTusk.PILOT);
            }
            case PowersTusk.PILOT_EXIT -> exitPilot();

            case PowersTusk.ADVANCE -> {
                StandEntity stand = getStandEntity(this.getSelf());
                if (stand != null) {
                    playSoundsIfNearby(ADVANCE, 27, false);
                    this.setAttackTimeDuring(0);
                    this.setAttackTime(0);
                    this.setActivePower(PowersTusk.ADVANCE);
                    this.poseStand(OffsetIndex.LOOSE);

                    Vec2 twoVec = new Vec2((this.getSelf().getYHeadRot() % 360),(this.getSelf().getXRot()));
                    Direction gdir = ((IGravityEntity)this.getSelf()).roundabout$getGravityDirection();
                    Vec2 twoVecGrav = RotationUtil.rotPlayerToWorld(twoVec,gdir);
                    Vec3 threeVec = new Vec3(0,0.25,0);
                    threeVec = RotationUtil.vecPlayerToWorld(threeVec,gdir);

                    stand.setPos(this.getSelf().getEyePosition(0));
                    stand.setYRot(twoVec.x);
                    stand.setXRot(twoVec.y);
                    advanceVec = DamageHandler.getRotationVector(
                            twoVecGrav.y, (twoVecGrav.x)).scale(1.1F).add(threeVec.x,threeVec.y,threeVec.z);
                    stand.setPos(this.getSelf().position().add(advanceVec));

                    if (!isClient()) {
                        Entity target = getTargetEntity(this.getSelf(), 3.5F, 45);
                        if (target != null) {
                            if (target instanceof Mob && !getReducedDamage(target) && !MainUtil.isBossMob(target) ) {
                                ((StandUser) target).roundabout$setDazed((byte) 20);
                            }
                            stand.setPos(target.getPosition(0).subtract(advanceVec.scale(1.5F)));
                            beginAdvanceBarrage();
                            return true;
                        }
                    }

                }
            }

            case PowersTusk.DEATH_NAIL -> {
                this.setActivePower(PowersTusk.DEATH_NAIL);
                this.setAttackTime(0);
                this.setAttackTimeDuring(0);
                this.setAnimation(PowersTusk.CHARGE_NAIL);
                StandEntity stand = this.getStandEntity(this.getSelf());
                if (stand != null) {
                    stand.forceDespawn(true);
                }
            }

            case PowersTusk.WALL_BREAK -> {
                this.setActivePower(PowersTusk.WALL_BREAK);
                this.setAttackTime(0);
                this.setAttackTimeDuring(0);
                this.setAnimation(PowersTusk.CHARGE_NAIL);
                StandEntity stand = this.getStandEntity(this.getSelf());
                if (stand != null) {
                    stand.forceDespawn(true);
                }
            }

            case PowersTusk.ADVANCE_BARRAGE -> {
                this.setActivePower(PowersTusk.ADVANCE_BARRAGE);
                this.setAttackTimeDuring(0);
                this.setAttackTime(0);
                this.setAttackTimeMax(80);
                if (!isClient()) {
                    playStandUserOnlySoundsIfNearby(PowersTusk.ADVANCE_BARRAGE,20,false,false);
                    this.animateStand(StandEntity.BARRAGE_CHARGE);
                }
            }
        }

        return super.setPowerOther(move,lastMove);
    }

    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        switch (move) {
            case PowersTusk.FIRE_NAIL -> {
                if (!isClient()) {
                    TuskNailEntity tuskNailEntity = new TuskNailEntity(this.getSelf(), this.getSelf().level(), (byte) this.getAct());
                    float time = getChargeScale(this.getAttackTimeDuring());
                    tuskNailEntity.shootFromRotation(this.getPilotingStand(), (float) pos.x, (float) pos.y, -0.5F, Mth.lerp(time, 1.2F, 2F), 0.1F);
                    tuskNailEntity.setPos(this.getPilotingStand().getPosition(0).add(0, 0.2, 0));
                    this.getSelf().level().addFreshEntity(tuskNailEntity);
                    expendNails();
                } else {
                    Roundabout.LOGGER.error("TUSK HOLE NAIL NOT CLIENTSIDE");
                }
            }
        }
        return super.tryPosPower(move, forced, pos);
    }

    private TuskHoleEntity lastHole = null;
    public void setLastHole(TuskHoleEntity THE) {
        lastHole = THE;
        if (!isClient() && this.getSelf() instanceof Player P) {
            S2CPacketUtil.sendIntPowerDataPacket(P, PowersTusk.WARP, lastHole.getId());
        }
    }
    @Override
    public void tickPower() {
        super.tickPower();
        this.tickNails();

        if (this.getAct() == 4 && !isInfiniteSpinning() && !(this.getSelf() instanceof Player P && P.isCreative()) ) {
            this.setAct(3,true);
        }

        if (this.getSelf() instanceof Player P) {
            this.flattenCameraTicks = this.getActivePower() == PowersTusk.FLATTEN ? Math.min(flattenCameraTicks+1,20) : Math.max(flattenCameraTicks-3,0);

            if (P.isCreative() || !P.isAlive()) {
                this.nailCooldowns = new ArrayList<>();
            }
            tickHoles(P);
        }


        if (this.getAttackTime() > this.getAttackTimeMax()) {this.setAttackTimeMax(0);}
        if (nailFireDelay > 0) {nailFireDelay --;}
        if (this.getActivePower() != PowersTusk.CHARGE_NAILS) {nailCharge = 0;}

        if (isClient()) {
            StandUser SU = this.getStandUserSelf();
            if (SU.roundabout$getStandAnimation() != PowerIndex.NONE
                    && SU.roundabout$getStandAnimation() != PowersTusk.PILOT
                    && PowersTusk.getAnimation(SU) != null) {
                float current = SU.roundabout$getWornStandAnimation().getAccumulatedTime() / 1000F;
                float max = PowersTusk.getAnimation(SU).lengthInSeconds();
                if (current > max) {
                    this.setAnimation(PowerIndex.NONE);
                }
            }
        }

        StandEntity stand = this.getStandEntity(this.getSelf());
        if (stand != null) {
            if (this.getAct() == 4) {
                if (stand.getAnimation() == StandEntity.BARRAGE && this.getActivePower() != PowersTusk.ADVANCE_BARRAGE) {
                    animateStand(StandEntity.IDLE);
                }
            }
        }
    }

    private void tickHoles(Player P) {
        int id = ((IPlayerEntity) P).roundabout$getControlling();
        Entity getPilotEntity = this.self.level().getEntity(id);
        if (isPacketPlayer()) {

            if (getPilotEntity instanceof TuskHoleEntity THE) {

                if (THE.isRemoved() || !THE.isAlive() ||
                        MainUtil.cheapDistanceTo2(THE.getX(), THE.getZ(), P.getX(), P.getZ())
                                > getMaxPilotRange() || THE.isVortex()  ) {
                    IPlayerEntity ipe = ((IPlayerEntity) P);
                    ipe.roundabout$setIsControlling(0);
                    tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, 0);
                    ClientUtil.setCameraEntity(null);
                    if (this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.PILOT) {
                        exitPilot();
                    }
                } else {
                    ClientUtil.setCameraEntity(getPilotingStand());
                }
            } else {
                ClientUtil.setCameraEntity(null);
                if (this.getStandUserSelf().roundabout$getStandAnimation() == PowersTusk.PILOT) {
                    exitPilot();
                }
            }

            this.targetHole = null;
            if (this.getAct() == 3 && PowerTypes.isUsingStand(this.getSelf())) {
                Entity target = MainUtil.raytraceGroundThingsThroughWalls(this.getSelf().level(), this.getSelf(), 40);
                if (target != null) {
                    if (target instanceof TuskHoleEntity THE && !THE.isVortex() && THE.getUser().equals(this.getSelf())) {
                        this.targetHole = THE;
                    }
                }
            }

        }

        if (this.isInHole()) {
            Vec3 pos = this.getSelf().getPosition(0);
            if (!isClient()) {
                this.sendParticlesIfPossible(this.getSelf().level(),ModParticles.TUSK_HOLE,pos.x,pos.y+0.05F,pos.z,0,0,0);
            } else {
                this.getSelf().level().addParticle(ModParticles.TUSK_HOLE,pos.x,pos.y+0.05F,pos.z,0,0,0);
            }
        }
    }

    public void exitPilot() {
        if (isClient()) {
            this.setAnimation(PowersTusk.PILOT_EXIT);
            this.tryPowerPacket(PowersTusk.PILOT_EXIT);
        } else {
            this.setAnimation(PowersTusk.PILOT_EXIT);
        }
    }

    @Override
    public void updateUniqueMoves() {
        super.updateUniqueMoves();

        switch (this.getActivePower()) {
            case PowersTusk.LEAP_CHARGE -> {
                if (this.getAttackTimeDuring() == NAIL_LAUNCH_DELAY) {
                    this.nailLaunch();
                }
            }
            case PowerIndex.SNEAK_MOVEMENT -> {
                if (this.getAttackTimeDuring() > 30 ||  (this.getSelf().onGround() && this.getAttackTimeDuring() > 2 ) ) {
                    this.setPowerNone();
                }
            }
            case PowersTusk.SHOCKWAVE -> {
                if (this.getAttackTimeDuring() > 10) {
                    this.doShockwave();
                } else {
                    if (!this.getSelf().level().isClientSide()) {
                        if(this.getAttackTimeDuring()%3==0) {
                            ((ServerLevel) this.getSelf().level()).sendParticles(ModParticles.MENACING,
                                    this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                    1, 0.2, 0.2, 0.2, 0.05);
                        }
                    }
                }
            }
            case PowersTusk.SLASH -> updateSlash();
            case PowersTusk.DRILL -> tickDrilling();
            case PowersTusk.BRUSHING -> tickBrushing();
            case PowersTusk.FLATTEN -> {
                if (this.getAttackTimeDuring() > flattenTime) {
                    this.setPowerNone();
                    this.setCooldown(PowerIndex.SKILL_1,160);
                }
            }
            case PowersTusk.ADVANCE -> tickAdvance();
            case PowersTusk.ADVANCE_BARRAGE -> tickBarrage();

            case PowersTusk.DEATH_NAIL -> {
                if (this.getAttackTimeDuring() > 10) {
                    if (!isClient()) {
                        this.deathShot();
                    }
                    this.setAnimation(PowersTusk.FIRE_NAIL);

                    if (deathShot == null) this.setPowerNone();
                }
            }
            case PowersTusk.DEATH_PUNCH -> {
                StandEntity standEntity = this.getStandEntity(this.getSelf());
                if (standEntity instanceof TuskEntity TE && TE.getAct() != 4) {
                    this.setPowerNone();
                }
                if (this.getAttackTimeDuring() == 30) {
                    if (!isClient() && standEntity != null && standEntity.getAnimation() != TuskEntity.SHRINK ) {
                        deathPunch();
                    }
                } else if (this.getAttackTimeDuring() > 40) {
                    deathTarget = null;
                    this.setPowerNone();
                } else {
                    if (standEntity != null && !isClient()) {
                        if (this.attackTimeDuring % 4 == 0) {
                            sendParticlesIfPossible(self.level(), ModParticles.MENACING,
                                    standEntity.getX(), standEntity.getY() + 0.3, standEntity.getZ(),
                                    1, 0.2, 0.2, 0.2, 0.05);
                        }
                    }
                }
            }

            case PowersTusk.WALL_BREAK -> {
                this.setCooldown(PowerIndex.SKILL_1,200);
                if (this.getAttackTimeDuring() == 10) {
                    if (!isClient()) {
                        this.expendNails();
                        this.playSoundIfPossible(this.getSelf().level(), null, this.getSelf().blockPosition(), ModSounds.TUSK_2_SHOOT_EVENT, SoundSource.PLAYERS, 1F, 1F);
                        TuskNailEntity nail = this.shootNail(1F, 0.0F);
                        nail.setExtra(TuskNailEntity.WALL_BREAKER);
                        this.setAnimation(PowersTusk.FIRE_NAIL);
                    }
                    setActivePower(PowersTusk.WALL_BREAK);
                }
            }
            case PowersTusk.WALL_BREAK_2 -> {
                if (this.getAttackTimeDuring() == 20) {
                    if (!isClient()) {
                        wallBreaker();
                    }
                } else if (this.getAttackTimeDuring() > 30) {
                    deathTarget = null;
                    this.setPowerNone();
                }
            }

            case PowersTusk.CHARGE_NAILS -> {
                if (this.nailCharge == getMaxActiveNails() && this.getAttackTimeDuring() > 40) {
                    this.shootRelease();
                }
            }
            case PowersTusk.CHARGE_NAIL -> {
                if (getAttackTimeDuring() > CHARGE_MAX+40) {
                    this.shootRelease();
                }
            }
        }
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int value) {
        switch (move) {

            case PowersTusk.TARGET -> {
                this.setActivePower(PowersTusk.TARGET);
                this.setAttackTime(0);
                Entity target = this.getSelf().level().getEntity(value);
                if (target != null) {
                    this.getSelf().setLastHurtMob(target);
                }
            }

            case PowersTusk.GRAB -> {
                Entity target = this.getSelf().level().getEntity(value);
                if (target instanceof LivingEntity LE && target.isAttackable() && !MainUtil.isBossMob(target)) {
                    this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.TUSK_GRAB_EVENT,SoundSource.PLAYERS,1F,1F);
                    this.setPiloting(0);
                    if (!isClient()) {
                        if (StandDamageEntityAttack(target,LE.getHealth() <= 8 ? LE.getHealth()-1 : 8,0,this.getSelf())) {

                            LE.addEffect(new MobEffectInstance(ModEffects.UNBALANCED,200,2));
                            ((StandUser)LE).roundabout$setDazed((byte)10);
                            LE.setDeltaMovement(Vec3.ZERO);
                            Vec3 pos = this.getSelf().getPosition(0);
                            target.teleportTo(pos.x,pos.y,pos.z);
                        }
                    }
                }
            }

            case PowerIndex.POWER_4 -> {
                if (value != this.act) {
                    if (this.isInHole()) {
                        this.setPiloting(0);
                    }
                    this.setAct(value,true);
                    this.setCooldown(PowerIndex.SKILL_4, 50);
                }
            }
            case PowerIndex.EXTRA -> this.nailCharge = value;

            case PowersTusk.REVERSE -> {
                if (!isClient()) {
                    Entity entity = this.getSelf().level().getEntity(value);
                    if (entity instanceof LivingEntity LE && LE.hasEffect(ModEffects.INFINITE_SPIN)) {
                        this.getSelf().level().playSound(null, this.getSelf().blockPosition(), ModSounds.TUSK_REVERSE_EVENT, SoundSource.PLAYERS, 1F, 1F);
                        LE.removeEffect(ModEffects.INFINITE_SPIN);

                        if (entity.is(this.getSelf())) {
                            this.setInfiniteSpin(0);
                            if (this.getSelf() instanceof Player P) {
                                S2CPacketUtil.sendIntPowerDataPacket(P, PowersTusk.REVERSE, 0);
                            }
                        }

                    }
                }
            }
        }
        return super.tryIntPower(move, forced, value);
    }


    private BlockHitResult blockHitResult = null;
    public void startWallBreaker(BlockHitResult bhs) {
        if (!isClient()) {
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendIntPowerDataPacket(P, PowersTusk.WALL_BREAK_2, 0);
            }
            this.setActivePower(PowersTusk.WALL_BREAK_2);
            this.setAttackTimeDuring(0);

            this.getStandUserSelf().roundabout$summonStand(this.getSelf().level(),true,false);
            StandEntity stand = this.getStandEntity(this.getSelf());
            if (stand != null) {
                if (stand instanceof FollowingStandEntity FSE) {
                    FSE.setOffsetType(OffsetIndex.LOOSE);
                }
                stand.setPos(bhs.getLocation());
                Vec2 rot = MainUtil.getRotationsBetween(stand.getPosition(0),bhs.getLocation());
                stand.setXRot(rot.x);
                stand.setYRot(rot.y);
                stand.setAnimation(TuskEntity.WALL_BREAKER);
            }
        }

        blockHitResult = bhs;
    }
    public void wallBreaker() {
        if (!isClient()) {
            BlockPos blockPos = blockHitResult.getBlockPos();
            Direction dir = blockHitResult.getDirection().getOpposite();

            BlockPos start = alignBlockPos(blockPos,0,-1,-1,dir);
            BlockPos end = alignBlockPos(blockPos,2,1,1,dir);
            for(int i=0;i<3;i++) {
                for (int x = -1; x < 2; x++) {
                    for (int y = -1; y < 2; y++) {
                        BlockPos delta = alignBlockPos(blockPos,i,x,y,dir);
                        BlockState state = this.getSelf().level().getBlockState(delta);
                        BlockHitResult blockHitResult = new BlockHitResult(delta.getCenter(),dir,delta,false);
                        if (!state.isAir()
                                && MainUtil.isDestructible(this.getSelf().level(),blockPos,state)
                                && MainUtil.canPlaceOnClaim((Player)this.getSelf(),blockHitResult)) {
                            ReturningObjectEntity ret = new ReturningObjectEntity(ModEntities.RETURNING_OBJECT,this.getSelf().level(),delta,start,end);
                            ret.setPos(delta.getCenter());
                            Vec3 kbDir = alignBlockPos(blockPos,0,0,0,dir).getCenter().subtract(alignBlockPos(blockPos,1,0,0,dir).getCenter()).normalize().reverse();
                            kbDir.offsetRandom(this.getSelf().getRandom(), 1);
                            double randx = (Math.random()*2F-1F)*0.3F;
                            double randy = (Math.random()*2F-1F)*0.3F;
                            double randz = (Math.random()*2F-1F)*0.3F;
                            MainUtil.takeKnockbackWithY(ret, 0.8F ,kbDir.x+randx,kbDir.y+randy,kbDir.z+randz);
                            ret.setLifetime(100);
                            ret.setState(state);
                            this.getSelf().level().addFreshEntity(ret);
                            this.getSelf().level().destroyBlock(delta,false);
                            this.getSelf().level().updateNeighborsAt(delta, Blocks.AIR);

                        }
                    }
                }
            }
        }
    }

    private BlockPos alignBlockPos(BlockPos blockPos,int i, int x, int y, Direction dir) {
        Pair<Direction,Direction> args = switch (dir) {
            case NORTH,SOUTH -> NORTHSOUTH;
            case EAST,WEST -> EASTWEST;
            case UP,DOWN -> UPDOWN;
        };

        BlockPos delta = blockPos.relative(dir, i);

        Direction dirX = switch (x) {
            case -1 -> args.getA();
            case 1 -> args.getA().getOpposite();
            default -> null;
        };
        if (dirX != null) {
            delta = delta.relative(dirX);
        }

        Direction dirY = switch (y) {
            case -1 -> args.getB();
            case 1 -> args.getB().getOpposite();
            default -> null;
        };
        if (dirY != null) {
            delta = delta.relative(dirY);
        }
        return delta;
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case PowersTusk.SYNC_NAILS -> {
                int x = data/1000000;
                int y = (data/1000)%1000;
                int z = data%1000;
                this.setNailColor(x/255.0F,y/255.0F,z/255.0F);
            }
            case PowersTusk.ADVANCE_BARRAGE -> {
                this.setActivePower(PowersTusk.ADVANCE_BARRAGE);
                this.setAttackTimeDuring(0);
                this.setAttackTime(0);
                this.setAttackTimeMax(80);
            }
            case PowersTusk.DEATH_PUNCH -> {
                this.deathTarget = this.getSelf().level().getEntity(data);
            }
            case PowersTusk.REVERSE -> {
                this.setInfiniteSpin(0);
            }
            case PowersTusk.WALL_BREAK_2 -> {
                this.setActivePower(PowersTusk.WALL_BREAK_2);
                this.setAttackTimeDuring(0);
            }
            case PowersTusk.WARP -> {
                if (data == -1) {
                    if (this.getPilotingStand() instanceof TuskHoleEntity THE) {
                        THE.resetTime();
                    }
                } else {
                    Entity e = this.getSelf().level().getEntity(data);
                    if (e instanceof TuskHoleEntity THE) {
                        this.lastHole = THE;
                    }
                }
            }
        }
        super.updatePowerInt(activePower, data);
    }

    @Override
    public boolean interceptDamageEvent(DamageSource $$0, float $$1) {
        if (this.getAct() == 3 && this.getActivePower() == PowersTusk.FLATTEN ) { // MainUtil.isSpecialDamagE(DamageSource d)
            return !MainUtil.isSpecialDamage($$0);
        }
        return false;
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        context.blit(StandIcons.TUSK_ACTS,leftPos+7,topPos+80,0,90,168,68);

        List<AbilityIconInstance> $$1 = Lists.newArrayList();

        byte isAct1 = this.getAct() == 1 || level >= 6 ? level : 0;
        int toeLevel = bypass ? 3 : Math.min(level,3);


        String charge = "charge";
        if (this.isInfiniteSpinning()) {
            charge = "charge_4";
        }
        ResourceLocation chargeIcon = this.getAct() == 4 ? StandIcons.TUSK_SHOOT_4 : StandIcons.TUSK_SHOOT_2;
        $$1.add(drawSingleGUIIcon(context,18,leftPos+10,topPos+82,4, "ability.roundabout.tusk_"+charge,
                this.isInfiniteSpinning() ? "instruction.roundabout.press_attack" : "instruction.roundabout.hold_attack", chargeIcon,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+10,topPos+101,0, "ability.roundabout.tusk_change_modes",
                "instruction.roundabout.press_skill", StandIcons.TUSK_SHOOT_MODE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+10,topPos+120,6, "ability.roundabout.tusk_act_change",
                "instruction.roundabout.press_skill", StandIcons.TUSK_ICONS[this.getAct()],4,level,bypass));


        $$1.add(drawSingleGUIIcon(context,18,leftPos+31,topPos+82,level < 4 ? 1 : 6, "ability.roundabout.tusk_saw",
                "instruction.roundabout.press_attack", StandIcons.TUSK_SLASH,0,isAct1,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+31,topPos+101,level < 4 ? 1 : 6, "ability.roundabout.tusk_shockwave",
                "instruction.roundabout.press_skill", StandIcons.TUSK_SHOCKWAVE,1,isAct1,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+31,topPos+120,level < 4 ? 1 : 6, "ability.roundabout.tusk_leap_"+toeLevel,
                "instruction.roundabout.press_skill_crouch", StandIcons.TUSK_NAILLEAP,3,isAct1,bypass));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+50,topPos+82,level < 4 ? 1 : 6, "ability.roundabout.tusk_blast",
                "instruction.roundabout.hold_attack", StandIcons.TUSK_SHOOT_1,0,isAct1,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+50, topPos+101,level < 4 ? 1 : 6, "ability.roundabout.tusk_spinthrow",
                "instruction.roundabout.press_skill_crouch", StandIcons.TUSK_SPINTHROW,1,isAct1,bypass));


        $$1.add(drawSingleGUIIcon(context,18,leftPos+71,topPos+82, 4, "ability.roundabout.tusk_drill",
                "instruction.roundabout.hold_attack", StandIcons.TUSK_DRILL,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+71,topPos+101, 4, "ability.roundabout.tusk_target",
                "instruction.roundabout.press_skill", StandIcons.TUSK_TARGET,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+71,topPos+120, 4, "ability.roundabout.tusk_brush",
                "instruction.roundabout.press_skill", StandIcons.TUSK_DRILL_BRUSH,1,level,bypass));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+90,topPos+82, 5, "ability.roundabout.tusk_ball_bridge",
                "instruction.roundabout.press_skill_steel", StandIcons.TUSK_BALL_BRIDGE,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+90,topPos+101, 4, "ability.roundabout.tusk_destruction",
                "instruction.roundabout.press_skill_crouch", StandIcons.THE_WORLD_IMPALE,2,level,bypass));

        $$1.add(drawSingleGUIIcon(context, 18, leftPos+111, topPos+82, 6, "ability.roundabout.tusk_focus",
                "instruction.roundabout.press_attack", StandIcons.TUSK_FOCUS,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+111,topPos+101,6, "ability.roundabout.tusk_flatten",
                "instruction.roundabout.press_skill", StandIcons.TUSK_FLATTEN,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+111,topPos+120,6, "ability.roundabout.tusk_grab",
                "instruction.roundabout.press_skill_hole", StandIcons.TUSK_GRASP,2,level,bypass));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+130,topPos+82,6, "ability.roundabout.tusk_warp",
                "instruction.roundabout.press_skill", StandIcons.TUSK_WORMHOLE,4,level,bypass));


        $$1.add(drawSingleGUIIcon(context,18,leftPos+151,topPos+82,7, "ability.roundabout.tusk_advance",
                "instruction.roundabout.press_attack", StandIcons.TUSK_ADVANCE,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+151,topPos+101,7, "ability.roundabout.tusk_inverse",
                "instruction.roundabout.press_skill_crouch", StandIcons.TUSK_OPPOSITE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+151,topPos+120,7, "ability.roundabout.tusk_wall_breaker",
                "instruction.roundabout.press_skill", StandIcons.TUSK_WALL_BREAKER,1,level,bypass));

        return $$1;
    }

    @Override
    public byte getMaxLevel() {
        return 7;
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {


        setSkillIcon(context,x,y,1,switch(act) {
            case 2 -> this.getActivePower() == PowersTusk.CHARGE_NAIL ? (canExecuteMoveWithLevel(5) ? StandIcons.TUSK_BALL_BRIDGE : StandIcons.LOCKED)  : (this.isBrushable()  ? StandIcons.TUSK_DRILL_BRUSH : StandIcons.TUSK_TARGET);
            case 3 -> StandIcons.TUSK_FLATTEN;
            case 4 -> StandIcons.TUSK_WALL_BREAKER;
            default -> this.isHoldingSneak() ? StandIcons.TUSK_SPINTHROW : StandIcons.TUSK_SHOCKWAVE;
        }, (act == 2 && !isCharging() ) ? PowerIndex.NO_CD : PowerIndex.SKILL_1);

        if (this.getAct() == 3 && this.isInHole()) {
            setSkillIcon(context,x,y,2,StandIcons.TUSK_GRASP,PowerIndex.SKILL_3);
        } if (this.isHoldingSneak() && (this.getAct() == 2 || this.getAct() == 3) ) {
            setSkillIcon(context,x,y,2, this.getStandUserSelf().roundabout$getUniqueStandModeToggle() ? StandIcons.THE_WORLD_IMPALE : StandIcons.THE_WORLD_GUARD ,PowerIndex.NO_CD);
        } else {
            ResourceLocation melee = StandIcons.TUSK_SLASH;
            ResourceLocation ranged = StandIcons.TUSK_SHOOT_1;
            switch (act) {
                    case 1 -> {
                        melee = StandIcons.TUSK_SLASH;
                        ranged = StandIcons.TUSK_SHOOT_1;
                    }
                    case 2 -> {
                        melee = StandIcons.TUSK_DRILL;
                        ranged = StandIcons.TUSK_SHOOT_2;
                    }

                    case 3 -> {
                        melee = StandIcons.TUSK_FOCUS;
                        ranged = StandIcons.TUSK_SHOOT_2;
                    }
                    case 4 -> {
                        melee = StandIcons.TUSK_ADVANCE;
                        ranged = StandIcons.TUSK_SHOOT_4;
                    }
                };
            setSkillIcon(context,x,y,2,
                    this.getMode() == RANGED ? ranged : melee, PowerIndex.NO_CD);
        }


        if (this.getAct() == 1 && isHoldingSneak()) {
            setSkillIcon(context,x,y,3,StandIcons.TUSK_NAILLEAP,PowerIndex.GLOBAL_DASH);
        } else if (this.getAct() == 3 && isInHole()) {
            setSkillIcon(context,x,y,3,StandIcons.TUSK_WORMHOLE,PowerIndex.NO_CD);
        } else if (this.getAct() == 4 && isHoldingSneak()) {
            setSkillIcon(context,x,y,3,StandIcons.TUSK_OPPOSITE,PowerIndex.NO_CD);
        } else {
            setSkillIcon(context,x,y,3,StandIcons.DODGE,PowerIndex.GLOBAL_DASH);
        }

        LockedOrNot(context,x,y,4,StandIcons.TUSK_ICONS[this.getAct()],PowerIndex.SKILL_4,6);

        super.renderIcons(context, x, y);
    }


    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {
            case SKILL_1_NORMAL, SKILL_1_CROUCH -> {
                switch (this.getAct()) {
                    case 1 -> {
                        if (this.isHoldingSneak()) {
                            clientSpinLaunch();
                        } else {
                            this.clientShockwave();
                        }
                    }
                    case 2 ->{
                        if (this.isCharging() && canBridge() && !onCooldown(PowerIndex.SKILL_1)) {
                            clientBridge();
                        } else if (isBrushable()) {
                            clientBrushing();
                        } else {
                            clientTarget();
                        }
                    }
                    case 3 -> clientFlatten();
                    case 4 -> clientWallBreaker();
                }
            }
            case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                if (isInHole()) {
                    clientGrabEntity();
                } else if (this.isHoldingSneak() && (this.getAct() == 2 || this.getAct() == 3) ) {
                    clientChangeDestruction();
                } else {
                    clientChangeModes();
                }
            }
            case SKILL_3_NORMAL -> {
                if (this.getAct() == 3 && this.canWarpHoles()) {
                    clientWarpHoles();
                    return;
                }
            }
            case SKILL_3_CROUCH -> {
                if (this.getAct() == 1) {
                    clientLaunch();
                    return;
                } else if (this.getAct() == 3 && this.canWarpHoles()) {
                    clientWarpHoles();
                } else if (this.getAct() == 4) {
                    clientReverse();
                } else if (canDash()) {
                    dash();
                }
            }
            case SKILL_4_NORMAL, SKILL_4_CROUCH -> clientChangeActs();
        }

        if (canDash()) {
            super.powerActivate(context);
        }
    }

    public boolean canDash() {
        return this.nailCharge <= 5 && !isInHole() && this.getActivePower() != PowersTusk.FLATTEN && !isInHole();
    }


    public boolean canLaunchItem(ItemStack itemStack) {
        return itemStack.is(Items.IRON_NUGGET)
                || itemStack.is(Items.GOLD_NUGGET)
                || itemStack.is(Items.FLINT)
                || itemStack.is(ModItems.SNIPER_AMMO)
                || itemStack.is(ModItems.TOMMY_AMMO)
                || itemStack.is(ModItems.SNUBNOSE_AMMO);
    }
    public void clientSpinLaunch() {
        if (!onCooldown(PowerIndex.SKILL_1) && hasNail() && !isCharging()) {
            if (this.getSelf() instanceof Player P) {
                IPlayerEntity IPE = (IPlayerEntity) P;
                if (canLaunchItem(IPE.roundabout$getForRealMainHand())
                    || canLaunchItem(IPE.roundabout$getForRealOffHand())) {
                    tryPower(PowersTusk.SPIN_LAUNCH);
                    tryPowerPacket(PowersTusk.SPIN_LAUNCH);
                }
            }
        }
    }
    public void spinLaunch() {
        this.setAnimation(PowersTusk.SPIN_LAUNCH);
        this.getSelf().level().playSound(null,getSelf().blockPosition(),ModSounds.TUSK_SPIN_THROW_EVENT,SoundSource.PLAYERS,1F,1F);

        this.addEXP(1);

        this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.BLOCK_THROW_EVENT,SoundSource.PLAYERS,0.5F,0.9F+(float)(Math.random()*0.2F));
        this.setCooldown(PowerIndex.SKILL_1,50);
        ItemStack itemStack = null;
        if (this.getSelf() instanceof Player P) {
            IPlayerEntity IPE = (IPlayerEntity) P;
            if (canLaunchItem(IPE.roundabout$getForRealMainHand())) {
                itemStack = IPE.roundabout$getForRealMainHand();
            } else if (canLaunchItem(IPE.roundabout$getForRealMainHand())) {
                itemStack = IPE.roundabout$getForRealOffHand();
            }

            if (itemStack != null) {
                if (!P.isCreative()) {itemStack.shrink(1);}

                ThrownObjectEntity.throwAnObject(this.getSelf(),false,new ItemStack(itemStack.getItem(),1),
                        0.05F,0.05F,0.5F,0.8F,-3F,
                        false, ThrownObjectEntity.SPINTHROW,
                        this.getSelf().getViewXRot(0),this.getSelf().getViewYRot(0),this.getSelf().getEyePosition(),
                        false,1,false);
            }
        }
    }

    public void clientShockwave() {
        if (!onCooldown(PowerIndex.SKILL_1) && hasNail() && !isCharging() )  {
            tryPower(PowersTusk.SHOCKWAVE);
            tryPowerPacket(PowersTusk.SHOCKWAVE);
        }
    }

    public List<Entity> ShockwaveHitbox(List<Entity> entities) {
        List<Entity> hitEntities = new ArrayList<>(entities){};
        Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();

        for (Entity value : entities) {
            if (value.isInvulnerable() || ((!value.isAttackable() || !MainUtil.isStandPickable(value)) && !(value instanceof StandEntity)) || !value.isAlive() || (this.self.isPassenger() && this.self.getVehicle().getUUID() == value.getUUID())
                    || (value instanceof StandEntity SE && SE.getUser() != null && SE.getUser().getUUID() == this.self.getUUID())) {
                hitEntities.remove(value);
            } else {
                int angle = 100;
                Vec2 lookVec = new Vec2(getLookAtEntityYaw(self, value), getLookAtEntityPitch(self, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (!(angleDistance(lookVec.x, self.getYHeadRot() % 360f) <= angle && angleDistance(lookVec.y, self.getXRot()) <= angle)) {
                    hitEntities.remove(value);
                }
            }
        }
        List<Entity> hitEntities2 = new ArrayList<>(hitEntities) {
        };
        for (Entity value : hitEntities) {
            if (value instanceof StandEntity SE && SE.getUser() != null) {
                for (Entity value2 : hitEntities) {
                    if (value2.is(SE.getUser())) {
                        hitEntities2.remove(value);
                    }
                }
            }
        }
        return hitEntities2;
    }

    public void doShockwave() {
        this.setPowerNone();
        this.setActivePowerPhase((byte)2);
        this.setAttackTime(0);
        this.setAttackTimeMax(40);
        if (!isClient()) {

            float reach = 5F;
            float half = reach/2;
            Vec3 start = this.getSelf().getEyePosition();
            Vec3 mid = start.add(this.getSelf().getLookAngle().multiply(half,half,half));
            Vec3 end =  start.add(this.getSelf().getLookAngle().multiply(reach,reach,reach));

            int max = 20;
            for (int i=0;i<max;i++) {
                Vec3 delta = start.lerp(end,(float)i/max);
                spawnParticles(delta.x, delta.y, delta.z);
            }

            List<Entity> targets = ShockwaveHitbox(DamageHandler.genHitbox(self, mid.x, mid.y,
                    mid.z, half, half, half));

            for (Entity target :targets) {
                if (StandDamageEntityAttack(target,getReducedDamage(target)? 2.0F : 4.0F,1.4F,this.getSelf())) {
                    if (target instanceof LivingEntity LE) {
                        if (MainUtil.getMobBleed(LE)) {
                            MainUtil.makeBleed(LE,0,100,this.getSelf());
                        }
                    }
                    addEXP(1);
                } else {
                    if (target instanceof LivingEntity LE) {
                        if (LE.isBlocking()) {
                            MainUtil.knockShieldPlusStand(target,60);
                        }
                    }
                }
            }
        }
    }
    private void spawnParticles(double x, double y, double z) {
        Vector3f color = Math.random() > 0.5 ? new Vector3f(0.85F,0.85F,1F) :  new Vector3f(62 / 255F, 180 / 255F, 202 / 255F);
        BlockPos blockPos = new BlockPos((int)x,(int)y,(int)z);
        for(int i=0;i<4;i++) {
            if (!this.getSelf().level().getBlockState(blockPos).isSolid()) {

                blockPos = blockPos.below();
            } else {
                break;
            }
        }
        BlockState blockState = this.getSelf().level().getBlockState(blockPos);
        if (!blockState.isAir()) {
            ((ServerLevel) this.getSelf().level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, blockState), x, blockPos.getY() + 0.8, z,
                    0, 0, 0, 0, 0);

            float n = 0;
            while (n < 1.3 && Math.random()>0.5F) {
                ((ServerLevel) this.getSelf().level()).sendParticles(new DustParticleOptions(color, 1f),
                        x, blockPos.getY() + 1.1 + n, z,
                        0, 1, 1, 1, 0);
                ((ServerLevel) this.getSelf().level()).sendParticles(new DustParticleOptions(color, 1f),
                        x, blockPos.getY() + 1.1 + n/2, z,
                        0, 1, 1, 1, 0);
                n+=0.3F;
            }
        }

    }


    public void clientLaunch() {
        if (!onCooldown(PowerIndex.GLOBAL_DASH) && this.getSelf().onGround() && this.hasNail() && this.nailCharge <= 5) {
            tryPower(PowerIndex.SNEAK_MOVEMENT);
            tryPowerPacket(PowerIndex.SNEAK_MOVEMENT);
        }
    }

    @Override
    public boolean setPowerSneakMovement(int lastMove) {
        if (canExecuteMoveWithLevel(2)) {
            nailLaunch();
        } else {
            this.playSoundIfPossible(this.getSelf().level(),null,this.getSelf().blockPosition(),ModSounds.TUSK_1_CHARGE_EVENT,SoundSource.PLAYERS,1F,1F);
            this.setAttackTime(0);
            this.setAttackTimeDuring(0);
            this.setActivePower(PowersTusk.LEAP_CHARGE);
        }
        return true;
    }

    private void nailLaunch() {
        this.setActivePower(PowerIndex.SNEAK_MOVEMENT);
        this.setAttackTimeDuring(0);
        this.setCooldown(PowerIndex.GLOBAL_DASH,200);

        setAnimation(PowerIndex.SNEAK_MOVEMENT);
        this.getSelf().level().playSound(null,getSelf().blockPosition(),ModSounds.TUSK_LEAP_EVENT,SoundSource.PLAYERS,1F,1F);
        this.getStandUserSelf().roundabout$setLeapTicks(60);
        this.getStandUserSelf().roundabout$setLeapIntentionally(true);
        if (this.isClient()) {
            Vec3 look = this.getSelf().getLookAngle().multiply(1, 0, 1).normalize().reverse();
            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 1.3, look.x*2, -3, look.z*2);
        }
    }

    private Entity getHoleTarget() {
        Entity target = MainUtil.getTargetEntity(this.getSelf(),15,10);
        if (target instanceof LivingEntity LE) {
            if (LE.isInvisible()) {
                return null;
            }
        }
        return target;
    }

    public void clientTarget() {
        Entity target = getHoleTarget();
        if (target != null) {
            int id = target.getId();
            tryIntPower(PowersTusk.TARGET,true,id);
            tryIntPowerPacket(PowersTusk.TARGET,id);
        }
    }

    private BlockHitResult getLookedBlock() {
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 5, vec3d2.y * 5, vec3d2.z * 5);
        return this.getSelf().level().clip(new ClipContext(vec3d, vec3d3,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));
    }
    public boolean isBrushable() {
        return this.getSelf().level().getBlockState(getLookedBlock().getBlockPos()).getBlock() instanceof BrushableBlock;
    }

    public void clientBrushing() {
        if (!onCooldown(PowerIndex.SKILL_1)) {
            tryPower(PowersTusk.BRUSHING);
            tryPowerPacket(PowersTusk.BRUSHING);
        }
    }
    public void tickBrushing() {
        if (this.isBrushable()) {
            BlockHitResult blockHitResult = this.getLookedBlock();
            BlockEntity blockEntity = this.getSelf().level().getBlockEntity(blockHitResult.getBlockPos());

            BlockPos blockPos = blockHitResult.getBlockPos();
            Direction direction = getLookedBlock().getDirection();
            BlockPos offset = blockPos.offset(direction.getStepX(),direction.getStepY(),direction.getStepZ());

            if (blockEntity instanceof BrushableBlockEntity BBE && this.getSelf().level().getBlockState(offset).isAir()) {

                if (this.getSelf().tickCount%3 == 0) {
                    spawnDustParticles(this.getSelf().level(), blockHitResult, blockEntity.getBlockState(), this.getSelf().getViewVector(0), this.getSelf().getMainArm());
                }

                if (BBE.brush(this.getSelf().level().getGameTime(),(Player)this.getSelf(),direction) ) {
                    this.setCooldown(PowerIndex.SKILL_1,60);
                    this.setPowerNone();
                }
                return;
            }
        }
        this.setCooldown(PowerIndex.SKILL_1,40);
        this.setPowerNone();
    }
    public void spawnDustParticles(Level level, BlockHitResult blockHitResult, BlockState blockState, Vec3 vec3, HumanoidArm humanoidArm) {
        int i = humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
        int j = level.getRandom().nextInt(7, 12);
        BlockParticleOption blockParticleOption = new BlockParticleOption(ParticleTypes.BLOCK, blockState);
        Direction direction = blockHitResult.getDirection();
        Vec3 delta = switch (direction) {
            case DOWN,UP -> new Vec3(vec3.z(), 0.0, -vec3.x);
            case NORTH -> new Vec3(1.0, 0.0, -0.1);
            case SOUTH -> new Vec3(-1.0, 0.0, 0.1);
            case WEST -> new Vec3(-0.1, 0.0, -1.0);
            case EAST -> new Vec3(0.1, 0.0, 1.0);
        };

        Vec3 vec32 = blockHitResult.getLocation();
        for (int k = 0; k < j; ++k) {
            level.addParticle(blockParticleOption, vec32.x - (double)(direction == Direction.WEST ? 1.0E-6f : 0.0f), vec32.y, vec32.z - (double)(direction == Direction.NORTH ? 1.0E-6f : 0.0f), delta.x() * (double)i * 3.0 * level.getRandom().nextDouble(), 0.0, delta.z() * (double)i * 3.0 * level.getRandom().nextDouble());
        }
    }

    public boolean isBridgeItem(Item i) {
        return i.equals(Items.IRON_INGOT)
               /* || i.equals(Items.GOLD_INGOT)
                || i.equals(Items.NETHERITE_INGOT)
                || i.equals(ModItems.METEORITE_INGOT)*/;
    }
    public boolean isBridgeItem(ItemStack i) {return isBridgeItem(i.getItem());}
    public boolean canBridge() {
        return this.getAttackTimeDuring() >= CHARGE_MAX && ( isBridgeItem(this.getSelf().getMainHandItem()) || isBridgeItem(this.getSelf().getOffhandItem()) );
    }

    public void clientBridge() {
        tryPower(PowersTusk.BRIDGE);
        tryPowerPacket(PowersTusk.BRIDGE);
    }

    public void clientWarpHoles() {
        tryPower(PowersTusk.WARP);
        tryPowerPacket(PowersTusk.WARP);
    }

    public void clientGrabEntity() {
        Entity grabEntity = this.getGrabEntity();
        if (this.canGrab() && grabEntity != null) {
            tryIntPower(PowersTusk.GRAB,true,grabEntity.getId());
            tryIntPowerPacket(PowersTusk.GRAB,grabEntity.getId());
        }
    }

    public void clientFlatten() {
        if (canFlatten()) {
            if (!onCooldown(PowerIndex.SKILL_1)) {
                tryPower(PowersTusk.FLATTEN);
                tryPowerPacket(PowersTusk.FLATTEN);
            }
        }
    }

    public void clientChangeActs() {
        if (!onCooldown(PowerIndex.SKILL_4) && this.getActivePower() != PowersTusk.FLATTEN && this.canExecuteMoveWithLevel(6)) {
            ClientUtil.openTuskActScreen();
        }
    }

    public float getNailDamage(TuskNailEntity nail, Entity target, int act) {
        boolean bl = MainUtil.getReducedDamage(target);
        float damage = switch (act) {
            case 1 -> bl ? 0.7F : 3.0F;
            case 2,3 -> bl ? 2.4F : 5F;
            case 4 -> bl ? 2 : 4;
            default -> 1.0F;
        };
        if (nail.getAct() == 1 && nail.isWeaker()) {
            damage *= 0.5F;
        }
        if (nail.getExtra() == TuskNailEntity.REDUCED) {
            damage *= 0.3F;
        } else if (nail.getExtra() == TuskNailEntity.GOLDEN) {
            damage *= 1.5F;
        }
        return damage;
    }
    public float getRadialDamage(Entity target, TuskNailEntity nail) {
        boolean bl = MainUtil.getReducedDamage(target);
        float damage = switch (nail.getAct()) {
            case 2 -> bl ? 1F : 4F;
            case 3 -> bl ? 1.5F : 4F;
            default -> 0F;
        };
        return damage;
    }
    public float getHoleDamage(Entity target) {
        return MainUtil.getReducedDamage(target) ? 1.5F : 4.0F;
    }




    private byte mode = MELEE;
    public byte getMode() {
        return mode;
    }
    private static final byte
        MELEE = (byte) 1,
        RANGED = (byte) 2;
    public void clientChangeModes() {
        if (this.mode == MELEE) {
            this.mode = RANGED;
        } else {
            this.mode = MELEE;
        }
        this.self.playSound(ModSounds.D4C_MENU_BLOCK_START_EVENT, 200F, 0.8F);
        setPowerNone();
        tryPowerPacket(PowerIndex.NONE);
    }

    public void clientChangeDestruction() {
        boolean enabled = this.getStandUserSelf().roundabout$getUniqueStandModeToggle();
        this.getStandUserSelf().roundabout$setUniqueStandModeToggle(!enabled);
        this.tryPowerPacket(PowersTusk.CHANGE_DESTRUCTION);
        if (this.getSelf() instanceof Player P) {
            Component text = Component.translatable("text.roundabout.tusk_destruction_on").withStyle(ChatFormatting.AQUA);
            if (enabled) {
                text = Component.translatable("text.roundabout.tusk_destruction_off").withStyle(ChatFormatting.AQUA);
            }
            P.displayClientMessage(text,true);
        }
        this.self.playSound(ModSounds.D4C_MENU_BLOCK_START_EVENT, 200F, 0.8F);
    }

    public boolean renderDrill() {
        return this.getAct() > 1 && this.hasNail();
    }
    public boolean canAttack(){
        if (this.getAttackTimeDuring() <= -1) {
            return this.getActivePowerPhase() < this.getActivePowerPhaseMax() || this.getAttackTime() >= this.getAttackTimeMax();
        }
        return false;
    }


    @Override
    public boolean interceptGuard() {return this.isCharging() || (this.getSelf().isCrouching() && this.getAct() != 4 && this.getMode() == MELEE);}
    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (this.getAct() != 4 && getSelf().isCrouching()) {
            BlockHitResult result = this.getLookedBlock();
            BlockPos pos = result.getBlockPos();
            BlockState blockState = getSelf().level().getBlockState(pos);
            if (!blockState.isAir() && getSelf() instanceof Player P) {
                if (getAct() == 1) {
                    if ( AccessAxeItem.getStrippables().containsKey(blockState.getBlock()) ) {
                        Optional<BlockState> stripped = getStripped(blockState);
                        if (stripped.isPresent()) {
                            this.tryBlockPosPowerPacket(PowersTusk.STRIPPING,pos);
                        }
                    }
                } else if (getAct() >= 2) {
                    Optional<BlockState> weathering = WeatheringCopper.getPrevious(blockState);
                    Optional<BlockState> wax = Optional.ofNullable((Block)((BiMap) HoneycombItem.WAX_OFF_BY_BLOCK.get()).get(blockState.getBlock())).map((block) -> block.withPropertiesOf(blockState));
                    if (weathering.isPresent() || wax.isPresent()) {
                        this.tryBlockPosPowerPacket(PowersTusk.STRIPPING,pos);
                    }
                }
            }

        }
        return false;
    }

    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos pos) {
        switch (move) {
            case PowersTusk.STRIPPING -> {
                if (!isClient()) {
                    BlockState blockState = getSelf().level().getBlockState(pos);
                    if (!blockState.isAir() && getSelf() instanceof Player P) {
                        if (getAct() == 1) {
                            if ( AccessAxeItem.getStrippables().containsKey(blockState.getBlock()) ) {
                                Optional<BlockState> stripped = getStripped(blockState);
                                if (stripped.isPresent()) {
                                    getSelf().level().playSound(null, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 1.0F, 1.0F);
                                    getSelf().level().setBlock(pos, stripped.get(), 11);
                                    getSelf().level().gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(P, stripped.get()));
                                }
                            }
                        } else if (getAct() >= 2) {
                            Optional<BlockState> weathering = WeatheringCopper.getPrevious(blockState);
                            Optional<BlockState> wax = Optional.ofNullable((Block) ((BiMap) HoneycombItem.WAX_OFF_BY_BLOCK.get()).get(blockState.getBlock())).map((block) -> block.withPropertiesOf(blockState));
                            Optional<BlockState> optional = Optional.empty();
                            if (weathering.isPresent()) {
                                getSelf().level().playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS, 1.0F, 1.0F);
                                getSelf().level().levelEvent(P, 3005, pos, 0);
                                optional = weathering;
                            } else if (wax.isPresent()) {
                                getSelf().level().playSound(null, pos, SoundEvents.AXE_WAX_OFF, SoundSource.BLOCKS, 1.0F, 1.0F);
                                getSelf().level().levelEvent(P, 3004, pos, 0);
                                optional = wax;
                            }

                            if (optional.isPresent()) {
                                getSelf().level().setBlock(pos, optional.get(), 11);
                                 getSelf().level().gameEvent(GameEvent.BLOCK_CHANGE,pos , GameEvent.Context.of(P, optional.get()));
                            }
                        }
                    }

                }
            }
        }
        return super.tryBlockPosPower(move, forced, pos);
    }

    private Optional<BlockState> getStripped(BlockState blockState) {
        return Optional.ofNullable(AccessAxeItem.getStrippables().get(blockState.getBlock())).map((block) -> block.defaultBlockState().setValue(RotatedPillarBlock.AXIS, blockState.getValue(RotatedPillarBlock.AXIS)));
    }

    @Override
    public boolean canCombatModeUse(ItemStack stack) {return !isCharging();}

    @Override public boolean onClickRelease() {return true;}
    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (isPiloting()) {
            if (keyIsDown) {
                if (this.hasNail() && this.nailFireDelay == 0) {
                    tryPower(PowersTusk.CHARGE_NAIL);
                    tryPowerPacket(PowersTusk.CHARGE_NAIL);
                }
            } else {
                shootRelease();
            }
            return;
        }
        if (canExecuteMoveWithLevel(3) && this.getActivePower() == PowerIndex.SNEAK_MOVEMENT && !isHoldingSneak()) {
            if (keyIsDown && this.getAttackTimeDuring() > 10 && !onCooldown(PowerIndex.SKILL_EXTRA)) {
                tryPower(PowersTusk.FIRE_EXTRA_NAILS);
                tryPowerPacket(PowersTusk.FIRE_EXTRA_NAILS);
            }
        } else {
            if (this.getMode() == RANGED && !this.getSelf().isUsingItem()) {
                buttonInputShoot(keyIsDown, options);
            } else {
                switch (this.act) {
                    case 1 -> buttonInputSlash(keyIsDown, options);
                    case 2 -> buttonInputDrill(keyIsDown, options);
                    case 3 -> buttonInputWarp(keyIsDown, options);
                    case 4 -> buttonInputAdvance(keyIsDown, options);
                }
            }
        }

    }


    public void buttonInputSlash(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if (canAttack()) {
                this.tryPower(PowersTusk.SLASH);
                tryPowerPacket(PowersTusk.SLASH);
            }
        }
    }

    public void setPowerSlash() {
        if (this.activePowerPhase >= 2){
            this.activePowerPhase = 1;
        } else {
            this.activePowerPhase++;
            if (this.activePowerPhase == 2) {
                this.attackTimeMax= 30;
            } else {
                this.attackTimeMax= 20;
            }
        }
        this.attackTimeDuring = 0;
        this.setActivePower(PowersTusk.SLASH);
        this.setAttackTime(0);
    }

    public void updateSlash() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > this.attackTimeMax) {
                this.attackTime = -1;
                this.attackTimeMax = 0;
                this.setPowerNone();
            } else {
                if ((this.attackTimeDuring == 5 && this.activePowerPhase == 1)
                        || this.attackTimeDuring == 8) {
                    beginSlashAttack();
                }
            }
        }
    }

    public void beginSlashAttack() {
        if (this.getSelf() instanceof Player){
          //  this.setAnimation(PowersTusk.SLASH);
            this.getSelf().swing(InteractionHand.MAIN_HAND);
            if (isPacketPlayer()){
                this.setAttackTimeDuring(-10);
                C2SPacketUtil.standPunchPacket(getTargetEntityId2(3), this.activePowerPhase);
            }
        } else {
            // Caps how far out the punch goes
            Entity targetEntity = getTargetEntity(this.self,3,5.0F);
            slashAttack(targetEntity);
        }
    }

    @Override public void punchImpact(Entity entity) {slashAttack(entity);}
    public void slashAttack(Entity target) {
        this.setAttackTimeDuring(-10);
        boolean lastHit = this.getActivePowerPhase() == this.getActivePowerPhaseMax();
        if (target != null) {
            this.getSelf().level().playSound(null,getSelf().blockPosition(),getBrawlPunchSound(),SoundSource.PLAYERS,1F,1.3F+((float)Math.random()*0.2F));

            float damage = lastHit ? 3.0F : 2.0F;
            if (!this.hasNail()) {damage = 0.1F;}
            if (this.getReducedDamage(target)) {damage *= 0.5F;}
            float knockback = lastHit ? 1F : 0.2F;

            boolean kb = false;
            if (!StandDamageEntityAttack(target,damage,knockback,this.getSelf())) {
                if (lastHit && this.hasNail()) {
                    MainUtil.knockShieldPlusStand(target,60);
                    kb = true;
                }
            } else {
                if (target instanceof LivingEntity LE && LE.isBlocking()) {
                    kb = true;
                }
            }
            if (kb) {
                Vec3 vec3 = this.getSelf().getViewVector(0).reverse();
                MainUtil.takeKnockbackWithY(target,0.8F,vec3.x,-0.2,vec3.z);
            }
        }
        this.setPowerNone();
    }
    private final int maxDrillTime = 50;
    public void buttonInputDrill(boolean keyIsDown, Options options) {
        if (this.getAttackTime() > this.getAttackTimeMax()) {
            if (keyIsDown) {
                if (this.getActivePower() != PowersTusk.DRILL) {
                    tryPower(PowersTusk.DRILL);
                    tryPowerPacket(PowersTusk.DRILL);
                }
            } else if (this.getActivePower() == PowersTusk.DRILL) {
                tryPower(PowersTusk.DRILL_FINISH);
                tryPowerPacket(PowersTusk.DRILL_FINISH);
            }
        } else if (!keyIsDown && this.getActivePower() == PowersTusk.DRILL) {
            tryPower(PowersTusk.DRILL_FINISH);
            tryPowerPacket(PowersTusk.DRILL_FINISH);
        }
    }

    public void startDrilling() {
        this.setAnimation(PowersTusk.DRILL);

        this.setActivePowerPhase((byte)2);
        this.setActivePower(PowersTusk.DRILL);
        this.setAttackTimeDuring(0);
        this.setAttackTime(0);
    }
    public void tickDrilling() {
        this.setAttackTime(0);
        this.setAttackTimeDuring(0);
        this.setAttackTimeMax(this.getAttackTimeMax() + 1);
        if (!this.isClient() && this.getSelf().tickCount % 4 == 0) {
            Entity target = this.getTargetEntity(this.getSelf(),3,5);
            if (target != null && this.hasNail()) {
                Vec3 kb = target.getDeltaMovement();
                StandDamageEntityAttack(target,0.5F,0,this.getSelf());
                target.setDeltaMovement(kb);
            }
        }
        if (this.getAttackTimeMax() > maxDrillTime) {
            endDrilling();
        }
    }
    public void endDrilling() {

        if (!this.isClient()) {
            Entity target = this.getTargetEntity(this.getSelf(),3,5);
            if (target != null && this.hasNail()) {
                float knocbackStrength = 0.5F+((float)this.getAttackTimeMax()/maxDrillTime)*1.5F;
                if (!StandDamageEntityAttack(target,2F,knocbackStrength,this.getSelf())) {
                    MainUtil.knockShieldPlusStand(target,80);
                }
            }
        }
        this.setPowerNone();
        this.setAttackTimeMax(Math.min(this.getAttackTimeMax() + 40,55));
        this.setAnimation(PowersTusk.DRILL_FINISH);
    }

    public void bridgeLaunch() {
        if (!isClient()) {
            ItemStack stack = null;
            if (canBridge()) {
                if (isBridgeItem(this.getSelf().getMainHandItem())) {
                    stack = this.getSelf().getMainHandItem();
                } else if (isBridgeItem(this.getSelf().getOffhandItem())) {
                    stack = this.getSelf().getOffhandItem();
                }
            }
            if (stack != null) {
                ThrownObjectEntity object = new ThrownObjectEntity(this.getSelf(), this.getSelf().level(),stack.copyWithCount(1),true);
                object.setPos(this.getSelf().getPosition(0).add(0,this.getSelf().getEyeHeight()*0.8F,0));
                object.setStyle(ThrownObjectEntity.BRIDGETHROW);
                float time = this.getChargeScale(this.getAttackTimeDuring());
                object.standDamagePlayer = Mth.lerp(time,2,4);
                object.standDamageMob = object.standDamagePlayer * 2;
                object.shootFromRotation(this.getSelf(),this.getSelf().getXRot(),this.getSelf().getYRot(),-0.5F,Mth.lerp(time,1F,3F),0.05F);
                this.getSelf().level().addFreshEntity(object);

                if (!(this.getSelf() instanceof Player P) || !P.isCreative()) {
                    stack.shrink(1);
                }
            }
        }
        this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.TUSK_2_CHARGE_EVENT,SoundSource.PLAYERS,1F,1F);
        this.setCooldown(PowerIndex.SKILL_1,100);
        this.setPowerNone();
        this.setAnimation(PowersTusk.BRIDGE);
        this.stopSoundsIfNearby(PowersTusk.CHARGE_SOUND_2,30,false);
        this.getSelf().level().playSound(null,getSelf().blockPosition(),ModSounds.TUSK_SPIN_THROW_EVENT,SoundSource.PLAYERS,1F,1F);
        this.nailFireDelay = 10;
        this.expendNails();
    }

    @Override
    public void pilotStandControls(KeyboardPilotInput kpi, LivingEntity entity) {
        if (entity instanceof TuskHoleEntity) {
            float yawRad = entity.getYHeadRot() * Mth.DEG_TO_RAD;
            double forward = kpi.forwardImpulse;
            double strafe = kpi.leftImpulse;
            if (forward != 0.0 && strafe != 0.0) {
                double length = Math.hypot(forward, strafe);
                forward /= length;
                strafe /= length;
            }
            double speed = 0.2;
            double motionX = (-Math.sin(yawRad) * forward + Math.cos(yawRad) * strafe) * speed;
            double motionZ = (Math.cos(yawRad) * forward + Math.sin(yawRad) * strafe) * speed;

            entity.setDeltaMovement(motionX, entity.getDeltaMovement().y, motionZ);
        }
    }


    public boolean canWarpHoles() {
        if (this.getAct() == 3) {
            if (isInHole() && this.getPilotingStand() instanceof TuskHoleEntity THE) {
                if (THE.getTimeInHole() > getDistanceCharge()) {
                    return true; // fix?
                }
            }
        }
        return false;
    }
    public boolean canGrab() {
        if (this.getAct() == 3) {
            if (isInHole() && this.getPilotingStand() instanceof TuskHoleEntity THE) {
                if (THE.getTimeInHole() > 50) {
                    Entity grabEntity = this.getGrabEntity();
                    return grabEntity instanceof LivingEntity && grabEntity.isAttackable() && !MainUtil.isBossMob(grabEntity);
                }
            }
        }
        return false;
    }

    public boolean canFlatten() {
        return this.getSelf().onGround() && !isInHole() && canUseHole() && !this.getSelf().isPassenger() || this.getActivePower() == PowersTusk.FLATTEN;
    }

    public Entity getGrabEntity() {
        if (this.isClient()) {
            if (isInHole()) {
                TuskHoleEntity THE = (TuskHoleEntity) getPilotingStand();
                Vec3 pos = THE.getPosition(0);
                List<Entity> targets = MainUtil.genHitbox(this.getSelf().level(),pos.x-1,pos.y-1,pos.z-1,pos.x+1,pos.y+1,pos.z+1);
                targets.remove(this.getSelf());
                return MainUtil.AttackHitboxNear(THE, targets, 2);

            }
        }
        return null;
    }

    public boolean canUseHole() {
        return this.hasNail() || this.getActivePower() == PowersTusk.FLATTEN;
    }

    public TuskHoleEntity targetHole = null;
    public void buttonInputWarp(boolean keyIsDown, Options options) {
        if (keyIsDown && canUseHole() && this.getAttackTime() > 5) {
            TuskHoleEntity hole = targetHole;
            if ( isHoldingSneak() && lastHole != null && lastHole.distanceTo(this.getSelf()) < 40) {
                hole = lastHole;
            }
            if (hole != null) {
                this.setAttackTime(0);
                this.nailFireDelay = 10;
                this.setPiloting(hole.getId());
                setAnimation(PowersTusk.PILOT);
                tryPowerPacket(PowersTusk.PILOT);
                tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, hole.getId());

                hole.setYRot(this.getSelf().getYRot());
                hole.setXRot(this.getSelf().getXRot());
            }

        }
    }



    @Override
    public boolean canPilotPlaceBlock(ItemStack stack) {
        return false;
    }

    @Override
    public int getPilotPlaceRange() {
        return this.getPilotingStand() != null ? 3 : 0;
    }

    @Override
    public boolean pilotInputInteract() {
        if (this.getAttackTime() >= 5) {
            if (this.self instanceof Player PE) {
                IPlayerEntity ipe = ((IPlayerEntity) PE);
                ipe.roundabout$setIsControlling(0);
            }
            this.setAttackTime(0);
            this.setPiloting(0);
            tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, 0);
            exitPilot();
        }
        return true;
    }

    public void synchToCamera() {
        if (isPiloting()) {
            LivingEntity ent = getPilotingStand();
            if (ent != null) {
                ClientUtil.synchToCamera(ent);
            }
        }
    }

    @Override
    public void setPiloting(int ID) {
        if (this.getSelf() instanceof Player P) {
            IPlayerEntity ipe = (IPlayerEntity) P;
            ipe.roundabout$setIsControlling(ID);
        }
    }

    @Override
    public LivingEntity getPilotingStand() {
        if (this.getSelf() instanceof Player P) {
            IPlayerEntity ipe = (IPlayerEntity) P;
            Entity ent = this.getSelf().level().getEntity(ipe.roundabout$getControlling());
            if (ent instanceof LivingEntity LE) {
                return LE;
            }
        }
        return null;
    }

    @Override
    public boolean isPiloting() {
        return getPilotingStand() instanceof TuskHoleEntity;
    }

    @Override
    public boolean highlightsEntity(Entity ent, Player player) {
        if (PowerTypes.isUsingStand(player)) {
            if (this.getAct() == 2 && this.getSelf().getLastHurtMob() == ent && this.getActivePower() == PowersTusk.TARGET && this.getAttackTime() < 20 ) {
                return true;
            }

            if (this.getAct() == 3 && !(this.getPilotingStand() != null && this.getPilotingStand().equals(ent)) ) {
                return ent.equals(this.targetHole) || (this.isHoldingSneak() && ent instanceof TuskHoleEntity THE && THE.getUser().equals(this.getSelf())) && ent.distanceTo(player) < 25;
            }
        }
        return false;
    }

    @Override
    public int highlightsEntityColor(Entity ent, Player player) {
        if (this.getAct() == 3) {
            if (ent.equals(this.targetHole)) {
                return 2676479;
            } else if (this.isHoldingSneak()) {
                return 16777215;
            }
        }
        return 2676479;
    }

    public boolean isInHole() {
        return isPiloting();
    }


    public Vec3 advanceVec;
    public void buttonInputAdvance(boolean keyIsDown, Options options) {
        if (!isCharging() && this.canSummonStandAsEntity()) {
            if (keyIsDown && this.getAttackTime() > 10 ) {
                if (this.getActivePower() == PowersTusk.ADVANCE) {
                    this.setAttackTime(0);
                    tryPower(PowersTusk.ADVANCE_BARRAGE);
                    tryPowerPacket(PowersTusk.ADVANCE_BARRAGE);
                    return;
                }
                if (canAttack()) {
                    this.setAttackTime(0);
                    if (this.getActivePower() != PowersTusk.ADVANCE) {
                        tryPower(PowersTusk.ADVANCE);
                        tryPowerPacket(PowersTusk.ADVANCE);
                    }
                }
            }

        }
    }

    public void tickAdvance() {
        if (this.getSelf().isAlive() && !this.getSelf().isRemoved()) {
            if (this.getActivePower() == PowersTusk.ADVANCE) {
                if (!this.getSelf().level().isClientSide()) {
                    if (this.attackTimeDuring == 108) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    } else if (attackTimeDuring >= 0) {
                        StandEntity stand = getStandEntity(this.self);
                        if (stand != null) {
                            AABB BB1 = stand.getBoundingBox();
                            Vec3 vec3d = this.getSelf().getEyePosition(0);
                            Vec3 vec3d2 = this.getSelf().getViewVector(0);
                            Vec3 vec3d3 = vec3d.add(vec3d2.x * 15, vec3d2.y * 15, vec3d2.z * 15);
                            double mag = 0.1F;// + (Math.pow(Math.max(attackTimeDuring,20)-20, 1.05F) / 1000);


                            BlockHitResult blockHit = this.getSelf().level().clip(
                                    new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
                                            this.getSelf()));

                            Vec3 blockCenterPlus = blockHit.getBlockPos().getCenter();


                            if (advanceVec == null) {
                                advanceVec = this.getSelf().getPosition(0);
                            }
                            advanceVec = advanceVec.add(
                                    blockCenterPlus.subtract(
                                            this.getSelf().position().add(
                                                    advanceVec))
                                            .normalize()
                                            .scale(mag)
                            );
                            Vec3 yes = this.getSelf().position().add(advanceVec);
                            double post = stand.position().distanceTo(blockHit.getBlockPos().getCenter());
                            if (post< 1.5){
                                stand.setYRot(this.getSelf().getYHeadRot() % 360);
                                stand.setXRot(this.getSelf().getXRot());
                            } else {
                                Direction gdir = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                                Vec2 grot = new Vec2(getLookAtPlaceYaw(stand,blockCenterPlus),
                                        getLookAtPlacePitch(stand,blockCenterPlus)
                                );
                                grot =  RotationUtil.rotWorldToPlayer(grot,gdir);
                                stand.setYRot(grot.x);
                                stand.setXRot(grot.y);
                            }
                            if (post < 0.4){
                                stand.setPos(blockHit.getBlockPos().getCenter());
                            } else {
                                stand.setPos(yes);
                            }

                            if ((stand.isTechnicallyInWall()) ||
                                    stand.position().distanceTo(this.getSelf().position()) > 10){
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                            }

                            Entity target = checkAdvance(stand);
                            if (target != null) {
                                if (target instanceof Mob ) {
                                    ((StandUser)target).roundabout$setDazed((byte)20);
                                }
                                beginAdvanceBarrage();
                            }
                        }
                    }
                }
            }
        }
    }

    private void beginAdvanceBarrage() {
        this.setActivePower(PowersTusk.ADVANCE_BARRAGE);
        if (this.getSelf() instanceof Player P) {
            S2CPacketUtil.sendIntPowerDataPacket(P,PowersTusk.ADVANCE_BARRAGE,0);
        }
        this.setAttackTimeDuring(0);
        this.playBarrageChargeSound();
        this.animateStand(StandEntity.BARRAGE_CHARGE);
    }


    public Entity checkAdvance(StandEntity stand){
        float distance = 2.5F;
        List<Entity> $$3 = getTargetEntityList(stand,distance,40);
        this.storeEnt = null;
        if (!$$3.isEmpty()) {
            boolean atd =this.attackTimeDuring > 11;
            for (Entity target : $$3) {
                if ((atd
                        && target instanceof LivingEntity
                        && !target.is(this.getSelf())
                        && target.showVehicleHealth()
                        && !target.isInvulnerable()
                        && target.isAlive()
                        && !(this.self.isPassenger()
                            && this.self.getVehicle().getUUID() == target.getUUID())
                        && stand.getSensing().hasLineOfSight(target)
                        && !(target instanceof FollowingStandEntity SE
                            && (OffsetIndex.OffsetStyle(SE.getOffsetType()) == OffsetIndex.FOLLOW_STYLE
                            || OffsetIndex.OffsetStyle(SE.getOffsetType()) == OffsetIndex.FIXED_STYLE))
                    ) || (target instanceof BlockWallEntity)) {
                    return target;
                }
            }
        }
        return null;
    }

    @Override
    public SimpleParticleType getImpactParticle() {
        SimpleParticleType punchpart;
        float random = (float) (Math.random()*3);
        if (random > 2){
            punchpart = ModParticles.GOLD_PUNCH_IMPACT_A;
        } else if (random > 1){
            punchpart = ModParticles.GOLD_PUNCH_IMPACT_B;
        } else {
            punchpart = ModParticles.GOLD_PUNCH_IMPACT_C;
        }
        return punchpart;
    }

    public void tickBarrage() {
        if (this.getAttackTimeDuring() == 20) {
            this.playBarrageCrySound();
        } if (this.getAttackTimeDuring() > 20) {
            this.stopSoundsIfNearby(PowersTusk.ADVANCE_BARRAGE,30,false);

            StandEntity stand = this.getStandEntity(this.getSelf());
            if (stand != null) {
                if (stand.getAnimation() == StandEntity.BARRAGE_CHARGE) {
                    this.animateStand(StandEntity.BARRAGE);
                }

                if (this.self instanceof Player){
                    if (isPacketPlayer()){
                        List<Entity> listE = getTargetEntityList(stand,3,40);
                        int id = -1;
                        if (storeEnt != null){
                            id = storeEnt.getId();
                        }
                        C2SPacketUtil.standBarrageHitPacket(id, this.attackTimeDuring);
                        if (!listE.isEmpty() && ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect){
                            for (Entity entity : listE) {
                                if (!(storeEnt != null && entity.is(storeEnt))) {
                                    if (!(entity instanceof StandEntity) && entity.distanceTo(stand) < 3.5) {
                                        C2SPacketUtil.standBarrageHitPacket(entity.getId(), this.attackTimeDuring + 1000);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    List<Entity> listE = getTargetEntityList(stand,3,40);
                    barrageImpact(storeEnt, this.attackTimeDuring);
                    if (!listE.isEmpty()){
                        for (Entity entity : listE) {
                            if (!(storeEnt != null && entity.is(storeEnt))) {
                                if (!(entity instanceof StandEntity) && entity.distanceTo(stand) < 3.5) {
                                    barrageImpact(entity, this.attackTimeDuring + 1000);
                                }
                            }
                        }
                    }

                }
            }
        }
    }

    @Override
    public void barrageImpact(Entity entity, int hitNumber){
        if (this.isBarrageAttacking()) {
            boolean sideHit = false;
            if (hitNumber > 1000){
                if (!(ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect)){
                    return;
                }
                hitNumber-=1000;
                sideHit = true;
            }
            boolean lastHit = (hitNumber >= this.getBarrageLength());

            if (entity != null) {
                if (!isClient()) {
                    hitParticles(entity);
                }

                float pow;
                float knockbackStrength = 0;
                if (lastHit) {
                    pow = this.getBarrageFinisherStrength(entity);
                    knockbackStrength = this.getBarrageFinisherKnockback();
                } else {
                    pow = this.getBarrageHitStrength(entity);
                    float mn = this.getBarrageLength() - hitNumber;
                    if (mn == 0) {
                        mn = 0.015F;
                    } else {
                        mn = ((0.015F / (mn)));
                    }
                    knockbackStrength = 0.014F - mn;
                }

                if (sideHit){
                    pow/=4;
                    knockbackStrength/=6;
                }

                if (entity.hurt(ModDamageTypes.of(this.getSelf().level(),ModDamageTypes.INFINITE_SPIN,this.getSelf()),pow) ) {
                    if (entity instanceof LivingEntity LE) {
                        applyInfiniteSpin(LE,false);
                        if (lastHit) {
                            setDazed((LivingEntity) entity, (byte) 0);

                            if (!sideHit) {
                                playBarrageEndNoise(0, entity);
                            }
                        } else {
                            setDazed((LivingEntity) entity, (byte) 3);
                            if (!sideHit) {
                                playBarrageNoise(hitNumber, entity);
                            }
                        }
                    }
                    barrageImpact2(entity, lastHit, knockbackStrength);
                }
            } else {
                if (!sideHit) {
                    playBarrageMissNoise(hitNumber);
                }
            }

            if (lastHit) {
                this.setPowerNone();
                this.setAttackTimeDuring(-10);
                this.setAttackTime(0);
                this.animateStand(StandEntity.IDLE);

            }
        }
    }

    @Override
    public byte chooseBarrageSound() {
        return SoundIndex.BARRAGE_CRY_SOUND;
    }

    @Override
    public float getRushDistance() {
        StandEntity stand = this.getStandEntity(this.getSelf());
        if (stand != null) {
            return  (float)this.getSelf().position().distanceTo(stand.position())+super.getRushDistance();
        }
        return super.getRushDistance();
    }
    @Override
    public boolean isBarrageAttacking() {return this.getActivePower() == PowersTusk.ADVANCE_BARRAGE;}
    @Override
    public int getBarrageLength() {return 70;}

    public void playBarrageEndNoise(float mod, Entity entity){
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.TUSK_FINAL_ORA_EVENT, SoundSource.PLAYERS, 0.95F+mod, 1f);
        }
    }

    public void clientReverse() {
        Entity target = this.getTargetEntity(this.getSelf(),2);
        int id = -1;
        if (target != null) {
            id = target.getId();
        } else if (Math.abs(this.getSelf().getXRot()) > 90) {
            id = this.getSelf().getId();
        }
        if (id != -1) {
            tryIntPower(PowersTusk.REVERSE,true,id);
            tryIntPowerPacket(PowersTusk.REVERSE,id);
        }
    }

    private Pair<Direction,Direction> UPDOWN = new Pair<>(Direction.NORTH,Direction.EAST);
    private Pair<Direction,Direction> NORTHSOUTH = new Pair<>(Direction.UP,Direction.EAST);
    private Pair<Direction,Direction> EASTWEST = new Pair<>(Direction.NORTH,Direction.UP);

    public void clientWallBreaker() {
        if (!onCooldown(PowerIndex.SKILL_1) && this.getStandEntity(this.getSelf()) != null && this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            tryPower(PowersTusk.WALL_BREAK);
            tryPowerPacket(PowersTusk.WALL_BREAK);
        }

    }



    public Entity deathTarget = null;
    public TuskNailEntity deathShot = null;

    public void deathShot() {
        this.expendNails();
        this.playSoundIfPossible(this.getSelf().level(),null,this.getSelf().blockPosition(),ModSounds.TUSK_2_SHOOT_EVENT,SoundSource.PLAYERS,1F,1F);
        this.deathShot = this.shootNail(0.75F,0.0F);
        this.setPowerNone();
    }

/// sets up death punch. see deathPunch() for the actual attack
    public void punchOfDeath(TuskNailEntity nail, Entity target) {
        deathShot = null;
        if (!isClient()) {
            deathTarget = target;
            this.getStandUserSelf().roundabout$summonStand(this.getSelf().level(),true,false);
            StandEntity stand = this.getStandEntity(this.getSelf());
            if (stand != null) {
                if (stand instanceof FollowingStandEntity FSE) {
                    FSE.setOffsetType(OffsetIndex.LOOSE);
                }
                stand.setPos(nail.getPosition(0).add(nail.getDeltaMovement()));
                stand.setAnimation(TuskEntity.DEATH_PUNCH);
            }
            this.setActivePower(PowersTusk.DEATH_PUNCH);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendActivePowerPacket(P,PowersTusk.DEATH_PUNCH);
             //   sendIntPacketIfNearby(PacketDataIndex.S2C_TUSK_DEATH_TARGET_SYNC, deathTarget.getId(),50);
                S2CPacketUtil.sendIntPowerDataPacket(P,PowersTusk.DEATH_PUNCH,deathTarget.getId());
            }
            this.setAttackTimeDuring(0);
            this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.IMPALE_CHARGE_EVENT,SoundSource.PLAYERS,1F,1F);
        }
    }

    public void deathPunch() {
        StandEntity stand = this.getStandEntity(this.getSelf());
        if (stand != null) {
            if (deathTarget != null) {
                this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.COMBAT_PUNCH_2_EVENT,SoundSource.PLAYERS,1F,0.7F);
                hitParticles(deathTarget);

                if (deathTarget.getPosition(0).add(new Vec3(0,deathTarget.getEyeHeight()*0.5F,0)).distanceTo(stand.getPosition(0)) < 3) {
                    if (deathTarget.hurt(ModDamageTypes.of(this.getSelf().level(), ModDamageTypes.INFINITE_SPIN, this.getSelf()), 1)) {
                        Vec3 dir = deathTarget.getPosition(0).subtract(stand.getPosition(0)).normalize().reverse();
                        MainUtil.takeKnockbackWithY(deathTarget,0.2F,dir.x,dir.y-0.1F,dir.z);
                        if (deathTarget instanceof LivingEntity LE) {
                            applyInfiniteSpin(LE);
                        }
                    }
                }
            }
        }
    }

    private void applyInfiniteSpin(LivingEntity LE) {
        applyInfiniteSpin(LE, true);
    }
    private void applyInfiniteSpin(LivingEntity LE, boolean reset) {
        if (MainUtil.isBossMob(LE)) {
            LE.hurt(ModDamageTypes.of(this.getSelf().level(),ModDamageTypes.INFINITE_SPIN),30);
        } else {
            if (LE.hasEffect(ModEffects.INFINITE_SPIN) && reset) {
                LE.removeEffect(ModEffects.INFINITE_SPIN);
            } else {
                LE.addEffect(new MobEffectInstance(ModEffects.INFINITE_SPIN,-1));
                ((StandUser)LE).roundabout$setInfiniteSpinPoint(LE.position());
            }
        }
    }

    private int nailFireDelay = 0;
    private int nailCharge = 0;
    public int getNailCharge() {return nailCharge;}
    public boolean isCharging() {
        return this.getActivePower() == PowersTusk.CHARGE_NAILS || this.getActivePower() == PowersTusk.CHARGE_NAIL || this.getActivePower() == PowersTusk.DEATH_NAIL;
    }




    public void shootRelease() {
        if (
                (getAct() == 1 && this.nailCharge > 0 )
                || (isCharging() && this.getAttackTimeDuring() > CHARGE_MIN)
        ) {
            if (nailFireDelay == 0) {
                tryPower(FIRE_NAIL);
                tryPowerPacket(FIRE_NAIL);
            }
        }
    }
    public void buttonInputShoot(boolean keyIsDown, Options options) {
        if (keyIsDown && this.getActivePower() != PowersTusk.FLATTEN) {
            boolean level1 = false;
            if (this.getSelf() instanceof Player P) {
                if ( ((IPlayerEntity)P).roundabout$getStandLevel() == (byte) 1 && !P.isCreative()) {
                    level1 = true;
                }
            }
            if (this.getAct() == 1 && (getStandEntity(this.getSelf()) != null || level1  )) {
                if (this.hasNail() && this.nailFireDelay == 0 ) {

                    int delay = 4;
                    if (this.getAttackTimeDuring() >= delay || this.getActivePower() != PowersTusk.CHARGE_NAILS) {

                        if (this.getActivePower() == PowersTusk.FIRE_NAIL) {this.setActivePower(PowerIndex.NONE);}

                        if (nailCharge < getMaxActiveNails()) {
                            tryPower(PowersTusk.CHARGE_NAILS);
                            tryPowerPacket(PowersTusk.CHARGE_NAILS);
                        }
                    }
                }

            } else if (nailFireDelay == 0 && hasNail() && canSummonStandAsEntity() && this.getStandEntity(this.getSelf()) != null ) {
                if (this.getAct() < 4) {
                    tryPower(CHARGE_NAIL);
                    tryPowerPacket(CHARGE_NAIL);
                } else {
                    tryPower(DEATH_NAIL);
                    tryPowerPacket(DEATH_NAIL);
                }
            }

        } else if (!keyIsDown && (isCharging() || nailCharge > 0) && this.getAct() != 4) {
            shootRelease();
        }
    }

    private void spawnMuzzleFlash(ServerLevel level, Vec3 position) {
        Vector3f color = this.getNailColor();
        Vector3f col = new Vector3f(color.x,color.y,color.z).mul(255,255,255);
        level.sendParticles(ModParticles.FLASH, position.x, position.y, position.z, 0,(int)col.x, (int)col.y, (int)col.z, 1.0);
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        if (nailCharge > 0) {basis *= 0.6F;}
        switch (this.getActivePower()) {
            case PowersTusk.SHOCKWAVE -> basis *= 0.5F;
            case PowersTusk.BRUSHING -> basis *= 0.3F;
            case PowersTusk.ADVANCE -> basis *= 0.1F;
            case PowersTusk.LEAP_CHARGE -> basis *= 0.3F;
        }

        return super.inputSpeedModifiers(basis);
    }

    @Override
    public boolean cancelJump() {return this.getActivePower() == PowersTusk.ADVANCE || this.getActivePower() == PowersTusk.LEAP_CHARGE;}
    @Override public boolean cancelSprint() {return super.cancelSprint() || nailCharge > 0 || this.getActivePower() == PowersTusk.ADVANCE;}
    @Override public boolean cancelSprintJump() {return super.cancelSprintJump() || nailCharge > 0 || this.getActivePower() == PowersTusk.ADVANCE;}
    @Override public boolean cancelSprintParticles() {return super.cancelSprintJump() || nailCharge > 0 || this.getActivePower() == PowersTusk.ADVANCE;}

    @Override
    public void onActuallyHurt(DamageSource $$0, float $$1) {
        if (this.isInHole() && $$0.getEntity() != null) {
            if (this.getPilotingStand() instanceof TuskHoleEntity THE) {
                THE.resetTime();
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendIntPowerDataPacket(P,PowersTusk.WARP,-1);
                }
            }
        }
        super.onActuallyHurt($$0, $$1);
    }

    public void shootNailBurst() {shootNailBurst(false);}
    public void shootNailBurst(boolean extra) {
        this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.TUSK_1_SHOOT_EVENT,SoundSource.PLAYERS,1F, extra ? 2 : 1);
        this.setActivePower(PowerIndex.NONE);

        float force = this.getAct() == 1 ? 1.5F : 1.2F;

        int nails = extra ? 10 : nailCharge;
        for(int i = 0; i<nails; i++) {
            float accuracy = (float) Math.pow(i*0.45,2.3);
            accuracy *= extra ? 1.3F : 1;
            boolean gb = nailCharge == this.getMaxActiveNails() && this.getMaxActiveNails() > 5;
            shootNail(force,accuracy,extra, !extra && gb ? TuskNailEntity.GUARD_BREAK : TuskNailEntity.NONE);
        }
        if (!extra) {
            this.nailCharge = 0;
        }

    }

    public float getChargeScale(float atd) {
        return Mth.inverseLerp(Mth.clamp(atd,CHARGE_MIN,CHARGE_MAX),0,CHARGE_MAX);
    }
    public void shootNail(float charge) {
        float time = getChargeScale(charge);
        this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.TUSK_2_SHOOT_EVENT,SoundSource.PLAYERS,1F,0.9F+((float) Math.random()*0.2F));
        this.stopSoundsIfNearby(PowersTusk.CHARGE_SOUND_2,30,false);
        shootNail(Mth.lerp(time,1.2F,2F),0.2F,false, time == 1 ? TuskNailEntity.GOLDEN : TuskNailEntity.NONE);
    }
    public TuskNailEntity shootNail(float force, float accuracy) {return shootNail(force,accuracy,false,TuskNailEntity.NONE);}
    public TuskNailEntity shootNail(float force, float accuracy, boolean toes, byte extra) {
        if (isInHole()) {
            if (isClient()) {
                Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
                tryPosPowerPacket(PowersTusk.FIRE_NAIL,new Vec3(camera.getXRot(),camera.getYRot(),0));
            }
            return null;
        } else {
            TuskNailEntity tuskNailEntity = new TuskNailEntity(this.getSelf(),this.getSelf().level(),(byte)this.getAct());
            tuskNailEntity.setExtra(extra);

            float xRot = this.getSelf().getXRot();
            float yRot = this.getSelf().getYRot();
            if (this.getSelf() instanceof Mob M && M.getTarget() != null) {
                xRot = MainUtil.getLookAtEntityPitch(this.getSelf(),M.getTarget());
                yRot = MainUtil.getLookAtEntityYaw(this.getSelf(),M.getTarget());
            }
            tuskNailEntity.shootFromRotation(this.getSelf(), xRot, yRot, -0.5F, force, accuracy);
            tuskNailEntity.setDeltaMovement(tuskNailEntity.getDeltaMovement().add(this.getSelf().getDeltaMovement()));
            Vec3 firingPos = this.getSelf().getPosition(0).add(new Vec3(0,this.getSelf().getEyeHeight()*0.75F,0));
            if (toes) {
                firingPos = this.getSelf().getPosition(0).add(0, 0.2, 0);
            }
            tuskNailEntity.setPos(firingPos);
            this.getSelf().level().addFreshEntity(tuskNailEntity);
            return tuskNailEntity;
        }
    }

    @Override
    public boolean ableToSpin() {
        return canExecuteMoveWithLevel(7);
    }

    public boolean canExecuteAct4() {
        if (this.getSelf() instanceof Player P) {
            return (((IPlayerEntity)P).roundabout$getStandLevel() == 7 && this.isInfiniteSpinning()) || P.isCreative();
        }
        return false;
    }

    @Override
    public ResourceLocation getIconYes(int slot) {
        if (this.isInfiniteSpinning() && slot == 4) {
            return StandIcons.SQUARE_GOLDER;
        }
        return super.getIconYes(slot);
    }


    public float getDistanceCharge() {
        return 20 + this.getSelf().distanceTo(this.getPilotingStand())*1.7F;
    }
    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity, int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount, float flashAlpha, float otherFlashAlpha) {
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;

        int rangeJ = j + 3;

        Entity TE = getTargetEntity(playerEntity, 3, this.getBrawlPunchAngle());
        float attackTimeMax = this.getAttackTimeMax();

        int nailReduce = Math.round(this.getMaxActiveNails()/10F*15F);
        int nailReduce2 = 15-nailReduce;

        switch (act) {
            case 1 -> {
                boolean toeBlast = this.getActivePower() == PowerIndex.SNEAK_MOVEMENT && canExecuteMoveWithLevel(3) && !onCooldown(PowerIndex.SKILL_EXTRA);
                if (this.getMode() == MELEE) {
                    if (attackTimeMax > 0 || toeBlast) {
                        float attackTimeFinal = toeBlast ? 1 : (float) this.getAttackTime() / this.getAttackTimeMax();
                        int progress = Math.round(attackTimeFinal*15);
                        int barTexture = 18;
                        if (this.getActivePowerPhase() == this.getActivePowerPhaseMax()) {
                            barTexture = 24;
                        }
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, progress, 6);
                    } else if (PowerTypes.isUsingStand(this.getSelf())) {
                        int barTexture = TE != null ? 12 : 0;
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, 15, 6);
                    }
                } else if (this.getMode() == RANGED) {
                    if (nailCharge > 0 || toeBlast) {
                        float attackTimeFinal = (toeBlast ? getMaxActiveNails() : nailCharge) / 10F;
                        int progress = Math.round(attackTimeFinal*15);
                        int barTexture = 30;
                        if (progress == nailReduce) {
                            barTexture = 45;
                        }
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ + nailReduce2, 0, 21 + nailReduce2 + 15, 15, nailReduce);

                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ +nailReduce2, 0, 21 + barTexture+nailReduce2, 15, progress);
                    } else if (PowerTypes.isUsingStand(playerEntity)) {
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ + nailReduce2, 0, 21 + nailReduce2 + 15, 15, nailReduce);
                    }
                }
            }
            case 2 -> {
                if (this.getMode() == MELEE) {
                    if (attackTimeMax > 0) {
                        float attackTimeFinal = (float) this.getAttackTime() / this.getAttackTimeMax();
                        int progress;
                        if (this.getActivePower() == PowersTusk.DRILL || this.getActivePower() == PowersTusk.DRILL_FINISH) {
                            progress = Math.round(((float)maxDrillTime-this.getAttackTimeMax())/maxDrillTime*15);
                        } else {
                            progress = Math.round(attackTimeFinal * 15);
                        }
                        int barTexture = 24;
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, progress, 6);
                    } else if (PowerTypes.isUsingStand(this.getSelf())) {
                        int barTexture = TE != null ? 12 : 0;
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, 15, 6);
                    }
                } else if (this.getMode() == RANGED) {
                    if (this.getActivePower() == PowersTusk.CHARGE_NAIL) {
                        float attackTimeFinal = Math.min( (float) this.getAttackTimeDuring() / PowersTusk.CHARGE_MAX ,1);
                        int progress = Math.round(attackTimeFinal*15);
                        int barTexture = 30;
                        if (attackTimeFinal == 1) {
                            barTexture = 45;
                        }
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + 15, 15, 15);
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + barTexture, 15, progress);
                    } else if (PowerTypes.isUsingStand(playerEntity)) {
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ + nailReduce2, 0, 21 + nailReduce2 + 15, 15, nailReduce);
                    }
                }
            }
            case 3 -> {
                if (this.getMode() == MELEE) {
                    int targetJ = j+3;
                    if (this.isInHole() && this.getPilotingStand() instanceof TuskHoleEntity THE) {
                        int count = (int) ( THE.getTimeInHole()/getDistanceCharge() *15);

                        if (count > 15) {
                            context.blit(StandIcons.TUSK_ACTS, k, targetJ, 15, 21 + 45, 15, 15);
                        } else {
                            context.blit(StandIcons.TUSK_ACTS, k, targetJ, 15, 21 + 15, 15, 15);
                            context.blit(StandIcons.TUSK_ACTS, k, targetJ, 15, 21 + 30, count, 15);
                        }

                    } else if (PowerTypes.isUsingStand(playerEntity)) {
                        int barTexture = (this.targetHole != null || (isHoldingSneak() && this.lastHole != null && lastHole.distanceTo(this.getSelf()) < 40) ) ? 15 : 0;
                        context.blit(StandIcons.TUSK_ACTS, k, targetJ, 15, 21 + barTexture, 15, 15);
                    }
                } else if (this.getMode() == RANGED) {
                    if (this.getActivePower() == PowersTusk.CHARGE_NAIL) {
                        float attackTimeFinal = Math.min( (float) this.getAttackTimeDuring() / PowersTusk.CHARGE_MAX ,1);
                        int progress = Math.round(attackTimeFinal*15);
                        int barTexture = 30;
                        if (attackTimeFinal == 1) {
                            barTexture = 45;
                        }
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + 15, 15, 15);
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + barTexture, 15, progress);
                    } else if (PowerTypes.isUsingStand(playerEntity)) {
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ + nailReduce2, 0, 21 + nailReduce2 + 15, 15, nailReduce);
                    }
                }
            }
            case 4 -> {
                StandEntity stand = this.getStandEntity(this.getSelf());
                if (this.getMode() == MELEE && stand != null && this.getActivePower() != PowersTusk.WALL_BREAK) {
                    TE = getTargetEntity(this.getSelf(), 3.5F, 45);
                    if (this.getActivePower() == PowersTusk.ADVANCE || this.getActivePower() == PowersTusk.ADVANCE_BARRAGE) {
                        float dist = 0;
                        if (this.getActivePower() == PowersTusk.ADVANCE) {
                            dist = (float)stand.position().distanceTo(this.getSelf().position())/10F;
                        } else if (this.getActivePower() == PowersTusk.ADVANCE_BARRAGE) {
                            dist = (float) this.getAttackTimeDuring() / this.getAttackTimeMax();
                        }
                        int progress = Math.round(dist*15F);

                        int barTexture = 18;
                        if (this.getActivePowerPhase() == this.getActivePowerPhaseMax()) {
                            barTexture = 24;
                        }
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, progress, 6);
                    } else if (PowerTypes.isUsingStand(this.getSelf())) {
                        int barTexture = TE != null ? 12 : 0;
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, 15, 6);
                    }
                } else if (this.getMode() == RANGED || this.getActivePower() == PowersTusk.WALL_BREAK) {
                    if ( (this.getActivePower() == PowersTusk.DEATH_NAIL || this.getActivePower() == PowersTusk.WALL_BREAK) && this.getAttackTimeDuring() < 10) {
                        float attackTimeFinal = (float) this.getAttackTimeDuring() / 10F;
                        int progress = Math.round(attackTimeFinal*15);
                        int barTexture = 30;
                        if (attackTimeFinal == 1) {
                            barTexture = 45;
                        }
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + 15, 15, 15);
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ, 0, 21 + barTexture, 15, progress);
                    } else if (PowerTypes.isUsingStand(playerEntity)) {
                        context.blit(StandIcons.TUSK_ACTS, k, rangeJ + nailReduce2, 0, 21 + nailReduce2 + 15, 15, nailReduce);
                    }
                }
            }
        }
        super.renderAttackHud(context, playerEntity, scaledWidth, scaledHeight, ticks, vehicleHeartCount, flashAlpha, otherFlashAlpha);
    }

    @Override
    public boolean shouldRenderPilotingHud() {return false;}
    @Override
    public boolean replaceHudActively() {
        return ( (this.getUsedNails() > 0 && !(this.getSelf().getControlledVehicle() instanceof AbstractHorse) ) || isCharging() );
    }

    @Override
    public void getReplacementHUD(GuiGraphics context, Player playerEntity, int scaledWidth, int scaledHeight, int x, boolean removeNum) {
        StandUser SU = (StandUser) playerEntity;
        if (SU.roundabout$getStandPowers() instanceof PowersTusk PT) {

            renderNailHud(context,PT,scaledWidth,scaledHeight,x);
        }
    }

    private void renderNailHud(GuiGraphics context, PowersTusk PT, int scaledWidth, int scaledHeight, int x) {
        int l = scaledHeight - 32 + 3;

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 71, 182, 5);

        int deltaX = x;

        for (CooldownInstance cd : this.nailCooldowns) {
            int type = cd.maxTime > 10 * 20 ? 81 : 76;
            context.blit(StandIcons.JOJO_ICONS_2,deltaX,l,0,86,18,5);
            int size = (int) ( 18.2*cd.time/cd.maxTime);
            context.blit(StandIcons.JOJO_ICONS_2,deltaX,l,0,type,size,5);
            deltaX += 18;
        }

        if (PT.getNailCharge() > 0) {
            int k = (int) (18.2F * PT.getNailCharge());
            context.blit(StandIcons.JOJO_ICONS_2, deltaX, l, 0, 86, k, 5);
        }

        if (PT.onCooldown(PowerIndex.SKILL_EXTRA)) {
            CooldownInstance cd = this.getCooldown(PowerIndex.SKILL_EXTRA);
            int k = (int) (182 * (float)cd.time/TOE_COOLDOWN);
            context.blit(StandIcons.JOJO_ICONS_2, x, l+2, 0, 91, k, 5);
        }

        Font font = ClientUtil.getFont();
        String $$6 = PT.getMaxActiveNails() + "";
        int $$7 = (scaledWidth - font.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(font, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(font, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(font, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(font, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(font, $$6, $$7, $$8, 2867683, false);
    }

    public void setAnimation(byte b) {setAnimation(b,true);}
    public void setAnimation(byte b,boolean reset) {
       // Roundabout.LOGGER.info(this.getStandUserSelf().roundabout$getStandAnimation() + " -> " + b);
        this.getStandUserSelf().roundabout$setStandAnimation(b);
        if (reset) {
            this.getStandUserSelf().roundabout$getWornStandAnimation().stop();
            this.getStandUserSelf().roundabout$getWornStandAnimation().startIfStopped(this.getSelf().tickCount);
            this.getStandUserSelf().roundabout$getWornStandIdleAnimation().stop();
            this.getStandUserSelf().roundabout$getWornStandIdleAnimation().startIfStopped(this.getSelf().tickCount);
        }
    }

    public AnimationDefinition getFirstPersonAnimation() {
        return switch (this.getStandUserSelf().roundabout$getStandAnimation()) {
            case PowersTusk.FIRE_NAIL -> TuskAnimations.Shoot;
            case PowersTusk.FIRE_BOTH_NAILS -> this.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.FireBothLeft : TuskAnimations.FireBothRight;
            case PowersTusk.SHOCKWAVE -> TuskAnimations.Shockwave;
            case PowersTusk.CHARGE_NAILS -> this.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.RaiseLeft : TuskAnimations.RaiseRight;
            case PowerIndex.SNEAK_MOVEMENT -> TuskAnimations.Launch;
            case PowersTusk.SPIN_LAUNCH,PowersTusk.BRIDGE -> TuskAnimations.SpinThrow;
            case PowersTusk.DRILL -> TuskAnimations.Extend;
            case PowersTusk.DRILL_FINISH -> TuskAnimations.ExtendPush;
            case PowersTusk.BRUSHING,PowerIndex.MINING -> TuskAnimations.Extend;
            default -> TuskAnimations.Shooting;
        };
    }

    @Override
    public boolean setPowerNone() {
        if (this.getStandUserSelf().roundabout$getStandAnimation() != PowersTusk.PILOT) {
            this.setAnimation(PowerIndex.NONE);
        }
        return super.setPowerNone();
    }

    @Override
    public boolean setPowerMining(int lastMove) {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.MINING);
        this.setAnimation(PowerIndex.MINING);
        playStandUserOnlySoundsIfNearby(PowersTusk.MINING, 27, false,true);
        return true;
    }

    @Override
    public void setActivePower(byte activeMove) {
        byte activePower = this.getActivePower();
        if ( (activePower == PowersTusk.BRUSHING || activePower == PowerIndex.MINING) && activeMove != activePower) {
            stopSoundsIfNearby(PowersTusk.MINING,20,false);
        }
        if (activePower == PowersTusk.ADVANCE && activeMove != activePower) {
            stopSoundsIfNearby(PowersTusk.ADVANCE,20,false);
        }
        if (activePower == PowersTusk.ADVANCE_BARRAGE && activeMove != PowersTusk.ADVANCE_BARRAGE) {
            stopSoundsIfNearby(PowersTusk.ADVANCE_BARRAGE, 20,false);
        }

        super.setActivePower(activeMove);
    }

    @Override
    public void onStandSummon(boolean desummon) {
        if (desummon && this.isCharging()) {
            this.stopSoundsIfNearby(SoundIndex.BARRAGE_CRY_SOUND,30,false);
            this.stopSoundsIfNearby(PowersTusk.MINING,30,false);
            this.setPowerNone();
            this.nailCharge = 0;
        } else if (!desummon) {
            if (this.getSelf().isUsingItem()) {
                this.getSelf().stopUsingItem();
            }
            this.setNailColor(this.nailColor.x,this.nailColor.y,this.nailColor.z);
            if (this.getSelf() instanceof Player P) {
                int level = P.isCreative() || getStandUserSelf().roundabout$getStandDisc().getItem() instanceof MaxStandDiscItem
                        ? this.getMaxLevel()
                        : ((IPlayerEntity)P).roundabout$getStandLevel();
                if (level < 4) {
                    this.setAct(1,true);
                } else if (level < 6) {
                    this.setAct(2,true);
                }
            }
        }
        super.onStandSummon(desummon);
    }

    @Override
    public void tickMobAI(LivingEntity attackTarget){
        if (attackTarget != null && !this.getSelf().isUsingItem()) {
            if (hasNail() && this.nailCharge != this.getMaxActiveNails() && (this.getAttackTimeDuring() >= 4 || this.getActivePower() != PowersTusk.CHARGE_NAILS) ) {
                this.tryPower(PowersTusk.CHARGE_NAILS);
                if (this.getNailCharge() == 5 && Math.random() > 0.5F ) {
                    this.shootRelease();
                }
            } else if (this.nailCharge == this.getMaxActiveNails()) {
                this.shootRelease();
            }
        }
    }
    public byte worthinessType(){return HUMANOID_WORTHY;}

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        PowersTusk powersTusk = new PowersTusk(entity);
        PowersTusk.buildSkins();
        return powersTusk;
    }

    private static final String location = "textures/stand/tusk/act_";
    public static void buildSkins() {
        for(int i=0;i<PowersTusk.skinLoader.length;i++) {
            ResourceLocation[] skins = new ResourceLocation[4];
            ResourceLocation[] emissive_skins = new ResourceLocation[4];
            for (int n=0;n<4;n++){
                skins[n] = new ResourceLocation(Roundabout.MOD_ID,location+(n+1)+ "/" + skinLoader[i] + ".png");
                emissive_skins[n] = new ResourceLocation(Roundabout.MOD_ID,location+(n+1)+ "/" + skinLoader[i] + "_emissive.png");

            }
            SKINS.put((byte)(i+1),skins);
            EMISSIVE_SKINS.put((byte)(i+1),emissive_skins);
        }
    }
    public static ResourceLocation getSkin(byte skin, int act) {
        if (SKINS.isEmpty()) {buildSkins();}
        if (skin == 0) {
            return SKINS.get(MANGA)[act-1];
        }
        ResourceLocation[] skins = SKINS.get(skin);
        return skins[act-1];
    }
    public static ResourceLocation getEmissiveSkin(byte skin, int act) {
        if (EMISSIVE_SKINS.isEmpty()) {buildSkins();}
        if (EMISSIVE_SKINS.get(skin) == null) return null;
        if (skin == 0) {
            return EMISSIVE_SKINS.get(MANGA)[act-1];
        }
        ResourceLocation[] skins = EMISSIVE_SKINS.get(skin);
        return skins[act-1];
    }


    @Override
    public List<Byte> getPosList() {
        return List.of((byte)0);
    }


    public static HashMap<Byte,ResourceLocation[]> SKINS = new HashMap<>();
    public static HashMap<Byte,ResourceLocation[]> EMISSIVE_SKINS = new HashMap<>();

    public static final byte
            MANGA = 1,
            ANIME = 2,
            AMETHYST = 3,
            DARK = 4,
            GREEN = 5,
            HAMON = 6,
            JACK = 7,
            MAGMA = 8,
            RUBY = 9,
            CREAKING = 10;
    private static final String[] skinLoader = {
            "manga",
            "anime",
            "amethyst",
            "dark",
            "green",
            "hamon",
            "jack",
            "magma",
            "ruby",
            "creaking",
    };
    @Override
    public List<Byte> getSkinList() {
        return Arrays.asList(
                MANGA,
                ANIME,
                AMETHYST,
                DARK,
                GREEN,
                JACK,
                MAGMA,
                RUBY,
                CREAKING
        );
    }
    @Override public Component getSkinName(byte skinId) {
        if (skinId > 0) {
            return Component.translatable("skins.roundabout.tusk." + skinLoader[skinId-1] );
        }
        return Component.translatable("skins.roundabout.tusk.manga");
    }


    private Vector3f nailColor = new Vector3f(127/255F,194/255F,249/255F);
    public Vector3f getNailColor() {
        return nailColor;
    }
    public void setNailColor(float x, float y, float z) {
        this.nailColor = new Vector3f(x,y,z);
        if (this.getSelf() != null && !this.isClient() && this.getSelf() instanceof Player P) {
            S2CPacketUtil.sendIntPowerDataPacket(P,PowersTusk.SYNC_NAILS,(int)(this.nailColor.x*255)*1000000 + (int)(this.nailColor.y*255)*1000 + (int)(this.nailColor.z*255) );
        }
    }
    @Override public Vector3f getLeapColor() {return getNailColor();}

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putFloat("nailColorX",this.getNailColor().x);
        $$0.putFloat("nailColorY",this.getNailColor().y);
        $$0.putFloat("nailColorZ",this.getNailColor().z);

        $$0.putByte("act",(byte)this.getAct());

        $$0.putIntArray("nailCooldowns",this.convertCDToArray());
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("nailColorX")) {
            this.setNailColor(
                    $$0.getFloat("nailColorX"),
                    $$0.getFloat("nailColorY"),
                    $$0.getFloat("nailColorZ")
            );
        }
        if ($$0.contains("nailCooldowns")) {
            this.convertArrayToCD($$0.getIntArray("nailCooldowns"));
        }
        if ($$0.contains("act")) {
            this.setAct((int) $$0.getByte("act"), false);
        }
    }

    @Override
    public boolean isWip() {
        return true;
    }

    @Override
    public Component ifWipListDev() {
        return Component.literal("Prisma");
    }

    @Override
    public Component ifWipListDevStatus() {
        return Component.translatable("roundabout.dev_status.active");
    }

    public static AnimationDefinition getAnimation(StandUser SU) {
        if (SU.roundabout$getStandPowers() instanceof PowersTusk PT) {
            switch (SU.roundabout$getStandAnimation()) {
                case PowersTusk.PILOT -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.RIGHT_ARM_ENTER : TuskAnimations.LEFT_ARM_ENTER;}
                case PowersTusk.PILOT_EXIT -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.RIGHT_ARM_EXIT : TuskAnimations.LEFT_ARM_EXIT;}
                case PowersTusk.FLATTEN -> {return TuskAnimations.FLATTEN;}
                case PowersTusk.CHARGE_NAIL, PowersTusk.CHARGE_NAILS -> {return TuskAnimations.CHARGE;}
                case PowersTusk.FIRE_NAIL -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.FIRE_RIGHT : TuskAnimations.FIRE_LEFT;}
                case PowersTusk.FIRE_BOTH_NAILS -> {return TuskAnimations.FIRE_BOTH;}
                case PowersTusk.SHOCKWAVE -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.SHOCKWAVE_RIGHT : TuskAnimations.SHOCKWAVE_LEFT;}
                case PowersTusk.SPIN_LAUNCH -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.THROW_RIGHT : TuskAnimations.THROW_LEFT;}
                case PowersTusk.DRILL,PowersTusk.DRILL_FINISH,PowersTusk.BRUSHING -> {return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.PUSH_RIGHT : TuskAnimations.PUSH_LEFT;}
             /*   case PowersTusk.SLASH -> {
                    if (PT.getActivePowerPhase() == PT.getActivePowerPhaseMax()) {
                        return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.SLASH_RIGHT_2 : TuskAnimations.SLASH_LEFT_2;
                    } else {
                        return PT.getSelf().getMainArm() == HumanoidArm.RIGHT ? TuskAnimations.SLASH_RIGHT : TuskAnimations.SLASH_LEFT;
                    }
                } */

            }
        }
        return null;
    }

    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1) {
            amt = 50;
        } else {
            amt = (100+((currentLevel-1)*150));
        }
        amt= (int) (amt*(getLevelMultiplier()));
        return amt;
    }

    @Override
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() % 40 == 0) {
                this.getSelf().addEffect(new MobEffectInstance(ModEffects.UNBALANCED, 30, 2));
                this.getSelf().addEffect(new MobEffectInstance(ModEffects.CRIPPLED, 10, 0));
                this.getSelf().hurt(ModDamageTypes.of(this.getSelf().level(), ModDamageTypes.STAND), 0.75F);
            }
            if (effect.getDuration() % 100 == 0) {
                playSoundIfPossible(this.getSelf().level(), null, ModSounds.TUSK_HOLE_MOVE_EVENT, SoundSource.PLAYERS, 1F, 1F);
            }
        }
    }

}