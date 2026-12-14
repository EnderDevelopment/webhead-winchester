package com.example.powerbornebalance;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                handler.getPlayer().sendSystemMessage(Component.literal(
                        "Welcome! Powerborne Balance: immersive boss duels and fair power vs. weapon combat.")));
    }
}
