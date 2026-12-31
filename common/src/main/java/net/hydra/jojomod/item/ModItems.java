package net.hydra.jojomod.item;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.VisageStoreEntry;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ComposterBlock;

import java.util.ArrayList;
import java.util.List;

public class ModItems {
    public static Item CURSED_BONE;
    public static Item GREEN_BABY;
    public static Item STAND_DISC_C_MOON;
    public static Item MAX_STAND_DISC_C_MOON;


    // 'refreshed' effect durations for foods.
    public static final int CHAMOMILE_DURATION = 62;
    public static final int MINT_DURATION = 62;
    public static final int TEA_DURATION = 375;

    public static Item STAND_ARROW;
    public static Item STAND_BEETLE_ARROW;
    public static Item WORTHY_ARROW;
    public static Item STAND_ARROW_SHARD;
    public static Item STAND_DISC_STAR_PLATINUM;
    public static Item MAX_STAND_DISC_STAR_PLATINUM;
    public static Item STAND_DISC_THE_WORLD;
    public static Item MAX_STAND_DISC_THE_WORLD;
    public static Item STAND_DISC_WHITESNAKE;
    public static Item MAX_STAND_DISC_WHITESNAKE;
    public static Item STAND_DISC_JUSTICE;
    public static Item MAX_STAND_DISC_JUSTICE;
    public static Item MAX_STAND_DISC_MAGICIANS_RED;
    public static Item STAND_DISC_MAGICIANS_RED;
    public static Item STAND_DISC_D4C;
    public static Item ANUBIS_2D;
    public static Item MAX_STAND_DISC_D4C;

    public static Item STAND_DISC_KING_CRIMSON;
    public static Item MAX_STAND_DISC_KING_CRIMSON;

