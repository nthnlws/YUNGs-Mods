package com.yungnickyoung.minecraft.yungscavebiomes.mixin.frosted_caves;

import net.minecraft.world.level.levelgen.Aquifer;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Placeholder pending redesign for MC 26.4.1's rewritten {@link Aquifer.NoiseBasedAquifer},
 * which no longer stores a {@code NoiseChunk} reference.
 */
@Mixin(Aquifer.NoiseBasedAquifer.class)
public abstract class AquiferMixin implements Aquifer {
}
