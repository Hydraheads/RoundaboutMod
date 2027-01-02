package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class ServerHooksMixin {
    @Inject(method = "stopServer", at = @At("HEAD"))
    private void cmoon$stop(CallbackInfo ci) {
        WorldHooks.stop((MinecraftServer) (Object) this);
    }
}
