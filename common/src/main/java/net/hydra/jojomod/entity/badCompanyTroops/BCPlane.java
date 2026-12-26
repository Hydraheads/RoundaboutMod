package net.hydra.jojomod.entity.badCompanyTroops;

import net.hydra.jojomod.entity.stand.MultipleTypeStand;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class BCPlane extends BCTroop{
    public BCPlane(EntityType<? extends BCTroop> entityType, Level world) {
        super(entityType, world);
        this.moveControl = new FlyingMoveControl(this, 20, true);
    }


    protected PathNavigation createNavigation(Level p_27815_) {
        FlyingPathNavigation flyingpathnavigation = new FlyingPathNavigation(this, p_27815_) {
            public boolean isStableDestination(BlockPos p_27947_) {
                return true;
            }
        };
        flyingpathnavigation.setCanOpenDoors(false);
        flyingpathnavigation.setCanFloat(true);
        flyingpathnavigation.setCanPassDoors(true);
        return flyingpathnavigation;
    }


    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.17F)
                .add(Attributes.FLYING_SPEED, 0.3F)
                .add(Attributes.MAX_HEALTH, 15.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    public float getMaxShootDistance() { return 8.5F; }

    public SoundEvent getFireSound() { return ModSounds.BC_SOLDIER_SHOT_EVENT; }
    public final AnimationState idle = new AnimationState();

    public final static float width = 0.5F;
    public final static float height = 0.5F;

    @Override
    public void setupAnimationStates() {
        idle.startIfStopped(tickCount - getUniqueAnimTickOffset());
    }

    public int getUniqueAnimTickOffset() {
        return this.getId() * 3;
    }

    public int getBulletsAmount() { return 24; }
    public float getFireSoundVolume() { return 1.2F; }
    public int getFireCooldownMax() { return 3; }
    public float getFireSoundPitch() { return 1f; }
    protected int getRechargeTime() { return 120; }

    public void travel(Vec3 $$0) {
        if (this.isControlledByLocalInstance()) {
            if (this.isInWater()) {
                this.moveRelative(0.02F, $$0);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale((double)0.8F));
            } else if (this.isInLava()) {
                this.moveRelative(0.02F, $$0);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale((double)0.5F));
            } else {
                float $$1 = 0.91F;
                if (this.onGround()) {
                    $$1 = this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction() * 0.91F;
                }

                float $$2 = 0.16277137F / ($$1 * $$1 * $$1);
                $$1 = 0.91F;
                if (this.onGround()) {
                    $$1 = this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction() * 0.91F;
                }

                this.moveRelative(this.onGround() ? 0.1F * $$2 : 0.02F, $$0);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale((double)$$1));
            }
        }

        this.calculateEntityAnimation(false);
    }

    public boolean onClimbable() {
        return false;
    }


    protected void tickWalk() {
        if (directionToWalkTicks > 0) {
            Vec3 currentPos = getPosition(1);
            Vec3 target = currentPos.add(directionToWalkVec3.scale(2.3));

            getMoveControl().setWantedPosition(target.x, target.y, target.z, getGoToPositionSpeed());

            directionToWalkTicks--;
        }else if (marchForwards) {
            Vec3 currentPos = getPosition(1);
            Vec3 target = currentPos.add(directionToWalkVec3.scale(2.3));

            getMoveControl().setWantedPosition(target.x, target.y, target.z, getMarchSpeedModifier());
        }
    }


    class PlaneMoveControl extends MoveControl {
        private final int maxTurn;
        private final boolean hoversInPlace;

        public PlaneMoveControl(Mob p_24893_, int p_24894_, boolean p_24895_) {
            super(p_24893_);
            this.maxTurn = p_24894_;
            this.hoversInPlace = p_24895_;
        }

        public void tick() {
            if (this.operation == MoveControl.Operation.MOVE_TO) {
                this.operation = MoveControl.Operation.WAIT;
                this.mob.setNoGravity(true);
                double d0 = this.wantedX - this.mob.getX();
                double d1 = this.wantedY - this.mob.getY();
                double d2 = this.wantedZ - this.mob.getZ();
                double d3 = d0 * d0 + d1 * d1 + d2 * d2;
                if (d3 < (double)2.5000003E-7F) {
                    this.mob.setYya(0.0F);
                    this.mob.setZza(0.0F);
                    return;
                }

                float f = (float)(Mth.atan2(d2, d0) * (double)(180F / (float)Math.PI)) - 90.0F;
                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f, 90.0F));
                float f1;
                if (this.mob.onGround()) {
                    f1 = (float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
                } else {
                    f1 = (float)(this.speedModifier * this.mob.getAttributeValue(Attributes.FLYING_SPEED));
                }

                this.mob.setSpeed(f1);
                double d4 = Math.sqrt(d0 * d0 + d2 * d2);
                if (Math.abs(d1) > (double)1.0E-5F || Math.abs(d4) > (double)1.0E-5F) {
                    float f2 = (float)(-(Mth.atan2(d1, d4) * (double)(180F / (float)Math.PI)));
                    this.mob.setXRot(this.rotlerp(this.mob.getXRot(), f2, (float)this.maxTurn));
                    this.mob.setYya(d1 > 0.0D ? f1 : -f1);
                }
            } else {
                if (!this.hoversInPlace) {
                    this.mob.setNoGravity(false);
                }

                this.mob.setYya(0.0F);
                this.mob.setZza(0.0F);
            }

        }
    }
}
