package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class CircuitAssemblyLine {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CIRCUIT_ASSEMBLY_LINE = REGISTRATE
            .multiblock("circuit_assembly_line", WorkableElectricMultiblockMachine::new)
            .langValue("Circuit Assembly Line")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.CIRCUIT_ASSEMBLY_LINE_RECIPES)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT)
            .appearanceBlock(SoGCasings.LARGE_PRECISION_CASING)
            .pattern(definition -> FactoryBlockPattern.start(BACK, UP, RIGHT)
                    .aisle("COC", "GDG", "CDC", " F ")
                    .aisle("CIC", "GDG", "YDC", " F ").setRepeatable(3, 15)
                    .aisle("CIC", "GDG", "KDC", " F ")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where(" ", Predicates.any())
                    .where("G", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("D", Predicates.blocks(SoGCasings.QUANTUM_CASING.get()))
                    .where("I", Predicates.blocks(GTMachines.ITEM_IMPORT_BUS[GTValues.ULV].getBlock()))
                    .where("O", Predicates.abilities(PartAbility.EXPORT_ITEMS))
                    .where("C", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_FLUIDS)
                                    .setMaxGlobalLimited(4)))
                    .where("F", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY)
                                    .setMinGlobalLimited(1)
                                    .setMaxGlobalLimited(3)))
                    .where("Y", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.COMPUTATION_DATA_RECEPTION)
                                    .setExactLimit(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/large_precision_casing"),
                    GTCEu.id("gtceu:block/multiblock/assembly_line"))
            .register();

    public static void init() {}
}
