package net.hydra.jojomod.particles;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.event.ModParticles;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import org.jetbrains.annotations.NotNull;


public class FabricParticles {
    public static final SimpleParticleType HIT_IMPACT = FabricParticleTypes.simple();
    public static final SimpleParticleType HALLUCINATORY_ACID_DRIP = FabricParticleTypes.simple();
    public static final SimpleParticleType PUNCH_MISS = FabricParticleTypes.simple();
    public static final SimpleParticleType PUNCH_IMPACT_A = FabricParticleTypes.simple();
    public static final SimpleParticleType PUNCH_IMPACT_B = FabricParticleTypes.simple();
    public static final SimpleParticleType PUNCH_IMPACT_C = FabricParticleTypes.simple();
    public static final SimpleParticleType DISC_STEAL_HIT = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLD_PUNCH_IMPACT_A = FabricParticleTypes.simple();
    public static final SimpleParticleType SEX_PISTOL_KICK = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLD_PUNCH_IMPACT_B = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLD_PUNCH_IMPACT_C = FabricParticleTypes.simple();
    public static final SimpleParticleType REQUIEM_PUNCH_IMPACT_A = FabricParticleTypes.simple();
    public static final SimpleParticleType REQUIEM_PUNCH_IMPACT_B = FabricParticleTypes.simple();
    public static final SimpleParticleType REQUIEM_PUNCH_IMPACT_C = FabricParticleTypes.simple();
    public static final SimpleParticleType MELTING = FabricParticleTypes.simple();
    public static final SimpleParticleType BLOOD = FabricParticleTypes.simple();
    public static final SimpleParticleType SWEAT = FabricParticleTypes.simple();
    public static final SimpleParticleType POINTER = FabricParticleTypes.simple();
    public static final SimpleParticleType POINTER_SOFT = FabricParticleTypes.simple();
    public static final SimpleParticleType BLUE_BLOOD = FabricParticleTypes.simple();
    public static final SimpleParticleType ENDER_BLOOD = FabricParticleTypes.simple();
    public static final SimpleParticleType SMALL_EXPLOSION = FabricParticleTypes.simple();
    public static final SimpleParticleType AIR_CRACKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType HEARTBEAT = FabricParticleTypes.simple();
    public static final SimpleParticleType STAR = FabricParticleTypes.simple();
    public static final SimpleParticleType HEART_ATTACK_MINI = FabricParticleTypes.simple();
    public static final SimpleParticleType ENERGY_DISTORTION = FabricParticleTypes.simple();
    public static final SimpleParticleType PURPLE_STAR = FabricParticleTypes.simple();
    public static final SimpleParticleType BLUE_SPARKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType UV_SPARKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType RED_SPARKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType ICE_SPARKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType MUD_RIPPLE = FabricParticleTypes.simple();
    public static final SimpleParticleType VAMPIRE_AURA = FabricParticleTypes.simple();
    public static final SimpleParticleType MENACING = FabricParticleTypes.simple();
    public static final SimpleParticleType VACUUM = FabricParticleTypes.simple();
    public static final SimpleParticleType FLASH = FabricParticleTypes.simple();
    public static final SimpleParticleType ZAP = FabricParticleTypes.simple();
    public static final SimpleParticleType ORANGE_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType BLUE_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType PURPLE_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType GREEN_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType DREAD_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType CREAM_FLAME = FabricParticleTypes.simple();
    public static final SimpleParticleType FOG_CHAIN = FabricParticleTypes.simple();
    public static final SimpleParticleType BUBBLE_TRAIL = FabricParticleTypes.simple();
    public static final SimpleParticleType WARDEN_CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType RED_CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType BLUE_CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType GREEN_CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType ORANGE_CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType TIME_EMBER = FabricParticleTypes.simple();
    public static final SimpleParticleType MAGIC_HEART = FabricParticleTypes.simple();
    public static final SimpleParticleType QUESTION = FabricParticleTypes.simple();
    public static final SimpleParticleType CLOCK = FabricParticleTypes.simple();
    public static final SimpleParticleType CINDERELLA_GLOW = FabricParticleTypes.simple();
    public static final SimpleParticleType PINK_SMOKE = FabricParticleTypes.simple();
    public static final SimpleParticleType BLOOD_MIST = FabricParticleTypes.simple();
    public static final SimpleParticleType D4C_LINES = FabricParticleTypes.simple();
    public static final SimpleParticleType BUBBLE_POP = FabricParticleTypes.simple();
    public static final SimpleParticleType PLUNDER = FabricParticleTypes.simple();

