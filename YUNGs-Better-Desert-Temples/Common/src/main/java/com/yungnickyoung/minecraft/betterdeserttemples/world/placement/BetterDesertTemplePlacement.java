package com.yungnickyoung.minecraft.betterdeserttemples.world.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.betterdeserttemples.mixin.accessor.ChunkGeneratorStructureStateAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

import java.util.Optional;

/**
 * Custom structure placement that avoids intersecting with oceans and rivers.
 */
public class BetterDesertTemplePlacement extends AbstractSpreadingStructurePlacement {
    public static final MapCodec<BetterDesertTemplePlacement> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
            Vec3i.offsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(p -> p.locateOffset()),
            FrequencyReductionMethod.CODEC.optionalFieldOf("frequency_reduction_method", FrequencyReductionMethod.DEFAULT).forGetter(p -> p.frequencyReductionMethod()),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", 1.0F).forGetter(p -> p.frequency()),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(p -> p.salt()),
            ExclusionZone.CODEC.optionalFieldOf("exclusion_zone").forGetter(p -> p.exclusionZone()),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("spacing").forGetter(BetterDesertTemplePlacement::spacing),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("separation").forGetter(BetterDesertTemplePlacement::separation),
            RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(BetterDesertTemplePlacement::spreadType)
    ).apply(instance, instance.stable(BetterDesertTemplePlacement::new)));

    private final int spacing;
    private final int separation;
    private final RandomSpreadType spreadType;

    public BetterDesertTemplePlacement(Vec3i locateOffset,
                                       FrequencyReductionMethod frequencyReductionMethod,
                                       Float frequency,
                                       Integer salt,
                                       Optional<ExclusionZone> exclusionZone,
                                       Integer spacing,
                                       Integer separation,
                                       RandomSpreadType randomSpreadType) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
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
        BiomeSource biomeSource = ((ChunkGeneratorStructureStateAccessor) chunkGeneratorStructureState).getBiomeSource();
        RandomState randomState = chunkGeneratorStructureState.randomState();
        long seed = chunkGeneratorStructureState.getLevelSeed();
        ChunkPos chunkPos = this.getPotentialStructureChunk(seed, chunkX, chunkZ);
        if (chunkPos.x() == chunkX && chunkPos.z() == chunkZ) {
            BlockPos structurePos = chunkPos.getMiddleBlockPosition(120);
            boolean isOceanOrRiverNear = biomeSource.findBiomeHorizontal(
                    structurePos.getX(), structurePos.getY(), structurePos.getZ(),
                    48, 2,
                    biomeHolder -> biomeHolder.is(BiomeTags.IS_RIVER) || biomeHolder.is(BiomeTags.IS_OCEAN),
                    randomState.getOrCreateRandomFactory(Identifier.withDefaultNamespace("ore")).at(structurePos), true,
                    randomState
            ) != null;
            return !isOceanOrRiverNear;
        }
        return false;
    }

    @Override
    public MapCodec<BetterDesertTemplePlacement> codec() {
        return CODEC;
    }
}
