package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class QuantumStation {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition QUANTUM_STATION = REGISTRATE
            .multiblock("quantum_station", WorkableElectricMultiblockMachine::new)
            .langValue("Quantum Station")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.QUANTUM_STATION_RECIPES)
            .noRecipeModifier()
            .appearanceBlock(SoGCasings.REINFORCED_COMPUTATION_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("##CCC##", "CCCBCCC", "CBBBBBC", "CCCBCCC", "##CCC##", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .aisle("##CCC##", "CCCACCC", "BAAAAAC", "CCCACCC", "C#CCC#C", "#CBBBC#", "CBBBBBC", "CBBBBBC",
                            "CBBBBBC", "#CBBBC#", "##CCC##")
                    .aisle("##CKC##", "CCCBCCC", "CBBBBBC", "CCCBCCC", "##CCC##", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("A", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get()))
                    .where("C", Predicates.blocks(SoGCasings.REINFORCED_COMPUTATION_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.COMPUTATION_DATA_RECEPTION)
                                    .setExactLimit(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/reinforced_computation_casing"),
                    GTCEu.id("gtceu:block/multiblock/research_station"))
            .register();

    public static void init() {}
}
