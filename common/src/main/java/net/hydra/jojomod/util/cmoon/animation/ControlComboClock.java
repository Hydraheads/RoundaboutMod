package net.hydra.jojomod.util.cmoon.animation;

public final class ControlComboClock {
    private int raw = -1, clip = -1;
    private float started, lastActive, previous;
    private boolean initialized;

    public int update(int requested, boolean bridgeIdle, float age) {
        if (!Float.isFinite(age)) return -1;
        if (!initialized || age < previous || age - previous > 20) {
            raw = clip = -1;
            initialized = true;
        }
        previous = age;
        if (requested >= 1 && requested <= 3) {
            if (raw != requested) started = (float) Math.floor(age);
            clip = requested;
            lastActive = age;
        } else if (!(bridgeIdle && clip >= 1 && clip <= 3 && age - lastActive <= 1)) {
            clip = requested;
        }
        raw = requested;
        return clip;
    }

    public void reset() {
        initialized = false;
        raw = clip = -1;
        started = lastActive = previous = 0;
    }

    public float ticks(float age) {
        return Float.isFinite(age) ? Math.max(0, age - started) : 0;
    }
}
