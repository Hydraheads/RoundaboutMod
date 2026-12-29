package net.hydra.jojomod.client.models.heaven;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.minecraft.client.Minecraft;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class GreenBabyFusionPose {
    private static final Rig RIG = new Rig();
    private static final float ARM_PIVOT_X = 4.5F;
    private static final float ARM_PIVOT_Y = 3;
    private static final float BABY_PIVOT_Y = 9;
    private static final long CARRY_TRANSITION_MILLIS = 750;

    private GreenBabyFusionPose() {}

    private static long time(Player player) {
        return (long) (HeavenFusionTiming.animationAge(player, Minecraft.getInstance().getFrameTime()) * 50);
    }

    public static void apply(Player player, PlayerModel<?> model) {
        long time = time(player);
        RIG.sample(time);
        Matrix4f root = playerRoot();

        pose(model.head, new Matrix4f(root), RIG.bone("head"), 0, 0, 0);
        model.hat.copyFrom(model.head);

        Matrix4f torso = torso(root);
        pose(model.body, new Matrix4f(torso), null, 0, 0, 0);
        pose(model.rightArm, new Matrix4f(torso), RIG.bone("right_arm"), -ARM_PIVOT_X, ARM_PIVOT_Y, 0);
        pose(model.leftArm, torso, RIG.bone("left_arm"), ARM_PIVOT_X, ARM_PIVOT_Y, 0);
        pose(model.rightLeg, new Matrix4f(root), RIG.bone("right_leg"), -2.1F, 12, 0);
        pose(model.leftLeg, root, RIG.bone("left_leg"), 2, 12, 0);
        model.jacket.copyFrom(model.body);
        model.rightSleeve.copyFrom(model.rightArm);
        model.leftSleeve.copyFrom(model.leftArm);
        model.rightPants.copyFrom(model.rightLeg);
        model.leftPants.copyFrom(model.leftLeg);

        boolean opening = player instanceof AbstractClientPlayer && !player.isInvisible()
                && time >= HeavenFusionTiming.BITE_TICK * 50;
        model.leftArm.skipDraw = opening;
        model.leftSleeve.skipDraw = opening;
    }

    private static Matrix4f playerRoot() {
        Matrix4f root = new Matrix4f().translation(0, 24, 0);
        transform(root, RIG.bone("player"));
        return root.translate(0, -24, 0);
    }

    private static Matrix4f torso(Matrix4f root) {
        Matrix4f torso = new Matrix4f(root).translate(0, 11, 0);
        transform(torso, RIG.bone("body"));
        return torso.translate(0, -11, 0);
    }

    public static Vec3 bitePosition(AbstractClientPlayer player, boolean firstPerson, float age) {
        RIG.sample((long) (age * 50));
        Matrix4f arm = boneTransform(torso(playerRoot()), RIG.bone("left_arm"), ARM_PIVOT_X, ARM_PIVOT_Y, 0);
        Vector3f bite = arm.transformPosition(new Vector3f("slim".equals(player.getModelName()) ? 1 : 1.5F, 4, 0));
        if (firstPerson) {
            var camera = Minecraft.getInstance().gameRenderer.getMainCamera();
            bite.set(bite.x / 16, -bite.y / 16 - 0.03F, 0.19F - bite.z / 16).rotate(camera.rotation());
            return camera.getPosition().add(bite.x, bite.y, bite.z);
        }
        Vec3 offset = new Vec3(-bite.x / 16, 1.501F - bite.y / 16, bite.z / 16).scale(0.9375F);
        return player.position().add(offset.yRot((180 - player.yBodyRot) * Mth.DEG_TO_RAD));
    }

    private static void pose(ModelPart part, Matrix4f parent, ModelPart motion, float x, float y, float z) {
        PartPose initial = part.getInitialPose();
        Matrix4f bone = boneTransform(parent, motion, x, y, z);
        Vector3f pivot = bone.transformPosition(new Vector3f(initial.x - x, initial.y - y, initial.z - z));
        Vector3f angles = bone.getEulerAnglesZYX(new Vector3f());
        part.setPos(pivot.x, pivot.y, pivot.z);
        part.setRotation(angles.x, angles.y, angles.z);
    }

    private static Matrix4f boneTransform(Matrix4f parent, ModelPart motion, float x, float y, float z) {
        parent.translate(x, y, z);
        if (motion != null) {
            transform(parent, motion);
        }
        return parent;
    }

    private static void transform(Matrix4f transform, ModelPart motion) {
        transform.translate(motion.x, motion.y, motion.z).rotateZYX(motion.zRot, motion.yRot, motion.xRot);
    }

    public static void renderBaby(Player player, PlayerModel<?> model, boolean slim, PoseStack pose,
            MultiBufferSource buffers, int light) {
        long time = time(player);
        RIG.sample(time);
        if (model.leftArm.skipDraw && player instanceof AbstractClientPlayer client) {
            float progress = Mth.clamp((time / 50.0F - HeavenFusionTiming.BITE_TICK) / 2.5F, 0, 1);
            GreenBabyFusionArm.render(model.leftArm, slim, client.getSkinTextureLocation(),
                    65 * Mth.DEG_TO_RAD * progress, pose, buffers, light);
        }
        ModelPart motion = RIG.bone("baby_mount");
        Vector3f origin = new Vector3f(motion.x, motion.y, motion.z);
        Quaternionf rotation = new Quaternionf().rotationZYX(motion.zRot, motion.yRot, motion.xRot);
        float scale = GreenBabyCarry.BABY_SCALE;
        if (time < CARRY_TRANSITION_MILLIS) {
            var carry = GreenBabyCarry.mount(model, slim);
            Vector3f carryPivot = carry.rotation().transform(new Vector3f(0, -BABY_PIVOT_Y * scale, 0)).add(carry.origin());
            Quaternionf carryRotation = new Quaternionf(carry.rotation()).rotateZYX(
                    -251.3234F * Mth.DEG_TO_RAD, -74.2068F * Mth.DEG_TO_RAD, 176.9819F * Mth.DEG_TO_RAD);
            float blend = time / (float) CARRY_TRANSITION_MILLIS;
            origin = carryPivot.lerp(origin, blend);
            rotation = carryRotation.slerp(rotation, blend);
        }
        pose.pushPose();
        pose.translate(origin.x / 16, origin.y / 16, origin.z / 16);
        pose.mulPose(rotation);
        pose.scale(scale, scale, scale);
        pose.translate(0, BABY_PIVOT_Y / 16, 0);
        GreenBabyModel.INSTANCE.render(pose, buffers, light, OverlayTexture.NO_OVERLAY, GreenBabyFusionAnimation.BABY, time);
        pose.popPose();
    }

    private static final class Rig extends HierarchicalModel<Entity> {
        private final ModelPart root;
        private final Vector3f animationCache = new Vector3f();

        private Rig() {
            MeshDefinition mesh = new MeshDefinition();
            for (String bone : GreenBabyFusionAnimation.PLAYER.boneAnimations().keySet()) {
                mesh.getRoot().addOrReplaceChild(bone, CubeListBuilder.create(), PartPose.ZERO);
            }
            root = mesh.getRoot().bake(64, 64);
        }

        private ModelPart bone(String name) {
            return root.getChild(name);
        }

        private void sample(long time) {
            root.getAllParts().forEach(ModelPart::resetPose);
            KeyframeAnimations.animate(this, GreenBabyFusionAnimation.PLAYER, time, 1, animationCache);
        }

        @Override
        public ModelPart root() {
            return root;
        }

        @Override
        public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                float netHeadYaw, float headPitch) {}
    }
}
