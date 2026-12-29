package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class HeavenFusionPacketMixin {
    @Shadow
    public ServerPlayer player;

    @Inject(method = {"handlePlayerAction", "handleContainerClick", "handleSetCreativeModeSlot",
            "handleUseItem", "handleUseItemOn", "handleInteract"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/server/level/ServerLevel;)V",
                    shift = At.Shift.AFTER), cancellable = true)
    private void roundabout$lockFusionInput(CallbackInfo ci) {
        if (HeavenPlan.locksInput(player)) {
            ci.cancel();
        }
    }

    @Inject(method = "handleSetCarriedItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/server/level/ServerLevel;)V",
                    shift = At.Shift.AFTER), cancellable = true)
    private void roundabout$lockHeldItem(CallbackInfo ci) {
        if (HeavenPlan.locksInput(player)) {
            player.connection.send(new ClientboundSetCarriedItemPacket(player.getInventory().selected));
            ci.cancel();
        }
    }
}
