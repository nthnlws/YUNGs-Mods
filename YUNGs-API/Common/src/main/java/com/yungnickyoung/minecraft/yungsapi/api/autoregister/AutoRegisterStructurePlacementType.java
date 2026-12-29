package com.yungnickyoung.minecraft.yungsapi.api.autoregister;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;

/**
 * Wrapper for registering {@link StructurePlacement} codecs with AutoRegister (MC 26.4+).
 */
public record AutoRegisterStructurePlacementType(MapCodec<? extends StructurePlacement> codec) {
    public static AutoRegisterStructurePlacementType of(MapCodec<? extends StructurePlacement> codec) {
        return new AutoRegisterStructurePlacementType(codec);
    }
}
