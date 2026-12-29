package net.hydra.jojomod.particles;

import net.hydra.jojomod.event.ModParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class BloodParticle extends SimpleAnimatedParticle {
    BloodParticle(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i, SpriteSet spriteSet) {
            super(clientLevel, d, e, f, spriteSet, 1f);
            this.xd = g;
            this.yd = h;
            this.zd = i;
            this.quadSize *= 0.75f;
            this.lifetime = 60 + this.random.nextInt(12);
            this.setFadeColor(15916745);
            this.setSpriteFromAge(spriteSet);
        }

    public static void addFusionBurst(Minecraft minecraft, Vec3 origin, boolean firstPerson) {
        var random = minecraft.level.random;
        int count = 18;
        float phase = random.nextFloat() * Mth.TWO_PI;
        float goldenAngle = Mth.PI * (3 - Mth.sqrt(5));
        for (int i = 0; i < count; i++) {
            // Space the droplets over a sphere so the burst opens in every direction
            float y = 1 - 2 * (i + 0.5F) / count;
            float radius = Mth.sqrt(1 - y * y);
            float angle = phase + goldenAngle * i;
            float x = Mth.cos(angle) * radius;
            float z = Mth.sin(angle) * radius;
            double speed = 0.03 + random.nextDouble() * 0.035;
            double offset = 0.015 + random.nextDouble() * 0.025;
            var particle = minecraft.particleEngine.createParticle(ModParticles.BLOOD,
                    origin.x + x * offset, origin.y + y * offset, origin.z + z * offset,
                    x * speed, y * speed, z * speed);
            if (particle instanceof BloodParticle droplet) {
                droplet.gravity = 0.10F;
                droplet.friction = 0.94F;
                droplet.scale((firstPerson ? 0.32F : 0.56F) + random.nextFloat() * 0.15F);
                droplet.setLifetime(15 + random.nextInt(7));
            }
        }
    }

    @Override
    public void move(double d, double e, double f) {
        this.setBoundingBox(this.getBoundingBox().move(d, e, f));
        this.setLocationFromBoundingbox();
    }

    @Override
    public int getLightColor(float $$0) {
        BlockPos $$1 = BlockPos.containing(this.x, this.y, this.z);
        return this.level.hasChunkAt($$1) ? LevelRenderer.getLightColor(this.level, $$1) : 0;
    }

    public static class Provider
            implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet $$0) {
            this.sprites = $$0;
        }

        public Particle createParticle(SimpleParticleType $$0, ClientLevel $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new BloodParticle($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.sprites);
        }
    }
}


