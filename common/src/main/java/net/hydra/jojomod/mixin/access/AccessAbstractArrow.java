package net.hydra.jojomod.mixin.access;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.hydra.jojomod.access.IAbstractArrowAccess;
import net.hydra.jojomod.access.IProjectileAccess;
import net.hydra.jojomod.access.PenetratableWithProjectile;
import net.hydra.jojomod.entity.objects.GentlyWeepsEntity;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersSexPistols;
import net.hydra.jojomod.util.DebugParticles;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.List;


@Mixin(AbstractArrow.class)
public abstract class AccessAbstractArrow extends Entity implements IAbstractArrowAccess {

    @Shadow
    private int knockback;

    /**Allows access to abstract arrow functions and adds logic for dealing with arrows*/

    @Override
    public void roundabout$resetPiercedEntities(){
        resetPiercedEntities();
    }
    @Override
    public void roundabout$setLastState(BlockState last){
        lastState = last;
    }

    @Override
    public IntOpenHashSet rdbt$piercingIgnoreEntityIds(){
        return piercingIgnoreEntityIds;
    }
    @Override
    public List<Entity> rdbt$piercedAndKilledEntities(){
        return piercedAndKilledEntities;
    }
    @Override
    public int rdbt$knockback(){
        return knockback;
    }
    @Override
    public void rdbt$piercingIgnoreEntityIds(IntOpenHashSet mp){
        piercingIgnoreEntityIds = mp;
    }
    @Override
    public void rdbt$piercedAndKilledEntities(List<Entity> ent){
        piercedAndKilledEntities = ent;
    }

    @Override
    public ItemStack roundabout$GetPickupItem(){
        return this.getPickupItem();
    }
    @Override
    public boolean roundabout$GetInGround(){
        return this.inGround;
    }

    @Override
    public void roundabout$SetInGround(boolean inGround){
        this.inGround = inGround;
    }

    public byte roundabout$GetPierceLevel(){
        return this.getPierceLevel();
    }
    @Override
    @Nullable
    public EntityHitResult roundabout$FindHitEntity(Vec3 $$0, Vec3 $$1){
        return this.findHitEntity($$0,$$1);
    }

    /**Manhattan Transfer*/
    @Override
    public boolean roundabout$GetIsManhattan(){
        return this.isManhattanProjectile;
    }

    @Override
    public void roundabout$SetIsManhattan(boolean isManhattanProjectile){
            this.isManhattanProjectile = isManhattanProjectile;
    }

    @Override
    public void roundabout$isArrowTooSlow(boolean isTooSlow){
        this.isArrowTooSlow = isTooSlow;
    }

    public boolean isManhattanProjectile;
    public boolean isArrowTooSlow;
    public boolean isManhattanProjectileMobAI = false;

    @Override
    public void roundabout$isMobAiArrow(boolean isMobAIArrow){
        this.isManhattanProjectileMobAI = isMobAIArrow;
    }

    @Unique
    public int isSexPistolAmount = 0;

    @Unique
    public boolean isSexPistol = false;

    @Unique
    public boolean hasAllSexPistols = false;

    @Unique
    public int pistolsLeft;

    @Override
    public boolean roundabout$getSexPistolShoot() { return isSexPistol; }
    @Override
    public int roundabout$getSexPistolAmount() { return this.isSexPistolAmount; }

    @Override
    public void roundabout$setSexPistolsAmount(int value) {
        this.isSexPistolAmount = value;
    }

