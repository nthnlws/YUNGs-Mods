package com.yungnickyoung.minecraft.bettercaves.worldgen;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.bettercaves.BetterCavesCommon;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.WorldCarver;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Ported to MC 26.4.1's {@link WorldCarver} interface.
 *
 * <p>NOTE: In MC 26.4.1, carving runs inside {@code NoiseBasedChunkGenerator#generateCarvingMask}
 * using only a {@link CarverOutput} mask (no {@code ChunkAccess}, {@code Aquifer}, or {@code ServerLevel}).
 * {@link com.yungnickyoung.minecraft.bettercaves.worldgen.controller.MasterController} will need to be
 * redesigned to emit geometry into {@link CarverOutput} rather than mutating chunks directly.
 */
public record BetterCavesWorldCarver(BetterCavesWorldCarverConfig config) implements WorldCarver {
    public static final MapCodec<BetterCavesWorldCarver> MAP_CODEC = BetterCavesWorldCarverConfig.CODEC.fieldOf("config")
            .xmap(BetterCavesWorldCarver::new, BetterCavesWorldCarver::config);

    private static final AtomicBoolean WARNED = new AtomicBoolean(false);

    @Override
    public boolean carve(VerticalAnchor.Context verticalAnchorContext,
                         RandomSource random,
                         ChunkPos chunkPos,
                         ChunkPos sourceChunkPos,
                         CarverOutput output) {
        if (!WARNED.getAndSet(true)) {
            BetterCavesCommon.LOGGER.warn("BetterCavesWorldCarver needs redesign for MC 26.4.1's CarverOutput-based carving pipeline; skipping legacy chunk-mutating carve.");
        }
        return false;
    }

    @Override
    public boolean isStartChunk(RandomSource random) {
        return true;
    }

    @Override
    public MapCodec<? extends WorldCarver> codec() {
        return MAP_CODEC;
    }
}
