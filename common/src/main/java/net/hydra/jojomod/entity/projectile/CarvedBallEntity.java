package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class CarvedBallEntity extends ThrowableProjectile {
    private static final EntityDataAccessor<BlockState> DATA_BLOCK_STATE =
            SynchedEntityData.defineId(CarvedBallEntity.class, EntityDataSerializers.BLOCK_STATE);

    private static final int MAX_LIFETIME = 28;
    private static final float BALL_DAMAGE = 2.5F;

    public CarvedBallEntity(EntityType<? extends CarvedBallEntity> type, Level level) {
        super(type, level);
    }

    public CarvedBallEntity(Level level, Entity owner, BlockState carvedState) {
        super(ModEntities.CARVED_BALL, level);
        this.setOwner(owner);
        this.setBlockState(carvedState);
    }

    public void setBlockState(BlockState state) {
        this.entityData.set(DATA_BLOCK_STATE, state == null || state.isAir() ? Blocks.STONE.defaultBlockState() : state);
    }

    public BlockState getBlockState() {
        return this.entityData.get(DATA_BLOCK_STATE);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_BLOCK_STATE, Blocks.STONE.defaultBlockState());
    }

    @Override
    protected float getGravity() {
        return 0.035F;
    }

    @Override
    protected boolean canHitEntity(Entity target) {
        Entity owner = this.getOwner();
        if (owner != null && owner.getUUID().equals(target.getUUID())) {
            return false;
        }
        if (target instanceof CarvedBallEntity || target instanceof SoftAndWetBubbleEntity) {
            return false;
        }
        return super.canHitEntity(target);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide) {
            this.level().addParticle(
                    new BlockParticleOption(ParticleTypes.BLOCK, getBlockState()),
                    this.getX(), this.getY(), this.getZ(),
                    0.0D, 0.0D, 0.0D
            );
        } else if (this.tickCount >= MAX_LIFETIME) {
            spawnBreakParticles();
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if (this.level().isClientSide) {
            return;
        }

        Entity target = hitResult.getEntity();
        Entity owner = this.getOwner();
        DamageSource source = ModDamageTypes.of(this.level(), ModDamageTypes.BLADED_BOWLER_HAT, this, owner == null ? this : owner);

        if (target instanceof LivingEntity livingTarget) {
            livingTarget.invulnerableTime = 0;
        }

        if (target.hurt(source, BALL_DAMAGE)) {
            if (owner instanceof Player player
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
                spinPowers.addSpinExp(1);
            }
        }

        spawnBreakParticles();
        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
        if (!this.level().isClientSide) {
            BlockState state = getBlockState();
            this.level().playSound(null, this.blockPosition(), state.getSoundType().getHitSound(), SoundSource.BLOCKS, 0.6F, 1.2F);
            spawnBreakParticles();
            this.discard();
        }
    }

    private void spawnBreakParticles() {
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, getBlockState()),
                    this.getX(), this.getY(), this.getZ(),
                    6, 0.1D, 0.1D, 0.1D, 0.12D
            );
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.put("CarvedState", NbtUtils.writeBlockState(getBlockState()));
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("CarvedState", 10)) {
            this.setBlockState(NbtUtils.readBlockState(this.level().holderLookup(Registries.BLOCK), tag.getCompound("CarvedState")));
        }
    }
}