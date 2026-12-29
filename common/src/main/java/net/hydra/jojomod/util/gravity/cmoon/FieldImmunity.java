package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.item.ModItems;
import java.util.UUID;

import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class FieldImmunity {
    private static final String EXPOSED_UNTIL = "cmoon_field_exposed_until";
    public static final int RECOVERY_TICKS = 1200;

    private FieldImmunity() {}

    public static long deadline(float health, float maximum, long now, long previous) {
        return maximum > 0 && health < maximum * .5f ? Math.max(previous, now + RECOVERY_TICKS) : previous;
    }

    public static boolean allows(LivingEntity target, UUID owner) {
        if (target.getUUID().equals(owner)) return false;
        if (!(target instanceof Player)) return true;
        var disc = ((StandUser) target).roundabout$getStandDisc();
        if (!(disc.is(ModItems.STAND_DISC_C_MOON) || disc.is(ModItems.MAX_STAND_DISC_C_MOON))) return true;
        long now = target.level().getGameTime();
        var data = Services.PLATFORM.entityData(target);
        long until = deadline(target.getHealth(), target.getMaxHealth(), now, data.getLong(EXPOSED_UNTIL));
        if (until > now) {
            data.putLong(EXPOSED_UNTIL, until);
            return true;
        }
        data.remove(EXPOSED_UNTIL);
        return false;
    }
}
