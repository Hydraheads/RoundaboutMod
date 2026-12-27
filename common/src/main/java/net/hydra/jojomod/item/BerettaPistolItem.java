package net.hydra.jojomod.item;

import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersSexPistols;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Vanishable;
import net.minecraft.world.phys.Vec3;

public class BerettaPistolItem extends FirearmItem implements Vanishable {

    public BerettaPistolItem(Properties properties) {
        super(properties.durability(300),-1);
    }

    @Override
    public int getMaxAmmo() { return 7; }

    @Override
    public Item getAmmoItem() { return ModItems.PISTOL_AMMO; }

    @Override
    public int getReloadCooldown(LivingEntity player) {
        if (player instanceof StandUser user && user.roundabout$getStandPowers() instanceof PowersSexPistols) {
            return 35;
        } else  {
            return 70;} }

    @Override
    public byte getReloadSound() { return SoundIndex.PISTOL_RELOAD; }

    @Override
    public int getFireCooldown() { return 3; }

    @Override
    public byte getBulletType() { return RoundaboutBulletEntity.BERETTA; }

    @Override
    public SoundEvent getFireSound() { return ModSounds.BERETTA_FIRE_EVENT; }

    @Override
    public float getFireSoundVolume() { return 3.5F; }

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
        float IShootSpeed = bullet.getBallooned() ? 2.5f : 3.9f;
        bullet.shootFromRotation(shooter, shooter.getXRot(), shooter.getYRot(), 0.0F, IShootSpeed, 2F);
    }

    @Override
    public Vec3 getMuzzleOffset() {
        return new Vec3(1.0, 0.24, -0.15);
    }
}