    @Inject(method = "onHitEntity", at = @At(value = "HEAD"),cancellable = true)
    private void roundabout$onHitEntity(EntityHitResult $$0, CallbackInfo ci) {
        Entity entity = $$0.getEntity();
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        isSexPistol = false;

        if (roundabout$redirectionTicks >= 0) {
            roundabout$redirectionTicks = -1;
            ABA.setNoGravity(wasNoGravity);
        }

        if (ABA.getPierceLevel() > 0){
            return;
            //Unfortunately, piercing crossbows crash with basically any prevention of their methods because they are
            // coded very poorly
        }
        if (entity instanceof LivingEntity LE){
            StandUser user = ((StandUser) entity);

            StandPowers entityPowers = user.roundabout$getStandPowers();

            if (entityPowers.dealWithProjectile(this,$$0)){
                ci.cancel();
                this.discard();
                return;
            } else if (entityPowers.dealWithProjectileNoDiscard(this,$$0)){
                ci.cancel();
                return;
            }
        } else if (entity instanceof GentlyWeepsEntity gwe){
            GentlyWeepsEntity.dealWithProjectile(ABA,gwe);
            ci.cancel();
            return;
        }

        if (entity instanceof PenetratableWithProjectile PP){
            if (PP.dealWithPenetration(this)){
                ci.cancel();
            }
        }

        if(entity instanceof ManhattanTransferEntity ME && isManhattanProjectile){
            //ME.getUser().hurt(damageSources().arrow(ABA, ABA.getOwner()), roundabout$lastHattanDamage);
            this.discard();
            ci.cancel();
        }

        if(isManhattanProjectile && !isManhattanProjectileMobAI || roundabout$hadRedirected){
            ABA.setDeltaMovement(0.0001, 0.0001, 0.0001);
            entity.invulnerableTime = 0;
            /** It's important to keep it here, because it should slow the arrow when it lands and then apply the damage at the very end*/
        }



    }

    @Inject(method = "onHitEntity", at = @At(value = "TAIL"),cancellable = true)
    private void roundabout$onHitEntityHattan(EntityHitResult $$0, CallbackInfo ci) {
        Entity entity = $$0.getEntity();
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        if(isManhattanProjectile){
            if(!isManhattanProjectileMobAI) {
                entity.hurt(damageSources().arrow(ABA, ABA.getOwner()), roundabout$lastHattanDamage);
            }
            if(!isArrowTooSlow) {
                entity.invulnerableTime = 0;
                if (entity.isAlive()) {
                    doBonusDamageHattan(entity);
                }
            }
        }

        if (roundabout$getSexPistolAmount() > 0 || isSexPistol) {
            entity.invulnerableTime = 0;
            if (entity.isAlive()) {
                if(hasAllSexPistols){
                    roundabout$doBonusDamageAllSexPistol(entity);
                }else {
                    roundabout$doBonusDamageSexPistol(entity);
                }
            }
            isSexPistol = false;
            hasAllSexPistols = false;
        }

    }

    @Unique
    private Vec3 roundabout$planedRedirection = Vec3.ZERO;

    public Vec3 roundabout$getPlanedRedirection() {
        return roundabout$planedRedirection;
    }

    @Unique
    public void roundabout$startRedirection(LivingEntity target) {
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        this.roundabout$redirectionTicks = 7;
        this.wasNoGravity = ABA.isNoGravity();
        ABA.setDeltaMovement(new Vec3(0, 0, 0));
        ABA.setNoGravity(true);

        this.roundabout$planedRedirection = target.getEyePosition(1).subtract(ABA.getPosition(1));
    }


    //@Inject(method = "onHitBlock", at = @At(value = "HEAD"),cancellable = true)
    private void roundabout$onHitBlock(BlockHitResult $$0, CallbackInfo ci) {
        AbstractArrow ABA = (AbstractArrow) (Object) this;

        roundabout$setSexPistolsAmount(0);
        isSexPistol = false;

        if (roundabout$redirectionTicks >= 0) {
            roundabout$redirectionTicks = -1;
            ABA.setNoGravity(wasNoGravity);
        }
    }

    protected void doBonusDamageHattan(Entity entity){
        DamageSource damageSource;
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        Entity entity2 = ABA.getOwner();
        damageSource = ModDamageTypes.of(this.level(), ModDamageTypes.STAND, this, entity2);
        float balanceDamage = entity instanceof Player || MainUtil.isBossMob(entity) ? ((IProjectileAccess)ABA).roundabout$getManhattanDamageModifier() / 2F : ((IProjectileAccess)ABA).roundabout$getManhattanDamageModifier() / 1.5F;

        if(!isManhattanProjectileMobAI) {
            if (entity instanceof Player || MainUtil.isBossMob(entity)) {
                entity.hurt(damageSource, Math.min(balanceDamage, 8));
            } else {
                entity.hurt(damageSource, Math.min(balanceDamage, 8));
            }
        } else {
            entity.hurt(damageSource, 1);
        }

    }

