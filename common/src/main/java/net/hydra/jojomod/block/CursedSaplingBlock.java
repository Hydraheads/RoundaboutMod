package net.hydra.jojomod.block;

import net.hydra.jojomod.event.powers.heaven.HeavenPassword;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.networking.HeavenPasswordMessages;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CursedSaplingBlock extends BushBlock implements EntityBlock {
    public static final int EGG = 2;
    public static final int HATCHED = 3;
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, HATCHED);
    private static final VoxelShape BONE = box(5, 0, 5, 11, 6, 11);

    public CursedSaplingBlock() {
        super(BlockBehaviour.Properties.of().instabreak().noOcclusion()
                .sound(SoundType.BAMBOO_SAPLING).pushReaction(PushReaction.DESTROY));
        registerDefaultState(stateDefinition.any().setValue(STAGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState support = context.getLevel().getBlockState(context.getClickedPos().below());
        if (!GreenBabySaplingBlock.isPlantingSoil(support)) {
            return null;
        }
        return super.getStateForPlacement(context);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(STAGE) == 0 ? BONE : Shapes.block();
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(STAGE) == 0 ? Shapes.empty() : Shapes.block();
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CursedSaplingBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (!(level instanceof ServerLevel server) || type != ModBlocks.CURSED_SAPLING_BLOCK_ENTITY) {
            return null;
        }
        return (world, pos, block, sapling) -> ((CursedSaplingBlockEntity) sapling).tick(server);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder loot) {
        ItemStack drop = new ItemStack(ModItems.CURSED_BONE);
        if (loot.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof CursedSaplingBlockEntity sapling
                && !sapling.passwordLock().isEmpty()) {
            drop.getOrCreateTag().putString(HeavenPassword.LOCK_TAG, sapling.passwordLock());
        }
        return List.of(drop);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof CursedSaplingBlockEntity sapling) {
            String lock = stack.hasCustomHoverName() ? HeavenPassword.lock(stack.getHoverName().getString())
                    : stack.getTag() == null ? "" : stack.getTag().getString(HeavenPassword.LOCK_TAG);
            sapling.setPasswordLock(lock);
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand,
            BlockHitResult hit) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        if (!(player instanceof ServerPlayer serverPlayer)
                || !(level.getBlockEntity(pos) instanceof CursedSaplingBlockEntity sapling)) {
            return InteractionResult.PASS;
        }
        if (sapling.isMature()) {
            if (sapling.passwordLock().isEmpty()) {
                if (harvest(serverPlayer, sapling, "") == HarvestResult.HARVESTED) {
                    player.swing(hand, true);
                }
            } else {
                HeavenPasswordMessages.open(serverPlayer, sapling);
            }
        } else {
            sapling.showProgress(serverPlayer);
        }
        return InteractionResult.CONSUME;
    }

    public static HarvestResult harvest(ServerPlayer player, CursedSaplingBlockEntity sapling, String password) {
        var level = player.serverLevel();
        BlockPos pos = sapling.getBlockPos();
        var inventory = player.getInventory();
        int slot = inventory.getFreeSlot();
        if (slot < 0) {
            return HarvestResult.INVENTORY_FULL;
        }
        if (!level.mayInteract(player, pos) || !level.getWorldBorder().isWithinBounds(pos)
                || !ClaimsCheck.canBreakBlock(level, player, pos)
                || !Services.PLATFORM.allowBlockBreak(level, pos, sapling.getBlockState(), player)
                || level.getBlockEntity(pos) != sapling) {
            return HarvestResult.UNAVAILABLE;
        }
        // A block-break listener can change the inventory before the egg is removed
        if (!inventory.getItem(slot).isEmpty()) {
            slot = inventory.getFreeSlot();
            if (slot < 0) {
                return HarvestResult.INVENTORY_FULL;
            }
        }
        if (!level.removeBlock(pos, false)) {
            return HarvestResult.UNAVAILABLE;
        }
        ItemStack baby = new ItemStack(ModItems.GREEN_BABY);
        HeavenPassword.setLyric(baby, password);
        inventory.setItem(slot, baby);
        player.containerMenu.broadcastChanges();
        level.levelEvent(2001, pos, Block.getId(Blocks.MOSS_BLOCK.defaultBlockState()));
        return HarvestResult.HARVESTED;
    }

    public enum HarvestResult {
        HARVESTED,
        INVENTORY_FULL,
        UNAVAILABLE
    }
}
