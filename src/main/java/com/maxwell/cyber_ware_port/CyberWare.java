package com.maxwell.cyber_ware_port;

import com.maxwell.cyber_ware_port.client.ModClientEvents;

import com.maxwell.cyber_ware_port.common.capability.CyberwareCapabilityProvider;
import com.maxwell.cyber_ware_port.common.network.A_PacketHandler;
import com.maxwell.cyber_ware_port.config.CyberwareConfig;
import com.maxwell.cyber_ware_port.init.*;
import com.mojang.logging.LogUtils;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.slf4j.Logger;

@Mod(CyberWare.MODID)
public class CyberWare {
    public static final String MODID = "cyber_ware_port";
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> GHOST_COMPONENT = ModDataComponents.GHOST_COMPONENT;
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> REMOVAL_COMPONENT = ModDataComponents.REMOVAL_COMPONENT;
    public static final Logger LOGGER = LogUtils.getLogger();

    public CyberWare(IEventBus modEventBus, ModContainer modContainer) {
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ModClientEvents.register(modEventBus);
        }
        registerStep("recipe registration", () -> ModRecipes.register(modEventBus));
        registerStep("data component registration", () -> ModDataComponents.register(modEventBus));
        registerStep("block registration", () -> ModBlocks.register(modEventBus));
        registerStep("item registration", () -> ModItems.register(modEventBus));
        registerStep("block entity registration", () -> ModBlockEntities.register(modEventBus));
        registerStep("menu registration", () -> ModMenuTypes.register(modEventBus));
        registerStep("entity registration", () -> ModEntities.register(modEventBus));
        registerStep("capability attachment registration", () -> CyberwareCapabilityProvider.register(modEventBus));
        registerStep("network registration", () -> A_PacketHandler.register(modEventBus));
        registerStep("config registration", () -> modContainer.registerConfig(ModConfig.Type.LOCAL, CyberwareConfig.COMMON_CONFIG));
    }

    private static void registerStep(String step, Runnable registration) {
        try {
            LOGGER.info("[Cyberware startup] Registering {}", step);
            registration.run();
            LOGGER.info("[Cyberware startup] Registered {}", step);
        } catch (Throwable failure) {
            LOGGER.error("[Cyberware startup] Failed during {}", step, failure);
            if (failure instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (failure instanceof Error error) {
                throw error;
            }
            throw new RuntimeException("Cyberware failed during " + step, failure);
        }
    }
}