package com.swacky.example.common;

import com.swacky.example.common.init.ExampleItemKeys;
import com.swacky.example.common.init.ExampleItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public final class ExampleMain implements ModInitializer {
    public static final String MODID = "ohmega_example";

    @Override
    public void onInitialize() {
        ExampleItemKeys.init();
        ExampleItems.init();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
