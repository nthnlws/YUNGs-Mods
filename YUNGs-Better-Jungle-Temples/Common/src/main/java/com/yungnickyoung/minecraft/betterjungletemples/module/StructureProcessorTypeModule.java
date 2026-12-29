package com.yungnickyoung.minecraft.betterjungletemples.module;

import com.yungnickyoung.minecraft.betterjungletemples.BetterJungleTemplesCommon;
import com.yungnickyoung.minecraft.betterjungletemples.services.Services;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.BlastFurnaceProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.BlockReplaceProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.CaveVineDecorationProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.EmptyDispenserProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.FireballDispenserProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.PillarProcessor;
import com.yungnickyoung.minecraft.betterjungletemples.world.processor.TorchProcessor;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterJungleTemplesCommon.MOD_ID)
public class StructureProcessorTypeModule {
    @AutoRegister("pillar_processor")
    public static AutoRegisterStructureProcessorType PILLAR_PROCESSOR = AutoRegisterStructureProcessorType.of(PillarProcessor.CODEC);

    @AutoRegister("block_replace_processor")
    public static AutoRegisterStructureProcessorType BLOCK_REPLACE_PROCESSOR = AutoRegisterStructureProcessorType.of(BlockReplaceProcessor.CODEC);

    @AutoRegister("empty_dispenser_processor")
    public static AutoRegisterStructureProcessorType EMPTY_DISPENSER_PROCESSOR = AutoRegisterStructureProcessorType.of(EmptyDispenserProcessor.CODEC);

    @AutoRegister("fireball_dispenser_processor")
    public static AutoRegisterStructureProcessorType FIREBALL_DISPENSER_PROCESSOR = AutoRegisterStructureProcessorType.of(FireballDispenserProcessor.CODEC);

    @AutoRegister("cave_vine_decoration_processor")
    public static AutoRegisterStructureProcessorType CAVE_VINE_DECORATION_PROCESSOR = AutoRegisterStructureProcessorType.of(CaveVineDecorationProcessor.CODEC);

    @AutoRegister("torch_processor")
    public static AutoRegisterStructureProcessorType TORCH_PROCESSOR = AutoRegisterStructureProcessorType.of(TorchProcessor.CODEC);

    @AutoRegister("blast_furnace_processor")
    public static AutoRegisterStructureProcessorType BLAST_FURNACE_PROCESSOR = AutoRegisterStructureProcessorType.of(BlastFurnaceProcessor.CODEC);

    @AutoRegister("item_frame_processor")
    public static AutoRegisterStructureProcessorType ITEM_FRAME_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.itemFrameProcessorCodec());
}
