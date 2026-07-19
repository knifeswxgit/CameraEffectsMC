package swx.cameraeffects.sound;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import swx.cameraeffects.CameraEffects;

import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private final MinecraftClient client;
    private final Map<String, SoundInstance> playingSounds = new HashMap<>();

    public SoundManager() {
        this.client = MinecraftClient.getInstance();
    }

    public void playSound(SoundEvent sound, float volume, float pitch) {
        if (client.player == null) return;
        PositionedSoundInstance instance = PositionedSoundInstance.master(sound, pitch, volume);
        client.getSoundManager().play(instance);
    }

    public void playSound(SoundEvent sound) {
        playSound(sound, 1.0f, 1.0f);
    }

    public void playSoundWithId(String id, SoundEvent sound, float volume, float pitch, boolean loop) {
        if (client.player == null) return;
        stopSound(id);
        SoundInstance instance;
        if (loop) {
            instance = new LoopingSoundInstance(sound, SoundCategory.MASTER, volume, pitch);
        } else {
            instance = PositionedSoundInstance.master(sound, pitch, volume);
        }
        playingSounds.put(id, instance);
        client.getSoundManager().play(instance);
    }

    public void stopSound(String id) {
        SoundInstance instance = playingSounds.remove(id);
        if (instance != null) {
            client.getSoundManager().stop(instance);
        }
    }

    public void stopAllSounds() {
        for (SoundInstance instance : playingSounds.values()) {
            client.getSoundManager().stop(instance);
        }
        playingSounds.clear();
    }

    public boolean isPlaying(String id) {
        SoundInstance instance = playingSounds.get(id);
        if (instance == null) return false;
        return client.getSoundManager().isPlaying(instance);
    }

    public void playSoundByName(String soundName, float volume, float pitch) {
        SoundEvent sound = ModSounds.getByName(soundName);
        if (sound != null) {
            playSound(sound, volume, pitch);
        } else {
            CameraEffects.LOGGER.warn("Sound not found: {}", soundName);
        }
    }

    private static class LoopingSoundInstance extends PositionedSoundInstance {
        public LoopingSoundInstance(SoundEvent sound, SoundCategory category, float volume, float pitch) {
            super(sound.id(), category, volume, pitch, SoundInstance.createRandom(), true, 0,
                  SoundInstance.AttenuationType.NONE, 0.0, 0.0, 0.0, true);
        }
    }
}
