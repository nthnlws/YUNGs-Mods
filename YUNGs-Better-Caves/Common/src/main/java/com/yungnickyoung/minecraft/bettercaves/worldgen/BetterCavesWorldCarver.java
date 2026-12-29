package com.yungnickyoung.minecraft.bettercaves.worldgen;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.bettercaves.worldgen.controller.MasterController;
import com.yungnickyoung.minecraft.bettercaves.worldgen.liquidregion.LiquidRegions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.WorldCarver;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Better Caves implementation for MC 26.4.1's {@link WorldCarver} / {@link CarverOutput} pipeline.
 * Carves noise-based cave and cavern layers directly into the chunk's {@link CarverOutput} mask.
 */
public record BetterCavesWorldCarver(BetterCavesWorldCarverConfig config) implements WorldCarver {
    public static final MapCodec<BetterCavesWorldCarver> MAP_CODEC = BetterCavesWorldCarverConfig.CODEC.fieldOf("config")
            .xmap(BetterCavesWorldCarver::new, BetterCavesWorldCarver::config);

    private static final ScopedValue<Long> CURRENT_WORLD_SEED = ScopedValue.newInstance();
    private static final Map<Long, MasterController> CONTROLLERS = new ConcurrentHashMap<>();

    public static <R, X extends Throwable> R withWorldSeed(long seed, ScopedValue.CallableOp<R, X> op) throws X {
        return ScopedValue.where(CURRENT_WORLD_SEED, seed).call(op);
    }

    @Override
    public int getRange() {
        // Noise carver evaluates each chunk directly at chunkPos == sourceChunkPos.
        return 0;
    }

    @Override
    public boolean carve(VerticalAnchor.Context verticalAnchorContext,
                         RandomSource random,
                         ChunkPos chunkPos,
                         ChunkPos sourceChunkPos,
                         CarverOutput output) {
        if (!chunkPos.equals(sourceChunkPos)) {
            return false;
        }
        long seed = CURRENT_WORLD_SEED.isBound() ? CURRENT_WORLD_SEED.get() : 0L;
        MasterController controller = CONTROLLERS.computeIfAbsent(seed,
                s -> new MasterController(s, LiquidRegions.DEFAULT_ALTITUDE, this.config));
        return controller.carveToOutput(chunkPos, output);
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
