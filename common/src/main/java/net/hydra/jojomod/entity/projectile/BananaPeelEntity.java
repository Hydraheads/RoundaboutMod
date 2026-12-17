package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TheEndGatewayBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BananaPeelEntity extends ThrowableItemProjectile {
    public BananaPeelEntity(EntityType<? extends ThrowableItemProjectile> $$0, Level $$1) {
        super($$0, $$1);
    }

    public static final double MINIMUM_SLIP_SPEED = 1;

    @Override
    public void tick() {
        Vec3 ogDelta = getDeltaMovement();
        Vec3 ogPos = getPosition(1);
        super.tick();
        setPos(ogPos);
        setDeltaMovement(ogDelta);
        updateRotation();
        HitResult $$0 = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        boolean $$1 = false;
        if ($$0.getType() == HitResult.Type.BLOCK) {
            BlockPos $$2 = ((BlockHitResult)$$0).getBlockPos();
            BlockState $$3 = this.level().getBlockState($$2);
            if ($$3.is(Blocks.NETHER_PORTAL)) {
                this.handleInsidePortal($$2);
                $$1 = true;
            } else if ($$3.is(Blocks.END_GATEWAY)) {
                BlockEntity $$4 = this.level().getBlockEntity($$2);
                if ($$4 instanceof TheEndGatewayBlockEntity && TheEndGatewayBlockEntity.canEntityTeleport(this)) {
                    TheEndGatewayBlockEntity.teleportEntity(this.level(), $$2, $$3, this, (TheEndGatewayBlockEntity)$$4);
                }

                $$1 = true;
            }
        }

        if ($$0.getType() != HitResult.Type.MISS && !$$1) {
            this.onHit($$0);
        }
        boolean isGrounded = false;
        Vec3 $$5 = this.getDeltaMovement();
        Vec3 collisionVec = $$5.add(getPosition(1));
        BlockHitResult hitResult = level().clip(
                new ClipContext(getPosition(1), getPosition(1).add($$5), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, this));
        if (hitResult.getType() == HitResult.Type.BLOCK) {
            isGrounded = true;
            collisionVec = hitResult.getLocation();
        }
        double $$6 = collisionVec.x();
        double $$7 = collisionVec.y();
        double $$8 = collisionVec.z();
        this.updateRotation();
        float $$11;
        if (this.isInWater()) {
            for (int $$9 = 0; $$9 < 4; $$9++) {
                this.level().addParticle(ParticleTypes.BUBBLE, $$6 - $$5.x * 0.25, $$7 - $$5.y * 0.25, $$8 - $$5.z * 0.25, $$5.x, $$5.y, $$5.z);
            }

            $$11 = 0.8F;
        } else {
            $$11 = 0.99F;
        }

        this.setOnGround(isGrounded);
        this.setDeltaMovement(collisionVec.subtract(getPosition(1)).scale((double)$$11));
        if (!this.isNoGravity() && !onGround()) {
            Vec3 $$13 = this.getDeltaMovement().subtract(0, this.getGravity(), 0);
            if (level().clip(
                    new ClipContext(getPosition(1), getPosition(1).add($$13), ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.ANY, this)).getType() != HitResult.Type.BLOCK) {
                setDeltaMovement($$13);
            }
            else {
                setDeltaMovement(Vec3.ZERO);
            }
        }

        this.setPos($$6, $$7, $$8);

        List<Entity> toSlip = level().getEntities(this, getBoundingBox(), this::canSlipEntity);
        toSlip.forEach(this::slipEntity);
    }

    protected @NotNull Item getDefaultItem() {
        return ModItems.BANANA_PEEL;
    }

    public void slipEntity(Entity ent) {
        ent.sendSystemMessage(Component.literal("WOAH IM SLIPPING"));
    }

    private boolean canSlipEntity(Entity ent) {
        return !(ent instanceof Player PE && PE.isCrouching())
                && ent.getDeltaMovement().length() >= MINIMUM_SLIP_SPEED
                && ent.onGround() && this.onGround() && !MainUtil.isBossMob(ent);
    }
}
