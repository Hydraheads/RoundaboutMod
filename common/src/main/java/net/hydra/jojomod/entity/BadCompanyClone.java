package net.hydra.jojomod.entity;

import net.hydra.jojomod.entity.visages.CloneEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class BadCompanyClone extends CloneEntity {
    protected BadCompanyClone(EntityType<? extends PathfinderMob> $$0, Level $$1) {
        super($$0, $$1);
    }

    /** note, I need help with other people, since it seen that, making a clone of player has some issues,
     * it implies that the user will be treated as a mob and not even as a stand user, it also needs to keep
     * stuff as freezing, armor and such, killer queen mobPlant for example probably wouldn't drop hands of the
     * player, sheer heart attack may try to target the stand entity flying instead of the player, mobs also would try to
     * attack the stand instead of player.
     *
     * all of those issues seen to be resolved with king crimson, but I am still unsure,
     * since in most cases it needed to change the code of others stands to make it work with that system.
     * So maybe we can figure out a system which will make it something better in code organization wise?
     *
     * question: can we have a util like the KC clone cloning stuff but for any type of CloneEntity?
     */

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.281).add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 0);
    }
}