    public static final SimpleParticleType MENGER = FabricParticleTypes.simple();

    public static final SimpleParticleType FRICTIONLESS = FabricParticleTypes.simple();
    public static final SimpleParticleType EXCLAMATION = FabricParticleTypes.simple();
    public static final SimpleParticleType BABY_CRACKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType COLD_CRACKLE = FabricParticleTypes.simple();
    public static final SimpleParticleType MAGIC_DUST = FabricParticleTypes.simple();
    public static final SimpleParticleType ROAD_ROLLER_EXPLOSION = FabricParticleTypes.simple();
    public static final SimpleParticleType ROAD_ROLLER_SMOKE = FabricParticleTypes.simple();
    public static final SimpleParticleType ROAD_ROLLER_SCRAP = FabricParticleTypes.simple();

    public static final SimpleParticleType BRIEF_MAGIC_DUST = FabricParticleTypes.simple();
    public static final SimpleParticleType STITCH = FabricParticleTypes.simple();
    public static final SimpleParticleType ZOMBIE_STITCH = FabricParticleTypes.simple();
    public static final SimpleParticleType OCCULT = FabricParticleTypes.simple();
    public static final SimpleParticleType AIRBUBBLE_PINK = FabricParticleTypes.simple();
    public static final SimpleParticleType AIRBUBBLE_GREEN = FabricParticleTypes.simple();
    public static final SimpleParticleType AIRBUBBLE_YELLOW = FabricParticleTypes.simple();
    public static final SimpleParticleType AIRBUBBLE_BOMB = FabricParticleTypes.simple();
    public static final SimpleParticleType AIRBUBBLE_CYAN = FabricParticleTypes.simple();
    public static final SimpleParticleType ENERGY_RIPPLE_SURFACE = FabricParticleTypes.simple();
    public static final SimpleParticleType ENERGY_RIPPLE = FabricParticleTypes.simple();
    public static final SimpleParticleType WAKE_RIPPLE = FabricParticleTypes.simple();
    public static final SimpleParticleType DIVER_DOWN_FINAL = FabricParticleTypes.simple();
    public static final SimpleParticleType RIBCAGE = FabricParticleTypes.simple();
    public static final SimpleParticleType HYPNO_SWIRL = FabricParticleTypes.simple();
    public static final SimpleParticleType TUSK_VORTEX = FabricParticleTypes.simple();
    public static final SimpleParticleType RAGING_LIGHT = FabricParticleTypes.simple();
    public static final SimpleParticleType ALLURING_LIGHT = FabricParticleTypes.simple();
    public static final SimpleParticleType SLIPSTREAM = FabricParticleTypes.simple();
    public static final SimpleParticleType TUSK_HOLE = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_SPIRAL = FabricParticleTypes.simple();
    public static final SimpleParticleType INFINITE_SPIN = FabricParticleTypes.simple();
    public static final SimpleParticleType KILLER_QUEEN_EXPLOSION = FabricParticleTypes.simple();
    public static final ParticleType<ColorParticleOptions> PW_FIREBALL_EXPLOSION = createColorParticleType(true);
    public static final ParticleType<ColorParticleOptions> PW_BLASTWAVE_EXPLOSION = createColorParticleType(true);
    public static final ParticleType<ColorParticleOptions> PW_MUSHROOM_EXPLOSION = createColorParticleType(true);
    public static final ParticleType<ColorParticleOptions> PW_METEOR_WARNING = createColorParticleType(true);
    public static final ParticleType<ColorParticleOptions> PW_METEOR_WARNING_FAST = createColorParticleType(true);
    public static final SimpleParticleType BLACK_SABBATH_MOVING_RIPPLE = FabricParticleTypes.simple();
    public static final SimpleParticleType BLACK_SABBATH_IDLE_RIPPLE = FabricParticleTypes.simple();

