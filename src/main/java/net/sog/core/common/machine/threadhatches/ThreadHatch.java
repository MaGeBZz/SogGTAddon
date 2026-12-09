package net.sog.core.common.machine.threadhatches;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;

import net.sog.core.common.registry.SoGRegistration;
import net.sog.core.sogcore;

public class ThreadHatch {

    public static final PartAbility ABILITY = new PartAbility("thread_hatch");

    public static MachineDefinition[] MACHINES;

    public static int maxThreadsForTier(int tier) {
        return 2 << (tier - GTValues.UHV);
    }

    private static String threadName(int tier) {
        if (tier == GTValues.UHV) return "Ultra Thread Hatch";
        if (tier == GTValues.UEV) return "Mega Thread Hatch";
        if (tier == GTValues.UIV) return "Chaotic Thread Hatch";
        if (tier == GTValues.UXV) return "Cosmic Thread Hatch";
        if (tier == GTValues.OpV) return "Infinity Thread Hatch";
        return "Thread Hatch";
    }

    public static void registerMachine() {
        MACHINES = GTMachineUtils.registerTieredMachines(SoGRegistration.REGISTRATE, "thread_hatch",
                ThreadHatchPartMachine::new,
                (tier, builder) -> builder
                        .langValue(threadName(tier))
                        .rotationState(RotationState.ALL)
                        .abilities(ABILITY)
                        .modelProperty(GTMachineModelProperties.IS_FORMED, false)

                        .overlayTieredHullModel(sogcore
                                .id("block/machine/threadhatches/thread_hatch_" + GTValues.VN[tier].toLowerCase()))
                        .register(),
                GTValues.tiersBetween(GTValues.UHV, GTValues.OpV));
    }
}
