// code taken and inspired from: https://github.com/Violunae/arrowtrails
package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.access.ITrailedEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class TrailRenderer {
    // in order to use this, you'll need to implement ITrailEntity in your projectile and override the trail data.
    // To render them, just call renderEntityTrail.
    // Look at RoundaboutBulletEntityRenderer and RoundaboutBulletEntity for examples.
    // don't forget to add new settings to init, found right below this
    public record Settings(
            // the end and start were swapped and i am NOT figuring out all the math to fix this.
            float length,
            float endWidth,
            float startWidth,
            Vector3f endColor,
            Vector3f startColor,
            float endAlpha,
            float startAlpha
    ) {
        // white trail, basically a template
        public static final Settings DEFAULT = new Settings(
                16.0f, 0.15f, 0.0f,
                new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(1.0f, 1.0f, 1.0f),
                1.0f, 0.0f
        );
        // yellow trail for bullets. to use the color selector, just put in your rgb values and divide by 255
        public static final Settings BULLETS = new Settings(
                16.0f, 0.03f, 0.12f,
                new Vector3f(1, 173/255f, 13/255f), new Vector3f(255/255f, 210/255f, 17 / 255f),
                0.4f, 0.7f
        );
        public static final Settings TWO_HUNDRED_BULLETS = new Settings(
                16.0f, 0.03f, 0.12f,
                new Vector3f(192/255f, 30/255f, 137/255f), new Vector3f(203/255f, 98/255f, 159 / 255f),
                0.4f, 0.7f
        );
        public static final Settings BC_BULLETS = new Settings(
                16.0f, 0.01f, 0.04f,
                new Vector3f(1, 173/255f, 13/255f), new Vector3f(255/255f, 210/255f, 17 / 255f),
                0.4f, 0.7f
        );
        public static final Settings BC_MISSILE = new Settings(
                16.0f, 0.02f, 0.12f,
                new Vector3f(209/255f, 83/255f, 88/255f), new Vector3f(61/255f, 190/255f, 255 / 255f),
                0.7f, 0.9f
        );
        public static final Settings RATT = new Settings(
                16.0F, 0.03f, 0.12f,
                new Vector3f(0.86F, 0.28F, 0.48F), new Vector3f(0.88F, 0.3F, 0.5F),
                0.4f, 0.7f
        );
    }

    public static void init() {
        registerEntityTrail(ModEntities.ROUNDABOUT_BULLET_ENTITY, Settings.BULLETS);
        registerEntityTrail(ModEntities.BAD_COMPANY_BULLET_ENTITY, Settings.BC_BULLETS);
        registerEntityTrail(ModEntities.BAD_COMPANY_TANK_MISSEL_ENTITY, Settings.BC_MISSILE);
        registerEntityTrail(ModEntities.RATT_DART, Settings.RATT);
        registerEntityTrail(ModEntities.THROWN_OBJECT, Settings.BULLETS);
    }

    // a whole bunch of stuff to let trails be detached from the projectile, thus letting them linger
    // you most likely don't need to do anything with these, just ignore.
    private static final Map<EntityType<?>, Function<Entity, Settings>> ENTITY_TRAILS = new HashMap<>();

    public static <T extends Entity> void registerEntityTrail(EntityType<T> type, Settings settings) {
        ENTITY_TRAILS.put(type, entity -> settings);
    }

    @SuppressWarnings("unchecked")
    public static <T extends Entity> void registerEntityTrail(EntityType<T> type, Function<T, Settings> provider) {
        ENTITY_TRAILS.put(type, entity -> provider.apply((T) entity));
    }

    public static Settings getSettingsFor(Entity entity) {
        Function<Entity, Settings> provider = ENTITY_TRAILS.get(entity.getType());
        if(entity instanceof RoundaboutBulletEntity RBE && RBE.getBallooned()){
            return Settings.TWO_HUNDRED_BULLETS;
        }
        return provider != null ? provider.apply(entity) : Settings.DEFAULT;
    }

    public static void renderEntityTrail(
            Entity entity,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            float partialTicks
    ) {
        if (!(entity instanceof ITrailedEntity trailed)) return;
        List<Vec3> points = trailed.roundabout$getTrailData().getPoints();
        if (points.size() < 2) return;

        poseStack.pushPose();
        drawTrailRaw(
                entity.getPosition(partialTicks),
                points,
                poseStack.last(),
                packedLight,
                partialTicks,
                getSettingsFor(entity),
                bufferSource
        );
        poseStack.popPose();
    }

    public static class LingeringTrail {
        public final List<Vec3> points;
        public final Settings settings;
        public final int packedLight;
        public int age = 0;
        public final int maxAge;

        public LingeringTrail(List<Vec3> points, Settings settings, int packedLight, int maxAge) {
            this.points = points;
            this.settings = settings;
            this.packedLight = packedLight;
            this.maxAge = maxAge;
        }
    }

    public static void drawTrailRaw(
            Vec3 anchor,
            List<Vec3> points,
            PoseStack.Pose pose,
            int packedLight,
            float partialTicks,
            Settings settings,
            MultiBufferSource bufferSource
    ) {
        if (points.size() < 2) return;

        float total = settings.length() + 1f;

        Vec3[] left = new Vec3[points.size()];
        Vec3[] right = new Vec3[points.size()];

        for (int i = 0; i < points.size(); i++) {
            Vec3 p = points.get(i).subtract(anchor);

            float t = ((float) i + partialTicks) / total;
            float w = Mth.lerp(t, settings.startWidth(), settings.endWidth());

            Vec3 dir;
            if (i == points.size() - 1) {
                dir = p.subtract(points.get(i - 1).subtract(anchor)).normalize();
            } else {
                dir = points.get(i + 1).subtract(anchor).subtract(p).normalize();
            }

            if (Minecraft.getInstance().getCameraEntity() == null) return;
            Vec3 cameraPos = Minecraft.getInstance().getCameraEntity().getPosition(partialTicks);
            Vec3 viewDir = cameraPos.subtract(anchor).subtract(p).normalize();
            Vec3 side = dir.cross(viewDir).normalize().scale(w * 0.5f);

            left[i] = p.add(side);
            right[i] = p.subtract(side);
        }

        VertexConsumer consumer = bufferSource.getBuffer(ModRenderTypes.TRAIL_RENDER_TYPE);
        for (int i = 0; i < points.size() - 1; i++) {
            Vec3 v1a = left[i];
            Vec3 v1b = right[i];
            Vec3 v2a = left[i + 1];
            Vec3 v2b = right[i + 1];

            float t1 = ((float) i + partialTicks) / total;
            float t2 = ((float) (i + 1) + partialTicks) / total;

            Vector3f c1 = lerp(t1, settings.startColor(), settings.endColor());
            Vector3f c2 = lerp(t2, settings.startColor(), settings.endColor());
            float a1 = Mth.lerp(t1, settings.startAlpha(), settings.endAlpha());
            float a2 = Mth.lerp(t2, settings.startAlpha(), settings.endAlpha());

            vertex(pose, consumer, packedLight, (float) v1a.x, (float) v1a.y, (float) v1a.z, c1, a1);
            vertex(pose, consumer, packedLight, (float) v2a.x, (float) v2a.y, (float) v2a.z, c2, a2);
            vertex(pose, consumer, packedLight, (float) v2b.x, (float) v2b.y, (float) v2b.z, c2, a2);
            vertex(pose, consumer, packedLight, (float) v1b.x, (float) v1b.y, (float) v1b.z, c1, a1);
        }
    }

    private static Vector3f lerp(float t, Vector3f a, Vector3f b) {
        return new Vector3f(
                Mth.lerp(t, a.x, b.x),
                Mth.lerp(t, a.y, b.y),
                Mth.lerp(t, a.z, b.z)
        );
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, int packedLight, float x, float y, float z, Vector3f c, float a) {
        consumer.vertex(pose.pose(), x, y, z)
                .color(c.x, c.y, c.z, a)
                .uv(0.0f, 0.0f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(packedLight)
                .normal(pose.normal(), 0.0f, 0.0f, 1.0f)
                .endVertex();
    }
}