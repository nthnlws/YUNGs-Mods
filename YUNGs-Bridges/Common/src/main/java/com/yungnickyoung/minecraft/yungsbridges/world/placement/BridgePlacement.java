package com.yungnickyoung.minecraft.yungsbridges.world.placement;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.function.Consumer;

/**
 * Determines valid placement for bridges.
 */
public class BridgePlacement implements PlacementModifier {
    public static final MapCodec<BridgePlacement> CODEC = RecordCodecBuilder.mapCodec((codec) ->
        codec.group(
            Codec.INT.fieldOf("length").forGetter((bridgePlacement) -> bridgePlacement.length),
            Codec.INT.fieldOf("width").forGetter((bridgePlacement) -> bridgePlacement.width),
            Codec.INT.fieldOf("min_water_z").forGetter((bridgePlacement) -> bridgePlacement.minWaterZ),
            Codec.INT.fieldOf("max_water_z").forGetter((bridgePlacement) -> bridgePlacement.maxWaterZ),
            Codec.INT.fieldOf("width_offset").forGetter((bridgePlacement) -> bridgePlacement.widthOffset),
            Codec.INT.fieldOf("num_solid_blocks_needed").forGetter((bridgePlacement) -> bridgePlacement.numSolidBlocksNeeded),
            Codec.BOOL.optionalFieldOf("is_z_axis", true).forGetter((bridgePlacement) -> bridgePlacement.isZAxis)
        ).apply(codec, BridgePlacement::new));

    public final int length;
    public final int width;
    public final int minWaterZ;
    public final int maxWaterZ;
    public int widthOffset;
    public int numSolidBlocksNeeded;
    public boolean isZAxis;

    private BridgePlacement(int length, int width, int minWaterZ, int maxWaterZ, int widthOffset, int numSolidBlocksNeeded, boolean isZAxis) {
        this.length = length;
        this.width = width;
        this.minWaterZ = minWaterZ;
        this.maxWaterZ = maxWaterZ;
        this.widthOffset = widthOffset;
        this.numSolidBlocksNeeded = numSolidBlocksNeeded;
        this.isZAxis = isZAxis;
    }

