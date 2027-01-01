/*
 * Copyright (c) 2021-2023 Team Galacticraft
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package net.hydra.jojomod.mixin.dynamic_dimensions;

import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.PrimaryLevelData;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PrimaryLevelData.class)
public abstract class RPrimaryLevelDataMixin implements net.hydra.jojomod.dynamic_dimensions.impl.PrimaryLevelDataAccessor {
    private @Unique List<ResourceKey<Level>> rdbt$dynamicDimensions = null;

    @Inject(method = "setTagData", at = @At("RETURN"))
    private void rdbt$skipWritingDynamicDimensions(RegistryAccess registryAccess, @NotNull CompoundTag levelNbt, CompoundTag playerNbt, CallbackInfo ci) {
        if (this.rdbt$dynamicDimensions != null) {
            CompoundTag dimensions = levelNbt.getCompound("WorldGenSettings").getCompound("dimensions");
            for (ResourceKey<Level> dynamicDimension : this.rdbt$dynamicDimensions) {
                dimensions.remove(dynamicDimension.location().toString());
            }
        }
    }

    @Override
    public void rdbt$setDynamicList(@NotNull List<ResourceKey<Level>> dynamicDimensions) {
        this.rdbt$dynamicDimensions = dynamicDimensions;
    }
}
