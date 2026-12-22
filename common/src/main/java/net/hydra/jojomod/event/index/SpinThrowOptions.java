package net.hydra.jojomod.event.index;

public enum SpinThrowOptions {
    TRANSFER_STRIKE(0),
    BILLIARD_SHOT(1),
    MEDICAL_BALL(2),
    NERVE_STRIKE(3),
    EARTH_IMPACT(4),
    RECONSTRUCTING_THROW(5),
    SCAN_SHOT(6),
    BALL_BREAKER(7);

    public final int bitIndex;
    public final int mask;

    SpinThrowOptions(int bitIndex) {
        this.bitIndex = bitIndex;
        this.mask = 1 << bitIndex;
    }

    public boolean isEnabled(int configMask) {
        return (configMask & this.mask) != 0;
    }

    public int toggle(int configMask) {
        return configMask ^ this.mask;
    }
}