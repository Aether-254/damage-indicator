package awa.Aether_254.damage_indicator.client;

import awa.Aether_254.damage_indicator.DamageIndicatorConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class DamageIndicatorConfigScreen {
    private DamageIndicatorConfigScreen() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> create(parent));
    }

    private static Screen create(Screen parent) {
        DamageIndicatorConfig.Data config = DamageIndicatorConfig.get();
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal("Damage Indicator"));
        ConfigCategory category = builder.getOrCreateCategory(Component.literal("Indicator"));
        ConfigEntryBuilder entries = builder.entryBuilder();
        category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
            .setDefaultValue(true).setSaveConsumer(value -> config.enabled = value).build());
        category.addEntry(entries.startIntField(Component.literal("Duration ticks"), config.durationTicks)
            .setDefaultValue(40).setMin(5).setMax(200)
            .setSaveConsumer(value -> config.durationTicks = value).build());
        category.addEntry(entries.startIntField(Component.literal("Distance from crosshair"),
                config.distanceFromCenter).setDefaultValue(42).setMin(12).setMax(200)
            .setSaveConsumer(value -> config.distanceFromCenter = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Text shadow"), config.shadow)
            .setDefaultValue(true).setSaveConsumer(value -> config.shadow = value).build());
        builder.setSavingRunnable(DamageIndicatorConfig::save);
        return builder.build();
    }
}
