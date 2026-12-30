# SmCore 0.1.0

SmCore is the shared foundation for the Semideia superhero mod family.

- Minecraft: 1.21.1
- Mod loader: NeoForge 21.1.x
- Java: 21
- Build system: Gradle / ModDevGradle
- Mod ID: `smcore`
- Package: `com.semideia.smcore`

## Implemented in 0.1.0

- NeoForge bootstrap and generated metadata.
- Public `SmCoreAPI` entry point.
- Immutable effect definitions and runtime effect instances.
- Server-tick lifecycle hook that advances and expires active effect instances.
- Deterministic three-layer particle-ring proof of concept.
- `/smcore status` and `/smcore demo` diagnostic commands.
- GitHub Actions workflow for building and uploading the mod JAR.

The demo uses vanilla particles sent by the logical server. It is not the final cinematic renderer. Custom geometry, materials, shaders, client-side timelines, animation adapters, camera work and the power framework are future milestones.

## Build

Requirements: JDK 21 and Gradle 8.14.3.

```bash
gradle build
```

The JAR is generated in `build/libs/`.

## In-game smoke test

1. Start a NeoForge 1.21.1 client with SmCore installed.
2. Run `/smcore status`. It should report one registered effect definition and zero active instances.
3. Run `/smcore demo`. A three-layer ring should appear around the player.
4. Run `/smcore status` again. It should report one active instance.
5. Wait about four seconds and run `/smcore status` again. The demo runtime instance should have expired.

## Architecture rules

1. Public API and common packages must not import client-only classes.
2. Client rendering must never be loaded by a dedicated server.
3. Character mods consume SmCore APIs; SmCore must not depend on character-specific mods.
4. Effect definitions are immutable; runtime instances are disposable.
5. Server authority owns gameplay state. Clients render visual events and never decide gameplay outcomes.
6. Add third-party libraries only when an implemented adapter needs them and their exact 1.21.1 NeoForge artifact, license and runtime behavior have been verified.

No third-party mod library is mandatory in 0.1.0. This is intentional: the first build establishes a stable baseline before GeckoLib, Player Animator or a VFX backend is introduced.

## GitHub Actions

The workflow at `.github/workflows/build.yml` builds on pushes to `main`/`master`, pull requests and manual dispatch. Download the `SmCore-0.1.0` artifact from the successful Actions run.
