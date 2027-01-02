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

package net.hydra.jojomod.dynamic_dimensions.impl;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.hydra.jojomod.mixin.dynamic_dimensions.RHolderSetNamedAccessor;
import net.hydra.jojomod.mixin.dynamic_dimensions.RMappedRegistryAccessor;
import net.minecraft.core.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class RegistryUtil {
    private RegistryUtil() {}

    public static <T> void unregister(@NotNull Registry<T> registry, @NotNull ResourceLocation id) {
        if (registry.containsKey(id)) {
            if (registry instanceof MappedRegistry<T>) {
                if (registry instanceof DefaultedRegistry<?> reg) {
                    if (reg.getDefaultKey().equals(id)) {
                        throw new IllegalArgumentException("Cannot remove default value in registry!");
                    }
                }

                RMappedRegistryAccessor<T> accessor = ((RMappedRegistryAccessor<T>) registry);

                T type = accessor.rdbt$getByLocation().get(id).value();
                ObjectList<Holder.Reference<T>> byId = accessor.rdbt$getById();
                if (byId.size() <= accessor.rdbt$getToId().getInt(type)) {
                    Constants.LOGGER.warn("ID mismatch in registry '{}'", registry.key());
                }
                accessor.rdbt$getToId().removeInt(type);

                boolean success = false;
                for (int i = 0; i < byId.size(); i++) {
                    Holder.Reference<T> reference = byId.get(i);
                    if (reference != null) {
                        if (reference.key().location().equals(id)) {
                            byId.set(i, null);
                            success = true;
                            int max = 0;
                            for (int i1 = 0; i1 < byId.size(); i1++) {
                                max = byId.get(i1) != null ? i1 : max;
                            }
                            byId.size(max + 1);
                            accessor.rdbt$setNextId(max);
                            break;
                        }
                    }
                }

                assert success;
                accessor.rdbt$getByLocation().remove(id);
                accessor.rdbt$getByKey().remove(ResourceKey.create(registry.key(), id));
                accessor.rdbt$getByValue().remove(type);
                accessor.rdbt$getLifecycles().remove(type);
                Lifecycle base = Lifecycle.stable();
                for (Lifecycle value : accessor.rdbt$getLifecycles().values()) {
                    base.add(value);
                }
                accessor.rdbt$setRegistryLifecycle(base);
                for (HolderSet.Named<T> holderSet : accessor.rdbt$tags().values()) {
                    RHolderSetNamedAccessor<T> set = (RHolderSetNamedAccessor<T>) holderSet;
                    ImmutableList.Builder<Holder<T>> list = ImmutableList.builder();
                    for (Holder<T> content : set.rdbt$getContents()) {
                        if (!content.is(id)) list.add(content);
                    }
                    set.rdbt$setContents(list.build());
                }
                if (accessor.rdbt$getUnregisteredIntrusiveHolders() != null) {
                    accessor.rdbt$getUnregisteredIntrusiveHolders().remove(type);
                }
                accessor.rdbt$setHoldersInOrder(null);
            }
        } else {
            Constants.LOGGER.warn("Tried to remove non-existent key {}", id);
        }
    }

    public static <T> Holder.@NotNull Reference<T> registerUnfreeze(@NotNull Registry<T> registry, ResourceLocation id, T value) {
        if (!registry.containsKey(id)) {
            if (registry.getClass() == MappedRegistry.class || registry.getClass() == DefaultedMappedRegistry.class) {
                MappedRegistry<T> mapped = (MappedRegistry<T>) registry;
                RMappedRegistryAccessor<T> accessor = (RMappedRegistryAccessor<T>) registry;
                boolean frozen = accessor.rdbt$isFrozen();
                if (frozen) accessor.rdbt$setFrozen(false);
                Holder.Reference<T> ref = mapped.register(ResourceKey.create(registry.key(), id), value, Lifecycle.stable());
                if (frozen) registry.freeze();
                assert accessor.rdbt$getById().get(accessor.rdbt$getToId().getInt(value)) != null;
                return ref;
            } else {
                throw new IllegalStateException("Dynamic Dimensions: Non-vanilla '" + registry.key().location() + "' registry! " + registry.getClass().getName());
            }
        } else {
            net.hydra.jojomod.dynamic_dimensions.impl.Constants.LOGGER.warn("Tried to add pre-existing key" + id);
            return registry.getHolderOrThrow(ResourceKey.create(registry.key(), id));
        }
    }

    public static <T> Holder.@NotNull Reference<T> registerUnfreezeExact(@NotNull Registry<T> registry, int rawId, ResourceLocation id, T value) {
        if (!registry.containsKey(id)) {
            if (registry.getClass() == MappedRegistry.class || registry.getClass() == DefaultedMappedRegistry.class) {
                MappedRegistry<T> mapped = (MappedRegistry<T>) registry;
                RMappedRegistryAccessor<T> accessor = (RMappedRegistryAccessor<T>) registry;
                boolean frozen = accessor.rdbt$isFrozen();
                if (frozen) accessor.rdbt$setFrozen(false);
                Holder.Reference<T> ref = mapped.registerMapping(rawId, ResourceKey.create(registry.key(), id), value, Lifecycle.stable());
                if (frozen) registry.freeze();
                return ref;
            } else {
                throw new IllegalStateException("Dynamic Dimensions: Non-vanilla '" + registry.key().location() + "' registry! " + registry.getClass().getName());
            }
        } else {
            net.hydra.jojomod.dynamic_dimensions.impl.Constants.LOGGER.warn("Tried to add pre-existing key " + id + " with raw id " + rawId + " (contains: " + registry.getId(registry.get(id)) + ")");
            return registry.getHolderOrThrow(ResourceKey.create(registry.key(), id));
        }
    }
}
