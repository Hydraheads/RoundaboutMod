package net.hydra.jojomod.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;

public class PWMushroomExplosionParticle extends SimpleAnimatedParticle {
    protected PWMushroomExplosionParticle(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i, SpriteSet spriteSet) {
        super(clientLevel, d, e, f, spriteSet, 1f);
        this.xd = 0;
        this.yd = h*0.03f;
        this.zd = 0;
        //this.friction = 0.6F;
        this.gravity = 0;
        this.quadSize *= 3.5f + ((float)this.random.nextInt(5) / 10.0f);
        this.lifetime = 8 + this.random.nextInt(12);
        this.setFadeColor(15916745);
        this.setSpriteFromAge(spriteSet);
    }

    @Override
    public void move(double d, double e, double f) {
        this.setBoundingBox(this.getBoundingBox().move(d, e, f));
        this.setLocationFromBoundingbox();
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<ColorParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet $$0) { this.sprites = $$0;}

        @Override
        public Particle createParticle(ColorParticleOptions options, ClientLevel level,
                                       double x, double y, double z, double xd, double yd, double zd) {
            PWMushroomExplosionParticle particle = new PWMushroomExplosionParticle(level, x, y, z, xd, yd, zd, sprites);
            particle.setColor(options.getR(), options.getG(), options.getB());
            particle.setFadeColor(0x1A1A1A);
            return particle;
        }
    }
}
