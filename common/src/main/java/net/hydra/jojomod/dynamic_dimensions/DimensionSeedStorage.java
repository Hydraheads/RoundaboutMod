package net.hydra.jojomod.dynamic_dimensions;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelStorageSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DimensionSeedStorage {

    private static final String FILE_NAME = "dimension_seed.dat";

    public static DimensionData getOrCreateSeed(LevelStorageSource.LevelStorageAccess storage, ResourceKey<Level> key) {
        Path folder = storage.getDimensionPath(key);
        Path file = folder.resolve(FILE_NAME);

        try {
            if (Files.exists(file)) {
                CompoundTag tag = NbtIo.readCompressed(
                        file.toFile()
                );
                long seed = tag.getLong("Seed");
                int border = tag.getInt("Border");
                String prefix = getDimensionPrefix(key);
                if (prefix.equals("d4c")){
                    int min = ClientNetworking.getAppropriateConfig().d4cSettings.worldBorderRadius;
                    int max = min+ClientNetworking.getAppropriateConfig().d4cSettings.worldBorderRadiusExpanded;
                    border = Math.max(min,border);
                    border = Math.min(max,border);
                }
                return new DimensionData(seed,border,false);
            }

            long seed = RandomSource.create().nextLong();

            Files.createDirectories(folder);

            CompoundTag tag = new CompoundTag();
            tag.putLong("Seed", seed);

            NbtIo.writeCompressed(tag, file.toFile());

            int border;
            String prefix = getDimensionPrefix(key);
            if (prefix.equals("d4c")){
                border = ClientNetworking.getAppropriateConfig().d4cSettings.worldBorderRadius;
            } else {
                border = 50;
            }

            return new DimensionData(seed,border,true);

        } catch (Exception e) {
            Roundabout.LOGGER.info("Failed to load or create dimension seed for " + key.location(), e);
        }
        return new DimensionData(0,50, false);
    }

    public static String getDimensionPrefix(ResourceKey<Level> key) {
        String path = key.location().getPath();

        int separator = path.indexOf('_');

        return separator == -1 ? path : path.substring(0, separator);
    }
}
