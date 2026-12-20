package com.blackmoss.thaumaturgetweaks.data.lang;

import com.blackmoss.thaumaturgetweaks.ThaumaturgeTweaks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class EnUsProvider extends LanguageProvider {
    public EnUsProvider(PackOutput output) {
        super(output, ThaumaturgeTweaks.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        configuration();
        add("trinkets.slot.chest.charm", "Charm");

        add("category.thaumaturgetweaks.infernal_furnace.chance", "Chance: %s%%");

        add("item_group.thaumaturgetweaks.aspect_items", "Thaumaturge | Aspect Items");
        add("item_group.thaumaturgetweaks.wands", "Thaumaturge | Wands");
    }


    private void configuration() {
        add("thaumaturgetweaks.configuration.inventory_scan_depth", "物品栏扫描深度");
    }
}
