package net.hydra.jojomod.block;

import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.heaven.HeavenPassword;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class CursedSaplingBlockEntity extends BlockEntity {
    public static final String FIRST_INSPECTION = "heaven_plan.roundabout.first_inspection";
    private static final String SINNERS_REMAINING = "heaven_plan.roundabout.sinners_remaining";
    private static final int DEFAULT_SOULS_REQUIRED = 36;
    private static final int SOUL_RANGE = 10;
    private static final int[] GROWTH_HEIGHTS = {0, 1, -1, 2, -2, -3, -4, -5, -6};
    private static final int CARDINAL_REACH = 12;
    private static final int CARDINAL_HEIGHT = 6;
    private static final int ALL_CARDINAL_SIDES = 0b1111;
    private static final int GROWTH_RETRY_TICKS = 40;
    private static final String CARDINAL_GROWTH = "CardinalGrowth";
    private static final int WALL_VINE_REACH = 6;
    private static final int DIAGONAL_GROWTH_PERCENT = 35;
    private static final int FIRST_SOUL_SAPLING_PERCENT = 35;
    private static final int LATER_SOUL_SAPLING_PERCENT = 14;
    private static final int SMALL_TO_MEDIUM_PERCENT = 40;
    private static final int MEDIUM_TO_MATURE_PERCENT = 20;
    private static final int MATURE_TO_TALL_PERCENT = 30;
    private final List<SaplingSoulTrail> trails = new ArrayList<>();
    private final List<BlockPos> saplings = new ArrayList<>();
    private CompoundTag inspected = new CompoundTag();
    private int souls;
    private int cardinalGrowth;
    private final UUID unlockId = UUID.randomUUID();
    private String passwordLock = "";

    public CursedSaplingBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.CURSED_SAPLING_BLOCK_ENTITY, pos, state);
    }

    private int soulsRequired() {
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        return settings == null || settings.cursedBoneSoulsRequired == null
                ? DEFAULT_SOULS_REQUIRED : Math.max(2, settings.cursedBoneSoulsRequired);
    }

    public boolean isMature() {
        return souls >= soulsRequired();
    }

    public float babyScale() {
        if (souls < 2) {
            return 0;
        }
        int required = soulsRequired();
        return required <= 2 ? 1.0F : Mth.lerp((souls - 2) / (float) (required - 2), 0.12F, 1.0F);
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Souls", souls);
        return tag;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void showProgress(ServerPlayer player) {
        String id = player.getStringUUID();
        boolean first = !inspected.contains(id);
        if (first) {
            inspected.putBoolean(id, true);
            setChanged();
        }
        Component message = Component.translatable(first ? FIRST_INSPECTION : SINNERS_REMAINING,
                soulsRequired() - souls).withStyle(ChatFormatting.WHITE);
        player.displayClientMessage(message, true);
    }

    public static void collectSoul(LivingEntity victim, DamageSource source) {
        if (!(victim instanceof AbstractIllager || victim instanceof Witch)
                || !(victim.level() instanceof ServerLevel level)) {
            return;
        }
        boolean fell = source.is(DamageTypeTags.IS_FALL);
        Entity attacker = source.getEntity();
        if (attacker == null && fell) {
            attacker = victim.getKillCredit();
        }
        if (attacker instanceof StandEntity stand) {
            attacker = stand.getUser();
        }
        ServerPlayer killer = attacker instanceof ServerPlayer player ? player : null;
        if (killer == null && !fell) {
            return;
        }
        BlockPos origin = victim.blockPosition();
        double bestDistance = SOUL_RANGE * SOUL_RANGE;
        CursedSaplingBlockEntity nearest = null;
        for (int x = SectionPos.blockToSectionCoord(origin.getX() - SOUL_RANGE);
             x <= SectionPos.blockToSectionCoord(origin.getX() + SOUL_RANGE); x++) {
            for (int z = SectionPos.blockToSectionCoord(origin.getZ() - SOUL_RANGE);
                 z <= SectionPos.blockToSectionCoord(origin.getZ() + SOUL_RANGE); z++) {
                LevelChunk chunk = level.getChunkSource().getChunkNow(x, z);
                if (chunk == null) {
                    continue;
                }
                for (BlockEntity block : chunk.getBlockEntities().values()) {
                    // Reserve a slot for each soul still on its way
                    if (!(block instanceof CursedSaplingBlockEntity sapling) || sapling.isRemoved()
                            || sapling.souls + sapling.trails.size() >= sapling.soulsRequired()) {
                        continue;
                    }
                    double distance = Vec3.atBottomCenterOf(sapling.worldPosition).distanceToSqr(victim.position());
                    if (distance <= bestDistance && (nearest == null || distance < bestDistance)) {
                        bestDistance = distance;
                        nearest = sapling;
                    }
                }
            }
        }
        if (nearest != null) {
            nearest.trails.add(SaplingSoulTrail.create(level, origin, nearest.worldPosition,
                    killer == null ? null : killer.getUUID()));
            nearest.setChanged();
        }
    }

    public void tick(ServerLevel level) {
        tickSoulTrails(level);
        retryCardinalGrowth(level);
    }

    private void tickSoulTrails(ServerLevel level) {
        Iterator<SaplingSoulTrail> iterator = trails.iterator();
        while (iterator.hasNext()) {
            SaplingSoulTrail trail = iterator.next();
            if (trail.advance(level)) {
                iterator.remove();
                ServerPlayer player;
                if (trail.killer() == null) {
                    Vec3 center = Vec3.atCenterOf(worldPosition);
                    player = (ServerPlayer) level.getNearestPlayer(center.x, center.y, center.z, SOUL_RANGE, false);
                } else {
                    player = level.getServer().getPlayerList().getPlayer(trail.killer());
                }
                absorb(level, player);
            }
        }
    }

    private void retryCardinalGrowth(ServerLevel level) {
        if (isMature() && cardinalGrowth != ALL_CARDINAL_SIDES
                && Math.floorMod(level.getGameTime() + worldPosition.hashCode(), GROWTH_RETRY_TICKS) == 0) {
            Vec3 center = Vec3.atCenterOf(worldPosition);
            for (ServerPlayer player : level.players()) {
                if (player.isAlive() && player.position().closerThan(center, SOUL_RANGE)
                        && MainUtil.getIsGamemodeApproriateForGrief(player)) {
                    fillCardinalGaps(level, player);
                    if (cardinalGrowth == ALL_CARDINAL_SIDES) break;
                }
            }
        }
    }

    private void absorb(ServerLevel level, ServerPlayer killer) {
        BlockState state = getBlockState();
        int stage = souls + 1 >= soulsRequired() ? CursedSaplingBlock.HATCHED : CursedSaplingBlock.EGG;
        BlockState egg = state.setValue(CursedSaplingBlock.STAGE, stage);
        if (state != egg && killer != null && (killer.level() != level
                || !mayPlaceGrowth(level, killer, worldPosition, egg))) return;

        souls++;
        level.playSound(null, worldPosition, ModSounds.SINNER_SOUL_COLLECT_EVENT, SoundSource.BLOCKS, 1, 1);
        setChanged();
        if (state != egg) {
            level.setBlock(worldPosition, Block.pushEntitiesUp(state, egg, level, worldPosition), Block.UPDATE_ALL);
        } else {
            level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_CLIENTS);
        }
        if (killer != null && killer.level() == level && MainUtil.getIsGamemodeApproriateForGrief(killer)) {
            growAfterSoul(level, killer);
        }
    }

    private void growAfterSoul(ServerLevel level, ServerPlayer player) {
        if (souls == 1) {
            growFoundation(level, player);
        }
        // New saplings begin growing with the next soul
        advanceSaplings(level, player);
        spread(level, player);
        if (souls >= soulsRequired() - 1) {
            fillCardinalGaps(level, player);
        }
    }

    private void growFoundation(ServerLevel level, ServerPlayer player) {
        BlockPos pos = worldPosition.below();
        BlockState state = level.getBlockState(pos);
        if (!state.is(Blocks.MOSS_BLOCK) && level.getBlockEntity(pos) == null
                && state.getDestroySpeed(level, pos) >= 0 && level.mayInteract(player, pos)
                && ClaimsCheck.canBreakBlock(level, player, pos)
                && Services.PLATFORM.allowBlockBreak(level, pos, state, player)) {
            placeGrowth(level, player, pos, Blocks.MOSS_BLOCK.defaultBlockState());
        }
    }

    private void spread(ServerLevel level, ServerPlayer player) {
        int reach = 3 + souls / 4;
        RandomSource random = level.random;
        for (Direction outward : Direction.Plane.HORIZONTAL) {
            if (random.nextInt(4) != 0) {
                spreadBranch(level, player, outward, null, reach);
            }
            if (random.nextInt(100) < DIAGONAL_GROWTH_PERCENT) {
                spreadBranch(level, player, outward, outward.getClockWise(), reach);
            }
        }
    }

    private void spreadBranch(ServerLevel level, ServerPlayer player, Direction outward, @Nullable Direction diagonal, int reach) {
        RandomSource random = level.random;
        int roll = random.nextInt(10);
        int length = roll < 6 ? 1 : roll < 9 ? 2 : 3;
        BlockPos branch = worldPosition;
        int placed = 0;
        for (int distance = 0; distance < reach && placed < length; distance++) {
            placed += growWallVines(level, player, branch, outward, length - placed);
            BlockPos next = branch.relative(outward);
            if (diagonal != null && placed < length) {
                placed += growWallVines(level, player, next, diagonal, length - placed);
                next = next.relative(diagonal);
            }
            if (placed >= length) {
                break;
            }
            Direction bend = random.nextBoolean() ? outward.getClockWise() : outward.getCounterClockWise();
            BlockPos ground = distance > 0 && random.nextInt(3) == 0
                    ? growthPosition(level, next.relative(bend)) : null;
            if (ground == null) {
                ground = growthPosition(level, next);
            }
            if (ground == null) {
                ground = growthPosition(level, next.relative(bend));
            }
            if (ground == null) {
                break;
            }
            boolean vine = false;
            for (int y = branch.getY() - 1; y >= ground.getY(); y--) {
                vine |= growVine(level, player, ground.atY(y));
            }
            branch = ground;
            if (grow(level, player, ground) || vine) {
                placed++;
                if (random.nextInt(5) == 0) {
                    growVine(level, player, ground.above());
                }
            }
        }
    }

    private void advanceSaplings(ServerLevel level, ServerPlayer player) {
        Iterator<BlockPos> iterator = saplings.iterator();
        while (iterator.hasNext()) {
            BlockPos pos = iterator.next();
            if (!level.isLoaded(pos)) {
                continue;
            }
            BlockState current = level.getBlockState(pos);
            Block next;
            int chance;
            if (current.is(ModBlocks.SMALL_GREEN_BABY_SAPLING)) {
                next = ModBlocks.MEDIUM_GREEN_BABY_SAPLING;
                chance = SMALL_TO_MEDIUM_PERCENT;
            } else if (current.is(ModBlocks.MEDIUM_GREEN_BABY_SAPLING)) {
                next = ModBlocks.GREEN_BABY_SAPLING;
                chance = MEDIUM_TO_MATURE_PERCENT;
            } else if (current.is(ModBlocks.GREEN_BABY_SAPLING)) {
                if (level.random.nextInt(100) < MATURE_TO_TALL_PERCENT && growTallSapling(level, player, pos)) {
                    iterator.remove();
                }
                continue;
            } else {
                iterator.remove();
                continue;
            }
            if (level.random.nextInt(100) < chance) {
                placeGrowth(level, player, pos, next.defaultBlockState());
            }
        }
    }

    private boolean growTallSapling(ServerLevel level, ServerPlayer player, BlockPos pos) {
        BlockPos top = pos.above();
        BlockState tall = ModBlocks.TALL_GREEN_BABY_SAPLING.defaultBlockState();
        BlockState upper = tall.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER);
        if (level.isOutsideBuildHeight(top) || !level.isLoaded(top) || !level.isEmptyBlock(top)
                || !canPlaceGrowth(level, player, pos, tall)
                || !mayPlaceGrowth(level, player, top, upper)) {
            return false;
        }
        DoublePlantBlock.placeAt(level, tall, pos, Block.UPDATE_ALL);
        return true;
    }

    private void fillCardinalGaps(ServerLevel level, ServerPlayer player) {
        int covered = isMature() ? cardinalGrowth : 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            int bit = 1 << direction.get2DDataValue();
            if ((covered & bit) == 0 && ensureCardinalGrowth(level, player, direction)) {
                covered |= bit;
            }
        }
        if (isMature() && cardinalGrowth != covered) {
            cardinalGrowth = covered;
            setChanged();
        }
    }

    private boolean ensureCardinalGrowth(ServerLevel level, ServerPlayer player, Direction direction) {
        List<BlockPos> spots = new ArrayList<>();
        for (int distance = 1; distance <= CARDINAL_REACH; distance++) {
            BlockPos column = worldPosition.relative(direction, distance);
            for (int height = -CARDINAL_HEIGHT; height <= CARDINAL_HEIGHT; height++) {
                BlockPos pos = column.offset(0, height, 0);
                if (!level.isLoaded(pos)) {
                    continue;
                }
                BlockState state = level.getBlockState(pos);
                if (state.getBlock() instanceof GreenBabySaplingBlock || state.is(ModBlocks.TALL_GREEN_BABY_SAPLING)) {
                    return true;
                }
                if ((state.isAir() || state.is(Blocks.MOSS_CARPET))
                        && ModBlocks.SMALL_GREEN_BABY_SAPLING.defaultBlockState().canSurvive(level, pos)) {
                    spots.add(pos);
                }
            }
        }
        for (BlockPos spot : spots) {
            BlockState state = level.getBlockState(spot);
            if ((!state.is(Blocks.MOSS_CARPET) || ClaimsCheck.canBreakBlock(level, player, spot)
                    && Services.PLATFORM.allowBlockBreak(level, spot, state, player))
                    && plantSapling(level, player, spot)) {
                return true;
            }
        }
        return false;
    }

    private BlockPos growthPosition(ServerLevel level, BlockPos column) {
        for (int offset : GROWTH_HEIGHTS) {
            BlockPos pos = column.offset(0, offset, 0);
            if (level.isLoaded(pos) && level.isLoaded(pos.below())
                    && level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) {
                BlockState state = level.getBlockState(pos);
                if (state.isAir() || state.is(Blocks.MOSS_CARPET) || state.is(Blocks.VINE)
                        || state.getBlock() instanceof GreenBabySaplingBlock) {
                    return pos;
                }
            }
        }
        return null;
    }

    private boolean grow(ServerLevel level, ServerPlayer player, BlockPos pos) {
        if (!level.isLoaded(pos) || !level.isLoaded(pos.below()) || !level.isEmptyBlock(pos)
                || !level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) {
            return false;
        }
        int saplingChance = souls == 1 ? FIRST_SOUL_SAPLING_PERCENT : LATER_SOUL_SAPLING_PERCENT;
        if (level.random.nextInt(100) < saplingChance && plantSapling(level, player, pos)) {
            return true;
        }
        return placeGrowth(level, player, pos, Blocks.MOSS_CARPET.defaultBlockState());
    }

    private boolean plantSapling(ServerLevel level, ServerPlayer player, BlockPos pos) {
        if (!placeGrowth(level, player, pos, ModBlocks.SMALL_GREEN_BABY_SAPLING.defaultBlockState())) {
            return false;
        }
        saplings.add(pos.immutable());
        return true;
    }

    private int growWallVines(ServerLevel level, ServerPlayer player, BlockPos base, Direction face, int limit) {
        BlockPos wall = base.relative(face);
        if (!level.isLoaded(base) || !level.isLoaded(wall) || !VineBlock.isAcceptableNeighbour(level, wall, face)) {
            return 0;
        }
        BlockState baseState = level.getBlockState(base);
        if (!baseState.isAir() && !baseState.is(Blocks.VINE)) {
            base = base.above();
        }
        if (!level.isLoaded(base)) {
            return 0;
        }
        int placed = growVine(level, player, base, face) ? 1 : 0;
        if (!hasVineFace(level.getBlockState(base), face)) {
            return 0;
        }
        Direction first = level.random.nextBoolean() ? Direction.UP : Direction.DOWN;
        for (Direction vertical : List.of(first, first.getOpposite())) {
            for (int height = 1; height <= WALL_VINE_REACH && placed < limit; height++) {
                BlockPos pos = base.relative(vertical, height);
                if (!level.isLoaded(pos)) {
                    break;
                }
                if (growVine(level, player, pos, face)) {
                    placed++;
                } else if (!hasVineFace(level.getBlockState(pos), face)) {
                    break;
                }
            }
        }
        return placed;
    }

    private boolean growVine(ServerLevel level, ServerPlayer player, BlockPos pos) {
        for (Direction face : Direction.Plane.HORIZONTAL) {
            if (growVine(level, player, pos, face)) {
                return true;
            }
        }
        return false;
    }

    private boolean growVine(ServerLevel level, ServerPlayer player, BlockPos pos, Direction face) {
        if (!level.isLoaded(pos) || !level.isLoaded(pos.relative(face))) {
            return false;
        }
        BlockState current = level.getBlockState(pos);
        if (!current.isAir() && !current.is(Blocks.VINE)) {
            return false;
        }
        var attachment = VineBlock.getPropertyForFace(face);
        BlockState vine = current.isAir() ? Blocks.VINE.defaultBlockState() : current;
        boolean supported = VineBlock.isAcceptableNeighbour(level, pos.relative(face), face)
                || hasVineFace(level.getBlockState(pos.above()), face);
        return supported && !vine.getValue(attachment) && placeGrowth(level, player, pos, vine.setValue(attachment, true));
    }

    private static boolean hasVineFace(BlockState state, Direction face) {
        return state.is(Blocks.VINE) && state.getValue(VineBlock.getPropertyForFace(face));
    }

    private boolean placeGrowth(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state) {
        return canPlaceGrowth(level, player, pos, state) && level.setBlock(pos, state, Block.UPDATE_ALL);
    }

    private boolean canPlaceGrowth(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state) {
        return state.canSurvive(level, pos) && mayPlaceGrowth(level, player, pos, state);
    }

    private boolean mayPlaceGrowth(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state) {
        return level.getWorldBorder().isWithinBounds(pos) && level.mayInteract(player, pos)
                && ClaimsCheck.canPlaceBlock(level, player, pos, state)
                && Services.PLATFORM.allowBlockPlace(level, pos, player);
    }

    public UUID unlockId() {
        return unlockId;
    }

    public String passwordLock() {
        return passwordLock;
    }

    public void setPasswordLock(String lock) {
        passwordLock = lock;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("Souls", souls);
        tag.putInt(CARDINAL_GROWTH, cardinalGrowth);
        tag.put("Inspected", inspected.copy());
        ListTag grown = new ListTag();
        for (BlockPos pos : saplings) {
            grown.add(LongTag.valueOf(pos.asLong()));
        }
        tag.put("Saplings", grown);
        ListTag pending = new ListTag();
        for (SaplingSoulTrail trail : trails) {
            pending.add(trail.save());
        }
        tag.put("Trails", pending);
        if (!passwordLock.isEmpty()) {
            tag.putString(HeavenPassword.LOCK_TAG, passwordLock);
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        souls = Mth.clamp(tag.getInt("Souls"), 0, soulsRequired());
        cardinalGrowth = tag.contains(CARDINAL_GROWTH, Tag.TAG_INT)
                ? tag.getInt(CARDINAL_GROWTH) & ALL_CARDINAL_SIDES : isMature() ? ALL_CARDINAL_SIDES : 0;
        inspected = tag.getCompound("Inspected");
        saplings.clear();
        for (Tag pos : tag.getList("Saplings", Tag.TAG_LONG)) {
            saplings.add(BlockPos.of(((LongTag) pos).getAsLong()));
        }
        trails.clear();
        ListTag pending = tag.getList("Trails", Tag.TAG_COMPOUND);
        for (int i = 0; i < pending.size() && souls + i < soulsRequired(); i++) {
            trails.add(SaplingSoulTrail.load(pending.getCompound(i)));
        }
        passwordLock = tag.getString(HeavenPassword.LOCK_TAG);
        if (passwordLock.isEmpty() && tag.contains("CustomName", Tag.TAG_STRING)) {
            Component oldName = Component.Serializer.fromJson(tag.getString("CustomName"));
            if (oldName != null) {
                passwordLock = HeavenPassword.lock(oldName.getString());
            }
        }
    }
}
