package com.yungnickyoung.minecraft.travelerstitles.mixin;

import com.yungnickyoung.minecraft.travelerstitles.TravelersTitlesCommon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class RenderGuiTickMixinFabric {
    @Shadow @Final private Minecraft minecraft;

    @Inject(method = "extractRenderState", at = @At(value = "HEAD"))
    private void travelerstitles_onClientTick(GuiGraphicsExtractor guiGraphics, CallbackInfo ci) {
        TravelersTitlesCommon.titleManager.renderTitles(guiGraphics, this.minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false));
    }
}
