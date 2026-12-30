package com.semideia.smcore.network;

import com.semideia.smcore.client.SmVfxClientEffects;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.DistExecutor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** Registers the one-way server-to-client VFX event channel. */
public final class SmVfxNetwork {
    private SmVfxNetwork() { }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(
                SmVfxPayload.TYPE,
                SmVfxPayload.STREAM_CODEC,
                (payload, context) -> DistExecutor.unsafeRunWhenOn(
                        Dist.CLIENT, () -> () -> SmVfxClientEffects.enqueue(payload)));
    }
}
