package net.hydra.jojomod.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;

public class PlanetWavesMeteorWarningFast extends SimpleAnimatedParticle {
    PlanetWavesMeteorWarningFast(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i, SpriteSet spriteSet) {
        super(clientLevel, d, e, f, spriteSet, 1f);
        this.quadSize = 0.34f;
        this.friction = 0F;
        this.gravity = 0F;
        this.xd = this.xd * 0.01F + g;
        this.yd = this.yd * 0.01F + h;
        this.zd = this.zd * 0.01F + i;
        this.lifetime = 10;
        this.setFadeColor(15916745);
        this.setAlpha(0.8f);
        this.setSpriteFromAge(spriteSet);
    }

    @Override
    public void move(double d, double e, double f) {
        this.setBoundingBox(this.getBoundingBox().move(d, e, f));
        this.setLocationFromBoundingbox();
    }
    @Override
    public void tick() {
        super.tick();
        float yellow = Math.max(0.0f, 0.9f - ((age / 30f)  * 1.05f));
        this.setColor(1, yellow, 0);
    }

    @Override
    public void render(VertexConsumer $$0, Camera $$1, float $$2) {
        super.render($$0, $$1, $$2);
    }

    public static class Provider implements ParticleProvider<ColorParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(ColorParticleOptions options, ClientLevel level,
                                       double x, double y, double z, double xd, double yd, double zd) {
            PlanetWavesMeteorWarningFast particle = new PlanetWavesMeteorWarningFast(level, x, y, z, xd, yd, zd, sprites);
            particle.setColor(options.getR(), options.getG(), options.getB());
            return particle;
        }
    }
}



