package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.blocks.SoGActiveCasings;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HighPressureReactor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_HIGH_PRESSURE_REACTOR = REGISTRATE
            .multiblock("high_pressure_reactor", WorkableElectricMultiblockMachine::new)
            .langValue("High Pressure Reactor")
            .recipeTypes(SoGRecipeTypes.HIGH_PRESSURE_REACTOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBAAACCCCCCCCC", "BDBAAACCCCCCCCC", "BDBAAACCCCCCCCC", "BDBAAACCCCCCCCC",
                            "BDBAAACCCCCCCCC", "BDBAAACCCCCCCCC", "BDBAAACCCCCCCCC", "BDBAAACCCCCCCCC",
                            "BBBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "DEBAAACEEEEEEEC", "DEEEEEEEFFEFFEC", "DEBAAACEFFEFFEC",
                            "DEEEEEEEEEEEEEC", "DEBAAACEFFEFFEC", "DEEEEEEEFFEFFEC", "DEBAAACEEEEEEEC",
                            "BDBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "BEBAAACEEEEEEEC", "BEBAAACEGGGGGEC", "BEBAAACEGGGGGEC",
                            "BEBAAACEGGGGGEC", "BEBAAACEGGGGGEC", "BEBAAACEGGGGGEC", "BEBAAACEEEEEEEC",
                            "BDBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "DEBAAACEFFEFFEC", "DEEEEEEFGGGGGFC", "DEBAAACFGGGGGFC",
                            "DEEEEEEEGGGGGEC", "DEBAAACFGGGGGFC", "DEEEEEEFGGGGGFC", "DEBAAACEFFEFFEC",
                            "BDBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "BEBAAACEFFEFFEC", "BEBAAACFGGGGGFC", "BEBAAACFGGGGGFC",
                            "BEBAAACEGGGGGEC", "BEBAAACFGGGGGFC", "BEBAAACFGGGGGFC", "BEBAAACEFFEFFEC",
                            "BDBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "DEBAAACEEEEEEEC", "DEEEEEEEGGGGGEC", "DEBAAACEGGGGGEC",
                            "DEEEEEEEGGGGGEC", "DEBAAACEGGGGGEC", "DEEEEEEEGGGGGEC", "DEBAAACEEEEEEEC",
                            "BDBAAACCCCCCCCC", "AAAAAAACCCCCCCA")
                    .aisle("BBBAAACCCCCCCCC", "BDBAAACCCCCCCCC", "BDBAAACCGGGGGCC", "BDBAAACCGGGGGCC",
                            "BDBAAACCGGGGGCC", "BDBAAACCGGGGGCC", "BDBAAACCGGGGGCC", "BDBAAACCCCCCCCC",
                            "BBBAAACCCCCCCCC", "AAAAAAAAAAAAAAA")
                    .aisle("AAAAAAACCCCCCCA", "AAAAAAACCCHCCCA", "AAAAAAACIIIIICA", "AAAAAAACIIIIICA",
                            "AAAAAAACIIIIICA", "AAAAAAACIIIIICA", "AAAAAAACIIIIICA", "AAAAAAACCCCCCCA",
                            "AAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAA")
                    .where("H", controller(Predicates.blocks(definition.getBlock())))
                    .where("A", any())
                    .where("G", air())
                    .where("B", Predicates.blocks(SoGCasings.NEUTRONIUM_CASING.get()))
                    .where("D", Predicates.blocks(SoGActiveCasings.ULTIMATE_ENGINE_INTAKE_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("F", Predicates.blocks(GTBlocks.CASING_GRATE.get()))
                    .where("I", Predicates.blocks(SoGTransparentBlocks.CONDUCTIVE_GLASS.get()))
                    .where("C", Predicates.blocks(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING.get())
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
                    GTCEu.id("soggtaddon:block/casings/highly_reinforced_radioactive_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
