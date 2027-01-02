package net.hydra.jojomod.registry;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.Utils.ForgeBrewingRecipes;
import net.hydra.jojomod.access.IFireBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.StreetSignBlock;
import net.hydra.jojomod.block.handBlock.AbstractHandBlock;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.badCompanyTroops.*;
import net.hydra.jojomod.entity.mobs.*;
import net.hydra.jojomod.entity.corpses.*;
import net.hydra.jojomod.entity.npcs.Aesthetician;
import net.hydra.jojomod.entity.npcs.SpinMaster;
import net.hydra.jojomod.entity.npcs.ZombieAesthetician;
import net.hydra.jojomod.entity.pathfinding.AnubisPossessorEntity;
import net.hydra.jojomod.entity.pathfinding.CommandDiscPossession;
import net.hydra.jojomod.entity.pathfinding.GroundBubbleEntity;
import net.hydra.jojomod.entity.pathfinding.GroundHurricaneEntity;
import net.hydra.jojomod.entity.pathfinding.TuskHoleEntity;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.substand.*;
import net.hydra.jojomod.entity.visages.mobs.*;
import net.hydra.jojomod.entity.zombie_minion.*;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.hydra.jojomod.mixin.access.AccessBlockEntityType;
import net.minecraft.world.level.block.Block;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

