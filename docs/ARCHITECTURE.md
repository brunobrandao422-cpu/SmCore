# SmCore architecture

## 0.1.0 implemented boundary

```text
Character mod / command
        |
        v
    SmCoreAPI
        |
        v
  SmEffectManager <---- ServerTickEvent.Post
        |
        v
  SmEffectInstance
```

`SmEffectDefinition` is immutable configuration: ID, lifetime and per-effect instance limit. `SmEffectInstance` is runtime state represented as an immutable record replaced on each tick. `SmEffectManager` owns registration, creation, lookup, stopping and expiration.

The manager is server-thread-confined. Call mutations from the logical server thread only. The server tick event is used rather than a per-level tick event so instances advance exactly once per server tick, not once per dimension.

## Planned modules (not yet implemented)

- `api.ability`: ability definitions, activation results, costs and cooldown contracts.
- `api.animation`: animation identifiers and synchronization markers.
- `api.vfx`: effect composition and renderer-independent VFX descriptions.
- `api.cinematic`: timelines, camera cues and screen-effect requests.
- `api.entity`: summon registration and lifecycle contracts.
- `network`: validated server-to-client visual event packets.
- `client`: renderers, geometry buffers, materials, shader passes and HUD.
- `compat`: optional adapters for GeckoLib, Player Animator and future VFX backends.

These are roadmap targets, not claims about the current JAR.

## Integration policy

- Keep the common API independent of renderer implementation.
- Keep all Minecraft client references under client-only packages and registration paths.
- The server validates costs, cooldowns, targeting and gameplay results.
- The server sends compact visual event data; clients build and render visuals locally.
- Use optional integrations and graceful fallback behavior where practical.
- Verify exact loader version, artifact coordinates, transitive dependencies and license before adding a third-party library.
