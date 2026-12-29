package com.yungnickyoung.minecraft.yungscavebiomes.world.noise;

import com.yungnickyoung.minecraft.yungscavebiomes.world.NoiseSamplerBiomeHolder;

/**
 * Legacy stub retained while Marble Caves density function integration is migrated to
 * MC 26.4.1's vectorized {@code DensityFunction}/{@code DensitySampler} API.
 * (This class was already unused because {@code NoiseChunkMixin} was commented out.)
 */
public class MarbleCavesInterpolationSlideDensityFunction {
    private final NoiseSamplerBiomeHolder holder;

    public MarbleCavesInterpolationSlideDensityFunction(NoiseSamplerBiomeHolder holder) {
        this.holder = holder;
    }

    public NoiseSamplerBiomeHolder holder() {
        return this.holder;
    }
}
