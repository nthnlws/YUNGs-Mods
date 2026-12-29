package com.yungnickyoung.minecraft.yungsapi.api.autoregister;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Wrapper for registering {@link Feature} codecs with AutoRegister (MC 26.4+).
 */
public record AutoRegisterFeatureType(MapCodec<? extends Feature> codec) {
    public static AutoRegisterFeatureType of(MapCodec<? extends Feature> codec) {
        return new AutoRegisterFeatureType(codec);
    }
}
