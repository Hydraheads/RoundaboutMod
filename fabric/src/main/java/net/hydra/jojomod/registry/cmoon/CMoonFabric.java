package net.hydra.jojomod.registry.cmoon;

import net.hydra.jojomod.event.cmoon.FabricEvents;

import net.fabricmc.api.ModInitializer;

public final class CMoonFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FabricEvents.init();
    }
}
