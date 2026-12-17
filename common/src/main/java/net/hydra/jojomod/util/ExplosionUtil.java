package net.hydra.jojomod.util;

import java.util.HashSet;
import java.util.List;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import org.joml.Vector3f;

//import net.hydra.jojomod.client.ClientNetworking;
//import net.hydra.jojomod.event.ModParticles;
//import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class ExplosionUtil {
	
	//private static ArrayList<String> blowableBlocksBlackList = Lists.newArrayList("minecraft:bedrock", "minecraft:obsidian");
	
	public static boolean isBlockBlackListed(BlockState bs) {
		ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());

		return (MainUtil.standBlockExplosionBlacklist != null && !MainUtil.standBlockExplosionBlacklist.isEmpty()
				&& rl != null && MainUtil.standBlockExplosionBlacklist.contains(rl.toString())) && !bs.isAir();
	}

	public static void explodeEffects(Vec3 pos, Entity self, SimpleParticleType particle, float range) {
		explodeEffects(pos, self, particle, new Vec3(range, range+0.3f, range), 18);
	}

    public static void explodeEffects(Vec3 pos, Entity self, SimpleParticleType particle, float range, int amount) {
		explodeEffects(pos, self, particle, new Vec3(range, range+0.3f, range), amount);
	}

	public static void explodeEffects(Vec3 pos, Level level, SimpleParticleType particle, Vec3 range, int amount) {

    	((ServerLevel) level).sendParticles(particle,
                pos.x,
                pos.y+1.0f,
                pos.z,
                amount, range.x, range.y, range.z, 1.0);

    	((ServerLevel) level).sendParticles(new DustParticleOptions(new Vector3f(0.02F, 0.02F, 0.04F), 2f),
    			pos.x,
                pos.y+1.0f,
                pos.z,
                (int)Math.floor(amount*0.66), range.x, range.y+0.6, range.z, 0.001);

    }
	public static void explodeEffects(Vec3 pos, Entity self, SimpleParticleType particle, Vec3 range, int amount) {

    	MainUtil.sendParticlesIfPossible(self, self.level(), particle,
                pos.x,
                pos.y+1.0f,
                pos.z,
                amount, range.x, range.y, range.z, 1.0);

		MainUtil.sendParticlesIfPossible(self, self.level(), new DustParticleOptions(new Vector3f(0.02F, 0.02F, 0.04F), 2f),
    			pos.x,
                pos.y+1.0f,
                pos.z,
                (int)Math.floor(amount*0.66), range.x, range.y+0.6, range.z, 0.001);

    }

	public static HashSet<LivingEntity> explosionHurtWithMulti(Vec3 pos, DamageSource dmgSource, Level level, float damage, float knockBack, float range, float mobMult, float playerMult) {
		return explosionHurtBaseWithMulti(false, pos, dmgSource, null, level, damage,  knockBack, range, mobMult, playerMult);
	}

	public static HashSet<LivingEntity> explosionHurtSneakyWithMulti(Vec3 pos, DamageSource dmgSource, DamageSource sneakyDmgSource, Level level, float damage, float knockBack, float range, float mobMult, float playerMult) {
		return explosionHurtBaseWithMulti(true, pos, dmgSource, sneakyDmgSource, level, damage, knockBack, range, mobMult, playerMult);
	}

	public static HashSet<LivingEntity> explosionHurtBaseWithMulti(Boolean sneaky, Vec3 pos, DamageSource dmgSource, DamageSource sneakyDmgSource, Level level, float damage, float knockBack, float range, float mobMult, float playerMult) {
		return explosionHurtBaseWithMulti(sneaky, pos, dmgSource, sneakyDmgSource, level, damage, knockBack, range, mobMult, playerMult, false);
	}
	public static HashSet<LivingEntity> explosionHurtBaseWithMulti(Boolean sneaky, Vec3 pos, DamageSource dmgSource, DamageSource notSeenDamage, Level level, float damage, float knockBack, float range, float mobMult, float playerMult, boolean hurtItems) {
		List<Entity> damages = MainUtil.genHitbox(level, pos.x(), pos.y(), pos.z(), range, range, range);

		Entity causer = dmgSource.getEntity();

		HashSet<LivingEntity> victims = new HashSet<>();

        for (Entity entity : damages) {
            if (!(entity.isAttackable() || (entity instanceof ItemEntity && hurtItems))) {
                continue;
            }

			boolean isStandCheck = false;
			if (entity instanceof StandEntity SE) {
				if (!SE.canStandBeHurt() && victims.contains(SE.getUser())) {
					continue;
				}else {
					if (SE instanceof FollowingStandEntity FSE
							&& FSE.getOffsetType() != OffsetIndex.LOOSE && FSE.getOffsetType() != OffsetIndex.LOOSE_NOLEAN
							&& FSE.getOffsetType() != OffsetIndex.LOOSE_STYLE) {
						continue;
					}
					isStandCheck = true;
				}
			}

            if (entity instanceof Player PL && (PL.isCreative() || PL.isSpectator())) {
                continue;
            }

            double dist = entity.distanceToSqr(pos);
            float percUnhand = ((float) dist / (range * range * range));
            float perc = 1.0f - (percUnhand * 0.85f);
            float percKnockback = 1.0f - (percUnhand * 0.5f);

            boolean hasSeen = true;

            if (sneaky && entity instanceof LivingEntity LE && causer != null) {
                hasSeen = (LE.hasLineOfSight(causer));
            }

			boolean hurtCheck;

            if (hasSeen || MainUtil.isBossMob(entity)) {
                if (MainUtil.getReducedDamage(entity)) {
					hurtCheck = entity.hurt(dmgSource, perc * damage * playerMult);
                } else {
					hurtCheck = entity.hurt(dmgSource, perc * damage * mobMult);
                }
            } else {
                if (MainUtil.getReducedDamage(entity)) {
					hurtCheck = entity.hurt(notSeenDamage == null ? dmgSource : notSeenDamage, perc * damage * playerMult);
                } else {
					hurtCheck = entity.hurt(notSeenDamage == null ? dmgSource : notSeenDamage, perc * damage * mobMult);
                }
            }

			if (hurtCheck) {
				if (entity instanceof LivingEntity LE && !(LE instanceof ArmorStand)) {
					if (entity instanceof StandEntity SE) {
						victims.add(SE.getUser());
					}else {
						victims.add(LE);
					}
				}
			}
			if (!isStandCheck || hurtCheck) {
				Vec3 knockbackUnhand = new Vec3(entity.getX() - pos.x(), entity.getY() - pos.y(), entity.getZ() - pos.z());
				Vec3 knockback = knockbackUnhand.normalize().scale(Math.min(knockBack, percKnockback * knockBack));

				MainUtil.takeLiteralUnresistableKnockbackWithY(entity, knockback.x, knockback.y, knockback.z);
			}
        }

		return victims;
	}

	public static void explodeBlocks(BlockPos location, Level level, Float range, Entity causer) {
		explodeBlocksBase(location, level, range, false, causer);
	}

	public static void explodeBlocksIgnoreOres(BlockPos location, Level level, Float range, Entity causer) {
		explodeBlocksBase(location, level, range, true, causer);
	}

	public static void explodeBlocksBase(BlockPos location, Level level, Float range, boolean ignoreOres, Entity causer) {
		explodeBlocksBase(location, level, range, ignoreOres, causer, false);
	}
	public static void explodeBlocksBase(BlockPos location, Level level, Float range, boolean ignoreOres, Entity causer, boolean useTool) {

		if (ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims) {
			return;
		}

		Vec3 center = new Vec3(location.getX(), location.getY(), location.getZ());

		int intSize = Math.round(range) + 1;

		double explosionDistanceMax = Math.pow(range + 0.5, 2);

		for (BlockPos pos : BlockPos.betweenClosed(location.offset(intSize, intSize, intSize), location.offset(-intSize, -intSize, -intSize))) {
			BlockState info = level.getBlockState(pos);
			if (isBlockBlackListed(info) || (MainUtil.confirmIsOre(info) && ignoreOres && !(useTool && causer instanceof Player PL && canMineWithAnyInventoryTool(PL, info, true)))
					|| info.isAir() || info.is(Blocks.BARRIER) || info.is(Blocks.BEDROCK) || info.hasBlockEntity()
					|| !MainUtil.isDestructible2(level, location, info)
					|| MainUtil.isBlockDestructionBlacklisted(info)
			) {
				continue;
			}

			if (causer instanceof ServerPlayer PL) {
				if (PL.blockActionRestricted(level, pos, PL.gameMode.getGameModeForPlayer())
				) {
					continue;
				}
			}

			// Simulate natural explosions
			double explosionDistance = explosionDistanceMax + ((double) level.getRandom().nextIntBetweenInclusive(-intSize*2, intSize*2) / 7.5);

			double dist2 = center.distanceToSqr(pos.getX(), pos.getY(), pos.getZ());

			if (dist2 <= explosionDistance) {
				boolean shouldDrop = (useTool && causer instanceof Player PL && canMineWithAnyInventoryTool(PL, info, true)) && level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT);

				destroyBlockHandled(level, pos, shouldDrop, causer, location);
			}
		}
	}

	public static void destroyBlockHandled(Level level, BlockPos $$0, boolean $$1, @Nullable Entity $$2, BlockPos origin) {
		if ($$2 instanceof Player p) {
			if (
					!level.mayInteract(p, $$0)
			) {
				return;
			}

			if (ClientNetworking.getAppropriateConfig().killerQueenSettings.experimentalAntiClaimBypassingSystem) {
				Vec3 target = $$0.getCenter();
				Vec3 start = target.add(0, -0.25, 0);

				BlockHitResult result = level.clip(new ClipContext(start, target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, p));

				if (!MainUtil.canPlaceOnClaim(p, result)){ return; }
			}
		}



		BlockState $$4 = level.getBlockState($$0);
		if (!$$4.isAir()) {
			FluidState $$5 = level.getFluidState($$0);

			if ($$1) {
				BlockEntity $$6 = $$4.hasBlockEntity() ? level.getBlockEntity($$0) : null;
				Block.dropResources($$4, level, $$0, $$6, $$2, ItemStack.EMPTY);
			}

			boolean $$7 = level.setBlock($$0, $$5.createLegacyBlock(), 3, 512);
			if ($$7) {
				level.gameEvent(GameEvent.BLOCK_DESTROY, $$0, GameEvent.Context.of($$2, $$4));
			}
		}
	}

	public static boolean canMineWithAnyInventoryTool(LivingEntity LE, BlockState state, boolean onlyOre) {
		if (!ClientNetworking.getAppropriateConfig().generalStandSettings.standGrabRequiresTool){
			return true;
		}
		if (LE instanceof Player player) {
			// Blocks that don't require a correct tool can be mined without one.
			if (!state.requiresCorrectToolForDrops()) {
				return true;
			}

			for (ItemStack stack : player.getInventory().items) {
				if (!stack.isEmpty() && stack.isCorrectToolForDrops(state) && (MainUtil.confirmIsOre(state) || !onlyOre)) {
					return true;
				}
			}
		}

		return false;
	}

}