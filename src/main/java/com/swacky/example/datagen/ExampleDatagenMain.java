package com.swacky.example.datagen;

import com.swacky.example.datagen.client.ExampleEnUsProvider;
import com.swacky.example.datagen.server.ExampleAccessoryTypeProvider;
import com.swacky.example.datagen.server.ExampleTagsProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jspecify.annotations.NonNull;

public final class ExampleDatagenMain implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        // Client
        pack.addProvider(ExampleEnUsProvider::new);

        // Server
        pack.addProvider((FabricDataGenerator.Pack.Factory<ExampleAccessoryTypeProvider>) ExampleAccessoryTypeProvider::new);
        pack.addProvider(ExampleTagsProvider::new);
    }
}
