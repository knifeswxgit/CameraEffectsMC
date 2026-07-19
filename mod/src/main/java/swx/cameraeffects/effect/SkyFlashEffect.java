package swx.cameraeffects.effect;

public class SkyFlashEffect {
    private boolean active = false;
    private int color = 0xFFFFFF;
    private float alpha = 0f;
    private float maxAlpha = 1f;
    private int fadeInTicks = 0;
    private int stayTicks = 0;
    private int fadeOutTicks = 0;
    private int currentTick = 0;
    private int totalTicks = 0;
    private Phase currentPhase = Phase.NONE;

    private enum Phase {
        NONE, FADE_IN, STAY, FADE_OUT
    }

    public void start(int color, int fadeInTicks, int stayTicks, int fadeOutTicks, float maxAlpha) {
        this.active = true;
        this.color = color;
        this.fadeInTicks = fadeInTicks;
        this.stayTicks = stayTicks;
        this.fadeOutTicks = fadeOutTicks;
        this.maxAlpha = Math.min(1f, Math.max(0f, maxAlpha));
        this.currentTick = 0;
        this.totalTicks = fadeInTicks + stayTicks + fadeOutTicks;
        this.currentPhase = Phase.FADE_IN;
        this.alpha = 0f;
    }

    public void start(int color, int fadeInTicks, int stayTicks, int fadeOutTicks) {
        start(color, fadeInTicks, stayTicks, fadeOutTicks, 0.9f);
    }

    public void tick() {
        if (!active) return;
        currentTick++;
        if (currentTick <= fadeInTicks) {
            currentPhase = Phase.FADE_IN;
            float progress = (float) currentTick / fadeInTicks;
            alpha = easeOutQuad(progress) * maxAlpha;
        } else if (currentTick <= fadeInTicks + stayTicks) {
            currentPhase = Phase.STAY;
            alpha = maxAlpha;
        } else if (currentTick <= totalTicks) {
            currentPhase = Phase.FADE_OUT;
            int fadeOutProgress = currentTick - fadeInTicks - stayTicks;
            float progress = 1f - ((float) fadeOutProgress / fadeOutTicks);
            alpha = easeInQuad(progress) * maxAlpha;
        } else {
            stop();
        }
    }

    private float easeOutQuad(float t) {
        return 1 - (1 - t) * (1 - t);
    }

    private float easeInQuad(float t) {
        return t * t;
    }

    public void stop() {
        active = false;
        alpha = 0f;
        currentTick = 0;
        currentPhase = Phase.NONE;
    }

    public boolean isActive() { return active; }
    public float getAlpha() { return alpha; }
    public int getColor() { return color; }
    public int getRed() { return (color >> 16) & 0xFF; }
    public int getGreen() { return (color >> 8) & 0xFF; }
    public int getBlue() { return color & 0xFF; }
    public Phase getCurrentPhase() { return currentPhase; }
    public float getProgress() {
        if (totalTicks == 0) return 0f;
        return (float) currentTick / totalTicks;
    }
}
