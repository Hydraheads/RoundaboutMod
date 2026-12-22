package net.hydra.jojomod.entity.substand;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.block.RoundaboutDoor;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.projectile.GoBeyondEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.FleshBucketItem;
import net.hydra.jojomod.item.GlaiveItem;
import net.hydra.jojomod.item.KnifeItem;
import net.hydra.jojomod.item.ScissorItem;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersCatchTheRainbow;
import net.hydra.jojomod.stand.powers.PowersGreenDay;
import net.hydra.jojomod.stand.powers.PowersRatt;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static net.hydra.jojomod.util.MainUtil.roundaboutGetUsedItem;
import static net.hydra.jojomod.util.MainUtil.sendParticlesIfPossible;

public class SeperatedArmEntity extends StandEntity {

    String context = "left_hand";
    public final AnimationState floating = new AnimationState();
    public boolean Can_activate = true;
    public boolean Can_activate_special = false;
    public int FireworkLaunchTicks = 0;
    public Vec3 LaunchAngle = null;
    public int SpinTicks = 0;
    public BlockPos MiningPos = new BlockPos(0,-60,0);
    public String userUUID;
    public int neuteredSpinTicks = -1;

    public void setSpinTicks(int val){SpinTicks = val;};
    public void setNeuteredSpinTicks(int val){neuteredSpinTicks = val;}

