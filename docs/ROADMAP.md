# SmCore roadmap

## 0.1.0 — Foundation (tested by user)
- [x] NeoForge bootstrap and generated metadata
- [x] Public API entry point
- [x] Immutable effect definitions
- [x] Runtime effect instance manager
- [x] Server tick lifecycle and automatic expiration
- [x] Server-safe three-layer visual demo
- [x] `/smcore status` and `/smcore demo`
- [x] GitHub Actions build workflow
- [x] Build and in-game command smoke test

## 0.2.0 — Client/render foundation (implementation in progress)
- [x] Client-only render subsystem
- [x] Server-to-client visual event protocol
- [x] Render-stage integration
- [x] Public VFX API and `/smcore vfx` test command
- [ ] GitHub Actions build verified
- [ ] Client smoke test of custom geometry
- [ ] Dedicated-server startup test
- [ ] Multiplayer visual test

## 0.3.0 — Geometry and VFX
- [ ] Reusable mesh and primitive builders
- [ ] Ring, arc, beam and spiral geometry
- [ ] Particle emitters and pooling
- [ ] Per-effect budgets and distance culling

## 0.4.0 — Cinematic composition
- [ ] Layer graph
- [ ] Timeline and keyframe controller
- [ ] Materials and animated textures
- [ ] Camera and screen-effect hooks (opt-in)

## 0.5.0 — Animation integration
- [ ] Animation controller abstractions
- [ ] GeckoLib adapter (after exact artifact verification)
- [ ] Player Animator adapter (after exact artifact verification)
- [ ] Sync markers between animation and VFX

## 0.6.0 — Power framework
- [ ] Ability definitions and registration API
- [ ] Costs, cooldowns and activation validation
- [ ] Server-authoritative activation lifecycle
- [ ] Example ability consumed by a separate test module

## 0.7.0 — Multiplayer and performance
- [ ] Validated network packets
- [ ] Server-authoritative effect events
- [ ] Distance culling and LOD
- [ ] Quality profiles and budgets

## 1.0.0 — Stable API
- [ ] API documentation
- [ ] Compatibility tests with consuming mods
- [ ] Dedicated-server test matrix
- [ ] Versioning and migration policy
