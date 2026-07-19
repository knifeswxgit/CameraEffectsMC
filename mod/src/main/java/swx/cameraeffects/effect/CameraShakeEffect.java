package swx.cameraeffects.effect;

import java.util.Random;

public class CameraShakeEffect {
    private boolean active = false;
    private float baseIntensity = 0f;
    private float currentIntensity = 0f;
    private int remainingTicks = 0;
    private int totalDuration = 0;
    private final Random random = new Random();
    private float offsetX = 0f;
    private float offsetY = 0f;
    private float targetOffsetX = 0f;
    private float targetOffsetY = 0f;
    private float noiseTime = 0f;
    private static final float NOISE_SPEED = 0.15f;
    private static final float SMOOTHING = 0.12f;
    private static final float FADE_IN_PERCENT = 0.15f;
    private static final float FADE_OUT_PERCENT = 0.20f;

    public void start(float intensity, int durationTicks) {
        this.active = true;
        this.baseIntensity = intensity;
        this.remainingTicks = durationTicks;
        this.totalDuration = durationTicks;
        this.noiseTime = random.nextFloat() * 1000f;
    }

    public void tick() {
        if (!active) return;
        if (remainingTicks > 0) {
            float progress = 1f - ((float) remainingTicks / totalDuration);
            float envelope = calculateEnvelope(progress);
            currentIntensity = baseIntensity * envelope;
            noiseTime += NOISE_SPEED;
            targetOffsetX = smoothNoise(noiseTime) * currentIntensity;
            targetOffsetY = smoothNoise(noiseTime + 100f) * currentIntensity;
            offsetX += (targetOffsetX - offsetX) * SMOOTHING;
            offsetY += (targetOffsetY - offsetY) * SMOOTHING;
            remainingTicks--;
        } else {
            stop();
        }
    }

    private float calculateEnvelope(float progress) {
        if (progress < FADE_IN_PERCENT) {
            float fadeProgress = progress / FADE_IN_PERCENT;
            return (float) Math.sin(fadeProgress * Math.PI * 0.5);
        } else if (progress > (1f - FADE_OUT_PERCENT)) {
            float fadeProgress = (progress - (1f - FADE_OUT_PERCENT)) / FADE_OUT_PERCENT;
            return (float) Math.cos(fadeProgress * Math.PI * 0.5);
        }
        return 1f;
    }

    private float smoothNoise(float t) {
        return (float) (
            Math.sin(t * 1.0f) * 0.5f +
            Math.sin(t * 2.3f) * 0.3f +
            Math.sin(t * 4.1f) * 0.15f +
            Math.sin(t * 7.7f) * 0.05f
        );
    }

    public void stop() {
        active = false;
        baseIntensity = 0f;
        currentIntensity = 0f;
        remainingTicks = 0;
        totalDuration = 0;
        offsetX = 0f;
        offsetY = 0f;
        targetOffsetX = 0f;
        targetOffsetY = 0f;
    }

    public boolean isActive() { return active; }
    public float getOffsetX() { return offsetX; }
    public float getOffsetY() { return offsetY; }
    public float getIntensity() { return currentIntensity; }
}
