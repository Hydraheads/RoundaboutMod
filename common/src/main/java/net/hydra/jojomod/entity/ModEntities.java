package net.hydra.jojomod.entity;

import net.hydra.jojomod.entity.cmoon.GravityGlyph;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.badCompanyTroops.*;
import net.hydra.jojomod.entity.gold_experience.*;
import net.hydra.jojomod.entity.mobs.*;
import net.hydra.jojomod.entity.corpses.*;
import net.hydra.jojomod.entity.npcs.*;
import net.hydra.jojomod.entity.objects.*;
import net.hydra.jojomod.entity.paintings.*;
import net.hydra.jojomod.entity.pathfinding.AnubisPossessorEntity;
import net.hydra.jojomod.entity.pathfinding.CommandDiscPossession;
import net.hydra.jojomod.entity.pathfinding.GroundBubbleEntity;
import net.hydra.jojomod.entity.pathfinding.GroundHurricaneEntity;
import net.hydra.jojomod.entity.pathfinding.TuskHoleEntity;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.substand.*;
import net.hydra.jojomod.entity.visages.mobs.*;
import net.hydra.jojomod.entity.zombie_minion.*;
import net.hydra.jojomod.entity.projectile.HallucinatoryAcidProjectile;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import org.joml.Vector2f;

public class ModEntities {
    public static EntityType<CMoonEntity> C_MOON;
    public static EntityType<InvertedBlock> C_MOON_INVERTED_BLOCK;
    public static EntityType<GravityGlyph> C_MOON_GRAVITY_GLYPH;

    /** Entities are referenced in these files, but forge and fabric need to update
     * these with their registration data separately.*/

