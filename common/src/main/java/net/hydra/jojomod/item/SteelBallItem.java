package net.hydra.jojomod.item;

import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SteelBallItem extends Item {

    public SteelBallItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        SpinUser spinUser = (SpinUser) player;

        if (spinUser.roundabout$hasSpin()) {
            return InteractionResultHolder.fail(stack);
        }

        if (!level.isClientSide()) {
            spinUser.roundabout$setHasSpin(true);
            PowerTypes.setPowerType(player, (byte) PowerTypes.SPIN.ordinal());
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}