package com.semideia.smcore.vfx;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

/** Server-safe proof of concept using deterministic vanilla particles. */
public final class SmDemoEffects {
    private SmDemoEffects() { }

    public static void spawnRuneRing(ServerLevel level, Vec3 center, double radius, int segments) {
        if (segments < 8 || segments > 256) throw new IllegalArgumentException("segments must be between 8 and 256");
        if (radius <= 0.0 || radius > 32.0) throw new IllegalArgumentException("radius must be in the range (0, 32]");
        spawnRing(level, center, radius, segments, ParticleTypes.END_ROD, 0.0);
        spawnRing(level, center.add(0.0, 0.18, 0.0), radius * 0.72, segments, ParticleTypes.PORTAL, Math.PI / segments);
        spawnRing(level, center.add(0.0, 0.36, 0.0), radius * 0.42, segments, ParticleTypes.ENCHANT, 0.0);
    }

    private static void spawnRing(ServerLevel level, Vec3 center, double radius, int segments,
                                  ParticleOptions particle, double angleOffset) {
        for (int i = 0; i < segments; i++) {
            double angle = (Math.PI * 2.0 * i / segments) + angleOffset;
            double x = center.x + Math.cos(angle) * radius;
            double z = center.z + Math.sin(angle) * radius;
            level.sendParticles(particle, x, center.y, z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }
}
