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

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class RobustExtractinator {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition ROBUST_EXTRACTINATOR = REGISTRATE
            .multiblock("robust_extractinator", WorkableElectricMultiblockMachine::new)
            .langValue("Robust Extractinator")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.EXTRACTINATOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_IV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#CDC#", "#CDC#", "#CCC#", "##C##")
                    .aisle("CABAC", "C###C", "C###C", "C###C", "#CCC#")
                    .aisle("CBBBC", "D#E#D", "D#E#D", "C#E#C", "CCECC")
                    .aisle("CABAC", "C###C", "C###C", "C###C", "#CCC#")
                    .aisle("#CKC#", "#CDC#", "#CDC#", "#CCC#", "##C##")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where('#', Predicates.any())
                    .where("B", Predicates.blocks(GTBlocks.CASING_ASSEMBLY_LINE.get()))
                    .where("D", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("E", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("A", Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_WATERTIGHT.get())
                            .or(Predicates.abilities(PartAbility.PARALLEL_HATCH))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/watertight_casing"),
                    GTCEu.id("soggtaddon:block/gui/singleblocks/electric_extractinator"))
            .register();

    public static void init() {}
}
