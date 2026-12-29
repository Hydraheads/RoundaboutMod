package net.hydra.jojomod.util.gravity.cmoon;

public final class FieldFoldProfile {
    private FieldFoldProfile() {}

    public static final int RIBBONS = 4, SEGMENTS = 56, LANES = 6;

    public record Point(float x, float y, float z, float alpha) {}

    public static Point sample(int ribbon, float u, float across, float ticks, float height) {
        double angle = ribbon * 1.91 + u * 3.9 + ticks * .009;
        double radius = 1.03 + .17 * Math.sin(angle * 1.3 + ribbon + ticks * .008);
        float width = .10f + .025f * (float) Math.sin(angle * 2 + ticks * .012);
        double r = radius + across * .035;
        float y = height * (.10f + ribbon * .28f) + .14f * (float) Math.sin(angle * 1.2 - ticks * .012)
                + .32f * (u - .5f) + across * width;
        float end = (float) Math.sin(Math.PI * Math.max(0, Math.min(1, u)));
        float edge = Math.max(0, 1 - across * across);
        float alpha = .24f * end * end * edge * edge;
        return new Point((float) (r * Math.cos(angle)), y, (float) (r * Math.sin(angle)), alpha);
    }
}
