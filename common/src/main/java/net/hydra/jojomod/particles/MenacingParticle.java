package net.hydra.jojomod.particles;


import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MenacingParticle extends SimpleAnimatedParticle {
    private Player fusionPlayer;
    private Vec3 fusionAnchor;
    private float fusionAngle;

    MenacingParticle(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i, SpriteSet spriteSet) {
        super(clientLevel, d, e, f, spriteSet, 1f);
        this.quadSize *= 1.8f;
        this.friction = 0.96F;
        this.xd = this.xd * 0.01F + g;
        this.yd = Math.abs(this.yd * 0.01F + h);
        this.zd = this.zd * 0.01F + i;
        this.gravity = -0.23F;
        this.x = this.x + (double)((this.random.nextFloat() - this.random.nextFloat()) * 0.02F);
        this.y = this.y + (double)((this.random.nextFloat() - this.random.nextFloat()) * 0.02F);
        this.z = this.z + (double)((this.random.nextFloat() - this.random.nextFloat()) * 0.02F);
        this.lifetime = (int)(3.0 / (Math.random() * 0.8 + 0.2)) + 8;
        this.setFadeColor(15916745);
        this.setSpriteFromAge(spriteSet);
    }

    public static void addFusionParticle(Minecraft minecraft, Player player) {
        AABB bounds = player.getBoundingBox();
        Vec3 center = bounds.getCenter();
        var random = minecraft.level.random;
        float angle = random.nextFloat() * Mth.TWO_PI;
        double radius = Math.hypot(bounds.getXsize(), bounds.getZsize()) / 2 + 0.275 + random.nextDouble() * 0.11;
        double x = center.x + Mth.cos(angle) * radius;
        double y = bounds.minY + bounds.getYsize() * (0.28 + random.nextDouble() * 0.55);
        double z = center.z + Mth.sin(angle) * radius;
        if (!minecraft.level.noCollision(AABB.ofSize(new Vec3(x, y, z), 0.3, 0.3, 0.3))) {
            return;
        }
        Particle particle = minecraft.particleEngine.createParticle(ModParticles.MENACING, x, y, z, 0, 0, 0);
        if (particle instanceof MenacingParticle menacing) {
            menacing.fusionPlayer = player;
            menacing.fusionAnchor = player.position();
            menacing.fusionAngle = angle;
            menacing.quadSize *= 0.5F;
            menacing.gravity = 0;
            menacing.friction = 1;
            menacing.xd = Mth.cos(angle) * 0.0045;
            menacing.yd = 0.023;
            menacing.zd = Mth.sin(angle) * 0.0045;
            menacing.lifetime = 44 + random.nextInt(11);
            menacing.setAlpha(0);
        }
    }

    @Override
    public void tick() {
        if (fusionPlayer != null && (fusionPlayer.isRemoved() || !HeavenPlan.isFusing(fusionPlayer)
                || HeavenFusionTiming.age(fusionPlayer) >= HeavenFusionTiming.blackoutTick(fusionPlayer))) {
            remove();
            return;
        }
        super.tick();
        if (fusionPlayer != null) {
            Vec3 anchor = fusionPlayer.position();
            setBoundingBox(getBoundingBox().move(anchor.subtract(fusionAnchor)));
            setLocationFromBoundingbox();
            fusionAnchor = anchor;
            if (age <= 6) setAlpha(age / 6.0F);
        }
    }

    @Override
    public void move(double d, double e, double f) {
        if (fusionPlayer != null) {
            float phase = age * 1.35F + fusionAngle;
            double sway = 0.026 * (Mth.sin(phase) - Mth.sin(phase - 1.35F));
            d -= Mth.sin(fusionAngle) * sway;
            f += Mth.cos(fusionAngle) * sway;
        }
        this.setBoundingBox(this.getBoundingBox().move(d, e, f));
        this.setLocationFromBoundingbox();
    }

    public static class Provider
            implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet $$0) {
            this.sprites = $$0;
        }

        public Particle createParticle(SimpleParticleType $$0, ClientLevel $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new MenacingParticle($$1, $$2, $$3, $$4, $$5, $$6, $$7, this.sprites);
        }
    }
}


