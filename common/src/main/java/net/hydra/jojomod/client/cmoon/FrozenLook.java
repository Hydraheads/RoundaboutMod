package net.hydra.jojomod.client.cmoon;

public final class FrozenLook {
    private float yaw, pitch;

    public void begin(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = Math.max(-90, Math.min(90, pitch));
    }

    public void turn(double dx, double dy) {
        if (!Double.isFinite(dx) || !Double.isFinite(dy)) return;
        yaw += (float) (dx * .15);
        pitch = Math.max(-90, Math.min(90, pitch + (float) (dy * .15)));
    }

    public float yaw(boolean front) {
        return yaw + (front ? 180 : 0);
    }

    public float pitch(boolean front) {
        return front ? -pitch : pitch;
    }
}
