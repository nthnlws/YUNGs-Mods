package com.yungnickyoung.minecraft.yungsextras.world.feature.swamp;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public record SwampDoubleArchFeature(Identifier location) implements AbstractSwampFeature {
    public static final MapCodec<SwampDoubleArchFeature> CODEC = RecordCodecBuilder.mapCodec(b -> b.group(
            Identifier.CODEC.fieldOf("location").forGetter(SwampDoubleArchFeature::location)
    ).apply(b, SwampDoubleArchFeature::new));

    @Override public MapCodec<SwampDoubleArchFeature> codec() { return CODEC; }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos pos) {
        BlockPos.MutableBlockPos mutable = pos.mutable();
        while (level.isEmptyBlock(mutable) && mutable.getY() > 2) mutable.move(Direction.DOWN);
        BlockPos surfacePos = mutable.immutable();
        BlockPos cornerPos = surfacePos.offset(-4, 0, 0);
        mutable.set(cornerPos).move(Direction.DOWN, 4);
        if (level.isEmptyBlock(mutable)) return false;
        mutable.set(cornerPos).move(Direction.EAST, 8).move(Direction.DOWN, 4);
        if (level.isEmptyBlock(mutable)) return false;
        StructureTemplate template = this.createTemplateFromCenter(this.location, level, randomSource, surfacePos);
        return template != null;
    }
}
