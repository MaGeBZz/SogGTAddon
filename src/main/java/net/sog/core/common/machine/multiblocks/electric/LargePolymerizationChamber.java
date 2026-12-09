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
import net.sog.core.common.data.block.SoGBlocksAndCoils;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargePolymerizationChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_POLYMERIZATION_CHAMBER = REGISTRATE
            .multiblock("large_polymerization_chamber", WorkableElectricMultiblockMachine::new)
            .langValue("Large Polymerization Chamber")
            .rotationState(RotationState.ALL)
            .recipeTypes(SoGRecipeTypes.POLYMERIZATION_CHAMBER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.INERT_PEEK_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("WWW##BBBBBBB##AAAAA", "WGW##BGGGGGB##AGGGA", "WGW##BGGGGGB##AGGGA", "WGW##BGGGGGB##AGGGA",
                            "WWW##BBBBBBB##AAAAA", "################A##", "################A##", "###################")
                    .aisle("WWW##BBBBBBB##AAAAA", "WIPPPPCSCSCB##AHHHG", "WDW##BCSCSCPPPPHHHG", "WIPPPPCSCSCB##AHHHG",
                            "WGW##BGGGGGB##AAAAA", "###############AAA#", "###############AAA#", "###############AAA#")
                    .aisle("WWW##BBBBBBB##AAAAA", "WDW##BCSCSCPPPPHHHG", "WDW##BHHHHHH###IIHG", "WDW##BCSCSCPPPPHIHG",
                            "WGW##BGGGGGB##AAIAA", "##############AAIAA", "##############AAIAA", "###############AMA#")
                    .aisle("WWW##BBBBBBB##AAAAA", "WIPPPPCSCSCB##AHHHG", "WDW##BCSCSCPPPPHHHG", "WIPPPPCSCSCB##AHHHG",
                            "WGW##BGGGGGB##AAAAA", "###############AAA#", "###############AAA#", "###############AAA#")
                    .aisle("WWW##BBBKBBB##AAAAA", "WGW##BGGGGGB##AGGGA", "WGW##BGGGGGB##AGGGA", "WGW##BGGGGGB##AGGGA",
                            "WWW##BBBBBBB##AAAAA", "################A##", "################A##", "###################")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('#', Predicates.any())
                    .where('G', Predicates.blocks(SoGTransparentBlocks.PEEK_REINFORCED_GLASS.get()))
                    .where('C', Predicates.blocks(SoGBlocksAndCoils.RESONANT_ESSENCE_COIL_BLOCK.get()))
                    .where('W', Predicates.blocks(GCYMBlocks.CASING_WATERTIGHT.get()))
                    .where('A', Predicates.blocks(SoGCasings.PEEK_PLATED_HEAT_RESISTENT_CASING.get()))
                    .where('S', Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where('D', Predicates.blocks(GTBlocks.CASING_EXTREME_ENGINE_INTAKE.get()))
                    .where('P', Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_PEEK.get()))
                    .where('I', Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_PIPE.get()))
                    .where('H', Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where('M', Predicates.abilities(PartAbility.MUFFLER).setExactLimit(1))
                    .where('B', Predicates.blocks(SoGCasings.INERT_PEEK_CASING.get())
                            .setMinGlobalLimited(60)
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/inert_peek_casing"),
                    GTCEu.id("block/machines/replicator"))
            .register();

    public static void init() {}
}
