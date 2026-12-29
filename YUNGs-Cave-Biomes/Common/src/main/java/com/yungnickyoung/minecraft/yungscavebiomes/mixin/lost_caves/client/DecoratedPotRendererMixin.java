package com.yungnickyoung.minecraft.yungscavebiomes.mixin.lost_caves.client;

import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Unused in MC 26.4.1: {@link DecoratedPotRenderer} now resolves side sprites directly from
 * {@code DataComponents.PROVIDES_POTTERY_PATTERN} via {@code Sheets.DECORATED_POT_MAPPER.apply(id)}.
 */
@Mixin(DecoratedPotRenderer.class)
public abstract class DecoratedPotRendererMixin {
}
