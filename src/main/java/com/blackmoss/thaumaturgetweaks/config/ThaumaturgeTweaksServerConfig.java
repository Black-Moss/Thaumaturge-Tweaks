package com.blackmoss.thaumaturgetweaks.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ThaumaturgeTweaksServerConfig {
    public static final ModConfigSpec.IntValue INVENTORY_SCAN_DEPTH;

    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    static {
        INVENTORY_SCAN_DEPTH = BUILDER
                .defineInRange("inventory_scan_depth", 6, 0, 127);

        SPEC = BUILDER.build();
    }
}
