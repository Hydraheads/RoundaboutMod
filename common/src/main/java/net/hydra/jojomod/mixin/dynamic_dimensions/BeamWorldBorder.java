package net.hydra.jojomod.mixin.dynamic_dimensions;

import net.hydra.jojomod.dynamic_dimensions.DynamicServerLevel;
import net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public class BeamWorldBorder {

        @Inject(
                method = "sendLevelInfo",
                at = @At("TAIL")
        )
        private void roundabout$sendDimensionBorder(
                ServerPlayer player,
                ServerLevel level,
                CallbackInfo ci) {

            if (level instanceof DynamicServerLevel) {
                player.connection.send(
                        new ClientboundInitializeBorderPacket(level.getWorldBorder())
                );
            }
        }
}