    public static final ParticleType<ColorParticleOptions> PURPLE_HAZE_SMOKE = createColorParticleType(true);
    public static final SimpleParticleType DISTORTION_SMOKE = FabricParticleTypes.simple(true);
    public static final ParticleType<ColorParticleOptions> PURPLE_HAZE_BLASTWAVE = createColorParticleType(true);
    public static final SimpleParticleType AUTUMN_LEAVES = FabricParticleTypes.simple();
    public static final SimpleParticleType GINKGO_LEAVES = FabricParticleTypes.simple();

    public static final ParticleType<ColorParticleOptions> PUZZLE_PARTICLE = createColorParticleType(false);

    public static final ParticleType<ColorParticleOptions> MOLD_DUST = createColorParticleType(true);

    public static final ParticleType<ColorParticleOptions> MOLD = createColorParticleType(false);

    public static final SimpleParticleType DUST_CRUMBLE = FabricParticleTypes.simple();
    public static final SimpleParticleType FIRE_CRUMBLE = FabricParticleTypes.simple();
    public static final SimpleParticleType SOUL_FIRE_CRUMBLE = FabricParticleTypes.simple();

    public static final SimpleParticleType METALLICA_A = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_B = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_C = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_D = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_FIELD_PNG = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_NAIL = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_RAZOR = FabricParticleTypes.simple();
    public static final SimpleParticleType METALLICA_SCISSORS = FabricParticleTypes.simple();

    public static final SimpleParticleType TOOTH = FabricParticleTypes.simple();

    public static final SimpleParticleType VITAL_ESSENCE = FabricParticleTypes.simple();
    public static final SimpleParticleType GE_WAVE = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_CLOUD = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_CLOUD_SMALL_A = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_CLOUD_SMALL_B = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_CLOUD_SMALL_C = FabricParticleTypes.simple();
    public static final SimpleParticleType GOLDEN_CLOUD_SMALL_D = FabricParticleTypes.simple();
    public static final ParticleType<GESkinCrackParticleOptions> GE_SKIN_CRACK =
            FabricParticleTypes.complex(GESkinCrackParticleOptions.DESERIALIZER);
    public static final SimpleParticleType REQUIEM_FLARE = FabricParticleTypes.simple();

    public static final SimpleParticleType RAIN_BUBBLE = FabricParticleTypes.simple();
    public static final SimpleParticleType RAIN_SHARD_1 = FabricParticleTypes.simple();
    public static final SimpleParticleType RAIN_SHARD_2 = FabricParticleTypes.simple();
    public static final SimpleParticleType RAIN_SHARD_3 = FabricParticleTypes.simple();
    public static final SimpleParticleType SIMPLE_RAINDROP = FabricParticleTypes.simple();

