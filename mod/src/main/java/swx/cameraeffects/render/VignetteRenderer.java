package swx.cameraeffects.render;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import swx.cameraeffects.effect.BorderEffect;

public class VignetteRenderer {
    private static final Identifier VIGNETTE_TEXTURE = Identifier.of("cameraeffects", "textures/vignette.png");

    public static void render(DrawContext context, BorderEffect border) {
        int w = context.getScaledWindowWidth();
        int h = context.getScaledWindowHeight();
        float intensity = border.getCurrentIntensity();
        int r = (int)(border.getRed() * 255);
        int g = (int)(border.getGreen() * 255);
        int b = (int)(border.getBlue() * 255);
        int alpha = (int)(255 * intensity * 0.9f);
        int color = (alpha << 24) | (r << 16) | (g << 8) | b;
        context.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            VIGNETTE_TEXTURE,
            0, 0,
            0, 0,
            w, h,
            w, h,
            color
        );
    }
}
