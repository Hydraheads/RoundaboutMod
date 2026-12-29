package net.hydra.jojomod.util.gravity.cmoon;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public record PilotGravitySync(int stand, Direction direction, Vec3 position, Vec3 velocity, int slowTicks) {
}
