package net.hydra.jojomod.stand.powers.cmoon;

import java.util.List;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.projectile.StandArrowEntity;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class FieldArrows {
    private static final int ARROWS_REQUIRED = 3;
    private static final double MAX_RADIUS = 10;
    private static final double ARRIVAL_DISTANCE_SQUARED = .01;
    private static final int FLIGHT_TIMEOUT = 320;
    private static final int COLLECTION_DELAY = 6;
    private List<StandArrowEntity> arrows = List.of();
    private int flightTicksLeft;
    private long collectAt;

    public void start(ServerPlayer player, double radius) {
        double range = Math.min(MAX_RADIUS, radius);
        var embedded = player.serverLevel().getEntitiesOfClass(StandArrowEntity.class, player.getBoundingBox().inflate(range),
                arrow -> arrow.isAlive() && arrow.distanceToSqr(player) <= range * range && arrow.isEmbeddedStandArrow());
        if (embedded.size() == ARROWS_REQUIRED) {
            arrows = embedded;
            flightTicksLeft = FLIGHT_TIMEOUT;
        }
    }

    public boolean contains(StandArrowEntity arrow) {
        return arrows.contains(arrow);
    }

    public boolean tick(ServerPlayer player, CMoonEntity stand) {
        if (arrows.isEmpty()) return false;
        if (--flightTicksLeft == 0 || stand == null || !stand.isAlive() || stand.level() != player.level()) {
            clear(player);
            return false;
        }

        // The head center sits about 29 model pixels above the feet
        float scale = Mechanics.standScale(stand.getSizePercent(), stand.isBaby());
        Vec3 head = stand.position().add(0, 1.8 * scale, 0);
        boolean arrived = true;
        for (StandArrowEntity arrow : arrows) {
            if (!arrow.isAlive() || arrow.level() != player.level() || !arrow.guideToStand(player.getUUID(), head)) {
                clear(player);
                return false;
            }
            arrived &= arrow.distanceToSqr(head) <= ARRIVAL_DISTANCE_SQUARED;
        }
        if (!arrived) {
            collectAt = 0;
            return false;
        }
        long now = player.level().getGameTime();
        // Let clients receive and interpolate the last position update
        if (collectAt == 0) collectAt = now + COLLECTION_DELAY;
        if (now < collectAt) return false;

        for (StandArrowEntity arrow : arrows) arrow.collectFromField(player);
        clear(player);
        return true;
    }

    public void clear(LivingEntity owner) {
        for (StandArrowEntity arrow : arrows) {
            if (arrow.isAlive()) arrow.releaseFromField(owner.getUUID());
        }
        arrows = List.of();
        flightTicksLeft = 0;
        collectAt = 0;
    }
}