    public static Item STAND_DISC_JJF;
    public static Item MAX_STAND_DISC_JJF;
    public static Item STAND_DISC_RATT;
    public static Item MAX_STAND_DISC_RATT;
    public static Item STAND_DISC_ANUBIS;
    public static Item MAX_STAND_DISC_ANUBIS;
    public static Item STAND_DISC_PURPLE_HAZE;
    public static Item MAX_STAND_DISC_PURPLE_HAZE;
    public static Item STAND_DISC_WALKING_HEART;
    public static Item MAX_STAND_DISC_WALKING_HEART;
    public static Item STAND_DISC_GREEN_DAY;
    public static Item MAX_STAND_DISC_GREEN_DAY;
    public static Item STAND_DISC_MADE_IN_HEAVEN;
    public static Item MAX_STAND_DISC_MADE_IN_HEAVEN;
    public static Item STAND_DISC_OASIS;
    public static Item MAX_STAND_DISC_OASIS;
    public static Item STAND_DISC_SOFT_AND_WET;
    public static Item MAX_STAND_DISC_SOFT_AND_WET;
    public static Item STAND_DISC_WHITE_ALBUM;
    public static Item MAX_STAND_DISC_WHITE_ALBUM;
    public static Item STAND_DISC_TUSK;
    public static Item MAX_STAND_DISC_TUSK;
    public static Item STAND_DISC_KILLER_QUEEN;
    public static Item MAX_STAND_DISC_KILLER_QUEEN;
    public static Item STAND_DISC_BAD_COMPANY;
    public static Item MAX_STAND_DISC_BAD_COMPANY;
    public static Item STAND_DISC_PLANET_WAVES;
    public static Item MAX_STAND_DISC_PLANET_WAVES;
    public static Item STAND_DISC_TWO_HUNDRED_BALLOONS;
    public static Item MAX_STAND_DISC_TWO_HUNDRED_BALLOONS;
    public static Item STAND_DISC_CINDERELLA;
    public static Item STAND_DISC_CALIFORNIA_KING_BED;
    public static Item STAND_DISC_MANHATTAN_TRANSFER;
    public static Item STAND_DISC_BLACK_SABBATH;
    public static Item STAND_DISC_PEARL_JAM;
    public static Item STAND_DISC_CATCH_THE_RAINBOW;
    public static Item STAND_DISC_HEY_YA;
    public static Item STAND_DISC_MANDOM;
    public static Item STAND_DISC_SURVIVOR;
    public static Item STAND_DISC_ACHTUNG;
    public static Item STAND_DISC_OZON_BABY;
    public static Item STAND_DISC_CENTURY_BOY;
    public static Item STAND_DISC_LYIN_EYES;
    public static Item STAND_DISC_DIVER_DOWN;
    public static Item MAX_STAND_DISC_DIVER_DOWN;
    public static Item STAND_DISC_GOLD_EXPERIENCE;
    public static Item MAX_STAND_DISC_GOLD_EXPERIENCE;
    public static Item CREATIVE_STAND_DISC_GER;
    public static Item STAND_DISC_SILVER_CHARIOT;
    public static Item MAX_STAND_DISC_SILVER_CHARIOT;
    public static Item STAND_DISC_METALLICA;
    public static Item MAX_STAND_DISC_METALLICA;
    public static Item STAND_DISC_CREAM;
    public static Item MAX_STAND_DISC_CREAM;
    public static Item STAND_DISC_SEX_PISTOLS;
    public static Item STAND_DISC_EMPEROR;
    public static Item MAX_STAND_DISC_EMPEROR;
    public static Item STAND_DISC_KING_NOTHING;
    public static Item STAND_DISC;
    public static Item SIGHT_DISC;
    public static Item MEMORY_DISC;
    public static Item HEARING_DISC;
    public static Item JUMP_BACK_COMMAND_DISC;
    public static Item ATTACK_COMMAND_DISC;
    public static Item FORGET_COMMAND_DISC;
    public static Item EXPLOSIVE_COMMAND_DISC;
    public static Item HALLUCINATORY_ACID_HEIGHT_1;
    public static Item HALLUCINATORY_ACID_HEIGHT_2;
    public static Item HALLUCINATORY_ACID_HEIGHT_3;
    public static Item HALLUCINATORY_ACID_HEIGHT_4;
    public static Item HALLUCINATORY_ACID_WALL;
    public static Item PUCCI_MASK;
    public static Item PUCCI_MANGA_MASK;
    public static Item STREET_SIGN_DIO_BLOCK_ITEM;
    public static Item STREET_SIGN_RIGHT_BLOCK_ITEM;
    public static Item STREET_SIGN_STOP_BLOCK_ITEM;
    public static Item STREET_SIGN_YIELD_BLOCK_ITEM;
    public static Item STREET_SIGN_DANGER_BLOCK_ITEM;
    public static Item LOCACACA_PIT;
    public static Item LOCACACA;
    public static Item LOCACACA_BRANCH;
    public static Item NEW_LOCACACA;
    public static Item COFFEE_GUM;
    public static Item CHAMOMILE_SEEDS;
    public static Item MINT_SEEDS;
    public static Item CHAMOMILE;
    public static Item MINT;
    public static Item HERB_TEA;
    public static Item METEORITE;
    public static Item METEORITE_INGOT;
    public static Item TERRIER_SPAWN_EGG;
    public static Item FALCON_SPAWN_EGG;
    public static Item ZOMBIE_MINION_SPAWN_EGG;
    public static Item AESTHETICIAN_SPAWN_EGG;
    public static Item ZOMBIE_AESTHETICIAN_SPAWN_EGG;
    public static Item ANUBIS_GUARDIAN_SPAWN_EGG;
    public static Item SNAKE_SPAWN_EGG;
    public static Item PIRANHA_SPAWN_EGG;
    public static Item BUTTERFLY_SPAWN_EGG;
    public static Item SNAKE_SKIN;
    public static Item SNAKE_OIL;
    public static Item SNAKE_SKIN_BOOTS;
    public static Item PIRANHA_BUCKET;
    public static Item PIRANHA;
    public static Item COOKED_PIRANHA;
    public static Item ROAD_ROLLER;

    public static Item IRON_BALL_CROSSBOW;

    public static Item OZON_BABY;
    public static Item GINKGO_LOG;
    public static Item GINKGO_PLANKS;
    public static Item GINKGO_LEAVES;
    public static Item GINKGO_WOOD;
    public static Item STRIPPED_GINKGO_WOOD;
    public static Item STRIPPED_GINKGO_LOG;
    public static Item GINKGO_SAPLING;
    public static Item GINKGO_DOOR;
    public static Item FANCY_GINKGO_DOOR;
    public static Item GINKGO_SIGN;
    public static Item GINKGO_HANGING_SIGN;
    public static Item GINKGO_TRAPDOOR;
    public static Item AUTUMN_LEAVES;
    public static Item GINKGO_STAIRS;
    public static Item GINKGO_SLAB;
    public static Item GINKGO_FENCE;
    public static Item GINKGO_FENCE_GATE;
    public static Item GINKGO_PRESSURE_PLATE;
    public static Item GINKGO_BUTTON;
    public static Item GINKGO_FALLEN_LEAVES;
    public static Item DIVINATION_TABLE;
    public static Item SUPERFLY_BLOCK;

