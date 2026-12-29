package com.yungnickyoung.minecraft.yungscavebiomes.client;

import com.yungnickyoung.minecraft.yungscavebiomes.YungsCaveBiomesCommon;
import com.yungnickyoung.minecraft.yungscavebiomes.client.model.IceCubeModel;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.BuffetedOverlay;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.IceCubeRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.IcicleProjectileRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.SandSnapperRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.module.EntityTypeModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrushableBlockRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = YungsCaveBiomesCommon.MOD_ID, dist = Dist.CLIENT)
public class YungsCaveBiomesClientNeoForge {
    public YungsCaveBiomesClientNeoForge(IEventBus eventBus, ModContainer container) {
        YungsCaveBiomesClientCommon.init();
        eventBus.addListener(YungsCaveBiomesClientNeoForge::registerLayerDefinitions);
        eventBus.addListener(YungsCaveBiomesClientNeoForge::registerClientRegistries);
        eventBus.addListener(YungsCaveBiomesClientNeoForge::registerOverlays);
    }

    private static void registerOverlays(RegisterHudLayersEvent event) {
        event.registerAbove(VanillaHudLayers.CAMERA_OVERLAYS, YungsCaveBiomesCommon.id("buffeted"),
                guiGraphics -> BuffetedOverlay.INSTANCE.extract(guiGraphics, Minecraft.getInstance().getDeltaTracker()));
    }

    private static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(IceCubeRenderer.LAYER_LOCATION, IceCubeModel::createBodyLayer);
    }

    private static void registerClientRegistries(RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) {
            registerEntityRenderer(event, EntityTypeModule.ICE_CUBE.get(), IceCubeRenderer::new);
            registerEntityRenderer(event, EntityTypeModule.SAND_SNAPPER.get(), ctx -> new SandSnapperRenderer<>(ctx, EntityTypeModule.SAND_SNAPPER.get()));
            registerEntityRenderer(event, EntityTypeModule.ICICLE.get(), IcicleProjectileRenderer::new);
        } else if (event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) {
            registerBlockEntityRenderer(event, EntityTypeModule.BRUSHABLE.get(), BrushableBlockRenderer::new);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Entity> void registerEntityRenderer(RegisterEvent event, EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        event.register(ClientRegistries.ENTITY_RENDERER,
                BuiltInRegistries.ENTITY_TYPE.getKey(type),
                () -> (EntityRendererProvider) provider);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            RegisterEvent event, BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider) {
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER,
                BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type),
                () -> (BlockEntityRendererProvider) provider);
    }
}
