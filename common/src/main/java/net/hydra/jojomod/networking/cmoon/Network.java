package net.hydra.jojomod.networking.cmoon;

import net.hydra.jojomod.client.cmoon.ClientPackets;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.message.api.ModMessageEvents;
import net.zetalasis.networking.message.impl.IMessageEvent;

public final class Network {
    private static final String ACTION = "cmoon_action";
    public static final String LEAP = "cmoon_leap";
    public static final String PLAYER_LAUNCH = "cmoon_player_launch";
    public static final String PILOT_GRAVITY = "cmoon_pilot_gravity";
    public static final String VISUAL = "cmoon_visual";
    public static final String PILOT_DASH = "cmoon_pilot_dash";
    public static final String BARRAGE_SOUND = "cmoon_barrage_sound";
    public static final String EVOLUTION_SPARKS = "cmoon_evolution_sparks";

    private Network() {}

    public static void leap(LivingEntity target, Direction gravity, Vec3 velocity) {
        if (target instanceof ServerPlayer player) {
            ModMessageEvents.sendToPlayer(player, LEAP, player.getUUID(), gravity.get3DDataValue(),
                    velocity.x, velocity.y, velocity.z);
        }
    }

    public static void playerLaunch(LivingEntity target, Direction direction, int ticks) {
        Vec3 velocity = RotationUtil.vecPlayerToWorld(target.getDeltaMovement(), direction);
        ModMessageEvents.sendToTracking(target, PLAYER_LAUNCH, target.getId(), direction.get3DDataValue(), ticks,
                velocity.x, velocity.y, velocity.z);
    }

    public static void pilotGravity(CMoonEntity stand) {
        if (stand.getUser() instanceof ServerPlayer owner) {
            // The pilot predicts movement locally and needs the server's corrected pose
            Vec3 position = stand.position(), velocity = stand.getDeltaMovement();
            ModMessageEvents.sendToPlayer(owner, PILOT_GRAVITY, stand.getId(),
                    GravityAPI.getGravityDirection(stand).get3DDataValue(), position.x, position.y, position.z,
                    velocity.x, velocity.y, velocity.z, stand.pilotSlowTicks());
        }
    }

    public static void visual(LivingEntity target, int kind, int ticks, int strength, Vec3 direction) {
        if (target.level().isClientSide) return;
        ModMessageEvents.sendToTracking(target, VISUAL, target.getUUID(), kind, ticks, strength,
                (float) direction.x, (float) direction.z);
    }

    public static void pilotDash(ServerPlayer owner, CMoonEntity stand, boolean second) {
        ModMessageEvents.sendToPlayer(owner, PILOT_DASH, stand.getUUID(), second);
    }

    public static void barrageSound(ServerPlayer player, BarrageSoundCue cue) {
        ModMessageEvents.sendToPlayer(player, BARRAGE_SOUND, cue.entityId(), cue.stand(), cue.tick(), cue.active());
    }

    public static void evolutionSparks(ServerPlayer player) {
        ModMessageEvents.sendToTracking(player, EVOLUTION_SPARKS, player.getX(), player.getEyeY(), player.getZ());
    }

    public static void send(int action) {
        ModMessageEvents.sendToServer(ACTION, action);
    }

    public static final class Action {
        public static final int FIELD = 2;
        public static final int VEHICLE_FLIGHT = 9;
        public static final int PILOT_JUMP = 10;

        private Action() {}
    }

    public static final class Messages implements IMessageEvent {
        @Override
        public void INVOKE(String message, ServerPlayer sender, Object... arguments) {
            if (sender == null) {
                if (message.startsWith("cmoon_")) ClientPackets.receive(message, arguments);
                return;
            }
            if (ACTION.equals(message) && !HeavenPlan.locksInput(sender)
                    && arguments.length == 1 && arguments[0] instanceof Integer action
                    && ((StandUser) sender).roundabout$getStandPowers() instanceof PowersCMoon powers) {
                powers.handleControlRequest(action);
            }
        }
    }
}
