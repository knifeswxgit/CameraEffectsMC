package swx.cameraeffects.sound;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import swx.cameraeffects.CameraEffects;

import java.util.HashMap;
import java.util.Map;

public class ModSounds {
    private static final Map<String, SoundEvent> SOUNDS = new HashMap<>();

    public static final SoundEvent BLOOP1 = register("bloop1");
    public static final SoundEvent BLOOP2 = register("bloop2");
    public static final SoundEvent BLOOP3 = register("bloop3");
    public static final SoundEvent BLOOP4 = register("bloop4");
    public static final SoundEvent BLOOP5 = register("bloop5");
    public static final SoundEvent BUNKER = register("bunker");
    public static final SoundEvent EARS = register("ears");
    public static final SoundEvent EARS_2 = register("ears_2");
    public static final SoundEvent EXPLODE = register("explode");
    public static final SoundEvent EXPLODE_WITH_EAR = register("explodewithear");
    public static final SoundEvent FAR_EXPLODE = register("far_explode");
    public static final SoundEvent FAR_EXPLODE_2 = register("far_explode_2");
    public static final SoundEvent GLITCH = register("glitch");
    public static final SoundEvent GVINEVRA = register("gvinevra");
    public static final SoundEvent HEART = register("heart");
    public static final SoundEvent HUMMING = register("humming");
    public static final SoundEvent INTERLOPER = register("interloper");
    public static final SoundEvent LEVIATHAN1 = register("leviathan1");
    public static final SoundEvent LEVIATHAN2 = register("leviathan2");
    public static final SoundEvent LEVIATHAN3 = register("leviathan3");
    public static final SoundEvent LEVIATHAN4 = register("leviathan4");
    public static final SoundEvent LEVIATHAN5 = register("leviathan5");
    public static final SoundEvent MONSTER = register("monster");
    public static final SoundEvent MONSTER_DIGS = register("monster_digs");
    public static final SoundEvent MONSTER_FAR = register("monster_far");
    public static final SoundEvent MONSTER_FAR_RANDOM = register("monster_far_random");
    public static final SoundEvent MUSIC2 = register("music2");
    public static final SoundEvent MUSIC3 = register("music3");
    public static final SoundEvent PARK_ALARM = register("park_alarm");
    public static final SoundEvent SIREN = register("siren");
    public static final SoundEvent PLANE = register("plane");
    public static final SoundEvent PLANE_INSIDE = register("plane_inside");
    public static final SoundEvent REACTOR = register("reactor");
    public static final SoundEvent RUMBLE = register("rumble");
    public static final SoundEvent SMOKE1 = register("smoke1");
    public static final SoundEvent SMOKE2 = register("smoke2");
    public static final SoundEvent SMOKE3 = register("smoke3");
    public static final SoundEvent SMOKE4 = register("smoke4");
    public static final SoundEvent TYPEWRITER = register("typewriter");
    public static final SoundEvent WHISPER = register("whisper");

    private static SoundEvent register(String name) {
        Identifier id = CameraEffects.id(name);
        SoundEvent sound = SoundEvent.of(id);
        SOUNDS.put(name, sound);
        return sound;
    }

    public static void registerAll() {
        for (Map.Entry<String, SoundEvent> entry : SOUNDS.entrySet()) {
            Registry.register(Registries.SOUND_EVENT, CameraEffects.id(entry.getKey()), entry.getValue());
        }
        CameraEffects.LOGGER.info("Registered {} sounds", SOUNDS.size());
    }

    public static SoundEvent getByName(String name) {
        return SOUNDS.get(name);
    }
}
