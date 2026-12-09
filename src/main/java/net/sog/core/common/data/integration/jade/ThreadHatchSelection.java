package net.sog.core.common.data.integration.jade;

import net.minecraft.core.BlockPos;

import java.util.HashMap;
import java.util.Map;

public final class ThreadHatchSelection {

    private static final Map<Long, Integer> SELECTIONS = new HashMap<>();

    private ThreadHatchSelection() {}

    public static void scroll(BlockPos pos, int direction) {
        long key = pos.asLong();

        SELECTIONS.merge(key, direction, Integer::sum);
    }

    public static int getSelection(BlockPos pos) {
        return SELECTIONS.getOrDefault(pos.asLong(), 0);
    }

    public static int getPage(BlockPos pos, int activeThreads) {
        if (activeThreads <= 0) {
            return 0;
        }

        int pageCount = (activeThreads + 3) / 4;

        return Math.floorMod(getSelection(pos), pageCount);
    }
}
