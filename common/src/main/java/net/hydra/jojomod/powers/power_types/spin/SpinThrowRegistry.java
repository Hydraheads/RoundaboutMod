package net.hydra.jojomod.powers.power_types.spin;

import net.hydra.jojomod.block.MagmaPuddleBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.SlimeBallPuddleBlock;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.hydra.jojomod.entity.projectile.WreckingBallSatelliteEntity;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpinThrowRegistry {
    private static final Map<Item, SpinThrowBehavior> BEHAVIORS = new HashMap<>();
    private static boolean initialized = false;

    private static void ensureInitialized() {
        if (!initialized) {
            initialized = true;
            bootstrap();
        }
    }

    public static void register(Item item, SpinThrowBehavior behavior) {
        BEHAVIORS.put(item, behavior);
    }

    public static boolean isValid(ItemStack stack) {
        ensureInitialized();
        return !stack.isEmpty() && BEHAVIORS.containsKey(stack.getItem());
    }

    public static SpinThrowBehavior get(Item item) {
        ensureInitialized();
        return BEHAVIORS.get(item);
    }

    public static SpinThrownItemEntity spawnThrownItem(LivingEntity thrower, ItemStack heldStack, byte throwType) {
        SpinThrowBehavior behavior = get(heldStack.getItem());
        if (behavior == null) {
            return null;
        }

        Level level = thrower.level();
        SpinThrownItemEntity projectile = new SpinThrownItemEntity(ModEntities.SPIN_THROWN_ITEM, thrower, level);
        ItemStack singleCopy = heldStack.copyWithCount(1);
        projectile.setItem(singleCopy);
        projectile.setThrowType(throwType);
        projectile.shootFromRotation(thrower, thrower.getXRot(), thrower.getYRot(), 0.0F, behavior.getSpeed(), 0.5F);

        behavior.onThrow(projectile, thrower, singleCopy);
        level.addFreshEntity(projectile);
        return projectile;
    }

    // add more item interactions and stuff here
    public static void bootstrap() {

        // oooh thats fun
        register(Items.SLIME_BALL, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (result.getEntity() instanceof LivingEntity target) {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                    placeGoo(projectile, target.getOnPos());
                }

            }


            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (!projectile.level().isClientSide) {
                    BlockPos blockpos = result.getBlockPos().relative(result.getDirection());
                    placeGoo(projectile, blockpos);
                }

            }
            @SuppressWarnings("deprecation")
            private void placeGoo(SpinThrownItemEntity projectile, BlockPos blockpos) {
                Vec3 center = blockpos.getCenter();
                double range = 1.6;
                for (BlockPos pos : BlockPos.betweenClosed(blockpos.offset(1, 0, 1), blockpos.offset(-1, 0, -1))) {
                    double dist2 = center.distanceToSqr(pos.getCenter());

                    if (dist2 > (range -(0.25f * projectile.level().getRandom().nextFloat()))) {
                        continue;
                    }

                    if (projectile.level().isEmptyBlock(pos) && ClaimsCheck.canPlaceBlock(projectile.getOwner(), pos)
                            && ModBlocks.SLIME_PUDDLE_BLOCK.canSurvive(ModBlocks.SLIME_PUDDLE_BLOCK.defaultBlockState(), projectile.level(), pos)
                    ) {
                        projectile.level().setBlockAndUpdate(pos, SlimeBallPuddleBlock.getState(projectile.level(), pos));
                    }
                }
            }
        });
        register(Items.MAGMA_CREAM, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (result.getEntity() instanceof LivingEntity target) {
                    if (!projectile.level().isClientSide()) {
                        result.getEntity().setSecondsOnFire(2);
                        placeGoo(projectile, target.getOnPos());
                    }
                }
            }

            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (!projectile.level().isClientSide) {
                    BlockPos blockpos = result.getBlockPos().relative(result.getDirection());
                    placeGoo(projectile, blockpos);
                }

            }
            //ty dogael
            @SuppressWarnings("deprecation")
            private void placeGoo(SpinThrownItemEntity projectile, BlockPos blockpos) {
                Vec3 center = blockpos.getCenter();
                double range = 1.6;
                for (BlockPos pos : BlockPos.betweenClosed(blockpos.offset(1, 0, 1), blockpos.offset(-1, 0, -1))) {
                    double dist2 = center.distanceToSqr(pos.getCenter());

                    if (dist2 > (range -(0.25f * projectile.level().getRandom().nextFloat()))) {
                        continue;
                    }

                    if (projectile.level().isEmptyBlock(pos) && ClaimsCheck.canPlaceBlock(projectile.getOwner(), pos)
                            && ModBlocks.MAGMA_PUDDLE_BLOCK.canSurvive(ModBlocks.MAGMA_PUDDLE_BLOCK.defaultBlockState(), projectile.level(), pos)
                    ) {
                        projectile.level().setBlockAndUpdate(pos, MagmaPuddleBlock.getState(projectile.level(), pos));
                    }
                }
            }
        });
        register(Items.FIRE_CHARGE, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (!projectile.level().isClientSide) {
                    Entity poorSod = result.getEntity();
                    Entity owner = projectile.getOwner();
                    int updateFire = poorSod.getRemainingFireTicks();
                    poorSod.setSecondsOnFire(5);
                    if (!poorSod.hurt(
                            // stupid fricking fireball damage source only accepts fireball entities grrrrrr
                            new DamageSource(projectile.level().registryAccess()
                                    .registryOrThrow(Registries.DAMAGE_TYPE)
                                    .getHolderOrThrow(owner == null ? DamageTypes.UNATTRIBUTED_FIREBALL : DamageTypes.FIREBALL),
                            projectile,
                            owner != null ? owner : projectile), 5.0F)) {
                        poorSod.setRemainingFireTicks(updateFire);
                    } else if (owner instanceof LivingEntity) {
                        projectile.doEnchantDamageEffects((LivingEntity) owner, poorSod);
                    }

                }
            }

            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (!projectile.level().isClientSide) {
                    Entity owner = projectile.getOwner();
                    if (MainUtil.getIsGamemodeApproriateForGrief(owner) && ClaimsCheck.canPlaceBlock(projectile.getOwner(), result.getBlockPos())) {
                        BlockPos $$2 = result.getBlockPos().relative(result.getDirection());
                        if (projectile.level().isEmptyBlock($$2)) {
                            projectile.level().setBlockAndUpdate($$2, BaseFireBlock.getState(projectile.level(), $$2));
                        }
                    }

                }
            }
        });
        register(Items.ENDER_PEARL, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (!(projectile.level() instanceof ServerLevel level)) {
                    return;
                }
                if (!(projectile.getOwner() instanceof LivingEntity owner)
                        || !(result.getEntity() instanceof LivingEntity target)
                        || owner == target
                        || !owner.isAlive() || owner.isRemoved()
                        || !target.isAlive() || target.isRemoved()) {
                    return;
                }

                DamageSource source = projectile.damageSources().thrown(projectile, owner);
                if (target.isDamageSourceBlocked(source)) {
                    return;
                }

                Vec3 ownerPos = owner.position();
                Vec3 targetPos = target.position();
                if (!canSafelyFitAt(level, owner, target, targetPos) || !canSafelyFitAt(level, target, owner, ownerPos)) {
                    return;
                }

                owner.stopRiding();
                target.stopRiding();
                owner.teleportTo(targetPos.x, targetPos.y, targetPos.z);
                target.teleportTo(ownerPos.x, ownerPos.y, ownerPos.z);
                owner.resetFallDistance();
                target.resetFallDistance();

                level.sendParticles(ParticleTypes.PORTAL, targetPos.x, targetPos.y + target.getBbHeight() * 0.5D, targetPos.z, 20, 0.3D, 0.5D, 0.3D, 0.1D);
                level.sendParticles(ParticleTypes.PORTAL, ownerPos.x, ownerPos.y + owner.getBbHeight() * 0.5D, ownerPos.z, 20, 0.3D, 0.5D, 0.3D, 0.1D);
            }

            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (projectile.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.PORTAL, projectile.getX(), projectile.getY() + 1.0D, projectile.getZ(), 32, 0.0D, 0.5D, 0.0D, 1.0D);
                }

                if (!projectile.level().isClientSide && !projectile.isRemoved()) {
                    Entity owner = projectile.getOwner();
                    if (owner instanceof ServerPlayer) {
                        ServerPlayer serverOwner = (ServerPlayer) owner;
                        if (serverOwner.connection.isAcceptingMessages() && serverOwner.level() == projectile.level() && !serverOwner.isSleeping()) {
                            if (projectile.level().random.nextFloat() < 0.05F && projectile.level().getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING)) {
                                Endermite endermite = (Endermite) EntityType.ENDERMITE.create(projectile.level());
                                if (endermite != null) {
                                    endermite.moveTo(owner.getX(), owner.getY(), owner.getZ(), owner.getYRot(), owner.getXRot());
                                    projectile.level().addFreshEntity(endermite);
                                }
                            }

                            if (owner.isPassenger()) {
                                serverOwner.dismountTo(projectile.getX(), projectile.getY(), projectile.getZ());
                            } else {
                                owner.teleportTo(projectile.getX(), projectile.getY(), projectile.getZ());
                            }

                            owner.resetFallDistance();
                            owner.hurt(projectile.damageSources().fall(), 5.0F);
                        }
                    } else if (owner != null) {
                        owner.teleportTo(projectile.getX(), projectile.getY(), projectile.getZ());
                        owner.resetFallDistance();
                    }

                    projectile.discard();
                }
            }

            private boolean canSafelyFitAt(ServerLevel level, Entity mover, Entity other, Vec3 destination) {
                AABB destBox = mover.getBoundingBox()
                        .move(destination.subtract(mover.position()))
                        .deflate(1.0E-7D);
                if (!level.getWorldBorder().isWithinBounds(destBox)) {
                    return false;
                }
                if (level.getBlockCollisions(mover, destBox).iterator().hasNext()) {
                    return false;
                }
                return level.getEntities(mover, destBox, e -> e != other && mover.canCollideWith(e)).isEmpty();
            }
        });
        register(Items.HEART_OF_THE_SEA, new SpinThrowBehavior() {
            private static final int STATE_FLYING = 0;
            private static final int STATE_OPEN = 1;
            private static final int STATE_DONE = 2;

            private static final int OPEN_AFTER_TICKS = 10;
            private static final int CONDUIT_DURATION = 160;
            private static final double BUFF_RANGE = 16.0D;
            private static final double ATTACK_RANGE = 8.0D;
            private static final ItemStack CONDUIT_DISPLAY = new ItemStack(Items.CONDUIT);

            @Override
            public float getSpeed() {
                return 1.2F;
            }

            @Override
            public float getGravity() {
                return 0.02F;
            }

            @Override
            public boolean shouldDropItemOnFinish() {
                return true;
            }

            @Override
            public boolean shouldHoldPosition(SpinThrownItemEntity projectile) {
                return projectile.getBehaviorState() == STATE_OPEN;
            }

            @Override
            public ItemStack getDisplayItem(SpinThrownItemEntity projectile) {
                return projectile.getBehaviorState() == STATE_OPEN ? CONDUIT_DISPLAY : projectile.getItem();
            }

            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (!projectile.level().isClientSide && !projectile.isReturning()
                        && projectile.getBehaviorState() == STATE_FLYING) {
                    open(projectile);
                }
            }

            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (!projectile.level().isClientSide && !projectile.isReturning()
                        && projectile.getBehaviorState() == STATE_FLYING) {
                    Vec3 pos = result.getLocation().add(
                            result.getDirection().getStepX() * 0.4D,
                            result.getDirection().getStepY() * 0.4D,
                            result.getDirection().getStepZ() * 0.4D
                    );
                    projectile.setPos(pos.x, pos.y, pos.z);
                    open(projectile);
                }
            }

            @Override
            public void onTick(SpinThrownItemEntity projectile) {
                if (!(projectile.level() instanceof ServerLevel level)) {
                    return;
                }

                int state = projectile.getBehaviorState();
                if (state == STATE_FLYING && !projectile.isReturning() && projectile.tickCount >= OPEN_AFTER_TICKS) {
                    open(projectile);
                    return;
                }
                if (state != STATE_OPEN) {
                    return;
                }

                int activeTicks = projectile.getStateTicks();
                if (activeTicks % 5 == 0) {
                    level.sendParticles(ParticleTypes.NAUTILUS,
                            projectile.getX(), projectile.getY(), projectile.getZ(),
                            4, 0.5D, 0.5D, 0.5D, 0.2D);
                }
                if (activeTicks % 20 == 0) {
                    List<Player> players = level.getEntitiesOfClass(Player.class,
                            projectile.getBoundingBox().inflate(BUFF_RANGE));
                    for (Player player : players) {
                        if (player.isInWaterOrRain()) {
                            player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 260, 0, true, true));
                        }
                    }
                }
                if (activeTicks % 40 == 0) {
                    List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class,
                            projectile.getBoundingBox().inflate(ATTACK_RANGE),
                            e -> e instanceof Enemy && e.isAlive() && e.isInWaterOrRain());
                    targets.stream()
                            .min(Comparator.comparingDouble(e -> e.distanceToSqr(projectile)))
                            .ifPresent(target -> {
                                target.hurt(level.damageSources().magic(), 4.0F);
                                level.playSound(null, projectile.getX(), projectile.getY(), projectile.getZ(),
                                        SoundEvents.CONDUIT_ATTACK_TARGET, SoundSource.PLAYERS, 1.0F, 1.0F);
                            });
                }
                if (activeTicks >= CONDUIT_DURATION) {
                    projectile.setBehaviorState(STATE_DONE);
                    projectile.triggerReturn();
                    level.playSound(null, projectile.getX(), projectile.getY(), projectile.getZ(),
                            SoundEvents.CONDUIT_DEACTIVATE, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
            }

            private void open(SpinThrownItemEntity projectile) {
                projectile.setBehaviorState(STATE_OPEN);
                projectile.setDeltaMovement(Vec3.ZERO);
                projectile.setNoGravity(true);
                projectile.level().playSound(null, projectile.getX(), projectile.getY(), projectile.getZ(),
                        SoundEvents.CONDUIT_ACTIVATE, SoundSource.PLAYERS, 1.0F, 1.0F);
            }
        });
        register(Items.EGG, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (!projectile.level().isClientSide) {
                    Entity poorSod = result.getEntity();
                    Entity owner = projectile.getOwner();
                    poorSod.hurt(ModDamageTypes.of(projectile.level(), ModDamageTypes.SPIN, projectile, owner == null ? projectile : owner), 1.0F);
                    Chicken chicken = EntityType.CHICKEN.create(projectile.level());
                    if (chicken != null) {
                        chicken.setAge(-24000);
                        chicken.moveTo(projectile.getX(), projectile.getY(), projectile.getZ(), projectile.getYRot(), 0.0F);
                        projectile.level().addFreshEntity(chicken);
                    }
                }
            }

            @Override
            public void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
                if (!projectile.level().isClientSide) {
                    Chicken chicken = EntityType.CHICKEN.create(projectile.level());
                    if (chicken != null) {
                        chicken.setAge(-24000);
                        chicken.moveTo(projectile.getX(), projectile.getY(), projectile.getZ(), projectile.getYRot(), 0.0F);
                        projectile.level().addFreshEntity(chicken);
                    }
                }
            }

            @Override
            public EntityType<?> getDisplayEntityType(SpinThrownItemEntity projectile) {
                return EntityType.CHICKEN;
            }
            @Override
            public void configureDisplayEntity(SpinThrownItemEntity projectile, Entity displayEntity) {
                if (displayEntity instanceof Chicken chicken) {
                    chicken.setAge(-24000);
                }
            }
        });
    }
}