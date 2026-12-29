package com.yungnickyoung.minecraft.yungscavebiomes.world;

import net.minecraft.world.level.biome.NoiseBiomeResolver;
import org.jspecify.annotations.Nullable;

/**
 * Duck interface attached to {@code Aquifer.NoiseBasedAquifer} so
 * {@code frosted_caves.AquiferMixin} can query biomes during MC 26.4.1 terrain generation.
 */
public interface AquiferBiomeResolverHolder {
    void yungscavebiomes$setBiomeResolver(@Nullable NoiseBiomeResolver resolver);

    @Nullable NoiseBiomeResolver yungscavebiomes$getBiomeResolver();
}
