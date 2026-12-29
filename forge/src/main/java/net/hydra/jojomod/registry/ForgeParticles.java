package net.hydra.jojomod.registry;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.particles.GESkinCrackParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

public class ForgeParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Roundabout.MOD_ID);

    public static final RegistryObject<SimpleParticleType> HIT_IMPACT = PARTICLES.register("hit_impact",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> HALLUCINATORY_ACID_DRIP =
            PARTICLES.register("hallucinatory_acid_drip", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> MELTING = PARTICLES.register("melting",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLOOD = PARTICLES.register("blood",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SWEAT = PARTICLES.register("sweat",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLUE_BLOOD = PARTICLES.register("blue_blood",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SMALL_EXPLOSION = PARTICLES.register("small_explosion",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ENDER_BLOOD = PARTICLES.register("ender_blood",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> POINTER = PARTICLES.register("pointer",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> POINTER_SOFT = PARTICLES.register("pointer_soft",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIR_CRACKLE = PARTICLES.register(
            "air_crackle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> HEARTBEAT = PARTICLES.register(
            "heartbeat",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> MUD_SPLASH = PARTICLES.register(
            "mud_splash",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> MENACING = PARTICLES.register(
            "menacing",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> VACUUM = PARTICLES.register(
            "vacuum",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> FLASH = PARTICLES.register(
            "flash",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ORANGE_FLAME = PARTICLES.register(
            "orange_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLUE_FLAME = PARTICLES.register(
            "blue_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PURPLE_FLAME = PARTICLES.register(
            "purple_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GREEN_FLAME = PARTICLES.register(
            "green_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> DREAD_FLAME = PARTICLES.register(
            "dread_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> CREAM_FLAME = PARTICLES.register(
            "cream_flame",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> FOG_CHAIN = PARTICLES.register(
            "fog_chain",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> STAR = PARTICLES.register(
            "star",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> HEART_ATTACK_MINI = PARTICLES.register(
            "heart_attack_mini",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ENERGY_DISTORTION = PARTICLES.register(
            "energy_distortion",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PURPLE_STAR = PARTICLES.register(
            "purple_star",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLUE_SPARKLE = PARTICLES.register(
            "blue_sparkle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> UV_SPARKLE = PARTICLES.register(
            "uv_sparkle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RED_SPARKLE = PARTICLES.register(
            "red_sparkle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ICE_SPARKLE = PARTICLES.register(
            "ice_sparkle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> VAMPIRE_AURA = PARTICLES.register(
            "vampire_aura",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PUNCH_IMPACT_A = PARTICLES.register(
            "punch_impact_a",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PUNCH_MISS = PARTICLES.register(
            "punch_miss",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PUNCH_IMPACT_B = PARTICLES.register(
            "punch_impact_b",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PUNCH_IMPACT_C = PARTICLES.register(
            "punch_impact_c",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SEX_PISTOL_KICK = PARTICLES.register(
            "sex_pistol_kick",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GOLD_PUNCH_IMPACT_A = PARTICLES.register(
            "gold_punch_impact_a",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GOLD_PUNCH_IMPACT_B = PARTICLES.register(
            "gold_punch_impact_b",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GOLD_PUNCH_IMPACT_C = PARTICLES.register(
            "gold_punch_impact_c",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> REQUIEM_PUNCH_IMPACT_A = PARTICLES.register(
            "requiem_punch_impact_a",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> REQUIEM_PUNCH_IMPACT_B = PARTICLES.register(
            "requiem_punch_impact_b",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> REQUIEM_PUNCH_IMPACT_C = PARTICLES.register(
            "requiem_punch_impact_c",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> DISC_STEAL_HIT = PARTICLES.register(
            "disc_steal_hit",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BUBBLE_TRAIL = PARTICLES.register(
            "bubble_trail",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> WARDEN_CLOCK = PARTICLES.register(
            "warden_clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> CLOCK = PARTICLES.register(
            "clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RED_CLOCK = PARTICLES.register(
            "red_clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLUE_CLOCK = PARTICLES.register(
            "blue_clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GREEN_CLOCK = PARTICLES.register(
            "green_clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ORANGE_CLOCK = PARTICLES.register(
            "orange_clock",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> TIME_EMBER = PARTICLES.register(
            "time_ember",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> MAGIC_HEART = PARTICLES.register(
            "magic_heart",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> QUESTION = PARTICLES.register(
            "question",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ZAP = PARTICLES.register(
            "zap",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> CINDERELLA_GLOW = PARTICLES.register(
            "cinderella_glow",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PINK_SMOKE = PARTICLES.register(
            "pink_smoke",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLOOD_MIST = PARTICLES.register(
            "blood_mist",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BUBBLE_POP = PARTICLES.register(
            "soft_bubble_pop",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> PLUNDER = PARTICLES.register(
            "plunder",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> MENGER = PARTICLES.register(
            "menger",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> FRICTIONLESS = PARTICLES.register(
            "frictionless",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> EXCLAMATION = PARTICLES.register(
            "exclamation",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BABY_CRACKLE = PARTICLES.register(
            "baby_crackle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> COLD_CRACKLE = PARTICLES.register(
            "cold_crackle",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> MAGIC_DUST = PARTICLES.register(
            "magic_dust",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BRIEF_MAGIC_DUST = PARTICLES.register(
            "brief_magic_dust",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> D4C_LINES = PARTICLES.register(
            "d4c_lines",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> STITCH = PARTICLES.register(
            "stitch",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ZOMBIE_STITCH = PARTICLES.register(
            "zombie_stitch",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> OCCULT = PARTICLES.register(
            "occult",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIRBUBBLE_PINK = PARTICLES.register(
            "airbubble_pink",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIRBUBBLE_CYAN = PARTICLES.register(
            "airbubble_cyan",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIRBUBBLE_GREEN = PARTICLES.register(
            "airbubble_green",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIRBUBBLE_YELLOW = PARTICLES.register(
            "airbubble_yellow",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> AIRBUBBLE_BOMB = PARTICLES.register(
            "airbubble_bomb",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ENERGY_RIPPLE_SURFACE = PARTICLES.register(
            "energy_ripple_surface",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ENERGY_RIPPLE = PARTICLES.register(
            "energy_ripple",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> WAKE_RIPPLE = PARTICLES.register(
            "wake_ripple",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> DIVER_DOWN_FINAL = PARTICLES.register(
            "diver_down_final",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RIBCAGE = PARTICLES.register(
            "ribcage",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> HYPNO_SWIRL = PARTICLES.register(
            "hypno_swirl",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> TUSK_VORTEX = PARTICLES.register(
            "tusk_vortex",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> KILLER_QUEEN_EXPLOSION = PARTICLES.register(
            "killer_queen_explosion",
            () -> new SimpleParticleType(true)
    );

    public static final RegistryObject<ParticleType<ColorParticleOptions>> MOLD_DUST =
            PARTICLES.register("mold_dust", () -> createColorParticleType(true));

    public static final RegistryObject<ParticleType<ColorParticleOptions>> MOLD =
            PARTICLES.register("mold", () -> createColorParticleType(false));

    public static final RegistryObject<SimpleParticleType> BLACK_SABBATH_MOVING_RIPPLE = PARTICLES.register(
            "black_sabbath_moving_ripple",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> BLACK_SABBATH_IDLE_RIPPLE = PARTICLES.register(
            "black_sabbath_idle_ripple",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<ParticleType<ColorParticleOptions>> PW_FIREBALL_EXPLOSION = PARTICLES.register(
            "pw_fireball_explosion",
            () -> createColorParticleType(true));
    public static final RegistryObject<ParticleType<ColorParticleOptions>> PW_BLASTWAVE_EXPLOSION = PARTICLES.register(
            "pw_blastwave_explosion",
            () -> createColorParticleType(true));
    public static final RegistryObject<ParticleType<ColorParticleOptions>> PW_MUSHROOM_EXPLOSION = PARTICLES.register(
            "pw_mushroom_explosion",
            () -> createColorParticleType(true));
    public static final RegistryObject<ParticleType<ColorParticleOptions>> PW_METEOR_WARNING = PARTICLES.register(
            "pw_meteor_warning",
            () -> createColorParticleType(true));
    public static final RegistryObject<ParticleType<ColorParticleOptions>> PW_METEOR_WARNING_FAST = PARTICLES.register(
            "pw_meteor_warning_fast",
            () -> createColorParticleType(true));

    public static final RegistryObject<ParticleType<ColorParticleOptions>> PURPLE_HAZE_SMOKE =
            PARTICLES.register("purple_haze_smoke", () -> createColorParticleType(true));

    public static final RegistryObject<ParticleType<ColorParticleOptions>> PUZZLE_PARTICLE =
            PARTICLES.register("kn_piece", () -> createColorParticleType(false));

    public static final RegistryObject<SimpleParticleType> DISTORTION_SMOKE = PARTICLES.register(
            "distortion_smoke",
            () -> new SimpleParticleType(true)
    );

    public static final RegistryObject<ParticleType<ColorParticleOptions>> PURPLE_HAZE_BLASTWAVE =
            PARTICLES.register("purple_haze_blastwave", () -> createColorParticleType(true));

    public static final RegistryObject<SimpleParticleType> AUTUMN_LEAVES = PARTICLES.register(
            "autumn_leaves",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GINKGO_LEAVES = PARTICLES.register(
            "ginkgo_leaves",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RAGING_LIGHT = PARTICLES.register(
            "raging_light",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ALLURING_LIGHT = PARTICLES.register(
            "alluring_light",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SLIPSTREAM = PARTICLES.register(
            "slipstream",
            () -> new SimpleParticleType(true)
    );

    public static final RegistryObject<SimpleParticleType> DUST_CRUMBLE = PARTICLES.register(
            "dust_crumble",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> FIRE_CRUMBLE = PARTICLES.register(
            "fire_crumble",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SOUL_FIRE_CRUMBLE = PARTICLES.register(
            "soul_fire_crumble",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ROAD_ROLLER_SCRAP = PARTICLES.register(
            "road_roller_scrap",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ROAD_ROLLER_EXPLOSION = PARTICLES.register(
            "road_roller_explosion",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> ROAD_ROLLER_SMOKE = PARTICLES.register(
            "road_roller_smoke",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> TUSK_HOLE = PARTICLES.register(
            "tusk_hole",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> GOLDEN_SPIRAL = PARTICLES.register(
            "golden_spiral",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> INFINITE_SPIN = PARTICLES.register(
            "infinite_spin",
            () -> new SimpleParticleType(true)
    );

    public static final RegistryObject<SimpleParticleType> METALLICA_FIELD_PNG = PARTICLES.register("metallica_field_png", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> METALLICA_NAIL = PARTICLES.register("nail",
            () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> METALLICA_RAZOR = PARTICLES.register("razor",
            () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> METALLICA_SCISSORS = PARTICLES.register("scissors",
            () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> METALLICA_A = PARTICLES.register(
            "metallica_a", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> METALLICA_B = PARTICLES.register(
            "metallica_b", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> METALLICA_C = PARTICLES.register(
            "metallica_c", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> METALLICA_D = PARTICLES.register(
            "metallica_d", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> TOOTH = PARTICLES.register("tooth",
            () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> VITAL_ESSENCE = PARTICLES.register("vital_essence",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GE_WAVE = PARTICLES.register("ge_wave",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GOLDEN_CLOUD = PARTICLES.register("golden_cloud",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GOLDEN_CLOUD_SMALL_A = PARTICLES.register("golden_cloud_small_a",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GOLDEN_CLOUD_SMALL_B = PARTICLES.register("golden_cloud_small_b",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GOLDEN_CLOUD_SMALL_C = PARTICLES.register("golden_cloud_small_c",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GOLDEN_CLOUD_SMALL_D = PARTICLES.register("golden_cloud_small_d",
            () -> new SimpleParticleType(true));
    public static final RegistryObject<ParticleType<GESkinCrackParticleOptions>> GE_SKIN_CRACK =
            PARTICLES.register("ge_skin_crack", () -> createGESkinCrackParticleType(true));
    public static final RegistryObject<SimpleParticleType> REQUIEM_FLARE = PARTICLES.register("requiem_flare",
            () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> RAIN_BUBBLE = PARTICLES.register(
            "rain_bubble",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RAIN_SHARD_1 = PARTICLES.register(
            "rain_shard_1",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RAIN_SHARD_2 = PARTICLES.register(
            "rain_shard_2",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> RAIN_SHARD_3 = PARTICLES.register(
            "rain_shard_3",
            () -> new SimpleParticleType(true)
    );
    public static final RegistryObject<SimpleParticleType> SIMPLE_RAINDROP = PARTICLES.register(
            "simple_raindrop",
            () -> new SimpleParticleType(true)
    );

    public static @NotNull ParticleType<ColorParticleOptions> createColorParticleType(boolean alwaysSpawn) {
        return new ParticleType<>(alwaysSpawn, ColorParticleOptions.DESERIALIZER) {
            @Override
            public com.mojang.serialization.Codec<ColorParticleOptions> codec() {
                return ColorParticleOptions.codec(this);
            }
        };
    }

    public static @NotNull ParticleType<GESkinCrackParticleOptions> createGESkinCrackParticleType(boolean alwaysSpawn) {
        return new ParticleType<>(alwaysSpawn, GESkinCrackParticleOptions.DESERIALIZER) {
            @Override
            public com.mojang.serialization.Codec<GESkinCrackParticleOptions> codec() {
                return GESkinCrackParticleOptions.CODEC;
            }
        };
    }
}
