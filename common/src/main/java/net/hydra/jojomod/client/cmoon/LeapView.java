package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.util.gravity.cmoon.LeapMotion;
import net.hydra.jojomod.networking.cmoon.LeapSync;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class LeapView {
    private static LocalPlayer recipient;
    private static LeapSync pending;

    public static void accept(LeapSync state) {
        var player = Minecraft.getInstance().player;
        if (player == null || !player.getUUID().equals(state.player())) return;
        recipient = player;
        pending = state;
    }

    public static void tick() {
        if (pending == null) return;
        var player = Minecraft.getInstance().player;
        LeapSync state = pending;
        pending = null;
        if (player == null || player != recipient || !player.isAlive() || player.isSpectator()) {
            recipient = null;
            return;
        }
        LeapMotion.apply(player, state.gravity(), state.velocity());
        recipient = null;
    }
}