    @Override
    public void modify(PlacementContext placementContext, RandomSource randomSource, BlockPos blockPos, Consumer<BlockPos> output) {
        BlockPos.MutableBlockPos seaLevelMutable = blockPos.mutable();
        int seaLevel = placementContext.level().getSeaLevel() - 1;
        seaLevelMutable.setY(seaLevel);

        int originChunkX = blockPos.getX() >> 4;
        int originChunkZ = blockPos.getZ() >> 4;
        int chunkMinX = originChunkX << 4;
        int chunkMinZ = originChunkZ << 4;
        // Center candidate spans around the current chunk so longer bridges (up to length 31)
        // stay within the 3x3 chunk worldgen write/read radius (distance <= 1).
        int majorAxisShift = (length + 1) / 2;

        for (int candidateMiddleMinorAxisOffset = width / 2 + widthOffset + 1; candidateMiddleMinorAxisOffset < 16 - width / 2 - widthOffset; candidateMiddleMinorAxisOffset++) {
            for (int i = 0; i < 16; i++) {
                int candidateStartMajorAxisOffset = i - majorAxisShift;
                BlockPos startingPos = isZAxis
                    ? new BlockPos(chunkMinX + candidateMiddleMinorAxisOffset, seaLevel, chunkMinZ + candidateStartMajorAxisOffset)
                    : new BlockPos(chunkMinX + candidateStartMajorAxisOffset, seaLevel, chunkMinZ + candidateMiddleMinorAxisOffset);

                BlockPos endingPos = isZAxis
                    ? new BlockPos(chunkMinX + candidateMiddleMinorAxisOffset, seaLevel, chunkMinZ + candidateStartMajorAxisOffset + length + 1)
                    : new BlockPos(chunkMinX + candidateStartMajorAxisOffset + length + 1, seaLevel, chunkMinZ + candidateMiddleMinorAxisOffset);

                if (!isWithinWriteRadius(originChunkX, originChunkZ, startingPos)
                        || !isWithinWriteRadius(originChunkX, originChunkZ, endingPos)) {
                    continue;
                }

                if (!(placementContext.getBlockState(startingPos).canOcclude()
                        && placementContext.getBlockState(endingPos).canOcclude()
                        && placementContext.getHeight(Heightmap.Types.WORLD_SURFACE, startingPos.getX(), startingPos.getZ()) <= seaLevel + 1
                        && placementContext.getHeight(Heightmap.Types.WORLD_SURFACE, endingPos.getX(), endingPos.getZ()) <= seaLevel + 1)) {
                    continue;
                }

                int numSolidBlocks = 1;
                for (int direction : Lists.newArrayList(-1, 1)) {
                    for (int minorAxisSolidDist = 1; minorAxisSolidDist <= width / 2; minorAxisSolidDist++) {
                        int minorAxisSolidOffset = direction * minorAxisSolidDist;
                        if (isZAxis) {
                            seaLevelMutable.set(startingPos.getX() + minorAxisSolidOffset, startingPos.getY(), startingPos.getZ());
                        } else {
                            seaLevelMutable.set(startingPos.getX(), startingPos.getY(), startingPos.getZ() + minorAxisSolidOffset);
                        }
                        if (isWithinWriteRadius(originChunkX, originChunkZ, seaLevelMutable)
                                && placementContext.getBlockState(seaLevelMutable).canOcclude()
                                && placementContext.getHeight(Heightmap.Types.WORLD_SURFACE, seaLevelMutable.getX(), seaLevelMutable.getZ()) <= seaLevel + 1) {
                            numSolidBlocks++;
                        } else {
                            break;
                        }
                    }
                }
                if (numSolidBlocks < numSolidBlocksNeeded) continue;

                numSolidBlocks = 1;
                for (int direction : Lists.newArrayList(-1, 1)) {
                    for (int minorAxisSolidDist = 1; minorAxisSolidDist <= width / 2; minorAxisSolidDist++) {
                        int minorAxisSolidOffset = direction * minorAxisSolidDist;
                        if (isZAxis) {
                            seaLevelMutable.set(endingPos.getX() + minorAxisSolidOffset, endingPos.getY(), endingPos.getZ());
                        } else {
                            seaLevelMutable.set(endingPos.getX(), endingPos.getY(), endingPos.getZ() + minorAxisSolidOffset);
                        }
                        if (isWithinWriteRadius(originChunkX, originChunkZ, seaLevelMutable)
                                && placementContext.getBlockState(seaLevelMutable).canOcclude()
                                && placementContext.getHeight(Heightmap.Types.WORLD_SURFACE, seaLevelMutable.getX(), seaLevelMutable.getZ()) <= seaLevel + 1) {
                            numSolidBlocks++;
                        } else {
                            break;
                        }
                    }
                }
                if (numSolidBlocks < numSolidBlocksNeeded) continue;

                boolean isAllWater = true;
                for (int minorAxisWaterOffset = -width / 2; minorAxisWaterOffset <= width / 2; minorAxisWaterOffset++) {
                    for (int majorAxisWaterOffset = minWaterZ; majorAxisWaterOffset <= maxWaterZ; majorAxisWaterOffset++) {
                        if (isZAxis) {
                            seaLevelMutable.set(startingPos.getX() + minorAxisWaterOffset, seaLevel, startingPos.getZ() + majorAxisWaterOffset);
                        } else {
                            seaLevelMutable.set(startingPos.getX() + majorAxisWaterOffset, seaLevel, startingPos.getZ() + minorAxisWaterOffset);
                        }
                        if (!isWithinWriteRadius(originChunkX, originChunkZ, seaLevelMutable)
                                || !placementContext.getBlockState(seaLevelMutable).liquid()) {
                            isAllWater = false;
                            break;
                        }
                    }
                    if (!isAllWater) break;
                }

                if (isAllWater) {
                    output.accept(isZAxis
                        ? new BlockPos(startingPos.getX() - width / 2 - widthOffset, seaLevel, startingPos.getZ() + 1)
                        : new BlockPos(startingPos.getX() + 1, seaLevel, startingPos.getZ() + width / 2 + widthOffset));
                    return;
                }
            }
        }
    }

    private static boolean isWithinWriteRadius(int originChunkX, int originChunkZ, BlockPos pos) {
        return Math.abs((pos.getX() >> 4) - originChunkX) <= 1
            && Math.abs((pos.getZ() >> 4) - originChunkZ) <= 1;
    }

    @Override
    public InclusiveRange<Integer> modifyXzDomain(InclusiveRange<Integer> inputDomain) {
        return inputDomain;
    }

    @Override
    public MapCodec<BridgePlacement> codec() {
        return CODEC;
    }
}
