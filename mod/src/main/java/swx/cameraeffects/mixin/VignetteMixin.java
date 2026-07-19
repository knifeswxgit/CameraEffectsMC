package swx.cameraeffects.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import swx.cameraeffects.CameraEffects;
import swx.cameraeffects.effect.BorderEffect;
import swx.cameraeffects.render.VignetteRenderer;

@Mixin(InGameHud.class)
public abstract class VignetteMixin {
    @Shadow @Final private MinecraftClient client;

    @Inject(method = "renderVignetteOverlay", at = @At("RETURN"))
    private void afterVignette(DrawContext context, Entity entity, CallbackInfo ci) {
        if (CameraEffects.effectManager == null) return;
        BorderEffect border = CameraEffects.effectManager.getBorderEffect();
        if (!border.isActive() || border.getCurrentIntensity() <= 0) return;
        VignetteRenderer.render(context, border);
    }
}
