package com.semideia.smcore.api.effect;

import net.minecraft.resources.ResourceLocation;
import java.util.Objects;

/** Immutable description of an effect that can be instantiated by SmCore. */
public record SmEffectDefinition(ResourceLocation id, int durationTicks, int maxInstances) {
    public SmEffectDefinition {
        Objects.requireNonNull(id, "id");
        if (durationTicks <= 0) throw new IllegalArgumentException("durationTicks must be greater than zero");
        if (maxInstances <= 0) throw new IllegalArgumentException("maxInstances must be greater than zero");
    }
}