    public static Item CAT_REMAINS;
    public static Item OCELOT_REMAINS;
    public static Item PARROT_REMAINS;
    public static Item CHICKEN_REMAINS;
    public static Item DOG_REMAINS;
    public static Item AXOLOTL_REMAINS;
    public static Item POLAR_BEAR_REMAINS;
    public static Item MOOSHROOM_REMAINS;
    public static Item GOAT_REMAINS;
    public static Item LLAMA_REMAINS;
    public static Item SILVERFISH_REMAINS;

    public static Item AJA;

    public static Item KNIFE;
    public static Item KNIFE_BUNDLE;

    public static Item MATCH;
    public static Item MATCH_BUNDLE;

    public static Item HAIRSPRAY;

    public static Item FANCY_LIGHTER;
    public static Item HAND;

    public static Item GASOLINE_CAN;
    public static Item GASOLINE_BUCKET;
    public static Item LUCK_SWORD;
    public static Item LUCK_UPGRADE;
    public static Item EXECUTION_UPGRADE;
    public static Item OCCULT_CHARGE;
    public static Item TOTEM_OF_DOOM;

    public static Item HARPOON;
    public static Item SCISSORS;
    public static Item SACRIFICIAL_DAGGER;
    public static Item BOWLER_HAT;
    public static Item EXECUTIONER_AXE;
    public static Item BODY_BAG;
    public static Item CREATIVE_BODY_BAG;
    public static Item WOODEN_GLAIVE;
    public static Item STONE_GLAIVE;
    public static Item IRON_GLAIVE;
    public static Item GOLDEN_GLAIVE;
    public static Item DIAMOND_GLAIVE;
    public static Item NETHERITE_GLAIVE;

    public static Item WOODEN_WAR_HAMMER;
    public static Item STONE_WAR_HAMMER;
    public static Item IRON_WAR_HAMMER;
    public static Item GOLDEN_WAR_HAMMER;
    public static Item DIAMOND_WAR_HAMMER;
    public static Item NETHERITE_WAR_HAMMER;

    public static Item MUSIC_DISC_TORTURE_DANCE;
    public static Item MUSIC_DISC_HALLELUJAH;
    public static Item MUSIC_DISC_CHAKA_HFTF;
    public static Item MUSIC_DISC_BUCCIARATI_PS2;
    public static Item LUCKY_LIPSTICK;

    public static Item MEMORY_PAWN;
    public static Item MEMORY_BISHOP;
    public static Item MEMORY_KNIGHT;
    public static Item MEMORY_ROOK;
    public static Item MEMORY_KING;
    public static Item MEMORY_QUEEN;
    public static Item MEMORY_PAWN_WHITE;
    public static Item MEMORY_BISHOP_WHITE;
    public static Item MEMORY_KNIGHT_WHITE;
    public static Item MEMORY_ROOK_WHITE;
    public static Item MEMORY_KING_WHITE;
    public static Item MEMORY_QUEEN_WHITE;
    public static Item EXP_BISHOP;

