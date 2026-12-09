package net.sog.core.common.data.integration.jade;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.pattern.BlockPattern;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.pattern.error.PatternError;
import com.gregtechceu.gtceu.api.pattern.error.SinglePredicateError;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.sog.core.client.renderer.MultiblockErrorHighlightRenderer;
import net.sog.core.sogcore;

import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;

public class MultiblockErrorProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {

    private static final String ERROR_POS = "sogcore_error_pos";
    private static final String ERROR_MSG = "sogcore_error_msg";
    private static final String ERROR_CANDIDATES = "sogcore_error_candidates";
    private static final String ERROR_COUNT = "sogcore_error_count";
    private static final String ERROR_PER_LAYER = "sogcore_error_per_layer";

    @Override
    public void appendServerData(CompoundTag tag, BlockAccessor accessor) {
        if (!(accessor.getBlockEntity() instanceof MetaMachineBlockEntity blockEntity)) return;
        if (!(blockEntity.getMetaMachine() instanceof IMultiController controller) || controller.isFormed()) {
            return;
        }

        PatternError error = checkNonFlippedPattern(controller);

        if (error == null ||
                error == MultiblockState.UNINIT_ERROR ||
                error == MultiblockState.UNLOAD_ERROR) {
            return;
        }

        List<String> candidates = getCandidateNames(error);

        if (candidates.isEmpty()) {
            candidates.add("?");
        }

        ListTag candidateList = new ListTag();

        for (String candidate : candidates) {
            candidateList.add(StringTag.valueOf(candidate));
        }

        tag.put(ERROR_CANDIDATES, candidateList);

        if (error instanceof SinglePredicateError single &&
                (single.type == 1 || single.type == 3)) {

            boolean perLayer = single.type == 3;
            int needed = perLayer ? single.predicate.minLayerCount : single.predicate.minCount;

            tag.putInt(ERROR_COUNT, needed);
            tag.putBoolean(ERROR_PER_LAYER, perLayer);
        }

        if (error.getPos() != null) {
            tag.putLong(ERROR_POS, error.getPos().asLong());
        }

        tag.putBoolean(ERROR_MSG, true);
    }

    private static PatternError checkNonFlippedPattern(IMultiController controller) {
        BlockPattern pattern = controller.getPattern();

        if (pattern == null) {
            return null;
        }

        Lock lock = controller.getPatternLock();
        lock.lock();

        try {
            MultiblockState state = controller.getMultiblockState();

            BlockPos centerPos = controller.self().getPos();
            Direction frontFacing = controller.self().getFrontFacing();
            Direction upwardsFacing = controller.self().getUpwardsFacing();

            pattern.checkPatternAt(
                    state,
                    centerPos,
                    frontFacing,
                    upwardsFacing,
                    false,
                    false);

            return state.error;
        } finally {
            lock.unlock();
        }
    }

    private static List<String> getCandidateNames(PatternError error) {
        List<String> names = new ArrayList<>();

        for (List<ItemStack> candidates : error.getCandidates()) {
            if (candidates.isEmpty()) {
                continue;
            }

            String name = candidates.get(0)
                    .getDisplayName()
                    .getString()
                    .strip();

            name = normalizeComponentName(name);

            if (!name.isEmpty()) {
                names.add(name);
            }
        }

        return names;
    }

    private static String normalizeComponentName(String name) {
        if (name.startsWith("[") && name.endsWith("]")) {
            name = name.substring(1, name.length() - 1).strip();
        }

        if (name.contains("Steam Input Hatch")) {
            return "Steam Input Hatch";
        }

        if (name.contains("Huge Input Dual Hatch") ||
                name.contains("Huge Dual Input Hatch") ||
                name.contains("Dual Input Hatch")) {
            return "Input Bus";
        }

        if (name.contains("Input Hatch")) {
            return "Input Hatch";
        }

        if (name.contains("Output Hatch")) {
            return "Output Hatch";
        }

        if (name.contains("Energy Hatch")) {
            return "Energy Hatch";
        }

        if (name.contains("Maintenance Hatch")) {
            return "Maintenance Hatch";
        }

        if (name.contains("Parallel Control Hatch")) {
            return "Parallel Control Hatch";
        }

        if (name.contains("Input Bus")) {
            return "Input Bus";
        }

        if (name.contains("Output Bus")) {
            return "Output Bus";
        }

        if (name.contains("Item Input Bus")) {
            return "Input Bus";
        }

        if (name.contains("Item Output Bus")) {
            return "Output Bus";
        }

        return name;
    }

    @Override
    public void appendTooltip(
                              ITooltip tooltip,
                              BlockAccessor accessor,
                              IPluginConfig config) {
        CompoundTag data = accessor.getServerData();

        if (!data.contains(ERROR_MSG)) {
            return;
        }

        if (data.contains(ERROR_CANDIDATES, 9)) {
            ListTag candidateList = data.getList(ERROR_CANDIDATES, 8);

            tooltip.add(
                    Component.literal("Missing")
                            .withStyle(ChatFormatting.GRAY));

            for (int i = 0; i < candidateList.size(); i++) {
                String name = candidateList.getString(i);

                String text = "  " + name;

                if (data.contains(ERROR_COUNT)) {
                    int needed = data.getInt(ERROR_COUNT);
                    boolean perLayer = data.getBoolean(ERROR_PER_LAYER);

                    String scope = perLayer ? "(need " + needed + " per layer in Multiblock)" :
                            "(need " + needed + " in Multiblock)";

                    text += " " + scope;
                }

                tooltip.add(
                        Component.literal(text)
                                .withStyle(ChatFormatting.GRAY));
            }
        }

        if (data.contains(ERROR_POS)) {
            BlockPos pos = BlockPos.of(data.getLong(ERROR_POS));

            tooltip.add(
                    Component.literal(
                            String.format(
                                    "at (%d, %d, %d)",
                                    pos.getX(),
                                    pos.getY(),
                                    pos.getZ()))
                            .withStyle(ChatFormatting.GRAY));

            MultiblockErrorHighlightRenderer.highlight(pos);
        }
    }

    @Override
    public ResourceLocation getUid() {
        return sogcore.id("multiblock_error");
    }
}
