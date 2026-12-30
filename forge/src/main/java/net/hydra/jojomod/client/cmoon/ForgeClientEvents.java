package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.Roundabout;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Roundabout.MOD_ID, value = Dist.CLIENT)
public final class ForgeClientEvents {
    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            LeapView.tick();
            PilotDashFeedback.tick();
            return;
        }
        ClientEvents.clientTick();
        BarrageVoiceFeedback.tick();
        FieldFeedback.tick();
        FieldPreparationFeedback.tick();
        LeapFeedback.tick();
        PlayerLaunchView.tick();
        FieldBoundary.tick();
    }

    @SubscribeEvent
    public static void render(TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END) BarrageHitFeedback.frame();
    }

    @SubscribeEvent
    public static void input(MovementInputUpdateEvent e) {
        ClientEvents.movement(e.getEntity(), e.getInput());
    }

    @SubscribeEvent(priority = net.minecraftforge.eventbus.api.EventPriority.LOWEST)
    public static void pre(RenderLivingEvent.Pre<?, ?> e) {
        e.getPoseStack().pushPose();
        ClientEvents.beforeLiving(e.getEntity(), e.getPoseStack(), e.getPartialTick());
    }

    @SubscribeEvent
    public static void post(RenderLivingEvent.Post<?, ?> e) {
        e.getPoseStack().popPose();
    }

    @SubscribeEvent
    public static void key(InputEvent.Key e) {
        Skill3KeyEvents.key(e.getKey(), e.getScanCode(), e.getAction());
    }

    @SubscribeEvent
    public static void mouse(InputEvent.MouseButton.Post e) {
        Skill3KeyEvents.mouse(e.getButton(), e.getAction());
    }

    @SubscribeEvent
    public static void level(RenderLevelStageEvent e) {
        if (e.getStage() == RenderLevelStageEvent.Stage.AFTER_PARTICLES)
            FieldBoundary.capture(e.getPoseStack().last().pose(), e.getProjectionMatrix());
        else if (e.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL)
            FieldBoundary.render(e.getCamera(), e.getPartialTick(), e.getProjectionMatrix());
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut e) {
        BarrageHitFeedback.clear();
    }
}
