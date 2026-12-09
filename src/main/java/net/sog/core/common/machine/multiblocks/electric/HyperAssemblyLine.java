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
import com.gregtechceu.gtceu.common.data.*;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGBlocksAndCoils;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperAssemblyLine {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_ASSEMBLY_LINE = REGISTRATE
            .multiblock("hyper_assembly_line", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Assembly Line")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.HYPER_COMPONENT_ASSEMBLING_RECIPES,
                    GTRecipeTypes.ASSEMBLY_LINE_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.DRACONIC_ASSEMBLY_LINE_GRATING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBBBBBBBBBBBBB", "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC",
                            "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC", "EEEEEEEEEEEEEEEEE", "AAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBBBBBBBBBBBBB", "GGGGGGGGGGGGGGGGG", "GHHHHHHHHHHHHHHHG", "GGGGGGGGGGGGGGGGG",
                            "GHHHHHHHHHHHHHHHG", "GGGGGGGGGGGGGGGGG", "EIIIIIIIIIIIIIIIE", "BBBBBBBBBBBBBBBBB",
                            "AAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBBBBBBBBBBBBB", "GJJJJJJJJJJJJJJJG", "KLLLLLLLLLLLLLLLK", "KLLLLLLLLLLLLLLLK",
                            "KLLLLLLLLLLLLLLLK", "GJJJJJJJJJJJJJJJG", "EIIIIIIIIIIIIIIIE", "BLLLLLLLLLLLLLLLB",
                            "ABBBBBBBBBBBBBBBA")
                    .aisle("BBBBBBBBBBBBBBBBB", "GJJJJJJJJJJJJJJJG", "KLLLLLLLLLLLLLLLK", "KKKKKKKKKKKKKKKKK",
                            "KLLLLLLLLLLLLLLLK", "GJJJJJJJJJJJJJJJG", "EIIIIIIIIIIIIIIIE", "BLLLLLLLLLLLLLLLB",
                            "ABBBBBBBBBBBBBBBA")
                    .aisle("BBBBBBBBBBBBBBBBB", "GJJJJJJJJJJJJJJJG", "KLLLLLLLLLLLLLLLK", "KLLLLLLLLLLLLLLLK",
                            "KLLLLLLLLLLLLLLLK", "GJJJJJJJJJJJJJJJG", "EIIIIIIIIIIIIIIIE", "BLLLLLLLLLLLLLLLB",
                            "ABBBBBBBBBBBBBBBA")
                    .aisle("BBBBBBBBBBBBBBBBB", "GGGGGGGGGGGGGGGGG", "GHHHHHHHHHHHHHHHG", "GGGGGGGGGGGGGGGGG",
                            "GHHHHHHHHHHHHHHHG", "GGGGGGGGGGGGGGGGG", "EIIIIIIIIIIIIIIIE", "BBBBBBBBBBBBBBBBB",
                            "AAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBBBBBBBBBBBBB", "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC",
                            "CDDDDDDDDDDDDDDDC", "CDDDDDDDDDDDDDDDC", "EEEEEEEEEEEEEEEEM", "AAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAA")
                    .where("M", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("D", Predicates.blocks(SoGTransparentBlocks.ATOMIC_ALLOY_PLATED_GLASS.get()))
                    .where("G", Predicates.blocks(SoGCasings.ETERNITY_ASSEMBLY_CONTROL_CASING.get()))
                    .where("H", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("I", Predicates.blocks(GTBlocks.CASING_ASSEMBLY_LINE.get()))
                    .where("J", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            SoGMaterials.Eternity)))
                    .where("C", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.PureCosmicMatter)))
                    .where("K", Predicates.blocks(SoGBlocksAndCoils.AWAKENED_DRACONIUM_COIL_BLOCK.get()))
                    .where("L", Predicates.blocks(SoGCasings.FUSION_COIL_BLOCK_MK_III.get()))
                    .where("E", Predicates.blocks(SoGCasings.DRACONIC_ASSEMBLY_LINE_GRATING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/draconic_assembly_line_grating"),
                    GTCEu.id("gtceu:block/multiblock/assembly_line"))
            .register();

    public static void init() {}
}
