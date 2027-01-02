package net.hydra.jojomod.block;

import net.hydra.jojomod.block.handBlock.HandBlock;
import net.hydra.jojomod.block.handBlock.HandBlockEntity;
import net.hydra.jojomod.mixin.access.AccessWoodType;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.ToIntFunction;

public class ModBlocks {
    public static Block CURSED_SAPLING;
    public static Block GREEN_BABY_SAPLING;
    public static Block TALL_GREEN_BABY_SAPLING;
    public static Block SMALL_GREEN_BABY_SAPLING;
    public static Block MEDIUM_GREEN_BABY_SAPLING;
    public static BlockEntityType<CursedSaplingBlockEntity> CURSED_SAPLING_BLOCK_ENTITY;
    /**
     * This is where blocks are listed and called upon.
     * Forge and fabric files must define these variables so they are not empty.
     **/
    public static final EnumProperty<GoddessStatuePart> GODDESS_STATUE_PART = EnumProperty.create("part", GoddessStatuePart.class);
    public static final EnumProperty<StreetSignPart> STREET_SIGN_PART = EnumProperty.create("part", StreetSignPart.class);
    public static final EnumProperty<MagiciansStatuePart> MAGICIANS_STATUE_PART = EnumProperty.create("part", MagiciansStatuePart.class);
    public static final EnumProperty<MeteoriteObeliskPart> METEORITE_OBELISK_PART = EnumProperty.create("part", MeteoriteObeliskPart.class);
    public static final IntegerProperty DAMAGED = IntegerProperty.create("damaged", 0, 2);
    public static final IntegerProperty GAS_CAN_LEVEL = IntegerProperty.create("level", 0, 2);
    public static final IntegerProperty BLOOD_LEVEL = IntegerProperty.create("level", 0, 3);
    public static final BooleanProperty IGNITED = BooleanProperty.create("ignited");
    public static final BooleanProperty DECAY = BooleanProperty.create("decay");
    public static final BooleanProperty IN_FOG = BooleanProperty.create("in_fog");
    public static final BooleanProperty LIT = BooleanProperty.create("lit");
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 12);
    public static final IntegerProperty FLESH_LAYER = IntegerProperty.create("layers", 1, 4);
    public static final IntegerProperty EATING_STAGE = IntegerProperty.create("stage",1,3);
    public static Block ANCIENT_METEOR;
    public static Block METEOR_BLOCK;
    public static Block IMPACT_MOUND;
    public static Block REGAL_FLOOR;
    public static Block REGAL_WALL;
    public static Block WOODEN_MANOR_TABLE;
    public static Block WOODEN_MANOR_CHAIR;
    public static Block WOOL_SLAB_WHITE;
    public static Block WOOL_STAIRS_WHITE;
    public static Block WOOL_SLAB_BLACK;
    public static Block WOOL_STAIRS_BLACK;
    public static Block WOOL_SLAB_BLUE;
    public static Block WOOL_STAIRS_BLUE;
    public static Block WOOL_SLAB_BROWN;
    public static Block WOOL_STAIRS_BROWN;
    public static Block WOOL_SLAB_CYAN;
    public static Block WOOL_STAIRS_CYAN;
    public static Block WOOL_SLAB_DARK_GREEN;
    public static Block WOOL_STAIRS_DARK_GREEN;
    public static Block WOOL_SLAB_DARK_GREY;
    public static Block WOOL_STAIRS_DARK_GREY;
    public static Block WOOL_SLAB_GREEN;
    public static Block WOOL_STAIRS_GREEN;
    public static Block WOOL_SLAB_LIGHT_BLUE;
    public static Block WOOL_STAIRS_LIGHT_BLUE;
    public static Block WOOL_SLAB_LIGHT_GREY;
    public static Block WOOL_STAIRS_LIGHT_GREY;
    public static Block WOOL_SLAB_MAGENTA;
    public static Block WOOL_STAIRS_MAGENTA;
    public static Block WOOL_SLAB_ORANGE;
    public static Block WOOL_STAIRS_ORANGE;
    public static Block WOOL_SLAB_PURPLE;
    public static Block WOOL_STAIRS_PURPLE;
    public static Block WOOL_SLAB_PINK;
    public static Block WOOL_STAIRS_PINK;
    public static Block WOOL_SLAB_RED;
    public static Block WOOL_STAIRS_RED;
    public static Block WOOL_SLAB_YELLOW;
    public static Block WOOL_STAIRS_YELLOW;
    public static Block WALL_LANTERN;
    public static Block GLASS_DOOR;
    public static Block LOCACACA_CACTUS;
    public static Block LOCACACA_BLOCK;
    public static Block NEW_LOCACACA_BLOCK;

    public static Block GASOLINE_SPLATTER;
    public static Block BLOOD_SPLATTER;
    public static Block BLUE_BLOOD_SPLATTER;
    public static Block ENDER_BLOOD_SPLATTER;
    public static Block ACID_PUDDLE;
    public static HallucinatoryAcidBlock HALLUCINATORY_ACID;
    public static HallucinatoryAcidWallBlock HALLUCINATORY_ACID_WALL;
    public static Block POISON_TRAIL_MUSHROOM;
    public static Block VIRUS_SPIT_SPLATTER;

    public static Block WIRE_TRAP;

    public static Block CHESS_PIECE;

    public static Block WHITE_PAWN;
    public static Block WHITE_ROOK;
    public static Block WHITE_BISHOP;
    public static Block WHITE_KING;
    public static Block WHITE_QUEEN;
    public static Block WHITE_KNIGHT;

    public static Block AJA_ORE;
    public static Block DEEPSLATE_AJA_ORE;
    public static Block AJA_BLOCK;

    public static Block CHAMOMILE;
    public static Block MINT;

    public static Block COLD_AIR;
    public static Block FREEZING_AIR;

    public static Block BARBED_WIRE;
    public static Block BARBED_WIRE_BUNDLE;
    public static Block GODDESS_STATUE_BLOCK;
    public static Block MAGICIANS_STATUE_BLOCK;
    public static Block METEORITE_OBELISK_BLOCK;
    public static Block STREET_SIGN_DIO;
    public static Block STREET_SIGN_RIGHT;
    public static Block STREET_SIGN_STOP;
    public static Block STREET_SIGN_YIELD;
    public static Block STREET_SIGN_DANGER;
    public static Block WALL_STREET_SIGN_DIO;
    public static Block WALL_STREET_SIGN_RIGHT;
    public static Block WALL_STREET_SIGN_STOP;
    public static Block WALL_STREET_SIGN_YIELD;
    public static Block WALL_STREET_SIGN_DANGER;
    public static Block CEILING_LIGHT;
    public static Block MIRROR;
    public static Block STEREO;
    public static Block HAND_BLOCK;
    public static Block FANCY_LIGHTER_BLOCK;

    public static Block MINING_ALERT_BLOCK;
    public static Block BUBBLE_SCAFFOLD;
    public static Block DIVER_LIMB;
    public static Block SC_RAPIER_PLATFORM;
    public static Block GE_BUSH;
    public static Block GE_VINE;
    public static Block INVISIBLOCK;
    public static Block D4C_PORTAL;

    public static Block FLESH_BLOCK;

    public static Block CULTIVATION_POT;
    public static Block CULTIVATED_CHERRY_SAPLING;
    public static Block CULTIVATED_OAK_SAPLING;
    public static Block CULTIVATED_LOCACACA;
    public static Block CULTIVATED_JUNGLE_SAPLING;

    public static Block STAND_FIRE;
    public static Block ORANGE_FIRE;
    public static Block BLUE_FIRE;
    public static Block PURPLE_FIRE;
    public static Block GREEN_FIRE;
    public static Block DREAD_FIRE;
    public static Block CREAM_FIRE;
    public static Block FOG_DIRT;
    public static Block FOG_DIRT_COATING;
    public static Block FOG_TRAP;

    public static Block OASIS_MUD_BLOCK;

    public static Block CLIMBING_WIRE;
    public static Block WOOD_BRIDGE;

    public static Block FROZEN_DIRT;
    public static Block FROZEN_STONE;
    public static Block FROZEN_COBBLESTONE;
    public static Block FROZEN_DEEPSLATE;
    public static Block FROZEN_COBBLED_DEEPSLATE;
    public static Block FROZEN_SAND;
    public static Block FROZEN_SANDSTONE;
    public static Block FROZEN_GRAVEL;
    public static Block FROZEN_END_STONE;
    public static Block FROZEN_NETHERRACK;
    public static Block FROZEN_NETHER_BRICKS;
    public static Block FROZEN_OBSIDIAN;
    public static Block FROZEN_STONE_BRICKS;

    public static Block FROZEN_DIORITE;
    public static Block FROZEN_ANDESITE;
    public static Block FROZEN_GRANITE;
    public static Block FROZEN_RED_SAND;
    public static Block FROZEN_RED_SANDSTONE;

    public static Block SHINY_QUARTZ;
    public static Block SHINY_QUARTZ_TILES;

    public static Block WHITE_ALBUM_ICE_BLOCK;
    public static Block WHITE_ALBUM_ICE_WALL_BLOCK;
    public static Block WHITE_ALBUM_ICE_SLAB;
    public static Block STICKY_ICE;
    public static Block ICE_SPIKE;

    public static Block SLIME_PUDDLE_BLOCK;
    public static Block MAGMA_PUDDLE_BLOCK;

    public static Block EQUIPPABLE_STONE_MASK_BLOCK;
    public static Block BLOODY_STONE_MASK_BLOCK;
    public static Block COFFIN_BLOCK;
    public static Block KING_BED_BLOCK;
    //public static Block CHESSBOARD_BLOCK;

    public static Block D4C_LIGHT_BLOCK;

    public static Block MELON_PARFAIT;

    public static final WoodType GINKGO_WOOD_TYPE =
            AccessWoodType.roundabout$register(
                    new WoodType("roundabout:ginkgo", BlockSetType.OAK)
            );

    public static Block OZON_BABY;
    public static BlockEntityType<OzonBabyBlockEntity> OZON_BABY_BLOCK_ENTITY;
    public static Block GINKGO_LOG;
    public static Block GINKGO_PLANKS;
    public static Block GINKGO_LEAVES;
    public static Block GINKGO_WOOD;
    public static Block STRIPPED_GINKGO_WOOD;
    public static Block STRIPPED_GINKGO_LOG;
    public static Block GINKGO_SAPLING;
    public static Block GINKGO_DOOR;
    public static Block FANCY_GINKGO_DOOR;
    public static Block GINKGO_SIGN;
    public static Block GINKGO_WALL_SIGN;
    public static Block GINKGO_HANGING_SIGN;
    public static Block GINKGO_WALL_HANGING_SIGN;
    public static Block GINKGO_TRAPDOOR;
    public static Block AUTUMN_LEAVES;
    public static Block GINKGO_STAIRS;
    public static Block GINKGO_SLAB;
    public static Block GINKGO_FENCE;
    public static Block GINKGO_FENCE_GATE;
    public static Block GINKGO_PRESSURE_PLATE;
    public static Block GINKGO_BUTTON;
    public static Block GINKGO_FALLEN_LEAVES;
    public static Block DIVINATION_TABLE;
    public static BlockEntityType<DivinationTableBlockEntity> DIVINATION_TABLE_BLOCK_ENTITY;
    public static Block SUPERFLY_BLOCK;
    public static BlockEntityType<SuperflyBlockEntity> SUPERFLY_BLOCK_ENTITY;

    public static Block DEFAULT_PLUSH;
    public static Block STARPLATINUM_PLUSH;

    public static Block GAMBLING_TABLE;
    public static final EnumProperty<GamblingTablePart> GAMBLING_TABLE_PART = EnumProperty.create("part", GamblingTablePart.class);
    public static BlockEntityType<GamblingTableBlockEntity> GAMBLING_TABLE_BLOCK_ENTITY;

    public static BlockEntityType<OasisMudBlockEntity> OASIS_MUD_BLOCK_ENTITY;
    public static BlockEntityType<StandFireBlockEntity> STAND_FIRE_BLOCK_ENTITY;
    public static BlockEntityType<StereoBlockEntity> STEREO_BLOCK_ENTITY;
    public static BlockEntityType<FancyLighterBlockEntity> FANCY_LIGHTER_BLOCK_ENTITY;
    public static BlockEntityType<MirrorBlockEntity> MIRROR_BLOCK_ENTITY;
    public static BlockEntityType<BubbleScaffoldBlockEntity> BUBBLE_SCAFFOLD_BLOCK_ENTITY;
    public static BlockEntityType<DiverLimbBlockEntity> DIVER_LIMB_BLOCK_ENTITY;
    public static BlockEntityType<SilverChariotRapierPlatformBlockEntity> SC_RAPIER_PLATFORM_BLOCK_ENTITY;
    public static BlockEntityType<GEBushBlockEntity> GE_BUSH_BLOCK_ENTITY;
    public static BlockEntityType<InvisiBlockEntity> INVISIBLE_BLOCK_ENTITY;
    public static BlockEntityType<D4CPortalBlockEntity> D4C_PORTAL_BLOCK_ENTITY;
    public static BlockEntityType<CoffinBlockEntity> COFFIN_BLOCK_ENTITY;
    public static BlockEntityType<ChessPieceBlockEntity> CHESS_PIECE_BLOCK_ENTITY;
    public static BlockEntityType<KingBedBlockEntity> KING_BED_BLOCK_ENTITY;
    public static BlockEntityType<FogTrapBlockEntity> FOG_TRAP_BLOCK_ENTITY;
    public static BlockEntityType<ProtectionBlockEntity> PROTECTION_BLOCK_ENTITY;
    public static BlockEntityType<HallucinatoryAcidBlockEntity> HALLUCINATORY_ACID_BLOCK_ENTITY;
    public static BlockEntityType<HandBlockEntity> HAND_BLOCK_ENTITY;
    public static BlockEntityType<WoodBridgeBlockEntity> WOOD_BRIDGE_BLOCK_ENTITY;

    //public static BlockEntityType<ChessBoardBlockEntity> CHESSBOARD_BLOCK_ENTITY;

    public static Block SLIME_PUDDLE_PROPERTIES =
            new SlimeBallPuddleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).friction(0.8F).speedFactor(0.35F)
                    .lightLevel((L) -> {
                        return 1;
                    }).strength(0.4F).forceSolidOff().sound(SoundType.SLIME_BLOCK).replaceable().noOcclusion().pushReaction(PushReaction.DESTROY));
    public static Block MAGMA_PUDDLE_PROPERTIES =
            new MagmaPuddleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS)
                    .lightLevel((L) -> {
                        return 1;
                    }).strength(0.4F).forceSolidOff().replaceable().noOcclusion().pushReaction(PushReaction.DESTROY));

    public static Block WHITE_ALBUM_ICE_BLOCK_PROPERTIES =
            new WhiteAlbumIceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).friction(0.98F).
                    randomTicks().strength(0.5F).sound(SoundType.GLASS).noOcclusion());
    public static Block WHITE_ALBUM_ICE_WALL_BLOCK_PROPERTIES =
            new WhiteAlbumIceWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).friction(0.98F).
                    randomTicks().strength(0.5F).sound(SoundType.GLASS).noOcclusion());
    public static Block WHITE_ALBUM_COATING_PROPERTIES =
            new WhiteAlbumCoatingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).friction(0.98F)
                    .lightLevel((L) -> {
                        return 1;
                    }).
                    randomTicks().friction(0.98F).strength(0.5F).forceSolidOff().sound(SoundType.GLASS).replaceable().noOcclusion().pushReaction(PushReaction.DESTROY));
    public static Block STICKY_ICE_PROPERTIES =
            new StickyIceCoatingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).friction(0.98F)
                    .lightLevel((L) -> {
                        return 1;
                    }).
                    randomTicks().friction(0.98F).replaceable().strength(0.5F).forceSolidOff().sound(SoundType.GLASS).
                    noCollission().noOcclusion().pushReaction(PushReaction.BLOCK)
            );
    public static Block ICE_SPIKE_PROPERTIES =
            new IceSpikeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).friction(0.98F)
                    .lightLevel((L) -> {
                        return 1;
                    }).
                    randomTicks().friction(0.98F).strength(0.5F).forceSolidOff().sound(SoundType.GLASS).
                    noCollission().noOcclusion().pushReaction(PushReaction.BLOCK));

    public static Block OASIS_MUD_BLOCK_PROPERTIES =
            new OasisMudBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .noCollission()
                    .noOcclusion()
                    .strength(0F, 0F)
                    .sound(SoundType.MUD)
                    .pushReaction(PushReaction.DESTROY)
                    .noParticlesOnBreak()
            );

    public static Block COLD_AIR_PROPERTIES =
            new ColdAirBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(0F, 0F)
                    .sound(SoundType.EMPTY)
                    .noCollission()
                    .replaceable());
    public static Block FREEZING_AIR_PROPERTIES =
            new FreezingAirBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .strength(0F, 0F)
                    .sound(SoundType.EMPTY)
                    .noCollission()
                    .replaceable());

    public static Block ANCIENT_METEOR_PROPERTIES = new AncientMeteorBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
    );
    public static Block SHINY_QUARTZ_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)
    );
    public static Block SHINY_QUARTZ_TILES_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)
    );
    public static Block IMPACT_MOUND_PROPERTIES = new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).speedFactor(0.7f).strength(0.5F).sound(SoundType.GRAVEL));

    private static ToIntFunction<BlockState> litBlockEmission(int p_50760_) {
        return (p_50763_) -> {
            return p_50763_.getValue(BlockStateProperties.LIT) ? p_50760_ : 0;
        };
    }

    public static CeilingLightBlock CEILING_LIGHT_BLOCK_PROPERTIES = new CeilingLightBlock(
            BlockBehaviour.Properties.of().
                    mapColor(MapColor.SAND).
                    strength(0.1F).
                    lightLevel(litBlockEmission(15)
                    ).
                    pushReaction(PushReaction.DESTROY).
                    sound(SoundType.COPPER)
    );
    public static Block METEOR_BLOCK_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
    );
    public static Block REGAL_WALL_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(2.0F).sound(SoundType.WOOD).ignitedByLava()
    );
    public static Block REGAL_FLOOR_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(2.0F).sound(SoundType.WOOD).ignitedByLava()
    );
    public static Block WOODEN_MANOR_TABLE_PROPERTIES = new ManorTableBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(2.0F).sound(SoundType.WOOD).ignitedByLava()
    );
    public static Block WOODEN_MANOR_CHAIR_PROPERTIES = new ManorChairBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(2.0F).sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
                    .lightLevel((L) -> {
                        return 1;
                    })
    );
    public static Block WOOL_SLAB_WHITE_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_BLACK_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_RED_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_LIGHT_GREY_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );

    public static Block POISON_TRAIL_MUSHROOM_PROPERTIES = new PoisonTrailMushroomBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).
            pushReaction(PushReaction.DESTROY));
    public static Block WOOL_SLAB_BROWN_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_BLUE_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_CYAN_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_DARK_GREEN_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_DARK_GREY_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_GREEN_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_LIGHT_BLUE_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_MAGENTA_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_ORANGE_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_PURPLE_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_PINK_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_SLAB_YELLOW_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );

    public static Block WOOL_STAIRS_WHITE_PROPERTIES = new RoundaboutStairs(
            Blocks.WHITE_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_BLUE_PROPERTIES = new RoundaboutStairs(
            Blocks.BLUE_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_CYAN_PROPERTIES = new RoundaboutStairs(
            Blocks.CYAN_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_DARK_GREEN_PROPERTIES = new RoundaboutStairs(
            Blocks.GREEN_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_DARK_GREY_PROPERTIES = new RoundaboutStairs(
            Blocks.GRAY_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_GREEN_PROPERTIES = new RoundaboutStairs(
            Blocks.GREEN_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_LIGHT_BLUE_PROPERTIES = new RoundaboutStairs(
            Blocks.LIGHT_BLUE_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_MAGENTA_PROPERTIES = new RoundaboutStairs(
            Blocks.MAGENTA_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_ORANGE_PROPERTIES = new RoundaboutStairs(
            Blocks.ORANGE_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_PURPLE_PROPERTIES = new RoundaboutStairs(
            Blocks.PURPLE_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_PINK_PROPERTIES = new RoundaboutStairs(
            Blocks.PINK_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_RED_PROPERTIES = new RoundaboutStairs(
            Blocks.RED_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_YELLOW_PROPERTIES = new RoundaboutStairs(
            Blocks.YELLOW_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_LIGHT_GREY_PROPERTIES = new RoundaboutStairs(
            Blocks.LIGHT_GRAY_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_BROWN_PROPERTIES = new RoundaboutStairs(
            Blocks.BROWN_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );
    public static Block WOOL_STAIRS_BLACK_PROPERTIES = new RoundaboutStairs(
            Blocks.BLACK_WOOL.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.8F).sound(SoundType.WOOL).ignitedByLava()
    );





    public static Block LOCACACA_CACTUS_PROPERTIES = new LocacacaCactusBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .randomTicks().strength(0.4F)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY));

    public static Block LOCACACA_BLOCK_PROPERTIES = new LocacacaBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static Block NEW_LOCACACA_BLOCK_PROPERTIES = new NewLocacacaBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static GasolineBlock GASOLINE_SPLATTER_PROPERTIES = new GasolineBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NONE)
                    .instrument(NoteBlockInstrument.BANJO)
                    .strength(0.1F, 1.0F)
                    .sound(SoundType.SLIME_BLOCK)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
                    .ignitedByLava().
                    friction(0.96F)
                    .speedFactor(0.3F)
    );
    public static BloodBlock BLOOD_SPLATTER_PROPERTIES = new BloodBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.01F, 0.5F)
                    .sound(SoundType.EMPTY)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static BloodBlock VIRUS_SPIT_SPLATTER_PROPERTIES = new BloodBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.01F, 0.5F)
                    .sound(SoundType.EMPTY)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static AcidBlock ACID_PUDDLE_PROPERTIES = new AcidBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.01F, 0.5F)
                    .sound(SoundType.EMPTY)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static BloodBlock BLUE_BLOOD_SPLATTER_PROPERTIES = new BloodBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.01F, 0.5F)
                    .sound(SoundType.EMPTY)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
                    .speedFactor(0.4F)
    );
    public static BloodBlock ENDER_BLOOD_SPLATTER_PROPERTIES = new EnderBloodBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.01F, 0.5F)
                    .sound(SoundType.EMPTY)
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static BarbedWireBlock WIRE_TRAP_PROPERTIES = new BarbedWireBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .strength(0.1F, 1.0F)
                    .sound(SoundType.VINE)
                    .forceSolidOn().noCollission().pushReaction(PushReaction.DESTROY),
            1F
    );
    public static BarbedWireBlock BARBED_WIRE_BLOCK_PROPERTIES = new BarbedWireBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .strength(0.5F, 1.0F)
                    .sound(SoundType.METAL)
                    .forceSolidOn().noCollission().requiresCorrectToolForDrops(),
            1.2F
    );
    public static BarbedWireBundleBlock BARBED_WIRE_BUNDLE_PROPERTIES = new BarbedWireBundleBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .strength(1.5F, 1.0F)
                    .sound(SoundType.METAL)
                    .pushReaction(PushReaction.DESTROY)
                    .forceSolidOn().noCollission().requiresCorrectToolForDrops()
    );
    public static GoddessStatueBlock GODDESS_STATUE_BLOCK_PROPERTIES = new GoddessStatueBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(1.5F, 1.0F)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
    );
    public static MagiciansStatueBlock MAGICIANS_STATUE_BLOCK_PROPERTIES = new MagiciansStatueBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .pushReaction(PushReaction.DESTROY)
                    .strength(1.5F, 1.0F)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
    );

    public static MeteoriteObeliskBlock METEORITE_OBELISK_PROPERTIES = new MeteoriteObeliskBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 120.0F)
                    .sound(SoundType.METAL)
    );

    public static StreetSignBlock getStreetSignBlockProperties() {
        return new StreetSignBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .noOcclusion()
                        .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0.01F, 0.01F)
                        .sound(SoundType.METAL)
                        .lightLevel((L) -> {
                            return 1;
                        })
        );
    }

    public static StreetWallSignBlock getWallStreetSignBlockProperties() {
        return new StreetWallSignBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .noOcclusion()
                        .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0.01F, 0.01F)
                        .sound(SoundType.METAL)
                        .noCollission()
                        .lightLevel((L) -> {
                            return 1;
                        })
        );
    }

    public static MirrorBlock getMirrorBlockProperties() {
        return new MirrorBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .noOcclusion()
                        .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0.01F, 0.01F)
                        .sound(SoundType.GLASS)
                        .noCollission()
                        .lightLevel((L) -> {
                            return 1;
                        })
        );
    }

    public static FogBlock getFogBlock() {
        return new FogBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.NONE)
                        .noOcclusion()
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0F, 0F)
                        .sound(SoundType.EMPTY)
                        .noCollission()
                        .replaceable()
        );
    }



    public static ChessPieceBlock getChessBlock() {

        SoundType stype = new SoundType(
                1.0F,
                1.0F,
                ModSounds.CHESS_BREAK_EVENT,
                SoundEvents.WOOD_STEP,
                ModSounds.CHESS_PLACE_EVENT,
                SoundEvents.WOOD_HIT,
                SoundEvents.WOOD_FALL
        );
        return new ChessPieceBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.NONE)
                        .strength(0F, 0F)
                        .sound(stype)
                        .lightLevel((p_152607_) -> {
                            return 1;
                        })
                        .pushReaction(PushReaction.DESTROY)
                        .noCollission()
        );
    }

    public static FogBlock getFogCoatingBlock() {
        return new FogCoatBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.NONE)
                        .noOcclusion()
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0F, 0F)
                        .sound(SoundType.EMPTY)
                        .noCollission()
                        .replaceable()
        );
    }
    public static FogTrapBlock getFogTrapBlock(){
        return new FogTrapBlock(
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.NONE)
                        .noOcclusion()
                        .pushReaction(PushReaction.DESTROY)
                        .strength(0F, 0F)
                        .sound(SoundType.EMPTY)
                        .noCollission()
                        .replaceable()
        );
    }

    public static InvisiBlock INVISIBLE_BLOCK_PROPERTIES = new InvisiBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.NONE).forceSolidOn().noOcclusion().strength(-1.0F, 3600000.0F).lightLevel((p_152607_) -> {
                return 1;
            }).noParticlesOnBreak().pushReaction(PushReaction.IGNORE).sound(SoundType.EMPTY));

    public static D4CPortalBlock D4C_PORTAL_PROPERTIES = new D4CPortalBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.NONE).noOcclusion().strength(-1.0F, 3600000.0F).lightLevel((p_152607_) -> {
                return 10;
            }).noParticlesOnBreak().noCollission().pushReaction(PushReaction.IGNORE).sound(SoundType.EMPTY));
    public static StereoBlock STEREO_PROPERTIES = new StereoBlock(

            BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).
                    instrument(NoteBlockInstrument.BASS).strength(1.0F, 6.0F));
    public static HandBlock HAND_PROPERTIES = new HandBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NONE).
                    instrument(NoteBlockInstrument.BANJO)
                    .strength(0.3F, 0.4F)
                    .sound(SoundType.STONE)
    );

    public static MiningAlertBlock MINING_ALERT_BLOCK_PROPERTIES = new MiningAlertBlock(

            BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).pushReaction(PushReaction.DESTROY).lightLevel((p_152607_) -> {
                        return 15;
                    }).noParticlesOnBreak().
                    instrument(NoteBlockInstrument.BASS).strength(0, 0));
    public static Block FLESH_BLOCK_PROPERTIES = new FleshBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL)
                    .instrument(NoteBlockInstrument.BANJO)
                    .strength(2.5F, 1.0F)
                    .sound(SoundType.HONEY_BLOCK)
    );
    public static BubbleScaffoldBlock BUBBLE_SCAFFOLD_BLOCK_PROPERTIES = new BubbleScaffoldBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).noCollission().dynamicShape().speedFactor(0.7F).replaceable().instabreak().lightLevel((p_152607_) -> {
                return 1;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    //copying the bubble scaffold code for diver down's limb, but removing the speed reducer since the tradeoff is that you're only limited to 4, and it's only placable on walls/floor.
    public static DiverLimbBlock DIVER_LIMB_BLOCK_PROPERTIES = new DiverLimbBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).noCollission().dynamicShape().instabreak().lightLevel((p_152607_) -> {
                return 1;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static SilverChariotRapierPlatformBlock SC_RAPIER_PLATFORM_BLOCK_PROPERTIES = new SilverChariotRapierPlatformBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).noCollission().dynamicShape().instabreak().lightLevel((p_152607_) -> {
                return 1;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static GEBushBlock GE_BUSH_BLOCK_PROPERTIES = new GEBushBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT)
                    .noCollission()
                    .strength(0.4F)
                    .noLootTable()
                    .sound(SoundType.SWEET_BERRY_BUSH)
                    .pushReaction(PushReaction.DESTROY));
    public static GEVineBlock GE_VINE_PROPERTIES = new GEVineBlock(BlockBehaviour.Properties.copy(Blocks.VINE));
    public static StandFireBlock STAND_FIRE_PROPERTIES = new StandFireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock ORANGE_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock BLUE_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock PURPLE_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock GREEN_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock DREAD_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));
    public static FireBlock CREAM_FIRE_PROPERTIES = new FireBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).replaceable().noCollission().instabreak().lightLevel((p_152607_) -> {
                return 15;
            }).noParticlesOnBreak().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY));

    public static EquippableStoneMaskBlock EQUIPPABLE_STONE_MASK_PROPERTIES = new EquippableStoneMaskBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.35F).sound(SoundType.STONE).pushReaction(PushReaction.DESTROY).lightLevel((L) -> {
                return 1;
            }));
    public static BloodyStoneMaskBlock BLOODY_STONE_MASK_PROPERTIES = new BloodyStoneMaskBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.35F).sound(SoundType.STONE).pushReaction(PushReaction.DESTROY).lightLevel((L) -> {
                return 1;
            }));
    public static CoffinBlock COFFIN_BLOCK_PROPERTIES = new CoffinBlock(
            DyeColor.BLACK, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.35F).sound(SoundType.STONE).pushReaction(PushReaction.DESTROY).lightLevel((L) -> {
                return 1;
            }));
    public static KingBedBlock KING_BED_BLOCK_PROPERTIES = new KingBedBlock(
            DyeColor.BLACK, BlockBehaviour.Properties.of().forceSolidOff().mapColor(MapColor.COLOR_RED).strength(-1.0F, 3600000.0F).noLootTable()
            .sound(SoundType.EMPTY).isValidSpawn(ModBlocks::never).lightLevel((L) -> {
        return 1;
    }));

    private static Boolean never(BlockState $$0, BlockGetter $$1, BlockPos $$2, EntityType<?> $$3) {
        return false;
    }
    public static FancyLighterBlock FANCY_LIGHTER_PROPRETIES = new FancyLighterBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.01F, 0.01F).sound(SoundType.METAL).pushReaction(PushReaction.DESTROY).lightLevel(litBlockEmission(10)).noOcclusion().noCollission());
    /*public static ChessBoardBlock CHESSBOARD_BLOCK_PROPERTIES = new ChessBoardBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.35F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY).lightLevel((L) -> {
                return 1;
            }));*/

    public static Block WALL_LANTERN_PROPERTIES = new LanternWallBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .noCollission()
                    .instabreak()
                    .instrument(NoteBlockInstrument.HARP)
                    .pushReaction(PushReaction.DESTROY).sound(SoundType.WOOD)
                    .lightLevel(state -> 14)
                    .noOcclusion()
    );
    public static Block GLASS_DOOR_PROPERTIES = new GlassDoorBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .instrument(NoteBlockInstrument.HARP)
                    .strength(0.3F).sound(SoundType.GLASS).ignitedByLava()
                    .noOcclusion()
                    .pushReaction(PushReaction.BLOCK)
    );

    public static Block AJA_ORE_PROPERTIES = new AjaOreBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).
                    instrument(NoteBlockInstrument.BASEDRUM).lightLevel(litBlockEmission(15)).
                    requiresCorrectToolForDrops().strength(3.0F, 3.0F));
    public static Block DEEPSLATE_AJA_ORE_PROPERTIES = new AjaOreBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).
                    instrument(NoteBlockInstrument.BASEDRUM).lightLevel(litBlockEmission(15)).
                    requiresCorrectToolForDrops().strength(4.5F, 3.0F).
            sound(SoundType.DEEPSLATE));

    public static Block AJA_BLOCK_PROPERTIES = new AjaBlock(
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).noOcclusion().instrument(NoteBlockInstrument.BASEDRUM).lightLevel(litBlockEmission(15)).
    requiresCorrectToolForDrops().strength(3.5F, 6.0F));

    public static Block CLIMBING_WIRE_PROPERTIES = new ClimbingWireBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).
            strength(1F).sound(SoundType.METAL).noOcclusion());
    public static Block WOOD_BRIDGE_PROPERTIES = new WoodBridgeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(1.0F).
            sound(SoundType.WOOD).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY).noLootTable());
    public static Block FROZEN_DIRT_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).
            strength(0.2F).sound(SoundType.GLASS).friction(0.98F)
            ,() -> Blocks.DIRT);
    public static Block FROZEN_STONE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F)
            ,() -> Blocks.STONE);
    public static Block FROZEN_COBBLESTONE_PROPERTIES =  new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.66F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F)
            ,() -> Blocks.COBBLESTONE);
    public static Block FROZEN_DEEPSLATE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.0F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F)
            ,() -> Blocks.DEEPSLATE);
    public static Block FROZEN_COBBLED_DEEPSLATE_PROPERTIES =  new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.0F, 6.0F)
            .sound(SoundType.GLASS).strength(1.16F, 6.0F).sound(SoundType.GLASS).friction(0.98F)
            ,() -> Blocks.COBBLED_DEEPSLATE);

    public static Block FROZEN_DIORITE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F),() -> Blocks.DIORITE);
    public static Block FROZEN_ANDESITE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F),() -> Blocks.ANDESITE);
    public static Block FROZEN_GRANITE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.ICE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F, 6.0F)
            .sound(SoundType.GLASS).friction(0.98F),() -> Blocks.GRANITE);


    public static Block FROZEN_SAND_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).
            instrument(NoteBlockInstrument.SNARE).strength(0.166f).sound(SoundType.GLASS).
            friction(0.98F),() -> Blocks.SAND);
    public static Block FROZEN_RED_SAND_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).
            instrument(NoteBlockInstrument.SNARE).strength(0.166f).sound(SoundType.GLASS).
            friction(0.98F),() -> Blocks.RED_SAND);
    public static Block FROZEN_SANDSTONE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().sound(SoundType.GLASS).
            strength(0.26F).friction(0.98F),() -> Blocks.SANDSTONE);
    public static Block FROZEN_RED_SANDSTONE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().sound(SoundType.GLASS).
            strength(0.26F).friction(0.98F),() -> Blocks.RED_SANDSTONE);
    public static Block FROZEN_GRAVEL_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).
            instrument(NoteBlockInstrument.SNARE).strength(0.2f).sound(SoundType.GLASS).friction(0.98F),
            () -> Blocks.GRAVEL);
    public static Block FROZEN_END_STONE_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().
            strength(1.0f, 9.0f).sound(SoundType.GLASS).friction(0.98F),
            () -> Blocks.END_STONE);
    public static Block FROZEN_NETHERRACK_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().
            strength(0.166f).sound(SoundType.GLASS).friction(0.98F),
            () -> Blocks.NETHERRACK);
    public static Block FROZEN_NETHER_BRICKS_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.66F, 6.0f).sound(SoundType.GLASS).
            friction(0.98F),
            () -> Blocks.NETHER_BRICKS);
    public static Block FROZEN_OBSIDIAN_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().
            strength(16.6F, 1200.0f).sound(SoundType.GLASS).friction(0.988F),
            () -> Blocks.OBSIDIAN);
    public static Block FROZEN_STONE_BRICKS_PROPERTIES = new FrozenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).
            instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().
            strength(0.5f, 6.0f).sound(SoundType.GLASS).friction(0.98F),
            () -> Blocks.STONE_BRICKS);

    public static CultivationPotBlock cultivationPot(Block $$0, FeatureFlag... $$1) {
        BlockBehaviour.Properties $$2 = BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY);
        if ($$1.length > 0) {
            $$2 = $$2.requiredFeatures($$1);
        }

        return new CultivationPotBlock($$0, $$2);
    }

    public static Block MELON_PARFAIT_PROPERTIES = new MelonParfaitBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(0.3F).sound(SoundType.GLASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static Block MINT_PROPERTIES = new MintPlantBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.3F).sound(SoundType.CROP)
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava()
                    .instabreak()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static Block CHAMOMILE_PROPERTIES = new ChamomilePlantBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.3F).sound(SoundType.CROP)
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava()
                    .instabreak()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static Block GAMBLING_TABLE_PROPERTIES = new GamblingTableBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.5F)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static final Block OZON_BABY_PROPERTIES =
            new OzonBabyBlock(
                    BlockBehaviour.Properties.of()
                            .strength(1.5F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()
            );
    public static Block GINKGO_LOG_PROPERTIES = new RotatedPillarBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static final Block GINKGO_PLANKS_PROPERTIES = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static final Block GINKGO_LEAVES_PROPERTIES = new GinkgoLeavesBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2F)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, entityType) -> entityType == EntityType.OCELOT || entityType == EntityType.PARROT)
                    .isSuffocating((state, level, pos) -> false)
                    .isViewBlocking((state, level, pos) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
                    .isRedstoneConductor((state, level, pos) -> false)
    );
    public static Block GINKGO_WOOD_PROPERTIES = new RotatedPillarBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block STRIPPED_GINKGO_WOOD_PROPERTIES = new RotatedPillarBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block STRIPPED_GINKGO_LOG_PROPERTIES = new RotatedPillarBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block GINKGO_SAPLING_PROPERTIES = new GinkgoSaplingBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static Block GINKGO_DOOR_PROPERTIES = new GinkgoDoorBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(3.0F)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static Block FANCY_GINKGO_DOOR_PROPERTIES = new GinkgoDoorBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(3.0F)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static Block GINKGO_SIGN_PROPERTIES = new StandingSignBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(1.0F)
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava(),
            GINKGO_WOOD_TYPE
    );

    public static Block GINKGO_WALL_SIGN_PROPERTIES = new WallSignBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(1.0F)
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava(),
            GINKGO_WOOD_TYPE
    );

    public static Block GINKGO_HANGING_SIGN_PROPERTIES = new CeilingHangingSignBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(1.0F)
                    .noOcclusion()
                    .noCollission()
                    .sound(SoundType.HANGING_SIGN)
                    .ignitedByLava(),
            GINKGO_WOOD_TYPE
    );

    public static Block GINKGO_WALL_HANGING_SIGN_PROPERTIES = new WallHangingSignBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(1.0F)
                    .sound(SoundType.HANGING_SIGN)
                    .noOcclusion()
                    .ignitedByLava(),
            GINKGO_WOOD_TYPE
    );

    public static Block GINKGO_TRAPDOOR_PROPERTIES = new GinkgoTrapDoorBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(3.0F)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static Block AUTUMN_LEAVES_PROPERTIES = new AutumnLeavesBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.1F)
                    .noCollission()
                    .noOcclusion()
                    .sound(SoundType.PINK_PETALS)
                    .instabreak()
    );
    public static Block GINKGO_FALLEN_LEAVES_PROPERTIES = new GinkgoFallenLeavesBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.1F)
                    .noCollission()
                    .noOcclusion()
                    .sound(SoundType.PINK_PETALS)
                    .instabreak()
    );
    public static Block GINKGO_STAIRS_PROPERTIES = new GinkgoStairBlock(
            GINKGO_PLANKS_PROPERTIES.defaultBlockState(),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block GINKGO_SLAB_PROPERTIES = new SlabBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block GINKGO_FENCE_PROPERTIES = new FenceBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );
    public static Block GINKGO_FENCE_GATE_PROPERTIES = new FenceGateBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava(),
            WoodType.OAK
    );
    public static Block GINKGO_PRESSURE_PLATE_PROPERTIES = new GinkgoPressurePlateBlock(
            PressurePlateBlock.Sensitivity.EVERYTHING,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava(),
            BlockSetType.OAK
    );
    public static Block GINKGO_BUTTON_PROPERTIES = new GinkgoButtonBlock(
            BlockBehaviour.Properties.of()
                    .noCollission()
                    .strength(0.5F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava(),
            BlockSetType.OAK,
            30,
            true
    );
    //
    public static Block DIVINATION_TABLE_PROPERTIES = new DivinationTableBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static Block DEFAULT_PLUSH_PROPERTIES = new PlushBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.5F)
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .ignitedByLava()
    );
    public static Block STARPLATINUM_PLUSH_PROPERTIES = new PlushBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.5F)
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .ignitedByLava()
    );

    public static Block SUPERFLY_BLOCK_PROPERTIES = new SuperflyBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(2.0F)
                    .sound(SoundType.STONE)
                    .noOcclusion()
    );

    public static List<String> dontGenState = new ArrayList<String>();
    public static List<String> blockBlacklist = Arrays.asList(
            "soul_fire", "air", "allium", "lava_cauldron", "end_gateway", "cave_air", "void_air", "infested_stone",
            "barrier", "structure_void", "beacon", "glass","spawner","fog_crafting_table_coating","fog_smithing_table_coating",
            "fog_cartography_table_coating","fog_dragon_egg_coating", "fog_fletching_table_coating","tinted_glass","fog_crimson_nylium_coating",
            "fog_warped_nylium_coating","glass_pane",
            "white_stained_glass_pane",
            "orange_stained_glass_pane",
            "magenta_stained_glass_pane",
            "light_blue_stained_glass_pane",
            "yellow_stained_glass_pane",
            "lime_stained_glass_pane",
            "pink_stained_glass_pane",
            "gray_stained_glass_pane",
            "light_gray_stained_glass_pane",
            "cyan_stained_glass_pane",
            "purple_stained_glass_pane",
            "blue_stained_glass_pane",
            "brown_stained_glass_pane",
            "green_stained_glass_pane",
            "red_stained_glass_pane",
            "black_stained_glass_pane",
            "white_stained_glass",
            "orange_stained_glass",
            "magenta_stained_glass",
            "light_blue_stained_glass",
            "yellow_stained_glass",
            "lime_stained_glass",
            "pink_stained_glass",
            "gray_stained_glass",
            "light_gray_stained_glass",
            "cyan_stained_glass",
            "purple_stained_glass",
            "blue_stained_glass",
            "brown_stained_glass",
            "green_stained_glass",
            "red_stained_glass",
            "black_stained_glass",
            "azalea",
            "flowering_azalea",
            "fog_trap",
            "fog_trap_coating",
            "infested_stone_bricks",
            "infested_mossy_stone_bricks",
            "infested_stone",
            "infested_cobblestone",
            "infested_chiseled_stone_bricks",
            "infested_cracked_stone_bricks",
            "infested_mossy_stone"
    );

    public static List<String> dontGen = Arrays.asList("fog_dirt");
    public static List<Item> gennedFogItems = new ArrayList<>();
}
