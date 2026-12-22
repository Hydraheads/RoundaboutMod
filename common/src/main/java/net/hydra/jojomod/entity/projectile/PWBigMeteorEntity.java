package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.models.projectile.PWMeteorModel;
import net.hydra.jojomod.entity.FireProjectile;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.UnburnableProjectile;
import net.hydra.jojomod.entity.stand.PlanetWavesEntity;
import net.hydra.jojomod.entity.stand.PurpleHazeEntity;
import net.hydra.jojomod.entity.substand.PurpleSmokeEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersMagiciansRed;
import net.hydra.jojomod.stand.powers.PowersPlanetWaves;
import net.hydra.jojomod.util.ExplosionUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.client.particle.SplashParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import org.joml.Vector3f;

import java.util.List;
import java.util.UUID;

public class PWBigMeteorEntity extends AbstractHurtingProjectile implements UnburnableProjectile, FireProjectile {
    public PWBigMeteorEntity(EntityType<? extends net.hydra.jojomod.entity.projectile.PWBigMeteorEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    protected PWBigMeteorEntity(EntityType<? extends net.hydra.jojomod.entity.projectile.PWBigMeteorEntity> $$0, double $$1, double $$2, double $$3, Level $$4) {
        this($$0, $$4);
        this.setPos($$1, $$2, $$3);
    }

    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }

    public static final java.util.Map<Byte, Integer> SKIN_COLORS = new java.util.HashMap<>();
    static {
        SKIN_COLORS.put((byte) 1, 0xffa200);//
        SKIN_COLORS.put((byte) 2, 0x01bdff);
        SKIN_COLORS.put((byte) 3, 0x01bdff);
        SKIN_COLORS.put((byte) 4, 0xe926ff);//
        SKIN_COLORS.put((byte) 5, 0x00ffae);//
        SKIN_COLORS.put((byte) 6, 0x61efe8);
        SKIN_COLORS.put((byte) 7, 0x2713b9);//
        SKIN_COLORS.put((byte) 8, 0xe926ff);//
        SKIN_COLORS.put((byte) 9, 0x61efe8);//
        SKIN_COLORS.put((byte) 10, 0xededed);//
        SKIN_COLORS.put((byte) 11, 0x61efe8);//
        SKIN_COLORS.put((byte) 12, 0x01bdff);//
        SKIN_COLORS.put((byte) 13, 0xffa200);//
        SKIN_COLORS.put((byte) 14, 0xcbe122);//
    }
    public static final int DEFAULT_WAVE_COLOR = 0xffa200;

    private static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(PWBigMeteorEntity.class, EntityDataSerializers.INT);

    public LivingEntity standUser;
    public UUID standUserUUID;

    private float craterMultiplier = 1.0F;

    public void setCraterMultiplier(float multiplier) {
        this.craterMultiplier = multiplier;
    }
    public int getUserID() {
        return this.getEntityData().get(USER_ID);
    }

