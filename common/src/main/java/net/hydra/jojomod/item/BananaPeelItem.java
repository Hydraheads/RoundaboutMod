package net.hydra.jojomod.item;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.BananaPeelEntity;
import net.hydra.jojomod.entity.projectile.KnifeEntity;
import net.hydra.jojomod.entity.projectile.MatchEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersGoldExperience;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class BananaPeelItem extends Item {
    public static final float SHOOT_POWER = 0.9F;
    public BananaPeelItem(Properties $$0) {
        super($$0);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack $$0) {
        return UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack $$0) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level $$0, Player $$1, InteractionHand $$2) {
        ItemStack $$3 = $$1.getItemInHand($$2);
        $$1.startUsingItem($$2);
        return InteractionResultHolder.consume($$3);
    }

    @Override
    public void releaseUsing(ItemStack $$0, Level $$1, LivingEntity $$2, int $$3) {
        if ($$2 instanceof Player $$4) {
            int $$5 = this.getUseDuration($$0) - $$3;
            if ($$5 >= 10) {
                if (!$$1.isClientSide) {
                    $$0.hurtAndBreak(1, $$4, $$1x -> $$1x.broadcastBreakEvent($$2.getUsedItemHand()));
                    BananaPeelEntity $$7 = new BananaPeelEntity($$4, $$1);
                    $$7.shootFromRotation($$4, $$4.getXRot(), $$4.getYRot(), -3F, SHOOT_POWER, 1.0F);

                    $$1.addFreshEntity($$7);
                    $$1.playSound(null, $$7, ModSounds.MATCH_THROW_EVENT, SoundSource.PLAYERS, 0.9F, 1.0F);
                    if (!$$4.getAbilities().instabuild) {
                        $$0.shrink(1);
                    }
                    $$4.getCooldowns().addCooldown(this, 10);
                }

                $$4.awardStat(Stats.ITEM_USED.get(this));
            }
        }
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
                    context.getPlayer().getCooldowns().addCooldown(this, 10);
                }

                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.PASS;
    }
}
