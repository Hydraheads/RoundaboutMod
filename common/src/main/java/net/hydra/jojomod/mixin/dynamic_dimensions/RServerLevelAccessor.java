package net.hydra.jojomod.mixin.dynamic_dimensions;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.entity.EntityTickList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerLevel.class)
public interface RServerLevelAccessor {
    @Accessor("entityTickList")
    EntityTickList roundabout$getEntityTickList();
}
