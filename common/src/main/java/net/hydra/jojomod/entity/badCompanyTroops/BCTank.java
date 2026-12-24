package net.hydra.jojomod.entity.badCompanyTroops;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.entity.projectile.BCMissileEntity;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BCTank extends BCTroop{
    public BCTank(EntityType<? extends BCTroop> entityType, Level world) {
        super(entityType, world);
    }

    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
                0.12F).add(Attributes.MAX_HEALTH, .0).add(Attributes.ATTACK_DAMAGE, 7.0);
    }

    private static final EntityDataAccessor<Byte> CURRENT_ANIM = SynchedEntityData.defineId(BCTank.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> IS_MINING = SynchedEntityData.defineId(BCTank.class, EntityDataSerializers.BOOLEAN);

    public Vec3 miningTarget = Vec3.ZERO;

    protected float getGoToPositionSpeed() { return 1.55f; }
    protected float getMarchSpeedModifier() { return 0.95f; }
    protected int getDirectionToWalkTicks() { return 45; }

    public static final byte
            IDLE = 0;

    public void setAnim(byte value) {
        this.entityData.set(CURRENT_ANIM, value);
    }
    public byte getAnim() {
        return this.entityData.get(CURRENT_ANIM);
    }
    public void setIsMining(boolean value, Vec3 pos) {
        setIsMining(value);

        miningTarget = pos.subtract(getEyePosition(1));
        directionToWalkVec3 = miningTarget.normalize();
    }
    public void setIsMining(boolean value) {
        this.entityData.set(IS_MINING, value);
    }
    public boolean getIsMining() {
        return this.entityData.get(IS_MINING);
    }

    public Vec3 getMiningTarget() {
        return getEyePosition(1).add(miningTarget);
    }

    public final static float width = 0.4f;
    public final static float height = 0.32f;

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CURRENT_ANIM, IDLE);
        this.entityData.define(IS_MINING, false);
    }

    @Override
    public void setupAnimationStates() {

    }

    @Override
    public void tick() {
        super.tick();
    }

    public boolean performAttack() {
        if (getIsMining()){
            Vec3 target = getMiningTarget();
            getLookControl().setLookAt(target);
            return shootAtPosition(target);
        }
        return super.performAttack();
    }

    public float getMaxShootDistance() { return 5.25F; }
    /*
    public boolean shootAtPosition(Vec3 target, boolean look) {
        if (look) lookAt(EntityAnchorArgument.Anchor.FEET, target);

        getNavigation().stop();

        if (bulletsLeft <= 0 || fireCooldown > 0) { return false; }

        Vec3 start = new Vec3(
            getX(),
            getY(),
            getZ()
        );

        Vec3 toAdd = new Vec3(0, height, 0);
        Direction direction = ((IGravityEntity)this).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            toAdd = RotationUtil.vecPlayerToWorld(toAdd,direction);
        }

        shootSingleBulletAtPosition(start.add(toAdd), target);

        rechargeCheck();
        return true;
    }*/


    public void shootSingleBulletAtPosition(Vec3 positionShoot, Vec3 targetPosition) {
        BCMissileEntity bullet = new BCMissileEntity(level(), getUser());
        level().addFreshEntity(bullet);
        bullet.absMoveTo(positionShoot.x, positionShoot.y, positionShoot.z);
        bullet.setInitialPos(positionShoot);
        bullet.setIsMiningBullet(getIsMining());
        bullet.setMaxDistance(getMaxShootDistance());
        Vec3 result = targetPosition.subtract(positionShoot);

        bullet.shoot(result.x, result.y, result.z, 3.5F, 1.05F);
        level().playSound(null, this.blockPosition(), getFireSound(), SoundSource.PLAYERS, getFireSoundVolume(), getFireSoundPitch());
    }



    protected void tickWalk() {
        if (getIsMining()) {

            Vec3 currentPos = getPosition(1);
            Vec3 target = currentPos.add(directionToWalkVec3.scale(1.4));

            getMoveControl().setWantedPosition(target.x, target.y, target.z, getMarchSpeedModifier());

        }else {
            super.tickWalk();
        }
    }

    public SoundEvent getFireSound() { return ModSounds.BC_BUNDLE_SHOT_EVENT; }

    public float getFireSoundVolume() { return 1.2F; }
    public int getFireCooldownMax() { return 22; }
    public float getFireSoundPitch() { return 1f; }
    protected int getRechargeTime() { return 70; }
    public int getBulletsAmount() { return 8; }
}
