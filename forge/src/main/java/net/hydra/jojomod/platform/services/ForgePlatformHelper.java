package net.hydra.jojomod.platform.services;

import net.hydra.jojomod.DynamicDimensionsConfigImpl;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionAddedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DimensionRemovedCallback;
import net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionLoadCallback;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsConfig;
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
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;


public class ForgePlatformHelper implements IPlatformHelper {

    @Override
    public CompoundTag entityData(Entity entity) {
        return entity.getPersistentData();
    }

    @Override
    public Packet<ClientGamePacketListener> spawnPacket(Entity entity) {
        return NetworkHooks.getEntitySpawningPacket(entity);
    }

    @Override
    public boolean allowBlockBreak(Level level, BlockPos pos, BlockState state, Player player) {
        return !MinecraftForge.EVENT_BUS.post(new BlockEvent.BreakEvent(level, pos, state, player));
    }

    @Override
    public boolean allowBlockPlace(ServerLevel level, BlockPos pos, Entity placer) {
        var snapshot = BlockSnapshot.create(level.dimension(), level, pos);
        return !MinecraftForge.EVENT_BUS.post(
                new BlockEvent.EntityPlaceEvent(snapshot, level.getBlockState(pos.below()), placer));
    }

    @Override
    public boolean canControlMineBlock(ServerPlayer player, BlockPos pos, Direction direction,
                                       ServerboundPlayerActionPacket.Action action) {
        PlayerInteractEvent.LeftClickBlock event = ForgeHooks.onLeftClickBlock(player, pos, direction, action);
        return !event.isCanceled() && (player.isCreative()
                || event.getResult() != Event.Result.DENY
                && event.getUseBlock() != Event.Result.DENY
                && event.getUseItem() != Event.Result.DENY);
    }

    public String getPlatformName() {
        return "Forge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean getBoss(LivingEntity LE) {
        return LE.getType().is(Tags.EntityTypes.BOSSES);
    }

    @Override
    public TagKey<Block> getOreTag() {
        return Tags.Blocks.ORES;
    }

    public ResourceLocation soundId(SoundEvent event){
        Roundabout.LOGGER.info("fgfg");
        return ForgeRegistries.SOUND_EVENTS.getKey(event);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }

    @SuppressWarnings("removal")
    public boolean getFluidTagPushCode(Entity ent, TagKey<Fluid> $$0, double $$1){
        ent.updateFluidHeightAndDoFluidPushing();
        if($$0 == FluidTags.WATER) return ent.isInFluidType(net.minecraftforge.common.ForgeMod.WATER_TYPE.get());
        else if ($$0 == FluidTags.LAVA) return ent.isInFluidType(net.minecraftforge.common.ForgeMod.LAVA_TYPE.get());
        else return false;
    }
    private final List<DimensionAddedCallback> addedCallbacks = new ArrayList<>();
    private final List<DimensionRemovedCallback> removedCallbacks = new ArrayList<>();
    private final List<DynamicDimensionLoadCallback> loadCallbacks = new ArrayList<>(); //todo: use forge event system?

    @Override
    public @NotNull DynamicDimensionsConfig getConfig() {
        return DynamicDimensionsConfigImpl.INSTANCE;
    }

    @Override
    public void registerAddedEvent(DimensionAddedCallback listener) {
        this.addedCallbacks.add(listener);
    }

    @Override
    public void registerRemovedEvent(DimensionRemovedCallback listener) {
        this.removedCallbacks.add(listener);
    }

    @Override
    public void registerLoadEvent(DynamicDimensionLoadCallback callback) {
        this.loadCallbacks.add(callback);
    }

    @Override
    public void invokeRemovedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level) {
        for (DimensionRemovedCallback removedCallback : this.removedCallbacks) {
            removedCallback.dimensionRemoved(key, level);
        }
    }

    @Override
    public void invokeAddedEvent(@NotNull ResourceKey<Level> key, @NotNull ServerLevel level) {
        for (DimensionAddedCallback addedCallback : this.addedCallbacks) {
            addedCallback.dimensionAdded(key, level);
        }
    }

    @Override
    public void invokeLoadEvent(MinecraftServer server, DynamicDimensionLoadCallback.DynamicDimensionLoader loader) {
        for (DynamicDimensionLoadCallback loadCallback : this.loadCallbacks) {
            loadCallback.loadDimensions(server, loader);
        }
    }
}
