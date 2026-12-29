package com.yungnickyoung.minecraft.yungscavebiomes.module;

import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegister;
import com.yungnickyoung.minecraft.yungsapi.api.autoregister.AutoRegisterItem;
import com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon;
import com.yungnickyoung.minecraft.yungscavebiomes.item.PricklyPeachItem;
import com.yungnickyoung.minecraft.yungscavebiomes.services.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import static com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon.id;

@AutoRegister(YungsCaveBiomesCommon.MOD_ID)
public class ItemModule {
    @AutoRegister("ice_cube_spawn_egg")
    public static final AutoRegisterItem ICE_CUBE_SPAWN_EGG = AutoRegisterItem.of(Services.PLATFORM.getIceCubeSpawnEggItem());

    @AutoRegister("sand_snapper_spawn_egg")
    public static final AutoRegisterItem SAND_SNAPPER_SPAWN_EGG = AutoRegisterItem.of(Services.PLATFORM.getSandSnapperSpawnEggItem());

    @AutoRegister("prickly_peach")
    public static final AutoRegisterItem PRICKLY_PEACH_ITEM = AutoRegisterItem.of(() -> new PricklyPeachItem(
                new Item.Properties()
                        .food(new FoodProperties.Builder()
                                .nutrition(4)
                                .saturationModifier(0.3F)
                                .build())
                        .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
                        .setId(ResourceKey.create(Registries.ITEM, id("prickly_peach")))));

    @AutoRegister("ancient_armor_trim_smithing_template")
    public static final AutoRegisterItem ANCIENT_ARMOR_TRIM_SMITHING_TEMPLATE = AutoRegisterItem.of(() ->
            SmithingTemplateItem.createArmorTrimTemplate(new Item.Properties().rarity(Rarity.RARE).setId(ResourceKey.create(Registries.ITEM, id("ancient_armor_trim_smithing_template"))))
    );

    @AutoRegister("hourglass_pottery_sherd")
    public static final AutoRegisterItem HOURGLASS_POTTERY_SHERD = AutoRegisterItem.of(() -> new Item(new Item.Properties()
            .rarity(Rarity.UNCOMMON)
            .potPattern(DecoratedPotPatternsModule.HOURGLASS)
            .setId(ResourceKey.create(Registries.ITEM, id("hourglass_pottery_sherd")))));

    @AutoRegister("clock_pottery_sherd")
    public static final AutoRegisterItem CLOCK_POTTERY_SHERD = AutoRegisterItem.of(() -> new Item(new Item.Properties()
            .rarity(Rarity.UNCOMMON)
            .potPattern(DecoratedPotPatternsModule.CLOCK)
            .setId(ResourceKey.create(Registries.ITEM, id("clock_pottery_sherd")))));

    // Compostables are now attached directly via Item.Properties#compostable (MC 26.4+).
}
