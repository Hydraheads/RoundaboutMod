package net.hydra.jojomod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.gui.GamblingTableScreen;
import net.hydra.jojomod.client.gui.LyinEyesInventoryScreen;
import net.hydra.jojomod.client.gui.SpinSteelBallMakerScreen;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsS2CPacketReceivers;
import net.hydra.jojomod.item.FancyLighterItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StrayCatItem;
import net.hydra.jojomod.item.WreckingBallItem;
import net.hydra.jojomod.particles.FabricParticlesClient;
import net.hydra.jojomod.registry.FabricEntityClient;
import net.hydra.jojomod.registry.FabricBlocks;
import net.hydra.jojomod.registry.FabricItems;
import net.hydra.jojomod.registry.FabricKeyInputs;
import net.hydra.jojomod.registry.FabricMenus;
import net.hydra.jojomod.client.gui.diverdown.custom_workbench_texture.*;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.level.FoliageColor;

public class RoundaboutFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MainUtil.setClient();
        new net.hydra.jojomod.client.cmoon.CMoonFabricClient().onInitializeClient();
        FabricKeyInputs.register();
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), ModBlocks.GASOLINE_SPLATTER,
                ModBlocks.BARBED_WIRE, ModBlocks.WIRE_TRAP, ModBlocks.BARBED_WIRE_BUNDLE,
                ModBlocks.LOCACACA_BLOCK, ModBlocks.NEW_LOCACACA_BLOCK, ModBlocks.LOCACACA_CACTUS,
                ModBlocks.GODDESS_STATUE_BLOCK,
                ModBlocks.MAGICIANS_STATUE_BLOCK,
                ModBlocks.METEORITE_OBELISK_BLOCK,
                ModBlocks.ORANGE_FIRE,
                ModBlocks.BLUE_FIRE,
                ModBlocks.PURPLE_FIRE,
                ModBlocks.GREEN_FIRE,
                ModBlocks.DREAD_FIRE,
                ModBlocks.CREAM_FIRE,
                ModBlocks.BLOOD_SPLATTER,
                ModBlocks.VIRUS_SPIT_SPLATTER,
                ModBlocks.ACID_PUDDLE,
                ModBlocks.STREET_SIGN_DIO,
                ModBlocks.STREET_SIGN_RIGHT,
                ModBlocks.STREET_SIGN_STOP,
                ModBlocks.STREET_SIGN_YIELD,
                ModBlocks.STREET_SIGN_DANGER,
                ModBlocks.WALL_STREET_SIGN_DIO,
                ModBlocks.WALL_STREET_SIGN_RIGHT,
                ModBlocks.WALL_STREET_SIGN_STOP,
                ModBlocks.WALL_STREET_SIGN_YIELD,
                ModBlocks.WALL_STREET_SIGN_DANGER,
                ModBlocks.BLUE_BLOOD_SPLATTER,
                ModBlocks.ENDER_BLOOD_SPLATTER,
                ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK,
                ModBlocks.BLOODY_STONE_MASK_BLOCK,
                ModBlocks.COFFIN_BLOCK,
                ModBlocks.HAND_BLOCK,
                //ModBlocks.CHESSBOARD_BLOCK,
                ModBlocks.CULTIVATED_CHERRY_SAPLING,
                ModBlocks.CULTIVATED_OAK_SAPLING,
                ModBlocks.CULTIVATED_LOCACACA,
                ModBlocks.CULTIVATED_JUNGLE_SAPLING,
                ModBlocks.FOG_TRAP,
                ModBlocks.POISON_TRAIL_MUSHROOM,
                ModBlocks.GLASS_DOOR,
                ModBlocks.ICE_SPIKE,
                ModBlocks.CLIMBING_WIRE,
                ModBlocks.WOOD_BRIDGE,
                ModBlocks.CHAMOMILE,
                ModBlocks.MINT,
                ModBlocks.MELON_PARFAIT,
                ModBlocks.GINKGO_SAPLING,
                ModBlocks.FANCY_GINKGO_DOOR,
                ModBlocks.AUTUMN_LEAVES,
                ModBlocks.GINKGO_FALLEN_LEAVES,
                ModBlocks.SLIME_PUDDLE_BLOCK,
                ModBlocks.MAGMA_PUDDLE_BLOCK,
                ModBlocks.GE_BUSH,
                ModBlocks.GE_VINE);
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(), ModBlocks.WHITE_ALBUM_ICE_BLOCK,
                ModBlocks.COLD_AIR,ModBlocks.D4C_PORTAL, ModBlocks.FREEZING_AIR, ModBlocks.STICKY_ICE,
                ModBlocks.WHITE_ALBUM_ICE_SLAB, ModBlocks.HALLUCINATORY_ACID,ModBlocks.OZON_BABY,
                ModBlocks.HALLUCINATORY_ACID_WALL,ModBlocks.DEFAULT_PLUSH); //truppo add them here to make them translucent
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(), ModBlocks.CURSED_SAPLING);
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), ModBlocks.WALL_LANTERN, ModBlocks.GREEN_BABY_SAPLING,
                ModBlocks.SMALL_GREEN_BABY_SAPLING, ModBlocks.MEDIUM_GREEN_BABY_SAPLING,
                FabricBlocks.TALL_GREEN_BABY_SAPLING,
                FabricBlocks.POTTED_SMALL_GREEN_BABY_SAPLING,
                FabricBlocks.POTTED_MEDIUM_GREEN_BABY_SAPLING,
                FabricBlocks.POTTED_GREEN_BABY_SAPLING);
        FabricParticlesClient.registerClientParticles();
        FabricEntityClient.register();
        net.hydra.jojomod.networking.FabricJJFClientPackets.register();
        //diver down custom workbench menus registry
        MenuScreens.register(FabricMenus.DIVER_DOWN_CRAFTING, DiverDownCraftingScreen::new);
        MenuScreens.register(FabricMenus.DIVER_DOWN_ANVIL, DiverDownAnvilScreen::new);
        MenuScreens.register(FabricMenus.DIVER_DOWN_SMITHING, DiverDownSmithingScreen::new);
        MenuScreens.register(FabricMenus.DIVER_DOWN_STONECUTTER, DiverDownStonecutterScreen::new);
        MenuScreens.register(FabricMenus.DIVER_DOWN_LOOM, DiverDownLoomScreen::new);
        //DD menus end
        MenuScreens.register(FabricMenus.DIVINATION_TABLE, DivinationTableScreen::new);
        MenuScreens.register(FabricMenus.GAMBLING_TABLE, GamblingTableScreen::new);
        MenuScreens.register(FabricMenus.LYIN_EYES_INVENTORY, LyinEyesInventoryScreen::new);
        MenuScreens.register(FabricMenus.STEEL_BALL_MAKER, SpinSteelBallMakerScreen::new);
        registerWhitesnakeClient();
        ClientPlayConnectionEvents.JOIN.register((clientPlayNetworkHandler, packetSender, minecraftClient) -> ClientNetworking.sendHandshake());
        ItemProperties.register(FabricItems.HARPOON, new ResourceLocation(Roundabout.MOD_ID,"throwing"), (itemStack, clientLevel, livingEntity, i) -> livingEntity != null && livingEntity.isUsingItem() && livingEntity.getUseItem() == itemStack ? 1.0f : 0.0f);
        ItemProperties.register(FabricItems.STRAY_CAT_MANGA, new ResourceLocation(Roundabout.MOD_ID,"anim"), (itemStack, clientLevel, livingEntity, i) ->  !itemStack.isEmpty() ? ((StrayCatItem)(itemStack.getItem())).getCurrentPredicateValue(clientLevel, itemStack, livingEntity) : 0.0f);
        ItemProperties.register(FabricItems.STRAY_CAT_ANIME, new ResourceLocation(Roundabout.MOD_ID,"anim"), (itemStack, clientLevel, livingEntity, i) ->  !itemStack.isEmpty() ? ((StrayCatItem)(itemStack.getItem())).getCurrentPredicateValue(clientLevel, itemStack, livingEntity) : 0.0f);
        ItemProperties.register(FabricItems.FANCY_LIGHTER, new ResourceLocation(Roundabout.MOD_ID,"islit"), (itemStack, clientLevel, livingEntity, i) ->  !itemStack.isEmpty() ? ((FancyLighterItem)(itemStack.getItem())).getCurrentPredicateValue(clientLevel, itemStack) : 0.0f);

        BuiltinItemRendererRegistry.INSTANCE.register(ModBlocks.HAND_BLOCK, DynamicItemRendering.INSTANCE);
        BuiltinItemRendererRegistry.INSTANCE.register(ModBlocks.COFFIN_BLOCK, DynamicItemRendering.INSTANCE);

        ClientClass.init();
        DynamicDimensionsS2CPacketReceivers.registerReceivers();
    }

    private static void registerWhitesnakeClient() {
        ModelLoadingPlugin.register(context -> context.modifyModelAfterBake().register((model, modelContext) -> {
            ResourceLocation id = modelContext.id();
            if (model != null && id.getNamespace().equals(Roundabout.MOD_ID)
                    && id.getPath().startsWith("hallucinatory_acid")) {
                return new HallucinationAcidBakedModel(model);
            }
            return model;
        }));
        ColorProviderRegistry.BLOCK.register(
                (state, level, pos, tintIndex) -> HallucinatoryAcidColors.blockColor(state, tintIndex),
                ModBlocks.HALLUCINATORY_ACID, ModBlocks.HALLUCINATORY_ACID_WALL);
        ColorProviderRegistry.BLOCK.register((state, level, pos, tintIndex) -> {
            if (level != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(level, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.GE_VINE);
        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> tintIndex == 0 ? ((DyeableLeatherItem) stack.getItem()).getColor(stack) : -1,
                ModItems.STEEL_BALL);
        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> {
                    if (stack.getItem() instanceof WreckingBallItem wb) {
                        if (tintIndex == 0) return wb.getColor(stack);
                        if (tintIndex == 1) return wb.getSatelliteColor(stack);
                    }
                    return -1;
                },
                ModItems.WRECKING_BALL);
        ColorProviderRegistry.BLOCK.register(WoodBridgeColorHelper::getBlockColor, ModBlocks.WOOD_BRIDGE);
    }
}
