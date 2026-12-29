package com.yungnickyoung.minecraft.yungsbridges.world.feature;

import com.yungnickyoung.minecraft.yungsbridges.YungsBridgesCommon;
import com.yungnickyoung.minecraft.yungsbridges.world.processor.ITemplateFeatureProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;
import java.util.Optional;

/**
 * Convenience interface for easily generating features from structure NBT.
 * Includes functionality for applying additional processing after initial generation,
 * similar to Jigsaw structures.
 */
public interface AbstractTemplateFeature extends Feature {
    /**
     * Generates the template feature with default placement settings and applies processors.
     */
    default StructureTemplate createTemplate(Identifier id, WorldGenLevel level, RandomSource randomSource, BlockPos pos) {
        return createTemplateWithPlacement(id, level, randomSource, pos, new StructurePlaceSettings());
    }

    /**
     * Generates the template feature and applies processors.
     */
    default StructureTemplate createTemplateWithPlacement(
        Identifier id,
        WorldGenLevel level,
        RandomSource randomSource,
        BlockPos cornerPos,
        StructurePlaceSettings placement
    ) {
        Optional<StructureTemplate> templateOptional = level.getLevel().getStructureTemplateManager().get(id);

        if (templateOptional.isEmpty()) {
            YungsBridgesCommon.LOGGER.warn("Failed to create invalid feature {}", id);
            return null;
        }

        StructureTemplate template = templateOptional.get();

        // Create & place template
        BlockPos centerPos = cornerPos.offset(template.getSize().getX() / 2, 0, template.getSize().getZ() / 2);
        template.placeInWorld(level, cornerPos, centerPos, placement, randomSource, 2);

        // Additional optional processing
        useProcessors().forEach(processor -> processor.processTemplate(template, level, randomSource, cornerPos, centerPos, placement));

        return template;
    }

    /**
     * Attaches specified TemplateFeatureProcessors to this feature.
     */
    default List<ITemplateFeatureProcessor> useProcessors() {
        return List.of();
    }
}
