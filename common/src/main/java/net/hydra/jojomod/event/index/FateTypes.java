package net.hydra.jojomod.event.index;

import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.FogCloneEntity;
import net.hydra.jojomod.entity.Zombiefish;
import net.hydra.jojomod.entity.visages.mobs.DIONPC;
import net.hydra.jojomod.entity.zombie_minion.BaseMinion;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.fates.powers.*;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.powers.power_types.VampireGeneralPowers;
import net.hydra.jojomod.stand.powers.PowersWhiteAlbum;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public enum FateTypes {
    HUMAN(new FatePowers()),
    VAMPIRE(new VampireFate()),
    ZOMBIE(new ZombieFate()),
    SHADOW_CREATURE(new FatePowers()),
    PILLAR_MAN(new FatePowers()),
    ULTIMATE_LIFEFORM(new FatePowers()),
    ROCK_HUMAN(new FatePowers()),
    GHOST(new FatePowers()),
    DOG(new FatePowers()),
    RAT(new FatePowers()),
    FALCON(new FatePowers()),
    PLANKTON_COLONY(new PlanktonColonyFate()),
    HALLOWED(new HallowedFate());

    public final FatePowers fatePowers;

    private FateTypes(FatePowers $$1) {
        this.fatePowers = $$1;
    }
    public static FateTypes getFateFromByte(byte bt){
        if (bt == VAMPIRE.ordinal())
            return VAMPIRE;
        if (bt == ZOMBIE.ordinal())
            return ZOMBIE;
        if (bt == SHADOW_CREATURE.ordinal())
            return SHADOW_CREATURE;
        if (bt == PILLAR_MAN.ordinal())
            return PILLAR_MAN;
        if (bt == ULTIMATE_LIFEFORM.ordinal())
            return ULTIMATE_LIFEFORM;
        if (bt == ROCK_HUMAN.ordinal())
            return ROCK_HUMAN;
        if (bt == GHOST.ordinal())
            return GHOST;
        if (bt == DOG.ordinal())
            return DOG;
        if (bt == RAT.ordinal())
            return RAT;
        if (bt == FALCON.ordinal())
            return FALCON;
        if (bt == PLANKTON_COLONY.ordinal())
            return PLANKTON_COLONY;
        if (bt == HALLOWED.ordinal())
            return HALLOWED;
        return HUMAN;
    }
    public static boolean isHuman(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() <= HUMAN.ordinal();
        }
        return false;
    }
    public static boolean isVampire(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == VAMPIRE.ordinal();
        }
        if (entity instanceof Mob mb && ((IMob)mb).roundabout$isVampire())
            return true;
        return false;
    }
    public static boolean isZombie(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == ZOMBIE.ordinal();
        } else if (entity instanceof Mob mb){
            return ((IMob)mb).roundabout$getFate() == ZOMBIE.ordinal();
        }
        return false;
    }
    public static boolean isPlanktonColony(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == PLANKTON_COLONY.ordinal();
        } else if (entity instanceof Mob){
            return false;
        }
        return false;
    }
    public static boolean isHallowed(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == HALLOWED.ordinal();
        } else if (entity instanceof Mob mb){
            return ((IMob)mb).roundabout$getFate() == HALLOWED.ordinal();
        }
        return false;
    }
    /** To give a fate a weakness, make the return value of getDamageReduction be negative */
    public static float getDamageResist(LivingEntity entity, DamageSource source, float amt){
        if (entity instanceof Player PE){
            return ((IFatePlayer)PE).rdbt$getFatePowers().getDamageReduction(source,amt);
        }
        if (entity instanceof Mob mb && ((IMob)mb).roundabout$isVampire()) {
            if (source.is(DamageTypes.MOB_ATTACK) || source.is(DamageTypes.PLAYER_ATTACK)){
                return 0.15F;
            }
            if (source.is(DamageTypes.ARROW) || source.is(ModDamageTypes.BULLET)){
                return 0.2F;
            }
        }
        return 0;
    }
    public static float getDamageAdd(LivingEntity entity, DamageSource source, float amt){
        if (source.getEntity() != null) {
            if (source.getEntity() instanceof Player PE) {
                return ((IFatePlayer) PE).rdbt$getFatePowers().getDamageAdd(source, amt,entity)
                        + ((StandUser) PE).roundabout$getStandPowers().getDamageAdd(source, amt,entity);
            }
            if (source.getEntity() instanceof Mob mb && ((IMob) mb).roundabout$isVampire()) {
                if (source.is(DamageTypes.MOB_ATTACK) || source.is(DamageTypes.PLAYER_ATTACK)) {
                    return 0.4F;
                }
            }
        }
        return 0;
    }
    public static boolean isEvil(LivingEntity entity){
        if (entity instanceof Player PE){
            Byte fate = ((IPlayerEntity)PE).roundabout$getFate();
            if (fate == ZOMBIE.ordinal()){
                return isUndisguisedZombie(entity);
            }
            return fate == VAMPIRE.ordinal() || fate == PILLAR_MAN.ordinal() || fate == ULTIMATE_LIFEFORM.ordinal();
        }
        return false;
    }
    public static boolean isDaggerUpgraded(LivingEntity entity){
        if (entity instanceof Player PE){
            Byte fate = ((IPlayerEntity)PE).roundabout$getFate();
            if (fate == VAMPIRE.ordinal()){
                if (((IPlayerEntity) PE).rdbt$getVampireData().daggerSplatterLevel > 0) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isScary(LivingEntity entity){
        if (entity instanceof Player PE){
            return isUndisguisedZombie(entity);
        }
        return false;
    }
    public static boolean isVampireStrong(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == VAMPIRE.ordinal()
                    ||
                    ((IPlayerEntity)PE).roundabout$getFate() == ZOMBIE.ordinal();
        }
        return false;
    }
    public static boolean needsToEat(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == VAMPIRE.ordinal() ||
                    ((IPlayerEntity)PE).roundabout$getFate() == ZOMBIE.ordinal();
        }
        if (entity instanceof Mob mb && ((IMob)mb).roundabout$isVampire())
            return true;
        return false;
    }
    public static boolean hasHydrationBar(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == PLANKTON_COLONY.ordinal();
        }
        if (entity instanceof Mob)
            return false;
        return false;
    }
    public static boolean hasBloodHunger(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IPlayerEntity)PE).roundabout$getFate() == VAMPIRE.ordinal() ||
                    ((IPlayerEntity)PE).roundabout$getFate() == ZOMBIE.ordinal();
        }
        if (entity instanceof Mob mb && ((IMob)mb).roundabout$isVampire())
            return true;
        return false;
    }
    public static boolean canSeeInTheDark(LivingEntity entity){
        if (entity instanceof Player PE){
            return (((IFatePlayer)PE).rdbt$getFatePowers() instanceof VampireFate VP) || ((((IFatePlayer)PE).rdbt$getFatePowers() instanceof ZombieFate ZP &&
                    !ZP.isDisguised()));
        }
        return false;
    }
    public static boolean canCurrentlyAvoidSunlight(LivingEntity entity){

        if (entity != null && ((StandUser)entity).roundabout$getStandPowers() instanceof PowersWhiteAlbum PWA &&
                PWA.hasStandActive(entity) && !((StandUser)entity).roundabout$getGuardBroken()) {
            return true;
        }
        return false;

    }
    public static boolean takesSunlightDamage(LivingEntity entity){
        if (entity instanceof Player PE){
            if (PowerTypes.isErasingTime(entity)){
                return false;
            }
            if (PE.isCreative()){
                return false;
            }
            return (((IPlayerEntity)PE).roundabout$getFate() == VAMPIRE.ordinal() ||
                    ((IPlayerEntity)PE).roundabout$getFate() == ZOMBIE.ordinal()) &&
                    ClientNetworking.getAppropriateConfig().vampireSettings.sunDamagePercentPerDamageTick > 0;
        }
        if (entity instanceof Mob mb && (((IMob)mb).roundabout$isVampire() ||
                ((IMob)mb).roundabout$getFate() == ZOMBIE.ordinal()))
            return true;
        if (entity instanceof Zombiefish)
            return true;
        if (entity instanceof BaseMinion)
            return true;
        if (entity instanceof DIONPC)
            return true;
        if (entity instanceof FogCloneEntity fce && takesSunlightDamage(fce.player))
            return true;
        return false;
    }

    public static boolean isHidden(Entity entity){
        if (entity instanceof Player pl){
            if (((IFatePlayer)pl).rdbt$getFatePowers() instanceof ZombieFate zp) {
                if (pl.isPassenger() && !zp.isDisguised()) {
                    if (pl.getVehicle() instanceof LivingEntity le) {
                        if (!(le.hurtTime > 0 || pl.hurtTime > 0) &&
                                !(pl.isUsingItem()) && !(pl.swinging)) {
                            return true;
                        }
                    }
                }

            }

            if (pl.isSleeping() && pl.getSleepingPos().isPresent()){
                if (pl.level().getBlockState(pl.getSleepingPos().get()).is(ModBlocks.COFFIN_BLOCK)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isUndisguisedZombie(Entity entity){
        if (entity instanceof Player player){
            if (((IPlayerEntity)player).roundabout$getFate() == ZOMBIE.ordinal()){
                if (((IFatePlayer)player).rdbt$getFatePowers() instanceof ZombieFate zf && !zf.isDisguised()){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isTransforming(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IFatePlayer)PE).rdbt$isTransforming();
        }
        return false;
    }
    public static void setVampire(LivingEntity entity){
        if (entity instanceof Player PE){
            ((IPlayerEntity)PE).roundabout$setFate((byte) VAMPIRE.ordinal());
        }
    }
    public static void setZombie(LivingEntity entity){
        if (entity instanceof Player PE){
            ((IPlayerEntity)PE).roundabout$setFate((byte) ZOMBIE.ordinal());
        }
    }
    public static void setPlanktonColony(LivingEntity entity){
        if (entity instanceof Player PE){
            ((IPlayerEntity)PE).roundabout$setFate((byte) PLANKTON_COLONY.ordinal());
        }
    }
    public static void setHuman(LivingEntity entity){
        if (entity instanceof Player PE){
            ((IPlayerEntity)PE).roundabout$setFate((byte) HUMAN.ordinal());
        }
    }
    public static float getJumpHeightAddon(LivingEntity entity){
        if (entity instanceof Player PE){
            return ((IFatePlayer)PE).rdbt$getFatePowers().getJumpHeightAddon();
        }
        return 0;
    }
    public static float getJumpHeightPower(LivingEntity entity, boolean isOverOriginal){
        if (entity instanceof Player PE){
            return ((IFatePlayer)PE).rdbt$getFatePowers().getJumpHeightPower(isOverOriginal);
        }
        return 0;
    }


    public static void vampireKillDropAnimal(Entity vamp, Entity animal){
        if (ClientNetworking.getAppropriateConfig().vampireSettings.mobsDropParts) {
            if (vamp instanceof Player PE && isVampire(PE) && animal instanceof LivingEntity AE &&
                    ((IFatePlayer)PE).rdbt$getFatePowers() instanceof VampireFate vp
                    ) {
                ItemStack stack = ItemStack.EMPTY;
                if (animal instanceof MushroomCow){
                    stack= ModItems.MOOSHROOM_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Parrot){
                    stack= ModItems.PARROT_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Silverfish){
                    stack= ModItems.SILVERFISH_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Cat){
                    stack= ModItems.CAT_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Wolf){
                    stack= ModItems.DOG_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Ocelot){
                    stack= ModItems.OCELOT_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Chicken){
                    stack= ModItems.CHICKEN_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Axolotl){
                    stack= ModItems.AXOLOTL_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof PolarBear){
                    stack= ModItems.POLAR_BEAR_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Goat){
                    stack= ModItems.GOAT_REMAINS.getDefaultInstance().copy();}
                else if (animal instanceof Llama){
                    stack= ModItems.LLAMA_REMAINS.getDefaultInstance().copy();}
                if (!stack.isEmpty()){
                    ItemEntity drop = new ItemEntity(animal.level(),
                            animal.getX(), animal.getY(), animal.getZ(),
                            stack);
                    animal.level().addFreshEntity(drop);
                }
            }
        }
    }

    public static boolean isInSunlight(LivingEntity ent) {
        //You don't take sun damage in stopped time (like the ova)

        if (!((TimeStop) ent.level()).inTimeStopRange(ent)) {

            if (ClientNetworking.getAppropriateConfig().vampireSettings.canSurviveInRain) {
                if (ent.level().isRaining()) {
                    return false;
                }
            }

            Vec3 yes = ent.getEyePosition();
            Vec3 yes2 = ent.position();

            /**Vampires die under the sun, even under liquids*/
            int waterReach = ClientNetworking.getAppropriateConfig().vampireSettings.sunDamageUnderwaterReach;
            if (waterReach > 0) {
                for (var i = 0; i < waterReach; i++) {
                    if (ent.level().getBlockState(BlockPos.containing(yes)).liquid()) {
                        yes = yes.add(0, 1, 0);
                    } else {
                        i = 100;
                    }
                }
            }

            long timeOfDay = ent.level().getDayTime() % 24000L;
            boolean isRaining = ent.level().isRaining() || ent.level().isThundering();
            boolean isDay =  (!isRaining && timeOfDay < 12555L) || (isRaining && (timeOfDay > 30 && timeOfDay < 12555L)) || (timeOfDay > 23470 && !isRaining); // 0–12000 = day, 12000–24000 = night
            BlockPos atVec = BlockPos.containing(yes);
            BlockPos atVec2 = BlockPos.containing(yes2);
            if ((ent.level().canSeeSky(atVec) || ent.level().canSeeSky(atVec2)) &&
                    MainUtil.isSunDamageWorld(ent.level().dimension().location().getPath()) &&
                    isDay
            ) {
                return true;
            }
            return false;
        }
        return false;
    }
    public static boolean isInSunlight(LivingEntity ent, Vec3 vec) {
        //You don't take sun damage in stopped time (like the ova)

        if (!((TimeStop) ent.level()).inTimeStopRange(ent)) {

            if (ClientNetworking.getAppropriateConfig().vampireSettings.canSurviveInRain) {
                if (ent.level().isRaining()) {
                    return false;
                }
            }

            Vec3 yes = vec;
            Vec3 yes2 = vec.add(ent.getEyePosition().subtract(ent.getPosition(1F)));

            /**Vampires die under the sun, even under liquids*/
            int waterReach = ClientNetworking.getAppropriateConfig().vampireSettings.sunDamageUnderwaterReach;
            if (waterReach > 0) {
                for (var i = 0; i < waterReach; i++) {
                    if (ent.level().getBlockState(BlockPos.containing(yes)).liquid()) {
                        yes = yes.add(0, 1, 0);
                    } else {
                        i = 100;
                    }
                }
            }

            long timeOfDay = ent.level().getDayTime() % 24000L;
            boolean isDay = timeOfDay < 12555L || timeOfDay > 23470; // 0–12000 = day, 12000–24000 = night
            BlockPos atVec = BlockPos.containing(yes);
            BlockPos atVec2 = BlockPos.containing(yes2);
            if ((ent.level().canSeeSky(atVec) || ent.level().canSeeSky(atVec2)) &&
                    MainUtil.isSunDamageWorld(ent.level().dimension().location().getPath()) &&
                    isDay
            ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
