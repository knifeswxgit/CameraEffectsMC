package swx.cameraeffects;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import swx.cameraeffects.command.TestCommand;
import swx.cameraeffects.effect.EffectManager;
import swx.cameraeffects.network.NetworkHandler;
import swx.cameraeffects.sound.ModSounds;
import swx.cameraeffects.sound.SoundManager;

public class CameraEffects implements ClientModInitializer {
    public static final String MOD_ID = "cameraeffects";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static EffectManager effectManager;
    public static SoundManager soundManager;

    @Override
    public void onInitializeClient() {
        LOGGER.info("CameraEffects initialized");
        ModSounds.registerAll();
        effectManager = new EffectManager();
        soundManager = new SoundManager();
        NetworkHandler.register();
        TestCommand.register();
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
