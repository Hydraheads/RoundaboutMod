package net.hydra.jojomod.entity;

public interface ShootingEntity {
    void setBulletCooldown(int cd);
    boolean onBulletCooldown();
    boolean isReloading();
    boolean isOnReloadingCD();
    void setReloadCD(int cd);
}
