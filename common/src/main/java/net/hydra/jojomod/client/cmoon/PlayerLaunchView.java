package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.util.gravity.cmoon.PlayerLaunch;
import net.hydra.jojomod.networking.cmoon.PlayerLaunchSync;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class PlayerLaunchView {
    private static LocalPlayer target;
    private static int remaining;

    public static void accept(PlayerLaunchSync state) {
        var player = Minecraft.getInstance().player;
        if (player == null || player.getId() != state.entity()) return;
        target = player;
        remaining = state.ticks();
        ((IGravityEntity) player).roundabout$setGravityDirection(state.direction());
        ((IGravityEntity) player).roundabout$applyGravityChange();
        GravityAPI.setWorldVelocity(player, state.velocity());
        if (remaining > 0) player.setOnGround(false);
    }

    public static void tick() {
        if (remaining <= 0) return;
        if (target == null || target != Minecraft.getInstance().player || !target.isAlive()) {
            remaining = 0;
            target = null;
            return;
        }
        PlayerLaunch.limit(target);
        remaining--;
    }
}
