package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperSeperator {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_SEPERATOR = REGISTRATE
            .multiblock("hyper_seperator", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Seperator")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    GTRecipeTypes.ELECTROLYZER_RECIPES,
                    GTRecipeTypes.CENTRIFUGE_RECIPES,
                    GTRecipeTypes.ELECTROMAGNETIC_SEPARATOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_FUSION_MACHINE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAAAAAA", "BBBBBBBBB", "AAABABAAA", "BBBBBBBBB", "AAAAAAAAA")
                    .aisle("ADDDDDDDA", "BEEEEEEEB", "AFFFFFFFA", "BEEEEEEEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEGGGGGEB", "AFHHHHHFA", "BEGGGGGEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEGIIIGEB", "AFHAHAHFA", "BEGIIIGEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEGIHIGEB", "AFHHHHHFA", "BEGIHIGEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEGIIIGEB", "AFHAHAHFA", "BEGIIIGEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEGGGGGEB", "AFHHHHHFA", "BEGGGGGEB", "ADDDDDDDA")
                    .aisle("ADDDDDDDA", "BEEEEEEEB", "AFFFFFFFA", "BEEEEEEEB", "ADDDDDDDA")
                    .aisle("AAAAAAAAA", "BBBBBBBBB", "AAABJBAAA", "BBBBBBBBB", "AAAAAAAAA")
                    .where("J", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("D", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("F", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("G", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("H", Predicates.blocks(SoGCasings.HIGHLY_SUPERCONDUCTING_COIL_BLOCK.get()))
                    .where("I", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("B", Predicates.blocks(SoGCasings.ETERNITY_FUSION_MACHINE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/eternity_fusion_machine_casing"),
                    GTCEu.id("gtceu:block/machines/centrifuge"))
            .register();

    public static void init() {}
}