    public static void registerParticles(){
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("hit_impact"), HIT_IMPACT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("punch_miss"), PUNCH_MISS);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("punch_impact_a"), PUNCH_IMPACT_A);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("punch_impact_b"), PUNCH_IMPACT_B);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("punch_impact_c"), PUNCH_IMPACT_C);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("disc_steal_hit"), DISC_STEAL_HIT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("gold_punch_impact_a"), GOLD_PUNCH_IMPACT_A);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("sex_pistol_kick"), SEX_PISTOL_KICK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("gold_punch_impact_b"), GOLD_PUNCH_IMPACT_B);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("gold_punch_impact_c"), GOLD_PUNCH_IMPACT_C);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("requiem_punch_impact_a"), REQUIEM_PUNCH_IMPACT_A);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("requiem_punch_impact_b"), REQUIEM_PUNCH_IMPACT_B);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("requiem_punch_impact_c"), REQUIEM_PUNCH_IMPACT_C);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("melting"), MELTING);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blood"), BLOOD);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("sweat"), SWEAT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pointer"), POINTER);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pointer_soft"), POINTER_SOFT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("star"), STAR);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("heart_attack_mini"), HEART_ATTACK_MINI);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("energy_distortion"), ENERGY_DISTORTION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("purple_star"), PURPLE_STAR);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blue_sparkle"), BLUE_SPARKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("uv_sparkle"), UV_SPARKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("red_sparkle"), RED_SPARKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ice_sparkle"), ICE_SPARKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("mud_ripple"), MUD_RIPPLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("vampire_aura"), VAMPIRE_AURA);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blue_blood"), BLUE_BLOOD);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ender_blood"), ENDER_BLOOD);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("small_explosion"), SMALL_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("air_crackle"), AIR_CRACKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("heartbeat"), HEARTBEAT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("menacing"), MENACING);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("vacuum"), VACUUM);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("flash"), FLASH);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("zap"), ZAP);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("fog_chain"), FOG_CHAIN);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("bubble_trail"), BUBBLE_TRAIL);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("warden_clock"), WARDEN_CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("orange_flame"), ORANGE_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blue_flame"), BLUE_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("purple_flame"), PURPLE_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("green_flame"), GREEN_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("dread_flame"), DREAD_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("cream_flame"), CREAM_FLAME);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("cinderella_glow"), CINDERELLA_GLOW);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pink_smoke"), PINK_SMOKE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blood_mist"), BLOOD_MIST);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("hallucinatory_acid_drip"), HALLUCINATORY_ACID_DRIP);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("soft_bubble_pop"), BUBBLE_POP);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("plunder"), PLUNDER);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("menger"), MENGER);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("frictionless"), FRICTIONLESS);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("exclamation"), EXCLAMATION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("d4c_lines"), D4C_LINES);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("stitch"), STITCH);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("mold_dust"), MOLD_DUST);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("zombie_stitch"), ZOMBIE_STITCH);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("occult"), OCCULT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("airbubble_pink"), AIRBUBBLE_PINK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("airbubble_cyan"), AIRBUBBLE_CYAN);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("airbubble_bomb"), AIRBUBBLE_BOMB);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("airbubble_yellow"), AIRBUBBLE_YELLOW);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("airbubble_green"), AIRBUBBLE_GREEN);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("energy_ripple_surface"), ENERGY_RIPPLE_SURFACE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("energy_ripple"), ENERGY_RIPPLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("wake_ripple"), WAKE_RIPPLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ribcage"), RIBCAGE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("diver_down_final"), DIVER_DOWN_FINAL);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("mold"), MOLD);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("raging_light"), RAGING_LIGHT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("alluring_light"), ALLURING_LIGHT);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("slipstream"), SLIPSTREAM);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("tusk_hole"), TUSK_HOLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_spiral"), GOLDEN_SPIRAL);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("infinite_spin"), INFINITE_SPIN);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("hypno_swirl"), HYPNO_SWIRL);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("tusk_vortex"), TUSK_VORTEX);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("clock"), CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("red_clock"), RED_CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("blue_clock"), BLUE_CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("green_clock"), GREEN_CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("orange_clock"), ORANGE_CLOCK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("time_ember"), TIME_EMBER);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("magic_heart"), MAGIC_HEART);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("question"), QUESTION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("baby_crackle"), BABY_CRACKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("cold_crackle"), COLD_CRACKLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("magic_dust"), MAGIC_DUST);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("brief_magic_dust"), BRIEF_MAGIC_DUST);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("killer_queen_explosion"), KILLER_QUEEN_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("black_sabbath_moving_ripple"), BLACK_SABBATH_MOVING_RIPPLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("black_sabbath_idle_ripple"), BLACK_SABBATH_IDLE_RIPPLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pw_fireball_explosion"), PW_FIREBALL_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pw_blastwave_explosion"), PW_BLASTWAVE_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pw_mushroom_explosion"), PW_MUSHROOM_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pw_meteor_warning"), PW_METEOR_WARNING);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("pw_meteor_warning_fast"), PW_METEOR_WARNING_FAST);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("purple_haze_smoke"), PURPLE_HAZE_SMOKE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("distortion_smoke"), DISTORTION_SMOKE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("purple_haze_blastwave"), PURPLE_HAZE_BLASTWAVE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("kn_piece"), PUZZLE_PARTICLE);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("autumn_leaves"), AUTUMN_LEAVES);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ginkgo_leaves"), GINKGO_LEAVES);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("road_roller_explosion"), ROAD_ROLLER_EXPLOSION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("road_roller_smoke"), ROAD_ROLLER_SMOKE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("road_roller_scrap"), ROAD_ROLLER_SCRAP);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("dust_crumble"), DUST_CRUMBLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("fire_crumble"), FIRE_CRUMBLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("soul_fire_crumble"), SOUL_FIRE_CRUMBLE);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("metallica_a"), METALLICA_A);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("metallica_b"), METALLICA_B);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("metallica_c"), METALLICA_C);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("metallica_d"), METALLICA_D);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("metallica_field_png"), METALLICA_FIELD_PNG);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("nail"), METALLICA_NAIL);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("razor"), METALLICA_RAZOR);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("scissors"), METALLICA_SCISSORS);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("tooth"), TOOTH);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("vital_essence"), VITAL_ESSENCE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ge_wave"), GE_WAVE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_cloud"), GOLDEN_CLOUD);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_cloud_small_a"), GOLDEN_CLOUD_SMALL_A);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_cloud_small_b"), GOLDEN_CLOUD_SMALL_B);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_cloud_small_c"), GOLDEN_CLOUD_SMALL_C);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("golden_cloud_small_d"), GOLDEN_CLOUD_SMALL_D);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("ge_skin_crack"), GE_SKIN_CRACK);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("requiem_flare"), REQUIEM_FLARE);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("rain_bubble"), RAIN_BUBBLE);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("rain_shard_1"), RAIN_SHARD_1);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("rain_shard_2"), RAIN_SHARD_2);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("rain_shard_3"), RAIN_SHARD_3);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Roundabout.location("simple_raindrop"), SIMPLE_RAINDROP);

        ModParticles.MELTING = MELTING;
        ModParticles.HALLUCINATORY_ACID_DRIP = HALLUCINATORY_ACID_DRIP;
        ModParticles.BLOOD = BLOOD;
        ModParticles.SWEAT = SWEAT;
        ModParticles.BLUE_BLOOD = BLUE_BLOOD;
        ModParticles.ENDER_BLOOD = ENDER_BLOOD;
        ModParticles.SMALL_EXPLOSION = SMALL_EXPLOSION;
        ModParticles.HIT_IMPACT = HIT_IMPACT;
        ModParticles.AIR_CRACKLE = AIR_CRACKLE;
        ModParticles.HEARTBEAT = HEARTBEAT;
        ModParticles.MENACING = MENACING;
        ModParticles.PUNCH_IMPACT_A = PUNCH_IMPACT_A;
        ModParticles.PUNCH_IMPACT_B = PUNCH_IMPACT_B;
        ModParticles.PUNCH_IMPACT_C = PUNCH_IMPACT_C;
        ModParticles.DISC_STEAL_HIT = DISC_STEAL_HIT;
        ModParticles.SEX_PISTOL_KICK = SEX_PISTOL_KICK;
        ModParticles.GOLD_PUNCH_IMPACT_A = GOLD_PUNCH_IMPACT_A;
        ModParticles.GOLD_PUNCH_IMPACT_B = GOLD_PUNCH_IMPACT_B;
        ModParticles.GOLD_PUNCH_IMPACT_C = GOLD_PUNCH_IMPACT_C;
        ModParticles.REQUIEM_PUNCH_IMPACT_A = REQUIEM_PUNCH_IMPACT_A;
        ModParticles.REQUIEM_PUNCH_IMPACT_B = REQUIEM_PUNCH_IMPACT_B;
        ModParticles.REQUIEM_PUNCH_IMPACT_C = REQUIEM_PUNCH_IMPACT_C;
        ModParticles.PUNCH_MISS = PUNCH_MISS;
        ModParticles.VACUUM = VACUUM;
        ModParticles.FLASH = FLASH;
        ModParticles.STAR = STAR;
        ModParticles.HEART_ATTACK_MINI = HEART_ATTACK_MINI;
        ModParticles.ENERGY_DISTORTION = ENERGY_DISTORTION;
        ModParticles.PURPLE_STAR = PURPLE_STAR;
        ModParticles.BLUE_SPARKLE = BLUE_SPARKLE;
        ModParticles.UV_SPARKLE = UV_SPARKLE;
        ModParticles.RED_SPARKLE = RED_SPARKLE;
        ModParticles.ICE_SPARKLE = ICE_SPARKLE;
        ModParticles.VAMPIRE_AURA = VAMPIRE_AURA;
        ModParticles.FOG_CHAIN = FOG_CHAIN;
        ModParticles.BUBBLE_TRAIL = BUBBLE_TRAIL;
        ModParticles.WARDEN_CLOCK = WARDEN_CLOCK;
        ModParticles.CLOCK = CLOCK;
        ModParticles.RED_CLOCK = RED_CLOCK;
        ModParticles.BLUE_CLOCK = BLUE_CLOCK;
        ModParticles.GREEN_CLOCK = GREEN_CLOCK;
        ModParticles.ORANGE_CLOCK = ORANGE_CLOCK;
        ModParticles.TIME_EMBER = TIME_EMBER;
        ModParticles.MAGIC_HEART = MAGIC_HEART;
        ModParticles.QUESTION = QUESTION;
        ModParticles.POINTER = POINTER;
        ModParticles.ZAP = ZAP;
        ModParticles.POINTER_SOFT = POINTER_SOFT;
        ModParticles.ORANGE_FLAME = ORANGE_FLAME;
        ModParticles.BLUE_FLAME = BLUE_FLAME;
        ModParticles.PURPLE_FLAME = PURPLE_FLAME;
        ModParticles.GREEN_FLAME = GREEN_FLAME;
        ModParticles.DREAD_FLAME = DREAD_FLAME;
        ModParticles.CREAM_FLAME = CREAM_FLAME;
        ModParticles.CINDERELLA_GLOW = CINDERELLA_GLOW;
        ModParticles.D4C_LINES = D4C_LINES;
        ModParticles.PINK_SMOKE = PINK_SMOKE;
        ModParticles.BLOOD_MIST = BLOOD_MIST;
        ModParticles.BUBBLE_POP = BUBBLE_POP;
        ModParticles.MENGER = MENGER;
        ModParticles.PLUNDER = PLUNDER;
        ModParticles.FRICTIONLESS = FRICTIONLESS;
        ModParticles.EXCLAMATION = EXCLAMATION;
        ModParticles.BABY_CRACKLE = BABY_CRACKLE;
        ModParticles.COLD_CRACKLE = COLD_CRACKLE;
        ModParticles.MAGIC_DUST = MAGIC_DUST;
        ModParticles.BRIEF_MAGIC_DUST = BRIEF_MAGIC_DUST;
        ModParticles.STITCH = STITCH;
        ModParticles.ZOMBIE_STITCH = ZOMBIE_STITCH;
        ModParticles.MOLD_DUST = MOLD_DUST;
        ModParticles.OCCULT = OCCULT;
        ModParticles.AIRBUBBLE_PINK = AIRBUBBLE_PINK;
        ModParticles.AIRBUBBLE_GREEN = AIRBUBBLE_GREEN;
        ModParticles.AIRBUBBLE_CYAN = AIRBUBBLE_CYAN;
        ModParticles.AIRBUBBLE_YELLOW = AIRBUBBLE_YELLOW;
        ModParticles.AIRBUBBLE_BOMB = AIRBUBBLE_BOMB;
        ModParticles.ENERGY_RIPPLE_SURFACE = ENERGY_RIPPLE_SURFACE;
        ModParticles.ENERGY_RIPPLE = ENERGY_RIPPLE;
        ModParticles.WAKE_RIPPLE = WAKE_RIPPLE;
        ModParticles.DIVER_DOWN_FINAL = DIVER_DOWN_FINAL;
        ModParticles.RIBCAGE = RIBCAGE;
        ModParticles.HYPNO_SWIRL = HYPNO_SWIRL;
        ModParticles.TUSK_VORTEX = TUSK_VORTEX;
        ModParticles.MOLD = MOLD;
        ModParticles.RAGING_LIGHT = RAGING_LIGHT;
        ModParticles.ALLURING_LIGHT = ALLURING_LIGHT;
        ModParticles.SLIPSTREAM = SLIPSTREAM;
        ModParticles.TUSK_HOLE = TUSK_HOLE;
        ModParticles.GOLDEN_SPIRAL = GOLDEN_SPIRAL;
        ModParticles.INFINITE_SPIN = INFINITE_SPIN;
        ModParticles.KILLER_QUEEN_EXPLOSION = KILLER_QUEEN_EXPLOSION;
        ModParticles.PW_FIREBALL_EXPLOSION = PW_FIREBALL_EXPLOSION;
        ModParticles.PW_BLASTWAVE_EXPLOSION = PW_BLASTWAVE_EXPLOSION;
        ModParticles.PW_MUSHROOM_EXPLOSION = PW_MUSHROOM_EXPLOSION;
        ModParticles.PW_METEOR_WARNING = PW_METEOR_WARNING;
        ModParticles.PW_METEOR_WARNING_FAST = PW_METEOR_WARNING_FAST;
        ModParticles.BLACK_SABBATH_MOVING_RIPPLE = BLACK_SABBATH_MOVING_RIPPLE;
        ModParticles.BLACK_SABBATH_IDLE_RIPPLE = BLACK_SABBATH_IDLE_RIPPLE;

        ModParticles.PURPLE_HAZE_SMOKE = PURPLE_HAZE_SMOKE;
        ModParticles.DISTORTION_SMOKE = DISTORTION_SMOKE;
        ModParticles.PURPLE_HAZE_BLASTWAVE = PURPLE_HAZE_BLASTWAVE;

        ModParticles.PUZZLE_PARTICLE = PUZZLE_PARTICLE;

        ModParticles.AUTUMN_LEAVES = AUTUMN_LEAVES;
        ModParticles.GINKGO_LEAVES = GINKGO_LEAVES;

        ModParticles.ROAD_ROLLER_EXPLOSION = ROAD_ROLLER_EXPLOSION;
        ModParticles.ROAD_ROLLER_SMOKE = ROAD_ROLLER_SMOKE;
        ModParticles.ROAD_ROLLER_SCRAP = ROAD_ROLLER_SCRAP;

        ModParticles.DUST_CRUMBLE = DUST_CRUMBLE;
        ModParticles.FIRE_CRUMBLE = FIRE_CRUMBLE;
        ModParticles.SOUL_FIRE_CRUMBLE = SOUL_FIRE_CRUMBLE;

        ModParticles.METALLICA_A = METALLICA_A;
        ModParticles.METALLICA_B = METALLICA_B;
        ModParticles.METALLICA_C = METALLICA_C;
        ModParticles.METALLICA_D = METALLICA_D;
        ModParticles.METALLICA_FIELD_PNG = METALLICA_FIELD_PNG;
        ModParticles.METALLICA_NAIL = METALLICA_NAIL;
        ModParticles.METALLICA_RAZOR = METALLICA_RAZOR;
        ModParticles.METALLICA_SCISSORS = METALLICA_SCISSORS;

        ModParticles.TOOTH = TOOTH;

        ModParticles.VITAL_ESSENCE = VITAL_ESSENCE;
        ModParticles.GE_WAVE = GE_WAVE;
        ModParticles.GOLDEN_CLOUD = GOLDEN_CLOUD;
        ModParticles.GOLDEN_CLOUD_SMALL_A = GOLDEN_CLOUD_SMALL_A;
        ModParticles.GOLDEN_CLOUD_SMALL_B = GOLDEN_CLOUD_SMALL_B;
        ModParticles.GOLDEN_CLOUD_SMALL_C = GOLDEN_CLOUD_SMALL_C;
        ModParticles.GOLDEN_CLOUD_SMALL_D = GOLDEN_CLOUD_SMALL_D;
        ModParticles.GE_SKIN_CRACK = GE_SKIN_CRACK;
        ModParticles.REQUIEM_FLARE = REQUIEM_FLARE;

        ModParticles.RAIN_BUBBLE = RAIN_BUBBLE;
        ModParticles.RAIN_SHARD_1 = RAIN_SHARD_1;
        ModParticles.RAIN_SHARD_2 = RAIN_SHARD_2;
        ModParticles.RAIN_SHARD_3 = RAIN_SHARD_3;
        ModParticles.SIMPLE_RAINDROP = SIMPLE_RAINDROP;
    }

    public static @NotNull ParticleType<ColorParticleOptions> createColorParticleType(boolean alwaysSpawn) {
        return new ParticleType<>(alwaysSpawn, ColorParticleOptions.DESERIALIZER) {
            @Override
            public Codec<ColorParticleOptions> codec() {
                return ColorParticleOptions.codec(this);
            }
        };
    }
}
