package net.hydra.jojomod.networking.cmoon;

import java.util.UUID;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public record LeapSync(UUID player, Direction gravity, Vec3 velocity) {
}
