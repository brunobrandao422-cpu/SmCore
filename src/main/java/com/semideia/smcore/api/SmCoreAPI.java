package com.semideia.smcore.api;

import com.semideia.smcore.api.effect.SmEffectManager;

/** Stable entry point for other mods integrating with SmCore. */
public final class SmCoreAPI {
    private static final SmEffectManager EFFECTS = new SmEffectManager();

    private SmCoreAPI() { }

    public static SmEffectManager effects() {
        return EFFECTS;
    }
}
