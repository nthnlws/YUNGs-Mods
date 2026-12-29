package com.yungnickyoung.minecraft.yungsapi.module;

import com.yungnickyoung.minecraft.yungsapi.YungsApiNeoForge;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterPlacementModifierType;
import com.yungnickyoung.minecraft.yungsapi.autoregister.AutoRegistrationManager;
import net.minecraft.core.registries.Registries;

/**
 * Registration of placement modifier types.
 */
public class PlacementModifierTypeModuleNeoForge {
    public static void processEntries() {
        YungsApiNeoForge.loadingContextEventBus.addListener(YungsApiNeoForge.buildAutoRegistrar(Registries.PLACEMENT_MODIFIER_TYPE, AutoRegistrationManager.PLACEMENT_MODIFIER_TYPES, data -> ((AutoRegisterPlacementModifierType) data.object()).codec()));
    }
}