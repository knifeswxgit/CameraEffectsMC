package swx.cameraeffects.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import swx.cameraeffects.CameraEffects;

public class NetworkHandler {
    public static final Identifier SHAKE_PACKET_ID = CameraEffects.id("shake");
    public static final Identifier TINT_PACKET_ID = CameraEffects.id("tint");
    public static final Identifier BLINK_PACKET_ID = CameraEffects.id("blink");
    public static final Identifier BORDER_PACKET_ID = CameraEffects.id("border");
    public static final Identifier SKY_FLASH_PACKET_ID = CameraEffects.id("sky_flash");
    public static final Identifier PLAY_SOUND_PACKET_ID = CameraEffects.id("play_sound");

    public record ShakePayload(float intensity, int duration) implements CustomPayload {
        public static final Id<ShakePayload> ID = new Id<>(SHAKE_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, ShakePayload> CODEC = PacketCodec.tuple(
            PacketCodecs.FLOAT, ShakePayload::intensity,
            PacketCodecs.INTEGER, ShakePayload::duration,
            ShakePayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record TintPayload(int color, int duration) implements CustomPayload {
        public static final Id<TintPayload> ID = new Id<>(TINT_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, TintPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, TintPayload::color,
            PacketCodecs.INTEGER, TintPayload::duration,
            TintPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record BlinkPayload(int fadeIn, int hold, int fadeOut) implements CustomPayload {
        public static final Id<BlinkPayload> ID = new Id<>(BLINK_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, BlinkPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, BlinkPayload::fadeIn,
            PacketCodecs.INTEGER, BlinkPayload::hold,
            PacketCodecs.INTEGER, BlinkPayload::fadeOut,
            BlinkPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record BorderPayload(int color, float intensity, int duration) implements CustomPayload {
        public static final Id<BorderPayload> ID = new Id<>(BORDER_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, BorderPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, BorderPayload::color,
            PacketCodecs.FLOAT, BorderPayload::intensity,
            PacketCodecs.INTEGER, BorderPayload::duration,
            BorderPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record SkyFlashPayload(int color, int fadeIn, int stay, int fadeOut, float maxAlpha) implements CustomPayload {
        public static final Id<SkyFlashPayload> ID = new Id<>(SKY_FLASH_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, SkyFlashPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, SkyFlashPayload::color,
            PacketCodecs.INTEGER, SkyFlashPayload::fadeIn,
            PacketCodecs.INTEGER, SkyFlashPayload::stay,
            PacketCodecs.INTEGER, SkyFlashPayload::fadeOut,
            PacketCodecs.FLOAT, SkyFlashPayload::maxAlpha,
            SkyFlashPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record PlaySoundPayload(String soundName, float volume, float pitch) implements CustomPayload {
        public static final Id<PlaySoundPayload> ID = new Id<>(PLAY_SOUND_PACKET_ID);
        public static final PacketCodec<RegistryByteBuf, PlaySoundPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.STRING, PlaySoundPayload::soundName,
            PacketCodecs.FLOAT, PlaySoundPayload::volume,
            PacketCodecs.FLOAT, PlaySoundPayload::pitch,
            PlaySoundPayload::new
        );
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public static void register() {
        PayloadTypeRegistry.playS2C().register(ShakePayload.ID, ShakePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(TintPayload.ID, TintPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(BlinkPayload.ID, BlinkPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(BorderPayload.ID, BorderPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SkyFlashPayload.ID, SkyFlashPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(PlaySoundPayload.ID, PlaySoundPayload.CODEC);

        ClientPlayNetworking.registerGlobalReceiver(ShakePayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.effectManager.startShake(payload.intensity(), payload.duration()));
        });
        ClientPlayNetworking.registerGlobalReceiver(TintPayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.effectManager.startTint(payload.color(), payload.duration()));
        });
        ClientPlayNetworking.registerGlobalReceiver(BlinkPayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.effectManager.startBlink(payload.fadeIn(), payload.hold(), payload.fadeOut()));
        });
        ClientPlayNetworking.registerGlobalReceiver(BorderPayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.effectManager.startBorder(payload.color(), payload.intensity(), payload.duration()));
        });
        ClientPlayNetworking.registerGlobalReceiver(SkyFlashPayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.effectManager.startSkyFlash(
                payload.color(), payload.fadeIn(), payload.stay(), payload.fadeOut(), payload.maxAlpha()
            ));
        });
        ClientPlayNetworking.registerGlobalReceiver(PlaySoundPayload.ID, (payload, context) -> {
            context.client().execute(() -> CameraEffects.soundManager.playSoundByName(payload.soundName(), payload.volume(), payload.pitch()));
        });
    }
}
