package net.hydra.jojomod.mixin.access;

import com.mojang.blaze3d.platform.InputConstants;
import net.hydra.jojomod.access.IAccessKeyMapping;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(KeyMapping.class)
public abstract class AccessKeyMapping implements IAccessKeyMapping {

    @Shadow
    private InputConstants.Key key;

    @Unique
    @Override
    public int roundabout$getKeyMapKey(){
        if (key == null) {
            return -1;
        }
        return key.getValue();
    }
}
