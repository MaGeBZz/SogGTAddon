package net.sog.core.common.machine.threadhatches;

import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.multiblock.part.TieredPartMachine;

public class ThreadHatchPartMachine extends TieredPartMachine {

    private final int maxThreads;

    public ThreadHatchPartMachine(IMachineBlockEntity holder, int tier) {
        super(holder, tier);
        this.maxThreads = ThreadHatch.maxThreadsForTier(tier);
    }

    public int getMaxThreads() {
        return maxThreads;
    }
}
