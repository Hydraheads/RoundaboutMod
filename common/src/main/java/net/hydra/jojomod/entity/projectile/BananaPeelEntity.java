package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TheEndGatewayBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class BananaPeelEntity extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Boolean> IS_THROWN = SynchedEntityData.defineId(
            BananaPeelEntity.class, EntityDataSerializers.BOOLEAN
    );

    // will make a config option at some point
    public static final int MAXIMUM_TICKS_BEFORE_SLIPPABLE = 10;

    private int ticksUntilSlippable = MAXIMUM_TICKS_BEFORE_SLIPPABLE;

    public BananaPeelEntity(EntityType<? extends ThrowableItemProjectile> $$0, Level $$1) {
        super($$0, $$1);
    }

    public BananaPeelEntity(LivingEntity thrower, Level $$1) {
        super(ModEntities.BANANA_PEEL, thrower, $$1);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.getEntityData().define(IS_THROWN, false);
    }

    @Override
    public void tick() {
        Vec3 ogDelta = getDeltaMovement();
        Vec3 ogPos = getPosition(1);
        super.tick();
        setPos(ogPos);
        setDeltaMovement(ogDelta);
        HitResult $$0 = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if ($$0.getType() == HitResult.Type.BLOCK) {
            BlockPos $$2 = ((BlockHitResult)$$0).getBlockPos();
            BlockState $$3 = this.level().getBlockState($$2);
            if ($$3.is(Blocks.NETHER_PORTAL)) {
                this.handleInsidePortal($$2);
            } else if ($$3.is(Blocks.END_GATEWAY)) {
                BlockEntity $$4 = this.level().getBlockEntity($$2);
                if ($$4 instanceof TheEndGatewayBlockEntity && TheEndGatewayBlockEntity.canEntityTeleport(this)) {
                    TheEndGatewayBlockEntity.teleportEntity(this.level(), $$2, $$3, this, (TheEndGatewayBlockEntity)$$4);
                }
            }
        }

        boolean isGrounded = false;
        Vec3 deltaMove = collideButICanUseIt(this.getDeltaMovement());
        float wallFriction = deltaMove.equals(this.getDeltaMovement()) ? 0.0f : 0.5f;
        Vec3 collisionVec = deltaMove.add(getPosition(1));
        double $$6 = collisionVec.x();
        double $$7 = collisionVec.y();
        double $$8 = collisionVec.z();
        float $$11;
        if (this.isInWater()) {
            for (int $$9 = 0; $$9 < 4; $$9++) {
                this.level().addParticle(ParticleTypes.BUBBLE, $$6 - deltaMove.x * 0.25, $$7 - deltaMove.y * 0.25, $$8 - deltaMove.z * 0.25, deltaMove.x, deltaMove.y, deltaMove.z);
            }

            $$11 = 0.8F;
        } else {
            $$11 = 0.99F;
        }
        $$11 -= wallFriction;

        this.setDeltaMovement(collisionVec.subtract(getPosition(1)).scale((double)$$11));
        if (!this.isNoGravity()) {
            Vec3 $$13 = this.getDeltaMovement().subtract(0, this.getGravity(), 0);
            if (level().clip(
                    new ClipContext(getPosition(1), getPosition(1).add($$13), ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.ANY, this)).getType() != HitResult.Type.BLOCK) {
                setDeltaMovement($$13);
            }
            else {
                isGrounded = true;
                setDeltaMovement(Vec3.ZERO);
            }
        }

        this.setPos($$6, $$7, $$8);

        setOnGround(isGrounded);
        if (!isGrounded) {
            ticksUntilSlippable = MAXIMUM_TICKS_BEFORE_SLIPPABLE;
        }
        else {
            if (entityData.get(IS_THROWN)) {
                entityData.set(IS_THROWN, false);
            }
            if (ticksUntilSlippable > 0) {
                ticksUntilSlippable--;
            }
            else {
                List<Entity> toSlip = level().getEntities(this, getBoundingBox(), this::canSlipEntity);
                toSlip.forEach(this::slipEntity);
                if (!toSlip.isEmpty()) {
                    discard();
                }
            }
        }
    }

    protected @NotNull Item getDefaultItem() {
        return ModItems.BANANA_PEEL;
    }

    public void slipEntity(Entity ent) {
        List<Entity> toSlip = new ArrayList<>();
        ent.getPassengersAndSelf().forEach(toSlip::add);
        toSlip.removeIf(entity -> !canSlipEntity(entity));
        ent.unRide();
        Vec3 deltaMovement = ent.getDeltaMovement();
        for (Entity slippee : toSlip) {
            Vec3 slipMovement = new Vec3(deltaMovement.x * -4, 0.25, deltaMovement.z * -4);
            slippee.setDeltaMovement(slipMovement);
            ((StandUser) slippee).roundabout$setBananaSlipCooldown(10);
            slippee.fallDistance += 1;
        }
    }

    private boolean canSlipEntity(Entity ent) {
        return ent instanceof LivingEntity
                && !(ent instanceof Player PE && PE.isCrouching())
                && ent.onGround()
                && onGround()
                && getDeltaMovement().equals(Vec3.ZERO)
                && !((StandUser) ent).roundabout$isOnBananaSlipCooldown()
                && !MainUtil.isBossMob(ent);
    }

    public boolean isThrown() {
        return entityData.get(IS_THROWN);
    }

    public void setThrown(boolean thrown) {
        entityData.set(IS_THROWN, thrown);
    }

    @Override
    protected float getGravity() {
        return 0.06f;
    }

    private Vec3 collideButICanUseIt(Vec3 deltaMove) {
        AABB aabb = this.getBoundingBox();
        List<VoxelShape> list = this.level().getEntityCollisions(this, aabb.expandTowards(deltaMove));

        return deltaMove.lengthSqr() == 0.0D ? deltaMove : collideBoundingBox(this, deltaMove, aabb, this.level(), list);
    }
}
