package com.blackmoss.thaumaturgetweaks;

import com.blackmoss.thaumaturgetweaks.compat.curios.GogglesCurioHandler;
import com.blackmoss.thaumaturgetweaks.config.ThaumaturgeTweaksServerConfig;
import com.blackmoss.thaumaturgetweaks.containerscan.ContainerScanPayloads;
import com.blackmoss.thaumaturgetweaks.containerscan.ServerboundScanContainerPayload;
import com.blackmoss.thaumaturgetweaks.data.lang.EnUsProvider;
import com.blackmoss.thaumaturgetweaks.data.lang.ZhCnProvider;
import com.blackmoss.thaumaturgetweaks.registry.TTCreativeModeTabs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = ThaumaturgeTweaks.MODID)
@Mod(ThaumaturgeTweaks.MODID)
public class ThaumaturgeTweaks {
    public static final String MODID = "thaumaturgetweaks";

    public ThaumaturgeTweaks(IEventBus modEventBus, ModContainer modContainer) {
        if (ModList.get().isLoaded("curios")) {
            GogglesCurioHandler.register(modEventBus);
        }
        TTCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.SERVER, ThaumaturgeTweaksServerConfig.SPEC);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    @SubscribeEvent
    public static void registerPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                ServerboundScanContainerPayload.TYPE,
                ServerboundScanContainerPayload.STREAM_CODEC,
                ContainerScanPayloads::handleScanContainer);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        event.createProvider(EnUsProvider::new);
        event.createProvider(ZhCnProvider::new);
    }
}
