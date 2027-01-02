package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.client.WhitesnakeControlClient;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.util.gravity.cmoon.PilotGravity;
import net.hydra.jojomod.util.gravity.cmoon.PilotGravitySync;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;

public final class PilotGravityView {
    private static CMoonEntity previous;
    private static Direction gravity = Direction.DOWN;

    private PilotGravityView() {}

    public static void accept(PilotGravitySync state) {
        var mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || !(mc.level.getEntity(state.stand()) instanceof CMoonEntity stand)
                || stand.getUser() != mc.player || !stand.isControlModeActive()) return;
        Direction old = GravityAPI.getGravityDirection(stand);
        ((IGravityEntity) stand).roundabout$setGravityDirection(state.direction());
        ((IGravityEntity) stand).roundabout$applyGravityChange();
        stand.setPos(state.position());
        stand.setDeltaMovement(state.velocity());
        if (old != state.direction()) stand.setOnGround(false);
        PilotGravity.updateGroundContact(stand);
        stand.pilotSlowTicks(state.slowTicks());
        stand.resetFallDistance();
        Direction view = previous == stand ? gravity : old;
        if (view != state.direction())
            WhitesnakeControlClient.rotateLookForGravityChange(stand, view, state.direction());
        previous = stand;
        gravity = state.direction();
    }

    public static void tick() {
        var player = Minecraft.getInstance().player;
        if (player == null || !(((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon powers)
                || !powers.isPiloting() || !(((StandUser) player).roundabout$getStand() instanceof CMoonEntity stand)
                || !stand.isControlModeActive()) {
                    previous = null;
                    gravity = Direction.DOWN;
                    return;
                }
        if (previous != stand) {
            previous = stand;
            gravity = Direction.DOWN;
        }
        Direction next = GravityAPI.getGravityDirection(stand);
        if (next != gravity) {
            WhitesnakeControlClient.rotateLookForGravityChange(stand, gravity, next);
            gravity = next;
        }
    }
}
