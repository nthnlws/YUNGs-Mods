package com.yungnickyoung.minecraft.betteroceanmonuments.module;

import com.yungnickyoung.minecraft.betteroceanmonuments.BetterOceanMonumentsCommon;
import com.yungnickyoung.minecraft.betteroceanmonuments.world.processor.*;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterOceanMonumentsCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("air_processor")
    public static AutoRegisterStructureProcessorType AIR_PROCESSOR = AutoRegisterStructureProcessorType.of(AirProcessor.CODEC);

    @AutoRegister("waterlog_processor")
    public static AutoRegisterStructureProcessorType WATERLOG_PROCESSOR = AutoRegisterStructureProcessorType.of(WaterlogProcessor.CODEC);

    @AutoRegister("random_prismarine_slab_decoration_processor")
    public static AutoRegisterStructureProcessorType RANDOM_PRISMARINE_SLAB_DECORATION_PROCESSOR = AutoRegisterStructureProcessorType.of(RandomPrismarineSlabDecorationProcessor.CODEC);

    @AutoRegister("random_dark_prismarine_slab_decoration_processor")
    public static AutoRegisterStructureProcessorType RANDOM_DARK_PRISMARINE_SLAB_DECORATION_PROCESSOR = AutoRegisterStructureProcessorType.of(RandomDarkPrismarineSlabDecorationProcessor.CODEC);

    @AutoRegister("structure_void_processor")
    public static AutoRegisterStructureProcessorType STRUCTURE_VOID_PROCESSOR = AutoRegisterStructureProcessorType.of(StructureVoidProcessor.CODEC);

    @AutoRegister("sand_gravel_processor")
    public static AutoRegisterStructureProcessorType SAND_GRAVEL_PROCESSOR = AutoRegisterStructureProcessorType.of(SandGravelProcessor.CODEC);

    @AutoRegister("random_oxidization_processor")
    public static AutoRegisterStructureProcessorType RANDOM_OXIDIZATION_PROCESSOR = AutoRegisterStructureProcessorType.of(RandomOxidizationProcessor.CODEC);

    @AutoRegister("seagrass_processor")
    public static AutoRegisterStructureProcessorType SEAGRASS_PROCESSOR = AutoRegisterStructureProcessorType.of(SeagrassProcessor.CODEC);

    @AutoRegister("random_sponge_processor")
    public static AutoRegisterStructureProcessorType SPONGE_PROCESSOR = AutoRegisterStructureProcessorType.of(RandomSpongeProcessor.CODEC);

    @AutoRegister("leg_processor")
    public static AutoRegisterStructureProcessorType LEG_PROCESSOR = AutoRegisterStructureProcessorType.of(LegProcessor.CODEC);
}
