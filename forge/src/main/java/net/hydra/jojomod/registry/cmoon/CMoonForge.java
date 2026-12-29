package net.hydra.jojomod.registry.cmoon;

import net.hydra.jojomod.event.cmoon.ForgeHeldItemEvents;
import net.hydra.jojomod.event.cmoon.ForgeWorldEvents;

import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.registry.ForgeItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class CMoonForge {
    public CMoonForge() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(net.hydra.jojomod.registry.ForgeEntities.C_MOON.get(),
                StandEntity.createStandAttributes().build()));
        MinecraftForge.EVENT_BUS.register(new ForgeWorldEvents());
        MinecraftForge.EVENT_BUS.register(new ForgeHeldItemEvents());
    }
}
