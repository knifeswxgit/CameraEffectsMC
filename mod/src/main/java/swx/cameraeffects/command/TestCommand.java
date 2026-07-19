package swx.cameraeffects.command;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import swx.cameraeffects.CameraEffects;

public class TestCommand {
    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("cfx")
                .then(ClientCommandManager.literal("shake")
                    .then(ClientCommandManager.argument("intensity", FloatArgumentType.floatArg(0.1f, 10f))
                        .then(ClientCommandManager.argument("duration", IntegerArgumentType.integer(1, 600))
                            .executes(ctx -> {
                                float intensity = FloatArgumentType.getFloat(ctx, "intensity");
                                int duration = IntegerArgumentType.getInteger(ctx, "duration");
                                CameraEffects.effectManager.startShake(intensity, duration);
                                return 1;
                            })
                        )
                    )
                )
                .then(ClientCommandManager.literal("tint")
                    .then(ClientCommandManager.argument("color", IntegerArgumentType.integer(0, 0xFFFFFF))
                        .then(ClientCommandManager.argument("duration", IntegerArgumentType.integer(1, 600))
                            .executes(ctx -> {
                                int color = IntegerArgumentType.getInteger(ctx, "color");
                                int duration = IntegerArgumentType.getInteger(ctx, "duration");
                                CameraEffects.effectManager.startTint(color, duration);
                                return 1;
                            })
                        )
                    )
                )
                .then(ClientCommandManager.literal("blink")
                    .then(ClientCommandManager.argument("fadeIn", IntegerArgumentType.integer(1, 200))
                        .then(ClientCommandManager.argument("hold", IntegerArgumentType.integer(0, 200))
                            .then(ClientCommandManager.argument("fadeOut", IntegerArgumentType.integer(1, 200))
                                .executes(ctx -> {
                                    int fadeIn = IntegerArgumentType.getInteger(ctx, "fadeIn");
                                    int hold = IntegerArgumentType.getInteger(ctx, "hold");
                                    int fadeOut = IntegerArgumentType.getInteger(ctx, "fadeOut");
                                    CameraEffects.effectManager.startBlink(fadeIn, hold, fadeOut);
                                    return 1;
                                })
                            )
                        )
                    )
                )
                .then(ClientCommandManager.literal("border")
                    .then(ClientCommandManager.argument("color", IntegerArgumentType.integer(0, 0xFFFFFF))
                        .then(ClientCommandManager.argument("intensity", FloatArgumentType.floatArg(0.1f, 1f))
                            .then(ClientCommandManager.argument("duration", IntegerArgumentType.integer(1, 600))
                                .executes(ctx -> {
                                    int color = IntegerArgumentType.getInteger(ctx, "color");
                                    float intensity = FloatArgumentType.getFloat(ctx, "intensity");
                                    int duration = IntegerArgumentType.getInteger(ctx, "duration");
                                    CameraEffects.effectManager.startBorder(color, intensity, duration);
                                    return 1;
                                })
                            )
                        )
                    )
                )
                .then(ClientCommandManager.literal("flash")
                    .then(ClientCommandManager.argument("color", IntegerArgumentType.integer(0, 0xFFFFFF))
                        .then(ClientCommandManager.argument("fadeIn", IntegerArgumentType.integer(1, 100))
                            .then(ClientCommandManager.argument("stay", IntegerArgumentType.integer(0, 100))
                                .then(ClientCommandManager.argument("fadeOut", IntegerArgumentType.integer(1, 100))
                                    .executes(ctx -> {
                                        int color = IntegerArgumentType.getInteger(ctx, "color");
                                        int fadeIn = IntegerArgumentType.getInteger(ctx, "fadeIn");
                                        int stay = IntegerArgumentType.getInteger(ctx, "stay");
                                        int fadeOut = IntegerArgumentType.getInteger(ctx, "fadeOut");
                                        CameraEffects.effectManager.startSkyFlash(color, fadeIn, stay, fadeOut);
                                        return 1;
                                    })
                                )
                            )
                        )
                    )
                )
            );
        });
    }
}
