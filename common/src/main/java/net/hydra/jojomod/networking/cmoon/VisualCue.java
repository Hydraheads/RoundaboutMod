package net.hydra.jojomod.networking.cmoon;

import java.util.UUID;

public record VisualCue(UUID target, int kind, int duration, int strength, float dx, float dz) {
    public static final int INVERSION = 0, REPULSION = 1, DAZE = 2, CLEAR_BASE = 3;
    public static final int FIELD_BURST_STRENGTH = 2;

    public VisualCue {
        kind = Math.max(0, Math.min(5, kind));
        duration = Math.max(1, Math.min(120, duration));
        strength = Math.max(0, Math.min(2, strength));
        dx = Float.isFinite(dx) ? Math.max(-1, Math.min(1, dx)) : 0;
        dz = Float.isFinite(dz) ? Math.max(-1, Math.min(1, dz)) : 0;
    }
}
