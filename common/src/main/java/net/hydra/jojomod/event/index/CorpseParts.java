package net.hydra.jojomod.event.index;

public enum CorpseParts {
    HEART(0),
    LEFT_ARM(1),
    RIGHT_ARM(2),
    RIGHT_EYE(3),
    LEFT_EYE(4),
    LEGS(5),
    TORSO(6),
    SPINE(7),
    EARS(8),
    HEAD(9);

    public static final int ALL_PARTS_MASK = computeAllPartsMask();

    // bitIndex is used to find what boolean index you're looking for, refer to the shifting in the constructor.
    public final int bitIndex;
    public final int mask;

    CorpseParts(int bitIndex) {
        this.bitIndex = bitIndex;
        this.mask = 1 << bitIndex;
    }

    public boolean isEnabled(int configMask) {
        return (configMask & this.mask) != 0;
    }

    public int set(int configMask, boolean enabled) {
        return enabled ? (configMask | this.mask) : (configMask & ~this.mask);
    }

    public int toggle(int configMask) {
        return configMask ^ this.mask;
    }

    private static int computeAllPartsMask() {
        int combined = 0;
        for (CorpseParts part : values()) {
            combined |= part.mask;
        }
        return combined;
    }
}