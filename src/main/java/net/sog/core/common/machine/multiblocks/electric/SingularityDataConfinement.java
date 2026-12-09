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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGBlocksAndCoils;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SingularityDataConfinement {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SINGULARITY_DATA_CONFINEMENT = REGISTRATE
            .multiblock("singularity_data_confinement", WorkableElectricMultiblockMachine::new)
            .langValue("Singularity Data Confinement")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.BLACKHOLE_HOLDER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("######CCCCCCC######", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################")
                    .aisle("###CCCCAAAAACCCC###", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################")
                    .aisle("##CCAAAACCCAAAACC##", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("#CCAACCCCCCCCCAACC#", "#########A#########", "#########A#########", "#########A#########",
                            "#########A#########", "#########A#########", "#########A#########", "#######AAAAA#######",
                            "#########A#########", "#########A#########", "########AAA########", "########AEA########",
                            "########AAA########", "###################", "###################")
                    .aisle("#CAACCCCCCCCCCCAAC#", "###################", "###################", "###################",
                            "###################", "###################", "######A#####A######", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("#CACCCCCCCCCCCCCAC#", "#####A#######A#####", "#####A#######A#####", "#####A#######A#####",
                            "#####A#######A#####", "#####A#######A#####", "###################", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("CCACCCCCCCCCCCCCACC", "###################", "###################", "###################",
                            "###################", "###################", "####A#########A####", "###################",
                            "###################", "########DDD########", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "########DDD########", "###################")
                    .aisle("CAACCCCCAAACCCCCAAC", "#########A#########", "#########A#########", "#########A#########",
                            "###################", "###################", "#########E#########", "###A#####E#####A###",
                            "########DDD########", "#######DAAAD#######", "######DABBBAD######", "######DABBBAD######",
                            "######DABBBAD######", "#######DAAAD#######", "########DDD########")
                    .aisle("CACCCCCACCCACCCCCAC", "########BBB########", "#########A#########", "###################",
                            "###################", "###################", "#########E#########", "###A###########A###",
                            "#######DDDDD#######", "######DABBBAD######", "###A##DB###BD##A###", "###A##DB###BD##A###",
                            "###A##DB###BD##A###", "######DABBBAD######", "#######DDDDD#######")
                    .aisle("CACCCCCACCCACCCCCAC", "###A###ABBBA###A###", "###A###AAAAA###A###", "###A###A#A#A###A###",
                            "###A#####A#####A###", "###A#####A#####A###", "###A###EEEEE###A###", "###A###E###E###A###",
                            "###A###DDDDD###A###", "###A##DABBBAD##A###", "###A##DB###BD##A###", "##EEEEDB###BDEEEE##",
                            "###A##DB###BD##A###", "######DABBBAD######", "#######DDDDD#######")
                    .aisle("CACCCCCACCCACCCCCAC", "########BBB########", "#########A#########", "###################",
                            "###################", "###################", "#########E#########", "###A###########A###",
                            "#######DDDDD#######", "######DABBBAD######", "###A##DB###BD##A###", "###A##DB###BD##A###",
                            "###A##DB###BD##A###", "######DABBBAD######", "#######DDDDD#######")
                    .aisle("CAACCCCCAAACCCCCAAC", "#########A#########", "#########A#########", "#########A#########",
                            "###################", "###################", "#########E#########", "###A#####E#####A###",
                            "########DDD########", "#######DAAAD#######", "######DABBBAD######", "######DABBBAD######",
                            "######DABBBAD######", "#######DAAAD#######", "########DDD########")
                    .aisle("CCACCCCCCCCCCCCCACC", "###################", "###################", "###################",
                            "###################", "###################", "####A#########A####", "###################",
                            "###################", "########DDD########", "#######DDDDD#######", "#######DDDDD#######",
                            "#######DDDDD#######", "########DDD########", "###################")
                    .aisle("#CACCCCCCCCCCCCCAC#", "#####A#######A#####", "#####A#######A#####", "#####A#######A#####",
                            "#####A#######A#####", "#####A#######A#####", "###################", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("#CAACCCCCCCCCCCAAC#", "###################", "###################", "###################",
                            "###################", "###################", "######A#####A######", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("#CCAACCCCCCCCCAACC#", "#########A#########", "#########A#########", "#########A#########",
                            "#########A#########", "#########A#########", "#########A#########", "#######AAAAA#######",
                            "#########A#########", "#########A#########", "########AAA########", "########AEA########",
                            "########AAA########", "###################", "###################")
                    .aisle("##CCAAAACCCAAAACC##", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "#########E#########",
                            "###################", "###################", "###################")
                    .aisle("###CCCCAAAAACCCC###", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################")
                    .aisle("######CCCKCCC######", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################", "###################",
                            "###################", "###################", "###################")
                    .where('K', Predicates.controller(Predicates.blocks(definition.get())))
                    .where('#', Predicates.any())
                    .where("A", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("B", Predicates.blocks(SoGBlocksAndCoils.AWAKENED_DRACONIUM_COIL_BLOCK.get()))
                    .where("D", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            SoGMaterials.Chaos)))
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Antimatter)))
                    .where("C", Predicates.blocks(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.MAINTENANCE,
                                    PartAbility.INPUT_ENERGY)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/highly_reinforced_radioactive_casing"),
                    GTCEu.id("gtceu:block/multiblock/power_substation"))
            .register();

    public static void init() {}
}
