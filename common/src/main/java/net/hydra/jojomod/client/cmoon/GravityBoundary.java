package net.hydra.jojomod.client.cmoon;

import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.networking.cmoon.VisualCue;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class GravityBoundary {
    public static final int MAX_FIELDS = 16;

    public record Sphere(Vector3f center, float radius, float strength) {}

    private static final Map<UUID, State> fields = new HashMap<>();
    private static final Map<UUID, Burst> bursts = new LinkedHashMap<>();

    private record Burst(LivingEntity owner, long started, float duration) {}
    private static Object world;

    private static final class State {
        LivingEntity owner;
        float radius, previous, strength;
    }

    private GravityBoundary() {}

    public static void burst(VisualCue cue) {
        var mc = Minecraft.getInstance();
        if (mc.level == null) return;
        if (world != mc.level) tick();
        LivingEntity owner = null;
        for (var entity : mc.level.entitiesForRendering()) {
            if (entity instanceof LivingEntity living && living.getUUID().equals(cue.target())) {
                owner = living;
                break;
            }
        }
        if (owner == null && mc.player != null && mc.player.getUUID().equals(cue.target())) owner = mc.player;
        if (owner == null) return;
        if (!bursts.containsKey(cue.target()) && bursts.size() >= 64)
            bursts.remove(bursts.keySet().iterator().next());
        FieldPreparationFeedback.burst(owner, cue.duration());
        bursts.put(cue.target(), new Burst(owner, mc.level.getGameTime(), cue.duration() / 1.3f));
    }

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            bursts.clear();
            fields.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.isPaused()) return;
        bursts.entrySet().removeIf(entry -> entry.getValue().owner().isRemoved()
                || entry.getValue().owner().level() != mc.level
                || mc.level.getGameTime() - entry.getValue().started() >= entry.getValue().duration());
        var active = new HashSet<UUID>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || !stand.isAlive() || !stand.fieldActive()) continue;
            var owner = stand.getUser();
            if (owner == null || !owner.isAlive() || owner.isSpectator()) continue;
            active.add(owner.getUUID());
            var state = fields.computeIfAbsent(owner.getUUID(), id -> new State());
            state.owner = owner;
            state.radius = stand.fieldRadius();
        }
        fields.entrySet().removeIf(entry -> {
            var state = entry.getValue();
            state.previous = state.strength;
            state.strength = Math.max(0, Math.min(
                    1, state.strength + (active.contains(entry.getKey()) ? .15f : -.15f)));
            return state.owner == null || !state.owner.isAlive() || state.owner.level() != mc.level
                    || state.strength == 0 && state.previous == 0;
        });
    }

    public static boolean hasVisible() {
        return !fields.isEmpty() || !bursts.isEmpty();
    }

    public static void draw(Matrix4f view, Matrix4f projection, float partial) {
        var mc = Minecraft.getInstance();
        Vec3 camera = mc.gameRenderer.getMainCamera().getPosition();
        List<Sphere> spheres = fields.values().stream()
                .filter(s -> s.owner != null && s.owner.level() == mc.level && !s.owner.isInvisible()
                        && !bursts.containsKey(s.owner.getUUID()))
                .sorted(Comparator.comparingDouble(s -> s.owner.distanceToSqr(camera))).limit(MAX_FIELDS).map(s -> {
                    Vec3 relative = s.owner.getPosition(partial).subtract(camera);
                    Vector3f center = view.transformPosition(
                            new Vector3f((float) relative.x, (float) relative.y, (float) relative.z));
                    return new Sphere(center, s.radius, s.previous + (s.strength - s.previous) * partial);
                })
                .filter(s -> s.strength() > .001f).toList();
        if (!spheres.isEmpty()) {
            SpaceRefraction.drawBoundaryField(projection, spheres);
        }
        List<Sphere> waves = bursts.values().stream()
                .filter(b -> !b.owner().isRemoved() && b.owner().level() == mc.level)
                .sorted(Comparator.comparingDouble(b -> b.owner().distanceToSqr(camera))).limit(MAX_FIELDS).map(b -> {
                    float progress = Math.max(0, Math.min(1,
                            (mc.level.getGameTime() + partial - b.started()) / b.duration()));
                    LivingEntity owner = b.owner();
                    Vec3 centerPosition = owner.getBoundingBox().getCenter()
                            .add(owner.getPosition(partial).subtract(owner.position()));
                    Vec3 relative = centerPosition.subtract(camera);
                    Vector3f center = view.transformPosition(
                            new Vector3f((float) relative.x, (float) relative.y, (float) relative.z));
                    float strength = 1.3f * Math.min(1, progress * 10) * Math.min(1, (1 - progress) * 4);
                    return new Sphere(center, .35f + 4.65f * progress, strength);
                }).filter(s -> s.strength() > .001f).toList();
        if (!waves.isEmpty()) SpaceRefraction.drawBoundaryField(projection, waves);
    }
}
