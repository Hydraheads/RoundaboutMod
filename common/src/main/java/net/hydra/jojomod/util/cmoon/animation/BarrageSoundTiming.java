package net.hydra.jojomod.util.cmoon.animation;

public final class BarrageSoundTiming {
    private static final long INTERVAL = 1_000_000_000L / 15;
    private long next;
    private int remaining;

    public void burst(long now) {
        if (remaining == 0) next = Math.max(next, now);
        remaining = Math.min(6, remaining + 3);
    }

    public boolean poll(long now) {
        if (remaining == 0 || now < next) return false;
        // Skip overdue hits instead of playing them together after a stalled frame
        long elapsed = (now - next) / INTERVAL + 1;
        remaining -= (int) Math.min(remaining, elapsed);
        next += elapsed * INTERVAL;
        return true;
    }

    public void clear() {
        remaining = 0;
        next = 0;
    }
}
