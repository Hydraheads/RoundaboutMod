package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "remove", at = @At("HEAD"))
    private void cmoon$logout(ServerPlayer player, CallbackInfo ci) {
        WorldHooks.logout(player);
    }
}
