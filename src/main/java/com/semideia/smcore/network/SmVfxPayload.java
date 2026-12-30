package com.semideia.smcore.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

/** Compact server-to-client description of a visual event. */
public record SmVfxPayload(ResourceLocation effectId, double x, double y, double z,
                           float radius, int durationTicks, int argb, int segments)
        implements CustomPacketPayload {
    public static final Type<SmVfxPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("smcore", "vfx_event"));

    public static final StreamCodec<FriendlyByteBuf, SmVfxPayload> STREAM_CODEC = StreamCodec.of(
            (buffer, payload) -> {
                ByteBufCodecs.STRING_UTF8.encode(buffer, payload.effectId().toString());
                buffer.writeDouble(payload.x());
                buffer.writeDouble(payload.y());
                buffer.writeDouble(payload.z());
                buffer.writeFloat(payload.radius());
                buffer.writeVarInt(payload.durationTicks());
                buffer.writeInt(payload.argb());
                buffer.writeVarInt(payload.segments());
            },
            buffer -> new SmVfxPayload(
                    ResourceLocation.parse(ByteBufCodecs.STRING_UTF8.decode(buffer)),
                    buffer.readDouble(), buffer.readDouble(), buffer.readDouble(),
                    buffer.readFloat(), buffer.readVarInt(), buffer.readInt(), buffer.readVarInt())
    );

    public SmVfxPayload {
        Objects.requireNonNull(effectId, "effectId");
        if (!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z))
            throw new IllegalArgumentException("VFX position must be finite");
        if (!Float.isFinite(radius) || radius <= 0.05F || radius > 24.0F)
            throw new IllegalArgumentException("Invalid VFX radius");
        if (durationTicks < 1 || durationTicks > 200)
            throw new IllegalArgumentException("Invalid VFX duration");
        if (segments < 8 || segments > 128)
            throw new IllegalArgumentException("Invalid VFX segment count");
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
