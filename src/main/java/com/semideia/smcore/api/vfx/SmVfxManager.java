package com.semideia.smcore.api.vfx;

import com.semideia.smcore.network.SmVfxPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Objects;

/** Server-authoritative entry point for sending renderer-independent visual events. */
public final class SmVfxManager {
    private static final ResourceLocation RING_ID =
            ResourceLocation.fromNamespaceAndPath("smcore", "ring");

    public void playRing(ServerLevel level, Vec3 center, float radius, int durationTicks,
                         int argb, int segments, double trackingRadius) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(center, "center");
        if (!Float.isFinite(radius) || radius <= 0.05F || radius > 24.0F)
            throw new IllegalArgumentException("radius must be in (0.05, 24]");
        if (durationTicks < 1 || durationTicks > 200)
            throw new IllegalArgumentException("durationTicks must be in [1, 200]");
        if (segments < 8 || segments > 128)
            throw new IllegalArgumentException("segments must be in [8, 128]");
        if (!Double.isFinite(trackingRadius) || trackingRadius <= 0.0 || trackingRadius > 128.0)
            throw new IllegalArgumentException("trackingRadius must be in (0, 128]");

        SmVfxPayload payload = new SmVfxPayload(
                RING_ID, center.x, center.y, center.z, radius, durationTicks, argb, segments);
        PacketDistributor.sendToPlayersNear(
                level, null, center.x, center.y, center.z, trackingRadius, payload);
    }
}
