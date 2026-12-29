package net.hydra.jojomod.particles;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.*;

public class FabricParticlesClient {
    public static void registerClientParticles(){
        ParticleFactoryRegistry.getInstance().register(FabricParticles.HIT_IMPACT, ExplodeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.HALLUCINATORY_ACID_DRIP,
                HallucinatoryAcidDripParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PUNCH_MISS, PunchMissParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PUNCH_IMPACT_A, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PUNCH_IMPACT_B, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PUNCH_IMPACT_C, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.DISC_STEAL_HIT,
                DiscStealHitParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SEX_PISTOL_KICK, SexPistolKickParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLD_PUNCH_IMPACT_A, GoldPunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLD_PUNCH_IMPACT_B, GoldPunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLD_PUNCH_IMPACT_C, GoldPunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.REQUIEM_PUNCH_IMPACT_A, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.REQUIEM_PUNCH_IMPACT_B, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.REQUIEM_PUNCH_IMPACT_C, PunchImpactParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MELTING, BloodParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLOOD, BloodParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SWEAT, BloodParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLUE_BLOOD, BloodParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ENDER_BLOOD, BloodParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SMALL_EXPLOSION, SmallExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.POINTER, PointerParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.POINTER_SOFT, SmallPointerParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIR_CRACKLE, AirCrackleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.HEARTBEAT, HeartbeatParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.STAR, StarParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.HEART_ATTACK_MINI, HeartAttackMini.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ENERGY_DISTORTION, EnergyDistortionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PURPLE_STAR, StarParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLUE_SPARKLE, BlueSparkleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.UV_SPARKLE, UVSparkleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RED_SPARKLE, RedSparkleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ICE_SPARKLE, RedSparkleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MUD_RIPPLE, MudRippleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.VAMPIRE_AURA, VampireAuraParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MENACING, MenacingParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.VACUUM, VacuumParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.FLASH, FlashParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ZAP, ZapParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ORANGE_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLUE_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PURPLE_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GREEN_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.DREAD_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.CREAM_FLAME, StandFlameParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.FOG_CHAIN, VacuumParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BUBBLE_TRAIL, BubbleTrailParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.WARDEN_CLOCK, WardenClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.CLOCK, MandomClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLUE_CLOCK, MandomClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GREEN_CLOCK, MandomClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RED_CLOCK, MandomClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ORANGE_CLOCK, MandomClockParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.TIME_EMBER, TimeEmberParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MAGIC_HEART, MagicHeartParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.QUESTION, ConfusionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.CINDERELLA_GLOW, CinderellaGlowParticle.CinderellaGlowProvider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.D4C_LINES, D4CLinesParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PINK_SMOKE, CinderellaSmokeParticle.CosyProvider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLOOD_MIST, BloodMistParticle.CosyProvider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BUBBLE_POP, SoftBubblePopParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.MENGER, MengerParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.PLUNDER, PlunderParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.FRICTIONLESS, PlunderParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.EXCLAMATION, ExclamationParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.STITCH, StitchParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MOLD_DUST, MoldDustParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ZOMBIE_STITCH, ZombieStitchParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.OCCULT, OccultParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIRBUBBLE_PINK, AirBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIRBUBBLE_GREEN, AirBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIRBUBBLE_CYAN, AirBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIRBUBBLE_YELLOW, AirBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.AIRBUBBLE_BOMB, AirBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ENERGY_RIPPLE_SURFACE, EnergyRippleSurfaceParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ENERGY_RIPPLE, EnergyRippleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.WAKE_RIPPLE, WakeRippleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.DIVER_DOWN_FINAL, DiverDownFinalParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RIBCAGE, RibcageParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.HYPNO_SWIRL, HypnoSwirlParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.TUSK_VORTEX, TuskVortexParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MOLD, MoldParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RAGING_LIGHT, AnubisLightParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ALLURING_LIGHT, AnubisLightParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SLIPSTREAM, SlipstreamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.TUSK_HOLE, TuskHoleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_SPIRAL, GoldenSpiralParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.INFINITE_SPIN, GoldenSpiralParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.KILLER_QUEEN_EXPLOSION, KQExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PW_FIREBALL_EXPLOSION, PWFireballExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PW_BLASTWAVE_EXPLOSION, PWBlastwaveExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PW_MUSHROOM_EXPLOSION, PWMushroomExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PW_METEOR_WARNING, PlanetWavesMeteorWarning.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PW_METEOR_WARNING_FAST, PlanetWavesMeteorWarningFast.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLACK_SABBATH_MOVING_RIPPLE, BlackSabbathMovingRippleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BLACK_SABBATH_IDLE_RIPPLE, BlackSabbathIdleRippleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PURPLE_HAZE_SMOKE, PurpleHazeSmokeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.DISTORTION_SMOKE, DistortionSmokeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PURPLE_HAZE_BLASTWAVE, PurpleHazeBlastwaveParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.PUZZLE_PARTICLE, PuzzleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BABY_CRACKLE, BabyCrackleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.COLD_CRACKLE, ColdCrackleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.MAGIC_DUST, MagicDustParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.BRIEF_MAGIC_DUST, BriefMagicDustParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.DUST_CRUMBLE, DustCrumbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.FIRE_CRUMBLE, FireCrumbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SOUL_FIRE_CRUMBLE, FireCrumbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ROAD_ROLLER_SMOKE, RoadRollerSmokeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ROAD_ROLLER_EXPLOSION, RoadRollerExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.ROAD_ROLLER_SCRAP, RoadRollerScrapParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_A, MetallicaStickParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_B, MetallicaStickParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_C, MetallicaStickParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_D, MetallicaStickParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_FIELD_PNG, MetallicaFieldParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_NAIL, CritParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_RAZOR, CritParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.METALLICA_SCISSORS, CritParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.TOOTH, ToothParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.VITAL_ESSENCE, VitalEssenceParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GE_WAVE, GEWaveParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_CLOUD, GoldenCloudParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_CLOUD_SMALL_A, GoldenCloudSmallParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_CLOUD_SMALL_B, GoldenCloudSmallParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_CLOUD_SMALL_C, GoldenCloudSmallParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GOLDEN_CLOUD_SMALL_D, GoldenCloudSmallParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GE_SKIN_CRACK, GESkinCrackParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.REQUIEM_FLARE, RequiemFlareParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.AUTUMN_LEAVES, AutumnLeavesParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.GINKGO_LEAVES, GinkgoLeavesParticle.Provider::new);

        ParticleFactoryRegistry.getInstance().register(FabricParticles.RAIN_BUBBLE, RainBubbleParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RAIN_SHARD_1, RainShardParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RAIN_SHARD_2, RainShardParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.RAIN_SHARD_3, RainShardParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(FabricParticles.SIMPLE_RAINDROP, SimpleRaindropParticle.Provider::new);
    }
}
