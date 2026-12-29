package com.yungnickyoung.minecraft.betterdeserttemples.module;

import com.yungnickyoung.minecraft.betterdeserttemples.BetterDesertTemplesCommon;
import com.yungnickyoung.minecraft.betterdeserttemples.services.Services;
import com.yungnickyoung.minecraft.betterdeserttemples.world.processor.*;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterStructureProcessorType;

@AutoRegister(BetterDesertTemplesCommon.MOD_ID)
public class StructureProcessorModule {
    @AutoRegister("polished_diorite_processor")
    public static AutoRegisterStructureProcessorType POLISHED_DIORITE_PROCESSOR = AutoRegisterStructureProcessorType.of(PolishedDioriteProcessor.CODEC);

    @AutoRegister("diorite_processor")
    public static AutoRegisterStructureProcessorType DIORITE_PROCESSOR = AutoRegisterStructureProcessorType.of(DioriteProcessor.CODEC);

    @AutoRegister("sponge_processor")
    public static AutoRegisterStructureProcessorType SPONGE_PROCESSOR = AutoRegisterStructureProcessorType.of(SpongeProcessor.CODEC);

    @AutoRegister("end_stone_brick_wall_processor")
    public static AutoRegisterStructureProcessorType END_STONE_BRICK_WALL_PROCESSOR = AutoRegisterStructureProcessorType.of(EndStoneBrickWallProcessor.CODEC);

    @AutoRegister("white_stained_glass_processor")
    public static AutoRegisterStructureProcessorType WHITE_STAINED_GLASS_PROCESSOR = AutoRegisterStructureProcessorType.of(WhiteStainedGlassProcessor.CODEC);

    @AutoRegister("lime_banner_processor")
    public static AutoRegisterStructureProcessorType LIME_BANNER_PROCESSOR = AutoRegisterStructureProcessorType.of(LimeBannerProcessor.CODEC);

    @AutoRegister("red_banner_processor")
    public static AutoRegisterStructureProcessorType RED_BANNER_PROCESSOR = AutoRegisterStructureProcessorType.of(RedBannerProcessor.CODEC);

    @AutoRegister("purpur_pillar_processor")
    public static AutoRegisterStructureProcessorType PURPUR_PILLAR_PROCESSOR = AutoRegisterStructureProcessorType.of(PurpurPillarProcessor.CODEC);

    @AutoRegister("quartz_pillar_processor")
    public static AutoRegisterStructureProcessorType QUARTZ_PILLAR_PROCESSOR = AutoRegisterStructureProcessorType.of(QuartzPillarProcessor.CODEC);

    @AutoRegister("acacia_wood_processor")
    public static AutoRegisterStructureProcessorType ACACIA_WOOD_PROCESSOR = AutoRegisterStructureProcessorType.of(AcaciaWoodProcessor.CODEC);

    @AutoRegister("infested_cracked_stone_bricks_processor")
    public static AutoRegisterStructureProcessorType INFESTED_CRACKED_STONE_BRICKS_PROCESSOR = AutoRegisterStructureProcessorType.of(InfestedCrackedStoneBricksProcessor.CODEC);

    @AutoRegister("bone_block_processor")
    public static AutoRegisterStructureProcessorType BONE_BLOCK_PROCESSOR = AutoRegisterStructureProcessorType.of(BoneBlockProcessor.CODEC);

    @AutoRegister("yellow_wool_processor")
    public static AutoRegisterStructureProcessorType YELLOW_WOOL_PROCESSOR = AutoRegisterStructureProcessorType.of(YellowWoolProcessor.CODEC);

    @AutoRegister("yellow_concrete_processor")
    public static AutoRegisterStructureProcessorType YELLOW_CONCRETE_PROCESSOR = AutoRegisterStructureProcessorType.of(YellowConcreteProcessor.CODEC);

    @AutoRegister("blue_concrete_processor")
    public static AutoRegisterStructureProcessorType BLUE_CONCRETE_PROCESSOR = AutoRegisterStructureProcessorType.of(BlueConcreteProcessor.CODEC);

    @AutoRegister("gravel_processor")
    public static AutoRegisterStructureProcessorType GRAVEL_PROCESSOR = AutoRegisterStructureProcessorType.of(GravelProcessor.CODEC);

    @AutoRegister("torch_processor")
    public static AutoRegisterStructureProcessorType TORCH_PROCESSOR = AutoRegisterStructureProcessorType.of(TorchProcessor.CODEC);

    @AutoRegister("lit_campfire_processor")
    public static AutoRegisterStructureProcessorType LIT_CAMPFIRE_PROCESSOR = AutoRegisterStructureProcessorType.of(LitCampfireProcessor.CODEC);

    @AutoRegister("yellow_stained_glass_processor")
    public static AutoRegisterStructureProcessorType YELLOW_STAINED_GLASS_PROCESSOR = AutoRegisterStructureProcessorType.of(YellowStainedGlassProcessor.CODEC);

    @AutoRegister("orange_stained_glass_processor")
    public static AutoRegisterStructureProcessorType ORANGE_STAINED_GLASS_PROCESSOR = AutoRegisterStructureProcessorType.of(OrangeStainedGlassProcessor.CODEC);

    @AutoRegister("red_stained_glass_processor")
    public static AutoRegisterStructureProcessorType RED_STAINED_GLASS_PROCESSOR = AutoRegisterStructureProcessorType.of(RedStainedGlassProcessor.CODEC);

    @AutoRegister("red_wool_processor")
    public static AutoRegisterStructureProcessorType RED_WOOL_PROCESSOR = AutoRegisterStructureProcessorType.of(RedWoolProcessor.CODEC);

    @AutoRegister("pot_processor")
    public static AutoRegisterStructureProcessorType POT_PROCESSOR = AutoRegisterStructureProcessorType.of(PotProcessor.CODEC);

    @AutoRegister("armor_stand_processor")
    public static AutoRegisterStructureProcessorType ARMOR_STAND_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.armorStandProcessorCodec());

    @AutoRegister("item_frame_processor")
    public static AutoRegisterStructureProcessorType ITEM_FRAME_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.itemFrameProcessorCodec());

    @AutoRegister("pharaoh_processor")
    public static AutoRegisterStructureProcessorType PHARAOH_PROCESSOR = AutoRegisterStructureProcessorType.of(Services.PROCESSORS.pharaohProcessorCodec());
}
