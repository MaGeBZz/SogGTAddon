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
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class QuantumCoolingChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition QUANTUM_COOLING_CHAMBER = REGISTRATE
            .multiblock("quantum_cooling_chamber", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.QUANTUM_COOLING_CHAMBER_RECIPES,
                    GTRecipeTypes.VACUUM_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(GTBlocks.CASING_ALUMINIUM_FROSTPROOF)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###CCC###", "###C#C###", "###C#C###", "###C#C###", "###C#C###", "###C#C###", "###C#C###",
                            "###C#C###", "###CCC###")
                    .aisle("#CCCCCCC#", "###EDE###", "###EDE###", "###EDE###", "###EDE###", "###EDE###", "###EDE###",
                            "###EDE###", "#CCCCCCC#")
                    .aisle("#CCCCCCC#", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##",
                            "##BBBBB##", "#CCCCCCC#")
                    .aisle("CCCCCCCCC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC",
                            "CEB###BEC", "CCCCCCCCC")
                    .aisle("CCCCCCCCC", "#DB#A#BD#", "#DB#A#BD#", "#DB#A#BD#", "#DB#A#BD#", "#DB#A#BD#", "#DB#A#BD#",
                            "#DB#A#BD#", "CCCCCCCCC")
                    .aisle("CCCCCCCCC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC", "CEB###BEC",
                            "CEB###BEC", "CCCCCCCCC")
                    .aisle("#CCCCCCC#", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##", "##BBBBB##",
                            "##BBBBB##", "#CCCCCCC#")
                    .aisle("#CCCCCCC#", "###EDE###", "###EDE###", "###EDE###", "###EDE###", "###EDE###", "###EDE###",
                            "###EDE###", "#CCCCCCC#")
                    .aisle("###CKC###", "###C#C###", "###C#C###", "###C#C###", "###C#C###", "###C#C###", "###C#C###",
                            "###C#C###", "###CCC###")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("A", blocks("antiblocksrechiseled:bright_white"))
                    .where("E", Predicates.blocks(SoGTransparentBlocks.CONDUCTIVE_GLASS.get()))
                    .where("D", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("B", Predicates.blocks(SoGCasings.QUANTUM_CASING.get()))
                    .where("C", Predicates.blocks(GTBlocks.CASING_ALUMINIUM_FROSTPROOF.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/solid/machine_casing_frost_proof"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
