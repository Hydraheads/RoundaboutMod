package net.hydra.jojomod.mixin.access;

import net.hydra.jojomod.access.IFireworkRocketAccess;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersManhattanTransfer;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public abstract class AccessFireworkRocket implements IFireworkRocketAccess {

    int remainingLifeTicks = 0;

    void setRemainingLifeTicks(int ticks) {
        remainingLifeTicks = ticks;
    }

    boolean isHat = false;

    @Override
    public void setIsHattanProj(boolean proj) {
        isHat = proj;
    }

    float bonusDamage = 0f;

    @Override
    public void setBonusDamage(float proj) {
        bonusDamage = proj;
    }

    @Inject(method = "onHitEntity", at = @At(value = "HEAD"),cancellable = true)
    private void roundabout$onHitEntity(EntityHitResult $$0, CallbackInfo ci) {
        Entity Hattan = ((EntityHitResult) $$0).getEntity();
        FireworkRocketEntity fwork = (FireworkRocketEntity) (Object) (this);
        if(Hattan instanceof ManhattanTransferEntity ME){
            ci.cancel();
            ItemStack ii = fwork.getItem();
            if(fwork.isShotAtAngle()) {
            if ((fwork.getOwner().is(ME.getUser()) && !ME.canOthersLoadMT || ME.canOthersLoadMT) && !ME.hasItem) {
                if (!ii.isEmpty()) {
                    ci.cancel();
                    if (ci.isCancelled()) {
                        ME.setHeldItemManhattan(ii.copyAndClear());
                        if (ME.getUser() instanceof Player PL && ((StandUser) PL).roundabout$getStandPowers() instanceof PowersManhattanTransfer PM) {
                            if (ME.getHattanTarget() == 0 || PM.switchShootingMode()) {
                                PM.getSelf().level().playSound(null, PM.getSelf().blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 1.0F, 1.0F);
                            } else {
                                PM.getSelf().level().playSound(null, PM.getSelf().blockPosition(), ModSounds.BULLET_RICOCHET_EVENT, SoundSource.PLAYERS, 1F, (ME.getRandom().nextFloat() * 0.2F + 0.7F));
                            }
                        }
                        if (fwork.getOwner() == null || fwork.getOwner() instanceof Player) {
                            ME.canAcquireHeldItem = true;
                            ME.hasItemTwo = false;
                        } else {
                            ME.canAcquireHeldItem = false;
                            ME.hasItemTwo = false;
                        }
                        ME.hasItem = true;
                        ME.changeMovementState();
                        ME.fireworkLifeTicks = this.life;
                        ME.success = true;
                        ME.fireTicksPrj = fwork.getRemainingFireTicks();
                        ME.standDamageDistance = (float) MainUtil.cheapDistanceTo(ME.getUser().getX(), ME.getUser().getY(), ME.getUser().getZ(), ME.getX(), ME.getY(), ME.getZ());
                        fwork.discard();
                    }
                }
            } else {
                FireworkRocketEntity $$4 = new FireworkRocketEntity(ME.level(), ii, ME, ME.getX(), ME.getEyeY(), ME.getZ(), true);
                if(!ME.getHeldItemManhattan().is(Items.FIREWORK_ROCKET)) {
                    $$4.setRemainingFireTicks(ME.fireTicksPrj);
                }
                $$4.setOwner(ME.getUser());
                $$4.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, 0.0F, 1.4F, 0.0F);
                ((IFireworkRocketAccess) $$4).roundabout$SetFireworkRemainingLifeTicks(this.roundabout$GetFireworkRemainingLifeTicks());
                float standDamageDistance = (float) MainUtil.cheapDistanceTo(ME.getUser().getX(), ME.getUser().getY(), ME.getUser().getZ(), ME.getX(), ME.getY(), ME.getZ());
                if(standDamageDistance > 5) {
                    ((IFireworkRocketAccess) $$4).setBonusDamage(standDamageDistance / 12);
                    ((IFireworkRocketAccess) $$4).setIsHattanProj(true);
                }
                ME.level().addFreshEntity($$4);
            }
            fwork.discard();
        }else {
                ci.cancel();
                return;
            }
        }
    }

    @Inject(method = "onHitEntity", at = @At(value = "TAIL"),cancellable = true)
    private void roundabout$onHitEntityBonusHattanDamage(EntityHitResult $$0, CallbackInfo ci) {
        Entity Hattan = ((EntityHitResult) $$0).getEntity();
        FireworkRocketEntity fwork = (FireworkRocketEntity) (Object) (this);
        if(isHat){
            float balanceDamage = Hattan instanceof Player || MainUtil.isBossMob(Hattan)? bonusDamage / 2f : bonusDamage / 1.5f;
            System.out.println(balanceDamage);
            Hattan.hurt(ModDamageTypes.of(fwork.level(), ModDamageTypes.STAND, fwork, fwork.getOwner()), Math.min(balanceDamage, 8));
        }
    }
    @Override
    public int roundabout$GetFireworkRemainingLifeTicks(){
        return life;
    }
    @Override
    public void roundabout$SetFireworkRemainingLifeTicks(int life2){
        this.life = life2;
    }
    @Shadow
    private int life;


}