    public static float justiceHeight = 0.65f;
    public static float justiceWidth = 0.65F;
    public static EntityType<TerrierEntity> TERRIER_DOG;
    public static EntityType<FalconEntity> FALCON;
    public static EntityType<PlanktonColonyEntity> PLANKTON_COLONY;
    public static EntityType<Snake> SNAKE;
    public static EntityType<Piranha> PIRANHA;
    public static EntityType<Butterfly> BUTTERFLY;
    public static EntityType<Zombiefish> ZOMBIEFISH;
    public static EntityType<AnubisGuardian> ANUBIS_GUARDIAN;
    public static EntityType<TheWorldEntity> THE_WORLD;
    public static EntityType<TheWorldEntity> THE_WORLD_ULTIMATE;
    public static EntityType<WhitesnakeEntity> WHITESNAKE;
    public static EntityType<D4CEntity> D4C;
    public static EntityType<D4CEntity> D4C_OLD;
    public static EntityType<D4CEntity> D4C_OLDER;
    public static EntityType<D4CEntity> D4C_ULTIMATE;
    public static EntityType<DG13Entity> D4C_DG13;
    public static EntityType<KingCrimsonEntity> KING_CRIMSON;
    public static EntityType<ReaperKingCrimsonEntity> KING_CRIMSON_REAPER;
    public static EntityType<StarPlatinumEntity> STAR_PLATINUM;
    public static EntityType<JusticeEntity> JUSTICE;
    public static EntityType<MagiciansRedEntity> MAGICIANS_RED;
    public static EntityType<MagiciansRedEntity> MAGICIANS_RED_OVA;
    public static EntityType<RattEntity> RATT;
    public static EntityType<ReddEntity> REDD;
    public static EntityType<ChairRattEntity> CHAIR_RATT;
    public static EntityType<FleshPileEntity> FLESH_PILE;
    public static EntityType<PurpleHazeEntity> PURPLE_HAZE;
    public static EntityType<CreamEntity> CREAM;
    public static EntityType<PearlJamEntity> PEARL_JAM;
    public static EntityType<SurvivorEntity> SURVIVOR;
    public static EntityType<GreenDayEntity> GREEN_DAY;
    public static EntityType<GreenDayBetaEntity> GREEN_DAY_BETA;
    public static EntityType<SeperatedLegsEntity> SEPERATED_LEGS;
    public static EntityType<SeperatedArmEntity> SEPERATED_ARM;
    public static EntityType<SeperatedArmSlimEntity> SEPERATED_ARM_SLIM;
    public static EntityType<LeftSeperatedArmSlimEntity> LEFT_SEPERATED_ARM_SLIM;
    public static EntityType<LeftSeperatedArmEntity> LEFT_SEPERATED_ARM;
    public static EntityType<SoftAndWetEntity> SOFT_AND_WET;
    public static EntityType<SoftAndWetEntity> SOFT_AND_WET_KING;
    public static EntityType<SoftAndWetEntity> SOFT_AND_WET_DROWNED;
    public static EntityType<SoftAndWetEntity> SOFT_AND_WET_DEBUT;
    public static EntityType<SoftAndWetEntity> SOFT_AND_WET_KILLER_QUEEN;
    public static EntityType<KillerQueenEntity> KILLER_QUEEN;
    public static EntityType<MadeInHeavenEntity> MADE_IN_HEAVEN;
    public static EntityType<JumpinJackFlashEntity> JUMPIN_JACK_FLASH;
    public static EntityType<BlockBombEntity> BLOCK_BOMB;
    public static EntityType<SheerHeartAttackEntity> SHEER_HEART_ATTACK;
    public static EntityType<TrackingCloudEntity> TRACKING_CLOUD;
    public static EntityType<CinderellaEntity> CINDERELLA;
    public static EntityType<CaliforniaKingBedEntity> CALIFORNIA_KING_BED;
    public static EntityType<OzonBabyEntity> OZON_BABY;
    public static EntityType<PlanetWavesEntity> PLANET_WAVES;
    public static EntityType<PlanetWavesSpartaEntity> PLANET_WAVES_SPARTA;
    public static EntityType<PlanetWavesCosmicEntity> PLANET_WAVES_COSMIC;
    public static EntityType<PlanetWavesCoconutEntity> PLANET_WAVES_COCONUT;
    public static EntityType<PlanetWavesExiledEntity> PLANET_WAVES_EXILED;
    public static EntityType<TwoHundredBalloonsEntity> TWO_HUNDRED_BALLOONS;
    public static EntityType<ManhattanTransferEntity> MANHATTAN_TRANSFER;
    public static EntityType<PollinationTransferEntity> POLLINATION_TRANSFER;
    public static EntityType<BlazeTransferEntity> BLAZE_TRANSFER;
    public static EntityType<BlackSabbathEntity> BLACK_SABBATH;
    public static EntityType<BeachSabbathEntity> BEACH_SABBATH;
    public static EntityType<BlackSantaSabbathEntity> SANTA_SABBATH;
    public static EntityType<CowboySabbathEntity> COWBOY_SABBATH;
    public static EntityType<GrabbedMobSoul> GRABBED_MOB_SOUL;
    public static EntityType<GrabbedMobSoulPlayerLarge> GRABBED_PLAYER_SOUL;
    public static EntityType<GrabbedMobSoulPlayerSlim> GRABBED_PLAYER_SOUL_SLIM;
    public static EntityType<MandomEntity> GRABBED_MANDOM;
    public static EntityType<HeyYaEntity> GRABBED_HEY_YA;
    public static EntityType<WalkingHeartEntity> WALKING_HEART;
    public static EntityType<JusticePirateEntity> JUSTICE_PIRATE;
    public static EntityType<DarkMirageEntity> DARK_MIRAGE;
    public static EntityType<KingNothingEntity> KING_NOTHING;
    public static EntityType<TuskEntity> TUSK_A1;
    public static EntityType<TuskEntity> TUSK_A2;
    public static EntityType<TuskEntity> TUSK_A3;
    public static EntityType<TuskEntity> TUSK_A4;
    public static EntityType<AnubisEntity> ANUBIS;
    public static EntityType<VillagerMinion> VILLAGER_MINION;
    public static EntityType<AxolotlMinion> AXOLOTL_MINION;
    public static EntityType<ChickenMinion> CHICKEN_MINION;
    public static EntityType<DogMinion> DOG_MINION;
    public static EntityType<OcelotMinion> OCELOT_MINION;
    public static EntityType<ParrotMinion> PARROT_MINION;

