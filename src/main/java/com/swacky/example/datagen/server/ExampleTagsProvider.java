package com.swacky.example.datagen.server;

import com.swacky.example.common.ExampleMain;
import com.swacky.example.common.init.ExampleItemKeys;
import com.swacky.ohmega.api.common.init.OhmegaTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

// Adds our custom accessory type's item tag to our example item
public final class ExampleTagsProvider extends FabricTagsProvider<Item> {
    public ExampleTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, Registries.ITEM, lookup);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider lookup) {
        builder(OhmegaTags.get(Identifier.fromNamespaceAndPath(ExampleMain.MODID, "example")))
                .add(ExampleItemKeys.EXAMPLE);
    }
}
