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
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class NaquadahReactorMK2 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition NAQUADAH_REACTOR_MK2 = REGISTRATE
            .multiblock("naquadah_reactor_mk2", WorkableElectricMultiblockMachine::new)
            .langValue("Naquadah Reactor MK2")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.NAQUADAH_REACTOR_MK2_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.NEUTRONATE_ENRICHED_ATOMIC_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###############", "###############", "###############", "#####ZZZZZ#####",
                            "###############", "###############", "###############")
                    .aisle("###############", "###############", "#####CVVVC#####", "###ZZ#####ZZ###",
                            "#####CVVVC#####", "###############", "###############")
                    .aisle("###############", "###C###A###C###", "###CC##B##CC###", "##Z##ZZZZZ##Z##",
                            "###CC##B##CC###", "###C###A###C###", "###############")
                    .aisle("###############", "##CE###A###EC##", "##CE#######EC##", "#Z#EZ##B##ZE#Z#",
                            "##CE#######EC##", "##CE###A###EC##", "###############")
                    .aisle("###############", "####D##A##D####", "##C#########C##", "#Z#Z###A###Z#Z#",
                            "##C#########C##", "####D##A##D####", "###############")
                    .aisle("#######A#######", "#####D###D#####", "#C###########C#", "Z#Z####A####Z#Z",
                            "#C###########C#", "#####D###D#####", "#######A#######")
                    .aisle("#######A#######", "###############", "#V####DED####V#", "Z#Z###EBE###Z#Z",
                            "#V####DED####V#", "###############", "#######A#######")
                    .aisle("#####AABAA#####", "##AAA##B##AAA##", "#VB###EBE###BV#", "Z#ZBAABBBAABZ#Z",
                            "#VB###EBE###BV#", "##AAA##B##AAA##", "#####AABAA#####")
                    .aisle("#######A#######", "###############", "#V####DED####V#", "Z#Z###EBE###Z#Z",
                            "#V####DED####V#", "###############", "#######A#######")
                    .aisle("#######A#######", "#####D###D#####", "#C###########C#", "Z#Z####A####Z#Z",
                            "#C###########C#", "#####D###D#####", "#######A#######")
                    .aisle("###############", "####D##A##D####", "##C#########C##", "#Z#Z###A###Z#Z#",
                            "##C#########C##", "####D##A##D####", "###############")
                    .aisle("###############", "##CE###A###EC##", "##CE#######EC##", "#Z#EZ##B##ZE#Z#",
                            "##CE#######EC##", "##CE###A###EC##", "###############")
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
                            GTMaterials.Tritanium)))
                    .where("V", Predicates.blocks(GTBlocks.COIL_TRITANIUM.get()))
                    .where("Z", Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where("A", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.Tritanium)))
                    .where("D", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.Neutronium)))
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            GTMaterials.Neutronium)))
                    .where("C", Predicates.blocks(SoGCasings.NEUTRONATE_ENRICHED_ATOMIC_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .where("O", Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .where("N", Predicates.abilities(
                            PartAbility.MAINTENANCE))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/neutronate_enriched_atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_steam_turbine"))
            .register();

    public static void init() {}
}
