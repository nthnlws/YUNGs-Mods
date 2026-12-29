package com.yungnickyoung.minecraft.betterendisland.module;

import com.yungnickyoung.minecraft.betterendisland.BetterEndIslandCommon;
import com.yungnickyoung.minecraft.betterendisland.world.processor.BlockReplaceProcessor;
import com.yungnickyoung.minecraft.betterendisland.world.processor.DragonEggProcessor;
import com.yungnickyoung.minecraft.betterendisland.world.processor.ObsidianProcessor;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterEndIslandCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("block_replace_processor")
    public static AutoRegisterStructureProcessorType BLOCK_REPLACE_PROCESSOR = AutoRegisterStructureProcessorType.of(BlockReplaceProcessor.CODEC);

    @AutoRegister("obsidian_processor")
    public static AutoRegisterStructureProcessorType OBSIDIAN_PROCESSOR = AutoRegisterStructureProcessorType.of(ObsidianProcessor.CODEC);

    @AutoRegister("dragon_egg_processor")
    public static AutoRegisterStructureProcessorType DRAGON_EGG_PROCESSOR = AutoRegisterStructureProcessorType.of(DragonEggProcessor.CODEC);
}
