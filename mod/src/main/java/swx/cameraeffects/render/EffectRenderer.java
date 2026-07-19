package swx.cameraeffects.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import swx.cameraeffects.CameraEffects;
import swx.cameraeffects.effect.BlinkEffect;
import swx.cameraeffects.effect.ScreenTintEffect;
import swx.cameraeffects.effect.SkyFlashEffect;

public class EffectRenderer {

    public static void renderEffects(DrawContext context, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return;
        if (CameraEffects.effectManager == null) return;

        SkyFlashEffect skyFlash = CameraEffects.effectManager.getSkyFlashEffect();
        if (skyFlash.isActive()) {
            renderSkyFlash(context, skyFlash, client);
        }

        ScreenTintEffect tint = CameraEffects.effectManager.getTintEffect();
        if (tint.isActive()) {
            renderTint(context, tint, client);
        }

        BlinkEffect blink = CameraEffects.effectManager.getBlinkEffect();
        if (blink.isActive()) {
            renderBlink(context, blink, client);
        }
    }

    private static void renderSkyFlash(DrawContext context, SkyFlashEffect flash, MinecraftClient client) {
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        int r = flash.getRed();
        int g = flash.getGreen();
        int b = flash.getBlue();
        int a = (int) (flash.getAlpha() * 255);
        int color = (a << 24) | (r << 16) | (g << 8) | b;
        context.fill(0, 0, width, height, color);
    }

    private static void renderTint(DrawContext context, ScreenTintEffect tint, MinecraftClient client) {
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        int r = tint.getRed();
        int g = tint.getGreen();
        int b = tint.getBlue();
        int a = (int) (tint.getAlpha() * 255);
        int color = (a << 24) | (r << 16) | (g << 8) | b;
        context.fill(0, 0, width, height, color);
    }

    private static void renderBlink(DrawContext context, BlinkEffect blink, MinecraftClient client) {
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        float opacity = blink.getOpacity();
        if (opacity > 0) {
            int alpha = (int) (opacity * 255);
            int color = (alpha << 24) | 0x000000;
            context.fill(0, 0, width, height, color);
        }
    }
}
