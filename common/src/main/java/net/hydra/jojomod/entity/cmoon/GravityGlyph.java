package net.hydra.jojomod.entity.cmoon;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.util.cmoon.SurfaceMarker;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GravityGlyph extends Entity {
    private static final EntityDataAccessor<Integer> FACE =
            SynchedEntityData.defineId(GravityGlyph.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LIFE =
            SynchedEntityData.defineId(GravityGlyph.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> KIND =
            SynchedEntityData.defineId(GravityGlyph.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BLOCK =
            SynchedEntityData.defineId(GravityGlyph.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> RADIUS =
            SynchedEntityData.defineId(GravityGlyph.class, EntityDataSerializers.FLOAT);

    public GravityGlyph(EntityType<? extends GravityGlyph> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    protected void defineSynchedData() {
        entityData.define(BLOCK, -1);
        entityData.define(FACE, 1);
        entityData.define(LIFE, 20);
        entityData.define(KIND, 0);
        entityData.define(RADIUS, 1f);
    }

    public Direction face() {
        return Direction.from3DDataValue(entityData.get(FACE));
    }

    public int life() {
        return entityData.get(LIFE);
    }

    public int kind() {
        return entityData.get(KIND);
    }

    public float radius() {
        return entityData.get(RADIUS);
    }

    public int blockState() {
        return entityData.get(BLOCK);
    }

    public static GravityGlyph terrain(ServerLevel level, BlockPos pos, Direction face, int life) {
        GravityGlyph g = ModEntities.C_MOON_GRAVITY_GLYPH.create(level);
        if (g == null) return null;
        var shape = level.getBlockState(pos).getShape(level, pos);
        var bounds = shape.isEmpty() ? new AABB(0, 0, 0, 1, 1, 1) : shape.bounds();
        g.setPos(SurfaceMarker.anchor(bounds, face).add(Vec3.atLowerCornerOf(pos)));
        g.entityData.set(FACE, face.get3DDataValue());
        g.entityData.set(LIFE, life);
        g.entityData.set(BLOCK, Block.getId(level.getBlockState(pos)));
        level.addFreshEntity(g);
        return g;
    }

    public void tick() {
        super.tick();
        if (tickCount >= life()) discard();
    }

    protected void addAdditionalSaveData(CompoundTag t) {}

    protected void readAdditionalSaveData(CompoundTag t) {
        discard();
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return Services.PLATFORM.spawnPacket(this);
    }
}
