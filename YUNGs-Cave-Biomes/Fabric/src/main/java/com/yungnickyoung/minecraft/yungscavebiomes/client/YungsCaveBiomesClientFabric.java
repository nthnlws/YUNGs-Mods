package com.yungnickyoung.minecraft.yungscavebiomes.client;

import com.yungnickyoung.minecraft.yungscavebiomes.client.model.IceCubeModel;
import com.yungnickyoung.minecraft.yungscavebiomes.client.particle.FallingAncientDustParticle;
import com.yungnickyoung.minecraft.yungscavebiomes.client.particle.IceShatterParticle;
import com.yungnickyoung.minecraft.yungscavebiomes.client.particle.LostCavesAmbientParticle;
import com.yungnickyoung.minecraft.yungscavebiomes.client.particle.SandstormParticle;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.IceCubeRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.IcicleProjectileRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.client.render.SandSnapperRenderer;
import com.yungnickyoung.minecraft.yungscavebiomes.module.EntityTypeModule;
import com.yungnickyoung.minecraft.yungscavebiomes.module.NetworkModuleFabric;
import com.yungnickyoung.minecraft.yungscavebiomes.module.ParticleTypeModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrushableBlockRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class YungsCaveBiomesClientFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        YungsCaveBiomesClientCommon.init(); // Run loader-independent client-side logic
        NetworkModuleFabric.registerS2CHandlers();

        // Block Entity rendering
        registerBlockEntityRenderer(EntityTypeModule.BRUSHABLE.get(), BrushableBlockRenderer::new);

        // Entity rendering
        registerEntityRenderer(EntityTypeModule.ICICLE.get(), IcicleProjectileRenderer::new);
        ModelLayerRegistry.registerModelLayer(IceCubeRenderer.LAYER_LOCATION, IceCubeModel::createBodyLayer);
        registerEntityRenderer(EntityTypeModule.ICE_CUBE.get(), IceCubeRenderer::new);
        registerEntityRenderer(EntityTypeModule.SAND_SNAPPER.get(), ctx -> new SandSnapperRenderer<>(ctx, EntityTypeModule.SAND_SNAPPER.get()));

        // Particle rendering
        ParticleProviderRegistry.getInstance().register(ParticleTypeModule.ANCIENT_DUST.get(), FallingAncientDustParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ParticleTypeModule.SANDSTORM.get(), SandstormParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ParticleTypeModule.LOST_CAVES_AMBIENT.get(), LostCavesAmbientParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ParticleTypeModule.ICE_SHATTER.get(), IceShatterParticle.Provider::new);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Entity> void registerEntityRenderer(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER,
                BuiltInRegistries.ENTITY_TYPE.getKey(type),
                (EntityRendererProvider) provider);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
                BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type),
                (BlockEntityRendererProvider) provider);
    }
}
