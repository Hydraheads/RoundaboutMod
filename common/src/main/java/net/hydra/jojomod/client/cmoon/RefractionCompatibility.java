package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.platform.Services;

import java.lang.reflect.Method;


final class RefractionCompatibility {
    private static boolean checked;
    private static Object api;
    private static Method shaderPackInUse;
    private static boolean unknownShaderLoader;

    static boolean allowed() {
        if (Boolean.getBoolean("roundabout_cmoon.disableRefraction")) return false;
        if (!checked) {
            checked = true;
            for (String name : new String[] {
                "net.irisshaders.iris.api.v0.IrisApi", "net.coderbot.iris.api.v0.IrisApi" }) {
                    try {
                        Class<?> type = Class.forName(name);
                        api = type.getMethod("getInstance").invoke(null);
                        shaderPackInUse = type.getMethod("isShaderPackInUse");
                        break;
                    } catch (ReflectiveOperationException | LinkageError ignored) {
                    }
                }
            unknownShaderLoader = shaderPackInUse == null && (Services.PLATFORM.isModLoaded("oculus")
                    || Services.PLATFORM.isModLoaded("iris"));
        }
        if (unknownShaderLoader) return false;
        if (shaderPackInUse == null) return true;
        try {
            return !Boolean.TRUE.equals(shaderPackInUse.invoke(api));
        } catch (ReflectiveOperationException exception) {
            return false;
        }
    }
}
