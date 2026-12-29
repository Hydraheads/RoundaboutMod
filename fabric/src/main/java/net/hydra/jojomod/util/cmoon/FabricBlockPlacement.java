package net.hydra.jojomod.util.cmoon;

import net.fabricmc.fabric.api.event.*;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public final class FabricBlockPlacement {
    @FunctionalInterface
    public interface Callback {
        boolean allow(ServerLevel level, BlockPos pos, Entity placer);
    }

    public static final Event<Callback> EVENT = EventFactory.createArrayBacked(Callback.class, listeners ->
            (level, pos, placer) -> {
                for (var listener : listeners) if (!listener.allow(level, pos, placer)) return false;
                return true;
            });

    private FabricBlockPlacement() {}
}
