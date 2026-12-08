package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.item.WreckingBallItem;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WreckingBallEntity extends SteelBallEntity {
    private static final EntityDataAccessor<Integer> DATA_SATELLITE_COLOR =
            SynchedEntityData.defineId(WreckingBallEntity.class, EntityDataSerializers.INT);

    public WreckingBallEntity(EntityType<? extends WreckingBallEntity> type, Level level) {
        super(type, level);
    }

    public WreckingBallEntity(Level level, LivingEntity shooter, ItemStack stack) {
        super(ModEntities.WRECKING_BALL_PROJECTILE, shooter, level, stack);
    }

    @Override
    public void setItem(ItemStack stack) {
        super.setItem(stack);
        int satColor = stack != null && stack.getItem() instanceof WreckingBallItem wb
                ? wb.getSatelliteColor(stack)
                : WreckingBallItem.DEFAULT_SATELLITE_COLOR;
        this.setSatelliteColor(satColor);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SATELLITE_COLOR, WreckingBallItem.DEFAULT_SATELLITE_COLOR);
    }

    public int getSatelliteColor() {
        return this.entityData.get(DATA_SATELLITE_COLOR);
    }

    public void setSatelliteColor(int color) {
        this.entityData.set(DATA_SATELLITE_COLOR, color);
    }
}