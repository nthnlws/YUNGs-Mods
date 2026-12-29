package com.yungnickyoung.minecraft.yungsextras.world.feature;

import com.yungnickyoung.minecraft.yungsextras.YungsExtrasCommon;
import com.yungnickyoung.minecraft.yungsextras.world.processor.INbtFeatureProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;
import java.util.Optional;

public interface AbstractNbtFeature extends Feature {
    default StructureTemplate createTemplateFromCenter(Identifier id, WorldGenLevel level, RandomSource rand, BlockPos centerPos) {
        return createTemplateFromCenterWithPlacement(id, level, rand, centerPos, new StructurePlaceSettings());
    }

    default StructureTemplate createTemplateFromCenterWithPlacement(
            Identifier id,
            WorldGenLevel level,
            RandomSource randomSource,
            BlockPos centerPos,
            StructurePlaceSettings placement
    ) {
        Optional<StructureTemplate> templateOptional = level.getLevel().getStructureTemplateManager().get(id);
        if (templateOptional.isEmpty()) {
            YungsExtrasCommon.LOGGER.warn("Failed to create invalid feature {}", id);
            return null;
        }
        StructureTemplate template = templateOptional.get();
        BlockPos cornerPos = centerPos.offset(-template.getSize().getX() / 2, 0, -template.getSize().getZ() / 2);
        template.placeInWorld(level, cornerPos, centerPos, placement, randomSource, 2);
        useProcessors().forEach(processor -> processor.processTemplate(template, level, randomSource, cornerPos, centerPos, placement));
        return template;
    }

    default StructureTemplate createTemplateFromCorner(Identifier id, WorldGenLevel level, RandomSource randomSource, BlockPos cornerPos) {
        return createTemplateFromCornerWithPlacement(id, level, randomSource, cornerPos, new StructurePlaceSettings());
    }

    default StructureTemplate createTemplateFromCornerWithPlacement(
            Identifier id,
            WorldGenLevel level,
            RandomSource randomSource,
            BlockPos cornerPos,
            StructurePlaceSettings placement
    ) {
        Optional<StructureTemplate> templateOptional = level.getLevel().getStructureTemplateManager().get(id);
        if (templateOptional.isEmpty()) {
            YungsExtrasCommon.LOGGER.warn("Failed to create invalid feature {}", id);
            return null;
        }
        StructureTemplate template = templateOptional.get();
        BlockPos centerPos = cornerPos.offset(template.getSize().getX() / 2, 0, template.getSize().getZ() / 2);
        template.placeInWorld(level, cornerPos, centerPos, placement, randomSource, 2);
        useProcessors().forEach(processor -> processor.processTemplate(template, level, randomSource, cornerPos, centerPos, placement));
        return template;
    }

    default List<INbtFeatureProcessor> useProcessors() {
        return List.of();
    }
}
