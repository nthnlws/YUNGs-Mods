package com.yungnickyoung.minecraft.yungsapi.world.structure.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.yungsapi.world.structure.exclusion.EnhancedExclusionZone;
import net.minecraft.core.Vec3i;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

import java.util.Optional;

public class EnhancedRandomSpread extends AbstractSpreadingStructurePlacement {
    public static final MapCodec<EnhancedRandomSpread> CODEC = RecordCodecBuilder.<EnhancedRandomSpread>mapCodec(builder -> builder
                    .group(
                            Vec3i.offsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(placement -> placement.locateOffset()),
                            FrequencyReductionMethod.CODEC.optionalFieldOf("frequency_reduction_method", FrequencyReductionMethod.DEFAULT).forGetter(placement -> placement.frequencyReductionMethod()),
                            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", 1.0F).forGetter(placement -> placement.frequency()),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(placement -> placement.salt()),
                            ExclusionZone.CODEC.optionalFieldOf("exclusion_zone").forGetter(placement -> placement.exclusionZone()),
                            EnhancedExclusionZone.CODEC.optionalFieldOf("enhanced_exclusion_zone").forGetter(placement -> placement.enhancedExclusionZone),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("spacing").forGetter(EnhancedRandomSpread::spacing),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("separation").forGetter(EnhancedRandomSpread::separation),
                            RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(EnhancedRandomSpread::spreadType))
                    .apply(builder, builder.stable(EnhancedRandomSpread::new)))
            .validate(EnhancedRandomSpread::validateSpacing);

    private static DataResult<EnhancedRandomSpread> validateSpacing(EnhancedRandomSpread placement) {
        return placement.spacing() <= placement.separation()
                ? DataResult.error(() -> "EnhancedRandomSpread's spacing has to be larger than separation")
                : DataResult.success(placement);
    }

    private final Optional<EnhancedExclusionZone> enhancedExclusionZone;
    private final int spacing;
    private final int separation;
    private final RandomSpreadType spreadType;

    public EnhancedRandomSpread(Vec3i locateOffset,
                                FrequencyReductionMethod frequencyReductionMethod,
                                Float frequency,
                                Integer salt,
                                Optional<ExclusionZone> exclusionZone,
                                Optional<EnhancedExclusionZone> enhancedExclusionZone,
                                Integer spacing,
                                Integer separation,
                                RandomSpreadType randomSpreadType) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
        this.enhancedExclusionZone = enhancedExclusionZone;
        this.spacing = spacing;
        this.separation = separation;
        this.spreadType = randomSpreadType;
    }

    public int spacing() {
        return this.spacing;
    }

    public int separation() {
        return this.separation;
    }

    public RandomSpreadType spreadType() {
        return this.spreadType;
    }

    public ChunkPos getPotentialStructureChunk(long seed, int sourceX, int sourceZ) {
        int spacedGridX = Math.floorDiv(sourceX, this.spacing);
        int spacedGridZ = Math.floorDiv(sourceZ, this.spacing);
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
        random.setLargeFeatureWithSalt(seed, spacedGridX, spacedGridZ, this.salt());
        int limit = this.spacing - this.separation;
        int spreadX = this.spreadType.evaluate(random, limit);
        int spreadZ = this.spreadType.evaluate(random, limit);
        return new ChunkPos(spacedGridX * this.spacing + spreadX, spacedGridZ * this.spacing + spreadZ);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int sourceX, int sourceZ) {
        ChunkPos chunkPos = this.getPotentialStructureChunk(state.getLevelSeed(), sourceX, sourceZ);
        return chunkPos.x() == sourceX && chunkPos.z() == sourceZ;
    }

    @Override
    public MapCodec<EnhancedRandomSpread> codec() {
        return CODEC;
    }

    @Override
    public boolean isStructureChunk(ChunkGeneratorStructureState chunkGeneratorStructureState, int x, int z) {
        if (!super.isStructureChunk(chunkGeneratorStructureState, x, z)) {
            return false;
        }
        return this.enhancedExclusionZone.isEmpty()
                || !this.enhancedExclusionZone.get().isPlacementForbidden(chunkGeneratorStructureState, x, z);
    }
}
