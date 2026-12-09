package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.common.data.GCYMBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.CASING_LAMINATED_GLASS;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ArcConversionReactor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition ARC_CONVERSION_REACTOR = REGISTRATE
            .multiblock("arc_conversion_reactor", WorkableElectricMultiblockMachine::new)
            .langValue("Arc Conversion Reactor")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.INFUSION_ARC_SMELTING_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(CASING_HIGH_TEMPERATURE_SMELTING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("ABBBA", "ABBBA", "ABBBA", "ABBBA", "ABBBA", "AAAAA", "AAAAA")
                    .aisle("BBBBB", "BDADB", "BDADB", "BDADB", "BDDDB", "ABBBA", "AAAAA")
                    .aisle("BBBBB", "EAAAE", "EAAAE", "EAAAE", "BDDDB", "ABABA", "AAFAA")
                    .aisle("BBBBB", "BDADB", "BDADB", "BDADB", "BDDDB", "ABBBA", "AAAAA")
                    .aisle("ABBBA", "ABGBA", "ABEBA", "ABEBA", "ABBBA", "AAAAA", "AAAAA")
                    .where("G", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("D", Predicates.blocks(MOLYBDENUM_DISILICIDE_COIL_BLOCK.get()))
                    .where("E", Predicates.blocks(CASING_LAMINATED_GLASS.get()))
                    .where("F", Predicates.abilities(PartAbility.MUFFLER))
                    .where("B", Predicates.blocks(CASING_HIGH_TEMPERATURE_SMELTING.get())
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY)
                                    .setMaxGlobalLimited(2))
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS)
                                    .setMaxGlobalLimited(4))
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_FLUIDS)
                                    .setMaxGlobalLimited(4))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS)
                                    .setMaxGlobalLimited(4))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_FLUIDS)
                                    .setMaxGlobalLimited(4)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/high_temperature_smelting_casing"),
                    GTCEu.id("gtceu:block/multiblock/gcym/large_arc_smelter"))
            .register();

    public static void init() {}
}
