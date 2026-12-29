package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public final class FlightPlacement {
    private FlightPlacement() {}

    public static Vec3 origin(Vec3 eye, Direction gravity) {
        return eye.add(RotationUtil.vecPlayerToWorld(0, -.12, 0, gravity));
    }
}
