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
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SupercriticalVibrationShifter {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SUPERCRITICAL_VIBRATION_SHIFTER = REGISTRATE
            .multiblock("supercritical_vibration_shifter", WorkableElectricMultiblockMachine::new)
            .langValue("Supercritical Vibration Shifter")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.SUPERCRITICAL_VIBRATION_SHIFTER_RECIPES)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UHV)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("########CCC########", "#######ACACA#######", "#####AA#CCC#AA#####", "####A#########A####",
                            "###A###########A###", "##A#############A##", "##A#############A##", "#A###############A#",
                            "#A#######E#######A#", "#A######EEE######A#", "#A#######E#######A#", "#A###############A#",
                            "##A#############A##", "##A#############A##", "###A###########A###", "####A#########A####",
                            "#####AA#####AA#####", "#######AAAAA#######", "###################")
                    .aisle("#######CCACC#######", "#####CCBBBBBCC#####", "####CBBCCACCBBC####", "###CBCC#DDD#CCBC###",
                            "##CBC#########CBC##", "#CBC###########CBC#", "#CBC###########CBC#", "CBC#############CBC",
                            "CBCD####EEE####DCBC", "ABAD####EEE####DABA", "CBCD####EEE####DCBC", "CBC#############CBC",
                            "#CBC###########CBC#", "#CBC###########CBC#", "##CBC#########CBC##", "###CBCC#DDD#CCBC###",
                            "####CBBCCACCBBC####", "#####CCBBBBBCC#####", "#######CCACC#######")
                    .aisle("########CCC########", "#######ACKCA#######", "#####AA#CCC#AA#####", "####A#########A####",
                            "###A###########A###", "##A#############A##", "##A#############A##", "#A###############A#",
                            "#A#######E#######A#", "#A######EEE######A#", "#A#######E#######A#", "#A###############A#",
                            "##A#############A##", "##A#############A##", "###A###########A###", "####A#########A####",
                            "#####AA#####AA#####", "#######AAAAA#######", "###################")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("A", Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where("D", blocks("draconicevolution:energy_core_stabilizer"))
                    .where("E", blocks("draconicevolution:particle_generator"))
                    .where("C", Predicates.blocks(SoGCasings.NEUTRONIUM_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/neutronium_casing"),
                    GTCEu.id("gtceu:block/multiblock/pyrolyse_oven"))
            .register();

    public static void init() {}
}
