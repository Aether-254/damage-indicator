package awa.Aether_254.damage_indicator.client;

import awa.Aether_254.damage_indicator.DamageIndicatorConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class DamageIndicatorClient {
    private static int remainingTicks;
    private static float relativeAngle;
    private static boolean hasDirection;

    private DamageIndicatorClient() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(DamageIndicatorClient::tick);
        NeoForge.EVENT_BUS.addListener(DamageIndicatorClient::render);
    }

    public static void show(DamageSource source) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!DamageIndicatorConfig.get().enabled || minecraft.player == null)
            return;
        Vec3 sourcePosition = source.getSourcePosition();
        hasDirection = sourcePosition != null;
        if (hasDirection) {
            double worldAngle = Math.toDegrees(Math.atan2(
                sourcePosition.x - minecraft.player.getX(),
                sourcePosition.z - minecraft.player.getZ()));
            relativeAngle = Mth.wrapDegrees((float) worldAngle - minecraft.player.getYRot());
        }
        remainingTicks = DamageIndicatorConfig.get().durationTicks;
    }

    private static void tick(ClientTickEvent.Post event) {
        if (remainingTicks > 0 && !Minecraft.getInstance().isPaused())
            remainingTicks--;
    }

    private static void render(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        DamageIndicatorConfig.Data config = DamageIndicatorConfig.get();
        if (!config.enabled || remainingTicks <= 0 || minecraft.options.hideGui)
            return;
        String marker = hasDirection ? marker(relativeAngle) : "!";
        double radians = Math.toRadians(relativeAngle);
        int centerX = event.getGuiGraphics().guiWidth() / 2;
        int centerY = event.getGuiGraphics().guiHeight() / 2;
        int x = centerX + (hasDirection ? (int) Math.round(Math.sin(radians) * config.distanceFromCenter) : 0);
        int y = centerY - (hasDirection ? (int) Math.round(Math.cos(radians) * config.distanceFromCenter) : 0);
        int alpha = Math.max(48, 255 * remainingTicks / Math.max(1, config.durationTicks));
        int color = alpha << 24 | 0x00FF3030;
        event.getGuiGraphics().drawString(minecraft.font, marker, x - minecraft.font.width(marker) / 2,
            y - minecraft.font.lineHeight / 2, color, config.shadow);
    }

    private static String marker(float angle) {
        float normalized = Mth.wrapDegrees(angle);
        if (normalized >= -22.5F && normalized < 22.5F)
            return "^";
        if (normalized >= 22.5F && normalized < 67.5F)
            return "/";
        if (normalized >= 67.5F && normalized < 112.5F)
            return ">";
        if (normalized >= 112.5F && normalized < 157.5F)
            return "\\";
        if (normalized >= 157.5F || normalized < -157.5F)
            return "v";
        if (normalized >= -157.5F && normalized < -112.5F)
            return "/";
        if (normalized >= -112.5F && normalized < -67.5F)
            return "<";
        return "\\";
    }
}
