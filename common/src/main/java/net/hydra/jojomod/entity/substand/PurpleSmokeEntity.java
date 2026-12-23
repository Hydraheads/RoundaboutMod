package net.hydra.jojomod.entity.substand;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.mobs.StrayCatEntity;
import net.hydra.jojomod.entity.stand.PurpleHazeEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersGER;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.hydra.jojomod.stand.powers.PowersPurpleHaze;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Objects;

public class PurpleSmokeEntity extends StandEntity {
    public float range = 1;
    public int lifetime = 600;
    public int lifetime_add = 150;
    public int totalDuration = 0;

    public static final java.util.Map<Byte, Integer> SKIN_COLORS = new java.util.HashMap<>();
    static {
        SKIN_COLORS.put(PurpleHazeEntity.ANIME, 0xA62AAD);//
        SKIN_COLORS.put(PurpleHazeEntity.MANGA, 0xA62AAD);
        SKIN_COLORS.put(PurpleHazeEntity.BLACK, 0xA62AAD);
        SKIN_COLORS.put(PurpleHazeEntity.GREEN, 0x60ed24);//
        SKIN_COLORS.put(PurpleHazeEntity.NETHERITE, 0xffcc00);//
        SKIN_COLORS.put(PurpleHazeEntity.BLAZING_HAZE, 0xc83d2a);
        SKIN_COLORS.put(PurpleHazeEntity.MIRROR_BATTLE, 0xA62AAD);
        SKIN_COLORS.put(PurpleHazeEntity.ROTT, 0x4e1c1c);//
        SKIN_COLORS.put(PurpleHazeEntity.PEPPERMINT, 0xc7fcff);//
        SKIN_COLORS.put(PurpleHazeEntity.GREENER, 0x60ed24);//
        SKIN_COLORS.put(PurpleHazeEntity.DISTORTION, 0xA62AAD);//
        SKIN_COLORS.put(PurpleHazeEntity.GREEN_DSITORTION, 0x60ed24);//
        SKIN_COLORS.put(PurpleHazeEntity.PLAGUE_BLUE, 0xA62AAD);//
        SKIN_COLORS.put(PurpleHazeEntity.PLAGUE_RED, 0x980909);//
        SKIN_COLORS.put(PurpleHazeEntity.CREAKING, 0xFFEB6123);//
    }
    public static final int DEFAULT_HAZE_COLOR = 0xA62AAD;

