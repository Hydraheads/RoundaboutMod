package net.hydra.jojomod.entity.stand;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class GreenDayEntity extends FollowingStandEntity{

    public GreenDayEntity(EntityType<? extends Mob> entityType, Level world) { super(entityType, world); }
    public static final byte
            PART_FIVE_GREEN_DAY = 1,
            RED_DAY = 2,
            TEAL_DAY = 3,
            BROCOLLI = 4,
            RED_NIGHT = 5,
            GORGONZOLA = 6,
            SILENCE = 7,
            TF_CENTURY = 8,
            AMERICAN_IDIOT = 9,
            NIMROD = 10,
            SAVIOURS = 11,
            MOUTH = 12,
            BETA = 13,
            CACTUS = 14,
            LOCACACA = 15;
    public final AnimationState hideFists = new AnimationState();
    public final AnimationState hideLeg = new AnimationState();
    public final AnimationState kick_barrage = new AnimationState();
    public final AnimationState kick_barrage_end = new AnimationState();
    public final AnimationState kick_barrage_windup = new AnimationState();
    public final AnimationState mold_spread_gd = new AnimationState();

    public static byte
        MOLD_SPREAD = 121;

    public boolean Emissive(){
        return this.getSkin() == 5 ;
    }

    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
        if (this.getUser() != null) {
            if (this.getAnimation() != 12) {
                this.hideFists.startIfStopped(this.tickCount);
            } else {
                this.hideFists.stop();
            }
            if (this.getAnimation() != 80) {
                this.hideLeg.startIfStopped(this.tickCount);
                this.kick_barrage.stop();
            } else {
                this.hideLeg.stop();
                this.kick_barrage.startIfStopped(this.tickCount);
            }


            if (this.getAnimation() == 42) {
                this.kick_barrage_windup.startIfStopped(this.tickCount);
            } else {
                this.kick_barrage_windup.stop();
            }

            if (this.getAnimation() == 43) {
                this.kick_barrage_end.startIfStopped(this.tickCount);
            } else {
                this.kick_barrage_end.stop();
            }

            if(this.getAnimation() == MOLD_SPREAD) {
                this.mold_spread_gd.startIfStopped(this.tickCount);
            }else {
                this.mold_spread_gd.stop();
            }

        }
    }

}
