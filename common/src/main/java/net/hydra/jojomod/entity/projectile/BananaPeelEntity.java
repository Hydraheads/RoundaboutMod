package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TheEndGatewayBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class BananaPeelEntity extends ThrowableItemProjectile {
    public BananaPeelEntity(EntityType<? extends ThrowableItemProjectile> $$0, Level $$1) {
        super($$0, $$1);
    }

    @Override
    public void tick() {
        super.tick();
        VoxelShape collider = level().getBlockState(blockPosition()).getCollisionShape(level(), blockPosition());
        if (!collider.isEmpty() && !collider.bounds().contains(getX(), getY(), getZ())) {
            Vec3 pos = new Vec3(blockPosition().getCenter().x(),
                    blockPosition().getY() + level().getBlockState(blockPosition()).getCollisionShape(level(),
                            blockPosition()).max(Direction.Axis.Y), blockPosition().getCenter().z());
            setPos(pos);
            setDeltaMovement(Vec3.ZERO);
            this.updateRotation();
        }
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        return ModItems.BANANA_PEEL;
    }

    @Override
    public boolean canCollideWith(Entity $$0) {
        return $$0 instanceof BananaPeelEntity;
    }
}
