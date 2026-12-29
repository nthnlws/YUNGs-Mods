package com.yungnickyoung.minecraft.yungscavebiomes.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.yungnickyoung.minecraft.yungscavebiomes.world.AquiferBiomeResolverHolder;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.NoiseBiomeResolver;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Provides MC 26.4.1's {@link NoiseBiomeResolver} to {@code noiseChunk.aquifer()} both during
 * {@code NoiseChunk.<init>} (before aquifer fluid states are cached in {@code findColumnMaxY})
 * and during {@link ChunkTerrainBuilder#fillChunk}, so {@code frosted_caves.AquiferMixin} can
 * replace lava aquifers with water in Frosted Caves.
 */
@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoiseBasedChunkGeneratorMixin extends ChunkGenerator {
    protected NoiseBasedChunkGeneratorMixin(BiomeSource biomeSource) {
        super(biomeSource);
    }

    @WrapOperation(
            method = "buildTerrain(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/server/level/WorldGenRegion;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/chunk/ChunkAccess;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/NoiseBasedChunkGenerator;createNoiseChunk(Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/levelgen/densityfunction/DensityVolume;Lnet/minecraft/util/context/ContextMap;)Lnet/minecraft/world/level/levelgen/NoiseChunk;")
    )
    private NoiseChunk yungscavebiomes_bindBiomeResolverForNoiseChunkInit(
            NoiseBasedChunkGenerator instance,
            RandomState randomState,
            DensityVolume volume,
            ContextMap samplerFields,
            Operation<NoiseChunk> original
    ) {
        Climate.Sampler climateSampler = randomState.createClimateSampler(
                SamplerContext.builder().setUserFields(samplerFields).enableCaches().build()
        );
        NoiseBiomeResolver resolver = this.biomeSource.createResolver(climateSampler);
        return ScopedValue.where(AquiferBiomeResolverHolder.CURRENT_RESOLVER, resolver)
                .call(() -> original.call(instance, randomState, volume, samplerFields));
    }

    @WrapOperation(
            method = "buildTerrain(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/server/level/WorldGenRegion;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/chunk/ChunkAccess;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/ChunkTerrainBuilder;fillChunk(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/chunk/CarvingMask;)V")
    )
    private void yungscavebiomes_attachBiomeResolverToAquifer(
            ChunkTerrainBuilder instance,
            ChunkAccess chunk,
            NoiseChunk noiseChunk,
            CarvingMask carvingMask,
            Operation<Void> original,
            @Local NoiseBiomeResolver noiseBiomeResolver
    ) {
        if (noiseChunk.aquifer() instanceof AquiferBiomeResolverHolder holder) {
            holder.yungscavebiomes$setBiomeResolver(noiseBiomeResolver);
        }
        try {
            original.call(instance, chunk, noiseChunk, carvingMask);
        } finally {
            if (noiseChunk.aquifer() instanceof AquiferBiomeResolverHolder holder) {
                holder.yungscavebiomes$setBiomeResolver(null);
            }
        }
    }
}
