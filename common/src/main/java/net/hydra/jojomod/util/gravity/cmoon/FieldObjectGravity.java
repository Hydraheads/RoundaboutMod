package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.platform.Services;

import java.util.*;

import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.phys.Vec3;

public final class FieldObjectGravity {
    private static final String BACKUP = "cmoon_field_object_no_gravity";
    private static final Map<Entity, State> states = new WeakHashMap<>();
    private static final double ACCELERATION = .04, MAX_SPEED = .6;

    private record Lease(Direction direction, double distance, long until) {}

    private static final class State {
        final Map<UUID, Lease> owners = new HashMap<>();
    }

    private FieldObjectGravity() {}

    public static boolean acquire(Entity target, UUID owner, Direction direction, double distance) {
        if (target.level().isClientSide || !target.isAlive() || target.isRemoved()
                || direction.getAxis() == Direction.Axis.Y) return false;
        State state = states.get(target);
        if (state == null) {
            if (target.isNoGravity() || GravityAPI.getGravityDirection(target) != Direction.DOWN) return false;
            state = new State();
            states.put(target, state);
            Services.PLATFORM.entityData(target).putBoolean(BACKUP, target.isNoGravity());
            target.setNoGravity(true);
            Vec3 velocity = target.getDeltaMovement();
            if (velocity.y < 0) target.setDeltaMovement(velocity.x, 0, velocity.z);
            target.setOnGround(false);
        }
        state.owners.put(owner, new Lease(direction, distance, target.level().getGameTime() + 3));
        return true;
    }

    public static boolean holdsAnvil(Entity target) {
        return !target.level().isClientSide && states.containsKey(target) && target instanceof FallingBlockEntity block
                && block.getBlockState().getBlock() instanceof AnvilBlock;
    }

    public static void release(Entity target, UUID owner) {
        State state = states.get(target);
        if (state == null) return;
        state.owners.remove(owner);
        if (state.owners.isEmpty()) restore(target);
    }

    public static void tick(Entity target) {
        if (target.level().isClientSide) return;
        State state = states.get(target);
        if (state == null) return;
        long now = target.level().getGameTime();
        state.owners.values().removeIf(lease -> lease.until < now);
        if (target.isRemoved() || !target.isAlive() || state.owners.isEmpty()) {
            restore(target);
            return;
        }
        Lease lease = state.owners.entrySet().stream()
                .min(Comparator.<Map.Entry<UUID, Lease>>comparingDouble(e -> e.getValue().distance)
                .thenComparing(Map.Entry::getKey)).orElseThrow().getValue();
        setAnvilDirection(target, lease.direction);
        target.setDeltaMovement(accelerate(target.getDeltaMovement(), lease.direction));
        target.hurtMarked = true;
    }

    public static Vec3 accelerate(Vec3 velocity, Direction direction) {
        Vec3 axis = Vec3.atLowerCornerOf(direction.getNormal());
        double speed = velocity.dot(axis);
        return velocity.add(axis.scale(Math.min(ACCELERATION, Math.max(0, MAX_SPEED - speed))));
    }

    public static void restore(Entity target) {
        states.remove(target);
        var data = Services.PLATFORM.entityData(target);
        if (!data.contains(BACKUP)) return;
        setAnvilDirection(target, Direction.DOWN);
        target.setNoGravity(data.getBoolean(BACKUP));
        data.remove(BACKUP);
    }

    private static void setAnvilDirection(Entity target, Direction direction) {
        if (target instanceof FallingBlockEntity block && block.getBlockState().getBlock() instanceof AnvilBlock)
            ((FieldAnvilState) block).cmoon$setFieldDirection(direction);
    }

    public static void clear() {
        for (Entity target : new ArrayList<>(states.keySet())) restore(target);
        states.clear();
    }
}
