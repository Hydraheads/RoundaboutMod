package net.hydra.jojomod.dynamic_dimensions;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.dynamic_dimensions.api.DynamicDimensionRegistry;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;

import java.util.OptionalLong;
import java.util.Random;

public class DimensionUtil {
    public static DimensionType createCustomDimensionType() {
        return new DimensionType(
                OptionalLong.empty(),                 // Fixed time
                true,                                  // Has skylight
                false,                                 // Has ceiling
                false,                                 // Ultra warm
                true,                                  // Natural
                1.0,                                   // Coordinate scale
                true,                                  // Beds work
                false,                                 // Respawn anchors work
                -64,                                     // Min Y
                384,                                   // Height
                384,                                   // Logical height
                BlockTags.INFINIBURN_OVERWORLD,         // Infiniburn
                Level.OVERWORLD.location(),            // Effects location
                0.0F,                                 // Ambient light
                new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)
        );
    }
    public static DimensionType createCustomDimensionType(OptionalLong fixedTime,
                                                          boolean skyLight,
                                                          boolean ceiling,
                                                          boolean warm,
                                                          boolean natural,
                                                          double coordinateScale,
                                                          boolean bedsWork,
                                                          boolean respawnAnchorsWork,
                                                          int minY,
                                                          int height,
                                                          int logicalHeight,
                                                          TagKey<Block> infiniburn,
                                                          ResourceLocation location,
                                                          float ambientLight,
                                                          DimensionType.MonsterSettings monsterSettings
    ) {
        return new DimensionType(
                fixedTime,                 // Fixed time
                skyLight,                                  // Has skylight
                ceiling,                                 // Has ceiling
                warm,                                 // Ultra warm
                natural,                                  // Natural
                coordinateScale,                                   // Coordinate scale
                bedsWork,                                  // Beds work
                respawnAnchorsWork,                                 // Respawn anchors work
                minY,                                     // Min Y
                height,                                   // Height
                logicalHeight,                                   // Logical height
                infiniburn,         // Infiniburn
                location,            // Effects location
                ambientLight,                                 // Ambient light
                monsterSettings
        );
    }
    public static long storeIt = 0;
    public static void generateD4CWorld(LivingEntity player, int dimensionSlot){
        if (player instanceof ServerPlayer sp && sp.level() instanceof ServerLevel sl){
            DynamicDimensionRegistry registry = DynamicDimensionRegistry.from(sl.getServer());
            registry.loadDynamicDimension(new ResourceLocation(Roundabout.MOD_ID,"d4c_"+player.getUUID()+"_"+
                            dimensionSlot),
                sl.getChunkSource().getGenerator(), createCustomDimensionType());
        }
    }



    //vanilla rules
    //public static void bootstrap(BootstapContext<DimensionType> p_256376_) {
       // p_256376_.register(BuiltinDimensionTypes.OVERWORLD, new DimensionType(OptionalLong.empty(), true, false, false, true, 1.0D, true, false, -64, 384, 384, BlockTags.INFINIBURN_OVERWORLD, BuiltinDimensionTypes.OVERWORLD_EFFECTS, 0.0F, new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)));
       // p_256376_.register(BuiltinDimensionTypes.NETHER, new DimensionType(OptionalLong.of(18000L), false, true, true, false, 8.0D, false, true, 0, 256, 128, BlockTags.INFINIBURN_NETHER, BuiltinDimensionTypes.NETHER_EFFECTS, 0.1F, new DimensionType.MonsterSettings(true, false, ConstantInt.of(7), 15)));
        //p_256376_.register(BuiltinDimensionTypes.END, new DimensionType(OptionalLong.of(6000L), false, false, false, false, 1.0D, false, false, 0, 256, 256, BlockTags.INFINIBURN_END, BuiltinDimensionTypes.END_EFFECTS, 0.0F, new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)));
        //p_256376_.register(BuiltinDimensionTypes.OVERWORLD_CAVES, new DimensionType(OptionalLong.empty(), true, true, false, true, 1.0D, true, false, -64, 384, 384, BlockTags.INFINIBURN_OVERWORLD, BuiltinDimensionTypes.OVERWORLD_EFFECTS, 0.0F, new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)));
    //}
}
