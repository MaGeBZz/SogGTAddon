package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeEvaporationPool {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_EVAPORATION_POOL = REGISTRATE
            .multiblock("large_evaporation_pool", WorkableElectricMultiblockMachine::new)
            .langValue("Large Evaporation Pool")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.EVAPORATION_POOL_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GCYMBlocks.CASING_CORROSION_PROOF)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AC#######CA", "A#########A")
                    .aisle("AAAAAAAAAAA", "AAAAAKAAAAA", "AAAAAAAAAAA")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("C", Predicates.blocks(GTBlocks.CASING_POLYTETRAFLUOROETHYLENE_PIPE.get()))
                    .where("A", Predicates.blocks(GCYMBlocks.CASING_CORROSION_PROOF.get())
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/corrosion_proof_casing"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
