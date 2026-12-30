package com.semideia.smcore.api;

import com.semideia.smcore.api.effect.SmEffectManager;
import com.semideia.smcore.api.vfx.SmVfxManager;

/** Stable entry point for other mods integrating with SmCore. */
public final class SmCoreAPI {
    private static final SmEffectManager EFFECTS = new SmEffectManager();
    private static final SmVfxManager VFX = new SmVfxManager();

    private SmCoreAPI() { }

    public static SmEffectManager effects() {
        return EFFECTS;
    }

    /** Server-side API for dispatching client-rendered visual events. */
    public static SmVfxManager vfx() {
        return VFX;
    }
}
