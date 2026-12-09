package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.data.block.SoGCasings.SOUL_INFUSED_CASING;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SimulationCube {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SIMULATION_CUBE = REGISTRATE
            .multiblock("simulation_cube", WorkableElectricMultiblockMachine::new)
            .langValue("Simulation Cube")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.ELECTRIC_SIMULATION_CHAMBER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SOUL_INFUSED_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBAAABB", "BBBBBBB", "ABBBBBA", "ABBBBBA", "ABBBBBA", "BBBBBBB", "BBAAABB")
                    .aisle("BBBBBBB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BBBBBBB")
                    .aisle("ABCCCBA", "BAAAAAB", "CAAAAAC", "CAAAAAC", "CAAAAAC", "BAAAAAB", "ABCCCBA")
                    .aisle("ABCCCBA", "BAAAAAB", "CAAAAAC", "CAAAAAC", "CAAAAAC", "BAAAAAB", "ABCCCBA")
                    .aisle("ABCCCBA", "BAAAAAB", "CAAAAAC", "CAAAAAC", "CAAAAAC", "BAAAAAB", "ABCCCBA")
                    .aisle("BBBBBBB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BAAAAAB", "BBBBBBB")
                    .aisle("BBAAABB", "BBBBBBB", "ABBBBBA", "ABBDBBA", "ABBBBBA", "BBBBBBB", "BBAAABB")
                    .where('D', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('A', Predicates.any())
                    .where('C', Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where('B', Predicates.blocks(SOUL_INFUSED_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS))
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/soul_infused_casing"),
                    GTCEu.id("soggtaddon:block/gui/machine_controller/simulation_cube"))
            .register();

    public static void init() {}
}
