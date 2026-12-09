package net.sog.core.client.threadhatch;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sog.core.common.data.helper.ThreadHatchCoilMachine;
import net.sog.core.common.data.integration.jade.ThreadHatchSelection;
import net.sog.core.sogcore;

@Mod.EventBusSubscriber(
                        modid = sogcore.MOD_ID,
                        bus = Mod.EventBusSubscriber.Bus.FORGE,
                        value = net.minecraftforge.api.distmarker.Dist.CLIENT)
public class ThreadHatchScrollHandler {

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.level == null) return;
        if (minecraft.screen != null) return;
        if (!net.minecraft.client.gui.screens.Screen.hasControlDown()) return;

        if (!(minecraft.hitResult instanceof BlockHitResult hit)) return;
        BlockEntity blockEntity = minecraft.level.getBlockEntity(hit.getBlockPos());

        if (!(blockEntity instanceof MetaMachineBlockEntity machineEntity)) return;

        if (!(machineEntity.getMetaMachine() instanceof ThreadHatchCoilMachine machine)) return;

        int direction = event.getScrollDelta() < 0 ? 1 : -1;

        ThreadHatchSelection.scroll(hit.getBlockPos(), direction);

        event.setCanceled(true);
    }
}
