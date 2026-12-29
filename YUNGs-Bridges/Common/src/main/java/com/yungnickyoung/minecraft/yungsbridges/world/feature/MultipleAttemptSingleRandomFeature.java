package com.yungnickyoung.minecraft.yungsbridges.world.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Randomly iterates a list of features, attempting to generate each one.
 * Stops upon successful generation of a feature.
 */
public record MultipleAttemptSingleRandomFeature(HolderSet<PlacedFeature> features) implements Feature {
    public static final MapCodec<MultipleAttemptSingleRandomFeature> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(
                    PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(MultipleAttemptSingleRandomFeature::features)
            ).apply(builder, MultipleAttemptSingleRandomFeature::new));

    @Override
    public MapCodec<MultipleAttemptSingleRandomFeature> codec() {
        return CODEC;
    }

    @Override
    public Stream<Holder<Feature>> getSubFeatures() {
        return this.features.stream().flatMap(placedFeature -> placedFeature.value().getFeatures());
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        List<PlacedFeature> placedFeatureList = this.features.stream().map(Holder::value).collect(Collectors.toList());
        int size = placedFeatureList.size();

        while (size > 0) {
            int i = random.nextInt(placedFeatureList.size());
            PlacedFeature placedFeature = placedFeatureList.get(i);

            if (placedFeature.place(level, chunkGenerator, random, origin)) return true;

            placedFeatureList.remove(i);
            size--;
        }

        return false;
    }
}
