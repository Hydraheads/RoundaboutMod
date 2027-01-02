package net.hydra.jojomod.registry;

import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.event.powers.visagedata.*;
import net.hydra.jojomod.event.powers.visagedata.aesthetician.*;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.item.corpse_parts.RightEyeCorpsePart;
import net.hydra.jojomod.item.paintings.*;
import net.hydra.jojomod.stand.powers.*;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.hydra.jojomod.client.DynamicItemRendering;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import java.util.function.Consumer;

import static net.hydra.jojomod.registry.ForgeCreativeTab.*;

public class ForgeItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Roundabout.MOD_ID);
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(ForgeRegistries.POTIONS, Roundabout.MOD_ID);

    public static final RegistryObject<Item> COFFEE_GUM = addToTab(ITEMS.register("coffee_gum",
            () -> new Item(new Item.Properties()
                    .food(ModFoodComponents.COFFEE_GUM)
            )));

    public static final RegistryObject<Item> CHERRIES = addToTab(ITEMS.register("cherries",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder().nutrition(1).saturationMod(0.0F).alwaysEat()
                            .effect(new MobEffectInstance(ForgeEffects.WARDING.get(), 2400, 0), 1.0F)
                            .build())
            )));

    public static final RegistryObject<Item> BANANA = addToWIPTab(ITEMS.register("banana",
            () -> new BananaItem(new Item.Properties()
                    .food(ModFoodComponents.BANANA)
            )));
    public static final RegistryObject<Item> BANANA_PEEL = addToWIPTab(ITEMS.register("banana_peel",
            () -> new BananaPeelItem(new Item.Properties().stacksTo(16))));

    public static final RegistryObject<Item> SNAKE_SKIN = addToTab(ITEMS.register("snake_skin",
            () -> new Item(new Item.Properties())));
    public static final RegistryObject<Item> SNAKE_OIL = addToTab(ITEMS.register("snake_oil",
            () -> new DrinkableItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> SNAKE_SKIN_BOOTS = addToTab(ITEMS.register("snake_skin_boots",
            () -> new ArmorItem(SnakeSkinBootsItem.SNAKE_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties())));

    public static final RegistryObject<Item> PIRANHA_BUCKET = addToTab(ITEMS.register("piranha_bucket",
            () -> new MobBucketItem(
                    ForgeEntities.PIRANHA,
                    () -> Fluids.WATER,
                    () -> SoundEvents.BUCKET_EMPTY_FISH,
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<Item> PIRANHA = addToTab(ITEMS.register("piranha",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.1F).build()))));
    public static final RegistryObject<Item> COOKED_PIRANHA = addToTab(ITEMS.register("cooked_piranha",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(1.2F).build()))));

    public static final RegistryObject<Item> STAND_ARROW = addToTab(ITEMS.register("stand_arrow",
            () -> new StandArrowItem(new Item.Properties().stacksTo(1).durability(5))));
    public static final RegistryObject<Item> STAND_BEETLE_ARROW = addToTab(ITEMS.register("stand_beetle_arrow",
            () -> new StandArrowItem(new Item.Properties().stacksTo(1).durability(5))));
    public static final RegistryObject<Item> STAND_ARROW_SHARD = addToTab(ITEMS.register("stand_arrow_shard",
            () -> new StandArrowShardItem(new Item.Properties().stacksTo(1).durability(1))));

    public static final RegistryObject<BlockItem> EQUIPPABLE_STONE_MASK_ITEM = addToTab(ITEMS.register("stone_mask",
            () -> new StoneMaskBlockItem(ForgeBlocks.EQUIPPABLE_STONE_MASK_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<BlockItem> BLOODY_STONE_MASK_ITEM = addToTab(ITEMS.register("bloody_stone_mask",
            () -> new BloodyStoneMaskBlockItem(ForgeBlocks.BLOODY_STONE_MASK_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<Item> BODY_BAG = addToTab(ITEMS.register("body_bag",
            () -> new BodyBagItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> CREATIVE_BODY_BAG = addToTab(ITEMS.register("creative_body_bag",
            () -> new BodyBagItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> KNIFE = addToTab(ITEMS.register("knife",
            () -> new KnifeItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> KNIFE_BUNDLE = addToTab(ITEMS.register("knife_bundle",
            () -> new KnifeItem(new Item.Properties().stacksTo(16))));
    public static final RegistryObject<Item> MATCH = addToTab(ITEMS.register("match",
            () -> new MatchItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> MATCH_BUNDLE = addToTab(ITEMS.register("match_bundle",
            () -> new MatchItem(new Item.Properties().stacksTo(16))));
    public static final RegistryObject<Item> GASOLINE_CAN = addToTab(ITEMS.register("gasoline_can",
            () -> new GasolineCanItem(new Item.Properties().stacksTo(16))));
    public static final RegistryObject<Item> GASOLINE_BUCKET = addToTab(ITEMS.register("gasoline_bucket",
            () -> new GasolineBucketItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> OCCULT_CHARGE = addToTab(ITEMS.register("occult_charge",
            () -> new OccultChargeItem(new Item.Properties().stacksTo(16))));
    public static final RegistryObject<Item> ROAD_ROLLER = addToTab(ITEMS.register("road_roller",
            () -> new RoadRollerItem(new Item.Properties().stacksTo(1))));

    public static final RegistryObject<Item> STRAY_CAT_ANIME = addToTab(ITEMS.register("stray_cat_anime",
            () -> new StrayCatItem(new Item.Properties().stacksTo(1), (byte)0)));
    public static final RegistryObject<Item> STRAY_CAT_MANGA= addToTab(ITEMS.register("stray_cat_manga",
            () -> new StrayCatItem(new Item.Properties().stacksTo(1), (byte)1)));

    public static final RegistryObject<Item> TOTEM_OF_DOOM = addToTab(ITEMS.register("totem_of_doom",
            () -> new TotemOfDoomItem(new Item.Properties().stacksTo(1))));

    public static final RegistryObject<BlockItem> WIRE_TRAP = addToBuildingTab(ITEMS.register("wire_trap",
            () -> new BlockItem(ForgeBlocks.WIRE_TRAP.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> BARBED_WIRE = addToBuildingTab(ITEMS.register("barbed_wire",
            () -> new BlockItem(ForgeBlocks.BARBED_WIRE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WIRE_BUNDLE = addToBuildingTab(ITEMS.register("barbed_wire_bundle",
            () -> new BlockItem(ForgeBlocks.BARBED_WIRE_BUNDLE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> ANCIENT_METEOR_ITEM = addToBuildingTab(ITEMS.register("ancient_meteor",
            () -> new BlockItem(ForgeBlocks.ANCIENT_METEOR.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> IMPACT_MOUND_ITEM = addToBuildingTab(ITEMS.register("impact_mound",
            () -> new BlockItem(ForgeBlocks.IMPACT_MOUND.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> METEOR_BLOCK_ITEM = addToBuildingTab(ITEMS.register("meteor_block",
            () -> new BlockItem(ForgeBlocks.METEOR_BLOCK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> AJA_ORE_ITEM = addToBuildingTab(ITEMS.register("aja_ore",
            () -> new BlockItem(ForgeBlocks.AJA_ORE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> DEEPSLATE_AJA_ORE_ITEM = addToBuildingTab(ITEMS.register("deepslate_aja_ore",
            () -> new BlockItem(ForgeBlocks.DEEPSLATE_AJA_ORE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> AJA_BLOCK_ITEM = addToBuildingTab(ITEMS.register("aja_block",
            () -> new BlockItem(ForgeBlocks.AJA_BLOCK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_DIRT_ITEM = addToBuildingTab(ITEMS.register("frozen_dirt",
            () -> new BlockItem(ForgeBlocks.FROZEN_DIRT.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_STONE_ITEM = addToBuildingTab(ITEMS.register("frozen_stone",
            () -> new BlockItem(ForgeBlocks.FROZEN_STONE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_COBBLESTONE_ITEM = addToBuildingTab(ITEMS.register("frozen_cobblestone",
            () -> new BlockItem(ForgeBlocks.FROZEN_COBBLESTONE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_DEEPSLATE_ITEM = addToBuildingTab(ITEMS.register("frozen_deepslate",
            () -> new BlockItem(ForgeBlocks.FROZEN_DEEPSLATE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_COBBLED_DEEPSLATE_ITEM = addToBuildingTab(ITEMS.register("frozen_cobbled_deepslate",
            () -> new BlockItem(ForgeBlocks.FROZEN_COBBLED_DEEPSLATE.get(),
                    new Item.Properties()
            )));

    public static final RegistryObject<BlockItem> FROZEN_STONE_BRICKS_ITEM =
            addToBuildingTab(ITEMS.register("frozen_stone_bricks",
            () -> new BlockItem(ForgeBlocks.FROZEN_STONE_BRICKS.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_DIORITE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_diorite",
                    () -> new BlockItem(ForgeBlocks.FROZEN_DIORITE.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_ANDESITE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_andesite",
                    () -> new BlockItem(ForgeBlocks.FROZEN_ANDESITE.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_GRANITE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_granite",
                    () -> new BlockItem(ForgeBlocks.FROZEN_GRANITE.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_SAND_ITEM =
            addToBuildingTab(ITEMS.register("frozen_sand",
            () -> new BlockItem(ForgeBlocks.FROZEN_SAND.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_SANDSTONE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_sandstone",
            () -> new BlockItem(ForgeBlocks.FROZEN_SANDSTONE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_RED_SAND_ITEM =
            addToBuildingTab(ITEMS.register("frozen_red_sand",
                    () -> new BlockItem(ForgeBlocks.FROZEN_RED_SAND.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_RED_SANDSTONE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_red_sandstone",
                    () -> new BlockItem(ForgeBlocks.FROZEN_RED_SANDSTONE.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_GRAVEL_ITEM =
            addToBuildingTab(ITEMS.register("frozen_gravel",
            () -> new BlockItem(ForgeBlocks.FROZEN_GRAVEL.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_OBSIDIAN_ITEM =
            addToBuildingTab(ITEMS.register("frozen_obsidian",
                    () -> new BlockItem(ForgeBlocks.FROZEN_OBSIDIAN.get(),
                            new Item.Properties()
                    )));
    public static final RegistryObject<BlockItem> FROZEN_NETHERRACK_ITEM =
            addToBuildingTab(ITEMS.register("frozen_netherrack",
            () -> new BlockItem(ForgeBlocks.FROZEN_NETHERRACK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_NETHER_BRICKS_ITEM =
            addToBuildingTab(ITEMS.register("frozen_nether_bricks",
            () -> new BlockItem(ForgeBlocks.FROZEN_NETHER_BRICKS.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> FROZEN_END_STONE_ITEM =
            addToBuildingTab(ITEMS.register("frozen_end_stone",
            () -> new BlockItem(ForgeBlocks.FROZEN_END_STONE.get(),
                    new Item.Properties()
            )));

    public static final RegistryObject<BlockItem> SHINY_QUARTZ_ITEM = addToBuildingTab(ITEMS.register("shiny_quartz",
            () -> new BlockItem(ForgeBlocks.SHINY_QUARTZ.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> SHINY_QUARTZ_TILES_ITEM = addToBuildingTab(ITEMS.register("shiny_quartz_tiles",
            () -> new BlockItem(ForgeBlocks.SHINY_QUARTZ_TILES.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> COFFIN_BLOCK_ITEM = addToBuildingTab(ITEMS.register("coffin_block",
            () -> new CoffinBlockItem(DyeColor.BLACK, ForgeBlocks.COFFIN_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            ){ //CoffinBlockItem is a common class, putting BEWLR in there might break fabric, so i put BEWLR here in the forge item registry

                @Override
                public void initializeClient(Consumer<IClientItemExtensions> consumer) {
                    consumer.accept(new IClientItemExtensions() {
                        @Override
                        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            return DynamicItemRendering.getInstance(); /// the mod should have only 1 instance of its own custom BEWLR
                        }
                    });
                }
            }));


    /*public static final RegistryObject<BlockItem> CHESSBOARD_BLOCK_ITEM = addToWIPTab(ITEMS.register("chessboard_block",
            () -> new ChessBoardBlockItem(ForgeBlocks.CHESSBOARD_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));*/

    public static final RegistryObject<BlockItem> REGAL_WALL_ITEM = addToBuildingTab(ITEMS.register("regal_wall",
            () -> new BlockItem(ForgeBlocks.REGAL_WALL.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> REGAL_FLOOR_ITEM = addToBuildingTab(ITEMS.register("regal_floor",
            () -> new BlockItem(ForgeBlocks.REGAL_FLOOR.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOODEN_MANOR_TABLE_ITEM = addToBuildingTab(ITEMS.register("wooden_manor_table",
            () -> new BlockItem(ForgeBlocks.WOODEN_MANOR_TABLE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOODEN_MANOR_CHAIR_ITEM = addToBuildingTab(ITEMS.register("wooden_manor_chair",
            () -> new BlockItem(ForgeBlocks.WOODEN_MANOR_CHAIR.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_WHITE_ITEM = addToBuildingTab(ITEMS.register("wool_slab_white",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_WHITE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_BLACK_ITEM = addToBuildingTab(ITEMS.register("wool_slab_black",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_BLACK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_BLUE_ITEM = addToBuildingTab(ITEMS.register("wool_slab_blue",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_BLUE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_BROWN_ITEM = addToBuildingTab(ITEMS.register("wool_slab_brown",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_BROWN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_CYAN_ITEM = addToBuildingTab(ITEMS.register("wool_slab_cyan",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_CYAN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_DARK_GREEN_ITEM = addToBuildingTab(ITEMS.register("wool_slab_dark_green",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_DARK_GREEN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_DARK_GREY_ITEM = addToBuildingTab(ITEMS.register("wool_slab_dark_grey",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_DARK_GREY.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_GREEN_ITEM = addToBuildingTab(ITEMS.register("wool_slab_green",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_GREEN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_LIGHT_BLUE_ITEM = addToBuildingTab(ITEMS.register("wool_slab_light_blue",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_LIGHT_BLUE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_LIGHT_GREY_ITEM = addToBuildingTab(ITEMS.register("wool_slab_light_grey",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_LIGHT_GREY.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_MAGNETA_ITEM = addToBuildingTab(ITEMS.register("wool_slab_magenta",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_MAGENTA.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_ORANGE_ITEM = addToBuildingTab(ITEMS.register("wool_slab_orange",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_ORANGE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_PURPLE_ITEM = addToBuildingTab(ITEMS.register("wool_slab_purple",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_PURPLE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_PINK_ITEM = addToBuildingTab(ITEMS.register("wool_slab_pink",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_PINK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_RED_ITEM = addToBuildingTab(ITEMS.register("wool_slab_red",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_RED.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_SLAB_YELLOW_ITEM = addToBuildingTab(ITEMS.register("wool_slab_yellow",
            () -> new BlockItem(ForgeBlocks.WOOL_SLAB_YELLOW.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_WHITE_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_white",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_WHITE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_BLACK_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_black",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_BLACK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_BLUE_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_blue",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_BLUE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_CYAN_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_cyan",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_CYAN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_DARK_GREEN_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_dark_green",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_DARK_GREEN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_DARK_GREY_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_dark_grey",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_DARK_GREY.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_GREEN_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_green",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_GREEN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_LIGHT_BLUE_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_light_blue",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_LIGHT_BLUE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_LIGHT_GREY_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_light_grey",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_LIGHT_GREY.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_MAGNETA_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_magenta",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_MAGENTA.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_ORANGE_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_orange",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_ORANGE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_PURPLE_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_purple",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_PURPLE.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_PINK_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_pink",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_PINK.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_RED_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_red",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_RED.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_YELLOW_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_yellow",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_YELLOW.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> WOOL_STAIRS_BROWN_ITEM = addToBuildingTab(ITEMS.register("wool_stairs_brown",
            () -> new BlockItem(ForgeBlocks.WOOL_STAIRS_BROWN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> OZON_BABY =
            ITEMS.register("ozon_baby",
                    () -> new OzonBabyItem(
                            ForgeBlocks.OZON_BABY.get(),
                            new Item.Properties().stacksTo(1)
                    ));
    public static final RegistryObject<BlockItem> GINKGO_LOG_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_log",
                    () -> new BlockItem(ForgeBlocks.GINKGO_LOG.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> GINKGO_PLANKS_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_planks",
                    () -> new BlockItem(ForgeBlocks.GINKGO_PLANKS.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> GINKGO_LEAVES_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_leaves",
                    () -> new BlockItem(ForgeBlocks.GINKGO_LEAVES.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_WOOD_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_wood",
                    () -> new BlockItem(ForgeBlocks.GINKGO_WOOD.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> STRIPPED_GINKGO_WOOD_ITEM =
            addToBuildingTab(ITEMS.register("stripped_ginkgo_wood",
                    () -> new BlockItem(ForgeBlocks.STRIPPED_GINKGO_WOOD.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> STRIPPED_GINKGO_LOG_ITEM =
            addToBuildingTab(ITEMS.register("stripped_ginkgo_log",
                    () -> new BlockItem(ForgeBlocks.STRIPPED_GINKGO_LOG.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_SAPLING_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_sapling",
                    () -> new BlockItem(ForgeBlocks.GINKGO_SAPLING.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> GINKGO_DOOR_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_door",
                    () -> new BlockItem(ForgeBlocks.GINKGO_DOOR.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> FANCY_GINKGO_DOOR_ITEM =
            addToBuildingTab(ITEMS.register("fancy_ginkgo_door",
                    () -> new BlockItem(ForgeBlocks.FANCY_GINKGO_DOOR.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_SIGN_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_sign",
                    () -> new SignItem(
                            new Item.Properties().stacksTo(16),
                            ForgeBlocks.GINKGO_SIGN.get(),
                            ForgeBlocks.GINKGO_WALL_SIGN.get()
                    )));

    public static final RegistryObject<BlockItem> GINKGO_HANGING_SIGN_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_hanging_sign",
                    () -> new HangingSignItem(
                            ForgeBlocks.GINKGO_HANGING_SIGN.get(),
                            ForgeBlocks.GINKGO_WALL_HANGING_SIGN.get(),
                            new Item.Properties().stacksTo(16)
                    )));
    public static final RegistryObject<BlockItem> GINKGO_TRAPDOOR_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_trapdoor",
                    () -> new BlockItem(ForgeBlocks.GINKGO_TRAPDOOR.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> AUTUMN_LEAVES_ITEM =
            addToBuildingTab(ITEMS.register("autumn_leaves",
                    () -> new BlockItem(ForgeBlocks.AUTUMN_LEAVES.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_STAIRS_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_stairs",
                    () -> new BlockItem(ForgeBlocks.GINKGO_STAIRS.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_SLAB_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_slab",
                    () -> new BlockItem(ForgeBlocks.GINKGO_SLAB.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_FENCE_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_fence",
                    () -> new BlockItem(ForgeBlocks.GINKGO_FENCE.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_FENCE_GATE_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_fence_gate",
                    () -> new BlockItem(ForgeBlocks.GINKGO_FENCE_GATE.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_PRESSURE_PLATE_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_pressure_plate",
                    () -> new BlockItem(ForgeBlocks.GINKGO_PRESSURE_PLATE.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> GINKGO_BUTTON_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_button",
                    () -> new BlockItem(ForgeBlocks.GINKGO_BUTTON.get(),
                            new Item.Properties())));
    public static final RegistryObject<Item> GINKGO_BOAT =
            addToBuildingTab(ITEMS.register("ginkgo_boat",
                    () -> new GinkgoBoatItem(false,
                            new Item.Properties().stacksTo(1))));

    public static final RegistryObject<Item> GINKGO_CHEST_BOAT =
            addToBuildingTab(ITEMS.register("ginkgo_chest_boat",
                    () -> new GinkgoBoatItem(true,
                            new Item.Properties().stacksTo(1))));
    public static final RegistryObject<BlockItem> GINKGO_FALLEN_LEAVES_ITEM =
            addToBuildingTab(ITEMS.register("ginkgo_fallen_leaves",
                    () -> new BlockItem(ForgeBlocks.GINKGO_FALLEN_LEAVES.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> DIVNATION_TABLE_ITEM =
            addToTab(ITEMS.register("divination_table",
                    () -> new BlockItem(ForgeBlocks.DIVINATION_TABLE.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> SUPERFLY_BLOCK_ITEM =
            addToWIPTab(ITEMS.register("superfly_block",
                    () -> new BlockItem(ForgeBlocks.SUPERFLY_BLOCK.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> DEFAULT_PLUSH_ITEM =
            addToWIPTab(ITEMS.register("default_plush",
                    () -> new BlockItem(ForgeBlocks.DEFAULT_PLUSH.get(),
                            new Item.Properties())));
    public static final RegistryObject<BlockItem> STARPLATINUM_PLUSH_ITEM =
            addToWIPTab(ITEMS.register("starplatinum_plush",
                    () -> new BlockItem(ForgeBlocks.STARPLATINUM_PLUSH.get(),
                            new Item.Properties())));

    public static final RegistryObject<BlockItem> CULTIVATION_POT_ITEM = addToBuildingTab(ITEMS.register("cultivation_pot",
            () -> new BlockItem(ForgeBlocks.CULTIVATION_POT.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<BlockItem> LOCACACA_CACTUS_ITEM = addToBuildingTab(ITEMS.register("locacaca_cactus",
            () -> new BlockItem(ForgeBlocks.LOCACACA_CACTUS.get(),
                    new Item.Properties()
            )));

    public static final RegistryObject<BlockItem> GASOLINE_SPLATTER_ITEM = ITEMS.register("gasoline_splatter",
            () -> new BlockItem(ForgeBlocks.GASOLINE_SPLATTER.get(),
                    new Item.Properties()
            ));

    public static final RegistryObject<Item> HAIRSPRAY = ITEMS.register("hairspray",
            () -> new HairsprayItem(new Item.Properties().stacksTo(64)
    ));

    public static final RegistryObject<Item> PAINTING_VAN_GOUGH = addToBuildingTab(ITEMS.register("painting_van_gough",
            () -> new VanGoughPaintingItem(new Item.Properties().stacksTo(1))
    ));
    public static final RegistryObject<Item> PAINTING_MONA_LISA = addToBuildingTab(ITEMS.register("painting_mona_lisa",
            () -> new MonaLisaPaintingItem(new Item.Properties().stacksTo(1))
    ));
    public static final RegistryObject<Item> PAINTING_BIRTH_OF_VENUS = addToBuildingTab(ITEMS.register("painting_venus",
            () -> new BirthOfVenusPaintingItem(new Item.Properties().stacksTo(1))
    ));
    public static final RegistryObject<Item> PAINTING_SPIRAL = addToWIPTab(ITEMS.register("spiral_painting",
            () -> new SpiralPaintingItem(new Item.Properties().stacksTo(1))
    ));
    public static final RegistryObject<BlockItem> GODDESS_STATUE_ITEM = addToBuildingTab(ITEMS.register("goddess_statue",
            () -> new BlockItem(ForgeBlocks.GODDESS_STATUE_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<BlockItem> MAGICIANS_STATUE_ITEM = addToWIPTab(ITEMS.register("magicians_statue",
            () -> new BlockItem(ForgeBlocks.MAGICIANS_STATUE_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<BlockItem> METEORITE_OBELISK_ITEM = addToWIPTab(ITEMS.register("meteorite_obelisk",
            () -> new BlockItem(ForgeBlocks.METEORITE_OBELISK_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            )));
    public static final RegistryObject<BlockItem> STEREO_ITEM = addToTab(ITEMS.register("stereo",
            () -> new BlockItem(ForgeBlocks.STEREO.get(),
                    new Item.Properties().stacksTo(64)
            )));
    public static final RegistryObject<BlockItem> HAND_ITEM = ITEMS.register("hand_block",
            () -> new HandBlockItem(ForgeBlocks.HAND_BLOCK.get(),
                    new Item.Properties().stacksTo(1)
            ) { //HandBlockItem is a common class, putting BEWLR in there might break fabric, so i put BEWLR here in the forge item registry

                @Override
                public void initializeClient(Consumer<IClientItemExtensions> consumer) {
                    consumer.accept(new IClientItemExtensions() {
                        @Override
                        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            return DynamicItemRendering.getInstance(); /// the mod should have only 1 instance of its own custom BEWLR
                        }
                    });
                }
            });

    public static final RegistryObject<BlockItem> MELON_PARFAIT_ITEM = addToBuildingTab(ITEMS.register("melon_parfait",
            () -> new BlockItem(ForgeBlocks.MELON_PARFAIT.get(),
                    new Item.Properties().stacksTo(1)

            )));

    public static final RegistryObject<BlockItem> FOG_DIRT_COATING = addToFogTab(ITEMS.register("fog_dirt_coating",
            () -> new FogCoatBlockItem(ForgeBlocks.FOG_DIRT_COATING.get(),
                    new Item.Properties().stacksTo(64)
                    , Blocks.DIRT)));
    public static final RegistryObject<BlockItem> FOG_DIRT = addToFogTab(ITEMS.register("fog_dirt",
            () -> new FogBlockItem(ForgeBlocks.FOG_DIRT.get(),
                    new Item.Properties().stacksTo(64)
            , Blocks.DIRT)));
    public static final RegistryObject<BlockItem> FOG_TRAP = addToFogTab(ITEMS.register("fog_trap",
            () -> new FogBlockItem(ForgeBlocks.FOG_TRAP.get(),
                    new Item.Properties().stacksTo(64)
                    , Blocks.TRIPWIRE)));
    public static final RegistryObject<Item> LUCK_SWORD = addToTab(ITEMS.register("luck_sword",
            () -> new LuckSwordItem(Tiers.IRON, 5F, -2.8F, new Item.Properties())
    ));
    public static final RegistryObject<Item> IRON_BALL_CROSSBOW = addToTab(ITEMS.register("iron_ball_crossbow",
            () -> new IronBallCrossbowItem(new Item.Properties().stacksTo(1).durability(565))
    ));
    public static final RegistryObject<Item> WOODEN_GLAIVE = addToTab(ITEMS.register("wooden_glaive",
            () -> new GlaiveItem(Tiers.WOOD, 4F, -2.9F, new Item.Properties(),4)
    ));
    public static final RegistryObject<Item> STONE_GLAIVE = addToTab(ITEMS.register("stone_glaive",
            () -> new GlaiveItem(Tiers.STONE, 4F, -2.9F, new Item.Properties(),6)
    ));
    public static final RegistryObject<Item> IRON_GLAIVE = addToTab(ITEMS.register("iron_glaive",
            () -> new GlaiveItem(Tiers.IRON, 4F, -2.9F, new Item.Properties(),7)
    ));
    public static final RegistryObject<Item> GOLDEN_GLAIVE = addToTab(ITEMS.register("golden_glaive",
            () -> new GlaiveItem(Tiers.GOLD, 4F, -2.9F, new Item.Properties(),10)
    ));
    public static final RegistryObject<Item> DIAMOND_GLAIVE = addToTab(ITEMS.register("diamond_glaive",
            () -> new GlaiveItem(Tiers.DIAMOND, 4F, -2.9F, new Item.Properties(),9)
    ));
    public static final RegistryObject<Item> NETHERITE_GLAIVE = addToTab(ITEMS.register("netherite_glaive",
            () -> new GlaiveItem(Tiers.NETHERITE, 4F, -2.9F, new Item.Properties().fireResistant(),12)
    ));

    public static final RegistryObject<Item> WOODEN_WAR_HAMMER = addToTab(ITEMS.register("wooden_war_hammer",
            () -> new WarhammerItem(Tiers.STONE, 6.0F, -3.6F, new Item.Properties())
    ));
    public static final RegistryObject<Item> STONE_WAR_HAMMER = addToTab(ITEMS.register("stone_war_hammer",
            () -> new WarhammerItem(Tiers.STONE, 7.0F, -3.6F, new Item.Properties())
    ));
    public static final RegistryObject<Item> IRON_WAR_HAMMER = addToTab(ITEMS.register("iron_war_hammer",
            () -> new WarhammerItem(Tiers.IRON, 6.0F, -3.5F, new Item.Properties())
    ));
    public static final RegistryObject<Item> GOLDEN_WAR_HAMMER = addToTab(ITEMS.register("golden_war_hammer",
            () -> new WarhammerItem(Tiers.GOLD, 6.0F, -3.5F, new Item.Properties())
    ));
    public static final RegistryObject<Item> DIAMOND_WAR_HAMMER = addToTab(ITEMS.register("diamond_war_hammer",
            () -> new WarhammerItem(Tiers.DIAMOND, 5.0F, -3.4F, new Item.Properties())
    ));
    public static final RegistryObject<Item> NETHERITE_WAR_HAMMER = addToTab(ITEMS.register("netherite_war_hammer",
            () -> new WarhammerItem(Tiers.NETHERITE, 5.0F, -3.3F, new Item.Properties().fireResistant())
    ));

    public static final RegistryObject<Item> SACRIFICIAL_DAGGER = addToTab(ITEMS.register("sacrificial_dagger",
            () -> new SacrificialDaggerItem(Tiers.IRON, 0.5F, -1.9F, new Item.Properties())
    ));
    public static final RegistryObject<Item> SCISSORS = addToTab(ITEMS.register("scissors",
            () -> new ScissorItem(Tiers.IRON, 0F, -1.6F, new Item.Properties())
    ));
    public static final RegistryObject<Item> EXECUTIONER_AXE = addToTab(ITEMS.register("executioner_axe",
            () -> new ExecutionerAxeItem(Tiers.IRON, 7F, -3.3F, new Item.Properties(),12)
    ));
    public static final RegistryObject<Item> HARPOON = addToTab(ITEMS.register("harpoon",
            () -> new HarpoonItem((new Item.Properties()).durability(250))
    ));
    public static final RegistryObject<Item> BOWLER_HAT = addToTab(ITEMS.register("bowler_hat",
            () -> new BowlerHatItem(Tiers.IRON, 0F, -1.6F, new Item.Properties())
    ));
    public static final RegistryObject<Item> ANUBIS_ITEM = addToTab(ITEMS.register("anubis_item",
            () -> new AnubisItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC))
    ));


    public static final RegistryObject<Item> STAND_DISC_TUSK = addToWIPTab(ITEMS.register("tusk_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersTusk(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_TUSK = addToWIPTab(ITEMS.register("max_tusk_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersTusk(null))));

    public static final RegistryObject<Item> STAND_DISC_D4C = addToWIPTab(ITEMS.register("d4c_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_D4C = addToWIPTab(ITEMS.register("max_d4c_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null))));
    public static final RegistryObject<Item> STAND_DISC_SEX_PISTOLS = addToWIPTab(ITEMS.register("sex_pistols_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSexPistols(null))));


    public static final RegistryObject<Item> SNUBNOSE_REVOLVER = addToTab(ITEMS.register("snubnose_revolver",
            () -> new SnubnoseRevolverItem(new Item.Properties().stacksTo(1))
    ));

    public static final RegistryObject<Item> COLT_REVOLVER = addToTab(ITEMS.register("colt_revolver",
            () -> new ColtRevolverItem(new Item.Properties().stacksTo(1))
    ));

    public static final RegistryObject<Item> BERETTA_PISTOL = addToTab(ITEMS.register("beretta_pistol",
            () -> new BerettaPistolItem(new Item.Properties().stacksTo(1))
    ));

    public static final RegistryObject<Item> TOMMY_GUN = addToTab(ITEMS.register("tommy_gun",
            () -> new TommyGunItem(new Item.Properties().stacksTo(1))
    ));

    public static final RegistryObject<Item> JACKAL_RIFLE = addToTab(ITEMS.register("jackal_rifle",
            () -> new JackalRifleItem(new Item.Properties().stacksTo(1))
    ));

    public static final RegistryObject<Item> SNUBNOSE_AMMO = addToTab(ITEMS.register("snubnose_ammo",
            () -> new SnubnoseAmmoItem(new Item.Properties().stacksTo(64))
    ));

    public static final RegistryObject<Item> PISTOL_AMMO = addToTab(ITEMS.register("pistol_ammo",
            () -> new PistolAmmoItem(new Item.Properties().stacksTo(64))
    ));

    public static final RegistryObject<Item> TOMMY_AMMO = addToTab(ITEMS.register("tommy_ammo",
            () -> new TommyAmmoItem(new Item.Properties().stacksTo(64))
    ));

    public static final RegistryObject<Item> SNIPER_AMMO = addToTab(ITEMS.register("sniper_ammo",
            () -> new SniperAmmoItem(new Item.Properties().stacksTo(64))
    ));




    public static final RegistryObject<Item> LUCK_UPGRADE = addToTab(ITEMS.register("luck_upgrade",
            () -> new SmithingTemplateItem(SmithingTemplates.LUCK_UPGRADE_APPLIES_TO, SmithingTemplates.LUCK_UPGRADE_INGREDIENTS, SmithingTemplates.LUCK_UPGRADE, SmithingTemplates.LUCK_UPGRADE_BASE_SLOT_DESCRIPTION, SmithingTemplates.LUCK_UPGRADE_ADDITIONS_SLOT_DESCRIPTION, SmithingTemplates.createLuckUpgradeIconList(), SmithingTemplates.createLuckMatIconList())
    ));
    public static final RegistryObject<Item> EXECUTION_UPGRADE = addToTab(ITEMS.register("execution_upgrade",
            () -> new SmithingTemplateItem(SmithingTemplates.EXECUTION_UPGRADE_APPLIES_TO, SmithingTemplates.EXECUTION_UPGRADE_INGREDIENTS, SmithingTemplates.EXECUTION_UPGRADE, SmithingTemplates.EXECUTION_UPGRADE_BASE_SLOT_DESCRIPTION, SmithingTemplates.EXECUTION_UPGRADE_ADDITIONS_SLOT_DESCRIPTION, SmithingTemplates.createExecutionUpgradeIconList(), SmithingTemplates.createLuckMatIconList())
    ));

    public static final RegistryObject<Item> STAND_DISC = addToTab(ITEMS.register("stand_disc",
            () -> new EmptyStandDiscItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> METEORITE = addToTab(ITEMS.register("meteorite",
            () -> new Item(new Item.Properties())));
    public static final RegistryObject<Item> ANUBIS_2D = ITEMS.register("anubis_sword_2d",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> METEORITE_INGOT = addToTab(ITEMS.register("meteorite_ingot",
            () -> new Item(new Item.Properties())));
    public static final RegistryObject<Item> AJA = addToTab(ITEMS.register("aja",
            () -> new Item(new Item.Properties())));

    public static final RegistryObject<Item> ULTRAVIOLET_BLASTER = addToTab(ITEMS.register("ultraviolet_blaster",
            () -> new UltravioletBlasterItem(new Item.Properties().stacksTo(1).durability(UltravioletBlasterItem.durability))));
    public static final RegistryObject<Item> WALL_STREET_SIGN_DIO_BLOCK_ITEM = addToBuildingTab(ITEMS.register("wall_street_sign_dio",
    () -> new BlockItem(ForgeBlocks.WALL_STREET_SIGN_DIO.get(),
                    new Item.Properties()
                            )));
    public static final RegistryObject<Item> WALL_STREET_SIGN_RIGHT_BLOCK_ITEM = addToBuildingTab(ITEMS.register("wall_street_sign_right",
            () -> new BlockItem(ForgeBlocks.WALL_STREET_SIGN_RIGHT.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> WALL_STREET_SIGN_STOP_BLOCK_ITEM = addToBuildingTab(ITEMS.register("wall_street_sign_stop",
            () -> new BlockItem(ForgeBlocks.WALL_STREET_SIGN_STOP.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> WALL_STREET_SIGN_YIELD_BLOCK_ITEM = addToBuildingTab(ITEMS.register("wall_street_sign_yield",
            () -> new BlockItem(ForgeBlocks.WALL_STREET_SIGN_YIELD.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> WALL_STREET_SIGN_DANGER_BLOCK_ITEM = addToBuildingTab(ITEMS.register("wall_street_sign_danger",
            () -> new BlockItem(ForgeBlocks.WALL_STREET_SIGN_DANGER.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> STREET_SIGN_DIO_BLOCK_ITEM = addToBuildingTab(ITEMS.register("street_sign_dio_item",
            () -> new SignBlockItem(ForgeBlocks.STREET_SIGN_DIO.get(), new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> STREET_SIGN_RIGHT_BLOCK_ITEM = addToBuildingTab(ITEMS.register("street_sign_right_item",
            () -> new SignBlockItem(ForgeBlocks.STREET_SIGN_RIGHT.get(), new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> STREET_SIGN_STOP_BLOCK_ITEM = addToBuildingTab(ITEMS.register("street_sign_stop_item",
            () -> new SignBlockItem(ForgeBlocks.STREET_SIGN_STOP.get(), new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> STREET_SIGN_YIELD_BLOCK_ITEM = addToBuildingTab(ITEMS.register("street_sign_yield_item",
            () -> new SignBlockItem(ForgeBlocks.STREET_SIGN_YIELD.get(), new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> STREET_SIGN_DANGER_BLOCK_ITEM = addToBuildingTab(ITEMS.register("street_sign_danger_item",
            () -> new SignBlockItem(ForgeBlocks.STREET_SIGN_DANGER.get(), new Item.Properties().stacksTo(1))));

    public static final RegistryObject<Item> CEILING_LIGHT_BLOCK_ITEM = addToBuildingTab(ITEMS.register("ceiling_light",
            () -> new BlockItem(ForgeBlocks.CEILING_LIGHT.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> WALL_LANTERN_ITEM = addToBuildingTab(ITEMS.register("wall_lantern",
            () -> new BlockItem(ForgeBlocks.WALL_LANTERN.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> FANCY_LIGHTER = addToBuildingTab(ITEMS.register("fancy_lighter_block",
            () -> new FancyLighterItem(ForgeBlocks.FANCY_LIGHTER_BLOCK.get(), new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> GLASS_DOOR = addToBuildingTab(ITEMS.register("glass_door",
            () -> new BlockItem(ForgeBlocks.GLASS_DOOR.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> MIRROR_ITEM = addToBuildingTab(ITEMS.register("mirror",
            () -> new BlockItem(ForgeBlocks.MIRROR.get(),
                    new Item.Properties()
            )));
    public static final RegistryObject<Item> LOCACACA_PIT = addToTab(ITEMS.register("locacaca_pit",
            () -> new ItemNameBlockItem(ForgeBlocks.LOCACACA_BLOCK.get(), new Item.Properties())));
    public static final RegistryObject<Item> LOCACACA = addToTab(ITEMS.register("locacaca",
            () -> new LocacacaItem(new Item.Properties().food(ModFoodComponents.LOCACACA))));
    public static final RegistryObject<Item> LOCACACA_BRANCH = addToTab(ITEMS.register("locacaca_branch",
            () -> new ItemNameBlockItem(ForgeBlocks.NEW_LOCACACA_BLOCK.get(), new Item.Properties())));
    public static final RegistryObject<Item> NEW_LOCACACA = addToTab(ITEMS.register("new_locacaca",
            () -> new NewLocacacaItem(new Item.Properties().food(ModFoodComponents.LOCACACA))));

    public static final RegistryObject<Item> CHAMOMILE_SEEDS = addToWIPTab(ITEMS.register("chamomile_seeds",
            () -> new ItemNameBlockItem(ForgeBlocks.CHAMOMILE.get(), new Item.Properties()) ));
    public static final RegistryObject<Item> CHAMOMILE = addToWIPTab(ITEMS.register("chamomile",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.1F)
                            .effect(() -> new MobEffectInstance(ForgeEffects.REFRESHED.get(),ModItems.CHAMOMILE_DURATION),1.0F)
                            .alwaysEat()
                            .build()))
    ));
    public static final RegistryObject<Item> MINT_SEEDS = addToWIPTab(ITEMS.register("mint_seeds",
            () -> new ItemNameBlockItem(ForgeBlocks.MINT.get(), new Item.Properties()) ));
    public static final RegistryObject<Item> MINT = addToWIPTab(ITEMS.register("mint",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.1F)
                            .effect(() -> new MobEffectInstance(ForgeEffects.REFRESHED.get(),ModItems.MINT_DURATION),1.0F)
                            .alwaysEat()
                            .build()))
    ));
    public static final RegistryObject<Item> HERB_TEA = addToWIPTab(ITEMS.register("herb_tea",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder()
                            .nutrition(8)
                            .saturationMod(0.25F)
                            .effect(() -> new MobEffectInstance(ForgeEffects.REFRESHED.get(),ModItems.TEA_DURATION),1.0F)
                            .build())
            )));
    public static final RegistryObject<Item> MUSIC_DISC_TORTURE_DANCE = addToTab(ITEMS.register("music_disc_torture_dance",
            () -> new RecordItem(1, ForgeSounds.TORTURE_DANCE,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 2840)));
    public static final RegistryObject<Item> MUSIC_DISC_HALLELUJAH = addToTab(ITEMS.register("music_disc_hallelujah",
            () -> new RecordItem(1, ForgeSounds.HALLELUJAH,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 4380)));
    public static final RegistryObject<Item> MUSIC_DISC_CHAKA_HFTF = addToTab(ITEMS.register("music_disc_chaka_hftf",
            () -> new RecordItem(1, ForgeSounds.CHAKA_HFTF,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 3720)));
    public static final RegistryObject<Item> MUSIC_DISC_BUCCIARATI_PS2 = addToTab(ITEMS.register("music_disc_bucciarati_ps2",
            () -> new RecordItem(1, ForgeSounds.BUCCIARATI_PS2,
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 1680)));

    public static final RegistryObject<BlockItem> FLESH_BLOCK = addToBuildingTab(ITEMS.register("flesh_block",
            () -> new FleshChunkItem(ForgeBlocks.FLESH_BLOCK.get(),
                    new Item.Properties().food(ModFoodComponents.FLESH_CHUNK)
            )));
    public static final RegistryObject<Item> FLESH_BUCKET = addToBuildingTab(ITEMS.register("flesh_bucket",
            () -> new FleshBucketItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<ForgeSpawnEggItem> TERRIER_SPAWN_EGG = addToTab(ITEMS.register("terrier_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.TERRIER_DOG,
                    0xc9c071, 0xfffded, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> FALCON_SPAWN_EGG = addToWIPTab(ITEMS.register("falcon_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.FALCON,
                    0x93503c, 0xbba17e, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> AESTHETICIAN_SPAWN_EGG = addToTab(ITEMS.register("aesthetician_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.AESTHETICIAN,
                    0xfffef2, 0xffa8e8, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> ZOMBIE_AESTHETICIAN_SPAWN_EGG = addToTab(ITEMS.register("zombie_aesthetician_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.ZOMBIE_AESTHETICIAN,
                    0x66BB6A, 0xffa8e8, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> ANUBIS_GUARDIAN_SPAWN_EGG = addToTab(ITEMS.register("anubis_guardian_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.ANUBIS_GUARDIAN,
                    0x8E9393, 0x24395E, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> ZOMBIE_MINION_SPAWN_EGG = addToTab(ITEMS.register("zombie_minion_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.VILLAGER_MINION,
                    0xC1FF4F, 0x53A667, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> SNAKE_SPAWN_EGG = addToTab(ITEMS.register("snake_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.SNAKE,
                    0x6dcd4c, 0xf9f07b, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> PIRANHA_SPAWN_EGG = addToTab(ITEMS.register("piranha_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.PIRANHA,
                    0x8fbbdd, 0xe89e4d, new Item.Properties())));
    public static final RegistryObject<ForgeSpawnEggItem> BUTTERFLY_SPAWN_EGG = addToTab(ITEMS.register("butterfly_spawn_egg",
            () -> new ForgeSpawnEggItem(ForgeEntities.BUTTERFLY,
                    0x95caff, 0xe880c6, new Item.Properties())));
    public static final RegistryObject<Potion> HEX_POTION = POTIONS.register("roundabout.hex",
            () -> new Potion(new MobEffectInstance(ForgeEffects.HEX.get(), 9600, 0)));
    public static final RegistryObject<Potion> HEX_POTION_EXTENDED = POTIONS.register("roundabout.long_hex",
            () -> new Potion("roundabout.hex", new MobEffectInstance(ForgeEffects.HEX.get(), 19200, 0)));
    public static final RegistryObject<Potion> HEX_POTION_STRONG = POTIONS.register("roundabout.strong_hex",
            () -> new Potion("roundabout.hex", new MobEffectInstance(ForgeEffects.HEX.get(), 4800, 1)));
    public static final RegistryObject<Item> STAND_DISC_STAR_PLATINUM = addToDiscTab(ITEMS.register("star_platinum_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersStarPlatinum(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_STAR_PLATINUM = addToDiscTab(ITEMS.register("max_star_platinum_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersStarPlatinum(null))));

    public static final RegistryObject<Item> STAND_DISC_THE_WORLD = addToDiscTab(ITEMS.register("the_world_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersTheWorld(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_THE_WORLD = addToDiscTab(ITEMS.register("max_the_world_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersTheWorld(null))));

    public static final RegistryObject<Item> STAND_DISC_MAGICIANS_RED = addToDiscTab(ITEMS.register("magicians_red_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMagiciansRed(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_MAGICIANS_RED = addToDiscTab(ITEMS.register("max_magicians_red_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersMagiciansRed(null))));
    public static final RegistryObject<Item> STAND_DISC_JUSTICE = addToDiscTab(
            ITEMS.register("justice_disc",
                    () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersJustice(null)))
    );
    public static final RegistryObject<Item> MAX_STAND_DISC_JUSTICE = addToDiscTab(
            ITEMS.register("max_justice_disc",
                    () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersJustice(null)))
    );
    public static final RegistryObject<Item> STAND_DISC_ANUBIS = addToDiscTab(ITEMS.register("anubis_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersAnubis(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_ANUBIS = addToDiscTab(ITEMS.register("max_anubis_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersAnubis(null))));

    public static final RegistryObject<Item> STAND_DISC_RATT = addToDiscTab(ITEMS.register("ratt_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersRatt(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_RATT = addToDiscTab(ITEMS.register("max_ratt_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersRatt(null))));

    public static final RegistryObject<Item> STAND_DISC_KILLER_QUEEN = addToDiscTab(ITEMS.register("killer_queen_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKillerQueen(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_KILLER_QUEEN = addToDiscTab(ITEMS.register("max_killer_queen_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersKillerQueen(null))));

    public static final RegistryObject<Item> STAND_DISC_GOLD_EXPERIENCE = addToDiscTab(ITEMS.register("gold_experience_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersGoldExperience(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_GOLD_EXPERIENCE = addToDiscTab(ITEMS.register("max_gold_experience_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersGoldExperience(null))));
    public static final RegistryObject<Item> CREATIVE_STAND_DISC_GER = addToDiscTab(ITEMS.register("creative_gold_experience_requiem_disc",
            () -> new CreativeStandDiscItem(new Item.Properties().stacksTo(1), new PowersGER(null))));

    public static final RegistryObject<Item> STAND_DISC_PURPLE_HAZE = addToDiscTab(ITEMS.register("purple_haze_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPurpleHaze(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_PURPLE_HAZE = addToDiscTab(ITEMS.register("max_purple_haze_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersPurpleHaze(null))));

    public static final RegistryObject<Item> STAND_DISC_OZON_BABY = addToWIPTab(ITEMS.register("ozon_baby_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersOzonBaby(null))));

 	public static final RegistryObject<Item> STAND_DISC_BAD_COMPANY = addToWIPTab(ITEMS.register("bad_company_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersBadCompany(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_BAD_COMPANY = addToWIPTab(ITEMS.register("max_bad_company_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersBadCompany(null))));

    public static final RegistryObject<Item> STAND_DISC_WHITE_ALBUM = addToDiscTab(ITEMS.register("white_album_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersWhiteAlbum(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_WHITE_ALBUM = addToDiscTab(ITEMS.register("max_white_album_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersWhiteAlbum(null))));

    public static final RegistryObject<Item> STAND_DISC_KING_CRIMSON = addToDiscTab(ITEMS.register("king_crimson_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKingCrimson(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_KING_CRIMSON = addToDiscTab(ITEMS.register("max_king_crimson_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersKingCrimson(null))));
    public static final RegistryObject<Item> STAND_DISC_JJF = addToWIPTab(ITEMS.register("jumpin_jack_flash_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersJumpinJackFlash(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_JJF = addToWIPTab(ITEMS.register("max_jumpin_jack_flash_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersJumpinJackFlash(null))));

    public static final RegistryObject<Item> STAND_DISC_GREEN_DAY = addToDiscTab(ITEMS.register("green_day_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersGreenDay(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_GREEN_DAY = addToDiscTab(ITEMS.register("max_green_day_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersGreenDay(null))));

    public static final RegistryObject<Item> STAND_DISC_C_MOON = addToWIPTab(ITEMS.register(
            "c_moon_disc", () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCMoon(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_C_MOON = addToWIPTab(ITEMS.register(
            "max_c_moon_disc", () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1),
                    new PowersCMoon(null), (StandDiscItem) STAND_DISC_C_MOON.get())));

    public static final RegistryObject<Item> STAND_DISC_MADE_IN_HEAVEN = addToWIPTab(ITEMS.register(
            "made_in_heaven_disc", () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMadeInHeaven(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_MADE_IN_HEAVEN = addToWIPTab(ITEMS.register(
            "max_made_in_heaven_disc", () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1),
                    new PowersMadeInHeaven(null))));

    public static final RegistryObject<Item> CURSED_BONE = addToWIPTab(ITEMS.register("cursed_bone",
            () -> new ItemNameBlockItem(ForgeBlocks.CURSED_SAPLING.get(), new Item.Properties())));
    public static final RegistryObject<Item> GREEN_BABY_SAPLING = addToWIPTab(ITEMS.register("green_baby_sapling",
            () -> new BlockItem(ForgeBlocks.GREEN_BABY_SAPLING.get(), new Item.Properties())));
    public static final RegistryObject<Item> TALL_GREEN_BABY_SAPLING = addToWIPTab(ITEMS.register("tall_green_baby_sapling",
            () -> new DoubleHighBlockItem(ForgeBlocks.TALL_GREEN_BABY_SAPLING.get(), new Item.Properties())));
    public static final RegistryObject<Item> SMALL_GREEN_BABY_SAPLING = addToWIPTab(ITEMS.register("small_green_baby_sapling",
            () -> new BlockItem(ForgeBlocks.SMALL_GREEN_BABY_SAPLING.get(), new Item.Properties())));
    public static final RegistryObject<Item> MEDIUM_GREEN_BABY_SAPLING = addToWIPTab(ITEMS.register("medium_green_baby_sapling",
            () -> new BlockItem(ForgeBlocks.MEDIUM_GREEN_BABY_SAPLING.get(), new Item.Properties())));
    public static final RegistryObject<Item> GREEN_BABY = addToWIPTab(ITEMS.register("green_baby",
            () -> new GreenBabyItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> STAND_DISC_WHITESNAKE = addToWIPTab(ITEMS.register(
            "whitesnake_disc", () -> new StandDiscItem(new Item.Properties().stacksTo(1),
                    new PowersWhitesnake(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_WHITESNAKE = addToWIPTab(ITEMS.register(
            "max_whitesnake_disc", () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1),
                    new PowersWhitesnake(null), (StandDiscItem) STAND_DISC_WHITESNAKE.get())));
    public static final RegistryObject<Item> SIGHT_DISC = ITEMS.register(
            "sight_disc", () -> new SightDiscItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MEMORY_DISC = addToWIPTab(ITEMS.register(
            "memory_disc", () -> new MemoryDiscItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> HEARING_DISC = ITEMS.register(
            "hearing_disc", () -> new HearingDiscItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> JUMP_BACK_COMMAND_DISC = addToWIPTab(ITEMS.register(
            "jump_back_command_disc", () -> new CommandDiscItem(new Item.Properties().durability(3),
                    CommandDiscItem.Command.JUMP_BACK)));
    public static final RegistryObject<Item> ATTACK_COMMAND_DISC = addToWIPTab(ITEMS.register(
            "attack_command_disc", () -> new CommandDiscItem(new Item.Properties().durability(3),
                    CommandDiscItem.Command.ATTACK)));
    public static final RegistryObject<Item> FORGET_COMMAND_DISC = addToWIPTab(ITEMS.register(
            "forget_command_disc", () -> new CommandDiscItem(new Item.Properties().durability(3),
                    CommandDiscItem.Command.FORGET)));
    public static final RegistryObject<Item> EXPLOSIVE_COMMAND_DISC = addToWIPTab(ITEMS.register(
            "explosive_command_disc", () -> new CommandDiscItem(new Item.Properties().durability(3),
                    CommandDiscItem.Command.EXPLOSIVE)));
    public static final RegistryObject<Item> HALLUCINATORY_ACID_HEIGHT_1 = addToWIPTab(ITEMS.register(
            "hallucinatory_acid_height_1", () -> new HallucinatoryAcidDebugItem(
                    ForgeBlocks.HALLUCINATORY_ACID.get(), 1, new Item.Properties())));
    public static final RegistryObject<Item> HALLUCINATORY_ACID_HEIGHT_2 = addToWIPTab(ITEMS.register(
            "hallucinatory_acid_height_2", () -> new HallucinatoryAcidDebugItem(
                    ForgeBlocks.HALLUCINATORY_ACID.get(), 2, new Item.Properties())));
    public static final RegistryObject<Item> HALLUCINATORY_ACID_HEIGHT_3 = addToWIPTab(ITEMS.register(
            "hallucinatory_acid_height_3", () -> new HallucinatoryAcidDebugItem(
                    ForgeBlocks.HALLUCINATORY_ACID.get(), 3, new Item.Properties())));
    public static final RegistryObject<Item> HALLUCINATORY_ACID_HEIGHT_4 = addToWIPTab(ITEMS.register(
            "hallucinatory_acid_height_4", () -> new HallucinatoryAcidDebugItem(
                    ForgeBlocks.HALLUCINATORY_ACID.get(), 4, new Item.Properties())));
    public static final RegistryObject<Item> HALLUCINATORY_ACID_WALL = addToWIPTab(ITEMS.register(
            "hallucinatory_acid_wall", () -> new BlockItem(
                    ForgeBlocks.HALLUCINATORY_ACID_WALL.get(), new Item.Properties())));
    public static final RegistryObject<Item> PUCCI_MASK = addToWIPTab(ITEMS.register(
            "pucci_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new PucciVisage(null))));
    public static final RegistryObject<Item> PUCCI_MANGA_MASK = addToWIPTab(ITEMS.register(
            "pucci_manga_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new PucciMangaVisage(null))));
    public static final RegistryObject<Item> TONIO_MASK = addToWIPTab(ITEMS.register(
            "tonio_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new TonioVisage(null))));


    public static final RegistryObject<Item> STAND_DISC_DIVER_DOWN = addToDiscTab(ITEMS.register("diver_down_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersDiverDown(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_DIVER_DOWN = addToDiscTab(ITEMS.register("max_diver_down_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersDiverDown(null))));

    public static final RegistryObject<Item> STAND_DISC_OASIS = addToWIPTab(ITEMS.register("oasis_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersOasis(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_OASIS = addToWIPTab(ITEMS.register("max_oasis_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersOasis(null))));

    public static final RegistryObject<Item> STAND_DISC_SOFT_AND_WET = addToDiscTab(ITEMS.register("soft_and_wet_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSoftAndWet(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_SOFT_AND_WET = addToDiscTab(ITEMS.register("max_soft_and_wet_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersSoftAndWet(null))))
            ;
    public static final RegistryObject<Item> STAND_DISC_WALKING_HEART = addToDiscTab(ITEMS.register("walking_heart_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersWalkingHeart(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_WALKING_HEART = addToDiscTab(ITEMS.register("max_walking_heart_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersWalkingHeart(null))));

    public static final RegistryObject<Item> STAND_DISC_PLANET_WAVES = addToWIPTab(ITEMS.register("planet_waves_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPlanetWaves(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_PLANET_WAVES = addToWIPTab(ITEMS.register("max_planet_waves_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersPlanetWaves(null))))
            ;

    public static final RegistryObject<Item> STAND_DISC_TWO_HUNDRED_BALLOONS = addToWIPTab(ITEMS.register("two_hundred_balloons_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new Powers200Balloons(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_TWO_HUNDRED_BALLOONS = addToWIPTab(ITEMS.register("max_two_hundred_balloons_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new Powers200Balloons(null))))
            ;

    public static final RegistryObject<Item> STAND_DISC_CINDERELLA = addToDiscTab(ITEMS.register("cinderella_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCinderella(null))));


    public static final RegistryObject<Item> STAND_DISC_ACHTUNG = addToDiscTab(ITEMS.register("achtung_baby_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersAchtungBaby(null))));
    public static final RegistryObject<Item> STAND_DISC_BLACK_SABBATH = addToDiscTab(ITEMS.register("black_sabbath_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersBlackSabbath(null))));
    public static final RegistryObject<Item> STAND_DISC_MANHATTAN_TRANSFER = addToDiscTab(ITEMS.register("manhattan_transfer_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersManhattanTransfer(null))));
    public static final RegistryObject<Item> STAND_DISC_SURVIVOR = addToDiscTab(ITEMS.register("survivor_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSurvivor(null))));
    public static final RegistryObject<Item> STAND_DISC_HEY_YA = addToDiscTab(ITEMS.register("hey_ya_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersHeyYa(null))));
    public static final RegistryObject<Item> STAND_DISC_MANDOM = addToDiscTab(ITEMS.register("mandom_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMandom(null))));
    public static final RegistryObject<Item> STAND_DISC_CENTURY_BOY = addToDiscTab(ITEMS.register("20th_century_boy_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new Powers20thCenturyBoy(null))));

    public static final RegistryObject<Item> STAND_DISC_CALIFORNIA_KING_BED = addToDiscTab(ITEMS.register("california_king_bed_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCalifornia(null))));

    public static final RegistryObject<Item> STAND_DISC_KING_NOTHING = addToDiscTab(ITEMS.register("king_nothing_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersKingNothing(null))));


    public static final RegistryObject<Item> STAND_DISC_LYIN_EYES = addToDiscTab(ITEMS.register("lyin_eyes_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersLyinEyes(null))));

    public static final RegistryObject<Item> STAND_DISC_PEARL_JAM = addToWIPTab(ITEMS.register("pearl_jam_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersPearlJam(null))));
    public static final RegistryObject<Item> STAND_DISC_CATCH_THE_RAINBOW = addToWIPTab(ITEMS.register("catch_the_rainbow_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCatchTheRainbow(null))));

  /*  public static final RegistryObject<Item> STAND_DISC_D4C = ITEMS.register("d4c_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null)));
    public static final RegistryObject<Item> MAX_STAND_DISC_D4C = ITEMS.register("max_d4c_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersD4C(null))); */



 /*   public static final RegistryObject<Item> STAND_DISC_CREAM = addToWIPTab(ITEMS.register("cream_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersCream(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_CREAM = addToWIPTab(ITEMS.register("max_cream_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersCream(null)))); */

    public static final RegistryObject<Item> STAND_DISC_SILVER_CHARIOT = addToWIPTab(ITEMS.register("silver_chariot_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersSilverChariot(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_SILVER_CHARIOT = addToWIPTab(ITEMS.register("max_silver_chariot_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersSilverChariot(null))));

    //metallica (i gotta do the max_stand_disc_metallica too, i have both sprites)
    public static final RegistryObject<Item> STAND_DISC_METALLICA = addToWIPTab(ITEMS.register("metallica_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersMetallica(null))));

    public static final RegistryObject<Item> STAND_DISC_EMPEROR = addToWIPTab(ITEMS.register("emperor_disc",
            () -> new StandDiscItem(new Item.Properties().stacksTo(1), new PowersEmperor(null))));
    public static final RegistryObject<Item> MAX_STAND_DISC_EMPEROR = addToWIPTab(ITEMS.register("max_emperor_disc",
            () -> new MaxStandDiscItem(new Item.Properties().stacksTo(1), new PowersEmperor(null))));

    public static final RegistryObject<Item> WORTHY_ARROW = addToTab(ITEMS.register("worthy_arrow",
            () -> new WorthyArrowItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> LUCKY_LIPSTICK = addToTab(ITEMS.register("lucky_lipstick",
            () -> new LuckyLipstickItem(new Item.Properties())));

    public static final RegistryObject<Item> BLANK_MASK = addToVisageTab(ITEMS.register("blank_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new NonCharacterVisage(null))));
    public static final RegistryObject<Item> MODIFICATION_MASK = addToVisageTab(ITEMS.register("modification_mask",
            () -> new ModificationMaskItem(new Item.Properties().stacksTo(1), new ModificationVisage(null))));

    public static final RegistryObject<Item> SPEEDWAGON_MASK = addToVisageTab(ITEMS.register("speedwagon_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new SpeedwagonVisage(null))));
    public static final RegistryObject<Item> STRAIZO_VAMPIRE_MASK = addToVisageTab(ITEMS.register("straizo_vampire_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new StraizoVampireVisage(null))));
    public static final RegistryObject<Item> JOTARO_MASK = addToVisageTab(ITEMS.register("jotaro_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JotaroVisage(null))));
    public static final RegistryObject<Item> JOTARO_4_MASK = addToVisageTab(ITEMS.register("jotaro_4_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JotaroFourVisage(null))));
    public static final RegistryObject<Item> JOTARO_6_MASK = addToVisageTab(ITEMS.register("jotaro_6_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JotaroSixVisage(null))));
    public static final RegistryObject<Item> DIO_VAMPIRE_MASK = addToVisageTab(ITEMS.register("dio_vampire_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DioVampireVisage(null))));
    public static final RegistryObject<Item> DIO_MASK = addToVisageTab(ITEMS.register("dio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DIOVisage(null))));
    public static final RegistryObject<Item> SHADOW_DIO_MASK = addToVisageTab(ITEMS.register("shadow_dio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new ShadowDIOVisage(null))));
    public static final RegistryObject<Item> ENYA_MASK = addToVisageTab(ITEMS.register("enya_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new EnyaVisage(null))));
    public static final RegistryObject<Item> ENYA_OVA_MASK = ITEMS.register("enya_ova_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new EnyaOVAVisage(null)));
    public static final RegistryObject<Item> AVDOL_MASK = addToVisageTab(ITEMS.register("avdol_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AvdolVisage(null))));
    public static final RegistryObject<Item> KAKYOIN_MASK = addToVisageTab(ITEMS.register("kakyoin_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new KakyoinVisage(null))));
    public static final RegistryObject<Item> POLNAREFF_MASK = addToVisageTab(ITEMS.register("polnareff_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new PolnareffVisage(null))));
//    public static final RegistryObject<Item> TONIO_MASK = addToVisageTab(ITEMS.register("tonio_mask",
//            () -> new MaskItem(new Item.Properties().stacksTo(1), new TonioVisage(null))));
    public static final RegistryObject<Item> KHAN_MASK = addToVisageTab(ITEMS.register("khan_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new KhanVisage(null))));
    public static final RegistryObject<Item> BLACK_POLNAREFF_MASK = addToVisageTab(ITEMS.register("black_polnareff_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new BlackPolnareffVisage(null))));
    public static final RegistryObject<Item> SPEEDWAGON_FOUNDATION_MASK = addToVisageTab(ITEMS.register("speedwagon_foundation_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new SpeedwagonFoundationVisage(null))));
    public static final RegistryObject<Item> KIRA_PART_FOUR_MASK = addToVisageTab(ITEMS.register(
            "kira_part_four_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new KiraPartFourVisage(null))));
    public static final RegistryObject<Item> KOSAKU_MASK = addToVisageTab(ITEMS.register(
            "kosaku_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new KosakuVisage(null))));
    public static final RegistryObject<Item> KIRASAKU_MASK = addToVisageTab(ITEMS.register(
            "kirasaku_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new KirasakuVisage(null))));
    public static final RegistryObject<Item> HAYATO_KAWAJIRI_MASK = addToVisageTab(ITEMS.register(
            "hayato_kawajiri_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new HayatoVisage(null))));
    public static final RegistryObject<Item> GIORNO_MASK = addToVisageTab(ITEMS.register("giorno_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new GiornoVisage(null))));
    public static final RegistryObject<Item> GIORNO_BOSS_MASK = addToVisageTab(ITEMS.register("giorno_boss_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new GiornoBossVisage(null))));
    public static final RegistryObject<Item> POLPO_MASK = addToVisageTab(ITEMS.register("polpo_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new PolpoVisage(null))));
    public static final RegistryObject<Item> NARANCIA_GHIRGA_MASK = addToVisageTab(ITEMS.register("narancia_ghirga_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new NaranciaVisage(null))));
    public static final RegistryObject<Item> MISTA_MASK = addToVisageTab(ITEMS.register("mista_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new MistaVisage(null))));
    public static final RegistryObject<Item> ABBACCHIO_MASK = addToVisageTab(ITEMS.register("abbacchio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AbbacchioVisage(null))));
    public static final RegistryObject<Item> FUGO_MASK = addToVisageTab(ITEMS.register("pannacotta_fugo_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new FugoVisage(null))));
    public static final RegistryObject<Item> FUGO_FEEDBACK_MASK = addToVisageTab(ITEMS.register("pannacotta_fugo_feedback_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new FugoFeedbackVisage(null))));
    public static final RegistryObject<Item> GHIACCIO_MASK = addToVisageTab(ITEMS.register("ghiaccio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new GhiaccioVisage(null))));
    public static final RegistryObject<Item> CIOCCOLATA_MASK = addToVisageTab(ITEMS.register("cioccolata_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new CioccolataVisage(null))));
    public static final RegistryObject<Item> BOSS_MASK = addToVisageTab(ITEMS.register("boss_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new BossVisage(null))));
    public static final RegistryObject<Item> DIAVOLO_MASK = addToVisageTab(ITEMS.register("diavolo_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DiavoloVisage(null))));
    public static final RegistryObject<Item> DOPPIO_MASK = addToVisageTab(ITEMS.register("doppio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DoppioVisage(null))));
    public static final RegistryObject<Item> JOHNGALLIA_MASK = addToVisageTab(ITEMS.register("johngallia_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JohngalliaVisage(null))));
    public static final RegistryObject<Item> JOHNNY_MASK = addToVisageTab(ITEMS.register("johnny_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JohnnyVisage(null))));
    public static final RegistryObject<Item> GYRO_MASK = addToVisageTab(ITEMS.register("gyro_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new GyroVisage(null))));
    public static final RegistryObject<Item> LUCY_MASK = addToVisageTab(ITEMS.register("lucy_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new LucyVisage(null))));
    public static final RegistryObject<Item> STEVEN_MASK = addToVisageTab(ITEMS.register("steven_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new StevenVisage(null))));
    public static final RegistryObject<Item> DIEGO_MASK = addToVisageTab(ITEMS.register("diego_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DiegoVisage(null))));
    public static final RegistryObject<Item> DIEGO_2_MASK = addToVisageTab(ITEMS.register("diego_2_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new Diego2Visage(null))));
    public static final RegistryObject<Item> SANDMAN_MASK = addToVisageTab(ITEMS.register("sandman_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new SandmanVisage(null))));
    public static final RegistryObject<Item> POCOLOCO_MASK = addToVisageTab(ITEMS.register("pocoloco_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new PocolocoVisage(null))));
    public static final RegistryObject<Item> OYECOMOVA_MASK = addToVisageTab(ITEMS.register("oyecomova_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new OyecomovaVisage(null))));
    public static final RegistryObject<Item> TIM_MASK = addToVisageTab(ITEMS.register("tim_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new TimVisage(null))));
    public static final RegistryObject<Item> MAGENTA_MAGENTA_MASK = addToVisageTab(ITEMS.register("magenta_magenta_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new MagentaMagentaVisage(null))));
    public static final RegistryObject<Item> SHERIFF_MASK = addToVisageTab(ITEMS.register("sheriff_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new SheriffVisage(null))));
    public static final RegistryObject<Item> RINGO_MASK = addToVisageTab(ITEMS.register("ringo_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new RingoVisage(null))));
    public static final RegistryObject<Item> DOT_HAN_MASK = addToVisageTab(ITEMS.register("dot_han_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DotHanVisage(null))));
    public static final RegistryObject<Item> AVDUL_MASK = addToVisageTab(ITEMS.register("avdul_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AvdulVisage(null))));
    public static final RegistryObject<Item> DAIYA_MASK = addToVisageTab(ITEMS.register("daiya_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new DaiyaVisage(null))));
    public static final RegistryObject<Item> DAIYA_2_MASK = addToVisageTab(ITEMS.register("daiya_2_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new Daiya2Visage(null))));
    public static final RegistryObject<Item> HATO_MASK = addToVisageTab(ITEMS.register("hato_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new HatoVisage(null))));
    public static final RegistryObject<Item> NORISUKE_MASK = addToVisageTab(ITEMS.register("norisuke_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new NorisukeVisage(null))));
    public static final RegistryObject<Item> LAEM_MASK = addToVisageTab(ITEMS.register("laem_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new LaemVisage(null))));
    public static final RegistryObject<Item> JOSUKE_PART_EIGHT_MASK = addToVisageTab(ITEMS.register("josuke_part_eight_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new JosukePartEightVisage(null))));
    public static final RegistryObject<Item> YASUHO_HIROSE_MASK = addToVisageTab(ITEMS.register("yasuho_hirose_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new YasuhoHiroseVisage(null))));
    public static final RegistryObject<Item> KIRA_PART_EIGHT_MASK = addToVisageTab(ITEMS.register(
            "kira_part_eight_mask", () -> new MaskItem(new Item.Properties().stacksTo(1), new KiraPartEightVisage(null))));
    public static final RegistryObject<Item> AYA_MASK = addToVisageTab(ITEMS.register("aya_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AyaVisage(null))));
    public static final RegistryObject<Item> ANASUI_MASK = addToVisageTab(ITEMS.register("anasui_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AnasuiVisage(null))));
    public static final RegistryObject<Item> FEM_ANASUI_MASK = addToVisageTab(ITEMS.register("fem_anasui_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new FemAnasuiVisage(null))));
    public static final RegistryObject<Item> ANAKISS_MASK = addToVisageTab(ITEMS.register("anakiss_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AnakissVisage(null))));
    public static final RegistryObject<Item> BLACKMORE_MASK = addToVisageTab(ITEMS.register("blackmore_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new BlackmoreVisage(null))));
    public static final RegistryObject<Item> GUCCIO_MASK = addToVisageTab(ITEMS.register("guccio_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new GuccioVisage(null))));
    public static final RegistryObject<Item> VALENTINE_MASK = addToVisageTab(ITEMS.register("valentine_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new ValentineVisage(null))));
    public static final RegistryObject<Item> SHIZUKA_MASK = addToVisageTab(ITEMS.register("shizuka_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new ShizukaVisage(null))));
    public static final RegistryObject<Item> CHAKA_MASK = addToVisageTab(ITEMS.register("chaka_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new ChakaVisage(null))));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_1 = ITEMS.register("aesthetician_mask_1",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage1(null)));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_2 = ITEMS.register("aesthetician_mask_2",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage2(null)));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_3 = ITEMS.register("aesthetician_mask_3",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage3(null)));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_4 = ITEMS.register("aesthetician_mask_4",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage4(null)));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_5 = ITEMS.register("aesthetician_mask_5",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisage5(null)));
    public static final RegistryObject<Item> AESTHETICIAN_MASK_ZOMBIE = ITEMS.register("aesthetician_mask_zombie",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new AestheticianVisageZombie(null)));
    public static final RegistryObject<Item> RAT_MASK = addToVisageTab(ITEMS.register("rat_mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1), new NonCharacterVisage(null))));
   /* public static final RegistryObject<Item> INTERDIMENSIONAL_KEY = ITEMS.register("interdimensional_key",
            () -> new InterdimensionalKeyItem(new Item.Properties().stacksTo(1))); */

    public static final RegistryObject<Item> CAT_REMAINS = addToTab(ITEMS.register("cat_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> POLAR_BEAR_REMAINS = addToTab(ITEMS.register("polar_bear_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> MOOSHROOM_REMAINS = addToTab(ITEMS.register("mooshroom_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> GOAT_REMAINS = addToTab(ITEMS.register("goat_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> LLAMA_REMAINS = addToTab(ITEMS.register("llama_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> SILVERFISH_REMAINS = addToTab(ITEMS.register("silverfish_remains",
            () -> new HeadRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> OCELOT_REMAINS = addToTab(ITEMS.register("ocelot_remains",
            () -> new BodyRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> PARROT_REMAINS = addToTab(ITEMS.register("parrot_remains",
            () -> new BodyRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> CHICKEN_REMAINS = addToTab(ITEMS.register("chicken_remains",
            () -> new BodyRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> DOG_REMAINS = addToTab(ITEMS.register("dog_remains",
            () -> new BodyRemainsItem(new Item.Properties().stacksTo(64))));
    public static final RegistryObject<Item> AXOLOTL_REMAINS = addToTab(ITEMS.register("axolotl_remains",
            () -> new BodyRemainsItem(new Item.Properties().stacksTo(64))));

    public static final RegistryObject<Item> MEMORY_PAWN = addToTab(ITEMS.register("memory_pawn",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(), new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_ROOK = addToTab(ITEMS.register("memory_rook",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_KNIGHT = addToTab(ITEMS.register("memory_knight",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_BISHOP = addToTab(ITEMS.register("memory_bishop",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_QUEEN = addToTab(ITEMS.register("memory_queen",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_KING = addToTab(ITEMS.register("memory_king",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_PAWN_WHITE = addToTab(ITEMS.register("memory_pawn_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_ROOK_WHITE = addToTab(ITEMS.register("memory_rook_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_KNIGHT_WHITE = addToTab(ITEMS.register("memory_knight_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_BISHOP_WHITE = addToTab(ITEMS.register("memory_bishop_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_QUEEN_WHITE = addToTab(ITEMS.register("memory_queen_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> MEMORY_KING_WHITE = addToTab(ITEMS.register("memory_king_white",
            () -> new MemoryChessPieceItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));
    public static final RegistryObject<Item> EXP_BISHOP = addToTab(ITEMS.register("exp_bishop",
            () -> new ExperienceBishopItem(ForgeBlocks.CHESS_PIECE.get(),new Item.Properties())));

    public static final RegistryObject<Item> ZOMBIE_HORSE_THREAD = addToWIPTab(ITEMS.register("zombie_horse_thread",
            () -> new ZombieHorseThreadItem(new Item.Properties().stacksTo(1).durability(16))));
    public static final RegistryObject<Item> ZOMBIE_HORSE_MURAL = addToWIPTab(ITEMS.register("zombie_horse_mural_item",
            () -> new ZombieHorseMuralItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> PAINTING_ZOMBIE_HORSE = addToWIPTab(ITEMS.register("zombie_horse_painting_item",
            () -> new ZombieHorsePaintingItem(new Item.Properties().stacksTo(1))));

    public static final RegistryObject<Item> STEEL_BALL = addToWIPTab(ITEMS.register("steel_ball",
            () -> new SteelBallItem(new Item.Properties().stacksTo(1))));
    public static final RegistryObject<Item> WRECKING_BALL = addToWIPTab(ITEMS.register("wrecking_ball",
            () -> new WreckingBallItem(new Item.Properties().stacksTo(1))));

    public static final RegistryObject<Item> RIGHT_EYE = addToWIPTab(ITEMS.register("right_eye",
            () -> new RightEyeCorpsePart(new Item.Properties().stacksTo(1))));

    public static final RegistryObject<BlockItem> GAMBLING_TABLE_ITEM = addToWIPTab(ITEMS.register("gambling_table",
            () -> new BlockItem(ForgeBlocks.GAMBLING_TABLE.get(), new Item.Properties())));


    public static void assignStupidForge(){
        DispenserBlock.registerBehavior(ForgeItems.KNIFE.get(), DispenserRegistry.KNIFE);

        DispenserBlock.registerBehavior(ForgeItems.KNIFE_BUNDLE.get(), DispenserRegistry.KNIFE_BUNDLE);

        DispenserBlock.registerBehavior(ForgeItems.MATCH.get(), DispenserRegistry.MATCH);

        DispenserBlock.registerBehavior(ForgeItems.MATCH_BUNDLE.get(), DispenserRegistry.MATCH_BUNDLE);

        DispenserBlock.registerBehavior(ForgeItems.GASOLINE_BUCKET.get(),DispenserRegistry.GASOLINE_BUCKET);

        DispenserBlock.registerBehavior(ForgeItems.GASOLINE_CAN.get(),DispenserRegistry.GASOLINE_CAN);

        DispenserBlock.registerBehavior(ForgeItems.HARPOON.get(), DispenserRegistry.HARPOON);

        DispenserBlock.registerBehavior(ForgeItems.STAND_ARROW.get(), DispenserRegistry.STAND_ARROW);

        DispenserBlock.registerBehavior(ForgeItems.STAND_BEETLE_ARROW.get(), DispenserRegistry.STAND_ARROW);

        DispenserBlock.registerBehavior(ForgeItems.WORTHY_ARROW.get(), DispenserRegistry.STAND_ARROW);
    }
}
