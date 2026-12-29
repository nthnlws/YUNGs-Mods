package com.yungnickyoung.minecraft.yungscavebiomes.module;

import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterPotion;
import com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

import static com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon.id;

@AutoRegister(YungsCaveBiomesCommon.MOD_ID)
public class PotionModule {
    @AutoRegister("frost")
    public static final AutoRegisterPotion FROST_POTION = AutoRegisterPotion
            .of(() -> new Potion(id("frost").toLanguageKey(), new MobEffectInstance(MobEffectModule.FROZEN_EFFECT.getHolder(), 0, 0, false, true, false)));

    @AutoRegister("strong_frost")
    public static final AutoRegisterPotion STRONG_FROST_POTION = AutoRegisterPotion
            .of(() -> new Potion(id("strong_frost").toLanguageKey(), new MobEffectInstance(MobEffectModule.FROZEN_EFFECT.getHolder(), 0, 1, false, true, false)));

    // Brewing recipes are now data-driven under data/yungscavebiomes/recipe/brewing/.
}
