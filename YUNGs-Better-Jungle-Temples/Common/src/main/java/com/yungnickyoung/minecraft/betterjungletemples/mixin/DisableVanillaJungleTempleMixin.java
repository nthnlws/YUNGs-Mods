package com.yungnickyoung.minecraft.betterjungletemples.mixin;

import com.yungnickyoung.minecraft.betterjungletemples.BetterJungleTemplesCommon;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StructureSet.class)
public class DisableVanillaJungleTempleMixin {
    /**
     * Prevents vanilla jungle temples from generating.
     */
    @Inject(method = "tryGenerateStructure", at = @At(value = "HEAD"), cancellable = true)
    private static void betterjungletemples_disableVanillaJungleTemples(
            Holder<Structure> structure,
            ChunkGenerator generator,
            HolderGetter.Provider registryAccess,
            RandomState randomState,
            StructureTemplateManager structureTemplateManager,
            long seed,
            ChunkPos chunkPos,
            LevelHeightAccessor heightAccessor,
            ResourceKey<Level> dimension,
            Climate.Sampler climateSampler,
            CallbackInfoReturnable<StructureStart> cir
    ) {
        if (BetterJungleTemplesCommon.CONFIG.general.disableVanillaJungleTemples && structure.value().type() == StructureType.JUNGLE_TEMPLE) {
            cir.setReturnValue(null);
        }
    }
}
