package net.hydra.jojomod.util.cmoon;

public final class InversionDeform {
    private InversionDeform() {}

    public record Point(float x, float y, float z) {}

    public static Point point(float x, float y, float z, float height, float progress, float strength) {
        float p = Math.max(0, Math.min(1, progress));
        if (p <= 0 || p >= 1 || strength == 0) return new Point(x, y, z);
        float pulse = (float) Math.sin(Math.PI * p), h = Math.max(.2f, height), center = 1.5f - h * .5f,
                q = (y - center) / h;
        float angle = (float) Math.sin(q * Math.PI * 1.3) * pulse * .52f * strength;
        float c = (float) Math.cos(angle), s = (float) Math.sin(angle);
        float pinch = 1 - .075f * pulse * (float) Math.exp(-q * q * 9) * Math.abs(strength);
        return new Point((x * c - z * s) * pinch, y - (y - center) * pulse * .045f * Math.abs(strength),
                (x * s + z * c) * pinch);
    }
}
