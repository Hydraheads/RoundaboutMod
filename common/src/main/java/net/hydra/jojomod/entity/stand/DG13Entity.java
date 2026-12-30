package net.hydra.jojomod.entity.stand;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class DG13Entity extends D4CEntity{
    public DG13Entity(EntityType<? extends Mob> entityType, Level world) {
        super(entityType, world);
    }
    public final AnimationState scytheON = new AnimationState();
    public final AnimationState scytheOFF = new AnimationState();
    @Override
    public void setupAnimationStates() {
        super.setupAnimationStates();
        byte anim = this.getAnimation();
        if (anim == IMPALE_2) {
            this.scytheON.stop();
            this.scytheOFF.stop();
        } else {
            if (anim == CHOP) {
                this.scytheON.startIfStopped(this.tickCount);
                this.scytheOFF.stop();
            } else {
                this.scytheOFF.startIfStopped(this.tickCount);
                this.scytheON.stop();
            }
        }
    }
}
