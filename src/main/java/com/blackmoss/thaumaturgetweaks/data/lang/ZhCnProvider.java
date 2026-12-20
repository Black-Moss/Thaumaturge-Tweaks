package com.blackmoss.thaumaturgetweaks.data.lang;

import com.blackmoss.thaumaturgetweaks.ThaumaturgeTweaks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ZhCnProvider extends LanguageProvider {
    public ZhCnProvider(PackOutput output) {
        super(output, ThaumaturgeTweaks.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        configuration();

        add("tooltip.thaumaturgetweaks.containerscan", "对容器方块使用可一并扫描其中的所有物品");

        add("category.thaumaturge.infernal_furnace.chance", "概率：%s%%");

        add("item_group.thaumaturgetweaks.aspect_items", "Thaumaturge | 要素物品");
        add("item_group.thaumaturgetweaks.wands", "Thaumaturge | 法杖");
    }

    private void configuration() {
        add("thaumaturgetweaks.configuration.inventory_scan_depth", "物品栏扫描深度");
    }
}
