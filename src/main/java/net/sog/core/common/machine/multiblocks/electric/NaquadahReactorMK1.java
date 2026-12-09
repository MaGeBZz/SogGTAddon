package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class NaquadahReactorMK1 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition NAQUADAH_REACTOR_MK1 = REGISTRATE
            .multiblock("naquadah_reactor_mk1", WorkableElectricMultiblockMachine::new)
            .langValue("Naquadah Reactor MK1")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.NAQUADAH_REACTOR_MK1_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_HV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###############", "###############", "###############", "#####ZZZZZ#####",
                            "###############", "###############", "###############")
                    .aisle("###############", "###############", "#####CVVVC#####", "###ZZ#####ZZ###",
                            "#####CVVVC#####", "###############", "###############")
                    .aisle("###############", "###C###A###C###", "###CC##B##CC###", "##Z##ZZZZZ##Z##",
                            "###CC##B##CC###", "###C###A###C###", "###############")
                    .aisle("###############", "##C####A####C##", "##C#########C##", "#Z#ZZ#####ZZ#Z#",
                            "##CA########C##", "##C####A####C##", "###############")
                    .aisle("###############", "#######A#######", "##C#########C##", "#Z#ZA#####AZ#Z#",
                            "##C#########C##", "#######A#######", "###############")
                    .aisle("#######A#######", "###############", "#C###########C#", "Z#Z##AA#####Z#Z",
                            "#C###########C#", "###############", "#######A#######")
                    .aisle("#######A#######", "###############", "#V#####B#####V#", "Z#Z##ABBB###Z#Z",
                            "#V#####B#####V#", "###############", "#######A#######")
                    .aisle("#####AABAA#####", "##AAA#####AAA##", "#VB###BBB###BV#", "Z#Z###BBB###Z#Z",
                            "#VB###BBB###BV#", "##AAA#####AAA##", "#####AAAAA#####")
                    .aisle("#######A#######", "###############", "#V#####B#####V#", "Z#Z###BBBA##Z#Z",
                            "#V#####B#####V#", "###############", "#######A#######")
                    .aisle("#######A#######", "###############", "#C###########C#", "Z#Z#####AA##Z#Z",
                            "#C###########C#", "###############", "#######A#######")
                    .aisle("###############", "#######A#######", "##C#########C##", "#Z#Z######AZ#Z#",
                            "##C#########C##", "#######A#######", "###############")
                    .aisle("###############", "##C####A####C##", "##C#########C##", "#Z#ZZ#####ZZ#Z#",
                            "##C########AC##", "##C####A####C##", "###############")
                    .aisle("###############", "###C###A###C###", "###CC##B##CC###", "##Z##ZZZZZ##Z##",
                            "###CC##B##CC###", "###C###A###C###", "###############")
                    .aisle("###############", "###############", "#####CVVVC#####", "###ZZ#####ZZ###",
                            "#####CVVVC#####", "###############", "###############")
                    .aisle("###############", "###############", "###############", "#####ZOKNZ#####",
                            "###############", "###############", "###############")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            GTMaterials.Europium)))
                    .where("V", Predicates.blocks(GTBlocks.COIL_NAQUADAH.get()))
                    .where("Z", Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where("A", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.Europium)))
                    .where("C", Predicates.blocks(GTBlocks.CASING_PTFE_INERT.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .where("O", Predicates.abilities(
                            PartAbility.MUFFLER).setExactLimit(1))
                    .where("N", Predicates.abilities(
                            PartAbility.MAINTENANCE))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/zpm/side"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_steam_turbine"))
            .register();

    public static void init() {}
}
