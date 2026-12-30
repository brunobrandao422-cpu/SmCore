package com.semideia.smcore;

import com.semideia.smcore.api.SmCoreAPI;
import com.semideia.smcore.api.effect.SmEffectDefinition;
import com.semideia.smcore.command.SmCoreCommands;
import com.semideia.smcore.network.SmVfxNetwork;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SmCore.MOD_ID)
public final class SmCore {
    public static final String MOD_ID = "smcore";
    public static final String VERSION = "0.2.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public SmCore(IEventBus modEventBus) {
        registerBuiltinEffects();
        modEventBus.addListener(SmVfxNetwork::register);
        NeoForge.EVENT_BUS.addListener(SmCore::onServerTick);
        NeoForge.EVENT_BUS.addListener(SmCoreCommands::register);
        LOGGER.info("SmCore {} initialized. Registered effect definitions: {}",
                VERSION, SmCoreAPI.effects().registeredDefinitionCount());
    }

    private static void registerBuiltinEffects() {
        SmCoreAPI.effects().register(new SmEffectDefinition(
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "demo_rune_ring"), 80, 8));
    }

    private static void onServerTick(ServerTickEvent.Post event) {
        SmCoreAPI.effects().tick();
    }
}
