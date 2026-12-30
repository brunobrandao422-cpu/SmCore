package com.semideia.smcore.api.effect;

import net.minecraft.resources.ResourceLocation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Server-thread-confined registry and runtime manager for SmCore effects. */
public final class SmEffectManager {
    private final Map<ResourceLocation, SmEffectDefinition> definitions = new LinkedHashMap<>();
    private final Map<UUID, SmEffectInstance> instances = new LinkedHashMap<>();

    public void register(SmEffectDefinition definition) {
        Objects.requireNonNull(definition, "definition");
        if (definitions.containsKey(definition.id())) {
            throw new IllegalStateException("Effect already registered: " + definition.id());
        }
        definitions.put(definition.id(), definition);
    }

    public UUID play(ResourceLocation effectId) {
        SmEffectDefinition definition = definition(effectId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown SmCore effect: " + effectId));
        long activeCount = instances.values().stream()
                .filter(instance -> instance.effectId().equals(effectId)).count();
        if (activeCount >= definition.maxInstances()) {
            throw new IllegalStateException("Maximum active instances reached for: " + effectId);
        }
        UUID instanceId = UUID.randomUUID();
        instances.put(instanceId, new SmEffectInstance(instanceId, effectId, 0, definition.durationTicks()));
        return instanceId;
    }

    public boolean stop(UUID instanceId) {
        return instances.remove(Objects.requireNonNull(instanceId, "instanceId")) != null;
    }

    public void tick() {
        if (instances.isEmpty()) return;
        List<UUID> expired = new ArrayList<>();
        instances.replaceAll((id, instance) -> {
            SmEffectInstance next = instance.tick();
            if (next.isExpired()) expired.add(id);
            return next;
        });
        expired.forEach(instances::remove);
    }

    public Optional<SmEffectInstance> get(UUID instanceId) {
        return Optional.ofNullable(instances.get(Objects.requireNonNull(instanceId, "instanceId")));
    }

    public List<SmEffectInstance> activeInstances() {
        return List.copyOf(instances.values());
    }

    public int registeredDefinitionCount() { return definitions.size(); }
    public int activeInstanceCount() { return instances.size(); }

    public Optional<SmEffectDefinition> definition(ResourceLocation id) {
        return Optional.ofNullable(definitions.get(Objects.requireNonNull(id, "id")));
    }
}
