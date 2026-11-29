package com.swacky.example.common.init;

import com.swacky.example.common.ExampleMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ExampleItemKeys {
    public static final ResourceKey<Item> EXAMPLE = ResourceKey.create(Registries.ITEM, ExampleMain.id("example"));

    public static void init() {}
}
