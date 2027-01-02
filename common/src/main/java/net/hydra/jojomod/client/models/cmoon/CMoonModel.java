package net.hydra.jojomod.client.models.cmoon;

import net.hydra.jojomod.client.models.cmoon.animations.ActionAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.AuthorAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.ControlAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.DashAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.FinalStrikeAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.FlightAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.GuardWalkAnimation;
import net.hydra.jojomod.client.models.cmoon.animations.LocomotionAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.UltimateAnimations;
import net.hydra.jojomod.client.models.cmoon.animations.UltimatePoseAnimations;
import net.minecraft.world.entity.AnimationState;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Optional;
import net.hydra.jojomod.client.WhitesnakeControlClient;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.client.models.stand.animations.KillerQueenAnimations;
import net.hydra.jojomod.client.models.stand.animations.StandAnimations;
import net.hydra.jojomod.util.cmoon.animation.AuthorTiming;
import net.hydra.jojomod.util.cmoon.animation.ControlAnimationRules;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.minecraft.client.Minecraft;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class CMoonModel extends StandModel<CMoonEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation("roundabout", "c_moon"), "main");
    public static final ModelLayerLocation ULTIMATE_LAYER = new ModelLayerLocation(
            new ResourceLocation("roundabout", "c_moon_ultimate_requiem"), "main");
    public static final ModelLayerLocation DEIMOS_LAYER = new ModelLayerLocation(
            new ResourceLocation("roundabout", "c_moon_deimos"), "main");
    private final boolean ultimate, deimos;
    private final ModelPart leftArm, rightArm, leftLeg, rightLeg;
    private boolean firstPerson, authoredEffects, charging, barraging;
    private CMoonModel strikeGhost;
    private float strikeTicks = -1;
    private boolean strikeRemote;
    private float opacity = 1, controlHeadYaw, controlHeadPitch, barrageAimPitch;

    public CMoonModel(ModelPart root) {
        this(root, false);
    }

    public CMoonModel(ModelPart root, boolean ultimate) {
        this(root, ultimate, false);
    }

    public CMoonModel(ModelPart root, boolean ultimate, boolean deimos) {
        this.deimos = deimos;
        this.ultimate = ultimate;
        stand = root.getChild("stand");
        ModelPart s = stand.getChild("stand2");
        head = s.getChild("head");
        body = s.getChild("body");
        ModelPart b = body.getChild("body2"), chest = b.getChild("torso").getChild("upper_chest");
        leftArm = (ultimate ? chest.getChild("left_side") : chest).getChild("left_arm");
        rightArm = (ultimate ? chest.getChild("right_side") : chest).getChild("right_arm");
        leftHand = leftArm.getChild("lower_left_arm");
        rightHand = rightArm.getChild("lower_right_arm");
        leftLeg = b.getChild("legs").getChild("left_leg");
        rightLeg = b.getChild("legs").getChild("right_leg");
        viewVisibility(false);
    }

    public static LayerDefinition layer() {
        return AuthorModelMesh.layer();
    }

    @Override
    public Optional<ModelPart> getAnyDescendantWithName(String name) {
        return name.equals("stand") ? Optional.of(stand) : super.getAnyDescendantWithName(name);
    }

    public static boolean firstPersonView(CMoonEntity e) {
        var mc = Minecraft.getInstance();
        boolean actualPilot = e.getUser() != null && ((StandUser) e.getUser()).roundabout$getStandPowers().isPiloting();
        return !e.getDisplay() && e.getAnimation() != CMoonEntity.FLOAT && e.getAnimation() != CMoonEntity.FLOAT_HIT
                && mc.screen == null && Mechanics.firstPersonArms(e.getUser() == mc.player, actualPilot,
                e.isAutoModeActive(), e.isRetreatActive(), mc.options.getCameraType().isFirstPerson(), e.mode());
    }

    public void viewVisibility(boolean fp) {
        firstPerson = fp;
        head.visible = !fp;
        ModelPart b = body.getChild("body2"), torso = b.getChild("torso");
        torso.getChild("upper_chest").getChild("upper_chest_only").visible = !fp;
        torso.getChild("lower_chest").visible = !fp;
        b.getChild("legs").visible = !fp;
        stand.getChild("stand2").getChild("BAM").visible = false;
    }

    public void authorPose(AnimationDefinition clip, float seconds) {
        if (deimos && clip == AuthorAnimations.BARRAGE) clip = DeimosModelMesh.BARRAGE;
        if (ultimate) clip = UltimateAnimations.forClip(clip);
        strikeTicks = -1;
        stand.getAllParts().forEach(ModelPart::resetPose);
        viewVisibility(firstPerson);
        KeyframeAnimations.animate(this, clip, (long) Math.ceil(Math.max(0, seconds) * 1000.0), 1, new Vector3f());
        ModelPart bam = stand.getChild("stand2").getChild("BAM");
        authoredEffects = false;
        String[] arms = ultimate ? new String[] {
                "RightArmBAM", "RightArmBAM2", "RightArmBAM3", "RightArmBAM4", "RightArmBAM5", "RightArmBAM6", "RightArmBAM7", "RightArmBAM8",
                "LeftArmBAM", "LeftArmBAM2", "LeftArmBAM3", "LeftArmBAM4", "LeftArmBAM5", "LeftArmBAM6", "LeftArmBAM7", "LeftArmBAM8"
        } : AuthorTiming.BAM_NAMES;
        for (String name : arms) {
            ModelPart arm = bam.getChild(name);
            arm.visible = clip.boneAnimations().containsKey(name) && Math.abs(arm.xScale) > .001f
                    && Math.abs(arm.yScale) > .001f && Math.abs(arm.zScale) > .001f;
            authoredEffects |= arm.visible;
        }
        bam.visible = false;
    }

    public void controlPose(int clip, float seconds) {
        var animation = switch (clip) {
            case 0 -> ControlAnimations.IDLE_2;
            case 1 -> ControlAnimations.COMBO_1;
            case 2 -> ControlAnimations.COMBO_2;
            case 3 -> ControlAnimations.COMBO_3;
            default -> throw new IllegalArgumentException("Unknown control clip " + clip);
        };
        authorPose(animation, clip == 0 ? seconds : Math.min(seconds, animation.lengthInSeconds()));
    }

    public void aimControlFirstPerson(float yaw, float pitch, float eyeHeight, float scale) {
        if (!firstPerson || !Float.isFinite(yaw) || !Float.isFinite(pitch) || !Float.isFinite(eyeHeight)
                || !Float.isFinite(scale) || scale <= 0) return;
        float heading = Mth.wrapDegrees(yaw) * Mth.DEG_TO_RAD;
        float angle = Mth.clamp(pitch, -90, 90) * Mth.DEG_TO_RAD;
        if (angle == 0 && heading == 0) return;

        float eyeY = 16 * (1.501f - eyeHeight / scale);
        var aim = new Quaternionf().rotationY(heading).rotateX(angle);
        var offset = aim.transform(new Vector3f(stand.x, stand.y - eyeY, stand.z));
        stand.setPos(offset.x, eyeY + offset.y, offset.z);
        var orientation = aim.rotateZYX(stand.zRot, stand.yRot, stand.xRot).normalize();
        float qx = orientation.x, qy = orientation.y, qz = orientation.z, qw = orientation.w;
        stand.xRot = (float) Math.atan2(2 * (qw * qx + qy * qz), 1 - 2 * (qx * qx + qy * qy));
        stand.yRot = (float) Math.asin(Mth.clamp(2 * (qw * qy - qz * qx), -1, 1));
        stand.zRot = (float) Math.atan2(2 * (qw * qz + qx * qy), 1 - 2 * (qy * qy + qz * qz));
    }

    public void aimOrdinaryInversion(float yaw, float pitch) {
        if (!Float.isFinite(yaw) || !Float.isFinite(pitch)) return;
        float heading = Mth.wrapDegrees(yaw) * Mth.DEG_TO_RAD;
        float angle = Mth.clamp(pitch, -90, 90) * Mth.DEG_TO_RAD;
        if (heading == 0 && angle == 0) return;
        var aim = new Quaternionf().rotationY(heading).rotateX(angle);
        float pivot = stand.getInitialPose().y;
        var offset = aim.transform(new Vector3f(stand.x, stand.y - pivot, stand.z));
        stand.setPos(offset.x, pivot + offset.y, offset.z);
        var orientation = aim.rotateZYX(stand.zRot, stand.yRot, stand.xRot).normalize();
        float x = orientation.x, y = orientation.y, z = orientation.z, w = orientation.w;
        stand.xRot = (float) Math.atan2(2 * (w * x + y * z), 1 - 2 * (x * x + y * y));
        stand.yRot = (float) Math.asin(Mth.clamp(2 * (w * y - z * x), -1, 1));
        stand.zRot = (float) Math.atan2(2 * (w * z + x * y), 1 - 2 * (y * y + z * z));
    }

    public void barragePose(float seconds, float pitch) {
        barragePose(AuthorAnimations.BARRAGE, seconds, pitch);
    }

    private void barragePose(AnimationDefinition clip, float seconds, float pitch) {
        authorPose(clip, seconds);
        var orientation = new Quaternionf().rotationX(Mth.clamp(pitch, -90, 90) * Mth.DEG_TO_RAD)
                .rotateZYX(stand.zRot, stand.yRot, stand.xRot);
        orientation.normalize();
        float x = orientation.x, y = orientation.y, z = orientation.z, w = orientation.w;
        stand.xRot = (float) Math.atan2(2 * (w * x + y * z), 1 - 2 * (x * x + y * y));
        stand.yRot = (float) Math.asin(Mth.clamp(2 * (w * y - z * x), -1, 1));
        stand.zRot = (float) Math.atan2(2 * (w * z + x * y), 1 - 2 * (y * y + z * z));
    }

    public void flightAuthorPose(boolean hit, float seconds, float pitch) {
        authorPose(hit ? FlightAnimations.FLOAT_HIT : FlightAnimations.FLOAT,
                hit ? Math.min(seconds, .45833f) : seconds);
        stand.xRot += Mth.clamp(pitch, -90, 90) * Mth.DEG_TO_RAD;
    }

    public void movementPose(int animation, float seconds) {
        var clip = switch (animation) {
            case CMoonEntity.DASH_BACKWARDS -> DashAnimations.DASH_BACKWARDS;
            case CMoonEntity.DASH_FORWARD -> ActionAnimations.DASH_FORWARD;
            case CMoonEntity.DASH_LEFT -> ActionAnimations.DASH_SIDE_LEFT;
            case CMoonEntity.DASH_RIGHT -> ActionAnimations.DASH_SIDE_RIGHT;
            case CMoonEntity.PILOT_JUMP -> ActionAnimations.JUMP;
            default -> throw new IllegalArgumentException("Unknown movement animation " + animation);
        };
        authorPose(clip, Math.max(0, Math.min(seconds, clip.lengthInSeconds())));
    }

    public void fieldPreparationPose(float seconds) {
        authorPose(ActionAnimations.GRAVITY_FIELD, Math.max(0, Math.min(1.5f, seconds)));
    }

    public void chargePose(float ticks) {
        authorPose(AuthorAnimations.COUNTER, AuthorTiming.counter(ticks));
    }

    public void surfacePose(float ticks, boolean large) {
        authorPose(AuthorAnimations.GRAVITY_CHANGE, AuthorTiming.surface(ticks, large));
    }

    public void pilotStrikePose(float ticks) {
        authorPose(AuthorAnimations.GRAVITY_PUNCH, AuthorTiming.pilot(ticks));
    }

    public void releasedStrikePose(float ticks, boolean remote) {
        authorPose(remote ? AuthorAnimations.GRAVITY_PUNCH : FinalStrikeAnimations.CRUSH,
                AuthorTiming.releasedStrike(ticks, remote));
        stand.z -= 16 * AuthorTiming.strikeAdvance(ticks, remote);
        strikeTicks = ticks;
        strikeRemote = remote;
        authoredEffects = AuthorTiming.strikeEchoStrength(ticks) > 0;
    }

    private void limitStrikeAdvance(CMoonEntity e, float ticks) {
        float scale = Mechanics.standScale(e.getSizePercent(), e.isBaby(), firstPerson);
        float desired = AuthorTiming.strikeAdvance(ticks, e.isRemoteControlled()) * scale;
        if (desired <= 0 || scale <= 0) return;
        var from = e.getEyePosition();
        var source = !e.isRemoteControlled() && e.getUser() != null ? e.getUser() : e;
        var to = from.add(source.getLookAngle().scale(desired + .18f));
        var hit = e.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, e));
        if (hit.getType() != HitResult.Type.MISS) {
            double allowed = Math.max(0, from.distanceTo(hit.getLocation()) - .18);
            stand.z += 16 * Math.max(0, desired - allowed) / scale;
        }
    }

    public void remoteKickPose(float ticks) {
        authorPose(KillerQueenAnimations.HeavyKick, Math.min(.125f, Math.max(0, ticks) * .8f / 20f));
    }

    public void remoteGuardPose(float seconds) {
        remoteGuardPose(seconds, 0, 0);
    }

    public void remoteGuardPose(float seconds, float walkSeconds, float moving) {
        authorPose(ControlAnimations.IDLE_2, seconds);
        var legs = body.getChild("body2").getChild("legs");
        var idle = ModelPose.capture(legs);
        authorPose(GuardWalkAnimation.CLIP, Math.max(0, walkSeconds));
        ModelPose.mix(legs, idle, Math.max(0, Math.min(1, moving)));
        var lowerBody = ModelPose.capture(legs);
        authorPose(StandAnimations.BLOCK, Math.min(seconds, .25f));
        ModelPose.mix(legs, lowerBody, 0);
    }

    @Override
    protected void animate(AnimationState state, AnimationDefinition clip, float age, float speed) {
        if (ultimate) {
            clip = UltimateAnimations.forClip(clip);
        }
        super.animate(state, clip, age, speed);
    }

    @Override
    public void animateIdles(CMoonEntity e, float age) {
        if (e.isRemoteControlled()) return;
        if (!ultimate || e.getAnimation() != StandEntity.IDLE || !(e.getUser() instanceof StandUser user)) {
            super.animateIdles(e, age);
            return;
        }

        int pose = user.roundabout$getIdlePos();
        if (pose == 35) {
            this.animate(e.ultimatePoseCapo, UltimatePoseAnimations.POSES[34], age, 1f);
            return;
        }

        AnimationState state = idlePoseState(e, pose);
        if (state == null || !state.isStarted()) return;
        AnimationDefinition clip = pose == 2 ? UltimateAnimations.IDLE
                : UltimatePoseAnimations.POSES[pose < 2 ? pose : pose - 1];
        this.animate(state, clip, age, 1f);
    }

    private static AnimationState idlePoseState(CMoonEntity e, int pose) {
        return switch (pose) {
            case 0 -> e.idleAnimationState;
            case 1 -> e.idleAnimationState2;
            case 2 -> e.idleAnimationState3;
            case 3 -> e.idleAnimationState4;
            case 4 -> e.idleAnimationStarPlat1;
            case 5 -> e.idleAnimationStarPlat2;
            case 6 -> e.idleAnimationMagRed1;
            case 7 -> e.idleAnimationMagRed2;
            case 8 -> e.idleAnimationTheWorld1;
            case 9 -> e.idleAnimationTheWorld2;
            case 10 -> e.idleAnimationKillerQueen1;
            case 11 -> e.idleAnimationKillerQueen2;
            case 12 -> e.idleAnimationPurpleHaze1;
            case 13 -> e.idleAnimationPurpleHaze2;
            case 14 -> e.idleAnimationKingCrimson1;
            case 15 -> e.idleAnimationKingCrimson2;
            case 16 -> e.idleAnimationWhiteSnake1;
            case 17 -> e.idleAnimationWhiteSnake2;
            case 18 -> e.idleAnimationDiverDown1;
            case 19 -> e.idleAnimationDiverDown2;
            case 20 -> e.idleAnimationD4C1;
            case 21 -> e.idleAnimationD4C2;
            case 22 -> e.idleAnimationSoftAndWet1;
            case 23 -> e.idleAnimationSoftAndWet2;
            case 24 -> e.idleAnimationKneel;
            case 25 -> e.idleAnimationBrave;
            case 26 -> e.idleAnimationReborn;
            case 27 -> e.idleAnimationPatriot;
            case 28 -> e.idleAnimationRelaxed;
            case 29 -> e.idleAnimationCrazyDiamond1;
            case 30 -> e.idleAnimationCrazyDiamond2;
            case 31 -> e.idleAnimationGoldenExperience1;
            case 32 -> e.idleAnimationGoldenExperience2;
            case 33 -> e.idleAnimationStickyFingers1;
            case 34 -> e.idleAnimationStickyFingers2;
            default -> null;
        };
    }

    public void setAlpha(float a) {
        super.setAlpha(a);
        opacity = a;
    }

    public void rotateStand(CMoonEntity e, ModelPart p, float delta) {
        if (e.isRemoteControlled()) {
            setStandRotations(0, 0, 0);
            e.setStandRotationX(0);
            e.setStandRotationY(0);
            e.setStandRotationZ(0);
        } else super.rotateStand(e, p, delta);
    }

    public void rotateBody(CMoonEntity e, ModelPart p, float delta) {
        if (e.isRemoteControlled()) {
            setBodyRotations(0, 0);
            e.setBodyRotationX(0);
            e.setBodyRotationY(0);
        } else super.rotateBody(e, p, delta);
    }

    public void rotateHead(CMoonEntity e, ModelPart p, float delta) {
        if (ultimate && e.getAnimation() == StandEntity.IDLE && e.getUser() instanceof StandUser user
                && user.roundabout$getIdlePos() == 2) return;
        if (!e.isRemoteControlled()) {
            super.rotateHead(e, p, delta);
            return;
        }
        if (e.blockAnimationState.isStarted() || e.barrageChargeAnimationState.isStarted()
                || e.barrageAnimationState.isStarted()
                || e.miningBarrageAnimationState.isStarted()) setHeadRotations(0, 0);
        else setHeadRotations(Mth.clamp(controlHeadPitch, -90, 90) * Mth.DEG_TO_RAD,
                Mth.clamp(Mth.wrapDegrees(controlHeadYaw), -85, 85) * Mth.DEG_TO_RAD);
    }

    public void flightPose(float pitch) {
        float look = Mth.clamp(pitch, -65, 65) * Mth.DEG_TO_RAD;
        ModelPart s = stand.getChild("stand2");
        s.xRot = (float) Math.PI / 2 + look;
        s.yRot = .08f;
        s.zRot = -.22f;
        s.z = 12;
        s.y = s.getInitialPose().y - 1;
        Quaternionf parent = new Quaternionf().rotationZYX(s.zRot, s.yRot, s.xRot);
        Matrix3f aimMatrix = parent.invert().mul(new Quaternionf().rotationX(look)).get(new Matrix3f());
        Vector3f aim = new Vector3f((float) Math.atan2(aimMatrix.m12(), aimMatrix.m22()),
                (float) Math.atan2(-aimMatrix.m02(), Math.hypot(aimMatrix.m00(), aimMatrix.m01())),
                (float) Math.atan2(aimMatrix.m01(), aimMatrix.m00()));
        ModelPart h = head.getChild("head2");
        h.xRot = aim.x;
        h.yRot = aim.y;
        h.zRot = aim.z;
        ModelPart b = body.getChild("body2");
        b.xRot = .16f;
        b.yRot = .08f;
        ModelPart waist = b.getChild("torso").getChild("lower_chest");
        waist.xRot = -.30f;
        waist.yRot = -.13f;
        waist.zRot = .10f;
        Vector3f hip = new Quaternionf().rotationZYX(waist.zRot, waist.yRot, waist.xRot)
                .transform(new Vector3f(0, 6, 0));
        ModelPart legs = b.getChild("legs");
        legs.setPos(waist.x + hip.x, waist.y + hip.y, waist.z + hip.z);
        legs.xRot = waist.xRot;
        legs.yRot = waist.yRot;
        legs.zRot = waist.zRot;
        rightArm.y -= 3f;
        rightArm.xRot = -3.12f;
        rightArm.yRot = .04f;
        rightArm.zRot = .10f;
        rightHand.xRot = -.08f;
        leftArm.xRot = .12f;
        leftArm.yRot = -.06f;
        leftArm.zRot = -.10f;
        leftHand.xRot = -.18f;
        leftHand.zRot = .03f;
        rightLeg.xRot = .24f;
        rightLeg.yRot = .06f;
        rightLeg.zRot = -.12f;
        rightLeg.getChild("lower_right_leg").xRot = .65f;
        leftLeg.xRot = -.38f;
        leftLeg.zRot = .18f;
        leftLeg.getChild("lower_left_leg").xRot = 1.05f;
    }

    public void controlledWalk(float swing, float amount, boolean sprinting) {
        if (amount <= .01f) return;
        float pace = sprinting ? .9f : .6662f, strength = Mth.clamp(amount, 0, 1) * (sprinting ? 1.15f : .85f);
        float right = Mth.cos(swing * pace) * strength, left = Mth.cos(swing * pace + (float) Math.PI) * strength;
        rightLeg.xRot += right;
        leftLeg.xRot += left;
        rightArm.xRot += left * .7f;
        leftArm.xRot += right * .7f;
    }

    public void locomotionPose(float idleSeconds, float motionSeconds, float moving, float running,
            boolean piloting, boolean crouching) {
        authorPose(ControlAnimations.IDLE_2, idleSeconds);
        var idle = ModelPose.capture(stand);
        authorPose(ultimate ? UltimateAnimations.WALK : LocomotionAnimations.WALK, motionSeconds);
        if (ultimate && !firstPerson) {
            var walk = ModelPose.capture(stand);
            authorPose(UltimateAnimations.RUN, motionSeconds);
            ModelPose.mix(stand, walk, running);
        } else if (!ultimate) {
            float stride = 1 + .35f * running;
            rightLeg.xRot *= stride;
            leftLeg.xRot *= stride;
            if (!firstPerson) {
                rightArm.xRot *= stride;
                leftArm.xRot *= stride;
            }
        }
        ModelPose.mix(stand, idle, moving);
        if (piloting) {
            ModelPart torso = body.getChild("body2").getChild("torso");
            torso.xRot = Mth.lerp(moving * .65f, torso.xRot, torso.getInitialPose().xRot);
            if (!ultimate && firstPerson) {
                torso.yRot = Mth.lerp(moving * .65f, torso.yRot, torso.getInitialPose().yRot);
            }
        }
        if (crouching) controlledCrouch();
        frameLocomotionFirstPerson(moving);
    }

    private void frameLocomotionFirstPerson(float moving) {
        if (!firstPerson) return;

        stand.y += 3f * moving;
        stand.z -= 4.25f * moving;
        leftArm.x *= 1.12f;
        rightArm.x *= 1.12f;
        leftArm.y += .65f;
        rightArm.y += .65f;
    }

    public void controlledCrouch() {
        ModelPart b = body.getChild("body2"), torso = b.getChild("torso"), legs = b.getChild("legs");
        torso.xRot += .5f;
        torso.y += 3.2f;
        rightArm.xRot += .4f;
        leftArm.xRot += .4f;
        legs.y += .2f;
        legs.z += 4;
        head.y += 4.2f;
    }

    @Override
    public void setupAnim(CMoonEntity e, float swing, float amount, float age, float yaw, float pitch) {
        super.setupAnim(e, swing, amount, age, yaw, pitch);
        var mc = Minecraft.getInstance();
        if (e.getDisplay()) {
            viewVisibility(false);
            authoredEffects = charging = barraging = false;
            defaultModifiers(e);
            defaultAnimations(e, age, 1);
            return;
        }
        viewVisibility(firstPersonView(e));
        controlHeadYaw = yaw;
        controlHeadPitch = pitch;
        authoredEffects = false;
        strikeTicks = -1;
        charging = e.getAnimation() == StandEntity.FINAL_ATTACK_WINDUP;
        barraging = e.getAnimation() == StandEntity.BARRAGE;
        boolean author = false;
        boolean controlAuthored = false;
        boolean controlCrouch = e.isControlModeActive() && e.isCrouching() && e.mode() != CMoonEntity.MODE_GRAVITY_LAUNCH;
        float controlAmount = e.controlStride(amount);
        int controlClip = e.controlClip(controlAmount);
        controlClip = e.controlCombo.update(controlClip, e.isAutoModeActive() && !e.isRetreatActive()
                && e.getAnimation() == 0
                && (e.mode() == CMoonEntity.MODE_IDLE || e.mode() == CMoonEntity.MODE_GRAVITY_FIELD), age);
        boolean controlLocomotion = e.controlClip(0) == 0 && controlClip <= 0 && !e.fieldPreparationActive();
        boolean remoteGuard = e.isRemoteControlled() && e.getAnimation() == StandEntity.BLOCK;
        if (!controlLocomotion && !remoteGuard) {
            e.controlIdle.stop();
            e.controlMotion.reset();
        }
        if (e.fieldPreparationActive()) {
            e.fieldPreparation.updateTime(age, 1);
            fieldPreparationPose(e.fieldPreparationSeconds(age));
            author = true;
            charging = barraging = false;
        } else if (e.getAnimation() == CMoonEntity.FLOAT || e.getAnimation() == CMoonEntity.FLOAT_HIT) {
            viewVisibility(false);
            boolean hit = e.getAnimation() == CMoonEntity.FLOAT_HIT;
            var state = hit ? e.floatHit : e.floatFlight;
            state.updateTime(age, 1);
            flightAuthorPose(hit, state.getAccumulatedTime() / 1000f, e.flightPitch());
            author = true;
            charging = false;
            barraging = false;
        } else if (AuthorTiming.usesCounter(e.isAutoModeActive(), e.getAnimation(), e.attackBand())) {
            e.inversionCharge.updateTime(age, 1);
            chargePose(e.inversionCharge.getAccumulatedTime() / 50f);
            author = true;
        } else if (e.getAnimation() == StandEntity.FINAL_ATTACK
                && e.attackBand() > 0) {
                    e.inversionStrike.updateTime(age, 1);
                    releasedStrikePose(e.inversionStrike.getAccumulatedTime() / 50f, e.isRemoteControlled());
                    limitStrikeAdvance(e, e.inversionStrike.getAccumulatedTime() / 50f);
                    author = true;
                } else if (e.isRemoteControlled()
                && e.getAnimation() == StandEntity.FINAL_ATTACK && e.attackBand() == 0) {
                    e.inversionKick.updateTime(age, 1);
                    remoteKickPose(e.inversionKick.getAccumulatedTime() / 50f);
                    author = true;
                } else if (remoteGuard) {
                    e.blockAnimationState.startIfStopped(e.tickCount);
                    e.blockAnimationState.updateTime(age, 1);
                    e.controlMotion.updateGuard(age / 20f, controlAmount);
                    remoteGuardPose(e.blockAnimationState.getAccumulatedTime() / 1000f, e.controlMotion.seconds(),
                            e.controlMotion.moving());
                    author = true;
                } else if (e.getAnimation() == CMoonEntity.PILOT_STRIKE) {
                    e.pilotStrike.updateTime(age, 1);
                    float tick = e.pilotStrike.getAccumulatedTime() / 50f;
                    pilotStrikePose(tick);
                    author = true;
                } else if (e.getAnimation() == CMoonEntity.SURFACE_TAP) {
                    e.surfaceTap.updateTime(age, 1);
                    surfacePose(e.surfaceTap.getAccumulatedTime() / 50f, e.surfaceLarge());
                    author = true;
                } else if (e.pilotMovementActive()) {
                    var state = e.getAnimation() == CMoonEntity.DASH_BACKWARDS ? e.backwardDash : e.pilotMovement;
                    state.updateTime(age, 1);
                    movementPose(e.getAnimation(), state.getAccumulatedTime() / 1000f);
                    author = true;
                } else if (barraging) {
                    e.barrageAnimationState.startIfStopped(e.tickCount);
                    e.barrageAnimationState.updateTime(age, 1);
                    if (e.getDisplay()) barrageAimPitch = 0;
                    else if (!mc.isPaused() && (e.getUser() == null || !((TimeStop) e.level())
                            .CanTimeStopEntity(e.getUser()))) {
                                boolean detached = e.getOffsetType() == OffsetIndex.LOOSE;
                                var aim = detached || e.isRemoteControlled() || e.getUser() == null ? e : e.getUser();
                                barrageAimPitch = aim.getViewXRot(mc.getFrameTime());
                            }
                    AnimationDefinition clip = AuthorAnimations.BARRAGE;
                    if (e.getOffsetType() == OffsetIndex.LOOSE && !e.isRemoteControlled()) {
                        authorPose(clip, e.barrageAnimationState.getAccumulatedTime() / 1000f);
                        defaultModifiers(e);
                        head.xRot = head.getInitialPose().xRot;
                        head.yRot = head.getInitialPose().yRot;
                    } else if (firstPerson)
                        authorPose(clip, e.barrageAnimationState.getAccumulatedTime() / 1000f);
                    else barragePose(clip, e.barrageAnimationState.getAccumulatedTime() / 1000f, barrageAimPitch);
                    author = true;
                } else if (controlClip >= 0 || controlLocomotion) {
                    if (controlLocomotion) {
                        e.controlIdle.startIfStopped(e.tickCount);
                        e.controlIdle.updateTime(age, 1);
                        e.controlMotion.update(age / 20f, controlAmount, e.isSprinting(), !ultimate);
                        float motion = ultimate && firstPerson
                                ? e.controlMotion.firstPersonSeconds() : e.controlMotion.seconds();
                        locomotionPose(e.controlIdle.getAccumulatedTime() / 1000f, motion,
                                e.controlMotion.moving(), e.controlMotion.running(),
                                e.isRemoteControlled() && !e.isAutoModeActive() && !e.isRetreatActive(), controlCrouch);
                    } else {
                        controlPose(controlClip, ControlAnimationRules.comboSeconds(
                                controlClip, e.controlCombo.ticks(age), e.getMeltLevel(), ultimate));
                    }
                    author = true;
                    controlAuthored = true;
                } else {
                    defaultModifiers(e);
                    boolean kick = e.getAnimation() == StandEntity.FINAL_ATTACK && e.attackBand() == 0;
                    if (kick) this.animate(e.inversionKick, KillerQueenAnimations.HeavyKick, age, .8f);
                    else defaultAnimations(e, age, e.getUser() == null ? 1
                            : 20f / ((StandUser) e.getUser()).roundabout$getStandPowers().getBarrageWindup());
                    if (e.isRemoteControlled() && e.getAnimation() == 0) controlledWalk(swing, amount, e.isSprinting());
                }
        if (AuthorTiming.usesOrdinaryInversionAim(
                e.isRemoteControlled(), e.getDisplay(), e.getAnimation(), e.attackBand()) && e.getUser() != null) {
                    if (!mc.isPaused() && !((TimeStop) e.level()).CanTimeStopEntity(e.getUser())) {
                        float partial = mc.getFrameTime();
                        float bodyYaw = Mth.rotLerp(partial, e.yBodyRotO, e.yBodyRot);
                        e.setStandRotationX(e.getUser().getViewXRot(partial) * Mth.DEG_TO_RAD);
                        e.setStandRotationY(Mth.wrapDegrees(e.getUser().getViewYRot(partial) - bodyYaw)
                                * Mth.DEG_TO_RAD);
                    }
                    aimOrdinaryInversion(e.getStandRotationY() * Mth.RAD_TO_DEG,
                            e.getStandRotationX() * Mth.RAD_TO_DEG);
                }
        if (!(controlLocomotion && controlAuthored)) {
            if ((!author || controlAuthored) && controlCrouch) controlledCrouch();
            if (controlLocomotion) frameLocomotionFirstPerson(e.controlMotion.moving());
        }
        if (firstPerson && !e.fieldPreparationActive() && supportsPilotAim(e.getAnimation())) {
            // Use the same look angles as the pilot camera
            boolean cameraLook = WhitesnakeControlClient.hasCameraLook();
            float partial = age - e.tickCount;
            float cameraYaw = cameraLook ? WhitesnakeControlClient.getCameraYaw() : e.getViewYRot(partial);
            float cameraPitch = cameraLook ? WhitesnakeControlClient.getCameraPitch() : e.getViewXRot(partial);
            float bodyYaw = Mth.rotLerp(partial, e.yBodyRotO, e.yBodyRot);
            aimControlFirstPerson(cameraYaw - bodyYaw, cameraPitch, e.getEyeHeight(),
                    Mechanics.standScale(e.getSizePercent(), e.isBaby(), true));
        }
        if (!author) stand.getChild("stand2").getChild("BAM").visible = false;
    }

    private static boolean supportsPilotAim(int animation) {
        return switch (animation) {
            case StandEntity.IDLE, StandEntity.FIRST_PUNCH, StandEntity.SECOND_PUNCH, StandEntity.THIRD_PUNCH,
                    StandEntity.BLOCK, StandEntity.BARRAGE_CHARGE, StandEntity.BARRAGE, StandEntity.BARRAGE_FINISHER,
                    StandEntity.MINING_BARRAGE, StandEntity.FINAL_ATTACK_WINDUP, StandEntity.FINAL_ATTACK,
                    CMoonEntity.PILOT_STRIKE -> true;
            default -> false;
        };
    }

    public void renderShoulders(PoseStack poses, MultiBufferSource buffers, int light, ResourceLocation texture) {
        if (opacity <= .025f) return;
        drawShoulders(poses, buffers.getBuffer(RenderType.entityTranslucent(texture)), light);
    }

    public void drawShoulders(PoseStack poses, VertexConsumer vertices, int light) {
        if (ultimate || deimos || opacity <= .025f) return;
        ModelPart s = stand.getChild("stand2"), b = body.getChild("body2"), torso = b.getChild("torso"),
                chest = torso.getChild("upper_chest");
        poses.pushPose();
        try {
            for (ModelPart part : new ModelPart[] {stand, s, body, b, torso, chest}) {
                if (!part.visible) return;
                part.translateAndRotate(poses);
            }
            shoulder(poses, vertices, light, rightArm, "upper_right_arm", "cube_40");
            shoulder(poses, vertices, light, leftArm, "upper_left_arm", "cube_41");
        } finally {
            poses.popPose();
        }
    }

    private void shoulder(PoseStack poses, VertexConsumer vertices, int light, ModelPart arm, String upperName,
            String cubeName) {
                ModelPart upper = arm.getChild(upperName);
                if (!arm.visible || !upper.visible) return;
                poses.pushPose();
                try {
                    arm.translateAndRotate(poses);
                    upper.translateAndRotate(poses);
                    upper.getChild(cubeName).render(poses, vertices, light, OverlayTexture.NO_OVERLAY, 1, 1, 1,
                            opacity);
                } finally {
                    poses.popPose();
                }
            }

    @Override
    public void renderToBuffer(PoseStack poses, VertexConsumer vertices, int light, int overlay, float red, float green,
            float blue, float alpha) {
                stand.getChild("stand2").getChild("BAM").visible = false;
                if (ultimate || deimos) {
                    super.renderToBuffer(poses, vertices, light, overlay, red, green, blue, alpha);
                    return;
                }
                ModelPart right = rightArm.getChild("upper_right_arm").getChild("cube_40"),
                        left = leftArm.getChild("upper_left_arm").getChild("cube_41");
                boolean rv = right.visible, lv = left.visible;
                right.visible = false;
                left.visible = false;
                try {
                    super.renderToBuffer(poses, vertices, light, overlay, red, green, blue, alpha);
                } finally {
                    right.visible = rv;
                    left.visible = lv;
                }
            }

    public void renderEchoes(PoseStack poses, MultiBufferSource buffers, int light, ResourceLocation texture) {
        if (!authoredEffects || opacity <= .025f) return;
        var vertices = buffers.getBuffer(RenderType.entityTranslucentEmissive(texture));
        drawEchoes(poses, vertices, light);
    }

    public void drawEchoes(PoseStack poses, VertexConsumer vertices, int light) {
        if (!authoredEffects || opacity <= .025f) return;
        if (strikeTicks >= 0) {
            drawStrikeEchoes(poses, vertices, light);
            return;
        }
        ModelPart s = stand.getChild("stand2"), bam = s.getChild("BAM");
        poses.pushPose();
        stand.translateAndRotate(poses);
        s.translateAndRotate(poses);
        bam.visible = true;
        bam.render(poses, vertices, 15728880, OverlayTexture.NO_OVERLAY, 1, 1, 1, opacity * (charging ? .4f : 1));
        bam.visible = false;
        poses.popPose();
    }

    private void drawStrikeEchoes(PoseStack poses, VertexConsumer vertices, int light) {
        if (strikeGhost == null) strikeGhost = new CMoonModel(
                (ultimate ? UltimateModelMesh.layer() : deimos ? DeimosModelMesh.layer() : layer()).bakeRoot(), ultimate, deimos);
        ModelPart s = stand.getChild("stand2");
        float strength = AuthorTiming.strikeEchoStrength(strikeTicks);
        for (int i = 1; i <= 2; i++) {
            float previous = Math.max(0, strikeTicks - i * .8f);
            strikeGhost.authorPose(strikeRemote ? AuthorAnimations.GRAVITY_PUNCH : FinalStrikeAnimations.CRUSH,
                    AuthorTiming.releasedStrike(previous, strikeRemote));
            poses.pushPose();
            stand.translateAndRotate(poses);
            s.translateAndRotate(poses);
            // Keep each arm pair attached to its animated shoulder pivot
            ModelPart echoBody = ultimate ? strikeGhost.body : body;
            ModelPart echoBody2 = echoBody.getChild("body2");
            ModelPart echoTorso = echoBody2.getChild("torso");
            ModelPart chest = echoTorso.getChild("upper_chest");
            echoBody.translateAndRotate(poses);
            echoBody2.translateAndRotate(poses);
            echoTorso.translateAndRotate(poses);
            chest.translateAndRotate(poses);
            float alpha = opacity * .4f * strength * (i == 1 ? .8f : .45f);
            if (ultimate) {
                chest.getChild("right_side").render(poses, vertices, 15728880, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
                chest.getChild("left_side").render(poses, vertices, 15728880, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            } else {
                strikeGhost.rightArm.render(poses, vertices, 15728880, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
                strikeGhost.leftArm.render(poses, vertices, 15728880, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
            poses.popPose();
        }
    }
}
