package com.yungnickyoung.minecraft.yungsextras.world.feature.desert;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.yungsextras.world.feature.AbstractNbtFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public record DesertObeliskFeature(Identifier location) implements AbstractNbtFeature {
    public static final MapCodec<DesertObeliskFeature> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Identifier.CODEC.fieldOf("location").forGetter(DesertObeliskFeature::location)
    ).apply(builder, DesertObeliskFeature::new));

    @Override
    public MapCodec<DesertObeliskFeature> codec() { return CODEC; }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos pos) {
        BlockPos.MutableBlockPos mutable = pos.mutable();
        while (level.isEmptyBlock(mutable) && mutable.getY() > 2) mutable.move(Direction.DOWN);
        BlockPos surfacePos = mutable.immutable();
        BlockPos cornerPos = surfacePos.offset(-2, 0, -2);
        Block block = level.getBlockState(surfacePos).getBlock();
        if (!block.defaultBlockState().is(BlockTags.SAND)) return false;
        mutable.set(cornerPos);
        if (!level.getBlockState(mutable).isSolid()) return false;
        mutable.set(cornerPos).move(Direction.SOUTH, 3);
        if (!level.getBlockState(mutable).isSolid()) return false;
        mutable.set(cornerPos).move(Direction.EAST, 3);
        if (!level.getBlockState(mutable).isSolid()) return false;
        mutable.set(cornerPos).move(Direction.SOUTH, 3).move(Direction.EAST, 3);
        if (!level.getBlockState(mutable).isSolid()) return false;
        StructureTemplate template = this.createTemplateFromCenter(this.location, level, randomSource, surfacePos.above());
        return template != null;
    }
}
