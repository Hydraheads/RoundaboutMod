package net.hydra.jojomod.particles;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

public class SexPistolKickParticle extends SimpleAnimatedParticle {
    private final float maxScale;
    private final float rotSpeed;

    public SexPistolKickParticle(ClientLevel level, double x, double y, double z,
                                 double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites) {
        super(level, x, y, z, sprites, 1f);
        //this.pickSprite(sprites);

        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.lifetime = 12;
        this.maxScale = 0.42F + this.random.nextFloat() * 0.25F;
        this.quadSize = 0.02F;

        this.roll = (this.random.nextFloat() - 0.5F) * 0.35F;
        this.oRoll = this.roll;
        this.rotSpeed = (this.random.nextFloat() - 0.5F) * 0.03F;

        //this.rCol = 1.0F;
        //this.gCol = 0.78F;
        //this.bCol = 0.28F;
        this.alpha = 1.0F;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public float getQuadSize(float partialTicks) {
        float progress = Mth.clamp((this.age + partialTicks) / (float) this.lifetime, 0.0F, 1.0F);
        if (progress < 0.35F) {
            float grow = progress / 0.35F;
            return this.maxScale * (1.0F - (1.0F - grow) * (1.0F - grow));
        } else if (progress < 0.85F) {
            return this.maxScale;
        } else {
            float shrink = (progress - 0.85F) / 0.85F;
            return this.maxScale * (1.0F - shrink);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.oRoll = this.roll;

        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }

        //this.x += this.xd;
        //this.y += this.yd;
        //this.z += this.zd;
        this.roll += this.rotSpeed;

        //float progress = (float) this.age / (float) this.lifetime;
        //this.alpha = progress > 0.85F ? Mth.clamp((1.0F - progress) / 0.15F, 0.0F, 1.0F) : 1.0F;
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

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level,
                                       double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed) {
            return new SexPistolKickParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprites);
        }
    }
}