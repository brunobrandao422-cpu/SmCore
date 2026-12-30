# SmCore VFX pipeline — 0.2.0

## Runtime flow

```text
Character mod / server command
          |
          v
   SmCoreAPI.vfx()
          |
          v
      SmVfxManager
          |
          v
   SmVfxPayload (validated)
          |
          v
 PacketDistributor.sendToPlayersNear
          |
          v
   Client effect queue
          |
          v
 RenderLevelStageEvent.AFTER_PARTICLES
          |
          v
   Custom POSITION_COLOR geometry
```

## 0.2.0 first renderer

- Server owns when and where a visual event begins.
- The packet contains only a resource ID, position, radius, duration, color and segment count.
- The client builds geometry locally; no vertex data is sent over the network.
- Events are range-limited, duration-limited and capped to 64 active client effects.
- The first renderer draws layered rings and radial marks using custom line geometry.
- The renderer is client-only and must never be loaded on a dedicated server.

## Public API

`SmCoreAPI.vfx().playRing(...)` sends a ring event to players near the supplied position. Call it from the logical server thread. It does not apply gameplay effects and does not replace server-side validation for abilities.

## Known limits

This is the first render foundation, not the final cinematic VFX system. Textured materials, filled meshes, beams, shader passes, LOD, quality profiles, pooling and timeline composition are later milestones.
