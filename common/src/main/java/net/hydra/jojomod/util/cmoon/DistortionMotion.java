package net.hydra.jojomod.util.cmoon;

public final class DistortionMotion {
    private DistortionMotion() {}

    public static float[] scale(float ticks, float amount) {
        float a = Math.max(0, Math.min(1, amount));
        return new float[] {
            1 + (float) Math.sin(ticks * .31f) * .12f * a, 1 + (float) Math.sin(ticks * .43f + 1.2f) * .08f * a,
                    1 + (float) Math.sin(ticks * .37f + 2.4f) * .12f * a };
    }
}
