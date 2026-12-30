# SmCore 0.1.0 test checklist

## Build checks

- [ ] `gradle build` completes successfully on JDK 21.
- [ ] JAR exists in `build/libs/` and contains generated `META-INF/neoforge.mods.toml`.
- [ ] GitHub Actions uploads exactly the runtime JAR.

## Client smoke test

- [ ] Minecraft 1.21.1 + NeoForge 21.1.x starts with SmCore installed.
- [ ] No missing dependency or dedicated-server classloading errors appear.
- [ ] `/smcore status` reports one definition and zero active instances on a fresh world.
- [ ] `/smcore demo` displays the three-layer ring.
- [ ] `/smcore status` reports one active instance immediately after the demo.
- [ ] The instance expires after 80 server ticks (about four seconds).

## Dedicated server and multiplayer

- [ ] Dedicated server starts with SmCore and no client installed on the server.
- [ ] `/smcore status` and `/smcore demo` work on the server.
- [ ] Two connected clients receive the same server-sent particle ring.
- [ ] No client-only class is loaded by the dedicated server.

A release is not considered game-tested until these checks have been run in Minecraft. A successful Gradle build alone is not sufficient.
