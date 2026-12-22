package net.hydra.jojomod.block;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.hydra.jojomod.util.PressureUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class OzonBabyBlock extends BaseEntityBlock {

    public OzonBabyBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any().setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new OzonBabyBlockEntity(pos, state);
    }

    public static final DirectionProperty FACING =
            HorizontalDirectionalBlock.FACING;

    @Override
    public void setPlacedBy(Level level, BlockPos pos,
                            BlockState state, LivingEntity placer,
                            ItemStack stack) {

        super.setPlacedBy(level, pos, state, placer, stack);

        if (!level.isClientSide()
                && level.getBlockEntity(pos) instanceof OzonBabyBlockEntity ozon
                && stack.hasTag()
                && stack.getTag().hasUUID("OzonBabyOwner")
                && stack.getTag().hasUUID("OzonBabyInstance")) {

            ozon.setOwner(
                    stack.getTag().getUUID("OzonBabyOwner"),
                    stack.getTag().getUUID("OzonBabyInstance")
            );
        }
    }
    private static final double PRESSURE_RADIUS = ClientNetworking.getAppropriateConfig()
            .OzonBabySettings.PressureRadius;
    private static final int PRESSURE_INCREASE = ClientNetworking.getAppropriateConfig()
            .OzonBabySettings.PressureIncreaseRate;
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {

        if (level.isClientSide()) {
            return null;
        }

        return createTickerHelper(
                type,
                ModBlocks.OZON_BABY_BLOCK_ENTITY,
                OzonBabyBlock::tick
        );
    }
    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(
                FACING, context.getHorizontalDirection().getOpposite()
        );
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
    public void onRemove(BlockState state, Level level, BlockPos pos,
                         BlockState newState, boolean isMoving) {

        if (!state.is(newState.getBlock())) {

            if (level instanceof ServerLevel serverLevel
                    && level.getBlockEntity(pos) instanceof OzonBabyBlockEntity ozon) {

                ServerPlayer owner = ozon.getOwnerUUID() == null
                        ? null
                        : serverLevel.getServer().getPlayerList()
                          .getPlayer(ozon.getOwnerUUID());

                if (owner != null
                        && ((StandUser) owner).roundabout$getStandPowers()
                        instanceof PowersOzonBaby powers
                        && powers.isOzonBabyActive(ozon.getInstanceUUID())) {

                    powers.removeOzonBaby();
                }
            }
        }

        super.onRemove(state, level, pos, newState, isMoving);
    }
    private static final VoxelShape SHAPE =
            box(0, 0, 0, 16, 9, 16);

    @Override
    public VoxelShape getShape(BlockState state,
                               BlockGetter level,
                               BlockPos pos,
                               CollisionContext context) {
        return SHAPE;
    }
    public static void tick(Level level, BlockPos pos,
                            BlockState state, OzonBabyBlockEntity ozon) {

        if (level instanceof ServerLevel serverLevel) {

            ServerPlayer owner = ozon.getOwnerUUID() == null
                    ? null
                    : serverLevel.getServer().getPlayerList()
                      .getPlayer(ozon.getOwnerUUID());

            if (owner == null
                    || !owner.isAlive()
                    || !(((StandUser) owner).roundabout$getStandPowers()
                    instanceof PowersOzonBaby powers)
                    || !powers.isOzonBabyActive(ozon.getInstanceUUID())) {

                level.removeBlock(pos, false);
                return;
            }

            PressureUtil.registerPressureZone(
                    serverLevel, pos, PRESSURE_RADIUS);

            if (level.getGameTime() % 20 == 0) {
                PressureUtil.applyPressureArea(
                        level, pos, PRESSURE_RADIUS, PRESSURE_INCREASE);

                if(ClientNetworking.getAppropriateConfig().OzonBabySettings.BarrelsImplode){
                    PressureUtil.explodeBarrels(serverLevel, pos, PRESSURE_RADIUS);
                }
            }
        }
    }
}