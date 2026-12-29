package com.yungnickyoung.minecraft.yungscavebiomes.module;

import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterFeatureType;
import com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.CactusPatchFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.CeilingReplaceFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.FloorReplaceFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.IceSheetFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.IcicleClusterFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.LargeIceDripstoneFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.LostCavesSurfaceReplaceFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.NoisySphereReplaceFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.PillarRockFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.PricklyPeachCactusPatchFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.ThreeLayerNoisySphereReplaceFeature;
import com.yungnickyoung.minecraft.yungscavebiomes.world.feature.WaterSurfaceIceFragmentFeature;

@AutoRegister(YungsCaveBiomesCommon.MOD_ID)
public class FeatureModule {
    @AutoRegister("large_icicle")
    public static final AutoRegisterFeatureType LARGE_ICICLE = AutoRegisterFeatureType.of(LargeIceDripstoneFeature.CODEC);

    @AutoRegister("icicle_cluster")
    public static final AutoRegisterFeatureType ICICLE_CLUSTER = AutoRegisterFeatureType.of(IcicleClusterFeature.CODEC);

    @AutoRegister("sphere_replace")
    public static final AutoRegisterFeatureType SPHERE_REPLACE = AutoRegisterFeatureType.of(NoisySphereReplaceFeature.CODEC);

    @AutoRegister("cactus_patch")
    public static final AutoRegisterFeatureType CACTUS_PATCH = AutoRegisterFeatureType.of(CactusPatchFeature.CODEC);

    @AutoRegister("prickly_peach_cactus_patch")
    public static final AutoRegisterFeatureType PRICKLY_PEACH_CACTUS_PATCH = AutoRegisterFeatureType.of(PricklyPeachCactusPatchFeature.CODEC);

    @AutoRegister("three_layer_sphere_replace")
    public static final AutoRegisterFeatureType THREE_LAYER_SPHERE_REPLACE = AutoRegisterFeatureType.of(ThreeLayerNoisySphereReplaceFeature.CODEC);

    @AutoRegister("floor_replace")
    public static final AutoRegisterFeatureType FLOOR_REPLACE = AutoRegisterFeatureType.of(FloorReplaceFeature.CODEC);

    @AutoRegister("ceiling_replace")
    public static final AutoRegisterFeatureType CEILING_REPLACE = AutoRegisterFeatureType.of(CeilingReplaceFeature.CODEC);

    @AutoRegister("water_surface_ice_fragment")
    public static final AutoRegisterFeatureType WATER_SURFACE_ICE_FRAGMENT = AutoRegisterFeatureType.of(WaterSurfaceIceFragmentFeature.CODEC);

    @AutoRegister("pillar_rock")
    public static final AutoRegisterFeatureType PILLAR_ROCK = AutoRegisterFeatureType.of(PillarRockFeature.CODEC);

    @AutoRegister("lost_caves_surface_replace")
    public static final AutoRegisterFeatureType LOST_CAVES_SURFACE_REPLACE = AutoRegisterFeatureType.of(LostCavesSurfaceReplaceFeature.CODEC);

    @AutoRegister("ice_sheet_replace")
    public static final AutoRegisterFeatureType ICE_SHEET_REPLACE = AutoRegisterFeatureType.of(IceSheetFeature.CODEC);
}
