package net.hydra.jojomod.dynamic_dimensions;

import net.hydra.jojomod.Roundabout;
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

    public static long getOrCreateSeed(LevelStorageSource.LevelStorageAccess storage, ResourceKey<Level> key) {
        Path folder = storage.getDimensionPath(key);
        Path file = folder.resolve(FILE_NAME);

        try {
            if (Files.exists(file)) {
                CompoundTag tag = NbtIo.readCompressed(
                        file.toFile()
                );
                return tag.getLong("Seed");
            }

            long seed = RandomSource.create().nextLong();

            Files.createDirectories(folder);

            CompoundTag tag = new CompoundTag();
            tag.putLong("Seed", seed);

            NbtIo.writeCompressed(tag, file.toFile());

            return seed;

        } catch (Exception e) {
            Roundabout.LOGGER.info("Failed to load or create dimension seed for " + key.location(), e);
        }
        return 0;
    }
}
