package net.hydra.jojomod.entity.mobs;

import net.hydra.jojomod.entity.visages.JojoNPC;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class PlanktonColonyEntity extends JojoNPC {

    public PlanktonColonyEntity(EntityType<? extends PlanktonColonyEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    public final AnimationState idle = new AnimationState();
    private int idleTimeOut = 0;

    @Override
    public void tick() {
        super.tick();

        if(this.level().isClientSide()) {

        }
    }

    @Override
    public void setupAnimationStates() {

    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.ATTACK_DAMAGE, 2.5)
                .add(Attributes.ARMOR, 2);
    }
}
