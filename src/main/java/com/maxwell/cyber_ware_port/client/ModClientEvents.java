package com.maxwell.cyber_ware_port.client;

import com.maxwell.cyber_ware_port.CyberWare;
import com.maxwell.cyber_ware_port.datagen.IsScavengedProperty;
import com.maxwell.cyber_ware_port.client.screen.BlueprintChestScreen;
import com.maxwell.cyber_ware_port.client.screen.ComponentBoxScreen;
import com.maxwell.cyber_ware_port.client.screen.CyberwareWorkbenchScreen;
import com.maxwell.cyber_ware_port.client.screen.ScannerScreen;
import com.maxwell.cyber_ware_port.client.screen.robosurgeon.RobosurgeonScreen;
import com.maxwell.cyber_ware_port.common.container.RobosurgeonMenu;
import com.maxwell.cyber_ware_port.common.container.CyberwareWorkbenchMenu;
import com.maxwell.cyber_ware_port.common.container.ScannerMenu;
import com.maxwell.cyber_ware_port.common.container.ComponentBoxMenu;
import com.maxwell.cyber_ware_port.common.container.BlueprintChestMenu;
import com.maxwell.cyber_ware_port.client.upgrades.CyberLimbModel;
import com.maxwell.cyber_ware_port.client.upgrades.CyberwarePlayerLayer;
import com.maxwell.cyber_ware_port.common.block.cwb.CyberWareWorkBenchModel;
import com.maxwell.cyber_ware_port.common.block.cwb.CyberwareWorkbenchRenderer;
import com.maxwell.cyber_ware_port.common.block.cyberskull.CyberSkullItemRenderer;
import com.maxwell.cyber_ware_port.common.block.cyberskull.CyberSkullRenderer;
import com.maxwell.cyber_ware_port.common.block.radio.tower.RadioTowerModel;
import com.maxwell.cyber_ware_port.common.block.radio.tower.RadioTowerRenderer;
import com.maxwell.cyber_ware_port.common.block.scanner.ScannerBlockModel;
import com.maxwell.cyber_ware_port.common.block.scanner.ScannerBlockRenderer;
import com.maxwell.cyber_ware_port.common.block.surgerychamber.SurgeryChamberModel;
import com.maxwell.cyber_ware_port.common.block.surgerychamber.SurgeryChamberRenderer;
import com.maxwell.cyber_ware_port.common.entity.misc.PlayerTempModel;
import com.maxwell.cyber_ware_port.common.entity.misc.PlayerTempRenderer;
import com.maxwell.cyber_ware_port.common.entity.monster.cybercreeper.CyberCreeperModel;
import com.maxwell.cyber_ware_port.common.entity.monster.cybercreeper.CyberCreeperRenderer;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberskeleton.CyberSkeletonModel;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberskeleton.CyberSkeletonRenderer;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberwither.CyberWitherBossRenderer;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberwither.CyberWitherModel;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberwitherskeleton.CyberWitherSkeletonModel;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberwitherskeleton.CyberWitherSkeletonRenderer;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberzombie.CyberZombieModel;
import com.maxwell.cyber_ware_port.common.entity.monster.cyberzombie.CyberZombieRenderer;
import com.maxwell.cyber_ware_port.common.item.CyberSkullType;
import com.maxwell.cyber_ware_port.init.ModBlockEntities;
import com.maxwell.cyber_ware_port.init.ModEntities;
import com.maxwell.cyber_ware_port.init.ModMenuTypes;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import com.mojang.serialization.MapCodec;

@EventBusSubscriber(modid = CyberWare.MODID, value = net.neoforged.api.distmarker.Dist.CLIENT)
public class ModClientEvents {
    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(CyberWare.MODID);
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(CyberWare.MODID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(CyberWare.MODID);
    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS =
            DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, CyberWare.MODID);
    private static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_PROPERTIES =
            DeferredRegister.create(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, CyberWare.MODID);

    static {
        SPECIAL_MODEL_RENDERERS.register("cyber_skull", () -> CyberSkullItemRenderer.Unbaked.MAP_CODEC);
        CONDITIONAL_ITEM_PROPERTIES.register("is_scavenged", () -> IsScavengedProperty.CODEC);
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.SURGERY_CHAMBER, SurgeryChamberRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.CYBERWARE_WORKBENCH, CyberwareWorkbenchRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.SCANNER, ScannerBlockRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.RADIO_TOWER_CORE, RadioTowerRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntities.CYBER_SKULL, CyberSkullRenderer::new);
        BLOCK_ENTITY_RENDERERS.register(modEventBus);

