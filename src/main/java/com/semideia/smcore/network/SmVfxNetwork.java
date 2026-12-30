package com.semideia.smcore.network;

import com.semideia.smcore.client.SmVfxClientEffects;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** Registers the one-way server-to-client VFX event channel. */
public final class SmVfxNetwork {
    private SmVfxNetwork() { }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(
                SmVfxPayload.TYPE,
                SmVfxPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> SmVfxClientEffects.enqueue(payload)));
    }
}