    public static EntityType<StarPlatinumBaseballEntity> STAR_PLATINUM_BASEBALL;
    public static EntityType<DiverDownEntity> DIVER_DOWN;
    public static EntityType<DiverDownBetaEntity> DIVER_DOWN_BETA;
    public static EntityType<DiverDownWorldEntity> DIVER_DOWN_WORLD;
    public static EntityType<DiverDrownedEntity> DIVER_DROWNED;
    public static EntityType<DiverKickEntity> DIVER_KICK;
    public static EntityType<BoneProjectileEntity> BONE_PROJECTILE;
    public static EntityType<GoldExperienceEntity> GOLD_EXPERIENCE;
    public static EntityType<GoldExperienceRequiemEntity> GOLD_EXPERIENCE_REQUIEM;
    public static EntityType<GoldExperienceBetaEntity> GOLD_EXPERIENCE_BETA;
    public static EntityType<GoldExperienceRequiemDeimosEntity> GOLD_EXPERIENCE_REQUIEM_DEIMOS;
    public static EntityType<GEBrambleEntity> GE_BRAMBLE;
    public static EntityType<GEThornEntity> GE_THORN;
    public static EntityType<GEBatEntity> GE_BAT;
    public static EntityType<GEFrogEntity> GE_FROG;
    public static EntityType<GEBeeEntity> GE_BEE;
    public static EntityType<GEFishEntity> GE_FISH;
    public static EntityType<GEFoxEntity> GE_FOX;
    public static EntityType<GESnakeEntity> GE_SNAKE;
    public static EntityType<GEPiranhaEntity> GE_PIRANHA;
    public static EntityType<GEButterflyEntity> GE_BUTTERFLY;
    public static EntityType<SilverChariotEntity> SILVER_CHARIOT;
    public static EntityType<SilverChariotEntity> SILVER_CHARIOT_PHARAOH;
    public static EntityType<SilverChariotEntity> SILVER_CHARIOT_ANUBIS;
    public static EntityType<SilverChariotSwordProjectile> SILVER_CHARIOT_SWORD_PROJECTILE;
    public static EntityType<SilverChariotRapierPlatformEntity> SILVER_CHARIOT_RAPIER_PLATFORM;
    public static EntityType<SilverChariotMountEntity> SC_MOUNT;
    public static EntityType<HarpoonEntity> THROWN_HARPOON;
    public static EntityType<BladedBowlerHatEntity> BLADED_BOWLER_HAT;
    public static EntityType<SteelBallEntity> STEEL_BALL_PROJECTILE;
    public static EntityType<WreckingBallEntity> WRECKING_BALL_PROJECTILE;
    public static EntityType<WreckingBallSatelliteEntity> WRECKING_BALL_SATELLITE;
    public static EntityType<SpinThrownItemEntity> SPIN_THROWN_ITEM;
    public static EntityType<CarvedBallEntity> CARVED_BALL;
    public static EntityType<AirLensEntity> AIR_LENS;
    public static EntityType<SpinDashVibrationEntity> SPIN_DASH_VIBRATION;
    public static EntityType<BallBreakerEntity> BALL_BREAKER;
    public static EntityType<RoundaboutBulletEntity> ROUNDABOUT_BULLET_ENTITY;
    public static EntityType<BCBulletEntity> BAD_COMPANY_BULLET_ENTITY;
    public static EntityType<BCMissileEntity> BAD_COMPANY_TANK_MISSEL_ENTITY;
    public static EntityType<EmperorBulletEntity> EMPEROR_BULLET;
    public static EntityType<PoisonLlamaSpit> POISON_LLAMA_SPIT;
    public static EntityType<RattDartEntity> RATT_DART;
    public static EntityType<KnifeEntity> THROWN_KNIFE;
    public static EntityType<MetallicaKnifeEntity> METALLICA_KNIFE;
    public static EntityType<MatchEntity> THROWN_MATCH;
    public static EntityType<ThrownWaterBottleEntity> THROWN_WATER_BOTTLE;
    public static EntityType<CrossfireHurricaneEntity> CROSSFIRE_HURRICANE;
    public static EntityType<LifeTrackerEntity> LIFE_TRACKER;
    public static EntityType<StandFireballEntity> STAND_FIREBALL;
    public static EntityType<EvilAuraProjectile> EVIL_AURA_PROJECTILE;
    public static EntityType<RipperEyesProjectile> RIPPER_EYES_PROJECTILE;
    public static EntityType<UltravioletProjectile> ULTRAVIOLET_PROJECTILE;
    public static EntityType<ColdBlastProjectile> COLD_BLAST_PROJECTILE;
    public static EntityType<PWMeteorEntity> PW_METEOR;
    public static EntityType<PWBigMeteorEntity> PW_BIG_METEOR;
    public static EntityType<PWBigStarEntity> PW_BIG_STAR;
    public static EntityType<PWStarEntity> PW_STAR;
    public static EntityType<FakeItemEntity> FAKE_ITEM;
    public static EntityType<FakeExperienceOrb> FAKE_EXP;
    public static EntityType<HallucinatoryAcidProjectile> HALLUCINATORY_ACID_PROJECTILE;
    public static EntityType<BombPlantedItemEntity> BOMB_PLANTED_ITEM;
    public static EntityType<BombPlantedArrow> BOMB_PLANTED_ARROW;
    public static EntityType<BombPlantedEnderpearl> BOMB_PLANTED_ENDERPEARL;
    public static EntityType<BombPlantedSpectralArrow> BOMB_PLANTED_SPECTRAL_ARROW;
    public static EntityType<VirusSpitEntity> VIRUS_SPIT;
    public static EntityType<GinkgoBoatEntity> GINKGO_BOAT;
    public static EntityType<GinkgoChestBoatEntity> GINKGO_CHEST_BOAT;

