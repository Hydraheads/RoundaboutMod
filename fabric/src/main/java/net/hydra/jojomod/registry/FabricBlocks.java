package net.hydra.jojomod.registry;

import com.mojang.datafixers.types.Type;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IFireBlock;
import net.hydra.jojomod.block.*;
import net.hydra.jojomod.block.handBlock.HandBlockEntity;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.mixin.access.AccessBlockEntityType;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static net.hydra.jojomod.block.ModBlocks.*;

public class FabricBlocks {
    static {
        for (String name : net.hydra.jojomod.devilspalm.DevilsPalmBlocks.IDS) {
            registerBlockItemless(net.hydra.jojomod.devilspalm.DevilsPalmBlocks.id(name),
                    net.hydra.jojomod.devilspalm.DevilsPalmBlocks.create(name));
        }
    }

    public static final Block CURSED_SAPLING = registerBlockItemless("cursed_sapling", new CursedSaplingBlock());
    public static final Block GREEN_BABY_SAPLING = registerBlock("green_baby_sapling", new GreenBabySaplingBlock());
    public static final Block SMALL_GREEN_BABY_SAPLING = registerBlock("small_green_baby_sapling", new GreenBabySaplingBlock());
    public static final Block MEDIUM_GREEN_BABY_SAPLING = registerBlock("medium_green_baby_sapling", new GreenBabySaplingBlock());
    public static final Block TALL_GREEN_BABY_SAPLING = registerBlockItemless("tall_green_baby_sapling", GreenBabySaplingBlock.tall());
    public static final Block POTTED_SMALL_GREEN_BABY_SAPLING = registerBlockItemless("potted_small_green_baby_sapling",
            new FlowerPotBlock(SMALL_GREEN_BABY_SAPLING, BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)));
    public static final Block POTTED_MEDIUM_GREEN_BABY_SAPLING = registerBlockItemless("potted_medium_green_baby_sapling",
            new FlowerPotBlock(MEDIUM_GREEN_BABY_SAPLING, BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)));
    public static final Block POTTED_GREEN_BABY_SAPLING = registerBlockItemless("potted_green_baby_sapling",
            new FlowerPotBlock(GREEN_BABY_SAPLING, BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)));
    public static final BlockEntityType<CursedSaplingBlockEntity> CURSED_SAPLING_BLOCK_ENTITY =
            registerBE("cursed_sapling", BlockEntityType.Builder.of(CursedSaplingBlockEntity::new, CURSED_SAPLING));
    public static final Block ANCIENT_METEOR = registerBlock("ancient_meteor", ModBlocks.ANCIENT_METEOR_PROPERTIES
    );
    public static final Block IMPACT_MOUND = registerBlock("impact_mound", ModBlocks.IMPACT_MOUND_PROPERTIES
    );
    public static final Block METEOR_BLOCK = registerBlock("meteor_block", ModBlocks.METEOR_BLOCK_PROPERTIES
    );
    public static final Block CHESS_PIECE = registerBlockItemless("chess_piece", ModBlocks.getChessBlock()
    );
    public static final Block AJA_ORE = registerBlock("aja_ore", ModBlocks.AJA_ORE_PROPERTIES
    );
    public static final Block DEEPSLATE_AJA_ORE = registerBlock("deepslate_aja_ore", ModBlocks.DEEPSLATE_AJA_ORE_PROPERTIES
    );
    public static final Block AJA_BLOCK = registerBlock("aja_block", AJA_BLOCK_PROPERTIES
    );
    public static final Block CLIMBING_WIRE = registerBlockItemless("climbing_wire", CLIMBING_WIRE_PROPERTIES
    );
    public static final Block WOOD_BRIDGE = registerBlockItemless("wood_bridge", WOOD_BRIDGE_PROPERTIES
    );
    public static final Block FROZEN_DIRT = registerBlock("frozen_dirt", FROZEN_DIRT_PROPERTIES
    );
    public static final Block FROZEN_COBBLESTONE = registerBlock("frozen_cobblestone", FROZEN_COBBLESTONE_PROPERTIES
    );
    public static final Block FROZEN_STONE = registerBlock("frozen_stone", FROZEN_STONE_PROPERTIES
    );
    public static final Block FROZEN_DEEPSLATE = registerBlock("frozen_deepslate", FROZEN_DEEPSLATE_PROPERTIES
    );
    public static final Block FROZEN_COBBLED_DEEPSLATE = registerBlock("frozen_cobbled_deepslate", FROZEN_COBBLED_DEEPSLATE_PROPERTIES
    );
    public static final Block FROZEN_DIORITE = registerBlock("frozen_diorite", FROZEN_DIORITE_PROPERTIES
    );
    public static final Block FROZEN_ANDESITE = registerBlock("frozen_andesite", FROZEN_ANDESITE_PROPERTIES
    );
    public static final Block FROZEN_GRANITE = registerBlock("frozen_granite", FROZEN_GRANITE_PROPERTIES
    );
    public static final Block FROZEN_SAND = registerBlock("frozen_sand", FROZEN_SAND_PROPERTIES
    );
    public static final Block FROZEN_SANDSTONE = registerBlock("frozen_sandstone", FROZEN_SANDSTONE_PROPERTIES
    );
    public static final Block FROZEN_RED_SAND = registerBlock("frozen_red_sand", FROZEN_RED_SAND_PROPERTIES
    );
    public static final Block FROZEN_RED_SANDSTONE = registerBlock("frozen_red_sandstone", FROZEN_RED_SANDSTONE_PROPERTIES
    );
    public static final Block FROZEN_GRAVEL = registerBlock("frozen_gravel", FROZEN_GRAVEL_PROPERTIES
    );
    public static final Block FROZEN_END_STONE = registerBlock("frozen_end_stone", FROZEN_END_STONE_PROPERTIES
    );
    public static final Block FROZEN_NETHERRACK = registerBlock("frozen_netherrack", FROZEN_NETHERRACK_PROPERTIES
    );
    public static final Block FROZEN_NETHER_BRICKS = registerBlock("frozen_nether_bricks", FROZEN_NETHER_BRICKS_PROPERTIES
    );
    public static final Block FROZEN_OBSIDIAN = registerBlock("frozen_obsidian", FROZEN_OBSIDIAN_PROPERTIES
    );
    public static final Block FROZEN_STONE_BRICKS = registerBlock("frozen_stone_bricks", FROZEN_STONE_BRICKS_PROPERTIES
    );
    public static final Block COLD_AIR = registerBlockItemless("cold_air", COLD_AIR_PROPERTIES
    );
    public static final Block FREEZING_AIR = registerBlockItemless("freezing_air", FREEZING_AIR_PROPERTIES
    );
    public static final Block SHINY_QUARTZ = registerBlock("shiny_quartz", ModBlocks.SHINY_QUARTZ_PROPERTIES
    );
    public static final Block WHITE_ALBUM_ICE_BLOCK = registerBlockItemless("white_album_ice", WHITE_ALBUM_ICE_BLOCK_PROPERTIES
    );
    public static final Block WHITE_ALBUM_ICE_WALL_BLOCK = registerBlockItemless("white_album_ice_wall", WHITE_ALBUM_ICE_WALL_BLOCK_PROPERTIES
    );
    public static final Block WHITE_ALBUM_ICE_SLAB = registerBlockItemless("white_album_coating", WHITE_ALBUM_COATING_PROPERTIES
    );
    public static final Block SLIME_PUDDLE_BLOCK = registerBlockItemless("slime_puddle", SLIME_PUDDLE_PROPERTIES
    );
    public static final Block MAGMA_PUDDLE_BLOCK = registerBlockItemless("magma_puddle", MAGMA_PUDDLE_PROPERTIES
    );
    public static final Block STICKY_ICE_BLOCK = registerBlockItemless("sticky_ice", STICKY_ICE_PROPERTIES
    );
    public static final Block ICE_SPIKE = registerBlockItemless("ice_spike", ICE_SPIKE_PROPERTIES
    );
    public static final Block SHINY_QUARTZ_TILES = registerBlock("shiny_quartz_tiles", ModBlocks.SHINY_QUARTZ_TILES_PROPERTIES
    );
    public static final Block REGAL_FLOOR = registerBlock("regal_floor", ModBlocks.REGAL_FLOOR_PROPERTIES
    );
    public static final Block REGAL_WALL = registerBlock("regal_wall", ModBlocks.REGAL_WALL_PROPERTIES
    );
    public static final Block WOODEN_MANOR_TABLE = registerBlock("wooden_manor_table", ModBlocks.WOODEN_MANOR_TABLE_PROPERTIES
    );
    public static final Block WOODEN_MANOR_CHAIR = registerBlock("wooden_manor_chair", ModBlocks.WOODEN_MANOR_CHAIR_PROPERTIES
    );
    public static final Block WOOL_SLAB_WHITE = registerBlock("wool_slab_white", ModBlocks.WOOL_SLAB_WHITE_PROPERTIES
    );
    public static final Block WOOL_SLAB_BLACK = registerBlock("wool_slab_black", ModBlocks.WOOL_SLAB_BLACK_PROPERTIES
    );
    public static final Block WOOL_SLAB_RED = registerBlock("wool_slab_red", ModBlocks.WOOL_SLAB_RED_PROPERTIES
    );
    public static final Block WOOL_SLAB_LIGHT_GREY = registerBlock("wool_slab_light_grey", ModBlocks.WOOL_SLAB_LIGHT_GREY_PROPERTIES
    );
    public static final Block WOOL_SLAB_BROWN = registerBlock("wool_slab_brown", ModBlocks.WOOL_SLAB_BROWN_PROPERTIES
    );
    public static final Block WOOL_SLAB_BLUE = registerBlock("wool_slab_blue", ModBlocks.WOOL_SLAB_BLUE_PROPERTIES
    );
    public static final Block WOOL_SLAB_CYAN = registerBlock("wool_slab_cyan", ModBlocks.WOOL_SLAB_CYAN_PROPERTIES
    );
    public static final Block WOOL_SLAB_DARK_GREEN = registerBlock("wool_slab_dark_green", ModBlocks.WOOL_SLAB_DARK_GREEN_PROPERTIES
    );
    public static final Block WOOL_SLAB_DARK_GREY = registerBlock("wool_slab_dark_grey", ModBlocks.WOOL_SLAB_DARK_GREY_PROPERTIES
    );
    public static final Block WOOL_SLAB_GREEN = registerBlock("wool_slab_green", ModBlocks.WOOL_SLAB_GREEN_PROPERTIES
    );
    public static final Block WOOL_SLAB_LIGHT_BLUE = registerBlock("wool_slab_light_blue", ModBlocks.WOOL_SLAB_LIGHT_BLUE_PROPERTIES
    );
    public static final Block WOOL_SLAB_MAGENTA = registerBlock("wool_slab_magenta", ModBlocks.WOOL_SLAB_MAGENTA_PROPERTIES
    );
    public static final Block WOOL_SLAB_ORANGE = registerBlock("wool_slab_orange", ModBlocks.WOOL_SLAB_ORANGE_PROPERTIES
    );
    public static final Block WOOL_SLAB_PURPLE = registerBlock("wool_slab_purple", ModBlocks.WOOL_SLAB_PURPLE_PROPERTIES
    );
    public static final Block WOOL_SLAB_PINK = registerBlock("wool_slab_pink", ModBlocks.WOOL_SLAB_PINK_PROPERTIES
    );
    public static final Block WOOL_SLAB_YELLOW = registerBlock("wool_slab_yellow", ModBlocks.WOOL_SLAB_YELLOW_PROPERTIES
    );
    public static final Block WOOL_STAIRS_WHITE = registerBlock("wool_stairs_white", ModBlocks.WOOL_STAIRS_WHITE_PROPERTIES
    );
    public static final Block WOOL_STAIRS_BLUE = registerBlock("wool_stairs_blue", ModBlocks.WOOL_STAIRS_BLUE_PROPERTIES
    );
    public static final Block WOOL_STAIRS_CYAN = registerBlock("wool_stairs_cyan", ModBlocks.WOOL_STAIRS_CYAN_PROPERTIES
    );
    public static final Block WOOL_STAIRS_DARK_GREEN = registerBlock("wool_stairs_dark_green", ModBlocks.WOOL_STAIRS_DARK_GREEN_PROPERTIES
    );
    public static final Block WOOL_STAIRS_DARK_GREY = registerBlock("wool_stairs_dark_grey", ModBlocks.WOOL_STAIRS_DARK_GREY_PROPERTIES
    );
    public static final Block WOOL_STAIRS_GREEN = registerBlock("wool_stairs_green", ModBlocks.WOOL_STAIRS_GREEN_PROPERTIES
    );
    public static final Block WOOL_STAIRS_LIGHT_BLUE = registerBlock("wool_stairs_light_blue", ModBlocks.WOOL_STAIRS_LIGHT_BLUE_PROPERTIES
    );
    public static final Block WOOL_STAIRS_MAGENTA = registerBlock("wool_stairs_magenta", ModBlocks.WOOL_STAIRS_MAGENTA_PROPERTIES
    );
    public static final Block WOOL_STAIRS_ORANGE = registerBlock("wool_stairs_orange", ModBlocks.WOOL_STAIRS_ORANGE_PROPERTIES
    );
    public static final Block WOOL_STAIRS_PURPLE = registerBlock("wool_stairs_purple", ModBlocks.WOOL_STAIRS_PURPLE_PROPERTIES
    );
    public static final Block WOOL_STAIRS_PINK = registerBlock("wool_stairs_pink", ModBlocks.WOOL_STAIRS_PINK_PROPERTIES
    );
    public static final Block WOOL_STAIRS_RED = registerBlock("wool_stairs_red", ModBlocks.WOOL_STAIRS_RED_PROPERTIES
    );
    public static final Block WOOL_STAIRS_YELLOW = registerBlock("wool_stairs_yellow", ModBlocks.WOOL_STAIRS_YELLOW_PROPERTIES
    );
    public static final Block WOOL_STAIRS_LIGHT_GREY = registerBlock("wool_stairs_light_grey", ModBlocks.WOOL_STAIRS_LIGHT_GREY_PROPERTIES
    );
    public static final Block WOOL_STAIRS_BLACK = registerBlock("wool_stairs_black", ModBlocks.WOOL_STAIRS_BLACK_PROPERTIES
    );
    public static final Block WOOL_STAIRS_BROWN = registerBlock("wool_stairs_brown", ModBlocks.WOOL_STAIRS_BROWN_PROPERTIES
    );
    public static final Block WALL_LANTERN = registerBlock("wall_lantern", ModBlocks.WALL_LANTERN_PROPERTIES
    );
    public static final Block GLASS_DOOR = registerBlock("glass_door", ModBlocks.GLASS_DOOR_PROPERTIES
    );
    public static final Block LOCACACA_CACTUS = registerBlock("locacaca_cactus", ModBlocks.LOCACACA_CACTUS_PROPERTIES
    );
    public static final Block LOCACACA_BLOCK = registerBlock("locacaca_plant", ModBlocks.LOCACACA_BLOCK_PROPERTIES
    );
    public static final Block NEW_LOCACACA_BLOCK = registerBlock("new_locacaca_plant", ModBlocks.NEW_LOCACACA_BLOCK_PROPERTIES
    );
    public static final Block GASOLINE_SPLATTER = registerBlock("gasoline_splatter", ModBlocks.GASOLINE_SPLATTER_PROPERTIES
    );
    public static final Block BLOOD_SPLATTER = registerBlockItemless("blood_splatter", ModBlocks.BLOOD_SPLATTER_PROPERTIES
    );
    public static final Block VIRUS_SPIT_SPLATTER = registerBlockItemless("virus_spit_splatter", ModBlocks.VIRUS_SPIT_SPLATTER_PROPERTIES
    );
    public static final Block ACID_PUDDLE = registerBlockItemless("acid_puddle", ModBlocks.ACID_PUDDLE_PROPERTIES
    );
    public static final Block POISON_TRAIL_MUSHROOM = registerBlockItemless("poison_trail_mushroom", ModBlocks.POISON_TRAIL_MUSHROOM_PROPERTIES
    );
    public static final Block BLUE_BLOOD_SPLATTER = registerBlockItemless("blue_blood_splatter", ModBlocks.BLUE_BLOOD_SPLATTER_PROPERTIES
    );
    public static final Block ENDER_BLOOD_SPLATTER = registerBlockItemless("ender_blood_splatter", ModBlocks.ENDER_BLOOD_SPLATTER_PROPERTIES
    );
    public static final Block WIRE_TRAP = registerBlock("wire_trap", ModBlocks.WIRE_TRAP_PROPERTIES
    );
    public static final Block BARBED_WIRE = registerBlock("barbed_wire",ModBlocks.BARBED_WIRE_BLOCK_PROPERTIES
    );
    public static final Block BARBED_WIRE_BUNDLE = registerBlock("barbed_wire_bundle",ModBlocks.BARBED_WIRE_BUNDLE_PROPERTIES
    );
    public static final Block GODDESS_STATUE_BLOCK = registerBlockUnstackable("goddess_statue",ModBlocks.GODDESS_STATUE_BLOCK_PROPERTIES
    , 1);
    public static final Block MAGICIANS_STATUE_BLOCK = registerBlockUnstackable("magicians_statue",ModBlocks.MAGICIANS_STATUE_BLOCK_PROPERTIES
    , 1);
    public static final Block METEORITE_OBELISK_BLOCK = registerBlockUnstackable("meteorite_obelisk", METEORITE_OBELISK_PROPERTIES
            , 1);
    public static final Block STREET_SIGN_DIO = registerBlockUnstackableItemless("street_sign_dio",ModBlocks.getStreetSignBlockProperties()
            , 1);
    public static final Block STREET_SIGN_RIGHT = registerBlockUnstackableItemless("street_sign_right",ModBlocks.getStreetSignBlockProperties()
            , 1);
    public static final Block STREET_SIGN_STOP = registerBlockUnstackableItemless("street_sign_stop",ModBlocks.getStreetSignBlockProperties()
            , 1);
    public static final Block STREET_SIGN_YIELD = registerBlockUnstackableItemless("street_sign_yield",ModBlocks.getStreetSignBlockProperties()
            , 1);
    public static final Block STREET_SIGN_DANGER = registerBlockUnstackableItemless("street_sign_danger",ModBlocks.getStreetSignBlockProperties()
            , 1);
    public static final Block WALL_STREET_SIGN_DIO = registerBlock("wall_street_sign_dio",ModBlocks.getWallStreetSignBlockProperties());
    public static final Block WALL_STREET_SIGN_RIGHT = registerBlock("wall_street_sign_right",ModBlocks.getWallStreetSignBlockProperties());
    public static final Block WALL_STREET_SIGN_STOP = registerBlock("wall_street_sign_stop",ModBlocks.getWallStreetSignBlockProperties());
    public static final Block WALL_STREET_SIGN_YIELD = registerBlock("wall_street_sign_yield",ModBlocks.getWallStreetSignBlockProperties());
    public static final Block WALL_STREET_SIGN_DANGER = registerBlock("wall_street_sign_danger",ModBlocks.getWallStreetSignBlockProperties());
    public static final Block CEILING_LIGHT = registerBlock("ceiling_light",ModBlocks.CEILING_LIGHT_BLOCK_PROPERTIES);
    public static final Block MIRROR = registerBlock("mirror",ModBlocks.getMirrorBlockProperties());
    public static final Block BUBBLE_SCAFFOLD = registerBlockItemless("bubble_scaffold",ModBlocks.BUBBLE_SCAFFOLD_BLOCK_PROPERTIES);
    public static final Block DIVER_LIMB = registerBlockItemless("diver_limb", ModBlocks.DIVER_LIMB_BLOCK_PROPERTIES);
    public static final Block SC_RAPIER_PLATFORM = registerBlockItemless("sc_rapier_platform", ModBlocks.SC_RAPIER_PLATFORM_BLOCK_PROPERTIES);
    public static final Block GE_BUSH = registerBlockItemless("ge_bush", ModBlocks.GE_BUSH_BLOCK_PROPERTIES);
    public static final Block GE_VINE = registerBlockItemless("ge_vine", ModBlocks.GE_VINE_PROPERTIES);
    public static final Block INVISIBLOCK = registerBlockItemless("invisible_block",ModBlocks.INVISIBLE_BLOCK_PROPERTIES);
    public static final Block D4C_PORTAL = registerBlockItemless("d4c_portal", D4C_PORTAL_PROPERTIES);

    public static final Block STEREO = registerBlock("stereo",ModBlocks.STEREO_PROPERTIES);
    public static final Block CULTIVATION_POT = registerBlock("cultivation_pot",ModBlocks.cultivationPot(Blocks.AIR));
    public static final Block CULTIVATED_CHERRY_SAPLING = registerBlockItemless("cultivated_cherry_sapling",ModBlocks.cultivationPot(Blocks.CHERRY_SAPLING));
    public static final Block CULTIVATED_OAK_SAPLING = registerBlockItemless("cultivated_oak_sapling",ModBlocks.cultivationPot(Blocks.OAK_SAPLING));
    public static final Block CULTIVATED_LOCACACA = registerBlockItemless("cultivated_locacaca",ModBlocks.cultivationPot(NEW_LOCACACA_BLOCK));
    public static final Block CULTIVATED_JUNGLE_SAPLING = registerBlockItemless("cultivated_jungle_sapling", ModBlocks.cultivationPot(Blocks.JUNGLE_SAPLING));
    public static final Block MELON_PARFAIT = registerBlockUnstackable("melon_parfait", MELON_PARFAIT_PROPERTIES,1);
    public static final Block CHAMOMILE_PLANT = registerBlockItemless("chamomile", CHAMOMILE_PROPERTIES);
    public static final Block MINT_PLANT = registerBlockItemless("mint", MINT_PROPERTIES);


    public static final Block FLESH_BLOCK = registerFleshBlockFood("flesh_block",ModBlocks.FLESH_BLOCK_PROPERTIES, ModFoodComponents.FLESH_CHUNK);
    public static final Block MINING_ALERT_BLOCK = registerBlockItemless("mining_alert_block",ModBlocks.MINING_ALERT_BLOCK_PROPERTIES);
    public static final Block STAND_FIRE = registerBlockItemless("stand_fire",ModBlocks.STAND_FIRE_PROPERTIES);
    public static final Block ORANGE_FIRE = registerBlockItemless("colored_fire_orange",ModBlocks.ORANGE_FIRE_PROPERTIES);
    public static final Block BLUE_FIRE = registerBlockItemless("colored_fire_blue",ModBlocks.BLUE_FIRE_PROPERTIES);
    public static final Block PURPLE_FIRE = registerBlockItemless("colored_fire_purple",ModBlocks.PURPLE_FIRE_PROPERTIES);
    public static final Block GREEN_FIRE = registerBlockItemless("colored_fire_green",ModBlocks.GREEN_FIRE_PROPERTIES);
    public static final Block DREAD_FIRE = registerBlockItemless("colored_fire_dread",ModBlocks.DREAD_FIRE_PROPERTIES);
    public static final Block CREAM_FIRE = registerBlockItemless("colored_fire_cream",ModBlocks.CREAM_FIRE_PROPERTIES);

    public static final Block FOG_DIRT_COATING = registerBlockItemless("fog_dirt_coating", getFogCoatingBlock());
    public static final Block FOG_DIRT = registerBlockItemless("fog_dirt", getFogBlock());
    public static final Block FOG_TRAP = registerBlockItemless("fog_trap",getFogTrapBlock());

    public static final Block EQUIPPABLE_STONE_MASK = registerStoneMask("stone_mask", ModBlocks.EQUIPPABLE_STONE_MASK_PROPERTIES);
    public static final Block BLOODY_STONE_MASK = registerStoneMaskBloody("bloody_stone_mask", BLOODY_STONE_MASK_PROPERTIES);
    public static final Block COFFIN_BLOCK = registerCoffinBlock("coffin_block", COFFIN_BLOCK_PROPERTIES);
    public static final Block KING_BED_BLOCK = registerBlockItemless("king_bed_block", KING_BED_BLOCK_PROPERTIES);
    public static final Block FANCY_LIGHTER_BLOCK = registerFancyLighter("fancy_lighter_block", FANCY_LIGHTER_PROPRETIES);
    public static final Block HAND = registerHandBlock("hand_block", HAND_PROPERTIES);
    public static final Block OASIS_MUD_BLOCK = registerBlockItemless("oasis_mud_block", OASIS_MUD_BLOCK_PROPERTIES);
    public static final HallucinatoryAcidBlock HALLUCINATORY_ACID = (HallucinatoryAcidBlock) registerBlockItemless(
            "hallucinatory_acid", new HallucinatoryAcidBlock(BlockBehaviour.Properties.of()
                    .noCollission().noOcclusion().strength(1.0F, 6.0F).noLootTable().randomTicks().sound(SoundType.MUD)
                    .pushReaction(PushReaction.BLOCK)));
    public static final HallucinatoryAcidWallBlock HALLUCINATORY_ACID_WALL =
            (HallucinatoryAcidWallBlock) registerBlockItemless("hallucinatory_acid_wall",
                    new HallucinatoryAcidWallBlock(BlockBehaviour.Properties.of()
                            .noCollission().noOcclusion().strength(1.0F, 6.0F).noLootTable().randomTicks().sound(SoundType.MUD)
                            .pushReaction(PushReaction.BLOCK)));
    //public static final Block CHESSBOARD_BLOCK = registerChessBoardBlock("chessboard_block", CHESSBOARD_BLOCK_PROPERTIES);


    public static final BlockEntityType<OasisMudBlockEntity> OASIS_MUD_BLOCK_ENTITY =
            registerBE("oasis_mud_block",BlockEntityType.Builder.of(OasisMudBlockEntity::new, OASIS_MUD_BLOCK));
    public static final BlockEntityType<HallucinatoryAcidBlockEntity> HALLUCINATORY_ACID_BLOCK_ENTITY =
            registerBE("hallucinatory_acid", BlockEntityType.Builder.of(HallucinatoryAcidBlockEntity::new,
                    HALLUCINATORY_ACID, HALLUCINATORY_ACID_WALL));
    public static final BlockEntityType<StereoBlockEntity> STEREO_BLOCK_ENTITY =
           registerBE("stereo",BlockEntityType.Builder.of(StereoBlockEntity::new, STEREO));
    public static final BlockEntityType<HandBlockEntity> HAND_BLOCK_ENTITY =
           registerBE("hand_block",BlockEntityType.Builder.of(HandBlockEntity::new, HAND));
    public static final BlockEntityType<WoodBridgeBlockEntity> WOOD_BRIDGE_BLOCK_ENTITY =
            registerBE("wood_bridge",BlockEntityType.Builder.of(WoodBridgeBlockEntity::new, WOOD_BRIDGE));
    public static final BlockEntityType<StandFireBlockEntity> STAND_FIRE_BLOCK_ENTITY =
            registerBE("stand_fire",BlockEntityType.Builder.of(StandFireBlockEntity::new, STAND_FIRE));
    public static final BlockEntityType<MirrorBlockEntity> MIRROR_BLOCK_ENTITY =
            registerBE("mirror",BlockEntityType.Builder.of(MirrorBlockEntity::new, MIRROR));
    public static final BlockEntityType<BubbleScaffoldBlockEntity> BUBBLE_SCAFFOLD_BLOCK_ENTITY =
            registerBE("bubble_scaffold",BlockEntityType.Builder.of(BubbleScaffoldBlockEntity::new, BUBBLE_SCAFFOLD));
    public static final BlockEntityType<DiverLimbBlockEntity> DIVER_LIMB_BLOCK_ENTITY =
        registerBE("diver_limb", BlockEntityType.Builder.of(DiverLimbBlockEntity::new, DIVER_LIMB));
    public static final BlockEntityType<SilverChariotRapierPlatformBlockEntity> SC_RAPIER_PLATFORM_BLOCK_ENTITY =
            registerBE("sc_rapier_platform", BlockEntityType.Builder.of(SilverChariotRapierPlatformBlockEntity::new, SC_RAPIER_PLATFORM));
    public static final BlockEntityType<GEBushBlockEntity> GE_BUSH_BLOCK_ENTITY =
            registerBE("ge_bush", BlockEntityType.Builder.of(GEBushBlockEntity::new, GE_BUSH));
    public static final BlockEntityType<InvisiBlockEntity> INVISI_BLOCK_ENTITY =
            registerBE("invisible_block",BlockEntityType.Builder.of(InvisiBlockEntity::new, INVISIBLOCK));
    public static final BlockEntityType<D4CPortalBlockEntity> D4C_PORTAL_BLOCK_ENTITY =
            registerBE("d4c_portal",BlockEntityType.Builder.of(D4CPortalBlockEntity::new, D4C_PORTAL));
    public static final BlockEntityType<FogTrapBlockEntity> FOGTRAP_BLOCKENTITY =
            registerBE("fog_trap",BlockEntityType.Builder.of(FogTrapBlockEntity::new, FOG_TRAP) );
    public static final BlockEntityType<CoffinBlockEntity> COFFIN_BLOCK_ENTITY =
            registerBE("coffin_block",BlockEntityType.Builder.of(CoffinBlockEntity::new, COFFIN_BLOCK) );

    public static final BlockEntityType<ChessPieceBlockEntity> CHESS_PIECE_BLOCK_ENTITY =
            registerBE("chess_piece",BlockEntityType.Builder.of(ChessPieceBlockEntity::new, CHESS_PIECE) );

    public static final Block GAMBLING_TABLE =
            registerBlock("gambling_table", ModBlocks.GAMBLING_TABLE_PROPERTIES);
    public static final BlockEntityType<GamblingTableBlockEntity> GAMBLING_TABLE_BLOCK_ENTITY =
            registerBE("gambling_table", BlockEntityType.Builder.of(GamblingTableBlockEntity::new, GAMBLING_TABLE));

    public static final BlockEntityType<KingBedBlockEntity> KING_BED_BLOCK_ENTITY =
            registerBE("king_bed_block",BlockEntityType.Builder.of(KingBedBlockEntity::new, KING_BED_BLOCK) );
    public static final BlockEntityType<FancyLighterBlockEntity> FANCY_LIGHTER_BLOCK_ENTITY =
            registerBE("fancy_lighter_block",BlockEntityType.Builder.of(FancyLighterBlockEntity::new, FANCY_LIGHTER_BLOCK) );
    /*public static final BlockEntityType<ChessBoardBlockEntity> CHESSBOARD_BLOCK_ENTITY =
            registerBE("chessboard_block",BlockEntityType.Builder.of(ChessBoardBlockEntity::new, CHESSBOARD_BLOCK) );*/
    public static final Block OZON_BABY = registerOzonBaby(
            "ozon_baby", ModBlocks.OZON_BABY_PROPERTIES
    );
    public static final BlockEntityType<OzonBabyBlockEntity>
            OZON_BABY_BLOCK_ENTITY = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            new ResourceLocation("roundabout", "ozon_baby"),
            BlockEntityType.Builder.of(
                    OzonBabyBlockEntity::new,
                    OZON_BABY
            ).build(null)
    );
    public static final Block GINKGO_LOG = registerBlock("ginkgo_log",ModBlocks.GINKGO_LOG_PROPERTIES);
    public static final Block GINKGO_PLANKS = registerBlock("ginkgo_planks",ModBlocks.GINKGO_PLANKS_PROPERTIES);
    public static final Block GINKGO_LEAVES = registerBlock("ginkgo_leaves",ModBlocks.GINKGO_LEAVES_PROPERTIES);
    public static final Block GINKGO_WOOD = registerBlock("ginkgo_wood",ModBlocks.GINKGO_WOOD_PROPERTIES);
    public static final Block STRIPPED_GINKGO_WOOD = registerBlock("stripped_ginkgo_wood",ModBlocks.STRIPPED_GINKGO_WOOD_PROPERTIES);
    public static final Block STRIPPED_GINKGO_LOG = registerBlock("stripped_ginkgo_log",ModBlocks.STRIPPED_GINKGO_LOG_PROPERTIES);
    public static final Block GINKGO_SAPLING = registerBlock("ginkgo_sapling", GINKGO_SAPLING_PROPERTIES);
    public static final Block GINKGO_DOOR = registerBlock("ginkgo_door", GINKGO_DOOR_PROPERTIES);
    public static final Block FANCY_GINKGO_DOOR = registerBlock("fancy_ginkgo_door",ModBlocks.FANCY_GINKGO_DOOR_PROPERTIES);
    public static final Block GINKGO_SIGN =
            registerBlockItemless("ginkgo_sign", ModBlocks.GINKGO_SIGN_PROPERTIES);

    public static final Block GINKGO_WALL_SIGN =
            registerBlockItemless("ginkgo_wall_sign", ModBlocks.GINKGO_WALL_SIGN_PROPERTIES);

    public static final Block GINKGO_HANGING_SIGN =
            registerBlockItemless("ginkgo_hanging_sign", ModBlocks.GINKGO_HANGING_SIGN_PROPERTIES);

    public static final Block GINKGO_WALL_HANGING_SIGN =
            registerBlockItemless("ginkgo_wall_hanging_sign", ModBlocks.GINKGO_WALL_HANGING_SIGN_PROPERTIES);
    public static final Block GINKGO_TRAPDOOR = registerBlock("ginkgo_trapdoor",ModBlocks.GINKGO_TRAPDOOR_PROPERTIES);
    public static final Block AUTUMN_LEAVES = registerBlock("autumn_leaves",ModBlocks.AUTUMN_LEAVES_PROPERTIES);
    public static final Block GINKGO_STAIRS = registerBlock("ginkgo_stairs",ModBlocks.GINKGO_STAIRS_PROPERTIES);
    public static final Block GINKGO_SLAB = registerBlock("ginkgo_slab",ModBlocks.GINKGO_SLAB_PROPERTIES);
    public static final Block GINKGO_FENCE = registerBlock("ginkgo_fence",ModBlocks.GINKGO_FENCE_PROPERTIES);
    public static final Block GINKGO_FENCE_GATE = registerBlock("ginkgo_fence_gate",ModBlocks.GINKGO_FENCE_GATE_PROPERTIES);
    public static final Block GINKGO_PRESSURE_PLATE = registerBlock("ginkgo_pressure_plate",ModBlocks.GINKGO_PRESSURE_PLATE_PROPERTIES);
    public static final Block GINKGO_BUTTON = registerBlock("ginkgo_button",ModBlocks.GINKGO_BUTTON_PROPERTIES);
    public static final Block GINKGO_FALLEN_LEAVES = registerBlock("ginkgo_fallen_leaves",ModBlocks.GINKGO_FALLEN_LEAVES_PROPERTIES);
    public static final Block DIVINATION_TABLE =
            registerBlock("divination_table", ModBlocks.DIVINATION_TABLE_PROPERTIES);
    public static final BlockEntityType<DivinationTableBlockEntity> DIVINATION_TABLE_BLOCK_ENTITY =
            registerBE("divination_table", BlockEntityType.Builder.of(DivinationTableBlockEntity::new, DIVINATION_TABLE));

    public static final Block SUPERFLY_BLOCK =
            registerBlock("superfly_block", SUPERFLY_BLOCK_PROPERTIES);
    public static final BlockEntityType<SuperflyBlockEntity> SUPERFLY_BLOCK_ENTITY  =
            registerBE("superfly_block", BlockEntityType.Builder.of(SuperflyBlockEntity::new, SUPERFLY_BLOCK));
    public static final Block DEFAULT_PLUSH = registerBlock("default_plush",ModBlocks.DEFAULT_PLUSH_PROPERTIES);
    public static final Block STARPLATINUM_PLUSH = registerBlock("starplatinum_plush", STARPLATINUM_PLUSH_PROPERTIES);

    private static <T extends BlockEntity> BlockEntityType<T> registerBE(String $$0, BlockEntityType.Builder<T> $$1) {
        Type<?> $$2 = Util.fetchChoiceType(References.BLOCK_ENTITY, $$0);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, new ResourceLocation(Roundabout.MOD_ID,$$0), $$1.build($$2));
    }

    private static Block registerBlockItemless(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Block registerFleshBlockFood(String name, Block block, FoodProperties food) {
        // a little lazy, but I don't fully understand java yet and I doubt there will be anything similar soon
        registerFleshBlockFoodItem(name, block,food);
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);

    }
    private static Block registerBlockUnstackable(String name, Block block, int stacksize) {
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, name),
                new BlockItem(block, new Item.Properties().stacksTo(stacksize)));
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Block registerBlockUnstackableItemless(String name, Block block, int stacksize) {
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }

    private static Item registerFleshBlockFoodItem(String name, Block block, FoodProperties food) {
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, name),
                new FleshChunkItem(block, new Item.Properties().food(food)));
    }

    private static Item registerBlockItem(String name, Block block){
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, name),
                new BlockItem(block, new Item.Properties()));
    }

    private static Block registerStoneMask(String name, Block block) {
        registerStoneMaskBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Item registerStoneMaskBlockItem(String name, Block block){
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, name),
                new StoneMaskBlockItem(block, new Item.Properties().stacksTo(1)));
    }
    private static Block registerStoneMaskBloody(String name, Block block) {
        registerStoneMaskBloodyBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Item registerStoneMaskBloodyBlockItem(String name, Block block){
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID, name),
                new BloodyStoneMaskBlockItem(block, new Item.Properties().stacksTo(1)));
    }
    private static Block registerCoffinBlock(String name, Block block){
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }

    private static Block registerFancyLighter(String name, Block block){
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }

    private static Block registerHandBlock(String name, Block block){
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }
    private static Block registerOzonBaby(String name, Block block) {
        Registry.register(
                BuiltInRegistries.ITEM,
                new ResourceLocation(Roundabout.MOD_ID, name),
                new OzonBabyItem(block, new Item.Properties().stacksTo(1))
        );
        return Registry.register(
                BuiltInRegistries.BLOCK,
                new ResourceLocation(Roundabout.MOD_ID, name),
                block
        );
    }
    /*private static Block registerChessBoardBlock(String name, Block block){
        return Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(Roundabout.MOD_ID, name), block);
    }*/

    public static void register(){
        ModBlocks.ANCIENT_METEOR = ANCIENT_METEOR;
        ModBlocks.IMPACT_MOUND = IMPACT_MOUND;
        ModBlocks.METEOR_BLOCK = METEOR_BLOCK;

        ModBlocks.AJA_ORE = AJA_ORE;
        ModBlocks.DEEPSLATE_AJA_ORE = DEEPSLATE_AJA_ORE;
        ModBlocks.AJA_BLOCK = AJA_BLOCK;
        ModBlocks.FROZEN_DIRT = FROZEN_DIRT;
        ModBlocks.CLIMBING_WIRE = CLIMBING_WIRE;
        ModBlocks.WOOD_BRIDGE = WOOD_BRIDGE;
        ModBlocks.FROZEN_COBBLESTONE = FROZEN_COBBLESTONE;
        ModBlocks.FROZEN_STONE = FROZEN_STONE;
        ModBlocks.FROZEN_DEEPSLATE = FROZEN_DEEPSLATE;
        ModBlocks.FROZEN_COBBLED_DEEPSLATE = FROZEN_COBBLED_DEEPSLATE;
        ModBlocks.FROZEN_GRANITE = FROZEN_GRANITE;
        ModBlocks.FROZEN_DIORITE = FROZEN_DIORITE;
        ModBlocks.FROZEN_ANDESITE = FROZEN_ANDESITE;
        ModBlocks.FROZEN_SAND = FROZEN_SAND;
        ModBlocks.FROZEN_SANDSTONE = FROZEN_SANDSTONE;
        ModBlocks.FROZEN_RED_SAND = FROZEN_RED_SAND;
        ModBlocks.FROZEN_RED_SANDSTONE = FROZEN_RED_SANDSTONE;
        ModBlocks.FROZEN_GRAVEL = FROZEN_GRAVEL;
        ModBlocks.FROZEN_END_STONE = FROZEN_END_STONE;
        ModBlocks.FROZEN_NETHERRACK = FROZEN_NETHERRACK;
        ModBlocks.FROZEN_NETHER_BRICKS = FROZEN_NETHER_BRICKS;
        ModBlocks.FROZEN_OBSIDIAN = FROZEN_OBSIDIAN;
        ModBlocks.FROZEN_STONE_BRICKS = FROZEN_STONE_BRICKS;
        ModBlocks.COLD_AIR = COLD_AIR;
        ModBlocks.FREEZING_AIR = FREEZING_AIR;
        ModBlocks.SHINY_QUARTZ = SHINY_QUARTZ;
        ModBlocks.WHITE_ALBUM_ICE_BLOCK = WHITE_ALBUM_ICE_BLOCK;
        ModBlocks.WHITE_ALBUM_ICE_WALL_BLOCK = WHITE_ALBUM_ICE_WALL_BLOCK;
        ModBlocks.WHITE_ALBUM_ICE_SLAB = WHITE_ALBUM_ICE_SLAB;
        ModBlocks.SLIME_PUDDLE_BLOCK = SLIME_PUDDLE_BLOCK;
        ModBlocks.MAGMA_PUDDLE_BLOCK = MAGMA_PUDDLE_BLOCK;
        ModBlocks.STICKY_ICE = STICKY_ICE_BLOCK;
        ModBlocks.ICE_SPIKE = ICE_SPIKE;
        ModBlocks.SHINY_QUARTZ_TILES = SHINY_QUARTZ_TILES;
        ModBlocks.REGAL_FLOOR = REGAL_FLOOR;
        ModBlocks.REGAL_WALL = REGAL_WALL;
        ModBlocks.WOODEN_MANOR_TABLE = WOODEN_MANOR_TABLE;
        ModBlocks.WOODEN_MANOR_CHAIR = WOODEN_MANOR_CHAIR;
        ModBlocks.WOOL_SLAB_WHITE = WOOL_SLAB_WHITE;
        ModBlocks.WOOL_STAIRS_WHITE = WOOL_STAIRS_WHITE;
        ModBlocks.WOOL_SLAB_BLACK = WOOL_SLAB_BLACK;
        ModBlocks.WOOL_STAIRS_BLACK = WOOL_STAIRS_BLACK;
        ModBlocks.WOOL_SLAB_BLUE = WOOL_SLAB_BLUE;
        ModBlocks.WOOL_STAIRS_BLUE = WOOL_STAIRS_BLUE;
        ModBlocks.WOOL_SLAB_BROWN = WOOL_SLAB_BROWN;
        ModBlocks.WOOL_STAIRS_BROWN = WOOL_STAIRS_BROWN;
        ModBlocks.WOOL_SLAB_CYAN = WOOL_SLAB_CYAN;
        ModBlocks.WOOL_STAIRS_CYAN = WOOL_STAIRS_CYAN;
        ModBlocks.WOOL_SLAB_DARK_GREEN = WOOL_SLAB_DARK_GREEN;
        ModBlocks.WOOL_STAIRS_DARK_GREEN = WOOL_STAIRS_DARK_GREEN;
        ModBlocks.WOOL_SLAB_DARK_GREY = WOOL_SLAB_DARK_GREY;
        ModBlocks.WOOL_STAIRS_DARK_GREY = WOOL_STAIRS_DARK_GREY;
        ModBlocks.WOOL_SLAB_GREEN = WOOL_SLAB_GREEN;
        ModBlocks.WOOL_STAIRS_GREEN = WOOL_STAIRS_GREEN;
        ModBlocks.WOOL_SLAB_LIGHT_BLUE = WOOL_SLAB_LIGHT_BLUE;
        ModBlocks.WOOL_STAIRS_LIGHT_BLUE = WOOL_STAIRS_LIGHT_BLUE;
        ModBlocks.WOOL_SLAB_LIGHT_GREY = WOOL_SLAB_LIGHT_GREY;
        ModBlocks.WOOL_STAIRS_LIGHT_GREY = WOOL_STAIRS_LIGHT_GREY;
        ModBlocks.WOOL_SLAB_MAGENTA = WOOL_SLAB_MAGENTA;
        ModBlocks.WOOL_STAIRS_MAGENTA = WOOL_STAIRS_MAGENTA;
        ModBlocks.WOOL_SLAB_ORANGE = WOOL_SLAB_ORANGE;
        ModBlocks.WOOL_STAIRS_ORANGE = WOOL_STAIRS_ORANGE;
        ModBlocks.WOOL_SLAB_PURPLE = WOOL_SLAB_PURPLE;
        ModBlocks.WOOL_STAIRS_PURPLE = WOOL_STAIRS_PURPLE;
        ModBlocks.WOOL_SLAB_PINK = WOOL_SLAB_PINK;
        ModBlocks.WOOL_STAIRS_PINK = WOOL_STAIRS_PINK;
        ModBlocks.WOOL_SLAB_RED = WOOL_SLAB_RED;
        ModBlocks.WOOL_STAIRS_RED = WOOL_STAIRS_RED;
        ModBlocks.WOOL_SLAB_YELLOW = WOOL_SLAB_YELLOW;
        ModBlocks.WOOL_STAIRS_YELLOW = WOOL_STAIRS_YELLOW;
        ModBlocks.WALL_LANTERN = WALL_LANTERN;
        ModBlocks.GLASS_DOOR = GLASS_DOOR;
        ModBlocks.LOCACACA_CACTUS = LOCACACA_CACTUS;
        ModBlocks.LOCACACA_BLOCK = LOCACACA_BLOCK;
        ModBlocks.NEW_LOCACACA_BLOCK = NEW_LOCACACA_BLOCK;
        ModBlocks.GASOLINE_SPLATTER = GASOLINE_SPLATTER;
        ModBlocks.BLOOD_SPLATTER = BLOOD_SPLATTER;
        ModBlocks.VIRUS_SPIT_SPLATTER = VIRUS_SPIT_SPLATTER;
        ModBlocks.ACID_PUDDLE = ACID_PUDDLE;
        ModBlocks.POISON_TRAIL_MUSHROOM = POISON_TRAIL_MUSHROOM;
        ModBlocks.BLUE_BLOOD_SPLATTER = BLUE_BLOOD_SPLATTER;
        ModBlocks.ENDER_BLOOD_SPLATTER = ENDER_BLOOD_SPLATTER;
        ModBlocks.BARBED_WIRE = BARBED_WIRE;
        ModBlocks.BARBED_WIRE_BUNDLE = BARBED_WIRE_BUNDLE;
        ModBlocks.WIRE_TRAP = WIRE_TRAP;
        ModBlocks.GODDESS_STATUE_BLOCK = GODDESS_STATUE_BLOCK;
        ModBlocks.MAGICIANS_STATUE_BLOCK = MAGICIANS_STATUE_BLOCK;
        ModBlocks.METEORITE_OBELISK_BLOCK = METEORITE_OBELISK_BLOCK;
        ModBlocks.STREET_SIGN_DIO = STREET_SIGN_DIO;
        ModBlocks.STREET_SIGN_RIGHT = STREET_SIGN_RIGHT;
        ModBlocks.STREET_SIGN_STOP = STREET_SIGN_STOP;
        ModBlocks.STREET_SIGN_YIELD = STREET_SIGN_YIELD;
        ModBlocks.STREET_SIGN_DANGER = STREET_SIGN_DANGER;
        ModBlocks.WALL_STREET_SIGN_DIO = WALL_STREET_SIGN_DIO;
        ModBlocks.WALL_STREET_SIGN_RIGHT = WALL_STREET_SIGN_RIGHT;
        ModBlocks.WALL_STREET_SIGN_STOP = WALL_STREET_SIGN_STOP;
        ModBlocks.WALL_STREET_SIGN_YIELD = WALL_STREET_SIGN_YIELD;
        ModBlocks.WALL_STREET_SIGN_DANGER = WALL_STREET_SIGN_DANGER;
        ModBlocks.CEILING_LIGHT = CEILING_LIGHT;
        ModBlocks.MIRROR = MIRROR;
        ModBlocks.STEREO = STEREO;
        ModBlocks.HAND_BLOCK = HAND;
        ModBlocks.MINING_ALERT_BLOCK = MINING_ALERT_BLOCK;
        ModBlocks.BUBBLE_SCAFFOLD = BUBBLE_SCAFFOLD;
        ModBlocks.DIVER_LIMB = DIVER_LIMB;
        ModBlocks.SC_RAPIER_PLATFORM = SC_RAPIER_PLATFORM;
        ModBlocks.GE_BUSH = GE_BUSH;
        ModBlocks.CURSED_SAPLING = CURSED_SAPLING;
        ModBlocks.GREEN_BABY_SAPLING = GREEN_BABY_SAPLING;
        ModBlocks.TALL_GREEN_BABY_SAPLING = TALL_GREEN_BABY_SAPLING;
        ModBlocks.SMALL_GREEN_BABY_SAPLING = SMALL_GREEN_BABY_SAPLING;
        ModBlocks.MEDIUM_GREEN_BABY_SAPLING = MEDIUM_GREEN_BABY_SAPLING;
        ModBlocks.CURSED_SAPLING_BLOCK_ENTITY = CURSED_SAPLING_BLOCK_ENTITY;
        ModBlocks.GE_VINE = GE_VINE;
        ModBlocks.FLESH_BLOCK = FLESH_BLOCK;
        ModBlocks.CULTIVATION_POT = CULTIVATION_POT;
        ModBlocks.CULTIVATED_CHERRY_SAPLING = CULTIVATED_CHERRY_SAPLING;
        ModBlocks.CULTIVATED_OAK_SAPLING = CULTIVATED_OAK_SAPLING;
        ModBlocks.CULTIVATED_LOCACACA = CULTIVATED_LOCACACA;
        ModBlocks.CULTIVATED_JUNGLE_SAPLING = CULTIVATED_JUNGLE_SAPLING;
        ModBlocks.MELON_PARFAIT = MELON_PARFAIT;
        ModBlocks.CHAMOMILE = CHAMOMILE_PLANT;
        ModBlocks.MINT = MINT_PLANT;

        ModBlocks.INVISIBLOCK = INVISIBLOCK;
        ModBlocks.D4C_PORTAL = D4C_PORTAL;
        ModBlocks.STAND_FIRE = STAND_FIRE;
        ModBlocks.ORANGE_FIRE = ORANGE_FIRE;
        ModBlocks.BLUE_FIRE = BLUE_FIRE;
        ModBlocks.PURPLE_FIRE = PURPLE_FIRE;
        ModBlocks.GREEN_FIRE = GREEN_FIRE;
        ModBlocks.DREAD_FIRE = DREAD_FIRE;
        ModBlocks.CREAM_FIRE = CREAM_FIRE;
        ModBlocks.STEREO_BLOCK_ENTITY = STEREO_BLOCK_ENTITY;
        ModBlocks.HAND_BLOCK_ENTITY = HAND_BLOCK_ENTITY;
        ModBlocks.WOOD_BRIDGE_BLOCK_ENTITY = WOOD_BRIDGE_BLOCK_ENTITY;
        ModBlocks.STAND_FIRE_BLOCK_ENTITY = STAND_FIRE_BLOCK_ENTITY;
        ModBlocks.MIRROR_BLOCK_ENTITY = MIRROR_BLOCK_ENTITY;
        ModBlocks.BUBBLE_SCAFFOLD_BLOCK_ENTITY = BUBBLE_SCAFFOLD_BLOCK_ENTITY;
        ModBlocks.DIVER_LIMB_BLOCK_ENTITY = DIVER_LIMB_BLOCK_ENTITY;
        ModBlocks.SC_RAPIER_PLATFORM_BLOCK_ENTITY = SC_RAPIER_PLATFORM_BLOCK_ENTITY;
        ModBlocks.GE_BUSH_BLOCK_ENTITY = GE_BUSH_BLOCK_ENTITY;
        ModBlocks.INVISIBLE_BLOCK_ENTITY = INVISI_BLOCK_ENTITY;
        ModBlocks.D4C_PORTAL_BLOCK_ENTITY = D4C_PORTAL_BLOCK_ENTITY;

        ModBlocks.OASIS_MUD_BLOCK = OASIS_MUD_BLOCK;
        ModBlocks.OASIS_MUD_BLOCK_ENTITY = OASIS_MUD_BLOCK_ENTITY;
        ModBlocks.HALLUCINATORY_ACID = HALLUCINATORY_ACID;
        ModBlocks.HALLUCINATORY_ACID_WALL = HALLUCINATORY_ACID_WALL;
        ModBlocks.HALLUCINATORY_ACID_BLOCK_ENTITY = HALLUCINATORY_ACID_BLOCK_ENTITY;

        ModBlocks.CHESS_PIECE = CHESS_PIECE;
        ModBlocks.CHESS_PIECE_BLOCK_ENTITY = CHESS_PIECE_BLOCK_ENTITY;

        ModBlocks.GAMBLING_TABLE = GAMBLING_TABLE;
        ModBlocks.GAMBLING_TABLE_BLOCK_ENTITY = GAMBLING_TABLE_BLOCK_ENTITY;

        ModBlocks.FOG_TRAP_BLOCK_ENTITY = FOGTRAP_BLOCKENTITY;
        ModBlocks.COFFIN_BLOCK_ENTITY = COFFIN_BLOCK_ENTITY;
        ModBlocks.KING_BED_BLOCK_ENTITY = KING_BED_BLOCK_ENTITY;
        ModBlocks.FOG_DIRT = FOG_DIRT;
        ModBlocks.FOG_DIRT_COATING = FOG_DIRT_COATING;
        ModBlocks.FOG_TRAP = FOG_TRAP;
        ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK = EQUIPPABLE_STONE_MASK;
        ModBlocks.BLOODY_STONE_MASK_BLOCK = BLOODY_STONE_MASK;
        ModBlocks.COFFIN_BLOCK = COFFIN_BLOCK;
        ModBlocks.KING_BED_BLOCK = KING_BED_BLOCK;
        ModBlocks.FANCY_LIGHTER_BLOCK = FANCY_LIGHTER_BLOCK;
        ModBlocks.FANCY_LIGHTER_BLOCK_ENTITY = FANCY_LIGHTER_BLOCK_ENTITY;
        ModBlocks.OZON_BABY = OZON_BABY;
        ModBlocks.OZON_BABY_BLOCK_ENTITY = OZON_BABY_BLOCK_ENTITY;
        ModBlocks.GINKGO_LOG = GINKGO_LOG;
        ModBlocks.GINKGO_PLANKS = GINKGO_PLANKS;
        ModBlocks.GINKGO_LEAVES = GINKGO_LEAVES;
        ModBlocks.GINKGO_WOOD = GINKGO_WOOD;
        StrippableBlockRegistry.register(
                GINKGO_LOG,
                STRIPPED_GINKGO_LOG
        );

        StrippableBlockRegistry.register(
                GINKGO_WOOD,
                STRIPPED_GINKGO_WOOD
        );
        ModBlocks.STRIPPED_GINKGO_LOG = STRIPPED_GINKGO_LOG;
        ModBlocks.STRIPPED_GINKGO_WOOD = STRIPPED_GINKGO_WOOD;
        ModBlocks.GINKGO_SAPLING = GINKGO_SAPLING;
        ModBlocks.GINKGO_DOOR = GINKGO_DOOR;
        ModBlocks.FANCY_GINKGO_DOOR = FANCY_GINKGO_DOOR;
        ModBlocks.GINKGO_SIGN = GINKGO_SIGN;
        ModBlocks.GINKGO_WALL_SIGN = GINKGO_WALL_SIGN;
        ModBlocks.GINKGO_HANGING_SIGN = GINKGO_HANGING_SIGN;
        ModBlocks.GINKGO_WALL_HANGING_SIGN = GINKGO_WALL_HANGING_SIGN;
        addSupportedBlocks(
                BlockEntityType.SIGN,
                GINKGO_SIGN,
                GINKGO_WALL_SIGN
        );

        addSupportedBlocks(
                BlockEntityType.HANGING_SIGN,
                GINKGO_HANGING_SIGN,
                GINKGO_WALL_HANGING_SIGN
        );
        ModBlocks.GINKGO_TRAPDOOR = GINKGO_TRAPDOOR;
        ModBlocks.AUTUMN_LEAVES = AUTUMN_LEAVES;
        ModBlocks.GINKGO_STAIRS = GINKGO_STAIRS;
        ModBlocks.GINKGO_SLAB = GINKGO_SLAB;
        ModBlocks.GINKGO_FENCE = GINKGO_FENCE;
        ModBlocks.GINKGO_FENCE_GATE = GINKGO_FENCE_GATE;
        ModBlocks.GINKGO_PRESSURE_PLATE = GINKGO_PRESSURE_PLATE;
        ModBlocks.GINKGO_BUTTON = GINKGO_BUTTON;
        ModBlocks.GINKGO_FALLEN_LEAVES = GINKGO_FALLEN_LEAVES;
        ModBlocks.DIVINATION_TABLE = DIVINATION_TABLE;
        ModBlocks.DIVINATION_TABLE_BLOCK_ENTITY = DIVINATION_TABLE_BLOCK_ENTITY;
        ModBlocks.SUPERFLY_BLOCK = SUPERFLY_BLOCK;
        ModBlocks.SUPERFLY_BLOCK_ENTITY = SUPERFLY_BLOCK_ENTITY;

        ModBlocks.DEFAULT_PLUSH = DEFAULT_PLUSH;
        ModBlocks.STARPLATINUM_PLUSH = STARPLATINUM_PLUSH;
        //ModBlocks.CHESSBOARD_BLOCK = CHESSBOARD_BLOCK;

        FireBlock fire = (FireBlock) Blocks.FIRE;
        ((IFireBlock) fire).roundabout$bootstrap();

        registerDynamicFogBlocks();
    }
    private static void addSupportedBlocks(BlockEntityType<?> type,
                                           Block... blocks) {

        AccessBlockEntityType accessor =
                (AccessBlockEntityType) (Object) type;

        Set<Block> validBlocks =
                new HashSet<>(accessor.roundabout$getValidBlocks());

        Collections.addAll(validBlocks, blocks);

        accessor.roundabout$setValidBlocks(validBlocks);
    }
    public static void registerDynamicFogBlocks()
    {
        // TODO: dynamically generate blockstates and then it's ready for use
        for (Block b : BuiltInRegistries.BLOCK)
        {
            ResourceLocation i = BuiltInRegistries.BLOCK.getKey(b);
            // fix for not registering our own blocks as fog blocks, would result in a deadlock (or an error tbh)
            if (!i.getNamespace().equals("minecraft") || BuiltInRegistries.BLOCK.containsKey(new ResourceLocation("roundabout", "fog_" + i.getPath())) || blockBlacklist.contains(i.getPath())) {
                dontGenState.add("fog_" + i.getPath());
                continue;
            }
            //Roundabout.LOGGER.info("Registering block \"roundabout:fog_{}\"",i.getPath());
            boolean rightSize = false;
            try {
                VoxelShape vshape = b.defaultBlockState().getCollisionShape(null, null);
                rightSize = !vshape.isEmpty() && vshape.bounds().getYsize() == 1.0;
            } catch (Exception e) {
                try{
                    rightSize = b.defaultBlockState().isCollisionShapeFullBlock(null,null);
                } catch (Exception ex) {
                    Roundabout.LOGGER.debug("Couldn't get the shape of " + i.getPath());
                    rightSize = true;
                }
            }
            if (b.defaultBlockState().getProperties().isEmpty() && rightSize) {
                Block fb = Registry.register(BuiltInRegistries.BLOCK,
                        new ResourceLocation(Roundabout.MOD_ID, "fog_" + i.getPath()),
                        getFogBlock());
                if(!blockBlacklist.contains("fog_" + i.getPath() + "_coating")) {
                    Block fc = Registry.register(BuiltInRegistries.BLOCK,
                            new ResourceLocation(Roundabout.MOD_ID, "fog_" + i.getPath() + "_coating"),
                            getFogCoatingBlock());
                    gennedFogItems.add(Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID,"fog_" + i.getPath() + "_coating"), (Item) new FogCoatBlockItem(fc, new Item.Properties(), b)));
                }
                gennedFogItems.add(Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Roundabout.MOD_ID,"fog_" + i.getPath()), (Item) new FogBlockItem(fb, new Item.Properties(), b)));


            } else {
                //Roundabout.LOGGER.warn("Skipping block {} as it has unsupported properties", i);
                continue;
            }
        }
    }
}
