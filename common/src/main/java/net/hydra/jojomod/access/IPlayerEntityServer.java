package net.hydra.jojomod.access;

import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public interface IPlayerEntityServer {
    void roundabout$initMenu(AbstractContainerMenu $$0);
    void roundabout$nextContainerCounter();
    int roundabout$getCounter();
    void roundabout$setInvincibleTicks(int ticks);
    void roundabout$openBlackSabbathInventory(BlackSabbathEntity $$0, Container $$1);
    void roundabout$openD4CCloneInventory(D4CCloneEntity $$0, Container $$1);
    void roundabout$setTemporaryGerSpawn(BlockPos deathPos);
    void roundabout$copySavedGerSpawnFrom(IPlayerEntityServer oldPlayer);
    ResourceKey<Level> roundabout$getGerLoopDeathDim();
    @Nullable Vec3 roundabout$getGerLoopDeathVec();
}
