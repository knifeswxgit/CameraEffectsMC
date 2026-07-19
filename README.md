# CameraEffects

Client-side camera effects mod + server-side plugin for Minecraft 1.21.10 (Fabric + Paper).

## Effects

### Camera Shake
![Shake](gifs/shake.gif)

Cinematic camera shake with smooth noise-based motion and fade in/out.

### Screen Tint
![Tint](gifs/tint.gif)

Colored screen overlay with smooth fade in/out.

### Blink
![Blink](gifs/blink.gif)

Black screen fade effect (fadeIn -> hold -> fadeOut).

### Border / Vignette
![Border](gifs/border.gif)

Colored vignette border effect with configurable intensity.

### Sky Flash
Currently broken, will be fixed in a future update.

## Building

```bash
./gradlew build
```

This builds both:
- `mod/build/libs/cameraeffects-*.jar` (Fabric mod)
- `plugin/build/libs/CameraEffectsPlugin-*.jar` (Paper plugin)

## Plugin Commands

| Command | Description |
|---------|-------------|
| `/camerashake <player\|all> <intensity> <duration>` | Camera shake effect |
| `/cameraeffect <player\|all> <color> <duration>` | Screen tint effect |
| `/camerablink <player\|all> <fadeIn> <hold> <fadeOut>` | Blink/blackout effect |
| `/cameraborder <player\|all> <color> <intensity> <duration>` | Border/vignette effect |

## License

MIT
