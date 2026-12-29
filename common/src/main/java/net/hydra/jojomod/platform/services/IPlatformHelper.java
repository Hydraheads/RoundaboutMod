package net.hydra.jojomod.platform.services;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;

public interface IPlatformHelper {

    /**
     * Gets the name of the current platform
     *
     * @return The name of the current platform.
     */
    String getPlatformName();

    /**
     * Checks if a mod with the given id is loaded.
     *
     * @param modId The mod to check if it is loaded.
     * @return True if the mod is loaded, false otherwise.
     */
    boolean isModLoaded(String modId);


    ResourceLocation soundId(SoundEvent event);
    /**
     * Check if the game is currently in a development environment.
     *
     * @return True if in a development environment, false otherwise.
     */
    boolean isDevelopmentEnvironment();

    boolean getBoss(LivingEntity LE);
    TagKey<Block> getOreTag();

    boolean getFluidTagPushCode(Entity ent, TagKey<Fluid> $$0, double $$1);

    boolean canControlMineBlock(ServerPlayer player, BlockPos pos, Direction direction,
                                ServerboundPlayerActionPacket.Action action);

    CompoundTag entityData(Entity entity);

    Packet<ClientGamePacketListener> spawnPacket(Entity entity);

    boolean allowBlockBreak(Level level, BlockPos pos, BlockState state, Player player);

    boolean allowBlockPlace(ServerLevel level, BlockPos pos, Entity placer);

    /**
     * Gets the name of the environment type as a string.
     *
     * @return The name of the environment type.
     */
    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }

    @NotNull net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsConfig getConfig();

    void registerAddedEvent(net.hydra.jojomod.dynamic_dimensions.api.DimensionAddedCallback listener);

    void registerRemovedEvent(net.hydra.jojomod.dynamic_dimensions.api.DimensionRemovedCallback listener);

    void registerLoadEvent(net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionLoadCallback callback);

    void invokeRemovedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level);

    void invokeAddedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level);

    void invokeLoadEvent(MinecraftServer server, net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionLoadCallback.DynamicDimensionLoader loader);
}
