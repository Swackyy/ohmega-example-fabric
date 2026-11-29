package com.swacky.example.datagen.client;

import com.swacky.example.common.ExampleMain;
import com.swacky.example.common.init.ExampleItems;
import com.swacky.ohmega.api.datagen.client.OhmegaLangHelper;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public final class ExampleEnUsProvider extends FabricLanguageProvider {
    public ExampleEnUsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "en_us", lookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, ExampleMain.MODID);

        builder.add(ExampleItems.EXAMPLE, "Example Item");
        helper.addType("example", "Example");
    }
}
