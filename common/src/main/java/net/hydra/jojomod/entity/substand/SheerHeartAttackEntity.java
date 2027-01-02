package net.hydra.jojomod.entity.substand;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.navigation.StandEntityNavigation;
import net.hydra.jojomod.entity.stand.KillerQueenEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersGER;
import net.hydra.jojomod.stand.powers.PowersKillerQueen;
import net.hydra.jojomod.stand.powers.PowersKingCrimson;
import net.hydra.jojomod.stand.powers.PowersWhiteAlbum;
import net.hydra.jojomod.util.ExplosionUtil;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Path;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.HashSet;
import java.util.List;


public class SheerHeartAttackEntity extends StandEntity {

	public SheerHeartAttackEntity(EntityType<? extends StandEntity> $$0, Level $$1) {
		super($$0, $$1);
		this.setMaxUpStep(1.4F);
	}

	@Override
	public boolean canBeGrabed() {return true;}

	protected static final EntityDataAccessor<Byte> TARGET_STATUS = SynchedEntityData.defineId(SheerHeartAttackEntity.class,
			EntityDataSerializers.BYTE);
	private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(SheerHeartAttackEntity.class,
			EntityDataSerializers.BYTE);
	private static final EntityDataAccessor<Byte> ANIM = SynchedEntityData.defineId(SheerHeartAttackEntity.class,
			EntityDataSerializers.BYTE);
	private static final EntityDataAccessor<Boolean> RETURN_STATUS = SynchedEntityData.defineId(SheerHeartAttackEntity.class,
			EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> HAVE_TORCH = SynchedEntityData.defineId(SheerHeartAttackEntity.class,
			EntityDataSerializers.BOOLEAN);

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(TARGET_STATUS, NONE);
		this.entityData.define(DATA_FLAGS_ID, (byte)0);
		this.entityData.define(ANIM, (byte)0);
		this.entityData.define(RETURN_STATUS, false);
		this.entityData.define(HAVE_TORCH, false);
	}

	public boolean getReturnStatus() {
		return this.entityData.get(RETURN_STATUS);
	}
	public boolean getTorchStatus() {
		return this.entityData.get(HAVE_TORCH);
	}

	public void setReturnStatus(boolean value) {
		this.entityData.set(RETURN_STATUS, value);
	}
	public void setTorchStatus(boolean value) {
		this.entityData.set(HAVE_TORCH, value);
	}

	public boolean isClimbing() {
		return (this.entityData.get(DATA_FLAGS_ID) & 1) != 0;
	}

	public void setClimbing(boolean bl) {
		byte $$1 = (Byte)this.entityData.get(DATA_FLAGS_ID);
		if (bl) {
			$$1 = (byte)($$1 | 1);
		} else {
			$$1 = (byte)($$1 & -2);
		}

		this.entityData.set(DATA_FLAGS_ID, $$1);
	}

	public byte getAnim() {
		return this.entityData.get(ANIM);
	}

	public void setAnim(byte anim) {
		this.entityData.set(ANIM, anim);
	}

	public static float width = 0.5f;
	public static float height = 0.505f;

	private HashSet<Vec3> explodedBlocks = new HashSet<Vec3>();

	@Override
	protected PathNavigation createNavigation(Level $$0) {
		StandEntityNavigation nav = new StandEntityNavigation(this, $$0);
		nav.setAvoidSun(false);
		nav.setAvoidFire(false);

		return nav;
	}

	public final AnimationState idle = new AnimationState();
	public final AnimationState moving = new AnimationState();
	public final AnimationState hideTorch = new AnimationState();
	public final AnimationState lowerTorch = new AnimationState();

	int tickTargetFindCount = 0;
	static final int tickTargetFindMax = 2;

	int attackTick = 0;
	static final int attackTickMax = 30;
	int jumpTick = 0;
	static final int jumpTickMax = 68;
	int explosionMiningTicks = 0;
	static final int explosionMiningTicksMax = 35;
	int explosionMiningIntervalTicks = explosionMiningIntervalTicksMax;
	static final int explosionMiningIntervalTicksMax = 45;

	final float jumpMaxHeight = 0.45f;
	int stunTicks = 15;

	public int struckTicks = 0;
	static final int struckMaxTicks = 12;
	public int flyngTicks = 0;

	public Vec3 miningDir = Vec3.ZERO;

	static final int
		THROWED = 2,
		HAS_BEEN = 1,
		NEVER = 0;

	public int throwStatus = NEVER;

	private int soundsDelay = 40;

	static final float explosionRadius = 1.2f;

	static final byte
		NONE = 0,
		BLOCK = 1,
		ENTITY = 2,
		IDLE = 0,
		WALK = 1;

	public Entity entityTarget = null;
	public Entity getEntityTarget() {
		if (PowerTypes.isInADifferentExistence(entityTarget,this)) {
			if (((StandUser)entityTarget).roundabout$getStandPowers() instanceof
					PowersKingCrimson pkc && pkc.timeEraseActive){
				return pkc.activeClone;
			} else {
				return null;
			}
		}
		return entityTarget;
	}

	public BlockPos blockTarget = null;
	public int ticksUntilNextPathRecalculation = 15;
	public int returnTicks = 0;
	private static final int returnMaxTicks = 200;
	public int inativeTicks = 0;
	private static final int inativeMaxTicks = 240;

	public int explosions = 0;
	public int throwDamageCooldown = 0;

