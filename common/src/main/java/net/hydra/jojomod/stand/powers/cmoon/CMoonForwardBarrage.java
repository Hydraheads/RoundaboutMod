package net.hydra.jojomod.stand.powers.cmoon;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class CMoonForwardBarrage {
    public static final float HIT_REACH = 2.7F;
    public static final float RUSH_REACH = 15.0F;
    private static final double TRAVEL_RANGE = 10.0;
    private static final double DRIFT_SPEED = 0.0075;
    private Phase phase = Phase.IDLE;

    public void queue() {
        phase = Phase.QUEUED;
    }

    public boolean takeQueued() {
        if (phase != Phase.QUEUED) return false;
        phase = Phase.IDLE;
        return true;
    }

    public boolean active() {
        return phase == Phase.ADVANCING || phase == Phase.DRIFTING;
    }

    public boolean stopAdvancing() {
        if (phase != Phase.ADVANCING) return false;
        phase = Phase.DRIFTING;
        return true;
    }

    public boolean reset() {
        boolean detached = active();
        phase = Phase.IDLE;
        return detached;
    }

    public void start(LivingEntity user, CMoonEntity stand) {
        phase = Phase.ADVANCING;
        stand.setOffsetType(OffsetIndex.LOOSE);
        Vec3 direction = user.getLookAngle();
        Vec3 eyeOffset = stand.getEyePosition().subtract(stand.position());
        Vec3 start = user.position().add(0, .2, 0).add(eyeOffset);
        Vec3 end = start.add(direction.scale(2));
        // Trace at the stand's eye height so the initial lunge stops before walls
        BlockHitResult hit = user.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, stand));
        if (hit.getType() != HitResult.Type.MISS) {
            double distance = Math.max(0, start.distanceTo(hit.getLocation()) - stand.getBbWidth() * .4);
            end = start.add(direction.scale(distance));
        }
        stand.setPos(end.subtract(eyeOffset));
        stand.setDeltaMovement(Vec3.ZERO);
        Vec3 aim = RotationUtil.vecWorldToPlayer(direction, GravityAPI.getGravityDirection(stand));
        float yaw = aim.horizontalDistanceSqr() < 1.0E-6 ? user.getYHeadRot() % 360
                : (float) (Math.atan2(-aim.x, aim.z) * Mth.RAD_TO_DEG);
        stand.setYRot(yaw);
        stand.setYHeadRot(yaw);
        stand.setYBodyRot(yaw);
        stand.yRotO = yaw;
        stand.yHeadRotO = yaw;
        stand.yBodyRotO = yaw;
        float pitch = (float) (-Math.atan2(aim.y, aim.horizontalDistance()) * Mth.RAD_TO_DEG);
        stand.setXRot(pitch);
        stand.xRotO = pitch;
    }

    public boolean move(LivingEntity user, CMoonEntity stand) {
        double speed = phase == Phase.ADVANCING ? Balance.FORWARD_SPEED : DRIFT_SPEED;
        stand.setPos(stand.getPosition(1).add(stand.getForward().scale(speed)));
        return !stand.isTechnicallyInWall() && stand.position().distanceTo(user.position()) <= TRAVEL_RANGE;
    }

    private enum Phase {
        IDLE,
        QUEUED,
        ADVANCING,
        DRIFTING
    }
}
