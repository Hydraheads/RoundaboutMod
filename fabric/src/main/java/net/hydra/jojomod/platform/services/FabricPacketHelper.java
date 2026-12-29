package net.hydra.jojomod.platform.services;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.hydra.jojomod.DynamicDimensionsConfigImpl;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.RoundaboutFabric;
import net.hydra.jojomod.access.IPlayerEntityServer;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionAddedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionRemovedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionLoadCallback;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsConfig;
import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.networking.ClientboundBlackSabbathOpenPacket;
import net.hydra.jojomod.networking.ClientboundD4CCloneOpenPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class FabricPacketHelper implements IPacketHelper {

    @Override
    public void sendBlackSabbathChestOpenPacket(ServerPlayer player, Container container) {
        ServerPlayNetworking.send(player, new ClientboundBlackSabbathOpenPacket(player.getId(), ((IPlayerEntityServer) player).roundabout$getCounter()));
    }

    @Override
    public void sendD4CCloneInventoryOpenPacket(ServerPlayer player, D4CCloneEntity clone, Container container) {
        ServerPlayNetworking.send(player, new ClientboundD4CCloneOpenPacket(clone.getId(), ((IPlayerEntityServer) player).roundabout$getCounter()));
    }
}
