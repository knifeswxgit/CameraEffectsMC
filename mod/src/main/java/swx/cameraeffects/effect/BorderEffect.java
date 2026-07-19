package swx.cameraeffects.effect;

public class BorderEffect {
    private boolean active = false;
    private int color = 0xFF0000;
    private float intensity = 1.0f;
    private float currentIntensity = 0f;
    private int remainingTicks = 0;
    private int totalDuration = 0;
    private static final int FADE_IN_TICKS = 15;
    private static final int FADE_OUT_TICKS = 20;

    public void start(int color, float intensity, int durationTicks) {
        this.active = true;
        this.color = color & 0xFFFFFF;
        this.intensity = Math.max(0.1f, Math.min(1f, intensity));
        this.remainingTicks = durationTicks;
        this.totalDuration = durationTicks;
        this.currentIntensity = 0f;
    }

    public void tick() {
        if (!active) return;
        if (remainingTicks > 0) {
            int elapsedTicks = totalDuration - remainingTicks;
            if (elapsedTicks < FADE_IN_TICKS) {
                float progress = (float) elapsedTicks / FADE_IN_TICKS;
                currentIntensity = intensity * easeOutCubic(progress);
            } else if (remainingTicks <= FADE_OUT_TICKS) {
                float progress = (float) remainingTicks / FADE_OUT_TICKS;
                currentIntensity = intensity * easeOutCubic(progress);
            } else {
                currentIntensity = intensity;
            }
            remainingTicks--;
        } else {
            stop();
        }
    }

    private float easeOutCubic(float t) {
        return 1f - (float) Math.pow(1 - t, 3);
    }

    public void stop() {
        active = false;
        currentIntensity = 0f;
        remainingTicks = 0;
    }

    public boolean isActive() { return active; }
    public int getColor() { return color; }
    public float getCurrentIntensity() { return currentIntensity; }
    public float getRed() { return ((color >> 16) & 0xFF) / 255f; }
    public float getGreen() { return ((color >> 8) & 0xFF) / 255f; }
    public float getBlue() { return (color & 0xFF) / 255f; }
}
