package net.hydra.jojomod.util.compat;

import java.util.Optional;
import java.util.function.Supplier;

/**
 * used Create as example, will allow us to be compartible with mods such as
 * Open Parties and Claims!
 */

public class ModsAccess {

    public static AccessModList modListAcessor = null;

    public static void setModListAcessor(AccessModList modlist) {
        modListAcessor = modlist;
    }

    public static boolean isLoaded(MODS mod) {
        if (modListAcessor == null) {
            return false;
        }
        return modListAcessor.isLoaded(mod.value);
    }

    public static <T> Optional<T> runIfInstalled(MODS mod, Supplier<Supplier<T>> toRun) {
        if (modListAcessor != null) {
            return modListAcessor.runIfInstalled(mod, toRun);
        }
        return Optional.empty();
    }

    public static  void executeIfInstalled(MODS mod, Supplier<Runnable> toExecute) {
        modListAcessor.executeIfInstalled(mod, toExecute);
    }
}

/** forge stuff I am saving here: */

/**
 * @return a boolean of whether the mod is loaded or not based on mod id
 */
/*public boolean isLoaded() {
    return ModList.get().isLoaded(asId());
}*/

/**
 * @return the mod id
 */
/*public String asId() {
    return Lang.asId(name());
}
*/
/**
 * Simple hook to run code if a mod is installed
 * @param toRun will be run only if the mod is loaded
 * @return Optional.empty() if the mod is not loaded, otherwise an Optional of the return value of the given supplier
 */
/*public <T> Optional<T> runIfInstalled(Supplier<Supplier<T>> toRun) {
    if (isLoaded())
        return Optional.of(toRun.get().get());
    return Optional.empty();
}*/

/**
 * Simple hook to execute code if a mod is installed
 * @param toExecute will be executed only if the mod is loaded
 */
/*public void executeIfInstalled(Supplier<Runnable> toExecute) {
    if (isLoaded()) {
        toExecute.get().run();
    }
}*/