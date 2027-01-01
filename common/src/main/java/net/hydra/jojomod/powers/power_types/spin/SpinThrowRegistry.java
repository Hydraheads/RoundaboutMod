package net.hydra.jojomod.powers.power_types.spin;

import net.hydra.jojomod.block.MagmaPuddleBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.SlimeBallPuddleBlock;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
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
                    int $$3 = poorSod.getRemainingFireTicks();
                    poorSod.setSecondsOnFire(5);
                    if (!poorSod.hurt(
                            // stupid fricking fireball damage source only accepts fireball entities grrrrrr
                            new DamageSource(projectile.level().registryAccess()
                                    .registryOrThrow(Registries.DAMAGE_TYPE)
                                    .getHolderOrThrow(owner == null ? DamageTypes.UNATTRIBUTED_FIREBALL : DamageTypes.FIREBALL),
                            projectile,
                            owner != null ? owner : projectile), 5.0F)) {
                        poorSod.setRemainingFireTicks($$3);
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
    }
}