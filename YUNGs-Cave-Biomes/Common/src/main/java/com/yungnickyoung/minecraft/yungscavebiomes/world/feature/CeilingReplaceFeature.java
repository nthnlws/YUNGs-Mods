package com.yungnickyoung.minecraft.yungscavebiomes.world.feature;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.util.NoisySphereUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.List;

public record CeilingReplaceFeature(CeilingReplaceConfig config) implements Feature {
    public static final MapCodec<CeilingReplaceFeature> CODEC = CeilingReplaceConfig.CODEC.fieldOf("config")
            .xmap(CeilingReplaceFeature::new, CeilingReplaceFeature::config);

    private static final double NOISE_FREQUENCY_XZ = 0.15;
    private static final double NOISE_FREQUENCY_Y = 0.15;
    private static final long NOISE_SEED_FLIP_MASK = -0x6139D09B0B75F247L;

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        int radiusMin = this.config.radiusMin;
        int radiusMax = this.config.radiusMax;
        List<Block> matches = this.config.matches;
        long noiseSeed = level.getSeed() ^ NOISE_SEED_FLIP_MASK;

        for (BlockPos here : new NoisySphereUtils.NoisySphereIterable(
                origin, noiseSeed, NOISE_FREQUENCY_XZ, NOISE_FREQUENCY_Y, radiusMin, radiusMax)) {
            if (matches.contains(level.getBlockState(here).getBlock())) {
                for (int yOffset = this.config.width; yOffset >= 1; yOffset--) {
                    if (level.getBlockState(here.below(yOffset)).isAir()) {
                        level.setBlock(here, this.config.place, 3);
                        break;
                    }
                }
            }
        }

        return true;
    }

}