    public static EntityType<IceTwisterEntity> COLD_TWISTER;
    public static EntityType<GentlyWeepsEntity> GENTLY_WEEPS;
    public static EntityType<GasolineCanEntity> GASOLINE_CAN;
    public static EntityType<RoadRollerEntity> ROAD_ROLLER_ENTITY;
    public static EntityType<TotemOfDoomEntity> TOTEM_OF_DOOM;

    public static EntityType<GasolineSplatterEntity> GASOLINE_SPLATTER;
    public static EntityType<BloodSplatterEntity> BLOOD_SPLATTER;
    public static EntityType<BananaPeelEntity> BANANA_PEEL;

    public static EntityType<StandArrowEntity> STAND_ARROW;
    public static EntityType<IronBallEntity> IRON_BALL;
    public static EntityType<ThrownObjectEntity> THROWN_OBJECT;
    public static EntityType<ReturningObjectEntity> RETURNING_OBJECT;
    public static EntityType<ThrownAnubisEntity> THROWN_ANUBIS;
    public static EntityType<CinderellaVisageDisplayEntity> CINDERELLA_VISAGE_DISPLAY;
    public static EntityType<ConcealedFlameObjectEntity> CONCEALED_FLAME_OBJECT;
    public static EntityType<GroundHurricaneEntity> GROUND_HURRICANE;
    public static EntityType<GroundBubbleEntity> GROUND_BUBBLE;
    public static EntityType<SoftAndWetPlunderBubbleEntity> PLUNDER_BUBBLE;
    public static EntityType<SoftAndWetExplosiveBubbleEntity> EXPLOSIVE_BUBBLE;
    public static EntityType<SoftAndWetItemLaunchingBubbleEntity> ITEM_LAUNCHING_BUBBLE_ENTITY;
    public static EntityType<AnubisPossessorEntity> ANUBIS_POSSESSOR;
    public static EntityType<CommandDiscPossession> COMMAND_DISC_POSSESSION;
    public static EntityType<AnubisSlipstreamEntity> ANUBIS_SLIPSTREAM;
    public static EntityType<TuskNailEntity> TUSK_NAIL;
    public static EntityType<TuskHoleEntity> TUSK_HOLE;
    public static EntityType<MoldSporesEntity> MOLD_SPORES;
    public static EntityType<PurpleSmokeEntity> PURPLE_SMOKE;
    public static EntityType<StrayCatAirBubble> STRAY_CAT_AIRBUBBLE;
    public static EntityType<PHCapsuleEntity> PH_CAPSULE;
    public static EntityType<CTRbarrierEntity> CTR_BARRIER;

    public static EntityType<GoBeyondEntity> GO_BEYOND;
    public static EntityType<EncasementBubbleEntity> ENCASEMENT_BUBBLE;
    public static EntityType<OVAEnyaNPC> OVA_ENYA;
    public static EntityType<EnyaNPC> ENYA;

    public static EntityType<JotaroNPC> JOTARO;
    public static EntityType<KiraPartFourNPC> KIRA4;
    public static EntityType<PucciNPC> PUCCI;

    public static EntityType<VanGoughPainting> VAN_GOUGH_PAINTING;
    public static EntityType<MonaLisaPainting> MONA_LISA_PAINTING;
    public static EntityType<BirthOfVenusPainting> BIRTH_OF_VENUS_PAINTING;
    public static EntityType<ZombieHorsePainting> ZOMBIE_HORSE_PAINTING;
    public static EntityType<SpiralPainting> SPIRAL_PAINTING;

    public static EntityType<ZombieHorseMural> ZOMBIE_HORSE_MURAL;

    public static EntityType<SpinMaster> SPIN_MASTER;