    public static Item BLANK_MASK;
    public static Item RAT_MASK;
    public static Item MODIFICATION_MASK;
    public static Item GIORNO_MASK;
    public static Item NARANCIA_GHIRGA_MASK;
    public static Item GIORNO_BOSS_MASK;
    public static Item DIAVOLO_MASK;
    public static Item DOPPIO_MASK;
    public static Item KHAN_MASK;
    public static Item BOSS_MASK;
    public static Item TIM_MASK;
    public static Item MAGENTA_MAGENTA_MASK;
    public static Item SANDMAN_MASK;
    public static Item JOTARO_MASK;
    public static Item JOTARO_4_MASK;
    public static Item JOTARO_6_MASK;
    public static Item DIO_MASK;
    public static Item GYRO_MASK;
    public static Item SHADOW_DIO_MASK;
    public static Item DIO_VAMPIRE_MASK;
    public static Item STRAIZO_VAMPIRE_MASK;
    public static Item SPEEDWAGON_MASK;
    public static Item SPEEDWAGON_FOUNDATION_MASK;
    public static Item ENYA_MASK;
    public static Item ENYA_OVA_MASK;
    public static Item AVDOL_MASK;
    public static Item KAKYOIN_MASK;
    public static Item DIEGO_MASK;
    public static Item DIEGO_2_MASK;
    public static Item VALENTINE_MASK;
    public static Item SHERIFF_MASK;
    public static Item JOSUKE_PART_EIGHT_MASK;
    public static Item KIRA_PART_FOUR_MASK;
    public static Item KIRA_PART_EIGHT_MASK;
    public static Item KOSAKU_MASK;
    public static Item FUGO_MASK;
    public static Item FUGO_FEEDBACK_MASK;
    public static Item KIRASAKU_MASK;
    public static Item HAYATO_KAWAJIRI_MASK;
    public static Item AYA_MASK;
    public static Item MISTA_MASK;
    public static Item OYECOMOVA_MASK;
    public static Item ABBACCHIO_MASK;
    public static Item GHIACCIO_MASK;
    public static Item JOHNNY_MASK;
    public static Item JOHNGALLIA_MASK;
    public static Item POLPO_MASK;
    public static Item DOT_HAN_MASK;
    public static Item AVDUL_MASK;
    public static Item LUCY_MASK;
    public static Item STEVEN_MASK;
    public static Item AESTHETICIAN_MASK_1;
    public static Item AESTHETICIAN_MASK_2;
    public static Item AESTHETICIAN_MASK_3;
    public static Item AESTHETICIAN_MASK_4;
    public static Item AESTHETICIAN_MASK_5;
    public static Item AESTHETICIAN_MASK_ZOMBIE;
    public static Item POCOLOCO_MASK;
    public static Item POLNAREFF_MASK;
    public static Item BLACK_POLNAREFF_MASK;
    public static Item RINGO_MASK;
    public static Item ANASUI_MASK;
    public static Item FEM_ANASUI_MASK;
    public static Item ANAKISS_MASK;
    public static Item BLACKMORE_MASK;
    public static Item GUCCIO_MASK;
    public static Item HATO_MASK;
    public static Item NORISUKE_MASK;
    public static Item SHIZUKA_MASK;
    public static Item CHAKA_MASK;
    public static Item DAIYA_MASK;
    public static Item DAIYA_2_MASK;
    public static Item LAEM_MASK;
    public static Item YASUHO_HIROSE_MASK;
    public static Item CIOCCOLATA_MASK;
    public static Item TONIO_MASK;
    public static Item INTERDIMENSIONAL_KEY;

    public static Item ANUBIS_ITEM;

    public static Item STRAY_CAT_ANIME;
    public static Item STRAY_CAT_MANGA;

    public static Item SNUBNOSE_REVOLVER;
    public static Item SNUBNOSE_AMMO;

    public static Item TOMMY_GUN;
    public static Item TOMMY_AMMO;

    public static Item COLT_REVOLVER;

    public static Item JACKAL_RIFLE;
    public static Item SNIPER_AMMO;

    public static Item BERETTA_PISTOL;
    public static Item PISTOL_AMMO;

    public static Item PAINTING_VAN_GOUGH;
    public static Item PAINTING_MONA_LISA;
    public static Item PAINTING_BIRTH_OF_VENUS;
    public static Item PAINTING_ZOMBIE_HORSE;
    public static Item PAINTING_SPIRAL;

    public static Item ZOMBIE_HORSE_MURAL;

    public static Item RIGHT_EYE;

    public static Item STEEL_BALL;
    public static Item WRECKING_BALL;

    public static Item ULTRAVIOLET_BLASTER;
    public static Item FLESH_BUCKET;
    public static Item CHERRIES;
    public static Item ZOMBIE_HORSE_THREAD;

    public static Item BANANA;
    public static Item BANANA_PEEL;

    public static Item GINKGO_BOAT;
    public static Item GINKGO_CHEST_BOAT;

    public static CreativeModeTab FOG_BLOCK_ITEMS;

