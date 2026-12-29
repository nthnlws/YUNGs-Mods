package com.yungnickyoung.minecraft.yungscavebiomes.world;

import net.minecraft.world.level.biome.NoiseBiomeResolver;
import org.jspecify.annotations.Nullable;

/**
 * Attaches MC 26.4.1's {@link NoiseBiomeResolver} to {@code Aquifer.NoiseBasedAquifer} so
 * Frosted Caves can replace lava aquifers with water both during {@code NoiseChunk.<init>}
 * ({@code findColumnMaxY}) and during {@code ChunkTerrainBuilder#fillChunk}.
 */
public interface AquiferBiomeResolverHolder {
    ScopedValue<NoiseBiomeResolver> CURRENT_RESOLVER = ScopedValue.newInstance();

    void yungscavebiomes$setBiomeResolver(@Nullable NoiseBiomeResolver resolver);

    @Nullable NoiseBiomeResolver yungscavebiomes$getBiomeResolver();
}
