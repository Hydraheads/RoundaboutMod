package net.hydra.jojomod.util.cmoon;

import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.core.*;
import net.minecraft.world.phys.*;

public final class SurfacePlacement {
    private SurfacePlacement() {}

    public static List<Vec3> candidates(
            List<BlockPos> blocks, BlockPos hit, Direction face, Vec3 observer, double halfWidth) {
                AABB bounds = new AABB(blocks.get(0));
                for (BlockPos block : blocks) bounds = bounds.minmax(new AABB(block));
                Vec3 center = Vec3.atCenterOf(hit);
                double gap = halfWidth + .15;
                List<Vec3> result = new ArrayList<>();
                double y = face == Direction.UP ? hit.getY() + 1.01
                        : face == Direction.DOWN ? hit.getY() - 2.15 : hit.getY();
                if (face.getAxis().isHorizontal()) {
                    double x = face == Direction.EAST ? bounds.maxX + gap
                            : face == Direction.WEST ? bounds.minX - gap : center.x;
                    double z = face == Direction.SOUTH ? bounds.maxZ + gap
                            : face == Direction.NORTH ? bounds.minZ - gap : center.z;
                    result.add(new Vec3(x, y, z));
                }
                for (double extra : new double[] {0, .3}) {
                    result.add(new Vec3(bounds.minX - gap - extra, y, center.z));
                    result.add(new Vec3(bounds.maxX + gap + extra, y, center.z));
                    result.add(new Vec3(center.x, y, bounds.minZ - gap - extra));
                    result.add(new Vec3(center.x, y, bounds.maxZ + gap + extra));
                }
                result.sort(
                        Comparator.comparingDouble(v -> v.distanceToSqr(center) + .15 * v.distanceToSqr(observer)));
                return result;
            }

    public static boolean outsideColumns(Vec3 feet, List<BlockPos> blocks, double halfWidth) {
        for (BlockPos block : blocks) {
            if (feet.x + halfWidth > block.getX() && feet.x - halfWidth < block.getX() + 1
                    && feet.z + halfWidth > block.getZ() && feet.z - halfWidth < block.getZ() + 1) return false;
        }
        return true;
    }

    public static Vec3 find(CMoonEntity stand, List<BlockPos> blocks, BlockPos hit, Direction face, Vec3 observer) {
        double scale = Mechanics.standScale(stand.getSizePercent(), stand.isBaby());
        double halfWidth = Math.max(.85, .85 * scale);
        List<Vec3> positions = candidates(blocks, hit, face, observer, halfWidth);
        int maxRise = face == Direction.DOWN ? 0 : 1;
        for (int rise = 0; rise <= maxRise; rise++) {
            for (Vec3 raw : positions) {
                double offset = face == Direction.DOWN ? -Math.max(0, 2.05 * scale - 2.05) : rise;
                Vec3 candidate = raw.add(0, offset, 0);
                AABB body = new AABB(candidate.x - halfWidth, candidate.y + .05, candidate.z - halfWidth,
                        candidate.x + halfWidth, candidate.y + Math.max(2.05, 2.05 * scale), candidate.z + halfWidth);
                if (stand.level().noCollision(stand, body)) return candidate;
            }
        }
        return null;
    }
}
