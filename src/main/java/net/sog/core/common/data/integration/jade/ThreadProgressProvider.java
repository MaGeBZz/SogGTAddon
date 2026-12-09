package net.sog.core.common.data.integration.jade;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.recipe.FluidRecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.ItemRecipeCapability;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.ingredient.FluidIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderFluidIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.SizedIngredient;
import com.gregtechceu.gtceu.client.util.TooltipHelper;
import com.gregtechceu.gtceu.integration.jade.GTElementHelper;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;
import net.sog.core.common.data.helper.ThreadHatchCoilMachine;
import net.sog.core.common.machine.threadhatches.ThreadColors;
import net.sog.core.common.machine.threadhatches.ThreadSlot;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.fluid.JadeFluidObject;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElementHelper;
import snownee.jade.util.FluidTextHelper;

import java.util.ArrayList;
import java.util.List;

public class ThreadProgressProvider
                                    implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {

    private static final String THREADS = "sogcore_threads";

    @Override
    public void appendServerData(CompoundTag tag, BlockAccessor accessor) {
        if (!(accessor.getBlockEntity() instanceof MetaMachineBlockEntity blockEntity)) {
            return;
        }

        if (!(blockEntity.getMetaMachine() instanceof ThreadHatchCoilMachine machine) || !machine.hasThreadHatch()) {
            return;
        }

        long euT = machine.getThreadEUt();

        if (euT > 0) {
            tag.putLong("sogcore_thread_eut", euT);
            tag.putLong("sogcore_thread_voltage",
                    machine.getDisplayRecipeVoltage());
        }

        ThreadSlot[] slots = machine.getThreadSlots();
        ListTag list = new ListTag();

        for (int i = 0; i < slots.length; i++) {
            GTRecipe recipe = slots[i].recipe;

            if (recipe == null) {
                continue;
            }

            CompoundTag entry = new CompoundTag();

            // Keep the real thread slot index so its color stays consistent.
            entry.putInt("slot", i);
            entry.putInt("progress", slots[i].progress);
            entry.putInt("duration", slots[i].duration);

            writeOutputs(entry, recipe);
            list.add(entry);
        }

        if (!list.isEmpty()) {
            tag.put(THREADS, list);
        }
    }

    private static void writeOutputs(CompoundTag entry, GTRecipe recipe) {
        ListTag itemTags = new ListTag();

        for (var item : recipe.getOutputContents(ItemRecipeCapability.CAP)) {
            CompoundTag itemTag;

            if (item.content instanceof IntProviderIngredient provider) {
                itemTag = (CompoundTag) JsonOps.INSTANCE.convertTo(
                        NbtOps.INSTANCE, provider.toJson());
            } else {
                var stacks = ItemRecipeCapability.CAP.of(item.content).getItems();

                if (stacks.length == 0 || stacks[0].isEmpty()) {
                    continue;
                }

                itemTag = new CompoundTag();
                GTUtil.saveItemStack(stacks[0], itemTag);
            }

            itemTags.add(itemTag);
        }

        if (!itemTags.isEmpty()) {
            entry.put("items", itemTags);
        }

        ListTag fluidTags = new ListTag();

        for (var fluid : recipe.getOutputContents(FluidRecipeCapability.CAP)) {
            CompoundTag fluidTag;

            if (fluid.content instanceof IntProviderFluidIngredient provider) {
                fluidTag = provider.toNBT();
            } else {
                var stacks = FluidRecipeCapability.CAP.of(fluid.content).getStacks();

                if (stacks.length == 0 || stacks[0].isEmpty()) {
                    continue;
                }

                fluidTag = new CompoundTag();
                stacks[0].writeToNBT(fluidTag);
            }

            fluidTags.add(fluidTag);
        }

        if (!fluidTags.isEmpty()) {
            entry.put("fluids", fluidTags);
        }
    }

    @Override
    public void appendTooltip(
                              ITooltip tooltip,
                              BlockAccessor accessor,
                              IPluginConfig config) {
        CompoundTag data = accessor.getServerData();

        if (!data.contains(THREADS)) {
            return;
        }

        // Shared energy usage is displayed only once.
        appendEnergyTooltip(tooltip, data);

        ListTag list = data.getList(THREADS, Tag.TAG_COMPOUND);

        if (list.isEmpty()) {
            return;
        }

        // Four threads are displayed on each page.
        int page = ThreadHatchSelection.getPage(
                accessor.getPosition(),
                list.size());

        int start = page * 4;
        int end = Math.min(start + 4, list.size());

        for (int i = start; i < end; i++) {
            CompoundTag entry = list.getCompound(i);

            int slot = entry.getInt("slot");
            int progress = entry.getInt("progress");
            int duration = entry.getInt("duration");

            // Thread name in its matching color.
            tooltip.add(Component.literal("Thread " + (slot + 1))
                    .withStyle(style -> style.withColor(ThreadColors.get(slot))));

            if (duration > 0) {
                Component text = duration < 20 ? Component.translatable(
                        "gtceu.jade.progress_tick", progress, duration) :
                        Component.translatable(
                                "gtceu.jade.progress_sec",
                                Math.round(progress / 20.0F),
                                Math.round(duration / 20.0F));

                tooltip.add(tooltip.getElementHelper().progress(
                        (float) progress / duration,
                        text,
                        tooltip.getElementHelper()
                                .progressStyle()
                                .color(ThreadColors.get(slot))
                                .textColor(-1),
                        Util.make(BoxStyle.DEFAULT,
                                style -> style.borderColor = 0xFF555555),
                        true));
            }

            // Show this thread's outputs.
            appendOutputTooltip(tooltip, entry);
        }

        // Navigation hint, shown only when multiple pages exist.
        int pageCount = (list.size() + 3) / 4;

        if (pageCount > 1) {
            tooltip.add(Component.literal(
                    "Ctrl + Scroll Wheel | Page " + (page + 1) + "/" + pageCount)
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    private static void appendEnergyTooltip(
                                            ITooltip tooltip,
                                            CompoundTag data) {
        if (!data.contains("sogcore_thread_eut")) {
            return;
        }

        long euT = data.getLong("sogcore_thread_eut");
        long voltage = data.getLong("sogcore_thread_voltage");

        if (euT <= 0 || voltage <= 0) {
            return;
        }

        int tier = GTUtil.getTierByVoltage(voltage);
        float minAmperage = (float) euT / voltage;

        MutableComponent text = Component
                .translatable(
                        "gtceu.jade.amperage_use",
                        FormattingUtil.formatNumber2Places(minAmperage))
                .withStyle(ChatFormatting.RED)
                .append(Component.translatable("gtceu.jade.at")
                        .withStyle(ChatFormatting.GREEN));

        if (tier < GTValues.TIER_COUNT) {
            text = text.append(Component.literal(GTValues.VNF[tier])
                    .withStyle(style -> style.withColor(GTValues.VC[tier])));
        } else {
            int speed = Mth.clamp(
                    tier - GTValues.TIER_COUNT - 1,
                    0,
                    GTValues.TIER_COUNT);

            text = text.append(Component.literal("MAX")
                    .withStyle(style -> style.withColor(TooltipHelper.rainbowColor(speed)))
                    .append(Component.literal("+")
                            .withStyle(style -> style.withColor(GTValues.VC[speed]))
                            .append(FormattingUtil.formatNumbers(speed))));
        }

        text.append(Component.translatable(
                "gtceu.universal.padded_parentheses",
                Component.translatable(
                        "gtceu.recipe.eu.total",
                        FormattingUtil.formatNumbers(euT))
                        .withStyle(ChatFormatting.WHITE))
                .withStyle(ChatFormatting.WHITE));

        tooltip.add(Component.translatable("gtceu.top.energy_consumption")
                .append(" ")
                .append(text));
    }

    private static void appendOutputTooltip(
                                            ITooltip tooltip,
                                            CompoundTag entry) {
        List<Ingredient> outputItems = new ArrayList<>();

        if (entry.contains("items", Tag.TAG_LIST)) {
            for (Tag t : entry.getList("items", Tag.TAG_COMPOUND)) {
                if (!(t instanceof CompoundTag itemTag)) {
                    continue;
                }

                if (itemTag.contains("count_provider")) {
                    outputItems.add(IntProviderIngredient.SERIALIZER.parse(
                            (JsonObject) NbtOps.INSTANCE.convertTo(
                                    JsonOps.INSTANCE, itemTag)));
                } else {
                    var stack = GTUtil.loadItemStack(itemTag);

                    if (!stack.isEmpty()) {
                        outputItems.add(SizedIngredient.create(stack));
                    }
                }
            }
        }

        List<FluidIngredient> outputFluids = new ArrayList<>();

        if (entry.contains("fluids", Tag.TAG_LIST)) {
            for (Tag t : entry.getList("fluids", Tag.TAG_COMPOUND)) {
                if (!(t instanceof CompoundTag fluidTag)) {
                    continue;
                }

                if (fluidTag.contains("count_provider")) {
                    outputFluids.add(
                            IntProviderFluidIngredient.fromNBT(fluidTag));
                } else {
                    var stack = FluidStack.loadFluidStackFromNBT(fluidTag);

                    if (!stack.isEmpty()) {
                        outputFluids.add(FluidIngredient.of(stack));
                    }
                }
            }
        }

        if (outputItems.isEmpty() && outputFluids.isEmpty()) {
            return;
        }

        tooltip.add(Component.translatable("gtceu.top.recipe_output"));

        addItemTooltips(tooltip, outputItems);
        addFluidTooltips(tooltip, outputFluids);
    }

    private static void addItemTooltips(
                                        ITooltip tooltip,
                                        List<Ingredient> outputItems) {
        IElementHelper helper = tooltip.getElementHelper();

        for (Ingredient itemOutput : outputItems) {
            if (itemOutput == null || itemOutput.isEmpty()) {
                continue;
            }

            ItemStack item;
            MutableComponent text = CommonComponents.space();

            if (itemOutput instanceof IntProviderIngredient provider) {
                item = provider.getInner().getItems()[0];

                text = text.append(Component.translatable(
                        "gtceu.gui.content.range",
                        String.valueOf(
                                provider.getCountProvider().getMinValue()),
                        String.valueOf(
                                provider.getCountProvider().getMaxValue())));
            } else {
                item = itemOutput.getItems()[0];

                text.append(String.valueOf(item.getCount()));
                item.setCount(1);
            }

            text.append(Component.translatable(
                    "gtceu.gui.content.times_item",
                    item.getDisplayName().copy()
                            .withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.WHITE));

            tooltip.add(helper.smallItem(item));
            tooltip.append(text);
        }
    }

    private static void addFluidTooltips(
                                         ITooltip tooltip,
                                         List<FluidIngredient> outputFluids) {
        for (FluidIngredient fluidOutput : outputFluids) {
            if (fluidOutput == null || fluidOutput.isEmpty()) {
                continue;
            }

            FluidStack stack;
            MutableComponent text = CommonComponents.space();

            if (fluidOutput instanceof IntProviderFluidIngredient provider) {
                stack = provider.getInner().getStacks()[0];

                text.append(Component.translatable(
                        "gtceu.gui.content.range",
                        FluidTextHelper.getUnicodeMillibuckets(
                                provider.getCountProvider().getMinValue(), true),
                        FluidTextHelper.getUnicodeMillibuckets(
                                provider.getCountProvider().getMaxValue(), true)));
            } else {
                stack = fluidOutput.getStacks()[0];

                text.append(FluidTextHelper.getUnicodeMillibuckets(
                        stack.getAmount(), true));
            }

            text.append(CommonComponents.space())
                    .append(ComponentUtils.wrapInSquareBrackets(
                            stack.getDisplayName())
                            .withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.WHITE);

            tooltip.add(GTElementHelper.smallFluid(
                    JadeFluidObject.of(stack.getFluid(), stack.getAmount())));
            tooltip.append(text);
        }
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation("soggtaddon", "thread_progress");
    }
}
