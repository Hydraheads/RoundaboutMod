package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class WoodBridgeBlockEntity extends BlockEntity {
    // this class is pretty much only used to store the wood color for the bridge block
    private BlockState sourceLogState = Blocks.OAK_LOG.defaultBlockState();

    public WoodBridgeBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.WOOD_BRIDGE_BLOCK_ENTITY, pos, state);
    }

    public BlockState getSourceLogState() {
        return this.sourceLogState;
    }

    public void setSourceLogState(BlockState logState) {
        this.sourceLogState = logState != null ? logState : Blocks.OAK_LOG.defaultBlockState();
        this.setChanged();
        if (this.level != null && !this.level.isClientSide) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("SourceLog", NbtUtils.writeBlockState(this.sourceLogState));
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("SourceLog", 10)) {
            this.sourceLogState = NbtUtils.readBlockState(BuiltInRegistries.BLOCK.asLookup(), tag.getCompound("SourceLog"));
        }
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}