package net.hydra.jojomod.entity.objects;

import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.ZipperSpaceBlock;
import net.hydra.jojomod.block.ZipperSpaceBlockEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.access.IStickyFingersDismemberment;
import net.hydra.jojomod.stand.powers.PowersStickyFingers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class ZipperEntity extends Entity {

    public static final int STATE_NEUTRAL = 0;
    public static final int STATE_HIDING = 1;
    public static final int STATE_TUNNEL = 2;
    public static final int STATE_CLOSING = 3;
    public static final int STATE_MINING = 4;
    public static final int STATE_STORAGE = 5;
    public static final int STATE_STORAGE_OPEN = 6;
    public static final int STATE_OPENING = 7;
    public static final int STATE_LATCH_ARMING = 8;
    public static final int STATE_LATCH_READY = 9;
    public static final int STATE_LATCH_RIDING = 10;
    public static final int STATE_LATCH_RETRACTING = 11;

    private static final int OPEN_ACTION_TUNNEL = 2;
    private static final int OPEN_ACTION_SWALLOW = 3;
    private static final int OPEN_ACTION_PASSAGE_EXIT = 4;

    public static final double OWNER_ZIPPER_RANGE = 64.0D;
    public static final int HIDE_TICKS = 160;
    public static final int TUNNEL_TICKS = 100;
    public static final int OPEN_ANIM_TICKS = 8;
    /** Zipper time before it retracts (20 ticks = 1 second) **/
    public static final int CLOSE_ANIM_TICKS = 20;
    public static final int REJOIN_TICKS = ZipperSpaceBlockEntity.RETURN_ANIMATION_TICKS + 2;
    public static final int LATCH_ARM_TICKS = 20;
    private static final int LATCH_READY_TICKS = 400;
    private static final int LATCH_RIDE_TICKS = 20; // Retained for short non-player rides.

    public static final int TUNNEL_DEPTH_WALL = 3;
    public static final int TUNNEL_DEPTH_FLOOR = 3;
    public static final int MAX_SWALLOWED = 3;
    private static final double LATCH_SURFACE_SPEED = 0.48D;
    private static final int MAX_WALL_SCAN = 32;
    private static final int MAX_OPENING_WALL_DEPTH = 3;
    private static final int DIRECT_PASSAGE_MAX_THICKNESS = 3;

    protected static final EntityDataAccessor<Integer> STATE = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> FACE = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> STATE_START = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> MINI = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Optional<UUID>> OWNER = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<BlockPos> ANCHOR = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.BLOCK_POS);
    protected static final EntityDataAccessor<Integer> BASE_Y = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> LATCH_RIDER = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> HOLLOW = SynchedEntityData.defineId(ZipperEntity.class,
            EntityDataSerializers.BOOLEAN);

    protected UUID ownerUUID = null;
    protected BlockPos anchor = BlockPos.ZERO;
    protected int baseY = 0;
    protected int stateTicks = 0;
    private int mineDelay = 0;
    private int biteTick = -1;
    private boolean vanishOnMine = false;
    private int pendingOpenAction = 0;
    private UUID pendingCapture = null;
    private boolean retainAfterClose = false;
    private boolean pairedPassageExit = false;
    private BlockPos pairedSourceAnchor = null;
    private Vec3 pendingReleaseExit = null;
    private Direction pendingReleaseFace = Direction.NORTH;
    private UUID pendingReleaseOwner = null;
    private int pendingReleaseTicks = 0;
    private Vec3 latchVelocity = Vec3.ZERO;
    private int latchRiderId = -1;
    private long surfaceTileMaskCacheTime = Long.MIN_VALUE;
    private int surfaceTileMaskCache;
    private boolean guillotineGroundAnimation = false;
    private int guillotineGroundMaxTicks = 160;
    private boolean latchRiderPreviousNoGravity;
    private boolean latchRiderPreviousNoPhysics;
    private boolean latchRiderGravitySaved;
    private int clientLatchRiderId = -1;
    private boolean clientLatchPreviousNoGravity;
    private boolean clientLatchPreviousNoPhysics;
    private Pose latchRiderPreviousPose = Pose.STANDING;
    private boolean latchRiderPreviousSwimming;
    private BlockPos latchTrailLastAnchor;
    private Direction latchTrailLastFace;
    private boolean latchTrailSegment;
    private Pose clientLatchPreviousPose = Pose.STANDING;
    private boolean clientLatchPreviousSwimming;
    private Direction latchSurfaceFace = Direction.UP;
    private final List<UUID> swallowed = new ArrayList<>();
    private final java.util.Map<UUID, StoredEntityState> swallowedStates = new java.util.HashMap<>();
    private float lastHealth = 0;
    private int lastFood = 0;
    private float lastSaturation = 0;
    private boolean savedMayfly;
    private boolean savedFlying;
    private float savedFlyingSpeed = 0.05F;
    private boolean savedAbilities;
    private MobEffectInstance savedSpeedEffect;
    private boolean savedWasSwimming;

    public ZipperEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static ZipperEntity create(Level level, LivingEntity owner, BlockPos anchor, Direction face, int baseY) {
        ZipperEntity zipper = new ZipperEntity(ModEntities.ZIPPER, level);
        zipper.setup(owner, anchor, face, baseY, false);
        return zipper;
    }

    public static ZipperEntity createMini(Level level, LivingEntity owner, BlockPos anchor, Direction face, int baseY) {
        ZipperEntity zipper = new ZipperEntity(ModEntities.ZIPPER, level);
        zipper.setup(owner, anchor, face, baseY, true);
        return zipper;
    }

    /** Opens a short-lived decorative zipper on a surface for Sticky Fingers' Guillotine. */
    public void startGuillotineGroundAnimation(int appearDelay) {
        guillotineGroundAnimation = true;
        guillotineGroundMaxTicks = Math.max(40, appearDelay + OPEN_ANIM_TICKS + 100);
        setState(STATE_OPENING);
        this.entityData.set(STATE_START, this.tickCount + Math.max(0, appearDelay));
    }

    public static ZipperEntity createLatch(Level level, LivingEntity owner, BlockPos anchor,
                                           Direction face, int baseY, Vec3 rideVelocity) {
        ZipperEntity zipper = create(level, owner, anchor, face, baseY);
        zipper.latchVelocity = rideVelocity;
        zipper.setState(STATE_LATCH_ARMING);
        return zipper;
    }

    private static ZipperEntity createPassageExit(Level level, LivingEntity owner, BlockPos anchor,
                                                  Direction face, int baseY, BlockPos sourceAnchor) {
        ZipperEntity zipper = create(level, owner, anchor, face, baseY);
        zipper.pairedPassageExit = true;
        zipper.pairedSourceAnchor = sourceAnchor;
        zipper.pendingOpenAction = OPEN_ACTION_PASSAGE_EXIT;
        zipper.entityData.set(HOLLOW, true);
        zipper.setState(STATE_OPENING);
        return zipper;
    }

    private void openAsPassageExit(BlockPos sourceAnchor) {
        this.pairedPassageExit = true;
        this.pairedSourceAnchor = sourceAnchor;
        this.pendingOpenAction = OPEN_ACTION_PASSAGE_EXIT;
        this.entityData.set(HOLLOW, true);
        this.setState(STATE_OPENING);
    }

    protected void setup(LivingEntity owner, BlockPos anchor, Direction face, int baseY, boolean mini) {
        this.ownerUUID = owner.getUUID();
        this.anchor = anchor;
        this.baseY = baseY;
        this.entityData.set(OWNER, Optional.of(ownerUUID));
        this.entityData.set(ANCHOR, anchor);
        this.entityData.set(BASE_Y, baseY);
        this.entityData.set(FACE, face.get3DDataValue());
        this.entityData.set(MINI, mini);
        this.entityData.set(STATE_START, 0);
        this.refreshDimensions();
        Vec3 pos = this.computeSurfacePos();
        this.setPos(pos.x, pos.y, pos.z);
    }

    public void startMining(int appearDelay, int mineTicks) {
        startMining(appearDelay, mineTicks, false);
    }

    /** Barrage zippers break their block exactly as the opening animation finishes, then vanish. */
    public void startSynchronizedMining(int appearDelay) {
        startMining(appearDelay, 0, true);
    }

    /** Material toughness adds a hold after the opening animation before this zipper breaks its block. */
    public void startSynchronizedMining(int appearDelay, int materialDelay) {
        startMining(appearDelay, Math.max(0, materialDelay), true);
    }

    private void startMining(int appearDelay, int mineTicks, boolean vanishOnMine) {
        setState(STATE_MINING);
        this.entityData.set(STATE_START, this.tickCount + appearDelay);
        this.mineDelay = appearDelay + OPEN_ANIM_TICKS + mineTicks;
        this.biteTick = appearDelay + OPEN_ANIM_TICKS;
        this.vanishOnMine = vanishOnMine;
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(STATE, STATE_NEUTRAL);
        this.entityData.define(FACE, Direction.UP.get3DDataValue());
        this.entityData.define(STATE_START, 0);
        this.entityData.define(MINI, false);
        this.entityData.define(OWNER, Optional.empty());
        this.entityData.define(ANCHOR, BlockPos.ZERO);
        this.entityData.define(BASE_Y, 0);
        this.entityData.define(LATCH_RIDER, -1);
        this.entityData.define(HOLLOW, false);
    }

    public int getState() {
        return this.entityData.get(STATE);
    }

    public void setState(int state) {
        surfaceTileMaskCacheTime = Long.MIN_VALUE;
        this.entityData.set(STATE, state);
        this.entityData.set(STATE_START, this.tickCount);
        this.stateTicks = 0;
    }

    public int getStateStart() {
        return this.entityData.get(STATE_START);
    }

    public boolean isMini() {
        return this.entityData.get(MINI);
    }

    public boolean isHollow() {
        return this.entityData.get(HOLLOW);
    }

    public boolean isArtHidden() {
        if (!isHollow()) {
            return false;
        }
        int state = getState();
        if (state == STATE_TUNNEL || state == STATE_OPENING) {
            return true;
        }
        return state == STATE_CLOSING && this.tickCount - getStateStart() < REJOIN_TICKS;
    }

    public BlockPos getAnchor() {
        return this.entityData.get(ANCHOR);
    }

    public int getBaseY() {
        return this.entityData.get(BASE_Y);
    }

    public UUID getOwnerUUID() {
        return this.entityData.get(OWNER).orElse(ownerUUID);
    }

    public List<ZipperEntity> getConnectedZippers() {
        return getConnectedZippers(false);
    }

    /** Connected visual segments that lie on this same face orientation. */
    public List<ZipperEntity> getConnectedZippersOnSameFace() {
        return getConnectedZippers(true);
    }

    /** Returns the cardinal auto-tile mask for edge-adjacent zipper blocks. */
    public int getSurfaceTileConnectionMask() {
        long now = this.level().getGameTime();
        if (surfaceTileMaskCacheTime == now) return surfaceTileMaskCache;
        surfaceTileMaskCacheTime = now;
        surfaceTileMaskCache = 0;
        if (!canJoinZipperGroup(this) || this.getVehicle() != null) return surfaceTileMaskCache;
        Direction face = getFace();
        BlockPos own = getAnchor();
        int mask = 0;
        for (ZipperEntity candidate : this.level().getEntitiesOfClass(
                ZipperEntity.class, this.getBoundingBox().inflate(1.25D))) {
            if (candidate == this || candidate.getFace() != face || !canConnectTo(this, candidate)) continue;
            BlockPos other = candidate.getAnchor();
            int dx = other.getX() - own.getX();
            int dy = other.getY() - own.getY();
            int dz = other.getZ() - own.getZ();
            int du;
            int dv;
            if (face.getAxis() == Direction.Axis.Y) {
                du = dx;
                dv = dz * (face == Direction.UP ? -1 : 1);
            } else {
                Direction localX = face.getCounterClockWise();
                du = dx * localX.getStepX() + dz * localX.getStepZ();
                dv = dy;
            }
            // A tile connects only to a zipper on one of its four block edges.
            // Diagonal neighbours must not select a corner/branch sprite: that
            // made separate block tiles look like one sprite centered at a seam.
            if (du == 0 && dv == 1) mask |= 1;
            else if (du == 1 && dv == 0) mask |= 4;
            else if (du == 0 && dv == -1) mask |= 16;
            else if (du == -1 && dv == 0) mask |= 64;
        }
        surfaceTileMaskCache = mask;
        return surfaceTileMaskCache;
    }

    private List<ZipperEntity> getConnectedZippers(boolean sameFaceOnly) {
        if (!canJoinZipperGroup(this)) {
            return List.of(this);
        }

        Set<ZipperEntity> found = new HashSet<>();
        List<ZipperEntity> pending = new ArrayList<>();
        found.add(this);
        pending.add(this);
        for (int index = 0; index < pending.size(); index++) {
            ZipperEntity current = pending.get(index);
            AABB search = current.getBoundingBox().inflate(2.1D);
            for (ZipperEntity candidate : this.level().getEntitiesOfClass(ZipperEntity.class, search)) {
                if (!found.contains(candidate) && (!sameFaceOnly || current.getFace() == candidate.getFace())
                        && canConnectTo(current, candidate)) {
                    found.add(candidate);
                    pending.add(candidate);
                }
            }
        }
        List<ZipperEntity> result = new ArrayList<>(found);
        result.sort(Comparator.comparingInt((ZipperEntity zipper) -> zipper.getAnchor().getX())
                .thenComparingInt(zipper -> zipper.getAnchor().getY())
                .thenComparingInt(zipper -> zipper.getAnchor().getZ())
                .thenComparingInt(Entity::getId));
        return result;
    }

    private List<ZipperEntity> getUnzipGroup() {
        if (this instanceof ZipperStorageEntity || isMini()) {
            return List.of(this);
        }
        return getConnectedZippers();
    }

    private void setUnzipGroupState(int state, int openAction) {
        for (ZipperEntity zipper : getUnzipGroup()) {
            zipper.pendingOpenAction = openAction;
            zipper.setState(state);
        }
    }

    public ZipperEntity getMergedRenderLeader() {
        List<ZipperEntity> connected = getConnectedZippersOnSameFace();
        ZipperEntity leader = this;
        int bestPriority = mergeRenderPriority(this);
        for (ZipperEntity candidate : connected) {
            int priority = mergeRenderPriority(candidate);
            if (priority > bestPriority || (priority == bestPriority && candidate.getId() < leader.getId())) {
                leader = candidate;
                bestPriority = priority;
            }
        }
        return leader;
    }

    public MergeRenderLayout getMergeRenderLayout(float baseHalfWidth, float baseLength,
                                                  boolean geometryStartsAtBase) {
        Direction face = getFace();
        double localXAxisX = face.getAxis() == Direction.Axis.Y ? 1.0D : face.getCounterClockWise().getStepX();
        double localXAxisZ = face.getAxis() == Direction.Axis.Y ? 0.0D : face.getCounterClockWise().getStepZ();
        double localYAxisX = 0.0D;
        double localYAxisY = 0.0D;
        double localYAxisZ;
        if (face == Direction.UP) {
            localYAxisZ = -1.0D;
        } else if (face == Direction.DOWN) {
            localYAxisZ = 1.0D;
        } else {
            localYAxisY = 1.0D;
            localYAxisZ = 0.0D;
        }

        List<double[]> centers = new ArrayList<>();
        for (ZipperEntity member : getConnectedZippersOnSameFace()) {
            Vec3 offset = member.position().subtract(this.position());
            double centerX = offset.x * localXAxisX + offset.z * localXAxisZ;
            double centerY;
            if (face.getAxis() == Direction.Axis.Y) {
                centerY = offset.x * localYAxisX + offset.y * localYAxisY + offset.z * localYAxisZ;
            } else {
                centerY = member.getBaseY() - this.getBaseY()
                        + (geometryStartsAtBase ? baseLength / 2.0D : 0.0D);
            }
            centers.add(new double[] {centerX, centerY});
        }

        double meanX = centers.stream().mapToDouble(point -> point[0]).average().orElse(0.0D);
        double meanY = centers.stream().mapToDouble(point -> point[1]).average().orElse(0.0D);
        double covarianceXX = 0.0D;
        double covarianceYY = 0.0D;
        double covarianceXY = 0.0D;
        for (double[] point : centers) {
            double dx = point[0] - meanX;
            double dy = point[1] - meanY;
            covarianceXX += dx * dx;
            covarianceYY += dy * dy;
            covarianceXY += dx * dy;
        }
        double variance = covarianceXX + covarianceYY;
        double principalAngle = variance < 1.0E-6D
                ? Math.PI / 2.0D
                : 0.5D * Math.atan2(2.0D * covarianceXY, covarianceXX - covarianceYY);
        double rotationRadians = principalAngle - Math.PI / 2.0D;
        double cos = Math.cos(rotationRadians);
        double sin = Math.sin(rotationRadians);
        double minX = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double maxY = Double.NEGATIVE_INFINITY;
        for (double[] point : centers) {
            double centerX = point[0] * cos + point[1] * sin;
            double centerY = -point[0] * sin + point[1] * cos;
            minX = Math.min(minX, centerX - baseHalfWidth);
            maxX = Math.max(maxX, centerX + baseHalfWidth);
            minY = Math.min(minY, centerY - baseLength / 2.0D);
            maxY = Math.max(maxY, centerY + baseLength / 2.0D);
        }
        return new MergeRenderLayout((float) ((minX + maxX) / 2.0D),
                (float) ((minY + maxY) / 2.0D),
                (float) Math.max(baseHalfWidth * 2.0D, maxX - minX),
                (float) Math.max(baseLength, maxY - minY),
                (float) Math.toDegrees(rotationRadians));
    }

    public List<ZipperPathCell> getMergedFloorPath() {
        if (getFace().getAxis() != Direction.Axis.Y) {
            return List.of();
        }
        List<ZipperEntity> connected = getConnectedZippersOnSameFace();
        if (connected.size() <= 1) {
            return List.of();
        }

        int zSign = getFace() == Direction.UP ? -1 : 1;
        int originU = getAnchor().getX();
        int originV = getAnchor().getZ() * zSign;
        Set<ZipperPathCell> actual = new HashSet<>();
        for (ZipperEntity zipper : connected) {
            BlockPos zipperAnchor = zipper.getAnchor();
            actual.add(new ZipperPathCell(zipperAnchor.getX(), zipperAnchor.getZ() * zSign));
        }

        // Only render cells that still have a live zipper entity. Bridging gaps
        // here made a removed middle zipper reappear as part of the merged artwork.
        Set<ZipperPathCell> path = new HashSet<>(actual);

        List<ZipperPathCell> relative = new ArrayList<>();
        for (ZipperPathCell cell : path) {
            relative.add(new ZipperPathCell(cell.u() - originU, cell.v() - originV));
        }
        relative.sort(Comparator.comparingInt(ZipperPathCell::u).thenComparingInt(ZipperPathCell::v));
        return relative;
    }


    public List<ZipperPathCell> getMergedWallPath() {
        Direction face = getFace();
        if (face.getAxis() == Direction.Axis.Y) {
            return List.of();
        }
        List<ZipperEntity> connected = getConnectedZippersOnSameFace();
        if (connected.size() <= 1) {
            return List.of();
        }
        Direction localX = face.getCounterClockWise();
        Set<ZipperPathCell> actual = new HashSet<>();
        for (ZipperEntity zipper : connected) {
            BlockPos pos = zipper.getAnchor();
            int u = pos.getX() * localX.getStepX() + pos.getZ() * localX.getStepZ();
            actual.add(new ZipperPathCell(u, zipper.getBaseY()));
        }
        // Keep this path limited to cells that still have a zipper entity.
        Set<ZipperPathCell> path = new HashSet<>(actual);
        BlockPos originAnchor = getAnchor();
        int originBaseY = getBaseY();
        int originU = originAnchor.getX() * localX.getStepX() + originAnchor.getZ() * localX.getStepZ();
        List<ZipperPathCell> relative = new ArrayList<>();
        for (ZipperPathCell cell : path) {
            relative.add(new ZipperPathCell(cell.u() - originU, cell.v() - originBaseY));
        }
        relative.sort(Comparator.comparingInt(ZipperPathCell::u).thenComparingInt(ZipperPathCell::v));
        return relative;
    }

    public record ZipperPathCell(int u, int v) {}

    private boolean canJoinZipperGroup(ZipperEntity zipper) {
        if (zipper instanceof ZipperStorageEntity) {
            return false;
        }
        return !zipper.isMini() && (zipper.getState() == STATE_NEUTRAL || zipper.getState() == STATE_OPENING
                || zipper.getState() == STATE_TUNNEL || zipper.getState() == STATE_CLOSING);
    }

    private boolean canConnectTo(ZipperEntity source, ZipperEntity candidate) {
        if (candidate == source || !source.canJoinZipperGroup(source) || !source.canJoinZipperGroup(candidate)
                || source.getOwnerUUID() == null || !source.getOwnerUUID().equals(candidate.getOwnerUUID())) {
            return false;
        }
        boolean sourceStorage = source instanceof ZipperStorageEntity;
        boolean candidateStorage = candidate instanceof ZipperStorageEntity;
        if (sourceStorage != candidateStorage) {
            return false;
        }
        Direction face = source.getFace();
        Direction candidateFace = candidate.getFace();
        BlockPos sourceAnchor = source.getAnchor();
        BlockPos candidateAnchor = candidate.getAnchor();
        int dx = sourceAnchor.getX() - candidateAnchor.getX();
        int dy = sourceAnchor.getY() - candidateAnchor.getY();
        int dz = sourceAnchor.getZ() - candidateAnchor.getZ();
        if (face != candidateFace) {
            // A zipper can turn a corner onto an adjoining wall, floor, or ceiling.
            // A corner can join blocks that touch diagonally in the grid (for
            // example, the floor block below a wall block). Use surface distance
            // as well, so nearby but visually separate zipper runs do not merge.
            if (face.getAxis() == candidateFace.getAxis()) return false;
            int maxAnchorDelta = Math.max(Math.max(Math.abs(dx), Math.abs(dy)), Math.abs(dz));
            return maxAnchorDelta <= 1
                    && source.computeSurfacePos().distanceToSqr(candidate.computeSurfacePos()) <= 1.21D;
        }
        int normalOffset = dx * face.getStepX() + dy * face.getStepY() + dz * face.getStepZ();
        // A merged wall/floor path is rendered on one surface plane. If anchors are
        // one block deeper or higher, that single plane can be behind the other wall
        // and the connected zipper appears to vanish. Only merge coplanar zippers.
        if ((dx == 0 && dy == 0 && dz == 0) || normalOffset != 0) {
            return false;
        }

        Direction localX = face.getAxis() == Direction.Axis.Y ? Direction.EAST : face.getCounterClockWise();
        int tangentU = dx * localX.getStepX() + dz * localX.getStepZ();
        int tangentV = face.getAxis() == Direction.Axis.Y
                ? dz * (face == Direction.UP ? -1 : 1)
                : dy;
        // Each sprite belongs to one block. Only edge-adjacent block tiles join;
        // corner-touching zippers remain independent and cannot merge visually.
        return Math.abs(tangentU) + Math.abs(tangentV) == 1;
    }

    private static int mergeRenderPriority(ZipperEntity zipper) {
        return switch (zipper.getState()) {
            case STATE_OPENING -> 3;
            case STATE_TUNNEL, STATE_STORAGE_OPEN -> 2;
            case STATE_CLOSING -> 1;
            default -> 0;
        };
    }

    public record MergeRenderLayout(float centerX, float centerY, float width, float length,
                                    float rotationDegrees) {}

    public boolean isHiddenFromLocalPlayer() {
        return false;
    }

    protected boolean localPlayerHasStand() {
        if (!this.level().isClientSide()) {
            return true;
        }
        Player player = ClientUtil.getPlayer();
        return player != null && ((StandUser) player).roundabout$hasAStand();
    }

    public Direction getFace() {
        return Direction.from3DDataValue(this.entityData.get(FACE));
    }

    public boolean isOwner(Entity entity) {
        UUID owner = getOwnerUUID();
        return entity != null && owner != null && owner.equals(entity.getUUID());
    }

    public Player getOwnerPlayer() {
        UUID owner = getOwnerUUID();
        if (owner == null) {
            return null;
        }
        return this.level().getPlayerByUUID(owner);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        if (getFace().getAxis() == Direction.Axis.Y) {
            return EntityDimensions.scalable(1.0F, 0.2F);
        }
        return EntityDimensions.scalable(0.9F, isMini() ? 1.0F : 2.0F);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (FACE.equals(key) || MINI.equals(key)) {
            this.refreshDimensions();
        }
        if (ANCHOR.equals(key)) {
            this.anchor = this.entityData.get(ANCHOR);
        } else if (BASE_Y.equals(key)) {
            this.baseY = this.entityData.get(BASE_Y);
        }
        super.onSyncedDataUpdated(key);
    }

    public Vec3 computeSurfacePos() {
        Direction face = getFace();
        BlockPos anchorPos = getAnchor();
        int baseYValue = getBaseY();
        double cx = anchorPos.getX() + 0.5D;
        double cz = anchorPos.getZ() + 0.5D;
        if (face == Direction.UP) {
            return new Vec3(cx, anchorPos.getY() + 1.01D, cz);
        }
        if (face == Direction.DOWN) {
            return new Vec3(cx, anchorPos.getY() - 0.21D, cz);
        }
        return new Vec3(cx + face.getStepX() * 0.51D, baseYValue + 0.5D,
                cz + face.getStepZ() * 0.51D);
    }

    public Vec3 getHidePos() {
        Direction face = getFace();
        BlockPos anchorPos = getAnchor();
        int baseYValue = getBaseY();
        double cx = anchorPos.getX() + 0.5D;
        double cz = anchorPos.getZ() + 0.5D;
        if (face == Direction.UP) {
            return new Vec3(cx, anchorPos.getY() + 1.0D, cz);
        }
        if (face == Direction.DOWN) {
            return new Vec3(cx, anchorPos.getY() - 2.0D, cz);
        }
        return new Vec3(cx + face.getStepX(), baseYValue, cz + face.getStepZ());
    }

    @Override
    public boolean isPickable() {
        return !this.isRemoved() && (getState() == STATE_NEUTRAL || getState() == STATE_LATCH_READY);
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (player instanceof IStickyFingersDismemberment state && state.roundabout$isInZipperDimension()) {
            return InteractionResult.CONSUME;
        }
        // Sneak + M2 is the modifier for Skill 4's zipper removal action.
        if (player.isShiftKeyDown()) return InteractionResult.PASS;
        if (getState() == STATE_LATCH_READY) {
            if (!this.level().isClientSide()) {
                triggerLatchRide(player);
            }
            return InteractionResult.SUCCESS;
        }
        if (!isOwner(player) || getState() != STATE_NEUTRAL) {
            return InteractionResult.PASS;
        }
        if (this.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        startHiding(player);
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.level().isClientSide() || this.isRemoved()) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker == null) {
            attacker = source.getDirectEntity();
        }
        if (attacker instanceof Player player && player instanceof IStickyFingersDismemberment state
                && state.roundabout$isInZipperDimension()) {
            return false;
        }
        if (attacker instanceof Player player && isOwner(player) && getState() == STATE_NEUTRAL) {
            startOpening(OPEN_ACTION_TUNNEL);
            return true;
        }
        if (attacker instanceof Player && getState() == STATE_NEUTRAL) {
            discard();
            return true;
        }
        if (getState() == STATE_LATCH_READY && attacker instanceof LivingEntity living) {
            triggerLatchRide(living);
            return true;
        }
        return false;
    }

    private void triggerLatchRide(Entity rider) {
        if (this.level().isClientSide() || getState() != STATE_LATCH_READY
                || rider == null || rider == this || !rider.isAlive()
                || rider instanceof StandEntity || rider instanceof ZipperEntity) {
            return;
        }
        // A rider can touch another ready zipper while a reel is already carrying
        // them. End the old ride first so the new one never snapshots no-gravity=true.
        AABB riderSearch = rider.getBoundingBox().inflate(OWNER_ZIPPER_RANGE);
        for (ZipperEntity active : this.level().getEntitiesOfClass(ZipperEntity.class, riderSearch,
                candidate -> candidate != this && candidate.getState() == STATE_LATCH_RIDING
                        && candidate.entityData.get(LATCH_RIDER) == rider.getId())) {
            active.endLatchRide(rider);
        }
        // Normalize carry flags if an older bug left more than one ride active.
        rider.setNoGravity(false);
        rider.noPhysics = false;
        rider.setDeltaMovement(Vec3.ZERO);
        removeLatchTrailSegments();
        latchRiderId = rider.getId();
        this.entityData.set(LATCH_RIDER, latchRiderId);
        latchRiderPreviousNoGravity = rider.isNoGravity();
        latchRiderPreviousNoPhysics = rider.noPhysics;
        latchRiderGravitySaved = true;
        rider.setNoGravity(true);
        if (rider instanceof Player player) {
            latchRiderPreviousPose = player.getPose();
            latchRiderPreviousSwimming = player.isSwimming();
            player.setSwimming(true);
            player.setPose(Pose.SWIMMING);
            latchSurfaceFace = getFace();
        }
        setState(STATE_LATCH_RIDING);
        this.level().playSound(null, this.blockPosition(), ModSounds.SF_HIT_ZIPPER_EVENT,
                SoundSource.PLAYERS, 0.9F, 1.0F);
        sparkBurst(this.position().add(0.0D, 0.5D, 0.0D), 10);
    }

    /** Lets the rider press Sneak + C again to leave the moving zipper immediately. */
    public static boolean dismountLatchRider(Entity rider) {
        if (rider == null || rider.level().isClientSide() && !(rider instanceof Player)) return false;
        AABB search = rider.getBoundingBox().inflate(3.0D, 3.0D, 3.0D);
        for (ZipperEntity zipper : rider.level().getEntitiesOfClass(ZipperEntity.class, search,
                candidate -> candidate.getState() == STATE_LATCH_RIDING
                        && candidate.entityData.get(LATCH_RIDER) == rider.getId())) {
            if (rider.level().isClientSide()) zipper.restoreClientLatchGravity();
            else zipper.endLatchRide(rider);
            return true;
        }
        return false;
    }

    /** True while this zipper is an open (or opening) passage the owner can close: not storage, not mini. */
    public boolean isOpenPortal() {
        if (this.isRemoved() || this instanceof ZipperStorageEntity || isMini() || pairedPassageExit) {
            return false;
        }
        int state = getState();
        return state == STATE_TUNNEL || state == STATE_OPENING;
    }

    /** Area the owner has to aim at to close the portal by hand. */
    public AABB getPortalAimBox() {
        return getBoundingBox().inflate(0.3D);
    }

    /**
     * Closes an open portal right now, ignoring the remaining tunnel time. The tunnel blocks keep their own restore
     * timer, so they are shortened to the zipper's closing animation; otherwise the passage would stay open.
     */
    public boolean forceClosePortal() {
        if (this.level().isClientSide() || !isOpenPortal()) {
            return false;
        }
        if (this.level() instanceof ServerLevel serverLevel) {
            //computed before close() so the whole connected group is still found
            for (BlockPos pos : computeMergedTunnel()) {
                if (serverLevel.getBlockEntity(pos) instanceof ZipperSpaceBlockEntity space) {
                    space.closeSoon(0);
                }
            }
        }
        close();
        return true;
    }

    private void startOpening(int action) {
        List<ZipperEntity> group = getUnzipGroup();
        if (group.stream().anyMatch(zipper -> zipper.getState() != STATE_NEUTRAL)) {
            return;
        }
        for (ZipperEntity zipper : group) {
            zipper.pendingCapture = null;
            zipper.pendingOpenAction = action;
            zipper.setState(STATE_OPENING);
        }
        this.level().playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                SoundSource.PLAYERS, 0.9F, 1.0F);
    }

    private void startHiding(Player owner) {
        Vec3 hide = getHidePos();
        owner.teleportTo(hide.x, hide.y, hide.z);
        owner.setDeltaMovement(Vec3.ZERO);
        owner.setNoGravity(true);
        owner.hurtMarked = true;
        owner.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 40, 0, false, false, false));
        MobEffectInstance existingSpeed = owner.getEffect(MobEffects.MOVEMENT_SPEED);
        savedSpeedEffect = existingSpeed == null ? null : new MobEffectInstance(existingSpeed);
        savedWasSwimming = owner.isSwimming();
        owner.setSwimming(true);
        owner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, false, false, false));
        if (!level().isClientSide() && owner instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            var abilities = serverPlayer.getAbilities();
            savedMayfly = abilities.mayfly;
            savedFlying = abilities.flying;
            savedFlyingSpeed = abilities.getFlyingSpeed();
            savedAbilities = true;
            abilities.mayfly = false;
            abilities.flying = false;
            serverPlayer.onUpdateAbilities();
        }
        if (owner instanceof IStickyFingersDismemberment state) state.roundabout$setInZipperDimension(true);
        lastHealth = owner.getHealth();
        lastFood = owner.getFoodData().getFoodLevel();
        lastSaturation = owner.getFoodData().getSaturationLevel();
        setState(STATE_HIDING);
        this.level().playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                SoundSource.PLAYERS, 1.0F, 1.0F);
        sparkBurst(hide.add(0, 1.0D, 0), 14);
    }

    private void tickHiding() {
        Player owner = getOwnerPlayer();
        if (owner == null || !owner.isAlive()) {
            endHiding(owner);
            return;
        }
        owner.setSwimming(true);
        applyZipperGlide(owner);
        if (!owner.hasEffect(MobEffects.INVISIBILITY) || owner.getEffect(MobEffects.INVISIBILITY).getDuration() < 10) {
            owner.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 40, 0, false, false, false));
        }
        if (!owner.hasEffect(MobEffects.MOVEMENT_SPEED) || owner.getEffect(MobEffects.MOVEMENT_SPEED).getDuration() < 10) {
            owner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, false, false, false));
        }
        if (owner.getHealth() > lastHealth) {
            owner.setHealth(lastHealth);
        } else {
            lastHealth = owner.getHealth();
        }
        if (owner.getFoodData().getFoodLevel() > lastFood) {
            owner.getFoodData().setFoodLevel(lastFood);
        } else {
            lastFood = owner.getFoodData().getFoodLevel();
        }
        if (owner.getFoodData().getSaturationLevel() > lastSaturation) {
            owner.getFoodData().setSaturation(lastSaturation);
        } else {
            lastSaturation = owner.getFoodData().getSaturationLevel();
        }
        if (stateTicks % 5 == 0) {
            AABB area = new AABB(owner.blockPosition()).inflate(32.0D);
            for (Mob mob : this.level().getEntitiesOfClass(Mob.class, area)) {
                if (mob.getTarget() == owner && !MainUtil.isBossMob(mob)) {
                    mob.setTarget(null);
                    mob.setLastHurtByMob(null);
                }
            }
        }
    }

    /** Applies a short, inertial slide while the owner is hidden in the zipper. */
    private void applyZipperGlide(Player owner) {
        if (this.level().isClientSide() && owner != ClientUtil.getPlayer()) return;
        owner.xxa = 0.0F;
        owner.zza = 0.0F;
        owner.setDeltaMovement(Vec3.ZERO);
        if (!this.level().isClientSide()) owner.hurtMarked = true;
    }

    /** Leaves the zipper state at the player's current location, nudging only if their box is inside tunnel blocks. */
    public static boolean exitOwnerAtCurrentPosition(Player owner) {
        if (!(owner.level() instanceof ServerLevel serverLevel)) return false;

        for (Entity entity : serverLevel.getAllEntities()) {
            if (entity instanceof ZipperEntity zipper && zipper.getState() == STATE_HIDING
                    && zipper.isOwner(owner)) {
                zipper.endHiding(owner, findEmergencyExit(serverLevel, owner));
                return true;
            }
        }
        // Keep the player's current location. Only nudge them to the nearest
        // adjacent clear spot if their bounding box is still inside tunnel cells.
        exitOwnerFromZipperDimension(owner, findEmergencyExit(serverLevel, owner));
        return true;
    }

    private static Vec3 findEmergencyExit(ServerLevel level, Player owner) {
        Vec3 origin = owner.position();
        AABB currentBox = owner.getBoundingBox();
        if (!touchesZipperSpace(level, currentBox) && level.noCollision(owner, currentBox)) return origin;
        for (int radius = 1; radius <= 12; radius++) {
            Vec3 closestExit = null;
            double closestDistance = Double.MAX_VALUE;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        if (Math.max(Math.max(Math.abs(dx), Math.abs(dy)), Math.abs(dz)) != radius) continue;
                        Vec3 candidate = origin.add(dx, dy, dz);
                        AABB box = owner.getBoundingBox().move(candidate.subtract(owner.position()));
                        if (touchesZipperSpace(level, box) || !level.noCollision(owner, box)) continue;
                        double distance = candidate.distanceToSqr(origin);
                        if (distance < closestDistance) {
                            closestDistance = distance;
                            closestExit = candidate;
                        }
                    }
                }
            }
            if (closestExit != null) return closestExit;
        }
        return origin.add(0.0D, 8.0D, 0.0D);
    }

    private static boolean touchesZipperSpace(Level level, AABB bounds) {
        BlockPos min = BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ);
        BlockPos max = BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (level.getBlockState(pos).getBlock() instanceof ZipperSpaceBlock) return true;
        }
        return false;
    }

    private void endHiding(Player owner) {
        restoreHidingOwner(owner);
        close();
    }

    private void restoreHidingOwner(Player owner) {
        if (owner != null) {
            if (owner instanceof IStickyFingersDismemberment state) state.roundabout$setInZipperDimension(false);
            owner.setInvisible(false);
            owner.setNoGravity(false);
            owner.removeEffect(MobEffects.INVISIBILITY);
            owner.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            owner.removeEffect(MobEffects.JUMP);
            owner.removeEffect(MobEffects.MOVEMENT_SPEED);
            owner.setSwimming(savedWasSwimming);
            owner.setPose(savedWasSwimming ? Pose.SWIMMING : Pose.STANDING);
            if (savedSpeedEffect != null) {
                owner.addEffect(new MobEffectInstance(savedSpeedEffect));
            }
            if (savedAbilities && owner instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
                var abilities = serverPlayer.getAbilities();
                abilities.mayfly = savedMayfly;
                abilities.flying = savedFlying && savedMayfly;
                abilities.setFlyingSpeed(savedFlyingSpeed);
                serverPlayer.onUpdateAbilities();
            }
        }
        savedAbilities = false;
        savedSpeedEffect = null;
    }

    private void endHiding(Player owner, Vec3 exit) {
        if (owner != null && exit != null) {
            owner.teleportTo(exit.x, exit.y, exit.z);
            owner.setNoGravity(false);
            owner.setDeltaMovement(0.0D, -0.08D, 0.0D);
            owner.fallDistance = 0.0F;
            owner.hurtMarked = true;
        }
        endHiding(owner);
    }

    public static void exitOwnerFromZipperDimension(Player owner, Vec3 exit) {
        if (!(owner.level() instanceof ServerLevel serverLevel)) return;
        ZipperEntity hidingZipper = null;
        for (Entity entity : serverLevel.getAllEntities()) {
            if (entity instanceof ZipperEntity zipper && zipper.getState() == STATE_HIDING
                    && owner.getUUID().equals(zipper.getOwnerUUID())) {
                hidingZipper = zipper;
                break;
            }
        }
        if (hidingZipper != null) {
            hidingZipper.endHiding(owner, exit);
            return;
        }
        owner.teleportTo(exit.x, exit.y, exit.z);
        owner.setNoGravity(false);
        owner.setDeltaMovement(0.0D, -0.08D, 0.0D);
        owner.fallDistance = 0.0F;
        owner.hurtMarked = true;
        if (owner instanceof IStickyFingersDismemberment state) state.roundabout$setInZipperDimension(false);
        owner.setInvisible(false);
        owner.removeEffect(MobEffects.INVISIBILITY);
        owner.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        owner.removeEffect(MobEffects.JUMP);
        owner.removeEffect(MobEffects.MOVEMENT_SPEED);
        owner.setSwimming(false);
        owner.setPose(Pose.STANDING);
    }

    public static boolean canZip(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir()
                && !(state.getBlock() instanceof ZipperSpaceBlock)
                && state.getDestroySpeed(level, pos) >= 0
                && !state.hasBlockEntity()
                && state.getFluidState().isEmpty();
    }

    public static boolean canZipOnFace(Level level, BlockPos pos, Direction face) {
        BlockState state = level.getBlockState(pos);
        return canZip(level, pos) && !state.canBeReplaced() && state.isFaceSturdy(level, pos, face);
    }

    public List<BlockPos> computeTunnel() {
        List<BlockPos> list = new ArrayList<>();
        Direction inward = getFace().getOpposite();
        int maxDepth = getFace().getAxis() == Direction.Axis.Y
                ? TUNNEL_DEPTH_FLOOR : TUNNEL_DEPTH_WALL;
        for (int d = 0; d < maxDepth; d++) {
            list.add(anchor.relative(inward, d));
        }
        return list;
    }

    private record OpeningRoute(List<BlockPos> blocks, boolean passThrough, boolean portal,
                                BlockPos exitBlock, BlockPos farWall, Direction farFace) {}

    /** A shallow wall opens physically; a thick wall links the front zipper to its far exit. */
    private OpeningRoute computeOpeningRoute() {
        Direction face = getFace();
        if (face.getAxis() == Direction.Axis.Y) {
            // Open only the continuous solid column directly behind the zipper.
            // Do not skip an air gap and continue breaking blocks farther away.
            List<BlockPos> column = new ArrayList<>();
            for (BlockPos pos : computeTunnel()) {
                if (!this.level().hasChunkAt(pos) || !canZip(this.level(), pos)) break;
                column.add(pos);
            }
            return new OpeningRoute(column, true, false, null, null, face);
        }

        Direction inward = face.getOpposite();
        List<BlockPos> wall = new ArrayList<>();
        BlockPos clearExit = null;
        BlockPos farWall = null;
        int wallThickness = 0;
        boolean stoppedAtPartialAirColumn = false;
        for (int depth = 0; depth < MAX_OPENING_WALL_DEPTH; depth++) {
            BlockPos columnBase = new BlockPos(anchor.getX() + inward.getStepX() * depth,
                    baseY, anchor.getZ() + inward.getStepZ() * depth);
            if (!this.level().hasChunkAt(columnBase)
                    || !this.level().hasChunkAt(columnBase.above())) break;

            List<BlockPos> columnBlocks = new ArrayList<>(2);
            boolean columnBlocked = false;
            boolean columnClear = true;
            boolean columnHasAir = false;
            for (int height = 0; height < 2; height++) {
                BlockPos pos = columnBase.above(height);
                BlockState state = this.level().getBlockState(pos);
                if (state.isAir() || state.getCollisionShape(this.level(), pos).isEmpty()) {
                    columnHasAir = true;
                    continue;
                }
                columnClear = false;
                if (!canZip(this.level(), pos)) {
                    columnBlocked = true;
                    break;
                }
                columnBlocks.add(pos);
            }

            if (depth > 0 && columnHasAir) {
                if (columnClear) clearExit = columnBase;
                else stoppedAtPartialAirColumn = true;
                break;
            }
            if (columnBlocked || columnBlocks.isEmpty()) break;
            wall.addAll(columnBlocks);
            wallThickness++;
            farWall = columnBase;
        }

        if (stoppedAtPartialAirColumn && !wall.isEmpty()) {
            // A partially open column is still an air gap: retain the connected
            // wall section already scanned, but never tunnel past that gap.
            return new OpeningRoute(wall, true, false, null, null, inward);
        }

        if (clearExit == null || wall.isEmpty()) {
            // Keep the classic bounded tunnel when the far wall cannot be found,
            // but stop at the first protected block instead of tunneling around it.
            List<BlockPos> fallback = new ArrayList<>();
            for (BlockPos pos : computeTunnel()) {
                if (!canZip(this.level(), pos)) break;
                fallback.add(pos);
            }
            // This is only the bounded physical opening fallback, not a zipper
            // dimension entrance. Marking it as an entrance immobilizes anyone
            // who jumps into the hole without giving them a portal exit.
            return new OpeningRoute(fallback, true, false, null, null, face);
        }
        if (wallThickness <= DIRECT_PASSAGE_MAX_THICKNESS) {
            return new OpeningRoute(wall, true, false, null, farWall, inward);
        }

        ZipperEntity forwardExit = findForwardExit(inward);
        if (forwardExit != null) {
            BlockPos exit = forwardExit.getAnchor().relative(forwardExit.getFace());
            if (this.level().getBlockState(exit).isAir()) {
                if (forwardExit.getState() == STATE_NEUTRAL) forwardExit.openAsPassageExit(anchor);
                return new OpeningRoute(List.of(anchor), false, true, exit, null, inward);
            }
        }
        return new OpeningRoute(List.of(anchor), false, true, clearExit, farWall, inward);
    }

    private ZipperEntity findForwardExit(Direction inward) {
        UUID owner = getOwnerUUID();
        if (owner == null) return null;
        for (int depth = 1; depth <= MAX_WALL_SCAN; depth++) {
            BlockPos candidatePos = anchor.relative(inward, depth);
            AABB search = new AABB(candidatePos).inflate(0.45D);
            for (ZipperEntity candidate : this.level().getEntitiesOfClass(ZipperEntity.class, search,
                    zipper -> zipper != this && !(zipper instanceof ZipperStorageEntity)
                            && !zipper.isMini() && owner.equals(zipper.getOwnerUUID())
                            && zipper.getFace() == inward && zipper.getAnchor().equals(candidatePos)
                            && (zipper.getState() == STATE_NEUTRAL || zipper.getState() == STATE_TUNNEL))) {
                return candidate;
            }
        }
        return null;
    }

    private List<BlockPos> computeMergedTunnel() {
        List<ZipperEntity> connected = getConnectedZippers();
        if (connected.size() <= 1) return computeTunnel();

        Set<BlockPos> positions = new LinkedHashSet<>();
        for (ZipperEntity zipper : connected) {
            positions.addAll(zipper.computeTunnel());
        }
        return new ArrayList<>(positions);
    }

    private void startTunnel(Player owner) {

        if (getState() != STATE_OPENING) {
            return;
        }
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!serverLevel.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            close();
            return;
        }
        int opened = 0;
        Set<BlockPos> openedCells = new HashSet<>();
        Set<BlockPos> exitSurfaces = new HashSet<>();
        List<ZipperEntity> members = getUnzipGroup();
        List<OpeningRoute> routes = new ArrayList<>(members.size());
        // Calculate every segment's opening against the original world first.
        // Mutating blocks while scanning made later connected zippers see the
        // first zipper's temporary ZIPPER_SPACE blocks and stop their own route.
        for (ZipperEntity member : members) {
            routes.add(member.computeOpeningRoute());
        }
        for (int memberIndex = 0; memberIndex < members.size(); memberIndex++) {
            ZipperEntity member = members.get(memberIndex);
            OpeningRoute route = routes.get(memberIndex);
            for (BlockPos pos : route.blocks()) {
                if (!openedCells.add(pos) || !canZip(serverLevel, pos)) continue;
                BlockState original = serverLevel.getBlockState(pos);
                serverLevel.setBlock(pos, ModBlocks.ZIPPER_SPACE.defaultBlockState(), 3);
                BlockEntity be = serverLevel.getBlockEntity(pos);
                boolean entrance = !route.passThrough()
                        && (route.portal() ? pos.equals(member.getAnchor())
                        : isOnEntrancePlane(pos, member.getAnchor(), member.getFace()));
                BlockPos portalExit = route.portal() && pos.equals(member.getAnchor()) ? route.exitBlock() : null;
                if (be instanceof ZipperSpaceBlockEntity space) {
                    space.setup(original, TUNNEL_TICKS,
                            entrance, member.getFace(), route.passThrough(), portalExit);
                }
                opened++;
            }
            if (route.farWall() != null && exitSurfaces.add(route.farWall())) {
                serverLevel.addFreshEntity(createPassageExit(serverLevel, owner, route.farWall(),
                        route.farFace(), route.farWall().getY(), member.getAnchor()));
            }
        }
        if (opened == 0) {
            close();
            return;
        }
        releaseOwnerSwallowedAtExit(owner, 0);
        for (ZipperEntity member : members) {
            member.entityData.set(HOLLOW, true);
        }
        setUnzipGroupState(STATE_TUNNEL, 0);
        serverLevel.playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                SoundSource.PLAYERS, 1.2F, 0.9F);
    }

    private static boolean isOnEntrancePlane(BlockPos pos, BlockPos anchor, Direction face) {
        int projection = (pos.getX() - anchor.getX()) * face.getStepX()
                + (pos.getY() - anchor.getY()) * face.getStepY()
                + (pos.getZ() - anchor.getZ()) * face.getStepZ();
        return projection == 0;
    }

    private Entity findApproachingEntity(Player owner) {
        BlockPos front = anchor.relative(getFace());
        AABB opening = new AABB(front).inflate(0.45D);
        return this.level().getEntitiesOfClass(Entity.class, opening, entity ->
                        entity.isAlive() && entity != owner && !isOwner(entity)
                                && !(entity instanceof StandEntity)
                                && !(entity instanceof ZipperEntity))
                .stream()
                .min(Comparator.comparingDouble(this::distanceToSqr))
                .orElse(null);
    }

    private void startCaptureOpening(Entity target) {
        if (target == null || !target.isAlive() || target instanceof StandEntity
                || target instanceof ZipperEntity || isOwner(target)) {
            return;
        }
        List<ZipperEntity> group = getUnzipGroup();
        // A single zipper is only a surface opening. Mob capture requires a
        // connected pair so there is a real passage to contain and release them.
        if (group.size() < 2) return;
        if (group.stream().anyMatch(zipper -> zipper.getState() != STATE_NEUTRAL)) {
            return;
        }
        for (ZipperEntity zipper : group) {
            zipper.pendingCapture = null;
            zipper.pendingOpenAction = OPEN_ACTION_SWALLOW;
            zipper.setState(STATE_OPENING);
        }
        this.pendingCapture = target.getUUID();
        this.level().playSound(null, this.blockPosition(), ModSounds.SF_HIT_ZIPPER_EVENT,
                SoundSource.PLAYERS, 0.9F, 0.95F);
    }

    private void swallowPendingEntity() {
        if (!(this.level() instanceof ServerLevel serverLevel) || pendingCapture == null) {
            return;
        }
        Entity target = serverLevel.getEntity(pendingCapture);
        pendingCapture = null;
        // Recheck before storing: stands must never be pulled into the portal.
        if (target == null || !target.isAlive() || target instanceof StandEntity
                || target instanceof ZipperEntity || isOwner(target)) {
            close();
            return;
        }
        if (target != null && target.isAlive() && swallowed.size() < MAX_SWALLOWED && swallowEntity(target)) {
            retainAfterClose = true;
            for (ZipperEntity zipper : getUnzipGroup()) {
                zipper.retainAfterClose = true;
            }
            sparkBurst(target.position().add(0, Math.max(0.25D, target.getBbHeight() * 0.5D), 0), 12);
            serverLevel.playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                    SoundSource.PLAYERS, 1.0F, 0.9F);
        }
        close();
    }

    private boolean swallowEntity(Entity entity) {
        if (!entity.isAlive() || isOwner(entity) || entity instanceof StandEntity || entity instanceof ZipperEntity
                || getUnzipGroup().size() < 2 || swallowed.size() >= MAX_SWALLOWED
                || swallowed.contains(entity.getUUID())) {
            return false;
        }

        UUID id = entity.getUUID();
        swallowed.add(id);
        boolean wasInZipperDimension = entity instanceof IStickyFingersDismemberment state
                && state.roundabout$isInZipperDimension();
        swallowedStates.put(id, new StoredEntityState(entity.isNoGravity(), entity.isInvisible(),
                entity.isInvulnerable(), entity.noPhysics, entity instanceof Mob mob && mob.isNoAi(),
                wasInZipperDimension));
        entity.setNoGravity(true);
        entity.noPhysics = true;
        entity.setInvisible(true);
        if (entity instanceof LivingEntity living) {
            living.setInvulnerable(true);
            if (living instanceof Mob mob) {
                mob.setTarget(null);
                mob.setLastHurtByMob(null);
                mob.setNoAi(true);
            }
        }
        if (entity instanceof IStickyFingersDismemberment zipperState) {
            zipperState.roundabout$setInZipperDimension(true);
        }
        Vec3 hide = getHidePos();
        entity.moveTo(hide.x, hide.y, hide.z);
        entity.setDeltaMovement(Vec3.ZERO);
        entity.hurtMarked = true;
        return true;
    }

    private void holdSwallowed() {
        if (swallowed.isEmpty() || !(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        Vec3 hide = getHidePos();
        for (UUID id : swallowed) {
            Entity entity = serverLevel.getEntity(id);
            if (entity != null && entity.isAlive()) {
                entity.setNoGravity(true);
                entity.noPhysics = true;
                entity.setInvisible(true);
                if (entity instanceof LivingEntity living) {
                    living.setInvulnerable(true);
                    if (living instanceof Mob mob) mob.setNoAi(true);
                }
                entity.moveTo(hide.x, hide.y, hide.z);
                entity.setDeltaMovement(Vec3.ZERO);
            }
        }
    }

    public void releaseSwallowed() {
        releaseSwallowedAt(computeReleasePosition(), getFace());
    }

    private Vec3 computeReleasePosition() {
        Direction face = getFace();
        return computeSurfacePos().add(face.getStepX() * 0.85D,
                face.getStepY() * 0.85D, face.getStepZ() * 0.85D);
    }

    /** Releases entities stored in another zipper owned by this player at this new zipper's location. */
    public void releaseStoredEntitiesAtExit() {
        releaseOwnerSwallowedAtExit(getOwnerPlayer(), 0);
    }

    private void releaseOwnerSwallowedAtExit(Player owner, int delayTicks) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        UUID ownerId = getOwnerUUID();
        if (ownerId == null) return;

        // Release only from a different zipper, after this destination has completed
        // its opening animation and created the tunnel. Each stored entity is then
        // emitted separately with a short interval, like a zipper opening in sequence.
        Vec3 exit = computeReleasePosition();

        for (Entity entity : serverLevel.getAllEntities()) {
            if (entity instanceof ZipperEntity source && source != this
                    && ownerId.equals(source.getOwnerUUID()) && !source.swallowed.isEmpty()) {
                source.beginStaggeredRelease(exit, owner, getFace(), Math.max(0, delayTicks));
            }
        }
    }

    private void beginStaggeredRelease(Vec3 exit, Player owner, Direction exitFace, int cooldownTicks) {
        if (swallowed.isEmpty() || pendingReleaseExit != null) return;
        this.pendingReleaseExit = exit;
        this.pendingReleaseFace = exitFace;
        this.pendingReleaseOwner = owner == null ? null : owner.getUUID();

        this.pendingReleaseTicks = cooldownTicks;
    }

    private void tickStaggeredRelease() {
        if (pendingReleaseExit == null || !(this.level() instanceof ServerLevel serverLevel)) return;
        if (pendingReleaseTicks > 0) {
            pendingReleaseTicks--;
            return;
        }

        UUID id = swallowed.isEmpty() ? null : swallowed.remove(0);
        if (id != null) {
            releaseOneSwallowed(id, pendingReleaseExit, pendingReleaseFace);
            swallowedStates.remove(id);
            pendingReleaseTicks = 10;
        }
        if (swallowed.isEmpty()) {
            pendingReleaseExit = null;
            pendingReleaseOwner = null;
            pendingReleaseTicks = 0;
        }
    }

    private void releaseOneSwallowed(UUID id, Vec3 exit, Direction exitFace) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        Entity entity = serverLevel.getEntity(id);
        if (entity == null || !entity.isAlive()) return;

        StoredEntityState flags = swallowedStates.getOrDefault(id, StoredEntityState.DEFAULT);
        // Stored entities must rejoin normal world physics. Restoring a stale
        // noPhysics/noGravity flag here can make mobs pass through the floor or float.
        entity.setNoGravity(false);
        entity.noPhysics = false;
        entity.setInvisible(flags.invisible());
        if (entity instanceof LivingEntity living) {
            living.setInvulnerable(false);
            if (living instanceof Mob mob) mob.setNoAi(flags.noAi());
            living.setInvulnerable(flags.invulnerable());
        }
        if (entity instanceof IStickyFingersDismemberment zipperState) {
            zipperState.roundabout$setInZipperDimension(false);
        }
        Vec3 safeExit = findSafeSwallowedExit(entity, exit, exitFace);
        entity.moveTo(safeExit.x, safeExit.y, safeExit.z, entity.getYRot(), entity.getXRot());
        // Restore ordinary world physics before ejecting the mob well above the
        // mouth. The vertical clearance gives the floor time to restore before it lands.
        entity.setNoGravity(false);
        entity.noPhysics = false;
        entity.setOnGround(false);
        Vec3 motion = new Vec3(exitFace.getStepX() * 0.08D,
                0.35D, exitFace.getStepZ() * 0.08D);
        if (entity instanceof LivingEntity living) living.fallDistance = 0.0F;
        entity.setDeltaMovement(motion);
        entity.hurtMarked = true;
        sparkBurst(entity.position().add(0, Math.max(0.25D, entity.getBbHeight() * 0.5D), 0), 10);
        serverLevel.playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                SoundSource.PLAYERS, 0.9F, 1.05F);
    }

    private Vec3 findSafeSwallowedExit(Entity entity, Vec3 preferred, Direction exitFace) {
        Vec3 normal = new Vec3(exitFace.getStepX(), exitFace.getStepY(), exitFace.getStepZ());
        Vec3 lateral = exitFace.getAxis() == Direction.Axis.X ? new Vec3(0, 0, 1) : new Vec3(1, 0, 0);
        double[] normalOffsets = {0.15D, 0.35D, 0.60D, 0.90D, 1.20D, 1.70D, 2.40D, 3.20D};
        double[] lateralOffsets = {0.0D, -0.5D, 0.5D, -1.0D, 1.0D, -1.5D, 1.5D};
        // Always prefer an elevated exit. This prevents a single-block floor zip
        // from returning an entity into the temporary shaft just before it closes.
        double[] verticalOffsets = {6.0D, 7.0D, 8.0D, 9.0D, 10.0D, 12.0D};
        AABB body = entity.getBoundingBox();
        for (double up : verticalOffsets) {
            for (double outward : normalOffsets) {
                for (double side : lateralOffsets) {
                    Vec3 candidate = preferred.add(normal.scale(outward)).add(lateral.scale(side))
                            .add(0.0D, up, 0.0D);
                    AABB candidateBox = body.move(candidate.subtract(entity.position()));
                    if (isSafeSwallowedExit(entity, candidateBox)) return candidate;
                }
            }
        }
        // The mouth may be completely surrounded. Search a wider ring, still
        // rejecting temporary zipper cells so closing blocks cannot envelop the mob.
        for (double up = 6.0D; up <= 14.0D; up += 0.5D) {
            for (double side : new double[]{0.0D, -1.5D, 1.5D, -3.0D, 3.0D}) {
                Vec3 candidate = preferred.add(normal.scale(3.5D)).add(lateral.scale(side))
                        .add(0.0D, up, 0.0D);
                AABB candidateBox = body.move(candidate.subtract(entity.position()));
                if (isSafeSwallowedExit(entity, candidateBox)) return candidate;
            }
        }
        // Do not put the entity back in the zipper opening when the mouth is
        // enclosed; the high fallback gives normal gravity room to settle it.
        return preferred.add(normal.scale(3.5D)).add(0.0D, 14.0D, 0.0D);
    }

    private boolean isSafeSwallowedExit(Entity entity, AABB candidateBox) {
        if (!this.level().noCollision(entity, candidateBox)) return false;
        int minX = Mth.floor(candidateBox.minX + 1.0E-4D);
        int minY = Mth.floor(candidateBox.minY + 1.0E-4D);
        int minZ = Mth.floor(candidateBox.minZ + 1.0E-4D);
        int maxX = Mth.floor(candidateBox.maxX - 1.0E-4D);
        int maxY = Mth.floor(candidateBox.maxY - 1.0E-4D);
        int maxZ = Mth.floor(candidateBox.maxZ - 1.0E-4D);
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (this.level().getBlockState(new BlockPos(x, y, z)).getBlock() instanceof ZipperSpaceBlock) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private void releaseSwallowedAt(Vec3 exit, Direction exitFace) {
        if (swallowed.isEmpty()) {
            swallowedStates.clear();
            return;
        }
        for (UUID id : new ArrayList<>(swallowed)) {
            releaseOneSwallowed(id, exit, exitFace);
        }
        swallowed.clear();
        swallowedStates.clear();
        pendingReleaseExit = null;
        pendingReleaseOwner = null;
        pendingReleaseTicks = 0;
    }

    private record LatchSurface(Direction face, Vec3 point, Vec3 movement, double score) { }
    private record StoredEntityState(boolean noGravity, boolean invisible, boolean invulnerable,
                                     boolean noPhysics, boolean noAi, boolean inZipperDimension) {
        private static final StoredEntityState DEFAULT = new StoredEntityState(false, false, false, false,
                false, false);
    }

    public void close() {
        if (this.level().isClientSide()) {
            return;
        }
        if (!pairedPassageExit && this.level() instanceof ServerLevel serverLevel) {
            Set<BlockPos> sourceAnchors = new HashSet<>();
            for (ZipperEntity member : getUnzipGroup()) sourceAnchors.add(member.getAnchor());
            for (BlockPos pos : computeMergedTunnel()) {
                if (serverLevel.getBlockEntity(pos) instanceof ZipperSpaceBlockEntity space) {
                    space.closeSoon(0);
                }
            }
            if (getOwnerUUID() != null) {
                for (ZipperEntity exit : serverLevel.getEntitiesOfClass(ZipperEntity.class,
                        new AABB(anchor).inflate(MAX_WALL_SCAN + 1.0D),
                        candidate -> candidate != this && candidate.pairedPassageExit
                                && getOwnerUUID().equals(candidate.getOwnerUUID())
                                && candidate.pairedSourceAnchor != null
                                && sourceAnchors.contains(candidate.pairedSourceAnchor))) {
                    exit.close();
                }
            }
        }
        boolean changed = false;
        for (ZipperEntity zipper : getUnzipGroup()) {
            zipper.pendingCapture = null;
            if (zipper.getState() != STATE_CLOSING) {
                zipper.pendingOpenAction = 0;
                zipper.setState(STATE_CLOSING);
                changed = true;
            }
        }
        if (changed) {
            this.level().playSound(null, this.blockPosition(), ModSounds.SF_ZIPPER_BREAK_EVENT,
                    SoundSource.PLAYERS, 0.8F, 0.85F);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            if (getState() == STATE_HIDING) {
                Player owner = getOwnerPlayer();
                if (owner != null && owner == ClientUtil.getPlayer()) {
                    owner.setSwimming(true);
                    applyZipperGlide(owner);
                }
            }
            if (getState() == STATE_LATCH_RIDING) tickClientLatchRide();
            else restoreClientLatchGravity();
            tickClientParticles();
            return;
        }
        if (getState() != STATE_CLOSING && ownerMustRemoveZippers()) {
            handleOwnerCleanup();
        }
        stateTicks++;
        serverTick();
    }

    private boolean ownerMustRemoveZippers() {
        if (this.getOwnerUUID() == null) return true;
        Player owner = getOwnerPlayer();
        if (owner == null || !owner.isAlive() || owner.distanceToSqr(this) > OWNER_ZIPPER_RANGE * OWNER_ZIPPER_RANGE) {
            return true;
        }
        return !(owner instanceof StandUser standUser
                && standUser.roundabout$getStandPowers() instanceof PowersStickyFingers
                && PowerTypes.hasStandActive(owner));
    }

    private void handleOwnerCleanup() {
        Player owner = getOwnerPlayer();
        if (!swallowed.isEmpty()) releaseSwallowed();
        if (getState() == STATE_HIDING) {
            endHiding(owner, owner != null && this.level() instanceof ServerLevel serverLevel
                    ? findEmergencyExit(serverLevel, owner) : null);
        } else {
            if (getState() == STATE_LATCH_RIDING) restoreLatchRider();
            close();
        }
    }

    /** Removes this zipper when its owner aims at it with the Sticky Fingers removal chord. */
    public void removeByOwner(Player player) {
        if (this.level().isClientSide() || player == null || !isOwner(player) || this.isRemoved()) return;
        if (this instanceof ZipperStorageEntity storage) storage.spillBlockStorage();
        if (!swallowed.isEmpty()) releaseSwallowed();
        if (getState() == STATE_HIDING) {
            endHiding(player, findEmergencyExit((ServerLevel) this.level(), player));
        } else if (getState() == STATE_LATCH_RIDING) {
            restoreLatchRider();
            discard();
        } else if (getState() == STATE_NEUTRAL || getState() == STATE_LATCH_ARMING
                || getState() == STATE_LATCH_READY || getState() == STATE_LATCH_RETRACTING) {
            discard();
        } else {
            close();
        }
    }

    protected void serverTick() {
        holdSwallowed();
        tickStaggeredRelease();
        int currentState = getState();
        if (!pairedPassageExit && currentState != STATE_TUNNEL && currentState != STATE_CLOSING
                && currentState != STATE_HIDING
                && currentState != STATE_LATCH_RIDING && currentState != STATE_LATCH_RETRACTING
                && !canZipOnFace(this.level(), getAnchor(), getFace())) {
            if (this instanceof ZipperStorageEntity storage) storage.spillBlockStorage();
            discard();
            return;
        }
        switch (getState()) {
            case STATE_NEUTRAL -> {
                Player owner = getOwnerPlayer();
                if (owner == null || !owner.isAlive()) {
                    if (!swallowed.isEmpty()) releaseSwallowed();
                    close();
                    return;
                }
                if (swallowed.size() < MAX_SWALLOWED) {
                    Entity approaching = findApproachingEntity(owner);
                    if (approaching != null) startCaptureOpening(approaching);
                }
            }
            case STATE_OPENING -> {
                if (guillotineGroundAnimation) {
                    if (stateTicks >= guillotineGroundMaxTicks) close();
                    break;
                }
                if (stateTicks >= OPEN_ANIM_TICKS) {
                    int action = pendingOpenAction;
                    pendingOpenAction = 0;
                    Player owner = getOwnerPlayer();
                    if (owner == null || !owner.isAlive()) {
                        close();
                    } else if (action == OPEN_ACTION_TUNNEL) {
                        startTunnel(owner);
                    } else if (action == OPEN_ACTION_SWALLOW) {
                        if (pendingCapture != null) swallowPendingEntity();
                    } else if (action == OPEN_ACTION_PASSAGE_EXIT) {
                        setState(STATE_TUNNEL);
                        stateTicks = OPEN_ANIM_TICKS;
                    } else if (action != 0) {
                        close();
                    }
                }
            }
            case STATE_HIDING -> tickHiding();
            case STATE_LATCH_ARMING -> {
                if (stateTicks >= LATCH_ARM_TICKS) {
                    setState(STATE_LATCH_READY);
                    this.level().playSound(null, this.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
                            SoundSource.PLAYERS, 1.0F, 1.4F);
                    sparkBurst(this.position().add(0.0D, 0.5D, 0.0D), 6);
                }
            }
            case STATE_LATCH_READY -> {
                if (stateTicks >= LATCH_READY_TICKS) {
                    setState(STATE_LATCH_RETRACTING);
                    break;
                }
                AABB triggerArea = getBoundingBox().inflate(0.35D, 0.2D, 0.35D);
                for (Entity candidate : this.level().getEntitiesOfClass(Entity.class, triggerArea,
                        entity -> entity != this && entity.isAlive() && !(entity instanceof StandEntity)
                                && !(entity instanceof ZipperEntity))) {
                    triggerLatchRide(candidate);
                    break;
                }
            }
            case STATE_LATCH_RIDING -> tickLatchRide();
            case STATE_LATCH_RETRACTING -> {
                if (stateTicks >= CLOSE_ANIM_TICKS) {
                    discard();
                }
            }
            case STATE_TUNNEL -> {
                if (stateTicks >= TUNNEL_TICKS) {
                    close();
                }
            }
            case STATE_MINING -> {
                if (stateTicks == biteTick) {
                    bite();
                }
                if (stateTicks >= mineDelay) {
                    performMine();
                }
            }
            case STATE_CLOSING -> {
                if (stateTicks >= (isHollow() ? CLOSE_ANIM_TICKS + REJOIN_TICKS : CLOSE_ANIM_TICKS)) {
                    if (retainAfterClose) {
                        retainAfterClose = false;
                        this.entityData.set(HOLLOW, false);
                        setState(STATE_NEUTRAL);
                    } else {
                        this.discard();
                    }
                }
            }
        }
    }

    private void tickLatchRide() {
        Entity rider = this.level().getEntity(latchRiderId);
        boolean playerReleased = rider instanceof Player player && player.isShiftKeyDown();
        boolean nonPlayerExpired = !(rider instanceof Player) && stateTicks > LATCH_RIDE_TICKS;
        if (rider == null || !rider.isAlive() || playerReleased || nonPlayerExpired) {
            endLatchRide(rider);
            return;
        }

        Vec3 movement;
        if (rider instanceof Player player) {
            player.setNoGravity(true);
            player.noPhysics = false;
            player.xxa = 0.0F;
            player.zza = 0.0F;
            player.setSwimming(true);
            player.setPose(Pose.SWIMMING);
            Vec3 look = player.getLookAngle().normalize();
            LatchSurface surface = findLatchSurface(player, look);
            if (surface == null) {
                endLatchRide(player);
                return;
            }
            latchSurfaceFace = surface.face();
            this.entityData.set(FACE, latchSurfaceFace.get3DDataValue());
            movement = surface.movement();
            if (movement.lengthSqr() < 1.0E-6D
                    || !this.level().noCollision(player, player.getBoundingBox().move(movement))) {
                endLatchRide(player);
                return;
            }
            latchVelocity = movement;
            this.setPos(getLatchSurfaceZipperPosition(surface, movement));
            leaveLatchTrail(player, surface);
        } else {
            movement = getLatchRideMovement(rider, latchVelocity);
            this.setPos(rider.position().add(0.0D, rider.getBbHeight() * 0.58D, 0.0D)
                    .add(rider.getLookAngle().scale(0.34D)));
        }

        rider.setDeltaMovement(movement);
        if (rider instanceof LivingEntity living) living.fallDistance = 0.0F;
        this.setDeltaMovement(Vec3.ZERO);
        rider.hurtMarked = true;
    }

    private void leaveLatchTrail(Player rider, LatchSurface surface) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        BlockPos anchor = BlockPos.containing(surface.point().subtract(
                new Vec3(surface.face().getStepX(), surface.face().getStepY(), surface.face().getStepZ())
                        .scale(0.02D)));
        if (anchor.equals(latchTrailLastAnchor) && surface.face() == latchTrailLastFace) return;
        if (!canZipOnFace(serverLevel, anchor, surface.face())) return;
        // The moving zipper already covers its starting block. Do not spawn a
        // trail tile there, and never stack one over another existing zipper.
        if (anchor.equals(getAnchor())) return;
        boolean alreadyThere = !serverLevel.getEntitiesOfClass(ZipperEntity.class,
                new AABB(anchor).inflate(0.15D), zipper -> zipper != this
                        && zipper.getAnchor().equals(anchor) && zipper.getFace() == surface.face()).isEmpty();
        if (!alreadyThere) {
            ZipperEntity trail = createMini(serverLevel, rider, anchor, surface.face(), anchor.getY());
            trail.latchTrailSegment = true;
            serverLevel.addFreshEntity(trail);
        }
        latchTrailLastAnchor = anchor;
        latchTrailLastFace = surface.face();
    }

    /** Finds a nearby solid block face and projects the view direction onto that surface. */
    private LatchSurface findLatchSurface(Entity rider, Vec3 look) {
        Vec3 start = rider.position().add(0.0D, rider.getBbHeight() * 0.5D, 0.0D);
        LatchSurface bestMovingSurface = null;
        LatchSurface nearestSurface = null;
        double bestMovingScore = Double.POSITIVE_INFINITY;
        double nearestScore = Double.POSITIVE_INFINITY;
        for (Direction rayDirection : Direction.values()) {
            double reach = rayDirection.getAxis() == Direction.Axis.Y
                    ? rider.getBbHeight() * 0.5D + 0.55D : rider.getBbWidth() * 0.5D + 0.45D;
            Vec3 end = start.add(rayDirection.getStepX() * reach,
                    rayDirection.getStepY() * reach, rayDirection.getStepZ() * reach);
            BlockHitResult hit = this.level().clip(new ClipContext(start, end,
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, rider));
            if (hit.getType() != HitResult.Type.BLOCK) continue;

            Direction face = hit.getDirection();
            Vec3 normal = new Vec3(face.getStepX(), face.getStepY(), face.getStepZ());
            Vec3 tangent = look.subtract(normal.scale(look.dot(normal)));
            Vec3 movement = tangent.lengthSqr() < 1.0E-5D
                    ? Vec3.ZERO : tangent.normalize().scale(LATCH_SURFACE_SPEED);
            double distance = start.distanceTo(hit.getLocation());
            double continuityBonus = face == latchSurfaceFace ? 0.18D : 0.0D;
            double score = distance - continuityBonus;
            LatchSurface candidate = new LatchSurface(face, hit.getLocation(), movement, score);
            if (score < nearestScore) {
                nearestSurface = candidate;
                nearestScore = score;
            }
            boolean hasRoomToMove = movement.equals(Vec3.ZERO)
                    || this.level().noCollision(rider, rider.getBoundingBox().move(movement));
            if (hasRoomToMove && score < bestMovingScore) {
                bestMovingSurface = candidate;
                bestMovingScore = score;
            }
        }
        return bestMovingSurface != null ? bestMovingSurface : nearestSurface;
    }

    private Vec3 getLatchSurfaceZipperPosition(LatchSurface surface, Vec3 movement) {
        Vec3 normal = new Vec3(surface.face().getStepX(), surface.face().getStepY(), surface.face().getStepZ());
        Vec3 forward = movement.lengthSqr() > 1.0E-5D ? movement.normalize() : Vec3.ZERO;
        return surface.point().add(normal.scale(0.035D)).add(forward.scale(0.62D));
    }

    private Vec3 getLatchRideMovement(Entity rider, Vec3 movement) {
        AABB body = rider.getBoundingBox();
        if (this.level().noCollision(rider, body.move(movement))) return movement;
        if (rider instanceof Player) return Vec3.ZERO;

        // Non-player targets get a small step-up to clear terrain while they are carried.
        for (double lift = 0.10D; lift <= 0.30D; lift += 0.10D) {
            Vec3 step = new Vec3(movement.x, Math.max(0.0D, movement.y) + lift, movement.z);
            Vec3 stepMotion = step.lengthSqr() < 1.0E-6D ? Vec3.ZERO : step.normalize().scale(0.30D);
            if (!stepMotion.equals(Vec3.ZERO) && this.level().noCollision(rider, body.move(stepMotion))) {
                return stepMotion;
            }
        }
        return Vec3.ZERO;
    }

    private void tickClientLatchRide() {
        int riderId = this.entityData.get(LATCH_RIDER);
        Entity rider = this.level().getEntity(riderId);
        if (rider == null) return;
        if (riderId != clientLatchRiderId) {
            restoreClientLatchGravity();
            // Entity tick order can let a second zipper capture the rider before
            // the previous one restores gravity. Restore any old client ride first.
            AABB riderSearch = rider.getBoundingBox().inflate(OWNER_ZIPPER_RANGE);
            for (ZipperEntity active : this.level().getEntitiesOfClass(ZipperEntity.class, riderSearch,
                    candidate -> candidate != this && candidate.clientLatchRiderId == riderId)) {
                active.restoreClientLatchGravity();
            }
            rider.setNoGravity(false);
            rider.noPhysics = false;
            rider.setDeltaMovement(Vec3.ZERO);
            clientLatchRiderId = riderId;
            clientLatchPreviousNoGravity = rider.isNoGravity();
            clientLatchPreviousNoPhysics = rider.noPhysics;
            if (rider instanceof Player player) {
                clientLatchPreviousPose = player.getPose();
                clientLatchPreviousSwimming = player.isSwimming();
            }
        }
        rider.setNoGravity(true);
        if (rider instanceof Player player) {
            if (player.isShiftKeyDown()) {
                restoreClientLatchGravity();
                return;
            }
            player.noPhysics = false;
            player.xxa = 0.0F;
            player.zza = 0.0F;
            player.setSwimming(true);
            player.setPose(Pose.SWIMMING);
            LatchSurface surface = findLatchSurface(player, player.getLookAngle().normalize());
            if (surface == null) {
                restoreClientLatchGravity();
                return;
            }
            latchSurfaceFace = surface.face();
            Vec3 movement = surface.movement();
            if (movement.lengthSqr() < 1.0E-6D
                    || !this.level().noCollision(player, player.getBoundingBox().move(movement))) {
                restoreClientLatchGravity();
                return;
            }
            player.setDeltaMovement(movement);
            this.setPos(getLatchSurfaceZipperPosition(surface, movement));
        }
    }

    private void restoreClientLatchGravity() {
        if (clientLatchRiderId != -1) {
            Entity rider = this.level().getEntity(clientLatchRiderId);
            if (rider != null) {
                rider.setNoGravity(clientLatchPreviousNoGravity);
                rider.noPhysics = clientLatchPreviousNoPhysics;
                if (rider instanceof Player player) {
                    player.setSwimming(clientLatchPreviousSwimming);
                    player.setPose(clientLatchPreviousPose);
                    // Clear the surface-following velocity so removal cannot leave
                    // a client-side upward drift behind.
                    player.setDeltaMovement(Vec3.ZERO);
                }
            }
            clientLatchRiderId = -1;
        }
        if (this.level().isClientSide() && ClientUtil.getPlayer() != null) {
            ClientUtil.clearStickyColorShiftShader();
        }
    }

    private void endLatchRide(Entity rider) {
        if (rider != null) {
            if (rider instanceof Player player && player.isAlive()) {
                Vec3 safeExit = findLatchSafeExit(player);
                if (safeExit != null) player.setPos(safeExit.x, safeExit.y, safeExit.z);
            }
            if (latchRiderGravitySaved) {
                rider.setNoGravity(latchRiderPreviousNoGravity);
                rider.noPhysics = latchRiderPreviousNoPhysics;
                if (rider instanceof Player player) {
                    player.setSwimming(latchRiderPreviousSwimming);
                    player.setPose(latchRiderPreviousPose);
                }
            }
            if (rider instanceof Player || !rider.isAlive()) {
                // Stop all zipper carry velocity. Normal gravity takes over on
                // the next player tick, so the rider cannot continue drifting up.
                rider.setDeltaMovement(Vec3.ZERO);
            } else {
                rider.setDeltaMovement(latchVelocity.scale(1.25D));
            }
            rider.hurtMarked = true;
        }
        latchRiderGravitySaved = false;
        latchTrailLastAnchor = null;
        latchTrailLastFace = null;
        latchRiderId = -1;
        this.entityData.set(LATCH_RIDER, -1);
        removeLatchTrailSegments();
        setState(STATE_LATCH_RETRACTING);
    }

    private void removeLatchTrailSegments() {
        UUID ownerId = getOwnerUUID();
        if (ownerId == null || this.level().isClientSide()) return;
        AABB search = this.getBoundingBox().inflate(OWNER_ZIPPER_RANGE);
        for (ZipperEntity trail : this.level().getEntitiesOfClass(ZipperEntity.class, search,
                candidate -> candidate != this && candidate.isMini() && candidate.latchTrailSegment
                        && ownerId.equals(candidate.getOwnerUUID()))) {
            trail.discard();
        }
    }

    private Vec3 findLatchSafeExit(Player player) {
        AABB bounds = player.getBoundingBox();
        if (this.level().noCollision(null, bounds)) return player.position();
        Vec3 look = player.getLookAngle().normalize();
        Vec3[] directions = {
                new Vec3(0.0D, 1.0D, 0.0D), look.scale(-1.0D), look,
                new Vec3(1.0D, 0.0D, 0.0D), new Vec3(-1.0D, 0.0D, 0.0D),
                new Vec3(0.0D, 0.0D, 1.0D), new Vec3(0.0D, 0.0D, -1.0D),
                new Vec3(0.0D, -1.0D, 0.0D)
        };
        for (double distance = 0.5D; distance <= 8.0D; distance += 0.5D) {
            for (Vec3 direction : directions) {
                Vec3 offset = direction.scale(distance);
                if (this.level().noCollision(null, bounds.move(offset))) {
                    return player.position().add(offset);
                }
            }
        }
        return null;
    }

    private void restoreLatchRider() {
        if (latchRiderId != -1) {
            Entity rider = this.level().getEntity(latchRiderId);
            if (rider != null && latchRiderGravitySaved) {
                if (rider instanceof Player player && player.isAlive()) {
                    Vec3 safeExit = findLatchSafeExit(player);
                    if (safeExit != null) player.setPos(safeExit.x, safeExit.y, safeExit.z);
                }
                rider.setNoGravity(latchRiderPreviousNoGravity);
                rider.noPhysics = latchRiderPreviousNoPhysics;
                if (rider instanceof Player player) {
                    player.setSwimming(latchRiderPreviousSwimming);
                    player.setPose(latchRiderPreviousPose);
                }
                rider.setDeltaMovement(Vec3.ZERO);
                rider.hurtMarked = true;
            }
        }
        latchRiderGravitySaved = false;
        latchRiderId = -1;
        this.entityData.set(LATCH_RIDER, -1);
        removeLatchTrailSegments();
    }

    public static final float BITE_DAMAGE = 2.0F;

    private void bite() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        BlockPos front = anchor.relative(getFace());
        Player owner = getOwnerPlayer();
        for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, new AABB(front).inflate(0.15D))) {
            if (!target.isAlive() || isOwner(target) || target instanceof StandEntity) {
                continue;
            }
            DamageSource source = owner != null
                    ? ModDamageTypes.of(serverLevel, ModDamageTypes.STAND, this, owner)
                    : ModDamageTypes.of(serverLevel, ModDamageTypes.STAND, this);
            if (target.hurt(source, BITE_DAMAGE)) {
                Vec3 motion = target.getDeltaMovement();
                target.setDeltaMovement(motion.x, Math.max(motion.y, 0.4D), motion.z);
                target.hurtMarked = true;
            }
        }
        serverLevel.playSound(null, front, ModSounds.SF_HIT_ZIPPER_EVENT,
                SoundSource.PLAYERS, 0.6F, 1.1F);
    }

    private void performMine() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        BlockState state = serverLevel.getBlockState(anchor);
        if (!canZip(serverLevel, anchor)) {
            if (vanishOnMine) discard();
            else close();
            return;
        }
        float hardness = Math.max(0.0F, state.getDestroySpeed(serverLevel, anchor));
        float damage = Mth.clamp(1.0F + hardness * 0.8F, 1.0F, 12.0F);
        Direction face = getFace();
        Vec3 center = Vec3.atCenterOf(anchor).add(face.getStepX() * 0.55D, face.getStepY() * 0.55D, face.getStepZ() * 0.55D);
        if (serverLevel.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            // The break debris launches on the same tick the zipper finishes
            // opening, including each zipper in the outer 7x7 ring.
            ZipperDebrisEntity.launch(serverLevel, ownerUUID, state, center, face, damage);
            serverLevel.destroyBlock(anchor, false);
        } else {
            serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state),
                    center.x, center.y, center.z, 8, 0.25D, 0.25D, 0.25D, 0.05D);
        }
        if (vanishOnMine) discard();
        else close();
    }

    @Override
    public void remove(RemovalReason reason) {
        if (this.level().isClientSide()) {
            // The client may receive entity removal without a final retracting tick.
            // Always restore local player gravity/pose before the zipper vanishes.
            restoreClientLatchGravity();
        } else {
            if (latchRiderId != -1) restoreLatchRider();
            if (reason.shouldDestroy()) {
                releaseSwallowed();
                if (getState() == STATE_HIDING) {
                    Player owner = getOwnerPlayer();
                    if (owner != null) restoreHidingOwner(owner);
                }
            }
        }
        super.remove(reason);
    }

    private void sparkBurst(Vec3 pos, int count) {
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ModParticles.ZIPPER_SPARK, pos.x, pos.y, pos.z,
                    count, 0.3D, 0.5D, 0.3D, 0.02D);
        }
    }

    private void tickClientParticles() {
        int state = getState();
        boolean sparkling = state == STATE_OPENING || state == STATE_STORAGE_OPEN
                || state == STATE_LATCH_READY || state == STATE_LATCH_RIDING
                || (state == STATE_MINING && this.tickCount >= getStateStart() + OPEN_ANIM_TICKS);
        if (!sparkling || this.tickCount % 3 != 0 || isHiddenFromLocalPlayer()) {
            return;
        }
        Direction face = getFace();
        double along = (this.random.nextDouble() - 0.5D) * 0.5D;
        double height = face.getAxis() == Direction.Axis.Y ? 0.05D : this.random.nextDouble() * (isMini() ? 1.0D : 2.0D);
        double x = this.getX();
        double y = this.getY() + height;
        double z = this.getZ();
        if (face.getAxis() == Direction.Axis.X) {
            z += along;
        } else if (face.getAxis() == Direction.Axis.Z) {
            x += along;
        } else {
            x += along;
            z += (this.random.nextDouble() - 0.5D) * 0.8D;
        }
        this.level().addParticle(ModParticles.ZIPPER_SPARK, x + face.getStepX() * 0.1D, y, z + face.getStepZ() * 0.1D,
                0.0D, 0.01D, 0.0D);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.hasUUID("owner")) {
            ownerUUID = tag.getUUID("owner");
        }
        anchor = new BlockPos(tag.getInt("ax"), tag.getInt("ay"), tag.getInt("az"));
        baseY = tag.getInt("baseY");
        this.entityData.set(OWNER, Optional.ofNullable(ownerUUID));
        this.entityData.set(ANCHOR, anchor);
        this.entityData.set(BASE_Y, baseY);
        stateTicks = tag.getInt("stateTicks");
        pendingOpenAction = tag.getInt("pendingOpenAction");
        pendingCapture = tag.hasUUID("pendingCapture") ? tag.getUUID("pendingCapture") : null;
        retainAfterClose = tag.getBoolean("retainAfterClose");
        pairedPassageExit = tag.getBoolean("pairedPassageExit");
        pairedSourceAnchor = tag.getBoolean("hasPairedSourceAnchor")
                ? new BlockPos(tag.getInt("pairedSourceX"), tag.getInt("pairedSourceY"),
                tag.getInt("pairedSourceZ")) : null;
        pendingReleaseExit = tag.contains("releaseX")
                ? new Vec3(tag.getDouble("releaseX"), tag.getDouble("releaseY"), tag.getDouble("releaseZ")) : null;
        pendingReleaseFace = Direction.from3DDataValue(tag.getInt("releaseFace"));
        pendingReleaseOwner = tag.hasUUID("releaseOwner") ? tag.getUUID("releaseOwner") : null;
        pendingReleaseTicks = tag.getInt("releaseTicks");
        latchVelocity = new Vec3(tag.getDouble("latchVelocityX"), tag.getDouble("latchVelocityY"),
                tag.getDouble("latchVelocityZ"));
        latchRiderId = tag.getInt("latchRiderId");
        this.entityData.set(LATCH_RIDER, latchRiderId);
        latchRiderPreviousNoGravity = tag.getBoolean("latchRiderPreviousNoGravity");
        latchRiderPreviousNoPhysics = tag.getBoolean("latchRiderPreviousNoPhysics");
        latchRiderGravitySaved = tag.getBoolean("latchRiderGravitySaved");
        latchTrailSegment = tag.getBoolean("latchTrailSegment");
        int previousPose = tag.getInt("latchRiderPreviousPose");
        Pose[] poses = Pose.values();
        latchRiderPreviousPose = previousPose >= 0 && previousPose < poses.length
                ? poses[previousPose] : Pose.STANDING;
        latchRiderPreviousSwimming = tag.getBoolean("latchRiderPreviousSwimming");
        latchSurfaceFace = Direction.from3DDataValue(tag.getInt("latchSurfaceFace"));
        mineDelay = tag.getInt("mineDelay");
        vanishOnMine = tag.getBoolean("vanishOnMine");
        this.entityData.set(MINI, tag.getBoolean("mini"));
        this.entityData.set(FACE, tag.getInt("face"));
        this.entityData.set(STATE, tag.getInt("state"));
        swallowed.clear();
        ListTag list = tag.getList("swallowed", Tag.TAG_INT_ARRAY);
        for (int i = 0; i < list.size(); i++) {
            swallowed.add(NbtUtils.loadUUID(list.get(i)));
        }
        swallowedStates.clear();
        ListTag stateList = tag.getList("swallowedStates", Tag.TAG_COMPOUND);
        for (int i = 0; i < stateList.size(); i++) {
            CompoundTag state = stateList.getCompound(i);
            if (state.hasUUID("id")) {
                swallowedStates.put(state.getUUID("id"), new StoredEntityState(
                        state.getBoolean("noGravity"), state.getBoolean("invisible"),
                        state.getBoolean("invulnerable"), state.getBoolean("noPhysics"),
                        state.getBoolean("noAi"), state.getBoolean("inZipperDimension")));
            }
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (ownerUUID != null) {
            tag.putUUID("owner", ownerUUID);
        }
        tag.putInt("ax", anchor.getX());
        tag.putInt("ay", anchor.getY());
        tag.putInt("az", anchor.getZ());
        tag.putInt("baseY", baseY);
        tag.putInt("stateTicks", stateTicks);
        tag.putInt("pendingOpenAction", pendingOpenAction);
        if (pendingCapture != null) tag.putUUID("pendingCapture", pendingCapture);
        tag.putBoolean("retainAfterClose", retainAfterClose);
        tag.putBoolean("pairedPassageExit", pairedPassageExit);
        tag.putBoolean("hasPairedSourceAnchor", pairedSourceAnchor != null);
        if (pairedSourceAnchor != null) {
            tag.putInt("pairedSourceX", pairedSourceAnchor.getX());
            tag.putInt("pairedSourceY", pairedSourceAnchor.getY());
            tag.putInt("pairedSourceZ", pairedSourceAnchor.getZ());
        }
        if (pendingReleaseExit != null) {
            tag.putDouble("releaseX", pendingReleaseExit.x);
            tag.putDouble("releaseY", pendingReleaseExit.y);
            tag.putDouble("releaseZ", pendingReleaseExit.z);
        }
        tag.putInt("releaseFace", pendingReleaseFace.get3DDataValue());
        if (pendingReleaseOwner != null) tag.putUUID("releaseOwner", pendingReleaseOwner);
        tag.putInt("releaseTicks", pendingReleaseTicks);
        tag.putDouble("latchVelocityX", latchVelocity.x);
        tag.putDouble("latchVelocityY", latchVelocity.y);
        tag.putDouble("latchVelocityZ", latchVelocity.z);
        tag.putInt("latchRiderId", latchRiderId);
        tag.putBoolean("latchRiderPreviousNoGravity", latchRiderPreviousNoGravity);
        tag.putBoolean("latchRiderPreviousNoPhysics", latchRiderPreviousNoPhysics);
        tag.putBoolean("latchRiderGravitySaved", latchRiderGravitySaved);
        tag.putBoolean("latchTrailSegment", latchTrailSegment);
        tag.putInt("latchRiderPreviousPose", latchRiderPreviousPose.ordinal());
        tag.putBoolean("latchRiderPreviousSwimming", latchRiderPreviousSwimming);
        tag.putInt("latchSurfaceFace", latchSurfaceFace.get3DDataValue());
        tag.putInt("mineDelay", mineDelay);
        tag.putBoolean("vanishOnMine", vanishOnMine);
        tag.putBoolean("mini", isMini());
        tag.putInt("face", this.entityData.get(FACE));
        tag.putInt("state", getState());
        ListTag list = new ListTag();
        for (UUID id : swallowed) {
            list.add(NbtUtils.createUUID(id));
        }
        tag.put("swallowed", list);
        ListTag stateList = new ListTag();
        for (UUID id : swallowed) {
            StoredEntityState state = swallowedStates.getOrDefault(id, StoredEntityState.DEFAULT);
            CompoundTag entry = new CompoundTag();
            entry.putUUID("id", id);
            entry.putBoolean("noGravity", state.noGravity());
            entry.putBoolean("invisible", state.invisible());
            entry.putBoolean("invulnerable", state.invulnerable());
            entry.putBoolean("noPhysics", state.noPhysics());
            entry.putBoolean("noAi", state.noAi());
            entry.putBoolean("inZipperDimension", state.inZipperDimension());
            stateList.add(entry);
        }
        tag.put("swallowedStates", stateList);
    }
}
