package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.networking.cmoon.VisualCue;
import net.hydra.jojomod.networking.cmoon.VisualTimeline;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;

public final class ClientVisuals {
    private static final VisualTimeline TIMELINE = new VisualTimeline();
    private static Object level;

    private static void check() {
        Object current = Minecraft.getInstance().level;
        if (current != level) {
            TIMELINE.clear();
            level = current;
        }
    }

    public static void accept(VisualCue cue) {
        check();
        var mc = Minecraft.getInstance();
        if (mc.level == null) return;
        if (cue.kind() == VisualCue.REPULSION && cue.strength() == VisualCue.FIELD_BURST_STRENGTH) {
            GravityBoundary.burst(cue);
            return;
        }
        if (mc.player != null && mc.player.getUUID().equals(cue.target())) {
            if (cue.kind() == VisualCue.DAZE && cue.strength() == 1)
                ((StandUser) mc.player).rdbt$SetCrawlTicks(cue.duration());
            else if (cue.kind() == VisualCue.CLEAR_BASE + VisualCue.DAZE) {
                var daze = TIMELINE.get(cue.target(), VisualCue.DAZE, mc.level.getGameTime());
                if (daze != null && daze.cue().strength() == 1) ((StandUser) mc.player).rdbt$SetCrawlTicks(0);
            }
        }
        TIMELINE.accept(cue, mc.level.getGameTime());
    }

    public static VisualTimeline.Active get(LivingEntity e, int kind) {
        check();
        return TIMELINE.get(e.getUUID(), kind, e.level().getGameTime());
    }
}
