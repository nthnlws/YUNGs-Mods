package com.yungnickyoung.minecraft.betterendisland.mixin;

import com.yungnickyoung.minecraft.betterendisland.BetterEndIslandCommon;
import com.yungnickyoung.minecraft.betterendisland.world.feature.BetterEndGatewayFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.EndGatewayFeature;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(EndGatewayFeature.class)
public abstract class EndGatewayFeatureMixin {
    @Shadow @Final private Optional<BlockPos> exit;
    @Shadow @Final private boolean exact;

    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void betterendisland_placeEndGateway(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin, CallbackInfoReturnable<Boolean> cir) {
        if (BetterEndIslandCommon.CONFIG.useVanillaEndGateways) return;
        cir.setReturnValue(BetterEndGatewayFeature.place(level, random, origin, this.exit, this.exact));
    }
}
