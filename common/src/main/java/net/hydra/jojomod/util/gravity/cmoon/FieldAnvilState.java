package net.hydra.jojomod.util.gravity.cmoon;

import net.minecraft.core.Direction;
import org.joml.Quaternionf;

public interface FieldAnvilState {
    Direction cmoon$fieldDirection();

    void cmoon$setFieldDirection(Direction direction);

    Quaternionf cmoon$fieldRotation(float partialTick);
}
