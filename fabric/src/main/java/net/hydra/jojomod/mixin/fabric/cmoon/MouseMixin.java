package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.client.cmoon.Skill3KeyEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Fabric mouse button hook for the skill 3 binds
@Mixin(MouseHandler.class)
public abstract class MouseMixin {
    @Inject(method = "onPress", at = @At("TAIL"))
    private void cmoon$mouse(long window, int button, int action, int modifiers, CallbackInfo ci) {
        if (window == Minecraft.getInstance().getWindow().getWindow()) Skill3KeyEvents.mouse(button, action);
    }
}
