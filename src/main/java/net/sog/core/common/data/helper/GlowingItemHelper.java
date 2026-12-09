package net.sog.core.common.data.helper;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class GlowingItemHelper extends Item {

    public GlowingItemHelper(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
