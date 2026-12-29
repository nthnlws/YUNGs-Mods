package com.yungnickyoung.minecraft.yungsapi.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.yungnickyoung.minecraft.yungsapi.world.structure.YungJigsawStructure;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.adaptations.EnhancedTerrainAdaptation;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierHelper;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierRigid;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedJigsawJunction;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Injects behavior required for using {@link EnhancedTerrainAdaptation} with {@link YungJigsawStructure}.
 */
@Mixin(Beardifier.class)
@NullMarked
public abstract class BeardifierMixin implements EnhancedBeardifierData, DensitySampler {
    @Unique
    private @Nullable ObjectList<EnhancedJigsawJunction> enhancedJunctions;

    @Unique
    private @Nullable ObjectList<EnhancedBeardifierRigid> enhancedPieces;

    @Unique
    private @Nullable NoiseChunk noiseChunk;

    @WrapMethod(method = "forStructuresInChunk")
    private static Beardifier yungsapi_supportCustomTerrainAdaptations(final StructureManager structureManager, final ChunkPos chunkPos, final Operation<Beardifier> original) {
        return EnhancedBeardifierHelper.forStructuresInChunk(structureManager, chunkPos, original.call(structureManager, chunkPos));
    }

    @Inject(method = "sampleVolume", at = @At("RETURN"))
    private void yungsapi_sampleVolume(final SamplerContext context, final DensityBuffer outputBuffer, final DensityVolume volume, final CallbackInfo ci) {
        if (this.enhancedPieces != null && this.enhancedJunctions != null
            && (!this.enhancedPieces.isEmpty() || !this.enhancedJunctions.isEmpty())) {
            for (int x = 0; x < volume.sizeX(); x++) {
                int blockX = volume.blockX(x);
                for (int z = 0; z < volume.sizeZ(); z++) {
                    int blockZ = volume.blockZ(z);
                    for (int y = 0; y < volume.sizeY(); y++) {
                        int index = volume.indexUnchecked(x, y, z);
                        int blockY = volume.blockY(y);
                        double density = outputBuffer.get(index);
                        double newDensity = EnhancedBeardifierHelper.computeDensity(blockX, blockY, blockZ, density, this);
                        if (newDensity != density) {
                            outputBuffer.set(index, (float) newDensity);
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "sampleValue", at = @At("RETURN"), cancellable = true)
    public void yungsapi_calculateDensity(SamplerContext context, int blockX, int blockY, int blockZ, CallbackInfoReturnable<Float> cir) {
        double density = cir.getReturnValue();
        double newDensity = EnhancedBeardifierHelper.computeDensity(blockX, blockY, blockZ, density, this);
        cir.setReturnValue((float) newDensity);
    }

    @Override
    public @Nullable ObjectListIterator<EnhancedBeardifierRigid> yungsapi_getEnhancedPieceIterator() {
        return this.enhancedPieces == null ? null : this.enhancedPieces.iterator();
    }

    @Override
    public void yungsapi_setEnhancedPieces(ObjectList<EnhancedBeardifierRigid> enhancedPieces) {
        this.enhancedPieces = enhancedPieces;
    }

    @Override
    public @Nullable ObjectListIterator<EnhancedJigsawJunction> yungsapi_getEnhancedJunctionIterator() {
        return this.enhancedJunctions == null ? null : this.enhancedJunctions.iterator();
    }

    @Override
    public void yungsapi_setEnhancedJunctions(ObjectList<EnhancedJigsawJunction> enhancedJunctions) {
        this.enhancedJunctions = enhancedJunctions;
    }

    @Override
    public @Nullable NoiseChunk yungsapi_getNoiseChunk() {
        return this.noiseChunk;
    }

    @Override
    public void yungsapi_setNoiseChunk(NoiseChunk noiseChunk) {
        this.noiseChunk = noiseChunk;
    }
}
