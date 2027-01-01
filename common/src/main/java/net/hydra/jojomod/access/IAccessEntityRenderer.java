package net.hydra.jojomod.access;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;

public interface IAccessEntityRenderer {
    int roundabout$getBlockLightLevel(Entity ent, BlockPos bpos);
}
