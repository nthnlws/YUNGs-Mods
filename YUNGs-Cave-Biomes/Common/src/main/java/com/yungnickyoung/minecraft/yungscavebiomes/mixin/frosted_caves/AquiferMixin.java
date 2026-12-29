package com.yungnickyoung.minecraft.yungscavebiomes.mixin.frosted_caves;

import com.yungnickyoung.minecraft.yungscavebiomes.module.BiomeModule;
import com.yungnickyoung.minecraft.yungscavebiomes.world.AquiferBiomeResolverHolder;
import net.minecraft.core.QuartPos;
import net.minecraft.world.level.biome.NoiseBiomeResolver;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Aquifer;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Aquifer.NoiseBasedAquifer.class)
public abstract class AquiferMixin implements Aquifer, AquiferBiomeResolverHolder {
    @Unique
    private @Nullable NoiseBiomeResolver yungscavebiomes$biomeResolver;

    @Override
    public void yungscavebiomes$setBiomeResolver(@Nullable NoiseBiomeResolver resolver) {
        this.yungscavebiomes$biomeResolver = resolver;
    }

    @Override
    public @Nullable NoiseBiomeResolver yungscavebiomes$getBiomeResolver() {
        return this.yungscavebiomes$biomeResolver;
    }

    /**
     * Changes aquifer lava to water in Frosted Caves biomes.
     */
    @Inject(method = "computeFluid", at = @At("RETURN"), cancellable = true)
    private void yungscavebiomes_noLavaAquifersInFrostedCaves(int x, int y, int z, CallbackInfoReturnable<FluidStatus> cir) {
        NoiseBiomeResolver resolver = this.yungscavebiomes$biomeResolver;
        if (resolver == null && AquiferBiomeResolverHolder.CURRENT_RESOLVER.isBound()) {
            resolver = AquiferBiomeResolverHolder.CURRENT_RESOLVER.get();
        }
        if (resolver == null) {
            return;
        }
        FluidStatus original = cir.getReturnValue();
        if (resolver.getNoiseBiome(QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z)).is(BiomeModule.FROSTED_CAVES)) {
            cir.setReturnValue(new FluidStatus(original.fluidLevel(), Blocks.WATER.defaultBlockState()));
        }
    }
}
