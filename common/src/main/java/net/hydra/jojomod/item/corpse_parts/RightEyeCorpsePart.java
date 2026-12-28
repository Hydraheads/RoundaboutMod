package net.hydra.jojomod.item.corpse_parts;

import net.hydra.jojomod.event.index.CorpseParts;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class RightEyeCorpsePart extends AbstractCorpsePart{
    public RightEyeCorpsePart(Properties properties) {
        super(properties);
    }

    @Override
    public CorpseParts getCorpsePart() {
        return CorpseParts.RIGHT_EYE;
    }
}
