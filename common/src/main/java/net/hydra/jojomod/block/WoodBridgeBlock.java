package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class WoodBridgeBlock extends BaseEntityBlock {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final int DISTANCE = 20;
    protected static final VoxelShape BRIDGE_AABB = Block.box(0.0D, 15.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    public static final BooleanProperty VERTICAL = BooleanProperty.create("vertical");
    private static final VoxelShape VERTICAL_NORTH_AABB = Block.box(0.0D, 0.0D, 13.0D, 16.0D, 16.0D, 16.0D);
    private static final VoxelShape VERTICAL_SOUTH_AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 3.0D);
    private static final VoxelShape VERTICAL_WEST_AABB  = Block.box(13.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    private static final VoxelShape VERTICAL_EAST_AABB  = Block.box(0.0D, 0.0D, 0.0D, 3.0D, 16.0D, 16.0D);

    public WoodBridgeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(VERTICAL, false));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(VERTICAL)) {
            return switch (state.getValue(FACING)) {
                case SOUTH -> VERTICAL_SOUTH_AABB;
                case WEST  -> VERTICAL_WEST_AABB;
                case EAST  -> VERTICAL_EAST_AABB;
                default    -> VERTICAL_NORTH_AABB;
            };
        }
        return BRIDGE_AABB;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WoodBridgeBlockEntity(pos, state);
    }

    private boolean shouldStay(BlockState state, LevelReader level, BlockPos pos) {
        Direction dir = state.getValue(FACING);
        Direction opp = dir.getOpposite();

        if (state.getValue(VERTICAL)) {
            BlockState aboveState = level.getBlockState(pos.above());
            if (aboveState.is(this) || aboveState.isSolid()) {
                return true;
            }
            BlockState backState = level.getBlockState(pos.relative(opp));
            return (backState.is(this) && !backState.getValue(VERTICAL)) || backState.isSolid();
        }

        boolean supportedForward = false;
        boolean supportedBackward = false;

        for (int i = 1; i <= DISTANCE; i++) {
            BlockPos checkPos = pos.relative(dir, i);
            BlockState checkState = level.getBlockState(checkPos);
            if (!checkState.is(this) || checkState.getValue(FACING) != dir) {
                supportedForward = checkState.isSolid();
                break;
            }
        }
        for (int i = 1; i <= DISTANCE; i++) {
            BlockPos checkPos = pos.relative(opp, i);
            BlockState checkState = level.getBlockState(checkPos);
            if (!checkState.is(this) || checkState.getValue(FACING) != dir) {
                supportedBackward = checkState.isSolid();
                break;
            }
        }
        return supportedForward || supportedBackward;
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!level.isClientSide()) {
            level.scheduleTick(pos, this, 1);
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);
        if (!shouldStay(state, level, pos)) {
            level.destroyBlock(pos, false);
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, VERTICAL);
    }
}