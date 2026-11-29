package com.swacky.example.datagen.server;

import com.swacky.example.common.ExampleMain;
import com.swacky.ohmega.api.common.accessorytype.AccessoryType;
import com.swacky.ohmega.api.datagen.server.AccessoryTypeProvider;
import net.minecraft.data.PackOutput;
import org.jspecify.annotations.NonNull;

// Registers a custom example accessory type
public final class ExampleAccessoryTypeProvider extends AccessoryTypeProvider {
    public ExampleAccessoryTypeProvider(@NonNull PackOutput output) {
        super(output, ExampleMain.MODID);
    }

    @Override
    protected void addTypes() {
        add("example", new AccessoryType.Builder()
                .defaultSlots(1)
                .hoverTextColour(0xffaaff)
                .slotPriority(1000));
    }
}
