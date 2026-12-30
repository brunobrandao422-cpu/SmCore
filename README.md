# SmCore 0.2.0

SmCore is the shared foundation for the Semideia superhero mod family.

- Minecraft: 1.21.1
- Mod loader: NeoForge 21.1.x
- Java: 21
- Build system: Gradle / ModDevGradle
- Mod ID: `smcore`
- Package: `com.semideia.smcore`

## Implemented in 0.2.0

Everything from 0.1.0, plus:

- Public server-side VFX entry point: `SmCoreAPI.vfx().playRing(...)`.
- Validated server-to-client visual event payload.
- Range-limited dispatch to nearby players using NeoForge PacketDistributor.
- Client-only visual event queue with a hard cap of 64 active events.
- Custom world-space line geometry rendered after vanilla particles.
- Layered ring, inner ring and radial tick marks.
- `/smcore vfx` demo command.

The VFX packet contains a compact description, not raw vertices. Each client builds the geometry locally. Gameplay remains server-authoritative.

## Build

Requirements: JDK 21 and Gradle 8.14.3.

```bash
gradle build
```

The JAR is generated in `build/libs/`.

## In-game smoke test

1. Start a NeoForge 1.21.1 client with SmCore installed.
2. Run `/smcore status`.
3. Run `/smcore demo` to confirm the original vanilla-particle fallback still works.
4. Run `/smcore vfx` to test the new custom geometry renderer.
5. In a multiplayer test, have another nearby player observe the ring; only clients in the configured tracking radius receive the event.

## Architecture rules

1. Public API and common packages must not import client-only classes.
2. Client rendering must never be loaded by a dedicated server.
3. Character mods consume SmCore APIs; SmCore must not depend on character-specific mods.
4. Effect definitions are immutable; runtime instances are disposable.
5. Server authority owns gameplay state. Clients render visual events and never decide gameplay outcomes.
6. Add third-party libraries only when an implemented adapter needs them and their exact 1.21.1 NeoForge artifact, license and runtime behavior have been verified.

No third-party mod library is mandatory in 0.2.0. This keeps the render and network foundation under SmCore's control before optional animation or VFX backends are considered.

## GitHub Actions

The workflow at `.github/workflows/build.yml` builds on pushes to `main`/ `master`, pull requests and manual dispatch. Download the `SmCore-0.2.0` artifact from the successful Actions run.
