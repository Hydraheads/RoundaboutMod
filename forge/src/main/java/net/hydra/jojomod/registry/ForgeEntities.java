package net.hydra.jojomod.registry;

import net.hydra.jojomod.entity.cmoon.GravityGlyph;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.badCompanyTroops.*;
import net.hydra.jojomod.entity.gold_experience.*;
import net.hydra.jojomod.entity.mobs.*;
import net.hydra.jojomod.entity.corpses.*;
import net.hydra.jojomod.entity.npcs.Aesthetician;
import net.hydra.jojomod.entity.npcs.SpinMaster;
import net.hydra.jojomod.entity.npcs.ZombieAesthetician;
import net.hydra.jojomod.entity.objects.*;
import net.hydra.jojomod.entity.paintings.*;
import net.hydra.jojomod.entity.pathfinding.*;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.substand.*;
import net.hydra.jojomod.entity.visages.mobs.*;
import net.hydra.jojomod.entity.zombie_minion.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ForgeEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Roundabout.MOD_ID);
    public static final RegistryObject<EntityType<CMoonEntity>> C_MOON =
            ENTITY_TYPES.register("c_moon", () ->
                    EntityType.Builder.of(CMoonEntity::new, MobCategory.MISC).sized(.75f, 2.05f).clientTrackingRange(14).updateInterval(1)
                            .build(Roundabout.MOD_ID + ":c_moon"));

    public static final RegistryObject<EntityType<InvertedBlock>> C_MOON_INVERTED_BLOCK =
            ENTITY_TYPES.register("inverted_block", () ->
                    EntityType.Builder.<InvertedBlock>of(InvertedBlock::new, MobCategory.MISC).sized(.96f, .96f).clientTrackingRange(12).updateInterval(1)
                            .build(Roundabout.MOD_ID + ":inverted_block"));

    public static final RegistryObject<EntityType<GravityGlyph>> C_MOON_GRAVITY_GLYPH =
            ENTITY_TYPES.register("gravity_glyph", () ->
                    EntityType.Builder.<GravityGlyph>of(GravityGlyph::new, MobCategory.MISC).sized(.1f, .1f).clientTrackingRange(16).updateInterval(1).noSave().noSummon()
                            .build(Roundabout.MOD_ID + ":gravity_glyph"));

    public static final RegistryObject<EntityType<TerrierEntity>> TERRIER_DOG =
            ENTITY_TYPES.register("terrier", () ->
                    EntityType.Builder.of(TerrierEntity::new, MobCategory.CREATURE).sized(0.6f, 0.55f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "terrier").toString())
            );
    public static final RegistryObject<EntityType<FalconEntity>> FALCON =
            ENTITY_TYPES.register("falcon", () ->
                    EntityType.Builder.of(FalconEntity::new, MobCategory.CREATURE)
                            .sized(0.3f, 0.65f).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "falcon").toString())
            );
    public static final RegistryObject<EntityType<PlanktonColonyEntity>> PLANKTON_COLONY =
            ENTITY_TYPES.register("plankton_colony", () ->
                    EntityType.Builder.of(PlanktonColonyEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.9f).clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "plankton_colony").toString())
            );
    public static final RegistryObject<EntityType<Snake>> SNAKE =
            ENTITY_TYPES.register("snake", () ->
                    EntityType.Builder.of(Snake::new, MobCategory.CREATURE)
                            .sized(0.6f, 0.4f).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "snake").toString())
            );
    public static final RegistryObject<EntityType<Piranha>> PIRANHA =
            ENTITY_TYPES.register("piranha", () ->
                    EntityType.Builder.of(Piranha::new, MobCategory.WATER_CREATURE)
                            .sized(0.6f, 0.5f).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "piranha").toString())
            );
    public static final RegistryObject<EntityType<Butterfly>> BUTTERFLY =
            ENTITY_TYPES.register("butterfly", () ->
                    EntityType.Builder.of(Butterfly::new, MobCategory.AMBIENT)
                            .sized(0.5f, 0.5f).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "butterfly").toString())
            );
    public static final RegistryObject<EntityType<Zombiefish>> ZOMBIEFISH =
            ENTITY_TYPES.register("zombiefish", () ->
                    EntityType.Builder.of(Zombiefish::new, MobCategory.MISC).sized(0.44F, 0.33F).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "zombiefish").toString())
            );
    public static final RegistryObject<EntityType<AnubisGuardian>> ANUBIS_GUARDIAN =
            ENTITY_TYPES.register("anubis_guardian", () ->
                    EntityType.Builder.of(AnubisGuardian::new, MobCategory.CREATURE).sized(0.6f, 1.95f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "anubis_guardian").toString())
            );
    public static final RegistryObject<EntityType<OVAEnyaNPC>> OVA_ENYA =
            ENTITY_TYPES.register("jojo_npc_ova_enya", () ->
                    EntityType.Builder.of(OVAEnyaNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_ova_enya").toString())
            );
    public static final RegistryObject<EntityType<EnyaNPC>> ENYA =
            ENTITY_TYPES.register("jojo_npc_enya", () ->
                    EntityType.Builder.of(EnyaNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_enya").toString())
            );
    public static final RegistryObject<EntityType<JotaroNPC>> JOTARO =
            ENTITY_TYPES.register("jojo_npc_jotaro", () ->
                    EntityType.Builder.of(JotaroNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_jotaro").toString())
            );
    public static final RegistryObject<EntityType<KiraPartFourNPC>> KIRA4 =
            ENTITY_TYPES.register("jojo_npc_kira_part_four", () ->
                    EntityType.Builder.of(KiraPartFourNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_kira_part_four").toString())
            );
    public static final RegistryObject<EntityType<PucciNPC>> PUCCI =
            ENTITY_TYPES.register("jojo_npc_pucci", () ->
                    EntityType.Builder.of(PucciNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_pucci").toString())
            );
    public static final RegistryObject<EntityType<AvdolNPC>> AVDOL =
            ENTITY_TYPES.register("jojo_npc_avdol", () ->
                    EntityType.Builder.of(AvdolNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_avdol").toString())
            );
    public static final RegistryObject<EntityType<DIONPC>> DIO =
            ENTITY_TYPES.register("jojo_npc_dio", () ->
                    EntityType.Builder.of(DIONPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_dio").toString())
            );
    public static final RegistryObject<EntityType<ParallelDiegoNPC>> PARALLEL_DIEGO =
            ENTITY_TYPES.register("jojo_npc_parallel_diego", () ->
                    EntityType.Builder.of(ParallelDiegoNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_parallel_diego").toString())
            );
    public static final RegistryObject<EntityType<JosukePartEightNPC>> JOSUKE_PART_EIGHT =
            ENTITY_TYPES.register("jojo_npc_josuke_part_eight", () ->
                    EntityType.Builder.of(JosukePartEightNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_josuke_part_eight").toString())
            );
    public static final RegistryObject<EntityType<AyaNPC>> AYA =
            ENTITY_TYPES.register("jojo_npc_aya", () ->
                    EntityType.Builder.of(AyaNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_aya").toString())
            );
    public static final RegistryObject<EntityType<Aesthetician>> AESTHETICIAN =
            ENTITY_TYPES.register("aesthetician", () ->
                    EntityType.Builder.of(Aesthetician::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "aesthetician").toString())
            );
    public static final RegistryObject<EntityType<ZombieAesthetician>> ZOMBIE_AESTHETICIAN =
            ENTITY_TYPES.register("zombie_aesthetician", () ->
                    EntityType.Builder.of(ZombieAesthetician::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "zombie_aesthetician").toString())
            );
    public static final RegistryObject<EntityType<PocolocoNPC>> POCOLOCO =
            ENTITY_TYPES.register("jojo_npc_pocoloco", () ->
                    EntityType.Builder.of(PocolocoNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_pocoloco").toString())
            );
    public static final RegistryObject<EntityType<GuccioNPC>> GUCCIO =
            ENTITY_TYPES.register("jojo_npc_guccio", () ->
                    EntityType.Builder.of(GuccioNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_guccio").toString())
            );
    public static final RegistryObject<EntityType<RingoNPC>> RINGO =
            ENTITY_TYPES.register("jojo_npc_ringo", () ->
                    EntityType.Builder.of(RingoNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_ringo").toString())
            );
    public static final RegistryObject<EntityType<HatoNPC>> HATO =
            ENTITY_TYPES.register("jojo_npc_hato", () ->
                    EntityType.Builder.of(HatoNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_hato").toString())
            );
    public static final RegistryObject<EntityType<NorisukeNPC>> NORISUKE =
            ENTITY_TYPES.register("jojo_npc_norisuke", () ->
                    EntityType.Builder.of(NorisukeNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_norisuke").toString())
            );
    public static final RegistryObject<EntityType<ShizukaNPC>> SHIZUKA =
            ENTITY_TYPES.register("jojo_npc_shizuka", () ->
                    EntityType.Builder.of(ShizukaNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_shizuka").toString())
            );
    public static final RegistryObject<EntityType<ChakaNPC>> CHAKA =
            ENTITY_TYPES.register("jojo_npc_chaka", () ->
                    EntityType.Builder.of(ChakaNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_chaka").toString())
            );
    public static final RegistryObject<EntityType<ValentineNPC>> VALENTINE =
            ENTITY_TYPES.register("jojo_npc_valentine", () ->
                    EntityType.Builder.of(ValentineNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_valentine").toString())
            );
    public static final RegistryObject<EntityType<PlayerSteveNPC>> STEVE_NPC =
            ENTITY_TYPES.register("jojo_npc_steve", () ->
                    EntityType.Builder.of(PlayerSteveNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_steve").toString())
            );
    public static final RegistryObject<EntityType<PlayerAlexNPC>> ALEX_NPC =
            ENTITY_TYPES.register("jojo_npc_alex", () ->
                    EntityType.Builder.of(PlayerAlexNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_alex").toString())
            );
    public static final RegistryObject<EntityType<PlayerModifiedNPC>> MODIFIED_NPC =
            ENTITY_TYPES.register("jojo_npc_modified", () ->
                    EntityType.Builder.of(PlayerModifiedNPC::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_modified").toString())
            );
    public static final RegistryObject<EntityType<FogCloneEntity>> FOG_CLONE =
            ENTITY_TYPES.register("fog_clone", () ->
                    EntityType.Builder.of(FogCloneEntity::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fog_clone").toString())
            );
    public static final RegistryObject<EntityType<FakeItemEntity>> FAKE_ITEM =
            ENTITY_TYPES.register("fake_item", () ->
                    EntityType.Builder.<FakeItemEntity>of(
                                    FakeItemEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(6)
                            .updateInterval(20)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "fake_item").toString())
            );
    public static final RegistryObject<EntityType<BombPlantedItemEntity>> BOMB_PLANTED_ITEM =
            ENTITY_TYPES.register("bomb_plant_item", () ->
                    EntityType.Builder.<BombPlantedItemEntity>of(
                                    BombPlantedItemEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(6)
                            .updateInterval(20)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "bomb_plant_item").toString())
            );
    public static final RegistryObject<EntityType<KingCrimsonCloneEntity>> KING_CRIMSON_CLONE =
            ENTITY_TYPES.register("king_crimson_clone", () ->
                    EntityType.Builder.of(KingCrimsonCloneEntity::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "king_crimson_clone").toString())
            );
    public static final RegistryObject<EntityType<D4CCloneEntity>> D4C_CLONE =
            ENTITY_TYPES.register("d4c_clone", () ->
                    EntityType.Builder.of(D4CCloneEntity::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c_clone").toString())
            );
    public static final RegistryObject<EntityType<LifePunchCloneEntity>> LIFE_PUNCH_CLONE =
            ENTITY_TYPES.register("life_punch_clone", () ->
                    EntityType.Builder.of(LifePunchCloneEntity::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "life_punch_clone").toString())
            );
    public static final RegistryObject<EntityType<KingCrimsonProjectionEntity>> KING_CRIMSON_PROJECTION =
            ENTITY_TYPES.register("king_crimson_projection", () ->
                    EntityType.Builder.of(KingCrimsonProjectionEntity::new, MobCategory.MISC).sized(0.6f, 1.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "king_crimson_projection").toString())
            );
    public static final RegistryObject<EntityType<DNACreationEntity>> DNA_CREATION_SPAWNER =
            ENTITY_TYPES.register("dna_creation_spawner", () ->
                    EntityType.Builder.of(DNACreationEntity::new, MobCategory.MISC).sized(0.7f, 0.7f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "dna_creation_spawner").toString())
            );
    public static final RegistryObject<EntityType<FallenZombie>> FALLEN_ZOMBIE =
            ENTITY_TYPES.register("fallen_zombie", () ->
                    EntityType.Builder.of(FallenZombie::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_zombie").toString())
            );
    public static final RegistryObject<EntityType<FallenSkeleton>> FALLEN_SKELETON =
            ENTITY_TYPES.register("fallen_skeleton", () ->
                    EntityType.Builder.of(FallenSkeleton::new, MobCategory.MISC).sized(0.6F, 1.99F).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_skeleton").toString())
            );
    public static final RegistryObject<EntityType<FallenSpider>> FALLEN_SPIDER =
            ENTITY_TYPES.register("fallen_spider", () ->
                    EntityType.Builder.of(FallenSpider::new, MobCategory.MISC).sized(1.4f, 0.9f).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_spider").toString())
            );
    public static final RegistryObject<EntityType<FallenVillager>> FALLEN_VILLAGER =
            ENTITY_TYPES.register("fallen_villager", () ->
                    EntityType.Builder.of(FallenVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_villager").toString())
            );
    public static final RegistryObject<EntityType<VillagerMinion>> VILLAGER_MINION =
            ENTITY_TYPES.register("villager_minion", () ->
                    EntityType.Builder.of(VillagerMinion::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "villager_minion").toString())
            );
    public static final RegistryObject<EntityType<OcelotMinion>> OCELOT_MINION =
            ENTITY_TYPES.register("ocelot_minion", () ->
                    EntityType.Builder.of(OcelotMinion::new, MobCategory.MISC).sized(0.6f, 0.7f).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ocelot_minion").toString())
            );
    public static final RegistryObject<EntityType<ParrotMinion>> PARROT_MINION =
            ENTITY_TYPES.register("parrot_minion", () ->
                    EntityType.Builder.of(ParrotMinion::new, MobCategory.MISC).sized(0.5f, 0.9f).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "parrot_minion").toString())
            );
    public static final RegistryObject<EntityType<ChickenMinion>> CHICKEN_MINION =
            ENTITY_TYPES.register("chicken_minion", () ->
                    EntityType.Builder.of(ChickenMinion::new, MobCategory.MISC).sized(0.4f, 0.7f).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "chicken_minion").toString())
            );
    public static final RegistryObject<EntityType<AxolotlMinion>> AXOLOTL_MINION =
            ENTITY_TYPES.register("axolotl_minion", () ->
                    EntityType.Builder.of(AxolotlMinion::new, MobCategory.MISC).sized(0.75f, 0.42f).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "axolotl_minion").toString())
            );
    public static final RegistryObject<EntityType<DogMinion>> DOG_MINION =
            ENTITY_TYPES.register("dog_minion", () ->
                    EntityType.Builder.of(DogMinion::new, MobCategory.MISC).sized(0.6f, 0.85f).clientTrackingRange(12).
                            build(new ResourceLocation(Roundabout.MOD_ID, "dog_minion").toString())
            );
    public static final RegistryObject<EntityType<FallenCreeper>> FALLEN_CREEPER =
            ENTITY_TYPES.register("fallen_creeper", () ->
                    EntityType.Builder.of(FallenCreeper::new, MobCategory.MISC).sized(0.6F, 1.7F).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_creeper").toString())
            );
    public static final RegistryObject<EntityType<FallenPhantom>> FALLEN_PHANTOM =
            ENTITY_TYPES.register("fallen_phantom", () ->
                    EntityType.Builder.of(FallenPhantom::new, MobCategory.MISC).sized(0.8F, 0.5F).clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "fallen_phantom").toString())
            );
    public static final RegistryObject<EntityType<VanGoughPainting>> VAN_GOUGH_PAINTING =
            ENTITY_TYPES.register("painting_van_gough", () ->
                    EntityType.Builder.of(VanGoughPainting::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "painting_van_gough").toString())
            );
    public static final RegistryObject<EntityType<MonaLisaPainting>> MONA_LISA_PAINTING =
            ENTITY_TYPES.register("painting_mona_lisa", () ->
                    EntityType.Builder.of(MonaLisaPainting::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "painting_mona_lisa").toString())
            );
    public static final RegistryObject<EntityType<BirthOfVenusPainting>> BIRTH_OF_VENUS_PAINTING =
            ENTITY_TYPES.register("painting_venus", () ->
                    EntityType.Builder.of(BirthOfVenusPainting::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "painting_venus").toString())
            );
    public static final RegistryObject<EntityType<ZombieHorsePainting>> ZOMBIE_HORSE_PAINTING =
            ENTITY_TYPES.register("zombie_horse_painting", () ->
                    EntityType.Builder.of(ZombieHorsePainting::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "zombie_horse_painting").toString())
            );
    public static final RegistryObject<EntityType<SpiralPainting>> SPIRAL_PAINTING =
            ENTITY_TYPES.register("spiral_painting", () ->
                    EntityType.Builder.of(SpiralPainting::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "spiral_painting").toString())
            );
    public static final RegistryObject<EntityType<SpinMaster>> SPIN_MASTER =
            ENTITY_TYPES.register("spin_master", () ->
                    EntityType.Builder.of(SpinMaster::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "spin_master").toString())
            );
    public static final RegistryObject<EntityType<ZombieHorseMural>> ZOMBIE_HORSE_MURAL =
            ENTITY_TYPES.register("zombie_horse_mural", () ->
                    EntityType.Builder.of(ZombieHorseMural::new, MobCategory.MISC).sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "zombie_horse_mural").toString())
            );

    public static final RegistryObject<EntityType<TheWorldEntity>> THE_WORLD =
            ENTITY_TYPES.register("the_world", () ->
                    EntityType.Builder.of(TheWorldEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "the_world").toString())
            );
    public static final RegistryObject<EntityType<TheWorldEntity>> THE_WORLD_ULTIMATE =
            ENTITY_TYPES.register("the_world_ultimate", () ->
                    EntityType.Builder.of(TheWorldEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "the_world_ultimate").toString())
            );
    public static final RegistryObject<EntityType<KingCrimsonEntity>> KING_CRIMSON =
            ENTITY_TYPES.register("king_crimson", () ->
                    EntityType.Builder.of(KingCrimsonEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "king_crimson").toString())
            );
    public static final RegistryObject<EntityType<WhitesnakeEntity>> WHITESNAKE = ENTITY_TYPES.register(
            "whitesnake", () -> EntityType.Builder.of(WhitesnakeEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F).clientTrackingRange(14)
                    .build(Roundabout.MOD_ID + ":whitesnake"));
    public static final RegistryObject<EntityType<HallucinatoryAcidProjectile>> HALLUCINATORY_ACID_PROJECTILE =
            ENTITY_TYPES.register("hallucinatory_acid_projectile", () ->
                    EntityType.Builder.<HallucinatoryAcidProjectile>of(
                                    HallucinatoryAcidProjectile::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F).clientTrackingRange(8).updateInterval(10)
                            .build(Roundabout.MOD_ID + ":hallucinatory_acid_projectile"));
    public static final RegistryObject<EntityType<D4CEntity>> D4C =
            ENTITY_TYPES.register("d4c", () ->
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c").toString())
            );
    public static final RegistryObject<EntityType<D4CEntity>> D4C_OLD =
            ENTITY_TYPES.register("d4c_old", () ->
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c_old").toString())
            );
    public static final RegistryObject<EntityType<D4CEntity>> D4C_OLDER =
            ENTITY_TYPES.register("d4c_older", () ->
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c_older").toString())
            );
    public static final RegistryObject<EntityType<D4CEntity>> D4C_ULTIMATE =
            ENTITY_TYPES.register("d4c_ultimate", () ->
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c_ultimate").toString())
            );
    public static final RegistryObject<EntityType<DG13Entity>> D4C_DG13 =
            ENTITY_TYPES.register("d4c_dg13", () ->
                    EntityType.Builder.of(DG13Entity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "d4c_dg13").toString())
            );
    public static final RegistryObject<EntityType<ReaperKingCrimsonEntity>> KING_CRIMSON_REAPER =
            ENTITY_TYPES.register("king_crimson_reaper", () ->
                    EntityType.Builder.of(ReaperKingCrimsonEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "king_crimson_reaper").toString())
            );
    public static final RegistryObject<EntityType<StarPlatinumEntity>> STAR_PLATINUM =
            ENTITY_TYPES.register("star_platinum", () ->
                    EntityType.Builder.of(StarPlatinumEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "star_platinum").toString())
            );
    public static final RegistryObject<EntityType<JusticeEntity>> JUSTICE =
            ENTITY_TYPES.register("justice", () ->
                    EntityType.Builder.of(JusticeEntity::new, MobCategory.MISC).sized(ModEntities.justiceWidth, ModEntities.justiceHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "justice").toString())
            );
    public static final RegistryObject<EntityType<MagiciansRedEntity>> MAGICIANS_RED =
            ENTITY_TYPES.register("magicians_red", () ->
                    EntityType.Builder.of(MagiciansRedEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "magicians_red").toString())
            );
    public static final RegistryObject<EntityType<MagiciansRedEntity>> MAGICIANS_RED_OVA =
            ENTITY_TYPES.register("magicians_red_ova", () ->
                    EntityType.Builder.of(MagiciansRedEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "magicians_red_ova").toString())
            );
    public static final RegistryObject<EntityType<SurvivorEntity>> SURVIVOR =
            ENTITY_TYPES.register("survivor", () ->
                    EntityType.Builder.of(SurvivorEntity::new, MobCategory.MISC).sized(0.5F, 0.3f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "survivor").toString())
            );
    public static final RegistryObject<EntityType<CreamEntity>> CREAM =
            ENTITY_TYPES.register("cream", () ->
                    EntityType.Builder.of(CreamEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "cream").toString())
            );
    public static final RegistryObject<EntityType<GreenDayEntity>> GREEN_DAY =
            ENTITY_TYPES.register("green_day", () ->
                    EntityType.Builder.of(GreenDayEntity::new, MobCategory.MISC).sized(0.75F, 1.2f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "green_day").toString())
            );
    public static final RegistryObject<EntityType<GreenDayBetaEntity>> GREEN_DAY_BETA =
            ENTITY_TYPES.register("green_day_beta", () ->
                    EntityType.Builder.of(GreenDayBetaEntity::new, MobCategory.MISC).sized(0.75F, 1.2f).
                        clientTrackingRange(14).
                        build(new ResourceLocation(Roundabout.MOD_ID, "green_day_beta").toString())
    );
    public static final RegistryObject<EntityType<RattEntity>> RATT =
            ENTITY_TYPES.register("ratt", () ->
                    EntityType.Builder.of(RattEntity::new, MobCategory.MISC).sized(0.75f, 1.2f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ratt").toString())
            );
    public static final RegistryObject<EntityType<ReddEntity>> REDD =
            ENTITY_TYPES.register("redd", () ->
                    EntityType.Builder.of(ReddEntity::new, MobCategory.MISC).sized(0.75f, 1.2f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "redd").toString())
            );
    public static final RegistryObject<EntityType<ChairRattEntity>> CHAIR_RAT =
            ENTITY_TYPES.register("chair_ratt", () ->
                    EntityType.Builder.of(ChairRattEntity::new, MobCategory.MISC).sized(0.75f, 1.2f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "chair_ratt").toString())
            );
    public static final RegistryObject<EntityType<FleshPileEntity>> FLESH_PILE =
            ENTITY_TYPES.register("flesh_pile", () ->
                    EntityType.Builder.<FleshPileEntity>of(FleshPileEntity::new, MobCategory.MISC).sized(0.8f, 0.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "flesh_pile").toString())
            );
    public static final RegistryObject<EntityType<PurpleHazeEntity>> PURPLE_HAZE =
            ENTITY_TYPES.register("purple_haze", () ->
                    EntityType.Builder.of(PurpleHazeEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "purple_haze").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetEntity>> SOFT_AND_WET =
            ENTITY_TYPES.register("soft_and_wet", () ->
                    EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "soft_and_wet").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetEntity>> SOFT_AND_WET_DROWNED =
            ENTITY_TYPES.register("soft_and_wet_drowned", () ->
                    EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "soft_and_wet_drowned").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetEntity>> SOFT_AND_WET_DEBUT =
            ENTITY_TYPES.register("soft_and_wet_debut", () ->
                    EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "soft_and_wet_debut").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetEntity>> SOFT_AND_WET_KILLER_QUEEN =
            ENTITY_TYPES.register("soft_and_wet_killer_queen", () ->
                    EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "soft_and_wet_killer_queen").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetEntity>> SOFT_AND_WET_KING =
            ENTITY_TYPES.register("soft_and_wet_king", () ->
                    EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "soft_and_wet_king").toString())
            );
    public static final RegistryObject<EntityType<KillerQueenEntity>> KILLER_QUEEN =
            ENTITY_TYPES.register("killer_queen", () ->
                    EntityType.Builder.of(KillerQueenEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "killer_queen").toString())
            );
    public static final RegistryObject<EntityType<MadeInHeavenEntity>> MADE_IN_HEAVEN =
            ENTITY_TYPES.register("made_in_heaven", () ->
                    EntityType.Builder.of(MadeInHeavenEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "made_in_heaven").toString())
            );
    public static final RegistryObject<EntityType<JumpinJackFlashEntity>> JUMPIN_JACK_FLASH =
            ENTITY_TYPES.register("jumpin_jack_flash", () ->
                    EntityType.Builder.of(JumpinJackFlashEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jumpin_jack_flash").toString())
            );
    public static final RegistryObject<EntityType<JJFProjectileEntity>> JJF_PROJECTILE =
            ENTITY_TYPES.register("jjf_projectile", () ->
                    EntityType.Builder.<JJFProjectileEntity>of(JJFProjectileEntity::new, MobCategory.MISC).sized(0.25F, 0.25F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jjf_projectile").toString())
            );
    public static final RegistryObject<EntityType<JJFSpitEntity>> JJF_SPIT =
            ENTITY_TYPES.register("jjf_spit", () ->
                    EntityType.Builder.<JJFSpitEntity>of(JJFSpitEntity::new, MobCategory.MISC).sized(0.18F, 0.18F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jjf_spit").toString())
            );
    public static final RegistryObject<EntityType<JJFGunpowderCloudEntity>> JJF_GUNPOWDER_CLOUD =
            ENTITY_TYPES.register("jjf_gunpowder_cloud", () ->
                    EntityType.Builder.<JJFGunpowderCloudEntity>of(JJFGunpowderCloudEntity::new, MobCategory.MISC).sized(3.5F, 2F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "jjf_gunpowder_cloud").toString())
            );
    public static final RegistryObject<EntityType<BlockBombEntity>> BLOCK_BOMB =
            ENTITY_TYPES.register("block_bomb", () ->
                    EntityType.Builder.of(BlockBombEntity::new, MobCategory.MISC).sized(1.1F, 1.1f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "block_bomb").toString())
            );
    public static final RegistryObject<EntityType<SheerHeartAttackEntity>> SHEER_HEART_ATTACK =
            ENTITY_TYPES.register("sheer_heart_attack", () ->
                    EntityType.Builder.of(SheerHeartAttackEntity::new, MobCategory.MISC).
                            sized(SheerHeartAttackEntity.width, SheerHeartAttackEntity.height).clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "sheer_heart_attack").toString())
            );
    public static final RegistryObject<EntityType<CinderellaEntity>> CINDERELLA =
            ENTITY_TYPES.register("cinderella", () ->
                    EntityType.Builder.of(CinderellaEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "cinderella").toString())
            );
    public static final RegistryObject<EntityType<CaliforniaKingBedEntity>> CALIFORNIA_KING_BED =
            ENTITY_TYPES.register("california_king_bed", () ->
                    EntityType.Builder.of(CaliforniaKingBedEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "california_king_bed").toString())
            );
    public static final RegistryObject<EntityType<OzonBabyEntity>> OZON_BABY =
            ENTITY_TYPES.register("ozon_baby", () ->
                    EntityType.Builder.of(OzonBabyEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ozon_baby").toString())
            );
    public static final RegistryObject<EntityType<PlanetWavesEntity>> PLANET_WAVES =
            ENTITY_TYPES.register("planet_waves", () ->
                    EntityType.Builder.of(PlanetWavesEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "planet_waves").toString())
            );
    public static final RegistryObject<EntityType<PlanetWavesSpartaEntity>> PLANET_WAVES_SPARTA =
            ENTITY_TYPES.register("planet_waves_sparta", () ->
                    EntityType.Builder.of(PlanetWavesSpartaEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "planet_waves_sparta").toString())
            );
    public static final RegistryObject<EntityType<PlanetWavesCoconutEntity>> PLANET_WAVES_COCONUT =
            ENTITY_TYPES.register("planet_waves_coconut", () ->
                    EntityType.Builder.of(PlanetWavesCoconutEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "planet_waves_coconut").toString())
            );
    public static final RegistryObject<EntityType<PlanetWavesExiledEntity>> PLANET_WAVES_EXILED =
            ENTITY_TYPES.register("planet_waves_exiled", () ->
                    EntityType.Builder.of(PlanetWavesExiledEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "planet_waves_exiled").toString())
            );
    public static final RegistryObject<EntityType<PlanetWavesCosmicEntity>> PLANET_WAVES_COSMIC =
            ENTITY_TYPES.register("planet_waves_cosmic", () ->
                    EntityType.Builder.of(PlanetWavesCosmicEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "planet_waves_cosmic").toString())
            );
    public static final RegistryObject<EntityType<PWMeteorEntity>> PW_METEOR =
            ENTITY_TYPES.register("pw_meteor", () ->
                    EntityType.Builder.<PWMeteorEntity>of(PWMeteorEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).
                            clientTrackingRange(20).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pw_meteor").toString())
            );
    public static final RegistryObject<EntityType<PWBigMeteorEntity>> PW_BIG_METEOR =
            ENTITY_TYPES.register("pw_big_meteor", () ->
                    EntityType.Builder.<PWBigMeteorEntity>of(PWBigMeteorEntity::new, MobCategory.MISC).sized(3.0F, 3.0F).
                            clientTrackingRange(20).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pw_big_meteor").toString())
            );
    public static final RegistryObject<EntityType<PWStarEntity>> PW_STAR =
            ENTITY_TYPES.register("pw_star", () ->
                    EntityType.Builder.<PWStarEntity>of(PWStarEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).
                            clientTrackingRange(20).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pw_star").toString())
            );
    public static final RegistryObject<EntityType<PWBigStarEntity>> PW_BIG_STAR =
            ENTITY_TYPES.register("pw_big_star", () ->
                    EntityType.Builder.<PWBigStarEntity>of(PWBigStarEntity::new, MobCategory.MISC).sized(3.0F, 3.0F).
                            clientTrackingRange(20).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pw_big_star").toString())
            );
    public static final RegistryObject<EntityType<VirusSpitEntity>> VIRUS_SPIT =
            ENTITY_TYPES.register("virus_spit", () ->
                    EntityType.Builder.<VirusSpitEntity>of(VirusSpitEntity::new, MobCategory.MISC).sized(15.0F, 15.0F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "virus_spit").toString())
            );

    public static final RegistryObject<EntityType<TwoHundredBalloonsEntity>> TWO_HUNDRED_BALLOONS =
            ENTITY_TYPES.register("two_hundred_balloons", () ->
                    EntityType.Builder.of(TwoHundredBalloonsEntity::new, MobCategory.MISC).sized(0.85F, 1.67f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "two_hundred_balloons").toString())
            );

    public static final RegistryObject<EntityType<ManhattanTransferEntity>> MANHATTAN_TRANSFER =
            ENTITY_TYPES.register("manhattan_transfer", () ->
                    EntityType.Builder.of(ManhattanTransferEntity::new, MobCategory.MISC).sized(0.70F, 0.60f).
                            clientTrackingRange(32).
                            build(new ResourceLocation(Roundabout.MOD_ID, "manhattan_transfer").toString())
            );

    public static final RegistryObject<EntityType<PollinationTransferEntity>> POLLINATION_TRANSFER =
            ENTITY_TYPES.register("pollination_transfer", () ->
                    EntityType.Builder.of(PollinationTransferEntity::new, MobCategory.MISC).sized(0.70F, 0.60f).
                            clientTrackingRange(32).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pollination_transfer").toString())
            );
    public static final RegistryObject<EntityType<BlazeTransferEntity>> BLAZE_TRANSFER =
            ENTITY_TYPES.register("blaze_transfer", () ->
                    EntityType.Builder.of(BlazeTransferEntity::new, MobCategory.MISC).sized(0.70F, 0.60f).
                            clientTrackingRange(32).
                            build(new ResourceLocation(Roundabout.MOD_ID, "blaze_transfer").toString())
            );
    public static final RegistryObject<EntityType<BlackSabbathEntity>> BLACK_SABBATH =
            ENTITY_TYPES.register("black_sabbath", () ->
                    EntityType.Builder.of(BlackSabbathEntity::new, MobCategory.MISC).sized(0.60F, 1.6f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "black_sabbath").toString())
            );
    public static final RegistryObject<EntityType<BeachSabbathEntity>> BEACH_SABBATH =
            ENTITY_TYPES.register("beach_sabbath", () ->
                    EntityType.Builder.of(BeachSabbathEntity::new, MobCategory.MISC).sized(0.60F, 1.6f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "beach_sabbath").toString())
            );
    public static final RegistryObject<EntityType<BlackSantaSabbathEntity>> SANTA_SABBATH =
            ENTITY_TYPES.register("santa_sabbath", () ->
                    EntityType.Builder.of(BlackSantaSabbathEntity::new, MobCategory.MISC).sized(0.60F, 1.6f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "santa_sabbath").toString())
            );
    public static final RegistryObject<EntityType<CowboySabbathEntity>> COWBOY_SABBATH =
            ENTITY_TYPES.register("cowboy_sabbath", () ->
                    EntityType.Builder.of(CowboySabbathEntity::new, MobCategory.MISC).sized(0.60F, 1.6f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "cowboy_sabbath").toString())
            );
    public static final RegistryObject<EntityType<GrabbedMobSoul>> GRABBED_MOB_SOUL =
            ENTITY_TYPES.register("bs_mob_soul", () ->
                    EntityType.Builder.of(GrabbedMobSoul::new, MobCategory.MISC).sized(0.5F, 0.5f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bs_mob_soul").toString())
            );
    public static final RegistryObject<EntityType<GrabbedMobSoulPlayerLarge>> GRABBED_PLAYER_SOUL =
            ENTITY_TYPES.register("bs_player_soul", () ->
                    EntityType.Builder.of(GrabbedMobSoulPlayerLarge::new, MobCategory.MISC).sized(0.4F, 1.8f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bs_player_soul").toString())
            );
    public static final RegistryObject<EntityType<GrabbedMobSoulPlayerSlim>> GRABBED_PLAYER_SOUL_SLIM =
            ENTITY_TYPES.register("bs_player_soul_slim", () ->
                    EntityType.Builder.of(GrabbedMobSoulPlayerSlim::new, MobCategory.MISC).sized(0.4F, 1.8f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bs_player_soul_slim").toString())
            );
    public static final RegistryObject<EntityType<MandomEntity>> GRABBED_MANDOM =
            ENTITY_TYPES.register("mandom_bs", () ->
                    EntityType.Builder.of(MandomEntity::new, MobCategory.MISC).sized(0.5F, 0.6f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "mandom_bs").toString())
            );
    public static final RegistryObject<EntityType<HeyYaEntity>> GRABBED_HEY_YA =
            ENTITY_TYPES.register("hey_ya_bs", () ->
                    EntityType.Builder.of(HeyYaEntity::new, MobCategory.MISC).sized(0.3F, 0.5f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "hey_ya_bs").toString())
            );
    public static final RegistryObject<EntityType<PearlJamEntity>> PEARL_JAM =
            ENTITY_TYPES.register("pearl_jam", () ->
                    EntityType.Builder.of(PearlJamEntity::new, MobCategory.MISC).sized(0.25F, 0.30f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "pearl_jam").toString())
            );
    public static final RegistryObject<EntityType<WalkingHeartEntity>> WALKING_HEART =
            ENTITY_TYPES.register("walking_heart", () ->
                    EntityType.Builder.of(WalkingHeartEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "walking_heart").toString())
            );
    public static final RegistryObject<EntityType<JusticePirateEntity>> JUSTICE_PIRATE =
            ENTITY_TYPES.register("justice_pirate", () ->
                    EntityType.Builder.of(JusticePirateEntity::new, MobCategory.MISC).sized(ModEntities.justiceWidth, ModEntities.justiceHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "justice_pirate").toString())
            );
    public static final RegistryObject<EntityType<DarkMirageEntity>> DARK_MIRAGE =
            ENTITY_TYPES.register("dark_mirage", () ->
                    EntityType.Builder.of(DarkMirageEntity::new, MobCategory.MISC).sized(ModEntities.justiceWidth, ModEntities.justiceHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "dark_mirage").toString())
            );
    public static final RegistryObject<EntityType<KingNothingEntity>> KING_NOTHING =
            ENTITY_TYPES.register("king_nothing", () ->
                    EntityType.Builder.of(KingNothingEntity::new, MobCategory.MISC).sized(0.75f, 2.05f)
                            .clientTrackingRange(14).build(Roundabout.location("king_nothing").toString())
            );
    public static final RegistryObject<EntityType<TrackingCloudEntity>> TRACKING_CLOUD =
            ENTITY_TYPES.register("tracking_cloud",
                    () -> EntityType.Builder.of(TrackingCloudEntity::new, MobCategory.MISC).sized(0.1f,
                            0.1f).clientTrackingRange(14).build(Roundabout.location("tracking_cloud").toString())
            );
    public static final RegistryObject<EntityType<TuskEntity>> TUSK_A1 =
            ENTITY_TYPES.register("tusk_a1", () ->
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_a1").toString())
            );
    public static final RegistryObject<EntityType<TuskEntity>> TUSK_A2 =
            ENTITY_TYPES.register("tusk_a2", () ->
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).sized(0.5F, 1.0F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_a2").toString())
            );
    public static final RegistryObject<EntityType<TuskEntity>> TUSK_A3 =
            ENTITY_TYPES.register("tusk_a3", () ->
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).sized(0.75F, 1.7F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_a3").toString())
            );
    public static final RegistryObject<EntityType<TuskEntity>> TUSK_A4 =
            ENTITY_TYPES.register("tusk_a4", () ->
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).sized(1.3F, 2.0F).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_a4").toString())
            );
    public static final RegistryObject<EntityType<AnubisEntity>> ANUBIS =
            ENTITY_TYPES.register("anubis", () ->
                    EntityType.Builder.of(AnubisEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "anubis").toString())
            );
    public static final RegistryObject<EntityType<StarPlatinumBaseballEntity>> STAR_PLATINUM_BASEBALL =
            ENTITY_TYPES.register("star_platinum_baseball", () ->
                    EntityType.Builder.of(StarPlatinumBaseballEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "star_platinum_baseball").toString())
            );
    public static final RegistryObject<EntityType<DiverDownEntity>> DIVER_DOWN =
            ENTITY_TYPES.register("diver_down", () ->
                    EntityType.Builder.of(DiverDownEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "diver_down").toString())
            );
    public static final RegistryObject<EntityType<DiverDownBetaEntity>> DIVER_DOWN_BETA =
            ENTITY_TYPES.register("diver_down_beta", () ->
                    EntityType.Builder.of(DiverDownBetaEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "diver_down_beta").toString())
            );
    public static final RegistryObject<EntityType<DiverDownWorldEntity>> DIVER_DOWN_WORLD =
            ENTITY_TYPES.register("diver_down_world", () ->
                    EntityType.Builder.of(DiverDownWorldEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "diver_down_world").toString())
            );
    public static final RegistryObject<EntityType<DiverDrownedEntity>> DIVER_DROWNED =
            ENTITY_TYPES.register("diver_drowned", () ->
                    EntityType.Builder.of(DiverDrownedEntity::new, MobCategory.MISC).sized(0.75F, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "diver_drowned").toString())
            );
    public static final RegistryObject<EntityType<DiverKickEntity>> DIVER_KICK =
            ENTITY_TYPES.register("diver_kick", () ->
                    EntityType.Builder.<DiverKickEntity>of(DiverKickEntity::new, MobCategory.MISC).sized(0.1F, 0.1f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "diver_kick").toString())
            );
    public static final RegistryObject<EntityType<BoneProjectileEntity>> BONE_PROJECTILE = ENTITY_TYPES.register("bone_projectile",
            () -> EntityType.Builder.<BoneProjectileEntity>of(BoneProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(new ResourceLocation(Roundabout.MOD_ID, "bone_projectile").toString()));
    public static final RegistryObject<EntityType<GoldExperienceEntity>> GOLD_EXPERIENCE =
            ENTITY_TYPES.register("gold_experience", () ->
                    EntityType.Builder.of(GoldExperienceEntity::new, MobCategory.MISC).sized(0.75f, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gold_experience").toString())
            );
    public static final RegistryObject<EntityType<GoldExperienceRequiemEntity>> GOLD_EXPERIENCE_REQUIEM =
            ENTITY_TYPES.register("gold_experience_requiem", () ->
                    EntityType.Builder.of(GoldExperienceRequiemEntity::new, MobCategory.MISC).sized(0.75f, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gold_experience_requiem").toString())
            );
    public static final RegistryObject<EntityType<GoldExperienceBetaEntity>> GOLD_EXPERIENCE_BETA =
            ENTITY_TYPES.register("gold_experience_beta", () ->
                    EntityType.Builder.of(GoldExperienceBetaEntity::new, MobCategory.MISC)
                            .sized(0.75f, 2.05f)
                            .clientTrackingRange(14)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "gold_experience_beta").toString())
            );
    public static final RegistryObject<EntityType<GoldExperienceRequiemDeimosEntity>> GOLD_EXPERIENCE_REQUIEM_DEIMOS =
            ENTITY_TYPES.register("gold_experience_requiem_deimos", () ->
                    EntityType.Builder.of(GoldExperienceRequiemDeimosEntity::new, MobCategory.MISC).sized(0.75f, 2.05f).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gold_experience_requiem_deimos").toString())
            );
    public static final RegistryObject<EntityType<GEBrambleEntity>> GE_BRAMBLE = ENTITY_TYPES.register("ge_bramble",
            () -> EntityType.Builder.<GEBrambleEntity>of(GEBrambleEntity::new, MobCategory.MISC)
                    .sized(0.8f, 1.8f)
                    .clientTrackingRange(16)
                    .updateInterval(20)
                    .build(new ResourceLocation(Roundabout.MOD_ID, "ge_bramble").toString()));
    public static final RegistryObject<EntityType<GEThornEntity>> GE_THORN = ENTITY_TYPES.register("ge_thorn",
            () -> EntityType.Builder.<GEThornEntity>of(GEThornEntity::new, MobCategory.MISC)
                    .sized(1f, 0.5f)
                    .clientTrackingRange(16)
                    .updateInterval(20)
                    .build(new ResourceLocation(Roundabout.MOD_ID, "ge_thorn").toString()));
    public static final RegistryObject<EntityType<GEBatEntity>> GE_BAT = ENTITY_TYPES.register("ge_bat",
            () -> EntityType.Builder.of(GEBatEntity::new, MobCategory.AMBIENT)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_bat"));
    public static final RegistryObject<EntityType<GEFrogEntity>> GE_FROG = ENTITY_TYPES.register("ge_frog",
            () -> EntityType.Builder.of(GEFrogEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_frog"));
    public static final RegistryObject<EntityType<GEBeeEntity>> GE_BEE = ENTITY_TYPES.register("ge_bee",
            () -> EntityType.Builder.of(GEBeeEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_bee"));
    public static final RegistryObject<EntityType<GEFishEntity>> GE_FISH = ENTITY_TYPES.register("ge_fish",
            () -> EntityType.Builder.of(GEFishEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_fish"));
    public static final RegistryObject<EntityType<GEFoxEntity>> GE_FOX = ENTITY_TYPES.register("ge_fox",
            () -> EntityType.Builder.of(GEFoxEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_fox"));
    public static final RegistryObject<EntityType<GESnakeEntity>> GE_SNAKE = ENTITY_TYPES.register("ge_snake",
            () -> EntityType.Builder.of(GESnakeEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.4f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_snake"));
    public static final RegistryObject<EntityType<GEPiranhaEntity>> GE_PIRANHA = ENTITY_TYPES.register("ge_piranha",
            () -> EntityType.Builder.of(GEPiranhaEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.5f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_piranha"));
    public static final RegistryObject<EntityType<GEButterflyEntity>> GE_BUTTERFLY = ENTITY_TYPES.register("ge_butterfly",
            () -> EntityType.Builder.of(GEButterflyEntity::new, MobCategory.AMBIENT)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_butterfly"));
    public static final RegistryObject<EntityType<SilverChariotEntity>> SILVER_CHARIOT =
            ENTITY_TYPES.register("silver_chariot", () ->
                    EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "silver_chariot").toString())
            );
    public static final RegistryObject<EntityType<SilverChariotEntity>> SILVER_CHARIOT_PHARAOH =
            ENTITY_TYPES.register("silver_chariot_pharaoh", () ->
                    EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "silver_chariot_pharaoh").toString())
            );
    public static final RegistryObject<EntityType<SilverChariotEntity>> SILVER_CHARIOT_ANUBIS =
            ENTITY_TYPES.register("silver_chariot_anubis", () ->
                    EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).
                            clientTrackingRange(14).
                            build(new ResourceLocation(Roundabout.MOD_ID, "silver_chariot_anubis").toString())
            );
    public static final RegistryObject<EntityType<SilverChariotSwordProjectile>> SILVER_CHARIOT_SWORD_PROJECTILE =
            ENTITY_TYPES.register("silver_chariot_sword_projectile", () ->
                    EntityType.Builder.<SilverChariotSwordProjectile>of(SilverChariotSwordProjectile::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "silver_chariot_sword_projectile").toString())
            );
    public static final RegistryObject<EntityType<SilverChariotRapierPlatformEntity>> SILVER_CHARIOT_RAPIER_PLATFORM =
            ENTITY_TYPES.register("silver_chariot_rapier_platform", () ->
                    EntityType.Builder.<SilverChariotRapierPlatformEntity>of(SilverChariotRapierPlatformEntity::new, MobCategory.MISC).sized(1.0f, 0.2f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "silver_chariot_rapier_platform").toString())
            );
    public static final RegistryObject<EntityType<SilverChariotMountEntity>> SC_MOUNT =
            ENTITY_TYPES.register("sc_mount", () ->
                    EntityType.Builder.<SilverChariotMountEntity>of(SilverChariotMountEntity::new, MobCategory.MISC).sized((float) SilverChariotMountEntity.eWidth, (float) SilverChariotMountEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "sc_mount").toString())
            );
    public static final RegistryObject<EntityType<KnifeEntity>> THROWN_KNIFE =
            ENTITY_TYPES.register("knife", () ->
                    EntityType.Builder.<KnifeEntity>of(KnifeEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "knife").toString())
            );
    public static final RegistryObject<EntityType<BlockWallEntity>> BLOCK_WALL =
            ENTITY_TYPES.register("block_wall", () ->
                    EntityType.Builder.<BlockWallEntity>of(BlockWallEntity::new, MobCategory.MISC)
                            .sized(BlockWallEntity.dimensions, BlockWallEntity.dimensions).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "block_wall").toString())
            );
    public static final RegistryObject<EntityType<BalloonedBlockEntity>> BALLOON_BLOCK =
            ENTITY_TYPES.register("balloon_block_entity", () ->
                    EntityType.Builder.<BalloonedBlockEntity>of(BalloonedBlockEntity::new, MobCategory.MISC)
                            .sized(BalloonedBlockEntity.dimensions, BalloonedBlockEntity.dimensions).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "balloon_block_entity").toString())
            );
    public static final RegistryObject<EntityType<ParallelChestEntity>> PARALLEL_CHEST =
            ENTITY_TYPES.register("parallel_chest", () ->
                    EntityType.Builder.<ParallelChestEntity>of(ParallelChestEntity::new, MobCategory.MISC)
                            .sized(ParallelChestEntity.dimensions, ParallelChestEntity.dimensions).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "parallel_chest").toString())
            );
    public static final RegistryObject<EntityType<BlockD4CEntity>> D4C_BLOCK =
            ENTITY_TYPES.register("block_d4c_entity", () ->
                    EntityType.Builder.<BlockD4CEntity>of(BlockD4CEntity::new, MobCategory.MISC)
                            .sized(BlockD4CEntity.dimensions, BlockD4CEntity.dimensions).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "block_d4c_entity").toString())
            );
    public static final RegistryObject<EntityType<FallingBannerEntity>> FALLING_BANNER =
            ENTITY_TYPES.register("falling_banner", () ->
                    EntityType.Builder.<FallingBannerEntity>of(FallingBannerEntity::new, MobCategory.MISC)
                            .sized(FallingBannerEntity.xwidth, FallingBannerEntity.xheight).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "falling_banner").toString())
            );
    public static final RegistryObject<EntityType<StepRuleEntity>> STEP_RULE =
            ENTITY_TYPES.register("step_rule", () ->
                    EntityType.Builder.<StepRuleEntity>of(StepRuleEntity::new, MobCategory.MISC)
                            .sized(StepRuleEntity.dimensions, StepRuleEntity.dimensions).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "step_rule").toString())
            );
    public static final RegistryObject<EntityType<StrayCatEntity>> STRAY_CAT =
            ENTITY_TYPES.register("stray_cat_entity", () ->
                    EntityType.Builder.<StrayCatEntity>of(StrayCatEntity::new, MobCategory.MISC)
                            .sized(StrayCatEntity.hitBoxWidth, 0.7f).
                            clientTrackingRange(10)
                            .updateInterval(1).
                            build(new ResourceLocation(Roundabout.MOD_ID, "stray_cat_entity").toString())
            );
    public static final RegistryObject<EntityType<MetallicaKnifeEntity>> METALLICA_KNIFE =
            ENTITY_TYPES.register("metallica_knife", () ->
                    EntityType.Builder.<MetallicaKnifeEntity>of(MetallicaKnifeEntity::new, MobCategory.MISC)
                            .sized(0.5f, 0.5f)
                            .clientTrackingRange(10)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "metallica_knife").toString())
            );
    public static final RegistryObject<EntityType<RattDartEntity>> RATT_DART =
            ENTITY_TYPES.register("ratt_dart", () ->
                    EntityType.Builder.<RattDartEntity>of(RattDartEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ratt_dart").toString())
            );
    public static final RegistryObject<EntityType<BCMissileEntity>> BAD_COMPANY_TANK_MISSEL_ENTITY =
            ENTITY_TYPES.register("bad_company_tank_missel", () ->
                    EntityType.Builder.<BCMissileEntity>of(BCMissileEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bad_company_tank_missel").toString())
            );
    public static final RegistryObject<EntityType<PoisonLlamaSpit>> POISON_LLAMA_SPIT =
            ENTITY_TYPES.register("poison_llama_spit", () ->
                    EntityType.Builder.<PoisonLlamaSpit>of(PoisonLlamaSpit::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(4).updateInterval(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "poison_llama_spit").toString())
            );
    public static final RegistryObject<EntityType<HarpoonEntity>> THROWN_HARPOON =
            ENTITY_TYPES.register("harpoon", () ->
                    EntityType.Builder.<HarpoonEntity>of(HarpoonEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "harpoon").toString())
            );
    public static final RegistryObject<EntityType<BladedBowlerHatEntity>> BLADED_BOWLER_HAT =
            ENTITY_TYPES.register("bowler_hat", () ->
                    EntityType.Builder.<BladedBowlerHatEntity>of(BladedBowlerHatEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bladed_bowler_hat").toString())
            );
    public static final RegistryObject<EntityType<SteelBallEntity>> STEEL_BALL_PROJECTILE =
            ENTITY_TYPES.register("steel_ball_projectile", () ->
                    EntityType.Builder.<SteelBallEntity>of(SteelBallEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "steel_ball_projectile").toString())
            );
    public static final RegistryObject<EntityType<WreckingBallEntity>> WRECKING_BALL_PROJECTILE =
            ENTITY_TYPES.register("wrecking_ball_projectile", () ->
                    EntityType.Builder.<WreckingBallEntity>of(WreckingBallEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "wrecking_ball_projectile").toString())
            );
    public static final RegistryObject<EntityType<WreckingBallSatelliteEntity>> WRECKING_BALL_SATELLITE =
            ENTITY_TYPES.register("wrecking_ball_satellite", () ->
                    EntityType.Builder.<WreckingBallSatelliteEntity>of(WreckingBallSatelliteEntity::new, MobCategory.MISC).sized(0.3f, 0.3f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "wrecking_ball_satellite").toString())
            );
    public static final RegistryObject<EntityType<SpinThrownItemEntity>> SPIN_THROWN_ITEM =
            ENTITY_TYPES.register("spin_thrown_item", () ->
                    EntityType.Builder.<SpinThrownItemEntity>of(SpinThrownItemEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "spin_thrown_item").toString())
            );
    public static final RegistryObject<EntityType<CarvedBallEntity>> CARVED_BALL =
            ENTITY_TYPES.register("carved_ball", () ->
                    EntityType.Builder.<CarvedBallEntity>of(CarvedBallEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "carved_ball").toString())
            );
    public static final RegistryObject<EntityType<AirLensEntity>> AIR_LENS =
            ENTITY_TYPES.register("air_lens_entity", () ->
                    EntityType.Builder.<AirLensEntity>of(AirLensEntity::new, MobCategory.MISC).sized(5f, 5f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "air_lens_entity").toString())
            );
    public static final RegistryObject<EntityType<SpinDashVibrationEntity>> SPIN_DASH_VIBRATION =
            ENTITY_TYPES.register("spin_dash_vibration", () ->
                    EntityType.Builder.<SpinDashVibrationEntity>of(SpinDashVibrationEntity::new, MobCategory.MISC).sized(0.75f, 0.25f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "spin_dash_vibration").toString())
            );
    public static final RegistryObject<EntityType<BallBreakerEntity>> BALL_BREAKER =
            ENTITY_TYPES.register("ball_breaker", () ->
                    EntityType.Builder.of(BallBreakerEntity::new, MobCategory.MISC).sized(0.75f, 1.2f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ball_breaker").toString())
            );
    public static final RegistryObject<EntityType<RoundaboutBulletEntity>> ROUNDABOUT_BULLET_ENTITY =
            ENTITY_TYPES.register("roundabout_bullet_entity", () ->
                    EntityType.Builder.<RoundaboutBulletEntity>of(RoundaboutBulletEntity::new, MobCategory.MISC).sized(0.25f, 0.25f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "roundabout_bullet_entity").toString())
            );
    public static final RegistryObject<EntityType<BCBulletEntity>> BAD_COMPANY_BULLET_ENTITY =
            ENTITY_TYPES.register("bad_company_bullet_entity", () ->
                    EntityType.Builder.<BCBulletEntity>of(BCBulletEntity::new, MobCategory.MISC).sized(0.25f, 0.25f).
                            clientTrackingRange(16).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bad_company_bullet_entity").toString())
            );
    public static final RegistryObject<EntityType<EmperorBulletEntity>> EMPEROR_BULLET_ENTITY =
            ENTITY_TYPES.register("emperor_bullet_entity", () ->
                    EntityType.Builder.<EmperorBulletEntity>of(EmperorBulletEntity::new, MobCategory.MISC).sized(0.25f, 0.25f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "emperor_bullet_entity").toString())
            );
    public static final RegistryObject<EntityType<MatchEntity>> THROWN_MATCH =
            ENTITY_TYPES.register("match", () ->
                    EntityType.Builder.<MatchEntity>of(MatchEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "match").toString())
            );
    public static final RegistryObject<EntityType<ThrownWaterBottleEntity>> THROWN_WATER_BOTTLE =
            ENTITY_TYPES.register("water_bottle", () ->
                    EntityType.Builder.<ThrownWaterBottleEntity>of(ThrownWaterBottleEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "water_bottle").toString())
            );
    public static final RegistryObject<EntityType<GasolineCanEntity>> GASOLINE_CAN =
            ENTITY_TYPES.register("gasoline_can", () ->
                    EntityType.Builder.<GasolineCanEntity>of(GasolineCanEntity::new, MobCategory.MISC).sized(0.8f, 0.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gasoline_can").toString())
            );
    public static final RegistryObject<EntityType<TotemOfDoomEntity>> TOTEM_OF_DOOM =
            ENTITY_TYPES.register("totem_of_doom", () ->
                    EntityType.Builder.<TotemOfDoomEntity>of(TotemOfDoomEntity::new, MobCategory.MISC).sized(0.25f, 0.25f).
                            clientTrackingRange(8).
                            build(new ResourceLocation(Roundabout.MOD_ID, "totem_of_doom").toString())
            );
    public static final RegistryObject<EntityType<CrossfireHurricaneEntity>> CROSSFIRE_HURRICANE =
            ENTITY_TYPES.register("crossfire_hurricane", () ->
                    EntityType.Builder.<CrossfireHurricaneEntity>of(CrossfireHurricaneEntity::new, MobCategory.MISC).sized(1.5f, 1.5f).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "crossfire_hurricane").toString())
            );
    public static final RegistryObject<EntityType<LifeTrackerEntity>> LIFE_TRACKER =
            ENTITY_TYPES.register("life_tracker", () ->
                    EntityType.Builder.<LifeTrackerEntity>of(LifeTrackerEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "life_tracker").toString())
            );
    public static final RegistryObject<EntityType<StandFireballEntity>> STAND_FIREBALL =
            ENTITY_TYPES.register("stand_fireball", () ->
                    EntityType.Builder.<StandFireballEntity>of(StandFireballEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "stand_fireball").toString())
            );
    public static final RegistryObject<EntityType<EvilAuraProjectile>> EVIL_AURA_PROJECTILE =
            ENTITY_TYPES.register("evil_aura_projectile", () ->
                    EntityType.Builder.<EvilAuraProjectile>of(EvilAuraProjectile::new, MobCategory.MISC).sized(1F, 1F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "evil_aura_projectile").toString())
            );
    public static final RegistryObject<EntityType<RipperEyesProjectile>> RIPPER_EYES_PROJECTILE =
            ENTITY_TYPES.register("ripper_eyes", () ->
                    EntityType.Builder.<RipperEyesProjectile>of(RipperEyesProjectile::new, MobCategory.MISC).sized(1F, 1F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ripper_eyes").toString())
            );
    public static final RegistryObject<EntityType<UltravioletProjectile>> ULTRAVIOLET_PROJECTILE =
            ENTITY_TYPES.register("uv", () ->
                    EntityType.Builder.<UltravioletProjectile>of(UltravioletProjectile::new, MobCategory.MISC)
                            .sized(1.4F, 1.4F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "uv").toString())
            );
    public static final RegistryObject<EntityType<ColdBlastProjectile>> COLD_BLAST_PROJECTILE =
            ENTITY_TYPES.register("cold_blast", () ->
                    EntityType.Builder.<ColdBlastProjectile>of(ColdBlastProjectile::new, MobCategory.MISC).sized(1F, 1F).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "cold_blast").toString())
            );
    public static final RegistryObject<EntityType<IceTwisterEntity>> COLD_TWISTER =
            ENTITY_TYPES.register("cold_twister", () ->
                    EntityType.Builder.<IceTwisterEntity>of(IceTwisterEntity::new, MobCategory.MISC).sized(IceTwisterEntity.height, IceTwisterEntity.width).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "cold_twister").toString())
            );
    public static final RegistryObject<EntityType<GentlyWeepsEntity>> GENTLY_WEEPS =
            ENTITY_TYPES.register("gently_weeps", () ->
                    EntityType.Builder.<GentlyWeepsEntity>of(GentlyWeepsEntity::new, MobCategory.MISC).sized(GentlyWeepsEntity.height,
                                    GentlyWeepsEntity.width).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gently_weeps").toString())
            );
    public static final RegistryObject<EntityType<GasolineSplatterEntity>> GASOLINE_SPLATTER =
            ENTITY_TYPES.register("gasoline_splatter", () ->
                    EntityType.Builder.<GasolineSplatterEntity>of(GasolineSplatterEntity::new, MobCategory.MISC).sized(0.8f, 0.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "gasoline_splatter").toString())
            );
    public static final RegistryObject<EntityType<BloodSplatterEntity>> BLOOD_SPLATTER =
            ENTITY_TYPES.register("blood_splatter", () ->
                    EntityType.Builder.<BloodSplatterEntity>of(BloodSplatterEntity::new, MobCategory.MISC).sized(0.8f, 0.8f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "blood_splatter").toString())
            );
    public static final RegistryObject<EntityType<BananaPeelEntity>> BANANA_PEEL =
            ENTITY_TYPES.register("banana_peel", () ->
                    EntityType.Builder.<BananaPeelEntity>of(BananaPeelEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "banana_peel").toString())
            );
    public static final RegistryObject<EntityType<StandArrowEntity>> STAND_ARROW =
            ENTITY_TYPES.register("stand_arrow", () ->
                    EntityType.Builder.<StandArrowEntity>of(StandArrowEntity::new, MobCategory.MISC).sized(0.7f, 0.7f).
                            clientTrackingRange(6).
                            build(new ResourceLocation(Roundabout.MOD_ID, "stand_arrow").toString())
            );
    public static final RegistryObject<EntityType<BombPlantedArrow>> BOMB_PLANTED_ARROW =
            ENTITY_TYPES.register("bomb_planted_arrow", () ->
                    EntityType.Builder.<BombPlantedArrow>of(BombPlantedArrow::new, MobCategory.MISC).sized(0.7f, 0.7f).
                            clientTrackingRange(6).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_arrow").toString())
            );
    public static final RegistryObject<EntityType<BombPlantedSpectralArrow>> BOMB_PLANTED_SPECTRAL_ARROW =
            ENTITY_TYPES.register("bomb_planted_spectral_arrow", () ->
                    EntityType.Builder.<BombPlantedSpectralArrow>of(BombPlantedSpectralArrow::new, MobCategory.MISC).sized(0.7f, 0.7f).
                            clientTrackingRange(6).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_spectral_arrow").toString())
            );
    public static final RegistryObject<EntityType<BombPlantedEnderpearl>> BOMB_PLANTED_ENDERPEARL =
            ENTITY_TYPES.register("bomb_planted_enderpearl", () ->
                    EntityType.Builder.<BombPlantedEnderpearl>of(BombPlantedEnderpearl::new, MobCategory.MISC).sized(0.7f, 0.7f).
                            clientTrackingRange(6).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_enderpearl").toString())
            );
    public static final RegistryObject<EntityType<IronBallEntity>> IRON_BALL =
            ENTITY_TYPES.register("iron_ball", () ->
                    EntityType.Builder.<IronBallEntity>of(IronBallEntity::new, MobCategory.MISC).sized(0.9f, 0.9f).
                            clientTrackingRange(6).
                            build(new ResourceLocation(Roundabout.MOD_ID, "iron_ball").toString())
            );
    public static final RegistryObject<EntityType<ThrownObjectEntity>> THROWN_OBJECT =
            ENTITY_TYPES.register("thrown_object", () ->
                    EntityType.Builder.<ThrownObjectEntity>of(ThrownObjectEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "thrown_object").toString())
            );
    public static final RegistryObject<EntityType<ReturningObjectEntity>> RETURNING_OBJECT =
            ENTITY_TYPES.register("returning_object", () ->
                    EntityType.Builder.<ReturningObjectEntity>of(ReturningObjectEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "returning_object").toString())
            );
    public static final RegistryObject<EntityType<ThrownAnubisEntity>> THROWN_ANUBIS =
            ENTITY_TYPES.register("thrown_anubis", () ->
                    EntityType.Builder.<ThrownAnubisEntity>of(ThrownAnubisEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "thrown_anubis").toString())
            );
    public static final RegistryObject<EntityType<ConcealedFlameObjectEntity>> CONCEALED_FLAME_OBJECT =
            ENTITY_TYPES.register("concealed_flame_object", () ->
                    EntityType.Builder.<ConcealedFlameObjectEntity>of(ConcealedFlameObjectEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "concealed_flame_object").toString())
            );
    public static final RegistryObject<EntityType<CinderellaVisageDisplayEntity>> CINDERELLA_VISAGE_DISPLAY =
            ENTITY_TYPES.register("visage_display", () ->
                    EntityType.Builder.<CinderellaVisageDisplayEntity>of(CinderellaVisageDisplayEntity::new, MobCategory.MISC).sized(1f, 1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "visage_display").toString())
            );
    public static final RegistryObject<EntityType<GroundHurricaneEntity>> GROUND_HURRICANE =
            ENTITY_TYPES.register("ground_hurricane", () ->
                    EntityType.Builder.<GroundHurricaneEntity>of(GroundHurricaneEntity::new, MobCategory.MISC).sized(0.2f, 0.2f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ground_hurricane").toString())
            );
    public static final RegistryObject<EntityType<GroundBubbleEntity>> GROUND_BUBBLE =
            ENTITY_TYPES.register("ground_bubble", () ->
                    EntityType.Builder.<GroundBubbleEntity>of(GroundBubbleEntity::new, MobCategory.MISC).sized(0.2f, 0.2f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ground_bubble").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetPlunderBubbleEntity>> PLUNDER_BUBBLE =
            ENTITY_TYPES.register("plunder_bubble", () ->
                    EntityType.Builder.<SoftAndWetPlunderBubbleEntity>of(SoftAndWetPlunderBubbleEntity::new, MobCategory.MISC).
                            sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "plunder_bubble").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetExplosiveBubbleEntity>> EXPLOSIVE_BUBBLE =
            ENTITY_TYPES.register("explosive_bubble", () ->
                    EntityType.Builder.<SoftAndWetExplosiveBubbleEntity>of(SoftAndWetExplosiveBubbleEntity::new, MobCategory.MISC).
                            sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "explosive_bubble").toString())
            );
    public static final RegistryObject<EntityType<SoftAndWetItemLaunchingBubbleEntity>> ITEM_LAUNCHING_BUBBLE_ENTITY =
            ENTITY_TYPES.register("item_launching_bubble", () ->
                    EntityType.Builder.<SoftAndWetItemLaunchingBubbleEntity>of(SoftAndWetItemLaunchingBubbleEntity::new, MobCategory.MISC).
                            sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "item_launching_bubble").toString())
            );
    public static final RegistryObject<EntityType<GoBeyondEntity>> GO_BEYOND =
            ENTITY_TYPES.register("go_beyond", () ->
                    EntityType.Builder.<GoBeyondEntity>of(GoBeyondEntity::new, MobCategory.MISC).
                            sized(GoBeyondEntity.eWidth, GoBeyondEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "go_beyond").toString())
            );
    public static final RegistryObject<EntityType<EncasementBubbleEntity>> ENCASEMENT_BUBBLE =
            ENTITY_TYPES.register("encasement_bubble", () ->
                    EntityType.Builder.<EncasementBubbleEntity>of(EncasementBubbleEntity::new, MobCategory.MISC).
                            sized(EncasementBubbleEntity.eWidth, EncasementBubbleEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "encasement_bubble").toString())
            );
    public static final RegistryObject<EntityType<AnubisPossessorEntity>> ANUBIS_POSSESSOR =
            ENTITY_TYPES.register("anubis_possessor", () ->
                    EntityType.Builder.<AnubisPossessorEntity>of(AnubisPossessorEntity::new, MobCategory.MISC).sized(0.6f, 2f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "anubis_possessor").toString())
            );
    public static final RegistryObject<EntityType<CommandDiscPossession>> COMMAND_DISC_POSSESSION =
            ENTITY_TYPES.register("command_disc_possession", () ->
                    EntityType.Builder.<CommandDiscPossession>of(CommandDiscPossession::new, MobCategory.MISC).sized(0.6f, 2f).
                            clientTrackingRange(10).noSave().
                            build(new ResourceLocation(Roundabout.MOD_ID, "command_disc_possession").toString())
            );
    public static final RegistryObject<EntityType<AnubisSlipstreamEntity>> ANUBIS_SLIPSTREAM =
            ENTITY_TYPES.register("anubis_slipstream", () ->
                    EntityType.Builder.<AnubisSlipstreamEntity>of(AnubisSlipstreamEntity::new, MobCategory.MISC).sized(0.1F, 0.1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "anubis_slipstream").toString())
            );
    public static final RegistryObject<EntityType<TuskNailEntity>> TUSK_NAIL =
            ENTITY_TYPES.register("tusk_nail", () ->
                    EntityType.Builder.<TuskNailEntity>of(TuskNailEntity::new, MobCategory.MISC).sized(0.1F, 0.1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_nail").toString())
            );
    public static final RegistryObject<EntityType<TuskHoleEntity>> TUSK_HOLE =
            ENTITY_TYPES.register("tusk_hole", () ->
                    EntityType.Builder.<TuskHoleEntity>of(TuskHoleEntity::new, MobCategory.MISC).sized(0.1F, 0.1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "tusk_hole").toString())
            );
    public static final RegistryObject<EntityType<StrayCatAirBubble>> STRAY_CAT_AIRBUBBLE =
            ENTITY_TYPES.register("stray_cat_bubble", () ->
                    EntityType.Builder.<StrayCatAirBubble>of(StrayCatAirBubble::new, MobCategory.MISC).sized(0.1F, 0.1f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "stray_cat_bubble").toString())
            );
    public static final RegistryObject<EntityType<RoadRollerEntity>> ROAD_ROLLER_ENTITY =
            ENTITY_TYPES.register("road_roller_entity", () ->
                    EntityType.Builder.<RoadRollerEntity>of(RoadRollerEntity::new, MobCategory.MISC).
                            sized(2f, 2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":road_roller_entity")
            );

    public static final RegistryObject<EntityType<SeperatedLegsEntity>> SEPERATED_LEGS =
            ENTITY_TYPES.register("seperated_legs", () ->
                    EntityType.Builder.<SeperatedLegsEntity>of(SeperatedLegsEntity::new, MobCategory.MISC).
                            sized(1, 1).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_legs")

            );

    public static final RegistryObject<EntityType<SeperatedArmEntity>> SEPERATED_ARM =
            ENTITY_TYPES.register("seperated_arm", () ->
                    EntityType.Builder.<SeperatedArmEntity>of(SeperatedArmEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_arm")
            );

    public static final RegistryObject<EntityType<SeperatedArmSlimEntity>> SEPERATED_ARM_SLIM =
            ENTITY_TYPES.register("seperated_arm_slim", () ->
                    EntityType.Builder.<SeperatedArmSlimEntity>of(SeperatedArmSlimEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_arm_slim")
            );

    public static final RegistryObject<EntityType<LeftSeperatedArmEntity>> LEFT_SEPERATED_ARM =
            ENTITY_TYPES.register("left_seperated_arm", () ->
                    EntityType.Builder.<LeftSeperatedArmEntity>of(LeftSeperatedArmEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":left_seperated_arm")
            );

    public static final RegistryObject<EntityType<LeftSeperatedArmSlimEntity>> LEFT_SEPERATED_ARM_SLIM =
            ENTITY_TYPES.register("left_seperated_arm_slim", () ->
                    EntityType.Builder.<LeftSeperatedArmSlimEntity>of(LeftSeperatedArmSlimEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":left_seperated_arm_slim")
            );
    public static final RegistryObject<EntityType<MoldSporesEntity>> MOLD_SPORE =
            ENTITY_TYPES.register("molds_spores", () ->
                    EntityType.Builder.of(MoldSporesEntity::new, MobCategory.CREATURE).sized(0.01f, 0.01f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "molds_spores").toString())
            );
    public static final RegistryObject<EntityType<PurpleSmokeEntity>> PURPLE_SMOKE =
            ENTITY_TYPES.register("purple_smoke", () ->
                    EntityType.Builder.of(PurpleSmokeEntity::new, MobCategory.CREATURE).sized(0.01f, 0.01f).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "purple_smoke").toString())
            );
    public static final RegistryObject<EntityType<BCSoldier>> BAD_COMPANY_SOLDIER =
            ENTITY_TYPES.register("bad_company_soldier", () ->
                    EntityType.Builder.of(BCSoldier::new, MobCategory.CREATURE).sized(BCSoldier.width, BCSoldier.height).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bad_company_soldier").toString())
            );
    public static final RegistryObject<EntityType<BCTank>> BAD_COMPANY_TANK =
            ENTITY_TYPES.register("bad_company_tank", () ->
                    EntityType.Builder.of(BCTank::new, MobCategory.CREATURE).sized(BCTank.width, BCTank.height).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bad_company_tank").toString())
            );
    public static final RegistryObject<EntityType<BCPlane>> BAD_COMPANY_PLANE =
            ENTITY_TYPES.register("bad_company_plane", () ->
                    EntityType.Builder.of(BCPlane::new, MobCategory.CREATURE).sized(BCPlane.width, BCPlane.height).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "bad_company_plane").toString())
            );
    public static final RegistryObject<EntityType<PHCapsuleEntity>> PH_CAPSULE =
            ENTITY_TYPES.register("ph_capsule", () ->
                    EntityType.Builder.<PHCapsuleEntity>of(PHCapsuleEntity::new, MobCategory.MISC).
                            sized(PHCapsuleEntity.eWidth, PHCapsuleEntity.eHeight).
                            clientTrackingRange(10).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ph_capsule").toString())
            );
    public static final RegistryObject<EntityType<GinkgoBoatEntity>> GINKGO_BOAT =
            ENTITY_TYPES.register("ginkgo_boat", () ->
                    EntityType.Builder.<GinkgoBoatEntity>of(GinkgoBoatEntity::new, MobCategory.MISC).
                            sized(1.375F, 0.5625F).
                            clientTrackingRange(10).
                            build("roundabout:ginkgo_boat"));

    public static final RegistryObject<EntityType<GinkgoChestBoatEntity>> GINKGO_CHEST_BOAT =
            ENTITY_TYPES.register("ginkgo_chest_boat", () ->
                    EntityType.Builder.<GinkgoChestBoatEntity>of(
                            GinkgoChestBoatEntity::new, MobCategory.MISC).
                            sized(1.375F, 0.5625F).
                            clientTrackingRange(10).
                            build("roundabout:ginkgo_chest_boat"));
    public static final RegistryObject<EntityType<CTRbarrierEntity>> CTR_BARRIER =
            ENTITY_TYPES.register("ctrbarrier", () ->
                    EntityType.Builder.<CTRbarrierEntity>of(CTRbarrierEntity::new, MobCategory.MISC).
                            sized(4f, 10f).
                            clientTrackingRange(15).
                            build(new ResourceLocation(Roundabout.MOD_ID, "ctrbarrier").toString())
            );
}
