package net.hydra.jojomod.entity.badCompanyTroops;

import net.hydra.jojomod.entity.stand.MultipleTypeStand;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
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

    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.17F)
                .add(Attributes.FLYING_SPEED, 0.3F)
                .add(Attributes.MAX_HEALTH, 15.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    public float getMaxShootDistance() { return 8.5F; }

    public SoundEvent getFireSound() { return ModSounds.BC_SOLDIER_SHOT_EVENT; }
    public final AnimationState idle = new AnimationState();

    public final static float width = 0.5F;
    public final static float height = 0.5F;

    @Override
    public void setupAnimationStates() {
        idle.startIfStopped(tickCount);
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
}
