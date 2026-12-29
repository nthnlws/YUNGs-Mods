package com.yungnickyoung.minecraft.betterstrongholds.world.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Vec3i;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

import java.util.Optional;

public class BetterStrongholdsPlacement extends AbstractSpreadingStructurePlacement {
    public static final MapCodec<BetterStrongholdsPlacement> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
            Vec3i.offsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(p -> p.locateOffset()),
            FrequencyReductionMethod.CODEC.optionalFieldOf("frequency_reduction_method", FrequencyReductionMethod.DEFAULT).forGetter(p -> p.frequencyReductionMethod()),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", 1.0F).forGetter(p -> p.frequency()),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(p -> p.salt()),
            ExclusionZone.CODEC.optionalFieldOf("exclusion_zone").forGetter(p -> p.exclusionZone()),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("spacing").forGetter(BetterStrongholdsPlacement::spacing),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("separation").forGetter(BetterStrongholdsPlacement::separation),
            RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(BetterStrongholdsPlacement::spreadType),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("chunk_distance_to_first_ring").forGetter(BetterStrongholdsPlacement::chunkDistanceToFirstRing),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("ring_chunk_thickness").forGetter(BetterStrongholdsPlacement::ringChunkThickness),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("max_ring_section").forGetter(BetterStrongholdsPlacement::maxRingSection)
    ).apply(instance, instance.stable(BetterStrongholdsPlacement::new)));

    private final int spacing;
    private final int separation;
    private final RandomSpreadType spreadType;
    private final int chunkDistanceToFirstRing;
    private final int ringChunkThickness;
    private final Optional<Integer> maxRingSection;

    public BetterStrongholdsPlacement(Vec3i locateOffset,
                                      FrequencyReductionMethod frequencyReductionMethod,
                                      Float frequency,
                                      Integer salt,
                                      Optional<ExclusionZone> exclusionZone,
                                      Integer spacing,
                                      Integer separation,
                                      RandomSpreadType randomSpreadType,
                                      Integer chunkDistanceToFirstRing,
                                      Integer ringChunkThickness,
                                      Optional<Integer> maxRingSection) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
        this.spacing = spacing;
        this.separation = separation;
        this.spreadType = randomSpreadType;
        this.chunkDistanceToFirstRing = chunkDistanceToFirstRing;
        this.ringChunkThickness = ringChunkThickness;
        this.maxRingSection = maxRingSection;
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

    public ChunkPos getPotentialStructureChunk(long seed, int chunkX, int chunkZ) {
        int spacedGridX = Math.floorDiv(chunkX, this.spacing);
        int spacedGridZ = Math.floorDiv(chunkZ, this.spacing);
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
        random.setLargeFeatureWithSalt(seed, spacedGridX, spacedGridZ, this.salt());
        int limit = this.spacing - this.separation;
        int spreadX = this.spreadType.evaluate(random, limit);
        int spreadZ = this.spreadType.evaluate(random, limit);
        return new ChunkPos(spacedGridX * this.spacing + spreadX, spacedGridZ * this.spacing + spreadZ);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState chunkGeneratorStructureState, int chunkX, int chunkZ) {
        long seed = chunkGeneratorStructureState.getLevelSeed();
        ChunkPos chunkPos = this.getPotentialStructureChunk(seed, chunkX, chunkZ);
        if (chunkPos.x() == chunkX && chunkPos.z() == chunkZ) {
            int chunkDistance = (int) Math.sqrt((chunkX * chunkX) + (chunkZ * chunkZ));
            int shiftedChunkDistance = chunkDistance + (ringChunkThickness - chunkDistanceToFirstRing);
            int ringSection = shiftedChunkDistance / ringChunkThickness;
            if (maxRingSection.isPresent() && ringSection > maxRingSection.get()) {
                return false;
            }
            return ringSection % 2 == 1;
        }
        return false;
    }

    @Override
    public MapCodec<BetterStrongholdsPlacement> codec() {
        return CODEC;
    }

    public int chunkDistanceToFirstRing() {
        return chunkDistanceToFirstRing;
    }

    public int ringChunkThickness() {
        return ringChunkThickness;
    }

    public Optional<Integer> maxRingSection() {
        return maxRingSection;
    }
}
