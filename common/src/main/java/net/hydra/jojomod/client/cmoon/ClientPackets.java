package net.hydra.jojomod.client.cmoon;

import java.util.UUID;
import net.hydra.jojomod.networking.cmoon.BarrageSoundCue;
import net.hydra.jojomod.networking.cmoon.LeapSync;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.networking.cmoon.PilotDashCue;
import net.hydra.jojomod.networking.cmoon.PlayerLaunchSync;
import net.hydra.jojomod.networking.cmoon.VisualCue;

import net.hydra.jojomod.util.gravity.cmoon.PilotGravitySync;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class ClientPackets {
    public static void receive(String message, Object[] args) {
        Minecraft.getInstance().execute(() -> {
            switch (message) {
                case Network.BARRAGE_SOUND -> BarrageHitFeedback.accept(new BarrageSoundCue(
                        (int) args[0], (UUID) args[1], (long) args[2], (boolean) args[3]));
                case Network.VISUAL -> ClientVisuals.accept(new VisualCue((UUID) args[0],
                        (int) args[1], (int) args[2], (int) args[3], (float) args[4], (float) args[5]));
                case Network.PILOT_GRAVITY -> PilotGravityView.accept(new PilotGravitySync((int) args[0],
                        Direction.from3DDataValue((int) args[1]), vector(args, 2), vector(args, 5), (int) args[8]));
                case Network.PLAYER_LAUNCH -> PlayerLaunchView.accept(new PlayerLaunchSync((int) args[0],
                        Direction.from3DDataValue((int) args[1]), Mth.clamp((int) args[2], 0, 60), vector(args, 3)));
                case Network.LEAP -> {
                    Vec3 velocity = vector(args, 2);
                    if (velocity.lengthSqr() <= 4) {
                        LeapView.accept(new LeapSync((UUID) args[0], Direction.from3DDataValue((int) args[1]), velocity));
                    }
                }
                case Network.PILOT_DASH -> PilotDashFeedback.accept(new PilotDashCue((UUID) args[0], (boolean) args[1]));
                case Network.EVOLUTION_SPARKS -> evolutionSparks(vector(args, 0));
            }
        });
    }

    private static void evolutionSparks(Vec3 position) {
        Minecraft minecraft = Minecraft.getInstance();
        var level = minecraft.level;
        if (level == null || minecraft.gameRenderer.getMainCamera().getPosition().distanceToSqr(position) > 32 * 32
                || minecraft.options.particles().get() == ParticleStatus.MINIMAL) return;
        for (int i = 0; i < 20; i++) {
            var spark = minecraft.particleEngine.createParticle(ParticleTypes.FIREWORK,
                    position.x, position.y, position.z, level.random.nextGaussian() * .4,
                    level.random.nextGaussian() * .4, level.random.nextGaussian() * .4);
            if (spark != null) {
                spark.setColor(.35F, 1, .17F);
            }
        }
    }

    private static Vec3 vector(Object[] args, int start) {
        return new Vec3((double) args[start], (double) args[start + 1], (double) args[start + 2]);
    }
}
