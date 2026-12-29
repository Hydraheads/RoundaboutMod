package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.Roundabout;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = Roundabout.MOD_ID,
        bus = net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus.MOD,
        value = net.minecraftforge.api.distmarker.Dist.CLIENT)
public final class ForgeShaders {
    @SubscribeEvent
    public static void shaders(RegisterShadersEvent e) {
        SpaceRefraction.shaders((id, format, loaded) -> e.registerShader(new ShaderInstance(
                e.getResourceProvider(), id, format), loaded));
    }
}
