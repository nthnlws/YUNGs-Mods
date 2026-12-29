package com.yungnickyoung.minecraft.yungsbridges.module;

import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterFeatureType;
import com.yungnickyoung.minecraft.yungsbridges.YungsBridgesCommon;
import com.yungnickyoung.minecraft.yungsbridges.world.feature.BridgeFeature;
import com.yungnickyoung.minecraft.yungsbridges.world.feature.MultipleAttemptSingleRandomFeature;

@AutoRegister(YungsBridgesCommon.MOD_ID)
public class FeatureModule {
    @AutoRegister("bridge")
    public static AutoRegisterFeatureType BRIDGE = AutoRegisterFeatureType.of(BridgeFeature.CODEC);

    @AutoRegister("multiple_attempt_single_random")
    public static AutoRegisterFeatureType MULTIPLE_ATTEMPT_SINGLE_RANDOM = AutoRegisterFeatureType.of(MultipleAttemptSingleRandomFeature.CODEC);
}
