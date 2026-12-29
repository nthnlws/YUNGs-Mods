package com.yungnickyoung.minecraft.yungscavebiomes.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.yungnickyoung.minecraft.yungscavebiomes.world.AquiferBiomeResolverHolder;
import net.minecraft.world.level.biome.NoiseBiomeResolver;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Attaches MC 26.4.1's {@link NoiseBiomeResolver} to {@code noiseChunk.aquifer()} right before
 * {@link ChunkTerrainBuilder#fillChunk} runs, so {@code frosted_caves.AquiferMixin} can replace
 * lava aquifers with water in Frosted Caves.
 */
@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoiseBasedChunkGeneratorMixin {
    @WrapOperation(
            method = "buildTerrain(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/server/level/WorldGenRegion;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/chunk/ChunkAccess;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/ChunkTerrainBuilder;fillChunk(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/chunk/CarvingMask;)V")
    )
    private void yungscavebiomes_attachBiomeResolverToAquifer(
            ChunkTerrainBuilder instance,
            ChunkAccess chunk,
            NoiseChunk noiseChunk,
            net.minecraft.world.level.chunk.CarvingMask carvingMask,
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
