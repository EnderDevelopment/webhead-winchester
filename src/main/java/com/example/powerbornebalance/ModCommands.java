package com.example.powerbornebalance;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("balance").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Powerborne Balance active: powers and unique weapons are tuned for equal strength."), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
