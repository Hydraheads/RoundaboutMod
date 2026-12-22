package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SuperflyBlockEntity extends BlockEntity implements MenuProvider {
    public SuperflyBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.SUPERFLY_BLOCK_ENTITY, pos, state);
    }

    @Override
    public Component getDisplayName() {
        return null;
    }


    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return null;
    }
}
