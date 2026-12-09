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
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperBioLab {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_BIO_LAB = REGISTRATE
            .multiblock("hyper_bio_lab", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Bio-Lab")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.HYPER_BIO_LAB_RECIPES,
                    SoGRecipeTypes.LARGE_BACTERIAL_VAT_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.PLASTCRETE)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa",
                            "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa",
                            "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                    .aisle("aaabcccbaaa", "aaabcccbaaa", "aaaacccaaaa", "aaaacccaaaa", "aaabbbbbaaa", "aaabbbbbaaa",
                            "aaabdddbaaa", "aaaadddaaaa", "aaaadddaaaa", "aaaadddaaaa", "aaabbbbbaaa", "aaabeeebaaa",
                            "aaabfffbaaa", "aaaaafaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                    .aisle("aabcgggcbaa", "aabcaaacbaa", "aabcahacbaa", "aaacacacaaa", "aaacaaacaaa", "aabbahabbaa",
                            "aabbaeabbaa", "aabdaeadbaa", "aaadaeadaaa", "aaadacadaaa", "aaadiiidaaa", "aabbicibbaa",
                            "aabeeeeebaa", "aabfffffbaa", "aaaafffaaaa", "aaaaaaaaaaa")
                    .aisle("abcgggggcba", "abcahahacba", "abcaahaacba", "abcaacaacba", "aacahahacaa", "aacaahaacaa",
                            "abbaabaabba", "abbaabaabba", "abdaaaaadba", "aadaacaadaa", "aadiaaaidaa", "aadiacaidaa",
                            "abbiiiiibba", "abeeeeeeeba", "abfffffffba", "aaaafffaaaa")
                    .aisle("hbcggcggcbh", "hbcaacaacbh", "hkchhchhckh", "hbcccccccbh", "hacaacaacah", "hachhchhcah",
                            "hbbebbbebbh", "hkbebbbebkh", "hbdeacaedbh", "hadcccccdah", "hadiacaidah", "hadcccccdah",
                            "hbbiiciibbh", "hkeeeeeeekh", "abfffffffba", "aaafffffaaa")
                    .aisle("abcgggggcba", "abcahahacba", "abcaahaacba", "abcaacaacba", "aacahahacaa", "aacaahaacaa",
                            "abbaabaabba", "abbaabaabba", "abdaaaaadba", "aadaacaadaa", "aadiaaaidaa", "aadiacaidaa",
                            "abbiiiiibba", "abeeeeeeeba", "abfffffffba", "aaaafffaaaa")
                    .aisle("aabcgggcbaa", "aabcaaacbaa", "aabcahacbaa", "aaacacacaaa", "aaacaaacaaa", "aabbahabbaa",
                            "aabbaeabbaa", "aabdaeadbaa", "aaadaeadaaa", "aaadacadaaa", "aaadiiidaaa", "aabbicibbaa",
                            "aabeeeeebaa", "aabfffffbaa", "aaaafffaaaa", "aaaaaaaaaaa")
                    .aisle("aaabcccbaaa", "aaabcccbaaa", "aaaacccaaaa", "aaaacccaaaa", "aaabbbbbaaa", "aaabbbbbaaa",
                            "aaabdddbaaa", "aaaadddaaaa", "aaaadddaaaa", "aaaadddaaaa", "aaabbbbbaaa", "aaabeeebaaa",
                            "aaabfffbaaa", "aaaaafaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                    .aisle("aaaabbbaaaa", "aaaablbaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa",
                            "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaabbbaaaa", "aaaabbbaaaa", "aaaabbbaaaa",
                            "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                    .where("l", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("a", Predicates.any())
                    .where("c", Predicates.blocks(SoGCasings.NEUTRONIUM_CASING.get()))
                    .where("d", blocks("phoenix_gregic_additons:blazing_filter_casing"))
                    .where("e", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("f", Predicates.blocks(GTBlocks.CLEANROOM_GLASS.get()))
                    .where("g", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("h", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.Neutronium)))
                    .where("i", Predicates.blocks(SoGCasings.HIGHLY_SUPERCONDUCTING_COIL_BLOCK.get()))
                    .where("k", Predicates.blocks(GTBlocks.HERMETIC_CASING_UHV.get()))
                    .where("b", Predicates.blocks(GTBlocks.PLASTCRETE.get())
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
                    GTCEu.id("gtceu:block/casings/cleanroom/plascrete"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
