package com.maxwell.cyber_ware_port.client;

import com.maxwell.cyber_ware_port.CyberWare;
import com.maxwell.cyber_ware_port.datagen.IsScavengedProperty;
import com.maxwell.cyber_ware_port.client.screen.BlueprintChestScreen;
import com.maxwell.cyber_ware_port.client.screen.ComponentBoxScreen;
import com.maxwell.cyber_ware_port.client.screen.CyberwareWorkbenchScreen;
import com.maxwell.cyber_ware_port.client.screen.ScannerScreen;
import com.maxwell.cyber_ware_port.client.screen.robosurgeon.RobosurgeonScreen;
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
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Registry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = CyberWare.MODID, value = Dist.CLIENT)
public class ModClientEvents {
    static {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.SURGERY_CHAMBER.getId(), SurgeryChamberRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.CYBERWARE_WORKBENCH.getId(), CyberwareWorkbenchRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.SCANNER.getId(), ScannerBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.RADIO_TOWER_CORE.getId(), RadioTowerRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.CYBER_SKULL.getId(), CyberSkullRenderer::new);

        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CYBER_ZOMBIE.getId(), CyberZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.PLAYER_INTERNAL_PARTS.getId(), PlayerTempRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CYBER_SKELETON.getId(), CyberSkeletonRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CYBER_WITHER_SKELETON.getId(), CyberWitherSkeletonRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CYBER_CREEPER.getId(), CyberCreeperRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CYBER_WITHER.getId(), CyberWitherBossRenderer::new);

        Registry.register(BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.ROBO_SURGEON_MENU.getId(), RobosurgeonScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.CYBERWARE_WORKBENCH_MENU.getId(), CyberwareWorkbenchScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.SCANNER_MENU.getId(), ScannerScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.COMPONENT_BOX_MENU.getId(), ComponentBoxScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.BLUEPRINT_CHEST_MENU.getId(), BlueprintChestScreen::new);

        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                Identifier.fromNamespaceAndPath(CyberWare.MODID, "cyber_skull"),
                CyberSkullItemRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE,
                Identifier.fromNamespaceAndPath(CyberWare.MODID, "is_scavenged"),
                IsScavengedProperty.CODEC);
    }

    public static final ModelLayerLocation CYBER_SKULL_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(CyberWare.MODID, "cyber_wither_skeleton_skull"), "main");
    private static final Identifier CYBER_WITHER_SKELETON_TEXTURE = Identifier.fromNamespaceAndPath(CyberWare.MODID, "textures/entity/cyber_wither_skeleton.png");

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