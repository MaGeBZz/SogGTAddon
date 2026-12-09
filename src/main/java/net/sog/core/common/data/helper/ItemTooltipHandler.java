package net.sog.core.common.data.helper;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sog.core.common.data.items.SoGItems;

import com.mojang.datafixers.util.Either;

@Mod.EventBusSubscriber(
                        modid = "soggtaddon",
                        value = Dist.CLIENT,
                        bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ItemTooltipHandler {

    @SubscribeEvent
    public static void onTooltip(RenderTooltipEvent.GatherComponents event) {
        ItemStack stack = event.getItemStack();

        String tooltip = SoGItems.getTooltip(
                net.minecraft.core.registries.BuiltInRegistries.ITEM
                        .getKey(stack.getItem()));

        if (tooltip != null && !tooltip.isBlank()) {
            event.getTooltipElements().add(
                    Either.left(Component.literal(tooltip)));
        }
    }
}
