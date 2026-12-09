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
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.common.data.GCYMBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.*;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HexaGravitationalImplosionMachine {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HEXA_GRAVITATIONAL_IMPLOSION_MACHINE = REGISTRATE
            .multiblock("hexa_gravitational_implosion_machine", WorkableElectricMultiblockMachine::new)
            .langValue("Hexa-Gravitational Implosion Machine")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.HEXA_GRAVITATIONAL_IMPLOSION_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(SoGCasings.QUANTUM_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#################", "#################", "#################", "#################",
                            "#################", "#################", "#######CCC#######", "######CCCCC######",
                            "######CCCCC######", "######CCCCC######", "#######CCC#######", "#################",
                            "#################", "#################", "#################", "#################",
                            "#################")
                    .aisle("#################", "########E########", "########E########", "########E########",
                            "########E########", "########E########", "#######AAA#######", "######AABAA######",
                            "#EEEEEABDBAEEEEE#", "######AABAA######", "#######AAA#######", "########E########",
                            "########E########", "########E########", "########E########", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#######CCC#######", "######CCYCC######",
                            "#E####CYDYC####E#", "######CCYCC######", "#######CCC#######", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#######CCC#######", "#######AAA#######", "#######CCC#######", "#################",
                            "#################", "#################", "#######CCC#######", "CAC###CCYCC###CAC",
                            "CAC###CYDYC###CAC", "CAC###CCYCC###CAC", "#######CCC#######", "#################",
                            "#################", "#################", "#######CCC#######", "#######AAA#######",
                            "#######CCC#######")
                    .aisle("######CCCCC######", "######AABAA######", "######CCYCC######", "########Y########",
                            "########Y########", "########Y########", "CAC###CAYAC###CAC", "CAC###CWWWC###CAC",
                            "CBYYYYYWBWYYYYYBC", "CAC###CWWWC###CAC", "CAC###CAYAC###CAC", "########Y########",
                            "########Y########", "########Y########", "######CCYCC######", "######AABAA######",
                            "######CCCCC######")
                    .aisle("######CCCCC######", "#EEEEEABDBAEEEEE#", "#E####CYDYC####E#", "#E#####YDY#####E#",
                            "#E#####YDY#####E#", "#E#####YDY#####E#", "CAC###CYDYC###CAC", "CBYYYYYWBWYYYYYBC",
                            "CDDDDDDBDBDDDDDDC", "CBYYYYYWBWYYYYYBC", "CAC###CYDYC###CAC", "#E#####YDY#####E#",
                            "#E#####YDY#####E#", "#E#####YDY#####E#", "#E####CYDYC####E#", "#EEEEEABDBAEEEEE#",
                            "######CCCCC######")
                    .aisle("######CCCCC######", "######AABAA######", "######CCYCC######", "########Y########",
                            "########Y########", "########Y########", "CAC###CAYAC###CAC", "CAC###CWWWC###CAC",
                            "CBYYYYYWBWYYYYYBC", "CAC###CWWWC###CAC", "CAC###CAYAC###CAC", "########Y########",
                            "########Y########", "########Y########", "######CCYCC######", "######AABAA######",
                            "######CCCCC######")
                    .aisle("#######CCC#######", "#######AAA#######", "#######CCC#######", "#################",
                            "#################", "#################", "#######CCC#######", "CAC###CCYCC###CAC",
                            "CAC###CYDYC###CAC", "CAC###CCYCC###CAC", "#######CCC#######", "#################",
                            "#################", "#################", "#######CCC#######", "#######AAA#######",
                            "#######CCC#######")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#################", "########Y########",
                            "#E#####YDY#####E#", "########Y########", "#################", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "#################", "#################",
                            "#################", "#################", "#######CCC#######", "######CCYCC######",
                            "#E####CYDYC####E#", "######CCYCC######", "#######CCC#######", "#################",
                            "#################", "#################", "#################", "########E########",
                            "#################")
                    .aisle("#################", "########E########", "########E########", "########E########",
                            "########E########", "########E########", "#######AAA#######", "######AABAA######",
                            "#EEEEEABDBAEEEEE#", "######AABAA######", "#######AAA#######", "########E########",
                            "########E########", "########E########", "########E########", "########E########",
                            "#################")
                    .aisle("#################", "#################", "#################", "#################",
                            "#################", "#################", "#######CCC#######", "######CCCCC######",
                            "######CCKCC######", "######CCCCC######", "#######CCC#######", "#################",
                            "#################", "#################", "#################", "#################",
                            "#################")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("Y", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("W", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get()))
                    .where("D", blocks("advanced_ae:quantum_alloy_block"))
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.CosmicTungsten)))
                    .where("B", Predicates.blocks(SoGCasings.FUSION_COIL_BLOCK_MK_II.get()))
                    .where("A", Predicates.blocks(ELECTROLYTIC_CELL.get()))
                    .where("C", Predicates.blocks(SoGCasings.QUANTUM_CASING.get())
                            .setMinGlobalLimited(265)
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_LASER))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/quantum_casing"),
                    GTCEu.id("gtceu:block/multiblock/implosion_compressor"))
            .register();

    public static void init() {}
}
