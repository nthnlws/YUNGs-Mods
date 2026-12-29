package com.yungnickyoung.minecraft.yungsbridges.module;

import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterPlacementModifierType;
import com.yungnickyoung.minecraft.yungsbridges.YungsBridgesCommon;
import com.yungnickyoung.minecraft.yungsbridges.world.placement.BridgePlacement;
import com.yungnickyoung.minecraft.yungsbridges.world.placement.RngInitializerPlacement;

@AutoRegister(YungsBridgesCommon.MOD_ID)
public class PlacementModifierTypeModule {
    @AutoRegister("rng_initializer")
    public static AutoRegisterPlacementModifierType RNG_INITIALIZER_PLACEMENT = AutoRegisterPlacementModifierType.of(RngInitializerPlacement.CODEC);

    @AutoRegister("bridge")
    public static AutoRegisterPlacementModifierType BRIDGE_PLACEMENT = AutoRegisterPlacementModifierType.of(BridgePlacement.CODEC);
}
