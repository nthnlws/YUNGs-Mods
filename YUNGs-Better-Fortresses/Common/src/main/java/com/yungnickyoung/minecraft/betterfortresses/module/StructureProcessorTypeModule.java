package com.yungnickyoung.minecraft.betterfortresses.module;

import com.yungnickyoung.minecraft.betterfortresses.BetterFortressesCommon;
import com.yungnickyoung.minecraft.betterfortresses.services.Services;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.BridgeArchProcessor;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.LiquidBlockProcessor;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.NetherWartProcessor;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.PillarProcessor;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.RedSandstoneStairsProcessor;
import com.yungnickyoung.minecraft.betterfortresses.world.processor.StairPillarProcessor;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterFortressesCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("pillar_processor")
    public static AutoRegisterStructureProcessorType PILLAR_PROCESSOR = AutoRegisterStructureProcessorType.of(PillarProcessor.CODEC);

    @AutoRegister("stair_pillar_processor")
    public static AutoRegisterStructureProcessorType STAIR_PILLAR_PROCESSOR = AutoRegisterStructureProcessorType.of(StairPillarProcessor.CODEC);

    @AutoRegister("red_sandstone_stairs_processor")
    public static AutoRegisterStructureProcessorType RED_SANDSTONE_STAIRS_PROCESSOR = AutoRegisterStructureProcessorType.of(RedSandstoneStairsProcessor.CODEC);

    @AutoRegister("bridge_arch_processor")
    public static AutoRegisterStructureProcessorType BRIDGE_ARCH_PROCESSOR = AutoRegisterStructureProcessorType.of(BridgeArchProcessor.CODEC);

    @AutoRegister("liquid_block_processor")
    public static AutoRegisterStructureProcessorType LIQUID_BLOCK_PROCESSOR = AutoRegisterStructureProcessorType.of(LiquidBlockProcessor.CODEC);

    @AutoRegister("nether_wart_processor")
    public static AutoRegisterStructureProcessorType NETHER_WART_PROCESSOR = AutoRegisterStructureProcessorType.of(NetherWartProcessor.CODEC);

    @AutoRegister("item_frame_processor")
    public static AutoRegisterStructureProcessorType ITEM_FRAME_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.itemFrameProcessorCodec());
}
