/*
 * Copyright (c) 2021-2023 Team Galacticraft
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package net.hydra.jojomod.mixin.dynamic_dimensions;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.DataResult;
import io.netty.buffer.Unpooled;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.dynamic_dimensions.DimensionData;
import net.hydra.jojomod.dynamic_dimensions.DimensionSeedStorage;
import net.hydra.jojomod.dynamic_dimensions.DynamicServerLevel;
import net.hydra.jojomod.dynamic_dimensions.api.*;
import net.hydra.jojomod.dynamic_dimensions.impl.Constants;
import net.hydra.jojomod.dynamic_dimensions.impl.PrimaryLevelDataAccessor;
import net.hydra.jojomod.dynamic_dimensions.impl.RegistryUtil;
import net.hydra.jojomod.networking.ModPacketHandler;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundUpdateTagsPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.RegistryLayer;
import net.minecraft.server.Services;
import net.minecraft.server.WorldStem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.progress.ChunkProgressListenerFactory;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.players.PlayerList;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagManager;
import net.minecraft.tags.TagNetworkSerialization;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.border.BorderChangeListener;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.entity.EntityTickList;
import net.minecraft.world.level.storage.DerivedLevelData;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.level.storage.WorldData;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;

@Mixin(MinecraftServer.class)
public abstract class RMinecraftServerMixin implements net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionRegistry {
    @Unique
    private final @NotNull Map<ResourceKey<Level>, ServerLevel> rdbt$levelsAwaitingCreation = new HashMap<>();
    @Unique
    private final @NotNull Map<ResourceKey<Level>, net.hydra.jojomod.dynamic_dimensions.api.PlayerRemover> rdbt$levelsAwaitingDeletion = new HashMap<>();
    @Unique
    private final @NotNull List<ResourceKey<Level>> rdbt$dynamicDimensions = new ArrayList<>();
    @Unique
    private boolean rdbt$tickingLevels = false;

    @Shadow
    @Final
    protected LevelStorageSource.LevelStorageAccess storageSource;
    @Shadow
    private MinecraftServer.ReloadableResources resources;
    @Shadow
    @Final
    private Executor executor;
    @Shadow
    @Final
    private ChunkProgressListenerFactory progressListenerFactory;
    @Shadow
    @Final
    private Map<ResourceKey<Level>, ServerLevel> levels;

    @Shadow
    public abstract ServerLevel overworld();

    @Shadow
    public abstract PlayerList getPlayerList();

    @Shadow
    public abstract RegistryAccess.Frozen registryAccess();

    @Shadow
    public abstract WorldData getWorldData();

    @Shadow
    public abstract LayeredRegistryAccess<RegistryLayer> registries();

    @Shadow
    public abstract Iterable<ServerLevel> getAllLevels();

    @Inject(method = "<init>", at = @At("RETURN"))
    private void rdbt$initDynamicDimensions(Thread thread, LevelStorageSource.LevelStorageAccess levelStorageAccess, PackRepository packRepository, WorldStem worldStem, Proxy proxy, DataFixer dataFixer, Services services, ChunkProgressListenerFactory chunkProgressListenerFactory, CallbackInfo ci) {
        ((PrimaryLevelDataAccessor) worldStem.worldData()).rdbt$setDynamicList(this.rdbt$dynamicDimensions);
    }

    @Inject(method = "tickServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/MinecraftServer;tickChildren(Ljava/util/function/BooleanSupplier;)V", shift = At.Shift.BEFORE))
    private void rdbt$addLevels(BooleanSupplier shouldKeepTicking, CallbackInfo ci) {
        if (!this.rdbt$levelsAwaitingCreation.isEmpty()) {
            for (Map.Entry<ResourceKey<Level>, ServerLevel> entry : this.rdbt$levelsAwaitingCreation.entrySet()) {
                this.rdbt$registerLevel(entry.getKey(), entry.getValue());
            }
            this.rdbt$levelsAwaitingCreation.clear();
        }

        if (!this.rdbt$levelsAwaitingDeletion.isEmpty()) {
            for (Map.Entry<ResourceKey<Level>, PlayerRemover> entry : this.rdbt$levelsAwaitingDeletion.entrySet()) {
                this.rdbt$deleteLevel(entry.getKey(), entry.getValue());
            }
            this.rdbt$levelsAwaitingDeletion.clear();
        }
    }

    @Unique
    private void rdbt$deleteLevel(ResourceKey<Level> key, PlayerRemover playerRemover) {
        try (ServerLevel level = this.levels.remove(key)) {
            DimensionRemovedCallback.invoke(key, level);

            List<ServerPlayer> players = new ArrayList<>(level.players()); // prevent co-modification
            for (ServerPlayer player : players) {
                playerRemover.removePlayer((MinecraftServer) (Object) this, player);
            }

            level.save(null, true, false);
        } catch (IOException e) {
            Constants.LOGGER.error("Failed to close level upon removal! Memory may have been leaked.", e);
        }

        this.rdbt$deleteLevelData(key);

        RegistryUtil.unregister(this.registries().compositeAccess().registryOrThrow(Registries.LEVEL_STEM), key.location());
        RegistryUtil.unregister(this.registries().compositeAccess().registryOrThrow(Registries.DIMENSION_TYPE), key.location());
        this.rdbt$dynamicDimensions.remove(key);

        for (ServerPlayer player : this.getPlayerList().getPlayers()) {
            S2CPacketUtil.deleteDynamicWorld(player,key.location());
        }
    }

    @Unique
    private void rdbt$deleteLevelData(ResourceKey<Level> key) {
        Path worldDir = this.storageSource.getDimensionPath(key);
        if (worldDir.toFile().exists()) {
            if (Constants.CONFIG.deleteRemovedDimensions()) {
                try {
                    FileUtils.deleteDirectory(worldDir.toFile());
                } catch (IOException e) {
                    throw new RuntimeException("Failed to delete deleted world directory!", e);
                }
            } else {
                try {
                    Path resolved;
                    String id = key.location().toString().replace(":", ",");
                    if (worldDir.getParent().getFileName().toString().equals(key.location().getNamespace())) {
                        resolved = worldDir.getParent().resolveSibling("deleted").resolve(id);
                    } else {
                        resolved = worldDir.resolveSibling(id + "_deleted");
                    }
                    if (resolved.toFile().exists()) {
                        FileUtils.deleteDirectory(resolved.toFile());
                    }
                    resolved.toFile().mkdirs();
                    Files.move(worldDir, resolved, StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    Constants.LOGGER.error("Failed to move removed dimension's directory.", e);
                    try {
                        FileUtils.deleteDirectory(worldDir.toFile());
                    } catch (IOException ex) {
                        ex.addSuppressed(e);
                        throw new RuntimeException("Failed to delete removed dimension's directory!", ex); // TODO: is a throw necessary here? what happens if a world is re-created with the same id? is it exploitable?
                    }
                }
            }
        }
    }

    @Unique
    private void rdbt$registerLevel(ResourceKey<Level> key, ServerLevel level) {

        DimensionAddedCallback.invoke(key, level);
        this.levels.put(key, level);
        this.rdbt$dynamicDimensions.add(key);
        level.tick(() -> true);
        if (!Objects.equals(ModPacketHandler.PLATFORM_ACCESS.getPlatformName(), "Fabric")) {
            rdbt$InvalidateWorldArray();
        }
    }
    @Unique
    void rdbt$InvalidateWorldArray(){
        /// invalidate neoforge level array cache or levels will not tick!!!
        // Use Reflection to safely handle NeoForge-only fields
        try {
            // We look for the field by its exact name
            Field worldArrayField = MinecraftServer.class.getDeclaredField("worldArray");
            worldArrayField.setAccessible(true);
            worldArrayField.set(this, null);
            System.out.println("reset worldArray");
        } catch (NoSuchFieldException e) {
            // We are likely on Fabric/Vanilla; no worldArray to clear!
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Inject(method = "tickChildren", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/ServerFunctionManager;tick()V", shift = At.Shift.AFTER))
    private void rdbt$markTickingLevels(BooleanSupplier booleanSupplier, CallbackInfo ci) {
        this.rdbt$tickingLevels = true;
    }

    @Inject(method = "tickChildren", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerConnectionListener;tick()V", shift = At.Shift.BEFORE))
    private void rdbt$markNotTickingLevels(BooleanSupplier booleanSupplier, CallbackInfo ci) {
        this.rdbt$tickingLevels = false;
    }

    @Inject(method = "loadLevel", at = @At("HEAD"))
    private void rdbt$loadDynamicDimensions(CallbackInfo ci) {
        final Registry<DimensionType> typeRegistry = this.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE);
        final Registry<LevelStem> stemRegistry = this.registries().compositeAccess().registryOrThrow(Registries.LEVEL_STEM);

        DynamicDimensionLoadCallback.invoke((MinecraftServer) (Object) this, (id, chunkGenerator, type) -> {
            Constants.LOGGER.debug("Loading dynamic dimension '{}'", id);
            Holder.Reference<DimensionType> ref = RegistryUtil.registerUnfreeze(typeRegistry, id, type);
            RegistryUtil.registerUnfreeze(stemRegistry, id, new LevelStem(ref, chunkGenerator));
            this.rdbt$dynamicDimensions.add(ResourceKey.create(Registries.DIMENSION, id));
        });
    }

    @Override
    public boolean rdbt$createDynamicDimension(@NotNull ResourceLocation id, @NotNull ChunkGenerator generator, @NotNull DimensionType type) {
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, id);
        if (!this.rdbt$canCreateDimension(id) || this.rdbt$levelsAwaitingCreation.containsKey(key)) return false;
        final Registry<DimensionType> typeRegistry = this.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE);
        final Registry<LevelStem> stemRegistry = this.registries().compositeAccess().registryOrThrow(Registries.LEVEL_STEM);
        Constants.LOGGER.debug("Attempting to create dynamic dimension '{}'", id);

        if (typeRegistry.stream().anyMatch(t -> t == type)) {
            return false;
        }

        final DataResult<Tag> encodedType = DimensionType.DIRECT_CODEC.encode(type, NbtOps.INSTANCE, new CompoundTag());
        if (encodedType.error().isPresent()) {
            Constants.LOGGER.error("Failed to encode dimension type! {}", encodedType.error().get().message());
            return false;
        }

        final CompoundTag serializedType = (CompoundTag) encodedType.get().orThrow();

        this.rdbt$createDynamicWorld(id, generator, type, typeRegistry, stemRegistry, serializedType, key, true);
        return true;
    }

    @Override
    public boolean rdbt$loadDynamicDimension(@NotNull ResourceLocation id, @NotNull ChunkGenerator generator, @NotNull DimensionType type) {
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, id);
        if (!this.rdbt$canCreateDimension(id) || this.rdbt$levelsAwaitingCreation.containsKey(key)) return false;
        final Registry<DimensionType> typeRegistry = this.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE);
        final Registry<LevelStem> stemRegistry = this.registries().compositeAccess().registryOrThrow(Registries.LEVEL_STEM);
        Constants.LOGGER.debug("Attempting to create dynamic dimension '{}'", id);

        if (typeRegistry.stream().anyMatch(t -> t == type)) {
            return false;
        }

        final DataResult<Tag> encodedType = DimensionType.DIRECT_CODEC.encode(type, NbtOps.INSTANCE, new CompoundTag());
        if (encodedType.error().isPresent()) {
            Constants.LOGGER.error("Failed to encode dimension type! {}", encodedType.error().get().message());
            return false;
        }

        final CompoundTag serializedType = (CompoundTag) encodedType.get().orThrow();

        this.rdbt$createDynamicWorld(id, generator, type, typeRegistry, stemRegistry, serializedType, key, false);
        return true;
    }

    @Unique
    private void rdbt$createDynamicWorld(@NotNull ResourceLocation id, @NotNull ChunkGenerator generator, @NotNull DimensionType type, Registry<DimensionType> typeRegistry, Registry<LevelStem> stemRegistry,
                                         CompoundTag serializedType, ResourceKey<Level> key, boolean deleteOldData) {
        final WorldData worldData = this.getWorldData();
        final ServerLevel overworld = this.overworld();
        assert overworld != null;

        final Holder.Reference<DimensionType> typeHolder = net.hydra.jojomod.dynamic_dimensions.impl.RegistryUtil.registerUnfreeze(typeRegistry, id, type);
        assert typeHolder.isBound() : "Registered dimension type not bound?!";

        final LevelStem stem = new LevelStem(typeHolder, generator);
        net.hydra.jojomod.dynamic_dimensions.impl.RegistryUtil.registerUnfreeze(stemRegistry, id, stem);

        final DerivedLevelData data = new DerivedLevelData(worldData, worldData.overworldData()); //todo: do we want separate data?
        if (deleteOldData) {
            this.rdbt$deleteLevelData(key);
        }
        DimensionData dimData = DimensionSeedStorage.getOrCreateSeed(
                this.storageSource,
                key
        );
        final DynamicServerLevel level = new DynamicServerLevel(
                (MinecraftServer) (Object) this,
                this.executor,
                this.storageSource,
                data,
                key,
                stem,
                this.progressListenerFactory.create(10),
                worldData.isDebugWorld(),
                dimData.seed,
                ImmutableList.of(),
                false,
                null,
                dimData
        ){
            @Override
            public long getSeed() {
                return dimData.seed;
            }
        };
        overworld.getWorldBorder().addListener(new BorderChangeListener.DelegateBorderChangeListener(level.getWorldBorder()));
        level.getChunkSource().setSimulationDistance(((RDistanceManagerAccessor) ((RServerChunkCacheAccessor) overworld.getChunkSource()).rdbt$getDistanceManager()).getSimulationDistance());
        level.getChunkSource().setViewDistance(((RChunkMapAccessor) overworld.getChunkSource().chunkMap).rdbt$getViewDistance());

        if (this.rdbt$tickingLevels) {
            this.rdbt$levelsAwaitingCreation.put(key, level); //prevent co-modification
        } else {
            this.rdbt$registerLevel(key, level);
        }

        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        buf.writeResourceLocation(id);
        buf.writeInt(typeRegistry.getId(type));
        buf.writeNbt(serializedType);

        for (ServerPlayer player : this.getPlayerList().getPlayers()) {
            S2CPacketUtil.createDynamicWorld(player,key.location(),typeRegistry.getId(type),serializedType);
        }
        this.rdbt$reloadTags();
    }

    @Override
    public boolean rdbt$dynamicDimensionExists(@NotNull ResourceLocation id) {
        return this.rdbt$dynamicDimensions.contains(ResourceKey.create(Registries.DIMENSION, id));
    }

    @Override
    public boolean rdbt$anyDimensionExists(@NotNull ResourceLocation id) {
        return this.levels.containsKey(ResourceKey.create(Registries.DIMENSION, id)) || this.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE).containsKey(id) || this.registries().compositeAccess().registryOrThrow(Registries.LEVEL_STEM).containsKey(id);
    }

    @Unique
    private boolean rdbt$canCreateDimensions() {
        return Constants.CONFIG.allowDimensionCreation();
    }

    @Override
    public boolean rdbt$canDeleteDimension(@NotNull ResourceLocation id) {
        return this.rdbt$dynamicDimensionExists(id) && (Constants.CONFIG.deleteDimensionsWithPlayers() || this.levels.get(ResourceKey.create(Registries.DIMENSION, id)).players().size() == 0);
    }

    @Override
    public boolean rdbt$canCreateDimension(@NotNull ResourceLocation id) {
        return !this.rdbt$anyDimensionExists(id) && !this.rdbt$dynamicDimensionExists(id) && this.rdbt$canCreateDimensions();
    }

    @Override
    public boolean rdbt$removeDynamicDimension(@NotNull ResourceLocation id, @NotNull PlayerRemover remover) {
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, id);
        if (!this.rdbt$canDeleteDimension(id) || this.rdbt$levelsAwaitingDeletion.containsKey(key)) return false;

        if (this.rdbt$tickingLevels) {
            this.rdbt$levelsAwaitingDeletion.put(key, remover);
        } else {
            this.rdbt$deleteLevel(key, remover);
        }

        return true;
    }

    @Unique
    private void rdbt$reloadTags() {
        for (TagManager.LoadResult<?> result : ((RReloadableServerResourcesAccessor) this.resources.managers()).rdbt$getTagManager().getResult()) {
            if (result.key() == Registries.DIMENSION_TYPE) {
                Registry<DimensionType> types = this.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE);
                types.resetTags();
                //noinspection unchecked - we know that the registry is a registry of dimension types as the key is correct
                types.bindTags(((TagManager.LoadResult<DimensionType>) result).tags().entrySet()
                        .stream()
                        .collect(Collectors.toUnmodifiableMap(entry -> TagKey.create(Registries.DIMENSION_TYPE, entry.getKey()), entry -> entry.getValue().stream().toList())));
                break;
            }
        }
        this.getPlayerList().broadcastAll(new ClientboundUpdateTagsPacket(TagNetworkSerialization.serializeTagsToNetwork(this.registries())));
    }
}
