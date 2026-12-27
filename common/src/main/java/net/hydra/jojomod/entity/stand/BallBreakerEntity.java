package net.hydra.jojomod.entity.stand;

import net.hydra.jojomod.item.SteelBallItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;

public class BallBreakerEntity extends StandEntity {
    public BallBreakerEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
    }
    private static final EntityDataAccessor<Integer> DYE_COLOR =
            SynchedEntityData.defineId(BallBreakerEntity.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData() {
        if (!this.entityData.hasItem(DYE_COLOR)) {
            super.defineSynchedData();
            this.entityData.define(DYE_COLOR, SteelBallItem.DEFAULT_COLOR);
        }
    }

    public final AnimationState punt = new AnimationState();
    public final AnimationState burst = new AnimationState();

    public static final byte
            PUNT_HOLD = 83,
            PUNT = 84,
            BURST_HOLD = 85,
            BURST = 86;

    private int burstAtTick = -1;
    private int despawnAtTick = -1;
    private byte lastClientAnim = -1;

    public void triggerPunt() {
        this.setAnimation(PUNT);
        this.despawnAtTick = this.tickCount + 12;
    }

    public void triggerBurst() {
        this.setAnimation(BURST_HOLD);
        this.burstAtTick = this.tickCount + 3;
        this.despawnAtTick = -1;
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide) {
            if (this.burstAtTick >= 0 && this.tickCount >= this.burstAtTick) {
                this.burstAtTick = -1;
                this.setAnimation(BURST);
                this.despawnAtTick = this.tickCount + 3;
            }
            if ((this.despawnAtTick >= 0 && this.tickCount >= this.despawnAtTick)
                    || this.tickCount >= 40) {
                this.forceDespawn(true);
            }
        }
        super.tick();
    }

    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
        byte anim = this.getAnimation();
        if (anim == PUNT_HOLD || anim == PUNT) {
            this.punt.startIfStopped(this.tickCount);
        } else {
            this.punt.stop();
        }
        if (anim == BURST_HOLD) {
            this.burst.startIfStopped(this.tickCount);
        } else if (anim == BURST) {
            if (this.lastClientAnim != BURST) {
                this.burst.start(this.tickCount);
            } else {
                this.burst.startIfStopped(this.tickCount);
            }
        } else {
            this.burst.stop();
        }
        this.lastClientAnim = anim;
    }

    @Override
    public boolean needsActive(){
        return false;
    }

    @Override
    public boolean lockPos(){
        return false;
    }

    @Override
    public boolean canBeHitByStands() { return false;}

    @Override
    public boolean mayInteract(Level $$0, BlockPos pos) { return false;}

    @Override
    public boolean canChangeDimensions() {
        return false;
    }

    @Override
    public boolean canAttack(LivingEntity le){
        return false;
    }

    @Override
    public boolean isInvulnerable() { return true;}

    @Override
    public boolean isNoGravity() { return true;}

    @Override
    public boolean hasNoPhysics(){
        return true;
    }

    // ball breaker is basically purely visual, it doesn't really need a user since it pops in then vanishes
    @Override
    public boolean getNeedsUser() {
        return false;
    }

    public int getDyeColor() {
        return this.entityData.get(DYE_COLOR);
    }

    public void setDyeColor(int rgb) {
        this.entityData.set(DYE_COLOR, rgb);
    }

}
