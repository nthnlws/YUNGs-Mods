package com.yungnickyoung.minecraft.bettercaves.module;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.bettercaves.BetterCavesCommon;
import com.yungnickyoung.minecraft.bettercaves.worldgen.BetterCavesWorldCarver;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.carver.WorldCarver;

public class CarverModuleFabric {
    public static final MapCodec<BetterCavesWorldCarver> BETTER_CAVE = register("better_cave",
            BetterCavesWorldCarver.MAP_CODEC);

    private static <F extends WorldCarver> MapCodec<F> register(String path, MapCodec<F> codec) {
        return Registry.register(BuiltInRegistries.CARVER_TYPE, BetterCavesCommon.id(path), codec);
    }

    public static void init() {
    }
}
