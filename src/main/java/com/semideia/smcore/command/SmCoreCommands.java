package com.semideia.smcore.command;

import com.semideia.smcore.SmCore;
import com.semideia.smcore.api.SmCoreAPI;
import com.semideia.smcore.vfx.SmDemoEffects;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class SmCoreCommands {
    private SmCoreCommands() { }

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("smcore")
                .then(Commands.literal("status").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "SmCore " + SmCore.VERSION
                                    + " | effect definitions: " + SmCoreAPI.effects().registeredDefinitionCount()
                                    + " | active instances: " + SmCoreAPI.effects().activeInstanceCount()), false);
                    return 1;
                }))
                .then(Commands.literal("demo").executes(context -> {
                    var player = context.getSource().getPlayerOrException();
                    var effectId = ResourceLocation.fromNamespaceAndPath(SmCore.MOD_ID, "demo_rune_ring");
                    try {
                        var instanceId = SmCoreAPI.effects().play(effectId);
                        SmDemoEffects.spawnRuneRing(player.serverLevel(), player.position().add(0.0, 0.15, 0.0), 3.0, 64);
                        context.getSource().sendSuccess(
                                () -> Component.literal("SmCore particle demo spawned. Runtime ID: " + instanceId), false);
                        return 1;
                    } catch (IllegalStateException exception) {
                        context.getSource().sendFailure(Component.literal(exception.getMessage()));
                        return 0;
                    }
                }))
                .then(Commands.literal("vfx").executes(context -> {
                    var player = context.getSource().getPlayerOrException();
                    try {
                        SmCoreAPI.vfx().playRing(
                                player.serverLevel(),
                                player.position().add(0.0, 0.08, 0.0),
                                3.4F, 50, 0xFF4CFFB8, 72, 64.0);
                        context.getSource().sendSuccess(
                                () -> Component.literal("SmCore 0.2.0 custom VFX ring sent to nearby clients."), false);
                        return 1;
                    } catch (IllegalArgumentException exception) {
                        context.getSource().sendFailure(Component.literal(exception.getMessage()));
                        return 0;
                    }
                })));
    }
}
