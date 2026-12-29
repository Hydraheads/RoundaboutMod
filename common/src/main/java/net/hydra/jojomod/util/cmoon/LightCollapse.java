package net.hydra.jojomod.util.cmoon;

public final class LightCollapse {
    public static final int DURATION = 16, SUBDIVISIONS = 4;

    private LightCollapse() {}

    public static InversionDeform.Point point(float x, float y, float z, float progress, float height) {
        var p = point(x, y / height, z, progress);
        return new InversionDeform.Point(p.x(), p.y() * height, p.z());
    }

    public static InversionDeform.Point point(float x, float y, float z, float progress) {
        float p = Math.max(0, Math.min(1, progress));
        float q = p * p * (3 - 2 * p);
        float fold = (float) Math.sin(q * Math.PI);
        float dx = x - .5f, dy = y - .5f, dz = z - .5f;
        float phase = q + fold * .17f * (float) Math.sin(dy * 7 + dx * 3 - dz * 5);
        phase = Math.max(0, Math.min(1, phase));
        float sx = (float) Math.pow(1 - phase, 1.7) * .98f + .02f;
        float sy = (float) Math.pow(1 - q, .85) * .98f + .02f;
        float sz = (float) Math.pow(1 - phase, 2.35) * .98f + .02f;
        float angle = fold * (dy * 2.7f + .4f);
        float c = (float) Math.cos(angle), s = (float) Math.sin(angle);
        float buckleX = fold * .15f * (float) Math.sin(dy * 9 + dz * 4);
        float buckleZ = fold * .12f * (float) Math.sin(dy * 7 - dx * 5 + .7f);
        float pinch = 1 - fold * .6f * (float) Math.exp(-Math.pow((dy + .09) * 4, 2));
        return new InversionDeform.Point(.5f - .04f * q + (dx * c - dz * s) * sx * pinch + buckleX * (1 - q),
                .5f - .07f * q + dy * sy + fold * .08f * (float) Math.sin(dx * 6 - dz * 4),
                .5f + .04f * q + (dx * s + dz * c) * sz * pinch + buckleZ * (1 - q));
    }
}
