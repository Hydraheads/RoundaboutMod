package net.hydra.jojomod.item.corpse_parts;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.index.CorpseParts;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public abstract class AbstractCorpsePart extends Item {
    public AbstractCorpsePart(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        IPlayerEntity playerData = (IPlayerEntity) player;
        HallowedData data = playerData.rdbt$getHallowedData();
        CorpseParts part = getCorpsePart();

        boolean isHallowed = FateTypes.isHallowed(player);
        boolean hasPart = data.hasPart(part);

        if (isHallowed && hasPart) {
            return InteractionResultHolder.fail(stack);
        }

        if (!level.isClientSide()) {
            if (!isHallowed) {
                playerData.roundabout$setFate((byte) FateTypes.HALLOWED.ordinal());
            }
            if (!hasPart) {
                data.obtainPart(part);
            }
            S2CPacketUtil.beamHallowedData(player);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable("item.roundabout.corpse_part");
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(
                Component.translatable(this.getDescriptionId() + ".desc")
                        .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC)
        );
    }

    // Override this to define what corpse part it is. obviously...
    public abstract CorpseParts getCorpsePart();
}