package net.hydra.jojomod.entity.cmoon;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.sound.ModSounds;
import java.util.*;
import net.hydra.jojomod.stand.powers.cmoon.Balance;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.util.cmoon.LightCollapse;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.util.cmoon.PanelMotion;
import net.hydra.jojomod.util.config.cmoon.ConfigBlocks;

import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.util.cmoon.MotionInterpolation;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.MovingPlatform;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.*;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.*;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.*;

public class InvertedBlock extends Entity {
    private static final EntityDataAccessor<Integer> STATE =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> UPPER_STATE =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Optional<UUID>> OWNER =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Boolean> PUNTABLE =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> HEAVEN_PLATFORM =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.BOOLEAN);
    private UUID owner;
    private UUID damageGroup = UUID.randomUUID();
    private boolean real, launched, falling, lightDropPending;
    private boolean gridHover, formingRow;
    private List<ItemStack> distortionDrops;
    private int distortionExperience;
    private int age;
    private final MotionInterpolation interpolation = new MotionInterpolation();
    private UUID risingTarget;
    private boolean trap, captured, shatterOnLoad;
    private int trapIndex;
    private Vec3 strikeStart;
    private boolean strikeHit;
    private int shatterTicks;
    private static final EntityDataAccessor<Boolean> HOVER =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Optional<BlockPos>> SOLID_POSITION =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);

    public void damageGroup(UUID group) {
        damageGroup = group;
    }

    public float collisionDamage(LivingEntity user, LivingEntity target) {
        int count = 0;
        if (MainUtil.getReducedDamage(target)) {
            var data = Services.PLATFORM.entityData(target);
            long now = level().getGameTime();
            if (data.hasUUID("cmoon_panel_group") && damageGroup.equals(data.getUUID("cmoon_panel_group"))
                    && now <= data.getLong("cmoon_panel_until")) count = data.getInt("cmoon_panel_hits");
            data.putUUID("cmoon_panel_group", damageGroup);
            data.putInt("cmoon_panel_hits", Math.min(4, count + 1));
            data.putLong("cmoon_panel_until", now + 160);
        }
        return getCollisionStrength(user, target, 4, Balance.panelVolleyDamage(count, true));
    }

    public boolean freeHover() {
        return entityData.get(HOVER) || entityData.get(SOLID_POSITION).isPresent();
    }

    private void clearHover() {
        entityData.set(HOVER, false);
        entityData.set(SOLID_POSITION, Optional.empty());
    }

    private static final EntityDataAccessor<Byte> POSE =
            SynchedEntityData.defineId(InvertedBlock.class, EntityDataSerializers.BYTE);

    public byte visualPose() {
        return entityData.get(POSE);
    }

    public void aimRise(LivingEntity target, boolean trap, int index) {
        clearHover();
        this.strikeStart = position();
        this.strikeHit = false;
        this.noPhysics = true;
        this.risingTarget = target.getUUID();
        this.trap = trap;
        this.trapIndex = index;
        entityData.set(POSE, (byte) (trap ? index + 1 : 5));
    }

    public boolean captures(UUID target) {
        return trap && !launched && !falling && age < 45 && target.equals(risingTarget);
    }

    public void confirmCapture() {
        captured = trap && risingTarget != null && !launched && !falling;
    }

    public void releaseCapture() {
        if (!trap) return;
        if (captured && !launched && !falling) {
            shatterCapture();
            return;
        }
        trap = false;
        risingTarget = null;
        entityData.set(POSE, (byte) 0);
        if (gridHover && hoverTarget != null) return;
        double height = hoverTarget != null && hoverTarget.y > source.getY() ? hoverTarget.y : source.getY() + 1.95;
        hoverTarget = new Vec3(getX(), Math.max(getY(), height), getZ());
    }

    private void shatterCapture() {
        if (isRemoved() || !(level() instanceof ServerLevel level)) return;
        trap = false;
        captured = false;
        risingTarget = null;
        entityData.set(POSE, (byte) 0);
        clearHover();
        BlockState block = state();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, block), getX(), getY() + .45, getZ(), 28, .35,
                .3, .35, .08);
        level.playSound(null, getX(), getY(), getZ(), block.getSoundType().getBreakSound(), SoundSource.BLOCKS, .65f,
                1f);
        settle(false);
    }

    private void finishStrike() {
        risingTarget = null;
        entityData.set(POSE, (byte) 0);
        hoverTarget = position();
    }

    private Vec3 hoverTarget;

    public static void arrangeRow(List<InvertedBlock> panels, Vec3 center, Direction right) {
        if (panels.size() < 2) return;
        Vec3 across = Vec3.atLowerCornerOf(right.getNormal());
        double height = panels.stream().mapToDouble(panel -> panel.hoverTarget.y).max().orElseThrow();
        panels.sort(Comparator.comparingDouble(panel -> panel.position().dot(across)));

        List<Vec3> destinations = new ArrayList<>(panels.size());
        for (int i = 0; i < panels.size(); i++) {
            InvertedBlock panel = panels.get(i);
            Vec3 offset = across.scale((i - (panels.size() - 1) / 2.0) * 1.6);
            Vec3 slot = Vec3.atBottomCenterOf(BlockPos.containing(center.x + offset.x, height, center.z + offset.z));
            Vec3 raised = new Vec3(panel.getX(), height, panel.getZ());
            AABB sweep = panel.getBoundingBox().move(raised.subtract(panel.position()))
                    .expandTowards(slot.subtract(raised));
            if (panel.level().getBlockCollisions(panel, sweep).iterator().hasNext()) return;
            destinations.add(slot);
        }
        for (int i = 0; i < panels.size(); i++) {
            InvertedBlock panel = panels.get(i);
            panel.hoverTarget = destinations.get(i);
            panel.formingRow = true;
            panel.setDeltaMovement(Vec3.ZERO);
        }
    }

    private BlockPos source = BlockPos.ZERO;
    private final Set<UUID> hit = new HashSet<>();

    public InvertedBlock(EntityType<? extends InvertedBlock> type, Level world) {
        super(type, world);
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(UPPER_STATE, -1);
        entityData.define(HOVER, false);
        entityData.define(SOLID_POSITION, Optional.empty());
        entityData.define(OWNER, Optional.empty());
        entityData.define(PUNTABLE, false);
        entityData.define(HEAVEN_PLATFORM, false);
        entityData.define(STATE, Block.getId(Blocks.STONE.defaultBlockState()));
        entityData.define(POSE, (byte) 0);
    }

    public BlockState state() {
        return Block.stateById(entityData.get(STATE));
    }

    public BlockState upperState() {
        int id = entityData.get(UPPER_STATE);
        return id < 0 ? null : Block.stateById(id);
    }

    public float structureHeight() {
        return upperState() == null ? 1 : 2;
    }

    @Override
    public AABB getBoundingBoxForCulling() {
        return visualPose() == 6 && upperState() != null
                ? getBoundingBox().minmax(new AABB(getX() - .5, getY(), getZ() - .5,
                getX() + .5, getY() + 2, getZ() + .5)) : super.getBoundingBoxForCulling();
    }

    @Override
    public boolean isPickable() {
        return !isHeavenPlatform();
    }

    @Override
    public boolean canBeCollidedWith() {
        return isAlive() && freeHover() && visualPose() == 0;
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        if (gridHover && !freeHover() && !falling && !launched && entity instanceof InvertedBlock panel
                && damageGroup.equals(panel.damageGroup)) return false;
        return super.canCollideWith(entity);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (!level().isClientSide) return;
        if (key.equals(SOLID_POSITION)) {
            // The final position and collision arrive in the same update
            entityData.get(SOLID_POSITION).ifPresent(pos -> {
                Vec3 location = Vec3.atBottomCenterOf(pos);
                interpolation.accept(position(), location, 1, true);
                setPos(location);
            });
        } else if (key.equals(HOVER) && entityData.get(HOVER)) {
            // Finish the rise before the client uses the block as support
            setPos(interpolation.finish(position()));
        }
    }

    @Override
    public boolean isAttackable() {
        return !isHeavenPlatform();
    }

    public boolean isHeavenPlatform() {
        return entityData.get(HEAVEN_PLATFORM);
    }

    public void moveHeavenPlatform(double height) {
        if (state().isAir()) {
            setPos(getX(), getY() + height, getZ());
            return;
        }
        move(MoverType.SELF, new Vec3(0, height, 0));
    }

    @Override
    protected void positionRider(Entity rider, MoveFunction move) {
        if (isHeavenPlatform() && hasPassenger(rider)) {
            var shape = state().getCollisionShape(level(), blockPosition());
            double top = shape.isEmpty() ? 1 : shape.max(Direction.Axis.Y);
            move.accept(rider, getX(), getY() + top, getZ());
        } else {
            super.positionRider(rider, move);
        }
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity rider) {
        return isHeavenPlatform() ? rider.position() : super.getDismountLocationForPassenger(rider);
    }

    public void releaseHeavenPlatform() {
        if (isHeavenPlatform()) {
            ejectPassengers();
            if (state().isAir()) {
                discard();
                return;
            }
            entityData.set(HEAVEN_PLATFORM, false);
            beginFalling();
        }
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return Services.PLATFORM.spawnPacket(this);
    }

    public static boolean isInvertibleLight(BlockState state) {
        if (state.isAir() || isOre(state)) return false;
        return state.getBlock() instanceof DoorBlock || state.getBlock() instanceof TrapDoorBlock
                || ConfigBlocks.matches(state) || state.is(Blocks.LANTERN) || state.is(Blocks.SOUL_LANTERN)
                || state.is(Blocks.TORCH) || state.is(Blocks.WALL_TORCH) || state.is(Blocks.SOUL_TORCH)
                || state.is(Blocks.SOUL_WALL_TORCH) || state.is(Blocks.REDSTONE_LAMP)
                || state.is(Blocks.IRON_BARS) || state.is(Blocks.CHAIN);
    }

    private static List<BlockPos> distortionParts(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof DoorBlock) {
            var half = state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF);
            BlockPos other = pos.relative(half == DoubleBlockHalf.LOWER ? Direction.UP : Direction.DOWN);
            if (level.hasChunkAt(other) && level.getBlockState(other).is(state.getBlock())
                    && level.getBlockState(other).getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) != half)
                return half == DoubleBlockHalf.LOWER
                        ? List.of(pos.immutable(), other.immutable()) : List.of(other.immutable(), pos.immutable());
        }
        return List.of(pos.immutable());
    }

    public static BlockPos distortionOrigin(Level level, BlockPos pos) {
        return distortionParts(level, pos).get(0);
    }

    public enum SurfaceAction {
        SKIP, DISTORT, LIFT
    }

    public static SurfaceAction surfaceAction(LivingEntity user, BlockPos pos) {
        if (!(user.level() instanceof ServerLevel level) || !level.hasChunkAt(pos)) return SurfaceAction.SKIP;
        BlockState state = level.getBlockState(pos);
        if (isOre(state) ? canMineOre(user, state) : isInvertibleLight(state)) {
            return canInvertLight(user, pos) ? SurfaceAction.DISTORT : SurfaceAction.SKIP;
        }
        return canLift(user, pos) ? SurfaceAction.LIFT : SurfaceAction.SKIP;
    }

    private static boolean canMineOre(LivingEntity user, BlockState state) {
        return HeavenPlan.oreDistortionEnabled()
                && (!HeavenPlan.oreDistortionRequiresPickaxe() || hasOrePickaxe(user, state));
    }

    private static boolean canInvertLight(LivingEntity user, BlockPos pos) {
        if (!(user.level() instanceof ServerLevel level) || !level.hasChunkAt(pos)) return false;
        for (BlockPos part : distortionParts(level, pos)) {
            BlockState state = level.getBlockState(part);
            if (state.isAir() || !state.getFluidState().isEmpty() || !canBreak(level, user, part, state)) return false;
        }
        return true;
    }

    public static boolean invertLight(LivingEntity user, BlockPos p) {
        if (!canInvertLight(user, p) || !(user.level() instanceof ServerLevel level)) return false;
        List<BlockPos> parts = distortionParts(level, p);
        List<BlockState> states = parts.stream().map(level::getBlockState).toList();
        InvertedBlock prop = ModEntities.C_MOON_INVERTED_BLOCK.create(level);
        if (prop == null) return false;
        prop.owner = user.getUUID();
        prop.source = parts.get(0);
        prop.noPhysics = true;
        prop.entityData.set(STATE, Block.getId(states.get(0)));
        if (parts.size() == 2) prop.entityData.set(UPPER_STATE, Block.getId(states.get(1)));
        prop.entityData.set(POSE, (byte) 6);
        prop.setPos(Vec3.atBottomCenterOf(prop.source));
        boolean realRemoval = MainUtil.getIsGamemodeApproriateForGrief(user);
        if (realRemoval) {
            prop.distortionDrops = new ArrayList<>();
            boolean removed = false;
            for (int i = 0; i < parts.size(); i++) {
                BlockPos part = parts.get(i);
                BlockState state = states.get(i);
                if (!level.getBlockState(part).is(state.getBlock())) continue;

                // Save this block's loot before removing it
                var drops = blockLoot(state, level, part, level.getBlockEntity(part), user);
                if (level.destroyBlock(part, false, user)) {
                    removed = true;
                    prop.distortionDrops.addAll(drops);
                    prop.distortionExperience += blockExperience(state, level, part, user);
                }
            }
            if (!removed) return false;
            prop.lightDropPending = true;
        }
        level.addFreshEntity(prop);
        for (int i = 0; i < parts.size(); i++) {
            Vec3 center = Vec3.atCenterOf(parts.get(i));
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, states.get(i)),
                    center.x, center.y, center.z, 10, .12, .12, .12, .015);
        }
        return true;
    }

    private void finishLight() {
        if (lightDropPending && level() instanceof ServerLevel server) {
            lightDropPending = false;
            dropHarvest(server, source, owner == null ? null : server.getEntity(owner));
        }
        discard();
    }

    private static boolean canBreak(ServerLevel level, Entity user, BlockPos pos, BlockState state) {
        return !ConfigBlocks.isProtectedBlock(state) && ClaimsCheck.canBreakBlock(level, user, pos)
                && (!(user instanceof ServerPlayer player) || level.mayInteract(player, pos)
                && Services.PLATFORM.allowBlockBreak(level, pos, state, player));
    }

    private static boolean canLift(LivingEntity user, BlockPos pos) {
        if (!(user.level() instanceof ServerLevel level) || !level.hasChunkAt(pos)
                || user.distanceToSqr(Vec3.atCenterOf(pos)) > 38 * 38) return false;
        BlockState s = user.level().getBlockState(pos);
        if (s.isAir() || isInvertibleLight(s) || !s.getFluidState().isEmpty()) return false;
        if (s.getBlock() instanceof FarmBlock) {
            BlockState above = user.level().getBlockState(pos.above());
            if (above.is(BlockTags.CROPS) || above.getBlock() instanceof BushBlock) return false;
        } else if (!(s.getBlock() instanceof DirtPathBlock) && !s.is(Blocks.SOUL_SAND) && !s.is(Blocks.MUD)
                && !s.isCollisionShapeFullBlock(user.level(), pos)) return false;
        if (user.level().getBlockEntity(pos) != null
                && !(user.level().getBlockEntity(pos) instanceof BrushableBlockEntity)) return false;
        return canBreak(level, user, pos, s);
    }

    private static boolean isOre(BlockState state) {
        return state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)
                || state.is(Blocks.IRON_ORE) || state.is(Blocks.DEEPSLATE_IRON_ORE)
                || state.is(Blocks.COPPER_ORE) || state.is(Blocks.DEEPSLATE_COPPER_ORE)
                || state.is(Blocks.GOLD_ORE) || state.is(Blocks.DEEPSLATE_GOLD_ORE)
                || state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)
                || state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)
                || state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)
                || state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)
                || state.is(Blocks.NETHER_GOLD_ORE) || state.is(Blocks.NETHER_QUARTZ_ORE)
                || state.is(Blocks.ANCIENT_DEBRIS);
    }

    private static boolean hasOrePickaxe(LivingEntity user, BlockState ore) {
        if (!ore.requiresCorrectToolForDrops()) return true;
        if (!(user instanceof Player player)) return false;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(ItemTags.PICKAXES) && stack.isCorrectToolForDrops(ore)) return true;
        }
        return false;
    }

    public static InvertedBlock raise(
            LivingEntity user, BlockPos p, boolean ceiling, boolean large, Direction rise, double casterY) {
        return raise(user, p, ceiling, large, rise, casterY, false);
    }

    public static InvertedBlock raiseForHeaven(ServerPlayer player, BlockPos pos) {
        if (player.level().getBlockEntity(pos) != null) return null;
        return raise(player, pos, false, false, Direction.UP, player.getY(), true);
    }

    public static InvertedBlock createHeavenLift(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        InvertedBlock lift = ModEntities.C_MOON_INVERTED_BLOCK.create(level);
        if (lift == null) return null;

        // An air platform carries the player without moving any world blocks
        lift.entityData.set(HEAVEN_PLATFORM, true);
        lift.entityData.set(STATE, Block.getId(Blocks.AIR.defaultBlockState()));
        lift.setPos(player.position().add(0, -1, 0));
        return level.addFreshEntity(lift) ? lift : null;
    }

    private static InvertedBlock raise(LivingEntity user, BlockPos p, boolean ceiling, boolean large,
            Direction rise, double casterY, boolean heavenPlatform) {
        if (!(user.level() instanceof ServerLevel level) || !canLift(user, p)) return null;
        BlockState state = level.getBlockState(p);
        boolean real = MainUtil.getIsGamemodeApproriateForGrief(user);
        if (level.getBlockEntity(p) instanceof BrushableBlockEntity brush) {
            if (!real || !(user instanceof ServerPlayer player)) return null;
            for (int i = 0; i < 10 && level.getBlockEntity(p) == brush; i++)
                brush.brush(level.getGameTime() + i * 12, player, Direction.UP);
            state = level.getBlockState(p);
            if (state.hasBlockEntity()) return null;
        }
        if (!heavenPlatform && real && state.is(Blocks.END_STONE)) state = Blocks.STONE.defaultBlockState();
        InvertedBlock block = ModEntities.C_MOON_INVERTED_BLOCK.create(level);
        if (block == null) return null;
        block.owner = user.getUUID();
        block.entityData.set(OWNER, Optional.of(block.owner));
        block.entityData.set(PUNTABLE, !ceiling && !heavenPlatform);
        block.entityData.set(HEAVEN_PLATFORM, heavenPlatform);
        block.real = real;
        block.source = p.immutable();
        block.entityData.set(STATE, Block.getId(state));
        block.gridHover = large && !ceiling;
        block.setPos(Vec3.atBottomCenterOf(p));
        if (rise.getAxis().isHorizontal()) {
            Vec3 outward = Vec3.atLowerCornerOf(rise.getNormal());
            block.setPos(block.position().add(outward));
            if (!level.noCollision(block, block.getBoundingBox())) return null;
            block.hoverTarget = block.position().add(outward.scale(block.gridHover ? 1 : .95));
        } else if (!ceiling && !heavenPlatform) {
            double height = PanelMotion.hoverY(p.getY(), casterY);
            block.hoverTarget = new Vec3(block.getX(), block.gridHover ? Math.round(height) : height, block.getZ());
        }
        if (real) {
            block.distortionDrops = blockLoot(state, level, p, null, user);
            if (!level.setBlock(p, Blocks.AIR.defaultBlockState(), 3)) return null;
        }
        block.setDeltaMovement(0, heavenPlatform ? 0 : ceiling ? -.45 : .18, 0);
        block.falling = ceiling;
        if (level.addFreshEntity(block)) return block;
        if (real) level.setBlock(p, state, Block.UPDATE_ALL);
        return null;
    }

    public boolean canLaunchBy(LivingEntity attacker) {
        return entityData.get(OWNER).filter(attacker.getUUID()::equals).isPresent() && entityData.get(PUNTABLE)
                && visualPose() != 6;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isHeavenPlatform()) return false;
        if (!(level() instanceof ServerLevel server)) return true;
        if (isRemoved() || source.getDirectEntity() == null && !source.is(DamageTypeTags.IS_EXPLOSION)) return false;

        Entity actor = source.getEntity();
        if (actor instanceof StandEntity stand) actor = stand.getUser();
        PowersCMoon powers = actor instanceof LivingEntity attacker
                && ((StandUser) attacker).roundabout$getStandPowers() instanceof PowersCMoon c ? c : null;
        boolean standHit = powers != null && source.is(ModDamageTypes.STAND);
        boolean ownerPunch = powers != null && source.is(DamageTypes.PLAYER_ATTACK)
                && source.getDirectEntity() == actor;
        if ((standHit || ownerPunch) && actor instanceof LivingEntity attacker && canLaunchBy(attacker)) {
            launched = true;
            entityData.set(PUNTABLE, false);
            captured = false;
            trap = false;
            noPhysics = false;
            clearHover();
            risingTarget = null;
            hoverTarget = null;
            entityData.set(POSE, (byte) 0);
            setDeltaMovement(powers.blockLaunchLook().normalize().scale(1.15));
            age = Math.max(age, 20);
            hasImpulse = true;
            playStandImpact(powers);
            shatterTicks = 0;
            return true;
        }

        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state()), getX(), getY() + .4, getZ(),
                18, .3, .3, .3, .06);
        if (standHit) playStandImpact(powers);
        else playBreakSound();
        if (visualPose() == 6) finishLight();
        else settle(false);
        return true;
    }

    private void playStandImpact(PowersCMoon powers) {
        level().playSound(null, getX(), getY(), getZ(), powers.isBarrageAttacking()
                ? ModSounds.C_MOON_BARRAGE_HIT_EVENT : ModSounds.C_MOON_HIT_1_EVENT, SoundSource.BLOCKS, .8f, 1f);
    }

    private void playBreakSound() {
        level().playSound(null, getX(), getY(), getZ(), state().getSoundType().getBreakSound(),
                SoundSource.BLOCKS, 1f, 1f);
    }

    @Override
    public void lerpTo(double x, double y, double z, float yaw, float pitch, int steps, boolean teleport) {
        if (!level().isClientSide) {
            super.lerpTo(x, y, z, yaw, pitch, steps, teleport);
            return;
        }
        if (entityData.get(SOLID_POSITION).isEmpty()) {
            interpolation.accept(position(), new Vec3(x, y, z), canBeCollidedWith() ? 1 : steps, teleport);
            if (interpolation.snapping()) setPos(interpolation.target());
        }
        setYRot(yaw);
        setXRot(pitch);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            Vec3 previous = position();
            AABB bounds = getBoundingBox();
            setPos(interpolation.step(previous));
            if (canBeCollidedWith()) carryStandingEntities(bounds, getY() - previous.y);
            return;
        }
        if (isHeavenPlatform()) {
            if (!(getFirstPassenger() instanceof ServerPlayer player) || !HeavenPlan.isAscending(player)) {
                releaseHeavenPlatform();
            }
            return;
        }
        if (shatterOnLoad) {
            shatterOnLoad = false;
            shatterCapture();
            return;
        }
        if (shatterTicks > 0 && --shatterTicks == 0) {
            shatterCapture();
            return;
        }
        age++;
        if (visualPose() == 6) {
            if (age >= LightCollapse.DURATION) finishLight();
            return;
        }
        if (!falling && age > 130) {
            beginFalling();
        }
        if (!falling && !launched) {
            LivingEntity target = risingTarget != null && level() instanceof ServerLevel sl
                    && sl.getEntity(risingTarget) instanceof LivingEntity living && living.isAlive() ? living : null;
            if (trap && (target == null || age >= 45)) {
                releaseCapture();
                if (isRemoved()) return;
            }
            if (target != null && !trap && risingTarget != null && age <= PanelMotion.STRIKE_TICKS) {
                Vec3 center = target.position().add(0, Math.max(0, target.getBbHeight() * .4 - .48), 0);
                Vec3 destination = PanelMotion.strike(strikeStart == null ? position() : strikeStart, center, age);
                Vec3 step = destination.subtract(position());
                setDeltaMovement(step.lengthSqr() > .36 ? step.normalize().scale(.6) : step);
            } else if (target != null && trap && age < 45) {
                Vec3 destination = PanelMotion.legSlot(target.position(), target.getBbWidth(), trapIndex);
                setDeltaMovement(destination.subtract(position()).scale(.3));
            } else if (hoverTarget != null && !freeHover()) {
                Vec3 to = hoverTarget.subtract(position());
                if (formingRow) {
                    Vec3 step = PanelMotion.rowStep(to, getDeltaMovement());
                    // Finish the rise first when a block obstructs the diagonal approach
                    if (step.y != 0 && step.horizontalDistanceSqr() > 0
                            && level().getBlockCollisions(this, getBoundingBox().expandTowards(step)).iterator().hasNext()) {
                        step = new Vec3(0, step.y, 0);
                    }
                    setDeltaMovement(step);
                } else {
                    if (gridHover && to.y > .0001) to = new Vec3(0, to.y, 0);
                    double length = to.length();
                    setDeltaMovement(length < .01 ? to : to.scale(Math.min(.3, length) / length));
                }
            } else if (age < 12) {
                double height = source.getY() + 1.95;
                setDeltaMovement(0, Math.max(0, Math.min(.26, height - getY())), 0);
            } else {
                setDeltaMovement(Vec3.ZERO);
            }
            if (age == 90) {
                beginFalling();
            }
        }
        if (falling) setDeltaMovement(getDeltaMovement().add(0, -.04, 0).scale(.98));
        boolean hovering = freeHover() && !falling && !launched;
        Vec3 velocity = getDeltaMovement();
        if (hovering && !gridHover) {
            double bob = Mechanics.hoverOffset(age, true) - Mechanics.hoverOffset(age - 1, true);
            velocity = new Vec3(0, bob, 0);
        }
        AABB bounds = getBoundingBox();
        Vec3 previous = position();
        clearSoftObstacles(velocity);
        move(MoverType.SELF, velocity);
        if (falling || launched) {
            BlockPos liquid = enteredLiquid(previous);
            if (liquid != null || getY() < level().getMinBuildHeight()) {
                settle(liquid != null ? liquid : BlockPos.containing(getX(), level().getMinBuildHeight(), getZ()), false);
                return;
            }
        }
        if (hovering && canBeCollidedWith()) carryStandingEntities(bounds, getY() - previous.y);
        if (!hovering && !falling && !launched && !trap && risingTarget == null && age >= 12
                && (hoverTarget == null || hoverTarget.distanceToSqr(position()) < 1.0E-8)
                && (!noPhysics || !level().getBlockCollisions(this, getBoundingBox()).iterator().hasNext())) {
            if (gridHover) {
                if (level().getBlockCollisions(this, getBoundingBox()).iterator().hasNext()
                        || !level().getEntitiesOfClass(LivingEntity.class, getBoundingBox(),
                        entity -> entity.isAlive() && !entity.isSpectator() && !entity.noPhysics).isEmpty()
                        || !level().getEntitiesOfClass(InvertedBlock.class, getBoundingBox(),
                        panel -> panel != this && panel.canBeCollidedWith()).isEmpty()) return;
                BlockPos pos = BlockPos.containing(position().add(0, .5, 0));
                setPos(Vec3.atBottomCenterOf(pos));
                entityData.set(SOLID_POSITION, Optional.of(pos));
                formingRow = false;
            } else {
                entityData.set(HOVER, true);
            }
            noPhysics = false;
        }
        if (!trap && risingTarget != null && !falling && !launched) {
            LivingEntity target = ((ServerLevel) level()).getEntity(risingTarget) instanceof LivingEntity t ? t : null;
            if (!strikeHit && target != null && target.isAlive() && age >= 6
                    && getBoundingBox().inflate(.08).intersects(target.getBoundingBox())) {
                        LivingEntity user =
                                owner != null && ((ServerLevel) level()).getEntity(owner) instanceof LivingEntity u ? u
                                : null;
                        if (user != null) {
                            if (DamageHandler.StandDamageEntity(
                                    target, getCollisionStrength(user, target, 2, 1), user))
                                MainUtil.makeBleed(target, 0, 80, user);
                            WorldHooks.blockBurst(target);
                        }
                        strikeHit = true;
                        shatterCapture();
                        return;
                    }
            if (target == null || !target.isAlive() || age >= PanelMotion.STRIKE_TICKS) finishStrike();
        }
        if ((launched || falling) && velocity.lengthSqr() > .02) {
            for (LivingEntity t : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(.15), t ->
                    !t.getUUID().equals(owner) && t.isAlive() && !(t instanceof StandEntity stand
                    && stand.getUser() != null && stand.getUser().getUUID().equals(owner)))) {
                        if (!hit.add(t.getUUID())) continue;
                        LivingEntity user = owner == null ? null
                                : ((ServerLevel) level()).getEntity(owner) instanceof LivingEntity l ? l : null;
                        if (user != null) {
                            if (DamageHandler.StandDamageEntity(t, collisionDamage(user, t), user))
                                MainUtil.makeBleed(t, 0, 60, user);
                        }
                        WorldHooks.blockBurst(t);
                    }
        }
        if (falling || launched) {
            if (onGround() || verticalCollision && velocity.y < 0) {
                land();
            } else if (launched && (horizontalCollision || verticalCollision)) {
                beginFalling();
            }
        }
    }

    private void beginFalling() {
        falling = true;
        launched = false;
        risingTarget = null;
        hoverTarget = null;
        clearHover();
        entityData.set(PUNTABLE, false);
        entityData.set(POSE, (byte) 0);
        noPhysics = false;
        setDeltaMovement(0, -.06, 0);
    }

    private BlockPos enteredLiquid(Vec3 previous) {
        Vec3 feet = position().add(0, .001, 0);
        BlockPos pos = BlockPos.containing(feet);
        if (!level().getFluidState(pos).isEmpty()) return pos;
        // A thrown block can cross liquid entirely within one tick
        BlockHitResult hit = level().clip(new ClipContext(previous.add(0, .001, 0), feet,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, this));
        BlockPos crossed = hit.getBlockPos();
        return hit.getType() == HitResult.Type.BLOCK && !level().getFluidState(crossed).isEmpty()
                && FallingBlock.isFree(level().getBlockState(crossed)) ? crossed : null;
    }

    private void land() {
        BlockPos pos = BlockPos.containing(position().add(0, .001, 0));
        BlockState atFeet = level().getBlockState(pos);
        if (!FallingBlock.isFree(atFeet) && !atFeet.getCollisionShape(level(), pos).isEmpty()) {
            pos = pos.above();
        }
        BlockPos below = pos.below();
        BlockState support = level().getBlockState(below);
        settle(pos, !FallingBlock.isFree(support) && !support.getCollisionShape(level(), below).isEmpty());
    }

    private void carryStandingEntities(AABB previous, double vertical) {
        if (Math.abs(vertical) < 1.0E-5 || Math.abs(vertical) > .1) return;
        Vec3 movement = new Vec3(0, vertical, 0);
        for (LivingEntity rider : MovingPlatform.riders(this, previous.inflate(.06))) {
            if (!rider.isAlive() || !rider.canCollideWith(this)) continue;
            Direction gravity = GravityAPI.getGravityDirection(rider);
            if (!rider.onGround() || rider.getDeltaMovement().y > .08
                    || !restsOnPanel(rider.getBoundingBox(), previous, gravity, .06)) continue;
            MovingPlatform.moveRider(rider, movement);
            if (restsOnPanel(rider.getBoundingBox(), getBoundingBox(), gravity, .04)) {
                rider.setOnGround(true);
            }
        }
    }

    static boolean restsOnPanel(AABB rider, AABB panel, Direction gravity, double reach) {
        double gap = supportGap(rider, panel, gravity);
        Direction.Axis axis = gravity.getAxis();
        return gap >= -.04 && gap < reach && panel.intersects(rider.inflate(
                axis == Direction.Axis.X ? reach : 0, axis == Direction.Axis.Y ? reach : 0,
                axis == Direction.Axis.Z ? reach : 0));
    }

    private static double supportGap(AABB rider, AABB panel, Direction gravity) {
        Direction.Axis axis = gravity.getAxis();
        return gravity.getAxisDirection() == Direction.AxisDirection.POSITIVE
                ? panel.min(axis) - rider.max(axis) : rider.min(axis) - panel.max(axis);
    }

    private static List<InvertedBlock> solidPanelsNear(Entity rider, AABB bounds) {
        return rider.level().getEntitiesOfClass(InvertedBlock.class, bounds.inflate(.06), rider::canCollideWith);
    }

    public static boolean supports(Entity rider, Direction gravity) {
        AABB bounds = rider.getBoundingBox();
        for (InvertedBlock panel : solidPanelsNear(rider, bounds)) {
            if (restsOnPanel(bounds, panel.getBoundingBox(), gravity, .06)) return true;
        }
        return false;
    }

    public static Vec3 alignMovementToSupport(Entity rider, Vec3 destination, Direction gravity) {
        AABB requested = rider.getBoundingBox().move(destination.subtract(rider.position()));
        double clearance = 0;
        for (InvertedBlock panel : solidPanelsNear(rider, requested)) {
            AABB bounds = panel.getBoundingBox();
            if (requested.intersects(bounds) && restsOnPanel(requested, bounds, gravity, .04)) {
                clearance = Math.max(clearance, -supportGap(requested, bounds, gravity));
            }
        }
        // Keep the requested stride when interpolation puts the feet just inside a panel
        return clearance == 0 ? destination
                : destination.add(RotationUtil.vecPlayerToWorld(0, clearance + 1.0E-5, 0, gravity));
    }

    public static boolean softObstacle(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        float hardness = state.getDestroySpeed(level, pos);
        return !state.isAir() && state.getFluidState().isEmpty() && !state.hasBlockEntity() && hardness >= 0
                && hardness <= .1f && state.getCollisionShape(level, pos).isEmpty();
    }

    private void clearSoftObstacles(Vec3 movement) {
        if (!(level() instanceof ServerLevel level) || owner == null) return;
        Entity user = level.getEntity(owner);
        if (!(user instanceof LivingEntity living) || !MainUtil.getIsGamemodeApproriateForGrief(living)) return;
        AABB swept = getBoundingBox().expandTowards(movement).deflate(.001);
        for (BlockPos at : BlockPos.betweenClosed(BlockPos.containing(swept.minX, swept.minY, swept.minZ),
                BlockPos.containing(swept.maxX, swept.maxY, swept.maxZ))) {
            BlockPos pos = at.immutable();
            if (!level.hasChunkAt(pos) || !softObstacle(level, pos)) continue;
            BlockState state = level.getBlockState(pos);
            if (!canBreak(level, user, pos, state)) continue;
            level.destroyBlock(pos, false, user);
        }
    }

    private void settle(boolean place) {
        settle(blockPosition(), place);
    }

    private void settle(BlockPos pos, boolean place) {
        if (real && level() instanceof ServerLevel level) {
            Entity user = owner == null ? null : level.getEntity(owner);
            if (!place || !placeLandedBlock(level, pos, user)) {
                dropHarvest(level, pos, user);
            }
        }
        discard();
    }

    private boolean placeLandedBlock(ServerLevel level, BlockPos pos, Entity user) {
        BlockState destination = level.getBlockState(pos);
        BlockState block = state();
        boolean soft = softObstacle(level, pos);
        if (user == null || !destination.getFluidState().isEmpty() || !destination.canBeReplaced() && !soft
                || !block.canSurvive(level, pos)) return false;
        if (!ClaimsCheck.canPlaceBlock(level, user, pos, block)) return false;
        if (!destination.isAir() && !canBreak(level, user, pos, destination)) return false;
        if (user instanceof Player player && !level.mayInteract(player, pos)) return false;
        return Services.PLATFORM.allowBlockPlace(level, pos, user)
                && (!soft || level.destroyBlock(pos, false, user)) && level.setBlock(pos, block, Block.UPDATE_ALL);
    }

    private static List<ItemStack> blockLoot(BlockState state, ServerLevel level, BlockPos pos,
            BlockEntity blockEntity, Entity user) {
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS)
                || !level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)) {
            return List.of();
        }
        boolean gravityMinesOre = isOre(state) && HeavenPlan.oreDistortionEnabled()
                && !HeavenPlan.oreDistortionRequiresPickaxe();
        if (user instanceof LivingEntity living && !gravityMinesOre
                && !MainUtil.canMineWithAnyInventoryTool(living, state)) {
            return List.of();
        }
        ItemStack tool = findHarvestTool(user, state);
        return Block.getDrops(state, level, pos, blockEntity, user, tool);
    }

    private static ItemStack findHarvestTool(Entity user, BlockState state) {
        if (!(user instanceof Player player)) return ItemStack.EMPTY;
        for (ItemStack stack : player.getInventory().items) {
            if (!stack.isEmpty() && stack.isCorrectToolForDrops(state)) return stack;
        }
        for (ItemStack stack : player.getInventory().offhand) {
            if (!stack.isEmpty() && stack.isCorrectToolForDrops(state)) return stack;
        }
        if (isOre(state) && HeavenPlan.oreDistortionEnabled()
                && !HeavenPlan.oreDistortionRequiresPickaxe()) {
            return new ItemStack(Items.NETHERITE_PICKAXE);
        }
        return ItemStack.EMPTY;
    }

    private static int blockExperience(BlockState state, ServerLevel level, BlockPos pos, Entity user) {
        if (!isOre(state) || !level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS)
                || !level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)) {
            return 0;
        }
        if (!HeavenPlan.oreDistortionEnabled() || HeavenPlan.oreDistortionRequiresPickaxe()
                && (!(user instanceof LivingEntity living) || !hasOrePickaxe(living, state))) return 0;
        ItemStack tool = findHarvestTool(user, state);
        if (tool.isEmpty()) return 0;
        int silkTouch = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SILK_TOUCH, tool);
        if (silkTouch > 0) return 0;
        int minimum = 0;
        int maximum = 0;
        if (state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)) maximum = 2;
        else if (state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)
                || state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)) {
            minimum = 3;
            maximum = 7;
        } else if (state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)
                || state.is(Blocks.NETHER_QUARTZ_ORE)) {
            minimum = 2;
            maximum = 5;
        } else if (state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)) {
            minimum = 1;
            maximum = 5;
        } else if (state.is(Blocks.NETHER_GOLD_ORE)) maximum = 1;
        return maximum == 0 ? 0 : minimum + level.random.nextInt(maximum - minimum + 1);
    }

    private void dropHarvest(ServerLevel level, BlockPos pos, Entity user) {
        if (!level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)) return;
        var drops = distortionDrops == null ? blockLoot(state(), level, pos, null, user) : distortionDrops;
        for (ItemStack stack : drops) Block.popResource(level, pos, stack);
        if (distortionExperience > 0) {
            ExperienceOrb.award(level, Vec3.atCenterOf(pos), distortionExperience);
            distortionExperience = 0;
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag t) {
        if (hoverTarget != null) {
            t.putDouble("HoverX", hoverTarget.x);
            t.putDouble("HoverY", hoverTarget.y);
            t.putDouble("HoverZ", hoverTarget.z);
        }
        t.put("Block", NbtUtils.writeBlockState(state()));
        if (upperState() != null) t.put("UpperBlock", NbtUtils.writeBlockState(upperState()));
        if (owner != null) t.putUUID("Owner", owner);
        t.putUUID("DamageGroup", damageGroup);
        t.putBoolean("Real", real);
        t.putBoolean("LightDropPending", lightDropPending);
        t.putInt("DistortionExperience", distortionExperience);
        if (distortionDrops != null) {
            ListTag drops = new ListTag();
            for (ItemStack stack : distortionDrops) drops.add(stack.save(new CompoundTag()));
            t.put("DistortionDrops", drops);
        }
        t.putBoolean("LightCollapse", visualPose() == 6);
        t.putBoolean("Launched", launched);
        t.putBoolean("Falling", falling);
        t.putBoolean("HeavenPlatform", isHeavenPlatform());
        t.putBoolean("GridHover", gridHover);
        t.putBoolean("FormingRow", formingRow);
        t.putInt("Age", age);
        t.putBoolean("Trap", trap);
        t.putBoolean("Captured", captured || shatterOnLoad);
        t.putInt("TrapIndex", trapIndex);
        t.putBoolean("StrikeHit", strikeHit);
        t.putInt("ShatterTicks", shatterTicks);
        if (strikeStart != null) {
            t.putDouble("StrikeX", strikeStart.x);
            t.putDouble("StrikeY", strikeStart.y);
            t.putDouble("StrikeZ", strikeStart.z);
        }
        if (risingTarget != null) t.putUUID("RisingTarget", risingTarget);
        t.putLong("Source", source.asLong());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag t) {
        entityData.set(HEAVEN_PLATFORM, t.getBoolean("HeavenPlatform"));
        gridHover = t.getBoolean("GridHover");
        formingRow = t.getBoolean("FormingRow");
        hoverTarget = t.contains("HoverX")
                ? new Vec3(t.getDouble("HoverX"), t.getDouble("HoverY"), t.getDouble("HoverZ")) : null;
        entityData.set(STATE, Block.getId(NbtUtils.readBlockState(level().holderLookup(Registries.BLOCK),
                t.getCompound("Block"))));
        entityData.set(UPPER_STATE, -1);
        if (t.contains("UpperBlock", Tag.TAG_COMPOUND) && state().getBlock() instanceof DoorBlock) {
            BlockState upper = NbtUtils.readBlockState(
                    level().holderLookup(Registries.BLOCK), t.getCompound("UpperBlock"));
            if (upper.is(state().getBlock()) && upper.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF)
                    == DoubleBlockHalf.UPPER) entityData.set(UPPER_STATE, Block.getId(upper));
        }
        owner = t.hasUUID("Owner") ? t.getUUID("Owner") : null;
        damageGroup = t.hasUUID("DamageGroup") ? t.getUUID("DamageGroup") : UUID.randomUUID();
        real = t.getBoolean("Real");
        lightDropPending = t.getBoolean("LightDropPending");
        distortionExperience = Math.max(0, t.getInt("DistortionExperience"));
        distortionDrops = null;
        if (t.contains("DistortionDrops", Tag.TAG_LIST)) {
            distortionDrops = new ArrayList<>();
            ListTag drops = t.getList("DistortionDrops", Tag.TAG_COMPOUND);
            for (int i = 0; i < Math.min(4096, drops.size()); i++)
                distortionDrops.add(ItemStack.of(drops.getCompound(i)));
        }
        launched = t.getBoolean("Launched");
        falling = t.getBoolean("Falling");
        entityData.set(OWNER, Optional.ofNullable(owner));
        entityData.set(PUNTABLE, owner != null && !launched && !falling);
        age = t.getInt("Age");
        trap = t.getBoolean("Trap");
        captured = false;
        shatterOnLoad = t.getBoolean("Captured");
        trapIndex = t.getInt("TrapIndex");
        strikeHit = t.getBoolean("StrikeHit");
        shatterTicks = Math.max(0, Math.min(20, t.getInt("ShatterTicks")));
        strikeStart = t.contains("StrikeX")
                ? new Vec3(t.getDouble("StrikeX"), t.getDouble("StrikeY"), t.getDouble("StrikeZ")) : null;
        risingTarget = t.hasUUID("RisingTarget") ? t.getUUID("RisingTarget") : null;
        entityData.set(POSE, (byte) (risingTarget == null ? 0 : trap ? trapIndex + 1 : 5));
        source = BlockPos.of(t.getLong("Source"));
        noPhysics = !launched && !falling && risingTarget != null;
        if (t.getBoolean("LightCollapse")) {
            entityData.set(POSE, (byte) 6);
            entityData.set(PUNTABLE, false);
            noPhysics = true;
        }
        if (trap) releaseCapture();
    }

    private float getCollisionStrength(LivingEntity user, LivingEntity target, float mobs, float players) {
        var powers = ((StandUser) user).roundabout$getStandPowers();
        if (powers instanceof PowersCMoon cmoon) return cmoon.getAbilityStrength(target, mobs, players);
        return MainUtil.getReducedDamage(target)
                ? players * (ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonAttackMultOnPlayers * .01f)
                : mobs * (ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonAttackMultOnMobs * .01f);
    }
}
