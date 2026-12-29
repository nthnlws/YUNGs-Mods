package com.yungnickyoung.minecraft.yungscavebiomes.world.feature;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.yungscavebiomes.module.BlockModule;
import com.yungnickyoung.minecraft.yungscavebiomes.util.DistributionUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

public record CactusPatchFeature() implements Feature {
    public static final CactusPatchFeature INSTANCE = new CactusPatchFeature();
    public static final MapCodec<CactusPatchFeature> CODEC = MapCodec.unit(INSTANCE);

    public static final int MAX_PLACEMENT_ATTEMPTS = 16;
    public static final float PLACEMENT_SKIP_CHANCE = 0.25f;
    public static final int MAX_TOTAL_PLACEMENTS = 4;
    public static final int PLACEMENT_RADIUS_XZ = 7;
    public static final int PLACEMENT_RADIUS_Y = 5;
    public static final int MAX_CACTUS_HEIGHT = 3;
    public static final float CACTUS_HEIGHT_GROWTH_CHANCE = 0.3f;

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {

        int cactiRemaining = MAX_TOTAL_PLACEMENTS;

        for (int j = 0; j < MAX_PLACEMENT_ATTEMPTS; j++) {
            if (cactiRemaining <= 0) {
                return true;
            }

            // Skip many attempts
            if (random.nextFloat() < PLACEMENT_SKIP_CHANCE) {
                continue;
            }

            // Ellipsoid spread
            BlockPos pos = DistributionUtils.ellipsoidCenterBiasedSpread(PLACEMENT_RADIUS_XZ, PLACEMENT_RADIUS_Y, random,
                    (x, y, z) -> origin.offset(Math.round(x), Math.round(y), Math.round(z)));

            // Check for sandstone below
            if (!level.getBlockState(pos.below()).is(BlockModule.ANCIENT_SAND.get())) {
                continue;
            }

            // Attempt to place cactus
            boolean placedCactus = false;
            for (int i = 0; i < MAX_CACTUS_HEIGHT; i++) {
                if (!level.getBlockState(pos.above(i)).isAir()) {
                    break;
                }

                if (!level.getBlockState(pos.above(i).north()).isAir()) {
                    break;
                }

                if (!level.getBlockState(pos.above(i).east()).isAir()) {
                    break;
                }

                if (!level.getBlockState(pos.above(i).west()).isAir()) {
                    break;
                }

                if (!level.getBlockState(pos.above(i).south()).isAir()) {
                    break;
                }

                level.setBlock(pos.above(i), Blocks.CACTUS.defaultBlockState(), 3);
                placedCactus = true;

                if (random.nextFloat() >= CACTUS_HEIGHT_GROWTH_CHANCE) {
                    break;
                }
            }

            if (placedCactus) {
                cactiRemaining--;
            }
        }

        return cactiRemaining < MAX_TOTAL_PLACEMENTS;
    }
}
