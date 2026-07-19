package swx.cameraeffects;

import org.bukkit.plugin.java.JavaPlugin;
import swx.cameraeffects.command.CameraBlinkCommand;
import swx.cameraeffects.command.CameraBorderCommand;
import swx.cameraeffects.command.CameraEffectCommand;
import swx.cameraeffects.command.CameraShakeCommand;

public class CameraEffectsPlugin extends JavaPlugin {
    public static final String CHANNEL_SHAKE = "cameraeffects:shake";
    public static final String CHANNEL_TINT = "cameraeffects:tint";
    public static final String CHANNEL_BLINK = "cameraeffects:blink";
    public static final String CHANNEL_BORDER = "cameraeffects:border";

    @Override
    public void onEnable() {
        getServer().getMessenger().registerOutgoingPluginChannel(this, CHANNEL_SHAKE);
        getServer().getMessenger().registerOutgoingPluginChannel(this, CHANNEL_TINT);
        getServer().getMessenger().registerOutgoingPluginChannel(this, CHANNEL_BLINK);
        getServer().getMessenger().registerOutgoingPluginChannel(this, CHANNEL_BORDER);

        getCommand("camerashake").setExecutor(new CameraShakeCommand(this));
        getCommand("cameraeffect").setExecutor(new CameraEffectCommand(this));
        getCommand("camerablink").setExecutor(new CameraBlinkCommand(this));
        getCommand("cameraborder").setExecutor(new CameraBorderCommand(this));

        getLogger().info("CameraEffects plugin enabled!");
    }

    @Override
    public void onDisable() {
        getServer().getMessenger().unregisterOutgoingPluginChannel(this);
        getLogger().info("CameraEffects plugin disabled!");
    }
}
