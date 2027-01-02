package net.hydra.jojomod.dynamic_dimensions;

import com.mojang.datafixers.DataFixer;
import net.hydra.jojomod.client.ClientNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSetBorderSizePacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.world.RandomSequences;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.CustomSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.structure.StructureCheck;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.ServerLevelData;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;

public class DynamicServerLevel extends ServerLevel {

    public DynamicServerLevel(MinecraftServer $$0, Executor $$1, LevelStorageSource.LevelStorageAccess $$2, ServerLevelData $$3, ResourceKey<Level> $$4, LevelStem $$5, ChunkProgressListener $$6, boolean $$7, long $$8, List<CustomSpawner> $$9, boolean $$10, @Nullable RandomSequences $$11,
                              DimensionData dimensionData) {
        super($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9, $$10, $$11);
        ChunkGenerator $$12 = $$5.generator();
        DataFixer $$14 = $$0.getFixerUpper();
        this.structureCheck2 = new StructureCheck(this.getChunkSource().chunkScanner(), this.registryAccess(), $$0.getStructureManager(), $$4, $$12, this.getChunkSource().randomState(), this, $$12.getBiomeSource(), $$8, $$14);
        this.structureManager2 = new StructureManager(this, $$0.getWorldData().worldGenOptions(), this.structureCheck2);
        this.dimensionData = dimensionData;
        applyBorder();
        if (!dimensionData.generated){
            if (ClientNetworking.getAppropriateConfig().d4cSettings.preloadWorlds) {
                DimensionPreloadTask task = new DimensionPreloadTask(
                        this.getServer(),
                        $$4,
                        this,
                        new BlockPos(0, 0, 0),
                        8
                );
            rdbt$preloadTasks = Lists.newArrayList();
            rdbt$preloadTasks.add(task);
            }
        }
    }
    List<DimensionPreloadTask> rdbt$preloadTasks = Lists.newArrayList();
    public void applyBorder(){
        this.getWorldBorder().setCenter(0,0);
        this.getWorldBorder().setSize(dimensionData.border*2);
        for (ServerPlayer player : this.players()) {
            player.connection.send(
                    new ClientboundSetBorderSizePacket( this.getWorldBorder())
            );
        }
    }
    @Override
    public void tick(BooleanSupplier hasTimeLeft) {
        if (rdbt$preloadTasks != null && !rdbt$preloadTasks.isEmpty()) {
            tickPregenerator();
        }

        super.tick(hasTimeLeft);
    }
    public void tickPregenerator(){
        Iterator<DimensionPreloadTask> iterator =
                rdbt$preloadTasks.iterator();
        while (iterator.hasNext()) {
            DimensionPreloadTask task = iterator.next();

            task.tick();

            if (task.isFinished()) {
                iterator.remove();
            }
        }
    }
    public final DimensionData dimensionData;
    private final StructureManager structureManager2;
    private final StructureCheck structureCheck2;

    @Override
    public StructureManager structureManager() {
        return this.structureManager2;
    }
    @Override
    public void onStructureStartsAvailable(ChunkAccess $$0) {
        this.getServer().execute(() -> this.structureCheck2.onStructureLoad($$0.getPos(), $$0.getAllStarts()));
    }
}
