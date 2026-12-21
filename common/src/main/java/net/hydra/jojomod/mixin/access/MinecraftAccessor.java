package net.hydra.jojomod.mixin.access;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftAccessor {

    @Invoker("handleKeybinds")
    void roundabout$invokeHandleKeybinds();

    @Invoker("startUseItem")
    void roundabout$invokeStartUseItem();
}
