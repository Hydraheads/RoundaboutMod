package net.hydra.jojomod.client.models.cmoon;

import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.Direction;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public final class FlightOrientation {
    private FlightOrientation() {}

    public static Quaternionf correction(Quaternionfc renderedRotation, Direction flightGravity) {
        return new Quaternionf(renderedRotation).invert().mul(RotationUtil.getCameraRotationQuaternion(flightGravity));
    }

    public static Quaternionf correction(Direction renderedGravity, Direction flightGravity) {
        return new Quaternionf(RotationUtil.getWorldRotationQuaternion(renderedGravity))
                .mul(RotationUtil.getCameraRotationQuaternion(flightGravity));
    }
}
