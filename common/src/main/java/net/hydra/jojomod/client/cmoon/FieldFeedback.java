package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.mixin.access.AccessParticle;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public final class FieldFeedback {
    private static final float SPARK_OPACITY = .38f;
    private static final int SPARK_FADE_IN = 4;
    private static final int SPARK_FADE_OUT = 6;
    private static final Map<UUID, Hum> sounds = new HashMap<>();
    private static final List<FieldSpark> sparks = new ArrayList<>();
    private static ClientLevel world;

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            sounds.values().forEach(Hum::end);
            sounds.clear();
            sparks.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        boolean showParticles = !FieldBoundary.shadersEnabled();
        sparks.removeIf(spark -> !spark.follow(showParticles));
        int particleInterval = mc.options.particles().get() == ParticleStatus.ALL ? 4 : 8;
        Set<UUID> active = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || !stand.isAlive() || !stand.fieldActive()
                    || stand.getUser() == null || !stand.getUser().isAlive()) continue;
            LivingEntity center = stand.getUser();
            if (center.distanceToSqr(mc.player) > 1024) continue;
            active.add(stand.getUUID());
            Hum previous = sounds.get(stand.getUUID());
            if (showParticles && (previous == null || stand.tickCount % particleInterval == 0)) {
                int count = previous == null ? 8 : 2;
                var random = center.getRandom();
                double start = random.nextDouble() * Math.PI * 2;
                for (int i = 0; i < count; i++) {
                    double angle = start + i * Math.PI * 2 / count;
                    double height = (i + random.nextDouble()) / count;
                    spawnParticle(mc, stand, center, angle, height);
                }
            }
            if (previous == null || previous.isStopped()) {
                Hum sound = new Hum(stand, center);
                sounds.put(stand.getUUID(), sound);
                mc.getSoundManager().play(sound);
            }
        }
        sounds.entrySet().removeIf(e -> {
            if (active.contains(e.getKey())) return false;
            e.getValue().end();
            return true;
        });
    }

    public static void frame(float partialTick) {
        if (sparks.isEmpty()) return;
        boolean showParticles = !FieldBoundary.shadersEnabled();
        for (FieldSpark spark : sparks) spark.updateOpacity(showParticles, partialTick);
    }

    private static void spawnParticle(Minecraft mc, CMoonEntity stand, LivingEntity center, double angle, double height) {
        var random = center.getRandom();
        double ripple = .92 + .09 * Math.sin(angle * 3) + random.nextDouble() * .18;
        double radius = ripple * Math.sqrt(1 - .62 * Math.pow(2 * height - 1, 2));
        Vec3 offset = new Vec3(.70 * Math.cos(angle) * radius, height, .60 * Math.sin(angle) * radius);
        Vec3 anchor = particlePosition(center, offset);

        var spark = mc.particleEngine.createParticle(ParticleTypes.GLOW, anchor.x, anchor.y, anchor.z, 0, 0, 0);
        if (spark == null) return;
        int lifetime = 13 + random.nextInt(5);
        spark.scale(.55f);
        spark.setLifetime(lifetime + 2);
        spark.setParticleSpeed(0, 0, 0);
        spark.setColor(.69f, .9f, .72f);
        ((AccessParticle) spark).roundabout$setAlpha(0);
        sparks.add(new FieldSpark(spark, stand, center, offset, anchor, lifetime));
    }

    private static Vec3 particlePosition(LivingEntity center, Vec3 offset) {
        double height = center.getDimensions(center.getPose()).height;
        Vec3 local = new Vec3(offset.x, .06 + offset.y * height, offset.z)
                .yRot(-center.yBodyRot * (float) (Math.PI / 180));
        return center.position().add(RotationUtil.vecPlayerToWorld(local, GravityAPI.getGravityDirection(center)));
    }

    private static final class FieldSpark {
        private final Particle particle;
        private final CMoonEntity stand;
        private final LivingEntity center;
        private final Vec3 offset;
        private final int lifetime;
        private Vec3 anchor;
        private int age;
        private int fieldEndAge = Integer.MAX_VALUE;

        FieldSpark(Particle particle, CMoonEntity stand, LivingEntity center, Vec3 offset, Vec3 anchor, int lifetime) {
            this.particle = particle;
            this.stand = stand;
            this.center = center;
            this.offset = offset;
            this.anchor = anchor;
            this.lifetime = lifetime;
        }

        boolean follow(boolean showParticles) {
            if (!particle.isAlive()) return false;
            if (!stand.isAlive() || !stand.fieldActive()) fieldEndAge = Math.min(fieldEndAge, age);
            Vec3 next = showParticles && center.isAlive()
                    ? particlePosition(center, offset) : null;
            age++;
            if (age > lifetime || age - fieldEndAge > SPARK_FADE_OUT || next == null
                    || next.distanceToSqr(anchor) > 4) {
                particle.remove();
                return false;
            }
            Vec3 shift = next.subtract(anchor);
            particle.move(shift.x, shift.y, shift.z);
            anchor = next;
            return true;
        }

        void updateOpacity(boolean showParticles, float partialTick) {
            float time = Math.max(0, age - 1 + partialTick);
            float fadeIn = Mechanics.smooth(time / SPARK_FADE_IN);
            float fadeOut = Mechanics.smooth((lifetime - time) / SPARK_FADE_OUT);
            float fieldFade = 1 - Mechanics.smooth((time - fieldEndAge) / SPARK_FADE_OUT);
            ((AccessParticle) particle).roundabout$setAlpha(showParticles ? SPARK_OPACITY * fadeIn * fadeOut * fieldFade : 0);
        }
    }

    private static final class Hum extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final LivingEntity center;

        Hum(CMoonEntity stand, LivingEntity center) {
            super(ModSounds.C_MOON_FIELD_LOOP_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            this.center = center;
            looping = true;
            delay = 0;
            volume = .35f;
            pitch = 1;
            attenuation = Attenuation.LINEAR;
            x = center.getX();
            y = center.getY();
            z = center.getZ();
        }

        public void tick() {
            if (!stand.isAlive() || !center.isAlive() || !stand.fieldActive()
                    || Minecraft.getInstance().level != stand.level() || stand.getUser() != center) {
                        stop();
                        return;
                    }
            x = center.getX();
            y = center.getY();
            z = center.getZ();
        }

        void end() {
            stop();
        }

        public boolean canPlaySound() {
            return !isStopped();
        }
    }
}