    public PurpleSmokeEntity(EntityType<? extends StandEntity> $$0, Level $$1) {
        super($$0, $$1);
    }
    public int ticksAlive = 0;
    @Override
    public void tick() {


        this.setFadeOut((byte) 1);
        boolean client = this.level().isClientSide();
        LivingEntity user = this.getUser();
        StandUser StandUU = (StandUser) user;
        if (StandUU != null) {
            if (!(StandUU.roundabout$getStandPowers() instanceof PowersPurpleHaze)) {
                this.discard();
            } else if (((PowersPurpleHaze) StandUU.roundabout$getStandPowers()).purpleHazeFieldGone) {
                this.discard();
            }
        }
        if (!((TimeStop) level()).inTimeStopRange(this)) {
            lifetime--;
            ticksAlive++;
            if (!client && !isDistortionMode()) {
                lifetime -= getLightDecayAmount();
            }
            if (lifetime < 1) {
                this.discard();
            }
        }

        if (user == null) {
            this.discard();
        } else {
            if (!getUser().isAlive()) {
                this.discard();
            }
            ;
        }
        if (this.getDeltaMovement().y > 0.2) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, -00.06, 0));
        } else {
            this.setDeltaMovement(0, -0.2, 0);
        }
        if (!client) {
            var cfg = ClientNetworking.getAppropriateConfig().PurpleHazeSettings;
            float maxRange = Mth.clamp(cfg.SmokeRadius, 1.0F, 32.0F);
            int expansionTicks = Math.max(1, cfg.SmokeExpansionTicks);

            float expansionProgress = Math.min(1.0F, (float) ticksAlive / expansionTicks);
            range = 1.0F + (maxRange - 1.0F) * expansionProgress;
            range = Math.max(range, 1.0F);
        }
        //if (!((TimeStop) level()).inTimeStopRange(this)) {
        List<Entity> damages = getEntitiesInField();

        /*if (client) {
            Roundabout.LOGGER.info(
                    "[PURPLE DEBUG] CLIENT smoke tick | range=" + range
                            + " | entities found=" + damages.size()
                            + " | user=" + this.getUser()
            );
        }*/

            for (int j = 0; j < damages.size(); j++) {
                if (Objects.nonNull(this.getUser())) {
                    Entity entity = damages.get(j);
                    if (entity instanceof ServerPlayer LE) {
                        if (/*!((StandUser) LE).roundabout$isBubbleEncased() && !(LE instanceof StrayCatEntity c && c.getBubbleShield()) && */PowerTypes.isExistentiallyElsewhereTogether(this, LE)) {
                            if (isDistortionMode()) {
                                S2CPacketUtil.sendGenericIntToClientPacket(LE, PacketDataIndex.S2C_IN_DISTORTION_HAZE_TICKS, 5);
                            } else {
                                S2CPacketUtil.sendGenericIntToClientPacket(LE, PacketDataIndex.S2C_IN_PURPLE_HAZE_TICKS, 5);
                                S2CPacketUtil.sendGenericIntToClientPacket(LE, PacketDataIndex.S2C_PURPLE_HAZE_SKIN, this.getStandSkin());
                            }
                        }
                    }
                }
            }
        //}
        if (!client) {
            tickeffect();
            tickBlockDecay();

            byte skin = 0;
            if (user != null && StandUU.roundabout$getStandPowers() instanceof PowersPurpleHaze ph) {
                skin = ph.getStandSkin();
            }
            if (isDistortionMode()) {
                int t = getDistortionTier();
                if (t > lastTier) {
                    spawnTierBurst(t);
                }
                lastTier = t;
            }
            spawnFieldParticles(skin);

            S2CPacketUtil.sync_mold_duration(lifetime, this.getId());
            S2CPacketUtil.sync_mold_range(range, this.getId());
        }

        /*if(client){
            Roundabout.LOGGER.info("ClientRange= " + range);
        }else{
            Roundabout.LOGGER.info("ServerRange= " + range);
        }*/
        super.tick();
    }
    public static final int DISTORTION_TIER_2_TICKS = 100;
    public static final int DISTORTION_TIER_3_TICKS = 200;

    /*0 = Distortion Virus I - 1 = Distortion VirusII - 2 = Distortion Virus III.
     */
    public int getDistortionTier() {
        if (ticksAlive >= DISTORTION_TIER_3_TICKS) return 2;
        if (ticksAlive >= DISTORTION_TIER_2_TICKS) return 1;
        return 0;
    }
    private int getLightDecayAmount() {
        if (!(this.level() instanceof ServerLevel sl)) return 0;

        int light = sl.getMaxLocalRawBrightness(this.blockPosition());


        int threshold = 7; // 7 its pretty dark so it could be ok as the minimum
        if (light <= threshold) {
            return 0;
        }


        return Mth.floor((light - threshold) / 4.0F); // if we increment the divisor we cn make it a softer scaling
    }
    @Nullable
    private BlockState getDecayedState(BlockState state) {
        Block block = state.getBlock();
        if (MainUtil.PURPLE_HAZE_DECAY_BLOCKS.containsKey(block) && MainUtil.PURPLE_HAZE_DECAY_RATE.containsKey(block)) {
            if (Roundabout.RANDOM.nextFloat() < MainUtil.PURPLE_HAZE_DECAY_RATE.get(block)) {
                BlockState replacement = MainUtil.PURPLE_HAZE_DECAY_BLOCKS.get(block).defaultBlockState();
                if (state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED)
                        && replacement.getBlock() == Blocks.AIR) {
                    return Blocks.WATER.defaultBlockState();
                }
                for (Property<?> prop : state.getProperties()) {
                    if (replacement.hasProperty(prop)) {
                        replacement = MainUtil.copyBlockStateProperty(state, replacement, prop);
                    }
                }
                return replacement;
            }
        }
        return null;
    }

    private void tickBlockDecay() {
        if (!(this.level() instanceof ServerLevel sl)) return;
        if (range < 1.0F) return;

        LivingEntity user = this.getUser();

        boolean canGrief =
                /*!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims
                        && */sl.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                        && user instanceof Player
                        && MainUtil.getIsGamemodeApproriateForGrief(user);

        if (!canGrief) return;

        int r = Mth.ceil(range);
        if (r <= 0) return;

        BlockPos center = this.blockPosition();
        int attempts = Mth.clamp((int) (range * 8F), 15, 120);

        for (int i = 0; i < attempts; i++) {
            int dx = Roundabout.RANDOM.nextInt(r * 2 + 1) - r;
            int dy = Roundabout.RANDOM.nextInt(r * 2 + 1) - r;
            int dz = Roundabout.RANDOM.nextInt(r * 2 + 1) - r;

            BlockPos pos = center.offset(dx, dy, dz);

            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dist > range * 0.95) continue;

            if (!MainUtil.canBreakOnClaim(getUser(), pos)) { continue; }

            BlockState state = sl.getBlockState(pos);
            BlockState decayed = getDecayedState(state);

            if (decayed != null) {
                MainUtil.sendParticlesIfPossible(this,this.level(),new BlockParticleOption(ParticleTypes.BLOCK, state),
                        pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        20, 0.3, 0.3, 0.3, 0.08);

                sl.setBlockAndUpdate(pos, decayed);
            }
        }
    }
    private net.minecraft.core.particles.ParticleOptions getFieldParticleOptions(byte skin) {
        if (isDistortionMode()) {
            return ModParticles.DISTORTION_SMOKE;
        }
        int color = SKIN_COLORS.getOrDefault(skin, DEFAULT_HAZE_COLOR);
        return ColorParticleOptions.fromPackedColor(ModParticles.PURPLE_HAZE_SMOKE, color);
    }

    private int lastTier = 0;

    private void spawnTierBurst(int tier) {
        if (!(this.level() instanceof ServerLevel sl)) return;
        if (tier < 1) return;

        double cx = this.getX();
        double cy = this.getY();
        double cz = this.getZ();
        double radius = Math.max(range * 0.95, 0.5);

        int count = 60 + tier * 60;
        double speed = 0.15 + tier * 0.05;

        for (int i = 0; i < count; i++) {
            double y = this.random.nextDouble() * 2 - 1;
            double theta = this.random.nextDouble() * Math.PI * 2;
            double ring = Math.sqrt(1 - y * y);
            double dirX = Math.cos(theta) * ring;
            double dirY = y;
            double dirZ = Math.sin(theta) * ring;

            MainUtil.sendParticlesIfPossible(this,this.level(),ModParticles.DISTORTION_SMOKE,
                    cx + dirX * radius * 0.5, cy + dirY * radius * 0.5, cz + dirZ * radius * 0.5,
                    0, dirX, dirY, dirZ, speed);
        }

        SoundEvent tierSound = (tier == 1)
                ? ModSounds.PURPLE_HAZE_PHASE_2_EVENT  // Distortion Virus II
                : ModSounds.PURPLE_HAZE_PHASE_3_EVENT; // Distortion Virus III
        float volume = (tier == 1) ? 0.8F : 1.0F;
        float pitch = (float) (1.00f + Math.random() * 0.03f);

        LivingEntity user = this.getUser();
        if (user != null) {
            ((StandUser) user).roundabout$getStandPowers().playSoundIfPossible(
                    sl, null, this.blockPosition(), tierSound, SoundSource.HOSTILE, volume, pitch);
        } else {
            sl.playSound(null, this.blockPosition(), tierSound, SoundSource.HOSTILE, volume, pitch);
        }
    }
    private void spawnFieldParticles(byte skin) {
        if (!(this.level() instanceof ServerLevel sl)) return;

        double cx = this.getX();
        double cy = this.getY();
        double cz = this.getZ();

        double radius = Math.max(range * 0.95, 0.5);

        net.minecraft.core.particles.ParticleOptions options = getFieldParticleOptions(skin);
        int tier = isDistortionMode() ? getDistortionTier() : 0;

        //interior
        int interiorTarget = 20 + tier * 30; //particle count
        int maxAttempts = interiorTarget * 3;
        int spawned = 0;
        int attempts = 0;
        while (spawned < interiorTarget && attempts < maxAttempts) {
            attempts++;
            double dx = (this.random.nextDouble() * 2 - 1) * radius;
            double dy = (this.random.nextDouble() * 2 - 1) * radius;
            double dz = (this.random.nextDouble() * 2 - 1) * radius;
            if (dx * dx + dy * dy + dz * dz > radius * radius) continue;
            MainUtil.sendParticlesIfPossible(this,this.level(),options, cx + dx, cy + dy, cz + dz, 1, 0, 0, 0, 0.01);
            spawned++;
        }

        //exterior
        int borderCount = (int) (12 + range * 4) + tier * 30;
        for (int i = 0; i < borderCount; i++) {
            double y = this.random.nextDouble() * 2 - 1;
            double theta = this.random.nextDouble() * Math.PI * 2;
            double ring = Math.sqrt(1 - y * y);

            double r = radius * (0.9 + this.random.nextDouble() * 0.1);

            double dx = Math.cos(theta) * ring * r;
            double dy = y * r;
            double dz = Math.sin(theta) * ring * r;

            MainUtil.sendParticlesIfPossible(this,this.level(),options, cx + dx, cy + dy, cz + dz, 1, 0, 0, 0, 0);
        }
    }
    private List<Entity> getEntitiesInField() {
        List<Entity> cube = MainUtil.genHitbox(this.level(),
                this.getX(), this.getY(), this.getZ(), range, range, range);

        double r = range * 0.95;
        double r2 = r * r;
        List<Entity> inside = new java.util.ArrayList<>();
        for (Entity e : cube) {
            double dx = e.getX() - this.getX();
            double dy = (e.getY() + e.getBbHeight() * 0.5) - this.getY();
            double dz = e.getZ() - this.getZ();

            if (dx * dx + dy * dy + dz * dz > r2) continue;

            if (PowerTypes.isInADifferentExistenceNoTE(this,e)) {
                continue;
            }
            inside.add(e);
        }
        return inside;
    }
    private final java.util.Set<Integer> expGrantedTo = new java.util.HashSet<>();
    public void tickeffect() {
        if (((TimeStop) level()).inTimeStopRange(this)) { return; }

        List<Entity> damages = getEntitiesInField();
        LivingEntity user = this.getUser();
        if (user == null) return;

        int elapsedTicks = totalDuration - lifetime;
        if (elapsedTicks < 40) return;

        for (Entity entity : damages) {
            if (!(entity instanceof LivingEntity living)) continue;

            if (!ClaimsCheck.canAttackEntity((ServerLevel) level(), getUser(), getUser(), entity)) {
                continue;
            }

            if (!((StandUser) living).roundabout$isBubbleEncased() && !(living instanceof StrayCatEntity c && c.getBubbleShield())
                    && PowerTypes.isExistentiallyElsewhereTogether(this, living)
                    && !(((StandUser) living).roundabout$getStandPowers() instanceof PowersGER)) {

                int effectDuration = living instanceof Player ? 80 : 80; //for when it was less duration to you. It was 100 : 150
                boolean isSelf = living == user;

                if (isDistortionMode()) {
                    int tier = getDistortionTier();
                    boolean alreadyHasVirus = living.hasEffect(ModEffects.DISTORTION_VIRUS);
                    living.addEffect(new MobEffectInstance(ModEffects.DISTORTION_VIRUS, effectDuration, tier));
                    ((StandUser) living).SetInDistortionHazeTicks(5);

                    if (!isSelf && !alreadyHasVirus && expGrantedTo.add(living.getId())) {
                        ((StandUser) user).roundabout$getStandPowers().addEXP(2);
                    }
                    if (ClientNetworking.getAppropriateConfig().PurpleHazeSettings.HazeMelts) {
                        living.addEffect(new MobEffectInstance(ModEffects.MELTING, 80, 2));
                    }
                } else {
                    boolean alreadyHasVirus = living.hasEffect(ModEffects.HAZE_VIRUS);
                    ((StandUser) living).SetInPurpleHazeTicks(5);
                    ((StandUser) living).SetPurpleHazeSkin(this.getStandSkin());
                    living.addEffect(new MobEffectInstance(ModEffects.HAZE_VIRUS, 75));

                    if (!isSelf && !alreadyHasVirus && expGrantedTo.add(living.getId())) {
                        ((StandUser) user).roundabout$getStandPowers().addEXP(3);
                    }
                    if (ClientNetworking.getAppropriateConfig().PurpleHazeSettings.HazeMelts) {
                        living.addEffect(new MobEffectInstance(ModEffects.MELTING, 75, 1));
                    }
                }
            }
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource $$0) {
        return true;
    }


    @Override
    public boolean fireImmune() {
        return true;
    }

    public void timeSkipInteraction() {
        lifetime -= 100;
        ticksAlive += 100;
    }

    public void timeRewindInteraction(int time) {
        lifetime = Math.min(600, lifetime + time);
        ticksAlive = Math.max(0, ticksAlive - time);
    }

    /**
     * USER_ID is the mob id of the stand's user. Needs to be stored as an int,
     * because clients do not have access to UUIDS.
     */
    protected static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(SeperatedLegsEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> DISTORTION_MODE =
            SynchedEntityData.defineId(PurpleSmokeEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Byte> DATA_STAND_SKIN =
            SynchedEntityData.defineId(PurpleSmokeEntity.class, EntityDataSerializers.BYTE);
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DISTORTION_MODE, false);
        this.entityData.define(DATA_STAND_SKIN, PurpleHazeEntity.ANIME);
    }
    public boolean isDistortionMode() {
        return this.entityData.get(DISTORTION_MODE);
    }

    public void setDistortionMode(boolean value) {
        this.entityData.set(DISTORTION_MODE, value);
    }
    public void setStandSkin(byte skin) {
        this.entityData.set(DATA_STAND_SKIN, skin);
    }

    public byte getStandSkin() {
        return this.entityData.get(DATA_STAND_SKIN);
    }
    @Override
    public boolean hasNoPhysics() {
        return false;
    }


    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)){
            discard();
            return false;
        }
        return false;
    }


    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
                0.2F).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }

    @Override
    public boolean standHasGravity() {
        return false;
    }


    public boolean standCanShowName() {
        return false;
    }

    @Override
    protected boolean isHorizontalCollisionMinor(Vec3 $$0) {
        return super.isHorizontalCollisionMinor($$0);
    }
}