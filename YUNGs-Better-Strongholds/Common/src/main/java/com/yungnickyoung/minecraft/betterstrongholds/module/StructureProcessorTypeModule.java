package com.yungnickyoung.minecraft.betterstrongholds.module;

import com.yungnickyoung.minecraft.betterstrongholds.BetterStrongholdsCommon;
import com.yungnickyoung.minecraft.betterstrongholds.services.Services;
import com.yungnickyoung.minecraft.betterstrongholds.world.processor.*;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterStrongholdsCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("ruin_processor")
    public static AutoRegisterStructureProcessorType RUIN_PROCESSOR = AutoRegisterStructureProcessorType.of(RuinProcessor.CODEC);

    @AutoRegister("banner_processor")
    public static AutoRegisterStructureProcessorType BANNER_PROCESSOR = AutoRegisterStructureProcessorType.of(BannerProcessor.CODEC);

    @AutoRegister("ore_processor")
    public static AutoRegisterStructureProcessorType ORE_PROCESSOR = AutoRegisterStructureProcessorType.of(OreProcessor.CODEC);

    @AutoRegister("rare_block_processor")
    public static AutoRegisterStructureProcessorType RARE_BLOCK_PROCESSOR = AutoRegisterStructureProcessorType.of(RareBlockProcessor.CODEC);

    @AutoRegister("redstone_processor")
    public static AutoRegisterStructureProcessorType REDSTONE_PROCESSOR = AutoRegisterStructureProcessorType.of(RedstoneProcessor.CODEC);

    @AutoRegister("leg_processor")
    public static AutoRegisterStructureProcessorType LEG_PROCESSOR = AutoRegisterStructureProcessorType.of(LegProcessor.CODEC);

    @AutoRegister("end_portal_frame_processor")
    public static AutoRegisterStructureProcessorType END_PORTAL_FRAME_PROCESSOR = AutoRegisterStructureProcessorType.of(EndPortalFrameProcessor.CODEC);

    @AutoRegister("armorstand_processor")
    public static AutoRegisterStructureProcessorType ARMORSTAND_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.armorStandProcessorCodec());

    @AutoRegister("itemframe_processor")
    public static AutoRegisterStructureProcessorType ITEMFRAME_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.itemFrameProcessorCodec());
}
