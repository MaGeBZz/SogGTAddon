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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperCrystallizationChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_CRYSTALLIZATION_CHAMBER = REGISTRATE
            .multiblock("hyper_crystallization_chamber", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Crystallization Chamber")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.HYPER_CRYSTALLIZATION_CHAMBER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UXV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("aaabbbaaa", "aaaaaaaaa", "aaaaaaaaa", "aaaaaaaaa", "aaabbbaaa")
                    .aisle("abbbbbbba", "aaaacaaaa", "aaaacaaaa", "aaaacaaaa", "abbbbbbba")
                    .aisle("abbdddbba", "aaceeecaa", "aaceeecaa", "aaceeecaa", "abbdddbba")
                    .aisle("bbdddddbb", "aaefffeaa", "aaefffeaa", "aaefffeaa", "bbdddddbb")
                    .aisle("bbdddddbb", "acefgfeca", "acefgfeca", "acefgfeca", "bbdddddbb")
                    .aisle("bbdddddbb", "aaefffeaa", "aaefffeaa", "aaefffeaa", "bbdddddbb")
                    .aisle("abbdddbba", "aaceeecaa", "aaceeecaa", "aaceeecaa", "abbdddbba")
                    .aisle("abbbbbbba", "aaaacaaaa", "aaaacaaaa", "aaaacaaaa", "abbbbbbba")
                    .aisle("aaabhbaaa", "aaaaaaaaa", "aaaaaaaaa", "aaaaaaaaa", "aaabbbaaa")
                    .where("h", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("a", Predicates.any())
                    .where("c", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.PureCosmicMatter)))
                    .where("d", Predicates.blocks(SoGCasings.SPACE_RESISTANT_ORBITAL_CASING.get()))
                    .where("e", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("f", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("g", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("b", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.PARALLEL_HATCH,
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/semi_stable_casing"),
                    GTCEu.id("gtceu:block/machines/autoclave"))
            .register();

    public static void init() {}
}
