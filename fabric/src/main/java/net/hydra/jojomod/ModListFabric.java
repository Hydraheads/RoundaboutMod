package net.hydra.jojomod;

import net.fabricmc.loader.api.FabricLoader;
import net.hydra.jojomod.util.compat.AccessModList;

public class ModListFabric implements AccessModList {
    @Override
    public boolean isLoaded(String id) {
        return FabricLoader.getInstance().isModLoaded(id);
    }

}
