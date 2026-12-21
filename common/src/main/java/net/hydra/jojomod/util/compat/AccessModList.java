package net.hydra.jojomod.util.compat;

import java.util.Optional;
import java.util.function.Supplier;

public interface AccessModList {
    /**
     *  * basically, forge and fabric has their own modLists
     *  * so we pretty much only needs to change the isLoaded for each
     *  * ModLoader, everything else is the same thing (hopefully)
     *
     * @return a boolean of whether the mod is loaded or not based on mod id
     */
    boolean isLoaded(String id);

    /**
     * Simple hook to run code if a mod is installed
     * @param toRun will be run only if the mod is loaded
     * @return Optional.empty() if the mod is not loaded, otherwise an Optional of the return value of the given supplier
     */
    default <T> Optional<T> runIfInstalled(MODS mod, Supplier<Supplier<T>> toRun){
        if (isLoaded(getID(mod))) {
            return Optional.of(toRun.get().get());
        }
        return Optional.empty();
    }

    /**
     * Simple hook to execute code if a mod is installed
     * @param toExecute will be executed only if the mod is loaded
     */
    default void executeIfInstalled(MODS mod, Supplier<Runnable> toExecute) {
        if (isLoaded(getID(mod))) { toExecute.get().run(); }
    }

    /**
     * @return the mod id
     */
    default String getID(MODS mod) { return mod.value; }
}