    protected void roundabout$doBonusDamageSexPistol(Entity entity){
        DamageSource damageSource;
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        Entity entity2 = ABA.getOwner();
        damageSource = ModDamageTypes.of(this.level(), ModDamageTypes.STAND, this, entity2);
        float balanceDamage = 2f;//entity instanceof Player || MainUtil.isBossMob(entity) ? 5 / 2F : 5 / 1.5F;
        if (MainUtil.getReducedDamage(entity)) { balanceDamage = .85F; }

        balanceDamage += (0.25F * roundabout$getSexPistolAmount());

        if (!this.roundabout$getGotRedirected()) {
            if (PowersSexPistols.hitFromTheBack(entity, ABA)) {
                balanceDamage *= 4;
                ABA.getOwner().playSound(ModSounds.HARPOON_CRIT_EVENT, 1F, 1.0F);
            }
        }

        if (entity instanceof Player || MainUtil.isBossMob(entity)) {
            entity.hurt(damageSource, balanceDamage);
        } else {
            entity.hurt(damageSource, balanceDamage);
        }

    }
    protected void roundabout$doBonusDamageAllSexPistol(Entity entity){
        DamageSource damageSource;
        AbstractArrow ABA = (AbstractArrow) (Object) this;
        Entity entity2 = ABA.getOwner();
        damageSource = ModDamageTypes.of(this.level(), ModDamageTypes.STAND, this, entity2);
        float balanceDamage = (2f + roundabout$getSexPistolAmount());//entity instanceof Player || MainUtil.isBossMob(entity) ? 5 / 2F : 5 / 1.5F;
        if (MainUtil.getReducedDamage(entity)) { balanceDamage = .85F; }

        balanceDamage += (0.25F * roundabout$getSexPistolAmount());
        if (PowersSexPistols.hitFromTheBack(entity, ABA)) {
            balanceDamage *= 4;
            ABA.getOwner().playSound(ModSounds.HARPOON_CRIT_EVENT, 1F, 1.0F);
        }

        if (entity instanceof Player || MainUtil.isBossMob(entity)) {
            entity.hurt(damageSource, balanceDamage);
        } else {
            entity.hurt(damageSource, balanceDamage);
        }

    }

    @Unique
    public int roundabout$redirectionTicks = -1;

    @Override
    public boolean roundabout$isBeingRedirected() {
        return this.roundabout$redirectionTicks != -1;
    }

    @Unique
    private int flyingTicks = 0;

    @Unique
    private boolean wasNoGravity = false;


    @Inject(method = "tick", at = @At(value = "HEAD"))
    public void roundabout$tick(CallbackInfo ci) {
        AbstractArrow ABA = (AbstractArrow) (Object) this;

        if (roundabout$GetInGround()) {
            roundabout$setSexPistolsAmount(0);
            isSexPistol = false;
            hasAllSexPistols = false;
        }
        if(!hasAllSexPistols) {
            if (!level().isClientSide /*&& tickCount % 3 == 0*/ && isSexPistol && !roundabout$hadRedirected && ABA.getOwner() instanceof StandUser SU) {
                if (SU.roundabout$getStandPowers() instanceof PowersSexPistols SP && SP.sexPistolsTarget != null
                        && !SP.sexPistolsTarget.isDeadOrDying() && !SP.sexPistolsTarget.isRemoved()) {
                    if (flyingTicks > 3 || ABA.distanceTo(ABA.getOwner()) > 3.5) {
                        if (this.roundabout$redirectionTicks >= 0) {
                            ABA.setDeltaMovement(new Vec3(0, 0, 0));
                            ABA.setNoGravity(true);
                            if (this.roundabout$redirectionTicks == 0) {
                                roundabout$redirectToTarget(ABA, SP.sexPistolsTarget);
                            }
                            this.roundabout$redirectionTicks--;

                        } else {
                            double distance = ABA.distanceTo(SP.sexPistolsTarget);
                            double distanceFromOwner = ABA.distanceTo(SP.self);
                            double distanceTargetFromOwner = SP.sexPistolsTarget.distanceTo(SP.self);
                            if (distance > 2 && distance < 6) {
                                Vec3 $$8 = ABA.position();
                                Vec3 $$9 = $$8.add(ABA.getDeltaMovement().scale(8));
                                HitResult hit = ABA.level().clip(new ClipContext($$8, $$9, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, ABA));
                                if (hit.getType() != HitResult.Type.ENTITY && SP.sexPistolsTarget.hasLineOfSight(ABA)) {
                                    this.roundabout$startRedirection(SP.sexPistolsTarget);
                                }
                            } else if (distanceFromOwner - distanceTargetFromOwner > 3.5) {
                                if (SP.sexPistolsTarget.hasLineOfSight(ABA)) {
                                    this.roundabout$startRedirection(SP.sexPistolsTarget);
                                }
                            }
                        }
                    }
                } else if (this.roundabout$redirectionTicks >= 0) {
                    this.roundabout$redirectionTicks = -1;
                    ABA.setNoGravity(wasNoGravity);
                }

                flyingTicks++;
            }
        }
    }


