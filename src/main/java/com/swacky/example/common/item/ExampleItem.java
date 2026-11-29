package com.swacky.example.common.item;

import com.swacky.ohmega.api.common.item.AccessoryContext;
import com.swacky.ohmega.api.common.item.IAccessory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

// For items whose classes you have write access to, implement IAccessory as like this one
public final class ExampleItem extends Item implements IAccessory {
    public ExampleItem(Properties properties) {
        super(properties);
    }

    @Override
    public void onEquip(@NonNull LivingEntity entity, @NonNull ItemStack stack, @NonNull AccessoryContext context) {
        System.out.println("Hello from our example accessory item!");
    }

    @SuppressWarnings("resource")
    @Override
    public boolean onKeybindUse(@NonNull Player player, @NonNull ItemStack stack) {
        Level level = player.level();

        level.setBlock(player.blockPosition().below(), Blocks.AMETHYST_BLOCK.defaultBlockState(), 0);
        return true;
    }
}
