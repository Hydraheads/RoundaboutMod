package net.hydra.jojomod.item;


import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class OzonBabyItem extends BlockItem {

    public OzonBabyItem(Block block, Properties properties) {
        super(block, properties);
    }

    private boolean isValid(ItemStack stack, ServerLevel level) {

        if (!stack.hasTag()
                || !stack.getTag().hasUUID("OzonBabyOwner")
                || !stack.getTag().hasUUID("OzonBabyInstance")) {
            return false;
        }

        ServerPlayer owner = level.getServer().getPlayerList()
                .getPlayer(stack.getTag().getUUID("OzonBabyOwner"));

        return owner != null
                && owner.isAlive()
                && ((StandUser) owner).roundabout$getStandPowers()
                instanceof PowersOzonBaby powers
                && powers.isOzonBabyActive(
                stack.getTag().getUUID("OzonBabyInstance")
        );
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level,
                              Entity entity, int slot,
                              boolean selected) {

        super.inventoryTick(stack, level, entity, slot, selected);

        if (level instanceof ServerLevel serverLevel) {

            if (!isValid(stack, serverLevel)) {
                stack.setCount(0);
            }
        }
    }

    @Override
    protected boolean canPlace(BlockPlaceContext context,
                               net.minecraft.world.level.block.state.BlockState state) {

        if (context.getLevel() instanceof ServerLevel serverLevel
                && !isValid(context.getItemInHand(), serverLevel)) {
            return false;
        }

        return super.canPlace(context, state);
    }
}