    @Inject(method = "setOwner(Lnet/minecraft/world/entity/Entity;)V", at = @At(value = "TAIl"))
    private void roundabout$init(@Nullable Entity ent, CallbackInfo ci) {
        if (ent instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers() instanceof PowersSexPistols SP && SP.hasBullet()) {
            if(SP.isNextBulletStronger){
                pistolsLeft = ( 6 - SP.bulletCooldowns.size());
                this.roundabout$setSexPistolsAmount(pistolsLeft);
                SP.useAllBullets();
                this.isSexPistol = true;
                this.hasAllSexPistols = true;
                SP.isNextBulletStronger = false;
                SP.syncIsNextBulletStronger();
            }else {
                this.roundabout$setSexPistolsAmount(SP.getSexBulletsCharged());
                SP.usedBullets();
                this.isSexPistol = true;
            }
        }
    }

    @Unique
    public boolean roundabout$hadRedirected = false;

    @Override
    public void roundabout$setGotRedirected() {
        this.roundabout$hadRedirected = true;
    }
    @Override
    public boolean roundabout$getGotRedirected() {
        return this.roundabout$hadRedirected;
    }

    public void roundabout$redirectToTarget(AbstractArrow arrow, Entity target) {
        if (arrow.level() instanceof ServerLevel SL) {
            SL.sendParticles(ModParticles.SEX_PISTOL_KICK,
                    arrow.position().x,
                    arrow.position().y,
                    arrow.position().z,
                    1,
                    0, 0, 0,
                    1);
        }

        arrow.setNoGravity(wasNoGravity);

        if (roundabout$planedRedirection == null) {
            roundabout$planedRedirection = target.getEyePosition(1).subtract(arrow.getPosition(1));
        }

        arrow.shoot(roundabout$planedRedirection.x, roundabout$planedRedirection.y, roundabout$planedRedirection.z, 3F * isSexPistolAmount, 1); // config for power and precision?

        roundabout$setGotRedirected();

        isSexPistolAmount = 0;
        roundabout$planedRedirection = null;
    }

    @Unique
    public float roundabout$lastHattanDamage = 0;

    @Unique
    @Override
    public void roundabout$setHattanDamage(float manhattanDmg){
            roundabout$lastHattanDamage = manhattanDmg;
    }

    @Unique
    @Override
    public float roundabout$getHattanDamage(){
        return  roundabout$lastHattanDamage;
    }


    /**Shadows, ignore
     * -------------------------------------------------------------------------------------------------------------
     * */

    @Shadow
    @Nullable
    private IntOpenHashSet piercingIgnoreEntityIds;

    @Shadow
    @Nullable
    private List<Entity> piercedAndKilledEntities;
    @Shadow
    @Nullable
    private BlockState lastState;

    @Shadow
    private void resetPiercedEntities() {
    }

    @Shadow
    public boolean isNoPhysics(){
        return false;
    }
    @Shadow
    protected boolean canHitEntity(Entity $$0x){
        return false;
    }

    @Shadow
    protected boolean tryPickup(Player $$0){return false;}

    public AccessAbstractArrow(EntityType<?> $$0, Level $$1) {
        super($$0, $$1);
    }

    @Shadow
    protected boolean inGround;
    @Shadow
    public int shakeTime;
    @Shadow
    public byte getPierceLevel(){
        return 0;
    }
    @Shadow
    @Nullable
    protected EntityHitResult findHitEntity(Vec3 $$0, Vec3 $$1){
        return null;
    }

    @Shadow protected abstract ItemStack getPickupItem();

}
