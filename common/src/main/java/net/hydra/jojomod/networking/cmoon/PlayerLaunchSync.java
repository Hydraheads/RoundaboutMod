package net.hydra.jojomod.networking.cmoon;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public record PlayerLaunchSync(int entity, Direction direction, int ticks, Vec3 velocity) {
}
