package net.hydra.jojomod.entity.projectile;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;


import java.util.UUID;

public class SexPistolsProjectileEntity extends AbstractHurtingProjectile {
    public LivingEntity standUser;
    public UUID standUserUUID;

    public SexPistolsProjectileEntity(EntityType<? extends SexPistolsProjectileEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    protected SexPistolsProjectileEntity(EntityType<? extends SexPistolsProjectileEntity> $$0, double $$1, double $$2, double $$3, Level $$4) {
        this($$0, $$4);
        this.setPos($$1, $$2, $$3);
    }




    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(USER_ID, -1);
    }
    private static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(SexPistolsProjectileEntity.class, EntityDataSerializers.INT);
    public int getUserID() {
        return this.getEntityData().get(USER_ID);
    }
    public void setUserID(int idd) {
        this.getEntityData().set(USER_ID, idd);
        if (this.level().getEntity(this.getUserID()) instanceof LivingEntity LE){
            this.standUser = LE;
            if (!this.level().isClientSide()){
                standUserUUID = LE.getUUID();
            }
        }
    }
    public void setUser(LivingEntity User) {
        standUser = User;
        this.getEntityData().set(USER_ID, User.getId());
        if (!this.level().isClientSide()){
            standUserUUID = User.getUUID();
        }
    }
}
