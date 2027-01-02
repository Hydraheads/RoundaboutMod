
package net.hydra.jojomod.dynamic_dimensions;

import com.mojang.datafixers.util.Either;
import net.hydra.jojomod.Roundabout;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;

import java.util.*;
import java.util.concurrent.CompletableFuture;

public class DimensionPreloadTask {

    private static final int MAX_CONCURRENT_REQUESTS = 8;

    private static final TicketType<Long> PRELOAD_TICKET =
            TicketType.create(
                    "roundabout:preload",
                    Long::compare,
                    0
            );

    private final MinecraftServer server;
    private final ResourceKey<Level> dimensionKey;
    private final ServerLevel level;

    private final Queue<ChunkPos> chunks = new ArrayDeque<>();

    private final Map<ChunkPos, CompletableFuture<Either<
            ChunkAccess,
            ChunkHolder.ChunkLoadingFailure>>> pending = new HashMap<>();

    private final Set<ChunkPos> ticketed = new HashSet<>();

    private boolean started;
    private boolean finished;

    private int completedChunks;

    public DimensionPreloadTask(
            MinecraftServer server,
            ResourceKey<Level> dimensionKey,
            ServerLevel level,
            BlockPos center,
            int radius
    ) {
        this.server = server;
        this.dimensionKey = dimensionKey;
        this.level = level;

        ChunkPos centerChunk = new ChunkPos(center);

        List<ChunkPos> sorted = new ArrayList<>();

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                sorted.add(new ChunkPos(
                        centerChunk.x + x,
                        centerChunk.z + z
                ));
            }
        }

        sorted.sort(Comparator.comparingLong(pos -> {
            long dx = pos.x - centerChunk.x;
            long dz = pos.z - centerChunk.z;
            return dx * dx + dz * dz;
        }));

        chunks.addAll(sorted);
    }

    public void tick() {
        if (finished) {
            return;
        }

        if (!started) {
            if (server.getLevel(dimensionKey) != level) {
                return;
            }

            started = true;
        }

        Iterator<Map.Entry<ChunkPos, CompletableFuture<Either<
                ChunkAccess,
                ChunkHolder.ChunkLoadingFailure>>>> iterator =
                pending.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<ChunkPos, CompletableFuture<Either<
                    ChunkAccess,
                    ChunkHolder.ChunkLoadingFailure>>> entry =
                    iterator.next();

            if (!entry.getValue().isDone()) {
                continue;
            }

            ChunkPos pos = entry.getKey();

            try {
                Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure> result =
                        entry.getValue().getNow(null);

                if (result != null && result.left().isPresent()) {
                    completedChunks++;
                } else {
                    Roundabout.LOGGER.warn(
                            "Failed to preload chunk {} in {}",
                            pos,
                            dimensionKey.location()
                    );
                }

            } catch (Exception exception) {
                Roundabout.LOGGER.error(
                        "Failed to preload chunk {} in {}",
                        pos,
                        dimensionKey.location(),
                        exception
                );
            }

            releaseTicket(pos);
            iterator.remove();
        }

        while (pending.size() < MAX_CONCURRENT_REQUESTS
                && !chunks.isEmpty()) {

            ChunkPos pos = chunks.poll();

            long ticketId = pos.toLong();

            level.getChunkSource().addRegionTicket(
                    PRELOAD_TICKET,
                    pos,
                    0,
                    ticketId
            );

            ticketed.add(pos);

            CompletableFuture<Either<
                    ChunkAccess,
                    ChunkHolder.ChunkLoadingFailure>> future =
                    CompletableFuture.supplyAsync(
                            () -> level.getChunkSource().getChunkFuture(
                                    pos.x,
                                    pos.z,
                                    ChunkStatus.FULL,
                                    true
                            ),
                            Util.backgroundExecutor()
                    ).thenCompose(f -> f);

            pending.put(pos, future);
        }

        // Everything has completed.
        if (chunks.isEmpty() && pending.isEmpty()) {
            finished = true;

//            Roundabout.LOGGER.info(
//                    "Preload complete for {}: {} chunks generated",
//                    dimensionKey.location(),
//                    completedChunks
//            );
        }
    }

    private void releaseTicket(ChunkPos pos) {
        if (!ticketed.remove(pos)) {
            return;
        }

        level.getChunkSource().removeRegionTicket(
                PRELOAD_TICKET,
                pos,
                0,
                pos.toLong()
        );
    }

    public boolean isFinished() {
        return finished;
    }

    public void cancel() {
        for (ChunkPos pos : new ArrayList<>(ticketed)) {
            releaseTicket(pos);
        }

        pending.clear();
        chunks.clear();
        finished = true;
    }
}