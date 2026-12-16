package net.hydra.jojomod.item;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.BananaPeelEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class BananaPeelItem extends Item {

    public BananaPeelItem(Properties $$0) {
        super($$0);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isCrouching()) {
            Level $$1 = context.getLevel();
            if (!($$1 instanceof ServerLevel)) {
                return InteractionResult.SUCCESS;
            }
            else {
                ItemStack $$2 = context.getItemInHand();
                BlockPos $$3 = context.getClickedPos();
                Direction $$4 = context.getClickedFace();
                BlockState $$5 = $$1.getBlockState($$3);

                BlockPos $$9;
                if ($$5.getCollisionShape($$1, $$3).isEmpty()) {
                    $$9 = $$3;
                }
                else {
                    $$9 = $$3.relative($$4);
                }

                EntityType<?> $$11 = ModEntities.BANANA_PEEL;
                BananaPeelEntity ent = ((BananaPeelEntity) $$11.spawn((ServerLevel) $$1, $$2, context.getPlayer(), $$9,
                        MobSpawnType.MOB_SUMMONED, true,
                        !Objects.equals($$3, $$9) && $$4 == Direction.UP));
                if (ent != null) {
                    ent.setYRot(context.getPlayer().getYRot());
                    ent.setOwner(context.getPlayer());
                    $$2.shrink(1);
                    $$1.gameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, $$3);
                }

                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.PASS;
    }
}
