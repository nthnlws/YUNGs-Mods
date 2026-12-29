package com.yungnickyoung.minecraft.yungsapi.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.aquiferoverride.AquiferOverrideMask;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.aquiferoverride.AquiferOverrideMaskSupplier;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.aquiferoverride.SolidifyAquiferOverride;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseColumn;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Supplier;

@Mixin(NoiseChunk.class)
public abstract class NoiseChunkMixin implements AquiferOverrideMaskSupplier {
    @Shadow
    @Final
    private DensityVolume volume;

    @Unique
    private final ThreadLocal<AquiferOverrideMask> aquiferOverrideMask = new ThreadLocal<>();

    @Inject(method = "<init>", at = @At("RETURN"))
    private void yungsapi_attachNoiseChunkToBeardifier(
            RandomState randomState,
            DensityVolume volume,
            ContextMap samplerFields,
            DensityFunction finalDensity,
            Aquifer.Config aquifer,
            Aquifer.FluidPicker globalFluidPicker,
            CallbackInfo ci) {
        Beardifier beardifier = samplerFields.get(Beardifier.CONTEXT_KEY);
        if (beardifier instanceof EnhancedBeardifierData enhancedBeardifierData) {
            enhancedBeardifierData.yungsapi_setNoiseChunk((NoiseChunk) (Object) this);
        }
    }

    /**
     * Modify water/lava from aquifers in positions that are also carved by EnhancedTerrainAdaptations.
     * Note that this only ends up being applied if the EnhancedTerrainAdaptation has the "aquifer_override" property set.
     */
    @WrapOperation(
            method = "prepareColumn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/Aquifer;computeSubstance(IIID)Lnet/minecraft/world/level/block/state/BlockState;"
            )
    )
    private BlockState yungsapi_dontFillMarkedPositions(Aquifer instance, int blockX, int blockY, int blockZ, double density, Operation<BlockState> original) {
        BlockState retVal = original.call(instance, blockX, blockY, blockZ, density);
        if (retVal != null && (retVal.is(Blocks.WATER) || retVal.is(Blocks.LAVA))) {
            int height = this.volume.sizeY();
            int minY = this.volume.minBlockY();

            AquiferOverrideMask mask = this.getOrCreateAquiferOverrideMask(() -> new AquiferOverrideMask(height, minY));

            // Special handling for SolidifyAquiferOverride
            if (mask.getAquiferOverride() instanceof SolidifyAquiferOverride solidifyAquiferOverride) {
                solidifyAquiferOverride.setSolidBlockState(NoiseColumn.SOLID);
            }

            return mask.getBlockStateForPos(blockX, blockY, blockZ, retVal);
        }
        return retVal;
    }

    @Unique
    @Override
    public AquiferOverrideMask getOrCreateAquiferOverrideMask(Supplier<AquiferOverrideMask> aquiferOverrideMaskSupplier) {
        if (this.aquiferOverrideMask.get() == null) {
            this.aquiferOverrideMask.set(aquiferOverrideMaskSupplier.get());
        }
        return this.aquiferOverrideMask.get();
    }
}
