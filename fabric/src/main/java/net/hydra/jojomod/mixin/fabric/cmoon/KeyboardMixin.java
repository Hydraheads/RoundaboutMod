package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.client.cmoon.Skill3KeyEvents;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Fabric key hook for the skill 3 binds
@Mixin(KeyboardHandler.class)
public abstract class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("TAIL"))
    private void cmoon$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) {
        if (window == Minecraft.getInstance().getWindow().getWindow()) Skill3KeyEvents.key(key, scan, action);
    }
}
