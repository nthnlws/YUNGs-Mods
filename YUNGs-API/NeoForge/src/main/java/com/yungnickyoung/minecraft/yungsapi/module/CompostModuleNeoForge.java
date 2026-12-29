package com.yungnickyoung.minecraft.yungsapi.module;

import com.yungnickyoung.minecraft.yungsapi.YungsApiCommon;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import net.minecraft.world.level.ItemLike;

/**
 * Handles items to be added as compostable.
 * In MC 26.4+, compostability is driven by {@code DataComponents.COMPOSTABLE}.
 */
public class CompostModuleNeoForge {
    public static final Object2FloatMap<ItemLike> COMPOSTABLES = new Object2FloatOpenHashMap<>();

    public static void registerCompostables() {
        if (!COMPOSTABLES.isEmpty()) {
            YungsApiCommon.LOGGER.warn("AutoRegisterUtils.addCompostableItem is a no-op in MC 26.4+; use DataComponents.COMPOSTABLE instead.");
        }
    }
}
