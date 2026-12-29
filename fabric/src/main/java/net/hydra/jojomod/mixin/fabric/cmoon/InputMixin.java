package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.client.cmoon.ClientEvents;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// movement hook right after vanilla reads the keys
@Mixin(LocalPlayer.class)
public abstract class InputMixin {
    @Inject(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/Input;tick(ZF)V",
            shift = At.Shift.AFTER))
    private void cmoon$movement(CallbackInfo ci) {
        var player = (LocalPlayer) (Object) this;
        ClientEvents.movement(player, player.input);
    }
}
