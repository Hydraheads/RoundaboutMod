package net.hydra.jojomod.access;

import net.hydra.jojomod.util.TrailData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public interface ITrailedEntity {
    TrailData roundabout$getTrailData();

    default boolean roundabout$shouldStopTrail() {
        return false;
    }

    default boolean roundabout$shouldRecordTrail() {
        return true;
    }

    default Vec3 roundabout$getTrailPosition(Entity self) {
        return self.position();
    }
}