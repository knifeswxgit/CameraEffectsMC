package swx.cameraeffects.effect;

public class BlinkEffect {
    private boolean active = false;
    private int fadeInTicks = 0;
    private int holdTicks = 0;
    private int fadeOutTicks = 0;
    private int currentTick = 0;
    private int totalTicks = 0;
    private float opacity = 0f;

    public void start(int fadeInTicks, int holdTicks, int fadeOutTicks) {
        this.active = true;
        this.fadeInTicks = Math.max(1, fadeInTicks);
        this.holdTicks = Math.max(0, holdTicks);
        this.fadeOutTicks = Math.max(1, fadeOutTicks);
        this.totalTicks = this.fadeInTicks + this.holdTicks + this.fadeOutTicks;
        this.currentTick = 0;
        this.opacity = 0f;
    }

    public void tick() {
        if (!active) return;
        currentTick++;
        if (currentTick <= fadeInTicks) {
            float progress = (float) currentTick / fadeInTicks;
            opacity = easeInOutSine(progress);
        } else if (currentTick <= fadeInTicks + holdTicks) {
            opacity = 1f;
        } else if (currentTick <= totalTicks) {
            float progress = (float) (currentTick - fadeInTicks - holdTicks) / fadeOutTicks;
            opacity = 1f - easeInOutSine(progress);
        } else {
            stop();
        }
    }

    private float easeInOutSine(float t) {
        return (float) (-(Math.cos(Math.PI * t) - 1) / 2);
    }

    public void stop() {
        active = false;
        currentTick = 0;
        totalTicks = 0;
        opacity = 0f;
    }

    public boolean isActive() { return active; }
    public float getOpacity() { return opacity; }
}
