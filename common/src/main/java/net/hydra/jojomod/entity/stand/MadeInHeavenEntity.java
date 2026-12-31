package net.hydra.jojomod.entity.stand;

import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;

public class MadeInHeavenEntity extends FollowingStandEntity {
    public MadeInHeavenEntity(EntityType<? extends FollowingStandEntity> entityType, Level world) {
        super(entityType, world);
    }

    public static final byte
            PART_6 = 1,
            PART_6_MANGA = 2;
}
