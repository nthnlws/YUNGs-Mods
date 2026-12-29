package com.yungnickyoung.minecraft.yungsextras.world.feature.desert;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.yungsextras.module.FeatureProcessorModule;
import com.yungnickyoung.minecraft.yungsextras.world.feature.AbstractNbtFeature;
import com.yungnickyoung.minecraft.yungsextras.world.processor.INbtFeatureProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;

public record DesertWellFeature(Identifier location, int radius) implements AbstractNbtFeature {
    public static final MapCodec<DesertWellFeature> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Identifier.CODEC.fieldOf("location").forGetter(DesertWellFeature::location),
            Codec.INT.fieldOf("radius").forGetter(DesertWellFeature::radius)
    ).apply(builder, DesertWellFeature::new));

    @Override
    public MapCodec<DesertWellFeature> codec() { return CODEC; }

    @Override
    public List<INbtFeatureProcessor> useProcessors() {
        return Lists.newArrayList(FeatureProcessorModule.DESERT_WELL_PROCESSOR);
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos pos) {
        BlockPos.MutableBlockPos mutable = pos.mutable();
        while (level.isEmptyBlock(mutable) && mutable.getY() > 7) mutable.move(Direction.DOWN);
        BlockPos surfacePos = mutable.immutable();
        Block block = level.getBlockState(surfacePos).getBlock();
        if (!block.defaultBlockState().is(BlockTags.SAND)) return false;
        for (int i = 1; i <= 7; i++) {
            mutable.set(surfacePos).move(Direction.DOWN, i);
            if (level.isEmptyBlock(mutable)) return false;
            mutable.set(surfacePos).move(Direction.DOWN, i).move(Direction.NORTH, this.radius).move(Direction.EAST, this.radius);
            if (level.isEmptyBlock(mutable)) return false;
            mutable.set(surfacePos).move(Direction.DOWN, i).move(Direction.EAST, this.radius).move(Direction.SOUTH, this.radius);
            if (level.isEmptyBlock(mutable)) return false;
            mutable.set(surfacePos).move(Direction.DOWN, i).move(Direction.SOUTH, this.radius).move(Direction.WEST, this.radius);
            if (level.isEmptyBlock(mutable)) return false;
            mutable.set(surfacePos).move(Direction.DOWN, i).move(Direction.WEST, this.radius).move(Direction.NORTH, this.radius);
            if (level.isEmptyBlock(mutable)) return false;
        }
        StructureTemplate template = this.createTemplateFromCenter(this.location, level, randomSource, surfacePos.relative(Direction.DOWN, 6));
        return template != null;
    }
}
