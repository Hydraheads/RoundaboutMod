package net.hydra.jojomod.entity.stand;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;

public class TwoHundredBalloonsEntity extends FollowingStandEntity {
    public TwoHundredBalloonsEntity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
    }
    public static final byte
            MANGA = 1,
            YELLOW = 2,
            GREEN = 3,
            BLUE = 4,
            WHITE = 5,
            CHERRY = 6,
            TOMATO = 7,
            WATERMENLON = 8,
            NOON = 9,
            LUFTBALLONS = 10,
            NERD = 11;

    @Override
    public void setPose(Pose $$0) {
        super.setPose($$0);
    }

}
