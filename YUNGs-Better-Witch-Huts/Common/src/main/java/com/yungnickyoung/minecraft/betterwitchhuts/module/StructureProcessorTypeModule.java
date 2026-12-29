package com.yungnickyoung.minecraft.betterwitchhuts.module;

import com.yungnickyoung.minecraft.betterwitchhuts.BetterWitchHutsCommon;
import com.yungnickyoung.minecraft.betterwitchhuts.world.processor.*;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterWitchHutsCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("leg_processor")
    public static AutoRegisterStructureProcessorType LEG_PROCESSOR = AutoRegisterStructureProcessorType.of(LegProcessor.CODEC);

    @AutoRegister("fence_leg_processor")
    public static AutoRegisterStructureProcessorType FENCE_LEG_PROCESSOR = AutoRegisterStructureProcessorType.of(FenceLegProcessor.CODEC);

    @AutoRegister("witch_circle_processor")
    public static AutoRegisterStructureProcessorType WITCH_CIRCLE_PROCESSOR = AutoRegisterStructureProcessorType.of(WitchCircleProcessor.CODEC);

    @AutoRegister("brewing_stand_processor")
    public static AutoRegisterStructureProcessorType BREWING_STAND_PROCESSOR = AutoRegisterStructureProcessorType.of(BrewingStandProcessor.CODEC);

    @AutoRegister("potted_mushroom_processor")
    public static AutoRegisterStructureProcessorType POTTED_MUSHROOM_PROCESSOR = AutoRegisterStructureProcessorType.of(PottedMushroomProcessor.CODEC);
}
