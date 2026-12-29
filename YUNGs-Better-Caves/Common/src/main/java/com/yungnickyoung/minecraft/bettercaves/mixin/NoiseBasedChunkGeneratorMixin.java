package com.yungnickyoung.minecraft.bettercaves.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.yungnickyoung.minecraft.bettercaves.worldgen.BetterCavesWorldCarver;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Binds the active world seed into {@link BetterCavesWorldCarver} while it carves a chunk's
 * {@link CarverOutput} mask in MC 26.4.1's {@code generateCarvingMask} pipeline.
 */
@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoiseBasedChunkGeneratorMixin {
    @WrapOperation(
            method = "generateCarvingMask",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/carver/WorldCarver;carve(Lnet/minecraft/world/level/levelgen/VerticalAnchor$Context;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/chunk/CarverOutput;)Z"
            )
    )
    private boolean bettercaves$bindWorldSeed(
            WorldCarver carver,
            VerticalAnchor.Context verticalAnchorContext,
            RandomSource random,
            ChunkPos chunkPos,
            ChunkPos sourceChunkPos,
            CarverOutput output,
            Operation<Boolean> original,
            @Local(argsOnly = true) RandomState randomState
    ) {
        if (carver instanceof BetterCavesWorldCarver) {
            return BetterCavesWorldCarver.withWorldSeed(
                    randomState.seed(),
                    () -> original.call(carver, verticalAnchorContext, random, chunkPos, sourceChunkPos, output)
            );
        }
        return original.call(carver, verticalAnchorContext, random, chunkPos, sourceChunkPos, output);
    }
}