        ENTITY_RENDERERS.registerRenderer(ModEntities.CYBER_ZOMBIE, CyberZombieRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.PLAYER_INTERNAL_PARTS, PlayerTempRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.CYBER_SKELETON, CyberSkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.CYBER_WITHER_SKELETON, CyberWitherSkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.CYBER_CREEPER, CyberCreeperRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.CYBER_WITHER, CyberWitherBossRenderer::new);
        ENTITY_RENDERERS.register(modEventBus);

        MENU_SCREENS.registerScreen(ModMenuTypes.ROBO_SURGEON_MENU, RobosurgeonScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.CYBERWARE_WORKBENCH_MENU, CyberwareWorkbenchScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.SCANNER_MENU, ScannerScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.COMPONENT_BOX_MENU, ComponentBoxScreen::new);
        MENU_SCREENS.registerScreen(ModMenuTypes.BLUEPRINT_CHEST_MENU, BlueprintChestScreen::new);
        MENU_SCREENS.register(modEventBus);
        SPECIAL_MODEL_RENDERERS.register(modEventBus);
        CONDITIONAL_ITEM_PROPERTIES.register(modEventBus);
    }

    public static final ModelLayerLocation CYBER_SKULL_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(CyberWare.MODID, "cyber_wither_skeleton_skull"), "main");
    private static final Identifier CYBER_WITHER_SKELETON_TEXTURE =
            Identifier.fromNamespaceAndPath(CyberWare.MODID, "textures/entity/cyber_wither_skeleton.png");

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SurgeryChamberModel.LAYER_LOCATION, SurgeryChamberModel::createBodyLayer);
        event.registerLayerDefinition(CyberWareWorkBenchModel.LAYER_LOCATION, CyberWareWorkBenchModel::createBodyLayer);
        event.registerLayerDefinition(ScannerBlockModel.LAYER_LOCATION, ScannerBlockModel::createBodyLayer);
        event.registerLayerDefinition(RadioTowerModel.LAYER_LOCATION, RadioTowerModel::createBodyLayer);
        event.registerLayerDefinition(CyberWitherSkeletonModel.LAYER_LOCATION, CyberWitherSkeletonModel::createBodyLayer);
        event.registerLayerDefinition(CyberSkeletonModel.LAYER_LOCATION, CyberSkeletonModel::createBodyLayer);
        event.registerLayerDefinition(CyberZombieRenderer.CYBER_ZOMBIE_LAYER, CyberZombieModel::createBodyLayer);
        event.registerLayerDefinition(CyberCreeperModel.LAYER_LOCATION, CyberCreeperModel::createBodyLayer);
        event.registerLayerDefinition(CyberWitherModel.LAYER_LOCATION, CyberWitherModel::createBodyLayer);
        event.registerLayerDefinition(CYBER_SKULL_LAYER, SkullModel::createMobHeadLayer);
        event.registerLayerDefinition(CyberLimbModel.LAYER_LOCATION, CyberLimbModel::createBodyLayer);
        event.registerLayerDefinition(PlayerTempModel.LAYER_LOCATION, PlayerTempModel::createBodyLayer);
        event.registerLayerDefinition(CyberCreeperModel.ARMOR_LOCATION, CyberCreeperModel::createArmorLayer);
        event.registerLayerDefinition(CyberWitherModel.ARMOR_LOCATION, CyberWitherModel::createArmorLayer);
    }

    @SubscribeEvent
    public static void onCreateSkullModels(EntityRenderersEvent.CreateSkullModels event) {
        event.registerSkullModel(
                CyberSkullType.CYBER_WITHER_SKELETON,
                CYBER_SKULL_LAYER,
                SkullModel::new,
                CYBER_WITHER_SKELETON_TEXTURE
        );
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        for (net.minecraft.world.entity.player.PlayerModelType skinModel : event.getSkins()) {
            var renderer = event.getPlayerRenderer(skinModel);
            if (renderer != null) {
                renderer.addLayer(new CyberwarePlayerLayer(renderer));
            }
        }
    }
}
