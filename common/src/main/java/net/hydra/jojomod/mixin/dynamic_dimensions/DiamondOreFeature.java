package net.hydra.jojomod.mixin.dynamic_dimensions;

import com.mojang.datafixers.DataFixer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.dynamic_dimensions.DimensionSeedStorage;
import net.hydra.jojomod.dynamic_dimensions.DynamicServerLevel;
import net.hydra.jojomod.dynamic_dimensions.impl.PrimaryLevelDataAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.Services;
import net.minecraft.server.WorldStem;
import net.minecraft.server.level.progress.ChunkProgressListenerFactory;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.storage.LevelStorageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.net.Proxy;
import java.util.BitSet;
import java.util.Objects;
import java.util.function.Function;

@Mixin(OreFeature.class)
public abstract class DiamondOreFeature {

    @Shadow
    public static boolean canPlaceOre(BlockState p_225187_, Function<BlockPos, BlockState> p_225188_, RandomSource p_225189_, OreConfiguration p_225190_, OreConfiguration.TargetBlockState p_225191_, BlockPos.MutableBlockPos p_225192_) {
        return false;
    }

    @Inject(method = "doPlace(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/levelgen/feature/configurations/OreConfiguration;DDDDDDIIIII)Z", at = @At("HEAD"), cancellable = true)
    private void rdbt$doPlaceDyn(WorldGenLevel $$0, RandomSource $$1, OreConfiguration $$2, double $$3, double $$4, double $$5, double $$6, double $$7, double $$8, int $$9, int $$10, int $$11, int $$12, int $$13, CallbackInfoReturnable<Boolean> cir) {
        ResourceKey<Level> dimension = $$0.getLevel().dimension();
        if (dimension.location().getPath().startsWith("d4c")){
            int $$14 = 0;
            BitSet $$15 = new BitSet($$12 * $$13 * $$12);
            BlockPos.MutableBlockPos $$16 = new BlockPos.MutableBlockPos();
            int $$17 = $$2.size;
            double[] $$18 = new double[$$17 * 4];

            for(int $$19 = 0; $$19 < $$17; ++$$19) {
                float $$20 = (float)$$19 / (float)$$17;
                double $$21 = Mth.lerp((double)$$20, $$3, $$4);
                double $$22 = Mth.lerp((double)$$20, $$7, $$8);
                double $$23 = Mth.lerp((double)$$20, $$5, $$6);
                double $$24 = $$1.nextDouble() * (double)$$17 / (double)16.0F;
                double $$25 = ((double)(Mth.sin((float)Math.PI * $$20) + 1.0F) * $$24 + (double)1.0F) / (double)2.0F;
                $$18[$$19 * 4 + 0] = $$21;
                $$18[$$19 * 4 + 1] = $$22;
                $$18[$$19 * 4 + 2] = $$23;
                $$18[$$19 * 4 + 3] = $$25;
            }

            for(int $$26 = 0; $$26 < $$17 - 1; ++$$26) {
                if (!($$18[$$26 * 4 + 3] <= (double)0.0F)) {
                    for(int $$27 = $$26 + 1; $$27 < $$17; ++$$27) {
                        if (!($$18[$$27 * 4 + 3] <= (double)0.0F)) {
                            double $$28 = $$18[$$26 * 4 + 0] - $$18[$$27 * 4 + 0];
                            double $$29 = $$18[$$26 * 4 + 1] - $$18[$$27 * 4 + 1];
                            double $$30 = $$18[$$26 * 4 + 2] - $$18[$$27 * 4 + 2];
                            double $$31 = $$18[$$26 * 4 + 3] - $$18[$$27 * 4 + 3];
                            if ($$31 * $$31 > $$28 * $$28 + $$29 * $$29 + $$30 * $$30) {
                                if ($$31 > (double)0.0F) {
                                    $$18[$$27 * 4 + 3] = (double)-1.0F;
                                } else {
                                    $$18[$$26 * 4 + 3] = (double)-1.0F;
                                }
                            }
                        }
                    }
                }
            }

            try (BulkSectionAccess $$32 = new BulkSectionAccess($$0)) {
                for(int $$33 = 0; $$33 < $$17; ++$$33) {
                    double $$34 = $$18[$$33 * 4 + 3];
                    if (!($$34 < (double)0.0F)) {
                        double $$35 = $$18[$$33 * 4 + 0];
                        double $$36 = $$18[$$33 * 4 + 1];
                        double $$37 = $$18[$$33 * 4 + 2];
                        int $$38 = Math.max(Mth.floor($$35 - $$34), $$9);
                        int $$39 = Math.max(Mth.floor($$36 - $$34), $$10);
                        int $$40 = Math.max(Mth.floor($$37 - $$34), $$11);
                        int $$41 = Math.max(Mth.floor($$35 + $$34), $$38);
                        int $$42 = Math.max(Mth.floor($$36 + $$34), $$39);
                        int $$43 = Math.max(Mth.floor($$37 + $$34), $$40);

                        for(int $$44 = $$38; $$44 <= $$41; ++$$44) {
                            double $$45 = ((double)$$44 + (double)0.5F - $$35) / $$34;
                            if ($$45 * $$45 < (double)1.0F) {
                                for(int $$46 = $$39; $$46 <= $$42; ++$$46) {
                                    double $$47 = ((double)$$46 + (double)0.5F - $$36) / $$34;
                                    if ($$45 * $$45 + $$47 * $$47 < (double)1.0F) {
                                        for(int $$48 = $$40; $$48 <= $$43; ++$$48) {
                                            double $$49 = ((double)$$48 + (double)0.5F - $$37) / $$34;
                                            if ($$45 * $$45 + $$47 * $$47 + $$49 * $$49 < (double)1.0F && !$$0.isOutsideBuildHeight($$46)) {
                                                int $$50 = $$44 - $$9 + ($$46 - $$10) * $$12 + ($$48 - $$11) * $$12 * $$13;
                                                if (!$$15.get($$50)) {
                                                    $$15.set($$50);
                                                    $$16.set($$44, $$46, $$48);
                                                    if ($$0.ensureCanWrite($$16)) {
                                                        LevelChunkSection $$51 = $$32.getSection($$16);
                                                        if ($$51 != null) {
                                                            int $$52 = SectionPos.sectionRelative($$44);
                                                            int $$53 = SectionPos.sectionRelative($$46);
                                                            int $$54 = SectionPos.sectionRelative($$48);
                                                            BlockState $$55 = $$51.getBlockState($$52, $$53, $$54);

                                                            for(OreConfiguration.TargetBlockState $$56 : $$2.targetStates) {
                                                                Objects.requireNonNull($$32);
                                                                if (canPlaceOre($$55, $$32::getBlockState, $$1, $$2, $$56, $$16)) {
                                                                    BlockState bs =$$56.state;
                                                                    if (bs.is(Blocks.DIAMOND_ORE) || bs.is(Blocks.EMERALD_ORE)
                                                                    || bs.is(Blocks.GOLD_ORE)) {
                                                                        $$51.setBlockState($$52, $$53, $$54,
                                                                                ModBlocks.METEOR_BLOCK.defaultBlockState(),
                                                                                false);
                                                                    } else if (bs.is(Blocks.DEEPSLATE_DIAMOND_ORE) ||
                                                                            bs.is(Blocks.DEEPSLATE_EMERALD_ORE)
                                                                            || bs.is(Blocks.DEEPSLATE_GOLD_ORE)){
                                                                        $$51.setBlockState($$52, $$53, $$54,
                                                                                ModBlocks.METEOR_BLOCK.defaultBlockState(),
                                                                                false);
                                                                    } else {
                                                                        $$51.setBlockState($$52, $$53, $$54, $$56.state, false);
                                                                    }
                                                                    ++$$14;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            cir.setReturnValue($$14 > 0);
            return;
        }
    }
}
