package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.access.ICamera;
import net.hydra.jojomod.client.WhitesnakeControlClient;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public final class TimeStopView {
    private static final FrozenLook LOOK = new FrozenLook();
    private static Entity focus;

    private TimeStopView() {}

    public static boolean hasStand() {
        var player = Minecraft.getInstance().player;
        if (player == null) return false;
        var disc = ((StandUser) player).roundabout$getStandDisc();
        return disc.is(ModItems.STAND_DISC_C_MOON) || disc.is(ModItems.MAX_STAND_DISC_C_MOON);
    }

    public static boolean refresh() {
        var mc = Minecraft.getInstance();
        var player = mc.player;
        if (!hasStand() || player == null || !player.isAlive()
                || !((TimeStop) player.level()).CanTimeStopEntity(player)) {
                    focus = null;
                    return false;
                }
        var powers = ((StandUser) player).roundabout$getStandPowers();
        Entity next = powers.isPiloting() ? powers.getPilotingStand() : player;
        if (next == null || next.isRemoved() || next.level() != player.level()) {
            focus = null;
            return false;
        }
        if (next != focus) {
            focus = next;
            boolean pilot = powers.isPiloting() && WhitesnakeControlClient.hasCameraLook();
            LOOK.begin(pilot ? WhitesnakeControlClient.getCameraYaw() : next.getViewYRot(mc.getFrameTime()),
                    pilot ? WhitesnakeControlClient.getCameraPitch() : next.getViewXRot(mc.getFrameTime()));
        }
        return true;
    }

    public static boolean turn(Entity entity, double dx, double dy) {
        if (!refresh() || (entity != Minecraft.getInstance().player && entity != focus)) return false;

        LOOK.turn(dx, dy);
        return true;
    }

    public static boolean frozenTarget(Entity entity) {
        return refresh() && (entity == Minecraft.getInstance().player || entity == focus);
    }

    public static Entity cameraEntity(Camera camera) {
        Entity pilot = ((ICamera) camera).roundabout$getPovSwitch();
        return pilot != null ? pilot : camera.getEntity();
    }

    public static float yaw(Entity entity, float original) {
        return refresh() && entity == focus ? LOOK.yaw(front()) : original;
    }

    public static float pitch(Entity entity, float original) {
        return refresh() && entity == focus ? LOOK.pitch(front()) : original;
    }

    private static boolean front() {
        return Minecraft.getInstance().options.getCameraType() == CameraType.THIRD_PERSON_FRONT;
    }
}
