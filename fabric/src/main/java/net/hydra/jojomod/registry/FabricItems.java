package net.hydra.jojomod.registry;

import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.block.handBlock.AbstractHandBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.StreetSignBlock;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.powers.visagedata.*;
import net.hydra.jojomod.event.powers.visagedata.aesthetician.*;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.item.corpse_parts.RightEyeCorpsePart;
import net.hydra.jojomod.item.paintings.*;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.item.CommandDiscItem;
import net.hydra.jojomod.item.HearingDiscItem;
import net.hydra.jojomod.item.MemoryDiscItem;
import net.hydra.jojomod.item.SightDiscItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;

public class FabricItems {
    public static final Item TALL_GREEN_BABY_SAPLING = Registry.register(BuiltInRegistries.ITEM,
            Roundabout.location("tall_green_baby_sapling"), new DoubleHighBlockItem(FabricBlocks.TALL_GREEN_BABY_SAPLING,
                    new Item.Properties()));

    public static Item STAND_ARROW = registerItem("stand_arrow", new StandArrowItem(new Item.Properties().stacksTo(1).durability(5)));
    public static Item STAND_BEETLE_ARROW = registerItem("stand_beetle_arrow", new StandArrowItem(new Item.Properties().stacksTo(1).durability(5)));
    public static Item WORTHY_ARROW = registerItem("worthy_arrow", new WorthyArrowItem(new Item.Properties().stacksTo(1)));
    public static Item STAND_ARROW_SHARD = registerItem("stand_arrow_shard", new StandArrowShardItem(new Item.Properties().stacksTo(1).durability(1)));
    public static Item STAND_DISC_STAR_PLATINUM = registerItem("star_platinum_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersStarPlatinum(null)));
    public static Item MAX_STAND_DISC_STAR_PLATINUM = registerItem("max_star_platinum_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersStarPlatinum(null)));
    public static Item STAND_DISC_THE_WORLD = registerItem("the_world_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersTheWorld(null)));
    public static Item MAX_STAND_DISC_MAGICIANS_RED = registerItem("max_magicians_red_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersMagiciansRed(null)));
    public static Item STAND_DISC_MAGICIANS_RED = registerItem("magicians_red_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMagiciansRed(null)));
    public static Item MAX_STAND_DISC_THE_WORLD = registerItem("max_the_world_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersTheWorld(null)));
    public static Item STAND_DISC_D4C = registerItem("d4c_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null)));
    public static Item MAX_STAND_DISC_D4C = registerItem("max_d4c_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null)));
    public static Item STAND_DISC_SEX_PISTOLS = registerItem("sex_pistols_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSexPistols(null)));
    public static Item STAND_DISC_JUSTICE = registerItem("justice_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersJustice(null)));
    public static Item MAX_STAND_DISC_JUSTICE= registerItem("max_justice_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersJustice(null)));
    public static Item STAND_DISC_KING_NOTHING = registerItem("king_nothing_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKingNothing(null)));

    /*public static Item STAND_DISC_D4C = registerItem("d4c_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null)));
    public static Item MAX_STAND_DISC_D4C = registerItem("max_d4c_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null))); */

    public static Item STAND_DISC_GREEN_DAY = registerItem("green_day_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersGreenDay(null)));
    public static Item MAX_STAND_DISC_GREEN_DAY = registerItem("max_green_day_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersGreenDay(null)));

    public static Item STAND_DISC_MADE_IN_HEAVEN = registerItem("made_in_heaven_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMadeInHeaven(null)));
    public static Item MAX_STAND_DISC_MADE_IN_HEAVEN = registerItem("max_made_in_heaven_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersMadeInHeaven(null)));

    public static Item STAND_DISC_RATT = registerItem("ratt_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersRatt(null)));
    public static Item MAX_STAND_DISC_RATT = registerItem("max_ratt_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersRatt(null)));

    public static Item STAND_DISC_PURPLE_HAZE = registerItem("purple_haze_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPurpleHaze(null)));
    public static Item MAX_STAND_DISC_PURPLE_HAZE = registerItem("max_purple_haze_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersPurpleHaze(null)));

    public static Item STAND_DISC_KING_CRIMSON = registerItem("king_crimson_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKingCrimson(null)));
    public static Item MAX_STAND_DISC_KING_CRIMSON = registerItem("max_king_crimson_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersKingCrimson(null)));
    public static final Item STAND_DISC_JJF = registerItem("jumpin_jack_flash_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersJumpinJackFlash(null)));
    public static final Item MAX_STAND_DISC_JJF = registerItem("max_jumpin_jack_flash_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersJumpinJackFlash(null)));

    public static final Item CURSED_BONE = registerItem("cursed_bone",
            new ItemNameBlockItem(FabricBlocks.CURSED_SAPLING, new Item.Properties()));
    public static final Item GREEN_BABY = registerItem("green_baby", new GreenBabyItem(new Item.Properties().stacksTo(1)));
    public static final Item STAND_DISC_C_MOON = registerItem("c_moon_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCMoon(null)));
    public static final Item MAX_STAND_DISC_C_MOON = registerItem("max_c_moon_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersCMoon(null), (StandDiscItem) STAND_DISC_C_MOON));

    public static final Item STAND_DISC_WHITESNAKE = registerItem("whitesnake_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersWhitesnake(null)));
    public static final Item MAX_STAND_DISC_WHITESNAKE = registerItem("max_whitesnake_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersWhitesnake(null)));
    public static final Item SIGHT_DISC = registerItem("sight_disc",
            new SightDiscItem(new Item.Properties().stacksTo(1)));
    public static final Item MEMORY_DISC = registerItem("memory_disc",
            new MemoryDiscItem(new Item.Properties().stacksTo(1)));
    public static final Item HEARING_DISC = registerItem("hearing_disc",
            new HearingDiscItem(new Item.Properties().stacksTo(1)));
    public static final Item JUMP_BACK_COMMAND_DISC = registerItem("jump_back_command_disc",
            new CommandDiscItem(new Item.Properties().durability(3), CommandDiscItem.Command.JUMP_BACK));
    public static final Item ATTACK_COMMAND_DISC = registerItem("attack_command_disc",
            new CommandDiscItem(new Item.Properties().durability(3), CommandDiscItem.Command.ATTACK));
    public static final Item FORGET_COMMAND_DISC = registerItem("forget_command_disc",
            new CommandDiscItem(new Item.Properties().durability(3), CommandDiscItem.Command.FORGET));
    public static final Item EXPLOSIVE_COMMAND_DISC = registerItem("explosive_command_disc",
            new CommandDiscItem(new Item.Properties().durability(3), CommandDiscItem.Command.EXPLOSIVE));
    public static final Item HALLUCINATORY_ACID_HEIGHT_1 = registerItem("hallucinatory_acid_height_1",
            new HallucinatoryAcidDebugItem(FabricBlocks.HALLUCINATORY_ACID, 1, new Item.Properties()));
    public static final Item HALLUCINATORY_ACID_HEIGHT_2 = registerItem("hallucinatory_acid_height_2",
            new HallucinatoryAcidDebugItem(FabricBlocks.HALLUCINATORY_ACID, 2, new Item.Properties()));
    public static final Item HALLUCINATORY_ACID_HEIGHT_3 = registerItem("hallucinatory_acid_height_3",
            new HallucinatoryAcidDebugItem(FabricBlocks.HALLUCINATORY_ACID, 3, new Item.Properties()));
    public static final Item HALLUCINATORY_ACID_HEIGHT_4 = registerItem("hallucinatory_acid_height_4",
            new HallucinatoryAcidDebugItem(FabricBlocks.HALLUCINATORY_ACID, 4, new Item.Properties()));
    public static final Item HALLUCINATORY_ACID_WALL = registerItem("hallucinatory_acid_wall",
            new BlockItem(FabricBlocks.HALLUCINATORY_ACID_WALL, new Item.Properties()));
    public static final Item PUCCI_MASK = registerItem("pucci_mask",
            new MaskItem(new Item.Properties().stacksTo(1), new PucciVisage(null)));
    public static final Item PUCCI_MANGA_MASK = registerItem("pucci_manga_mask",
            new MaskItem(new Item.Properties().stacksTo(1), new PucciMangaVisage(null)));
    public static final Item KIRA_PART_FOUR_MASK = registerItem("kira_part_four_mask",
            new MaskItem(new Item.Properties().stacksTo(1), new KiraPartFourVisage(null)));
    public static final Item KOSAKU_MASK = registerItem("kosaku_mask",
        new MaskItem(new Item.Properties().stacksTo(1), new KosakuVisage(null)));
    public static final Item FUGO_MASK = registerItem("pannacotta_fugo_mask",
        new MaskItem(new Item.Properties().stacksTo(1), new FugoVisage(null)));
    public static final Item FUGO_FEEDBACK_MASK = registerItem("pannacotta_fugo_feedback_mask",
        new MaskItem(new Item.Properties().stacksTo(1), new FugoFeedbackVisage(null)));
    public static final Item KIRASAKU_MASK = registerItem("kirasaku_mask",
        new MaskItem(new Item.Properties().stacksTo(1), new KirasakuVisage(null)));
    public static final Item HAYATO_KAWAJIRI_MASK = registerItem("hayato_kawajiri_mask",
            new MaskItem(new Item.Properties().stacksTo(1), new HayatoVisage(null)));

    public static Item STAND_DISC_ANUBIS = registerItem("anubis_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersAnubis(null)));
    public static Item MAX_STAND_DISC_ANUBIS = registerItem("max_anubis_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersAnubis(null)));

    public static Item STAND_DISC_WHITE_ALBUM = registerItem("white_album_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersWhiteAlbum(null)));
    public static Item MAX_STAND_DISC_WHITE_ALBUM = registerItem("max_white_album_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersWhiteAlbum(null)));

    public static Item STAND_DISC_TUSK = registerItem("tusk_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersTusk(null)));
    public static Item MAX_STAND_DISC_TUSK = registerItem("max_tusk_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersTusk(null)));

    public static Item STAND_DISC_METALLICA = registerItem("metallica_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMetallica(null)));
    public static Item MAX_STAND_DISC_METALLICA = registerItem("max_metallica_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersMetallica(null)));

    public static Item STAND_DISC_OASIS = registerItem("oasis_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersOasis(null)));
    public static Item MAX_STAND_DISC_OASIS = registerItem("max_oasis_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersOasis(null)));

    public static Item STAND_DISC_SOFT_AND_WET = registerItem("soft_and_wet_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSoftAndWet(null)));
    public static Item MAX_STAND_DISC_SOFT_AND_WET = registerItem("max_soft_and_wet_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersSoftAndWet(null)));

    public static Item STAND_DISC_EMPEROR = registerItem("emperor_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersEmperor(null)));
    public static Item MAX_STAND_DISC_EMPEROR= registerItem("max_emperor_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersEmperor(null)));

    public static Item STAND_DISC_WALKING_HEART = registerItem("walking_heart_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersWalkingHeart(null)));
    public static Item MAX_STAND_DISC_WALKING_HEART = registerItem("max_walking_heart_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersWalkingHeart(null)));

    public static Item STAND_DISC_KILLER_QUEEN = registerItem("killer_queen_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKillerQueen(null)));
    public static Item MAX_STAND_DISC_KILLER_QUEEN = registerItem("max_killer_queen_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersKillerQueen(null)));

    public static Item STAND_DISC_BAD_COMPANY = registerItem("bad_company_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersBadCompany(null)));
    public static Item MAX_STAND_DISC_BAD_COMPANY = registerItem("max_bad_company_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersBadCompany(null)));


    public static Item STAND_DISC_PEARL_JAM = registerItem("pearl_jam_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPearlJam(null)));

    public static Item STAND_DISC_CATCH_THE_RAINBOW = registerItem("catch_the_rainbow_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCatchTheRainbow(null)));

    public static Item STAND_DISC_CINDERELLA = registerItem("cinderella_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCinderella(null)));
    public static Item STAND_DISC_PLANET_WAVES = registerItem("planet_waves_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPlanetWaves(null)));
    public static Item MAX_STAND_DISC_PLANET_WAVES= registerItem("max_planet_waves_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersPlanetWaves(null)));
    public static Item STAND_DISC_TWO_HUNDRED_BALLOONS = registerItem("two_hundred_balloons_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new Powers200Balloons(null)));
    public static Item MAX_STAND_DISC_TWO_HUNDRED_BALLOONS= registerItem("max_two_hundred_balloons_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new Powers200Balloons(null)));
    public static Item STAND_DISC_MANHATTAN_TRANSFER = registerItem("manhattan_transfer_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersManhattanTransfer(null)));
    public static Item STAND_DISC_BLACK_SABBATH = registerItem("black_sabbath_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersBlackSabbath(null)));
    public static Item STAND_DISC_20_CENTURY_BOY = registerItem("20th_century_boy_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new Powers20thCenturyBoy(null)));
    public static Item STAND_DISC_LYIN_EYES = registerItem("lyin_eyes_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersLyinEyes(null)));
    public static Item STAND_DISC_HEY_YA = registerItem("hey_ya_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersHeyYa(null)));
    public static Item STAND_DISC_MANDOM = registerItem("mandom_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMandom(null)));
    public static Item STAND_DISC_SURVIVOR = registerItem("survivor_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSurvivor(null)));
    public static Item STAND_DISC_CALIFORNIA_KING_BED = registerItem("california_king_bed_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCalifornia(null)));
    public static Item STAND_DISC_ACHTUNG = registerItem("achtung_baby_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersAchtungBaby(null)));
    public static Item STAND_DISC_OZON_BABY = registerItem("ozon_baby_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersOzonBaby(null)));
   public static Item STAND_DISC_DIVER_DOWN = registerItem("diver_down_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersDiverDown(null)));
    public static Item MAX_STAND_DISC_DIVER_DOWN = registerItem("max_diver_down_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersDiverDown(null)));
    public static Item STAND_DISC_GOLD_EXPERIENCE = registerItem("gold_experience_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersGoldExperience(null)));
    public static Item MAX_STAND_DISC_GOLD_EXPERIENCE = registerItem("max_gold_experience_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersGoldExperience(null)));
    public static Item CREATIVE_STAND_DISC_GER = registerItem("creative_gold_experience_requiem_disc",
            new CreativeStandDiscItem(new Item.Properties().stacksTo(1), new PowersGER(null)));

 /*   public static Item STAND_DISC_CREAM = registerItem("cream_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCream(null)));
    public static Item MAX_STAND_DISC_CREAM = registerItem("max_cream_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersCream(null))); */

    public static Item STAND_DISC_SILVER_CHARIOT = registerItem("silver_chariot_disc",
            new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSilverChariot(null))
    );
    public static Item MAX_STAND_DISC_SILVER_CHARIOT = registerItem("max_silver_chariot_disc",
            new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersSilverChariot(null))
    );

    public static Item LUCK_UPGRADE = registerItem("luck_upgrade",
        new SmithingTemplateItem(SmithingTemplates.LUCK_UPGRADE_APPLIES_TO, SmithingTemplates.LUCK_UPGRADE_INGREDIENTS, SmithingTemplates.LUCK_UPGRADE, SmithingTemplates.LUCK_UPGRADE_BASE_SLOT_DESCRIPTION, SmithingTemplates.LUCK_UPGRADE_ADDITIONS_SLOT_DESCRIPTION, SmithingTemplates.createLuckUpgradeIconList(), SmithingTemplates.createLuckMatIconList())
    );
    public static Item EXECUTION_UPGRADE = registerItem("execution_upgrade",
            new SmithingTemplateItem(SmithingTemplates.EXECUTION_UPGRADE_APPLIES_TO, SmithingTemplates.EXECUTION_UPGRADE_INGREDIENTS, SmithingTemplates.EXECUTION_UPGRADE, SmithingTemplates.EXECUTION_UPGRADE_BASE_SLOT_DESCRIPTION, SmithingTemplates.EXECUTION_UPGRADE_ADDITIONS_SLOT_DESCRIPTION, SmithingTemplates.createExecutionUpgradeIconList(), SmithingTemplates.createLuckMatIconList())
    );
    public static Item LUCK_SWORD = registerItem("luck_sword", new LuckSwordItem(Tiers.IRON, 5F, -2.8F, new Item.Properties()));
    public static Item SCISSORS = registerItem("scissors", new ScissorItem(Tiers.IRON, 0F, -1.6F, new Item.Properties()));
    public static Item SACRIFICIAL_DAGGER = registerItem("sacrificial_dagger", new SacrificialDaggerItem(Tiers.IRON, 0.5F, -1.9F, new Item.Properties()));
    public static Item HARPOON = registerItem("harpoon", new HarpoonItem((new Item.Properties()).durability(250)));

    public static Item BOWLER_HAT = registerItem("bowler_hat", new BowlerHatItem(Tiers.IRON, 0F, -1.6F, new Item.Properties()));

    public static Item ANUBIS_ITEM = registerItem("anubis_item", new AnubisItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static Item SNUBNOSE_REVOLVER = registerItem("snubnose_revolver", new SnubnoseRevolverItem(new Item.Properties().stacksTo(1)));
    public static Item SNUBNOSE_AMMO = registerItem("snubnose_ammo", new SnubnoseAmmoItem(new Item.Properties().stacksTo(64)));

    public static Item TOMMY_GUN = registerItem("tommy_gun", new TommyGunItem(new Item.Properties().stacksTo(1)));
    public static Item TOMMY_AMMO = registerItem("tommy_ammo", new TommyAmmoItem(new Item.Properties().stacksTo(64)));

    public static Item COLT_REVOLVER = registerItem("colt_revolver", new ColtRevolverItem(new Item.Properties().stacksTo(1)));

    public static Item JACKAL_RIFLE = registerItem("jackal_rifle", new JackalRifleItem(new Item.Properties().stacksTo(1)));
    public static Item SNIPER_AMMO = registerItem("sniper_ammo", new SniperAmmoItem(new Item.Properties().stacksTo(64)));

    public static Item BERETTA_PISTOL = registerItem("beretta_pistol", new BerettaPistolItem(new Item.Properties().stacksTo(1)));
    public static Item PISTOL_AMMO = registerItem("pistol_ammo", new PistolAmmoItem(new Item.Properties().stacksTo(64)));

    public static Item IRON_BALL_CROSSBOW = registerItem("iron_ball_crossbow", new IronBallCrossbowItem(new Item.Properties().stacksTo(1).durability(565)));

    public static Item ULTRAVIOLET_BLASTER = registerItem("ultraviolet_blaster", new UltravioletBlasterItem(new Item.Properties().stacksTo(1).durability(UltravioletBlasterItem.durability)));

    public static Item WOODEN_GLAIVE = registerItem("wooden_glaive", new GlaiveItem(Tiers.WOOD, 4F, -2.9F, new Item.Properties(),4));
    public static Item STONE_GLAIVE = registerItem("stone_glaive", new GlaiveItem(Tiers.STONE, 4F, -2.9F, new Item.Properties(),6));
    public static Item IRON_GLAIVE = registerItem("iron_glaive", new GlaiveItem(Tiers.IRON, 4F, -2.9F, new Item.Properties(),7));
    public static Item GOLDEN_GLAIVE = registerItem("golden_glaive", new GlaiveItem(Tiers.GOLD, 4F, -2.9F, new Item.Properties(),10));
    public static Item DIAMOND_GLAIVE = registerItem("diamond_glaive", new GlaiveItem(Tiers.DIAMOND, 4F, -2.9F, new Item.Properties(),9));
    public static Item NETHERITE_GLAIVE = registerItem("netherite_glaive", new GlaiveItem(Tiers.NETHERITE, 4F, -2.9F, new Item.Properties().fireResistant(),12));
    public static Item EXECUTIONER_AXE = registerItem("executioner_axe", new ExecutionerAxeItem(Tiers.IRON, 7F, -3.3F, new Item.Properties(),12));

    public static Item WOODEN_WAR_HAMMER = registerItem("wooden_war_hammer", new WarhammerItem(Tiers.WOOD, 6.0F, -3.6F, new Item.Properties()));
    public static Item STONE_WAR_HAMMER = registerItem("stone_war_hammer", new WarhammerItem(Tiers.STONE, 7.0F, -3.6F, new Item.Properties()));
    public static Item IRON_WAR_HAMMER = registerItem("iron_war_hammer", new WarhammerItem(Tiers.IRON, 6.0F, -3.5F, new Item.Properties()));
    public static Item GOLDEN_WAR_HAMMER = registerItem("golden_war_hammer", new WarhammerItem(Tiers.GOLD, 6.0F, -3.5F, new Item.Properties()));
    public static Item DIAMOND_WAR_HAMMER = registerItem("diamond_war_hammer", new WarhammerItem(Tiers.DIAMOND, 5.0F, -3.4F, new Item.Properties()));
    public static Item NETHERITE_WAR_HAMMER = registerItem("netherite_war_hammer", new WarhammerItem(Tiers.NETHERITE, 5.0F, -3.3F, new Item.Properties().fireResistant()));

    public static Item BODY_BAG = registerItem("body_bag", new BodyBagItem(new Item.Properties().stacksTo(1)));
    public static Item CREATIVE_BODY_BAG = registerItem("creative_body_bag", new BodyBagItem(new Item.Properties().stacksTo(1)));
    public static Item KNIFE = registerItem("knife", new KnifeItem(new Item.Properties().stacksTo(64)));
    public static Item KNIFE_BUNDLE = registerItem("knife_bundle", new KnifeItem(new Item.Properties().stacksTo(16)));

    public static Item HAIRSPRAY = registerItem("hairspray", new HairsprayItem(new Item.Properties().stacksTo(64)));

    public static Item OCCULT_CHARGE = registerItem("occult_charge", new OccultChargeItem(new Item.Properties().stacksTo(16)));
    public static Item TOTEM_OF_DOOM = registerItem("totem_of_doom", new TotemOfDoomItem(new Item.Properties().stacksTo(1)));

    public static Item MATCH = registerItem("match", new MatchItem(new Item.Properties().stacksTo(64)));
    public static Item MATCH_BUNDLE = registerItem("match_bundle", new MatchItem(new Item.Properties().stacksTo(16)));
    public static Item GASOLINE_CAN = registerItem("gasoline_can", new GasolineCanItem(new Item.Properties().stacksTo(16)));
    public static Item GASOLINE_BUCKET = registerItem("gasoline_bucket", new GasolineBucketItem(new Item.Properties().stacksTo(1)));
    public static Item ROAD_ROLLER = registerItem("road_roller", new RoadRollerItem(new Item.Properties().stacksTo(1)));

    public static Item STRAY_CAT_ANIME = registerItem("stray_cat_anime", new StrayCatItem(new Item.Properties().stacksTo(1), (byte)0));
    public static Item STRAY_CAT_MANGA = registerItem("stray_cat_manga", new StrayCatItem(new Item.Properties().stacksTo(1), (byte)1));

    public static Item FANCY_LIGHTER = registerItem("fancy_lighter_block", new FancyLighterItem(ModBlocks.FANCY_LIGHTER_BLOCK, new Item.Properties().stacksTo(1)));

    public static Item STAND_DISC = registerItem("stand_disc", new EmptyStandDiscItem(new Item.Properties().stacksTo(1)));
    public static Item COFFEE_GUM = registerItem("coffee_gum", new Item(new Item.Properties().food(ModFoodComponents.COFFEE_GUM)));

    public static Item OZON_BABY = ModBlocks.OZON_BABY.asItem();
    public static Item GINKGO_LOG = ModBlocks.GINKGO_LOG.asItem();
    public static Item GINKGO_PLANKS = ModBlocks.GINKGO_PLANKS.asItem();
    public static Item GINKGO_LEAVES = ModBlocks.GINKGO_LEAVES.asItem();
    public static Item GINKGO_WOOD = ModBlocks.GINKGO_WOOD.asItem();

    public static Item STRIPPED_GINKGO_LOG = ModBlocks.STRIPPED_GINKGO_LOG.asItem();
    public static Item STRIPPED_GINKGO_WOOD = ModBlocks.STRIPPED_GINKGO_WOOD.asItem();

    public static Item GINKGO_SAPLING = ModBlocks.GINKGO_SAPLING.asItem();
    public static Item GINKGO_DOOR = ModBlocks.GINKGO_DOOR.asItem();
    public static Item FANCY_GINKGO_DOOR = ModBlocks.FANCY_GINKGO_DOOR.asItem();

    public static Item GINKGO_SIGN = registerItem("ginkgo_sign",
            new SignItem(
                    new Item.Properties(),
                    ModBlocks.GINKGO_SIGN,
                    ModBlocks.GINKGO_WALL_SIGN
            )
    );

    public static Item GINKGO_HANGING_SIGN = registerItem("ginkgo_hanging_sign",
            new HangingSignItem(
                    ModBlocks.GINKGO_HANGING_SIGN,
                    ModBlocks.GINKGO_WALL_HANGING_SIGN,
                    new Item.Properties()
            )
    );
    public static Item GINKGO_TRAPDOOR = ModBlocks.GINKGO_TRAPDOOR.asItem();
    public static Item AUTUMN_LEAVES = ModBlocks.AUTUMN_LEAVES.asItem();
    public static Item GINKGO_STAIRS = ModBlocks.GINKGO_STAIRS.asItem();
    public static Item GINKGO_SLAB = ModBlocks.GINKGO_SLAB.asItem();
    public static Item GINKGO_FENCE = ModBlocks.GINKGO_FENCE.asItem();
    public static Item GINKGO_FENCE_GATE = ModBlocks.GINKGO_FENCE_GATE.asItem();
    public static Item GINKGO_PRESSURE_PLATE = ModBlocks.GINKGO_PRESSURE_PLATE.asItem();
    public static Item GINKGO_BUTTON = ModBlocks.GINKGO_BUTTON.asItem();
    public static Item GINKGO_BOAT = registerItem("ginkgo_boat",
            new GinkgoBoatItem(false, new Item.Properties().stacksTo(1)));

    public static Item GINKGO_CHEST_BOAT = registerItem("ginkgo_chest_boat",
            new GinkgoBoatItem(true, new Item.Properties().stacksTo(1)));
    public static Item GINKGO_FALLEN_LEAVES = ModBlocks.GINKGO_FALLEN_LEAVES.asItem();
    public static Item DIVINATION_TABLE = ModBlocks.DIVINATION_TABLE.asItem();
    public static Item SUPERFLY_BLOCK = ModBlocks.SUPERFLY_BLOCK.asItem();

    public static Item DEFAULT_PLUSH = ModBlocks.DEFAULT_PLUSH.asItem();
    public static Item STARPLATINUM_PLUSH = ModBlocks.STARPLATINUM_PLUSH.asItem();

    public static Item CHAMOMILE_SEEDS = registerItem("chamomile_seeds", new ItemNameBlockItem(ModBlocks.CHAMOMILE, new Item.Properties()));
    public static Item CHAMOMILE = registerItem("chamomile", new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationMod(0.1F)
                    .effect(new MobEffectInstance(ModEffects.REFRESHED,ModItems.CHAMOMILE_DURATION),1.0F)
                    .alwaysEat()
                    .build())));
    public static Item MINT_SEEDS = registerItem("mint_seeds", new ItemNameBlockItem(ModBlocks.MINT, new Item.Properties())  );
    public static Item MINT = registerItem("mint", new Item(new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationMod(0.1F)
                    .effect(new MobEffectInstance(ModEffects.REFRESHED,ModItems.MINT_DURATION),1.0F)
                    .alwaysEat()
                    .build())));
    public static Item HERB_TEA = registerItem("herb_tea", new Item(new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationMod(0.25F)
                    .effect(new MobEffectInstance(ModEffects.REFRESHED,ModItems.TEA_DURATION),1.0F)
                    .build())));    public static Item METEORITE = registerItem("meteorite", new Item(new Item.Properties()));
    public static Item ANUBIS_2D = registerItem("anubis_sword_2d", new Item(new Item.Properties()));
    public static Item AJA = registerItem("aja", new Item(new Item.Properties()));
    public static Item METEORITE_INGOT = registerItem("meteorite_ingot", new Item(new Item.Properties()));
    public static Item STREET_SIGN_DIO_BLOCK_ITEM = registerItem("street_sign_dio_item", (Item) new SignBlockItem(ModBlocks.STREET_SIGN_DIO, new Item.Properties().stacksTo(1)));
    public static Item STREET_SIGN_RIGHT_BLOCK_ITEM = registerItem("street_sign_right_item", (Item) new SignBlockItem(ModBlocks.STREET_SIGN_RIGHT, new Item.Properties().stacksTo(1)));
    public static Item STREET_SIGN_STOP_BLOCK_ITEM = registerItem("street_sign_stop_item", (Item) new SignBlockItem(ModBlocks.STREET_SIGN_STOP, new Item.Properties().stacksTo(1)));
    public static Item STREET_SIGN_YIELD_BLOCK_ITEM = registerItem("street_sign_yield_item", (Item) new SignBlockItem(ModBlocks.STREET_SIGN_YIELD, new Item.Properties().stacksTo(1)));
    public static Item STREET_SIGN_DANGER_BLOCK_ITEM = registerItem("street_sign_danger_item", (Item) new SignBlockItem(ModBlocks.STREET_SIGN_DANGER, new Item.Properties().stacksTo(1)));
    public static Item LIGHT_BULB = registerItem("light_bulb", (Item) new Item(new Item.Properties()));
    public static Item LOCACACA_PIT = registerItem("locacaca_pit", (Item) new ItemNameBlockItem(ModBlocks.LOCACACA_BLOCK, new Item.Properties()));
    public static Item LOCACACA_BRANCH = registerItem("locacaca_branch", (Item) new ItemNameBlockItem(ModBlocks.NEW_LOCACACA_BLOCK, new Item.Properties()));
    public static Item LOCACACA = registerItem("locacaca", new LocacacaItem(new Item.Properties().food(ModFoodComponents.LOCACACA)));
    public static Item NEW_LOCACACA = registerItem("new_locacaca", new NewLocacacaItem(new Item.Properties().food(ModFoodComponents.LOCACACA)));
    public static Item LUCKY_LIPSTICK = registerItem("lucky_lipstick", new LuckyLipstickItem(new Item.Properties().stacksTo(1)));
    public static Item SNAKE_SKIN = registerItem("snake_skin", new Item(new Item.Properties()));
    public static Item SNAKE_OIL = registerItem("snake_oil", new DrinkableItem(new Item.Properties().stacksTo(1)));
    public static Item SNAKE_SKIN_BOOTS = registerItem("snake_skin_boots", new ArmorItem(SnakeSkinBootsItem.SNAKE_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final Item PIRANHA_BUCKET = Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, "piranha_bucket"),
            new MobBucketItem(FabricEntities.PIRANHA, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    public static final Item PIRANHA = Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, "piranha"),
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1F).build())));
    public static final Item COOKED_PIRANHA = Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, "cooked_piranha"),
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(1.2F).build())));

    public static Item MEMORY_PAWN = registerItem("memory_pawn", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_ROOK = registerItem("memory_rook", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_KNIGHT = registerItem("memory_knight", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_BISHOP = registerItem("memory_bishop", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_KING = registerItem("memory_king", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_QUEEN = registerItem("memory_queen", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_PAWN_WHITE = registerItem("memory_pawn_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_ROOK_WHITE = registerItem("memory_rook_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_KNIGHT_WHITE = registerItem("memory_knight_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_BISHOP_WHITE = registerItem("memory_bishop_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_KING_WHITE = registerItem("memory_king_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item MEMORY_QUEEN_WHITE = registerItem("memory_queen_white", new MemoryChessPieceItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));
    public static Item EXP_BISHOP = registerItem("exp_bishop", new ExperienceBishopItem(ModBlocks.CHESS_PIECE, new Item.Properties().stacksTo(1)));


    public static Item BLANK_MASK = registerItem("blank_mask", new MaskItem(new Item.Properties().stacksTo(1), new NonCharacterVisage(null)));
    public static Item RAT_MASK = registerItem("rat_mask", new MaskItem(new Item.Properties().stacksTo(1), new NonCharacterVisage(null)));
    public static Item MODIFICATION_MASK = registerItem("modification_mask", new ModificationMaskItem(new Item.Properties().stacksTo(1), new ModificationVisage(null)));
    public static Item SPEEDWAGON_MASK = registerItem("speedwagon_mask", new MaskItem(new Item.Properties().stacksTo(1), new SpeedwagonVisage(null)));
    public static Item SPEEDWAGON_FOUNDATION_MASK = registerItem("speedwagon_foundation_mask", new MaskItem(new Item.Properties().stacksTo(1), new SpeedwagonFoundationVisage(null)));
    public static Item STRAIZO_VAMPIRE_MASK = registerItem("straizo_vampire_mask", new MaskItem(new Item.Properties().stacksTo(1), new StraizoVampireVisage(null)));
    public static Item JOTARO_MASK = registerItem("jotaro_mask", new MaskItem(new Item.Properties().stacksTo(1), new JotaroVisage(null)));
    public static Item GIORNO_MASK = registerItem("giorno_mask", new MaskItem(new Item.Properties().stacksTo(1), new GiornoVisage(null)));
    public static Item NARANCIA_GHIRGA_MASK = registerItem("narancia_ghirga_mask", new MaskItem(new Item.Properties().stacksTo(1), new NaranciaVisage(null)));
    public static Item GIORNO_BOSS_MASK = registerItem("giorno_boss_mask", new MaskItem(new Item.Properties().stacksTo(1), new GiornoBossVisage(null)));
    public static Item DIAVOLO_MASK = registerItem("diavolo_mask", new MaskItem(new Item.Properties().stacksTo(1), new DiavoloVisage(null)));
    public static Item DOPPIO_MASK = registerItem("doppio_mask", new MaskItem(new Item.Properties().stacksTo(1), new DoppioVisage(null)));
    public static Item BOSS_MASK = registerItem("boss_mask", new MaskItem(new Item.Properties().stacksTo(1), new BossVisage(null)));
    public static Item JOTARO_4_MASK = registerItem("jotaro_4_mask", new MaskItem(new Item.Properties().stacksTo(1), new JotaroFourVisage(null)));
    public static Item JOTARO_6_MASK = registerItem("jotaro_6_mask", new MaskItem(new Item.Properties().stacksTo(1), new JotaroSixVisage(null)));
    public static Item JOHNGALLIA_MASK = registerItem("johngallia_mask", new MaskItem(new Item.Properties().stacksTo(1), new JohngalliaVisage(null)));
    public static Item POLPO_MASK = registerItem("polpo_mask", new MaskItem(new Item.Properties().stacksTo(1), new PolpoVisage(null)));
    public static Item DOT_HAN_MASK = registerItem("dot_han_mask", new MaskItem(new Item.Properties().stacksTo(1), new DotHanVisage(null)));
    public static Item AVDUL_MASK = registerItem("avdul_mask", new MaskItem(new Item.Properties().stacksTo(1), new AvdulVisage(null)));
    public static Item DIO_MASK = registerItem("dio_mask", new MaskItem(new Item.Properties().stacksTo(1), new DIOVisage(null)));
    public static Item KHAN_MASK = registerItem("khan_mask", new MaskItem(new Item.Properties().stacksTo(1), new KhanVisage(null)));
    public static Item GYRO_MASK = registerItem("gyro_mask", new MaskItem(new Item.Properties().stacksTo(1), new GyroVisage(null)));
    public static Item SANDMAN_MASK = registerItem("sandman_mask", new MaskItem(new Item.Properties().stacksTo(1), new SandmanVisage(null)));
    public static Item TIM_MASK = registerItem("tim_mask", new MaskItem(new Item.Properties().stacksTo(1), new TimVisage(null)));
    public static Item MAGENTA_MAGENTA_MASK = registerItem("magenta_magenta_mask", new MaskItem(new Item.Properties().stacksTo(1), new MagentaMagentaVisage(null)));
    public static Item SHADOW_DIO_MASK = registerItem("shadow_dio_mask", new MaskItem(new Item.Properties().stacksTo(1), new ShadowDIOVisage(null)));
    public static Item DIO_VAMPIRE_MASK = registerItem("dio_vampire_mask", new MaskItem(new Item.Properties().stacksTo(1), new DioVampireVisage(null)));
    public static Item AVDOL_MASK = registerItem("avdol_mask", new MaskItem(new Item.Properties().stacksTo(1), new AvdolVisage(null)));
    public static Item KAKYOIN_MASK = registerItem("kakyoin_mask", new MaskItem(new Item.Properties().stacksTo(1), new KakyoinVisage(null)));
    public static Item DIEGO_MASK = registerItem("diego_mask", new MaskItem(new Item.Properties().stacksTo(1), new DiegoVisage(null)));
    public static Item DIEGO_2_MASK = registerItem("diego_2_mask", new MaskItem(new Item.Properties().stacksTo(1), new Diego2Visage(null)));
    public static Item VALENTINE_MASK = registerItem("valentine_mask", new MaskItem(new Item.Properties().stacksTo(1), new ValentineVisage(null)));
    public static Item LUCY_MASK = registerItem("lucy_mask", new MaskItem(new Item.Properties().stacksTo(1), new LucyVisage(null)));
    public static Item ABBACCHIO_MASK = registerItem("abbacchio_mask", new MaskItem(new Item.Properties().stacksTo(1), new AbbacchioVisage(null)));
    public static Item OYECOMOVA_MASK = registerItem("oyecomova_mask", new MaskItem(new Item.Properties().stacksTo(1), new OyecomovaVisage(null)));
    public static Item STEVEN_MASK = registerItem("steven_mask", new MaskItem(new Item.Properties().stacksTo(1), new StevenVisage(null)));
    public static Item SHERIFF_MASK = registerItem("sheriff_mask", new MaskItem(new Item.Properties().stacksTo(1), new SheriffVisage(null)));
    public static Item JOHNNY_MASK = registerItem("johnny_mask", new MaskItem(new Item.Properties().stacksTo(1), new JohnnyVisage(null)));
    public static Item MISTA_MASK = registerItem("mista_mask", new MaskItem(new Item.Properties().stacksTo(1), new MistaVisage(null)));
    public static Item GHIACCIO_MASK = registerItem("ghiaccio_mask", new MaskItem(new Item.Properties().stacksTo(1), new GhiaccioVisage(null)));
    public static Item JOSUKE_PART_EIGHT_MASK = registerItem("josuke_part_eight_mask", new MaskItem(new Item.Properties().stacksTo(1), new JosukePartEightVisage(null)));
    public static Item YASUHO_HIROSE_MASK = registerItem("yasuho_hirose_mask", new MaskItem(new Item.Properties().stacksTo(1), new YasuhoHiroseVisage(null)));
    public static Item KIRA_PART_EIGHT_MASK = registerItem("kira_part_eight_mask", new MaskItem(new Item.Properties().stacksTo(1), new KiraPartEightVisage(null)));
    public static Item GUCCIO_MASK = registerItem("guccio_mask", new MaskItem(new Item.Properties().stacksTo(1), new GuccioVisage(null)));
    public static Item ANASUI_MASK = registerItem("anasui_mask", new MaskItem(new Item.Properties().stacksTo(1), new AnasuiVisage(null)));
    public static Item FEM_ANASUI_MASK = registerItem("fem_anasui_mask", new MaskItem(new Item.Properties().stacksTo(1), new FemAnasuiVisage(null)));
    public static Item ANAKISS_MASK = registerItem("anakiss_mask", new MaskItem(new Item.Properties().stacksTo(1), new AnakissVisage(null)));
    public static Item BLACKMORE_MASK = registerItem("blackmore_mask", new MaskItem(new Item.Properties().stacksTo(1), new BlackmoreVisage(null)));
    public static Item HATO_MASK = registerItem("hato_mask", new MaskItem(new Item.Properties().stacksTo(1), new HatoVisage(null)));
    public static Item NORISUKE_MASK = registerItem("norisuke_mask", new MaskItem(new Item.Properties().stacksTo(1), new NorisukeVisage(null)));
    public static Item SHIZUKA_MASK = registerItem("shizuka_mask", new MaskItem(new Item.Properties().stacksTo(1), new ShizukaVisage(null)));
    public static Item CHAKA_MASK = registerItem("chaka_mask", new MaskItem(new Item.Properties().stacksTo(1), new ChakaVisage(null)));
    public static Item ENYA_MASK = registerItem("enya_mask", new MaskItem(new Item.Properties().stacksTo(1), new EnyaVisage(null)));
    public static Item ENYA_OVA_MASK = registerItem("enya_ova_mask", new MaskItem(new Item.Properties().stacksTo(1), new EnyaOVAVisage(null)));
    public static Item DAIYA_MASK = registerItem("daiya_mask", new MaskItem(new Item.Properties().stacksTo(1), new DaiyaVisage(null)));
    public static Item DAIYA_2_MASK = registerItem("daiya_2_mask", new MaskItem(new Item.Properties().stacksTo(1), new Daiya2Visage(null)));
    public static Item LAEM_MASK = registerItem("laem_mask", new MaskItem(new Item.Properties().stacksTo(1), new LaemVisage(null)));
    public static Item AYA_MASK = registerItem("aya_mask", new MaskItem(new Item.Properties().stacksTo(1), new AyaVisage(null)));
    public static Item RINGO_MASK = registerItem("ringo_mask", new MaskItem(new Item.Properties().stacksTo(1), new RingoVisage(null)));
    public static Item POCOLOCO_MASK = registerItem("pocoloco_mask", new MaskItem(new Item.Properties().stacksTo(1), new PocolocoVisage(null)));
    public static Item POLNAREFF_MASK = registerItem("polnareff_mask", new MaskItem(new Item.Properties().stacksTo(1), new PolnareffVisage(null)));
    public static Item TONIO_MASK = registerItem("tonio_mask", new MaskItem(new Item.Properties().stacksTo(1), new TonioVisage(null)));
    public static Item BLACK_POLNAREFF_MASK = registerItem("black_polnareff_mask", new MaskItem(new Item.Properties().stacksTo(1), new BlackPolnareffVisage(null)));
    public static Item CIOCCOLATA_MASK = registerItem("cioccolata_mask", new MaskItem(new Item.Properties().stacksTo(1), new CioccolataVisage(null)));

    public static Item COFFIN_BLOCK_ITEM = registerItem("coffin_block",
            new CoffinBlockItem(DyeColor.BLACK, FabricBlocks.COFFIN_BLOCK, new Item.Properties().stacksTo(1)));
    public static Item HAND_BLOCK_ITEM = registerItem("hand_block",
            new HandBlockItem(FabricBlocks.HAND, new Item.Properties().stacksTo(1)));

    /*public static Item CHESSBOARD_BLOCK_ITEM = registerItem("chessboard_block",
            new ChessBoardBlockItem(FabricBlocks.CHESSBOARD_BLOCK, new Item.Properties().stacksTo(1)));*/

    public static Item CAT_REMAINS = registerItem("cat_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item MOOSHROOM_REMAINS = registerItem("mooshroom_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item GOAT_REMAINS = registerItem("goat_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item LLAMA_REMAINS = registerItem("llama_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item SILVERFISH_REMAINS = registerItem("silverfish_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item POLAR_BEAR_REMAINS = registerItem("polar_bear_remains", new HeadRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item DOG_REMAINS = registerItem("dog_remains", new BodyRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item CHICKEN_REMAINS = registerItem("chicken_remains", new BodyRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item PARROT_REMAINS = registerItem("parrot_remains", new BodyRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item OCELOT_REMAINS = registerItem("ocelot_remains", new BodyRemainsItem(new Item.Properties().stacksTo(64)));
    public static Item AXOLOTL_REMAINS = registerItem("axolotl_remains", new BodyRemainsItem(new Item.Properties().stacksTo(64)));

    public static Item AESTHETICIAN_MASK_1 = registerItem("aesthetician_mask_1", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage1(null)));
    public static Item AESTHETICIAN_MASK_2 = registerItem("aesthetician_mask_2", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage2(null)));
    public static Item AESTHETICIAN_MASK_3 = registerItem("aesthetician_mask_3", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage3(null)));
    public static Item AESTHETICIAN_MASK_4 = registerItem("aesthetician_mask_4", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage4(null)));
    public static Item AESTHETICIAN_MASK_5 = registerItem("aesthetician_mask_5", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage5(null)));
    public static Item AESTHETICIAN_MASK_ZOMBIE = registerItem("aesthetician_mask_zombie", new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisageZombie(null)));
    public static Item FOG_DIRT = registerItem("fog_dirt", (Item) new FogBlockItem(ModBlocks.FOG_DIRT, new Item.Properties(), Blocks.DIRT));
    public static Item FOG_DIRT_COATING = registerItem("fog_dirt_coating", (Item) new FogCoatBlockItem(ModBlocks.FOG_DIRT_COATING, new Item.Properties(), Blocks.DIRT));
    public static Item FOG_TRAP = registerItem("fog_trap", (Item) new FogBlockItem(ModBlocks.FOG_TRAP, new Item.Properties(), Blocks.TRIPWIRE));

   // public static Item INTERDIMENSIONAL_KEY = registerItem("interdimensional_key", new InterdimensionalKeyItem(new Item.Properties().stacksTo(1)));

    public static Item FLESH_BUCKET = registerItem("flesh_bucket", new FleshBucketItem(new Item.Properties().stacksTo(1)));
    public static final FoodProperties CHERRY =new FoodProperties.Builder().nutrition(1).saturationMod(0.0F).alwaysEat()
            .effect(new MobEffectInstance(ModEffects.WARDING, 2400, 0), 1.0F)
            .build();
    public static Item CHERRIES = registerItem("cherries", new Item(new Item.Properties().food(CHERRY)));

    public static Item BANANA = registerItem("banana", new BananaItem(new Item.Properties().food(ModFoodComponents.BANANA)));
    public static Item BANANA_PEEL = registerItem("banana_peel", new BananaPeelItem(new Item.Properties().stacksTo(16)));

    public static Item PAINTING_BIRTH_OF_VENUS = registerItem("painting_venus", new BirthOfVenusPaintingItem(new Item.Properties().stacksTo(1)));
    public static Item PAINTING_VAN_GOUGH = registerItem("painting_van_gough", new VanGoughPaintingItem(new Item.Properties().stacksTo(1)));
    public static Item PAINTING_MONA_LISA = registerItem("painting_mona_lisa", new MonaLisaPaintingItem(new Item.Properties().stacksTo(1)));
    public static Item PAINTING_ZOMBIE_HORSE = registerItem("zombie_horse_painting_item", new ZombieHorsePaintingItem(new Item.Properties().stacksTo(1)));
    public static Item PAINTING_SPIRAL = registerItem("spiral_painting", new SpiralPaintingItem(new Item.Properties().stacksTo(1)));

    public static Item ZOMBIE_HORSE_MURAL = registerItem("zombie_horse_mural_item", new ZombieHorseMuralItem(new Item.Properties().stacksTo(1)));
    public static Item ZOMBIE_HORSE_THREAD = registerItem("zombie_horse_thread", new ZombieHorseThreadItem(new Item.Properties().stacksTo(1).durability(16)));

    public static Item RIGHT_EYE = registerItem("right_eye", new RightEyeCorpsePart(new Item.Properties().stacksTo(1)));

    public static Item STEEL_BALL = registerItem("steel_ball", new SteelBallItem(new Item.Properties().stacksTo(1)));
    public static Item WRECKING_BALL = registerItem("wrecking_ball", new WreckingBallItem(new Item.Properties().stacksTo(1)));

    public static Item MUSIC_DISC_TORTURE_DANCE = registerItem("music_disc_torture_dance",
            new RecordItem(1, ModSounds.TORTURE_DANCE_EVENT,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 2840));
    public static Item MUSIC_DISC_HALLELUJAH = registerItem("music_disc_hallelujah",
            new RecordItem(1, ModSounds.HALLELUJAH_EVENT,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 4380));
    public static Item MUSIC_DISC_CHAKA_HFTF = registerItem("music_disc_chaka_hftf",
            new RecordItem(1, ModSounds.CHAKA_HFTF_EVENT,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 3720));
    public static Item MUSIC_DISC_BUCCIARATI_PS2 = registerItem("music_disc_bucciarati_ps2",
            new RecordItem(1, ModSounds.BUCCIARATI_PS2_EVENT,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 1680));

    public static final Item TERRIER_SPAWN_EGG = registerItem("terrier_spawn_egg", new SpawnEggItem(FabricEntities.TERRIER_DOG,
            0xc9c071, 0xfffded, new Item.Properties()));
    public static final Item FALCON_SPAWN_EGG = registerItem("falcon_spawn_egg", new SpawnEggItem(FabricEntities.FALCON,
            0x93503c, 0xbba17e, new Item.Properties()));
    public static final Item ZOMBIE_MINION_SPAWN_EGG = registerItem("zombie_minion_spawn_egg", new SpawnEggItem(FabricEntities.VILLAGER_MINION,
            0xC1FF4F, 0x53A667, new Item.Properties()));

    public static final Item AESTHETICIAN_SPAWN_EGG = registerItem("aesthetician_spawn_egg", new SpawnEggItem(FabricEntities.AESTHETICIAN,
            0xfffef2, 0xffa8e8, new Item.Properties()));
    public static final Item ZOMBIE_AESTHETICIAN_SPAWN_EGG = registerItem("zombie_aesthetician_spawn_egg", new SpawnEggItem(FabricEntities.ZOMBIE_AESTHETICIAN,
            0x66BB6A, 0xffa8e8, new Item.Properties()));
    public static final Item ANUBIS_GUARDIAN_SPAWN_EGG = registerItem("anubis_guardian_spawn_egg", new SpawnEggItem(FabricEntities.ANUBIS_GUARDIAN,
            0x8E9393, 0x24395E, new Item.Properties()));

    public static final Item SNAKE_SPAWN_EGG = registerItem("snake_spawn_egg", new SpawnEggItem(FabricEntities.SNAKE,
            0x6dcd4c, 0xf9f07b, new Item.Properties()));
    public static final Item PIRANHA_SPAWN_EGG = registerItem("piranha_spawn_egg", new SpawnEggItem(FabricEntities.PIRANHA,
            0x8fbbdd, 0xe89e4d, new Item.Properties()));
    public static final Item BUTTERFLY_SPAWN_EGG = registerItem("butterfly_spawn_egg", new SpawnEggItem(FabricEntities.BUTTERFLY,
            0x95caff, 0xe880c6, new Item.Properties()));

    public static final Potion HEX_POTION =
            Registry.register(BuiltInRegistries.POTION, new ResourceLocation(Roundabout.MOD_ID, "roundabout.hex"),
                    new Potion(new MobEffectInstance(ModEffects.HEX, 9600, 0)));
    public static final Potion HEX_POTION_EXTENDED =
            Registry.register(BuiltInRegistries.POTION, new ResourceLocation(Roundabout.MOD_ID, "roundabout.long_hex"),
                    new Potion("roundabout.hex", new MobEffectInstance(ModEffects.HEX, 19200, 0)));
    public static final Potion HEX_POTION_STRONG =
            Registry.register(BuiltInRegistries.POTION, new ResourceLocation(Roundabout.MOD_ID, "roundabout.strong_hex"),
                    new Potion("roundabout.hex", new MobEffectInstance(ModEffects.HEX, 4800, 1)));

    public static void registerPotions(){
        FabricBrewingRecipeRegistry.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(ModItems.LOCACACA_PIT), HEX_POTION);
        FabricBrewingRecipeRegistry.registerPotionRecipe(HEX_POTION, Ingredient.of(Items.REDSTONE), HEX_POTION_EXTENDED);
        FabricBrewingRecipeRegistry.registerPotionRecipe(HEX_POTION, Ingredient.of(Items.GLOWSTONE_DUST), HEX_POTION_STRONG);
    }

    private static Item registerItem(String name, Item item){
        return Registry.register(BuiltInRegistries.ITEM, Roundabout.location(name), item);
    }

    public static final CreativeModeTab JOJO_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "jojo"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.jojo"))
                    .icon(() -> new ItemStack(STAND_ARROW)).displayItems((displayContext, entries) -> {
                        //Add all items from the Jojo mod tab here

                        entries.accept(STAND_ARROW);
                        entries.accept(STAND_BEETLE_ARROW);
                        entries.accept(STAND_ARROW_SHARD);
                        entries.accept(STAND_DISC);

                        entries.accept(ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK);
                        entries.accept(ModBlocks.BLOODY_STONE_MASK_BLOCK);
                        entries.accept(LUCK_UPGRADE);
                        entries.accept(LUCK_SWORD);
                        entries.accept(IRON_BALL_CROSSBOW);
                        entries.accept(WOODEN_GLAIVE);
                        entries.accept(STONE_GLAIVE);
                        entries.accept(IRON_GLAIVE);
                        entries.accept(GOLDEN_GLAIVE);
                        entries.accept(DIAMOND_GLAIVE);
                        entries.accept(NETHERITE_GLAIVE);
                        entries.accept(WOODEN_WAR_HAMMER);
                        entries.accept(STONE_WAR_HAMMER);
                        entries.accept(IRON_WAR_HAMMER);
                        entries.accept(GOLDEN_WAR_HAMMER);
                        entries.accept(DIAMOND_WAR_HAMMER);
                        entries.accept(NETHERITE_WAR_HAMMER);
                        entries.accept(SACRIFICIAL_DAGGER);
                        entries.accept(SCISSORS);
                        entries.accept(EXECUTION_UPGRADE);
                        entries.accept(EXECUTIONER_AXE);
                        entries.accept(BODY_BAG);
                        entries.accept(CREATIVE_BODY_BAG);
                        entries.accept(HARPOON);
                        entries.accept(BOWLER_HAT);
                        entries.accept(KNIFE);
                        entries.accept(KNIFE_BUNDLE);
                        entries.accept(MATCH);
                        entries.accept(MATCH_BUNDLE);
                        entries.accept(GASOLINE_CAN);
                        entries.accept(GASOLINE_BUCKET);
                        entries.accept(OCCULT_CHARGE);
                        entries.accept(SNUBNOSE_REVOLVER);
                        entries.accept(COLT_REVOLVER);
                        entries.accept(BERETTA_PISTOL);
                        entries.accept(TOMMY_GUN);
                        entries.accept(JACKAL_RIFLE);
                        entries.accept(SNUBNOSE_AMMO);
                        entries.accept(PISTOL_AMMO);
                        entries.accept(TOMMY_AMMO);
                        entries.accept(SNIPER_AMMO);
                        entries.accept(ROAD_ROLLER);
                        entries.accept(AESTHETICIAN_SPAWN_EGG);
                        entries.accept(ZOMBIE_AESTHETICIAN_SPAWN_EGG);
                        entries.accept(TERRIER_SPAWN_EGG);
                        entries.accept(ANUBIS_GUARDIAN_SPAWN_EGG);
                        entries.accept(ZOMBIE_MINION_SPAWN_EGG);
                        entries.accept(SNAKE_SPAWN_EGG);
                        entries.accept(PIRANHA_SPAWN_EGG);
                        entries.accept(BUTTERFLY_SPAWN_EGG);
                        entries.accept(COFFEE_GUM);
                        entries.accept(LOCACACA_PIT.asItem());
                        entries.accept(LOCACACA);
                        entries.accept(LOCACACA_BRANCH.asItem());
                        entries.accept(NEW_LOCACACA);
                        entries.accept(CHERRIES);
                        entries.accept(SNAKE_SKIN);
                        entries.accept(SNAKE_SKIN_BOOTS);
                        entries.accept(SNAKE_OIL);
                        entries.accept(PIRANHA_BUCKET);
                        entries.accept(PIRANHA);
                        entries.accept(COOKED_PIRANHA);
                        entries.accept(METEORITE);
                        entries.accept(METEORITE_INGOT);
                        entries.accept(AJA);
                        entries.accept(ULTRAVIOLET_BLASTER);
                        entries.accept(ANUBIS_ITEM);
                        entries.accept(ModBlocks.DIVINATION_TABLE);

                        entries.accept(MUSIC_DISC_TORTURE_DANCE);
                        entries.accept(MUSIC_DISC_HALLELUJAH);
                        entries.accept(MUSIC_DISC_CHAKA_HFTF);
                        entries.accept(MUSIC_DISC_BUCCIARATI_PS2);

                        entries.accept(ModBlocks.STEREO);
                        entries.accept(WORTHY_ARROW);
                        entries.accept(LUCKY_LIPSTICK);

                        entries.accept(CAT_REMAINS);
                        entries.accept(POLAR_BEAR_REMAINS);
                        entries.accept(MOOSHROOM_REMAINS);
                        entries.accept(GOAT_REMAINS);
                        entries.accept(LLAMA_REMAINS);
                        entries.accept(SILVERFISH_REMAINS);
                        entries.accept(OCELOT_REMAINS);
                        entries.accept(PARROT_REMAINS);
                        entries.accept(CHICKEN_REMAINS);
                        entries.accept(DOG_REMAINS);
                        entries.accept(AXOLOTL_REMAINS);
                        entries.accept(MEMORY_PAWN);
                        entries.accept(MEMORY_ROOK);
                        entries.accept(MEMORY_KNIGHT);
                        entries.accept(MEMORY_BISHOP);
                        entries.accept(MEMORY_QUEEN);
                        entries.accept(MEMORY_KING);
                        entries.accept(MEMORY_PAWN_WHITE);
                        entries.accept(MEMORY_ROOK_WHITE);
                        entries.accept(MEMORY_KNIGHT_WHITE);
                        entries.accept(MEMORY_BISHOP_WHITE);
                        entries.accept(MEMORY_QUEEN_WHITE);
                        entries.accept(MEMORY_KING_WHITE);
                        entries.accept(EXP_BISHOP);

                        entries.accept(STRAY_CAT_ANIME);
                        entries.accept(STRAY_CAT_MANGA);

                        entries.accept(TOTEM_OF_DOOM);

                    }).build());

    public static final CreativeModeTab JOJO_BUILDING_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "jojo_building_blocks"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.jojo_building_blocks"))
                    .icon(() -> new ItemStack(ModBlocks.GODDESS_STATUE_BLOCK)).displayItems((displayContext, entries) -> {
                        entries.accept(ModBlocks.WOODEN_MANOR_TABLE);
                        entries.accept(ModBlocks.WOODEN_MANOR_CHAIR);
                        entries.accept(ModBlocks.COFFIN_BLOCK);
                        entries.accept(ModBlocks.WOOL_SLAB_WHITE);
                        entries.accept(ModBlocks.WOOL_SLAB_BLACK);
                        entries.accept(ModBlocks.WOOL_SLAB_BLUE);
                        entries.accept(ModBlocks.WOOL_SLAB_BROWN);
                        entries.accept(ModBlocks.WOOL_SLAB_CYAN);
                        entries.accept(ModBlocks.WOOL_SLAB_DARK_GREEN);
                        entries.accept(ModBlocks.WOOL_SLAB_DARK_GREY);
                        entries.accept(ModBlocks.WOOL_SLAB_GREEN);
                        entries.accept(ModBlocks.WOOL_SLAB_LIGHT_BLUE);
                        entries.accept(ModBlocks.WOOL_SLAB_LIGHT_GREY);
                        entries.accept(ModBlocks.WOOL_SLAB_MAGENTA);
                        entries.accept(ModBlocks.WOOL_SLAB_ORANGE);
                        entries.accept(ModBlocks.WOOL_SLAB_PURPLE);
                        entries.accept(ModBlocks.WOOL_SLAB_PINK);
                        entries.accept(ModBlocks.WOOL_SLAB_RED);
                        entries.accept(ModBlocks.WOOL_SLAB_YELLOW);
                        entries.accept(ModBlocks.WOOL_STAIRS_WHITE);
                        entries.accept(ModBlocks.WOOL_STAIRS_BLACK);
                        entries.accept(ModBlocks.WOOL_STAIRS_BLUE);
                        entries.accept(ModBlocks.WOOL_STAIRS_BROWN);
                        entries.accept(ModBlocks.WOOL_STAIRS_CYAN);
                        entries.accept(ModBlocks.WOOL_STAIRS_DARK_GREEN);
                        entries.accept(ModBlocks.WOOL_STAIRS_DARK_GREY);
                        entries.accept(ModBlocks.WOOL_STAIRS_GREEN);
                        entries.accept(ModBlocks.WOOL_STAIRS_LIGHT_BLUE);
                        entries.accept(ModBlocks.WOOL_STAIRS_LIGHT_GREY);
                        entries.accept(ModBlocks.WOOL_STAIRS_MAGENTA);
                        entries.accept(ModBlocks.WOOL_STAIRS_ORANGE);
                        entries.accept(ModBlocks.WOOL_STAIRS_PURPLE);
                        entries.accept(ModBlocks.WOOL_STAIRS_PINK);
                        entries.accept(ModBlocks.WOOL_STAIRS_RED);
                        entries.accept(ModBlocks.WOOL_STAIRS_YELLOW);
                        entries.accept(ModBlocks.ANCIENT_METEOR);
                        entries.accept(ModBlocks.METEOR_BLOCK);
                        entries.accept(ModBlocks.IMPACT_MOUND);
                        entries.accept(ModBlocks.AJA_ORE);
                        entries.accept(ModBlocks.DEEPSLATE_AJA_ORE);
                        entries.accept(ModBlocks.AJA_BLOCK);
                        entries.accept(ModBlocks.FROZEN_DIRT);
                        entries.accept(ModBlocks.FROZEN_STONE);
                        entries.accept(ModBlocks.FROZEN_COBBLESTONE);
                        entries.accept(ModBlocks.FROZEN_DEEPSLATE);
                        entries.accept(ModBlocks.FROZEN_COBBLED_DEEPSLATE);
                        entries.accept(ModBlocks.FROZEN_STONE_BRICKS);
                        entries.accept(ModBlocks.FROZEN_DIORITE);
                        entries.accept(ModBlocks.FROZEN_ANDESITE);
                        entries.accept(ModBlocks.FROZEN_GRANITE);
                        entries.accept(ModBlocks.FROZEN_SAND);
                        entries.accept(ModBlocks.FROZEN_SANDSTONE);
                        entries.accept(ModBlocks.FROZEN_RED_SAND);
                        entries.accept(ModBlocks.FROZEN_RED_SANDSTONE);
                        entries.accept(ModBlocks.FROZEN_GRAVEL);
                        entries.accept(ModBlocks.FROZEN_OBSIDIAN);
                        entries.accept(ModBlocks.FROZEN_NETHERRACK);
                        entries.accept(ModBlocks.FROZEN_NETHER_BRICKS);
                        entries.accept(ModBlocks.FROZEN_END_STONE);
                        entries.accept(ModBlocks.SHINY_QUARTZ);
                        entries.accept(ModBlocks.SHINY_QUARTZ_TILES);
                        entries.accept(ModBlocks.REGAL_FLOOR);
                        entries.accept(ModBlocks.REGAL_WALL);

                        entries.accept(ModBlocks.GINKGO_LOG);
                        entries.accept(ModBlocks.GINKGO_PLANKS);
                        entries.accept(ModBlocks.GINKGO_LEAVES);
                        entries.accept(ModBlocks.GINKGO_WOOD);
                        entries.accept(ModBlocks.STRIPPED_GINKGO_WOOD);
                        entries.accept(ModBlocks.STRIPPED_GINKGO_LOG);
                        entries.accept(ModBlocks.GINKGO_SAPLING);
                        entries.accept(ModBlocks.GINKGO_DOOR);
                        entries.accept(ModBlocks.FANCY_GINKGO_DOOR);
                        entries.accept(ModBlocks.GINKGO_SIGN);
                        entries.accept(ModBlocks.GINKGO_HANGING_SIGN);
                        entries.accept(ModBlocks.GINKGO_TRAPDOOR);
                        entries.accept(ModBlocks.AUTUMN_LEAVES);
                        entries.accept(ModBlocks.GINKGO_STAIRS);
                        entries.accept(ModBlocks.GINKGO_SLAB);
                        entries.accept(ModBlocks.GINKGO_FENCE);
                        entries.accept(ModBlocks.GINKGO_FENCE_GATE);
                        entries.accept(ModBlocks.GINKGO_PRESSURE_PLATE);
                        entries.accept(ModBlocks.GINKGO_BUTTON);
                        entries.accept(GINKGO_BOAT);
                        entries.accept(GINKGO_CHEST_BOAT);
                        entries.accept(ModBlocks.GINKGO_FALLEN_LEAVES);
                        entries.accept(ModBlocks.GODDESS_STATUE_BLOCK);
                        entries.accept(ModBlocks.WALL_STREET_SIGN_DIO);
                        entries.accept(ModBlocks.WALL_STREET_SIGN_RIGHT);
                        entries.accept(ModBlocks.WALL_STREET_SIGN_STOP);
                        entries.accept(ModBlocks.WALL_STREET_SIGN_YIELD);
                        entries.accept(ModBlocks.WALL_STREET_SIGN_DANGER);
                        entries.accept(STREET_SIGN_DIO_BLOCK_ITEM);
                        entries.accept(STREET_SIGN_RIGHT_BLOCK_ITEM);
                        entries.accept(STREET_SIGN_STOP_BLOCK_ITEM);
                        entries.accept(STREET_SIGN_YIELD_BLOCK_ITEM);
                        entries.accept(STREET_SIGN_DANGER_BLOCK_ITEM);
                        entries.accept(ModBlocks.GLASS_DOOR);
                        entries.accept(ModBlocks.CEILING_LIGHT);
                        entries.accept(ModBlocks.WALL_LANTERN);
                        entries.accept(FANCY_LIGHTER);
                        entries.accept(ModBlocks.MIRROR);
                        entries.accept(ModBlocks.BARBED_WIRE);
                        entries.accept(PAINTING_VAN_GOUGH);
                        entries.accept(PAINTING_MONA_LISA);
                        entries.accept(PAINTING_BIRTH_OF_VENUS);
                        entries.accept(ModBlocks.FLESH_BLOCK);
                        entries.accept(ModItems.FLESH_BUCKET);
                        entries.accept(ModBlocks.WIRE_TRAP);
                        entries.accept(ModBlocks.BARBED_WIRE_BUNDLE);
                        entries.accept(ModBlocks.LOCACACA_CACTUS);
                        entries.accept(ModBlocks.CULTIVATION_POT);
                        entries.accept(ModBlocks.MELON_PARFAIT);

                    }).build());


    public static void putDiscNBT(Item IT, CreativeModeTab.Output entries){
        if (IT instanceof StandDiscItem SE){
            ItemStack baseDisc = IT.getDefaultInstance();
            baseDisc.getOrCreateTagElement("Memory").putByte("Level", (byte) 0);
            entries.accept(baseDisc);
            if (SE.standPowers.getMaxLevel() > 1) {
                ItemStack baseDisc2 = IT.getDefaultInstance();
                baseDisc2.getOrCreateTagElement("Memory").putByte("Level", (byte) SE.standPowers.getMaxLevel());
                entries.accept(baseDisc2);
            }
        }
    }

    public static final CreativeModeTab STAND_DISC_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "jojo_discs"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.jojo_discs"))
                    .icon(() -> new ItemStack(STAND_DISC_STAR_PLATINUM)).displayItems((displayContext, entries) -> {
                        //Add all items from the Jojo mod tab here

                        entries.accept(STAND_DISC_STAR_PLATINUM);
                        entries.accept(MAX_STAND_DISC_STAR_PLATINUM);
                        entries.accept(STAND_DISC_THE_WORLD);
                        entries.accept(MAX_STAND_DISC_THE_WORLD);
                        entries.accept(STAND_DISC_MAGICIANS_RED);
                        entries.accept(MAX_STAND_DISC_MAGICIANS_RED);
                        entries.accept(STAND_DISC_JUSTICE);
                        entries.accept(MAX_STAND_DISC_JUSTICE);
                        entries.accept(STAND_DISC_ANUBIS);
                        entries.accept(MAX_STAND_DISC_ANUBIS);
                        entries.accept(STAND_DISC_RATT);
                        entries.accept(MAX_STAND_DISC_RATT);
                        entries.accept(STAND_DISC_KILLER_QUEEN);
                        entries.accept(MAX_STAND_DISC_KILLER_QUEEN);
                        entries.accept(STAND_DISC_GOLD_EXPERIENCE);
                        entries.accept(MAX_STAND_DISC_GOLD_EXPERIENCE);
                        entries.accept(CREATIVE_STAND_DISC_GER);
                        entries.accept(STAND_DISC_PURPLE_HAZE);
                        entries.accept(MAX_STAND_DISC_PURPLE_HAZE);
                        entries.accept(STAND_DISC_WHITE_ALBUM);
                        entries.accept(MAX_STAND_DISC_WHITE_ALBUM);
                        entries.accept(STAND_DISC_KING_CRIMSON);
                        entries.accept(MAX_STAND_DISC_KING_CRIMSON);
                        entries.accept(STAND_DISC_GREEN_DAY);
                        entries.accept(MAX_STAND_DISC_GREEN_DAY);
                        entries.accept(STAND_DISC_DIVER_DOWN);
                        entries.accept(MAX_STAND_DISC_DIVER_DOWN);
                        entries.accept(STAND_DISC_SOFT_AND_WET);
                        entries.accept(MAX_STAND_DISC_SOFT_AND_WET);
                        entries.accept(STAND_DISC_WALKING_HEART);
                        entries.accept(MAX_STAND_DISC_WALKING_HEART);
                        entries.accept(STAND_DISC_CINDERELLA);
                        entries.accept(STAND_DISC_ACHTUNG);
                        entries.accept(STAND_DISC_BLACK_SABBATH);
                        entries.accept(STAND_DISC_MANHATTAN_TRANSFER);
                        entries.accept(STAND_DISC_SURVIVOR);
                        entries.accept(STAND_DISC_HEY_YA);
                        entries.accept(STAND_DISC_MANDOM);
                        entries.accept(STAND_DISC_20_CENTURY_BOY);
                        entries.accept(STAND_DISC_CALIFORNIA_KING_BED);
                        entries.accept(STAND_DISC_KING_NOTHING);
                        entries.accept(STAND_DISC_LYIN_EYES);

                    }).build());

    public static final CreativeModeTab JOJO_VISAGE_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "jojo_visage"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.jojo_visage"))
                    .icon(() -> new ItemStack(BLANK_MASK)).displayItems((displayContext, entries) -> {
                        //Add all visages here

                        entries.accept(BLANK_MASK);
                        entries.accept(MODIFICATION_MASK);
                        entries.accept(SPEEDWAGON_MASK);
                        entries.accept(DIO_VAMPIRE_MASK);
                        entries.accept(STRAIZO_VAMPIRE_MASK);
                        entries.accept(JOTARO_MASK);
                        entries.accept(AVDOL_MASK);
                        entries.accept(KAKYOIN_MASK);
                        entries.accept(POLNAREFF_MASK);
                        entries.accept(KHAN_MASK);
                        entries.accept(BLACK_POLNAREFF_MASK);
                        entries.accept(SPEEDWAGON_FOUNDATION_MASK);
                        entries.accept(SHADOW_DIO_MASK);
                        entries.accept(DIO_MASK);
                        entries.accept(ENYA_MASK);
                        entries.accept(CHAKA_MASK);
                        entries.accept(JOTARO_4_MASK);
                        entries.accept(AYA_MASK);
                        entries.accept(KIRA_PART_FOUR_MASK);
                        entries.accept(KOSAKU_MASK);
                        entries.accept(KIRASAKU_MASK);
                        entries.accept(HAYATO_KAWAJIRI_MASK);
                        entries.accept(GIORNO_MASK);
                        entries.accept(GIORNO_BOSS_MASK);
                        entries.accept(POLPO_MASK);
                        entries.accept(MISTA_MASK);
                        entries.accept(ABBACCHIO_MASK);
                        entries.accept(FUGO_MASK);
                        entries.accept(FUGO_FEEDBACK_MASK);
                        entries.accept(BOSS_MASK);
                        entries.accept(DIAVOLO_MASK);
                        entries.accept(DOPPIO_MASK);
                        entries.accept(NARANCIA_GHIRGA_MASK);
                        entries.accept(GHIACCIO_MASK);
                        entries.accept(CIOCCOLATA_MASK);
                        entries.accept(JOTARO_6_MASK);
                        entries.accept(JOHNGALLIA_MASK);
                        entries.accept(ANASUI_MASK);
                        entries.accept(FEM_ANASUI_MASK);
                        entries.accept(ANAKISS_MASK);
                        entries.accept(GUCCIO_MASK);
                        entries.accept(JOHNNY_MASK);
                        entries.accept(GYRO_MASK);
                        entries.accept(LUCY_MASK);
                        entries.accept(STEVEN_MASK);
                        entries.accept(DIEGO_MASK);
                        entries.accept(DIEGO_2_MASK);
                        entries.accept(SANDMAN_MASK);
                        entries.accept(POCOLOCO_MASK);
                        entries.accept(OYECOMOVA_MASK);
                        entries.accept(TIM_MASK);
                        entries.accept(MAGENTA_MAGENTA_MASK);
                        entries.accept(SHERIFF_MASK);
                        entries.accept(RINGO_MASK);
                        entries.accept(VALENTINE_MASK);
                        entries.accept(DOT_HAN_MASK);
                        entries.accept(AVDUL_MASK);
                        entries.accept(BLACKMORE_MASK);
                        entries.accept(JOSUKE_PART_EIGHT_MASK);
                        entries.accept(YASUHO_HIROSE_MASK);
                        entries.accept(KIRA_PART_EIGHT_MASK);
                        entries.accept(DAIYA_MASK);
                        entries.accept(DAIYA_2_MASK);
                        entries.accept(HATO_MASK);
                        entries.accept(NORISUKE_MASK);
                        entries.accept(LAEM_MASK);
                        entries.accept(SHIZUKA_MASK);
                        entries.accept(RAT_MASK);

                    }).build());

    public static final CreativeModeTab WIP_FEATURE = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "jojo_wip_features"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.jojo_wip_features"))
                    .icon(() -> new ItemStack(AJA)).displayItems((displayContext, entries) -> {
                        //Add all items from the Jojo mod tab here
                    	//entries.accept(ModBlocks.CHESSBOARD_BLOCK);
                        entries.accept(ModBlocks.SUPERFLY_BLOCK);
                        entries.accept(FALCON_SPAWN_EGG);
                        entries.accept(STAND_DISC_D4C);
                        entries.accept(MAX_STAND_DISC_D4C);
                        entries.accept(STAND_DISC_OZON_BABY);
                        entries.accept(STEEL_BALL);
                        entries.accept(WRECKING_BALL);
                        entries.accept(PAINTING_SPIRAL);
                        entries.accept(RIGHT_EYE);
                        entries.accept(STAND_DISC_TUSK);
                        entries.accept(MAX_STAND_DISC_TUSK);
                        entries.accept(CHAMOMILE_SEEDS);
                        entries.accept(CHAMOMILE);
                        entries.accept(MINT_SEEDS);
                        entries.accept(MINT);
                        entries.accept(HERB_TEA);
                        entries.accept(STAND_DISC_METALLICA);
                        entries.accept(MAX_STAND_DISC_METALLICA);
                        entries.accept(STAND_DISC_BAD_COMPANY);
                        entries.accept(MAX_STAND_DISC_BAD_COMPANY);
                        entries.accept(STAND_DISC_EMPEROR);
                        entries.accept(MAX_STAND_DISC_EMPEROR);
                        entries.accept(STAND_DISC_PLANET_WAVES);
                        entries.accept(MAX_STAND_DISC_PLANET_WAVES);
                        entries.accept(STAND_DISC_TWO_HUNDRED_BALLOONS);
                        entries.accept(MAX_STAND_DISC_TWO_HUNDRED_BALLOONS);
                        entries.accept(STAND_DISC_OASIS);
                        entries.accept(MAX_STAND_DISC_OASIS);
                        entries.accept(STAND_DISC_PEARL_JAM);
                        entries.accept(STAND_DISC_JJF);
                        entries.accept(MAX_STAND_DISC_JJF);
                        entries.accept(STAND_DISC_CATCH_THE_RAINBOW);

                        entries.accept(STAND_DISC_SILVER_CHARIOT);
                        entries.accept(MAX_STAND_DISC_SILVER_CHARIOT);
                        entries.accept(STAND_DISC_WHITESNAKE);
                        entries.accept(MAX_STAND_DISC_WHITESNAKE);
                        entries.accept(STAND_DISC_SEX_PISTOLS);
                        entries.accept(CURSED_BONE);
                        entries.accept(FabricBlocks.GREEN_BABY_SAPLING.asItem());
                        entries.accept(TALL_GREEN_BABY_SAPLING);
        entries.accept(FabricBlocks.SMALL_GREEN_BABY_SAPLING.asItem());
                        entries.accept(FabricBlocks.MEDIUM_GREEN_BABY_SAPLING.asItem());
                        entries.accept(GREEN_BABY);
                        entries.accept(STAND_DISC_C_MOON);
                        entries.accept(MAX_STAND_DISC_C_MOON);
                        if (ClientNetworking.getAppropriateConfig().whitesnakeSettings.sightDiscStealEnabled) {
                            entries.accept(SIGHT_DISC);
                        }
                        entries.accept(MEMORY_DISC);
                        if (ClientNetworking.getAppropriateConfig().whitesnakeSettings.hearingDiscStealEnabled) {
                            entries.accept(HEARING_DISC);
                        }
                        entries.accept(JUMP_BACK_COMMAND_DISC);
                        entries.accept(ATTACK_COMMAND_DISC);
                        entries.accept(FORGET_COMMAND_DISC);
                        entries.accept(EXPLOSIVE_COMMAND_DISC);
                        entries.accept(PUCCI_MASK);
                        entries.accept(PUCCI_MANGA_MASK);
                        entries.accept(HALLUCINATORY_ACID_HEIGHT_1);
                        entries.accept(HALLUCINATORY_ACID_HEIGHT_2);
                        entries.accept(HALLUCINATORY_ACID_HEIGHT_3);
                        entries.accept(HALLUCINATORY_ACID_HEIGHT_4);
                        entries.accept(HALLUCINATORY_ACID_WALL);
                        entries.accept(ModBlocks.GAMBLING_TABLE);
                        entries.accept(ModBlocks.MAGICIANS_STATUE_BLOCK);
                        entries.accept(ModBlocks.METEORITE_OBELISK_BLOCK);

                        entries.accept(ZOMBIE_HORSE_THREAD);
                        entries.accept(ZOMBIE_HORSE_MURAL);
                        entries.accept(PAINTING_ZOMBIE_HORSE);

                        entries.accept(BANANA);
                        entries.accept(BANANA_PEEL);

                        entries.accept(TONIO_MASK);
                        entries.accept(STAND_DISC_MADE_IN_HEAVEN);
                        entries.accept(MAX_STAND_DISC_MADE_IN_HEAVEN);
                        entries.accept(ModBlocks.DEFAULT_PLUSH);
                        entries.accept(ModBlocks.STARPLATINUM_PLUSH);
                    }).build());
    public static final CreativeModeTab FOG_BLOCK_ITEMS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(Roundabout.MOD_ID, "justice_fog_items"),
            FabricItemGroup.builder().title(Component.translatable("itemgroup.justice_fog_items")).hideTitle()
                    .icon(() -> new ItemStack(FOG_DIRT)).displayItems((displayContext, entries) -> {
                        //Add all items from the Jojo mod tab here

                        entries.accept(FOG_DIRT_COATING);
                        entries.accept(FOG_DIRT);
                        entries.accept(FOG_TRAP);

                        for(Item i : ModBlocks.gennedFogItems){
                            entries.accept(i);
                        }

                    }).build());


    public static void register(){
        /*Common Code Bridge*/
        ModItems.STAND_ARROW = STAND_ARROW;
        ModItems.STAND_BEETLE_ARROW = STAND_BEETLE_ARROW;
        ModItems.WORTHY_ARROW = WORTHY_ARROW;
        ModItems.STAND_ARROW_SHARD = STAND_ARROW_SHARD;
        ModItems.STAND_DISC_STAR_PLATINUM = STAND_DISC_STAR_PLATINUM;
        ((MaxStandDiscItem)MAX_STAND_DISC_STAR_PLATINUM).baseDisc = ((StandDiscItem)STAND_DISC_STAR_PLATINUM);
        ModItems.MAX_STAND_DISC_STAR_PLATINUM = MAX_STAND_DISC_STAR_PLATINUM;
        ModItems.STAND_DISC_THE_WORLD = STAND_DISC_THE_WORLD;
        ((MaxStandDiscItem)MAX_STAND_DISC_THE_WORLD).baseDisc = ((StandDiscItem)STAND_DISC_THE_WORLD);
        ModItems.MAX_STAND_DISC_THE_WORLD = MAX_STAND_DISC_THE_WORLD;
        ModItems.STAND_DISC_D4C = STAND_DISC_D4C;
        ((MaxStandDiscItem)MAX_STAND_DISC_D4C).baseDisc = ((StandDiscItem)STAND_DISC_D4C);
        ModItems.MAX_STAND_DISC_D4C = MAX_STAND_DISC_D4C;
        ModItems.STAND_DISC_MAGICIANS_RED = STAND_DISC_MAGICIANS_RED;
        ((MaxStandDiscItem)MAX_STAND_DISC_MAGICIANS_RED).baseDisc = ((StandDiscItem)STAND_DISC_MAGICIANS_RED);
        ModItems.MAX_STAND_DISC_MAGICIANS_RED = MAX_STAND_DISC_MAGICIANS_RED;
        ModItems.STAND_DISC_JUSTICE = STAND_DISC_JUSTICE;
        ((MaxStandDiscItem)MAX_STAND_DISC_JUSTICE).baseDisc = ((StandDiscItem)STAND_DISC_JUSTICE);
        ModItems.MAX_STAND_DISC_JUSTICE = MAX_STAND_DISC_JUSTICE;
   /*     ((MaxStandDiscItem)MAX_STAND_DISC_D4C).baseDisc = ((StandDiscItem)STAND_DISC_D4C);
        ModItems.MAX_STAND_DISC_D4C = MAX_STAND_DISC_D4C;
        ModItems.STAND_DISC_D4C = STAND_DISC_D4C; */
        ModItems.MAX_STAND_DISC_GREEN_DAY = MAX_STAND_DISC_GREEN_DAY;
        ModItems.STAND_DISC_GREEN_DAY = STAND_DISC_GREEN_DAY;
        ((MaxStandDiscItem)MAX_STAND_DISC_GREEN_DAY).baseDisc = ((StandDiscItem)STAND_DISC_GREEN_DAY);
        ModItems.MAX_STAND_DISC_MADE_IN_HEAVEN = MAX_STAND_DISC_MADE_IN_HEAVEN;
        ModItems.STAND_DISC_MADE_IN_HEAVEN = STAND_DISC_MADE_IN_HEAVEN;
        ((MaxStandDiscItem)MAX_STAND_DISC_MADE_IN_HEAVEN).baseDisc = ((StandDiscItem)STAND_DISC_MADE_IN_HEAVEN);
        ModItems.MAX_STAND_DISC_RATT = MAX_STAND_DISC_RATT;
        ModItems.MAX_STAND_DISC_PURPLE_HAZE = MAX_STAND_DISC_PURPLE_HAZE;
        ModItems.STAND_DISC_PURPLE_HAZE = STAND_DISC_PURPLE_HAZE;
        ((MaxStandDiscItem)MAX_STAND_DISC_PURPLE_HAZE).baseDisc = ((StandDiscItem)STAND_DISC_PURPLE_HAZE);
        ModItems.STAND_DISC_KING_CRIMSON = STAND_DISC_KING_CRIMSON;
        ((MaxStandDiscItem)MAX_STAND_DISC_KING_CRIMSON).baseDisc = ((StandDiscItem)STAND_DISC_KING_CRIMSON);
        ModItems.MAX_STAND_DISC_KING_CRIMSON = MAX_STAND_DISC_KING_CRIMSON;
        ModItems.STAND_DISC_JJF = STAND_DISC_JJF;
        ((MaxStandDiscItem)MAX_STAND_DISC_JJF).baseDisc = ((StandDiscItem)STAND_DISC_JJF);
        ModItems.MAX_STAND_DISC_JJF = MAX_STAND_DISC_JJF;
        ModItems.CURSED_BONE = CURSED_BONE;
        ModItems.GREEN_BABY = GREEN_BABY;
        ModItems.STAND_DISC_C_MOON = STAND_DISC_C_MOON;
        ModItems.MAX_STAND_DISC_C_MOON = MAX_STAND_DISC_C_MOON;
        ModItems.STAND_DISC_WHITESNAKE = STAND_DISC_WHITESNAKE;
        ((MaxStandDiscItem) MAX_STAND_DISC_WHITESNAKE).baseDisc = (StandDiscItem) STAND_DISC_WHITESNAKE;
        ModItems.MAX_STAND_DISC_WHITESNAKE = MAX_STAND_DISC_WHITESNAKE;
        ModItems.SIGHT_DISC = SIGHT_DISC;
        ModItems.MEMORY_DISC = MEMORY_DISC;
        ModItems.HEARING_DISC = HEARING_DISC;
        ModItems.JUMP_BACK_COMMAND_DISC = JUMP_BACK_COMMAND_DISC;
        ModItems.ATTACK_COMMAND_DISC = ATTACK_COMMAND_DISC;
        ModItems.FORGET_COMMAND_DISC = FORGET_COMMAND_DISC;
        ModItems.EXPLOSIVE_COMMAND_DISC = EXPLOSIVE_COMMAND_DISC;
        ModItems.HALLUCINATORY_ACID_HEIGHT_1 = HALLUCINATORY_ACID_HEIGHT_1;
        ModItems.HALLUCINATORY_ACID_HEIGHT_2 = HALLUCINATORY_ACID_HEIGHT_2;
        ModItems.HALLUCINATORY_ACID_HEIGHT_3 = HALLUCINATORY_ACID_HEIGHT_3;
        ModItems.HALLUCINATORY_ACID_HEIGHT_4 = HALLUCINATORY_ACID_HEIGHT_4;
        ModItems.HALLUCINATORY_ACID_WALL = HALLUCINATORY_ACID_WALL;
        ModItems.PUCCI_MASK = PUCCI_MASK;
        ModItems.PUCCI_MANGA_MASK = PUCCI_MANGA_MASK;
        ModItems.NARANCIA_GHIRGA_MASK = NARANCIA_GHIRGA_MASK;

        ModItems.STAND_DISC_RATT = STAND_DISC_RATT;
        ((MaxStandDiscItem)MAX_STAND_DISC_RATT).baseDisc = ((StandDiscItem)STAND_DISC_RATT);
        ModItems.MAX_STAND_DISC_ANUBIS = MAX_STAND_DISC_ANUBIS;
        ModItems.STAND_DISC_ANUBIS = STAND_DISC_ANUBIS;
        ((MaxStandDiscItem)MAX_STAND_DISC_ANUBIS).baseDisc = ((StandDiscItem)STAND_DISC_ANUBIS);
        ModItems.MAX_STAND_DISC_TUSK = MAX_STAND_DISC_TUSK;
        ModItems.STAND_DISC_WHITE_ALBUM = STAND_DISC_WHITE_ALBUM;
        ((MaxStandDiscItem)MAX_STAND_DISC_WHITE_ALBUM).baseDisc = ((StandDiscItem)STAND_DISC_WHITE_ALBUM);
        ModItems.MAX_STAND_DISC_WHITE_ALBUM = MAX_STAND_DISC_WHITE_ALBUM;
        ModItems.STAND_DISC_TUSK = STAND_DISC_TUSK;
        ((MaxStandDiscItem)MAX_STAND_DISC_TUSK).baseDisc = ((StandDiscItem)STAND_DISC_TUSK);
        ModItems.STAND_DISC_OASIS = STAND_DISC_OASIS;
        ModItems.MAX_STAND_DISC_OASIS = MAX_STAND_DISC_OASIS;
        ((MaxStandDiscItem)MAX_STAND_DISC_OASIS).baseDisc = ((StandDiscItem)STAND_DISC_OASIS);
        ModItems.STAND_DISC_SOFT_AND_WET = STAND_DISC_SOFT_AND_WET;
        ModItems.MAX_STAND_DISC_SOFT_AND_WET = MAX_STAND_DISC_SOFT_AND_WET;
        ((MaxStandDiscItem)MAX_STAND_DISC_SOFT_AND_WET).baseDisc = ((StandDiscItem)STAND_DISC_SOFT_AND_WET);
        ModItems.STAND_DISC_PLANET_WAVES = STAND_DISC_PLANET_WAVES;
        ModItems.MAX_STAND_DISC_PLANET_WAVES = MAX_STAND_DISC_PLANET_WAVES;
        ((MaxStandDiscItem)MAX_STAND_DISC_PLANET_WAVES).baseDisc = ((StandDiscItem)STAND_DISC_PLANET_WAVES);
        ModItems.STAND_DISC_TWO_HUNDRED_BALLOONS = STAND_DISC_TWO_HUNDRED_BALLOONS;
        ModItems.MAX_STAND_DISC_TWO_HUNDRED_BALLOONS = MAX_STAND_DISC_TWO_HUNDRED_BALLOONS;
        ((MaxStandDiscItem)MAX_STAND_DISC_TWO_HUNDRED_BALLOONS).baseDisc = ((StandDiscItem)STAND_DISC_TWO_HUNDRED_BALLOONS);
        ModItems.STAND_DISC_EMPEROR = STAND_DISC_EMPEROR;
        ModItems.MAX_STAND_DISC_EMPEROR = MAX_STAND_DISC_EMPEROR;
        ((MaxStandDiscItem)MAX_STAND_DISC_EMPEROR).baseDisc = ((StandDiscItem)STAND_DISC_EMPEROR);
        ModItems.STAND_DISC_KILLER_QUEEN = STAND_DISC_KILLER_QUEEN;
        ((MaxStandDiscItem)MAX_STAND_DISC_KILLER_QUEEN).baseDisc = ((StandDiscItem)STAND_DISC_KILLER_QUEEN);
        ModItems.MAX_STAND_DISC_KILLER_QUEEN = MAX_STAND_DISC_KILLER_QUEEN;
        ModItems.STAND_DISC_BAD_COMPANY = STAND_DISC_BAD_COMPANY;
        ((MaxStandDiscItem)MAX_STAND_DISC_BAD_COMPANY).baseDisc = ((StandDiscItem)STAND_DISC_BAD_COMPANY);
        ModItems.MAX_STAND_DISC_BAD_COMPANY = MAX_STAND_DISC_BAD_COMPANY;
        ModItems.STAND_DISC_CINDERELLA = STAND_DISC_CINDERELLA;
        ModItems.STAND_DISC_MANHATTAN_TRANSFER = STAND_DISC_MANHATTAN_TRANSFER;
        ModItems.STAND_DISC_BLACK_SABBATH = STAND_DISC_BLACK_SABBATH;
        ModItems.STAND_DISC_PEARL_JAM = STAND_DISC_PEARL_JAM;
        ModItems.STAND_DISC_HEY_YA = STAND_DISC_HEY_YA;
        ModItems.STAND_DISC_MANDOM = STAND_DISC_MANDOM;
        ModItems.STAND_DISC_SURVIVOR = STAND_DISC_SURVIVOR;
        ModItems.STAND_DISC_CALIFORNIA_KING_BED = STAND_DISC_CALIFORNIA_KING_BED;
        ModItems.STAND_DISC_ACHTUNG = STAND_DISC_ACHTUNG;
        ModItems.STAND_DISC_OZON_BABY = STAND_DISC_OZON_BABY;
        ModItems.STAND_DISC_CENTURY_BOY = STAND_DISC_20_CENTURY_BOY;
        ModItems.STAND_DISC_LYIN_EYES = STAND_DISC_LYIN_EYES;
        ModItems.STAND_DISC_METALLICA = STAND_DISC_METALLICA;
        ModItems.MAX_STAND_DISC_METALLICA = MAX_STAND_DISC_METALLICA;
        ((MaxStandDiscItem)MAX_STAND_DISC_METALLICA).baseDisc = ((StandDiscItem)STAND_DISC_METALLICA);
        ModItems.STAND_DISC_WALKING_HEART = STAND_DISC_WALKING_HEART;
        ModItems.MAX_STAND_DISC_WALKING_HEART = MAX_STAND_DISC_WALKING_HEART;
        ((MaxStandDiscItem)MAX_STAND_DISC_WALKING_HEART).baseDisc = ((StandDiscItem)STAND_DISC_WALKING_HEART);
        ModItems.STAND_DISC_DIVER_DOWN = STAND_DISC_DIVER_DOWN;
        ((MaxStandDiscItem)MAX_STAND_DISC_DIVER_DOWN).baseDisc = ((StandDiscItem)STAND_DISC_DIVER_DOWN);
        ModItems.MAX_STAND_DISC_DIVER_DOWN = MAX_STAND_DISC_DIVER_DOWN;
        ModItems.STAND_DISC_GOLD_EXPERIENCE = STAND_DISC_GOLD_EXPERIENCE;
        ((MaxStandDiscItem)MAX_STAND_DISC_GOLD_EXPERIENCE).baseDisc = ((StandDiscItem)STAND_DISC_GOLD_EXPERIENCE);
        ModItems.MAX_STAND_DISC_GOLD_EXPERIENCE = MAX_STAND_DISC_GOLD_EXPERIENCE;
        ModItems.CREATIVE_STAND_DISC_GER = CREATIVE_STAND_DISC_GER;
       /* ModItems.STAND_DISC_CREAM = STAND_DISC_CREAM;
        ((MaxStandDiscItem)MAX_STAND_DISC_CREAM).baseDisc = ((StandDiscItem)STAND_DISC_CREAM);
        ModItems.MAX_STAND_DISC_CREAM = MAX_STAND_DISC_CREAM;*/
        ModItems.STAND_DISC_SILVER_CHARIOT = STAND_DISC_SILVER_CHARIOT;
        ModItems.MAX_STAND_DISC_SILVER_CHARIOT = MAX_STAND_DISC_SILVER_CHARIOT;
        ((MaxStandDiscItem)MAX_STAND_DISC_SILVER_CHARIOT).baseDisc = ((StandDiscItem)STAND_DISC_SILVER_CHARIOT);
        ModItems.LUCK_UPGRADE = LUCK_UPGRADE;
        ModItems.EXECUTION_UPGRADE = EXECUTION_UPGRADE;
        ModItems.OCCULT_CHARGE = OCCULT_CHARGE;
        ModItems.TOTEM_OF_DOOM = TOTEM_OF_DOOM;
        ModItems.LUCK_SWORD = LUCK_SWORD;
        ModItems.SCISSORS = SCISSORS;
        ModItems.SACRIFICIAL_DAGGER = SACRIFICIAL_DAGGER;
        ModItems.WOODEN_GLAIVE = WOODEN_GLAIVE;
        ModItems.WOODEN_WAR_HAMMER = WOODEN_WAR_HAMMER;
        FuelRegistry.INSTANCE.add(ModItems.WOODEN_WAR_HAMMER,200);
        FuelRegistry.INSTANCE.add(ModItems.WOODEN_GLAIVE,200);
        ModItems.STONE_GLAIVE = STONE_GLAIVE;
        ModItems.STONE_WAR_HAMMER = STONE_WAR_HAMMER;
        ModItems.IRON_GLAIVE = IRON_GLAIVE;
        ModItems.IRON_WAR_HAMMER = IRON_WAR_HAMMER;
        ModItems.GOLDEN_GLAIVE = GOLDEN_GLAIVE;
        ModItems.GOLDEN_WAR_HAMMER = GOLDEN_WAR_HAMMER;
        ModItems.DIAMOND_GLAIVE = DIAMOND_GLAIVE;
        ModItems.DIAMOND_WAR_HAMMER = DIAMOND_WAR_HAMMER;
        ModItems.NETHERITE_GLAIVE = NETHERITE_GLAIVE;
        ModItems.NETHERITE_WAR_HAMMER = NETHERITE_WAR_HAMMER;
        ModItems.EXECUTIONER_AXE = EXECUTIONER_AXE;
        ModItems.BODY_BAG = BODY_BAG;
        ModItems.CREATIVE_BODY_BAG = CREATIVE_BODY_BAG;
        ModItems.HARPOON = HARPOON;
        ModItems.BOWLER_HAT = BOWLER_HAT;
        ModItems.HAIRSPRAY = HAIRSPRAY;
        ModItems.KNIFE = KNIFE;
        ModItems.KNIFE_BUNDLE = KNIFE_BUNDLE;
        ModItems.MATCH = MATCH;
        ModItems.MATCH_BUNDLE = MATCH_BUNDLE;
        ModItems.GASOLINE_CAN = GASOLINE_CAN;
        ModItems.GASOLINE_BUCKET = GASOLINE_BUCKET;
        ModItems.ANUBIS_ITEM = ANUBIS_ITEM;
        ModItems.SNUBNOSE_REVOLVER = SNUBNOSE_REVOLVER;
        ModItems.TOMMY_GUN = TOMMY_GUN;
        ModItems.COLT_REVOLVER = COLT_REVOLVER;
        ModItems.BERETTA_PISTOL = BERETTA_PISTOL;
        ModItems.SNUBNOSE_AMMO = SNUBNOSE_AMMO;
        ModItems.TOMMY_AMMO = TOMMY_AMMO;
        ModItems.JACKAL_RIFLE = JACKAL_RIFLE;
        ModItems.SNIPER_AMMO = SNIPER_AMMO;
        ModItems.PISTOL_AMMO = PISTOL_AMMO;
        ModItems.STAND_DISC = STAND_DISC;
        ModItems.COFFEE_GUM = COFFEE_GUM;
        ModItems.CHAMOMILE_SEEDS = CHAMOMILE_SEEDS;
        ModItems.MINT_SEEDS = MINT_SEEDS;
        ModItems.CHAMOMILE = CHAMOMILE;
        ModItems.MINT = MINT;
        ModItems.OZON_BABY = OZON_BABY;
        ModItems.GINKGO_LOG = GINKGO_LOG;
        ModItems.GINKGO_PLANKS = GINKGO_PLANKS;
        ModItems.GINKGO_LEAVES = GINKGO_LEAVES;
        ModItems.GINKGO_WOOD = GINKGO_WOOD;
        ModItems.STRIPPED_GINKGO_WOOD = STRIPPED_GINKGO_WOOD;
        ModItems.STRIPPED_GINKGO_LOG = STRIPPED_GINKGO_LOG;
        ModItems.GINKGO_SAPLING = GINKGO_SAPLING;
        ModItems.GINKGO_DOOR = GINKGO_DOOR;
        ModItems.FANCY_GINKGO_DOOR = FANCY_GINKGO_DOOR;
        ModItems.GINKGO_SIGN = GINKGO_SIGN;
        ModItems.GINKGO_HANGING_SIGN = GINKGO_HANGING_SIGN;
        ModItems.GINKGO_TRAPDOOR = GINKGO_TRAPDOOR;
        ModItems.AUTUMN_LEAVES = AUTUMN_LEAVES;
        ModItems.GINKGO_STAIRS = GINKGO_STAIRS;
        ModItems.GINKGO_SLAB = GINKGO_SLAB;
        ModItems.GINKGO_FENCE = GINKGO_FENCE;
        ModItems.GINKGO_FENCE_GATE = GINKGO_FENCE_GATE;
        ModItems.GINKGO_PRESSURE_PLATE = GINKGO_PRESSURE_PLATE;
        ModItems.GINKGO_BUTTON = GINKGO_BUTTON;
        ModItems.GINKGO_BOAT = GINKGO_BOAT;
        ModItems.GINKGO_CHEST_BOAT = GINKGO_CHEST_BOAT;
        ModItems.GINKGO_FALLEN_LEAVES = GINKGO_FALLEN_LEAVES ;
        FuelRegistry.INSTANCE.add(ModItems.GINKGO_FALLEN_LEAVES,100);
        ModItems.DIVINATION_TABLE = DIVINATION_TABLE ;
        ModItems.SUPERFLY_BLOCK = SUPERFLY_BLOCK;



        ModItems.HERB_TEA = HERB_TEA;
        ModItems.ANUBIS_2D = ANUBIS_2D;
        ModItems.METEORITE = METEORITE;
        ModItems.AJA = AJA;
        //ModItems.HAND = HAND;
        //ModItems.VILLAGER_HAND = VILLAGER_HAND;
        //ModItems.ILLAGER_HAND = ILLAGER_HAND;
        //ModItems.ROTTEN_HAND = ROTTEN_HAND;
        ModItems.ROAD_ROLLER = ROAD_ROLLER;
        ModItems.METEORITE_INGOT = METEORITE_INGOT;
        ModItems.IRON_BALL_CROSSBOW = IRON_BALL_CROSSBOW;
        ModItems.LOCACACA_PIT = LOCACACA_PIT;
        ModItems.SNAKE_SKIN = SNAKE_SKIN;
        ModItems.SNAKE_SKIN_BOOTS = SNAKE_SKIN_BOOTS;
        ModItems.SNAKE_OIL = SNAKE_OIL;
        ModItems.PIRANHA_BUCKET = PIRANHA_BUCKET;
        ModItems.PIRANHA = PIRANHA;
        ModItems.COOKED_PIRANHA = COOKED_PIRANHA;

        ModItems.STRAY_CAT_ANIME = STRAY_CAT_ANIME;
        ModItems.STRAY_CAT_MANGA = STRAY_CAT_MANGA;


        ((StreetSignBlock)FabricBlocks.STREET_SIGN_DIO).referenceItem = STREET_SIGN_DIO_BLOCK_ITEM.getDefaultInstance();
        ((StreetSignBlock)FabricBlocks.STREET_SIGN_RIGHT).referenceItem = STREET_SIGN_RIGHT_BLOCK_ITEM.getDefaultInstance();
        ((StreetSignBlock)FabricBlocks.STREET_SIGN_STOP).referenceItem = STREET_SIGN_STOP_BLOCK_ITEM.getDefaultInstance();
        ((StreetSignBlock)FabricBlocks.STREET_SIGN_YIELD).referenceItem = STREET_SIGN_YIELD_BLOCK_ITEM.getDefaultInstance();
        ((StreetSignBlock)FabricBlocks.STREET_SIGN_DANGER).referenceItem = STREET_SIGN_DANGER_BLOCK_ITEM.getDefaultInstance();
        ((AbstractHandBlock)FabricBlocks.HAND).referenceItem = HAND_BLOCK_ITEM.getDefaultInstance();
        ModItems.FANCY_LIGHTER = FANCY_LIGHTER;
        ModItems.HAND = HAND_BLOCK_ITEM;
        ModItems.STREET_SIGN_DIO_BLOCK_ITEM = STREET_SIGN_DIO_BLOCK_ITEM;
        ModItems.STREET_SIGN_RIGHT_BLOCK_ITEM = STREET_SIGN_RIGHT_BLOCK_ITEM;
        ModItems.STREET_SIGN_STOP_BLOCK_ITEM = STREET_SIGN_STOP_BLOCK_ITEM;
        ModItems.STREET_SIGN_YIELD_BLOCK_ITEM = STREET_SIGN_YIELD_BLOCK_ITEM;
        ModItems.STREET_SIGN_DANGER_BLOCK_ITEM = STREET_SIGN_DANGER_BLOCK_ITEM;
        ModItems.LOCACACA = LOCACACA;
        ModItems.LOCACACA_BRANCH = LOCACACA_BRANCH;
        ModItems.NEW_LOCACACA = NEW_LOCACACA;
        ModItems.LUCKY_LIPSTICK = LUCKY_LIPSTICK;

        ModItems.MEMORY_PAWN = MEMORY_PAWN;
        ModItems.MEMORY_BISHOP = MEMORY_BISHOP;
        ModItems.MEMORY_KNIGHT = MEMORY_KNIGHT;
        ModItems.MEMORY_ROOK = MEMORY_ROOK;
        ModItems.MEMORY_KING = MEMORY_KING;
        ModItems.MEMORY_QUEEN = MEMORY_QUEEN;
        ModItems.MEMORY_PAWN_WHITE = MEMORY_PAWN_WHITE;
        ModItems.MEMORY_BISHOP_WHITE = MEMORY_BISHOP_WHITE;
        ModItems.MEMORY_KNIGHT_WHITE = MEMORY_KNIGHT_WHITE;
        ModItems.MEMORY_ROOK_WHITE = MEMORY_ROOK_WHITE;
        ModItems.MEMORY_KING_WHITE = MEMORY_KING_WHITE;
        ModItems.MEMORY_QUEEN_WHITE = MEMORY_QUEEN_WHITE;
        ModItems.EXP_BISHOP = EXP_BISHOP;

        ModItems.BLANK_MASK = BLANK_MASK;
        ModItems.RAT_MASK = RAT_MASK;
        ModItems.MODIFICATION_MASK = MODIFICATION_MASK;
        ModItems.SPEEDWAGON_MASK = SPEEDWAGON_MASK;
        ModItems.SPEEDWAGON_FOUNDATION_MASK = SPEEDWAGON_FOUNDATION_MASK;
        ModItems.STRAIZO_VAMPIRE_MASK = STRAIZO_VAMPIRE_MASK;
        ModItems.JOTARO_MASK = JOTARO_MASK;
        ModItems.GIORNO_MASK = GIORNO_MASK;
        ModItems.GIORNO_BOSS_MASK = GIORNO_BOSS_MASK;
        ModItems.DIAVOLO_MASK = DIAVOLO_MASK;
        ModItems.DOPPIO_MASK = DOPPIO_MASK;
        ModItems.BOSS_MASK = BOSS_MASK;
        ModItems.JOTARO_4_MASK = JOTARO_4_MASK;
        ModItems.JOTARO_6_MASK = JOTARO_6_MASK;
        ModItems.DIO_MASK = DIO_MASK;
        ModItems.KHAN_MASK = KHAN_MASK;
        ModItems.GYRO_MASK = GYRO_MASK;
        ModItems.SANDMAN_MASK = SANDMAN_MASK;
        ModItems.TIM_MASK = TIM_MASK;
        ModItems.MAGENTA_MAGENTA_MASK = MAGENTA_MAGENTA_MASK;
        ModItems.OYECOMOVA_MASK = OYECOMOVA_MASK;
        ModItems.ABBACCHIO_MASK = ABBACCHIO_MASK;
        ModItems.SHADOW_DIO_MASK = SHADOW_DIO_MASK;
        ModItems.DIO_VAMPIRE_MASK = DIO_VAMPIRE_MASK;
        ModItems.AVDOL_MASK = AVDOL_MASK;
        ModItems.KAKYOIN_MASK = KAKYOIN_MASK;
        ModItems.DIEGO_MASK = DIEGO_MASK;
        ModItems.DIEGO_2_MASK = DIEGO_2_MASK;
        ModItems.POCOLOCO_MASK = POCOLOCO_MASK;
        ModItems.POLNAREFF_MASK = POLNAREFF_MASK;
        ModItems.TONIO_MASK = TONIO_MASK;
        ModItems.BLACK_POLNAREFF_MASK = BLACK_POLNAREFF_MASK;
        ModItems.RINGO_MASK = RINGO_MASK;
        ModItems.VALENTINE_MASK = VALENTINE_MASK;
        ModItems.LUCY_MASK = LUCY_MASK;
        ModItems.STEVEN_MASK = STEVEN_MASK;
        ModItems.SHERIFF_MASK = SHERIFF_MASK;
        ModItems.MISTA_MASK = MISTA_MASK;
        ModItems.GHIACCIO_MASK = GHIACCIO_MASK;
        ModItems.JOHNNY_MASK = JOHNNY_MASK;
        ModItems.JOHNGALLIA_MASK = JOHNGALLIA_MASK;
        ModItems.POLPO_MASK = POLPO_MASK;
        ModItems.DOT_HAN_MASK = DOT_HAN_MASK;
        ModItems.AVDUL_MASK = AVDUL_MASK;
        ModItems.JOSUKE_PART_EIGHT_MASK = JOSUKE_PART_EIGHT_MASK;
        ModItems.YASUHO_HIROSE_MASK = YASUHO_HIROSE_MASK;
        ModItems.ANASUI_MASK = ANASUI_MASK;
        ModItems.FEM_ANASUI_MASK = FEM_ANASUI_MASK;
        ModItems.ANAKISS_MASK = ANAKISS_MASK;
        ModItems.BLACKMORE_MASK = BLACKMORE_MASK;
        ModItems.GUCCIO_MASK = GUCCIO_MASK;
        ModItems.HATO_MASK = HATO_MASK;
        ModItems.NORISUKE_MASK = NORISUKE_MASK;
        ModItems.SHIZUKA_MASK = SHIZUKA_MASK;
        ModItems.CHAKA_MASK = CHAKA_MASK;
        ModItems.DAIYA_MASK = DAIYA_MASK;
        ModItems.DAIYA_2_MASK = DAIYA_2_MASK;
        ModItems.LAEM_MASK = LAEM_MASK;
        ModItems.ENYA_MASK = ENYA_MASK;
        ModItems.ENYA_OVA_MASK = ENYA_OVA_MASK;
        ModItems.AYA_MASK = AYA_MASK;
        ModItems.AESTHETICIAN_MASK_1 = AESTHETICIAN_MASK_1;
        ModItems.AESTHETICIAN_MASK_2 = AESTHETICIAN_MASK_2;
        ModItems.AESTHETICIAN_MASK_3 = AESTHETICIAN_MASK_3;
        ModItems.AESTHETICIAN_MASK_4 = AESTHETICIAN_MASK_4;
        ModItems.AESTHETICIAN_MASK_5 = AESTHETICIAN_MASK_5;
        ModItems.AESTHETICIAN_MASK_ZOMBIE = AESTHETICIAN_MASK_ZOMBIE;
        ModItems.KIRA_PART_FOUR_MASK = KIRA_PART_FOUR_MASK;
        ModItems.KIRA_PART_EIGHT_MASK = KIRA_PART_EIGHT_MASK;
        ModItems.KOSAKU_MASK = KOSAKU_MASK;
        ModItems.FUGO_MASK = FUGO_MASK;
        ModItems.CIOCCOLATA_MASK = CIOCCOLATA_MASK;
        ModItems.FUGO_FEEDBACK_MASK = FUGO_FEEDBACK_MASK;
        ModItems.KIRASAKU_MASK = KIRASAKU_MASK;
        ModItems.HAYATO_KAWAJIRI_MASK = HAYATO_KAWAJIRI_MASK;
        ModItems.TERRIER_SPAWN_EGG = TERRIER_SPAWN_EGG;
        ModItems.FALCON_SPAWN_EGG = FALCON_SPAWN_EGG;
        ModItems.SNAKE_SPAWN_EGG = SNAKE_SPAWN_EGG;
        ModItems.PIRANHA_SPAWN_EGG = PIRANHA_SPAWN_EGG;
        ModItems.BUTTERFLY_SPAWN_EGG = BUTTERFLY_SPAWN_EGG;
        ModItems.ZOMBIE_MINION_SPAWN_EGG = ZOMBIE_MINION_SPAWN_EGG;
        ModItems.AESTHETICIAN_SPAWN_EGG = AESTHETICIAN_SPAWN_EGG;
        ModItems.ZOMBIE_AESTHETICIAN_SPAWN_EGG = ZOMBIE_AESTHETICIAN_SPAWN_EGG;
        ModItems.ANUBIS_GUARDIAN_SPAWN_EGG = ANUBIS_GUARDIAN_SPAWN_EGG;
        ModItems.MUSIC_DISC_TORTURE_DANCE = MUSIC_DISC_TORTURE_DANCE;
        ModItems.MUSIC_DISC_HALLELUJAH = MUSIC_DISC_HALLELUJAH;
        ModItems.MUSIC_DISC_CHAKA_HFTF = MUSIC_DISC_CHAKA_HFTF;
        ModItems.MUSIC_DISC_BUCCIARATI_PS2 = MUSIC_DISC_BUCCIARATI_PS2;
        ModItems.FOG_BLOCK_ITEMS = FOG_BLOCK_ITEMS;
     //   ModItems.INTERDIMENSIONAL_KEY = INTERDIMENSIONAL_KEY;
        ModItems.FLESH_BUCKET = FLESH_BUCKET;
        ModItems.CHERRIES = CHERRIES;
        ModItems.BANANA = BANANA;
        ModItems.BANANA_PEEL = BANANA_PEEL;

        ModItems.ULTRAVIOLET_BLASTER = ULTRAVIOLET_BLASTER;

        ModItems.CAT_REMAINS = CAT_REMAINS;
        ModItems.OCELOT_REMAINS = OCELOT_REMAINS;
        ModItems.PARROT_REMAINS = PARROT_REMAINS;
        ModItems.CHICKEN_REMAINS = CHICKEN_REMAINS;
        ModItems.DOG_REMAINS = DOG_REMAINS;
        ModItems.AXOLOTL_REMAINS = AXOLOTL_REMAINS;
        ModItems.POLAR_BEAR_REMAINS = POLAR_BEAR_REMAINS;
        ModItems.MOOSHROOM_REMAINS = MOOSHROOM_REMAINS;
        ModItems.GOAT_REMAINS = GOAT_REMAINS;
        ModItems.LLAMA_REMAINS = LLAMA_REMAINS;
        ModItems.SILVERFISH_REMAINS = SILVERFISH_REMAINS;

        ModItems.PAINTING_VAN_GOUGH = PAINTING_VAN_GOUGH;
        ModItems.PAINTING_MONA_LISA = PAINTING_MONA_LISA;
        ModItems.PAINTING_BIRTH_OF_VENUS = PAINTING_BIRTH_OF_VENUS;
        ModItems.PAINTING_ZOMBIE_HORSE = PAINTING_ZOMBIE_HORSE;
        ModItems.PAINTING_SPIRAL = PAINTING_SPIRAL;

        ModItems.STEEL_BALL = STEEL_BALL;
        ModItems.WRECKING_BALL = WRECKING_BALL;

        ModItems.RIGHT_EYE = RIGHT_EYE;

        ModItems.ZOMBIE_HORSE_MURAL = ZOMBIE_HORSE_MURAL;
        ModItems.ZOMBIE_HORSE_THREAD = ZOMBIE_HORSE_THREAD;

        ModItems.initializeVisageStore();
        //ModItems.STAND_ARROW_POOL.add((StandDiscItem)STAND_DISC_D4C);

        registerPotions();
    }
}
