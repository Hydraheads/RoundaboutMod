package net.hydra.jojomod.util.cmoon;

import java.util.*;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.minecraft.server.level.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class TrapHold {
    private record Hold(ServerLevel level, Vec3 anchor, long until, List<UUID> panels) {}

    private static final Map<LivingEntity, Hold> holds = Collections.synchronizedMap(new WeakHashMap<>());

    private TrapHold() {}

    public static boolean capture(LivingEntity target, List<InvertedBlock> panels, int ticks) {
        if (!(target.level() instanceof ServerLevel level) || panels.size() < 3 || target.isPassenger()) return false;
        var ids = panels.stream().filter(p -> p.isAlive() && p.captures(target.getUUID())).map(InvertedBlock::getUUID)
                .toList();
        if (ids.size() < 3) return false;
        release(target);
        holds.put(target, new Hold(level, target.position(), level.getGameTime() + ticks, ids));
        for (InvertedBlock panel : panels) if (ids.contains(panel.getUUID())) panel.confirmCapture();
        WorldHooks.stunUpright(target, ticks);
        enforce(target);
        return true;
    }

    public static boolean isHeld(LivingEntity target) {
        if (target.level().isClientSide) return false;
        Hold hold = holds.get(target);
        if (hold == null) return false;
        if (!target.isAlive() || target.level() != hold.level || hold.until <= hold.level.getGameTime()
                || target.isPassenger() || hold.panels.stream().map(hold.level::getEntity).filter(e ->
                e instanceof InvertedBlock p && p.isAlive() && p.captures(target.getUUID())).count() < 3) {
                    release(target);
                    return false;
                }
        return true;
    }

    public static void enforce(LivingEntity target) {
        if (!isHeld(target)) return;
        Hold hold = holds.get(target);
        if (target.position().distanceToSqr(hold.anchor) > .000001) {
            if (target instanceof ServerPlayer p) p.connection.teleport(
                    hold.anchor.x, hold.anchor.y, hold.anchor.z, p.getYRot(), p.getXRot());
            else target.setPos(hold.anchor);
        }
        target.setDeltaMovement(Vec3.ZERO);
        target.resetFallDistance();
        target.hurtMarked = true;
    }

    public static void release(LivingEntity target) {
        Hold hold = holds.remove(target);
        if (hold == null) return;
        for (UUID id : hold.panels) {
            var entity = hold.level.getEntity(id);
            if (entity instanceof InvertedBlock panel) panel.releaseCapture();
        }
    }

    public static void clear() {
        for (LivingEntity target : List.copyOf(holds.keySet())) release(target);
    }
}
