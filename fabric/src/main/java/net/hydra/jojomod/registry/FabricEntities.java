package net.hydra.jojomod.registry;

import net.hydra.jojomod.entity.cmoon.GravityGlyph;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.badCompanyTroops.*;
import net.hydra.jojomod.entity.mobs.*;
import net.hydra.jojomod.entity.gold_experience.*;
import net.hydra.jojomod.entity.corpses.*;
import net.hydra.jojomod.entity.npcs.Aesthetician;
import net.hydra.jojomod.entity.npcs.SpinMaster;
import net.hydra.jojomod.entity.npcs.ZombieAesthetician;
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
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class FabricEntities {
    public static final EntityType<CMoonEntity> C_MOON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("c_moon"),
            EntityType.Builder.of(CMoonEntity::new, MobCategory.MISC).sized(.75f, 2.05f).clientTrackingRange(14).updateInterval(1)
                    .build(Roundabout.MOD_ID + ":c_moon"));

    public static final EntityType<InvertedBlock> C_MOON_INVERTED_BLOCK = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("inverted_block"),
            EntityType.Builder.<InvertedBlock>of(InvertedBlock::new, MobCategory.MISC).sized(.96f, .96f).clientTrackingRange(12).updateInterval(1)
                    .build(Roundabout.MOD_ID + ":inverted_block"));

    public static final EntityType<GravityGlyph> C_MOON_GRAVITY_GLYPH = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("gravity_glyph"),
            EntityType.Builder.<GravityGlyph>of(GravityGlyph::new, MobCategory.MISC).sized(.1f, .1f).clientTrackingRange(16).updateInterval(1).noSave().noSummon()
                    .build(Roundabout.MOD_ID + ":gravity_glyph"));



        public static final EntityType<TerrierEntity> TERRIER_DOG =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "terrier"),
                        EntityType.Builder.of(TerrierEntity::new, MobCategory.CREATURE).
                                sized(0.6f, 0.55f).clientTrackingRange(10).build(Roundabout.MOD_ID+":terrier")
                );
    public static final EntityType<FalconEntity> FALCON =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "falcon"),
                    EntityType.Builder.of(FalconEntity::new, MobCategory.CREATURE).
                            sized(0.3f, 0.65f).clientTrackingRange(10).build(Roundabout.MOD_ID+":falcon")
            );
    public static final EntityType<PlanktonColonyEntity> PLANKTON_COLONY =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "plankton_colony"),
                    EntityType.Builder.of(PlanktonColonyEntity::new, MobCategory.CREATURE).
                            sized(0.6f, 1.9f).clientTrackingRange(14).build(Roundabout.MOD_ID+":plankton_colony")
            );
    public static final EntityType<Snake> SNAKE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "snake"),
                    EntityType.Builder.of(Snake::new, MobCategory.CREATURE).
                            sized(0.6f, 0.4f).clientTrackingRange(10).build(Roundabout.MOD_ID+":snake")
            );
    public static final EntityType<Piranha> PIRANHA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "piranha"),
                    EntityType.Builder.of(Piranha::new, MobCategory.WATER_CREATURE).
                            sized(0.6f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":piranha")
            );
    public static final EntityType<Butterfly> BUTTERFLY =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "butterfly"),
                    EntityType.Builder.of(Butterfly::new, MobCategory.AMBIENT).
                            sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":butterfly")
            );
    public static final EntityType<Zombiefish> ZOMBIEFISH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "zombiefish"),
                    EntityType.Builder.of(Zombiefish::new, MobCategory.MISC).
                            sized(0.44F, 0.33F).clientTrackingRange(10).build(Roundabout.MOD_ID+":zombiefish")
            );
    public static final EntityType<AnubisGuardian> ANUBIS_GUARDIAN =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "anubis_guardian"),
                    EntityType.Builder.of(AnubisGuardian::new, MobCategory.CREATURE).
                            sized(0.6f, 1.95f).clientTrackingRange(50).build(Roundabout.MOD_ID+":anubis_guardian")
            );
        public static final EntityType<OVAEnyaNPC> OVA_ENYA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_ova_enya"),
                        EntityType.Builder.of(OVAEnyaNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_ova_enya")
                );
        public static final EntityType<EnyaNPC> ENYA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_enya"),
                        EntityType.Builder.of(EnyaNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_enya")
                );
        public static final EntityType<JotaroNPC> JOTARO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_jotaro"),
                        EntityType.Builder.of(JotaroNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_jotaro")
                );
    public static final EntityType<KiraPartFourNPC> KIRA4 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_kira_part_four"),
                    EntityType.Builder.of(KiraPartFourNPC::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_kira_part_four")
            );
        public static final EntityType<PucciNPC> PUCCI =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_pucci"),
                        EntityType.Builder.of(PucciNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_pucci")
                );
        public static final EntityType<AvdolNPC> AVDOL =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_avdol"),
                        EntityType.Builder.of(AvdolNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_avdol")
                );
        public static final EntityType<ValentineNPC> VALENTINE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_valentine"),
                        EntityType.Builder.of(ValentineNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_valentine")
                );
        public static final EntityType<DIONPC> DIO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_dio"),
                        EntityType.Builder.of(DIONPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_dio")
                );
        public static final EntityType<ParallelDiegoNPC> PARALLEL_DIEGO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_parallel_diego"),
                        EntityType.Builder.of(ParallelDiegoNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_parallel_diego")
                );
        public static final EntityType<JosukePartEightNPC> JOSUKE_PART_EIGHT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_josuke_part_eight"),
                        EntityType.Builder.of(JosukePartEightNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_josuke_part_eight")
                );
        public static final EntityType<AyaNPC> AYA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_aya"),
                        EntityType.Builder.of(AyaNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_aya")
                );
        public static final EntityType<Aesthetician> AESTHETICIAN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "aesthetician"),
                        EntityType.Builder.of(Aesthetician::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":aesthetician")
                );
    public static final EntityType<FakeItemEntity> FAKE_ITEM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "fake_item"),
                    EntityType.Builder.<FakeItemEntity>of(
                                    FakeItemEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(6)
                            .updateInterval(20)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "fake_item").toString())
            );
    public static final EntityType<BombPlantedItemEntity> BOMB_PLANTED_ITEM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bomb_plant_item"),
                    EntityType.Builder.<BombPlantedItemEntity>of(
                                    BombPlantedItemEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(0.25f, 0.25f)
                            .clientTrackingRange(6)
                            .updateInterval(20)
                            .build(new ResourceLocation(Roundabout.MOD_ID, "bomb_plant_item").toString())
            );
        public static final EntityType<ZombieAesthetician> ZOMBIE_AESTHETICIAN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "zombie_aesthetician"),
                        EntityType.Builder.of(ZombieAesthetician::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":zombie_aesthetician")
                );
        public static final EntityType<PocolocoNPC> POCOLOCO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_pocoloco"),
                        EntityType.Builder.of(PocolocoNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_pocoloco")
                );
        public static final EntityType<GuccioNPC> GUCCIO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_guccio"),
                        EntityType.Builder.of(GuccioNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_guccio")
                );
        public static final EntityType<RingoNPC> RINGO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_ringo"),
                        EntityType.Builder.of(RingoNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_ringo")
                );
        public static final EntityType<HatoNPC> HATO =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_hato"),
                        EntityType.Builder.of(HatoNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_hato")
                );
    public static final EntityType<NorisukeNPC> NORISUKE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_norisuke"),
                    EntityType.Builder.of(NorisukeNPC::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_norisuke")
            );
        public static final EntityType<ShizukaNPC> SHIZUKA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_shizuka"),
                        EntityType.Builder.of(ShizukaNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_shizuka")
                );
    public static final EntityType<ChakaNPC> CHAKA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_chaka"),
                    EntityType.Builder.of(ChakaNPC::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_chaka")
            );
        public static final EntityType<PlayerSteveNPC> STEVE_NPC =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_steve"),
                        EntityType.Builder.of(PlayerSteveNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_steve")
                );
        public static final EntityType<PlayerAlexNPC> ALEX_NPC =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_alex"),
                        EntityType.Builder.of(PlayerAlexNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_alex")
                );
        public static final EntityType<PlayerModifiedNPC> MODIFIED_NPC =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "jojo_npc_modified"),
                        EntityType.Builder.of(PlayerModifiedNPC::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":jojo_npc_modified")
                );
        public static final EntityType<FogCloneEntity> FOG_CLONE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fog_clone"),
                        EntityType.Builder.of(FogCloneEntity::new, MobCategory.MISC).
                                sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":fog_clone")
                );
    public static final EntityType<KingCrimsonCloneEntity> KING_CRIMSON_CLONE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "king_crimson_clone"),
                    EntityType.Builder.of(KingCrimsonCloneEntity::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":king_crimson_clone")
            );
    public static final EntityType<D4CCloneEntity> D4C_CLONE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c_clone"),
                    EntityType.Builder.of(D4CCloneEntity::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":d4c_clone")
            );
    public static final EntityType<LifePunchCloneEntity> LIFE_PUNCH_CLONE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "life_punch_clone"),
                    EntityType.Builder.of(LifePunchCloneEntity::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":life_punch_clone")
            );
    public static final EntityType<KingCrimsonProjectionEntity> KING_CRIMSON_PROJECTION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "king_crimson_projection"),
                    EntityType.Builder.of(KingCrimsonProjectionEntity::new, MobCategory.MISC).
                            sized(0.6f, 1.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":king_crimson_projection")
            );
    public static final EntityType<DNACreationEntity> DNA_CREATION_SPAWNER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "dna_creation_spawner"),
                    EntityType.Builder.of(DNACreationEntity::new, MobCategory.MISC).
                            sized(0.7f, 0.7f).clientTrackingRange(10).build(Roundabout.MOD_ID+":dna_creation_spawner")
            );
        public static final EntityType<FallenZombie> FALLEN_ZOMBIE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_zombie"),
                        EntityType.Builder.of(FallenZombie::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_zombie")
                );
        public static final EntityType<FallenSkeleton> FALLEN_SKELETON =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_skeleton"),
                        EntityType.Builder.of(FallenSkeleton::new, MobCategory.MISC).sized(0.6F, 1.99F).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_skeleton")
                );
        public static final EntityType<FallenSpider> FALLEN_SPIDER =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_spider"),
                        EntityType.Builder.of(FallenSpider::new, MobCategory.MISC).sized(1.4f, 0.9f).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_spider")
                );
        public static final EntityType<FallenVillager> FALLEN_VILLAGER =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_villager"),
                        EntityType.Builder.of(FallenVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_skeleton")
                );
    public static final EntityType<VillagerMinion> VILLAGER_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "villager_minion"),
                    EntityType.Builder.of(VillagerMinion::new, MobCategory.MISC).sized(0.6F, 1.95F).clientTrackingRange(12).build(Roundabout.MOD_ID+":villager_minion")
            );
    public static final EntityType<OcelotMinion> OCELOT_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ocelot_minion"),
                    EntityType.Builder.of(OcelotMinion::new, MobCategory.MISC).sized(0.6f, 0.7f).clientTrackingRange(12).build(Roundabout.MOD_ID+":ocelot_minion")
            );
    public static final EntityType<DogMinion> DOG_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "dog_minion"),
                    EntityType.Builder.of(DogMinion::new, MobCategory.MISC).sized(0.6f, 0.85f).clientTrackingRange(12).build(Roundabout.MOD_ID+":dog_minion")
            );
    public static final EntityType<ParrotMinion> PARROT_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "parrot_minion"),
                    EntityType.Builder.of(ParrotMinion::new, MobCategory.MISC).sized(0.5f, 0.9f).clientTrackingRange(12).build(Roundabout.MOD_ID+":parrot_minion")
            );
    public static final EntityType<ChickenMinion> CHICKEN_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "chicken_minion"),
                    EntityType.Builder.of(ChickenMinion::new, MobCategory.MISC).sized(0.4f, 0.7f).clientTrackingRange(12).build(Roundabout.MOD_ID+":chicken_minion")
            );
    public static final EntityType<AxolotlMinion> AXOLOTL_MINION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "axolotl_minion"),
                    EntityType.Builder.of(AxolotlMinion::new, MobCategory.MISC).sized(0.75f, 0.42f).clientTrackingRange(12).build(Roundabout.MOD_ID+":axolotl_minion")
            );

        public static final EntityType<FallenCreeper> FALLEN_CREEPER =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_creeper"),
                        EntityType.Builder.of(FallenCreeper::new, MobCategory.MISC).sized(0.6F, 1.7F).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_creeper")
                );

        public static final EntityType<FallenPhantom> FALLEN_PHANTOM =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "fallen_phantom"),
                        EntityType.Builder.of(FallenPhantom::new, MobCategory.MISC).sized(0.8F, 0.5F).clientTrackingRange(8).build(Roundabout.MOD_ID+":fallen_phantom")
                );

        public static final EntityType<TheWorldEntity> THE_WORLD =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "the_world"),
                        EntityType.Builder.of(TheWorldEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":the_world")
                );

    public static final EntityType<KingCrimsonEntity> KING_CRIMSON =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "king_crimson"),
                    EntityType.Builder.of(KingCrimsonEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":king_crimson")
            );
    public static final EntityType<WhitesnakeEntity> WHITESNAKE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("whitesnake"),
            EntityType.Builder.of(WhitesnakeEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F).clientTrackingRange(14)
                    .build(Roundabout.MOD_ID + ":whitesnake"));
    public static final EntityType<HallucinatoryAcidProjectile> HALLUCINATORY_ACID_PROJECTILE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("hallucinatory_acid_projectile"),
            EntityType.Builder.<HallucinatoryAcidProjectile>of(HallucinatoryAcidProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F).clientTrackingRange(8).updateInterval(10)
                    .build(Roundabout.MOD_ID + ":hallucinatory_acid_projectile"));
    public static final EntityType<D4CEntity> D4C =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c"),
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":d4c")
            );
    public static final EntityType<D4CEntity> D4C_OLD =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c_old"),
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":d4c_old")
            );
    public static final EntityType<D4CEntity> D4C_OLDER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c_older"),
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":d4c_older")
            );
    public static final EntityType<D4CEntity> D4C_ULTIMATE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c_ultimate"),
                    EntityType.Builder.of(D4CEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":d4c_ultimate")
            );
    public static final EntityType<DG13Entity> D4C_DG13 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "d4c_dg13"),
                    EntityType.Builder.of(DG13Entity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":d4c_dg13")
            );
    public static final EntityType<ReaperKingCrimsonEntity> KING_CRIMSON_REAPER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "king_crimson_reaper"),
                    EntityType.Builder.of(ReaperKingCrimsonEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":king_crimson_reaper")
            );

        public static final EntityType<TheWorldEntity> THE_WORLD_ULTIMATE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "the_world_ultimate"),
                        EntityType.Builder.of(TheWorldEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":the_world_ultimate")
                );

        public static final EntityType<StarPlatinumEntity> STAR_PLATINUM =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "star_platinum"),
                        EntityType.Builder.of(StarPlatinumEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":star_platinum")
                );

        public static final EntityType<StarPlatinumBaseballEntity> STAR_PLATINUM_BASEBALL =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "star_platinum_baseball"),
                        EntityType.Builder.of(StarPlatinumBaseballEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":star_platinum_baseball")
                );
        public static final EntityType<JusticeEntity> JUSTICE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "justice"),
                        EntityType.Builder.of(JusticeEntity::new, MobCategory.MISC).
                                sized(ModEntities.justiceWidth, ModEntities.justiceHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":justice")
                );
        public static final EntityType<MagiciansRedEntity> MAGICIANS_RED =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "magicians_red"),
                        EntityType.Builder.of(MagiciansRedEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":magicians_red")
                );
        public static final EntityType<MagiciansRedEntity> MAGICIANS_RED_OVA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "magicians_red_ova"),
                        EntityType.Builder.of(MagiciansRedEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":magicians_red")
                );

        public static final EntityType<CreamEntity> CREAM =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("cream"),
                        EntityType.Builder.of(CreamEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":cream")
                );

        public static final EntityType<SoftAndWetEntity> SOFT_AND_WET =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("soft_and_wet"),
                        EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":soft_and_wet")
                );
        public static final EntityType<RattEntity> RATT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("ratt"),
                        EntityType.Builder.of(RattEntity::new, MobCategory.MISC).
                                sized(0.75f, 1.2f).clientTrackingRange(14).build(Roundabout.MOD_ID+":ratt")
                );
        public static final EntityType<ReddEntity> REDD =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("redd"),
                        EntityType.Builder.of(ReddEntity::new, MobCategory.MISC).
                                sized(0.75f, 1.2f).clientTrackingRange(14).build(Roundabout.MOD_ID+":redd")
                );
    public static final EntityType<ChairRattEntity> CHAIR_RATT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("chair_ratt"),
                    EntityType.Builder.of(ChairRattEntity::new, MobCategory.MISC).
                            sized(0.75f, 1.2f).clientTrackingRange(14).build(Roundabout.MOD_ID+":chair_ratt")
            );
        public static final EntityType<FleshPileEntity> FLESH_PILE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "flesh_pile"),
                        EntityType.Builder.<FleshPileEntity>of(FleshPileEntity::new, MobCategory.MISC).
                                sized(0.8f, 0.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":flesh_pile")
                );
        public static final EntityType<PurpleHazeEntity> PURPLE_HAZE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("purple_haze"),
                    EntityType.Builder.of(PurpleHazeEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":purple_haze")
            );
        public static final EntityType<GreenDayEntity> GREEN_DAY =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("green_day"),
                        EntityType.Builder.of(GreenDayEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":green_day")
                );
        public static final EntityType<GreenDayBetaEntity> GREEN_DAY_BETA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("green_day_beta"),
                        EntityType.Builder.of(GreenDayBetaEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":green_day_beta")
                );
        public static final EntityType<SurvivorEntity> SURVIVOR =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("survivor"),
                        EntityType.Builder.of(SurvivorEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.3f).clientTrackingRange(14).build(Roundabout.MOD_ID+":survivor")
                );
        public static final EntityType<SoftAndWetEntity> SOFT_AND_WET_DROWNED =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("soft_and_wet_drowned"),
                        EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":soft_and_wet_drowned")
                );
        public static final EntityType<SoftAndWetEntity> SOFT_AND_WET_DEBUT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("soft_and_wet_debut"),
                        EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":soft_and_wet_debut")
                );
        public static final EntityType<SoftAndWetEntity> SOFT_AND_WET_KING =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("soft_and_wet_king"),
                        EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":soft_and_wet_king")
                );
        public static final EntityType<SoftAndWetEntity> SOFT_AND_WET_KILLER_QUEEN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("soft_and_wet_killer_queen"),
                        EntityType.Builder.of(SoftAndWetEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":soft_and_wet_killer_queen")
                );
        public static final EntityType<KillerQueenEntity> KILLER_QUEEN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("killer_queen"),
                        EntityType.Builder.of(KillerQueenEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":killer_queen")
                );
        public static final EntityType<MadeInHeavenEntity> MADE_IN_HEAVEN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("made_in_heaven"),
                        EntityType.Builder.of(MadeInHeavenEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":made_in_heaven")
                );
        public static final EntityType<JumpinJackFlashEntity> JUMPIN_JACK_FLASH =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("jumpin_jack_flash"),
                        EntityType.Builder.of(JumpinJackFlashEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":jumpin_jack_flash")
                );
        public static final EntityType<JJFProjectileEntity> JJF_PROJECTILE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("jjf_projectile"),
                        EntityType.Builder.<JJFProjectileEntity>of(JJFProjectileEntity::new, MobCategory.MISC).
                                sized(0.25F, 0.25F).clientTrackingRange(14).build(Roundabout.MOD_ID+":jjf_projectile")
                );
        public static final EntityType<JJFGunpowderCloudEntity> JJF_GUNPOWDER_CLOUD =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("jjf_gunpowder_cloud"),
                        EntityType.Builder.<JJFGunpowderCloudEntity>of(JJFGunpowderCloudEntity::new, MobCategory.MISC).
                                sized(3.5F, 2.0F).clientTrackingRange(14).build(Roundabout.MOD_ID+":jjf_gunpowder_cloud")
                );
        public static final EntityType<JJFSpitEntity> JJF_SPIT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("jjf_spit"),
                        EntityType.Builder.<JJFSpitEntity>of(JJFSpitEntity::new, MobCategory.MISC).
                                sized(0.18F, 0.18F).clientTrackingRange(14).build(Roundabout.MOD_ID+":jjf_spit")
                );
        public static final EntityType<BlockBombEntity> BLOCK_BOMB =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("block_bomb"),
                        EntityType.Builder.of(BlockBombEntity::new, MobCategory.MISC).
                                sized(1.1f, 1.1f).clientTrackingRange(14).build(Roundabout.MOD_ID+":block_bomb")
                );
        public static final EntityType<CinderellaEntity> CINDERELLA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("cinderella"),
                        EntityType.Builder.of(CinderellaEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":cinderella")
                );
    public static final EntityType<CaliforniaKingBedEntity> CALIFORNIA_KING_BED =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("california_king_bed"),
                    EntityType.Builder.of(CaliforniaKingBedEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":california_king_bed")
            );
    public static final EntityType<OzonBabyEntity> OZON_BABY =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("ozon_baby"),
                    EntityType.Builder.of(OzonBabyEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":ozon_baby")
            );
        public static final EntityType<PlanetWavesEntity> PLANET_WAVES =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("planet_waves"),
                        EntityType.Builder.of(PlanetWavesEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":planet_waves")
                );
        public static final EntityType<PlanetWavesSpartaEntity> PLANET_WAVES_SPARTA =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "planet_waves_sparta"),
                        EntityType.Builder.of(PlanetWavesSpartaEntity::new, MobCategory.MISC).
                                sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":planet_waves_sparta")
                );
    public static final EntityType<PlanetWavesCoconutEntity> PLANET_WAVES_COCONUT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "planet_waves_coconut"),
                    EntityType.Builder.of(PlanetWavesCoconutEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":planet_waves_coconut")
            );
    public static final EntityType<PlanetWavesExiledEntity> PLANET_WAVES_EXILED =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "planet_waves_exiled"),
                    EntityType.Builder.of(PlanetWavesExiledEntity::new, MobCategory.MISC).
                            sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":planet_waves_exiled")
            );

        public static final EntityType<PearlJamEntity> PEARL_JAM =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("pearl_jam"),
                        EntityType.Builder.of(PearlJamEntity::new, MobCategory.MISC).
                                sized(0.25f, 0.30f).clientTrackingRange(14).build(Roundabout.MOD_ID+":pearl_jam")
            );


        public static final EntityType<PlanetWavesCosmicEntity> PLANET_WAVES_COSMIC =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "planet_waves_cosmic"),
                        EntityType.Builder.of(PlanetWavesCosmicEntity::new, MobCategory.MISC).
                               sized(0.75F, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":planet_waves_cosmic")
                );

    public static final EntityType<TwoHundredBalloonsEntity> TWO_HUNDRED_BALLOONS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "two_hundred_balloons"),
                    EntityType.Builder.of(TwoHundredBalloonsEntity::new, MobCategory.MISC).
                            sized(0.85F, 1.67f).clientTrackingRange(14).build(Roundabout.MOD_ID+":two_hundred_balloons")
            );

    public static final EntityType<ManhattanTransferEntity> MANHATTAN_TRANSFER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation("manhattan_transfer"),
                    EntityType.Builder.of(ManhattanTransferEntity::new, MobCategory.MISC).
                            sized(0.70f, 0.60f).clientTrackingRange(32).build(Roundabout.MOD_ID+":manhattan_transfer")
            );

    public static final EntityType<PollinationTransferEntity> POLLINATION_TRANSFER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "pollination_transfer"),
                    EntityType.Builder.of(PollinationTransferEntity::new, MobCategory.MISC).
                            sized(0.70f, 0.60f).clientTrackingRange(32).build(Roundabout.MOD_ID+":pollination_transfer")
            );

    public static final EntityType<BlazeTransferEntity> BLAZE_TRANSFER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "blaze_transfer"),
                    EntityType.Builder.of(BlazeTransferEntity::new, MobCategory.MISC).
                            sized(0.70f, 0.60f).clientTrackingRange(32).build(Roundabout.MOD_ID+":blaze_transfer")
            );

    public static final EntityType<BlackSabbathEntity> BLACK_SABBATH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "black_sabbath"),
                    EntityType.Builder.of(BlackSabbathEntity::new, MobCategory.MISC).
                            sized(0.60f, 1.6f).clientTrackingRange(14).build(Roundabout.MOD_ID+":black_sabbath")
            );

    public static final EntityType<BeachSabbathEntity> BEACH_SABBATH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "beach_sabbath"),
                    EntityType.Builder.of(BeachSabbathEntity::new, MobCategory.MISC).
                            sized(0.60F, 1.6f).clientTrackingRange(14).build(Roundabout.MOD_ID+":beach_sabbath")
            );

    public static final EntityType<BlackSantaSabbathEntity> SANTA_SABBATH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "santa_sabbath"),
                    EntityType.Builder.of(BlackSantaSabbathEntity::new, MobCategory.MISC).
                            sized(0.60F, 1.6f).clientTrackingRange(14).build(Roundabout.MOD_ID+":santa_sabbath")
            );
    public static final EntityType<CowboySabbathEntity> COWBOY_SABBATH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "cowboy_sabbath"),
                    EntityType.Builder.of(CowboySabbathEntity::new, MobCategory.MISC).
                            sized(0.60F, 1.6f).clientTrackingRange(14).build(Roundabout.MOD_ID+":cowboy_sabbath")
            );
    public static final EntityType<GrabbedMobSoul> GRABBED_MOB_SOUL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bs_mob_soul"),
                    EntityType.Builder.of(GrabbedMobSoul::new, MobCategory.MISC).
                            sized(0.35F, 0.35f).clientTrackingRange(14).build(Roundabout.MOD_ID+":bs_mob_soul")
            );
    public static final EntityType<GrabbedMobSoulPlayerLarge> GRABBED_PLAYER_SOUL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bs_player_soul"),
                    EntityType.Builder.of(GrabbedMobSoulPlayerLarge::new, MobCategory.MISC).
                            sized(0.4F, 1.8f).clientTrackingRange(14).build(Roundabout.MOD_ID+":bs_player_soul")
            );
    public static final EntityType<GrabbedMobSoulPlayerSlim> GRABBED_PLAYER_SOUL_SLIM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bs_player_soul_slim"),
                    EntityType.Builder.of(GrabbedMobSoulPlayerSlim::new, MobCategory.MISC).
                            sized(0.4F, 1.8f).clientTrackingRange(14).build(Roundabout.MOD_ID+":bs_player_soul_slim")
            );
    public static final EntityType<MandomEntity> GRABBED_MANDOM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "mandom_bs"),
                    EntityType.Builder.of(MandomEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.6f).clientTrackingRange(14).build(Roundabout.MOD_ID+":mandom_bs")
            );
    public static final EntityType<HeyYaEntity> GRABBED_HEY_YA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "hey_ya_bs"),
                    EntityType.Builder.of(HeyYaEntity::new, MobCategory.MISC).
                            sized(0.3F, 0.5f).clientTrackingRange(14).build(Roundabout.MOD_ID+":hey_ya_bs")
            );
        public static final EntityType<WalkingHeartEntity> WALKING_HEART =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("walking_heart"),
                        EntityType.Builder.of(WalkingHeartEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":walking_heart")
                );
        public static final EntityType<JusticePirateEntity> JUSTICE_PIRATE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "justice_pirate"),
                        EntityType.Builder.of(JusticePirateEntity::new, MobCategory.MISC).
                                sized(ModEntities.justiceWidth, ModEntities.justiceHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":justice_pirate")
                );
        public static final EntityType<DarkMirageEntity> DARK_MIRAGE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "dark_mirage"),
                        EntityType.Builder.of(DarkMirageEntity::new, MobCategory.MISC).
                                sized(ModEntities.justiceWidth, ModEntities.justiceHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":dark_mirage")
                );
        public static final EntityType<KingNothingEntity> KING_NOTHING =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("king_nothing"),
                        EntityType.Builder.of(KingNothingEntity::new, MobCategory.MISC)
                                .sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":king_nothing")
                );
    public static final EntityType<TuskEntity> TUSK_A1 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_a1"),
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(14).build(Roundabout.MOD_ID+":tusk_a1")
            );
    public static final EntityType<TuskEntity> TUSK_A2 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_a2"),
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).
                            sized(0.55F, 1.0F).clientTrackingRange(14).build(Roundabout.MOD_ID+":tusk_a2")
            );
    public static final EntityType<TuskEntity> TUSK_A3 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_a3"),
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).
                            sized(0.75F, 1.7F).clientTrackingRange(14).build(Roundabout.MOD_ID+":tusk_a3")
            );
    public static final EntityType<TuskEntity> TUSK_A4 =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_a4"),
                    EntityType.Builder.of(TuskEntity::new, MobCategory.MISC).
                            sized(1.3F, 2F).clientTrackingRange(14).build(Roundabout.MOD_ID+":tusk_a4")
            );
    public static final EntityType<AnubisEntity> ANUBIS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "anubis"),
                    EntityType.Builder.of(AnubisEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":anubis")
            );
        public static final EntityType<DiverDownEntity> DIVER_DOWN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("diver_down"),
                        EntityType.Builder.of(DiverDownEntity::new, MobCategory.MISC).
                                sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":diver_down")
                );
    public static final EntityType<DiverDownBetaEntity> DIVER_DOWN_BETA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("diver_down_beta"),
                    EntityType.Builder.of(DiverDownBetaEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":diver_down_beta")
            );
    public static final EntityType<DiverDownWorldEntity> DIVER_DOWN_WORLD =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("diver_down_world"),
                    EntityType.Builder.of(DiverDownWorldEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":diver_down_world")
            );
    public static final EntityType<DiverDrownedEntity> DIVER_DROWNED =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("diver_drowned"),
                    EntityType.Builder.of(DiverDrownedEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":diver_drowned")
            );
    public static final EntityType<DiverKickEntity> DIVER_KICK =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "diver_kick"),
                    EntityType.Builder.<DiverKickEntity>of(DiverKickEntity::new, MobCategory.MISC)
                            .sized(0.1F, 0.1F)
                            .clientTrackingRange(8)
                            .build(Roundabout.MOD_ID + ":diver_kick")
            );
        public static final EntityType<BoneProjectileEntity> BONE_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bone_projectile"),
                    EntityType.Builder.<BoneProjectileEntity>of(BoneProjectileEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID + ":bone_projectile")
            );
    public static final EntityType<GoldExperienceEntity> GOLD_EXPERIENCE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("gold_experience"),
                    EntityType.Builder.of(GoldExperienceEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":gold_experience")
            );
    public static final EntityType<GoldExperienceRequiemEntity> GOLD_EXPERIENCE_REQUIEM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("gold_experience_requiem"),
                    EntityType.Builder.of(GoldExperienceRequiemEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":gold_experience_requiem")
            );
    public static final EntityType<GoldExperienceBetaEntity> GOLD_EXPERIENCE_BETA =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("gold_experience_beta"),
                    EntityType.Builder.of(GoldExperienceBetaEntity::new, MobCategory.MISC)
                            .sized(0.75f, 2.05f)
                            .clientTrackingRange(14)
                            .build(Roundabout.MOD_ID + ":gold_experience_beta")
            );
    public static final EntityType<GoldExperienceRequiemDeimosEntity> GOLD_EXPERIENCE_REQUIEM_DEIMOS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("gold_experience_requiem_deimos"),
                    EntityType.Builder.of(GoldExperienceRequiemDeimosEntity::new, MobCategory.MISC).
                            sized(0.75f, 2.05f).clientTrackingRange(14).build(Roundabout.MOD_ID+":gold_experience_requiem_deimos")
            );
    public static final EntityType<GEBrambleEntity> GE_BRAMBLE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ge_bramble"),
                    EntityType.Builder.<GEBrambleEntity>of(GEBrambleEntity::new, MobCategory.MISC).
                            sized(0.8f, 1.8f).clientTrackingRange(16).build(Roundabout.MOD_ID + ":ge_bramble")
            );
    public static final EntityType<GEThornEntity> GE_THORN =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ge_thorn"),
                    EntityType.Builder.<GEThornEntity>of(GEThornEntity::new, MobCategory.MISC).
                            sized(1f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID + ":ge_thorn")
            );
    public static final EntityType<GEBatEntity> GE_BAT = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_bat"),
            EntityType.Builder.of(GEBatEntity::new, MobCategory.AMBIENT)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_bat")
    );
    public static final EntityType<GEFrogEntity> GE_FROG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_frog"),
            EntityType.Builder.of(GEFrogEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_frog")
    );
    public static final EntityType<GEBeeEntity> GE_BEE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_bee"),
            EntityType.Builder.of(GEBeeEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_bee")
    );
    public static final EntityType<GEFishEntity> GE_FISH = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_fish"),
            EntityType.Builder.of(GEFishEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_fish")
    );
    public static final EntityType<GEFoxEntity> GE_FOX = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_fox"),
            EntityType.Builder.of(GEFoxEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_fox")
    );
    public static final EntityType<GESnakeEntity> GE_SNAKE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_snake"),
            EntityType.Builder.of(GESnakeEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.4f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_snake")
    );
    public static final EntityType<GEPiranhaEntity> GE_PIRANHA = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_piranha"),
            EntityType.Builder.of(GEPiranhaEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.5f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_piranha")
    );
    public static final EntityType<GEButterflyEntity> GE_BUTTERFLY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(Roundabout.MOD_ID, "ge_butterfly"),
            EntityType.Builder.of(GEButterflyEntity::new, MobCategory.AMBIENT)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(5)
                    .build(Roundabout.MOD_ID + ":ge_butterfly")
    );
        public static final EntityType<SilverChariotEntity> SILVER_CHARIOT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("silver_chariot"),
                        EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).
                                sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":silver_chariot")
                );
    public static final EntityType<SilverChariotEntity> SILVER_CHARIOT_PHARAOH =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("silver_chariot_pharaoh"),
                    EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).
                            sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":silver_chariot_pharaoh")
            );
    public static final EntityType<SilverChariotEntity> SILVER_CHARIOT_ANUBIS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("silver_chariot_anubis"),
                    EntityType.Builder.of(SilverChariotEntity::new, MobCategory.MISC).
                            sized(SilverChariotEntity.eWidth, SilverChariotEntity.eHeight).clientTrackingRange(14).build(Roundabout.MOD_ID+":silver_chariot_anubis")
            );
        public static final EntityType<SilverChariotSwordProjectile> SILVER_CHARIOT_SWORD_PROJECTILE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        Roundabout.location("silver_chariot_sword_projectile"),
                        EntityType.Builder.<SilverChariotSwordProjectile>of(SilverChariotSwordProjectile::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":silver_chariot_sword_projectile")
                );
    public static final EntityType<SilverChariotRapierPlatformEntity> SILVER_CHARIOT_RAPIER_PLATFORM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("silver_chariot_rapier_platform"),
                    EntityType.Builder.<SilverChariotRapierPlatformEntity>of(SilverChariotRapierPlatformEntity::new, MobCategory.MISC).
                            sized(2.0f, 0.2f).clientTrackingRange(16).build(Roundabout.MOD_ID+":silver_chariot_rapier_platform")
            );
    public static final EntityType<SilverChariotMountEntity> SC_MOUNT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "sc_mount"),
                    EntityType.Builder.<SilverChariotMountEntity>of(SilverChariotMountEntity::new, MobCategory.MISC).
                            sized((float) SilverChariotMountEntity.eWidth, (float) SilverChariotMountEntity.eHeight).clientTrackingRange(10).build(Roundabout.MOD_ID+":sc_mount")
            );
        public static final EntityType<HarpoonEntity> THROWN_HARPOON =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "harpoon"),
                        EntityType.Builder.<HarpoonEntity>of(HarpoonEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":harpoon")
                );
        public static final EntityType<BladedBowlerHatEntity> BLADED_BOWLER_HAT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "bladed_bowler_hat"),
                        EntityType.Builder.<BladedBowlerHatEntity>of(BladedBowlerHatEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":bladed_bowler_hat")
                );
    public static final EntityType<SteelBallEntity> STEEL_BALL_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "steel_ball_projectile"),
                    EntityType.Builder.<SteelBallEntity>of(SteelBallEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":steel_ball_projectile")
            );
    public static final EntityType<WreckingBallEntity> WRECKING_BALL_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "wrecking_ball_projectile"),
                    EntityType.Builder.<WreckingBallEntity>of(WreckingBallEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":wrecking_ball_projectile")
            );
    public static final EntityType<WreckingBallSatelliteEntity> WRECKING_BALL_SATELLITE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "wrecking_ball_satellite"),
                    EntityType.Builder.<WreckingBallSatelliteEntity>of(WreckingBallSatelliteEntity::new, MobCategory.MISC).
                            sized(0.3f, 0.3f).clientTrackingRange(16).build(Roundabout.MOD_ID+":wrecking_ball_satellite")
            );
    public static final EntityType<SpinThrownItemEntity> SPIN_THROWN_ITEM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "spin_thrown_item"),
                    EntityType.Builder.<SpinThrownItemEntity>of(SpinThrownItemEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":spin_thrown_item")
            );
    public static final EntityType<CarvedBallEntity> CARVED_BALL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "carved_ball"),
                    EntityType.Builder.<CarvedBallEntity>of(CarvedBallEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":carved_ball")
            );
    public static final EntityType<AirLensEntity> AIR_LENS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "air_lens_entity"),
                    EntityType.Builder.<AirLensEntity>of(AirLensEntity::new, MobCategory.MISC).
                            sized(5f, 5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":air_lens_entity")
            );
    public static final EntityType<SpinDashVibrationEntity> SPIN_DASH_VIBRATION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "spin_dash_vibration"),
                    EntityType.Builder.<SpinDashVibrationEntity>of(SpinDashVibrationEntity::new, MobCategory.MISC).
                            sized(0.75f, 0.25f).clientTrackingRange(16).build(Roundabout.MOD_ID+":spin_dash_vibration")
            );
    public static final EntityType<BallBreakerEntity> BALL_BREAKER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    Roundabout.location("ball_breaker"),
                    EntityType.Builder.of(BallBreakerEntity::new, MobCategory.MISC).
                            sized(0.75f, 1.2f).clientTrackingRange(16).build(Roundabout.MOD_ID+":ball_breaker")
            );
        public static final EntityType<RoundaboutBulletEntity> ROUNDABOUT_BULLET_ENTITY =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "roundabout_bullet_entity"),
                        EntityType.Builder.<RoundaboutBulletEntity>of(RoundaboutBulletEntity::new, MobCategory.MISC).
                                sized(0.25f, 0.25f).clientTrackingRange(16).build(Roundabout.MOD_ID+":roundabout_bullet_entity")
                );
        public static final EntityType<BCBulletEntity> BAD_COMPANY_BULLET_ENTITY =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "bad_company_bullet_entity"),
                        EntityType.Builder.<BCBulletEntity>of(BCBulletEntity::new, MobCategory.MISC).
                                sized(0.25f, 0.25f).clientTrackingRange(16).build(Roundabout.MOD_ID+":bad_company_bullet_entity")
                );
    public static final EntityType<BCMissileEntity> BAD_COMPANY_TANK_MISSEL_ENTITY =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bad_company_tank_missel"),
                    EntityType.Builder.<BCMissileEntity>of(BCMissileEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":bad_company_tank_missel")
            );

        public static final EntityType<KnifeEntity> THROWN_KNIFE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "knife"),
                        EntityType.Builder.<KnifeEntity>of(KnifeEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(16).build(Roundabout.MOD_ID+":knife")
                );
    public static final EntityType<PHCapsuleEntity> PH_CAPSULE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ph_capsule"),
                    EntityType.Builder.<PHCapsuleEntity>of(PHCapsuleEntity::new, MobCategory.MISC).
                            sized(PHCapsuleEntity.eWidth, PHCapsuleEntity.eHeight).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":ph_capsule")
            );
    public static final EntityType<CTRbarrierEntity> CTR_BARRIER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ctr_barrier"),
                    EntityType.Builder.<CTRbarrierEntity>of(CTRbarrierEntity::new, MobCategory.MISC).
                            sized(4f, 10f).
                            clientTrackingRange(15).build(Roundabout.MOD_ID+":ctrbarrier")
            );
    public static final EntityType<BlockWallEntity> BLOCK_WALL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "block_wall_entity"),
                    EntityType.Builder.<BlockWallEntity>of(BlockWallEntity::new, MobCategory.MISC).
                            sized(BlockWallEntity.dimensions, BlockWallEntity.dimensions)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":block_wall_entity")
            );
    public static final EntityType<BalloonedBlockEntity> BALLOON_BLOCK =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "balloon_block_entity"),
                    EntityType.Builder.<BalloonedBlockEntity>of(BalloonedBlockEntity::new, MobCategory.MISC).
                            sized(BalloonedBlockEntity.dimensions, BalloonedBlockEntity.dimensions)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":balloon_block_entity")
            );
    public static final EntityType<ParallelChestEntity> PARALLEL_CHEST =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "parallel_chest"),
                    EntityType.Builder.<ParallelChestEntity>of(ParallelChestEntity::new, MobCategory.MISC).
                            sized(ParallelChestEntity.dimensions, ParallelChestEntity.dimensions)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":parallel_chest")
            );
    public static final EntityType<BlockD4CEntity> D4C_BLOCK =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "block_d4c_entity"),
                    EntityType.Builder.<BlockD4CEntity>of(BlockD4CEntity::new, MobCategory.MISC).
                            sized(BlockD4CEntity.dimensions, BlockD4CEntity.dimensions)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":block_d4c_entity")
            );

    public static final EntityType<FallingBannerEntity> FALLING_BANNER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "falling_banner"),
                    EntityType.Builder.<FallingBannerEntity>of(FallingBannerEntity::new, MobCategory.MISC).
                            sized(FallingBannerEntity.xwidth, FallingBannerEntity.xheight).clientTrackingRange(10).build(Roundabout.MOD_ID+":falling_banner")
            );
    public static final EntityType<StepRuleEntity> STEP_RULE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "step_rule"),
                    EntityType.Builder.<StepRuleEntity>of(StepRuleEntity::new, MobCategory.MISC).
                            sized(StepRuleEntity.dimensions, StepRuleEntity.dimensions)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":step_rule")
            );
    public static final EntityType<StrayCatEntity> STRAY_CAT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "stray_cat_entity"),
                    EntityType.Builder.<StrayCatEntity>of(StrayCatEntity::new, MobCategory.MISC).
                            sized(StrayCatEntity.hitBoxWidth, 0.7f)
                            .updateInterval(1).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":stray_cat_entity")
            );
        public static final EntityType<RattDartEntity> RATT_DART =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "ratt_dart"),
                        EntityType.Builder.<RattDartEntity>of(RattDartEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":ratt_dart")
                );


    public static final EntityType<PoisonLlamaSpit> POISON_LLAMA_SPIT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "poison_llama_spit"),
                    EntityType.Builder.<PoisonLlamaSpit>of(PoisonLlamaSpit::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(4).updateInterval(10).build(Roundabout.MOD_ID+":poison_llama_spit")
            );
        public static final EntityType<MatchEntity> THROWN_MATCH =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "match"),
                        EntityType.Builder.<MatchEntity>of(MatchEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":match")
                );
        public static final EntityType<ThrownWaterBottleEntity> THROWN_WATER_BOTTLE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "water_bottle"),
                        EntityType.Builder.<ThrownWaterBottleEntity>of(ThrownWaterBottleEntity::new, MobCategory.MISC).
                                sized(0.5f, 0.5f).clientTrackingRange(12).build(Roundabout.MOD_ID+":water_bottle")
                );
        public static final EntityType<GasolineCanEntity> GASOLINE_CAN =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "gasoline_can"),
                        EntityType.Builder.<GasolineCanEntity>of(GasolineCanEntity::new, MobCategory.MISC).
                                sized(0.8f, 0.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":gasoline_can")
                );
        public static final EntityType<TotemOfDoomEntity> TOTEM_OF_DOOM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "totem_of_doom"),
                    EntityType.Builder.<TotemOfDoomEntity>of(TotemOfDoomEntity::new, MobCategory.MISC).
                            sized(0.25f, 0.25f).clientTrackingRange(8).build(Roundabout.MOD_ID+":totem_of_doom")
            );
        public static final EntityType<CrossfireHurricaneEntity> CROSSFIRE_HURRICANE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "crossfire_hurricane"),
                        EntityType.Builder.<CrossfireHurricaneEntity>of(CrossfireHurricaneEntity::new, MobCategory.MISC).
                                sized(1.5f, 1.5f).clientTrackingRange(15).build(Roundabout.MOD_ID+":crossfire_hurricane")
                );
        public static final EntityType<LifeTrackerEntity> LIFE_TRACKER =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "life_tracker"),
                        EntityType.Builder.<LifeTrackerEntity>of(LifeTrackerEntity::new, MobCategory.MISC).
                                sized(1, 1).clientTrackingRange(15).build(Roundabout.MOD_ID+":life_tracker")
                );
        public static final EntityType<StandFireballEntity> STAND_FIREBALL =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "stand_fireball"),
                        EntityType.Builder.<StandFireballEntity>of(StandFireballEntity::new, MobCategory.MISC).
                                sized(0.9F, 0.9F).clientTrackingRange(15).build(Roundabout.MOD_ID+":stand_fireball")
                );
    public static final EntityType<PWMeteorEntity> PW_METEOR =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "pw_meteor"),
                    EntityType.Builder.<PWMeteorEntity>of(PWMeteorEntity::new, MobCategory.MISC).
                            sized(0.9F, 0.9F).clientTrackingRange(20).build(Roundabout.MOD_ID+":pw_meteor")
            );
    public static final EntityType<PWBigMeteorEntity> PW_BIG_METEOR =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "pw_big_meteor"),
                    EntityType.Builder.<PWBigMeteorEntity>of(PWBigMeteorEntity::new, MobCategory.MISC).
                            sized(3.0F, 3.0F).clientTrackingRange(20).build(Roundabout.MOD_ID+":pw_big_meteor")
            );
    public static final EntityType<PWStarEntity> PW_STAR =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "pw_star"),
                    EntityType.Builder.<PWStarEntity>of(PWStarEntity::new, MobCategory.MISC).
                            sized(0.9F, 0.9F).clientTrackingRange(20).build(Roundabout.MOD_ID+":pw_star")
            );
    public static final EntityType<PWBigStarEntity> PW_BIG_STAR =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "pw_big_star"),
                    EntityType.Builder.<PWBigStarEntity>of(PWBigStarEntity::new, MobCategory.MISC).
                            sized(3F, 3F).clientTrackingRange(20).build(Roundabout.MOD_ID+":pw_big_star")
            );
    public static final EntityType<VirusSpitEntity> VIRUS_SPIT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "virus_spit"),
                    EntityType.Builder.<VirusSpitEntity>of(VirusSpitEntity::new, MobCategory.MISC).
                            sized(15.0F, 15.0F).clientTrackingRange(15).build(Roundabout.MOD_ID+":virus_spit")
            );

    public static final EntityType<EvilAuraProjectile> EVIL_AURA_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "evil_aura_projectile"),
                    EntityType.Builder.<EvilAuraProjectile>of(EvilAuraProjectile::new, MobCategory.MISC).
                            sized(1F, 1F).clientTrackingRange(15).build(Roundabout.MOD_ID+":evil_aura_projectile")
            );
    public static final EntityType<RipperEyesProjectile> RIPPER_EYES_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ripper_eyes"),
                    EntityType.Builder.<RipperEyesProjectile>of(RipperEyesProjectile::new, MobCategory.MISC).
                            sized(1F, 1F).clientTrackingRange(15).build(Roundabout.MOD_ID+":ripper_eyes")
            );
    public static final EntityType<UltravioletProjectile> ULTRAVIOLET_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "uv"),
                    EntityType.Builder.<UltravioletProjectile>of(UltravioletProjectile::new, MobCategory.MISC).
                            sized(1.4F, 1.4F).clientTrackingRange(15).build(Roundabout.MOD_ID+":uv")
            );
    public static final EntityType<ColdBlastProjectile> COLD_BLAST_PROJECTILE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "cold_blast"),
                    EntityType.Builder.<ColdBlastProjectile>of(ColdBlastProjectile::new, MobCategory.MISC).
                            sized(1F, 1F).clientTrackingRange(15).build(Roundabout.MOD_ID+":cold_blast")
            );
    public static final EntityType<IceTwisterEntity> COLD_TWISTER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "cold_twister"),
                    EntityType.Builder.<IceTwisterEntity>of(IceTwisterEntity::new, MobCategory.MISC).
                            sized(IceTwisterEntity.height, IceTwisterEntity.width).clientTrackingRange(15).
                            build(Roundabout.MOD_ID+":cold_twister")
            );
    public static final EntityType<GentlyWeepsEntity> GENTLY_WEEPS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "gently_weeps"),
                    EntityType.Builder.<GentlyWeepsEntity>of(GentlyWeepsEntity::new, MobCategory.MISC).
                            sized(GentlyWeepsEntity.height, GentlyWeepsEntity.width).clientTrackingRange(15).
                            build(Roundabout.MOD_ID+":gently_weeps")
            );
        public static final EntityType<GasolineSplatterEntity> GASOLINE_SPLATTER =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "gasoline_splatter"),
                        EntityType.Builder.<GasolineSplatterEntity>of(GasolineSplatterEntity::new, MobCategory.MISC).
                                sized(0.8f, 0.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":gasoline_splatter")
                );
    public static final EntityType<BloodSplatterEntity> BLOOD_SPLATTER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "blood_splatter"),
                    EntityType.Builder.<BloodSplatterEntity>of(BloodSplatterEntity::new, MobCategory.MISC).
                            sized(0.8f, 0.8f).clientTrackingRange(10).build(Roundabout.MOD_ID+":blood_splatter")
            );
    public static final EntityType<BananaPeelEntity> BANANA_PEEL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "banana_peel"),
                    EntityType.Builder.<BananaPeelEntity>of(BananaPeelEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":banana_peel")
            );
    public static final EntityType<StandArrowEntity> STAND_ARROW =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "stand_arrow"),
                    EntityType.Builder.<StandArrowEntity>of(StandArrowEntity::new, MobCategory.MISC).
                            sized(0.7f, 0.7f).clientTrackingRange(6).build(Roundabout.MOD_ID+":stand_arrow")
            );
    public static final EntityType<BombPlantedArrow> BOMB_PLANTED_ARROW =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_arrow"),
                        EntityType.Builder.<BombPlantedArrow>of(BombPlantedArrow::new, MobCategory.MISC).
                                sized(0.7f, 0.7f).clientTrackingRange(6).build(Roundabout.MOD_ID+":bomb_planted_arrow")
                );
    public static final EntityType<BombPlantedEnderpearl> BOMB_PLANTED_ENDERPEARL =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_enderpearl"),
                        EntityType.Builder.<BombPlantedEnderpearl>of(BombPlantedEnderpearl::new, MobCategory.MISC).
                                sized(0.7f, 0.7f).clientTrackingRange(6).build(Roundabout.MOD_ID+":bomb_planted_enderpearl")
                );
    public static final EntityType<BombPlantedSpectralArrow> BOMB_PLANTED_SPECTRAL_ARROW =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "bomb_planted_spectral_arrow"),
                        EntityType.Builder.<BombPlantedSpectralArrow>of(BombPlantedSpectralArrow::new, MobCategory.MISC).
                                sized(0.7f, 0.7f).clientTrackingRange(6).build(Roundabout.MOD_ID+":bomb_planted_spectral_arrow")
                );
    public static final EntityType<IronBallEntity> IRON_BALL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "iron_ball"),
                    EntityType.Builder.<IronBallEntity>of(IronBallEntity::new, MobCategory.MISC).
                            sized(0.9f, 0.9f).clientTrackingRange(6).build(Roundabout.MOD_ID+":iron_ball")
            );
        public static final EntityType<ThrownObjectEntity> THROWN_OBJECT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "thrown_object"),
                        EntityType.Builder.<ThrownObjectEntity>of(ThrownObjectEntity::new, MobCategory.MISC).
                                sized(1f, 1f).clientTrackingRange(10).build(Roundabout.MOD_ID+":thrown_object")
                );
        public static final EntityType<ReturningObjectEntity> RETURNING_OBJECT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "returning_object"),
                    EntityType.Builder.<ReturningObjectEntity>of(ReturningObjectEntity::new, MobCategory.MISC).
                            sized(1f, 1f).clientTrackingRange(10).build(Roundabout.MOD_ID+":returning_object")
            );
        public static final EntityType<ThrownAnubisEntity> THROWN_ANUBIS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "thrown_anubis"),
                    EntityType.Builder.<ThrownAnubisEntity>of(ThrownAnubisEntity::new, MobCategory.MISC).
                            sized(1f, 1f).clientTrackingRange(10).build(Roundabout.MOD_ID+":thrown_anubis")
            );
        public static final EntityType<ConcealedFlameObjectEntity> CONCEALED_FLAME_OBJECT =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "concealed_flame_object"),
                        EntityType.Builder.<ConcealedFlameObjectEntity>of(ConcealedFlameObjectEntity::new, MobCategory.MISC).
                                sized(1f, 1f).clientTrackingRange(10).build(Roundabout.MOD_ID+":concealed_flame_object")
                );
        public static final EntityType<CinderellaVisageDisplayEntity> CINDERELLA_VISAGE_DISPLAY =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "visage_display"),
                        EntityType.Builder.<CinderellaVisageDisplayEntity>of(CinderellaVisageDisplayEntity::new, MobCategory.MISC).
                                sized(1f, 1f).clientTrackingRange(10).build(Roundabout.MOD_ID+":visage_display")
                );
    public static final EntityType<AnubisPossessorEntity> ANUBIS_POSSESSOR =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "anubis_possessor"),
                    EntityType.Builder.<AnubisPossessorEntity>of(AnubisPossessorEntity::new, MobCategory.MISC).
                            sized(0.6f, 2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":anubis_possessor")
            );
    public static final EntityType<CommandDiscPossession> COMMAND_DISC_POSSESSION =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "command_disc_possession"),
                    EntityType.Builder.<CommandDiscPossession>of(CommandDiscPossession::new, MobCategory.MISC).
                            sized(0.6f, 2f).clientTrackingRange(10).noSave().build(Roundabout.MOD_ID+":command_disc_possession")
            );
    public static final EntityType<AnubisSlipstreamEntity> ANUBIS_SLIPSTREAM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "anubis_slipstream"),
                    EntityType.Builder.<AnubisSlipstreamEntity>of(AnubisSlipstreamEntity::new, MobCategory.MISC).
                            sized(0.1F, 0.1F).clientTrackingRange(10).build(Roundabout.MOD_ID+":anubis_slipstream")
            );
    public static final EntityType<TuskNailEntity> TUSK_NAIL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_nail"),
                    EntityType.Builder.<TuskNailEntity>of(TuskNailEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(10).build(Roundabout.MOD_ID+":tusk_nail")
            );
    public static final EntityType<TuskHoleEntity> TUSK_HOLE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "tusk_hole"),
                    EntityType.Builder.<TuskHoleEntity>of(TuskHoleEntity::new, MobCategory.MISC).
                            sized(0.2f, 0.2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":tusk_hole")
            );
        public static final EntityType<GroundHurricaneEntity> GROUND_HURRICANE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "ground_hurricane"),
                        EntityType.Builder.<GroundHurricaneEntity>of(GroundHurricaneEntity::new, MobCategory.MISC).
                                sized(0.2f, 0.2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":ground_hurricane")
                );
        public static final EntityType<GroundBubbleEntity> GROUND_BUBBLE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "ground_bubble"),
                        EntityType.Builder.<GroundBubbleEntity>of(GroundBubbleEntity::new, MobCategory.MISC).
                                sized(0.2f, 0.2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":ground_bubble")
                );
        public static final EntityType<SoftAndWetPlunderBubbleEntity> PLUNDER_BUBBLE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "plunder_bubble"),
                        EntityType.Builder.<SoftAndWetPlunderBubbleEntity>of(SoftAndWetPlunderBubbleEntity::new, MobCategory.MISC).
                                sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":plunder_bubble")
                );
        public static final EntityType<SoftAndWetExplosiveBubbleEntity> EXPLOSIVE_BUBBLE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "explosive_bubble"),
                        EntityType.Builder.<SoftAndWetExplosiveBubbleEntity>of(SoftAndWetExplosiveBubbleEntity::new, MobCategory.MISC).
                                sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":explosive_bubble")
                );
        public static final EntityType<SoftAndWetItemLaunchingBubbleEntity> ITEM_LAUNCHING_BUBBLE_ENTITY =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "item_launching_bubble"),
                        EntityType.Builder.<SoftAndWetItemLaunchingBubbleEntity>of(SoftAndWetItemLaunchingBubbleEntity::new, MobCategory.MISC).
                                sized(SoftAndWetBubbleEntity.eWidth, SoftAndWetBubbleEntity.eHeight).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":item_launching_bubble")
                );
        public static final EntityType<GoBeyondEntity> GO_BEYOND =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "go_beyond"),
                        EntityType.Builder.<GoBeyondEntity>of(GoBeyondEntity::new, MobCategory.MISC).
                                sized(GoBeyondEntity.eWidth, GoBeyondEntity.eHeight).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":go_beyond")
                );
        public static final EntityType<EncasementBubbleEntity> ENCASEMENT_BUBBLE =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "encasement_bubble"),
                        EntityType.Builder.<EncasementBubbleEntity>of(EncasementBubbleEntity::new, MobCategory.MISC).
                                sized(EncasementBubbleEntity.eWidth, EncasementBubbleEntity.eHeight).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":encasement_bubble")
                );
    public static final EntityType<StrayCatAirBubble> STRAY_CAT_AIRBUBBLE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "stray_cat_bubble"),
                    EntityType.Builder.<StrayCatAirBubble>of(StrayCatAirBubble::new, MobCategory.MISC).
                            sized(StrayCatAirBubble.eWidth, StrayCatAirBubble.eHeight).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":stray_cat_bubble")
            );
        public static final EntityType<VanGoughPainting> VAN_GOUGH_PAINTING =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "painting_van_gough"),
                        EntityType.Builder.<VanGoughPainting>of(VanGoughPainting::new, MobCategory.MISC).
                                sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":painting_van_gough")
                );
        public static final EntityType<BirthOfVenusPainting> VENUS_PAINTING =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "painting_venus"),
                        EntityType.Builder.<BirthOfVenusPainting>of(BirthOfVenusPainting::new, MobCategory.MISC).
                                sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":painting_venus")
                );
        public static final EntityType<MonaLisaPainting> MONA_LISA_PAINTING =
                Registry.register(
                        BuiltInRegistries.ENTITY_TYPE,
                        new ResourceLocation(Roundabout.MOD_ID, "mona_lisa"),
                        EntityType.Builder.<MonaLisaPainting>of(MonaLisaPainting::new, MobCategory.MISC).
                                sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                                clientTrackingRange(10).build(Roundabout.MOD_ID+":mona_lisa")
                );
    public static final EntityType<ZombieHorsePainting> ZOMBIE_HORSE_PAINTING =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "zombie_horse_painting"),
                    EntityType.Builder.<ZombieHorsePainting>of(ZombieHorsePainting::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":zombie_horse_painting")
            );
    public static final EntityType<SpiralPainting> SPIRAL_PAINTING =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "spiral_painting"),
                    EntityType.Builder.<SpiralPainting>of(SpiralPainting::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":spiral_painting")
            );
    public static final EntityType<SpinMaster> SPIN_MASTER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "spin_master"),
                    EntityType.Builder.<SpinMaster>of(SpinMaster::new, MobCategory.MISC).
                            sized(0.6F, 1.95F).clientTrackingRange(10).build(Roundabout.MOD_ID+":spin_master")
            );
    public static final EntityType<ZombieHorseMural> ZOMBIE_HORSE_MURAL =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "zombie_horse_mural"),
                    EntityType.Builder.<ZombieHorseMural>of(ZombieHorseMural::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).updateInterval(Integer.MAX_VALUE).
                            clientTrackingRange(10).build(Roundabout.MOD_ID+":zombie_horse_mural")
            );
    public static final EntityType<RoadRollerEntity> ROAD_ROLLER_ENTITY =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "road_roller_entity"),
                    EntityType.Builder.<RoadRollerEntity>of(RoadRollerEntity::new, MobCategory.MISC).
                            sized(2f, 2f).clientTrackingRange(10).build(Roundabout.MOD_ID+":road_roller_entity")
            );
    public static final EntityType<SeperatedLegsEntity> SEPERATED_LEGS =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "seperated_legs"),
                    EntityType.Builder.<SeperatedLegsEntity>of(SeperatedLegsEntity::new, MobCategory.MISC).
                            sized(1, 1).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_legs")
            );

    public static final EntityType<SeperatedArmEntity> SEPERATED_ARM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "seperated_arm"),
                    EntityType.Builder.<SeperatedArmEntity>of(SeperatedArmEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_arm")
            );

    public static final EntityType<SeperatedArmSlimEntity> SEPERATED_ARM_SLIM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "seperated_arm_slim"),
                    EntityType.Builder.<SeperatedArmSlimEntity>of(SeperatedArmSlimEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":seperated_arm_slim")
            );

    public static final EntityType<LeftSeperatedArmEntity> LEFT_SEPERATED_ARM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "left_seperated_arm"),
                    EntityType.Builder.<LeftSeperatedArmEntity>of(LeftSeperatedArmEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":left_seperated_arm")
            );

    public static final EntityType<LeftSeperatedArmSlimEntity> LEFT_SEPERATED_ARM_SLIM =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "left_seperated_arm_slim"),
                    EntityType.Builder.<LeftSeperatedArmSlimEntity>of(LeftSeperatedArmSlimEntity::new, MobCategory.MISC).
                            sized(0.5F, 0.5F).clientTrackingRange(15).build(Roundabout.MOD_ID+":left_seperated_arm_slim")
            );


    public static final EntityType<MetallicaKnifeEntity> METALLICA_KNIFE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "metallica_knife"),
                    EntityType.Builder.<MetallicaKnifeEntity>of(MetallicaKnifeEntity::new, MobCategory.MISC).
                            sized(0.5f, 0.5f).clientTrackingRange(10).build(Roundabout.MOD_ID+":metallica_knife")
            );
    public static final EntityType<MoldSporesEntity> MOLD_SPORE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "mold_spore"),
                    EntityType.Builder.of(MoldSporesEntity::new, MobCategory.CREATURE).
                            sized(0.01f, 0.01f).clientTrackingRange(50).build(Roundabout.MOD_ID+":molds_pore")
            );
    public static final EntityType<PurpleSmokeEntity> PURPLE_SMOKE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "purple_smoke"),
                    EntityType.Builder.of(PurpleSmokeEntity::new, MobCategory.CREATURE).
                            sized(0.01f, 0.01f).clientTrackingRange(50).build(Roundabout.MOD_ID+":purple_smoke")
            );
    public static final EntityType<BCSoldier> BAD_COMPANY_SOLDIER =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bad_company_soldier"),
                    EntityType.Builder.of(BCSoldier::new, MobCategory.CREATURE).
                            sized(BCSoldier.width, BCSoldier.height).clientTrackingRange(30).build(Roundabout.MOD_ID+":bad_company_soldier")
            );
    public static final EntityType<BCTank> BAD_COMPANY_TANK =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bad_company_tank"),
                    EntityType.Builder.of(BCTank::new, MobCategory.CREATURE).
                            sized(BCTank.width, BCTank.height).clientTrackingRange(30).build(Roundabout.MOD_ID+":bad_company_tank")
            );
    public static final EntityType<BCPlane> BAD_COMPANY_PLANE =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "bad_company_plane"),
                    EntityType.Builder.of(BCPlane::new, MobCategory.CREATURE).
                            sized(BCPlane.width, BCPlane.height).clientTrackingRange(30).build(Roundabout.MOD_ID+":bad_company_plane")
            );
    public static final EntityType<SheerHeartAttackEntity> SHEER_HEART_ATTACK =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "sheer_heart_attack"),
                    EntityType.Builder.of(SheerHeartAttackEntity::new, MobCategory.CREATURE).
                            sized(SheerHeartAttackEntity.width, SheerHeartAttackEntity.height).clientTrackingRange(15).build(Roundabout.MOD_ID+":sheer_heart_attack")
            );
    public static final EntityType<TrackingCloudEntity> TRACKING_CLOUD = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, Roundabout.location("tracking_cloud"),
            EntityType.Builder.of(TrackingCloudEntity::new, MobCategory.MISC).sized(0.1f, 0.1f).clientTrackingRange(
                    15).build(Roundabout.MOD_ID + ":tracking_cloud"));
    public static final EntityType<GinkgoBoatEntity> GINKGO_BOAT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ginkgo_boat"),
                    EntityType.Builder
                            .<GinkgoBoatEntity>of(
                                    GinkgoBoatEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(1.375F, 0.5625F)
                            .clientTrackingRange(10)
                            .build("ginkgo_boat")
            );

    public static final EntityType<GinkgoChestBoatEntity> GINKGO_CHEST_BOAT =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    new ResourceLocation(Roundabout.MOD_ID, "ginkgo_chest_boat"),
                    EntityType.Builder
                            .<GinkgoChestBoatEntity>of(
                                    GinkgoChestBoatEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(1.375F, 0.5625F)
                            .clientTrackingRange(10)
                            .build("ginkgo_chest_boat")
            );

    public static void register() {
                /*Common Code Bridge*/
                ModEntities.THE_WORLD = THE_WORLD;
                ModEntities.KING_CRIMSON = KING_CRIMSON;
                ModEntities.WHITESNAKE = WHITESNAKE;
                ModEntities.C_MOON = C_MOON;
                ModEntities.C_MOON_INVERTED_BLOCK = C_MOON_INVERTED_BLOCK;
                ModEntities.C_MOON_GRAVITY_GLYPH = C_MOON_GRAVITY_GLYPH;

                ModEntities.HALLUCINATORY_ACID_PROJECTILE = HALLUCINATORY_ACID_PROJECTILE;
                ModEntities.D4C = D4C;
                ModEntities.D4C_OLD = D4C_OLD;
                ModEntities.D4C_OLDER = D4C_OLDER;
                ModEntities.D4C_ULTIMATE = D4C_ULTIMATE;
                ModEntities.D4C_DG13 = D4C_DG13;
                ModEntities.KING_CRIMSON_REAPER = KING_CRIMSON_REAPER;
                ModEntities.THE_WORLD_ULTIMATE = THE_WORLD_ULTIMATE;
                ModEntities.TERRIER_DOG = TERRIER_DOG;
                ModEntities.FALCON = FALCON;
                ModEntities.PLANKTON_COLONY = PLANKTON_COLONY;
                ModEntities.SNAKE = SNAKE;
                ModEntities.PIRANHA = PIRANHA;
                ModEntities.BUTTERFLY = BUTTERFLY;
                ModEntities.ZOMBIEFISH = ZOMBIEFISH;
                ModEntities.ANUBIS_GUARDIAN = ANUBIS_GUARDIAN;
                ModEntities.STAR_PLATINUM = STAR_PLATINUM;
                ModEntities.STAR_PLATINUM_BASEBALL = STAR_PLATINUM_BASEBALL;
                ModEntities.JUSTICE = JUSTICE;
                ModEntities.MAGICIANS_RED = MAGICIANS_RED;
                ModEntities.MAGICIANS_RED_OVA = MAGICIANS_RED_OVA;
                ModEntities.ROAD_ROLLER_ENTITY = ROAD_ROLLER_ENTITY;
                ModEntities.CREAM = CREAM;
                ModEntities.GREEN_DAY = GREEN_DAY;
                ModEntities.GREEN_DAY_BETA = GREEN_DAY_BETA;
                ModEntities.RATT = RATT;
                ModEntities.REDD = REDD;
                ModEntities.CHAIR_RATT = CHAIR_RATT;
                ModEntities.FLESH_PILE = FLESH_PILE;
                ModEntities.PURPLE_HAZE = PURPLE_HAZE;
                ModEntities.SURVIVOR = SURVIVOR;
                ModEntities.SOFT_AND_WET = SOFT_AND_WET;
                ModEntities.SOFT_AND_WET_DROWNED = SOFT_AND_WET_DROWNED;
                ModEntities.SOFT_AND_WET_DEBUT = SOFT_AND_WET_DEBUT;
                ModEntities.SOFT_AND_WET_KING = SOFT_AND_WET_KING;
                ModEntities.SOFT_AND_WET_KILLER_QUEEN = SOFT_AND_WET_KILLER_QUEEN;
                ModEntities.KILLER_QUEEN = KILLER_QUEEN;
                ModEntities.MADE_IN_HEAVEN = MADE_IN_HEAVEN;
                ModEntities.JUMPIN_JACK_FLASH = JUMPIN_JACK_FLASH;
                ModEntities.JJF_PROJECTILE = JJF_PROJECTILE;
                ModEntities.JJF_GUNPOWDER_CLOUD = JJF_GUNPOWDER_CLOUD;
                ModEntities.JJF_SPIT = JJF_SPIT;
                ModEntities.BLOCK_BOMB = BLOCK_BOMB;
                ModEntities.CINDERELLA = CINDERELLA;
                ModEntities.CALIFORNIA_KING_BED = CALIFORNIA_KING_BED;
                ModEntities.OZON_BABY = OZON_BABY;
                ModEntities.PLANET_WAVES = PLANET_WAVES;
                ModEntities.PLANET_WAVES_SPARTA = PLANET_WAVES_SPARTA;
                ModEntities.PLANET_WAVES_COSMIC = PLANET_WAVES_COSMIC;
                ModEntities.PLANET_WAVES_COCONUT = PLANET_WAVES_COCONUT;
                ModEntities.PLANET_WAVES_EXILED = PLANET_WAVES_EXILED;
                ModEntities.TWO_HUNDRED_BALLOONS = TWO_HUNDRED_BALLOONS;
                ModEntities.MANHATTAN_TRANSFER = MANHATTAN_TRANSFER;
                ModEntities.POLLINATION_TRANSFER = POLLINATION_TRANSFER;
                ModEntities.BLAZE_TRANSFER = BLAZE_TRANSFER;
                ModEntities.BLACK_SABBATH = BLACK_SABBATH;
                ModEntities.BEACH_SABBATH = BEACH_SABBATH;
                ModEntities.SANTA_SABBATH = SANTA_SABBATH;
                ModEntities.COWBOY_SABBATH = COWBOY_SABBATH;
                ModEntities.GRABBED_MOB_SOUL = GRABBED_MOB_SOUL;
                ModEntities.GRABBED_PLAYER_SOUL = GRABBED_PLAYER_SOUL;
                ModEntities.GRABBED_PLAYER_SOUL_SLIM = GRABBED_PLAYER_SOUL_SLIM;
                ModEntities.GRABBED_MANDOM = GRABBED_MANDOM;
                ModEntities.GRABBED_HEY_YA = GRABBED_HEY_YA;
                ModEntities.WALKING_HEART = WALKING_HEART;
                ModEntities.PEARL_JAM = PEARL_JAM;
                ModEntities.JUSTICE_PIRATE = JUSTICE_PIRATE;
                ModEntities.DARK_MIRAGE = DARK_MIRAGE;
                ModEntities.KING_NOTHING = KING_NOTHING;
                ModEntities.TUSK_A1 = TUSK_A1;
                ModEntities.TUSK_A2 = TUSK_A2;
                ModEntities.TUSK_A3 = TUSK_A3;
                ModEntities.TUSK_A4 = TUSK_A4;
                ModEntities.ANUBIS = ANUBIS;
                ModEntities.DIVER_DOWN = DIVER_DOWN;
                ModEntities.DIVER_DOWN_BETA = DIVER_DOWN_BETA;
                ModEntities.DIVER_DOWN_WORLD = DIVER_DOWN_WORLD;
                ModEntities.DIVER_DROWNED = DIVER_DROWNED;
                ModEntities.DIVER_KICK = DIVER_KICK;
        ModEntities.GOLD_EXPERIENCE = GOLD_EXPERIENCE;
        ModEntities.GOLD_EXPERIENCE_REQUIEM = GOLD_EXPERIENCE_REQUIEM;
        ModEntities.GOLD_EXPERIENCE_BETA = GOLD_EXPERIENCE_BETA;
        ModEntities.GOLD_EXPERIENCE_REQUIEM_DEIMOS = GOLD_EXPERIENCE_REQUIEM_DEIMOS;
        ModEntities.GE_BRAMBLE = GE_BRAMBLE;
        ModEntities.GE_THORN = GE_THORN;
        ModEntities.GE_BAT = GE_BAT;
        ModEntities.GE_FROG = GE_FROG;
        ModEntities.GE_BEE = GE_BEE;
        ModEntities.GE_FISH = GE_FISH;
        ModEntities.GE_FOX = GE_FOX;
        ModEntities.GE_SNAKE = GE_SNAKE;
        ModEntities.GE_PIRANHA = GE_PIRANHA;
        ModEntities.GE_BUTTERFLY = GE_BUTTERFLY;
                ModEntities.SILVER_CHARIOT = SILVER_CHARIOT;
                ModEntities.SILVER_CHARIOT_PHARAOH = SILVER_CHARIOT_PHARAOH;
                ModEntities.SILVER_CHARIOT_ANUBIS = SILVER_CHARIOT_ANUBIS;
                ModEntities.THROWN_HARPOON = THROWN_HARPOON;
                ModEntities.BLADED_BOWLER_HAT = BLADED_BOWLER_HAT;
        ModEntities.STEEL_BALL_PROJECTILE = STEEL_BALL_PROJECTILE;
        ModEntities.WRECKING_BALL_PROJECTILE = WRECKING_BALL_PROJECTILE;
        ModEntities.WRECKING_BALL_SATELLITE = WRECKING_BALL_SATELLITE;
        ModEntities.SPIN_THROWN_ITEM = SPIN_THROWN_ITEM;
        ModEntities.CARVED_BALL = CARVED_BALL;
        ModEntities.AIR_LENS = AIR_LENS;
        ModEntities.SPIN_DASH_VIBRATION = SPIN_DASH_VIBRATION;
        ModEntities.BALL_BREAKER = BALL_BREAKER;
                ModEntities.ROUNDABOUT_BULLET_ENTITY = ROUNDABOUT_BULLET_ENTITY;
                ModEntities.BAD_COMPANY_BULLET_ENTITY = BAD_COMPANY_BULLET_ENTITY;
                ModEntities.BAD_COMPANY_TANK_MISSEL_ENTITY = BAD_COMPANY_TANK_MISSEL_ENTITY;
                ModEntities.THROWN_KNIFE = THROWN_KNIFE;
                ModEntities.PH_CAPSULE = PH_CAPSULE;
                ModEntities.CTR_BARRIER = CTR_BARRIER;
                ModEntities.BONE_PROJECTILE = BONE_PROJECTILE;
                ModEntities.BLOCK_WALL = BLOCK_WALL;
                ModEntities.BALLOON_BLOCK = BALLOON_BLOCK;
                ModEntities.PARALLEL_CHEST = PARALLEL_CHEST;
                ModEntities.D4C_BLOCK = D4C_BLOCK;
                ModEntities.STEP_RULE = STEP_RULE;
                ModEntities.STRAY_CAT = STRAY_CAT;
                ModEntities.RATT_DART = RATT_DART;
                ModEntities.POISON_LLAMA_SPIT = POISON_LLAMA_SPIT;
                ModEntities.THROWN_MATCH = THROWN_MATCH;
                ModEntities.THROWN_WATER_BOTTLE = THROWN_WATER_BOTTLE;
                ModEntities.CROSSFIRE_HURRICANE = CROSSFIRE_HURRICANE;
                ModEntities.LIFE_TRACKER = LIFE_TRACKER;
                ModEntities.SEPERATED_LEGS = SEPERATED_LEGS;
                ModEntities.SEPERATED_ARM = SEPERATED_ARM;
                ModEntities.SEPERATED_ARM_SLIM = SEPERATED_ARM_SLIM;
                ModEntities.LEFT_SEPERATED_ARM = LEFT_SEPERATED_ARM;
                ModEntities.LEFT_SEPERATED_ARM_SLIM = LEFT_SEPERATED_ARM_SLIM;
                ModEntities.MOLD_SPORES = MOLD_SPORE;
                ModEntities.PURPLE_SMOKE = PURPLE_SMOKE;
                ModEntities.STAND_FIREBALL = STAND_FIREBALL;
                ModEntities.EVIL_AURA_PROJECTILE = EVIL_AURA_PROJECTILE;
                ModEntities.RIPPER_EYES_PROJECTILE = RIPPER_EYES_PROJECTILE;
                ModEntities.ULTRAVIOLET_PROJECTILE = ULTRAVIOLET_PROJECTILE;
                ModEntities.COLD_BLAST_PROJECTILE = COLD_BLAST_PROJECTILE;
                ModEntities.GASOLINE_CAN = GASOLINE_CAN;
                ModEntities.TOTEM_OF_DOOM = TOTEM_OF_DOOM;
                ModEntities.GASOLINE_SPLATTER = GASOLINE_SPLATTER;
                ModEntities.BLOOD_SPLATTER = BLOOD_SPLATTER;
                ModEntities.BANANA_PEEL = BANANA_PEEL;
                ModEntities.STAND_ARROW = STAND_ARROW;
                ModEntities.BOMB_PLANTED_ARROW = BOMB_PLANTED_ARROW;
                ModEntities.BOMB_PLANTED_SPECTRAL_ARROW = BOMB_PLANTED_SPECTRAL_ARROW;
                ModEntities.BOMB_PLANTED_ENDERPEARL = BOMB_PLANTED_ENDERPEARL;
                ModEntities.IRON_BALL = IRON_BALL;
                ModEntities.PW_METEOR = PW_METEOR;
                ModEntities.PW_BIG_METEOR = PW_BIG_METEOR;
                ModEntities.PW_STAR = PW_STAR;
                ModEntities.PW_BIG_STAR = PW_BIG_STAR;
                ModEntities.COLD_TWISTER = COLD_TWISTER;
                ModEntities.GENTLY_WEEPS = GENTLY_WEEPS;

                ModEntities.THROWN_OBJECT = THROWN_OBJECT;
                ModEntities.RETURNING_OBJECT = RETURNING_OBJECT;
                ModEntities.THROWN_ANUBIS = THROWN_ANUBIS;
                ModEntities.CONCEALED_FLAME_OBJECT = CONCEALED_FLAME_OBJECT;
                ModEntities.GROUND_HURRICANE = GROUND_HURRICANE;
                ModEntities.GROUND_BUBBLE = GROUND_BUBBLE;
                ModEntities.PLUNDER_BUBBLE = PLUNDER_BUBBLE;
                ModEntities.EXPLOSIVE_BUBBLE = EXPLOSIVE_BUBBLE;
                ModEntities.ITEM_LAUNCHING_BUBBLE_ENTITY = ITEM_LAUNCHING_BUBBLE_ENTITY;
                ModEntities.GO_BEYOND = GO_BEYOND;
                ModEntities.ENCASEMENT_BUBBLE = ENCASEMENT_BUBBLE;
                ModEntities.STRAY_CAT_AIRBUBBLE = STRAY_CAT_AIRBUBBLE;
                ModEntities.CINDERELLA_VISAGE_DISPLAY = CINDERELLA_VISAGE_DISPLAY;
                ModEntities.ANUBIS_POSSESSOR = ANUBIS_POSSESSOR;
                ModEntities.COMMAND_DISC_POSSESSION = COMMAND_DISC_POSSESSION;
                ModEntities.ANUBIS_SLIPSTREAM = ANUBIS_SLIPSTREAM;
                ModEntities.TUSK_NAIL = TUSK_NAIL;
                ModEntities.TUSK_HOLE = TUSK_HOLE;
                ModEntities.SILVER_CHARIOT_SWORD_PROJECTILE = SILVER_CHARIOT_SWORD_PROJECTILE;
                ModEntities.SILVER_CHARIOT_RAPIER_PLATFORM = SILVER_CHARIOT_RAPIER_PLATFORM;
                ModEntities.SC_MOUNT = SC_MOUNT;
                ModEntities.VIRUS_SPIT = VIRUS_SPIT;
                ModEntities.GINKGO_BOAT = GINKGO_BOAT;
                ModEntities.GINKGO_CHEST_BOAT = GINKGO_CHEST_BOAT;

                ModEntities.BAD_COMPANY_SOLDIER = BAD_COMPANY_SOLDIER;
                ModEntities.BAD_COMPANY_TANK = BAD_COMPANY_TANK;
                ModEntities.BAD_COMPANY_PLANE = BAD_COMPANY_PLANE;


                ModEntities.FALLEN_ZOMBIE = FALLEN_ZOMBIE;
                ModEntities.FALLEN_SKELETON = FALLEN_SKELETON;
                ModEntities.FALLEN_SPIDER = FALLEN_SPIDER;
                ModEntities.FALLEN_VILLAGER = FALLEN_VILLAGER;
                ModEntities.FALLEN_CREEPER = FALLEN_CREEPER;
                ModEntities.FALLEN_PHANTOM = FALLEN_PHANTOM;

                ModEntities.VILLAGER_MINION = VILLAGER_MINION;
            ModEntities.OCELOT_MINION = OCELOT_MINION;
            ModEntities.DOG_MINION = DOG_MINION;
            ModEntities.PARROT_MINION = PARROT_MINION;
            ModEntities.CHICKEN_MINION = CHICKEN_MINION;
            ModEntities.AXOLOTL_MINION = AXOLOTL_MINION;

                ModEntities.OVA_ENYA = OVA_ENYA;
                ModEntities.ENYA = ENYA;
                ModEntities.JOTARO = JOTARO;
                ModEntities.KIRA4 = KIRA4;
                ModEntities.PUCCI = PUCCI;
                ModEntities.AVDOL = AVDOL;
                ModEntities.VALENTINE = VALENTINE;
                ModEntities.DIO = DIO;
                ModEntities.PARALLEL_DIEGO = PARALLEL_DIEGO;
                ModEntities.JOSUKE_PART_EIGHT = JOSUKE_PART_EIGHT;
                ModEntities.AYA = AYA;
                ModEntities.AESTHETICIAN = AESTHETICIAN;
                ModEntities.FAKE_ITEM = FAKE_ITEM;
                ModEntities.BOMB_PLANTED_ITEM = BOMB_PLANTED_ITEM;
                ModEntities.ZOMBIE_AESTHETICIAN = ZOMBIE_AESTHETICIAN;
                ModEntities.POCOLOCO = POCOLOCO;
                ModEntities.GUCCIO = GUCCIO;
                ModEntities.RINGO = RINGO;
                ModEntities.HATO = HATO;
                ModEntities.NORISUKE = NORISUKE;
                ModEntities.SHIZUKA = SHIZUKA;
                ModEntities.CHAKA = CHAKA;
                ModEntities.STEVE_NPC = STEVE_NPC;
                ModEntities.ALEX_NPC = ALEX_NPC;
                ModEntities.MODIFIED_NPC = MODIFIED_NPC;
                ModEntities.FOG_CLONE = FOG_CLONE;
        ModEntities.FALLING_BANNER = FALLING_BANNER;
                ModEntities.KING_CRIMSON_CLONE = KING_CRIMSON_CLONE;
                ModEntities.D4C_CLONE = D4C_CLONE;
        ModEntities.LIFE_PUNCH_CLONE = LIFE_PUNCH_CLONE;
                ModEntities.KING_CRIMSON_PROJECTION = KING_CRIMSON_PROJECTION;

                ModEntities.VAN_GOUGH_PAINTING = VAN_GOUGH_PAINTING;
                ModEntities.MONA_LISA_PAINTING = MONA_LISA_PAINTING;
                ModEntities.BIRTH_OF_VENUS_PAINTING = VENUS_PAINTING;
                ModEntities.ZOMBIE_HORSE_PAINTING = ZOMBIE_HORSE_PAINTING;
        ModEntities.SPIRAL_PAINTING = SPIRAL_PAINTING;

                ModEntities.SPIN_MASTER = SPIN_MASTER;

                ModEntities.ZOMBIE_HORSE_MURAL = ZOMBIE_HORSE_MURAL;

                ModEntities.METALLICA_KNIFE = METALLICA_KNIFE;
                ModEntities.SHEER_HEART_ATTACK = SHEER_HEART_ATTACK;
                ModEntities.TRACKING_CLOUD = TRACKING_CLOUD;

        ModEntities.DNA_CREATION_SPAWNER = DNA_CREATION_SPAWNER;

                /*Attributes*/
                FabricDefaultAttributeRegistry.register(TERRIER_DOG, Wolf.createAttributes());
        FabricDefaultAttributeRegistry.register(FALCON, FalconEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PLANKTON_COLONY, PlanktonColonyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SNAKE, Snake.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRANHA, Piranha.createAttributes());
        FabricDefaultAttributeRegistry.register(BUTTERFLY, Butterfly.createAttributes());
                FabricDefaultAttributeRegistry.register(STRAY_CAT, StrayCatEntity.createAttributes());
                FabricDefaultAttributeRegistry.register(ZOMBIEFISH, Zombiefish.createAttributes());
                FabricDefaultAttributeRegistry.register(ANUBIS_GUARDIAN, AnubisGuardian.createAttributes());
                FabricDefaultAttributeRegistry.register(OVA_ENYA, OVAEnyaNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(ENYA, OVAEnyaNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(JOTARO, JotaroNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(KIRA4, KiraPartFourNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(PUCCI, PucciNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(AVDOL, AvdolNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(VALENTINE, ValentineNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(DIO, DIONPC.createAttributes());
                FabricDefaultAttributeRegistry.register(PARALLEL_DIEGO, ParallelDiegoNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(JOSUKE_PART_EIGHT, JosukePartEightNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(AYA, AyaNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(AESTHETICIAN, Aesthetician.createAttributes());
                FabricDefaultAttributeRegistry.register(SPIN_MASTER, SpinMaster.createAttributes());
                FabricDefaultAttributeRegistry.register(RINGO, RingoNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(HATO, HatoNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(NORISUKE, NorisukeNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(SHIZUKA, ShizukaNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(CHAKA, ChakaNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(POCOLOCO, PocolocoNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(GUCCIO, GuccioNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(ZOMBIE_AESTHETICIAN, ZombieAesthetician.createAttributes());
                FabricDefaultAttributeRegistry.register(STEVE_NPC, PlayerSteveNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(ALEX_NPC, PlayerAlexNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(MODIFIED_NPC, PlayerModifiedNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(FOG_CLONE, PlayerAlexNPC.createAttributes());
                FabricDefaultAttributeRegistry.register(KING_CRIMSON_CLONE, KingCrimsonCloneEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(D4C_CLONE, D4CCloneEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(LIFE_PUNCH_CLONE, LifePunchCloneEntity.createAttributes());
                FabricDefaultAttributeRegistry.register(KING_CRIMSON_PROJECTION, KingCrimsonProjectionEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DNA_CREATION_SPAWNER, DNACreationEntity.createAttributes());

                FabricDefaultAttributeRegistry.register(FALLEN_ZOMBIE, FallenZombie.createAttributes());
                FabricDefaultAttributeRegistry.register(FALLEN_SKELETON, FallenSkeleton.createAttributes());
                FabricDefaultAttributeRegistry.register(FALLEN_SPIDER, FallenSpider.createAttributes());
                FabricDefaultAttributeRegistry.register(FALLEN_VILLAGER, FallenVillager.createAttributes());
                FabricDefaultAttributeRegistry.register(FALLEN_CREEPER, FallenCreeper.createAttributes());
                FabricDefaultAttributeRegistry.register(FALLEN_PHANTOM,FallenPhantom.createAttributes());

            FabricDefaultAttributeRegistry.register(VILLAGER_MINION, VillagerMinion.createAttributes());
            FabricDefaultAttributeRegistry.register(AXOLOTL_MINION, AxolotlMinion.createAttributes());
            FabricDefaultAttributeRegistry.register(CHICKEN_MINION, ChickenMinion.createAttributes());
            FabricDefaultAttributeRegistry.register(DOG_MINION, DogMinion.createAttributes());
            FabricDefaultAttributeRegistry.register(OCELOT_MINION, OcelotMinion.createAttributes());
            FabricDefaultAttributeRegistry.register(PARROT_MINION, ParrotMinion.createAttributes());

        FabricDefaultAttributeRegistry.register(GE_BAT, Bat.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_FROG, Frog.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_BEE, Bee.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_FISH, Salmon.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_FOX, Fox.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_SNAKE, Snake.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_PIRANHA, Piranha.createAttributes());
        FabricDefaultAttributeRegistry.register(GE_BUTTERFLY, Butterfly.createAttributes());

                FabricDefaultAttributeRegistry.register(ROAD_ROLLER_ENTITY, RoadRollerEntity.createAttributes().build());

                FabricDefaultAttributeRegistry.register(THE_WORLD, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(KING_CRIMSON, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(WHITESNAKE, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(C_MOON, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(D4C, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(D4C_OLD, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(D4C_OLDER, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(D4C_ULTIMATE, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(D4C_DG13, StandEntity.createStandAttributes());
        FabricDefaultAttributeRegistry.register(KING_CRIMSON_REAPER, StandEntity.createStandAttributes());

                FabricDefaultAttributeRegistry.register(THE_WORLD_ULTIMATE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(STAR_PLATINUM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(STAR_PLATINUM_BASEBALL, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(MAGICIANS_RED, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(MAGICIANS_RED_OVA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(CREAM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GREEN_DAY, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GREEN_DAY_BETA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(RATT, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(REDD, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(CHAIR_RATT, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PURPLE_HAZE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SURVIVOR, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SOFT_AND_WET, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SOFT_AND_WET_DROWNED, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SOFT_AND_WET_DEBUT, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SOFT_AND_WET_KING, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SOFT_AND_WET_KILLER_QUEEN, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(KILLER_QUEEN, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(MADE_IN_HEAVEN, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(JUMPIN_JACK_FLASH, StandEntity.createStandAttributes());
                //FabricDefaultAttributeRegistry.register(JJF_GUNPOWDER_CLOUD, JJFGunpowderCloudEntity);
                //FabricDefaultAttributeRegistry.register(JJF_PROJECTILE, JJFProjectileEntity.create);
                FabricDefaultAttributeRegistry.register(BLOCK_BOMB, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(JUSTICE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(JUSTICE_PIRATE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(DARK_MIRAGE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(KING_NOTHING, KingNothingEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TUSK_A1, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TUSK_A2, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TUSK_A3, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TUSK_A4, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(ANUBIS, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(CINDERELLA, CinderellaEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(CALIFORNIA_KING_BED, CaliforniaKingBedEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(OZON_BABY, OzonBabyEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PEARL_JAM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PLANET_WAVES, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PLANET_WAVES_SPARTA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PLANET_WAVES_COSMIC, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PLANET_WAVES_COCONUT, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PLANET_WAVES_EXILED, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TWO_HUNDRED_BALLOONS, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(MANHATTAN_TRANSFER, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(POLLINATION_TRANSFER, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BLAZE_TRANSFER, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BLACK_SABBATH, BlackSabbathEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BEACH_SABBATH, BlackSabbathEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SANTA_SABBATH, BlackSabbathEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(COWBOY_SABBATH, BlackSabbathEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GRABBED_MOB_SOUL, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GRABBED_PLAYER_SOUL, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GRABBED_PLAYER_SOUL_SLIM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GRABBED_MANDOM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GRABBED_HEY_YA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(WALKING_HEART, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(DIVER_DOWN, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(DIVER_DOWN_BETA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(DIVER_DOWN_WORLD, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(DIVER_DROWNED, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GOLD_EXPERIENCE, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GOLD_EXPERIENCE_REQUIEM, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GOLD_EXPERIENCE_BETA, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(GOLD_EXPERIENCE_REQUIEM_DEIMOS, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BALL_BREAKER, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SILVER_CHARIOT, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SILVER_CHARIOT_PHARAOH, StandEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SILVER_CHARIOT_ANUBIS, StandEntity.createStandAttributes());


                FabricDefaultAttributeRegistry.register(GROUND_HURRICANE, GroundHurricaneEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TUSK_HOLE, TuskHoleEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(ANUBIS_POSSESSOR, AnubisPossessorEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SC_MOUNT, SilverChariotMountEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(COMMAND_DISC_POSSESSION, CommandDiscPossession.createAttributes());
                FabricDefaultAttributeRegistry.register(GROUND_BUBBLE, GroundHurricaneEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(LIFE_TRACKER, LifeTrackerEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SEPERATED_LEGS, SeperatedLegsEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SEPERATED_ARM, SeperatedArmEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(SEPERATED_ARM_SLIM, SeperatedArmEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(LEFT_SEPERATED_ARM, SeperatedArmEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(LEFT_SEPERATED_ARM_SLIM, SeperatedArmEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(MOLD_SPORE, MoldSporesEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(PURPLE_SMOKE, PurpleSmokeEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BAD_COMPANY_SOLDIER, BCSoldier.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BAD_COMPANY_TANK, BCTank.createStandAttributes());
                FabricDefaultAttributeRegistry.register(BAD_COMPANY_PLANE, BCPlane.createStandAttributes());

        FabricDefaultAttributeRegistry.register(CTR_BARRIER, CTRbarrierEntity.createStandAttributes());

        FabricDefaultAttributeRegistry.register(SHEER_HEART_ATTACK, SheerHeartAttackEntity.createStandAttributes());
                FabricDefaultAttributeRegistry.register(TRACKING_CLOUD, TrackingCloudEntity.createStandAttributes());

        /*Spawn Weights and Biomes*/
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.DESERT), MobCategory.CREATURE,
                ModEntities.TERRIER_DOG, 2, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.TAIGA), MobCategory.CREATURE,
                ModEntities.TERRIER_DOG, 1, 1, 3);

        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.DESERT)
                        .or(BiomeSelectors.tag(BiomeTags.IS_BADLANDS))
                        .or(BiomeSelectors.tag(BiomeTags.IS_SAVANNA)),
                MobCategory.CREATURE,
                ModEntities.SNAKE, 2, 1, 1
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_JUNGLE),
                MobCategory.CREATURE,
                ModEntities.SNAKE, 6, 1, 3
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.SNOWY_TAIGA,
                        Biomes.SNOWY_BEACH, Biomes.SNOWY_SLOPES, Biomes.JAGGED_PEAKS,
                        Biomes.FROZEN_PEAKS, Biomes.GROVE, Biomes.FROZEN_OCEAN,
                        Biomes.DEEP_FROZEN_OCEAN, Biomes.FROZEN_RIVER
                ),
                MobCategory.CREATURE,
                ModEntities.SNAKE, 3, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_FOREST)
                        .or(BiomeSelectors.tag(BiomeTags.IS_TAIGA))
                        .or(BiomeSelectors.includeByKey(
                                Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS,
                                Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.MEADOW
                        )),
                MobCategory.CREATURE,
                ModEntities.SNAKE, 2, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_RIVER),
                MobCategory.WATER_CREATURE,
                ModEntities.PIRANHA, 15, 3, 6
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.SUNFLOWER_PLAINS, Biomes.FLOWER_FOREST,
                        Biomes.MEADOW, Biomes.BIRCH_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST,
                        Biomes.FOREST, Biomes.LUSH_CAVES
                ),
                MobCategory.AMBIENT,
                ModEntities.BUTTERFLY, 15, 2, 4
        );

        /*Spawn Placement rules*/
        SpawnPlacements.register(ModEntities.TERRIER_DOG, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TerrierEntity::canSpawn);
        SpawnPlacements.register(ModEntities.SNAKE, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Snake::checkMobSpawnRules);
        SpawnPlacements.register(ModEntities.PIRANHA, SpawnPlacements.Type.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Piranha::checkSurfaceWaterAnimalSpawnRules);
        SpawnPlacements.register(ModEntities.BUTTERFLY, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Butterfly::canSpawn);
    }
}
