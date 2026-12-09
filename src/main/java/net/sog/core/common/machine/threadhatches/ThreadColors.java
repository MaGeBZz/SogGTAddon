package net.sog.core.common.machine.threadhatches;

public class ThreadColors {

    private static final int[] PALETTE = {
            0xFF4CBB17, // green
            0xFF1C9EE0, // blue
            0xFFE0A41C, // orange
            0xFFC2185B, // magenta
            0xFF8E44AD, // purple
            0xFF16A085, // teal
            0xFFE74C3C, // red-orange
            0xFFF1C40F, // yellow
    };

    private ThreadColors() {}

    public static int get(int slotIndex) {
        return PALETTE[slotIndex % PALETTE.length];
    }
}
