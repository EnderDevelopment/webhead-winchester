package com.example.powerbornebalance;

import net.fabricmc.api.ModInitializer;

public class PowerborneBalanceMod implements ModInitializer {
    public static final String MOD_ID = "powerbornebalance";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