    public void setUserID(int idd) {
        this.getEntityData().set(USER_ID, idd);
        if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE) {
            this.standUser = LE;
            if (!this.level().isClientSide()) {
                standUserUUID = LE.getUUID();
            }
        }
    }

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

    public void setUser(LivingEntity User) {
        standUser = User;
        this.getEntityData().set(USER_ID, User.getId());
        if (!this.level().isClientSide()) {
            standUserUUID = User.getUUID();
        }
    }

    public boolean initialized = false;

    protected PWBigMeteorEntity(EntityType<net.hydra.jojomod.entity.projectile.PWBigMeteorEntity> $$0, LivingEntity $$1, Level $$2) {
        this($$0, $$1.getX(), $$1.getEyeY() - 0.1F, $$1.getZ(), $$2);
        this.setOwner($$1);
    }

    private boolean isProtectedBlock(BlockState state, BlockPos pos) {
        return MainUtil.confirmIsOre(state) || ExplosionUtil.isBlockBlackListed(state) || state.is(Blocks.BARRIER) || !MainUtil.isDestructible2(level(), pos, state);
    }

    public PWBigMeteorEntity(LivingEntity $$1, Level $$2) {
        this(ModEntities.PW_BIG_METEOR, $$1.getX(), $$1.getEyeY() - 0.1F, $$1.getZ(), $$2);
        this.setOwner($$1);
    }
    private static final int MAX_BLOCKS_DISINTEGRATED = 90;
    private int blocksDisintegrated = 0;
    private boolean missedPlayer = false;
    private boolean disintegrationSoundPlayed = false;
    private boolean slowing = false;
    private int slowTicks = 0;
    private static final int MAX_SLOW_TICKS = 60;
    private boolean stopParticles = false;
    public boolean isBundle = false;
    public int inWaterTicks = 0;
    private Vec3 spawnPosition = null;
    private static final double MAX_TRAVEL_DISTANCE = 200.0;

    public void tickWater() {
        inWaterTicks++;

        if (inWaterTicks >= 5 && !slowing) {
            slowing = true;
            disintegrationSoundPlayed = false;
            stopParticles = true;
        }
    }

    private static final EntityDataAccessor<Float> BIG_METEOR_SCALE =
            SynchedEntityData.defineId(PWBigMeteorEntity.class, EntityDataSerializers.FLOAT);

    public float getBigMeteorScale() {
        return this.entityData.get(BIG_METEOR_SCALE);
    }

    public void setBigMeteorScale(float scale) {
        this.entityData.set(BIG_METEOR_SCALE, scale);
    }
    public float getMeteorScale() {
        return this.entityData.get(BIG_METEOR_SCALE);
    }


    private static final EntityDataAccessor<Boolean> SHOULD_SHRINK = SynchedEntityData.defineId(PWBigMeteorEntity.class, EntityDataSerializers.BOOLEAN);

    public boolean getShouldShrink() {
        return this.entityData.get(SHOULD_SHRINK);
    }

    public void setShouldShrink(boolean scale) {
        this.entityData.set(SHOULD_SHRINK, scale);
    }

    private static final EntityDataAccessor<Byte> PLANET_SKIN = SynchedEntityData.defineId(PWBigMeteorEntity.class, EntityDataSerializers.BYTE);
    public byte getSkin() {
        return this.entityData.get(PLANET_SKIN);
    }
    public void setSkin(byte scale) {
        this.entityData.set(PLANET_SKIN, scale);
    }

    int prepTime = 0;
    int getPrepTime(){
        return prepTime;
    }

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


    public Vec3 shootDirection = null;
    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = this.getDeltaMovement();
        double bonus = this instanceof PWBigStarEntity ? 1.25d : 0.85d;
        double real = slowing ? 0 : bonus;
        double d = this.getX() + vec3.x;
        double e = this.getY() + vec3.y;
        double f = this.getZ() + vec3.z;
        this.level().addParticle(this.getFlameParticle(), d, e + real - (0.85 - (getBigMeteorScale() / 100)), f, 0.0, 0.0, 0.0);

        if(!slowing) {
            if (getPrepTime() < 40) {
                if (!level().isClientSide()) {
                    setBigMeteorScale((float) 2.5 * getPrepTime());
                }
                prepTime++;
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
        }
        Vec3 vel = this.getDeltaMovement();
        if (vel.lengthSqr() > 1.0E-7) {
            float newYaw   = (float) (Mth.atan2(vel.x, vel.z) * (180F / Math.PI));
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
        if (this.isEffectivelyInWater() && prepTime >= 40) {
            tickWater();
        } else {
            inWaterTicks = 0;
        }
        LivingEntity user = this.standUser;
        if (user == null || !user.isAlive()) {
            this.discard();
            return;
        }

        Vec3 velocity = this.getDeltaMovement();


        if (velocity.lengthSqr() > 0.0001) {

            Vec3 toUser = user.position()
                    .add(0, user.getBbHeight() * 0.5, 0)
                    .subtract(this.position())
                    .normalize();

            Vec3 movementDir = velocity.normalize();

            // 1 = directly toward user
            // 0 = sideways
            // -1 = away
            double approachDot = movementDir.dot(toUser);

            double distance = this.distanceTo(user);

            //distance from user
            if (!slowing
                    && distance <= 6.6    //osea que tanto te perdona
                    && approachDot > 0.9) {//0.9 = casi golpe directo
                //0.5 = more forgiving cone
                if(getPrepTime() == 40) {
                    slowing = true;
                    disintegrationSoundPlayed = false;
                }
            }
        }

        if (!slowing) {
            if(getPrepTime() < 40) return;

            if (forcedDeltaMovement != null) {
                this.setDeltaMovement(forcedDeltaMovement);
            }
                Vec3 currentPos = this.position();
                Vec3 nextPos = currentPos.add(this.getDeltaMovement());
                AABB sweptBox = this.getBoundingBox()
                        .expandTowards(this.getDeltaMovement())
                        .inflate(3); // Adjust as needed

                EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult(
                        this.level(), this, currentPos, nextPos, sweptBox,
                        this::canHitEntity
                );

                if (entityHitResult != null) {
                    this.onHitEntity(entityHitResult);
                }
            return;
        } else {
            if(!level().isClientSide) {
                setShouldShrink(true);
            }
        }

        if(getShouldShrink()) {
            double distance = this.distanceTo(user);


            float dissolveStrength = (float) Mth.clamp(
                    1.0 - (distance / 10.0),
                    0.0,
                    1.0
            );

// scales from 0.03 to 0.12
            float shrinkRate = 3.5f + dissolveStrength * 0.09f;

            double velocityScale = 0.72 - (dissolveStrength * 0.18);

            this.setDeltaMovement(
                    this.getDeltaMovement().scale(velocityScale)
            );

            float scale = getBigMeteorScale();
            scale = Math.max(0f, scale - shrinkRate);

            if(scale < getBigMeteorScale()) {
                setBigMeteorScale(scale);
            }

            if (!disintegrationSoundPlayed) {
                disintegrationSoundPlayed = true;

                this.level().playSound(
                        null,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        ModSounds.PLANET_WAVES_DISINTEGRATION_EVENT,
                        SoundSource.PLAYERS,
                        1.5F,
                        1.0F
                );
            }

            if (scale <= 5F) {
                if (inWaterTicks >= 5) {
                    //Meteor drop config
                    if (ClientNetworking.getAppropriateConfig().PlanetWavesSettings.bigMeteorDropsNuggetsInWater) {
                        int i = random.nextInt(1, 101);
                        int count = random.nextInt(1, 4);
                        ItemStack item = ItemStack.EMPTY;
                        if (i > 90) {
                            if (i > 95) {
                                if (i == 100) {
                                    item = new ItemStack(Items.IRON_INGOT);
                                    count = 1;
                                } else {
                                    item = new ItemStack(Items.IRON_NUGGET);
                                }
                            } else {
                                if (i == 95) {
                                    item = new ItemStack(Items.GOLD_INGOT);
                                    count = 1;
                                } else {
                                    item = new ItemStack(Items.GOLD_NUGGET);
                                }
                            }
                        }
                        item.setCount(count);
                        ItemEntity $$4 = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), item.copy());
                        $$4.setPickUpDelay(20);
                        this.level().addFreshEntity($$4);
                    }
                }
                this.discard();
            }
        }
    }


    public void transformPWBigMeteor(PWBigMeteorEntity value){
        float size = value.getMeteorScale();
        if(!getShouldShrink()) {
            if (size < 100) {
                size += 1;
                value.setBigMeteorScale(size);
            }
            return;
        } else {
            if (size > 0) {
                size -= 2.5f;
                value.setBigMeteorScale(size);
            }
        }
    }

    public double getRandomY(double $$0) {
        return this.getY((2.0 * this.random.nextDouble() - 1.0) * $$0);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return EntityDimensions.scalable(15.0F, 15.0F);
    }

    private boolean exploded = false;
    private boolean processingExplosion = false;
    public boolean griefing = false;

    private void explodeAndIgnite() {

        if (this.level().isClientSide()) return;

        radialExplosion(null);

        BlockPos center = this.blockPosition();
        if (this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
            && !(PowerTypes.isExistentiallyElsewhere(this) && !PowerTypes.canInteractInExistence(this))
        ) {
            int explosionRadius = Math.round(4 * craterMultiplier);


            for (BlockPos pos : BlockPos.betweenClosed(
                    center.offset(-explosionRadius, -explosionRadius, -explosionRadius),
                    center.offset(explosionRadius, explosionRadius, explosionRadius))) {

                double dist = pos.distSqr(center);

                if (dist > explosionRadius * explosionRadius) continue;

                BlockState state = this.level().getBlockState(pos);

                if (state.isAir()) continue;

                if (state.is(Blocks.BEDROCK)) continue;
                if (state.is(Blocks.BARRIER)) continue;

                if (isProtectedBlock(state, pos)) continue;

                if(this.getUser() instanceof ServerPlayer P) {
                    if (griefing && ClaimsCheck.canBreakBlock((ServerLevel)P.level(), P, pos)) {
                        this.level().destroyBlock(pos, false);
                    }
                }
            }


            // fire inside crater
            int fireRadius = Math.round(5 * craterMultiplier);

            for (BlockPos pos : BlockPos.betweenClosed(
                    center.offset(-fireRadius, -fireRadius, -fireRadius),
                    center.offset(fireRadius, 1, fireRadius))) {

                if (this.random.nextFloat() > 0.22F) {
                    continue;
                }

                if (!this.level().isEmptyBlock(pos)) {
                    continue;
                }

                BlockPos below = pos.below();
                BlockState belowState = this.level().getBlockState(below);

                if (!belowState.isFaceSturdy(this.level(), below, Direction.UP)) {
                    continue;
                }

                BlockState fire = Blocks.FIRE.defaultBlockState();

                if (fire.canSurvive(this.level(), pos)) {
                    if(this.getUser() instanceof ServerPlayer P) {
                        if (griefing && ClaimsCheck.canBreakBlock((ServerLevel)P.level(), P, pos)) {
                            this.level().setBlock(pos, fire, 3);
                        }
                    }
                }
            }
        }
        LivingEntity user = this.getStandUser();

        if (user instanceof StandUser SU &&
                SU.roundabout$getStandPowers() instanceof PowersPlanetWaves PPW) {
            if (PPW.getSelf() instanceof Player) {
                PPW.nullBigMeteor();
            }
            PPW.addEXP(7);
        }

        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult hit) {
        if (this.level().isClientSide()) return;
        if(getPrepTime() < 30) return;

        LivingEntity user = this.getStandUser();

        if (user == null) {
            explodeAndIgnite();
            return;
        }

        if (slowing) return;

        Vec3 meteorPos = this.position();
        Vec3 toUser = user.position()
                .add(0, user.getBbHeight() * 0.5, 0)
                .subtract(meteorPos)
                .normalize();

        Vec3 movementDir = this.getDeltaMovement().normalize();
        double approachDot = movementDir.dot(toUser);

        if (approachDot <= 0.5D) {
            explodeAndIgnite();
            return;
        }

        BlockPos pos = hit.getBlockPos();
        BlockState state = this.level().getBlockState(pos);

        if (state.isAir()) return;

        if (state.is(Blocks.BEDROCK)) {
            explodeAndIgnite();
            return;
        } else if (state.is(Blocks.BARRIER)){
            return;
        }

        BlockPos center = this.blockPosition();

        if (!isProtectedBlock(state, pos) && this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                && !(PowerTypes.isExistentiallyElsewhere(this) && !PowerTypes.canInteractInExistence(this))
        ) {
            for (BlockPos radPos : BlockPos.betweenClosed(
                    center.offset(-1, -1, -1),
                    center.offset(1, 1, 1))) {
                BlockState radState = this.level().getBlockState(radPos);
                if(this.getUser() instanceof ServerPlayer P) {
                    if (griefing && ClaimsCheck.canBreakBlock((ServerLevel)P.level(), P, radPos)) {
                        if (!radState.isAir() && !isProtectedBlock(radState, radPos)) {
                            blocksDisintegrated++;
                        }
                        this.level().destroyBlock(radPos, false);
                    } else {
                            if (!radState.isAir() && !isProtectedBlock(radState, radPos)) {
                                blocksDisintegrated++;
                            }
                    }
                }

                if(blocksDisintegrated > MAX_BLOCKS_DISINTEGRATED){
                    return;
                }
                if (blocksDisintegrated == MAX_BLOCKS_DISINTEGRATED) {
                    if(canExplode) {
                        explodeAndIgnite();
                        canExplode = false;
                    }
                }
        }
        }
    }
    boolean canExplode = true;

    public LivingEntity getUser() {
        if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE) {
            return LE;
        }
        return null;
    }

    public Vec3 forcedDeltaMovement = null;
    private Vec3 targetPos;
    private boolean fixedTarget = false;

    public void setTargetPos(Vec3 pos) {
        this.targetPos = pos;
        this.fixedTarget = pos != null;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        Entity target = hit.getEntity();
        LivingEntity user = this.standUser;

        if (target == user) return;
        if (this.slowing) return;

        if (target instanceof LivingEntity living && user != null) {
            getEntity(living, user);
            explodeAndIgnite();
            //living.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.CROSSFIRE, user), 8F);
        }
    }
    public void forceDisintegrate() {
        if (this.slowing) return;

        this.slowing = true;
        this.disintegrationSoundPlayed = false;
        this.stopParticles = false;

        if (this.getDeltaMovement().lengthSqr() < 0.01) {
            this.setDeltaMovement(this.getDeltaMovement().scale(0.5));
        }
    }
    public void radialExplosion(Entity mainTarget) {

        if (processingExplosion) return;
        processingExplosion = true;

        if (!this.level().isClientSide()) {

            LivingEntity user = this.getStandUser();

            if (user != null) {

                this.level().playSound(
                        null,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        ModSounds.FIREBALL_HIT_EVENT,
                        SoundSource.PLAYERS,
                        2.5F,
                        1.0F
                );

                if (!slowing) {
                    byte skn = this.getSkin();
                    int color = SKIN_COLORS.getOrDefault(skn, DEFAULT_WAVE_COLOR);

                    ((ServerLevel) this.level()).sendParticles(
                            ColorParticleOptions.fromPackedColor(getFireballEXPLOSIONParticle(), color),
                            this.getX(), this.getY(), this.getZ(),
                            1, 0.005, 0.01, 0.005, 0.02
                    );
                    ((ServerLevel) this.level()).sendParticles(
                            ColorParticleOptions.fromPackedColor(getBlastwaveEXPLOSIONParticle(), color),
                            this.getX(), this.getY(), this.getZ(),
                            1, 0.005, 0.01, 0.005, 0.02
                    );
                    ((ServerLevel) this.level()).sendParticles(
                            ColorParticleOptions.fromPackedColor(getMushroomEXPLOSIONParticle(), color),
                            this.getX(), this.getY(), this.getZ(),
                            1, 0.005, 0.01, 0.005, 0.02
                    );
                        MainUtil.sendParticlesIfPossible(this, this.level(), new DustParticleOptions(new Vector3f(0.02F, 0.02F, 0.04F), 2f),
                                this.getX(), this.getY() + 1.0f, this.getZ(),
                                (int) Math.floor(18 * 0.66), 1.75f, 1.75f + 0.9, 1.75f, 0.001);
                }


                if (mainTarget != null) {


                    if (mainTarget != user) {
                        getEntity(mainTarget, user);
                    }
                }

                List<Entity> entityList = DamageHandler.genHitbox(
                        user,
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        2,
                        2,
                        2
                );

                for (Entity value : entityList) {


                    if (value == user) continue;


                    if (value == this) continue;


                    if (mainTarget != null && value.is(mainTarget)) continue;


                    if (value.isPassengerOfSameVehicle(user)) continue;

                    if (value.isPickable()) {
                        getEntity(value, user);
                    }
                }
            }
        }

        processingExplosion = false;
    }
    public float getBigFireballDamage(Entity entity){
        if(entity instanceof Player || MainUtil.isBossMob(entity)) {
            return 3F;
        } else {
            return 6F;
        }
    }
    public void getEntity(Entity gotten, LivingEntity user) {
        if (gotten == standUser || gotten == this.getOwner()) {
            return;
        }
        if (gotten != null && gotten.getId() != getUserID()) {
            float dmg = getBigFireballDamage(gotten);
            float strength = 1.55F;
            if (!(user instanceof Player) && !(user instanceof Monster)) {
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
                        PPW.addEXP(15, LE);
                    }
                    MainUtil.makeBleed(LE, 2, 100, gotten);

                    LE.setSecondsOnFire(5);
                }
            }
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AIR.defaultBlockState());
    }


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();

        this.entityData.define(USER_ID, -1);
        this.entityData.define(BIG_METEOR_SCALE, 0.0F);
        this.entityData.define(PLANET_SKIN, (byte) 0);
        this.entityData.define(SHOULD_SHRINK, false);
    }

    public SimpleParticleType getFlameParticle(){
        byte skn = this.getSkin();

        return switch (skn) {
                case 5, 14 -> ModParticles.GREEN_FLAME;
                case 6, 11, 9 -> ParticleTypes.SPLASH;
                case 4, 8 -> ModParticles.PURPLE_FLAME;
                case 2, 3, 12 -> ModParticles.BLUE_FLAME;
                case 10, 13 -> ModParticles.CREAM_FLAME;
                default -> ModParticles.ORANGE_FLAME;
        };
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
    public ParticleType getFireballEXPLOSIONParticle(){
       return ModParticles.PW_FIREBALL_EXPLOSION;
    }
    public ParticleType getBlastwaveEXPLOSIONParticle(){
        return ModParticles.PW_BLASTWAVE_EXPLOSION;
    }
    public ParticleType getMushroomEXPLOSIONParticle(){
        return ModParticles.PW_MUSHROOM_EXPLOSION;
    }
}
