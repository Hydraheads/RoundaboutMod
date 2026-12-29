package net.hydra.jojomod.client.models.cmoon;

public final class BlockMarkerShape {
    public static final int PIXELS = 16;
    public static final float COLUMN_HEIGHT = .2f;
    public static final float COLUMN_RADIUS = .25f;
    public static final float CELL = 1f / PIXELS;

    private BlockMarkerShape() {}

    public static float progress(float age, int life) {
        return Math.max(0, Math.min(1, age / Math.max(1, life)));
    }

    public static float fade(float progress) {
        return smooth(progress / .08f) * smooth((1 - progress) / .12f);
    }

    public static float pulse(int x, int z, float progress) {
        double px = (x + .5) * CELL - .5, pz = (z + .5) * CELL - .5;
        float distance = (float) Math.sqrt(px * px + pz * pz);
        float intensity = 0;
        for (int ring = 0; ring < 2; ring++) {
            float phase = (progress - ring * .18f) / .8f;
            if (phase <= 0 || phase >= 1) continue;
            float radius = .78f * phase;
            float edge = Math.abs(distance - radius) / .075f;
            float tail = smooth((1 - phase) / .14f);
            intensity = Math.max(intensity, (1 - smooth(edge)) * tail);
        }
        return intensity * fade(progress);
    }

    public static float rise(float progress) {
        return smooth((progress - .19f) / .45f);
    }

    private static float smooth(float value) {
        value = Math.max(0, Math.min(1, value));
        return value * value * (3 - 2 * value);
    }
}
