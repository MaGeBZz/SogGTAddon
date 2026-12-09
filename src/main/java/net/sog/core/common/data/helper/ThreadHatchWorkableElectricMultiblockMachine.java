package net.sog.core.common.data.helper;

import com.gregtechceu.gtceu.api.capability.recipe.FluidRecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.ItemRecipeCapability;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.TickableSubscription;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderFluidIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderIngredient;

import com.lowdragmc.lowdraglib.syncdata.annotation.Persisted;
import com.lowdragmc.lowdraglib.syncdata.field.ManagedFieldHolder;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.sog.core.common.machine.threadhatches.ThreadColors;
import net.sog.core.common.machine.threadhatches.ThreadHatchPartMachine;
import net.sog.core.common.machine.threadhatches.ThreadSlot;
import net.sog.core.common.machine.threadhatches.ThreadSystem;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class ThreadHatchWorkableElectricMultiblockMachine extends WorkableElectricMultiblockMachine {

    protected static final ManagedFieldHolder MANAGED_FIELD_HOLDER = new ManagedFieldHolder(
            ThreadHatchWorkableElectricMultiblockMachine.class,
            WorkableElectricMultiblockMachine.MANAGED_FIELD_HOLDER);

    private final ThreadSlot[] threadSlots = ThreadSystem.newSlots();

    @Persisted
    private final String[] threadRecipeIds = emptyRecipeIds();

    @Persisted
    private final int[] threadProgress = new int[ThreadSystem.MAX_THREADS];

    @Persisted
    private final int[] threadDuration = new int[ThreadSystem.MAX_THREADS];

    private boolean hasThreadHatch = false;

    private long threadEUt = 0;

    @Nullable
    private TickableSubscription threadSubs;

    public ThreadHatchWorkableElectricMultiblockMachine(IMachineBlockEntity holder) {
        super(holder);
    }

    private static String[] emptyRecipeIds() {
        String[] ids = new String[ThreadSystem.MAX_THREADS];
        Arrays.fill(ids, "");
        return ids;
    }

    @Override
    @NotNull
    public ManagedFieldHolder getFieldHolder() {
        return MANAGED_FIELD_HOLDER;
    }

    @Override
    public void onLoad() {
        super.onLoad();

        if (getLevel() instanceof ServerLevel serverLevel) {
            threadSubs = subscribeServerTick(threadSubs, this::tickThreads);
            restoreThreadSlots(serverLevel);
        }
    }

    private void restoreThreadSlots(ServerLevel level) {
        var recipeManager = level.getServer().getRecipeManager();

        for (int i = 0; i < ThreadSystem.MAX_THREADS; i++) {
            String id = threadRecipeIds[i];

            if (id.isEmpty()) continue;

            int slot = i;

            recipeManager.byKey(new ResourceLocation(id)).ifPresent(recipe -> {
                if (recipe instanceof GTRecipe gtRecipe) {
                    threadSlots[slot].restore(
                            gtRecipe,
                            threadProgress[slot],
                            threadDuration[slot]);
                }
            });
        }
    }

    @Override
    public void onUnload() {
        super.onUnload();

        if (threadSubs != null) {
            threadSubs.unsubscribe();
            threadSubs = null;
        }
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        setHasThreadHatch(ThreadSystem.findHatch(this) != null);
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        setHasThreadHatch(false);
    }

    private void setHasThreadHatch(boolean value) {
        if (hasThreadHatch == value) return;

        hasThreadHatch = value;
        getRecipeLogic().updateTickSubscription();
    }

    @Override
    public boolean isRecipeLogicAvailable() {
        return !hasThreadHatch;
    }

    private void tickThreads() {
        if (!hasThreadHatch || !isFormed()) return;

        ThreadHatchPartMachine hatch = ThreadSystem.findHatch(this);

        if (hatch == null) {
            setHasThreadHatch(false);
            return;
        }

        threadEUt = ThreadSystem.tick(
                this,
                getRecipeLogic(),
                threadSlots,
                hatch.getMaxThreads());

        for (int i = 0; i < ThreadSystem.MAX_THREADS; i++) {
            ThreadSlot slot = threadSlots[i];

            threadRecipeIds[i] = slot.recipe == null ? "" : slot.recipe.id.toString();

            threadProgress[i] = slot.progress;
            threadDuration[i] = slot.duration;
        }
    }

    @Override
    public void addDisplayText(List<Component> textList) {
        super.addDisplayText(textList);

        if (!hasThreadHatch) return;

        boolean any = false;

        for (int i = 0; i < threadSlots.length; i++) {
            ThreadSlot slot = threadSlots[i];

            if (slot.recipe == null) continue;

            any = true;

            int color = ThreadColors.get(i) & 0xFFFFFF;

            // Thread name
            Component threadLine = Component.literal(
                    "Thread " + (i + 1) + ": ")
                    .withStyle(style -> style.withColor(TextColor.fromRgb(color)))
                    .append(describeRecipe(slot.recipe));

            textList.add(threadLine);

            // Production rate
            Component rateLine = Component.literal(
                    "    " + describeProductionRate(slot.recipe))
                    .withStyle(ChatFormatting.GRAY);

            textList.add(rateLine);
        }

        if (!any) {
            textList.add(
                    Component.literal("Threads: idle")
                            .withStyle(ChatFormatting.GRAY));
        }
    }

    private static Component describeRecipe(GTRecipe recipe) {
        for (var item : recipe.getOutputContents(ItemRecipeCapability.CAP)) {
            ItemStack[] stacks = item.content instanceof IntProviderIngredient provider ?
                    provider.getInner().getItems() :
                    ItemRecipeCapability.CAP.of(item.content).getItems();

            if (stacks.length > 0 && !stacks[0].isEmpty()) {
                return stacks[0].getHoverName();
            }
        }

        for (var fluid : recipe.getOutputContents(FluidRecipeCapability.CAP)) {
            FluidStack[] stacks = fluid.content instanceof IntProviderFluidIngredient provider ?
                    provider.getInner().getStacks() :
                    FluidRecipeCapability.CAP.of(fluid.content).getStacks();

            if (stacks.length > 0 && !stacks[0].isEmpty()) {
                return stacks[0].getDisplayName();
            }
        }

        return Component.literal(recipe.id.toString());
    }

    private static String describeProductionRate(GTRecipe recipe) {
        // Item outputs
        for (var item : recipe.getOutputContents(ItemRecipeCapability.CAP)) {
            ItemStack[] stacks = item.content instanceof IntProviderIngredient provider ?
                    provider.getInner().getItems() :
                    ItemRecipeCapability.CAP.of(item.content).getItems();

            if (stacks.length > 0 && !stacks[0].isEmpty()) {
                ItemStack stack = stacks[0];

                double rate = stack.getCount() / (double) recipe.duration;

                return formatRate(rate) + " /t";
            }
        }

        // Fluid outputs
        for (var fluid : recipe.getOutputContents(FluidRecipeCapability.CAP)) {
            FluidStack[] stacks = fluid.content instanceof IntProviderFluidIngredient provider ?
                    provider.getInner().getStacks() :
                    FluidRecipeCapability.CAP.of(fluid.content).getStacks();

            if (stacks.length > 0 && !stacks[0].isEmpty()) {
                FluidStack stack = stacks[0];

                double rate = stack.getAmount() / (double) recipe.duration;

                return formatRate(rate) + " mB/t";
            }
        }

        return "0/t";
    }

    private static String formatRate(double rate) {
        if (rate == Math.floor(rate)) {
            return String.valueOf((long) rate);
        }

        return String.format("%.3f", rate);
    }

    public boolean hasThreadHatch() {
        return hasThreadHatch;
    }

    public long getThreadEUt() {
        return threadEUt;
    }

    public ThreadSlot[] getThreadSlots() {
        return threadSlots;
    }
}