    public static ArrayList<StandDiscItem> STAND_ARROW_POOL = Lists.newArrayList();
    public static ArrayList<StandDiscItem> STAND_ARROW_SECONDARY_STAND_POOL = Lists.newArrayList();
    public static ArrayList<StandDiscItem> STAND_ARROW_POOL_FOR_MOBS = Lists.newArrayList();
    public static ArrayList<StandDiscItem> STAND_ARROW_POOL_FOR_HUMANOID_MOBS = Lists.newArrayList();
    public static ArrayList<VisageStoreEntry> VISAGE_STORE_ENTRIES = Lists.newArrayList();

    public static List<StandDiscItem> getStandArrowPool() {
        List<StandDiscItem> pool = new ArrayList<>(STAND_ARROW_POOL);
        var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
        if (Boolean.TRUE.equals(settings.whitesnakeArrowMainPool)) addArrowDisc(pool, STAND_DISC_WHITESNAKE);
        if (settings.cMoonArrowMainPool) addArrowDisc(pool, STAND_DISC_C_MOON);
        return pool;
    }

    private static void addArrowDisc(List<StandDiscItem> pool, Item item) {
        if (item instanceof StandDiscItem disc && disc.standPowers.isStandEnabled() && !pool.contains(disc)) {
            pool.add(disc);
        }
    }

    public static ArrayList<StandDiscItem> getPoolForMob(LivingEntity LE){
        if (MainUtil.isHumanoid(LE))
            return STAND_ARROW_POOL_FOR_HUMANOID_MOBS;
        return STAND_ARROW_POOL_FOR_MOBS;
    }

