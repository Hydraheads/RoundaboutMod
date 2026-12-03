package net.hydra.jojomod.entity.paintings;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class NautilusShellPainting extends SpinPainting {
    public NautilusShellPainting(EntityType<? extends NautilusShellPainting> $$0, Level $$1) {
        super($$0, $$1);
    }

    private NautilusShellPainting(Level $$0, BlockPos $$1, Direction $$2) {
        super(getPaintingType(), $$0, $$1);
        this.setDirection($$2);
    }

    public static EntityType<? extends RoundaboutPainting> getPaintingType() {
        return ModEntities.NAUTILUS_SHELL_PAINTING;
    }

    public static Optional<RoundaboutPainting> create(Level $$0, BlockPos $$1, Direction $$2) {
        RoundaboutPainting $$3 = new NautilusShellPainting($$0, $$1, $$2);
        if (!$$3.survives())
            return Optional.empty();
        return Optional.of($$3);
    }

    @Override
    public int getWidth() {
        return 32;
    }

    @Override
    public int getHeight() {
        return 32;
    }

    @Override
    public Item getPaintingItem() {
        return ModItems.PAINTING_NAUTILUS_SHELL;
    }
}