	public float viewRange = 10.0f;

	private boolean haveToReturn = false;

	public int getMaxExplosions() {
		return ClientNetworking.getAppropriateConfig().killerQueenSettings.sheerHeartAttackMaxExplosions;
	}

	public boolean hasReachMaximunExplosions() {
		return (this.explosions >= getMaxExplosions() && getMaxExplosions() != 0);
	}

	public boolean getHaveToReturn() {
		if (getUser() instanceof Mob M) {
			if (M.getTarget() == null || !M.getTarget().isAlive()) {
				return true;
			}
		}

		return this.haveToReturn || hasReachMaximunExplosions()
				|| (this.inativeTicks >= inativeMaxTicks && !getTorchStatus());
	}

	public void setHaveToReturn(boolean value) {
		this.haveToReturn = value || hasReachMaximunExplosions();
		if (!this.haveToReturn) {
			this.returnTicks = 0;
		}
	}

	private Vec3 lastUserPositionCheck = null;
	private float lastDistanceCheck = 0.0f;

	public static AttributeSupplier.Builder createStandAttributes() {
		return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
				0.5F).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.JUMP_STRENGTH, 2.3);
	}

	@Override
	public void setupAnimationStates() {

		if (getAnim() == IDLE) {
			this.idle.startIfStopped(this.tickCount);
		} else {
			this.idle.stop();
		}

		if (getAnim() == WALK) {
			this.moving.startIfStopped(this.tickCount);
		} else {
			this.moving.stop();
		}

		if (getTorchStatus()) {
			hideTorch.stop();
			LivingEntity user = getUser();
			if (user != null && ((StandUser)user).roundabout$getStandPowers() instanceof PowersKillerQueen) {
				byte BT = ((StandUser) user).roundabout$getStandSkin();
				if (BT == KillerQueenEntity.SAMURAI || BT == KillerQueenEntity.SPIRIT) {
					lowerTorch.stop();
				}else{
					lowerTorch.startIfStopped(tickCount);
				}
			}

		}else {
			hideTorch.startIfStopped(this.tickCount);
		}
	}

	@Override
	public boolean isValid(boolean userActive, LivingEntity thisStand, LivingEntity userEntity){
		return userEntity.isAlive() && !userEntity.isRemoved() && (!needsActive() || userActive) && validatePowers(userEntity);
	}
	@Override
	public void handleTickDownIfDupe(LivingEntity thisStand){
		TickDown();
	}
	@Override
	public boolean needsActive(){
		return false;
	}

	public Vec3 getRandPos(){
		Vec3 funnyVec = new Vec3(0,(this.getBbHeight()*0.3f),0);
		Direction gd = ((IGravityEntity)this).roundabout$getGravityDirection();
		if (gd != Direction.DOWN){
			funnyVec = RotationUtil.vecPlayerToWorld(funnyVec,gd);
		}
		return new Vec3(
				this.getRandomX(1)+funnyVec.x,
				0.2f+funnyVec.y,
				this.getRandomZ(1)+funnyVec.z
		);
	}

	public boolean isWorthyToClimb() {
		if (getUser() == null) { return true; }

		Vec3 dir = null;

		if (getHaveToReturn() || getReturnStatus()) {
			Vec3 handDir = getUser().getPosition(1).subtract(this.getPosition(1));
			dir = new Vec3(handDir.x, 0, handDir.z);
		}else if (getTargetType() != NONE) {
			Vec3 handDir = getTargetPosition().subtract(this.getPosition(1));
			dir = new Vec3(handDir.x, 0, handDir.z);
		}

		if (dir != null) {
			if (dir.length() < 1.3f) {
				return true;
			}else {
				dir = dir.normalize().scale(1.3);
			}

			BlockHitResult hitResult = this.level().clip(new ClipContext(this.getPosition(1), this.getPosition(1).add(dir),
					ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));

			return hitResult.getType() == HitResult.Type.BLOCK;
		}

		return true;
	}

	@Override
	public void tick() {
		validateUUID();

		this.soundsDelay--;

		boolean client = this.level().isClientSide();
		LivingEntity user = this.getUser();

		if (!client) {
			if(user == null){
				unsummon();
			}else if((!(((StandUser)user).roundabout$getStandPowers() instanceof PowersKillerQueen)) || (!user.isAlive())
			|| MainUtil.cheapDistanceTo2(this.getX(), this.getZ(), user.getX(), user.getZ()) > 100){
				unsummon();
			}else {
				PowersKillerQueen UP;
				if ((((StandUser)user).roundabout$getStandPowers() instanceof PowersKillerQueen PKQ)) {
					if (this != PKQ.SHA) {
						unsummon();
						return;
					}
					UP = PKQ;
				}else {
					return;
				}

				if (stunTicks > 0 && tickCount % 12 == 4) {
					Vec3 pos = getRandPos();
					UP.sendParticlesIfPossible(level(), ParticleTypes.SMALL_FLAME,
							pos.x, pos.y, pos.z,
							2, 0.2, 0.1, 0.2, 0.015);
				}

				this.setReturnStatus(this.getHaveToReturn());

				this.setClimbing(this.horizontalCollision && !getTorchStatus() && isWorthyToClimb());

				if (this.tickTargetFindCount <= 0) {
					this.findTarget();
					this.tickTargetFindCount = tickTargetFindMax;
				}else {
					this.tickTargetFindCount--;
				}
				if (this.getTargetType() == NONE) {
					this.inativeTicks++;
				}else {
					this.inativeTicks = 0;
				}

				if (this.attackTick > 0) { this.attackTick--;}
				if (this.jumpTick > 0) { this.jumpTick--;}
				if (this.explosionMiningTicks > 0) { this.explosionMiningTicks--;}
				if (this.stunTicks > 0) { this.stunTicks--;}

				if (!this.onGround()) {
					flyngTicks++;
				}else {

					if (new Vec3(this.getDeltaMovement().x, 0, this.getDeltaMovement().z).length() > 0.01 && this.tickCount % 18 == 0) {
						this.level().playSound(null, this.blockPosition(), ModSounds.SHA_MOVING_EVENT, SoundSource.NEUTRAL, 0.4F, 1.0f);
					}

					flyngTicks = 0;
				}
				this.moveToTarget();

				if (this.getHaveToReturn()) {
					this.returnTicks++;

					if (returnTicks == 1) {
						lastUserPositionCheck = getUser().getPosition(1);
						lastDistanceCheck = (float) getPosition(1).distanceTo(lastUserPositionCheck);
					}
				}


				if (flyngTicks > 2 && this.hasTarget() && throwStatus != THROWED) {
					if (this.shouldExplode(this.getTargetPosition())) {
						this.attack();
					}
				}

				if (this.getDeltaMovement().length() > 0 && (this.onGround() || this.onClimbable())) {
					this.setAnim(WALK);
				}else {
					this.setAnim(IDLE);
				}

				if (throwStatus == THROWED) {
					if (this.onGround() || this.onClimbable() || this.wasTouchingWater
							|| this.wasInPowderSnow || this.getDeltaMovement().length() < 0.8) {
						throwStatus = HAS_BEEN;
						stunTicks = 40;
					}else {
						throwDamageCooldown--;
						AABB bb = this.getBoundingBox().expandTowards(getDeltaMovement()).inflate(0.2);
						List<Entity> SHAAA = this.level().getEntities(this, bb);
						for (Entity ent : SHAAA) {
							if (ent.getId() == user.getId() || ent instanceof StandEntity) {
								continue;
							}

							if (ent instanceof LivingEntity LE) {
								DamageSource dmg = ModDamageTypes.of(LE.level(), ModDamageTypes.STAND, user);


								if (getEntityWarm(LE) > 0 && throwDamageCooldown <= 0) {
									attackAt(LE);
									this.explosions++;
									throwDamageCooldown = 4;
								}


								if (MainUtil.getReducedDamage(LE)) {
									float dmgAmound = (1.75f * (float)(ClientNetworking.getAppropriateConfig().
											killerQueenSettings.killerQueenAttackMultOnPlayers*0.01));
									if (user instanceof Player && ((StandUser) user).roundabout$getStandPowers() instanceof PowersKillerQueen KQ) {
										KQ.levelupDamageMod(dmgAmound);
									}
									LE.hurt(dmg, dmgAmound);
								}else {
									float dmgAmound = (3.35f * (float)(ClientNetworking.getAppropriateConfig().
											killerQueenSettings.killerQueenAttackMultOnMobs*0.01));
									if (user instanceof Player && ((StandUser) user).roundabout$getStandPowers() instanceof PowersKillerQueen KQ) {
										KQ.levelupDamageMod(dmgAmound);
									}
									LE.hurt(dmg, dmgAmound);
								}
							}
						}
					}
				}

			}
		}




		super.tick();
	}

	protected void moveToTarget() {
		if (this.getHaveToReturn()) {
			Vec3 pos = this.getUser().position();
			shaMove(pos);
		} else if (getTorchStatus()) {
			shaMiningMove();

		} else if (this.hasTarget() && stunTicks <= 0 && attackTick <= 0) {
			Vec3 pos = this.getTargetPosition();

			if (this.shouldExplode(pos)) {
				this.attack();
				this.shaStopMove();
			} else if (this.shouldJump(pos)) {
				if (getTargetType() == ENTITY && getEntityTarget() != null) {
					pos = getEntityTarget().getEyePosition();
				}

				this.jump(pos);
				this.shaStopMove();
			} else {
				shaMove(pos);
				if (getTargetType() == BLOCK && blockTarget != null) {
					if (Math.abs(pos.x - getPosition(1).x) < 1.0 && Math.abs(pos.z - getPosition(1).z) < 1.0) {
						if (pos.y > getPosition(1).y && !isClimbing() && !this.horizontalCollision) {
							explodedBlocks.add(new Vec3(blockTarget.getX(), blockTarget.getY(), blockTarget.getZ()));
						}
					}
				}
			}



		} else {
			this.shaStopMove();
		}
	}

	public boolean hasTarget() {
		if (this.getTargetType() == ENTITY) {
			if (getEntityTarget() == null) {
				this.setTargetType(NONE);
				return false;
			}
			if (!getEntityTarget().isAlive()) {
				this.setTargetType(NONE);
			}
			if (getEntityTarget() instanceof LivingEntity LE) {
				if (LE.isDeadOrDying()) {
					this.setTargetType(NONE);
				}
			}
		}else if (this.getTargetType() == BLOCK) {
			BlockState BlockInfo = this.level().getBlockState(this.blockTarget);
			if (ExplosionUtil.isBlockBlackListed(BlockInfo)) {
				this.setTargetType(NONE);
				this.blockTarget = null;
			}
		}

		return this.getTargetType() != NONE;
	}

	public void findTarget() {
		int harmest = 0;
		double harmestDistance = -1;
		Entity targetEnt = null;
		int targetPosX = 0;
		int targetPosY = 0;
		int targetPosZ = 0;

		byte currentChoice = NONE;

		if (this.getTargetType() == BLOCK) {
			harmest = -1 + getBlockWarm(this.blockTarget, this.level());
			if (harmest > 0) {
				currentChoice = BLOCK;
				harmestDistance = this.blockTarget.distToCenterSqr(this.position());;

				targetPosX = this.blockTarget.getX();
				targetPosY = this.blockTarget.getY();
				targetPosZ = this.blockTarget.getZ();
			}
		}else if (this.getTargetType() == ENTITY && getEntityTarget() != null
				&& getEntityTarget().isAlive()) {
			harmest = getEntityWarm(getEntityTarget());
			if (harmest > 0) {
				currentChoice = ENTITY;
				harmestDistance = getEntityTarget().distanceToSqr(this.position());
				targetEnt = getEntityTarget();
			}
		}

		List<Entity> entities = MainUtil.genHitbox(this.level(), this.getX(), this.getY(), this.getZ(), viewRange , viewRange , viewRange );

		for (Entity entity : entities) {
			if (!this.hasLineOfSight(entity) || !(entity instanceof Mob || entity instanceof Player)) {
				continue;
			}

			int points = getEntityWarm(entity);
            if (points <= 0) { continue; }

			double dist = entity.distanceToSqr(this.position());

            if (points > harmest || (points == harmest && (harmestDistance == -1 || dist < harmestDistance)) || (getTargetType() == BLOCK && !(canSeeBlock(this.blockTarget))))  {
				currentChoice = ENTITY;
                harmest = points;
                harmestDistance = dist;
                targetEnt = entity;
            }
        }
		BlockPos bPos = this.getOnPos();

		boolean forgiveInvisibility = currentChoice != ENTITY;

		for (BlockPos pos : BlockPos.betweenClosed(
				bPos.offset((int)viewRange, (int)viewRange, (int)viewRange),
				bPos.offset(-(int)viewRange, -(int)viewRange, -(int)viewRange))) {
			BlockState info = this.level().getBlockState(pos);
			if (ExplosionUtil.isBlockBlackListed(info)) {
				continue;
			}

			int points = -1;

			points += getBlockWarm(pos, this.level());

			if (points < 0 || !(canSeeBlock(pos) || forgiveInvisibility)) { continue; }

			double dist = pos.distToCenterSqr(this.position());

			if (points > harmest || (points == harmest && (harmestDistance == -1 || dist < harmestDistance))) {
				currentChoice = BLOCK;
				harmest = points;
				harmestDistance = dist;
				targetPosX = pos.getX();
				targetPosY = pos.getY();
				targetPosZ = pos.getZ();

				//targetPos = pos.getCenter();
			}
		}


		if (currentChoice == ENTITY) {
			this.entityTarget = targetEnt;
			this.setTargetType(ENTITY);
		}else if (currentChoice == BLOCK) {
			//Vec3 bt = targetPos.subtract(0.5, 0.5, 0.5);
			this.blockTarget = new BlockPos(
					targetPosX,
					targetPosY,
					targetPosZ
			);
			this.setTargetType(BLOCK);
		}else {
			this.entityTarget = null;
			this.setTargetType(NONE);
		}
	}

	public boolean canSeeBlock(BlockPos pos) {
		BlockHitResult hitResult = this.level().clip(new ClipContext(this.getEyePosition(), pos.getCenter(),
				ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));

		if (hitResult.getType() == HitResult.Type.MISS) {
			return true;
		}
		return (pos.closerToCenterThan(hitResult.getLocation(), 1.5));
	}

	public boolean shouldJump(Vec3 targetPos) {
		if ((this.attackTick > 0 || this.jumpTick > 0)|| this.isClimbing()) {
			return false;
		}
		if (getTargetType() == ENTITY && entityTarget != null) {
			targetPos = entityTarget.getEyePosition();
		}


		double dist = Math.abs(this.position().distanceTo(targetPos));

		BlockHitResult hitResult = this.level().clip(new ClipContext(this.getEyePosition(), targetPos,
				ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));

		if (hitResult.getType() != HitResult.Type.MISS) { return false; }

		return (float)dist > (2.5f) && (float)dist < 3.5f;
	}

	public boolean shouldExplode(Vec3 targetPos) {
		if (this.attackTick > 0 || hasReachMaximunExplosions()) {
			return false;
		}

		double dist = Math.abs(this.position().distanceTo(targetPos));


		float minDist = (explosionRadius-0.12f);
		if (this.getTargetType() == BLOCK) {
			minDist = 1.4f;
		}else if (getTargetType() == ENTITY && entityTarget != null) {
			AABB bb = this.getBoundingBox().expandTowards(getDeltaMovement()).inflate(0.2);
			List<Entity> SHAAA = this.level().getEntities(this, bb);
			for (Entity ent : SHAAA) {
				if (ent == entityTarget) {
					return true;
				}
			}
		}

		return (float)dist < minDist;
	}

	public byte getTargetType() {return this.entityData.get(TARGET_STATUS);}
	public void setTargetType(byte value) {this.entityData.set(TARGET_STATUS, value);}

	public Vec3 getTargetPosition() {
		byte type = this.getTargetType();

		if (type != NONE) {
			Vec3 targetPos;
			if (type == BLOCK) {
				targetPos = this.blockTarget.getCenter();
			}else {
				targetPos = getEntityTarget().getPosition(1);
			}

			return targetPos;
		}
		return null;
	}

	public float getRangeByWarm(float warm) {
		float range = explosionRadius;
		float cap = 45;
		if (warm > cap) {
			range += Math.min(0.90f * ((warm - cap) / 60), 1.2f);
		}

		return range;
	}

	public void attackAt(Entity target) {
		DamageSource dmg = ModDamageTypes.of(this.level(), ModDamageTypes.EXPLOSIVE_STAND, this.getUser());

		StandPowers SP = ((StandUser)this.getUser()).roundabout$getStandPowers();
		if (!(SP instanceof PowersKillerQueen KQ)) { return; }

		Vec3 pos = this.position().add(this.getForward().scale(0.15));
		float damage = ClientNetworking.getAppropriateConfig().killerQueenSettings.SheerHeartAttackMaxDamage;

		float range = getRangeByWarm(getEntityWarm(target));

		for (LivingEntity LE : ExplosionUtil.explosionHurtWithMulti(pos, dmg, this.level(), damage, 0.3f, range,
				KQ.multiplyPowerByStandConfigMobs(1.3f), KQ.multiplyPowerByStandConfigPlayers(1.0f), PowerTypes.getPlaneOfExisting(this))) {
			KQ.addEXP(1, LE);
		}

		ExplosionUtil.explodeEffects(pos, this, KQ.getExplosionParticle(), new Vec3(range*0.7f, range*0.75f, range*0.7f), (int)(32*range));

		this.level().playSound(null, this.blockPosition(), KQ.getExplosionSound(), SoundSource.PLAYERS, 0.65F, 1.0f);


		if (target instanceof LivingEntity LE) {
			double $$11 = Math.max(0.0, 1.0 - LE.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
			Vec3 $$12 = (LE.getPosition(1).subtract(getPosition(1))).multiply(1.0, 0.0, 1.0).normalize().scale((double) 0.55 * $$11);
			if ($$12.lengthSqr() > 0.0) { LE.push($$12.x, 0.32, $$12.z); }
		}

	}

	public void attack() {
		DamageSource dmg = ModDamageTypes.of(this.level(), ModDamageTypes.EXPLOSIVE_STAND, this.getUser());;

		this.explosions++;

		StandPowers SP = ((StandUser)this.getUser()).roundabout$getStandPowers();
		if (!(SP instanceof PowersKillerQueen KQ)) { return; }

		if (this.getTargetType() == ENTITY){
			attackAt(getEntityTarget());

			if (getEntityTarget() != null) {

				if (!getEntityTarget().isAlive()) {
					this.entityTarget = null;
					this.setTargetType(NONE);
				} else if (getEntityTarget() instanceof LivingEntity LE) {
					if (LE.isDeadOrDying()) {
						this.entityTarget = null;
						this.setTargetType(NONE);
					}
				}

				if (getEntityTarget() instanceof LivingEntity LE) {
					if (((StandUser)LE).roundabout$getStandPowers() instanceof PowersGER) {
						setReturnStatus(true);
					}
				}
			}
		}else if(this.getTargetType() == BLOCK){
			float range = getRangeByWarm(getBlockWarm(blockTarget, level()));

			for (LivingEntity LE : ExplosionUtil.explosionHurtWithMulti(this.blockTarget.getCenter(), dmg, this.level(),
					ClientNetworking.getAppropriateConfig().killerQueenSettings.SheerHeartAttackMaxDamage, 0.3f, range,
					KQ.multiplyPowerByStandConfigMobs(1.3f), KQ.multiplyPowerByStandConfigPlayers(1.0f), PowerTypes.getPlaneOfExisting(this)
			)) {
				KQ.addEXP(1, LE);
			}


			ExplosionUtil.explodeEffects(this.blockTarget.getCenter(), this, KQ.getExplosionParticle(), new Vec3(range*0.7f, range*0.75f, range*0.7f), (int)(30*range));
			level().playSound(null, this.blockTarget, KQ.getExplosionSound(), SoundSource.PLAYERS, 0.65F, 1.0f);

			if (canDestroyBlocks()) {
				BlockState info =this.level().getBlockState(this.blockTarget);
				if (!(ExplosionUtil.isBlockBlackListed(info) || (MainUtil.confirmIsOre(info))
						|| info.isAir() || info.is(Blocks.BARRIER) || info.is(Blocks.BEDROCK)
						|| !MainUtil.isDestructible2(level(), this.blockTarget, info)
						|| MainUtil.isBlockDestructionBlacklisted(info))
						&& ClaimsCheck.canBreakBlock((ServerLevel) this.level(), getUser(), blockTarget)
				) {

					boolean shouldDrop = !info.requiresCorrectToolForDrops();
					this.level().destroyBlock(this.blockTarget, shouldDrop);
				}else {
					explodedBlocks.add(new Vec3(blockTarget.getX(), blockTarget.getY(), blockTarget.getZ()));
				}
			}else {
				explodedBlocks.add(new Vec3(blockTarget.getX(), blockTarget.getY(), blockTarget.getZ()));
			}
			this.blockTarget = null;
			this.setTargetType(NONE);
		}

		if (stunTicks < 10) {
			stunTicks = 10;
		}
		this.attackTick = attackTickMax;
	}

	 public void jump(Vec3 jumpT0Pos){
		if (this.onGround()) {
			if (getTargetType() == ENTITY && entityTarget != null) {
				jumpT0Pos = entityTarget.getEyePosition();
			}

			this.level().playSound(null, this.blockPosition(), ModSounds.SHA_JUMP_EVENT, SoundSource.PLAYERS, 0.25F, 1.0f);
			this.lookAt(EntityAnchorArgument.Anchor.EYES, jumpT0Pos);
			this.jumpTick = jumpTickMax;
			Vec3 movement = (this.getLookAngle().multiply(1.1, 0.2, 1.1)).add(0, 0.2, 0);
			this.setDeltaMovement(movement.x(), Math.min(movement.y(), jumpMaxHeight), movement.z());
		}
	}

	@Override
	public boolean onClimbable() { return this.isClimbing(); }

	public void shoot(Vec3 shootToPos){
		this.throwStatus = THROWED;
		this.lookAt(EntityAnchorArgument.Anchor.EYES,shootToPos);
		this.setDeltaMovement((this.getLookAngle().multiply(1.8,1.8,1.8)).add(0,0.001,0));
	}

	public boolean shaIsNear() {
		Vec3 targetPos = this.getUser().position();
		double dist = Math.abs(targetPos.subtract(this.getX(), this.getY(), this.getZ()).length());

		boolean struck = this.getNavigation().isStuck() || this.struckTicks >= struckMaxTicks;

		if (returnTicks > returnMaxTicks) {
			Vec3 currentPosition = getPosition(1);
			float currentDistance = (float) getPosition(1).distanceTo(getUser().getPosition(1));
			float movementProgress = (float) currentPosition.distanceTo(lastUserPositionCheck);
			boolean isStruck = !(currentDistance < lastDistanceCheck || movementProgress < lastDistanceCheck);
			if (!isStruck) {
				returnTicks = 0;
			}
			struck = struck || isStruck;
		}

		return (dist <= 1.3f) || struck;
	}

	public void shaStopMove() {
		this.getMoveControl().setWantedPosition(this.getX(), this.getY(), this.getZ(), 0.0);
		this.getNavigation().setSpeedModifier(0.0);
		this.getNavigation().stop();
	}

	public boolean canDestroyBlocks() {
		return ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction &&
				level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING) &&
				this.getUser() instanceof Player PL && MainUtil.getIsGamemodeApproriateForGrief(PL);
	}

	public void shaMiningMove() {
		if (explosionMiningTicks > 16) {
			shaStopMove();
			return;
		}

		Vec3 dir = miningDir;
		Vec3 viewPos = getEyePosition();
		Vec3 viewEnd = viewPos.add(dir.scale(1.4f));
		Vec3 speed = new Vec3(dir.x, 0, dir.z).normalize().scale(0.2f);

		this.lookAt(EntityAnchorArgument.Anchor.EYES, getPosition(1).add(miningDir.scale(3)));
		this.lookAt(EntityAnchorArgument.Anchor.FEET, getPosition(1).add(miningDir.scale(3)));
		setYRot(yRotO);

		if (this.horizontalCollision) {
			shaStopMove();
		}else {
			setDeltaMovement(speed.x, getDeltaMovement().y, speed.z);
		}
		StandPowers SP = ((StandUser)this.getUser()).roundabout$getStandPowers();
		if (!(SP instanceof PowersKillerQueen)) { return; }
		PowersKillerQueen KQ = (PowersKillerQueen)SP;

		if ( explosionMiningTicks <= 0) {

			BlockHitResult hitResult = this.level().clip(new ClipContext(viewPos, viewEnd,
					ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
			if (hitResult.getType() == HitResult.Type.BLOCK) {
				ExplosionUtil.explodeEffects(hitResult.getBlockPos().getCenter(), this, KQ.getExplosionParticle(), new Vec3(0.8f, 0.8f, 0.8f), 8);
				if (canDestroyBlocks()) {
					ExplosionUtil.explodeBlocksBase(hitResult.getBlockPos().above(), level(), 1.2f, true, getUser());
				}
				level().playSound(null, hitResult.getBlockPos(), KQ.getExplosionSound(), SoundSource.PLAYERS, 0.65F, 1.0f);
				explosionMiningTicks = explosionMiningTicksMax;
				explosions++;
				explosionMiningIntervalTicks = explosionMiningIntervalTicksMax;
			}else {
				explosionMiningIntervalTicks--;
			}
		}else{
			explosionMiningIntervalTicks--;
		}

		if (explosionMiningIntervalTicks <= 0) {
			BlockHitResult hitResult = this.level().clip(new ClipContext(viewPos, viewEnd,
					ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
			ExplosionUtil.explodeEffects(hitResult.getBlockPos().getCenter(), this, KQ.getExplosionParticle(), new Vec3(0.8f, 0.8f, 0.8f), 6);
			if (canDestroyBlocks()) {
				ExplosionUtil.explodeBlocksBase(hitResult.getBlockPos().above(), level(), 1.2f, true, getUser());
			}
			level().playSound(null, hitResult.getBlockPos(), KQ.getExplosionSound(), SoundSource.PLAYERS, 0.65F, 1.0f);
			explosions++;
			explosionMiningIntervalTicks = explosionMiningIntervalTicksMax;
		}
	}

	public void shaMove(Vec3 targetPos) {
		ticksUntilNextPathRecalculation--;
		if (ticksUntilNextPathRecalculation <= 0) {
			ticksUntilNextPathRecalculation = 5; // + mob.getRandom().nextInt(7);

			Path newPath;
			if (this.getHaveToReturn()) {
				newPath = this.getNavigation().createPath(this.getUser(), 1);
			}else if (this.getTargetType() == ENTITY) {
				newPath = this.getNavigation().createPath(getEntityTarget(), 0);
			}else if (this.getTargetType() == BLOCK) {
				BlockState BS = this.level().getBlockState(this.blockTarget);
				if (BS.isPathfindable(this.level(), this.blockTarget, PathComputationType.LAND)) {
					newPath = this.getNavigation().createPath(this.blockTarget.below(), 0);
				}else {
					newPath = this.getNavigation().createPath(this.blockTarget, 0);
				}


			}else {
				newPath = this.getNavigation().createPath(targetPos.x, targetPos.y, targetPos.z, 0);
			}

			if (newPath == null) { return; }

			this.lookAt(EntityAnchorArgument.Anchor.FEET, new Vec3(this.moveControl.getWantedX(), this.moveControl.getWantedY(), this.moveControl.getWantedZ()));

			if (!this.getNavigation().moveTo(newPath, 0.45f))
				ticksUntilNextPathRecalculation += 5;
		}
	}


	public int getBlockWarm(BlockPos pos, Level level) {
		if (explodedBlocks.contains(new Vec3(pos.getX(), pos.getY(), pos.getZ()))) {
			return -1;
		}

		if (getUser() != null && MainUtil.cheapDistanceTo2(getUser().getPosition(1).x, getUser().getPosition(1).z, pos.getX(), pos.getZ()) > 100) {
			return -1;
		}

		BlockState info = level.getBlockState(pos);

		ResourceLocation key = BuiltInRegistries.BLOCK.getKey(info.getBlock());

		String tag = key.toString();
        if (MainUtil.SHA_CUSTOM_BLOCK_HEAT.containsKey(tag)) {
			return MainUtil.SHA_CUSTOM_BLOCK_HEAT.get(tag);
        }

		if (ExplosionUtil.isBlockBlackListed(info) || (MainUtil.confirmIsOre(info))
				|| info.isAir() || info.is(Blocks.BARRIER) || info.is(Blocks.BEDROCK)
				|| !MainUtil.isDestructible2(level, pos, info))  {
			return 0;
		}

		int light = info.getLightEmission();
		if (light <= 7) { return 0; }

        return (int)(light * 1.5);
	}

	public int getEntityWarm(Entity entity) {
		int points = 0;
		if (getUser() != null && MainUtil.cheapDistanceTo2(getUser().getPosition(1).x, getUser().getPosition(1).z, entity.getPosition(1).x, entity.getPosition(1).z) > 100) {
			return -1;
		}

		if (!entity.isAttackable() || (entity instanceof LivingEntity LE && !LE.canBeSeenAsEnemy())
				|| (entity instanceof Player PL && PL.isCreative())
				|| PowerTypes.isInADifferentExistence(entity,this)
				|| entity instanceof StandEntity || isUserAlliedTo(getUser(), entity)
		) { return -1; }

		ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());

		String tag = key.toString();
		if (MainUtil.SHA_CUSTOM_ENTITY_HEAT.containsKey(tag)) {
			return MainUtil.SHA_CUSTOM_ENTITY_HEAT.get(tag);
		}

		if (entity instanceof LivingEntity LE) {
			points += 20;
			points += HeatUtil.getHeat(LE);

			if (LE.isOnFire() || LE.wasOnFire || HeatUtil.isHot(LE)) { points += 75;}
			if (LE.isFullyFrozen()) { points -= 80;
			}else if (LE.isFreezing()) { points -= 40;}
			
			if (((StandUser)LE).roundabout$hasAStand()) {
				StandUser SU = (StandUser)LE;
				if(SU.roundabout$getStandPowers() instanceof PowersWhiteAlbum && SU.roundabout$getActive()) {
					points -= 130;
				}
			}

			boolean undeadAndArthropodIgnore = ClientNetworking.getAppropriateConfig().killerQueenSettings.sheerHeartAttackSeenUndeadAndArthropod;

			MobType mobType = LE.getMobType();
			if (undeadAndArthropodIgnore
					&& (mobType.equals(MobType.UNDEAD) || mobType.equals(MobType.ARTHROPOD)
					|| (LE instanceof FallenMob) ) || (LE instanceof FallenMob FM && !FM.getActivated())
					|| FateTypes.isVampire(LE) || FateTypes.isZombie(LE)) { points -= 30;}
			if (!undeadAndArthropodIgnore
					&& (mobType.equals(MobType.UNDEAD) || mobType.equals(MobType.ARTHROPOD))) {
				points -= 10;
			}
		}

		return points;
	}


	public boolean isUserAlliedTo(Entity Owner, Entity target) {
		if (target.is(this.getUser())) {
			return true;
		}

		if (this.getTargetType() == ENTITY) {

			if (Owner instanceof Mob M && M.getTarget() == target) {
				return false;
			}

			if (Owner instanceof AbstractVillager || Owner instanceof IronGolem) {
				if (target instanceof AbstractVillager || target instanceof IronGolem) {
					return true;
				}
			}

			if (Owner instanceof Raider) {
				if (target instanceof Raider) {
					return true;
				}
			}

			if (Owner instanceof AbstractPiglin) {
				if (target instanceof AbstractPiglin) {
					return true;
				}
			}

			if (Owner instanceof JojoNPC JNPC) {
				if (target instanceof Mob M) {
					if (M.getTarget() == JNPC.getTarget()) {
						return true;
					}
				}
			}

			if (Owner instanceof Enemy && target instanceof Enemy) {
				return true;
			}
		}

		if (target.isAlliedTo(Owner)) {
			return true;
		}

		if (target instanceof LivingEntity LE && Owner instanceof LivingEntity LE2) {

            return (LE instanceof TamableAnimal TM && TM.isOwnedBy(LE2))
                    || ((LE2 instanceof TamableAnimal TM1) && (TM1.isOwnedBy(LE)));

		}
		return false;
	}

	@Override
	protected void playStepSound(BlockPos blockPos, BlockState blockState) {

	}

	@Override
	protected SoundEvent getAmbientSound() {
		if (this.getUser() instanceof Player PE && ((IPlayerEntity) PE).roundabout$getMaskInventory().getItem(1).is(ModItems.BLANK_MASK)) {
			return null;
		}

		if (this.soundsDelay > 0) {
			return  null;
		}
		this.soundsDelay = 70;

		LivingEntity user = this.getUser();

		if (user == null) { return null; }

		byte skin = ((StandUser)user).roundabout$getStandSkin();

		double rand = Math.random();
		if (skin == KillerQueenEntity.MINESWEEPER) {
			if (this.getTargetType() != NONE) {
				if (rand >= 0.7) {
					return ModSounds.KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI_EVENT;
				}
				return ModSounds.KILLER_QUEEN_SHA_ALT_KOCCHI_EVENT;
			}

			return ModSounds.KILLER_QUEEN_SHA_ALT_DEDE_EVENT;
		} else if ( skin == KillerQueenEntity.CRACKED || rand >= 0.7) {
			if (this.getTargetType() != NONE && (rand >= 0.82 || (skin == KillerQueenEntity.CRACKED))) {
				return ModSounds.KILLER_QUEEN_SHA_CRACKED_KOCCHI_EVENT;
			}

			return ModSounds.KILLER_QUEEN_SHA_CRACKED_DEDE_EVENT;
		}else {
			if (this.getTargetType() != NONE) { return ModSounds.KILLER_QUEEN_SHA_KOCCHI_EVENT; }

			return ModSounds.KILLER_QUEEN_SHA_DEDEDEDE_EVENT;
		}

	}

	protected float getSoundVolume() {
		return 0.65f;
	}

	public float getVoicePitch() {
		return 1.0f;
	}


    @Override public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)){
            discard();
            return false;
        }
		Entity causer = source.getEntity();
		if (!(causer == this.getUser() || causer instanceof StandEntity SE && SE.getUser() == this.getUser())
				&& MainUtil.isStandDamage(source)) {
			if (stunTicks < 30) { stunTicks = 30; }
			if (jumpTick < 16) { jumpTick = 16; }
			if (attackTick < 10) { jumpTick = 10; }

			return true;
		}

		return false;
	}

	@Override
	protected InteractionResult mobInteract(Player $$0, InteractionHand $$1) {
		ItemStack $$2 = $$0.getItemInHand($$1);

		if (this.level().isClientSide) {
			boolean $$4 = $$2.is(Items.TORCH) && this.getUser() == $$0
					&& ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction
					&& this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
					|| getTorchStatus();

			return $$4 ? InteractionResult.CONSUME : InteractionResult.PASS;
		} else if (this.getUser() == $$0) {
			if (throwStatus == THROWED) { return InteractionResult.FAIL; }

			if ($$2.is(Items.TORCH) && !getTorchStatus()
					&& ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction
					&& this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
				if (!$$0.getAbilities().instabuild) { $$2.shrink(1); }
				setTorchStatus(true);
				Vec3 dir = $$0.getLookAngle();
				Vec3 unhandledDir = new Vec3(dir.x, 0, dir.z).normalize();
				float snap = 2;
				miningDir = new Vec3(
						Math.round(unhandledDir.x*snap)/snap,
						0,
						Math.round(unhandledDir.z*snap)/snap
				);

				return InteractionResult.SUCCESS;
			} else if(getTorchStatus()) {
				spawnAtLocation(new ItemStack(Items.TORCH));
				setTorchStatus(false);

				return InteractionResult.SUCCESS;
			}
		}


		return super.mobInteract($$0, $$1);
	}

	public void unsummon() {
		if (getTorchStatus()) {
			spawnAtLocation(new ItemStack(Items.TORCH));
		}
		discard();
	}

	public boolean startRiding(Entity $$0) {
		if (super.startRiding($$0)) {
			stunTicks = 50;
			return true;
		}

		return false;
	}


	public boolean standCanShowName() {
		return false;
	}

	@Override public boolean canBeLeashed(Player p_21418_) { return false;}
	@Override public boolean isPickable() { return true;}
	@Override public boolean isPushedByFluid() { return true;}
	@Override public boolean hasNoPhysics() { return false;}
	@Override public boolean isNoGravity() { return false;}
	@Override public boolean isPushable() { return true;}
	@Override public boolean isAttackable() { return true;}
	@Override public boolean canBeHitByProjectile() { return true;}
	@Override public boolean canBeHitByStands() { return true;}
	@Override public boolean mayInteract(Level $$0, BlockPos pos) { return false;}
}