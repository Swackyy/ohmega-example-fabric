package com.swacky.example.common.init;

import com.swacky.example.common.item.ExampleItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

@SuppressWarnings("SameParameterValue")
public final class ExampleItems {
    public static final Item EXAMPLE = register(ExampleItemKeys.EXAMPLE, ExampleItem::new);

    private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory) {
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    public static void init() {}
}
