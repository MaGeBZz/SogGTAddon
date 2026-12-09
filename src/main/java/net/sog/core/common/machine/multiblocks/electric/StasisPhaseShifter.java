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
import net.sog.core.common.data.block.SoGBlocksAndCoils;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class StasisPhaseShifter {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition STASIS_PHASE_SHIFTER = REGISTRATE
            .multiblock("stasis_phase_shifter", WorkableElectricMultiblockMachine::new)
            .langValue("Stasis Phase Shifter")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.STASIS_PHASE_SHIFTER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.CASING_ALUMINIUM_FROSTPROOF)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#####D#####D#####D", "D#####D#####D#####D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CDDDDDC#####CDDDDDC", "D#####D#####D#####D", "D#####D#####D#####D", "D#####D#####D#####D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D##C##D", "CDDDDDC#####CDDCDDC", "###############C###",
                            "###############C###", "###############C###", "###############C###", "###############C###",
                            "CDDDDDC#####CDDCDDC", "D#####D#####D##C##D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CAC#D#####D#CAC#D", "D#AFA#########AFA#D",
                            "D#CAC#D#####D#CAC#D", "D#C#C#D#####D#####D", "CDC#CDC#####CDD#DDC", "##C#C##############",
                            "##C#C##############", "##C#C##############", "##C#C##############", "##C#C##############",
                            "CDC#CDC#####CDD#DDC", "D#C#C#D#####D#####D", "D#CAC#D#####D#CAC#D", "D#AFA#########AFA#D",
                            "D#CAC#D#####D#CAC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D##C##D", "CDDDDDC#####CDDCDDC", "###############C###",
                            "###############C###", "###############C###", "###############C###", "###############C###",
                            "CDDDDDC#####CDDCDDC", "D#####D#####D##C##D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#####D#####D#####D", "D#C#C#D#####D#C#C#D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CDDDDDC#####CDDDDDC", "D#####D#####D#####D", "D#####D#####D#####D", "D#C#C#D#####D#C#C#D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("CCCCCCC#CCC#CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDC#CDC#####CDC#CDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDC#CDC#####CDC#CDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#CCC#CCCCCCC")
                    .aisle("#######CCCCC#######", "#######DDDDD#######", "#######DDDDD#######", "##C#C##DDDDD##C#C##",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "##C#C##DDDDD##C#C##",
                            "#######DDDDD#######", "#######DDDDD#######", "#######CCCCC#######")
                    .aisle("######CCCCCCC######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "######CCCCCCC######")
                    .aisle("######CCCCCCC######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "######CCCCCCC######")
                    .aisle("######CCCCCCC######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######",
                            "#######DAAAD#######", "#######DAAAD#######", "#######DAAAD#######", "##C#C##DAAAD##C#C##",
                            "#######DAAAD#######", "#######DAAAD#######", "######CCCCCCC######")
                    .aisle("#######CCCCC#######", "#######DDDDD#######", "#######DDDDD#######", "##C#C##DDDDD##C#C##",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "#######DDDDD#######", "#######DDDDD#######", "##C#C##DDDDD##C#C##",
                            "#######DDDDD#######", "#######DDDDD#######", "#######CCCCC#######")
                    .aisle("CCCCCCC#CKC#CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDC#CDC#####CDC#CDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDC#CDC#####CDC#CDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#CCC#CCCCCCC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#####D#####D#####D", "D#C#C#D#####D#C#C#D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CDDDDDC#####CDDDDDC", "D#####D#####D#####D", "D#####D#####D#####D", "D#C#C#D#####D#C#C#D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D##C##D#####D#####D", "CDDCDDC#####CDDDDDC", "###C###############",
                            "###C###############", "###C###############", "###C###############", "###C###############",
                            "CDDCDDC#####CDDDDDC", "D##C##D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CAC#D#####D#CAC#D", "D#AFA#########AFA#D",
                            "D#CAC#D#####D#CAC#D", "D#####D#####D#C#C#D", "CDD#DDC#####CDC#CDC", "##############C#C##",
                            "##############C#C##", "##############C#C##", "##############C#C##", "##############C#C##",
                            "CDD#DDC#####CDC#CDC", "D#####D#####D#C#C#D", "D#CAC#D#####D#CAC#D", "D#AFA#########AFA#D",
                            "D#CAC#D#####D#CAC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D##C##D#####D#####D", "CDDCDDC#####CDDDDDC", "###C###############",
                            "###C###############", "###C###############", "###C###############", "###C###############",
                            "CDDCDDC#####CDDDDDC", "D##C##D#####D#####D", "D#CCC#D#####D#CCC#D", "D#CACCCCCCCCCCCAC#D",
                            "D#CCC#D#####D#CCC#D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("C#####C#####C#####C", "D#####D#####D#####D", "D#####D#####D#####D", "D#####D#####D#####D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CDDDDDC#####CDDDDDC", "D#####D#####D#####D", "D#####D#####D#####D", "D#####D#####D#####D",
                            "D#####D#####D#####D", "D#####D#####D#####D", "CDDDDDC#####CDDDDDC")
                    .aisle("CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC", "###################",
                            "###################", "###################", "###################", "###################",
                            "CCCCCCC#####CCCCCCC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC",
                            "CDDDDDC#####CDDDDDC", "CDDDDDC#####CDDDDDC", "CCCCCCC#####CCCCCCC")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('#', Predicates.any())
                    .where('A', blocks("antiblocksrechiseled:bright_white"))
                    .where('E', Predicates.blocks(SoGTransparentBlocks.CONDUCTIVE_GLASS.get()))
                    .where('D', Predicates.blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where('F', Predicates.blocks(SoGBlocksAndCoils.AWAKENED_DRACONIUM_COIL_BLOCK.get()))
                    .where('B', Predicates.blocks(SoGCasings.QUANTUM_CASING.get()))
                    .where('C', Predicates.blocks(SoGCasings.SUPERCONDUCTIVE_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/superconductive_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
