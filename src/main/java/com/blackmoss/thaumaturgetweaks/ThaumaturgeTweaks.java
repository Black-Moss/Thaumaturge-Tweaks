package com.blackmoss.thaumaturgetweaks;

import com.blackmoss.thaumaturgetweaks.compat.curios.GogglesCurioHandler;
import com.blackmoss.thaumaturgetweaks.compat.trinkets.ThaumaturgeTrinketsCompat;
import com.blackmoss.thaumaturgetweaks.compat.trinkets.TrinketState;
import com.blackmoss.thaumaturgetweaks.config.ThaumaturgeTweaksServerConfig;
import com.blackmoss.thaumaturgetweaks.data.lang.EnUsProvider;
import com.blackmoss.thaumaturgetweaks.data.lang.ZhCnProvider;
import com.blackmoss.thaumaturgetweaks.registry.TTCreativeModeTabs;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = ThaumaturgeTweaks.MODID)
@Mod(ThaumaturgeTweaks.MODID)
public class ThaumaturgeTweaks {
    public static final String MODID = "thaumaturgetweaks";

    public ThaumaturgeTweaks(IEventBus modEventBus, ModContainer modContainer) {
        if (ModList.get().isLoaded("curios")) {
            GogglesCurioHandler.register(modEventBus);
        }
        if (TrinketState.isLoaded()) {
            ThaumaturgeTrinketsCompat.register(modEventBus);
        }

        TTCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.SERVER, ThaumaturgeTweaksServerConfig.SPEC);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        event.createProvider(EnUsProvider::new);
        event.createProvider(ZhCnProvider::new);
    }
}
