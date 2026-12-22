package net.hydra.jojomod.entity.paintings;

import net.hydra.jojomod.event.powers.SpinUser;
import net.hydra.jojomod.mixin.SpinUserEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.Validate;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public abstract class SpinPainting extends RoundaboutPainting {
    private static final double STARE_RANGE = 8.0D;
    private static final int REQUIRED_STARE_TICKS = 80; // 4 seconds

    private final Map<UUID, Integer> stareTicks = new HashMap<>();

    protected SpinPainting(EntityType<? extends RoundaboutPainting> type, Level level) {
        super(type, level);
    }

    protected SpinPainting(EntityType<? extends RoundaboutPainting> type, Level level, BlockPos pos) {
        super(type, level, pos);
    }

    protected SpinPainting(EntityType<? extends SpinPainting> type, Level level, BlockPos pos, Direction direction) {
        super(type, level, pos);
        this.setDirection(direction);
    }

    @Override
    public void setDirection(Direction $$0) {
        Validate.notNull($$0);
        Validate.isTrue($$0.getAxis().isHorizontal());
        this.direction = $$0;
        this.setYRot((float)(this.direction.get2DDataValue() * 90));
        this.yRotO = this.getYRot();
        this.recalculateBoundingBox();
    }

    @Override
    public abstract int getWidth();

    @Override
    public abstract int getHeight();

    protected boolean canGainSpin(ServerPlayer player) {
        return !((SpinUser) player).roundabout$hasSpin();
    }

    protected void onFinishedStaring(ServerPlayer player) {
        ((SpinUser) player).roundabout$setHasSpin(true);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            return;
        }

        for (ServerPlayer player : this.level().getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(STARE_RANGE))) {
            UUID id = player.getUUID();
            if (canGainSpin(player) && isPlayerStaringAtFront(player)) {
                int ticks = this.stareTicks.getOrDefault(id, 0) + 1;
                if (ticks >= REQUIRED_STARE_TICKS) {
                    this.stareTicks.remove(id);
                    onFinishedStaring(player);
                } else {
                    this.stareTicks.put(id, ticks);
                }
            } else {
                this.stareTicks.remove(id);
            }
        }

        if (!this.stareTicks.isEmpty() && this.level().getServer() != null) {
            Iterator<UUID> it = this.stareTicks.keySet().iterator();
            while (it.hasNext()) {
                ServerPlayer player = this.level().getServer().getPlayerList().getPlayer(it.next());
                if (player == null || player.level() != this.level() || player.distanceToSqr(this) > STARE_RANGE * STARE_RANGE) {
                    it.remove();
                }
            }
        }
    }

    private boolean isPlayerStaringAtFront(ServerPlayer player) {
        if (player.isSpectator() || !player.isAlive()) {
            return false;
        }

        Vec3 eyePos = player.getEyePosition();
        Vec3 paintingCenter = this.getBoundingBox().getCenter();
        Vec3 frontNormal = Vec3.atLowerCornerOf(this.direction.getNormal());

        if (eyePos.subtract(paintingCenter).dot(frontNormal) <= 0.0D) {
            return false;
        }

        Vec3 reachEnd = eyePos.add(player.getLookAngle().scale(STARE_RANGE));
        Optional<Vec3> boxHit = this.getBoundingBox().inflate(0.15D).clip(eyePos, reachEnd);
        if (boxHit.isEmpty()) {
            return false;
        }

        BlockHitResult blockHit = this.level().clip(new ClipContext(
                eyePos,
                boxHit.get(),
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        ));
        return blockHit.getType() == HitResult.Type.MISS;
    }
}