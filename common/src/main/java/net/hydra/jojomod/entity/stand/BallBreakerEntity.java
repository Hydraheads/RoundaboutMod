package net.hydra.jojomod.entity.stand;

import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.UUID;

public class BallBreakerEntity extends StandEntity {
    private static final int EMERGE_TICKS = 18;
    private static final int PAUSE_TICKS = 15;
    private static final int BURST_DASH_START_TICK = 11;
    private static final int DASH_MAX_TICKS = 20;
    private static final int FOLLOW_THROUGH_TICKS = 4;
    private static final int MAX_LIFETIME_TICKS = 100;
    private static final double DASH_SPEED = 1.6D;
    private static final double CONTACT_DISTANCE = 1.25D;
    private static final double MAX_TRACK_DISTANCE_SQR = 60.0D * 60.0D;
    private static final double FOLLOW_THROUGH_DRAG = 0.65D;

    private Vec3 followThroughDir = Vec3.ZERO;
    private double followThroughSpeed = 0.0D;
    private byte phase = PHASE_IDLE;
    private int phaseTicks = 0;
    private int despawnAtTick = -1;
    private byte lastClientAnim = -1;
    @Nullable private UUID targetId = null;

    public BallBreakerEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
        this.setFadeOut(this.getMaxFade());
    }

    private static final EntityDataAccessor<Integer> DYE_COLOR =
            SynchedEntityData.defineId(BallBreakerEntity.class, EntityDataSerializers.INT);

    public final AnimationState emerge = new AnimationState();
    public final AnimationState burst = new AnimationState();

    public static final byte
            EMERGE = 82,
            BURST_HOLD = 83,
            BURST = 84;

    private static final byte
            PHASE_IDLE = 0,
            PHASE_EMERGE = 1,
            PHASE_PAUSE = 2,
            PHASE_BURST_WINDUP = 3,
            PHASE_DASH = 4,
            PHASE_DONE = 5;

    @Override
    protected void defineSynchedData() {
        if (!this.entityData.hasItem(DYE_COLOR)) {
            super.defineSynchedData();
            this.entityData.define(DYE_COLOR, SteelBallItem.DEFAULT_COLOR);
        }
    }

    public void triggerEmergeAndBurst(LivingEntity target, @Nullable Entity owner) {
        this.setUser(owner instanceof LivingEntity livingOwner ? livingOwner : null);
        this.targetId = target.getUUID();
        this.phase = PHASE_EMERGE;
        this.phaseTicks = 0;
        this.despawnAtTick = -1;
        this.setAnimation(EMERGE);
        orientToward(target.getBoundingBox().getCenter(), true);
    }

    public boolean hasBurstFinished() {
        return this.phase == PHASE_DONE || this.isRemoved();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.yBodyRot = this.getYRot();
            this.yBodyRotO = this.yRotO;
            this.yHeadRot = this.getYRot();
            this.yHeadRotO = this.yRotO;
            return;
        }
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        if (this.tickCount >= MAX_LIFETIME_TICKS) {
            this.phase = PHASE_DONE;
            this.forceDespawn(true);
            return;
        }
        if (this.phase == PHASE_IDLE) {
            return;
        }
        if (this.phase == PHASE_DONE) {
            this.followThroughSpeed *= FOLLOW_THROUGH_DRAG;
            if (this.followThroughSpeed > 0.02D) {
                this.setPos(
                        this.getX() + this.followThroughDir.x * this.followThroughSpeed,
                        this.getY() + this.followThroughDir.y * this.followThroughSpeed,
                        this.getZ() + this.followThroughDir.z * this.followThroughSpeed
                );
            }
            if (this.despawnAtTick >= 0 && this.tickCount >= this.despawnAtTick) {
                this.despawnAtTick = -1;
                this.forceDespawn(true);
            }
            return;
        }

        LivingEntity target = resolveTarget(serverLevel);
        if (target == null || !target.isAlive() || target.isSpectator()
                || PowerTypes.isInADifferentExistence(this, target)
                || this.distanceToSqr(target) > MAX_TRACK_DISTANCE_SQR) {
            this.phase = PHASE_DONE;
            this.forceDespawn(true);
            return;
        }

        this.setDeltaMovement(Vec3.ZERO);
        Vec3 targetCenter = target.getBoundingBox().getCenter();
        this.phaseTicks++;

        if (this.phase == PHASE_EMERGE) {
            orientToward(targetCenter, false);
            if (this.phaseTicks >= EMERGE_TICKS) {
                this.phase = PHASE_PAUSE;
                this.phaseTicks = 0;
                this.setAnimation(BURST_HOLD);
            }
        } else if (this.phase == PHASE_PAUSE) {
            orientToward(targetCenter, false);
            if (this.phaseTicks >= PAUSE_TICKS) {
                this.phase = PHASE_BURST_WINDUP;
                this.phaseTicks = 0;
                this.setAnimation(BURST);
            }
        } else if (this.phase == PHASE_BURST_WINDUP) {
            orientToward(targetCenter, false);
            if (this.phaseTicks >= BURST_DASH_START_TICK) {
                this.phase = PHASE_DASH;
                this.phaseTicks = 0;
            }
        }

        if (this.phase == PHASE_DASH) {
            if (this.phaseTicks > DASH_MAX_TICKS) {
                this.phase = PHASE_DONE;
                this.forceDespawn(true);
                return;
            }
            Vec3 toTarget = targetCenter.subtract(this.position());
            double dist = toTarget.length();
            Vec3 dashDir = dist > 1.0E-4D ? toTarget.scale(1.0D / dist) : this.getLookAngle();
            orientToward(targetCenter, false);

            if (dist <= Math.max(CONTACT_DISTANCE, DASH_SPEED)
                    || this.getBoundingBox().inflate(0.6D).intersects(target.getBoundingBox())) {
                this.setPos(
                        this.getX() + dashDir.x * DASH_SPEED,
                        this.getY() + dashDir.y * DASH_SPEED,
                        this.getZ() + dashDir.z * DASH_SPEED
                );
                impactTarget(target, dashDir);
            } else {
                this.setPos(
                        this.getX() + dashDir.x * DASH_SPEED,
                        this.getY() + dashDir.y * DASH_SPEED,
                        this.getZ() + dashDir.z * DASH_SPEED
                );
            }
        }
    }

    private void impactTarget(LivingEntity target, Vec3 dashDir) {
        this.phase = PHASE_DONE;
        this.despawnAtTick = this.tickCount + FOLLOW_THROUGH_TICKS;
        this.followThroughDir = dashDir;
        this.followThroughSpeed = DASH_SPEED;

        LivingEntity owner = this.getUser();
        DamageSource source = ModDamageTypes.of(this.level(), ModDamageTypes.BALL_BREAKER, this, owner == null ? this : owner);

        // TODO: replace this with a stand reduced damage thingy like everything else
        if (target.hurt(source,5)) {
            Vec3 vec3d2 = dashDir.normalize().scale(3F).add(0, 0.8F, 0);
            MainUtil.takeLiteralUnresistableKnockbackWithY(target,
                    vec3d2.x,
                    vec3d2.y,
                    vec3d2.z);
            target.addEffect(new MobEffectInstance(ModEffects.CRIPPLED, 200, 1));
            MainUtil.makeBleed(target, 1, 200, owner);
        }

        // insert hype moments and aura here
    }

    @Nullable
    private LivingEntity resolveTarget(ServerLevel serverLevel) {
        if (this.targetId == null) {
            return null;
        }
        Entity entity = serverLevel.getEntity(this.targetId);
        return entity instanceof LivingEntity living ? living : null;
    }

    private void orientToward(Vec3 targetPos, boolean snapPrev) {
        Vec3 dir = targetPos.subtract(this.position());
        if (dir.lengthSqr() <= 1.0E-6D) {
            return;
        }
        Vec3 norm = dir.normalize();
        double horiz = Math.sqrt(norm.x * norm.x + norm.z * norm.z);
        if (horiz > 0.05D) {
            float yaw = (float) (Mth.atan2(-norm.x, norm.z) * (180.0D / Math.PI));
            this.setYRot(yaw);
            this.setYBodyRot(yaw);
            this.setYHeadRot(yaw);
            if (snapPrev) {
                this.yRotO = yaw;
                this.yBodyRotO = yaw;
                this.yHeadRotO = yaw;
            }
        }
        float pitch = (float) (-Mth.atan2(norm.y, horiz) * (180.0D / Math.PI));
        this.setXRot(pitch);
        if (snapPrev) {
            this.xRotO = pitch;
        }
    }

    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
        byte anim = this.getAnimation();
        if (anim == EMERGE) {
            if (this.lastClientAnim != EMERGE) {
                this.emerge.start(this.tickCount);
            } else {
                this.emerge.startIfStopped(this.tickCount);
            }
            this.burst.stop();
        } else if (anim == BURST_HOLD) {
            this.emerge.stop();
            this.burst.startIfStopped(this.tickCount);
        } else if (anim == BURST) {
            this.emerge.stop();
            if (this.lastClientAnim != BURST) {
                this.burst.start(this.tickCount);
            } else {
                this.burst.startIfStopped(this.tickCount);
            }
        } else {
            this.emerge.stop();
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
