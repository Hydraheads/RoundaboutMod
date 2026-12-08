package net.hydra.jojomod.item;

import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.hydra.jojomod.entity.projectile.WreckingBallEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

public class WreckingBallItem extends SteelBallItem {
    public static final String TAG_SATELLITE_COLOR = "satellite_color";
    public static final String TAG_SATELLITE_MINERAL = "satellite_mineral";
    public static final int DEFAULT_COLOR = 0xff7900;
    public static final int DEFAULT_SATELLITE_COLOR = 0xffdf61;

    public static final Map<Item, Integer> SATELLITE_MINERALS = Map.ofEntries(
            Map.entry(Items.QUARTZ, 0xE3D4C4),
            Map.entry(Items.IRON_INGOT, 0xECECEC),
            Map.entry(Items.NETHERITE_INGOT, 0x625859),
            Map.entry(Items.REDSTONE, 0x971607),
            Map.entry(Items.COPPER_INGOT, 0xB4684D),
            Map.entry(Items.GOLD_INGOT, 0xDEB12D),
            Map.entry(Items.EMERALD, 0x11A036),
            Map.entry(Items.DIAMOND, 0x6EECD2),
            Map.entry(Items.LAPIS_LAZULI, 0x416E97),
            Map.entry(Items.AMETHYST_SHARD, 0x9A5CC6)
    );

    public WreckingBallItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getColor(ItemStack stack) {
        CompoundTag displayTag = stack.getTagElement(TAG_DISPLAY);
        return displayTag != null && displayTag.contains(TAG_COLOR, 99)
                ? displayTag.getInt(TAG_COLOR)
                : DEFAULT_COLOR;
    }

    public int getSatelliteColor(ItemStack stack) {
        CompoundTag displayTag = stack.getTagElement(TAG_DISPLAY);
        return displayTag != null && displayTag.contains(TAG_SATELLITE_COLOR, 99)
                ? displayTag.getInt(TAG_SATELLITE_COLOR)
                : DEFAULT_SATELLITE_COLOR;
    }

    public void setSatelliteColor(ItemStack stack, int color, @Nullable String mineralTranslationKey) {
        CompoundTag displayTag = stack.getOrCreateTagElement(TAG_DISPLAY);
        displayTag.putInt(TAG_SATELLITE_COLOR, color);
        if (mineralTranslationKey != null) {
            displayTag.putString(TAG_SATELLITE_MINERAL, mineralTranslationKey);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        CompoundTag displayTag = stack.getTagElement(TAG_DISPLAY);
        if (displayTag != null && displayTag.contains(TAG_SATELLITE_MINERAL)) {
            tooltip.add(Component.translatable("item.roundabout.wrecking_ball.satellites",
                            Component.translatable(displayTag.getString(TAG_SATELLITE_MINERAL)))
                    .withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    protected SteelBallEntity createProjectile(Level level, Player player, ItemStack itemStack) {
        return new WreckingBallEntity(level, player, itemStack);
    }
}