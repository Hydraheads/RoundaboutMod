package net.hydra.jojomod;

import net.hydra.jojomod.Utils.commands.ForgeCommandRegistry;
import net.hydra.jojomod.biome_modifiers.BiomeCodec;
import net.hydra.jojomod.client.ClientClass;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsCommands;
import net.hydra.jojomod.dynamic_dimensions.impl.DynamicDimensionsS2CPacketReceivers;
import net.hydra.jojomod.networking.ForgeNetworkHandler;
import net.hydra.jojomod.networking.ForgeJJFNetwork;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.registry.*;
import net.hydra.jojomod.util.compat.MODS;
import net.hydra.jojomod.util.compat.ModsAccess;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.worldgen.AutumnLeavesDecorator;
import net.hydra.jojomod.worldgen.ModTreeDecorators;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import static net.hydra.jojomod.registry.ForgeBlocks.registerDynamicFogBlocks;

@Mod(Roundabout.MOD_ID)
public class RoundaboutModForge {

    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATORS =
            DeferredRegister.create(
                    Registries.TREE_DECORATOR_TYPE,
                    Roundabout.MOD_ID
            );

    public static final RegistryObject<TreeDecoratorType<AutumnLeavesDecorator>>
            AUTUMN_LEAVES = TREE_DECORATORS.register(
            "autumn_leaves",
            () -> {
                ModTreeDecorators.AUTUMN_LEAVES =
                        new TreeDecoratorType<>(AutumnLeavesDecorator.CODEC);

                return ModTreeDecorators.AUTUMN_LEAVES;
            }
    );

    public RoundaboutModForge() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        new net.hydra.jojomod.registry.cmoon.CMoonForge();

        ConfigManager.loadConfigs(FMLPaths.CONFIGDIR.get().resolve(Roundabout.MOD_ID + ".json"),
                //FMLPaths.CONFIGDIR.get().resolve(Roundabout.MOD_ID + "-server.json"),
                FMLPaths.CONFIGDIR.get().resolve(Roundabout.MOD_ID + "-advanced.json"),
                FMLPaths.CONFIGDIR.get().resolve(Roundabout.MOD_ID + "-clientOnly.json"));
        //ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ForgeCommonConfig.SPEC, "roundabout-client.toml");
        //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ForgeCommonConfig.SPEC, "roundabout-common.toml");

        /**
        BlockBlacklist.load(
                FMLPaths.CONFIGDIR.get(),
                "roundabout-block_blacklist"
        );
         **/

        ForgeEffects.POTION_EFFECTS.register(bus);
        ForgeEntities.ENTITY_TYPES.register(bus);
        ForgeSounds.SOUNDS.register(bus);
        ForgeBlocks.BLOCKS.register(bus);
        ForgeBlocks.BLOCK_ENTITIES.register(bus);
        ForgeItems.ITEMS.register(bus);

        ForgeItems.POTIONS.register(bus);
        ForgeCreativeTab.TABS.register(bus);
        ForgeParticles.PARTICLES.register(bus);
        ForgeMenus.MENUS.register(bus);
        ForgeGamerules.registerGamerules();

        //
        BiomeCodec.BIOME_MODIFIER_SERIALIZERS.register(bus);
        ForgeLootModifiers.LOOT_MODIFIERS.register(bus);
        TREE_DECORATORS.register(bus);

        bus.addListener(this::clientSetup);
        bus.addListener(this::commonSetup);
        bus.addListener(this::loadComplete);
        MinecraftForge.EVENT_BUS.addListener(this::entityLifeCycle);

        ModsAccess.setModListAcessor(new ModListForge());

        Roundabout.LOGGER.info("Hello Forge world!");
        Roundabout.init(true);

        //ForgeItems.assignStupidForge();
        MinecraftForge.EVENT_BUS.addListener(this::registerCommands);
        Services.PLATFORM.registerAddedEvent((key, level) -> level.getServer().markWorldsDirty());
        Services.PLATFORM.registerRemovedEvent((key, level) -> level.getServer().markWorldsDirty());
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, DynamicDimensionsConfigImpl.SPEC);

        if (FMLEnvironment.dist.isClient()) {
            DynamicDimensionsS2CPacketReceivers.registerReceivers();
        }
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        ClientClass.init();
    }

    private void loadComplete(final FMLLoadCompleteEvent event) {
        MinecraftForge.EVENT_BUS.register(new ForgeCommandRegistry());
    }

    private void commonSetup(final FMLCommonSetupEvent event){
        event.enqueueWork(() -> {
            ForgeNetworkHandler.register();
            ForgeJJFNetwork.register();
            net.hydra.jojomod.registry.ForgeBlocks.registerSaplingPots();
            ForgeMenus.initialize();
        });
    }

    @Mod.EventBusSubscriber(modid = Roundabout.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLCommonSetupEvent event) {
            ForgeItemProperties.addCustomItemProperties();
        }
    }

    public void entityLifeCycle(ServerStartedEvent event) {
        RoundaboutModForgeServer.entityLifeCycle(event);
    }


    private void registerCommands(@NotNull RegisterCommandsEvent event) {
        DynamicDimensionsCommands.register(event.getDispatcher(), event.getBuildContext(), event.getCommandSelection());
    }
}