    public static ArrayList<VisageStoreEntry> getVisageStore(){
        if (VISAGE_STORE_ENTRIES == null){
            VISAGE_STORE_ENTRIES = Lists.newArrayList();
        }
        return VISAGE_STORE_ENTRIES;
    }
    public static void initializeVisageStore(){
        int page = 0;
        addToVisageStore(LUCKY_LIPSTICK,page,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.levelCostLipstick,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.emeraldCostLipstick);
        addToVisageStore(BLANK_MASK,page,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.levelCostGlassVisage,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.emeraldCostGlassVisage);
        addToVisageStore(MODIFICATION_MASK,page,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.levelCostModificationVisage,
                ClientNetworking.getAppropriateConfig().cinderellaSettings.emeraldCostModificationVisage);
        int characterCostExp = ClientNetworking.getAppropriateConfig().cinderellaSettings.levelCostCharacterVisage;
        int characterCostEmerald = ClientNetworking.getAppropriateConfig().cinderellaSettings.emeraldCostCharacterVisage;
        //37 67 -34 + Each page can contain 5x5 masks.
        page++; // 14 / 25
        addToVisageStore(SPEEDWAGON_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DIO_VAMPIRE_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(STRAIZO_VAMPIRE_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(JOTARO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(AVDOL_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KAKYOIN_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(SPEEDWAGON_FOUNDATION_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DIO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(SHADOW_DIO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(ENYA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(CHAKA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KHAN_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(POLNAREFF_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(BLACK_POLNAREFF_MASK,page, characterCostExp, characterCostEmerald);

        page++; // 25 / 25 FULL
        addToVisageStore(JOTARO_4_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(AYA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KIRA_PART_FOUR_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KIRASAKU_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KOSAKU_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(HAYATO_KAWAJIRI_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(GIORNO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(GIORNO_BOSS_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(NARANCIA_GHIRGA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(POLPO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(MISTA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(ABBACCHIO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(FUGO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(FUGO_FEEDBACK_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(GHIACCIO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(BOSS_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DIAVOLO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DOPPIO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(CIOCCOLATA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(JOTARO_6_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(JOHNGALLIA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(ANASUI_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(FEM_ANASUI_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(ANAKISS_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(GUCCIO_MASK,page, characterCostExp, characterCostEmerald);

        page++; // 17 / 25
        addToVisageStore(JOHNNY_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(GYRO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(LUCY_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(STEVEN_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DIEGO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DIEGO_2_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(SANDMAN_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(POCOLOCO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(OYECOMOVA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(TIM_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(SHERIFF_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(RINGO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(MAGENTA_MAGENTA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(VALENTINE_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DOT_HAN_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(AVDUL_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(BLACKMORE_MASK,page, characterCostExp, characterCostEmerald);
//        addToVisageStore(TONIO_MASK,page, characterCostExp, characterCostEmerald);

        page++; // 8 / 25
        addToVisageStore(JOSUKE_PART_EIGHT_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(YASUHO_HIROSE_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DAIYA_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(DAIYA_2_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(HATO_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(NORISUKE_MASK,page, characterCostExp, characterCostEmerald);
        addToVisageStore(KIRA_PART_EIGHT_MASK, page, characterCostExp, characterCostEmerald);
        addToVisageStore(LAEM_MASK,page, characterCostExp, characterCostEmerald);
        if (ClientNetworking.getAppropriateConfig().cinderellaSettings.enableJojoveinVisagesInShop){
            page++;
            addToVisageStore(SHIZUKA_MASK,page, characterCostExp, characterCostEmerald);
        }
        ComposterBlock.COMPOSTABLES.put(LOCACACA_PIT, 0.3f);
        ComposterBlock.COMPOSTABLES.put(NEW_LOCACACA, 0.65f);
        ComposterBlock.COMPOSTABLES.put(LOCACACA, 0.65f);
    }
    public static void addToVisageStore(Item item, int page, int costL, int costE){
        VISAGE_STORE_ENTRIES.add(new VisageStoreEntry(item.getDefaultInstance(), page, costL, costE));
    }
    public static void addToVisageStore(ItemStack item, int page, int costL, int costE){
        VISAGE_STORE_ENTRIES.add(new VisageStoreEntry(item, page, costL, costE));
    }

    /// Registers a stand disc and a max stand disc by the powers and base disc item name.
    /// @param powers The stand powers. Usually from new Powers(null);
    /// @param itemName The stand disc name. An example being "the_world_disc"
    /// @return Returns a list of the items created. First index is the regular stand disc, second being maximum.
    public static <T extends StandPowers> List<Item> registerStand(T powers, String itemName)
    {
        return registerStand(powers, itemName, true);
    }

    /// Registers a stand disc (and a max stand disc when requested) by the powers and base disc item name.
    /// @param powers The stand powers. Usually from new Powers(null);
    /// @param itemName The stand disc name. An example being "the_world_disc"
    /// @return Returns a list of the items created. First index is the regular stand disc, second being maximum.
    public static <T extends StandPowers> List<Item> registerStand(T powers, String itemName, boolean maxDisc)
    {
        Item.Properties properties = new Item.Properties().stacksTo(1);
        List<Item> discs = new ArrayList<>();

        discs.add(
                registerItem(itemName, new StandDiscItem(properties, powers))
        );

        if (maxDisc)
            discs.add(
                    registerItem("max_"+itemName, new MaxStandDiscItem(properties, powers, (StandDiscItem) discs.get(0)))
            );

        return discs;
    }

    /// Registers a stand disc and a max stand disc by the powers and base disc item name.
    /// @param powers The stand powers. Usually from new Powers(null);
    /// @param itemLocation The stand disc name. An example being <code>new ResourceLocation(Roundabout.MOD_ID, "the_world_disc")</code>
    /// @return Returns a list of the items created. First index is the regular stand disc, second being maximum.
    public static <T extends StandPowers> List<Item> registerStand(T powers, ResourceLocation itemLocation)
    {
        return registerStand(powers, itemLocation, true);
    }

    /// Registers a stand disc (and a max stand disc when requested) by the powers and base disc item name.
    /// @param powers The stand powers. Usually from new Powers(null);
    /// @param itemLocation The stand disc location. An example being <code>new ResourceLocation(Roundabout.MOD_ID, "the_world_disc")</code>
    /// @return Returns a list of the items created. First index is the regular stand disc, second being maximum.
    public static <T extends StandPowers> List<Item> registerStand(T powers, ResourceLocation itemLocation, boolean maxDisc)
    {
        Item.Properties properties = new Item.Properties().stacksTo(1);
        List<Item> discs = new ArrayList<>();

        discs.add(
                registerItem(itemLocation, new StandDiscItem(properties, powers))
        );

        if (maxDisc)
        {
            ResourceLocation maxLocation = new ResourceLocation(itemLocation.getNamespace(), "max_" + itemLocation.getPath());
            discs.add(
                    registerItem(maxLocation, new MaxStandDiscItem(properties, powers, (StandDiscItem) discs.get(0)))
            );
        }

        return discs;
    }

    private static Item registerItem(String name, Item item){
        return Registry.register(BuiltInRegistries.ITEM, Roundabout.location(name), item);
    }

    private static Item registerItem(ResourceLocation location, Item item){
        return Registry.register(BuiltInRegistries.ITEM, location, item);
    }
}
