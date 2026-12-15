package net.hydra.jojomod.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.hydra.jojomod.block.WoodBridgeBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class WoodBridgeColorHelper {
    private static final Map<BlockState, Integer> COLOR_CACHE = new ConcurrentHashMap<>();
    private static final int DEFAULT_WOOD_TINT = 0x9C7F4E;

    private WoodBridgeColorHelper() {
    }

    public static void clearCache() {
        COLOR_CACHE.clear();
    }

    public static int getBlockColor(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
        if (level == null || pos == null) {
            return DEFAULT_WOOD_TINT;
        }
        if (level.getBlockEntity(pos) instanceof WoodBridgeBlockEntity bridgeBE) {
            BlockState logState = bridgeBE.getSourceLogState();
            return COLOR_CACHE.computeIfAbsent(logState, s -> sampleAverageSpriteColor(s, level, pos));
        }
        return DEFAULT_WOOD_TINT;
    }

    private static int sampleAverageSpriteColor(BlockState logState, BlockAndTintGetter level, BlockPos pos) {
        try {
            BakedModel model = Minecraft.getInstance().getBlockRenderer().getBlockModel(logState);
            TextureAtlasSprite sprite = null;

            List<BakedQuad> sideQuads = model.getQuads(logState, Direction.NORTH, RandomSource.create(42L));
            if (!sideQuads.isEmpty()) {
                sprite = sideQuads.get(0).getSprite();
            }
            if (sprite == null) {
                sprite = model.getParticleIcon();
            }

            if (sprite != null) {
                ResourceLocation spriteId = sprite.contents().name();
                ResourceLocation texturePath = new ResourceLocation(
                        spriteId.getNamespace(),
                        "textures/" + spriteId.getPath() + ".png"
                );
                Optional<Resource> resource = Minecraft.getInstance().getResourceManager().getResource(texturePath);
                if (resource.isPresent()) {
                    try (InputStream stream = resource.get().open();
                         NativeImage image = NativeImage.read(stream)) {
                        int width = image.getWidth();
                        int height = image.getHeight();
                        long totalR = 0;
                        long totalG = 0;
                        long totalB = 0;
                        long count = 0;

                        for (int y = 0; y < height; y++) {
                            for (int x = 0; x < width; x++) {
                                int abgr = image.getPixelRGBA(x, y);
                                int alpha = (abgr >> 24) & 0xFF;
                                if (alpha < 128) {
                                    continue;
                                }
                                int r = abgr & 0xFF;
                                int g = (abgr >> 8) & 0xFF;
                                int b = (abgr >> 16) & 0xFF;
                                totalR += r;
                                totalG += g;
                                totalB += b;
                                count++;
                            }
                        }

                        if (count > 0) {
                            int avgR = (int) (totalR / count);
                            int avgG = (int) (totalG / count);
                            int avgB = (int) (totalB / count);
                            return (avgR << 16) | (avgG << 8) | avgB;
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }

        int mapColor = logState.getMapColor(level, pos).col;
        return mapColor != 0 ? mapColor : DEFAULT_WOOD_TINT;
    }
}