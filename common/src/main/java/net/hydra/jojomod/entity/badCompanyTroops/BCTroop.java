package net.hydra.jojomod.entity.badCompanyTroops;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.goals.badCompanyGoals.ReturnToLeaderGoal;
import net.hydra.jojomod.entity.projectile.BCBulletEntity;
import net.hydra.jojomod.entity.stand.MultipleTypeStand;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import java.util.Objects;
import java.util.Random;

public class BCTroop extends MultipleTypeStand {
    protected BCTroop(EntityType<? extends MultipleTypeStand> entityType, Level world) {
        super(entityType, world);
    }

    protected static final EntityDataAccessor<Boolean> IS_PILOTING = SynchedEntityData.defineId(BCTroop.class,
            EntityDataSerializers.BOOLEAN);

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(IS_PILOTING, false);
    }

    public void setIsPiloting(boolean value) {
        entityData.set(IS_PILOTING, value);
    }

    public boolean getIsPiloting() {
        return entityData.get(IS_PILOTING);
    }

    private Vec3 pos;

    public void setTargetPos(Vec3 pos) {
        this.pos = pos;
        haveReachedPosition = false;
    }

    public boolean canStandBeHurt() {return true;}

    @Override
    public boolean canBeHitByProjectile() {
        return true;
    }
    @Override
    public boolean isAttackable() {
        return true;
    }
    @Override
    public boolean isPickable() {
        return true;
    }
    @Override
    public boolean isInvulnerable() {
        return false;
    }
    @Override
    public boolean fireImmune() {
        return false;
    }
    @Override
    public boolean skipAttackInteraction(Entity $$0) {
        return false;
    }

    protected double directionToWalk = 0;
    protected Vec3 directionToWalkVec3 = Vec3.ZERO;
    public int directionToWalkTicks = 0;

    public void setDirection(double dir) {
        setDirection(dir, getDirectionToWalkTicks());
    }

    public void setDirection(double dir, int ticks) {
        directionToWalkTicks = ticks;
        directionToWalk = dir;
        directionToWalkVec3 = DamageHandler.getRotationVector(0, (float)dir).normalize();
    }

    public boolean marchForwards = false;

    public void setMarchForwards(double dir) {
        marchForwards = true;
        directionToWalkTicks = 0;
        haveReachedPosition = true;
        getNavigation().stop();
        directionToWalk = dir;
        directionToWalkVec3 = DamageHandler.getRotationVector(0, (float)dir).normalize();
    }

    public void stopMarch() {
        marchForwards = false;
        getNavigation().stop();
    }

    protected boolean haveReachedPosition = true;

    protected int positionSeekTicks = 0;

    public boolean validatePowers(LivingEntity user){
        return (((StandUser)user).roundabout$getStandPowers() instanceof PowersBadCompany);
    }

    @Override
    public boolean hasNoPhysics(){
        return false;
    }

    @Override
    public void remove(RemovalReason $$0) {
        super.remove($$0);
        if (getUser() != null && ((StandUser)getUser()).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            if (isDeadOrDying()) {
                PBC.troopKilled(this);
            }else {
                PBC.troopRemoved(this);
            }
        }
    }

    @Override
    public boolean isValid(boolean userActive, LivingEntity thisStand, LivingEntity userEntity){
        if (userEntity != null && ((StandUser)userEntity).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            if (!PBC.troopOnList(this)) {
                return false;
            }
        }else {
            return false;
        }

        return userEntity.isAlive() && validatePowers(userEntity) && userActive;
    }

    public static int getTroopValue() {
        return 1;
    }
    public boolean isDisplay = false;

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new ReturnToLeaderGoal(this, 1));
        //goalSelector.addGoal(2, new UserHurtTargetGoal(this));
    }
    public void tick() {
        super.tick();
        if (!isDisplay && ((getUser() != null && MainUtil.cheapDistanceTo2(this.getX(), this.getZ(), getUser().getX(), getUser().getZ())
                > getMaximumRange()))) {
            discard();
        }

        tickTargetUpdate();
        tickPositionSeek();
        tickWalk();

        if (fireCooldown > 0) { fireCooldown--; }
        else { performAttack(); }

        float pitch = this.getXRot();
        float yaw = this.getYRot();

        this.setXRot(pitch);
        this.setYRot(yaw);
        this.setYBodyRot(yaw);
        this.xRotO = pitch;
        this.yRotO = yaw;

        setBodyRotationY(yaw);

        if (chargeTicks > -1) {
            chargeTicks--;
            if (chargeTicks <= 0) {
                bulletsLeft = getBulletsAmount();
                chargeTicks = -1;
                if (getUser() instanceof ServerPlayer PL) {
                    S2CPacketUtil.sendGenericIntIntToClientPacket(PL, PacketDataIndex.S2C_BAD_COMPANY_RELOAD, getId(), 0);
                }
            }
        }

    }

    protected float getGoToPositionSpeed() { return 1.45f; }
    protected float getMarchSpeedModifier() { return 0.85f; }
    protected int getDirectionToWalkTicks() { return 30; }

    protected void tickTargetUpdate() {
        if (tickCount % 10 == 0 && !level().isClientSide() && getUser() != null && ((StandUser)getUser()).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            setTarget(PBC.getAvailableTarget(this));
        }
    }

    protected void tickPositionSeek() {
        if (haveReachedPosition) {return;}
        if ((Objects.equals(getNavigation().getTargetPos(), BlockPos.containing(pos)) || getNavigation().isStuck()) && getNavigation().isDone()) {
            absMoveTo(pos.x, getPosition(1).y, pos.z);
            haveReachedPosition = true;
            return;
        }

        positionSeekTicks--;
        if (positionSeekTicks <= 0) {
            positionSeekTicks += 7;
            Path path  = getNavigation().createPath(pos.x, pos.y, pos.z, 0);
            if (path != null) {
                if (!this.getNavigation().moveTo(path, getGoToPositionSpeed()))
                    positionSeekTicks += 5;
            }
        }
    }

    protected void tickWalk() {
        if (directionToWalkTicks > 0) {
            Vec3 currentPos = getPosition(1);
            Vec3 target = currentPos.add(directionToWalkVec3.scale(1.4));

            getMoveControl().setWantedPosition(target.x, target.y, target.z, getGoToPositionSpeed());

            directionToWalkTicks--;
        }else if (marchForwards) {
            Vec3 currentPos = getPosition(1);
            Vec3 target = currentPos.add(directionToWalkVec3.scale(1.4));

            getMoveControl().setWantedPosition(target.x, target.y, target.z, getMarchSpeedModifier());
        }
    }

    public int getBulletsAmount() { return 12; }
    protected int chargeTicks = -1;
    public int bulletsLeft = getBulletsAmount();

    public static int getMaximumRange() { return 15; }
    public static int getMaximumRangeBullets() { return 18; }

    public boolean wantsToAttack(LivingEntity target, LivingEntity user) {
        if (user == null) return false;
        if (user.distanceToSqr(target) > (getMaximumRangeBullets() * getMaximumRangeBullets())) {
            return false;
        }

        if (user.isAlliedTo(target)) {
            return false;
        }
        if (user instanceof Mob M) {
            if (M.getTarget() == target) { return true; }
        }

        if (user instanceof Raider && target instanceof Raider) {
            return false;
        }

        if ((user instanceof AbstractVillager || user instanceof IronGolem) && (target instanceof AbstractVillager || target instanceof IronGolem)) {
            return false;
        }

        if ((target instanceof TamableAnimal TA && TA.isOwnedBy(user)) || (user instanceof TamableAnimal TA1 && TA1.isOwnedBy(target))) {
            return false;
        }

        return true;
    }

    public int fireCooldown = 0;
    public int getFireCooldownMax() {
        return 5;
    }

    public boolean isRecharging() {return chargeTicks > 0;}

    protected boolean rechargingClient = false;

    public boolean isRechargingClient() {
        return rechargingClient;
    }
    public void setRechargingClient(boolean value) {
        rechargingClient = value;
    }

    protected int getRechargeTime() {
        return 50;
    }

    protected void rechargeCheck() {
        bulletsLeft--;
        if (bulletsLeft <= 0) {
            chargeTicks = getRechargeTime();
            if (getUser() instanceof ServerPlayer PL) {
                S2CPacketUtil.sendGenericIntIntToClientPacket(PL, PacketDataIndex.S2C_BAD_COMPANY_RELOAD, getId(), 1);
            }
        }
        fireCooldown = getFireCooldownMax();
    }

    public boolean shootAt(LivingEntity target) {
        getLookControl().setLookAt(target, 30.0F, 30.0F);
        return shootAtPosition(target.getEyePosition(1), false);
    }
    public boolean shootAtPosition(Vec3 target) {
        return shootAtPosition(target, true);
    }
    public boolean shootAtPosition(Vec3 target, boolean look) {
        if (look) lookAt(EntityAnchorArgument.Anchor.FEET, target);

        getNavigation().stop();

        if (bulletsLeft <= 0 || fireCooldown > 0) { return false; }

        shootSingleBulletAtPosition(getEyePosition(1), target);

        rechargeCheck();
        return true;
    }


    public void shootSingleBulletAtPosition(Vec3 positionShoot, Vec3 targetPosition) {
        BCBulletEntity bullet = new BCBulletEntity(level(), getUser(), positionShoot.x, positionShoot.y, positionShoot.z);
        level().addFreshEntity(bullet);
        bullet.setInitialPos(positionShoot);
        bullet.setMaxDistance(getMaxShootDistance());
        bullet.shoot(targetPosition.x - positionShoot.x, targetPosition.y - positionShoot.y, targetPosition.z - positionShoot.z, 3.5F, 1.25F);
        level().playSound(null, this.blockPosition(), getFireSound(), SoundSource.PLAYERS, getFireSoundVolume(), getFireSoundPitch());
    }

    public float getFireSoundPitch() {
        Random random = new Random();
        return random.nextFloat(1.7F - 1.5F) + 1.5F;
    }


    public SoundEvent getFireSound() { return ModSounds.TOMMY_FIRE_EVENT; }

    public float getFireSoundVolume() { return 5.0F; }

    public boolean performAttack() {
        if (getTarget() != null) {
            if (distanceTo(getTarget()) <= getMaxShootDistance()) {
                return shootAt(getTarget());
            }
        }
        return false;
    }

    public float getMaxShootDistance() {
        return 4.5F;
    }

}