@Mod.EventBusSubscriber(modid = Roundabout.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeEvents {

    @SubscribeEvent
    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(ForgeEntities.TERRIER_DOG.get(), Wolf.createAttributes().build());
        event.put(ForgeEntities.FALCON.get(), FalconEntity.createAttributes().build());
        event.put(ForgeEntities.PLANKTON_COLONY.get(), PlanktonColonyEntity.createAttributes().build());
        event.put(ForgeEntities.SNAKE.get(), Snake.createAttributes().build());
        event.put(ForgeEntities.PIRANHA.get(), Piranha.createAttributes().build());
        event.put(ForgeEntities.BUTTERFLY.get(), Butterfly.createAttributes().build());
        event.put(ForgeEntities.ZOMBIEFISH.get(), Zombiefish.createAttributes().build());
        event.put(ForgeEntities.STRAY_CAT.get(), StrayCatEntity.createAttributes().build());
        event.put(ForgeEntities.ANUBIS_GUARDIAN.get(), AnubisGuardian.createAttributes().build());
        event.put(ForgeEntities.THE_WORLD.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.THE_WORLD_ULTIMATE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.KING_CRIMSON.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.WHITESNAKE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.D4C.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.D4C_OLD.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.D4C_OLDER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.D4C_ULTIMATE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.D4C_DG13.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.KING_CRIMSON_REAPER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.STAR_PLATINUM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.STAR_PLATINUM_BASEBALL.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.JUSTICE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.JUSTICE_PIRATE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GREEN_DAY.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GREEN_DAY_BETA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.RATT.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.REDD.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.CHAIR_RAT.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PURPLE_HAZE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SOFT_AND_WET.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SOFT_AND_WET_KING.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SOFT_AND_WET_DROWNED.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SOFT_AND_WET_DEBUT.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SOFT_AND_WET_KILLER_QUEEN.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.KILLER_QUEEN.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.MADE_IN_HEAVEN.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.JUMPIN_JACK_FLASH.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.BLOCK_BOMB.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.CINDERELLA.get(), CinderellaEntity.createStandAttributes().build());
        event.put(ForgeEntities.CALIFORNIA_KING_BED.get(), CaliforniaKingBedEntity.createStandAttributes().build());
        event.put(ForgeEntities.OZON_BABY.get(), OzonBabyEntity.createStandAttributes().build());
        event.put(ForgeEntities.PEARL_JAM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PLANET_WAVES.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PLANET_WAVES_SPARTA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PLANET_WAVES_COSMIC.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PLANET_WAVES_COCONUT.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.PLANET_WAVES_EXILED.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.TWO_HUNDRED_BALLOONS.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.MANHATTAN_TRANSFER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.POLLINATION_TRANSFER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.BLAZE_TRANSFER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.BLACK_SABBATH.get(), BlackSabbathEntity.createStandAttributes().build());
        event.put(ForgeEntities.BEACH_SABBATH.get(), BlackSabbathEntity.createStandAttributes().build());
        event.put(ForgeEntities.SANTA_SABBATH.get(), BlackSabbathEntity.createStandAttributes().build());
        event.put(ForgeEntities.COWBOY_SABBATH.get(), BlackSabbathEntity.createStandAttributes().build());
        event.put(ForgeEntities.GRABBED_MOB_SOUL.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GRABBED_PLAYER_SOUL.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GRABBED_PLAYER_SOUL_SLIM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GRABBED_MANDOM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GRABBED_HEY_YA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.WALKING_HEART.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.CREAM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.MAGICIANS_RED.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.MAGICIANS_RED_OVA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SURVIVOR.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.DARK_MIRAGE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.KING_NOTHING.get(), KingNothingEntity.createStandAttributes().build());
        event.put(ForgeEntities.TRACKING_CLOUD.get(), TrackingCloudEntity.createStandAttributes().build());
        event.put(ForgeEntities.TUSK_A1.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.TUSK_A2.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.TUSK_A3.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.TUSK_A4.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.ANUBIS.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.DIVER_DOWN.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.DIVER_DOWN_BETA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.DIVER_DOWN_WORLD.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.DIVER_DROWNED.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GOLD_EXPERIENCE.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GOLD_EXPERIENCE_REQUIEM.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GOLD_EXPERIENCE_BETA.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.GOLD_EXPERIENCE_REQUIEM_DEIMOS.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.BALL_BREAKER.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SILVER_CHARIOT.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SILVER_CHARIOT_ANUBIS.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.SILVER_CHARIOT_PHARAOH.get(), StandEntity.createStandAttributes().build());
        event.put(ForgeEntities.OVA_ENYA.get(), OVAEnyaNPC.createAttributes().build());
        event.put(ForgeEntities.ENYA.get(), OVAEnyaNPC.createAttributes().build());
        event.put(ForgeEntities.JOTARO.get(), JotaroNPC.createAttributes().build());
        event.put(ForgeEntities.KIRA4.get(), KiraPartFourNPC.createAttributes().build());
        event.put(ForgeEntities.PUCCI.get(), PucciNPC.createAttributes().build());
        event.put(ForgeEntities.AVDOL.get(), AvdolNPC.createAttributes().build());
        event.put(ForgeEntities.DIO.get(), DIONPC.createAttributes().build());
        event.put(ForgeEntities.PARALLEL_DIEGO.get(), ParallelDiegoNPC.createAttributes().build());
        event.put(ForgeEntities.JOSUKE_PART_EIGHT.get(), JosukePartEightNPC.createAttributes().build());
        event.put(ForgeEntities.AYA.get(), AyaNPC.createAttributes().build());
        event.put(ForgeEntities.SPIN_MASTER.get(), SpinMaster.createAttributes().build());
        event.put(ForgeEntities.AESTHETICIAN.get(), Aesthetician.createAttributes().build());
        event.put(ForgeEntities.ZOMBIE_AESTHETICIAN.get(), ZombieAesthetician.createAttributes().build());
        event.put(ForgeEntities.RINGO.get(), RingoNPC.createAttributes().build());
        event.put(ForgeEntities.HATO.get(), HatoNPC.createAttributes().build());
        event.put(ForgeEntities.NORISUKE.get(), NorisukeNPC.createAttributes().build());
        event.put(ForgeEntities.SHIZUKA.get(), ShizukaNPC.createAttributes().build());
        event.put(ForgeEntities.CHAKA.get(), ChakaNPC.createAttributes().build());
        event.put(ForgeEntities.POCOLOCO.get(), PocolocoNPC.createAttributes().build());
        event.put(ForgeEntities.GUCCIO.get(), GuccioNPC.createAttributes().build());
        event.put(ForgeEntities.VALENTINE.get(), ValentineNPC.createAttributes().build());
        event.put(ForgeEntities.STEVE_NPC.get(), PlayerSteveNPC.createAttributes().build());
        event.put(ForgeEntities.ALEX_NPC.get(), PlayerAlexNPC.createAttributes().build());
        event.put(ForgeEntities.MODIFIED_NPC.get(), PlayerAlexNPC.createAttributes().build());
        event.put(ForgeEntities.FOG_CLONE.get(), PlayerAlexNPC.createAttributes().build());
        event.put(ForgeEntities.KING_CRIMSON_CLONE.get(), KingCrimsonCloneEntity.createAttributes().build());
        event.put(ForgeEntities.D4C_CLONE.get(), D4CCloneEntity.createAttributes().build());
        event.put(ForgeEntities.LIFE_PUNCH_CLONE.get(), LifePunchCloneEntity.createAttributes().build());
        event.put(ForgeEntities.KING_CRIMSON_PROJECTION.get(), KingCrimsonProjectionEntity.createAttributes().build());
        event.put(ForgeEntities.DNA_CREATION_SPAWNER.get(), DNACreationEntity.createAttributes().build());
        event.put(ForgeEntities.FALLEN_ZOMBIE.get(), FallenZombie.createAttributes().build());
        event.put(ForgeEntities.FALLEN_SKELETON.get(), FallenSkeleton.createAttributes().build());
        event.put(ForgeEntities.FALLEN_SPIDER.get(), FallenSpider.createAttributes().build());
        event.put(ForgeEntities.FALLEN_VILLAGER.get(), FallenVillager.createAttributes().build());
        event.put(ForgeEntities.FALLEN_CREEPER.get(), FallenCreeper.createAttributes().build());
        event.put(ForgeEntities.FALLEN_PHANTOM.get(), FallenPhantom.createAttributes().build());
        event.put(ForgeEntities.GE_BAT.get(), Bat.createAttributes().build());
        event.put(ForgeEntities.GE_FROG.get(), Frog.createAttributes().build());
        event.put(ForgeEntities.GE_BEE.get(), Bee.createAttributes().build());
        event.put(ForgeEntities.GE_FISH.get(), Salmon.createAttributes().build());
        event.put(ForgeEntities.GE_FOX.get(), Fox.createAttributes().build());
        event.put(ForgeEntities.GE_SNAKE.get(), Snake.createAttributes().build());
        event.put(ForgeEntities.GE_PIRANHA.get(), Piranha.createAttributes().build());
        event.put(ForgeEntities.GE_BUTTERFLY.get(), Butterfly.createAttributes().build());
        event.put(ForgeEntities.VILLAGER_MINION.get(), VillagerMinion.createAttributes().build());
        event.put(ForgeEntities.AXOLOTL_MINION.get(), AxolotlMinion.createAttributes().build());
        event.put(ForgeEntities.OCELOT_MINION.get(), OcelotMinion.createAttributes().build());
        event.put(ForgeEntities.CHICKEN_MINION.get(), ChickenMinion.createAttributes().build());
        event.put(ForgeEntities.PARROT_MINION.get(), ParrotMinion.createAttributes().build());
        event.put(ForgeEntities.DOG_MINION.get(), DogMinion.createAttributes().build());
        event.put(ForgeEntities.GROUND_HURRICANE.get(), GroundHurricaneEntity.createStandAttributes().build());
        event.put(ForgeEntities.TUSK_HOLE.get(), TuskHoleEntity.createStandAttributes().build());
        event.put(ForgeEntities.ANUBIS_POSSESSOR.get(), AnubisPossessorEntity.createStandAttributes().build());
        event.put(ForgeEntities.SC_MOUNT.get(), SilverChariotMountEntity.createStandAttributes().build());
        event.put(ForgeEntities.COMMAND_DISC_POSSESSION.get(), CommandDiscPossession.createAttributes().build());
        event.put(ForgeEntities.GROUND_BUBBLE.get(), GroundBubbleEntity.createStandAttributes().build());
        event.put(ForgeEntities.LIFE_TRACKER.get(), LifeTrackerEntity.createStandAttributes().build());
        event.put(ForgeEntities.ROAD_ROLLER_ENTITY.get(), RoadRollerEntity.createAttributes().build());
        event.put(ForgeEntities.SEPERATED_LEGS.get(), SeperatedLegsEntity.createStandAttributes().build());
        event.put(ForgeEntities.SEPERATED_ARM.get(), SeperatedArmEntity.createStandAttributes().build());
        event.put(ForgeEntities.SEPERATED_ARM_SLIM.get(), SeperatedArmSlimEntity.createStandAttributes().build());
        event.put(ForgeEntities.LEFT_SEPERATED_ARM.get(), LeftSeperatedArmEntity.createStandAttributes().build());
        event.put(ForgeEntities.LEFT_SEPERATED_ARM_SLIM.get(), LeftSeperatedArmSlimEntity.createStandAttributes().build());
        event.put(ForgeEntities.MOLD_SPORE.get(), MoldSporesEntity.createStandAttributes().build());
        event.put(ForgeEntities.PURPLE_SMOKE.get(), PurpleSmokeEntity.createStandAttributes().build());
        event.put(ForgeEntities.SHEER_HEART_ATTACK.get(), SheerHeartAttackEntity.createStandAttributes().build());
        event.put(ForgeEntities.BAD_COMPANY_SOLDIER.get(), BCSoldier.createStandAttributes().build());
        event.put(ForgeEntities.BAD_COMPANY_TANK.get(), BCTank.createStandAttributes().build());
        event.put(ForgeEntities.BAD_COMPANY_PLANE.get(), BCPlane.createStandAttributes().build());
        event.put(ForgeEntities.CTR_BARRIER.get(), CTRbarrierEntity.createStandAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(
                ForgeEntities.TERRIER_DOG.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                TerrierEntity::canSpawn,
                SpawnPlacementRegisterEvent.Operation.OR
        );
        event.register(
                ForgeEntities.SNAKE.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Snake::checkMobSpawnRules,
                SpawnPlacementRegisterEvent.Operation.OR
        );
        event.register(
                ForgeEntities.PIRANHA.get(),
                SpawnPlacements.Type.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Piranha::checkSurfaceWaterAnimalSpawnRules,
                SpawnPlacementRegisterEvent.Operation.OR
        );
        event.register(
                ForgeEntities.BUTTERFLY.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Butterfly::canSpawn,
                SpawnPlacementRegisterEvent.Operation.OR
        );
    }

    // custom villager trades
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FISHERMAN) {
            event.getTrades().get(1).add((trader, random) -> new MerchantOffer(
                    new ItemStack(ModItems.PIRANHA, 6),
                    new ItemStack(Items.EMERALD, 1),
                    16, 2, 0.05F
            ));
        }
    }

    @SubscribeEvent
    public static void registerRoundaboutBridge(FMLCommonSetupEvent event){
        /*Common Code Bridge*/

        ModBlocks.METEOR_BLOCK = ForgeBlocks.METEOR_BLOCK.get();
        ModBlocks.IMPACT_MOUND = ForgeBlocks.IMPACT_MOUND.get();
        ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK = ForgeBlocks.EQUIPPABLE_STONE_MASK_BLOCK.get();
        ModBlocks.BLOODY_STONE_MASK_BLOCK = ForgeBlocks.BLOODY_STONE_MASK_BLOCK.get();
        ModBlocks.COFFIN_BLOCK = ForgeBlocks.COFFIN_BLOCK.get();
        ModBlocks.KING_BED_BLOCK = ForgeBlocks.KING_BED_BLOCK.get();
        //ModBlocks.CHESSBOARD_BLOCK = ForgeBlocks.CHESSBOARD_BLOCK.get();
        ModBlocks.REGAL_FLOOR = ForgeBlocks.REGAL_FLOOR.get();
        ModBlocks.WOODEN_MANOR_TABLE = ForgeBlocks.WOODEN_MANOR_TABLE.get();
        ModBlocks.WOODEN_MANOR_CHAIR = ForgeBlocks.WOODEN_MANOR_CHAIR.get();
        ModBlocks.WOOL_SLAB_WHITE = ForgeBlocks.WOOL_SLAB_WHITE.get();
        ModBlocks.WOOL_STAIRS_WHITE = ForgeBlocks.WOOL_STAIRS_WHITE.get();
        ModBlocks.WOOL_SLAB_BLACK = ForgeBlocks.WOOL_SLAB_BLACK.get();
        ModBlocks.WOOL_STAIRS_BLACK = ForgeBlocks.WOOL_STAIRS_BLACK.get();
        ModBlocks.WOOL_SLAB_BLUE = ForgeBlocks.WOOL_SLAB_BLUE.get();
        ModBlocks.WOOL_STAIRS_BLUE = ForgeBlocks.WOOL_STAIRS_BLUE.get();
        ModBlocks.WOOL_SLAB_BROWN = ForgeBlocks.WOOL_SLAB_BROWN.get();
        ModBlocks.WOOL_STAIRS_BROWN = ForgeBlocks.WOOL_STAIRS_BROWN.get();
        ModBlocks.WOOL_SLAB_CYAN = ForgeBlocks.WOOL_SLAB_CYAN.get();
        ModBlocks.WOOL_STAIRS_CYAN = ForgeBlocks.WOOL_STAIRS_CYAN.get();
        ModBlocks.WOOL_SLAB_DARK_GREEN = ForgeBlocks.WOOL_SLAB_DARK_GREEN.get();
        ModBlocks.WOOL_STAIRS_DARK_GREEN = ForgeBlocks.WOOL_STAIRS_DARK_GREEN.get();
        ModBlocks.WOOL_SLAB_DARK_GREY = ForgeBlocks.WOOL_SLAB_DARK_GREY.get();
        ModBlocks.WOOL_STAIRS_DARK_GREY = ForgeBlocks.WOOL_STAIRS_DARK_GREY.get();
        ModBlocks.WOOL_SLAB_GREEN = ForgeBlocks.WOOL_SLAB_GREEN.get();
        ModBlocks.WOOL_STAIRS_GREEN = ForgeBlocks.WOOL_STAIRS_GREEN.get();
        ModBlocks.WOOL_SLAB_LIGHT_BLUE = ForgeBlocks.WOOL_SLAB_LIGHT_BLUE.get();
        ModBlocks.WOOL_STAIRS_LIGHT_BLUE = ForgeBlocks.WOOL_STAIRS_LIGHT_BLUE.get();
        ModBlocks.WOOL_SLAB_LIGHT_GREY = ForgeBlocks.WOOL_SLAB_LIGHT_GREY.get();
        ModBlocks.WOOL_STAIRS_LIGHT_GREY = ForgeBlocks.WOOL_STAIRS_LIGHT_GREY.get();
        ModBlocks.WOOL_SLAB_MAGENTA = ForgeBlocks.WOOL_SLAB_MAGENTA.get();
        ModBlocks.WOOL_STAIRS_MAGENTA = ForgeBlocks.WOOL_STAIRS_MAGENTA.get();
        ModBlocks.WOOL_SLAB_ORANGE = ForgeBlocks.WOOL_SLAB_ORANGE.get();
        ModBlocks.WOOL_STAIRS_ORANGE = ForgeBlocks.WOOL_STAIRS_ORANGE.get();
        ModBlocks.WOOL_SLAB_PURPLE = ForgeBlocks.WOOL_SLAB_PURPLE.get();
        ModBlocks.WOOL_STAIRS_PURPLE = ForgeBlocks.WOOL_STAIRS_PURPLE.get();
        ModBlocks.WOOL_SLAB_PINK = ForgeBlocks.WOOL_SLAB_PINK.get();
        ModBlocks.WOOL_STAIRS_PINK = ForgeBlocks.WOOL_STAIRS_PINK.get();
        ModBlocks.WOOL_SLAB_RED = ForgeBlocks.WOOL_SLAB_RED.get();
        ModBlocks.WOOL_STAIRS_RED = ForgeBlocks.WOOL_STAIRS_RED.get();
        ModBlocks.WOOL_SLAB_YELLOW = ForgeBlocks.WOOL_SLAB_YELLOW.get();
        ModBlocks.WOOL_STAIRS_YELLOW = ForgeBlocks.WOOL_STAIRS_YELLOW.get();
        ModBlocks.GLASS_DOOR = ForgeBlocks.GLASS_DOOR.get();
        ModBlocks.WALL_LANTERN = ForgeBlocks.WALL_LANTERN.get();
        ModBlocks.REGAL_WALL = ForgeBlocks.REGAL_WALL.get();
        ModBlocks.CULTIVATION_POT = ForgeBlocks.CULTIVATION_POT.get();
        ModBlocks.CULTIVATED_CHERRY_SAPLING = ForgeBlocks.CULTIVATED_CHERRY_SAPLING.get();
        ModBlocks.CULTIVATED_OAK_SAPLING = ForgeBlocks.CULTIVATED_OAK_SAPLING.get();
        ModBlocks.CULTIVATED_LOCACACA = ForgeBlocks.CULTIVATED_LOCACACA.get();
        ModBlocks.CULTIVATED_JUNGLE_SAPLING = ForgeBlocks.CULTIVATED_JUNGLE_SAPLING.get();
        ModBlocks.ANCIENT_METEOR = ForgeBlocks.ANCIENT_METEOR.get();
        ModBlocks.AJA_ORE = ForgeBlocks.AJA_ORE.get();
        ModBlocks.DEEPSLATE_AJA_ORE = ForgeBlocks.DEEPSLATE_AJA_ORE.get();
        ModBlocks.AJA_BLOCK = ForgeBlocks.AJA_BLOCK.get();
        ModBlocks.CLIMBING_WIRE = ForgeBlocks.CLIMBING_WIRE.get();
        ModBlocks.WOOD_BRIDGE = ForgeBlocks.WOOD_BRIDGE.get();
        ModBlocks.FROZEN_DIRT = ForgeBlocks.FROZEN_DIRT.get();
        ModBlocks.FROZEN_STONE = ForgeBlocks.FROZEN_STONE.get();
        ModBlocks.FROZEN_COBBLESTONE = ForgeBlocks.FROZEN_COBBLESTONE.get();
        ModBlocks.FROZEN_DEEPSLATE = ForgeBlocks.FROZEN_DEEPSLATE.get();
        ModBlocks.FROZEN_COBBLED_DEEPSLATE = ForgeBlocks.FROZEN_COBBLED_DEEPSLATE.get();
        ModBlocks.FROZEN_STONE_BRICKS = ForgeBlocks.FROZEN_STONE_BRICKS.get();
        ModBlocks.FROZEN_DIORITE = ForgeBlocks.FROZEN_DIORITE.get();
        ModBlocks.FROZEN_ANDESITE = ForgeBlocks.FROZEN_ANDESITE.get();
        ModBlocks.FROZEN_GRANITE = ForgeBlocks.FROZEN_GRANITE.get();
        ModBlocks.FROZEN_SAND = ForgeBlocks.FROZEN_SAND.get();
        ModBlocks.FROZEN_SANDSTONE = ForgeBlocks.FROZEN_SANDSTONE.get();
        ModBlocks.FROZEN_RED_SAND = ForgeBlocks.FROZEN_RED_SAND.get();
        ModBlocks.FROZEN_RED_SANDSTONE = ForgeBlocks.FROZEN_RED_SANDSTONE.get();
        ModBlocks.FROZEN_GRAVEL = ForgeBlocks.FROZEN_GRAVEL.get();
        ModBlocks.FROZEN_OBSIDIAN = ForgeBlocks.FROZEN_OBSIDIAN.get();
        ModBlocks.FROZEN_NETHERRACK = ForgeBlocks.FROZEN_NETHERRACK.get();
        ModBlocks.FROZEN_NETHER_BRICKS = ForgeBlocks.FROZEN_NETHER_BRICKS.get();
        ModBlocks.FROZEN_END_STONE = ForgeBlocks.FROZEN_END_STONE.get();
        ModBlocks.COLD_AIR = ForgeBlocks.COLD_AIR.get();
        ModBlocks.FREEZING_AIR = ForgeBlocks.FREEZING_AIR.get();
        ModBlocks.SHINY_QUARTZ = ForgeBlocks.SHINY_QUARTZ.get();
        ModBlocks.WHITE_ALBUM_ICE_BLOCK = ForgeBlocks.WHITE_ALBUM_ICE.get();
        ModBlocks.WHITE_ALBUM_ICE_WALL_BLOCK = ForgeBlocks.WHITE_ALBUM_ICE_WALL.get();
        ModBlocks.WHITE_ALBUM_ICE_SLAB = ForgeBlocks.WHITE_ALBUM_ICE_SLAB.get();
        ModBlocks.SLIME_PUDDLE_BLOCK = ForgeBlocks.SLIME_PUDDLE_BLOCK.get();
        ModBlocks.MAGMA_PUDDLE_BLOCK = ForgeBlocks.MAGMA_PUDDLE_BLOCK.get();
        ModBlocks.STICKY_ICE = ForgeBlocks.STICKY_ICE_BLOCK.get();
        ModBlocks.ICE_SPIKE = ForgeBlocks.ICE_SPIKE.get();
        ModBlocks.SHINY_QUARTZ_TILES = ForgeBlocks.SHINY_QUARTZ_TILES.get();
        ModBlocks.LOCACACA_CACTUS = ForgeBlocks.LOCACACA_CACTUS.get();
        ModBlocks.LOCACACA_BLOCK = ForgeBlocks.LOCACACA_BLOCK.get();
        ModBlocks.NEW_LOCACACA_BLOCK = ForgeBlocks.NEW_LOCACACA_BLOCK.get();
        ModBlocks.GASOLINE_SPLATTER = ForgeBlocks.GASOLINE_SPLATTER.get();
        ModBlocks.BLOOD_SPLATTER = ForgeBlocks.BLOOD_SPLATTER.get();
        ModBlocks.VIRUS_SPIT_SPLATTER = ForgeBlocks.VIRUS_SPIT_SPLATTER.get();
        ModBlocks.ACID_PUDDLE = ForgeBlocks.ACID_PUDDLE.get();
        ModBlocks.POISON_TRAIL_MUSHROOM = ForgeBlocks.POISON_TRAIL_MUSHROOM.get();
        ModBlocks.BLUE_BLOOD_SPLATTER = ForgeBlocks.BLUE_BLOOD_SPLATTER.get();
        ModBlocks.ENDER_BLOOD_SPLATTER = ForgeBlocks.ENDER_BLOOD_SPLATTER.get();

        ModBlocks.CHESS_PIECE = ForgeBlocks.CHESS_PIECE.get();
        ModBlocks.CHESS_PIECE_BLOCK_ENTITY = ForgeBlocks.CHESS_PIECE_BLOCK_ENTITY.get();

        ModBlocks.GAMBLING_TABLE = ForgeBlocks.GAMBLING_TABLE.get();
        ModBlocks.GAMBLING_TABLE_BLOCK_ENTITY = ForgeBlocks.GAMBLING_TABLE_BLOCK_ENTITY.get();

        ModBlocks.WIRE_TRAP = ForgeBlocks.WIRE_TRAP.get();
        ModBlocks.BARBED_WIRE = ForgeBlocks.BARBED_WIRE.get();
        ModBlocks.BARBED_WIRE_BUNDLE = ForgeBlocks.BARBED_WIRE_BUNDLE.get();
        ModBlocks.GODDESS_STATUE_BLOCK = ForgeBlocks.GODDESS_STATUE_BLOCK.get();
        ModBlocks.MAGICIANS_STATUE_BLOCK = ForgeBlocks.MAGICIANS_STATUE_BLOCK.get();
        ModBlocks.METEORITE_OBELISK_BLOCK = ForgeBlocks.METEORITE_OBELISK_BLOCK.get();
        ModBlocks.STREET_SIGN_DIO = ForgeBlocks.STREET_SIGN_DIO.get();
        ModBlocks.STREET_SIGN_RIGHT = ForgeBlocks.STREET_SIGN_RIGHT.get();
        ModBlocks.STREET_SIGN_STOP = ForgeBlocks.STREET_SIGN_STOP.get();
        ModBlocks.STREET_SIGN_YIELD = ForgeBlocks.STREET_SIGN_YIELD.get();
        ModBlocks.STREET_SIGN_DANGER = ForgeBlocks.STREET_SIGN_DANGER.get();
        ModBlocks.WALL_STREET_SIGN_DIO = ForgeBlocks.WALL_STREET_SIGN_DIO.get();
        ModBlocks.WALL_STREET_SIGN_RIGHT = ForgeBlocks.WALL_STREET_SIGN_RIGHT.get();
        ModBlocks.WALL_STREET_SIGN_STOP = ForgeBlocks.WALL_STREET_SIGN_STOP.get();
        ModBlocks.WALL_STREET_SIGN_YIELD = ForgeBlocks.WALL_STREET_SIGN_YIELD.get();
        ModBlocks.WALL_STREET_SIGN_DANGER = ForgeBlocks.WALL_STREET_SIGN_DANGER.get();
        ModBlocks.CEILING_LIGHT = ForgeBlocks.CEILING_LIGHT.get();
        ModBlocks.MIRROR = ForgeBlocks.MIRROR.get();
        ModBlocks.MINING_ALERT_BLOCK = ForgeBlocks.MINING_ALERT_BLOCK.get();
        ModBlocks.FLESH_BLOCK = ForgeBlocks.FLESH_BLOCK.get();
        ModBlocks.FOG_DIRT_COATING = ForgeBlocks.FOG_DIRT_COATING.get();
        ModBlocks.FOG_DIRT = ForgeBlocks.FOG_DIRT.get();
        ModBlocks.FOG_TRAP = ForgeBlocks.FOG_TRAP.get();
        ModBlocks.STEREO = ForgeBlocks.STEREO.get();
        ModBlocks.HAND_BLOCK = ForgeBlocks.HAND_BLOCK.get();
        ModBlocks.STAND_FIRE = ForgeBlocks.STAND_FIRE.get();
        ModBlocks.BUBBLE_SCAFFOLD = ForgeBlocks.BUBBLE_SCAFFOLD.get();
        ModBlocks.DIVER_LIMB = ForgeBlocks.DIVER_LIMB.get();
        ModBlocks.SC_RAPIER_PLATFORM = ForgeBlocks.SC_RAPIER_PLATFORM.get();
        ModBlocks.GE_BUSH = ForgeBlocks.GE_BUSH.get();
        ModBlocks.CURSED_SAPLING = ForgeBlocks.CURSED_SAPLING.get();
        ModBlocks.GREEN_BABY_SAPLING = ForgeBlocks.GREEN_BABY_SAPLING.get();
        ModBlocks.TALL_GREEN_BABY_SAPLING = ForgeBlocks.TALL_GREEN_BABY_SAPLING.get();
        ModBlocks.SMALL_GREEN_BABY_SAPLING = ForgeBlocks.SMALL_GREEN_BABY_SAPLING.get();
        ModBlocks.MEDIUM_GREEN_BABY_SAPLING = ForgeBlocks.MEDIUM_GREEN_BABY_SAPLING.get();
        ModBlocks.GE_VINE = ForgeBlocks.GE_VINE.get();
        ModBlocks.OASIS_MUD_BLOCK = ForgeBlocks.OASIS_MUD_BLOCK.get();
        ModBlocks.HALLUCINATORY_ACID = ForgeBlocks.HALLUCINATORY_ACID.get();
        ModBlocks.HALLUCINATORY_ACID_WALL = ForgeBlocks.HALLUCINATORY_ACID_WALL.get();
        ModBlocks.INVISIBLOCK = ForgeBlocks.INVISIBLOCK.get();
        ModBlocks.D4C_PORTAL = ForgeBlocks.D4C_PORTAL.get();
        ModBlocks.MELON_PARFAIT = ForgeBlocks.MELON_PARFAIT.get();
        ModBlocks.CHAMOMILE = ForgeBlocks.CHAMOMILE.get();
        ModBlocks.MINT = ForgeBlocks.MINT.get();

        ModBlocks.GINKGO_LOG = ForgeBlocks.GINKGO_LOG.get();
        ModBlocks.GINKGO_PLANKS = ForgeBlocks.GINKGO_PLANKS.get();
        ModBlocks.GINKGO_LEAVES = ForgeBlocks.GINKGO_LEAVES.get();
        ModBlocks.GINKGO_WOOD = ForgeBlocks.GINKGO_WOOD.get();
        ModBlocks.STRIPPED_GINKGO_WOOD = ForgeBlocks.STRIPPED_GINKGO_WOOD.get();
        ModBlocks.STRIPPED_GINKGO_LOG = ForgeBlocks.STRIPPED_GINKGO_LOG.get();
        ModBlocks.GINKGO_SAPLING = ForgeBlocks.GINKGO_SAPLING.get();
        ModBlocks.GINKGO_DOOR = ForgeBlocks.GINKGO_DOOR.get();
        ModBlocks.FANCY_GINKGO_DOOR  = ForgeBlocks.FANCY_GINKGO_DOOR .get();
        ModBlocks.GINKGO_SIGN = ForgeBlocks.GINKGO_SIGN.get();
        ModBlocks.GINKGO_WALL_SIGN = ForgeBlocks.GINKGO_WALL_SIGN.get();
        ModBlocks.GINKGO_HANGING_SIGN  = ForgeBlocks.GINKGO_HANGING_SIGN .get();
        ModBlocks.GINKGO_WALL_HANGING_SIGN = ForgeBlocks.GINKGO_WALL_HANGING_SIGN.get();
        addSupportedBlocks(
                BlockEntityType.SIGN,
                ModBlocks.GINKGO_SIGN,
                ModBlocks.GINKGO_WALL_SIGN
        );

        addSupportedBlocks(
                BlockEntityType.HANGING_SIGN,
                ModBlocks.GINKGO_HANGING_SIGN,
                ModBlocks.GINKGO_WALL_HANGING_SIGN
        );
        ModBlocks.GINKGO_TRAPDOOR  = ForgeBlocks.GINKGO_TRAPDOOR .get();
        ModBlocks.AUTUMN_LEAVES  = ForgeBlocks.AUTUMN_LEAVES .get();
        ModBlocks.GINKGO_STAIRS  = ForgeBlocks.GINKGO_STAIRS .get();
        ModBlocks.GINKGO_SLAB  = ForgeBlocks.GINKGO_SLAB .get();
        ModBlocks.GINKGO_FENCE  = ForgeBlocks.GINKGO_FENCE.get();
        ModBlocks.GINKGO_FENCE_GATE  = ForgeBlocks.GINKGO_FENCE_GATE.get();
        ModBlocks.GINKGO_PRESSURE_PLATE  = ForgeBlocks.GINKGO_PRESSURE_PLATE.get();
        ModBlocks.GINKGO_BUTTON  = ForgeBlocks.GINKGO_BUTTON.get();
        ModBlocks.GINKGO_FALLEN_LEAVES  = ForgeBlocks.GINKGO_FALLEN_LEAVES .get();
        ModItems.GINKGO_BOAT = ForgeItems.GINKGO_BOAT.get();
        ModItems.GINKGO_CHEST_BOAT = ForgeItems.GINKGO_CHEST_BOAT.get();
        ModBlocks.DIVINATION_TABLE  = ForgeBlocks.DIVINATION_TABLE.get();
        ModBlocks.DIVINATION_TABLE_BLOCK_ENTITY = ForgeBlocks.DIVINATION_TABLE_BLOCK_ENTITY.get();
        ModBlocks.SUPERFLY_BLOCK  = ForgeBlocks.SUPERFLY_BLOCK.get();
        ModBlocks.SUPERFLY_BLOCK_ENTITY = ForgeBlocks.SUPERFLY_BLOCK_ENTITY.get();

        ModBlocks.DEFAULT_PLUSH  = ForgeBlocks.DEFAULT_PLUSH.get();
        ModBlocks.STARPLATINUM_PLUSH  = ForgeBlocks.STARPLATINUM_PLUSH.get();

        ModBlocks.ORANGE_FIRE = ForgeBlocks.ORANGE_FIRE.get();
        ModBlocks.BLUE_FIRE = ForgeBlocks.BLUE_FIRE.get();
        ModBlocks.PURPLE_FIRE = ForgeBlocks.PURPLE_FIRE.get();
        ModBlocks.GREEN_FIRE = ForgeBlocks.GREEN_FIRE.get();
        ModBlocks.DREAD_FIRE = ForgeBlocks.DREAD_FIRE.get();
        ModBlocks.CREAM_FIRE = ForgeBlocks.CREAM_FIRE.get();

        ModBlocks.STEREO_BLOCK_ENTITY = ForgeBlocks.STEREO_BLOCK_ENTITY.get();
        ModBlocks.HAND_BLOCK_ENTITY = ForgeBlocks.HAND_BLOCK_ENTITY.get();
        ModBlocks.WOOD_BRIDGE_BLOCK_ENTITY = ForgeBlocks.WOOD_BRIDGE_BLOCK_ENTITY.get();
        ModBlocks.MIRROR_BLOCK_ENTITY = ForgeBlocks.MIRROR_BLOCK_ENTITY.get();
        ModBlocks.STAND_FIRE_BLOCK_ENTITY = ForgeBlocks.STAND_FIRE_BLOCK_ENTITY.get();
        ModBlocks.BUBBLE_SCAFFOLD_BLOCK_ENTITY = ForgeBlocks.BUBBLE_SCAFFOLD_BLOCK_ENTITY.get();
        ModBlocks.DIVER_LIMB_BLOCK_ENTITY = ForgeBlocks.DIVER_LIMB_BLOCK_ENTITY.get();
        ModBlocks.SC_RAPIER_PLATFORM_BLOCK_ENTITY = ForgeBlocks.SC_RAPIER_PLATFORM_BLOCK_ENTITY.get();
        ModBlocks.GE_BUSH_BLOCK_ENTITY = ForgeBlocks.GE_BUSH_BLOCK_ENTITY.get();
        ModBlocks.CURSED_SAPLING_BLOCK_ENTITY = ForgeBlocks.CURSED_SAPLING_BLOCK_ENTITY.get();
        ModBlocks.OASIS_MUD_BLOCK_ENTITY = ForgeBlocks.OASIS_MUD_BLOCK_ENTITY.get();
        ModBlocks.HALLUCINATORY_ACID_BLOCK_ENTITY = ForgeBlocks.HALLUCINATORY_ACID_BLOCK_ENTITY.get();
        ModBlocks.INVISIBLE_BLOCK_ENTITY = ForgeBlocks.INVISIBLE_BLOCK_ENTITY.get();
        ModBlocks.D4C_PORTAL_BLOCK_ENTITY = ForgeBlocks.D4C_PORTAL_BLOCK_ENTITY.get();
        ModBlocks.FOG_TRAP_BLOCK_ENTITY = ForgeBlocks.FOG_TRAP_BLOCK_ENTITY.get();
        ModBlocks.COFFIN_BLOCK_ENTITY = ForgeBlocks.COFFIN_BLOCK_ENTITY.get();
        ModBlocks.KING_BED_BLOCK_ENTITY = ForgeBlocks.KING_BED_BLOCK_ENTITY.get();
        ModBlocks.FANCY_LIGHTER_BLOCK_ENTITY = ForgeBlocks.FANCY_LIGHTER_BLOCK_ENTITY.get();
        ModBlocks.FANCY_LIGHTER_BLOCK = ForgeBlocks.FANCY_LIGHTER_BLOCK.get();
        //ModBlocks.CHESSBOARD_BLOCK_ENTITY = ForgeBlocks.CHESSBOARD_BLOCK_ENTITY.get();

        ModItems.STAND_ARROW = ForgeItems.STAND_ARROW.get();
        ModItems.WORTHY_ARROW = ForgeItems.WORTHY_ARROW.get();
        ModItems.STAND_BEETLE_ARROW = ForgeItems.STAND_BEETLE_ARROW.get();
        ModItems.STAND_ARROW_SHARD = ForgeItems.STAND_ARROW_SHARD.get();
        ModItems.LUCK_UPGRADE = ForgeItems.LUCK_UPGRADE.get();
        ModItems.EXECUTION_UPGRADE = ForgeItems.EXECUTION_UPGRADE.get();
        ModItems.OCCULT_CHARGE = ForgeItems.OCCULT_CHARGE.get();
        ModItems.TOTEM_OF_DOOM = ForgeItems.TOTEM_OF_DOOM.get();
        ModItems.HAIRSPRAY = ForgeItems.HAIRSPRAY.get();
        ModItems.LUCK_SWORD = ForgeItems.LUCK_SWORD.get();
        ModItems.WOODEN_GLAIVE = ForgeItems.WOODEN_GLAIVE.get();
        ModItems.STONE_GLAIVE = ForgeItems.STONE_GLAIVE.get();
        ModItems.IRON_GLAIVE = ForgeItems.IRON_GLAIVE.get();
        ModItems.GOLDEN_GLAIVE = ForgeItems.GOLDEN_GLAIVE.get();
        ModItems.DIAMOND_GLAIVE = ForgeItems.DIAMOND_GLAIVE.get();
        ModItems.NETHERITE_GLAIVE = ForgeItems.NETHERITE_GLAIVE.get();
        ModItems.WOODEN_WAR_HAMMER = ForgeItems.WOODEN_WAR_HAMMER.get();
        ModItems.STONE_WAR_HAMMER = ForgeItems.STONE_WAR_HAMMER.get();
        ModItems.IRON_WAR_HAMMER = ForgeItems.IRON_WAR_HAMMER.get();
        ModItems.GOLDEN_WAR_HAMMER = ForgeItems.GOLDEN_WAR_HAMMER.get();
        ModItems.DIAMOND_WAR_HAMMER = ForgeItems.DIAMOND_WAR_HAMMER.get();
        ModItems.NETHERITE_WAR_HAMMER = ForgeItems.NETHERITE_WAR_HAMMER.get();
        ModItems.SCISSORS = ForgeItems.SCISSORS.get();
        ModItems.SACRIFICIAL_DAGGER = ForgeItems.SACRIFICIAL_DAGGER.get();
        ModItems.EXECUTIONER_AXE = ForgeItems.EXECUTIONER_AXE.get();
        ModItems.BOWLER_HAT = ForgeItems.BOWLER_HAT.get();
        ModItems.BODY_BAG = ForgeItems.BODY_BAG.get();
        ModItems.CREATIVE_BODY_BAG = ForgeItems.CREATIVE_BODY_BAG.get();
        ModItems.HARPOON = ForgeItems.HARPOON.get();
        ModItems.KNIFE = ForgeItems.KNIFE.get();
        ModItems.KNIFE_BUNDLE = ForgeItems.KNIFE_BUNDLE.get();
        ModItems.MATCH = ForgeItems.MATCH.get();
        ModItems.MATCH_BUNDLE = ForgeItems.MATCH_BUNDLE.get();
        ModItems.GASOLINE_CAN = ForgeItems.GASOLINE_CAN.get();
        ModItems.GASOLINE_BUCKET = ForgeItems.GASOLINE_BUCKET.get();
        ModItems.ROAD_ROLLER = ForgeItems.ROAD_ROLLER.get();
        ModItems.STAND_DISC = ForgeItems.STAND_DISC.get();

        ModItems.STRAY_CAT_ANIME = ForgeItems.STRAY_CAT_ANIME.get();
        ModItems.STRAY_CAT_MANGA = ForgeItems.STRAY_CAT_MANGA.get();

        ModItems.STAND_DISC_THE_WORLD = ForgeItems.STAND_DISC_THE_WORLD.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_THE_WORLD.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_THE_WORLD.get());
        ModItems.MAX_STAND_DISC_THE_WORLD = ForgeItems.MAX_STAND_DISC_THE_WORLD.get();

        ModItems.STAND_DISC_BAD_COMPANY = ForgeItems.STAND_DISC_BAD_COMPANY.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_BAD_COMPANY.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_BAD_COMPANY.get());
        ModItems.MAX_STAND_DISC_BAD_COMPANY = ForgeItems.MAX_STAND_DISC_BAD_COMPANY.get();

        ModItems.STAND_DISC_STAR_PLATINUM = ForgeItems.STAND_DISC_STAR_PLATINUM.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_STAR_PLATINUM.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_STAR_PLATINUM.get());
        ModItems.MAX_STAND_DISC_STAR_PLATINUM = ForgeItems.MAX_STAND_DISC_STAR_PLATINUM.get();

        ModItems.STAND_DISC_JUSTICE = ForgeItems.STAND_DISC_JUSTICE.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_JUSTICE.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_JUSTICE.get());
        ModItems.MAX_STAND_DISC_JUSTICE = ForgeItems.MAX_STAND_DISC_JUSTICE.get();


        ModItems.STAND_DISC_KING_CRIMSON = ForgeItems.STAND_DISC_KING_CRIMSON.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_KING_CRIMSON.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_KING_CRIMSON.get());
        ModItems.MAX_STAND_DISC_KING_CRIMSON = ForgeItems.MAX_STAND_DISC_KING_CRIMSON.get();

        ModItems.STAND_DISC_JJF = ForgeItems.STAND_DISC_JJF.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_JJF.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_JJF.get());
        ModItems.MAX_STAND_DISC_JJF = ForgeItems.MAX_STAND_DISC_JJF.get();

        ModItems.CURSED_BONE = ForgeItems.CURSED_BONE.get();
        ModItems.GREEN_BABY = ForgeItems.GREEN_BABY.get();
        ModItems.STAND_DISC_C_MOON = ForgeItems.STAND_DISC_C_MOON.get();
        ModItems.MAX_STAND_DISC_C_MOON = ForgeItems.MAX_STAND_DISC_C_MOON.get();
        ModItems.STAND_DISC_WHITESNAKE = ForgeItems.STAND_DISC_WHITESNAKE.get();
        ((MaxStandDiscItem) ForgeItems.MAX_STAND_DISC_WHITESNAKE.get()).baseDisc =
                (StandDiscItem) ForgeItems.STAND_DISC_WHITESNAKE.get();
        ModItems.MAX_STAND_DISC_WHITESNAKE = ForgeItems.MAX_STAND_DISC_WHITESNAKE.get();
        ModItems.SIGHT_DISC = ForgeItems.SIGHT_DISC.get();
        ModItems.MEMORY_DISC = ForgeItems.MEMORY_DISC.get();
        ModItems.HEARING_DISC = ForgeItems.HEARING_DISC.get();
        ModItems.JUMP_BACK_COMMAND_DISC = ForgeItems.JUMP_BACK_COMMAND_DISC.get();
        ModItems.ATTACK_COMMAND_DISC = ForgeItems.ATTACK_COMMAND_DISC.get();
        ModItems.FORGET_COMMAND_DISC = ForgeItems.FORGET_COMMAND_DISC.get();
        ModItems.EXPLOSIVE_COMMAND_DISC = ForgeItems.EXPLOSIVE_COMMAND_DISC.get();
        ModItems.HALLUCINATORY_ACID_HEIGHT_1 = ForgeItems.HALLUCINATORY_ACID_HEIGHT_1.get();
        ModItems.HALLUCINATORY_ACID_HEIGHT_2 = ForgeItems.HALLUCINATORY_ACID_HEIGHT_2.get();
        ModItems.HALLUCINATORY_ACID_HEIGHT_3 = ForgeItems.HALLUCINATORY_ACID_HEIGHT_3.get();
        ModItems.HALLUCINATORY_ACID_HEIGHT_4 = ForgeItems.HALLUCINATORY_ACID_HEIGHT_4.get();
        ModItems.HALLUCINATORY_ACID_WALL = ForgeItems.HALLUCINATORY_ACID_WALL.get();
        ModItems.PUCCI_MASK = ForgeItems.PUCCI_MASK.get();
        ModItems.PUCCI_MANGA_MASK = ForgeItems.PUCCI_MANGA_MASK.get();


        ModItems.STAND_DISC_MAGICIANS_RED = ForgeItems.STAND_DISC_MAGICIANS_RED.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_MAGICIANS_RED.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_MAGICIANS_RED.get());
        ModItems.MAX_STAND_DISC_MAGICIANS_RED = ForgeItems.MAX_STAND_DISC_MAGICIANS_RED.get();

        ModItems.STAND_DISC_KILLER_QUEEN = ForgeItems.STAND_DISC_KILLER_QUEEN.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_KILLER_QUEEN.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_KILLER_QUEEN.get());
        ModItems.MAX_STAND_DISC_KILLER_QUEEN = ForgeItems.MAX_STAND_DISC_KILLER_QUEEN.get();

      /*  ModItems.STAND_DISC_D4C = ForgeItems.STAND_DISC_D4C.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_D4C.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_D4C.get());
        ModItems.MAX_STAND_DISC_D4C = ForgeItems.MAX_STAND_DISC_D4C.get(); */

        ModItems.STAND_DISC_GREEN_DAY = ForgeItems.STAND_DISC_GREEN_DAY.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_GREEN_DAY.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_GREEN_DAY.get());
        ModItems.MAX_STAND_DISC_GREEN_DAY = ForgeItems.MAX_STAND_DISC_GREEN_DAY.get();

        ModItems.STAND_DISC_MADE_IN_HEAVEN = ForgeItems.STAND_DISC_MADE_IN_HEAVEN.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_MADE_IN_HEAVEN.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_MADE_IN_HEAVEN.get());
        ModItems.MAX_STAND_DISC_MADE_IN_HEAVEN = ForgeItems.MAX_STAND_DISC_MADE_IN_HEAVEN.get();

        ModItems.STAND_DISC_RATT = ForgeItems.STAND_DISC_RATT.get();
        ModItems.MAX_STAND_DISC_RATT = ForgeItems.MAX_STAND_DISC_RATT.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_RATT.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_RATT.get());

        ModItems.STAND_DISC_PURPLE_HAZE = ForgeItems.STAND_DISC_PURPLE_HAZE.get();
        ModItems.MAX_STAND_DISC_PURPLE_HAZE = ForgeItems.MAX_STAND_DISC_PURPLE_HAZE.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_PURPLE_HAZE.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_PURPLE_HAZE.get());

        ModItems.STAND_DISC_OASIS = ForgeItems.STAND_DISC_OASIS.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_OASIS.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_OASIS.get());
        ModItems.MAX_STAND_DISC_OASIS = ForgeItems.MAX_STAND_DISC_OASIS.get();

        ModItems.STAND_DISC_SOFT_AND_WET = ForgeItems.STAND_DISC_SOFT_AND_WET.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_SOFT_AND_WET.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_SOFT_AND_WET.get());
        ModItems.MAX_STAND_DISC_SOFT_AND_WET = ForgeItems.MAX_STAND_DISC_SOFT_AND_WET.get();

        ModItems.STAND_DISC_PLANET_WAVES = ForgeItems.STAND_DISC_PLANET_WAVES.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_PLANET_WAVES.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_PLANET_WAVES.get());
        ModItems.MAX_STAND_DISC_PLANET_WAVES = ForgeItems.MAX_STAND_DISC_PLANET_WAVES.get();

        ModItems.STAND_DISC_TWO_HUNDRED_BALLOONS = ForgeItems.STAND_DISC_TWO_HUNDRED_BALLOONS.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_TWO_HUNDRED_BALLOONS.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_TWO_HUNDRED_BALLOONS.get());
        ModItems.MAX_STAND_DISC_TWO_HUNDRED_BALLOONS = ForgeItems.MAX_STAND_DISC_TWO_HUNDRED_BALLOONS.get();

        ModItems.STAND_DISC_PEARL_JAM = ForgeItems.STAND_DISC_PEARL_JAM.get();

        ModItems.STAND_DISC_CATCH_THE_RAINBOW = ForgeItems.STAND_DISC_CATCH_THE_RAINBOW.get();

        ModItems.STAND_DISC_CINDERELLA = ForgeItems.STAND_DISC_CINDERELLA.get();
        ModItems.STAND_DISC_CALIFORNIA_KING_BED = ForgeItems.STAND_DISC_CALIFORNIA_KING_BED.get();
        ModItems.STAND_DISC_MANHATTAN_TRANSFER = ForgeItems.STAND_DISC_MANHATTAN_TRANSFER.get();
        ModItems.STAND_DISC_BLACK_SABBATH = ForgeItems.STAND_DISC_BLACK_SABBATH.get();
        ModItems.STAND_DISC_HEY_YA = ForgeItems.STAND_DISC_HEY_YA.get();
        ModItems.STAND_DISC_MANDOM = ForgeItems.STAND_DISC_MANDOM.get();
        ModItems.STAND_DISC_CENTURY_BOY = ForgeItems.STAND_DISC_CENTURY_BOY.get();
        ModItems.STAND_DISC_LYIN_EYES = ForgeItems.STAND_DISC_LYIN_EYES.get();
        ModItems.STAND_DISC_SURVIVOR = ForgeItems.STAND_DISC_SURVIVOR.get();
        ModItems.STAND_DISC_ACHTUNG = ForgeItems.STAND_DISC_ACHTUNG.get();

        ModItems.STAND_DISC_OZON_BABY = ForgeItems.STAND_DISC_OZON_BABY.get();

        ModItems.STAND_DISC_WALKING_HEART = ForgeItems.STAND_DISC_WALKING_HEART.get();
        ModItems.MAX_STAND_DISC_WALKING_HEART = ForgeItems.MAX_STAND_DISC_WALKING_HEART.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_WALKING_HEART.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_WALKING_HEART.get());

        ModItems.STAND_DISC_DIVER_DOWN = ForgeItems.STAND_DISC_DIVER_DOWN.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_DIVER_DOWN.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_DIVER_DOWN.get());
        ModItems.MAX_STAND_DISC_DIVER_DOWN = ForgeItems.MAX_STAND_DISC_DIVER_DOWN.get();

        ModItems.STAND_DISC_GOLD_EXPERIENCE = ForgeItems.STAND_DISC_GOLD_EXPERIENCE.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_GOLD_EXPERIENCE.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_GOLD_EXPERIENCE.get());
        ModItems.MAX_STAND_DISC_GOLD_EXPERIENCE = ForgeItems.MAX_STAND_DISC_GOLD_EXPERIENCE.get();
        ModItems.CREATIVE_STAND_DISC_GER = ForgeItems.CREATIVE_STAND_DISC_GER.get();

        /*ModItems.STAND_DISC_CREAM = ForgeItems.STAND_DISC_CREAM.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_CREAM.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_CREAM.get());
        ModItems.MAX_STAND_DISC_CREAM = ForgeItems.MAX_STAND_DISC_CREAM.get(); */

        ModItems.STAND_DISC_SILVER_CHARIOT  = ForgeItems.STAND_DISC_SILVER_CHARIOT.get();
        ModItems.MAX_STAND_DISC_SILVER_CHARIOT = ForgeItems.MAX_STAND_DISC_SILVER_CHARIOT.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_SILVER_CHARIOT.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_SILVER_CHARIOT.get());

        ModItems.STAND_DISC_ANUBIS = ForgeItems.STAND_DISC_ANUBIS.get();
        ModItems.MAX_STAND_DISC_ANUBIS = ForgeItems.MAX_STAND_DISC_ANUBIS.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_ANUBIS.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_ANUBIS.get());


        ModItems.STAND_DISC_WHITE_ALBUM = ForgeItems.STAND_DISC_WHITE_ALBUM.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_WHITE_ALBUM.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_WHITE_ALBUM.get());
        ModItems.MAX_STAND_DISC_WHITE_ALBUM = ForgeItems.MAX_STAND_DISC_WHITE_ALBUM.get();

        ModItems.STAND_DISC_TUSK = ForgeItems.STAND_DISC_TUSK.get();
        ModItems.MAX_STAND_DISC_TUSK = ForgeItems.MAX_STAND_DISC_TUSK.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_TUSK.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_TUSK.get());

        ModItems.STAND_DISC_D4C = ForgeItems.STAND_DISC_D4C.get();
        ModItems.MAX_STAND_DISC_D4C = ForgeItems.MAX_STAND_DISC_D4C.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_D4C.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_D4C.get());

        ModItems.STAND_DISC_KING_NOTHING = ForgeItems.STAND_DISC_KING_NOTHING.get();

        ModItems.STAND_DISC_SEX_PISTOLS = ForgeItems.STAND_DISC_SEX_PISTOLS.get();

        ModItems.STAND_DISC_EMPEROR = ForgeItems.STAND_DISC_EMPEROR.get();
        ModItems.MAX_STAND_DISC_EMPEROR = ForgeItems.MAX_STAND_DISC_EMPEROR.get();
        ((MaxStandDiscItem)ForgeItems.MAX_STAND_DISC_EMPEROR.get()).baseDisc = ((StandDiscItem)ForgeItems.STAND_DISC_EMPEROR.get());


        ModItems.COFFEE_GUM = ForgeItems.COFFEE_GUM.get();
        ModItems.CHERRIES = ForgeItems.CHERRIES.get();
        ModItems.BANANA = ForgeItems.BANANA.get();
        ModItems.BANANA_PEEL = ForgeItems.BANANA_PEEL.get();

        ModItems.CHAMOMILE_SEEDS = ForgeItems.CHAMOMILE_SEEDS.get();
        ModItems.MINT_SEEDS = ForgeItems.MINT_SEEDS.get();
        ModItems.CHAMOMILE = ForgeItems.CHAMOMILE.get();
        ModItems.MINT = ForgeItems.MINT.get();
        ModItems.HERB_TEA = ForgeItems.HERB_TEA.get();


        ModItems.ANUBIS_ITEM = ForgeItems.ANUBIS_ITEM.get();

        ModItems.SNUBNOSE_REVOLVER = ForgeItems.SNUBNOSE_REVOLVER.get();
        ModItems.SNUBNOSE_AMMO = ForgeItems.SNUBNOSE_AMMO.get();

        ModItems.TOMMY_GUN = ForgeItems.TOMMY_GUN.get();
        ModItems.TOMMY_AMMO = ForgeItems.TOMMY_AMMO.get();

        ModItems.COLT_REVOLVER = ForgeItems.COLT_REVOLVER.get();

        ModItems.JACKAL_RIFLE = ForgeItems.JACKAL_RIFLE.get();
        ModItems.SNIPER_AMMO = ForgeItems.SNIPER_AMMO.get();

        ModItems.BERETTA_PISTOL = ForgeItems.BERETTA_PISTOL.get();
        ModItems.PISTOL_AMMO = ForgeItems.PISTOL_AMMO.get();

        ((StreetSignBlock)ForgeBlocks.STREET_SIGN_DIO.get()).referenceItem = ForgeItems.STREET_SIGN_DIO_BLOCK_ITEM.get().getDefaultInstance();
        ((StreetSignBlock)ForgeBlocks.STREET_SIGN_RIGHT.get()).referenceItem = ForgeItems.STREET_SIGN_RIGHT_BLOCK_ITEM.get().getDefaultInstance();
        ((StreetSignBlock)ForgeBlocks.STREET_SIGN_STOP.get()).referenceItem = ForgeItems.STREET_SIGN_STOP_BLOCK_ITEM.get().getDefaultInstance();
        ((StreetSignBlock)ForgeBlocks.STREET_SIGN_YIELD.get()).referenceItem = ForgeItems.STREET_SIGN_YIELD_BLOCK_ITEM.get().getDefaultInstance();
        ((StreetSignBlock)ForgeBlocks.STREET_SIGN_DANGER.get()).referenceItem = ForgeItems.STREET_SIGN_DANGER_BLOCK_ITEM.get().getDefaultInstance();
        ((AbstractHandBlock)ForgeBlocks.HAND_BLOCK.get()).referenceItem = ForgeItems.HAND_ITEM.get().getDefaultInstance();
        ModItems.STREET_SIGN_DIO_BLOCK_ITEM = ForgeItems.STREET_SIGN_DIO_BLOCK_ITEM.get();
        ModItems.STREET_SIGN_RIGHT_BLOCK_ITEM = ForgeItems.STREET_SIGN_RIGHT_BLOCK_ITEM.get();
        ModItems.STREET_SIGN_STOP_BLOCK_ITEM = ForgeItems.STREET_SIGN_STOP_BLOCK_ITEM.get();
        ModItems.STREET_SIGN_YIELD_BLOCK_ITEM = ForgeItems.STREET_SIGN_YIELD_BLOCK_ITEM.get();
        ModItems.STREET_SIGN_DANGER_BLOCK_ITEM = ForgeItems.STREET_SIGN_DANGER_BLOCK_ITEM.get();
        ModItems.METEORITE = ForgeItems.METEORITE.get();
        ModItems.ANUBIS_2D = ForgeItems.ANUBIS_2D.get();
        ModItems.METEORITE_INGOT = ForgeItems.METEORITE_INGOT.get();
        ModItems.AJA = ForgeItems.AJA.get();
        ModItems.ULTRAVIOLET_BLASTER = ForgeItems.ULTRAVIOLET_BLASTER.get();
        ModItems.FANCY_LIGHTER = ForgeItems.FANCY_LIGHTER.get();
        ModItems.HAND = ForgeItems.HAND_ITEM.get();
        ModItems.LOCACACA_PIT = ForgeItems.LOCACACA_PIT.get();
        ModItems.LOCACACA = ForgeItems.LOCACACA.get();
        ModItems.LOCACACA_BRANCH = ForgeItems.LOCACACA_BRANCH.get();
        ModItems.NEW_LOCACACA = ForgeItems.NEW_LOCACACA.get();
        ModItems.LUCKY_LIPSTICK = ForgeItems.LUCKY_LIPSTICK.get();
        ModItems.SNAKE_SKIN = ForgeItems.SNAKE_SKIN.get();
        ModItems.SNAKE_SKIN_BOOTS = ForgeItems.SNAKE_SKIN_BOOTS.get();
        ModItems.SNAKE_OIL = ForgeItems.SNAKE_OIL.get();
        ModItems.PIRANHA_BUCKET = ForgeItems.PIRANHA_BUCKET.get();
        ModItems.PIRANHA = ForgeItems.PIRANHA.get();
        ModItems.COOKED_PIRANHA = ForgeItems.COOKED_PIRANHA.get();
        ModItems.MEMORY_PAWN = ForgeItems.MEMORY_PAWN.get();
        ModItems.MEMORY_KING = ForgeItems.MEMORY_KING.get();
        ModItems.MEMORY_QUEEN = ForgeItems.MEMORY_QUEEN.get();
        ModItems.MEMORY_BISHOP = ForgeItems.MEMORY_BISHOP.get();
        ModItems.MEMORY_ROOK = ForgeItems.MEMORY_ROOK.get();
        ModItems.MEMORY_KNIGHT = ForgeItems.MEMORY_KNIGHT.get();
        ModItems.MEMORY_PAWN_WHITE = ForgeItems.MEMORY_PAWN_WHITE.get();
        ModItems.MEMORY_KING_WHITE = ForgeItems.MEMORY_KING_WHITE.get();
        ModItems.MEMORY_QUEEN_WHITE = ForgeItems.MEMORY_QUEEN_WHITE.get();
        ModItems.MEMORY_BISHOP_WHITE = ForgeItems.MEMORY_BISHOP_WHITE.get();
        ModItems.MEMORY_ROOK_WHITE = ForgeItems.MEMORY_ROOK_WHITE.get();
        ModItems.MEMORY_KNIGHT_WHITE = ForgeItems.MEMORY_KNIGHT_WHITE.get();
        ModItems.EXP_BISHOP = ForgeItems.EXP_BISHOP.get();

        ModItems.BLANK_MASK = ForgeItems.BLANK_MASK.get();
        ModItems.RAT_MASK = ForgeItems.RAT_MASK.get();
        ModItems.KIRA_PART_FOUR_MASK = ForgeItems.KIRA_PART_FOUR_MASK.get();
        ModItems.KIRA_PART_EIGHT_MASK = ForgeItems.KIRA_PART_EIGHT_MASK.get();
        ModItems.KOSAKU_MASK = ForgeItems.KOSAKU_MASK.get();
        ModItems.KIRASAKU_MASK = ForgeItems.KIRASAKU_MASK.get();
        ModItems.HAYATO_KAWAJIRI_MASK = ForgeItems.HAYATO_KAWAJIRI_MASK.get();

        ModItems.IRON_BALL_CROSSBOW = ForgeItems.IRON_BALL_CROSSBOW.get();

        ModBlocks.OZON_BABY = ForgeBlocks.OZON_BABY.get();
        ModBlocks.OZON_BABY_BLOCK_ENTITY = ForgeBlocks.OZON_BABY_BLOCK_ENTITY.get();
        ModBlocks.GINKGO_LOG = ForgeBlocks.GINKGO_LOG.get();
        ModBlocks.GINKGO_PLANKS = ForgeBlocks.GINKGO_PLANKS.get();
        ModBlocks.GINKGO_LEAVES = ForgeBlocks.GINKGO_LEAVES.get();
        ModBlocks.GINKGO_WOOD = ForgeBlocks.GINKGO_WOOD.get();
        ModBlocks.STRIPPED_GINKGO_WOOD = ForgeBlocks.STRIPPED_GINKGO_WOOD.get();
        ModBlocks.STRIPPED_GINKGO_LOG = ForgeBlocks.STRIPPED_GINKGO_LOG.get();
        ModBlocks.GINKGO_SAPLING = ForgeBlocks.GINKGO_SAPLING.get();
        ModBlocks.GINKGO_DOOR = ForgeBlocks.GINKGO_DOOR.get();
        ModBlocks.FANCY_GINKGO_DOOR = ForgeBlocks.FANCY_GINKGO_DOOR.get();
        ModBlocks.GINKGO_SIGN = ForgeBlocks.GINKGO_SIGN.get();
        ModBlocks.GINKGO_WALL_SIGN = ForgeBlocks.GINKGO_WALL_SIGN.get();
        ModBlocks.GINKGO_HANGING_SIGN = ForgeBlocks.GINKGO_HANGING_SIGN.get();
        ModBlocks.GINKGO_WALL_HANGING_SIGN = ForgeBlocks.GINKGO_WALL_HANGING_SIGN.get();
        ModBlocks.GINKGO_TRAPDOOR = ForgeBlocks.GINKGO_TRAPDOOR.get();
        ModBlocks.AUTUMN_LEAVES = ForgeBlocks.AUTUMN_LEAVES.get();
        ModBlocks.GINKGO_STAIRS = ForgeBlocks.GINKGO_STAIRS.get();
        ModBlocks.GINKGO_SLAB = ForgeBlocks.GINKGO_SLAB.get();
        ModBlocks.GINKGO_FENCE = ForgeBlocks.GINKGO_FENCE.get();
        ModBlocks.GINKGO_FENCE_GATE = ForgeBlocks.GINKGO_FENCE_GATE.get();
        ModBlocks.GINKGO_PRESSURE_PLATE = ForgeBlocks.GINKGO_PRESSURE_PLATE.get();
        ModBlocks.GINKGO_BUTTON = ForgeBlocks.GINKGO_BUTTON.get();
        ModBlocks.GINKGO_FALLEN_LEAVES = ForgeBlocks.GINKGO_FALLEN_LEAVES.get();
        ModBlocks.DIVINATION_TABLE = ForgeBlocks.DIVINATION_TABLE.get();

        ModItems.CAT_REMAINS = ForgeItems.CAT_REMAINS.get();
        ModItems.OCELOT_REMAINS = ForgeItems.OCELOT_REMAINS.get();
        ModItems.PARROT_REMAINS = ForgeItems.PARROT_REMAINS.get();
        ModItems.CHICKEN_REMAINS = ForgeItems.CHICKEN_REMAINS.get();
        ModItems.DOG_REMAINS = ForgeItems.DOG_REMAINS.get();
        ModItems.AXOLOTL_REMAINS = ForgeItems.AXOLOTL_REMAINS.get();
        ModItems.POLAR_BEAR_REMAINS = ForgeItems.POLAR_BEAR_REMAINS.get();
        ModItems.MOOSHROOM_REMAINS = ForgeItems.MOOSHROOM_REMAINS.get();
        ModItems.GOAT_REMAINS = ForgeItems.GOAT_REMAINS.get();
        ModItems.LLAMA_REMAINS = ForgeItems.LLAMA_REMAINS.get();
        ModItems.SILVERFISH_REMAINS = ForgeItems.SILVERFISH_REMAINS.get();

        ModItems.MODIFICATION_MASK = ForgeItems.MODIFICATION_MASK.get();
        ModItems.SPEEDWAGON_MASK = ForgeItems.SPEEDWAGON_MASK.get();
        ModItems.SPEEDWAGON_FOUNDATION_MASK = ForgeItems.SPEEDWAGON_FOUNDATION_MASK.get();
        ModItems.STRAIZO_VAMPIRE_MASK = ForgeItems.STRAIZO_VAMPIRE_MASK.get();
        ModItems.JOTARO_MASK = ForgeItems.JOTARO_MASK.get();
        ModItems.JOTARO_4_MASK = ForgeItems.JOTARO_4_MASK.get();
        ModItems.JOTARO_6_MASK = ForgeItems.JOTARO_6_MASK.get();
        ModItems.GIORNO_MASK = ForgeItems.GIORNO_MASK.get();
        ModItems.GIORNO_BOSS_MASK = ForgeItems.GIORNO_BOSS_MASK.get();
        ModItems.DIAVOLO_MASK = ForgeItems.DIAVOLO_MASK.get();
        ModItems.BOSS_MASK = ForgeItems.BOSS_MASK.get();
        ModItems.DOPPIO_MASK = ForgeItems.DOPPIO_MASK.get();
        ModItems.DIO_MASK = ForgeItems.DIO_MASK.get();
        ModItems.KHAN_MASK = ForgeItems.KHAN_MASK.get();
        ModItems.GYRO_MASK = ForgeItems.GYRO_MASK.get();
        ModItems.SANDMAN_MASK = ForgeItems.SANDMAN_MASK.get();
        ModItems.SHADOW_DIO_MASK = ForgeItems.SHADOW_DIO_MASK.get();
        ModItems.DIO_VAMPIRE_MASK = ForgeItems.DIO_VAMPIRE_MASK.get();
        ModItems.GUCCIO_MASK = ForgeItems.GUCCIO_MASK.get();
        ModItems.ANASUI_MASK = ForgeItems.ANASUI_MASK.get();
        ModItems.FEM_ANASUI_MASK = ForgeItems.FEM_ANASUI_MASK.get();
        ModItems.ANAKISS_MASK = ForgeItems.ANAKISS_MASK.get();
        ModItems.BLACKMORE_MASK = ForgeItems.BLACKMORE_MASK.get();
        ModItems.ENYA_MASK = ForgeItems.ENYA_MASK.get();
        ModItems.DAIYA_MASK = ForgeItems.DAIYA_MASK.get();
        ModItems.DAIYA_2_MASK = ForgeItems.DAIYA_2_MASK.get();
        ModItems.ANASUI_MASK = ForgeItems.ANASUI_MASK.get();
        ModItems.ENYA_OVA_MASK = ForgeItems.ENYA_OVA_MASK.get();
        ModItems.VALENTINE_MASK = ForgeItems.VALENTINE_MASK.get();
        ModItems.JOSUKE_PART_EIGHT_MASK = ForgeItems.JOSUKE_PART_EIGHT_MASK.get();
        ModItems.YASUHO_HIROSE_MASK = ForgeItems.YASUHO_HIROSE_MASK.get();
        ModItems.MISTA_MASK = ForgeItems.MISTA_MASK.get();
        ModItems.NARANCIA_GHIRGA_MASK = ForgeItems.NARANCIA_GHIRGA_MASK.get();
        ModItems.FUGO_MASK = ForgeItems.FUGO_MASK.get();
        ModItems.FUGO_FEEDBACK_MASK = ForgeItems.FUGO_FEEDBACK_MASK.get();
        ModItems.GHIACCIO_MASK = ForgeItems.GHIACCIO_MASK.get();
        ModItems.AYA_MASK = ForgeItems.AYA_MASK.get();
        ModItems.AESTHETICIAN_MASK_1 = ForgeItems.AESTHETICIAN_MASK_1.get();
        ModItems.AESTHETICIAN_MASK_2 = ForgeItems.AESTHETICIAN_MASK_2.get();
        ModItems.AESTHETICIAN_MASK_3 = ForgeItems.AESTHETICIAN_MASK_3.get();
        ModItems.AESTHETICIAN_MASK_4 = ForgeItems.AESTHETICIAN_MASK_4.get();
        ModItems.AESTHETICIAN_MASK_5 = ForgeItems.AESTHETICIAN_MASK_5.get();
        ModItems.AESTHETICIAN_MASK_ZOMBIE = ForgeItems.AESTHETICIAN_MASK_ZOMBIE.get();
        ModItems.AVDOL_MASK = ForgeItems.AVDOL_MASK.get();
        ModItems.KAKYOIN_MASK = ForgeItems.KAKYOIN_MASK.get();
        ModItems.DIEGO_MASK = ForgeItems.DIEGO_MASK.get();
        ModItems.DIEGO_2_MASK = ForgeItems.DIEGO_2_MASK.get();
        ModItems.TIM_MASK = ForgeItems.TIM_MASK.get();
        ModItems.MAGENTA_MAGENTA_MASK = ForgeItems.MAGENTA_MAGENTA_MASK.get();
        ModItems.OYECOMOVA_MASK = ForgeItems.OYECOMOVA_MASK.get();
        ModItems.ABBACCHIO_MASK = ForgeItems.ABBACCHIO_MASK.get();
        ModItems.SHERIFF_MASK = ForgeItems.SHERIFF_MASK.get();
        ModItems.RINGO_MASK = ForgeItems.RINGO_MASK.get();
        ModItems.HATO_MASK = ForgeItems.HATO_MASK.get();
        ModItems.NORISUKE_MASK = ForgeItems.NORISUKE_MASK.get();
        ModItems.LAEM_MASK = ForgeItems.LAEM_MASK.get();
        ModItems.CIOCCOLATA_MASK = ForgeItems.CIOCCOLATA_MASK.get();
        ModItems.SHIZUKA_MASK = ForgeItems.SHIZUKA_MASK.get();
        ModItems.JOHNNY_MASK = ForgeItems.JOHNNY_MASK.get();
        ModItems.JOHNGALLIA_MASK = ForgeItems.JOHNGALLIA_MASK.get();
        ModItems.POLPO_MASK = ForgeItems.POLPO_MASK.get();
        ModItems.DOT_HAN_MASK = ForgeItems.DOT_HAN_MASK.get();
        ModItems.AVDUL_MASK = ForgeItems.AVDUL_MASK.get();
        ModItems.LUCY_MASK = ForgeItems.LUCY_MASK.get();
        ModItems.STEVEN_MASK = ForgeItems.STEVEN_MASK.get();
        ModItems.CHAKA_MASK = ForgeItems.CHAKA_MASK.get();
        ModItems.PAINTING_VAN_GOUGH = ForgeItems.PAINTING_VAN_GOUGH.get();
        ModItems.PAINTING_MONA_LISA = ForgeItems.PAINTING_MONA_LISA.get();
        ModItems.PAINTING_BIRTH_OF_VENUS = ForgeItems.PAINTING_BIRTH_OF_VENUS.get();
        ModItems.POCOLOCO_MASK = ForgeItems.POCOLOCO_MASK.get();
        ModItems.POLNAREFF_MASK = ForgeItems.POLNAREFF_MASK.get();
        ModItems.TONIO_MASK = ForgeItems.TONIO_MASK.get();
        ModItems.TONIO_MASK = ForgeItems.TONIO_MASK.get();
        ModItems.BLACK_POLNAREFF_MASK = ForgeItems.BLACK_POLNAREFF_MASK.get();
        ModItems.TERRIER_SPAWN_EGG = ForgeItems.TERRIER_SPAWN_EGG.get();
        ModItems.FALCON_SPAWN_EGG = ForgeItems.FALCON_SPAWN_EGG.get();
        ModItems.ZOMBIE_MINION_SPAWN_EGG = ForgeItems.ZOMBIE_MINION_SPAWN_EGG.get();
        ModItems.AESTHETICIAN_SPAWN_EGG = ForgeItems.AESTHETICIAN_SPAWN_EGG.get();
        ModItems.ZOMBIE_AESTHETICIAN_SPAWN_EGG = ForgeItems.ZOMBIE_AESTHETICIAN_SPAWN_EGG.get();
        ModItems.ANUBIS_GUARDIAN_SPAWN_EGG = ForgeItems.ANUBIS_GUARDIAN_SPAWN_EGG.get();
        ModItems.SNAKE_SPAWN_EGG = ForgeItems.SNAKE_SPAWN_EGG.get();
        ModItems.PIRANHA_SPAWN_EGG = ForgeItems.PIRANHA_SPAWN_EGG.get();
        ModItems.BUTTERFLY_SPAWN_EGG = ForgeItems.BUTTERFLY_SPAWN_EGG.get();
        ModItems.MUSIC_DISC_TORTURE_DANCE = ForgeItems.MUSIC_DISC_TORTURE_DANCE.get();
        ModItems.MUSIC_DISC_HALLELUJAH = ForgeItems.MUSIC_DISC_HALLELUJAH.get();
        ModItems.MUSIC_DISC_CHAKA_HFTF = ForgeItems.MUSIC_DISC_CHAKA_HFTF.get();
        ModItems.MUSIC_DISC_BUCCIARATI_PS2 = ForgeItems.MUSIC_DISC_BUCCIARATI_PS2.get();
        ModItems.ZOMBIE_HORSE_THREAD = ForgeItems.ZOMBIE_HORSE_THREAD.get();
        ModItems.ZOMBIE_HORSE_MURAL = ForgeItems.ZOMBIE_HORSE_MURAL.get();
        ModItems.PAINTING_ZOMBIE_HORSE = ForgeItems.PAINTING_ZOMBIE_HORSE.get();
        ModItems.PAINTING_SPIRAL = ForgeItems.PAINTING_SPIRAL.get();
        ModItems.STEEL_BALL = ForgeItems.STEEL_BALL.get();
        ModItems.WRECKING_BALL = ForgeItems.WRECKING_BALL.get();
        ModItems.RIGHT_EYE = ForgeItems.RIGHT_EYE.get();
        ModItems.FOG_BLOCK_ITEMS = ForgeCreativeTab.FOG_GROUP.get();

     //   ModItems.INTERDIMENSIONAL_KEY = ForgeItems.INTERDIMENSIONAL_KEY.get();

        ModItems.FLESH_BUCKET = ForgeItems.FLESH_BUCKET.get();

        ModItems.initializeVisageStore();

        BrewingRecipeRegistry.addRecipe(new ForgeBrewingRecipes(Potions.AWKWARD, ModItems.LOCACACA_PIT, ForgeItems.HEX_POTION.get()));
        BrewingRecipeRegistry.addRecipe(new ForgeBrewingRecipes(ForgeItems.HEX_POTION.get(), Items.REDSTONE, ForgeItems.HEX_POTION_EXTENDED.get()));
        BrewingRecipeRegistry.addRecipe(new ForgeBrewingRecipes(ForgeItems.HEX_POTION.get(), Items.GLOWSTONE_DUST, ForgeItems.HEX_POTION_STRONG.get()));


        ModParticles.HIT_IMPACT = ForgeParticles.HIT_IMPACT.get();
        ModParticles.MELTING = ForgeParticles.MELTING.get();
        ModParticles.BLOOD = ForgeParticles.BLOOD.get();
        ModParticles.SWEAT = ForgeParticles.SWEAT.get();
        ModParticles.BLUE_BLOOD = ForgeParticles.BLUE_BLOOD.get();
        ModParticles.SMALL_EXPLOSION = ForgeParticles.SMALL_EXPLOSION.get();
        ModParticles.ENDER_BLOOD = ForgeParticles.ENDER_BLOOD.get();
        ModParticles.POINTER = ForgeParticles.POINTER.get();
        ModParticles.POINTER_SOFT = ForgeParticles.POINTER_SOFT.get();
        ModParticles.AIR_CRACKLE = ForgeParticles.AIR_CRACKLE.get();
        ModParticles.HEARTBEAT = ForgeParticles.HEARTBEAT.get();
        ModParticles.MENACING = ForgeParticles.MENACING.get();
        ModParticles.VACUUM = ForgeParticles.VACUUM.get();
        ModParticles.FLASH = ForgeParticles.FLASH.get();
        ModParticles.ORANGE_FLAME = ForgeParticles.ORANGE_FLAME.get();
        ModParticles.BLUE_FLAME = ForgeParticles.BLUE_FLAME.get();
        ModParticles.PURPLE_FLAME = ForgeParticles.PURPLE_FLAME.get();
        ModParticles.GREEN_FLAME = ForgeParticles.GREEN_FLAME.get();
        ModParticles.DREAD_FLAME = ForgeParticles.DREAD_FLAME.get();
        ModParticles.CREAM_FLAME = ForgeParticles.CREAM_FLAME.get();
        ModParticles.FOG_CHAIN = ForgeParticles.FOG_CHAIN.get();
        ModParticles.STAR = ForgeParticles.STAR.get();
        ModParticles.HEART_ATTACK_MINI = ForgeParticles.HEART_ATTACK_MINI.get();
        ModParticles.ENERGY_DISTORTION = ForgeParticles.ENERGY_DISTORTION.get();
        ModParticles.PURPLE_STAR = ForgeParticles.PURPLE_STAR.get();
        ModParticles.BLUE_SPARKLE = ForgeParticles.BLUE_SPARKLE.get();
        ModParticles.UV_SPARKLE = ForgeParticles.UV_SPARKLE.get();
        ModParticles.RED_SPARKLE = ForgeParticles.RED_SPARKLE.get();
        ModParticles.ICE_SPARKLE = ForgeParticles.ICE_SPARKLE.get();
        ModParticles.VAMPIRE_AURA = ForgeParticles.VAMPIRE_AURA.get();
        ModParticles.PUNCH_IMPACT_A = ForgeParticles.PUNCH_IMPACT_A.get();
        ModParticles.PUNCH_IMPACT_B = ForgeParticles.PUNCH_IMPACT_B.get();
        ModParticles.PUNCH_IMPACT_C = ForgeParticles.PUNCH_IMPACT_C.get();
        ModParticles.SEX_PISTOL_KICK = ForgeParticles.SEX_PISTOL_KICK.get();
        ModParticles.GOLD_PUNCH_IMPACT_A = ForgeParticles.GOLD_PUNCH_IMPACT_A.get();
        ModParticles.GOLD_PUNCH_IMPACT_B = ForgeParticles.GOLD_PUNCH_IMPACT_B.get();
        ModParticles.GOLD_PUNCH_IMPACT_C = ForgeParticles.GOLD_PUNCH_IMPACT_C.get();
        ModParticles.REQUIEM_PUNCH_IMPACT_A = ForgeParticles.REQUIEM_PUNCH_IMPACT_A.get();
        ModParticles.REQUIEM_PUNCH_IMPACT_B = ForgeParticles.REQUIEM_PUNCH_IMPACT_B.get();
        ModParticles.REQUIEM_PUNCH_IMPACT_C = ForgeParticles.REQUIEM_PUNCH_IMPACT_C.get();
        ModParticles.DISC_STEAL_HIT = ForgeParticles.DISC_STEAL_HIT.get();
        ModParticles.PUNCH_MISS = ForgeParticles.PUNCH_MISS.get();
        ModParticles.BUBBLE_TRAIL = ForgeParticles.BUBBLE_TRAIL.get();
        ModParticles.WARDEN_CLOCK = ForgeParticles.WARDEN_CLOCK.get();
        ModParticles.CLOCK = ForgeParticles.CLOCK.get();
        ModParticles.RED_CLOCK = ForgeParticles.RED_CLOCK.get();
        ModParticles.GREEN_CLOCK = ForgeParticles.GREEN_CLOCK.get();
        ModParticles.ORANGE_CLOCK = ForgeParticles.ORANGE_CLOCK.get();
        ModParticles.TIME_EMBER = ForgeParticles.TIME_EMBER.get();
        ModParticles.MAGIC_HEART = ForgeParticles.MAGIC_HEART.get();
        ModParticles.QUESTION = ForgeParticles.QUESTION.get();
        ModParticles.ZAP = ForgeParticles.ZAP.get();
        ModParticles.BLUE_CLOCK = ForgeParticles.BLUE_CLOCK.get();
        ModParticles.CINDERELLA_GLOW = ForgeParticles.CINDERELLA_GLOW.get();
        ModParticles.PINK_SMOKE = ForgeParticles.PINK_SMOKE.get();
        ModParticles.BLOOD_MIST = ForgeParticles.BLOOD_MIST.get();
        ModParticles.BUBBLE_POP = ForgeParticles.BUBBLE_POP.get();
        ModParticles.PLUNDER = ForgeParticles.PLUNDER.get();
        ModParticles.MENGER = ForgeParticles.MENGER.get();
        ModParticles.FRICTIONLESS = ForgeParticles.FRICTIONLESS.get();
        ModParticles.EXCLAMATION = ForgeParticles.EXCLAMATION.get();
        ModParticles.BABY_CRACKLE = ForgeParticles.BABY_CRACKLE.get();
        ModParticles.COLD_CRACKLE = ForgeParticles.COLD_CRACKLE.get();
        ModParticles.MAGIC_DUST = ForgeParticles.MAGIC_DUST.get();
        ModParticles.BRIEF_MAGIC_DUST = ForgeParticles.BRIEF_MAGIC_DUST.get();
        ModParticles.D4C_LINES = ForgeParticles.D4C_LINES.get();
        ModParticles.STITCH = ForgeParticles.STITCH.get();
        ModParticles.ZOMBIE_STITCH = ForgeParticles.ZOMBIE_STITCH.get();
        ModParticles.OCCULT = ForgeParticles.OCCULT.get();
        ModParticles.AIRBUBBLE_PINK = ForgeParticles.AIRBUBBLE_PINK.get();
        ModParticles.AIRBUBBLE_GREEN = ForgeParticles.AIRBUBBLE_GREEN.get();
        ModParticles.AIRBUBBLE_CYAN = ForgeParticles.AIRBUBBLE_CYAN.get();
        ModParticles.AIRBUBBLE_BOMB = ForgeParticles.AIRBUBBLE_BOMB.get();
        ModParticles.AIRBUBBLE_YELLOW = ForgeParticles.AIRBUBBLE_YELLOW.get();
        ModParticles.ENERGY_RIPPLE_SURFACE = ForgeParticles.ENERGY_RIPPLE_SURFACE.get();
        ModParticles.ENERGY_RIPPLE = ForgeParticles.ENERGY_RIPPLE.get();
        ModParticles.WAKE_RIPPLE = ForgeParticles.WAKE_RIPPLE.get();
        ModParticles.DIVER_DOWN_FINAL = ForgeParticles.DIVER_DOWN_FINAL.get();
        ModParticles.RIBCAGE = ForgeParticles.RIBCAGE.get();
        ModParticles.HYPNO_SWIRL = ForgeParticles.HYPNO_SWIRL.get();
        ModParticles.TUSK_VORTEX = ForgeParticles.TUSK_VORTEX.get();
        ModParticles.METALLICA_NAIL = ForgeParticles.METALLICA_NAIL.get();
        ModParticles.METALLICA_RAZOR = ForgeParticles.METALLICA_RAZOR.get();
        ModParticles.METALLICA_SCISSORS = ForgeParticles.METALLICA_SCISSORS.get();
        ModParticles.METALLICA_A = ForgeParticles.METALLICA_A.get();
        ModParticles.METALLICA_B = ForgeParticles.METALLICA_B.get();
        ModParticles.METALLICA_C = ForgeParticles.METALLICA_C.get();
        ModParticles.METALLICA_D = ForgeParticles.METALLICA_D.get();
        ModParticles.METALLICA_FIELD_PNG = ForgeParticles.METALLICA_FIELD_PNG.get();
        ModParticles.MOLD_DUST = ForgeParticles.MOLD_DUST.get();
        ModParticles.MOLD = ForgeParticles.MOLD.get();
        ModParticles.RAGING_LIGHT = ForgeParticles.RAGING_LIGHT.get();
        ModParticles.ALLURING_LIGHT = ForgeParticles.ALLURING_LIGHT.get();
        ModParticles.SLIPSTREAM = ForgeParticles.SLIPSTREAM.get();
        ModParticles.DUST_CRUMBLE = ForgeParticles.DUST_CRUMBLE.get();
        ModParticles.FIRE_CRUMBLE = ForgeParticles.FIRE_CRUMBLE.get();
        ModParticles.SOUL_FIRE_CRUMBLE = ForgeParticles.SOUL_FIRE_CRUMBLE.get();
        ModParticles.ROAD_ROLLER_SCRAP = ForgeParticles.ROAD_ROLLER_SCRAP.get();
        ModParticles.ROAD_ROLLER_EXPLOSION = ForgeParticles.ROAD_ROLLER_EXPLOSION.get();
        ModParticles.ROAD_ROLLER_SMOKE = ForgeParticles.ROAD_ROLLER_SMOKE.get();
        ModParticles.TUSK_HOLE = ForgeParticles.TUSK_HOLE.get();
        ModParticles.GOLDEN_SPIRAL = ForgeParticles.GOLDEN_SPIRAL.get();
        ModParticles.INFINITE_SPIN = ForgeParticles.INFINITE_SPIN.get();
        ModParticles.KILLER_QUEEN_EXPLOSION = ForgeParticles.KILLER_QUEEN_EXPLOSION.get();
        ModParticles.TOOTH = ForgeParticles.TOOTH.get();
        ModParticles.BLACK_SABBATH_MOVING_RIPPLE = ForgeParticles.BLACK_SABBATH_MOVING_RIPPLE.get();
        ModParticles.BLACK_SABBATH_IDLE_RIPPLE = ForgeParticles.BLACK_SABBATH_IDLE_RIPPLE.get();
        ModParticles.PW_FIREBALL_EXPLOSION = ForgeParticles.PW_FIREBALL_EXPLOSION.get();
        ModParticles.PW_BLASTWAVE_EXPLOSION = ForgeParticles.PW_BLASTWAVE_EXPLOSION.get();
        ModParticles.PW_MUSHROOM_EXPLOSION = ForgeParticles.PW_MUSHROOM_EXPLOSION.get();
        ModParticles.PW_METEOR_WARNING = ForgeParticles.PW_METEOR_WARNING.get();
        ModParticles.PW_METEOR_WARNING_FAST = ForgeParticles.PW_METEOR_WARNING_FAST.get();
        ModParticles.HALLUCINATORY_ACID_DRIP = ForgeParticles.HALLUCINATORY_ACID_DRIP.get();
        ModParticles.PURPLE_HAZE_SMOKE = ForgeParticles.PURPLE_HAZE_SMOKE.get();
        ModParticles.PURPLE_HAZE_BLASTWAVE = ForgeParticles.PURPLE_HAZE_BLASTWAVE.get();
        ModParticles.DISTORTION_SMOKE = ForgeParticles.DISTORTION_SMOKE.get();
        ModParticles.PUZZLE_PARTICLE = ForgeParticles.PUZZLE_PARTICLE.get();
        ModParticles.VITAL_ESSENCE = ForgeParticles.VITAL_ESSENCE.get();
        ModParticles.GE_WAVE = ForgeParticles.GE_WAVE.get();
        ModParticles.GOLDEN_CLOUD = ForgeParticles.GOLDEN_CLOUD.get();
        ModParticles.GOLDEN_CLOUD_SMALL_A = ForgeParticles.GOLDEN_CLOUD_SMALL_A.get();
        ModParticles.GOLDEN_CLOUD_SMALL_B = ForgeParticles.GOLDEN_CLOUD_SMALL_B.get();
        ModParticles.GOLDEN_CLOUD_SMALL_C = ForgeParticles.GOLDEN_CLOUD_SMALL_C.get();
        ModParticles.GOLDEN_CLOUD_SMALL_D = ForgeParticles.GOLDEN_CLOUD_SMALL_D.get();
        ModParticles.GE_SKIN_CRACK = ForgeParticles.GE_SKIN_CRACK.get();
        ModParticles.REQUIEM_FLARE = ForgeParticles.REQUIEM_FLARE.get();
        ModParticles.AUTUMN_LEAVES = ForgeParticles.AUTUMN_LEAVES.get();
        ModParticles.GINKGO_LEAVES = ForgeParticles.GINKGO_LEAVES.get();
        ModParticles.RAIN_BUBBLE = ForgeParticles.RAIN_BUBBLE.get();
        ModParticles.RAIN_SHARD_1 = ForgeParticles.RAIN_SHARD_1.get();
        ModParticles.RAIN_SHARD_2 = ForgeParticles.RAIN_SHARD_2.get();
        ModParticles.RAIN_SHARD_3 = ForgeParticles.RAIN_SHARD_3.get();
        ModParticles.SIMPLE_RAINDROP = ForgeParticles.SIMPLE_RAINDROP.get();

        FireBlock fire = (FireBlock) Blocks.FIRE;
        ((IFireBlock) fire).roundabout$bootstrap();

        ModEffects.BLEED = ForgeEffects.BLEED.get();
        ModEffects.C_MOON_DAZE = ForgeEffects.C_MOON_DAZE.get();
        ModEffects.C_MOON_REPULSION = ForgeEffects.C_MOON_REPULSION.get();
        ModEffects.C_MOON_DISTORTION = ForgeEffects.C_MOON_DISTORTION.get();

        ModEffects.STITCHED = ForgeEffects.STITCHED.get();
        ModEffects.HEX = ForgeEffects.HEX.get();
        ModEffects.BANISH = ForgeEffects.BANISH.get();
        ModEffects.DOOMED = ForgeEffects.DOOMED.get();
        ModEffects.DOOM_IMMUNITY = ForgeEffects.DOOM_IMMUNITY.get();
        ModEffects.STAND_VIRUS = ForgeEffects.STAND_VIRUS.get();
        ModEffects.CAPTURING_LOVE = ForgeEffects.CAPTURING_LOVE.get();
        ModEffects.FACELESS = ForgeEffects.FACELESS.get();
        ModEffects.MELTING = ForgeEffects.MELTING.get();
        ModEffects.STAND_MELTING = ForgeEffects.STAND_MELTING.get();
        ModEffects.GRAVITY_FLIP = ForgeEffects.GRAVITY_FLIP.get();
        ModEffects.WARDING = ForgeEffects.WARDING.get();
        ModEffects.SINGE = ForgeEffects.SINGE.get();
        ModEffects.VAMPIRE_BLOOD = ForgeEffects.VAMPIRE_BLOOD.get();
        ModEffects.UNBALANCED = ForgeEffects.UNBALANCED.get();
        ModEffects.SWITCH = ForgeEffects.SWITCH.get();
        ModEffects.MOLD = ForgeEffects.MOLD.get();
        ModEffects.CRIPPLED = ForgeEffects.CRIPPLED.get();
        ModEffects.HALLUCINATION = ForgeEffects.HALLUCINATION.get();
        ModEffects.OLD = ForgeEffects.OLD.get();
        ModEffects.SLEEPING = ForgeEffects.SLEEPING.get();
        ModEffects.REFRESHED = ForgeEffects.REFRESHED.get();
        ModEffects.INFINITE_SPIN = ForgeEffects.INFINITE_SPIN.get();
        ModEffects.IMPRINTING = ForgeEffects.IMPRINTING.get();
        ModEffects.SWAPPED = ForgeEffects.SWAPPED.get();
        ModEffects.FORTIFICATION = ForgeEffects.FORTIFICATION.get();

        ModEffects.HAZE_VIRUS = ForgeEffects.HAZE_VIRUS.get();
        ModEffects.DISTORTION_VIRUS = ForgeEffects.DISTORTION_VIRUS.get();
        ModEffects.VIRUS_IMMUNITY = ForgeEffects.VIRUS_IMMUNITY.get();

        ModEffects.RECONSTRUCTION = ForgeEffects.RECONSTRUCTION.get();
        ModEffects.ATAXIA = ForgeEffects.ATAXIA.get();

        ModEntities.VAN_GOUGH_PAINTING = ForgeEntities.VAN_GOUGH_PAINTING.get();
        ModEntities.MONA_LISA_PAINTING = ForgeEntities.MONA_LISA_PAINTING.get();
        ModEntities.BIRTH_OF_VENUS_PAINTING = ForgeEntities.BIRTH_OF_VENUS_PAINTING.get();
        ModEntities.ZOMBIE_HORSE_MURAL = ForgeEntities.ZOMBIE_HORSE_MURAL.get();
        ModEntities.ZOMBIE_HORSE_PAINTING = ForgeEntities.ZOMBIE_HORSE_PAINTING.get();
        ModEntities.SPIRAL_PAINTING = ForgeEntities.SPIRAL_PAINTING.get();
        ModEntities.SPIN_MASTER = ForgeEntities.SPIN_MASTER.get();
        ModEntities.THE_WORLD = ForgeEntities.THE_WORLD.get();
        ModEntities.THE_WORLD_ULTIMATE = ForgeEntities.THE_WORLD_ULTIMATE.get();
        ModEntities.KING_CRIMSON = ForgeEntities.KING_CRIMSON.get();
        ModEntities.WHITESNAKE = ForgeEntities.WHITESNAKE.get();
        ModEntities.C_MOON = ForgeEntities.C_MOON.get();
        ModEntities.C_MOON_INVERTED_BLOCK = ForgeEntities.C_MOON_INVERTED_BLOCK.get();
        ModEntities.C_MOON_GRAVITY_GLYPH = ForgeEntities.C_MOON_GRAVITY_GLYPH.get();

        ModEntities.HALLUCINATORY_ACID_PROJECTILE = ForgeEntities.HALLUCINATORY_ACID_PROJECTILE.get();
        ModEntities.D4C = ForgeEntities.D4C.get();
        ModEntities.D4C_OLD = ForgeEntities.D4C_OLD.get();
        ModEntities.D4C_OLDER = ForgeEntities.D4C_OLDER.get();
        ModEntities.D4C_ULTIMATE = ForgeEntities.D4C_ULTIMATE.get();
        ModEntities.D4C_DG13 = ForgeEntities.D4C_DG13.get();
        ModEntities.KING_CRIMSON_REAPER = ForgeEntities.KING_CRIMSON_REAPER.get();
        ModEntities.TERRIER_DOG = ForgeEntities.TERRIER_DOG.get();
        ModEntities.FALCON = ForgeEntities.FALCON.get();
        ModEntities.PLANKTON_COLONY = ForgeEntities.PLANKTON_COLONY.get();
        ModEntities.SNAKE = ForgeEntities.SNAKE.get();
        ModEntities.PIRANHA = ForgeEntities.PIRANHA.get();
        ModEntities.BUTTERFLY = ForgeEntities.BUTTERFLY.get();
        ModEntities.ZOMBIEFISH = ForgeEntities.ZOMBIEFISH.get();
        ModEntities.ANUBIS_GUARDIAN = ForgeEntities.ANUBIS_GUARDIAN.get();
        ModEntities.STAR_PLATINUM = ForgeEntities.STAR_PLATINUM.get();
        ModEntities.JUSTICE = ForgeEntities.JUSTICE.get();
        ModEntities.MAGICIANS_RED = ForgeEntities.MAGICIANS_RED.get();
        ModEntities.MAGICIANS_RED_OVA = ForgeEntities.MAGICIANS_RED_OVA.get();
        ModEntities.SURVIVOR = ForgeEntities.SURVIVOR.get();
        ModEntities.CREAM = ForgeEntities.CREAM.get();
        ModEntities.GREEN_DAY = ForgeEntities.GREEN_DAY.get();
        ModEntities.GREEN_DAY_BETA = ForgeEntities.GREEN_DAY_BETA.get();
        ModEntities.RATT = ForgeEntities.RATT.get();
        ModEntities.REDD = ForgeEntities.REDD.get();
        ModEntities.CHAIR_RATT = ForgeEntities.CHAIR_RAT.get();
        ModEntities.FLESH_PILE = ForgeEntities.FLESH_PILE.get();
        ModEntities.PURPLE_HAZE = ForgeEntities.PURPLE_HAZE.get();
        ModEntities.SOFT_AND_WET = ForgeEntities.SOFT_AND_WET.get();
        ModEntities.SOFT_AND_WET_KING = ForgeEntities.SOFT_AND_WET_KING.get();
        ModEntities.SOFT_AND_WET_DROWNED = ForgeEntities.SOFT_AND_WET_DROWNED.get();
        ModEntities.SOFT_AND_WET_DEBUT = ForgeEntities.SOFT_AND_WET_DEBUT.get();
        ModEntities.SOFT_AND_WET_KILLER_QUEEN = ForgeEntities.SOFT_AND_WET_KILLER_QUEEN.get();
        ModEntities.KILLER_QUEEN = ForgeEntities.KILLER_QUEEN.get();
        ModEntities.MADE_IN_HEAVEN = ForgeEntities.MADE_IN_HEAVEN.get();
        ModEntities.JUMPIN_JACK_FLASH = ForgeEntities.JUMPIN_JACK_FLASH.get();
        ModEntities.JJF_PROJECTILE = ForgeEntities.JJF_PROJECTILE.get();
        ModEntities.JJF_GUNPOWDER_CLOUD = ForgeEntities.JJF_GUNPOWDER_CLOUD.get();
        ModEntities.JJF_SPIT = ForgeEntities.JJF_SPIT.get();
        ModEntities.BLOCK_BOMB = ForgeEntities.BLOCK_BOMB.get();
        ModEntities.SHEER_HEART_ATTACK = ForgeEntities.SHEER_HEART_ATTACK.get();
        ModEntities.CINDERELLA = ForgeEntities.CINDERELLA.get();
        ModEntities.CALIFORNIA_KING_BED = ForgeEntities.CALIFORNIA_KING_BED.get();
        ModEntities.OZON_BABY = ForgeEntities.OZON_BABY.get();
        ModEntities.PEARL_JAM = ForgeEntities.PEARL_JAM.get();
        ModEntities.PLANET_WAVES = ForgeEntities.PLANET_WAVES.get();
        ModEntities.PLANET_WAVES_SPARTA = ForgeEntities.PLANET_WAVES_SPARTA.get();
        ModEntities.PLANET_WAVES_COSMIC = ForgeEntities.PLANET_WAVES_COSMIC.get();
        ModEntities.PLANET_WAVES_EXILED = ForgeEntities.PLANET_WAVES_EXILED.get();
        ModEntities.PLANET_WAVES_COCONUT = ForgeEntities.PLANET_WAVES_COCONUT.get();
        ModEntities.TWO_HUNDRED_BALLOONS = ForgeEntities.TWO_HUNDRED_BALLOONS.get();
        ModEntities.MANHATTAN_TRANSFER = ForgeEntities.MANHATTAN_TRANSFER.get();
        ModEntities.POLLINATION_TRANSFER = ForgeEntities.POLLINATION_TRANSFER.get();
        ModEntities.BLAZE_TRANSFER = ForgeEntities.BLAZE_TRANSFER.get();
        ModEntities.BLACK_SABBATH = ForgeEntities.BLACK_SABBATH.get();
        ModEntities.BEACH_SABBATH = ForgeEntities.BEACH_SABBATH.get();
        ModEntities.SANTA_SABBATH = ForgeEntities.SANTA_SABBATH.get();
        ModEntities.COWBOY_SABBATH = ForgeEntities.COWBOY_SABBATH.get();
        ModEntities.GRABBED_MOB_SOUL = ForgeEntities.GRABBED_MOB_SOUL.get();
        ModEntities.GRABBED_PLAYER_SOUL = ForgeEntities.GRABBED_PLAYER_SOUL.get();
        ModEntities.GRABBED_PLAYER_SOUL_SLIM = ForgeEntities.GRABBED_PLAYER_SOUL_SLIM.get();
        ModEntities.GRABBED_MANDOM = ForgeEntities.GRABBED_MANDOM.get();
        ModEntities.GRABBED_HEY_YA = ForgeEntities.GRABBED_HEY_YA.get();
        ModEntities.WALKING_HEART = ForgeEntities.WALKING_HEART.get();
        ModEntities.JUSTICE_PIRATE = ForgeEntities.JUSTICE_PIRATE.get();
        ModEntities.DARK_MIRAGE = ForgeEntities.DARK_MIRAGE.get();
        ModEntities.KING_NOTHING = ForgeEntities.KING_NOTHING.get();
        ModEntities.TRACKING_CLOUD = ForgeEntities.TRACKING_CLOUD.get();
        ModEntities.TUSK_A1 = ForgeEntities.TUSK_A1.get();
        ModEntities.TUSK_A2 = ForgeEntities.TUSK_A2.get();
        ModEntities.TUSK_A3 = ForgeEntities.TUSK_A3.get();
        ModEntities.TUSK_A4 = ForgeEntities.TUSK_A4.get();
        ModEntities.ANUBIS = ForgeEntities.ANUBIS.get();
        ModEntities.STAR_PLATINUM_BASEBALL = ForgeEntities.STAR_PLATINUM_BASEBALL.get();
        ModEntities.DIVER_DOWN = ForgeEntities.DIVER_DOWN.get();
        ModEntities.DIVER_DOWN_BETA = ForgeEntities.DIVER_DOWN_BETA.get();
        ModEntities.DIVER_DOWN_WORLD = ForgeEntities.DIVER_DOWN_WORLD.get();
        ModEntities.DIVER_DROWNED = ForgeEntities.DIVER_DROWNED.get();
        ModEntities.DIVER_KICK = ForgeEntities.DIVER_KICK.get();
        ModEntities.BONE_PROJECTILE = ForgeEntities.BONE_PROJECTILE.get();
        ModEntities.GOLD_EXPERIENCE = ForgeEntities.GOLD_EXPERIENCE.get();
        ModEntities.GOLD_EXPERIENCE_REQUIEM = ForgeEntities.GOLD_EXPERIENCE_REQUIEM.get();
        ModEntities.GOLD_EXPERIENCE_BETA = ForgeEntities.GOLD_EXPERIENCE_BETA.get();
        ModEntities.GOLD_EXPERIENCE_REQUIEM_DEIMOS = ForgeEntities.GOLD_EXPERIENCE_REQUIEM_DEIMOS.get();
        ModEntities.GE_BRAMBLE = ForgeEntities.GE_BRAMBLE.get();
        ModEntities.GE_THORN = ForgeEntities.GE_THORN.get();
        ModEntities.GE_BAT = ForgeEntities.GE_BAT.get();
        ModEntities.GE_FROG = ForgeEntities.GE_FROG.get();
        ModEntities.GE_BEE = ForgeEntities.GE_BEE.get();
        ModEntities.GE_FISH = ForgeEntities.GE_FISH.get();
        ModEntities.GE_FOX = ForgeEntities.GE_FOX.get();
        ModEntities.GE_SNAKE = ForgeEntities.GE_SNAKE.get();
        ModEntities.GE_PIRANHA = ForgeEntities.GE_PIRANHA.get();
        ModEntities.GE_BUTTERFLY = ForgeEntities.GE_BUTTERFLY.get();
        ModEntities.SILVER_CHARIOT = ForgeEntities.SILVER_CHARIOT.get();
        ModEntities.SILVER_CHARIOT_PHARAOH = ForgeEntities.SILVER_CHARIOT_PHARAOH.get();
        ModEntities.SILVER_CHARIOT_ANUBIS = ForgeEntities.SILVER_CHARIOT_ANUBIS.get();
        ModEntities.SILVER_CHARIOT_SWORD_PROJECTILE = ForgeEntities.SILVER_CHARIOT_SWORD_PROJECTILE.get();
        ModEntities.SILVER_CHARIOT_RAPIER_PLATFORM = ForgeEntities.SILVER_CHARIOT_RAPIER_PLATFORM.get();
        ModEntities.SC_MOUNT = ForgeEntities.SC_MOUNT.get();
        ModEntities.THROWN_HARPOON = ForgeEntities.THROWN_HARPOON.get();
        ModEntities.BLADED_BOWLER_HAT = ForgeEntities.BLADED_BOWLER_HAT.get();
        ModEntities.STEEL_BALL_PROJECTILE = ForgeEntities.STEEL_BALL_PROJECTILE.get();
        ModEntities.WRECKING_BALL_PROJECTILE = ForgeEntities.WRECKING_BALL_PROJECTILE.get();
        ModEntities.WRECKING_BALL_SATELLITE = ForgeEntities.WRECKING_BALL_SATELLITE.get();
        ModEntities.SPIN_THROWN_ITEM = ForgeEntities.SPIN_THROWN_ITEM.get();
        ModEntities.CARVED_BALL = ForgeEntities.CARVED_BALL.get();
        ModEntities.AIR_LENS = ForgeEntities.AIR_LENS.get();
        ModEntities.SPIN_DASH_VIBRATION = ForgeEntities.SPIN_DASH_VIBRATION.get();
        ModEntities.BALL_BREAKER = ForgeEntities.BALL_BREAKER.get();
        ModEntities.ROUNDABOUT_BULLET_ENTITY = ForgeEntities.ROUNDABOUT_BULLET_ENTITY.get();
        ModEntities.BAD_COMPANY_BULLET_ENTITY = ForgeEntities.BAD_COMPANY_BULLET_ENTITY.get();
        ModEntities.THROWN_KNIFE = ForgeEntities.THROWN_KNIFE.get();
        ModEntities.BLOCK_WALL = ForgeEntities.BLOCK_WALL.get();
        ModEntities.BALLOON_BLOCK = ForgeEntities.BALLOON_BLOCK.get();
        ModEntities.PARALLEL_CHEST = ForgeEntities.PARALLEL_CHEST.get();
        ModEntities.D4C_BLOCK = ForgeEntities.D4C_BLOCK.get();
        ModEntities.FALLING_BANNER = ForgeEntities.FALLING_BANNER.get();
        ModEntities.STRAY_CAT = ForgeEntities.STRAY_CAT.get();
        ModEntities.STEP_RULE = ForgeEntities.STEP_RULE.get();
        ModEntities.METALLICA_KNIFE = ForgeEntities.METALLICA_KNIFE.get();
        ModEntities.RATT_DART = ForgeEntities.RATT_DART.get();
        ModEntities.BAD_COMPANY_TANK_MISSEL_ENTITY = ForgeEntities.BAD_COMPANY_TANK_MISSEL_ENTITY.get();
        ModEntities.POISON_LLAMA_SPIT = ForgeEntities.POISON_LLAMA_SPIT.get();
        ModEntities.THROWN_MATCH = ForgeEntities.THROWN_MATCH.get();
        ModEntities.STRAY_CAT_AIRBUBBLE = ForgeEntities.STRAY_CAT_AIRBUBBLE.get();
        ModEntities.THROWN_WATER_BOTTLE = ForgeEntities.THROWN_WATER_BOTTLE.get();
        ModEntities.CROSSFIRE_HURRICANE = ForgeEntities.CROSSFIRE_HURRICANE.get();
        ModEntities.LIFE_TRACKER = ForgeEntities.LIFE_TRACKER.get();
        ModEntities.STAND_FIREBALL = ForgeEntities.STAND_FIREBALL.get();
        ModEntities.PW_BIG_METEOR = ForgeEntities.PW_BIG_METEOR.get();
        ModEntities.PW_METEOR = ForgeEntities.PW_METEOR.get();
        ModEntities.PW_BIG_STAR = ForgeEntities.PW_BIG_STAR.get();
        ModEntities.PW_STAR = ForgeEntities.PW_STAR.get();
        ModEntities.COLD_TWISTER = ForgeEntities.COLD_TWISTER.get();
        ModEntities.GENTLY_WEEPS = ForgeEntities.GENTLY_WEEPS.get();
        ModEntities.EVIL_AURA_PROJECTILE = ForgeEntities.EVIL_AURA_PROJECTILE.get();
        ModEntities.RIPPER_EYES_PROJECTILE = ForgeEntities.RIPPER_EYES_PROJECTILE.get();
        ModEntities.ULTRAVIOLET_PROJECTILE = ForgeEntities.ULTRAVIOLET_PROJECTILE.get();
        ModEntities.COLD_BLAST_PROJECTILE = ForgeEntities.COLD_BLAST_PROJECTILE.get();
        ModEntities.GASOLINE_CAN = ForgeEntities.GASOLINE_CAN.get();
        ModEntities.GASOLINE_SPLATTER = ForgeEntities.GASOLINE_SPLATTER.get();
        ModEntities.BLOOD_SPLATTER = ForgeEntities.BLOOD_SPLATTER.get();
        ModEntities.BANANA_PEEL = ForgeEntities.BANANA_PEEL.get();
        ModEntities.STAND_ARROW = ForgeEntities.STAND_ARROW.get();
        ModEntities.TOTEM_OF_DOOM = ForgeEntities.TOTEM_OF_DOOM.get();
        ModEntities.BOMB_PLANTED_ARROW = ForgeEntities.BOMB_PLANTED_ARROW.get();
        ModEntities.BOMB_PLANTED_SPECTRAL_ARROW = ForgeEntities.BOMB_PLANTED_SPECTRAL_ARROW.get();
        ModEntities.BOMB_PLANTED_ENDERPEARL = ForgeEntities.BOMB_PLANTED_ENDERPEARL.get();
        ModEntities.IRON_BALL = ForgeEntities.IRON_BALL.get();
        ModEntities.ROAD_ROLLER_ENTITY = ForgeEntities.ROAD_ROLLER_ENTITY.get();
        ModEntities.SEPERATED_LEGS = ForgeEntities.SEPERATED_LEGS.get();
        ModEntities.SEPERATED_ARM = ForgeEntities.SEPERATED_ARM.get();
        ModEntities.SEPERATED_ARM_SLIM = ForgeEntities.SEPERATED_ARM_SLIM.get();
        ModEntities.LEFT_SEPERATED_ARM = ForgeEntities.LEFT_SEPERATED_ARM.get();
        ModEntities.LEFT_SEPERATED_ARM_SLIM = ForgeEntities.LEFT_SEPERATED_ARM_SLIM.get();
        ModEntities.MOLD_SPORES = ForgeEntities.MOLD_SPORE.get();
        ModEntities.PURPLE_SMOKE = ForgeEntities.PURPLE_SMOKE.get();
        ModEntities.VIRUS_SPIT = ForgeEntities.VIRUS_SPIT.get();

        ModEntities.THROWN_OBJECT = ForgeEntities.THROWN_OBJECT.get();
        ModEntities.RETURNING_OBJECT = ForgeEntities.RETURNING_OBJECT.get();
        ModEntities.THROWN_ANUBIS = ForgeEntities.THROWN_ANUBIS.get();
        ModEntities.CONCEALED_FLAME_OBJECT = ForgeEntities.CONCEALED_FLAME_OBJECT.get();
        ModEntities.GROUND_HURRICANE = ForgeEntities.GROUND_HURRICANE.get();
        ModEntities.GROUND_BUBBLE = ForgeEntities.GROUND_BUBBLE.get();
        ModEntities.PLUNDER_BUBBLE = ForgeEntities.PLUNDER_BUBBLE.get();
        ModEntities.EXPLOSIVE_BUBBLE = ForgeEntities.EXPLOSIVE_BUBBLE.get();
        ModEntities.ITEM_LAUNCHING_BUBBLE_ENTITY = ForgeEntities.ITEM_LAUNCHING_BUBBLE_ENTITY.get();
        ModEntities.GO_BEYOND = ForgeEntities.GO_BEYOND.get();
        ModEntities.ENCASEMENT_BUBBLE = ForgeEntities.ENCASEMENT_BUBBLE.get();
        ModEntities.CINDERELLA_VISAGE_DISPLAY = ForgeEntities.CINDERELLA_VISAGE_DISPLAY.get();
        ModEntities.ANUBIS_POSSESSOR = ForgeEntities.ANUBIS_POSSESSOR.get();
        ModEntities.COMMAND_DISC_POSSESSION = ForgeEntities.COMMAND_DISC_POSSESSION.get();
        ModEntities.ANUBIS_SLIPSTREAM = ForgeEntities.ANUBIS_SLIPSTREAM.get();
        ModEntities.TUSK_NAIL = ForgeEntities.TUSK_NAIL.get();
        ModEntities.TUSK_HOLE = ForgeEntities.TUSK_HOLE.get();
        ModEntities.PH_CAPSULE = ForgeEntities.PH_CAPSULE.get();
        ModEntities.CTR_BARRIER = ForgeEntities.CTR_BARRIER.get();

        ModEntities.BAD_COMPANY_SOLDIER = ForgeEntities.BAD_COMPANY_SOLDIER.get();
        ModEntities.BAD_COMPANY_TANK = ForgeEntities.BAD_COMPANY_TANK.get();
        ModEntities.BAD_COMPANY_PLANE = ForgeEntities.BAD_COMPANY_PLANE.get();

        ModEntities.FALLEN_ZOMBIE = ForgeEntities.FALLEN_ZOMBIE.get();
        ModEntities.FALLEN_SKELETON = ForgeEntities.FALLEN_SKELETON.get();
        ModEntities.FALLEN_SPIDER = ForgeEntities.FALLEN_SPIDER.get();
        ModEntities.FALLEN_VILLAGER = ForgeEntities.FALLEN_VILLAGER.get();
        ModEntities.FALLEN_CREEPER = ForgeEntities.FALLEN_CREEPER.get();
        ModEntities.FALLEN_PHANTOM = ForgeEntities.FALLEN_PHANTOM.get();

        ModEntities.VILLAGER_MINION = ForgeEntities.VILLAGER_MINION.get();
        ModEntities.OCELOT_MINION = ForgeEntities.OCELOT_MINION.get();
        ModEntities.DOG_MINION = ForgeEntities.DOG_MINION.get();
        ModEntities.PARROT_MINION = ForgeEntities.PARROT_MINION.get();
        ModEntities.CHICKEN_MINION = ForgeEntities.CHICKEN_MINION.get();
        ModEntities.AXOLOTL_MINION = ForgeEntities.AXOLOTL_MINION.get();


        ModEntities.OVA_ENYA = ForgeEntities.OVA_ENYA.get();
        ModEntities.ENYA = ForgeEntities.ENYA.get();
        ModEntities.JOTARO = ForgeEntities.JOTARO.get();
        ModEntities.KIRA4 = ForgeEntities.KIRA4.get();
        ModEntities.PUCCI = ForgeEntities.PUCCI.get();
        ModEntities.DIO = ForgeEntities.DIO.get();
        ModEntities.PARALLEL_DIEGO = ForgeEntities.PARALLEL_DIEGO.get();
        ModEntities.JOSUKE_PART_EIGHT = ForgeEntities.JOSUKE_PART_EIGHT.get();
        ModEntities.AVDOL = ForgeEntities.AVDOL.get();
        ModEntities.AYA = ForgeEntities.AYA.get();
        ModEntities.AESTHETICIAN = ForgeEntities.AESTHETICIAN.get();
        ModEntities.ZOMBIE_AESTHETICIAN = ForgeEntities.ZOMBIE_AESTHETICIAN.get();
        ModEntities.POCOLOCO = ForgeEntities.POCOLOCO.get();
        ModEntities.GUCCIO = ForgeEntities.GUCCIO.get();
        ModEntities.RINGO = ForgeEntities.RINGO.get();
        ModEntities.HATO = ForgeEntities.HATO.get();
        ModEntities.NORISUKE = ForgeEntities.NORISUKE.get();
        ModEntities.SHIZUKA = ForgeEntities.SHIZUKA.get();
        ModEntities.CHAKA = ForgeEntities.CHAKA.get();
        ModEntities.VALENTINE = ForgeEntities.VALENTINE.get();
        ModEntities.STEVE_NPC = ForgeEntities.STEVE_NPC.get();
        ModEntities.ALEX_NPC = ForgeEntities.ALEX_NPC.get();
        ModEntities.MODIFIED_NPC = ForgeEntities.MODIFIED_NPC.get();
        ModEntities.MODIFIED_NPC = ForgeEntities.MODIFIED_NPC.get();
        ModEntities.FOG_CLONE = ForgeEntities.FOG_CLONE.get();
        ModEntities.FAKE_ITEM = ForgeEntities.FAKE_ITEM.get();
        ModEntities.BOMB_PLANTED_ITEM = ForgeEntities.BOMB_PLANTED_ITEM.get();
        ModEntities.KING_CRIMSON_CLONE = ForgeEntities.KING_CRIMSON_CLONE.get();
        ModEntities.D4C_CLONE = ForgeEntities.D4C_CLONE.get();
        ModEntities.LIFE_PUNCH_CLONE = ForgeEntities.LIFE_PUNCH_CLONE.get();
        ModEntities.KING_CRIMSON_PROJECTION = ForgeEntities.KING_CRIMSON_PROJECTION.get();
        ModEntities.DNA_CREATION_SPAWNER = ForgeEntities.DNA_CREATION_SPAWNER.get();
        ModEntities.GINKGO_BOAT = ForgeEntities.GINKGO_BOAT.get();
        ModEntities.GINKGO_CHEST_BOAT = ForgeEntities.GINKGO_CHEST_BOAT.get();

        ForgeItems.assignStupidForge();
        ConfigManager.loadBlacklists2();
        ConfigManager.loadFoodClear();
        ConfigManager.foodParticleParser();
        MinecraftForge.EVENT_BUS.addListener(ForgeEvents::onVillagerTrades);
    }
    private static void addSupportedBlocks(BlockEntityType<?> type, Block... blocks) {
        AccessBlockEntityType accessor = (AccessBlockEntityType) type;

        Set<Block> validBlocks = new HashSet<>(
                accessor.roundabout$getValidBlocks()
        );

        Collections.addAll(validBlocks, blocks);

        accessor.roundabout$setValidBlocks(validBlocks);
    }
    /**
    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            PacketHandler.register();
        });
    }
    */
}