    public static final byte
            IDLE=11;

    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
        if (this.getUser() != null) {
            if (this.getAnimation() == IDLE) {
                this.floating.startIfStopped(this.tickCount);
            } else {
                this.floating.stop();
            }

        }
    }



    public SeperatedArmEntity(EntityType<? extends StandEntity> $$0, Level $$1) {
        super($$0, $$1);
        forceVisible = true;
    }

    public void jump(Vec3 jumpT0Pos){
        Vec3 location = new Vec3(this.getX(),this.getY(),this.getZ());
        if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay PGD && this.level() instanceof ServerLevel SL) {
            SL.sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, PGD.getMoldDustParticleColor()), location.x,
                    location.y, location.z,
                    24,
                    0.005, 0.005, 0.005,
                    0.1);
        }
        //this.setDeltaMovement(jumpT0Pos);
        this.lookAt(EntityAnchorArgument.Anchor.EYES,jumpT0Pos);
        if(this.getMainHandItem().getItem() instanceof FireworkRocketItem FRE){

            level().playSound(null, this.blockPosition(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.PLAYERS, 1.0F, 1.0F);
            this.getMainHandItem().setCount(this.getMainHandItem().getCount() - 1);
            CompoundTag fireworks = getMainHandItem().getTag().getCompound("Fireworks");
            if(fireworks.contains("Flight")){
                FireworkLaunchTicks = (fireworks.getByte("Flight")) * 20;
            }
            this.setDeltaMovement((this.getLookAngle().multiply(1.5,1.5,1.5)).add(0,0,0));
        }else{
            this.setDeltaMovement((this.getLookAngle().multiply(1.5,1.5,1.5)).add(0,0.5,0));
        }

        LaunchAngle = this.getDeltaMovement();
        Can_activate = true;
        flyingTicks=0;
        MiningPos =  (BlockPos.containing(jumpT0Pos));
    }

    public void jump2(Vec3 jumpT0Pos){
        Vec3 location = new Vec3(this.getX(),this.getY(),this.getZ());
        if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay PGD && this.level() instanceof ServerLevel SL) {
            SL.sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, PGD.getMoldDustParticleColor()), location.x,
                    location.y, location.z,
                    24,
                    0.005, 0.005, 0.005,
                    0.1);
        }
        //this.setDeltaMovement(jumpT0Pos);
        this.lookAt(EntityAnchorArgument.Anchor.EYES,jumpT0Pos);
        if(this.getMainHandItem().getItem() instanceof FireworkRocketItem FRE){

            level().playSound(null, this.blockPosition(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.PLAYERS, 1.0F, 1.0F);
            this.getMainHandItem().setCount(this.getMainHandItem().getCount() - 1);
            CompoundTag fireworks = getMainHandItem().getTag().getCompound("Fireworks");
            if(fireworks.contains("Flight")){
                FireworkLaunchTicks = (fireworks.getByte("Flight")) * 20;
            }
            this.setDeltaMovement((this.getLookAngle().multiply(2,2,2)).add(0,0,0));
        }else{
            this.setDeltaMovement((this.getLookAngle().multiply(2,2,2)).add(0,0,0));
        }

        LaunchAngle = this.getDeltaMovement();
        Can_activate = true;
        flyingTicks=0;
        MiningPos = (BlockPos.containing(jumpT0Pos));

    }


    public BlockPos IsArmContactingBlock(){
        
        BlockPos Checkpos = this.getOnPos();

        for(int i = 0; i < 4; i = i + 1){
            if(!(this.level().getBlockState(Checkpos.above()).getBlock()instanceof AirBlock ) ){
                return Checkpos.above();
            }else if(!(this.level().getBlockState(Checkpos.below()).getBlock()instanceof AirBlock)){
                return Checkpos.below();
            }else if(!(this.level().getBlockState(Checkpos.south()).getBlock()instanceof AirBlock)){
                return Checkpos.south();
            }else if(!(this.level().getBlockState(Checkpos.north()).getBlock()instanceof AirBlock)){
                return Checkpos.north();
            }else if(!(this.level().getBlockState(Checkpos.east()).getBlock()instanceof AirBlock)){
                return Checkpos.east();
            }else if(!(this.level().getBlockState(Checkpos.west()).getBlock()instanceof AirBlock)){
                return Checkpos.west();
            }else{
                return null;
            }

          //  if(isColliding(Checkpos.above(),(this.level().getBlockState(Checkpos.above())))){
          //      return Checkpos.above();
          //  }else if(isColliding(Checkpos.below(),(this.level().getBlockState(Checkpos.below())))){
          //      return Checkpos.below();
          //  }else if(isColliding(Checkpos.south(),(this.level().getBlockState(Checkpos.south())))){
          //      return Checkpos.south();
          //  }else if(isColliding(Checkpos.north(),(this.level().getBlockState(Checkpos.north())))){
          //      return Checkpos.north();
          //  }else if(isColliding(Checkpos.east(),(this.level().getBlockState(Checkpos.east())))){
          //      return Checkpos.east();
         //   }else if(isColliding(Checkpos.west(),(this.level().getBlockState(Checkpos.west())))){
          //      return Checkpos.west();
         //   }else{
         //       return null;
         //   }


        }
        //return hitResult.getBlockPos();
        return Checkpos;
    }
    public int flyingTicks=0;
    @Override
    public boolean isValid(boolean userActive, LivingEntity thisStand, LivingEntity userEntity){
        return userEntity.isAlive() && !userEntity.isRemoved() && (!needsActive() || userActive) && validatePowers(userEntity);
    }
    @Override
    public void handleTickDownIfDupe(LivingEntity thisStand){
        TickDown();
    }
    @Override
    public boolean needsActive(){
        return false;
    }

    public int StartupTicks = 80;

    private Entity grabbedEntity = null;

    private boolean isInRain() {
        if (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowCanAlwaysUse) {
            return true;
        }else {
            BlockPos $$0 = this.blockPosition();
            return this.isRainingOrSnowingAt($$0) || this.isRainingOrSnowingAt($$0.west()) || this.isRainingOrSnowingAt($$0.east()) || this.isRainingOrSnowingAt($$0.north()) || this.isRainingOrSnowingAt($$0.south())
                    || this.isRainingOrSnowingAt(BlockPos.containing((double) $$0.getX(), this.getBoundingBox().maxY, (double) $$0.getZ()));
        }
    }
    private boolean isRainingOrSnowingAt(BlockPos $$0) {
        if (!this.level().isRaining()) {
            return false;
        } else if (!this.level().canSeeSky($$0)) {
            return false;
        } else if (this.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, $$0).getY() > $$0.getY()) {
            return false;
        } else {
            Biome biome = this.level().getBiome($$0).value();
            return biome.getPrecipitationAt($$0) == Biome.Precipitation.RAIN || biome.getPrecipitationAt($$0) == Biome.Precipitation.SNOW;
        }
    }

    //get the grabbed entity's "neck" position
    private Vec3 rayCastFromGrabbedEntity(double dist){
        int steps = (int) (Math.round(dist * 6) + 1);
        Vec3 CurrentCheckPos = grabbedEntity.getEyePosition();
        double xstep = (grabbedEntity.getLookAngle().x)/6 ;
        double zstep = (grabbedEntity.getLookAngle().z)/6 ;

        for(int i = 0; i < steps ;i ++){
            CurrentCheckPos = CurrentCheckPos.add(xstep,0,zstep);

            BlockPos bp = (BlockPos.containing(CurrentCheckPos));
            if(grabbedEntity.level().getBlockState(bp).getBlock() != Blocks.AIR
                    && grabbedEntity.level().getBlockState(bp).getBlock()!=Blocks.WATER
                    && grabbedEntity.level().getBlockState(bp).getBlock()!=Blocks.LAVA
                    && !grabbedEntity.level().getBlockState(bp).canBeReplaced()
            ) {
                return CurrentCheckPos;
            }
        }
        return CurrentCheckPos;
    }

    private int chokeTimer;

    @Override
    public void tick() {
        this.entityData.set(HELD_ITEM,this.getMainHandItem());
        tickeffects();
        if(this.getUser() != null) {
            if (((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow))) {
                if (!this.level().isClientSide) {
                    if (grabbedEntity != null) {
                        List<Entity> getNearEntity = MainUtil.getEntitiesInRange(this.level(), this.blockPosition(), 5F, this);
                        if (!getNearEntity.contains(grabbedEntity)) {
                            grabbedEntity = null;
                        }
                        if (isInRain() && grabbedEntity != null && grabbedEntity instanceof LivingEntity) {
                            this.setPos(rayCastFromGrabbedEntity(0.5).subtract(0, 0.5, 0));
                            this.lookAt(EntityAnchorArgument.Anchor.EYES, grabbedEntity.getEyePosition());

                            if (chokeTimer == 0) {
                                grabbedEntity.hurt(ModDamageTypes.of(this.level(), DamageTypes.DROWN), 2);
                                chokeTimer = 15;
                            } else {
                                chokeTimer--;
                            }
                            ((LivingEntity) grabbedEntity).addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 1), grabbedEntity);
                        } else {
                            grabbedEntity = null;
                        }
                    } else {
                        if (StartupTicks == 0) {
                            if (User != null && ((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow))) {
                                this.lookAt(EntityAnchorArgument.Anchor.EYES, User.getEyePosition());
                                this.setDeltaMovement(this.getLookAngle().multiply(0.4, 0.4, 0.4));
                            } else {
                                this.discard();
                            }
                        } else {
                            if (isInRain())
                                StartupTicks--;
                            else
                                StartupTicks = 0;
                        }
                    }
                    if (User != null) {
                        if (MainUtil.cheapDistanceTo(this.getX(), this.getY(), this.getZ(), User.getX(), User.getY(), User.getZ()) > 16) {
                            grabbedEntity = null;
                            StartupTicks = 0;
                        }
                    }
                }
            } else if (!((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay))){
                if (!this.level().isClientSide) {
                    this.setUser(null);
                    removearm();
                }
            }
        }
    }

    public void tickeffects() {
        if(!this.level().isClientSide()){
        if (User == null) {
            removearm();
        }} if (User != null) {
            if (getMainHandItem().getDamageValue() == getMainHandItem().getMaxDamage() - 1) {
                Can_activate = false;
                Can_activate_special = false;
            }
            this.setFadeOut((byte) 1);
            boolean client = this.level().isClientSide();
            LivingEntity user = this.getUser();
            if (!client) {

                if ((!(((StandUser) user).roundabout$getStandPowers() instanceof PowersGreenDay)) && (!(((StandUser) user).roundabout$getStandPowers() instanceof PowersCatchTheRainbow)) || (!user.isAlive())) {
                    removearm();
                } else if (user != null) {

                    if (((StandUser) user).roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                        if (((PGD.Off_hand_entity != null) && (PGD.Main_arm != null))) {
                            if (!((PGD.Main_arm.equals(this)) || PGD.Off_hand_entity.equals(this))) {
                                removearm();
                            }
                        } else if (PGD.Main_arm != null) {
                            if (!PGD.Main_arm.equals(this)) {
                                removearm();
                            }
                        } else if (PGD.Off_hand_entity != null) {
                            if (!PGD.Off_hand_entity.equals(this)) {
                                removearm();
                            }
                        }
                    }
                    if ((((StandUser) user).roundabout$getStandPowers() instanceof PowersCatchTheRainbow PCR)) {
                        if (PCR.Off_hand_entity != null) {
                            if (!((PCR.Off_hand_entity.equals(this)))) {
                                removearm();
                            }
                        }
                    }
                }

                if (!onGround()) {
                    flyingTicks += 1;
                } else {
                    flyingTicks = 0;
                }

                if (Can_activate_special || (Can_activate)) {

                    ItemStack item = (this.getMainHandItem());
                    if ((MainUtil.cheapDistanceTo(this.getX(), this.getY(), this.getZ(), MiningPos.getX(), MiningPos.getY(), MiningPos.getZ()) < 2)) {
                        boolean mine = true;
                        if (user instanceof ServerPlayer PE) {
                            mine = !((!this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) ||
                                    (PE.blockActionRestricted(PE.serverLevel(), MiningPos, PE.gameMode.getGameModeForPlayer())) ||
                                    (!this.level().mayInteract(PE, MiningPos)));
                        }
                        if (mine) {

                            BlockState block = (this.level().getBlockState(MiningPos));


                            boolean RightTier = false;

                            if (item.getItem() instanceof DiggerItem DI) {
                                RightTier = (
                                        (block.is(BlockTags.NEEDS_STONE_TOOL) && !(DI.getTier().equals(Tiers.WOOD)))
                                                ||
                                                (block.is(BlockTags.NEEDS_IRON_TOOL) && (DI.getTier().equals(Tiers.IRON) || DI.getTier().equals(Tiers.DIAMOND) || DI.getTier().equals(Tiers.NETHERITE)))
                                                ||
                                                (block.is(BlockTags.NEEDS_DIAMOND_TOOL) && DI.getTier().equals(Tiers.NETHERITE) || DI.getTier().equals(Tiers.DIAMOND))
                                                ||
                                                !(block.is(BlockTags.NEEDS_DIAMOND_TOOL) || block.is(BlockTags.NEEDS_STONE_TOOL) || block.is(BlockTags.NEEDS_IRON_TOOL))
                                );
                            }

                            RightTier = true;

                            boolean pickaxeable = block.is(BlockTags.MINEABLE_WITH_PICKAXE) && RightTier;
                            boolean axeable = block.is(BlockTags.MINEABLE_WITH_AXE) && RightTier;
                            boolean shovelable = block.is(BlockTags.MINEABLE_WITH_SHOVEL) && RightTier;

                            BlockState state = this.level().getBlockState(MiningPos);
                            ServerLevel level = (ServerLevel) this.level();

                            BlockPos targetpos = MiningPos;

                            if (this.getMainHandItem().getItem() instanceof PickaxeItem) {
                                if (pickaxeable) {

                                    BlockState bstate = this.level().getBlockState(targetpos);
                                    BlockEntity blockEnt = bstate.hasBlockEntity() ? this.level().getBlockEntity(targetpos) : null;
                                    Block.dropResources(bstate, this.level(), targetpos, blockEnt, this, this.getMainHandItem());
                                    level.destroyBlock(targetpos, false);

                                    this.setDeltaMovement(0, 0, 0);

                                    if (!(user instanceof Player PE && PE.isCreative())) {
                                        if (user instanceof ServerPlayer SP) {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), SP);
                                        }
                                        else {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), null);
                                        }
                                    }

                                    Can_activate = false;
                                }

                            } else if (this.getMainHandItem().getItem() instanceof ShovelItem) {
                                if (shovelable) {

                                    BlockState bstate = this.level().getBlockState(targetpos);
                                    BlockEntity blockEnt = bstate.hasBlockEntity() ? this.level().getBlockEntity(targetpos) : null;
                                    Block.dropResources(bstate, this.level(), targetpos, blockEnt, this, this.getMainHandItem());
                                    this.setDeltaMovement(0, 0, 0);
                                    level.destroyBlock(targetpos, false);
                                    if (!(user instanceof Player PE && PE.isCreative())) {
                                        if (user instanceof ServerPlayer SP) {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), SP);
                                        }
                                        else {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), null);
                                        }
                                    }

                                    Can_activate = false;
                                }

                            } else if (this.getMainHandItem().getItem() instanceof AxeItem) {
                                if (axeable) {

                                    BlockState bstate = this.level().getBlockState(targetpos);
                                    BlockEntity blockEnt = bstate.hasBlockEntity() ? this.level().getBlockEntity(targetpos) : null;
                                    Block.dropResources(bstate, this.level(), targetpos, blockEnt, this, this.getMainHandItem());
                                    level.destroyBlock(targetpos, false);
                                    this.setDeltaMovement(0, 0, 0);
                                    if (!(user instanceof Player PE && PE.isCreative())) {
                                        if (user instanceof ServerPlayer SP) {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), SP);
                                        }
                                        else {
                                            this.getMainHandItem().hurt(1, this.level().getRandom(), null);
                                        }
                                    }

                                    Can_activate = false;
                                }

                            }
                        }


                    }doAttack();
                }
                attractMobs();
                doSpin();
                if (grabbedEntity == null){
                    pickUpItems();
                }

                if (FireworkLaunchTicks > 0) {
                    FireworkLaunchTicks--;
                    this.setDeltaMovement(LaunchAngle);
                    ((ServerLevel) this.level()).sendParticles(ParticleTypes.FIREWORK,
                            this.getX(),
                            this.getY() + 0.15,
                            this.getZ(),
                            1, 0, 0, 0, 0);

                }
                for (int i = 0; i < 2; i = i + 1) {
                    double randX = Roundabout.RANDOM.nextDouble(-0.2, 0.2);
                    double randY = Roundabout.RANDOM.nextDouble(-0.1, 0.1);
                    double randZ = Roundabout.RANDOM.nextDouble(-0.2, 0.2);
                    if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                        ((ServerLevel) this.level()).sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD, PGD.getMoldParticleColor()),
                                this.getX() + randX,
                                this.getY() + randY + 0.15,
                                this.getZ() + randZ,
                                1, 0, 0, 0, 0);
                    } else if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow) {
                        ((ServerLevel) this.level()).sendParticles(ParticleTypes.SPLASH,
                                this.getX(),
                                this.getY() + 0.15,
                                this.getZ(),
                                1, 0, 0, 0, 0);
                    }
                }
                if (Can_activate && !onGround()) {
                    if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                        ((ServerLevel) this.level()).sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, PGD.getMoldDustParticleColor()),
                                this.getX(),
                                this.getY() + 0.15,
                                this.getZ(),
                                1, 0, 0, 0, 0);
                    } else if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow) {
                        ((ServerLevel) this.level()).sendParticles(ParticleTypes.SPLASH,
                                this.getX(),
                                this.getY() + 0.15,
                                this.getZ(),
                                1, 0, 0, 0, 0);
                    }
                }
            }
        }

            super.tick();

    }

    public boolean hasUsedItem = false;

    public void removearm(){
        if(userUUID == null){
            spawnAtLocation(this.getMainHandItem());
            discard();
            return;
        }
        if((level().getPlayerByUUID(UUID.fromString(userUUID)) != null)) {
            if ((level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY))
                    && (level().getPlayerByUUID(UUID.fromString(userUUID)).getInventory().getFreeSlot() > -1)) {
                level().getPlayerByUUID(UUID.fromString(userUUID)).getInventory().add(getMainHandItem());
            } else{
                spawnAtLocation(this.getMainHandItem());
            }
        }
        else{
            spawnAtLocation(this.getMainHandItem());
        }
        discard();
    }

    public void doSpin(){
        if(neuteredSpinTicks == 0){
            this.level().playSound(null,this.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
            neuteredSpinTicks --;
        }

        if(SpinTicks > 0){

            if(!(neuteredSpinTicks >= 0)) {
                this.setYRot(this.getYRot() + 25);
                this.setYHeadRot(this.getYHeadRot() + 45);
                if (IsArmContactingBlock() != null) {
                    if (level().getBlockState(IsArmContactingBlock()).getBlock() instanceof LeverBlock) {
                        ((LeverBlock) level().getBlockState(IsArmContactingBlock()).getBlock()).pull(level().getBlockState(IsArmContactingBlock()), this.level(), IsArmContactingBlock());
                    }
                    if (level().getBlockState(IsArmContactingBlock()).getBlock() instanceof ButtonBlock) {
                        ((ButtonBlock) level().getBlockState(IsArmContactingBlock()).getBlock()).press(level().getBlockState(IsArmContactingBlock()), this.level(), IsArmContactingBlock());
                    }
                }
                for (int i = 0; i < 1; i = i + 1) {
                    Vector3f dustColor = PowersGreenDay.defaultFloatDustColor();
                    if (User != null && ((StandUser) User).roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                        dustColor = PGD.getFloatDustParticleColor();
                    }
                    double randX = Roundabout.RANDOM.nextDouble(-0.3, 0.3);
                    double randY = Roundabout.RANDOM.nextDouble(-0.3, 0.3);
                    double randZ = Roundabout.RANDOM.nextDouble(-0.3, 0.3);
                    ((ServerLevel) level()).sendParticles(new DustParticleOptions(dustColor, 2f),
                            this.getX() + randX,
                            this.getY() + randY,
                            this.getZ() + randZ,
                            0, 0, 0.2, 0, 0);

                }
                SpinTicks--;
                Can_activate_special = true;


                if (getMainHandItem().getItem() instanceof SplashPotionItem SPI || getMainHandItem().getItem() instanceof LingeringPotionItem) {
                    ThrownPotion pot = new ThrownPotion(level(), this.getX(), this.getY(), this.getZ());
                    pot.setDeltaMovement(0, -1, 0);
                    pot.setItem(getMainHandItem());
                    level().addFreshEntity(pot);
                    this.getMainHandItem().setCount(0);

                } else if (getMainHandItem().getItem() instanceof BlockItem) {
                    Block block = ((BlockItem) getMainHandItem().getItem()).getBlock();
                    if (block instanceof WebBlock && !hasUsedItem && level().getBlockState(this.getOnPos()).isAir()) {
                        this.setDeltaMovement(0, 0, 0);
                        level().setBlockAndUpdate(this.getOnPos(), block.defaultBlockState());
                        this.getMainHandItem().setCount(this.getMainHandItem().getCount() - 1);
                        hasUsedItem = true;
                    }

                }
                if (getMainHandItem().getItem() instanceof EnderpearlItem EPI && !hasUsedItem) {
                    for (int i = 1; i < 44; i++) {
                        ((ServerLevel) this.level()).sendParticles(ParticleTypes.PORTAL, this.getX() + Roundabout.RANDOM.nextDouble(-1, 1),
                                this.getY() + Roundabout.RANDOM.nextDouble(-1, 1), this.getZ() + Roundabout.RANDOM.nextDouble(-1, 1),
                                1,
                                0, 0, 0,
                                3);
                    }
                    if (!level().isClientSide()) {
                        User.resetFallDistance();
                        User.teleportTo(this.getX(), this.getY(), this.getZ());
                        level().playSound(null, this.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);
                        level().playSound(null, this.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                    hasUsedItem = true;
                    // this.getUser().moveTo(new Vec3(getX(),getY(),getZ()));
                    this.getMainHandItem().setCount(this.getMainHandItem().getCount() - 1);
                }
            }else{
                neuteredSpinTicks --;
            }
        }else{
            hasUsedItem = false;
            this.getHeldItem();
            Can_activate_special = false;
        }
    }



    public void attractMobs(){
        List<Entity> damages = MainUtil.genHitbox(this.level(),this.getX(),this.getY(),this.getZ(),16,16,16);
        for(int j = 0;j<damages.size();j++) {
            Entity entity = damages.get(j);
            if(entity instanceof Mob mob){
                if(((entity instanceof Sheep || entity instanceof Cow || entity instanceof Goat) && (Ingredient.of(new ItemLike[]{Items.WHEAT})).test(getMainHandItem()))
                        ||(((entity instanceof Chicken || entity instanceof Parrot) && (Ingredient.of(new ItemLike[]{Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD})).test(getMainHandItem())))
                        ||(entity instanceof Pig && (Ingredient.of(new ItemLike[]{Items.CARROT, Items.POTATO, Items.BEETROOT})).test(getMainHandItem()))
                ) {
                    PathNavigation nav = mob.getNavigation();
                    Path path = nav.createPath(this.getX(), this.getY(), this.getZ(), 1);
                    if (path != null) {
                        nav.moveTo(path, 1);
                    }
                }
            }
        }

    }

    public void pickUpItems(){

        Item item = (this.getMainHandItem().getItem());
        ItemStack itemStack = (this.getMainHandItem());
        List<Entity> damages = MainUtil.genHitbox(this.level(),this.getX(),this.getY(),this.getZ(),3,3,3);

        for(int j = 0;j<damages.size();j++) {
            Entity entity = damages.get(j);
            item = (this.getMainHandItem().getItem());
            itemStack = (this.getMainHandItem());

            if(entity instanceof ItemEntity IE){
                if (IE.getItem().getItem().equals(item) || item instanceof AirItem){

                    for(int i = 0; i < IE.getItem().getCount(); i++){

                        if(itemStack.getCount() < itemStack.getMaxStackSize()){

                            if(item instanceof AirItem){
                                this.setItemInHand(InteractionHand.MAIN_HAND,IE.getItem());
                                IE.discard();
                            }else{
                                itemStack.setCount(itemStack.getCount() + 1);
                                IE.getItem().setCount(IE.getItem().getCount() - 1);
                            }
                        }

                    }

                }
            }
        }
    }



    public void doAttack() {
        LivingEntity user = this.getUser();
        Item item = (this.getMainHandItem().getItem());
        List<Entity> damages = List.of();
        if(Can_activate_special || Can_activate) {
             damages = MainUtil.genHitbox(this.level(), this.getX(), this.getY(), this.getZ(), 0.8, 0.8, 0.8);
            if (SpinTicks > 0) {
                damages = MainUtil.genHitbox(this.level(), this.getX(), this.getY(), this.getZ(), 1.3, 0.6, 1.3);
            }
        }

        boolean breakShield = item instanceof GlaiveItem || item instanceof AxeItem;

        for(int j = 0;j<damages.size();j++) {
            Entity entity = damages.get(j);
            if(entity instanceof EndCrystal){
                ((EndCrystal)entity).hurt(ModDamageTypes.of(level(), DamageTypes.PLAYER_ATTACK, this.getUser(), user), 1);
            }
            if (PowerTypes.isInADifferentExistence(this,entity)){
                continue;
            }

            if ((entity instanceof LivingEntity) && !((entity.equals(this) || entity.equals(user)) || entity instanceof StandEntity || entity instanceof ItemEntity)) {
                if (!(SpinTicks > 0)) {
                    if(user != null) {
                        ((StandUser) user).roundabout$getStandPowers().addEXP(1);
                    }
                }
                if ( SpinTicks > 0) {
                    if(!(neuteredSpinTicks > 0)) {
                        if (((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersGreenDay PGD)
                            if (this.getMainHandItem().isEmpty()) {
                                MainUtil.takeUnresistableKnockbackWithY2(entity, 0, 1.0, 0);

                                double diameter = 0.6d;
                                //ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, PGD.getMoldDustParticleColor())
                                for (int i = 0; i < 11; i = i + 1) {
                                    double xspawn = this.getX() + (diameter * Math.sin(i * 4));
                                    double yspawn = this.getY() + 0.2;
                                    double zspawn = this.getZ() + (diameter * Math.cos(i * 4));
                                    ((ServerLevel) this.level()).sendParticles(new DustParticleOptions(PGD.getFloatDustParticleColor(), 2F),
                                            xspawn,
                                            yspawn,
                                            zspawn,
                                            0, (this.getX() - xspawn) * 0.4, 0, (this.getZ() - zspawn) * 0.4, 0);
                                }
                            }
                    }
                }

                if(SpinTicks == 0) {
                    if (this.getMainHandItem().isDamageableItem() && !(user instanceof Player PE && PE.isCreative())) {
                        if (user instanceof ServerPlayer SP) {
                            this.getMainHandItem().hurt(1, this.level().getRandom(), SP);
                        }
                        else {
                            this.getMainHandItem().hurt(1, this.level().getRandom(), null);
                        }
                    }
                }

                if(item instanceof ScissorItem){
                    if (MainUtil.getMobBleed(entity)) {
                        MainUtil.makeBleed(entity, 0, 400, getUser());
                    }
                }

                if (item instanceof KnifeItem) {
                    Can_activate = false;
                    this.setDeltaMovement(0, 0, 0);
                    float $$2;
                    Entity $$1 = entity;

                    if (entity instanceof Player) {
                        $$2 = (float) (2.29F * (ClientNetworking.getAppropriateConfig().itemSettings.knifeDamageOnPlayers * 0.01));
                    } else {
                        $$2 = (float) (4.0F * (ClientNetworking.getAppropriateConfig().itemSettings.knifeDamageOnMobs * 0.01));
                        ;
                    }
                    if ($$1 instanceof LivingEntity $$3) {
                        int f = EnchantmentHelper.getEnchantmentLevel(Enchantments.PROJECTILE_PROTECTION, $$3);
                        $$2 = (float) ($$2 * (1 - (f * 0.03)));

                    }
                    if (SpinTicks > 1) {
                        $$2 = $$2 / 6;
                    }

                    Entity $$4 = this.getUser();
                    DamageSource $$5 = ModDamageTypes.of($$1.level(), ModDamageTypes.KNIFE, $$4);
                    SoundEvent $$6 = ModSounds.KNIFE_IMPACT_EVENT;
                    Vec3 DM = $$1.getDeltaMovement();
                    if ($$1.hurt($$5, $$2)) {

                        if ($$4 instanceof LivingEntity LE) {
                            LE.setLastHurtMob($$1);
                        }
                        if (MainUtil.getMobBleed($$1)) {
                            MainUtil.makeBleed($$1, 0, 400, getUser());
                        }
                        if ($$1.getType() == EntityType.ENDERMAN) {
                            return;
                        }

                        if ($$1 instanceof LivingEntity $$7) {
                            $$1.setDeltaMovement($$1.getDeltaMovement().multiply(0.4, 0.4, 0.4));
                            if ($$4 instanceof LivingEntity) {
                                EnchantmentHelper.doPostHurtEffects($$7, $$4);
                                EnchantmentHelper.doPostDamageEffects((LivingEntity) $$4, $$7);
                            }

                        }
                        this.playSound($$6, 1.0F, (this.random.nextFloat() * 0.2F + 0.9F));
                        this.getMainHandItem().setCount(this.getMainHandItem().getCount() - 1);
                    }
                    Vec3 location = new Vec3(this.getX(), this.getY(), this.getZ());
                    ((ServerLevel) this.level()).sendParticles(ParticleTypes.CRIT, location.x,
                            location.y, location.z,
                            16,
                            0.45, 0.45, 0.45,
                            0.1);

                } else if (this.getMainHandItem().getItem() instanceof ShieldItem) {
                    Can_activate = true;
                    if (entity instanceof Projectile && !(entity instanceof GoBeyondEntity)) {
                        entity.discard();

                        Vec3 location = new Vec3(this.getX(), this.getY(), this.getZ());
                        ((ServerLevel) this.level()).sendParticles(ModParticles.PUNCH_MISS, location.x,
                                location.y, location.z,
                                1,
                                0, 0, 0,
                                0.1);


                    }
                } else {
                    if(entity instanceof LivingEntity LE) {
                        if (!((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow))) {
                            if (breakShield && ((StandUser) LE).roundabout$getStandPowers().interceptGuard()
                                    && LE.isBlocking() && !((StandUser) LE).roundabout$isGuarding()) {
                                knockShield2(entity, 60);
                            } else {
                                knockShield2(entity, 40);
                            }
                        }
                        if (!((StandUser) LE).roundabout$isGuarding() && !LE.isBlocking()) {
                            Can_activate = false;
                            this.setDeltaMovement(0, 0, 0);
                            Vec3 location = new Vec3(this.getX(), this.getY(), this.getZ());
                            ((ServerLevel) this.level()).sendParticles(ParticleTypes.CRIT, location.x,
                                    location.y, location.z,
                                    16,
                                    0.45, 0.45, 0.45,
                                    0.1);
                            if (entity instanceof Player) {
                                entity.hurt(ModDamageTypes.of(level(), DamageTypes.PLAYER_ATTACK, this.getUser(), user), (Double.valueOf(this.getAttributeValue(Attributes.ATTACK_DAMAGE)).floatValue()) * 1f);
                                entity.hurt(ModDamageTypes.of(level(), ModDamageTypes.ARMTHROW, this.getUser(), user), 1.0f);
                            } else {
                                entity.hurt(ModDamageTypes.of(level(), DamageTypes.PLAYER_ATTACK, this.getUser(), user), (Double.valueOf(this.getAttributeValue(Attributes.ATTACK_DAMAGE)).floatValue()) * 1f);
                            }

                            if (((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow))){
                                if (grabbedEntity == null) {
                                    grabbedEntity = entity;
                                    chokeTimer = 80;
                                    spawnAtLocation(this.getMainHandItem());
                                    this.setItemInHand(InteractionHand.MAIN_HAND,ItemStack.EMPTY);
                                }
                            }
                        } else if ((((StandUser) this.getUser()).roundabout$getStandPowers() instanceof PowersCatchTheRainbow)) {
                            Can_activate = false;
                            this.setDeltaMovement(0, 0, 0);
                        }
                    } else {
                        entity.hurt(ModDamageTypes.of(level(), DamageTypes.PLAYER_ATTACK, this.getUser(), user), (Double.valueOf(this.getAttributeValue(Attributes.ATTACK_DAMAGE)).floatValue()) * 1f);
                    }
                }
            }

        }
    }

    public boolean knockShield2(Entity entity, int duration){

        if (entity != null && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof LivingEntity) {
                if (((LivingEntity) entity).isBlocking()) {

                    if (entity instanceof Player){
                        ItemStack itemStack = ((LivingEntity) entity).getUseItem();
                        Item item = itemStack.getItem();
                        if (item.getUseAnimation(itemStack) == UseAnim.BLOCK) {
                            ((LivingEntity) entity).releaseUsingItem();
                            ((Player) entity).stopUsingItem();
                        }
                        ((Player) entity).getCooldowns().addCooldown(Items.SHIELD, duration);
                        entity.level().broadcastEntityEvent(entity, EntityEvent.SHIELD_DISABLED);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean isInvulnerableTo(DamageSource $$0) {
        return true;
    }


    @Override
    public boolean fireImmune() {
        return true;
    }


    /**USER_ID is the mob id of the stand's user. Needs to be stored as an int,
     * because clients do not have access to UUIDS.*/
    protected static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(SeperatedLegsEntity.class,
            EntityDataSerializers.INT);

    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
                0.2F).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }

    @Override
    public boolean canCollideWith(Entity $$0) {
        return false;
    }

    @Override
    protected AABB makeBoundingBox() {
        return super.makeBoundingBox();
    }

    @Override
    public boolean hasNoPhysics() {
        return StartupTicks == 0;
    }

    @Override
    protected boolean isHorizontalCollisionMinor(Vec3 $$0) {
        return super.isHorizontalCollisionMinor($$0);
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean isPushedByFluid() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }

    @Override
    public boolean isOnPortalCooldown() {
        return true;
    }

    public boolean standCanShowName() {
        return false;
    }

    public boolean canChangeDimensions() {
        return false;
    }
}
