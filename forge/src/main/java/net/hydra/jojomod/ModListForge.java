package net.hydra.jojomod;

import net.hydra.jojomod.util.compat.AccessModList;
import net.minecraftforge.fml.ModList;

public class ModListForge implements AccessModList {
    @Override
    public boolean isLoaded(String id) { return ModList.get().isLoaded(id); }
}
