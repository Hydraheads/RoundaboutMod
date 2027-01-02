package net.hydra.jojomod.util.config.cmoon;

import java.util.Arrays;
import java.util.Set;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.state.BlockState;

public final class ConfigBlocks {
    private ConfigBlocks() {}

    public static boolean matches(BlockState state) {
        String blocks = ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonAdditionalDistortionBlocks;
        if (blocks == null || blocks.isBlank()) return false;
        for (String entry : Arrays.stream(blocks.split("[,\\s]+")).limit(256).toList()) {
            if (entry.length() <= 128 && matches(state, entry)) return true;
        }
        return false;
    }

    public static boolean isProtectedBlock(BlockState state) {
        Set<String> blocks = ConfigManager.getAdvancedConfig().cMoonLiftBlacklist;
        if (blocks.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString())) return true;
        for (String entry : blocks) {
            if (entry != null && entry.startsWith("#") && matches(state, entry)) return true;
        }
        return false;
    }

    private static boolean matches(BlockState state, String entry) {
        boolean tag = entry.startsWith("#");
        ResourceLocation id = ResourceLocation.tryParse(tag ? entry.substring(1) : entry);
        if (id == null) return false;
        return tag ? state.is(TagKey.create(Registries.BLOCK, id)) : id.equals(BuiltInRegistries.BLOCK.getKey(state.getBlock()));
    }
}
