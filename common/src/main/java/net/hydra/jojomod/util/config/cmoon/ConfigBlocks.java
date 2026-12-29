package net.hydra.jojomod.util.config.cmoon;

import java.util.Arrays;
import net.hydra.jojomod.client.ClientNetworking;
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
            if (entry.isEmpty() || entry.length() > 128) continue;
            boolean tag = entry.startsWith("#");
            ResourceLocation id = ResourceLocation.tryParse(tag ? entry.substring(1) : entry);
            if (id == null) continue;
            if (tag ? state.is(TagKey.create(Registries.BLOCK, id))
                    : id.equals(BuiltInRegistries.BLOCK.getKey(state.getBlock()))) return true;
        }
        return false;
    }
}
