package com.yungnickyoung.minecraft.yungsapi.api.autoregister;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

/**
 * Wrapper for registering {@link StructureProcessor} codecs with AutoRegister (MC 26.4+).
 */
public record AutoRegisterStructureProcessorType(MapCodec<? extends StructureProcessor> codec) {
    public static AutoRegisterStructureProcessorType of(MapCodec<? extends StructureProcessor> codec) {
        return new AutoRegisterStructureProcessorType(codec);
    }
}
