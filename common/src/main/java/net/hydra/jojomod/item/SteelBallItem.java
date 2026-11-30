package net.hydra.jojomod.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class SteelBallItem extends Item implements DyeableLeatherItem {
    public static final int DEFAULT_COLOR = 0x52B748;

    public SteelBallItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getColor(ItemStack stack) {
        CompoundTag displayTag = stack.getTagElement(TAG_DISPLAY);
        return displayTag != null && displayTag.contains(TAG_COLOR, 99)
                ? displayTag.getInt(TAG_COLOR)
                : DEFAULT_COLOR;
    }
}