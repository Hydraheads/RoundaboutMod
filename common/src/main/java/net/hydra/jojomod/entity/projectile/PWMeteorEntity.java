package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.block.GlassDoorBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.models.projectile.PWMeteorModel;
import net.hydra.jojomod.entity.FireProjectile;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.UnburnableProjectile;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.hydra.jojomod.entity.stand.PlanetWavesEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersMagiciansRed;
import net.hydra.jojomod.stand.powers.PowersPlanetWaves;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;

import java.util.List;
import java.util.UUID;

public class PWMeteorEntity extends AbstractHurtingProjectile implements UnburnableProjectile, FireProjectile {
    public PWMeteorEntity(EntityType<? extends PWMeteorEntity> $$0, Level $$1) {
        super($$0, $$1);
    }


    protected PWMeteorEntity(EntityType<? extends PWMeteorEntity> $$0, double $$1, double $$2, double $$3, Level $$4) {
        this($$0, $$4);
        this.setPos($$1, $$2, $$3);
    }


    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }

    private static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(PWMeteorEntity.class, EntityDataSerializers.INT);

    public LivingEntity standUser;
    public UUID standUserUUID;

    public int getUserID() {
        return this.getEntityData().get(USER_ID);
    }

    private static final EntityDataAccessor<Float> METEOR_SCALE =
            SynchedEntityData.defineId(PWMeteorEntity.class, EntityDataSerializers.FLOAT);

    public void setUserID(int idd) {
        this.getEntityData().set(USER_ID, idd);
        if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE) {
            this.standUser = LE;
            if (!this.level().isClientSide()) {
                standUserUUID = LE.getUUID();
            }
        }
    }

    public boolean isTracked = false;

    @Override
    public boolean isInWater() {
        return false;
    }

    public boolean isEffectivelyInWater() {
        return this.wasTouchingWater;
    }

    @Override
    protected float getInertia() {
        return 1F;
    }

    @Override
    public boolean isControlledByLocalInstance() {
        return super.isControlledByLocalInstance();
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    public void setOldPosAndRot2() {
        if (storeVec != null) {
            double $$0 = storeVec.x();
            double $$1 = storeVec.y();
            double $$2 = storeVec.z();
            this.xo = $$0;
            this.yo = $$1;
            this.zo = $$2;
            this.xOld = $$0;
            this.yOld = $$1;
            this.zOld = $$2;
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        }
    }

    public double renderRotation = 0;
    public double lastRenderRotation = 0;

    public void setRenderRotation(double rotation) {
        lastRenderRotation = renderRotation;
        renderRotation = rotation;
    }

    private static final EntityDataAccessor<Byte> PLANET_SKIN = SynchedEntityData.defineId(PWMeteorEntity.class, EntityDataSerializers.BYTE);

    public byte getSkin() {
        return this.entityData.get(PLANET_SKIN);
    }

    public void setSkin(byte scale) {
        this.entityData.set(PLANET_SKIN, scale);
    }

    public float getMeteorScale() {
        return this.entityData.get(METEOR_SCALE);
    }

    public void setMeteorScale(float scale) {
        this.entityData.set(METEOR_SCALE, scale);
    }

    private static final EntityDataAccessor<Boolean> SHOULD_SHRINK = SynchedEntityData.defineId(PWMeteorEntity.class, EntityDataSerializers.BOOLEAN);

    public boolean getShouldShrink() {
        return this.entityData.get(SHOULD_SHRINK);
    }

    public void setShouldShrink(boolean scale) {
        this.entityData.set(SHOULD_SHRINK, scale);
    }

    public Vec3 storeVec;

    public void setUser(LivingEntity User) {
        standUser = User;
        this.getEntityData().set(USER_ID, User.getId());
        if (!this.level().isClientSide()) {
            standUserUUID = User.getUUID();
        }
    }

    public boolean initialized = false;

    protected PWMeteorEntity(EntityType<PWMeteorEntity> $$0, LivingEntity $$1, Level $$2) {
        this($$0, $$1.getX(), $$1.getEyeY() - 0.1F, $$1.getZ(), $$2);
        this.setOwner($$1);
    }

    public PWMeteorEntity(LivingEntity $$1, Level $$2) {
        this(ModEntities.PW_METEOR, $$1.getX(), $$1.getEyeY() - 0.1F, $$1.getZ(), $$2);
        this.setOwner($$1);
    }

    public boolean isBundle = false;
    public int inWaterTicks = 0;
    private Vec3 spawnPosition = null;
    private static final double MAX_TRAVEL_DISTANCE = 200.0;

    public void tickWater() {
        inWaterTicks++;

        if (inWaterTicks >= 5 && !slowing && prepTime >= 40) {
            slowing = true;
            disintegrationSoundPlayed = false;
            stopParticles = true;
        }
    }

    private boolean playedDisintegrationSound = false;

    public void setTargetPos(Vec3 pos) {
        this.targetPos = pos;
        this.fixedTarget = pos != null;
    }

    private int chainIndex = 0;
    private boolean isChainStarter = false;
    private int chainSpawnDelay = 0;
    private boolean spawnedChildren = false;
    private int chainDelay = 0;
    private static final int CHAIN_CHILD_INTERVAL = 3; //Cuanto tardan los clones en salir
    private static final int CHAIN_CHILD_COUNT = 2;     //Cuantos son
    private int childrenSpawnedCount = 0;

    public void setChain(int index, boolean starter) {
        this.chainIndex = index;
        this.isChainStarter = starter;

        this.chainSpawnDelay = CHAIN_CHILD_INTERVAL;
    }

    int prepTime = 0;

    int getPrepTime() {
        return prepTime;
    }

    public Vec3 shootDirection = null;

    public float getRenderSize() {
        return renderSize;
    }

    public void setRenderSize(float renderSize) {
        this.renderSize = renderSize;
    }

    public float getLastRenderSize() {
        return lastRenderSize;
    }

    public float renderSize = 0;
    public float lastRenderSize = 0;
    public int saneAgeTicking;

    @Override
    public void tick() {
        super.tick();
        if (getPrepTime() < 40) {
            prepTime++;
            setMeteorScale((float) 2.5 * getPrepTime());
            if (getPrepTime() == 39) {
                if (shootDirection != null) {
                    this.shoot(shootDirection.x, shootDirection.y, shootDirection.z, 1.8F, 0.0F);
                }
            } else {
                if (getPrepTime() <= 1) {
                    setDeltaMovement(this.getDeltaMovement().scale(0.025));
                }
            }
        }
        Vec3 vel = this.getDeltaMovement();
        if (vel.lengthSqr() > 1.0E-7) {
            float newYaw = (float) (Mth.atan2(vel.x, vel.z) * (180F / Math.PI));
            float newPitch = -(float) (Mth.atan2(vel.y, Math.sqrt(vel.x * vel.x + vel.z * vel.z)) * (180F / Math.PI));

            this.setYRot(newYaw);
            this.setXRot(newPitch);

            if (this.tickCount <= 1) {
                this.yRotO = newYaw;
                this.xRotO = newPitch;
            }
        }

        if(this.level().isClientSide() && saneAgeTicking != this.tickCount){
            if(!getShouldShrink()) {
                if (lastRenderSize < 100) {
                    if (prepTime < 40) {
                        lastRenderSize += 2.5f;
                    }
                } else {
                    lastRenderSize = 100;
                }
            } else {
                lastRenderSize -= 2.5f * (10 / distanceTo(this.getUser()));
            }
        }
        saneAgeTicking = this.tickCount;
        if (this.level().isClientSide()) return;
        if (spawnPosition == null) {
            spawnPosition = this.position();
        } else {
            double traveled = spawnPosition.distanceTo(this.position());
            if (traveled >= MAX_TRAVEL_DISTANCE) {
                this.discard();
                return;
            }
        }
        if (this.isEffectivelyInWater()) {
            tickWater();
        } else {
            inWaterTicks = 0;
        }
        LivingEntity user = this.standUser;
        if (user == null || !user.isAlive()) {
            this.discard();
            return;
        }
        if (trackingUser && user != null && !slowing) {

            Vec3 velocity = this.getDeltaMovement();

            if (velocity.lengthSqr() > 0.0001) {

                Vec3 offset = this.position().subtract(
                        user.position().add(0, user.getBbHeight() * 0.5, 0)
                );

                double distance = offset.length();

                Vec3 towardUser = offset.scale(-1).normalize();

                Vec3 tangent = new Vec3(
                        -offset.z,
                        0,
                        offset.x
                ).normalize();

                Vec3 force;

                if (distance > 10.0) {
                    force = towardUser.scale(0.35);
                } else {
                    force = towardUser.scale((double) (ClientNetworking.getAppropriateConfig()
                            .PlanetWavesSettings.meteorTrackingPower) / 200);// mientras mas grande mas targeting fuerte


                    if (velocity.y < 0) {
                        force = force.add(0, 0.015, 0);
                    }
                }

                double speed = velocity.length();

                this.setDeltaMovement(
                        towardUser.scale(speed)
                );

            }
        }

        if (isChainStarter && childrenSpawnedCount < CHAIN_CHILD_COUNT) {

            if (chainSpawnDelay > 0) {
                chainSpawnDelay--;
                return;
            }

            childrenSpawnedCount++;
            chainSpawnDelay = CHAIN_CHILD_INTERVAL;

            PWMeteorEntity extra = new PWMeteorEntity(this.standUser, this.level());
            if (this instanceof PWStarEntity) {
                extra = new PWStarEntity(this.standUser, this.level());
            }
            extra.setSkin(getSkin());
            extra.setUser(this.standUser);
            extra.setOwner(this.standUser);
            extra.setTrackingUser(this.trackingUser);
            extra.setChain(childrenSpawnedCount, false);
            extra.griefing = this.griefing;

            double angle = this.random.nextDouble() * Math.PI * 2.0;
            double radius = 1.2 + this.random.nextDouble() * 1.5; // 1.2–2.7 block spread

            double offsetX = Math.cos(angle) * radius;
            double offsetZ = Math.sin(angle) * radius;

            double offsetY = (this.random.nextDouble() - 0.5) * 0.8;

            Vec3 basePos = (spawnPosition != null) ? spawnPosition : this.position();
            Vec3 spawnOffset = basePos.add(offsetX, offsetY, offsetZ);

            extra.absMoveTo(spawnOffset.x, spawnOffset.y, spawnOffset.z);
            extra.storeVec = spawnOffset;
            extra.setOldPosAndRot2();

            Vec3 dir = this.getDeltaMovement().lengthSqr() > 0.0001
                    ? this.getDeltaMovement().normalize()
                    : new Vec3(0, -1, 0);

            extra.shoot(dir.x, dir.y, dir.z, 1.8F, 0.0F);
            extra.shootDirection = new Vec3(dir.x, dir.y, dir.z);

            this.level().addFreshEntity(extra);

            if (childrenSpawnedCount >= CHAIN_CHILD_COUNT) {
                spawnedChildren = true;
            }
        }

        if(this.getUser() != null && ((StandUser)this.getUser()).roundabout$getStandPowers() instanceof PowersPlanetWaves PW){
            if(this.tickCount % 10 == 0){
                if(this.isChainStarter && this.isTracked) {
                    PW.pingRepeatson(this);
                }
            }
        }


        Vec3 velocity = this.getDeltaMovement();

        if (velocity.lengthSqr() > 0.0001) {

            Vec3 toUser = user.position()
                    .add(0, user.getBbHeight() * 0.5, 0)
                    .subtract(this.position())
                    .normalize();

            Vec3 movementDir = velocity.normalize();

            double approachDot = movementDir.dot(toUser);
            double distance = this.distanceTo(user);

            if (!punishesOwner && !slowing && distance <= 7.2 && approachDot > 0.9) {
                if (getPrepTime() == 40) {
                    slowing = true;
                    disintegrationSoundPlayed = false;
                }
            }
        }
        if (!slowing) {
            if (forcedDeltaMovement != null) {
                this.setDeltaMovement(forcedDeltaMovement);
            }
            return;
        } else {
            if(!level().isClientSide) {
                setShouldShrink(true);
            }
        }
        if(getShouldShrink()) {
            if(!level().isClientSide()) {
                double distance = this.distanceTo(user);

                float dissolveStrength = (float) Mth.clamp(
                        1.0 - (distance / 10.0),
                        0.0,
                        1.0
                );

                float shrinkRate = 4f + dissolveStrength * 0.09f;

                double velocityScale = 0.82 - (dissolveStrength * 0.18);

                this.setDeltaMovement(this.getDeltaMovement().scale(velocityScale));

                float scale = getMeteorScale();
                scale = Math.max(0f, scale - shrinkRate);
                setMeteorScale(scale);

                if (!disintegrationSoundPlayed) {
                    disintegrationSoundPlayed = true;

                    this.level().playSound(
                            null,
                            this.getX(),
                            this.getY(),
                            this.getZ(),
                            ModSounds.PLANET_WAVES_DISINTEGRATION_EVENT,
                            SoundSource.PLAYERS,
                            0.5F,
                            1.0F
                    );
                }

                if (scale <= 5F) {
                    this.discard();
                }
            }
        }
    }

    public void transformPWMeteor(PWMeteorEntity value){
            float size = value.getMeteorScale();
            if(!getShouldShrink()) {
                if (size < 100) {
                    size += 1;
                    value.setMeteorScale(size);
                }
                return;
            } else {
                if (size > 0) {
                    size -= 2.5f;
                    value.setMeteorScale(size);
                }
            }
    }

    public double getRandomY(double $$0) {
        return this.getY((2.0 * this.random.nextDouble() - 1.0) * $$0);
    }
    private boolean punishesOwner = false;

    public void setPunishesOwner(boolean value) {
        this.punishesOwner = value;
    }
    private boolean processingExplosion = false;
    public boolean griefing = false;
    @Override
    protected void onHitBlock(BlockHitResult hit) {
        if (this.level().isClientSide()) return;
        if(prepTime  < 40) return;

        LivingEntity user = this.getStandUser();

        if (user == null) {
            radialExplosion(null);
            this.discard();
            return;
        }

        Vec3 meteorPos = this.position();
        Vec3 toUser = user.position()
                .add(0, user.getBbHeight() * 0.5, 0)
                .subtract(meteorPos)
                .normalize();
        Vec3 movementDir = this.getDeltaMovement().normalize();
        double approachDot = movementDir.dot(toUser);

        if (approachDot <= 0.0D) {
            missedPlayer = true;
        }

        if (!missedPlayer) {
            if (this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
                BlockPos pos = hit.getBlockPos();
                BlockState state = this.level().getBlockState(pos);
                if (state.getBlock() instanceof net.minecraft.world.level.block.AbstractGlassBlock || state.getBlock() instanceof IronBarsBlock || state.getBlock() instanceof GlassDoorBlock) {
                    if(this.getUser() instanceof ServerPlayer P) {
                        if (griefing && MainUtil.canPlaceOnClaim(P, pos)) {
                            this.level().destroyBlock(pos, false);
                        }
                    }
                }
            }
            checkEntityCollisionThroughBlock();
            return;
        }

        radialExplosion(null);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                ModSounds.FIREBALL_HIT_EVENT, SoundSource.PLAYERS, 0.1F, 1.0F);
        this.discard();
    }

    private void checkEntityCollisionThroughBlock() {
        Vec3 end = this.position();
        Vec3 start = new Vec3(this.xo, this.yo, this.zo);
        Vec3 motion = end.subtract(start);

        if (motion.lengthSqr() < 0.0001) return;

        AABB broadphase = new AABB(start, end).inflate(1.0);

        List<Entity> candidates = this.level().getEntities(this, broadphase, e ->
                e.isAlive()
                        && e.isPickable()
                        && !e.is(this.getOwner())
                        && !(e instanceof net.hydra.jojomod.entity.stand.StandEntity));

        Entity closest = null;
        double closestDist = Double.MAX_VALUE;

        for (Entity candidate : candidates) {
            AABB box = candidate.getBoundingBox().inflate(0.2);
            java.util.Optional<Vec3> hitVec = box.clip(start, end);
            if (hitVec.isPresent()) {
                double dist = start.distanceTo(hitVec.get());
                if (dist < closestDist) {
                    closestDist = dist;
                    closest = candidate;
                }
            }
        }

        if (closest != null) {
            this.onHitEntity(new EntityHitResult(closest));
        }
    }

    public LivingEntity getUser() {
        if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE) {
            return LE;
        }
        return null;
    }

    public void shootFromRotationDeltaAgnostic(Entity $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        Direction gravityDirection = GravityAPI.getGravityDirection($$0);
        if (gravityDirection != Direction.DOWN) {
            Vec2 vecMagic = RotationUtil.rotPlayerToWorld($$0.getYRot(), $$0.getXRot(), gravityDirection);
            $$1 = vecMagic.y;
            $$2 = vecMagic.x;
        }
        float $$6 = -Mth.sin($$2 * (float) (Math.PI / 180.0)) * Mth.cos($$1 * (float) (Math.PI / 180.0));
        float $$7 = -Mth.sin(($$1 + $$3) * (float) (Math.PI / 180.0));
        float $$8 = Mth.cos($$2 * (float) (Math.PI / 180.0)) * Mth.cos($$1 * (float) (Math.PI / 180.0));
        this.shoot((double) $$6, (double) $$7, (double) $$8, $$4, $$5);
        Vec3 force = new Vec3($$6, $$7, $$8)
                .normalize()
                .add(
                        this.random.triangle(0.0, 0.0172275 * (double) $$4),
                        this.random.triangle(0.0, 0.0172275 * (double) $$4),
                        this.random.triangle(0.0, 0.0172275 * (double) $$4)
                )
                .scale((double) $$3);
        forcedDeltaMovement = force;
        Vec3 $$9 = $$0.getDeltaMovement();
    }

    public Vec3 forcedDeltaMovement = null;
    private Vec3 targetPos;
    private boolean fixedTarget = false;
    private boolean slowing = false;
    private boolean disintegrationSoundPlayed = false;
    private int slowTicks = 0;
    private static final int MAX_SLOW_TICKS = 40;
    public boolean stopParticles = false;
    private int disintegrationSoundTick = 0;

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        if (this.level().isClientSide()) return;
        if(prepTime  < 40) return;

        Entity target = hit.getEntity();
        LivingEntity user = this.standUser;

        if (target == user && !punishesOwner) return;

        if (user != null
                && target instanceof LivingEntity living
                && ((StandUser) user).roundabout$getStandPowers() instanceof PowersPlanetWaves PPW) {

            getEntity(living, user);

            radialExplosion(living);

            this.discard();
        }
    }

    public void radialExplosion(Entity mainTarget) {
        if (processingExplosion) return;
        processingExplosion = true;

        if (!this.level().isClientSide()) {

            LivingEntity user = this.getStandUser();

            if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersPlanetWaves PPW) {


                this.level().playSound(
                        null,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        ModSounds.FIREBALL_HIT_EVENT,
                        SoundSource.PLAYERS,
                        0.1F,
                        1.0F
                );

                if (!slowing) {
                    ((ServerLevel) this.level()).sendParticles(
                            this.getFlameParticle(),
                            this.getX(), this.getY(), this.getZ(),
                            100, 0.005, 0.01, 0.005, 0.02
                    );
                }

                if (mainTarget != null) {
                    getEntity(mainTarget, user);
                }

                List<Entity> entityList = DamageHandler.genHitbox(user, this.getX(), this.getY(),
                        this.getZ(), 2, 2, 2);

                for (Entity value : entityList) {
                    if (value == this || value == user || (mainTarget != null && value.is(mainTarget))) continue;
                    if (value.isPickable()) {
                        getEntity(value, user);
                    }
                }
            }
        }

        processingExplosion = false;
    }
    private boolean trackingUser = false;
    private boolean wasEverTracked = false;

    public void setTrackingUser(boolean trackingUser) {
        this.trackingUser = trackingUser;
        if (trackingUser) {
            this.wasEverTracked = true;
        }
    }

    public boolean getTrackingUser(){
        return trackingUser;
    }

    public float getFireballDamage(Entity entity){
        if(entity instanceof Player || MainUtil.isBossMob(entity)) {
            return 1.5F;
        } else {
            return 3F;
        }
    }

    public void getEntity(Entity gotten, LivingEntity user) {
        if (gotten != null && (gotten.getId() != getUserID() || punishesOwner)) {
            float dmg = getFireballDamage(gotten);
            if (wasEverTracked) {
                dmg = dmg / 3F;
            }
            float strength = 0.9f;
            if (!(user instanceof Player) && !(user instanceof Monster) && !punishesOwner) {
                if (!(gotten instanceof Monster)) {
                    if (!(user instanceof Mob mb && mb.getTarget() != null && mb.getTarget().is(gotten))) {
                        return;
                    }
                }
            }

            if (gotten.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.CROSSFIRE, this.standUser),
                    dmg)) {
                float degrees = MainUtil.getLookAtEntityYaw(this, gotten);
                MainUtil.takeUnresistableKnockbackWithY(gotten, strength,

                        Mth.sin(degrees * ((float) Math.PI / 180)),
                        Mth.sin(-17 * ((float) Math.PI / 180)),
                        -Mth.cos(degrees * ((float) Math.PI / 180)));
                if (gotten instanceof LivingEntity LE) {
                    if (user != null &&
                            ((StandUser) user).roundabout$getStandPowers()
                                    instanceof PowersPlanetWaves PPW) {
                        PPW.addEXP(5, LE);
                    }
                    MainUtil.makeBleed(LE, 1, 100, gotten);

                    LE.setSecondsOnFire(1);
                }
            }
        }
    }
    private boolean missedPlayer = false;

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        if (stopParticles) {
            return ParticleTypes.EXPLOSION;
        }
        ParticleOptions particle = getFlameParticle();
        return particle != null ? particle : ParticleTypes.SMOKE;
    }


    @Override
    protected void defineSynchedData() {
            super.defineSynchedData();
            this.entityData.define(PLANET_SKIN,(byte) 0);
            this.entityData.define(USER_ID, -1);
            this.entityData.define(METEOR_SCALE, 0.025F);
            this.entityData.define(SHOULD_SHRINK, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        if (standUser != null) {
            $$0.putUUID("standUser", standUser.getUUID());
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.hasUUID("standUser")) {
            standUserUUID = $$0.getUUID("standUser");
            if (!this.level().isClientSide()) {
                Entity ett = ((ServerLevel) this.level()).getEntity(standUserUUID);
                if (ett instanceof LivingEntity lett) {
                    standUser = lett;
                    this.setUserID(lett.getId());
                }
            }
        }
    }

    public LivingEntity getStandUser() {
        if (standUser != null) {
            return standUser;
        } else if (standUserUUID != null && !this.level().isClientSide()) {
            Entity ett = ((ServerLevel) this.level()).getEntity(standUserUUID);
            if (ett instanceof LivingEntity lett) {
                standUser = lett;
                this.setUserID(lett.getId());
            }
        } else if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE) {
            standUser = LE;
        }
        return standUser;
    }
    public SimpleParticleType getFlameParticle(){
        byte skn = getSkin();

        return switch (skn) {
            case 5, 14 -> ModParticles.GREEN_FLAME;
            case 6, 11, 9 -> ParticleTypes.SPLASH;
            case 4, 8 -> ModParticles.PURPLE_FLAME;
            case 2, 3, 12 -> ModParticles.BLUE_FLAME;
            case 10, 13 -> ModParticles.CREAM_FLAME;
            default -> ModParticles.ORANGE_FLAME;
        };
    }
}