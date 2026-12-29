package net.hydra.jojomod.client.models.cmoon;

import java.util.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

final class ModelPose {
    private record Bone(float x, float y, float z, Quaternionf rotation, float sx, float sy, float sz) {}

    private final List<Bone> bones = new ArrayList<>();

    static ModelPose capture(ModelPart root) {
        var pose = new ModelPose();
        root.getAllParts().forEach(p -> pose.bones.add(new Bone(p.x, p.y, p.z,
                new Quaternionf().rotationZYX(p.zRot, p.yRot, p.xRot), p.xScale, p.yScale, p.zScale)));
        return pose;
    }

    static void mix(ModelPart root, ModelPose from, float amount) {
        float t = Mth.clamp(amount, 0, 1);
        var parts = root.getAllParts().toList();
        for (int i = 0; i < parts.size(); i++) {
            var p = parts.get(i);
            var b = from.bones.get(i);
            p.x = Mth.lerp(t, b.x, p.x);
            p.y = Mth.lerp(t, b.y, p.y);
            p.z = Mth.lerp(t, b.z, p.z);
            var q = new Quaternionf(b.rotation).slerp(new Quaternionf().rotationZYX(p.zRot, p.yRot, p.xRot), t)
                    .normalize();
            p.xRot = (float) Math.atan2(2 * (q.w * q.x + q.y * q.z), 1 - 2 * (q.x * q.x + q.y * q.y));
            p.yRot = (float) Math.asin(Mth.clamp(2 * (q.w * q.y - q.z * q.x), -1, 1));
            p.zRot = (float) Math.atan2(2 * (q.w * q.z + q.x * q.y), 1 - 2 * (q.y * q.y + q.z * q.z));
            p.xScale = Mth.lerp(t, b.sx, p.xScale);
            p.yScale = Mth.lerp(t, b.sy, p.yScale);
            p.zScale = Mth.lerp(t, b.sz, p.zScale);
        }
    }
}
