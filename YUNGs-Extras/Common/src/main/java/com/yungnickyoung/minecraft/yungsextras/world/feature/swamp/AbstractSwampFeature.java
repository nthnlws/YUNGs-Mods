package com.yungnickyoung.minecraft.yungsextras.world.feature.swamp;

import com.google.common.collect.Lists;
import com.yungnickyoung.minecraft.yungsextras.module.FeatureProcessorModule;
import com.yungnickyoung.minecraft.yungsextras.world.feature.AbstractNbtFeature;
import com.yungnickyoung.minecraft.yungsextras.world.processor.INbtFeatureProcessor;

import java.util.List;

public interface AbstractSwampFeature extends AbstractNbtFeature {
    @Override
    default List<INbtFeatureProcessor> useProcessors() {
        return Lists.newArrayList(FeatureProcessorModule.SWAMP_FEATURE_PROCESSOR);
    }
}
