package net.hydra.jojomod.stand.powers.cmoon;

import net.hydra.jojomod.entity.cmoon.GravityGlyph;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.util.cmoon.SurfaceRaycast;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

public final class TerrainInversion {
    private final List<PendingLift> pending = new ArrayList<>();

    @Nullable
    public Lift prepare(LivingEntity user, LivingEntity source, boolean piloting, boolean large) {
        if (!(user.level() instanceof ServerLevel level)) return null;
        BlockHitResult hit = SurfaceRaycast.trace(source, piloting ? Balance.PILOT_REACH : 6);
        if (hit.getType() != HitResult.Type.BLOCK) return null;
        BlockPos hitPos = hit.getBlockPos();
        Direction face = hit.getDirection();
        List<BlockPos> positions = new ArrayList<>();
        positions.add(hitPos);
        if (large) {
            Direction right = face.getAxis().isHorizontal() ? Direction.UP : Direction.fromYRot(source.getYRot()).getClockWise();
            Direction other = face.getAxis().isHorizontal() ? face.getClockWise() : right.getClockWise();
            positions.add(hitPos.relative(right));
            positions.add(hitPos.relative(other));
            positions.add(hitPos.relative(right).relative(other));
        }
        List<BlockPos> valid = new ArrayList<>();
        Set<BlockPos> structures = new HashSet<>();
        for (BlockPos pos : positions) {
            if (piloting && Vec3.atCenterOf(pos).distanceTo(source.position()) > 3.25) continue;
            if (InvertedBlock.canSurfaceInvert(user, pos) && structures.add(InvertedBlock.distortionOrigin(level, pos))) {
                valid.add(pos);
            }
        }
        if (valid.isEmpty()) return null;

        int ticks = large ? 20 : 10;
        List<UUID> markers = new ArrayList<>();
        for (BlockPos pos : valid) {
            GravityGlyph marker = GravityGlyph.terrain(level, pos, face, ticks);
            if (marker != null) markers.add(marker.getUUID());
        }
        Direction gravity = GravityAPI.getGravityDirection(source);
        Direction rise = gravity.getAxis().isHorizontal() && face == gravity.getOpposite() ? face : Direction.UP;
        Lift lift = new Lift(valid, hitPos, large, face, rise, source.getY());
        pending.add(new PendingLift(lift, level, markers, ticks));
        return lift;
    }

    public void tick(ServerLevel level, Consumer<Lift> impact) {
        var iterator = pending.iterator();
        while (iterator.hasNext()) {
            PendingLift item = iterator.next();
            if (item.level != level) {
                iterator.remove();
                item.discardMarkers();
            } else if (--item.ticks == 0) {
                iterator.remove();
                item.discardMarkers();
                impact.accept(item.lift);
            }
        }
    }

    public void clear() {
        pending.forEach(PendingLift::discardMarkers);
        pending.clear();
    }

    public record Lift(List<BlockPos> positions, BlockPos hit, boolean large, Direction face, Direction rise, double casterY) {}

    private static final class PendingLift {
        private final Lift lift;
        private final ServerLevel level;
        private final List<UUID> markers;
        private int ticks;

        PendingLift(Lift lift, ServerLevel level, List<UUID> markers, int ticks) {
            this.lift = lift;
            this.level = level;
            this.markers = markers;
            this.ticks = ticks;
        }

        void discardMarkers() {
            for (UUID id : markers) {
                Entity marker = level.getEntity(id);
                if (marker != null) marker.discard();
            }
        }
    }
}
