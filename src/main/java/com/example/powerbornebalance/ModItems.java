package com.example.powerbornebalance;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    // Balance token: consuming this item grants a temporary boss duel effect.
    public static final Item BOSS_SIGIL = register("boss_sigil", new Item.Properties());

    // Unique weapon: the webbed blade, a balanced alternative to superpowers.
    public static final Item WEBBED_BLADE = register("webbed_blade", new WebbedBladeProperties());

    private ModItems() {
    }

    private static class WebbedBladeProperties extends Item.Properties {
        WebbedBladeProperties() {
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(PowerborneBalanceMod.MOD_ID, "webbed_blade"));
            setId(key);
        }
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PowerborneBalanceMod.MOD_ID, name));
        Item item = new Item(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(BOSS_SIGIL));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> output.accept(WEBBED_BLADE));
    }
}
