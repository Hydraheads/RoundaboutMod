package net.hydra.jojomod.util;

import net.hydra.jojomod.client.ClientEffectUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class TrailData {
    private final List<Vec3> points = new ArrayList<>();
    private final int maxPoints;
    private final Vec3 offset;
    private final int lingerTicks;
    private boolean detached = false;

    public TrailData(int maxPoints, Vec3 offset, int lingerTicks) {
        this.maxPoints = maxPoints;
        this.offset = offset;
        this.lingerTicks = lingerTicks;
    }

    public TrailData(int maxPoints, int lingerTicks) {
        this(maxPoints, Vec3.ZERO, lingerTicks);
    }

    public List<Vec3> getPoints() {
        return this.points;
    }

    public void tick(Entity entity, boolean shouldStop) {
        if (!entity.level().isClientSide() || this.detached) return;

        if (!shouldStop && !entity.isRemoved()) {
            this.points.add(entity.position().add(this.offset));
            if (this.points.size() > this.maxPoints) {
                this.points.remove(0);
            }
        } else {
            detach(entity);
        }
    }

    public void detach(Entity entity) {
        if (!entity.level().isClientSide() || this.detached) return;
        this.detached = true;

        this.points.add(entity.position().add(this.offset));
        ClientEffectUtil.detachTrail(entity, this.points, this.lingerTicks);
        this.points.clear();
    }
}