package com.semideia.smcore.api.effect;

import net.minecraft.resources.ResourceLocation;
import java.util.Objects;
import java.util.UUID;

/** Runtime state for one active effect instance. */
public record SmEffectInstance(UUID instanceId, ResourceLocation effectId, int ageTicks, int durationTicks) {
    public SmEffectInstance {
        Objects.requireNonNull(instanceId, "instanceId");
        Objects.requireNonNull(effectId, "effectId");
        if (ageTicks < 0) throw new IllegalArgumentException("ageTicks cannot be negative");
        if (durationTicks <= 0) throw new IllegalArgumentException("durationTicks must be greater than zero");
    }

    public SmEffectInstance tick() {
        return new SmEffectInstance(instanceId, effectId, ageTicks + 1, durationTicks);
    }

    public boolean isExpired() {
        return ageTicks >= durationTicks;
    }

    public float progress() {
        return Math.min(1.0F, (float) ageTicks / (float) durationTicks);
    }
}
