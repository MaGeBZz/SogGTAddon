package net.sog.core.common.machine;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.common.machine.multiblock.part.ParallelHatchPartMachine;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties.IS_FORMED;
import static com.gregtechceu.gtceu.common.data.machines.GTMachineUtils.registerTieredMachines;
import static com.gregtechceu.gtceu.common.data.models.GTMachineModels.createWorkableTieredHullMachineModel;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SoGParallelHatches {

    private static String parallelName(int tier) {
        if (tier == UHV) return "Ultra Parallel Control Hatch";
        if (tier == UEV) return "Mega Parallel Control Hatch";
        if (tier == UIV) return "Chaotic Parallel Control Hatch";
        if (tier == UXV) return "Cosmic Parallel Control Hatch";
        if (tier == OpV) return "Infinity Parallel Control Hatch";
        if (tier == MAX) return "MAX Parallel Control Hatch";
        return "Parallel Control Hatch";
    }

    public static final MachineDefinition[] PARALLEL_HATCH = registerTieredMachines(
            REGISTRATE,
            "parallel_hatch",
            ParallelHatchPartMachine::new,
            (tier, builder) -> builder
                    .langValue(parallelName(tier))
                    .rotationState(RotationState.ALL)
                    .abilities(PartAbility.PARALLEL_HATCH)
                    .modelProperty(IS_FORMED, false)
                    .modelProperty(
                            GTMachineModelProperties.RECIPE_LOGIC_STATUS,
                            RecipeLogic.Status.IDLE)
                    .model(createWorkableTieredHullMachineModel(
                            GTCEu.id("block/machines/parallel_hatch_mk4"))
                            .andThen((ctx, prov, model) -> {
                                model.addReplaceableTextures("bottom", "top", "side");
                            }))
                    .register(),
            UHV, UIV, UEV, UXV, OpV, MAX);

    public static void init() {}
}