    public static EntityType<DIONPC> DIO;
    public static EntityType<AvdolNPC> AVDOL;
    public static EntityType<ValentineNPC> VALENTINE;
    public static EntityType<ParallelDiegoNPC> PARALLEL_DIEGO;
    public static EntityType<JosukePartEightNPC> JOSUKE_PART_EIGHT;
    public static EntityType<AyaNPC> AYA;
    public static EntityType<Aesthetician> AESTHETICIAN;
    public static EntityType<ZombieAesthetician> ZOMBIE_AESTHETICIAN;
    public static EntityType<PocolocoNPC> POCOLOCO;
    public static EntityType<GuccioNPC> GUCCIO;
    public static EntityType<RingoNPC> RINGO;
    public static EntityType<HatoNPC> HATO;
    public static EntityType<NorisukeNPC> NORISUKE;
    public static EntityType<ShizukaNPC> SHIZUKA;
    public static EntityType<ChakaNPC> CHAKA;
    public static EntityType<PlayerSteveNPC> STEVE_NPC;
    public static EntityType<PlayerAlexNPC> ALEX_NPC;
    public static EntityType<PlayerModifiedNPC> MODIFIED_NPC;
    public static EntityType<FogCloneEntity> FOG_CLONE;
    public static EntityType<KingCrimsonCloneEntity> KING_CRIMSON_CLONE;
    public static EntityType<D4CCloneEntity> D4C_CLONE;
    public static EntityType<LifePunchCloneEntity> LIFE_PUNCH_CLONE;
    public static EntityType<KingCrimsonProjectionEntity> KING_CRIMSON_PROJECTION;
    public static EntityType<FallenZombie> FALLEN_ZOMBIE;
    public static EntityType<FallenSkeleton> FALLEN_SKELETON;
    public static EntityType<FallenSpider> FALLEN_SPIDER;
    public static EntityType<FallenVillager> FALLEN_VILLAGER;
    public static EntityType<FallenPhantom> FALLEN_PHANTOM;
    public static EntityType<FallenCreeper> FALLEN_CREEPER;
    public static EntityType<BCSoldier> BAD_COMPANY_SOLDIER;
    public static EntityType<BCTank> BAD_COMPANY_TANK;
    public static EntityType<BCPlane> BAD_COMPANY_PLANE;
    public static EntityType<DNACreationEntity> DNA_CREATION_SPAWNER;


    public static EntityType<ParallelChestEntity> PARALLEL_CHEST;
    public static EntityType<BlockWallEntity> BLOCK_WALL;
    public static EntityType<BalloonedBlockEntity> BALLOON_BLOCK;
    public static EntityType<BlockD4CEntity> D4C_BLOCK;
    public static EntityType<StepRuleEntity> STEP_RULE;
    public static EntityType<FallingBannerEntity> FALLING_BANNER;
    public static EntityType<JJFProjectileEntity> JJF_PROJECTILE;
    public static EntityType<JJFGunpowderCloudEntity> JJF_GUNPOWDER_CLOUD;
    public static EntityType<JJFSpitEntity> JJF_SPIT;

    public static EntityType<StrayCatEntity> STRAY_CAT;

    public static final ResourceLocation HARPOON_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/thrown_harpoon.png");
    public static final ResourceLocation SNUBNOSE_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/snubnose_revolver.png");
    public static final ResourceLocation TOMMY_GUN_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/tommy_gun.png");
    public static final ResourceLocation COLT_REVOLVER_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/colt_revolver.png");
    public static final ResourceLocation JACKAL_RIFLE_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/jackal_rifle.png");
    public static final ResourceLocation BERETTA_PISTOL_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/beretta_pistol.png");
    public static final ResourceLocation STEEL_BALL_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/steel_ball.png");
    public static final ResourceLocation WRECKING_BALL_IN_HAND_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/item/wrecking_ball.png");
    public static final ResourceLocation BLADED_BOWLER_HAT_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/bladed_bowler_hat.png");
    public static final ResourceLocation ROUNDABOUT_BULLET_ENTITY_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/roundabout_bullet.png");
    public static final ResourceLocation KNIFE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/thrown_knife.png");
    public static final ResourceLocation RATT_DART_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/ratt_dart.png");
    public static final ResourceLocation GASOLINE_CAN_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/thrown_gasoline_can.png");
    public static final ResourceLocation BANANA_PEEL_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/projectile/banana_peel.png");

    public static final ResourceLocation ROAD_ROLLER_TEXTURE = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/road_roller.png");
    public static final ResourceLocation ROAD_ROLLER_TEXTURE_CRACKED_MEDIUM = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/road_roller_cracked_medium.png");
    public static final ResourceLocation ROAD_ROLLER_TEXTURE_CRACKED_HIGH = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/road_roller_cracked_high.png");


    /// Creates and registers the stand entity
    /// @param location The resource location to register the entity at (support for addons)
    /// @param factory The entity constructor. Usually entity::new
    /// @param size The entity size. Usually <code>new Vector2f(0.75f, 2.05f)</code>
    /// @return The stand entity
    public static <T extends StandEntity> EntityType<T> registerStandEntity(ResourceLocation location, EntityType.EntityFactory<T> factory, Vector2f size)
    {
        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                location,
                EntityType.Builder.of(factory, MobCategory.MISC).
                        sized(size.x(), size.y()).clientTrackingRange(14).build(location.toString())
        );
    }

}
