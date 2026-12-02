package net.hydra.jojomod.powers.power_types.spin;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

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

    public static boolean spawnThrownItem(LivingEntity thrower, ItemStack heldStack) {
        SpinThrowBehavior behavior = get(heldStack.getItem());
        if (behavior == null) {
            return false;
        }

        Level level = thrower.level();
        SpinThrownItemEntity projectile = new SpinThrownItemEntity(ModEntities.SPIN_THROWN_ITEM, thrower, level);
        ItemStack singleCopy = heldStack.copyWithCount(1);
        projectile.setItem(singleCopy);
        projectile.shootFromRotation(thrower, thrower.getXRot(), thrower.getYRot(), 0.0F, behavior.getSpeed(), 0.5F);

        behavior.onThrow(projectile, thrower, singleCopy);
        level.addFreshEntity(projectile);
        return true;
    }

    // add more item interactions and stuff here
    public static void bootstrap() {

        register(Items.SLIME_BALL, new SpinThrowBehavior() {
            @Override
            public void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
                if (result.getEntity() instanceof LivingEntity target) {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                }
            }
        });
    }
}