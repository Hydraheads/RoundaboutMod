package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.client.ClientNetworking;

public final class FieldPreparation {
    public static final int INITIAL = 20;

    private FieldPreparation() {}

    public static int maximum() {
        return Math.max(0, ClientNetworking.getAppropriateConfig().timeStopSettings.maxTimeStopTicksStarPlatinum);
    }

    public static int rate() {
        return Math.max(1, ClientNetworking.getAppropriateConfig().timeStopSettings.rateOfChargingTimeStop);
    }

    public static int duration(int maximum, int rate) {
        return Math.max(1, (Math.max(0, maximum - INITIAL) + rate - 1) / rate);
    }
}
