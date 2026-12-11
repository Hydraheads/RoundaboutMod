package net.hydra.jojomod.entity.gold_experience;

import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.PowerTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface GELifeform {
    boolean isReflectingDamage();
    void setReflectingDamage(boolean reflecting);

    @Nullable
    UUID getCreatorUUID();
    void setCreatorUUID(@Nullable UUID uuid);

    @Nullable
    LivingEntity getCreator();
    void setCreator(@Nullable LivingEntity creator);

    int getLifespan();
    void setLifespan(int ticks);

    ItemStack getSourceItem();
    void setSourceItem(ItemStack stack);

    int GROW_DURATION_TICKS = 10;

    default boolean isGrowing(LivingEntity self) {
        return self.tickCount < GROW_DURATION_TICKS;
    }

    default float getGrowthProgress(LivingEntity self, float partialTicks) {
        return Math.min(1.0F, (self.tickCount + partialTicks) / (float) GROW_DURATION_TICKS);
    }

    default float getGrowthScale(LivingEntity self, float partialTicks) {
        float progress = getGrowthProgress(self, partialTicks);
        return 0.05F + 0.95F * (1.0F - (float) Math.pow(1.0F - progress, 3.0));
    }

    default float getItemShrinkScale(LivingEntity self, float partialTicks) {
        float progress = getGrowthProgress(self, partialTicks);
        return Math.max(0.0F, 1.0F - progress);
    }

    default boolean isValidTarget(LivingEntity entity) {
        return entity != this
                && (this.getCreatorUUID() != null && !this.getCreatorUUID().equals(entity.getUUID()))
                && entity.isAlive()
                && (entity instanceof Mob || entity instanceof Player)
                && !(entity instanceof GELifeform)
                && !(entity instanceof StandEntity)
                && !(PowerTypes.isInADifferentExistence((Entity) this, entity))
                && !(entity instanceof TamableAnimal TA && TA.getOwner() != null && TA.getOwner().is(getCreator()));
    }
}