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
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.api.pattern.Predicates.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ExtremeCrackingUnit {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition EXTREME_CRACKING_UNIT = REGISTRATE
            .multiblock("extreme_cracking_unit", WorkableElectricMultiblockMachine::new)
            .langValue("Extreme Cracking Unit")
            .rotationState(RotationState.ALL)
            .recipeTypes(GTRecipeTypes.CRACKING_RECIPES, SoGRecipeTypes.EXTREME_CRACKING_UNIT_RECIPES)
            .recipeModifiers(GTRecipeModifiers.PARALLEL_HATCH, GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.NAQUADRIA_TURBINE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAA####", "ADDDA####", "ADDDA####", "ADDDA####", "ADDDA####", "ADDDA####", "AAAAA####",
                            "#AAA#####")
                    .aisle("AAAAA#BBB", "DEEEA#BCB", "DGGGA#BCB", "DEEEA#BCB", "DGGGA#BCB", "DEEEA#BCB", "AGGGA#BBB",
                            "AAAAA####")
                    .aisle("AAAAA#BCB", "DEFFFFFFC", "DGFGA#CFC", "DEFFFFFFC", "DGFGA#CFC", "DEFFFFFFC", "AGFGA#BMB",
                            "AAAAA####")
                    .aisle("AAAAA#BBB", "DEEEA#BCB", "DGGGA#BCB", "DEEEA#BCB", "DGGGA#BCB", "DEEEA#BCB", "AGGGA#BBB",
                            "AAAAA####")
                    .aisle("AAAAA####", "ADDDA####", "ADDDA####", "ADDDA####", "ADDDA####", "ADDDA####", "AAKAA####",
                            "#AAA#####")
                    .where("K", controller(blocks(definition.getBlock())))
                    .where("#", any())
                    .where("B", Predicates.blocks(GCYMBlocks.CASING_NONCONDUCTING.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("D", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("E", Predicates.blocks(GTBlocks.FUSION_CASING_MK2.get()))
                    .where("F", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("G", Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where("M", Predicates.abilities(PartAbility.MUFFLER))
                    .where("A", Predicates.blocks(SoGCasings.NAQUADRIA_TURBINE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/naquadria_turbine_casing"),
                    GTCEu.id("gtceu:block/multiblock/cracking_unit"))
            .register();

    public static void init() {}
}
