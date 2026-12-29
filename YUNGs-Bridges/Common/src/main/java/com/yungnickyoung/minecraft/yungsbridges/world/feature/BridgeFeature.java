package com.yungnickyoung.minecraft.yungsbridges.world.feature;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.yungsbridges.YungsBridgesCommon;
import com.yungnickyoung.minecraft.yungsbridges.module.FeatureProcessorModule;
import com.yungnickyoung.minecraft.yungsbridges.services.Services;
import com.yungnickyoung.minecraft.yungsbridges.world.processor.ITemplateFeatureProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;

public record BridgeFeature(Identifier id, boolean isZAxis) implements AbstractTemplateFeature {
    public static final MapCodec<BridgeFeature> CODEC = RecordCodecBuilder.mapCodec(codec -> codec.group(
            Identifier.CODEC.fieldOf("location").forGetter(BridgeFeature::id),
            Codec.BOOL.optionalFieldOf("is_z_axis", true).forGetter(BridgeFeature::isZAxis)
    ).apply(codec, BridgeFeature::new));

    private static final List<ITemplateFeatureProcessor> PROCESSORS = Lists.newArrayList(
            FeatureProcessorModule.LEG_PROCESSOR,
            FeatureProcessorModule.LOG_BIOME_PROCESSOR,
            FeatureProcessorModule.STAIR_BIOME_PROCESSOR,
            FeatureProcessorModule.PLANKS_BIOME_PROCESSOR,
            FeatureProcessorModule.SLAB_BIOME_PROCESSOR,
            FeatureProcessorModule.STONE_VARIATION_PROCESSOR,
            FeatureProcessorModule.LANTERN_ROT_PROCESSOR,
            FeatureProcessorModule.OPTIONAL_WALL_PROCESSOR,
            FeatureProcessorModule.OPTIONAL_STONE_BRICK_PROCESSOR,
            FeatureProcessorModule.OPTIONAL_SLAB_PROCESSOR,
            FeatureProcessorModule.OPTIONAL_STAIR_PROCESSOR,
            FeatureProcessorModule.FENCE_BIOME_PROCESSOR
    );

    @Override
    public MapCodec<BridgeFeature> codec() {
        return CODEC;
    }

    @Override
    public List<ITemplateFeatureProcessor> useProcessors() {
        return PROCESSORS;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        BlockPos.MutableBlockPos startPos = origin.mutable();
        startPos.setY(level.getSeaLevel());

        StructurePlaceSettings placementSettings = new StructurePlaceSettings();
        if (!this.isZAxis) placementSettings.setRotation(Rotation.COUNTERCLOCKWISE_90);
        StructureTemplate template = this.createTemplateWithPlacement(this.id, level, random, startPos, placementSettings);

        if (Services.PLATFORM.isDevelopmentEnvironment()) {
            YungsBridgesCommon.LOGGER.info("Bridge at {} {} {} - {}, {}", origin.getX(), origin.getY(), origin.getZ(), this.id, this.isZAxis);
        }

        return template != null;
    }
}
