package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BananaPeelEntity extends ThrowableItemProjectile {
    public BananaPeelEntity(EntityType<? extends ThrowableItemProjectile> $$0, Level $$1) {
        super($$0, $$1);
    }

    @Override
    public void tick() {
        super.tick();

        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();
        Vec3 $$0 = this.getDeltaMovement();

        if (this.level().isClientSide) {
            this.noPhysics = false;
        } else {
            this.noPhysics = !this.level().noCollision(this, this.getBoundingBox().deflate(1.0E-7));
            if (this.noPhysics) {
                this.moveTowardsClosestSpace(this.getX(), (this.getBoundingBox().minY + this.getBoundingBox().maxY) / 2.0, this.getZ());
            }
        }

        if (!this.onGround() || this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-5F || (this.tickCount + this.getId()) % 4 == 0) {
            this.move(MoverType.SELF, this.getDeltaMovement());
            float $$2 = 0.98F;
            if (this.onGround()) {
                $$2 = this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction() * 0.98F;
            }

            this.setDeltaMovement(this.getDeltaMovement().multiply((double)$$2, 0.98, (double)$$2));
            if (this.onGround()) {
                Vec3 $$3 = this.getDeltaMovement();
                if ($$3.y < 0.0) {
                    this.setDeltaMovement($$3.multiply(1.0, -0.5, 1.0));
                }
            }
        }

        this.hasImpulse = this.hasImpulse | this.updateInWaterStateAndDoFluidPushing();
        if (!this.level().isClientSide) {
            double $$6 = this.getDeltaMovement().subtract($$0).lengthSqr();
            if ($$6 > 0.01) {
                this.hasImpulse = true;
            }
        }
    }

    @Override
    protected BlockPos getBlockPosBelowThatAffectsMyMovement() {
        return this.getOnPos(0.999999F);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.BANANA_PEEL;
    }
}
