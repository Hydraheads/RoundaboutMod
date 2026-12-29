package net.hydra.jojomod.client.models.cmoon;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.minecraft.util.Mth;

public final class FirstPersonAim {
    private int entity = Integer.MIN_VALUE, gravity = -1;
    private long previous;
    private boolean initialized;
    private float yaw, pitch;

    public boolean update(int entity, int gravity, float targetYaw, float targetPitch, long now) {
        if (!Float.isFinite(targetYaw) || !Float.isFinite(targetPitch)) return false;
        targetPitch = Mth.clamp(targetPitch, -90, 90);
        double seconds = initialized ? (now - previous) / 1_000_000_000.0 : 0;
        if (!initialized || this.entity != entity || this.gravity != gravity || seconds < 0 || seconds > .25) {
            yaw = targetYaw;
            pitch = targetPitch;
        } else {
            float blend = (float) -Math.expm1(-seconds / .025);
            yaw += Mth.wrapDegrees(targetYaw - yaw) * blend;
            pitch += (targetPitch - pitch) * blend;
        }
        this.entity = entity;
        this.gravity = gravity;
        previous = now;
        initialized = true;
        return true;
    }

    public float relativeYaw(float renderedBodyYaw) {
        return Mth.wrapDegrees(yaw - renderedBodyYaw);
    }

    public float pitch() {
        return pitch;
    }

    public void reset() {
        initialized = false;
    }

    public static boolean supports(int animation) {
        return switch (animation) {
            case StandEntity.IDLE, StandEntity.FIRST_PUNCH, StandEntity.SECOND_PUNCH, StandEntity.THIRD_PUNCH,
                    StandEntity.BLOCK, StandEntity.BARRAGE_CHARGE, StandEntity.BARRAGE, StandEntity.BARRAGE_FINISHER,
                    StandEntity.MINING_BARRAGE, StandEntity.FINAL_ATTACK_WINDUP, StandEntity.FINAL_ATTACK,
                    CMoonEntity.PILOT_STRIKE -> true;
            default -> false;
        };
    }
}
