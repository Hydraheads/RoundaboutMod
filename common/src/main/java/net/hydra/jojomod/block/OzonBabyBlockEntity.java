package net.hydra.jojomod.block;

import net.hydra.jojomod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.UUID;

public class OzonBabyBlockEntity extends BlockEntity {

    private UUID ownerUUID;
    private UUID instanceUUID;

    public OzonBabyBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.OZON_BABY_BLOCK_ENTITY, pos, state);
    }

    public UUID getOwnerUUID() {
        return ownerUUID;
    }

    public UUID getInstanceUUID() {
        return instanceUUID;
    }

    public void setOwner(UUID ownerUUID, UUID instanceUUID) {
        this.ownerUUID = ownerUUID;
        this.instanceUUID = instanceUUID;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        if (ownerUUID != null) {
            tag.putUUID("OzonBabyOwner", ownerUUID);
        }

        if (instanceUUID != null) {
            tag.putUUID("OzonBabyInstance", instanceUUID);
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        ownerUUID = tag.hasUUID("OzonBabyOwner")
                ? tag.getUUID("OzonBabyOwner") : null;

        instanceUUID = tag.hasUUID("OzonBabyInstance")
                ? tag.getUUID("OzonBabyInstance") : null;
    }
}