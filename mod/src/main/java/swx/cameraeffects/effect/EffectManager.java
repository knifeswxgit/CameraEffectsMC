package swx.cameraeffects.effect;

public class EffectManager {
    private final CameraShakeEffect shakeEffect = new CameraShakeEffect();
    private final ScreenTintEffect tintEffect = new ScreenTintEffect();
    private final BlinkEffect blinkEffect = new BlinkEffect();
    private final BorderEffect borderEffect = new BorderEffect();
    private final SkyFlashEffect skyFlashEffect = new SkyFlashEffect();

    public void startShake(float intensity, int durationTicks) {
        shakeEffect.start(intensity, durationTicks);
    }

    public void startTint(int color, int durationTicks) {
        tintEffect.start(color, durationTicks);
    }

    public void startBlink(int fadeIn, int hold, int fadeOut) {
        blinkEffect.start(fadeIn, hold, fadeOut);
    }

    public void startBorder(int color, float intensity, int durationTicks) {
        borderEffect.start(color, intensity, durationTicks);
    }

    public void startSkyFlash(int color, int fadeIn, int stay, int fadeOut, float maxAlpha) {
        skyFlashEffect.start(color, fadeIn, stay, fadeOut, maxAlpha);
    }

    public void startSkyFlash(int color, int fadeIn, int stay, int fadeOut) {
        skyFlashEffect.start(color, fadeIn, stay, fadeOut);
    }

    public void tick() {
        shakeEffect.tick();
        tintEffect.tick();
        blinkEffect.tick();
        borderEffect.tick();
        skyFlashEffect.tick();
    }

    public CameraShakeEffect getShakeEffect() { return shakeEffect; }
    public ScreenTintEffect getTintEffect() { return tintEffect; }
    public BlinkEffect getBlinkEffect() { return blinkEffect; }
    public BorderEffect getBorderEffect() { return borderEffect; }
    public SkyFlashEffect getSkyFlashEffect() { return skyFlashEffect; }
}
