package awa.Aether_254.damage_indicator;

import awa.Aether_254.damage_indicator.client.DamageIndicatorClient;
import awa.Aether_254.damage_indicator.client.DamageIndicatorConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(DamageIndicator.MOD_ID)
public final class DamageIndicator {
    public static final String MOD_ID = "damage_indicator";

    public DamageIndicator(ModContainer container) {
        DamageIndicatorConfig.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            DamageIndicatorConfigScreen.register(container);
            DamageIndicatorClient.register();
        }
    }
}
