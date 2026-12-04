package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.powers.power_types.spin.SpinThrowBehavior;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class SpinThrownItemEntity extends ThrowableItemProjectile {
    private int bounces = 0;

    public SpinThrownItemEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public SpinThrownItemEntity(EntityType<? extends ThrowableItemProjectile> type, LivingEntity shooter, Level level) {
        super(type, shooter, level);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.IRON_NUGGET;
    }

    private SpinThrowBehavior getBehavior() {
        return SpinThrowRegistry.get(this.getItem().getItem());
    }

    @Override
    protected float getGravity() {
        SpinThrowBehavior behavior = getBehavior();
        return behavior != null ? behavior.getGravity() : super.getGravity();
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            SpinThrowBehavior behavior = getBehavior();
            if (behavior != null) {
                behavior.onTick(this);
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide()) {
            if (result.getEntity() == this.getOwner() && this.tickCount < 5) {
                return;
            }
            SpinThrowBehavior behavior = getBehavior();
            if (behavior != null) {
                behavior.onHitEntity(this, result);
                finishOrDrop(behavior);
            } else {
                this.discard();
            }
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide()) {
            SpinThrowBehavior behavior = getBehavior();
            if (behavior != null) {
                behavior.onHitBlock(this, result);
                if (this.bounces < behavior.getMaxBounces()) {
                    this.bounces++;
                    bounceOffFace(result.getDirection());
                    return;
                }
                finishOrDrop(behavior);
            } else {
                this.discard();
            }
        }
    }

    private void bounceOffFace(Direction face) {
        Vec3 motion = this.getDeltaMovement();
        double restitution = 0.75D;
        Vec3 reflected = switch (face.getAxis()) {
            case X -> new Vec3(-motion.x * restitution, motion.y * restitution, motion.z * restitution);
            case Y -> new Vec3(motion.x * restitution, -motion.y * restitution, motion.z * restitution);
            case Z -> new Vec3(motion.x * restitution, motion.y * restitution, -motion.z * restitution);
        };
        this.setDeltaMovement(reflected);
    }

    private void finishOrDrop(SpinThrowBehavior behavior) {
        if (behavior.shouldDropItemOnFinish()) {
            ItemEntity drop = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.getItem().copy());
            this.level().addFreshEntity(drop);
        }
        this.discard();
    }
}