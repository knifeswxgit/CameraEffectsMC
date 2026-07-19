package swx.cameraeffects.effect;

public class ScreenTintEffect {
    private boolean active = false;
    private int color = 0;
    private float alpha = 0f;
    private int remainingTicks = 0;
    private int totalDuration = 0;
    private static final int FADE_IN_TICKS = 10;
    private static final int FADE_OUT_TICKS = 10;

    public void start(int color, int durationTicks) {
        this.active = true;
        this.color = color;
        this.alpha = 0f;
        this.remainingTicks = durationTicks;
        this.totalDuration = durationTicks;
    }

    public void tick() {
        if (!active) return;
        if (remainingTicks > 0) {
            int elapsedTicks = totalDuration - remainingTicks;
            if (elapsedTicks < FADE_IN_TICKS) {
                float progress = (float) elapsedTicks / FADE_IN_TICKS;
                alpha = easeInOutSine(progress);
            } else if (remainingTicks <= FADE_OUT_TICKS) {
                float progress = (float) remainingTicks / FADE_OUT_TICKS;
                alpha = easeInOutSine(progress);
            } else {
                alpha = 1f;
            }
            remainingTicks--;
        } else {
            stop();
        }
    }

    private float easeInOutSine(float t) {
        return (float) (-(Math.cos(Math.PI * t) - 1) / 2);
    }

    public void stop() {
        active = false;
        color = 0;
        alpha = 0f;
        remainingTicks = 0;
    }

    public boolean isActive() { return active; }
    public int getColor() { return color; }
    public float getAlpha() { return alpha * 0.7f; }
    public int getRed() { return (color >> 16) & 0xFF; }
    public int getGreen() { return (color >> 8) & 0xFF; }
    public int getBlue() { return color & 0xFF; }
}
