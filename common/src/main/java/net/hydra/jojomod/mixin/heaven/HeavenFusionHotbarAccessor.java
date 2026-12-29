package net.hydra.jojomod.mixin.heaven;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Gui.class)
public interface HeavenFusionHotbarAccessor {
    @Accessor("screenWidth")
    void roundabout$setHotbarWidth(int width);

    @Accessor("screenHeight")
    void roundabout$setHotbarHeight(int height);

    @Invoker("renderHotbar")
    void roundabout$renderFusionHotbar(float partial, GuiGraphics graphics);
}
