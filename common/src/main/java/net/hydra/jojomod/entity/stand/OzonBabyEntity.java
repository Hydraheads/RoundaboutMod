package net.hydra.jojomod.entity.stand;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class OzonBabyEntity extends FollowingStandEntity {
    public OzonBabyEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
    }
    public static final byte
            PART8 = 1,
            NIGHT = 2;

    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
    }
    @Override
    public float getAnchorPlaceModified() {return getAnchorPlace()+11;}

}
