package net.hydra.jojomod.entity.badCompanyTroops;

import net.hydra.jojomod.entity.stand.MultipleTypeStand;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class BCPlane extends BCTroop{
    public BCPlane(EntityType<? extends BCTroop> entityType, Level world) {
        super(entityType, world);
    }
    public float getMaxShootDistance() { return 8.5F; }

    public SoundEvent getFireSound() { return ModSounds.BC_SOLDIER_SHOT_EVENT; }


    public final static float width = 0.4f;
    public final static float height = 0.32f;

    public int getBulletsAmount() { return 24; }
    public float getFireSoundVolume() { return 1.2F; }
    public int getFireCooldownMax() { return 3; }
    public float getFireSoundPitch() { return 1f; }
    protected int getRechargeTime() { return 120; }
}
