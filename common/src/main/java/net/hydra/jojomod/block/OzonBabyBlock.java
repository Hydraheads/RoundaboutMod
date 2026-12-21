package net.hydra.jojomod.block;

import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.hydra.jojomod.util.PressureUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class OzonBabyBlock extends BaseEntityBlock {

    public OzonBabyBlock(Properties properties) {
        super(properties);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new OzonBabyBlockEntity(pos, state);
    }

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
    private static final double PRESSURE_RADIUS = 100.0;
    private static final int PRESSURE_INCREASE = 2;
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
            }
        }
    }
}