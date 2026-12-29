package net.hydra.jojomod.platform.services;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalEntityTypeTags;
import net.fabricmc.fabric.impl.datagen.FabricTagBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.hydra.jojomod.access.cmoon.EntityData;
import net.hydra.jojomod.util.cmoon.FabricBlockPlacement;
import net.hydra.jojomod.DynamicDimensionsConfigImpl;
import net.hydra.jojomod.RoundaboutFabric;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionAddedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionRemovedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionLoadCallback;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public CompoundTag entityData(Entity entity) {
        return ((EntityData) entity).cmoon$data();
    }

    @Override
    public Packet<ClientGamePacketListener> spawnPacket(Entity entity) {
        return new ClientboundAddEntityPacket(entity);
    }

    @Override
    public boolean allowBlockBreak(Level level, BlockPos pos, BlockState state, Player player) {
        return PlayerBlockBreakEvents.BEFORE.invoker()
                .beforeBlockBreak(level, player, pos, state, level.getBlockEntity(pos));
    }

    @Override
    public boolean allowBlockPlace(ServerLevel level, BlockPos pos, Entity placer) {
        return FabricBlockPlacement.EVENT.invoker().allow(level, pos, placer);
    }

    @Override
    public boolean canControlMineBlock(ServerPlayer player, BlockPos pos, Direction direction,
                                       ServerboundPlayerActionPacket.Action action) {
        return action != ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK
                || AttackBlockCallback.EVENT.invoker().interact(player, player.level(),
                InteractionHand.MAIN_HAND, pos, direction) == InteractionResult.PASS;
    }

    @Override
    public String getPlatformName() {
        return "Fabric";
    }
    @Override
    public boolean getBoss(LivingEntity LE) {
        return LE.getType().is(ConventionalEntityTypeTags.BOSSES);
    }
    @Override
    public TagKey<Block> getOreTag() {
        return ConventionalBlockTags.ORES;
    }
    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
    public boolean getFluidTagPushCode(Entity ent, TagKey<Fluid> $$0, double $$1){
        return true;
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    public ResourceLocation soundId(SoundEvent event){
        return BuiltInRegistries.SOUND_EVENT.getKey(event);
    }

    @Override
    public @NotNull DynamicDimensionsConfig getConfig() {
        return DynamicDimensionsConfigImpl.create();
    }

    @Override
    public void registerAddedEvent(DimensionAddedCallback callback) {
        RoundaboutFabric.DIMENSION_ADDED_EVENT.register(callback);
    }

    @Override
    public void registerRemovedEvent(DimensionRemovedCallback callback) {
        RoundaboutFabric.DIMENSION_REMOVED_EVENT.register(callback);
    }

    @Override
    public void registerLoadEvent(DynamicDimensionLoadCallback callback) {
        RoundaboutFabric.DIMENSION_LOAD_EVENT.register(callback);
    }

    @Override
    public void invokeRemovedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level) {
        RoundaboutFabric.DIMENSION_REMOVED_EVENT.invoker().dimensionRemoved(key, level);
        ServerWorldEvents.UNLOAD.invoker().onWorldUnload(level.getServer(), level);
    }

    @Override
    public void invokeAddedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level) {
        RoundaboutFabric.DIMENSION_ADDED_EVENT.invoker().dimensionAdded(key, level);
        ServerWorldEvents.LOAD.invoker().onWorldLoad(level.getServer(), level);
    }

    @Override
    public void invokeLoadEvent(MinecraftServer server, DynamicDimensionLoadCallback.DynamicDimensionLoader loader) {
        RoundaboutFabric.DIMENSION_LOAD_EVENT.invoker().loadDimensions(server, loader);
    }
}
