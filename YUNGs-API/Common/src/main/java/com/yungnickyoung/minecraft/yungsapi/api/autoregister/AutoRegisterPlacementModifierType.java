package com.yungnickyoung.minecraft.yungsapi.api.autoregister;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

/**
 * Wrapper for registering {@link PlacementModifier} codecs with AutoRegister (MC 26.4+).
 */
public record AutoRegisterPlacementModifierType(MapCodec<? extends PlacementModifier> codec) {
    public static AutoRegisterPlacementModifierType of(MapCodec<? extends PlacementModifier> codec) {
        return new AutoRegisterPlacementModifierType(codec);
    }
}
