package net.hydra.jojomod.item;

import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.Powers20thCenturyBoy;
import net.hydra.jojomod.stand.powers.PowersSexPistols;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Vanishable;
import net.minecraft.world.phys.Vec3;

public class ColtRevolverItem extends FirearmItem implements Vanishable {

    public ColtRevolverItem(Properties properties) {
        super(properties.durability(300));
    }

    @Override
    public int getMaxAmmo() { return 6; }

    @Override
    public Item getAmmoItem() { return ModItems.SNUBNOSE_AMMO; }

    @Override
    public int getReloadCooldown(LivingEntity player) {
        if (player instanceof StandUser user && user.roundabout$getStandPowers() instanceof PowersSexPistols) {
            return 30;
        } else {
            return 60;
        }
    }

    @Override
    public byte getReloadSound() { return SoundIndex.COLT_RELOAD; }

    @Override
    public int getFireCooldown() { return 15; }

    @Override
    public byte getBulletType() { return RoundaboutBulletEntity.COLT; }

    @Override
    public SoundEvent getFireSound() { return ModSounds.COLT_FIRE_EVENT; }

    @Override
    public float getFireSoundVolume() { return 7.0F; }

    @Override
    public float getFireSoundPitch() { return 1.0F; }

    @Override
    public void applyRecoil(Player player) {
        // no recoil
    }

    @Override
    public boolean canWhitesnakeUse() {
        return true;
    }

    @Override
    public void configureBulletTrajectory(RoundaboutBulletEntity bullet, LivingEntity shooter) {
        float IShootSpeed = bullet.getBallooned() ? 2 : 3.5f;
        bullet.shootFromRotation(shooter, shooter.getXRot(), shooter.getYRot(), 0.0F, IShootSpeed, 1.3F);
    }

    @Override
    public Vec3 getMuzzleOffset() {
        return new Vec3(1.0, 0.24, -0.15);
    }
}
