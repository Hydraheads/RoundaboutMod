package net.hydra.jojomod.util.cmoon.animation;

public final class ControlLocomotion {
    private boolean initialized;
    private float previous, seconds, firstPersonSeconds, moving, running;

    public void update(float time, float amount, boolean sprinting) {
        update(time, amount, sprinting, 1);
    }

    public void update(float time, float amount, boolean sprinting, float phaseRate) {
        if (!Float.isFinite(time) || !Float.isFinite(amount) || !Float.isFinite(phaseRate)) return;
        float target = Math.max(0, Math.min(1, amount / .2f));
        if (!initialized || time < previous || time - previous > 1) {
            previous = time;
            initialized = true;
            moving = running = 0;
        }
        float dt = Math.max(0, time - previous);
        previous = time;
        float blend = (float) -Math.expm1(-dt / .12f);
        moving += (target - moving) * blend;
        running += ((sprinting ? 1 : 0) - running) * blend;
        float step = dt * Math.max(.25f, Math.min(1.5f, amount)) * Math.max(0, Math.min(2, phaseRate));
        seconds += step;
        // Change the pace without jumping to a different frame
        firstPersonSeconds += step * (sprinting ? 2 : 1);
    }

    public void updateGuard(float time, float amount) {
        float dt = initialized && time >= previous && time - previous <= 1 ? time - previous : 0;
        float phase = seconds;
        float firstPersonPhase = firstPersonSeconds;
        update(time, amount, false);
        if (Float.isFinite(time) && Float.isFinite(amount)) {
            float guardStep = dt * .85f * moving;
            firstPersonSeconds = firstPersonPhase + guardStep;
            seconds = phase + guardStep;
        }
    }

    public float seconds() {
        return seconds;
    }

    public float firstPersonSeconds() {
        return firstPersonSeconds;
    }

    public float moving() {
        return moving;
    }

    public float running() {
        return running;
    }

    public void reset() {
        initialized = false;
        seconds = firstPersonSeconds = moving = running = 0;
    }
}
