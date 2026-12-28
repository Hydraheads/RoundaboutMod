package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.access.ISuperThrownAbstractArrow;
import net.hydra.jojomod.block.ClimbingWireBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.WoodBridgeBlock;
import net.hydra.jojomod.block.WoodBridgeBlockEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.BallBreakerEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.SpinThrowOptions;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.powers.HallowedFate;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.*;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.*;

import static net.hydra.jojomod.util.MainUtil.sendParticlesIfPossible;

public class SteelBallEntity extends AbstractArrow {
    private static final EntityDataAccessor<Integer> DATA_COLOR =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> DATA_THROW_TYPE =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> DATA_BOOMERANG_PHASE =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> DATA_THROW_CONFIG =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> DATA_SCAN_PHASE =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> DATA_SCAN_PILOTED =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_SCAN_TARGET_ID =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.INT);

    private int bounceCount = 0;
    private int critBounceCount = 0;
    public boolean skyHit = false;
    private static final int MAX_BOUNCES = 3;

    private ItemStack steelBallItem = ItemStack.EMPTY;
    private boolean dealtDamage;
    public boolean isThrown = false;
    public int clientSideReturnTickCount;

    // for technician throw
    private static final EntityDataAccessor<Byte> DATA_TECH_STATE =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Direction> DATA_ANCHORED_FACE =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.DIRECTION);

    private static final byte
            TECH_NONE = 0,
            TECH_FLYING = 1,
            TECH_ANCHORED = 2,
            TECH_RETRACTING = 3;

    private static final int MAX_DOWNWARD_DEPTH = 32;
    private static final ItemStack IRON_TIER_REFERENCE = new ItemStack(Items.IRON_PICKAXE);
    private static final ItemStack WOOD_SPEED_REFERENCE = new ItemStack(Items.WOODEN_PICKAXE);
    private static final int WALL_CHARGE_TICKS = 40;
    private static final int WALL_BALL_COUNT = 8;
    private int wallChargeTicks = 0;

    private BlockPos anchoredBlockPos = null;
    private Direction anchoredFace = Direction.UP;
    private int breakProgressTicks = 0;
    private int lastBreakStage = -1;
    private int blocksMinedDown = 0;
    private boolean anchoredOnTree = false;
    private final List<UUID> treeTrapEntityIds = new ArrayList<>();
    @Nullable private AABB treeTrapBox = null;
    @Nullable private Vec3 treeTrapCenter = null;
    private final List<BlockPos> persistentLeafPositions = new ArrayList<>();

    // for spiral throw
    private boolean spiralInitialized = false;
    private Vec3 spiralOrigin = Vec3.ZERO;
    private Vec3 spiralForward = Vec3.ZERO;
    private Vec3 spiralRight = Vec3.ZERO;
    private Vec3 spiralUp = Vec3.ZERO;
    private double spiralDistance = 0.0D;
    private double spiralAngle = 0.0D;
    private final Set<Integer> spiralHitEntityIds = new HashSet<>();

    // for boomerang throw
    private static final int BOOMERANG_BASE_TICKS = 7;
    private static final int BOOMERANG_MAX_HOLD_TICKS = 45;
    private static final int BOOMERANG_HANG_TICKS = 64;

    private byte boomerangPhase = 0; // 0 = outbound/yoyo, 1 = slowing down, 2 = snapping back
    private int boomerangHangTicks = 0;
    private boolean boomerangWallReset = false;
    private final Set<Integer> boomerangOutboundHitIds = new HashSet<>();
    private final Set<Integer> boomerangReturnHitIds = new HashSet<>();

    // for billiard shot
    private int billiardPowerStacks = 0;
    private final Set<Integer> billiardHitProjectileIds = new HashSet<>();

    // for reconstruction throw
    private static final int MAX_WALL_BRIDGE_LENGTH = 10;

    // for nerve strike
    private static final int NERVE_STRIKE_DURATION_TICKS = 20;
    private static final int NERVE_STRIKE_COOLDOWN_TICKS = 60; // duration + delay
    private static final double TRANSFER_STRIKE_RADIUS = 2.5D;

    // for golden ratio
    private boolean goldenRatio = false;

    // for earth impact
    // unfortunately kinda required to be a synced data type because of the cobweb on the ball effect
    private static final EntityDataAccessor<Boolean> DATA_HAS_COBWEB =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_EARTH_CARVING =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.BOOLEAN);
    private static final int EARTH_CLOUD_DURATION = 100;
    private static final float EARTH_CLOUD_RADIUS = 3.0F;
    private static final int COBWEB_SLOW_TICKS = 100;
    private static final int COBWEB_SLOW_AMPLIFIER = 3;
    private boolean earthImpactRockUsed = false;
    private boolean wasInWater = false;

    // for scan shot
    public static final byte
            SCAN_NONE = 0,
            SCAN_PAUSED = 1,
            SCAN_LAUNCHED = 2;

    private static final int SCAN_TRIGGER_TICKS = 8;
    private static final int SCAN_PAUSE_TICKS = 40; // 2 seconds
    private static final int SCAN_MAX_PILOT_TICKS = 100;
    private static final int SCAN_LAUNCH_MAX_TICKS = 25;
    private static final double SCAN_HOMING_RANGE = 20.0D;
    private static final double SCAN_LAUNCH_SPEED = 2.2D;
    private static final DustParticleOptions SCAN_LOCK_PARTICLE = new DustParticleOptions(new Vector3f(0.63F, 0.89F, 0.41F), 1.2F);
    private int scanPauseTicks = 0;
    private int scanFlightTicks = 0;
    private double scanTargetDist = 10.0D;
    private Vec3 scanAimDir = Vec3.ZERO;
    private boolean pilotRotAligned = false;
    private boolean clientPilotReleased = false;

    // for ball breaker
    private boolean wasRedirected = false;
    @Nullable private UUID preSpawnedBallBreakerId = null;
    private boolean preSpawnTried = false;

    public SteelBallEntity(EntityType<? extends SteelBallEntity> type, Level level) {
        super(type, level);
    }

    protected SteelBallEntity(EntityType<? extends SteelBallEntity> type, LivingEntity shooter, Level level, ItemStack stack) {
        super(type, shooter, level);
        this.setItem(stack);
    }

    public SteelBallEntity(Level level, LivingEntity shooter, ItemStack stack) {
        this(ModEntities.STEEL_BALL_PROJECTILE, shooter, level, stack);
    }

    public void setItem(ItemStack stack) {
        this.steelBallItem = stack == null ? ItemStack.EMPTY : stack.copyWithCount(1);
        int color = this.steelBallItem.getItem() instanceof SteelBallItem sb
                ? sb.getColor(this.steelBallItem)
                : SteelBallItem.DEFAULT_COLOR;
        this.entityData.set(DATA_COLOR, color);
    }

    public int getColor() {
        return this.entityData.get(DATA_COLOR);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_COLOR, SteelBallItem.DEFAULT_COLOR);
        this.entityData.define(DATA_TECH_STATE, TECH_NONE);
        this.entityData.define(DATA_ANCHORED_FACE, Direction.UP);
        this.entityData.define(DATA_THROW_TYPE, SpinGeneralPowers.THROW_STRAIGHT);
        this.entityData.define(DATA_BOOMERANG_PHASE, (byte) 0);
        this.entityData.define(DATA_THROW_CONFIG, 0);
        this.entityData.define(DATA_HAS_COBWEB, false);
        this.entityData.define(DATA_EARTH_CARVING, false);
        this.entityData.define(DATA_SCAN_PHASE, SCAN_NONE);
        this.entityData.define(DATA_SCAN_PILOTED, false);
        this.entityData.define(DATA_SCAN_TARGET_ID, -1);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (!this.level().isClientSide) {
            return;
        }
        if ((key == DATA_SCAN_PHASE && getScanPhase() != SCAN_PAUSED)
                || (key == DATA_SCAN_PILOTED && !isScanPiloted())) {
            if (this.getOwner() instanceof Player player && player.isLocalPlayer()
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.releasePilotIfMatchingClient(this.getId());
            }
        }
    }

    // used for wrecking ball
    protected boolean tickCustomFlight() {
        return false;
    }

    @Override
    public void tick() {
        if (isTechnicianMode()) {
            tickTechnicianBall();
            return;
        }
        if (isEarthCarving()) {
            tickEarthCarving();
            return;
        }
        Entity owner = this.getOwner();
        double returnSpeed = 1.4D;

        if (getScanPhase() == SCAN_PAUSED && !this.dealtDamage && !this.isNoPhysics()) {
            tickScanPaused(owner);
            return;
        }

        boolean isSpiral = getFlightThrowType() == SpinGeneralPowers.THROW_SPIRAL;
        boolean isBoomerang = getFlightThrowType() == SpinGeneralPowers.THROW_BOOMERANG;
        int maxFlightTicks = isSpiral ? 28 : 15;

        if (isBoomerang && owner instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
            if (isBoomerangControllable()) {
                spinPowers.setActiveBoomerang(this);
            } else {
                spinPowers.clearActiveBoomerang(this);
            }
        }

        // returning to owner logic
        if ((this.dealtDamage || this.isNoPhysics()) && owner != null) {
            if (!this.isAcceptableReturnOwner()) {
                if (this.pickup == Pickup.DISALLOWED) {
                    this.spawnAtLocation(this.getPickupItem(), 0.1F);
                }
                this.discard();
                return;
            }

            this.setNoPhysics(true);
            this.setNoGravity(true);

            Vec3 toOwner = owner.getEyePosition(1.0F).subtract(this.position());
            double dist = toOwner.length();
            if (dist > 1.0E-4D) {
                double activeReturnSpeed = (isBoomerang && !this.boomerangWallReset) ? 1.65D : returnSpeed;
                double stepSpeed = Math.min(activeReturnSpeed, dist);
                this.setDeltaMovement(toOwner.normalize().scale(stepSpeed));
            }
            this.clientSideReturnTickCount++;
        }

        if (!this.level().isClientSide) {
            if (isBoomerang) {
                tickBoomerangServer(owner);
            } else if (getScanPhase() == SCAN_LAUNCHED) {
                this.scanFlightTicks++;
                if (this.scanFlightTicks >= SCAN_LAUNCH_MAX_TICKS && !this.dealtDamage) {
                    this.dealtDamage = true;
                }
                if (this.inGroundTime > 0.1F) {
                    this.dealtDamage = true;
                }
            } else {
                if (isBallBreakerEnabled() && getScanPhase() == SCAN_NONE && this.tickCount < SCAN_TRIGGER_TICKS) {
                    if (!this.preSpawnTried && !this.dealtDamage && !this.isNoPhysics() && !this.inGround) {
                        tryPreSpawnBallBreaker(owner);
                    } else {
                        updatePreSpawnedBallBreaker(owner);
                    }
                }
                if ((isScanShotEnabled() || isBallBreakerEnabled()) && getScanPhase() == SCAN_NONE
                        && !this.dealtDamage && !this.isNoPhysics() && !this.inGround
                        && this.tickCount >= SCAN_TRIGGER_TICKS) {
                    enterScanPause(owner);
                    if (getScanPhase() == SCAN_PAUSED) {
                        return;
                    }
                }
                if (this.tickCount >= SCAN_TRIGGER_TICKS && this.preSpawnedBallBreakerId != null) {
                    cancelPreSpawnedBallBreaker(false);
                }
            }

            if (this.tickCount >= 200) {
                if (owner instanceof Player player && player.isAlive()) {
                    if (!player.getInventory().add(this.getPickupItem())) {
                        player.drop(this.getPickupItem(), false);
                    }
                } else {
                    ItemEntity drop = new ItemEntity(this.level(), this.getX(), this.getY() + this.getEyeHeight(), this.getZ(), this.getPickupItem());
                    drop.setPickUpDelay(0);
                    this.level().addFreshEntity(drop);
                }
                this.discard();
                return;
            }
        }

        if (!(this.dealtDamage || this.isNoPhysics())) {
            if (getScanPhase() == SCAN_LAUNCHED) {
                tickScanLaunched();
            } else if (isSpiral) {
                tickSpiralFlight();
            } else if (isBoomerang) {
                tickBoomerangFlight(owner);
            } else if (!tickCustomFlight()) {
                Vec3 vel = this.getDeltaMovement();
                this.setDeltaMovement(vel.x, vel.y + 0.05D, vel.z);
            }
        }

        super.tick();

        if (!this.level().isClientSide && isEarthImpactEnabled() && !(this.dealtDamage || this.isNoPhysics())) {
            tickEarthImpactPassThrough();
        }
        if (this.level().isClientSide && this.hasCobweb() && this.tickCount % 2 == 0) {
            this.level().addParticle(
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBWEB.defaultBlockState()),
                    this.getX(), this.getY(), this.getZ(),
                    0.0D, 0.0D, 0.0D
            );
        }

        if (!this.level().isClientSide && isSpiral && !(this.dealtDamage || this.isNoPhysics())) {
            AABB aoeBox = this.getBoundingBox().inflate(0.6D);
            for (Entity entity : this.level().getEntities(this, aoeBox, this::canHitEntity)) {
                if (!this.spiralHitEntityIds.contains(entity.getId())) {
                    this.onHitEntity(new EntityHitResult(entity));
                }
            }
        }

        // boomerang hits enemies on the way back
        if (!this.level().isClientSide && isBoomerang && this.boomerangPhase == 2 && !this.boomerangWallReset) {
            AABB returnBox = this.getBoundingBox().inflate(0.35D);
            for (Entity entity : this.level().getEntities(this, returnBox, this::canHitEntity)) {
                if (!this.boomerangReturnHitIds.contains(entity.getId())) {
                    this.onHitEntity(new EntityHitResult(entity));
                }
            }
        }

        if (!this.level().isClientSide && isBilliardShotEnabled() && !(this.dealtDamage || this.isNoPhysics())) {
            AABB projBox = this.getBoundingBox()
                    .expandTowards(this.getDeltaMovement())
                    .expandTowards(this.xo - this.getX(), this.yo - this.getY(), this.zo - this.getZ())
                    .inflate(0.8D);
            for (Projectile proj : this.level().getEntitiesOfClass(Projectile.class, projBox, this::canBilliardPuntProjectile)) {
                puntProjectileWithBilliardShot(proj);
            }
        }
    }

    private boolean isAcceptableReturnOwner() {
        Entity owner = this.getOwner();
        return owner != null && (!(owner instanceof ServerPlayer) || !owner.isSpectator());
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        if (isTechnicianMode()) {
            if (isRetracting() || isTechAnchored()) {
                return;
            }
            BlockPos hitPos = hitResult.getBlockPos().immutable();
            Direction hitFace = hitResult.getDirection();
            BlockState hitState = this.level().getBlockState(hitPos);

            if (!this.level().isClientSide && (hitState.is(BlockTags.LOGS) || hitState.is(BlockTags.LEAVES))) {
                BlockPos trunkOrigin = hitState.is(BlockTags.LOGS) ? hitPos : findNearestLog(hitPos, 2);
                if (trunkOrigin != null && tryTiltTree(trunkOrigin, hitFace, hitResult.getLocation(), this.getOwner())) {
                    this.anchoredOnTree = true;
                    this.anchoredBlockPos = hitPos;
                    this.entityData.set(DATA_ANCHORED_FACE, hitFace);
                    this.entityData.set(DATA_TECH_STATE, TECH_ANCHORED);
                    this.setDeltaMovement(Vec3.ZERO);
                    this.setNoGravity(true);
                    this.inGround = false;

                    Vec3 hitLoc = hitResult.getLocation();
                    Vec3 normalOffset = Vec3.atLowerCornerOf(hitFace.getNormal()).scale(0.05D);
                    this.setPos(hitLoc.x + normalOffset.x, hitLoc.y + normalOffset.y, hitLoc.z + normalOffset.z);
                    this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.4F, 0.85F);
                    return;
                }
            }

            this.anchoredBlockPos = hitPos;
            this.entityData.set(DATA_ANCHORED_FACE, hitFace);
            this.entityData.set(DATA_TECH_STATE, TECH_ANCHORED);
            this.setDeltaMovement(Vec3.ZERO);
            this.setNoGravity(hitFace != Direction.UP);
            this.inGround = false;
            this.breakProgressTicks = 0;

            Vec3 hitLoc = hitResult.getLocation();
            Vec3 normalOffset = Vec3.atLowerCornerOf(hitFace.getNormal()).scale(0.05D);
            this.setPos(hitLoc.x + normalOffset.x, hitLoc.y + normalOffset.y, hitLoc.z + normalOffset.z);

            this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.4F, 0.85F);
            if (!this.level().isClientSide) {
                this.level().gameEvent(this, GameEvent.HIT_GROUND, this.blockPosition());
            }
            return;
        }
        if (isEarthCarving()) {
            return;
        }

        this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));

        if (!this.level().isClientSide && isReconstructingThrowEnabled() && this.level().getBlockState(hitResult.getBlockPos()).is(BlockTags.LOGS)) {
            if (tryReconstructLogBridge(hitResult)) {
                this.playSound(SoundEvents.WOOD_PLACE, 1.2F, 0.9F);
                this.dealtDamage = true;
                return;
            }
        }

        if (!this.level().isClientSide && isReconstructingThrowEnabled() && !isEarthImpactEnabled()) {
            if (tryReconstructWallBridge(hitResult)) {
                this.playSound(SoundEvents.STONE_PLACE, 1.2F, 0.9F);
                this.dealtDamage = true;
                return;
            }
        }

        if (isEarthImpactEnabled() && handleEarthImpactBlock(hitResult)) {
            return;
        }

        if (getFlightThrowType() != SpinGeneralPowers.THROW_STRAIGHT || bounceCount >= MAX_BOUNCES) {
            if (getFlightThrowType() == SpinGeneralPowers.THROW_BOOMERANG) {
                this.boomerangWallReset = true;
                this.boomerangPhase = 2;
            }
            super.onHitBlock(hitResult);
            this.inGround = true;
            this.dealtDamage = true;
            return;
        }

        Vec3 velocity = this.getDeltaMovement();
        Direction hitDir = hitResult.getDirection();
        Vec3 normal = Vec3.atLowerCornerOf(hitDir.getNormal());

        Vec3 reflected = velocity.subtract(normal.scale(2.0D * velocity.dot(normal))).scale(0.85D);
        this.setDeltaMovement(reflected);

        Vec3 hitLoc = hitResult.getLocation();
        Vec3 pushOut = normal.scale(0.35D);
        this.setPos(hitLoc.x + pushOut.x, hitLoc.y + pushOut.y, hitLoc.z + pushOut.z);

        this.inGround = false;
        this.shakeTime = 0;
        this.dealtDamage = false;
        bounceCount++;
        if (hitResult.getDirection() != Direction.UP) {
            critBounceCount++;
        }
        if (!this.level().isClientSide && this.preSpawnedBallBreakerId != null) {
            cancelPreSpawnedBallBreaker(true);
            this.preSpawnTried = false;
        }

        if (!this.level().isClientSide) {
            Vec3 start = this.position();
            Vec3 end = start.add(reflected);
            BlockHitResult extraHit = this.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (extraHit.getType() == HitResult.Type.BLOCK) {
                Vec3 n2 = Vec3.atLowerCornerOf(extraHit.getDirection().getNormal());
                Vec3 reflected2 = reflected.subtract(n2.scale(2.0D * reflected.dot(n2))).scale(0.75D);
                this.setDeltaMovement(reflected2);
                Vec3 pushOut2 = n2.scale(0.35D);
                this.setPos(extraHit.getLocation().x + pushOut2.x, extraHit.getLocation().y + pushOut2.y, extraHit.getLocation().z + pushOut2.z);
            }

            EntityHitResult entityHit = this.findHitEntity(start, end);
            if (entityHit != null) {
                this.onHitEntity(entityHit);
            }
        }
    }

    @Nullable
    @Override
    protected EntityHitResult findHitEntity(Vec3 start, Vec3 end) {
        if (isTechnicianMode()) {
            return null;
        }
        byte throwType = getFlightThrowType();
        if ((throwType == SpinGeneralPowers.THROW_SPIRAL || throwType == SpinGeneralPowers.THROW_BOOMERANG) && !this.isNoPhysics()) {
            return super.findHitEntity(start, end);
        }
        return this.dealtDamage ? null : super.findHitEntity(start, end);
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        if (isTechnicianMode()) {
            return;
        }
        Entity target = hitResult.getEntity();
        Entity owner = this.getOwner();

        if (target == null || (owner != null && owner.getUUID().equals(target.getUUID()))) {
            return;
        }
        if (target instanceof SoftAndWetBubbleEntity) {
            return;
        }

        byte throwType = getFlightThrowType();
        boolean isSpiral = throwType == SpinGeneralPowers.THROW_SPIRAL;
        boolean isBoomerang = throwType == SpinGeneralPowers.THROW_BOOMERANG;

        if (isSpiral && !this.spiralHitEntityIds.add(target.getId())) {
            return;
        }
        if (isBoomerang) {
            if (this.boomerangWallReset) {
                return;
            }
            Set<Integer> activeSet = (this.boomerangPhase == 2) ? this.boomerangReturnHitIds : this.boomerangOutboundHitIds;
            if (!activeSet.add(target.getId())) {
                return;
            }
        }

        if (isNerveStrikeEnabled()) {
            if (!isSpiral && !isBoomerang) {
                this.dealtDamage = true;
            }
            if (!this.level().isClientSide) {
                boolean applied = applyNerveStrikeHit(target, owner, isTransferStrikeEnabled());
                if (applied && owner instanceof Player player
                        && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
                    spinPowers.addSpinExp(5);
                }
                this.level().playSound(null, target.getX(), target.getY(), target.getZ(),
                        applied ? SoundEvents.AMETHYST_BLOCK_RESONATE : ModSounds.HARPOON_HIT_EVENT,
                        SoundSource.PLAYERS, 0.9F, applied ? 1.25F : 0.85F);
            }
            ((ISuperThrownAbstractArrow) this).roundabout$cancelSuperThrow();
            if (!isSpiral && !isBoomerang) {
                this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01D, -0.1D, -0.01D));
            }
            if (!this.level().isClientSide && this.hasCobweb() && target instanceof LivingEntity livingTarget) {
                applyCobwebNet(livingTarget);
            }
            return;
        }

        float damage = 5.0F;
        skyHit = false;
        if (!isSpiral && !isBoomerang) {
            damage = addRicochetCritDamage(target, damage);
        }

        if (this.isThrown && ((ISuperThrownAbstractArrow) this).roundabout$getSuperThrow()) {
            damage *= 1.5F;
        }

        DamageSource source = isBallBreakerEnabled() ?
                ModDamageTypes.of(this.level(), ModDamageTypes.BALL_BREAKER, this, owner == null ? this : owner) :
                ModDamageTypes.of(this.level(), ModDamageTypes.SPIN, this, owner == null ? this : owner);
        if (!isSpiral && !isBoomerang) {
            this.dealtDamage = true;
        }

        if (this.billiardPowerStacks > 0) {
            damage += 2.5F * this.billiardPowerStacks;
            skyHit = true;
        }

        // increase damage if gold is ratio
        if (this.goldenRatio) {
            damage += 1;
        }
        if (this.isBallBreakerEnabled()) {
            if (wasRedirected) {
                damage += 1;
            } else {
                damage += 1.5;
            }
        }

        if (isTransferStrikeEnabled()) {
            for (LivingEntity nearby : findTransferTargets(target, owner)) {
                if (nearby.hurt(source, damage)) {
                    if (!this.level().isClientSide && owner instanceof Player player
                            && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
                        spinPowers.addSpinExp(5);
                    }
                    if (isSpiral && !MainUtil.isKnockbackImmune(nearby)) {
                        Vec3 pushDir = this.spiralForward.lengthSqr() > 1.0E-5D ? this.spiralForward : this.getDeltaMovement().normalize();
                        MainUtil.takeKnockbackWithY(nearby, 1.35F, -pushDir.x, -0.45D, -pushDir.z);
                    }
                    if (this.billiardPowerStacks > 0 && !MainUtil.isKnockbackImmune(nearby)) {
                        Vec3 pushDir = this.getDeltaMovement().lengthSqr() > 1.0E-5D
                                ? this.getDeltaMovement().normalize()
                                : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
                        MainUtil.takeKnockbackWithY(nearby, 1.4F + (0.3F * this.billiardPowerStacks), -pushDir.x, -0.45D, -pushDir.z);
                    }
                    if (this.goldenRatio) {
                        MainUtil.makeBleed(nearby, 0, 100, owner);
                    }
                    this.doPostHurtEffects(nearby);
                }
            }
        }
        else if (target.hurt(source, damage)) {
            if (target.getType() == EntityType.ENDERMAN) {
                return;
            }
            if (!this.level().isClientSide && this.hasCobweb() && target instanceof LivingEntity livingTarget) {
                applyCobwebNet(livingTarget);
            }
            if (!this.level().isClientSide && owner instanceof Player player
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
                spinPowers.addSpinExp(5);
            }
            if (isSpiral && target instanceof LivingEntity livingTarget && !MainUtil.isKnockbackImmune(livingTarget)) {
                Vec3 pushDir = this.spiralForward.lengthSqr() > 1.0E-5D ? this.spiralForward : this.getDeltaMovement().normalize();
                MainUtil.takeKnockbackWithY(livingTarget, 1.35F, -pushDir.x, -0.45D, -pushDir.z);
            }
            if (this.billiardPowerStacks > 0 && target instanceof LivingEntity livingTarget && !MainUtil.isKnockbackImmune(livingTarget)) {
                Vec3 pushDir = this.getDeltaMovement().lengthSqr() > 1.0E-5D
                        ? this.getDeltaMovement().normalize()
                        : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
                MainUtil.takeKnockbackWithY(livingTarget, 1.4F + (0.3F * this.billiardPowerStacks), -pushDir.x, -0.45D, -pushDir.z);
            }
            if (this.goldenRatio) {
                MainUtil.makeBleed(target, 0, 100, owner);
            }
            if (this.isBallBreakerEnabled()) {
                if (wasRedirected) {
                    if (target instanceof LivingEntity livingTarget) {
                        livingTarget.addEffect(new MobEffectInstance(ModEffects.CRIPPLED, 100, 0));
                    }
                    MainUtil.makeBleed(target, 1, 100, owner);
                } else {
                    if (!this.level().isClientSide) {
                        if (this.preSpawnedBallBreakerId != null) {
                            cancelPreSpawnedBallBreaker(true);
                        }
                        Vec3 burstDir = this.getDeltaMovement().lengthSqr() > 1.0E-5D
                                ? this.getDeltaMovement().normalize()
                                : Vec3.directionFromRotation(-this.getXRot(), -this.getYRot()).normalize();

                        BallBreakerEntity ballBreaker = new BallBreakerEntity(ModEntities.BALL_BREAKER, this.level());
                        ballBreaker.setDyeColor(this.getColor());
                        ballBreaker.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                        orientBallBreaker(ballBreaker, burstDir, true);
                        ballBreaker.triggerBurst();
                        this.level().addFreshEntity(ballBreaker);
                    }
                    if (target instanceof LivingEntity livingTarget) {
                        livingTarget.addEffect(new MobEffectInstance(ModEffects.CRIPPLED, 200, 1));
                    }
                    MainUtil.makeBleed(target, 1, 200, owner);
                }
            }
            if (target instanceof LivingEntity livingTarget) {
                this.doPostHurtEffects(livingTarget);
            }
        }

        ((ISuperThrownAbstractArrow) this).roundabout$cancelSuperThrow();
        if (!isSpiral && !isBoomerang) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01D, -0.1D, -0.01D));
        }
        if (skyHit) {
            this.playSound(ModSounds.HARPOON_CRIT_EVENT, 1.0F, 1.0F);
        } else {
            this.playSound(ModSounds.HARPOON_HIT_EVENT, 1.0F, 1.0F);
        }
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        byte throwType = getFlightThrowType();
        if (entity instanceof StandEntity) {
            return false;
        }
        if (throwType == SpinGeneralPowers.THROW_SPIRAL && this.spiralHitEntityIds.contains(entity.getId())) {
            return false;
        }
        if (throwType == SpinGeneralPowers.THROW_BOOMERANG) {
            if (this.boomerangWallReset) {
                return false;
            }
            Set<Integer> activeSet = (this.boomerangPhase == 2) ? this.boomerangReturnHitIds : this.boomerangOutboundHitIds;
            if (activeSet.contains(entity.getId())) {
                return false;
            }
        }
        return super.canHitEntity(entity);
    }

    private float addRicochetCritDamage(Entity target, float damage) {
        if (critBounceCount == 1) {
            damage += 6.0F;
            skyHit = true;
        } else if (critBounceCount == 2) {
            damage += 8.0F;
            skyHit = true;
        } else if (critBounceCount == 3) {
            damage += 12.0F;
            skyHit = true;
        }

        return damage;
    }

    // for technician throw start

    public void setTechnicianMode(boolean enabled) {
        this.entityData.set(DATA_TECH_STATE, enabled ? TECH_FLYING : TECH_NONE);
        if (enabled) {
            this.pickup = Pickup.DISALLOWED;
        }
    }

    public boolean isTechnicianMode() {
        return this.entityData.get(DATA_TECH_STATE) != TECH_NONE;
    }

    public boolean isTechAnchored() {
        return this.entityData.get(DATA_TECH_STATE) == TECH_ANCHORED;
    }

    public boolean isRetracting() {
        return this.entityData.get(DATA_TECH_STATE) == TECH_RETRACTING;
    }

    public void retractTechnicianBall() {
        if (!isTechnicianMode() || isRetracting()) {
            return;
        }
        if (this.anchoredOnTree) {
            releaseTreeTrap(false, null);
        }
        clearBreakProgress();
        this.anchoredBlockPos = null;
        this.anchoredOnTree = false;
        this.entityData.set(DATA_TECH_STATE, TECH_RETRACTING);
        this.setNoGravity(true);
        this.setNoPhysics(true);
        this.inGround = false;
    }

    private void clearBreakProgress() {
        if (!this.level().isClientSide && this.anchoredBlockPos != null && this.lastBreakStage >= 0) {
            this.level().destroyBlockProgress(this.getId(), this.anchoredBlockPos, -1);
            this.lastBreakStage = -1;
        }
    }

    private void tickTechnicianBall() {
        Entity owner = this.getOwner();
        boolean leavesDone = tryResetPersistentLeaves();

        if (isRetracting()) {
            this.setNoPhysics(true);
            this.setNoGravity(true);
            if (this.isInvisible()) {
                if (leavesDone && !this.level().isClientSide) {
                    this.discard();
                }
                return;
            }
            if (owner == null || !owner.isAlive()) {
                if (!this.level().isClientSide) {
                    this.spawnAtLocation(this.getPickupItem(), 0.1F);
                    if (leavesDone) {
                        this.discard();
                    } else {
                        this.setInvisible(true);
                    }
                }
                return;
            }
            Vec3 toOwner = owner.getEyePosition().subtract(this.position());
            double dist = toOwner.length();
            if (!this.level().isClientSide && dist < 1.6D) {
                if (owner instanceof Player player) {
                    if (!player.isCreative() && !player.getInventory().add(this.getPickupItem())) {
                        player.drop(this.getPickupItem(), false);
                    }
                } else {
                    this.spawnAtLocation(this.getPickupItem(), 0.1F);
                }
                if (leavesDone) {
                    this.discard();
                } else {
                    this.setInvisible(true);
                }
                return;
            }
            this.setDeltaMovement(toOwner.normalize().scale(1.35D));
            this.setPos(this.getX() + this.getDeltaMovement().x, this.getY() + this.getDeltaMovement().y, this.getZ() + this.getDeltaMovement().z);
            return;
        }

        if (!isTechAnchored()) {
            Vec3 vel = this.getDeltaMovement();
            this.setDeltaMovement(vel.x, vel.y - 0.025D, vel.z);
            super.tick();
            return;
        }

        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();
        this.tickCount++;

        if (getAnchoredFace() == Direction.UP) {
            this.setNoGravity(false);
            double dx = 0.0D;
            double dz = 0.0D;

            if (this.anchoredBlockPos != null) {
                double margin = (this.getBbWidth() * 0.5D) + 0.02D;
                double minX = this.anchoredBlockPos.getX() + margin;
                double maxX = this.anchoredBlockPos.getX() + 1.0D - margin;
                double minZ = this.anchoredBlockPos.getZ() + margin;
                double maxZ = this.anchoredBlockPos.getZ() + 1.0D - margin;

                double targetX = Mth.clamp(this.getX(), minX, maxX);
                double targetZ = Mth.clamp(this.getZ(), minZ, maxZ);
                dx = Mth.clamp(targetX - this.getX(), -0.06D, 0.06D);
                dz = Mth.clamp(targetZ - this.getZ(), -0.06D, 0.06D);
            }

            Vec3 vel = this.getDeltaMovement();
            double vy = this.onGround() ? -0.04D : Math.max(vel.y - 0.04D, -1.5D);
            this.setDeltaMovement(dx, vy, dz);
            this.move(MoverType.SELF, this.getDeltaMovement());
            if (this.onGround()) {
                this.setDeltaMovement(Vec3.ZERO);
            }
        } else {
            this.setNoGravity(true);
            this.setDeltaMovement(Vec3.ZERO);
        }

        if (!this.level().isClientSide) {
            if (owner == null || !owner.isAlive() || this.distanceToSqr(owner) > 4096.0D) {
                retractTechnicianBall();
                return;
            }
            tickTechnicianDrilling(owner);
        }
    }

    private void tickTechnicianDrilling(Entity owner) {
        if (this.anchoredBlockPos == null) {
            retractTechnicianBall();
            return;
        }

        Direction face = getAnchoredFace();
        BlockState state = this.level().getBlockState(this.anchoredBlockPos);

        if (this.anchoredOnTree) {
            emitSpinEffects(state);
            tickTreeTrap(owner);
            return;
        }

        // drilling
        if (face == Direction.UP && (state.isAir() || state.canBeReplaced())) {
            clearBreakProgress();
            this.breakProgressTicks = 0;

            if (!this.onGround()) {
                return;
            }

            BlockPos belowPos = BlockPos.containing(this.getX(), this.getY() - 0.1D, this.getZ());
            BlockState belowState = this.level().getBlockState(belowPos);
            if (belowState.isAir() || belowState.canBeReplaced()) {
                return;
            }

            if (this.blocksMinedDown >= MAX_DOWNWARD_DEPTH) {
                retractTechnicianBall();
                return;
            }

            this.anchoredBlockPos = belowPos.immutable();
            this.blocksMinedDown++;
            state = belowState;
        }

        emitSpinEffects(state);

        if (this.tickCount % 12 == 0) {
            triggerWeirdBlockInteraction(this.anchoredBlockPos, state);
            state = this.level().getBlockState(this.anchoredBlockPos);
        }

        if (face == Direction.UP) {
            if (this.onGround()) {
                processGroundDrilling(this.anchoredBlockPos, state, owner);
            }
        } else {
            // for wall throw thing
            processWallShotgun(this.anchoredBlockPos, state, face, owner);
        }
    }

    // this is what actually drills the block when thrown with spin Z
    private void processGroundDrilling(BlockPos pos, BlockState state, Entity owner) {
        if (state.isAir() || state.canBeReplaced()) {
            return;
        }

        if (!canIronLevelBreak(pos, state, owner)) {
            return;
        }

        float hardness = state.getDestroySpeed(this.level(), pos);
        float speed = Math.max(1.0F, WOOD_SPEED_REFERENCE.getDestroySpeed(state));
        int ticksNeeded = hardness <= 0.0F ? 1 : Math.max(1, Mth.ceil((hardness * 30.0F) / speed));
        this.breakProgressTicks++;

        int stage = Mth.clamp((int) ((this.breakProgressTicks / (float) ticksNeeded) * 10.0F), 0, 9);
        if (stage != this.lastBreakStage) {
            this.level().destroyBlockProgress(this.getId(), pos, stage);
            this.lastBreakStage = stage;
        }

        if (this.breakProgressTicks >= ticksNeeded) {
            clearBreakProgress();
            this.breakProgressTicks = 0;
            this.level().destroyBlock(pos, true, owner);
            this.level().gameEvent(this, GameEvent.BLOCK_DESTROY, pos);
        }
    }

    private void emitSpinEffects(BlockState state) {
        if (this.level() instanceof ServerLevel serverLevel && this.tickCount % 2 == 0 && !state.isAir()) {
            sendParticlesIfPossible(this, this.level(), new BlockParticleOption(ParticleTypes.BLOCK, state),
                    this.getX(), this.getY() + 0.05D, this.getZ(),
                    4, 0.18D, 0.08D, 0.18D, 0.12D);
        }
    }

    private boolean canIronLevelBreak(BlockPos pos, BlockState state, Entity owner) {
        float hardness = state.getDestroySpeed(this.level(), pos);
        if (hardness < 0.0F || hardness > 10.0F) {
            return false;
        }
        if (state.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
            return false;
        }
        if (state.requiresCorrectToolForDrops()
                && !IRON_TIER_REFERENCE.isCorrectToolForDrops(state)
                && (state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL) || state.is(BlockTags.MINEABLE_WITH_AXE))) {
            return false;
        }
        if (!this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            return false;
        }
        if (owner instanceof Player player) {
            return MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false));
        }
        return true;
    }

    private void processWallShotgun(BlockPos pos, BlockState state, Direction face, Entity owner) {
        if (state.isAir() || state.canBeReplaced()) {
            finishWallCarving();
            return;
        }

        this.wallChargeTicks++;
        Vec3 outNormal = Vec3.atLowerCornerOf(face.getNormal());

        if (this.tickCount % 4 == 0) {
            this.level().gameEvent(this, GameEvent.HIT_GROUND, pos);
        }

        if (this.level() instanceof ServerLevel serverLevel) {
            Vec3 sprayPos = this.position().add(outNormal.scale(0.15D));
            sendParticlesIfPossible(this, this.level(),
                    new BlockParticleOption(ParticleTypes.BLOCK, state),
                    sprayPos.x, sprayPos.y, sprayPos.z,
                    5, 0.15D, 0.15D, 0.15D, 0.18D
            );
        }

        int stage = Mth.clamp((int) ((this.wallChargeTicks / (float) WALL_CHARGE_TICKS) * 7.0F), 0, 6);
        if (stage != this.lastBreakStage) {
            this.level().destroyBlockProgress(this.getId(), pos, stage);
            this.lastBreakStage = stage;
        }

        if (this.wallChargeTicks >= WALL_CHARGE_TICKS) {
            clearBreakProgress();
            fireWallShotgunBlast(pos, state, outNormal, owner);
            finishWallCarving();
        }
    }

    // TAKE THIS STROHEIM!!!!! WALL BLAST!!!!!
    private void fireWallShotgunBlast(BlockPos pos, BlockState state, Vec3 outNormal, Entity owner) {
        fireWallShotgunBlast(pos, state, outNormal, owner, this.position().add(outNormal.scale(0.3D)));
    }

    private void fireWallShotgunBlast(BlockPos pos, BlockState state, Vec3 outNormal, Entity owner, Vec3 spawnOrigin) {
        for (int i = 0; i < WALL_BALL_COUNT; i++) {
            CarvedBallEntity miniBall = new CarvedBallEntity(this.level(), owner, state);
            miniBall.setPos(spawnOrigin.x, spawnOrigin.y, spawnOrigin.z);

            double spreadX = (this.random.nextDouble() - 0.5D) * 0.55D;
            double spreadY = (this.random.nextDouble() - 0.5D) * 0.55D;
            double spreadZ = (this.random.nextDouble() - 0.5D) * 0.55D;
            Vec3 shotDir = outNormal.add(spreadX, spreadY, spreadZ).normalize();

            float speed = 1.15F + (this.random.nextFloat() * 0.45F);
            miniBall.setDeltaMovement(shotDir.scale(speed));
            this.level().addFreshEntity(miniBall);
        }

        this.level().playSound(null, pos, state.getSoundType().getBreakSound(), SoundSource.BLOCKS, 1.4F, 0.9F);
        this.level().gameEvent(this, GameEvent.EXPLODE, pos);

        if (this.level() instanceof ServerLevel serverLevel) {
            sendParticlesIfPossible(this, this.level(),
                    new BlockParticleOption(ParticleTypes.BLOCK, state),
                    spawnOrigin.x, spawnOrigin.y, spawnOrigin.z,
                    24, 0.25D, 0.25D, 0.25D, 0.25D
            );
            sendParticlesIfPossible(this, this.level(),
                    ParticleTypes.POOF,
                    spawnOrigin.x, spawnOrigin.y, spawnOrigin.z,
                    10, 0.2D, 0.2D, 0.2D, 0.15D
            );
        }
    }

    // for tree bend trap start

    @Nullable
    private BlockPos findNearestLog(BlockPos center, int radius) {
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, -radius, -radius), center.offset(radius, radius, radius))) {
            if (this.level().getBlockState(pos).is(BlockTags.LOGS)) {
                double dist = pos.distSqr(center);
                if (dist < bestDist) {
                    bestDist = dist;
                    best = pos.immutable();
                }
            }
        }
        return best;
    }

    private boolean tryTiltTree(BlockPos originPos, Direction hitFace, Vec3 hitLoc, @Nullable Entity owner) {
        if (!this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            return false;
        }

        List<BlockPos> logs = new ArrayList<>();
        Set<BlockPos> visited = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(originPos);
        visited.add(originPos);

        int minX = originPos.getX(), minY = originPos.getY(), minZ = originPos.getZ();
        int maxX = originPos.getX(), maxY = originPos.getY(), maxZ = originPos.getZ();

        while (!queue.isEmpty() && logs.size() < 64) {
            BlockPos curr = queue.poll();
            if (!this.level().getBlockState(curr).is(BlockTags.LOGS)) {
                continue;
            }
            if (owner instanceof Player player && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(curr), Direction.UP, curr, false))) {
                continue;
            }

            logs.add(curr);
            minX = Math.min(minX, curr.getX());
            minY = Math.min(minY, curr.getY());
            minZ = Math.min(minZ, curr.getZ());
            maxX = Math.max(maxX, curr.getX());
            maxY = Math.max(maxY, curr.getY());
            maxZ = Math.max(maxZ, curr.getZ());

            for (BlockPos offset : BlockPos.betweenClosed(curr.offset(-1, -1, -1), curr.offset(1, 1, 1))) {
                BlockPos immutable = offset.immutable();
                if (visited.add(immutable)) {
                    queue.add(immutable);
                }
            }
        }

        if (logs.isEmpty()) {
            return false;
        }

        List<BlockPos> treeBlocks = new ArrayList<>(logs);
        ArrayDeque<BlockPos> leafQueue = new ArrayDeque<>(logs);
        int maxTreeBlocks = logs.size() + 160;

        while (!leafQueue.isEmpty() && treeBlocks.size() < maxTreeBlocks) {
            BlockPos curr = leafQueue.poll();
            for (Direction dir : Direction.values()) {
                BlockPos neighbor = curr.relative(dir);
                if (!visited.add(neighbor)) {
                    continue;
                }
                BlockState neighborState = this.level().getBlockState(neighbor);
                if (!neighborState.is(BlockTags.LEAVES)) {
                    continue;
                }
                if (neighborState.hasProperty(LeavesBlock.PERSISTENT) && neighborState.getValue(LeavesBlock.PERSISTENT)) {
                    continue;
                }
                if (owner instanceof Player player && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(neighbor), Direction.UP, neighbor, false))) {
                    continue;
                }
                treeBlocks.add(neighbor);
                leafQueue.add(neighbor);
            }
        }

        Vec3 trunkCenter = new Vec3((minX + maxX + 1) * 0.5D, (minY + maxY + 1) * 0.5D, (minZ + maxZ + 1) * 0.5D);
        Vec3 tiltDir;
        if (hitFace.getAxis().isHorizontal()) {
            tiltDir = new Vec3(-hitFace.getStepZ(), 0.0D, hitFace.getStepX());
        } else {
            Vec3 throwHoriz = new Vec3(this.getDeltaMovement().x, 0.0D, this.getDeltaMovement().z);
            if (throwHoriz.lengthSqr() < 1.0E-4D && owner != null) {
                throwHoriz = new Vec3(owner.getLookAngle().x, 0.0D, owner.getLookAngle().z);
            }
            if (throwHoriz.lengthSqr() < 1.0E-4D) {
                throwHoriz = new Vec3(1.0D, 0.0D, 0.0D);
            }
            throwHoriz = throwHoriz.normalize();
            tiltDir = new Vec3(-throwHoriz.z, 0.0D, throwHoriz.x);
        }
        double defaultSign = hitLoc.subtract(trunkCenter).dot(tiltDir) >= 0.0D ? -1.0D : 1.0D;

        int treeMaxY = maxY;
        for (BlockPos pos : treeBlocks) {
            treeMaxY = Math.max(treeMaxY, pos.getY());
        }

        BlockPos boxStart = new BlockPos(minX, minY, minZ);
        BlockPos boxEnd = new BlockPos(maxX, maxY, maxZ);

        this.persistentLeafPositions.clear();
        for (BlockPos leafPos : BlockPos.betweenClosed(boxStart.offset(-5, -2, -5), boxEnd.offset(5, 5, 5))) {
            BlockState leafState = this.level().getBlockState(leafPos);
            if (leafState.getBlock() instanceof LeavesBlock && !leafState.getValue(LeavesBlock.PERSISTENT)) {
                this.level().setBlock(leafPos, leafState.setValue(LeavesBlock.PERSISTENT, true), 2);
                this.persistentLeafPositions.add(leafPos.immutable());
            }
        }
        this.treeTrapBox = new AABB(minX, minY, minZ, maxX + 1.0D, maxY + 1.0D, maxZ + 1.0D).inflate(0.35D);
        this.treeTrapCenter = trunkCenter;

        int treeHeight = Math.max(1, treeMaxY - minY);
        this.treeTrapEntityIds.clear();
        for (BlockPos pos : treeBlocks) {
            BlockState blockState = this.level().getBlockState(pos);
            int height = pos.getY() - minY;
            double sideDot = Vec3.atCenterOf(pos).subtract(trunkCenter).dot(tiltDir);
            double dirSign = Math.abs(sideDot) < 0.05D ? defaultSign : (sideDot >= 0.0D ? 1.0D : -1.0D);

            double heightRatio = (double) height / treeHeight;
            double travel = Mth.lerp(heightRatio, 1.25D, 0.35D);
            double strength = travel / 5.718D;

            ReturningObjectEntity ret = new ReturningObjectEntity(ModEntities.RETURNING_OBJECT, this.level(), pos, boxStart, boxEnd);
            ret.setPos(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
            ret.setState(blockState);
            ret.setTrapMode(true);
            MainUtil.knockbackWithoutBumpUp(ret, strength, -(tiltDir.x * dirSign), -(tiltDir.z * dirSign));
            ret.setLifetime(12);

            this.level().addFreshEntity(ret);
            this.treeTrapEntityIds.add(ret.getUUID());
            this.level().setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
        }

        this.level().playSound(null, originPos, SoundEvents.WOOD_BREAK, SoundSource.BLOCKS, 1.4F, 0.85F);
        return true;
    }

    private void tickTreeTrap(@Nullable Entity owner) {
        if (this.treeTrapBox == null || this.treeTrapEntityIds.isEmpty()) {
            retractTechnicianBall();
            return;
        }

        if (this.tickCount > 1200) {
            releaseTreeTrap(false, owner);
            retractTechnicianBall();
            return;
        }

        List<LivingEntity> intruders = this.level().getEntitiesOfClass(LivingEntity.class, this.treeTrapBox,
                e -> e.isAlive() && !e.isSpectator() && (owner == null || !e.getUUID().equals(owner.getUUID())));

        if (!intruders.isEmpty()) {
            releaseTreeTrap(true, owner);
            retractTechnicianBall();
        }
    }

    private void releaseTreeTrap(boolean dealDamage, @Nullable Entity owner) {
        if (this.level() instanceof ServerLevel serverLevel) {
            for (UUID id : this.treeTrapEntityIds) {
                if (serverLevel.getEntity(id) instanceof ReturningObjectEntity ret) {
                    ret.releaseTrap();
                }
            }
        }
        this.treeTrapEntityIds.clear();

        if (dealDamage && this.treeTrapBox != null && this.treeTrapCenter != null) {
            this.level().playSound(null, BlockPos.containing(this.treeTrapCenter), SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1.0F, 0.75F);
            List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, this.treeTrapBox,
                    e -> e.isAlive() && !e.isSpectator() && (owner == null || !e.getUUID().equals(owner.getUUID())));

            for (LivingEntity target : targets) {
                target.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.SPIN, this, owner != null ? owner : this), 4.0F);
                Vec3 push = target.position().subtract(this.treeTrapCenter).multiply(1.0D, 0.0D, 1.0D);
                if (push.lengthSqr() < 1.0E-4D) {
                    push = new Vec3(this.random.nextDouble() - 0.5D, 0.0D, this.random.nextDouble() - 0.5D);
                }
                MainUtil.takeKnockbackWithY(target, 0.9F, -push.normalize().x, -0.35D, -push.normalize().z);
            }
        }

        this.treeTrapBox = null;
        this.treeTrapCenter = null;
        this.anchoredOnTree = false;
    }

    private boolean tryResetPersistentLeaves() {
        if (this.level().isClientSide || this.persistentLeafPositions.isEmpty()) {
            return true;
        }
        ServerLevel serverLevel = (ServerLevel) this.level();
        for (UUID id : this.treeTrapEntityIds) {
            if (serverLevel.getEntity(id) != null) {
                return false;
            }
        }
        for (BlockPos leafPos : this.persistentLeafPositions) {
            BlockState leafState = this.level().getBlockState(leafPos);
            if (leafState.getBlock() instanceof LeavesBlock && leafState.getValue(LeavesBlock.PERSISTENT)) {
                this.level().setBlock(leafPos, leafState.setValue(LeavesBlock.PERSISTENT, false), 3);
            }
        }
        this.persistentLeafPositions.clear();
        this.treeTrapEntityIds.clear();
        return true;
    }

    // for tree bend trap end

    private void triggerWeirdBlockInteraction(BlockPos pos, BlockState state) {
        Block block = state.getBlock();

        if (block instanceof NoteBlock) {
            int nextNote = (state.getValue(NoteBlock.NOTE) + 1) % 25;
            this.level().setBlock(pos, state.setValue(NoteBlock.NOTE, nextNote), 3);
            this.level().blockEvent(pos, block, 0, 0);
            this.level().gameEvent(this, GameEvent.NOTE_BLOCK_PLAY, pos);
        } else if (block instanceof BellBlock bell) {
            bell.attemptToRing(this.level(), pos, this.anchoredFace);
        } else if (block instanceof TntBlock) {
            this.level().removeBlock(pos, false);
            TntBlock.explode(this.level(), pos);
        } else if (state.is(Blocks.WET_SPONGE)) {
            this.level().setBlock(pos, Blocks.SPONGE.defaultBlockState(), 3);
            this.level().playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.8F, 1.4F);
        } else if (state.is(Blocks.ICE) || state.is(Blocks.PACKED_ICE)) {
            this.level().setBlock(pos, Blocks.WATER.defaultBlockState(), 3);
        } else if (block instanceof RedstoneLampBlock) {
            this.level().setBlock(pos, state.cycle(RedstoneLampBlock.LIT), 3);
        } else if (block instanceof LeverBlock) {
            this.level().setBlock(pos, state.cycle(BlockStateProperties.POWERED), 3);
            this.level().updateNeighborsAt(pos, block);
        } else if (block instanceof TrapDoorBlock) {
            this.level().setBlock(pos, state.cycle(BlockStateProperties.OPEN), 3);
        } else if (block instanceof BeehiveBlock && this.level().getBlockEntity(pos) instanceof BeehiveBlockEntity) {
            List<Bee> bees = this.level().getEntitiesOfClass(Bee.class, new AABB(pos).inflate(8.0D));
            for (Bee bee : bees) {
                bee.setRemainingPersistentAngerTime(400);
            }
        } else if (block instanceof WeatheringCopper) {
            WeatheringCopper.getPrevious(state).ifPresent(scraped -> {
                this.level().setBlock(pos, scraped, 3);
                this.level().levelEvent(3005, pos, 0);
            });
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (this.level().isClientSide
                && this.getOwner() instanceof Player player && player.isLocalPlayer()
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.releasePilotIfMatchingClient(this.getId());
        }
        clearBreakProgress();
        if (!this.level().isClientSide && !this.persistentLeafPositions.isEmpty()) {
            for (BlockPos leafPos : this.persistentLeafPositions) {
                BlockState leafState = this.level().getBlockState(leafPos);
                if (leafState.getBlock() instanceof LeavesBlock && leafState.getValue(LeavesBlock.PERSISTENT)) {
                    this.level().setBlock(leafPos, leafState.setValue(LeavesBlock.PERSISTENT, false), 3);
                }
            }
            this.persistentLeafPositions.clear();
        }
        if (!this.level().isClientSide && this.preSpawnedBallBreakerId != null) {
            cancelPreSpawnedBallBreaker(false);
        }
        super.remove(reason);
    }

    public Direction getAnchoredFace() {
        return this.entityData.get(DATA_ANCHORED_FACE);
    }

    // for technician throw end

    // for spiral throw start

    private void tickSpiralFlight() {
        if (!this.spiralInitialized) {
            Vec3 vel = this.getDeltaMovement();
            this.spiralForward = vel.lengthSqr() > 1.0E-5D ? vel.normalize() : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
            Vec3 worldUp = Math.abs(this.spiralForward.y) > 0.98D ? new Vec3(1.0D, 0.0D, 0.0D) : new Vec3(0.0D, 1.0D, 0.0D);
            this.spiralRight = this.spiralForward.cross(worldUp).normalize();
            this.spiralUp = this.spiralRight.cross(this.spiralForward).normalize();
            this.spiralOrigin = this.position();
            this.spiralInitialized = true;
        }

        double forwardSpeed = 0.85D;
        double angularSpeed = 0.65D;
        double maxRadius = 1.35D;

        this.spiralDistance += forwardSpeed;
        this.spiralAngle += angularSpeed;
        double radius = Math.min(maxRadius, this.tickCount * 0.14D);

        Vec3 radialOffset = this.spiralRight.scale(Math.cos(this.spiralAngle) * radius)
                .add(this.spiralUp.scale(Math.sin(this.spiralAngle) * radius));
        Vec3 targetPos = this.spiralOrigin
                .add(this.spiralForward.scale(this.spiralDistance))
                .add(radialOffset);

        this.setDeltaMovement(targetPos.subtract(this.position()));
    }

    // for spiral throw end

    // for boomerang throw start

    private boolean isBoomerangHeldByOwner(@Nullable Entity owner) {
        if (owner instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
            return spinPowers.isActiveBoomerang(this) && spinPowers.isHoldingBoomerangAttack();
        }
        return false;
    }

    private void tickBoomerangServer(@Nullable Entity owner) {
        if (this.inGroundTime > 0.1F && !this.boomerangWallReset) {
            this.boomerangWallReset = true;
            this.setBoomerangPhase((byte) 2);
            this.dealtDamage = true;
            return;
        }

        byte phase = getBoomerangPhase();
        if (phase == 0) {
            boolean holding = isBoomerangHeldByOwner(owner);
            if (this.tickCount >= BOOMERANG_MAX_HOLD_TICKS || (this.tickCount >= BOOMERANG_BASE_TICKS && !holding)) {
                this.setBoomerangPhase((byte) 1);
                this.boomerangHangTicks = 0;
            }
        } else if (phase == 1) {
            this.boomerangHangTicks++;
            if (this.boomerangHangTicks >= BOOMERANG_HANG_TICKS) {
                this.setBoomerangPhase((byte) 2);
                this.dealtDamage = true;
            }
        }
    }

    private void tickBoomerangFlight(@Nullable Entity owner) {
        this.setNoGravity(true);
        Vec3 vel = this.getDeltaMovement();
        byte phase = getBoomerangPhase();

        if (phase == 0) {
            double speed = Math.max(vel.length(), 1.35D);
            Vec3 currentDir = vel.lengthSqr() > 1.0E-5D ? vel.normalize() : Vec3.directionFromRotation(this.getXRot(), this.getYRot());

            // curve toward player's mouse look direction while holding left-click
            if (owner != null && isBoomerangHeldByOwner(owner)) {
                Vec3 lookDir = owner.getLookAngle().normalize();
                currentDir = currentDir.lerp(lookDir, 0.24D).normalize();
            }

            this.setDeltaMovement(currentDir.scale(speed));
        } else if (phase == 1) {
            // yo-yo (who tf named this word) deceleration in midair before snapping back
            Vec3 slowed = vel.scale(0.82D);
            if (slowed.lengthSqr() < 0.0004D) {
                slowed = Vec3.ZERO;
            }
            this.setDeltaMovement(slowed);
        }
    }

    // for boomerang throw end

    // billiard shot start

    private boolean canBilliardPuntProjectile(Projectile proj) {
        if (proj == null || proj == this || !proj.isAlive() || proj.isRemoved()) {
            return false;
        }
        if (proj instanceof WreckingBallSatelliteEntity) {
            return false;
        }
        if (proj instanceof SteelBallEntity otherBall) {
            if (otherBall.isTechnicianMode() || otherBall.tickCount < this.tickCount) {
                return false;
            }
        } else if (proj.getDeltaMovement().lengthSqr() < 1.0E-4D) {
            return false;
        }
        return !this.billiardHitProjectileIds.contains(proj.getId());
    }

    private void puntProjectileWithBilliardShot(Projectile targetProj) {
        this.billiardHitProjectileIds.add(targetProj.getId());

        Vec3 vel = this.getDeltaMovement();
        Vec3 puntDir = vel.lengthSqr() > 1.0E-5D
                ? vel.normalize()
                : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();

        double puntSpeed = 2.75D;

        if (targetProj instanceof SteelBallEntity targetBall) {
            if (targetBall.getThrowType() == SpinGeneralPowers.THROW_BOOMERANG) {
                if (targetBall.getOwner() instanceof Player ballOwner
                        && ((IPowersPlayer) ballOwner).rdbt$getPowers() instanceof SpinGeneralPowers ownerSpin) {
                    ownerSpin.clearActiveBoomerang(targetBall);
                }
                targetBall.setThrowType(SpinGeneralPowers.THROW_STRAIGHT);
                targetBall.setBoomerangPhase((byte) 0);
                targetBall.boomerangWallReset = false;
                targetBall.boomerangHangTicks = 0;
                targetBall.boomerangOutboundHitIds.clear();
                targetBall.boomerangReturnHitIds.clear();
            }

            targetBall.dealtDamage = false;
            targetBall.inGround = false;
            targetBall.inGroundTime = 0;
            targetBall.bounceCount = 0;
            targetBall.tickCount = 0;
            targetBall.cancelPreSpawnedBallBreaker(true);
            targetBall.preSpawnTried = false;
            targetBall.setNoPhysics(false);
            targetBall.setNoGravity(false);
            targetBall.billiardPowerStacks++;
            targetBall.billiardHitProjectileIds.add(this.getId());

            targetBall.setDeltaMovement(puntDir.scale(puntSpeed));
            targetBall.hasImpulse = true;
            updateProjectileRotation(targetBall, puntDir);

            // cue-ball bounce back when hitting another steel ball
            Vec3 bounceBack = puntDir.scale(-Math.max(vel.length() * 0.85D, 1.1D));
            this.setDeltaMovement(bounceBack);
            this.inGround = false;
            this.shakeTime = 0;
            this.dealtDamage = false;
            this.tickCount = Math.max(0, this.tickCount - 6);
            if (this.bounceCount < MAX_BOUNCES) {
                this.bounceCount++;
                this.critBounceCount++;
            }
            updateProjectileRotation(this, bounceBack.normalize());
        } else {
            Entity owner = this.getOwner();
            if (owner != null && targetProj.getOwner() != owner) {
                targetProj.setOwner(owner);
            }
            if (targetProj instanceof AbstractArrow arrow) {
                arrow.setBaseDamage(arrow.getBaseDamage() * 1.5D);
            }
            targetProj.setDeltaMovement(puntDir.scale(puntSpeed));
            targetProj.hasImpulse = true;
            updateProjectileRotation(targetProj, puntDir);

            this.setDeltaMovement(vel.scale(0.45D));
        }

        this.playSound(ModSounds.HARPOON_CRIT_EVENT, 1.1F, 1.35F);
        if (this.level() instanceof ServerLevel) {
            sendParticlesIfPossible(this, this.level(), ParticleTypes.CRIT,
                    targetProj.getX(), targetProj.getY(), targetProj.getZ(),
                    12, 0.15D, 0.15D, 0.15D, 0.25D);
        }
    }

    private static void updateProjectileRotation(Projectile proj, Vec3 dir) {
        if (dir.lengthSqr() <= 1.0E-6D) {
            return;
        }
        Vec3 norm = dir.normalize();
        double horiz = Math.sqrt(norm.x * norm.x + norm.z * norm.z);
        proj.setYRot((float) (Mth.atan2(norm.x, norm.z) * (180.0D / Math.PI)));
        proj.setXRot((float) (Mth.atan2(norm.y, horiz) * (180.0D / Math.PI)));
        proj.yRotO = proj.getYRot();
        proj.xRotO = proj.getXRot();
    }

    // billiard shot end

    // reconstructing throw start

    private boolean tryReconstructLogBridge(BlockHitResult hitResult) {
        if (!this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            return false;
        }

        BlockPos hitPos = hitResult.getBlockPos().immutable();
        BlockState hitState = this.level().getBlockState(hitPos);
        if (!hitState.is(BlockTags.LOGS)) {
            return false;
        }

        Entity owner = this.getOwner();
        Direction hitFace = hitResult.getDirection();
        Direction extendDir = hitFace.getAxis().isHorizontal()
                ? hitFace
                : this.getDirection().getOpposite();

        // get all logs above the hit log
        List<BlockPos> aboveLogs = new ArrayList<>();
        Set<BlockPos> visitedLogs = new HashSet<>();
        ArrayDeque<BlockPos> logQueue = new ArrayDeque<>();
        logQueue.add(hitPos);
        visitedLogs.add(hitPos);

        while (!logQueue.isEmpty() && aboveLogs.size() < 32) {
            BlockPos curr = logQueue.poll();
            if (!this.level().getBlockState(curr).is(BlockTags.LOGS)) {
                continue;
            }
            if (owner instanceof Player player
                    && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(curr), hitFace, curr, false))) {
                continue;
            }

            if (curr.getY() > hitPos.getY()) {
                aboveLogs.add(curr);
            }

            for (BlockPos offset : BlockPos.betweenClosed(curr.offset(-1, 0, -1), curr.offset(1, 1, 1))) {
                BlockPos next = offset.immutable();
                if (next.getY() >= hitPos.getY() && visitedLogs.add(next)) {
                    logQueue.add(next);
                }
            }
        }

        if (aboveLogs.isEmpty()) {
            return false;
        }

        // get the leaves of the tree
        record LeafNode(BlockPos pos, int dist) {}

        Set<BlockPos> treeLeaves = new LinkedHashSet<>();
        Set<BlockPos> visitedLeaves = new HashSet<>(aboveLogs);
        visitedLeaves.add(hitPos);
        ArrayDeque<LeafNode> leafQueue = new ArrayDeque<>();

        for (BlockPos logPos : aboveLogs) {
            leafQueue.add(new LeafNode(logPos, 0));
        }
        leafQueue.add(new LeafNode(hitPos, 0));

        while (!leafQueue.isEmpty() && treeLeaves.size() < 192) {
            LeafNode curr = leafQueue.poll();
            boolean fromHitStump = curr.pos().equals(hitPos);

            for (Direction dir : Direction.values()) {
                BlockPos neighbor = curr.pos().relative(dir);
                BlockState neighborState = this.level().getBlockState(neighbor);
                if (!neighborState.is(BlockTags.LEAVES)) {
                    continue;
                }
                if (neighborState.hasProperty(LeavesBlock.PERSISTENT) && neighborState.getValue(LeavesBlock.PERSISTENT)) {
                    continue;
                }

                int neighborDist = neighborState.hasProperty(LeavesBlock.DISTANCE)
                        ? neighborState.getValue(LeavesBlock.DISTANCE)
                        : curr.dist() + 1;

                boolean nearCutBase = neighbor.getY() <= hitPos.getY()
                        && Math.abs(neighbor.getX() - hitPos.getX()) <= 2
                        && Math.abs(neighbor.getZ() - hitPos.getZ()) <= 2;

                if (fromHitStump && !nearCutBase) {
                    continue;
                }
                if (neighborDist < curr.dist() || (neighborDist == curr.dist() && !nearCutBase)) {
                    continue;
                }
                if (!visitedLeaves.add(neighbor)) {
                    continue;
                }
                if (owner instanceof Player player
                        && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(neighbor), Direction.UP, neighbor, false))) {
                    continue;
                }

                treeLeaves.add(neighbor);
                leafQueue.add(new LeafNode(neighbor, neighborDist));
            }
        }

        // ensure the block can be placed, return false if not
        BlockPos firstPos = hitPos.relative(extendDir, 1);
        BlockState firstState = this.level().getBlockState(firstPos);
        boolean firstClear = firstState.isAir() || firstState.canBeReplaced() || treeLeaves.contains(firstPos);
        if (!firstClear) {
            return false;
        }
        if (owner instanceof Player player
                && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(firstPos), extendDir, firstPos, false))) {
            return false;
        }

        // delete the logs and leaves
        for (BlockPos logPos : aboveLogs) {
            BlockState logState = this.level().getBlockState(logPos);
            if (!logState.is(BlockTags.LOGS)) {
                continue;
            }
            if (this.level() instanceof ServerLevel) {
                Vec3 center = logPos.getCenter();
                sendParticlesIfPossible(this, this.level(),
                        new BlockParticleOption(ParticleTypes.BLOCK, logState),
                        center.x, center.y, center.z,
                        8, 0.25D, 0.25D, 0.25D, 0.15D);
                ((ServerLevel)this.level()).sendParticles(ModParticles.GOLDEN_SPIRAL,center.x, center.y, center.z,
                        3, 0.25D, 0.25D, 0.25D, 0.15D);
            }
            this.level().setBlock(logPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        }

        for (BlockPos leafPos : treeLeaves) {
            BlockState leafState = this.level().getBlockState(leafPos);
            if (!leafState.is(BlockTags.LEAVES)) {
                continue;
            }
            if (this.level() instanceof ServerLevel) {
                Vec3 center = leafPos.getCenter();
                sendParticlesIfPossible(this, this.level(),
                        new BlockParticleOption(ParticleTypes.BLOCK, leafState),
                        center.x, center.y, center.z,
                        2, 0.2D, 0.2D, 0.2D, 0.1D);
            }
            this.level().setBlock(leafPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        }

        // build the bridge
        // max length is 2x how many blocks you used
        int maxLength = 2 * Math.min(WoodBridgeBlock.DISTANCE, aboveLogs.size());
        int neededDrop = (owner != null && owner.getBlockY() < hitPos.getY())
                ? (hitPos.getY() - owner.getBlockY())
                : 0;

        int distToOwner = (owner != null)
                ? (owner.getBlockX() - hitPos.getX()) * extendDir.getStepX()
                + (owner.getBlockZ() - hitPos.getZ()) * extendDir.getStepZ()
                : maxLength;

        boolean canBendDown = neededDrop > 0 && maxLength >= 2;
        int verticalTargetCount = canBendDown ? Math.min(neededDrop + 1, maxLength - 1) : 0;
        int maxHorizAllowed = canBendDown ? Math.max(1, maxLength - verticalTargetCount) : maxLength;
        int horizSteps = canBendDown
                ? Mth.clamp(distToOwner - 1, 1, maxHorizAllowed)
                : maxLength;

        int placed = 0;
        BlockPos currentPos = hitPos;

        for (int step = 1; step <= horizSteps && placed < maxLength; step++) {
            BlockPos bridgePos = hitPos.relative(extendDir, step);
            BlockState existing = this.level().getBlockState(bridgePos);

            if (!existing.isAir() && !existing.canBeReplaced()) {
                break;
            }
            if (owner instanceof Player player
                    && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(bridgePos), extendDir, bridgePos, false))) {
                break;
            }

            placeBridgeSegment(bridgePos, hitState, extendDir, false);
            currentPos = bridgePos;
            placed++;
        }

        if (canBendDown && placed > 0) {
            BlockPos dropPos = currentPos.relative(extendDir);
            for (int drop = 0; drop < verticalTargetCount && placed < maxLength; drop++) {
                BlockState existing = this.level().getBlockState(dropPos);

                if (!existing.isAir() && !existing.canBeReplaced()) {
                    break;
                }
                if (owner instanceof Player player
                        && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(dropPos), extendDir, dropPos, false))) {
                    break;
                }

                placeBridgeSegment(dropPos, hitState, extendDir, true);
                dropPos = dropPos.below();
                placed++;
            }
        }

        this.level().gameEvent(this, GameEvent.BLOCK_CHANGE, hitPos);
        return true;
    }

    private void placeBridgeSegment(BlockPos pos, BlockState sourceLogState, Direction facing, boolean vertical) {
        this.level().setBlockAndUpdate(pos,
                ModBlocks.WOOD_BRIDGE.defaultBlockState()
                        .setValue(WoodBridgeBlock.FACING, facing)
                        .setValue(WoodBridgeBlock.VERTICAL, vertical)
        );

        if (this.level().getBlockEntity(pos) instanceof WoodBridgeBlockEntity bridgeBE) {
            bridgeBE.setSourceLogState(sourceLogState);
        }

        if (this.level() instanceof ServerLevel) {
            Vec3 center = pos.getCenter();
            sendParticlesIfPossible(this, this.level(),
                    new BlockParticleOption(ParticleTypes.BLOCK, sourceLogState),
                    center.x, center.y, center.z,
                    4, 0.15D, 0.15D, 0.15D, 0.15D);
        }
    }

    private boolean tryReconstructWallBridge(BlockHitResult hitResult) {
        if (!this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            return false;
        }

        BlockPos hitPos = hitResult.getBlockPos().immutable();
        BlockState hitState = this.level().getBlockState(hitPos);
        if (hitState.isAir() || !hitState.getFluidState().isEmpty()) {
            return false;
        }

        Entity owner = this.getOwner();
        Direction hitFace = hitResult.getDirection();
        Direction extendDir = hitFace.getAxis().isHorizontal()
                ? hitFace
                : this.getDirection().getOpposite();

        // get possible bridge positions
        List<BlockPos> targetPositions = new ArrayList<>();
        for (int step = 1; step <= MAX_WALL_BRIDGE_LENGTH; step++) {
            BlockPos bridgePos = hitPos.relative(extendDir, step);
            BlockState existing = this.level().getBlockState(bridgePos);

            if (!existing.isAir() && !existing.canBeReplaced()) {
                break;
            }
            if (owner instanceof Player player
                    && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(bridgePos), extendDir, bridgePos, false))) {
                break;
            }
            targetPositions.add(bridgePos);
        }

        if (targetPositions.isEmpty()) {
            return false;
        }

        // start gathering blocks around the place
        Set<BlockPos> targetSet = new HashSet<>(targetPositions);
        List<BlockPos> candidates = new ArrayList<>();
        int searchRadius = 3;

        for (BlockPos pos : BlockPos.betweenClosed(
                hitPos.offset(-searchRadius, -1, -searchRadius),
                hitPos.offset(searchRadius, searchRadius, searchRadius))) {
            BlockPos immutable = pos.immutable();
            if (immutable.equals(hitPos) || targetSet.contains(immutable)) {
                continue;
            }

            BlockState state = this.level().getBlockState(immutable);
            if (state.isAir() || !state.getFluidState().isEmpty() || state.canBeReplaced() || state.hasBlockEntity()) {
                continue;
            }
            if (!Block.isShapeFullBlock(state.getCollisionShape(this.level(), immutable))) {
                continue;
            }
            if (!canIronLevelBreak(immutable, state, owner)) {
                continue;
            }

            candidates.add(immutable);
        }

        if (candidates.isEmpty()) {
            return false;
        }

        candidates.sort(Comparator
                .comparingDouble((BlockPos p) -> p.distSqr(hitPos) + (p.getY() < hitPos.getY() ? 4.0D : 0.0D)));

        int bridgeCount = Math.min(targetPositions.size(), candidates.size());

        // drag blocks to the position thing
        for (int i = 0; i < bridgeCount; i++) {
            BlockPos sourcePos = candidates.get(i);
            BlockPos targetPos = targetPositions.get(i);
            BlockState sourceState = this.level().getBlockState(sourcePos);

            if (this.level() instanceof ServerLevel) {
                Vec3 srcCenter = Vec3.atCenterOf(sourcePos);
                sendParticlesIfPossible(this, this.level(),
                        new BlockParticleOption(ParticleTypes.BLOCK, sourceState),
                        srcCenter.x, srcCenter.y, srcCenter.z,
                        6, 0.2D, 0.2D, 0.2D, 0.15D);
            }

            this.level().setBlock(sourcePos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);

            ReturningObjectEntity ret = new ReturningObjectEntity(
                    ModEntities.RETURNING_OBJECT,
                    this.level(),
                    targetPos,
                    targetPos,
                    targetPos
            );
            ret.setPos(sourcePos.getX() + 0.5D, sourcePos.getY() + 0.5D, sourcePos.getZ() + 0.5D);
            ret.setState(sourceState);
            ret.setLifetime(i * 2);

            this.level().addFreshEntity(ret);
        }

        this.level().gameEvent(this, GameEvent.BLOCK_CHANGE, hitPos);
        return true;
    }

    // reconstructing throw end

    // nerve strike start

    public static boolean applyNerveStrikeHit(Entity hitTarget, @Nullable Entity owner, boolean transferStrike) {
        if (transferStrike) {
            boolean appliedAny = false;
            for (LivingEntity nearby : findTransferTargets(hitTarget, owner)) {
                if (tryApplyNerveStrike(nearby)) {
                    appliedAny = true;
                }
            }
            return appliedAny;
        }
        return hitTarget instanceof LivingEntity living && tryApplyNerveStrike(living);
    }

    private static boolean tryApplyNerveStrike(LivingEntity target) {
        if (!target.isAlive() || !(target instanceof SpinUser user)) {
            return false;
        }
        if (user.roundabout$getNerveStrikeTicks() > 0 || user.roundabout$getNerveStrikeCooldownTicks() > 0) {
            return false;
        }
        user.roundabout$setNerveStrikeTicks(NERVE_STRIKE_DURATION_TICKS);
        user.roundabout$setNerveStrikeCooldownTicks(NERVE_STRIKE_COOLDOWN_TICKS);
        return true;
    }

    // nerve strike end

    // transfer strike start

    public static List<LivingEntity> findTransferTargets(Entity hitTarget, @Nullable Entity owner) {
        AABB area = hitTarget.getBoundingBox().inflate(TRANSFER_STRIKE_RADIUS);
        return hitTarget.level().getEntitiesOfClass(LivingEntity.class, area, entity ->
                entity != hitTarget
                        && entity.isAlive()
                        && !entity.isSpectator()
                        && (owner == null || !owner.getUUID().equals(entity.getUUID()))
                        && !PowerTypes.isInADifferentExistence(hitTarget, entity));
    }

    // transfer strike end

    // golden ratio start

    public void setGoldenRatio(boolean goldenRatio) {
        this.goldenRatio = goldenRatio;
    }

    // golden ratio end

    // for earth impact start

    public boolean hasCobweb() {
        return this.entityData.get(DATA_HAS_COBWEB);
    }

    public void setHasCobweb(boolean hasCobweb) {
        this.entityData.set(DATA_HAS_COBWEB, hasCobweb);
    }

    // WHY DON'T YOU HAVE A STONE CHECK MOJANG
    private static boolean isRockBlock(BlockState state) {
        return state.is(BlockTags.BASE_STONE_OVERWORLD)
                || state.is(BlockTags.BASE_STONE_NETHER)
                || state.is(BlockTags.STONE_BRICKS)
                || state.is(BlockTags.TERRACOTTA)
                || state.is(Blocks.COBBLESTONE)
                || state.is(Blocks.MOSSY_COBBLESTONE)
                || state.is(Blocks.COBBLED_DEEPSLATE)
                || state.is(Blocks.SANDSTONE)
                || state.is(Blocks.RED_SANDSTONE)
                || state.is(Blocks.END_STONE)
                || state.is(Blocks.SMOOTH_BASALT)
                || state.is(Blocks.CALCITE)
                || state.is(Blocks.DRIPSTONE_BLOCK)
                || state.is(Blocks.POINTED_DRIPSTONE);
    }

    public boolean isEarthCarving() {
        return this.entityData.get(DATA_EARTH_CARVING);
    }

    private boolean handleEarthImpactBlock(BlockHitResult hitResult) {
        BlockPos hitPos = hitResult.getBlockPos();
        BlockState hitState = this.level().getBlockState(hitPos);

        if (isRockBlock(hitState) && !this.earthImpactRockUsed) {
            startEarthCarving(hitResult);
            return true;
        }

        if (!this.level().isClientSide && (hitState.is(BlockTags.DIRT) || hitState.is(BlockTags.SAND))) {
            Vec3 outNormal = Vec3.atLowerCornerOf(hitResult.getDirection().getNormal());
            Vec3 spawnOrigin = hitResult.getLocation().add(outNormal.scale(0.3D));
            spawnVisionCloud(spawnOrigin, hitState, false);
        }
        return false;
    }

    private void startEarthCarving(BlockHitResult hitResult) {
        BlockPos hitPos = hitResult.getBlockPos().immutable();
        Direction hitFace = hitResult.getDirection();

        this.earthImpactRockUsed = true;
        this.anchoredBlockPos = hitPos;
        this.entityData.set(DATA_ANCHORED_FACE, hitFace);
        this.entityData.set(DATA_EARTH_CARVING, true);
        this.setDeltaMovement(Vec3.ZERO);
        this.setNoGravity(true);
        this.setNoPhysics(false);
        this.inGround = false;
        this.wallChargeTicks = 0;
        this.lastBreakStage = -1;

        Vec3 hitLoc = hitResult.getLocation();
        Vec3 normalOffset = Vec3.atLowerCornerOf(hitFace.getNormal()).scale(0.05D);
        this.setPos(hitLoc.x + normalOffset.x, hitLoc.y + normalOffset.y, hitLoc.z + normalOffset.z);

        this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.4F, 0.85F);
        if (!this.level().isClientSide) {
            this.level().gameEvent(this, GameEvent.HIT_GROUND, this.blockPosition());
        }
    }

    private void tickEarthCarving() {
        Entity owner = this.getOwner();
        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();
        this.tickCount++;
        this.setNoGravity(true);
        this.setDeltaMovement(Vec3.ZERO);

        if (!this.level().isClientSide) {
            if (this.anchoredBlockPos == null || owner == null || !owner.isAlive() || this.distanceToSqr(owner) > 4096.0D) {
                finishWallCarving();
                return;
            }
            BlockState state = this.level().getBlockState(this.anchoredBlockPos);
            processWallShotgun(this.anchoredBlockPos, state, getAnchoredFace(), owner);
        }
    }

    private void finishWallCarving() {
        if (isTechnicianMode()) {
            retractTechnicianBall();
            return;
        }
        this.entityData.set(DATA_EARTH_CARVING, false);
        clearBreakProgress();
        this.anchoredBlockPos = null;
        this.wallChargeTicks = 0;
        if (getFlightThrowType() == SpinGeneralPowers.THROW_BOOMERANG) {
            this.boomerangWallReset = true;
            this.setBoomerangPhase((byte) 2);
        }
        this.dealtDamage = true;
        this.setNoPhysics(true);
        this.setNoGravity(true);
        this.inGround = false;
    }

    private void tickEarthImpactPassThrough() {
        Vec3 prevPos = new Vec3(this.xo, this.yo, this.zo);
        Vec3 currPos = this.position();

        BlockHitResult waterHit = this.level().clip(new ClipContext(
                prevPos, currPos, ClipContext.Block.OUTLINE, ClipContext.Fluid.ANY, this
        ));
        boolean enteredWater = false;
        Vec3 vaporPos = currPos;
        if (waterHit.getType() == HitResult.Type.BLOCK
                && this.level().getFluidState(waterHit.getBlockPos()).is(FluidTags.WATER)) {
            enteredWater = !this.wasInWater;
            vaporPos = waterHit.getLocation();
            this.wasInWater = true;
        } else {
            boolean inWaterNow = this.isInWater() || this.level().getFluidState(this.blockPosition()).is(FluidTags.WATER);
            if (inWaterNow && !this.wasInWater) {
                enteredWater = true;
            }
            this.wasInWater = inWaterNow;
        }
        if (enteredWater) {
            spawnVisionCloud(vaporPos, Blocks.WATER.defaultBlockState(), true);
        }

        if (!this.hasCobweb() && this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            AABB sweep = prevPos.distanceToSqr(currPos) > 64.0D
                    ? this.getBoundingBox().inflate(0.2D)
                    : this.getBoundingBox().expandTowards(this.xo - this.getX(), this.yo - this.getY(), this.zo - this.getZ()).inflate(0.1D);
            Entity owner = this.getOwner();

            for (BlockPos pos : BlockPos.betweenClosed(
                    Mth.floor(sweep.minX), Mth.floor(sweep.minY), Mth.floor(sweep.minZ),
                    Mth.floor(sweep.maxX), Mth.floor(sweep.maxY), Mth.floor(sweep.maxZ))) {
                BlockState state = this.level().getBlockState(pos);
                if (!state.is(Blocks.COBWEB)) {
                    continue;
                }
                BlockPos immutable = pos.immutable();
                if (owner instanceof Player player
                        && !MainUtil.canPlaceOnClaim(player, new BlockHitResult(Vec3.atCenterOf(immutable), Direction.UP, immutable, false))) {
                    continue;
                }
                this.level().setBlock(immutable, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                this.level().gameEvent(this, GameEvent.BLOCK_DESTROY, immutable);
                this.setHasCobweb(true);
                this.level().playSound(null, immutable, SoundEvents.WOOL_BREAK, SoundSource.BLOCKS, 1.0F, 0.9F);
                if (this.level() instanceof ServerLevel) {
                    sendParticlesIfPossible(this, this.level(),
                            new BlockParticleOption(ParticleTypes.BLOCK, state),
                            immutable.getX() + 0.5D, immutable.getY() + 0.5D, immutable.getZ() + 0.5D,
                            10, 0.25D, 0.25D, 0.25D, 0.08D);
                }
                break;
            }
        }
    }

    private void spawnVisionCloud(Vec3 pos, BlockState state, boolean isWater) {
        int hexColor = state.is(BlockTags.SAND)
                ? (state.is(Blocks.RED_SAND) ? 0xBF6636 : 0xDBCC8F)
                : 0x8C6942;
        ParticleOptions cloudParticle = isWater
                ? ParticleTypes.CAMPFIRE_COSY_SMOKE
                : ColorParticleOptions.fromPackedColor(ModParticles.PURPLE_HAZE_SMOKE, hexColor);

        if (this.level() instanceof ServerLevel) {
            if (isWater) {
                sendParticlesIfPossible(this, this.level(), ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        pos.x, pos.y + 0.6D, pos.z,
                        22, 1.1D, 0.8D, 1.1D, 0.01D);
                sendParticlesIfPossible(this, this.level(), ParticleTypes.SPLASH,
                        pos.x, pos.y + 0.2D, pos.z,
                        18, 0.9D, 0.3D, 0.9D, 0.15D);
            } else {
                sendParticlesIfPossible(this, this.level(), cloudParticle,
                        pos.x, pos.y + 0.9D, pos.z,
                        35, 1.3D, 0.9D, 1.3D, 0.02D);
                sendParticlesIfPossible(this, this.level(), new BlockParticleOption(ParticleTypes.BLOCK, state),
                        pos.x, pos.y + 0.2D, pos.z,
                        20, 0.8D, 0.3D, 0.8D, 0.18D);
            }
        }

        if (isWater) {
            this.level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.9F, 1.1F);
            this.level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.GENERIC_SPLASH, SoundSource.PLAYERS, 0.8F, 1.2F);
        } else {
            this.level().playSound(null, pos.x, pos.y, pos.z, state.getSoundType().getBreakSound(), SoundSource.BLOCKS, 1.2F, 0.75F);
        }

        double cloudY = pos.y + (isWater ? 0.5D : 1.0D);
        // this is basically the thing that lingering potions and stuff use
        AreaEffectCloud cloud = new AreaEffectCloud(this.level(), pos.x, cloudY, pos.z) {
            @Override
            public void tick() {
                super.tick();
                if (this.level().isClientSide || this.isRemoved()) {
                    return;
                }

                float currentRadius;
                if (this.tickCount < 8) {
                    currentRadius = Mth.lerp(this.tickCount / 8.0F, 1.0F, EARTH_CLOUD_RADIUS);
                } else if (this.tickCount > EARTH_CLOUD_DURATION - 25) {
                    float fade = (EARTH_CLOUD_DURATION - this.tickCount) / 25.0F;
                    currentRadius = Math.max(0.5F, EARTH_CLOUD_RADIUS * fade);
                } else {
                    currentRadius = EARTH_CLOUD_RADIUS;
                }

                spawnCloudSphereParticles(this, cloudParticle, currentRadius);

                if (this.tickCount % 5 == 0) {
                    applyCloudEffects(this, currentRadius, isWater);
                }
            }
        };

        if (this.getOwner() instanceof LivingEntity livingOwner) {
            cloud.setOwner(livingOwner);
        }
        cloud.setRadius(0.0F);
        cloud.setDuration(EARTH_CLOUD_DURATION);
        cloud.setWaitTime(0);
        cloud.setRadiusOnUse(0.0F);
        cloud.setDurationOnUse(0);
        cloud.setRadiusPerTick(0.0F);
        this.level().addFreshEntity(cloud);
    }

    // stolen from purple haze cloud
    private static void spawnCloudSphereParticles(AreaEffectCloud cloud, ParticleOptions options, float range) {
        if (!(cloud.level() instanceof ServerLevel)) {
            return;
        }

        RandomSource random = cloud.level().getRandom();
        double cx = cloud.getX();
        double cy = cloud.getY();
        double cz = cloud.getZ();
        double radius = Math.max(range * 0.95D, 0.5D);

        // interior
        int interiorTarget = 20;
        int maxAttempts = interiorTarget * 3;
        int spawned = 0;
        int attempts = 0;
        while (spawned < interiorTarget && attempts < maxAttempts) {
            attempts++;
            double dx = (random.nextDouble() * 2.0D - 1.0D) * radius;
            double dy = (random.nextDouble() * 2.0D - 1.0D) * radius;
            double dz = (random.nextDouble() * 2.0D - 1.0D) * radius;
            if (dx * dx + dy * dy + dz * dz > radius * radius) {
                continue;
            }
            sendParticlesIfPossible(cloud, cloud.level(), options,
                    cx + dx, cy + dy, cz + dz,
                    1, 0.0D, 0.0D, 0.0D, 0.01D);
            spawned++;
        }

        // exterior shell
        int borderCount = (int) (12 + range * 4);
        for (int i = 0; i < borderCount; i++) {
            double y = random.nextDouble() * 2.0D - 1.0D;
            double theta = random.nextDouble() * Math.PI * 2.0D;
            double ring = Math.sqrt(1.0D - y * y);
            double r = radius * (0.9D + random.nextDouble() * 0.1D);

            double dx = Math.cos(theta) * ring * r;
            double dy = y * r;
            double dz = Math.sin(theta) * ring * r;

            sendParticlesIfPossible(cloud, cloud.level(), options,
                    cx + dx, cy + dy, cz + dz,
                    1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    private static void applyCloudEffects(AreaEffectCloud cloud, float range, boolean isWater) {
        double r = range * 0.95D;
        double r2 = r * r;
        AABB box = new AABB(cloud.position(), cloud.position()).inflate(range);

        for (LivingEntity living : cloud.level().getEntitiesOfClass(LivingEntity.class, box)) {
            if (!living.isAlive() || living.isSpectator()) {
                continue;
            }
            double dx = living.getX() - cloud.getX();
            double dy = (living.getY() + living.getBbHeight() * 0.5D) - cloud.getY();
            double dz = living.getZ() - cloud.getZ();
            if (dx * dx + dy * dy + dz * dz > r2) {
                continue;
            }
            if (PowerTypes.isInADifferentExistence(cloud, living)) {
                continue;
            }

            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false, true));
            // TODO: see if i can make this true invis like metallica or achtung baby
            living.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 30, 0, false, false, false));

            if (!isWater && living instanceof Mob mob) {
                ((IMob) mob).roundabout$setConfusionTicks(5);
            }
        }
    }

    private void applyCobwebNet(LivingEntity target) {
        this.setHasCobweb(false);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, COBWEB_SLOW_TICKS, COBWEB_SLOW_AMPLIFIER));
        Vec3 v = target.getDeltaMovement();
        target.setDeltaMovement(v.x * 0.2D, Math.min(v.y, 0.05D), v.z * 0.2D);
        target.hurtMarked = true;

        this.level().playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.WOOL_BREAK, SoundSource.PLAYERS, 1.2F, 0.8F);
        if (this.level() instanceof ServerLevel) {
            sendParticlesIfPossible(this, this.level(),
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBWEB.defaultBlockState()),
                    target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(),
                    18, target.getBbWidth() * 0.4D, target.getBbHeight() * 0.35D, target.getBbWidth() * 0.4D, 0.08D);
        }
    }

    // for earth impact end

    // for scan shot start

    private void enterScanPause(@Nullable Entity owner) {
        boolean instantRedirect = this.isBallBreakerEnabled();
        LivingEntity target = findNearestScanTarget(owner);

        if (instantRedirect && target == null) {
            cancelPreSpawnedBallBreaker(false);
            return;
        }

        Vec3 fallbackVel = this.getDeltaMovement();
        if (!instantRedirect) {
            this.setScanPhase(SCAN_PAUSED);
            this.setScanPiloted(false);
            this.scanPauseTicks = 0;
            this.setDeltaMovement(Vec3.ZERO);
            this.setNoGravity(true);
            this.inGround = false;
        }

        if (target != null) {
            Vec3 targetCenter = target.getBoundingBox().getCenter();
            Vec3 toTarget = targetCenter.subtract(this.position());
            this.scanTargetDist = Math.max(1.0D, toTarget.length());
            this.scanAimDir = toTarget.normalize();
            if (this.level() instanceof ServerLevel) {
                sendParticlesIfPossible(this, this.level(), SCAN_LOCK_PARTICLE,
                        targetCenter.x, targetCenter.y, targetCenter.z,
                        16, 0.35D, 0.45D, 0.35D, 0.05D);
            }
            this.entityData.set(DATA_SCAN_TARGET_ID, target.getId());
        } else {
            this.scanAimDir = fallbackVel.lengthSqr() > 1.0E-5D
                    ? fallbackVel.normalize()
                    : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
            this.scanTargetDist = 10.0D;
            this.entityData.set(DATA_SCAN_TARGET_ID, -1);
        }

        if (instantRedirect) {
            this.wasRedirected = true;
            BallBreakerEntity ballBreaker;
            if (this.preSpawnedBallBreakerId != null && this.level() instanceof ServerLevel serverLevel
                    && serverLevel.getEntity(this.preSpawnedBallBreakerId) instanceof BallBreakerEntity existing) {
                ballBreaker = existing;
                ballBreaker.setPos(this.getX(), this.getY(), this.getZ());
            } else {
                ballBreaker = new BallBreakerEntity(ModEntities.BALL_BREAKER, this.level());
                ballBreaker.setDyeColor(this.getColor());
                ballBreaker.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                orientBallBreaker(ballBreaker, this.scanAimDir, true);
                this.level().addFreshEntity(ballBreaker);
            }
            orientBallBreaker(ballBreaker, this.scanAimDir, false);
            ballBreaker.triggerPunt();
            this.preSpawnedBallBreakerId = null;

            launchFromScan(this.scanAimDir);
            return;
        }

        if (owner instanceof Player player
                && ((IFatePlayer) player).rdbt$getFatePowers() instanceof HallowedFate fate
                && fate.isScanning()) {
            enterPilotMode();
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.tryStartBallPilotServer();
            }
            return;
        }

        spawnScanAimLine(this.scanAimDir, this.scanTargetDist);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1.0F, 1.35F);
    }

    public void enterPilotMode() {
        this.setScanPhase(SCAN_PAUSED);
        this.setScanPiloted(true);
        this.scanPauseTicks = 0;
        this.setDeltaMovement(Vec3.ZERO);
        this.setNoGravity(true);
        this.inGround = false;
        this.entityData.set(DATA_SCAN_TARGET_ID, -1);
        alignRotationForPilotOnce();
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.9F, 1.15F);
    }

    public void alignRotationForPilotOnce() {
        if (this.pilotRotAligned) {
            return;
        }
        // updateProjectileRotation uses atan2(x, z) / atan2(y, horiz), opposite of Camera/getLookAngle
        this.setYRot(-this.getYRot());
        this.setXRot(Mth.clamp(-this.getXRot(), -90.0F, 90.0F));
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
        this.pilotRotAligned = true;
    }

    public void resetPilotAlignment() {
        this.pilotRotAligned = false;
    }

    private void tickScanPaused(@Nullable Entity owner) {
        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
        this.tickCount++;
        this.setNoGravity(true);
        this.setDeltaMovement(Vec3.ZERO);
        this.scanPauseTicks++;

        if (this.level().isClientSide) {
            if (isScanPiloted() && !this.clientPilotReleased
                    && owner instanceof Player player && player.isLocalPlayer()
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.attachPilotCameraClient(this);
            }
            return;
        }

        if (owner == null || !owner.isAlive()) {
            this.setScanPiloted(false);
            this.setScanPhase(SCAN_LAUNCHED);
            this.dealtDamage = true;
            this.pilotRotAligned = false;
            if (owner instanceof Player player
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.clearPilotedBall(this);
            }
            return;
        }

        if (isScanPiloted()) {
            boolean stillScanning = owner instanceof Player player
                    && ((IFatePlayer) player).rdbt$getFatePowers() instanceof HallowedFate fate
                    && fate.isScanning();
            if (!stillScanning || this.scanPauseTicks >= SCAN_MAX_PILOT_TICKS) {
                launchFromScan(this.getLookAngle());
                return;
            }
            if (this.scanPauseTicks % 4 == 0 && this.level() instanceof ServerLevel serverLevel) {
                for (ServerPlayer viewer : serverLevel.players()) {
                    if (!owner.getUUID().equals(viewer.getUUID())
                            && !PowerTypes.isInADifferentExistence(this, viewer)) {
                        serverLevel.sendParticles(viewer, SCAN_LOCK_PARTICLE, false,
                                this.getX(), this.getY(), this.getZ(),
                                2, 0.12D, 0.12D, 0.12D, 0.01D);
                    }
                }
            }
        } else {
            LivingEntity target = getValidScanTarget();
            if (target != null) {
                Vec3 targetCenter = target.getBoundingBox().getCenter();
                Vec3 toTarget = targetCenter.subtract(this.position());
                if (toTarget.lengthSqr() > 1.0E-4D) {
                    this.scanTargetDist = Math.max(1.0D, toTarget.length());
                    this.scanAimDir = toTarget.normalize();
                }
                if (this.scanPauseTicks % 4 == 0) {
                    sendParticlesIfPossible(this, this.level(), SCAN_LOCK_PARTICLE,
                            targetCenter.x, targetCenter.y, targetCenter.z,
                            6, 0.25D, 0.35D, 0.25D, 0.02D);
                }
            } else if (this.entityData.get(DATA_SCAN_TARGET_ID) != -1) {
                this.entityData.set(DATA_SCAN_TARGET_ID, -1);
            }
            if (this.scanPauseTicks % 4 == 0) {
                spawnScanAimLine(this.scanAimDir, this.scanTargetDist);
            }
            if (this.scanPauseTicks >= SCAN_PAUSE_TICKS) {
                launchFromScan(this.scanAimDir);
            }
        }
    }

    public void launchFromPilot(Vec3 lookDir) {
        this.entityData.set(DATA_SCAN_TARGET_ID, -1);
        if (getScanPhase() == SCAN_PAUSED && isScanPiloted()) {
            launchFromScan(lookDir);
        }
    }

    private void launchFromScan(Vec3 dir) {
        Vec3 launchDir = dir.lengthSqr() > 1.0E-6D
                ? dir.normalize()
                : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
        this.setScanPiloted(false);
        this.setScanPhase(SCAN_LAUNCHED);
        this.pilotRotAligned = false;
        this.scanFlightTicks = 0;
        this.dealtDamage = false;
        this.inGround = false;
        this.setNoPhysics(false);
        this.setNoGravity(true);
        this.setDeltaMovement(launchDir.scale(SCAN_LAUNCH_SPEED));
        this.hasImpulse = true;
        updateProjectileRotation(this, launchDir);

        if (this.getOwner() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.clearPilotedBall(this);
        }

        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                ModSounds.HARPOON_CRIT_EVENT, SoundSource.PLAYERS, 1.0F, 1.25F);
        if (this.level() instanceof ServerLevel) {
            sendParticlesIfPossible(this, this.level(), ModParticles.GOLDEN_SPIRAL,
                    this.getX(), this.getY(), this.getZ(),
                    8, 0.15D, 0.15D, 0.15D, 0.08D);
        }
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int lerpSteps, boolean teleport) {
        if (this.level().isClientSide
                && this.getOwner() instanceof Player owner
                && owner.isLocalPlayer()
                && ((IPowersPlayer) owner).rdbt$getPowers() instanceof SpinGeneralPowers spin
                && spin.isPilotingBall(this)) {
            super.lerpTo(x, y, z, this.getYRot(), this.getXRot(), lerpSteps, teleport);
            return;
        }
        super.lerpTo(x, y, z, yRot, xRot, lerpSteps, teleport);
    }

    @Nullable
    private LivingEntity findNearestScanTarget(@Nullable Entity owner) {
        return findNearestScanTarget(this.position(), owner);
    }

    @Nullable
    private LivingEntity findNearestScanTarget(Vec3 from, @Nullable Entity owner) {
        AABB searchBox = new AABB(from, from).inflate(SCAN_HOMING_RANGE);
        return this.level().getEntitiesOfClass(LivingEntity.class, searchBox, entity -> {
                    if (!entity.isAlive() || entity.isSpectator() || entity instanceof StandEntity) {
                        return false;
                    }
                    if (owner != null && owner.getUUID().equals(entity.getUUID())) {
                        return false;
                    }
                    if (PowerTypes.isInADifferentExistence(this, entity)) {
                        return false;
                    }
                    BlockHitResult wallCheck = this.level().clip(new ClipContext(
                            from, entity.getEyePosition(),
                            ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                    return wallCheck.getType() == HitResult.Type.MISS;
                }).stream()
                .min(Comparator.comparingDouble(entity -> entity.distanceToSqr(from)))
                .orElse(null);
    }

    private void spawnScanAimLine(Vec3 dir, double distance) {
        if (!(this.level() instanceof ServerLevel) || dir.lengthSqr() <= 1.0E-6D) {
            return;
        }
        double clamped = Math.min(distance, SCAN_HOMING_RANGE);
        for (double d = 0.8D; d <= clamped; d += 1.2D) {
            Vec3 p = this.position().add(dir.scale(d));
            sendParticlesIfPossible(this, this.level(), SCAN_LOCK_PARTICLE,
                    p.x, p.y, p.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    @Nullable
    public static SteelBallEntity findPilotableScanBall(Player player) {
        AABB area = player.getBoundingBox().inflate(64.0D);
        return player.level().getEntitiesOfClass(SteelBallEntity.class, area, ball ->
                        ball.isAlive()
                                && ball.ownedBy(player)
                                && ball.isScanShotEnabled()
                                && !ball.isTechnicianMode()
                                && !ball.isEarthCarving()
                                && !ball.hasDealtDamage()
                                && !ball.isNoPhysics()
                                && ball.getScanPhase() != SCAN_LAUNCHED
                ).stream()
                .min(Comparator.comparingDouble(ball -> ball.distanceToSqr(player)))
                .orElse(null);
    }

    @Nullable
    private LivingEntity getValidScanTarget() {
        int id = this.entityData.get(DATA_SCAN_TARGET_ID);
        if (id == -1) {
            return null;
        }
        Entity ent = this.level().getEntity(id);
        if (ent instanceof LivingEntity target
                && target.isAlive()
                && !target.isSpectator()
                && !PowerTypes.isInADifferentExistence(this, target)) {
            return target;
        }
        return null;
    }

    private void tickScanLaunched() {
        if (this.inGround) {
            return;
        }
        LivingEntity target = getValidScanTarget();
        if (target == null) {
            return;
        }
        Vec3 toTarget = target.getBoundingBox().getCenter().subtract(this.position());
        if (toTarget.lengthSqr() <= 1.0E-4D) {
            return;
        }
        Vec3 dir = toTarget.normalize();
        this.setDeltaMovement(dir.scale(SCAN_LAUNCH_SPEED));
        this.hasImpulse = true;
        updateProjectileRotation(this, dir);
    }

    // for scan shot end

    // for ball breaker start
    // basically a lot of prediction code to try to summon ball breaker early

    @Nullable
    private Vec3 predictScanTriggerPos() {
        int steps = SCAN_TRIGGER_TICKS - this.tickCount;
        if (steps <= 0) {
            return null;
        }

        Vec3 pos = this.position();
        if (getFlightThrowType() == SpinGeneralPowers.THROW_SPIRAL) {
            Vec3 forward = this.spiralInitialized
                    ? this.spiralForward
                    : (this.getDeltaMovement().lengthSqr() > 1.0E-5D
                    ? this.getDeltaMovement().normalize()
                    : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize());
            Vec3 worldUp = Math.abs(forward.y) > 0.98D ? new Vec3(1.0D, 0.0D, 0.0D) : new Vec3(0.0D, 1.0D, 0.0D);
            Vec3 right = this.spiralInitialized ? this.spiralRight : forward.cross(worldUp).normalize();
            Vec3 up = this.spiralInitialized ? this.spiralUp : right.cross(forward).normalize();
            Vec3 origin = this.spiralInitialized ? this.spiralOrigin : pos;
            double dist = this.spiralDistance;
            double angle = this.spiralAngle;

            for (int i = 0; i < steps; i++) {
                int simTick = this.tickCount + i;
                dist += 0.85D;
                angle += 0.65D;
                double radius = Math.min(1.35D, simTick * 0.14D);
                Vec3 radial = right.scale(Math.cos(angle) * radius).add(up.scale(Math.sin(angle) * radius));
                Vec3 nextPos = origin.add(forward.scale(dist)).add(radial);
                BlockHitResult hit = this.level().clip(new ClipContext(
                        pos, nextPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                if (hit.getType() == HitResult.Type.BLOCK) {
                    return null;
                }
                pos = nextPos;
            }
            return pos;
        }

        Vec3 vel = this.getDeltaMovement();
        for (int i = 0; i < steps; i++) {
            vel = vel.add(0.0D, 0.05D, 0.0D);
            Vec3 nextPos = pos.add(vel);
            BlockHitResult hit = this.level().clip(new ClipContext(
                    pos, nextPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (hit.getType() == HitResult.Type.BLOCK) {
                return null;
            }
            pos = nextPos;
            vel = vel.scale(0.99D).add(0.0D, -0.05D, 0.0D);
        }
        return pos;
    }

    private void tryPreSpawnBallBreaker(@Nullable Entity owner) {
        this.preSpawnTried = true;
        Vec3 predictedPos = predictScanTriggerPos();
        if (predictedPos == null) {
            return;
        }
        LivingEntity target = findNearestScanTarget(predictedPos, owner);
        if (target == null) {
            return;
        }

        Vec3 aimDir = target.getBoundingBox().getCenter().subtract(predictedPos).normalize();
        BallBreakerEntity ballBreaker = new BallBreakerEntity(ModEntities.BALL_BREAKER, this.level());
        ballBreaker.setDyeColor(this.getColor());
        ballBreaker.setAnimation(BallBreakerEntity.PUNT_HOLD);
        ballBreaker.moveTo(predictedPos.x, predictedPos.y, predictedPos.z, 0.0F, 0.0F);
        orientBallBreaker(ballBreaker, aimDir, true);

        this.level().addFreshEntity(ballBreaker);
        this.preSpawnedBallBreakerId = ballBreaker.getUUID();
    }

    private void updatePreSpawnedBallBreaker(@Nullable Entity owner) {
        if (this.preSpawnedBallBreakerId == null || !(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (this.dealtDamage || this.isNoPhysics() || this.inGround) {
            cancelPreSpawnedBallBreaker(false);
            return;
        }
        if (!(serverLevel.getEntity(this.preSpawnedBallBreakerId) instanceof BallBreakerEntity ballBreaker)) {
            this.preSpawnedBallBreakerId = null;
            return;
        }
        LivingEntity target = findNearestScanTarget(ballBreaker.position(), owner);
        if (target != null) {
            Vec3 aimDir = target.getBoundingBox().getCenter().subtract(ballBreaker.position()).normalize();
            orientBallBreaker(ballBreaker, aimDir, false);
        }
    }

    private void cancelPreSpawnedBallBreaker(boolean discardNow) {
        if (this.preSpawnedBallBreakerId == null || !(this.level() instanceof ServerLevel serverLevel)) {
            this.preSpawnedBallBreakerId = null;
            return;
        }
        if (serverLevel.getEntity(this.preSpawnedBallBreakerId) instanceof BallBreakerEntity ballBreaker) {
            if (discardNow) {
                ballBreaker.discard();
            } else {
                ballBreaker.forceDespawn(true);
            }
        }
        this.preSpawnedBallBreakerId = null;
    }

    private static void orientBallBreaker(BallBreakerEntity bb, Vec3 aimDir, boolean snapPrev) {
        if (aimDir.lengthSqr() <= 1.0E-6D) {
            return;
        }
        Vec3 norm = aimDir.normalize();
        float yaw = (float) (Mth.atan2(-norm.x, norm.z) * (180.0D / Math.PI));
        double horiz = Math.sqrt(norm.x * norm.x + norm.z * norm.z);
        float pitch = (float) (-Mth.atan2(norm.y, horiz) * (180.0D / Math.PI));
        bb.setYRot(yaw);
        bb.setXRot(pitch);
        bb.setYBodyRot(yaw);
        bb.setYHeadRot(yaw);
        if (snapPrev) {
            bb.yRotO = yaw;
            bb.xRotO = pitch;
            bb.yBodyRotO = yaw;
            bb.yHeadRotO = yaw;
        }
    }

    // ball breaker end

    @Override
    protected ItemStack getPickupItem() {
        return this.steelBallItem.isEmpty() ? ItemStack.EMPTY : this.steelBallItem.copy();
    }

    @Override
    protected boolean tryPickup(Player player) {
        if (isTechnicianMode()) {
            return isRetracting() && this.ownedBy(player) && player.getInventory().add(this.getPickupItem());
        }
        return super.tryPickup(player) || (this.isNoPhysics() && this.ownedBy(player) && player.getInventory().add(this.getPickupItem()));
    }

    @Override
    public void playerTouch(Player player) {
        if (isTechnicianMode()) {
            if (isRetracting() && this.ownedBy(player) && !this.level().isClientSide) {
                if (player.getInventory().add(this.getPickupItem())) {
                    this.discard();
                }
            }
            return;
        }
        if (isEarthCarving()) {
            return;
        }
        if (this.ownedBy(player) || this.getOwner() == null) {
            super.playerTouch(player);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SteelBall", 10)) {
            this.setItem(ItemStack.of(tag.getCompound("SteelBall")));
        }
        this.dealtDamage = tag.getBoolean("DealtDamage");
        this.bounceCount = tag.getInt("BounceCount");
        this.setThrowType(tag.getByte("ThrowType"));
        this.setThrowConfigMask(tag.getInt("ThrowConfig"));
        this.billiardPowerStacks = tag.getInt("BilliardPowerStacks");
        this.setHasCobweb(tag.getBoolean("HasCobweb"));
        this.earthImpactRockUsed = tag.getBoolean("EarthImpactRockUsed");
        this.wasInWater = tag.getBoolean("WasInWater");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (!this.steelBallItem.isEmpty()) {
            tag.put("SteelBall", this.steelBallItem.save(new CompoundTag()));
        }
        tag.putBoolean("DealtDamage", this.dealtDamage);
        tag.putInt("BounceCount", this.bounceCount);
        tag.putByte("ThrowType", this.getThrowType());
        tag.putInt("ThrowConfig", this.getThrowConfigMask());
        tag.putInt("BilliardPowerStacks", this.billiardPowerStacks);
        tag.putBoolean("HasCobweb", this.hasCobweb());
        tag.putBoolean("EarthImpactRockUsed", this.earthImpactRockUsed);
        tag.putBoolean("WasInWater", this.wasInWater);
    }

    @Override
    public void tickDespawn() {
        if (this.pickup != Pickup.ALLOWED) {
            super.tickDespawn();
        }
    }

    public void setBoomerangPhase(byte phase) {
        this.boomerangPhase = phase;
        this.entityData.set(DATA_BOOMERANG_PHASE, phase);
    }

    public byte getBoomerangPhase() {
        return this.level().isClientSide ? this.entityData.get(DATA_BOOMERANG_PHASE) : this.boomerangPhase;
    }

    public boolean isBoomerangControllable() {
        return getFlightThrowType() == SpinGeneralPowers.THROW_BOOMERANG
                && !this.boomerangWallReset
                && !this.isNoPhysics()
                && getBoomerangPhase() == 0;
    }

    public void setThrowType(byte throwType) {
        this.entityData.set(DATA_THROW_TYPE, throwType);
    }

    public byte getThrowType() {
        return this.entityData.get(DATA_THROW_TYPE);
    }

    public void setThrowConfigMask(int mask) {
        this.entityData.set(DATA_THROW_CONFIG, mask);
    }

    public int getThrowConfigMask() {
        return this.entityData.get(DATA_THROW_CONFIG);
    }

    public boolean isBilliardShotEnabled() {
        return SpinThrowOptions.BILLIARD_SHOT.isEnabled(getThrowConfigMask());
    }
    public boolean isReconstructingThrowEnabled() {
        return SpinThrowOptions.RECONSTRUCTING_THROW.isEnabled(getThrowConfigMask());
    }
    public boolean isEarthImpactEnabled() {
        return SpinThrowOptions.EARTH_IMPACT.isEnabled(getThrowConfigMask());
    }
    public boolean isNerveStrikeEnabled() {
        return SpinThrowOptions.NERVE_STRIKE.isEnabled(getThrowConfigMask());
    }
    public boolean isTransferStrikeEnabled() {
        return SpinThrowOptions.TRANSFER_STRIKE.isEnabled(getThrowConfigMask());
    }
    public boolean isBallBreakerEnabled() {
        return SpinThrowOptions.BALL_BREAKER.isEnabled(getThrowConfigMask());
    }

    protected byte getFlightThrowType() {
        return this.getThrowType();
    }

    public boolean hasDealtDamage() {
        return this.dealtDamage;
    }

    protected void setDealtDamage(boolean dealtDamage) {
        this.dealtDamage = dealtDamage;
    }
    public byte getScanPhase() {
        return this.entityData.get(DATA_SCAN_PHASE);
    }
    public void setScanPhase(byte phase) {
        this.entityData.set(DATA_SCAN_PHASE, phase);
    }
    public boolean isScanPiloted() {
        return this.entityData.get(DATA_SCAN_PILOTED);
    }
    public void setScanPiloted(boolean piloted) {
        this.entityData.set(DATA_SCAN_PILOTED, piloted);
    }
    public boolean isScanShotEnabled() {
        return SpinThrowOptions.SCAN_SHOT.isEnabled(getThrowConfigMask());
    }
    public void markClientPilotReleased() {
        this.clientPilotReleased = true;
    }
    public boolean isClientPilotReleased() {
        return this.clientPilotReleased;
    }

    @Override
    protected float getWaterInertia() {
        return 0.99F;
    }

    @Override
    public boolean shouldRender(double x, double y, double z) {
        return true;
    }
}