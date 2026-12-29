package net.hydra.jojomod.client.cmoon;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexSorting;
import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class FieldDistortion {
    private FieldDistortion() {}

    private static final Map<UUID, State> owners = new HashMap<>();
    private static Object world;

    private static final class State {
        LivingEntity owner;
        float previous, strength;

        State(LivingEntity owner) {
            this.owner = owner;
        }
    }

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            owners.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.isPaused()) return;
        Set<UUID> active = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || !stand.isAlive() || !stand.fieldActive()) continue;
            LivingEntity owner = stand.getUser();
            if (owner == null || !owner.isAlive() || owner.isSpectator()) continue;
            active.add(owner.getUUID());
            if (owners.containsKey(owner.getUUID()) || owners.size() < 64)
                owners.computeIfAbsent(owner.getUUID(), id -> new State(owner)).owner = owner;
        }
        owners.entrySet().removeIf(entry -> {
            State state = entry.getValue();
            state.previous = state.strength;
            state.strength = Math.max(0, Math.min(1, state.strength + (active.contains(entry.getKey()) ? .1f : -.1f)));
            return !state.owner.isAlive() || state.owner.level() != mc.level
                    || state.strength == 0 && state.previous == 0;
        });
    }

    private static boolean visible(State state) {
        var mc = Minecraft.getInstance();
        if (mc.level == null || state.owner.isInvisible() || state.owner.level() != mc.level) return false;
        if (mc.options.getCameraType().isFirstPerson()
                && mc.gameRenderer.getMainCamera().getPosition().distanceToSqr(state.owner.getEyePosition())
                < .25) return false;
        return state.owner.distanceToSqr(mc.gameRenderer.getMainCamera().getPosition()) < 48 * 48;
    }

    public static boolean hasVisible() {
        return owners.values().stream().anyMatch(FieldDistortion::visible);
    }

    public static void drawFolds(Matrix4f view, Matrix4f projection, float partial, boolean refracting) {
        var mc = Minecraft.getInstance();
        Vec3 camera = mc.gameRenderer.getMainCamera().getPosition();
        Matrix4f previousProjection = new Matrix4f(RenderSystem.getProjectionMatrix());
        var previousSorting = RenderSystem.getVertexSorting();
        RenderSystem.setProjectionMatrix(projection, VertexSorting.DISTANCE_TO_ORIGIN);
        float[] previousColor = RenderSystem.getShaderColor().clone();
        RenderSystem.setShaderColor(1, 1, 1, 1);
        try {
            owners.values().stream().filter(FieldDistortion::visible)
                    .sorted(Comparator.comparingDouble(state -> state.owner.distanceToSqr(camera))).limit(16).forEach(
                    state -> {
                        float distance = (float) Math.sqrt(state.owner.distanceToSqr(camera));
                        float fade = Math.max(0, Math.min(1, (48 - distance) / 8));
                        float strength = (state.previous + (state.strength - state.previous) * partial) * fade;
                        FieldFolds.draw(state.owner, view, partial, strength * (refracting ? .75f : 1));
                    });
        } finally {
            RenderSystem.setShaderColor(previousColor[0], previousColor[1], previousColor[2], previousColor[3]);
            RenderSystem.setProjectionMatrix(previousProjection, previousSorting);
        }
    }

    public static void draw(Matrix4f worldView, Matrix4f projection, float partial) {
        var mc = Minecraft.getInstance();
        Vec3 camera = mc.gameRenderer.getMainCamera().getPosition();
        owners.values().stream().filter(FieldDistortion::visible)
                .sorted(Comparator.comparingDouble(state -> state.owner.distanceToSqr(camera))).limit(16).forEach(
                state -> {
                    LivingEntity owner = state.owner;
                    Vec3 position = owner.getPosition(partial);
                    Vec3 center = owner.getBoundingBox().getCenter().add(position.subtract(owner.position()))
                            .subtract(camera);
                    Matrix4f localFromView = new Matrix4f()
                            .translation((float) -center.x, (float) -center.y, (float) -center.z)
                            .mul(new Matrix4f(worldView).invert());
                    Vector3f viewCenter = worldView.transformPosition(
                            new Vector3f((float) center.x, (float) center.y, (float) center.z));
                    var box = owner.getBoundingBox();
                    Vector3f radii = new Vector3f((float) box.getXsize() / 2 + 1.5f, (float) box.getYsize() / 2 + .75f,
                            (float) box.getZsize() / 2 + 1.5f);
                    float distance = (float) position.distanceTo(camera);
                    float fade = Math.max(0, Math.min(1, (48 - distance) / 8));
                    float strength = (state.previous + (state.strength - state.previous) * partial) * fade;
                    SpaceRefraction.drawOwnerField(localFromView, projection, viewCenter, radii, strength);
                });
    }
}
