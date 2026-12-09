package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.blocks.SoGActiveCasings;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SolarAlloyForge {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SOLAR_ALLOY_FORGE = REGISTRATE
            .multiblock("solar_alloy_forge", WorkableElectricMultiblockMachine::new)
            .langValue("Solar Alloy Forge")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.SOLAR_FORGING_RECIPES,
                    SoGRecipeTypes.SOLAR_ALLOY_SMELTING_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ORBITAL_SPACE_CONTAINMENT_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA", "AAAABBBAAAA", "AAAABBBAAAA",
                            "AAAABBBAAAA", "AAAAABAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAABAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAABAAABAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AAAABBBAAAA", "AAAAAAAAAAA", "AAAABBBAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAABAAAAA", "AAAAABAAAAA", "AAAABBBAAAA", "AAAABIBAAAA", "AAAABBBAAAA", "AAAAABAAAAA",
                            "AAAAEEEAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AABAAAAABAA", "AABAAAAABAA", "AABAAAAABAA",
                            "AABAAAAABAA", "AABAAAAABAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA",
                            "AAAAABAAAAA")
                    .aisle("AAABBBBBAAA", "AAAAFFFAAAA", "AAABGGGBAAA", "AAAAEEEAAAA", "AAAAEEEAAAA", "AAAAEEEAAAA",
                            "AAAAEEEAAAA", "AAAAEEEAAAA", "AAABGGGBAAA", "AAABGGGBAAA", "AAABGGGBAAA", "AAAAHHHAAAA",
                            "AAAEEEEEAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "ABAAAAAAABA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AABBBBBBBAA", "AAAFAAAFAAA", "AABGAAAGBAA", "AAAEAAAEAAA", "AAAEAAAEAAA", "AAAEAAAEAAA",
                            "AAAEAAAEAAA", "AAAEAAAEAAA", "AABGAAAGBAA", "AABGAAAGBAA", "AABGAAAGBAA", "AAAHFFFHAAA",
                            "AAEEAAAEEAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "BAAAAAAAAAB", "BAAAAAAAAAB",
                            "BAAAAAAAAAB", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AABBBBBBBAA", "AAAFAIAFAAA", "AABGAIAGBAA", "AAAEAIAEAAA", "AAAEAIAEAAA", "AAAEAIAEAAA",
                            "AABEAIAEBAA", "AABEAIAEBAA", "AABGAIAGBAA", "AAIGAIAGIAA", "AABGAIAGBAA", "AABHFFFHBAA",
                            "ABEEAAAEEBA", "ABAAAAAAABA", "ABAAAAAAABA", "BAAAAAAAAAB", "BAAAAAAAAAB", "BAAAAAAAAAB",
                            "BAAAAAAAAAB", "BAAAAAAAAAB", "ABAAAAAAABA", "ABAAAAAAABA", "ABAAAAAAABA", "AABAAAAABAA",
                            "AABAAAAABAA")
                    .aisle("AABBBBBBBAA", "AAAFAAAFAAA", "AABGAAAGBAA", "AAAEAAAEAAA", "AAAEAAAEAAA", "AAAEAAAEAAA",
                            "AAAEAAAEAAA", "AAAEAAAEAAA", "AABGAAAGBAA", "AABGAAAGBAA", "AABGAAAGBAA", "AAAHFFFHAAA",
                            "AAEEAAAEEAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "BAAAAAAAAAB", "BAAAAAAAAAB",
                            "BAAAAAAAAAB", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AAABBBBBAAA", "AAAAFFFAAAA", "AAABGGGBAAA", "AAAAEEEAAAA", "AAAAEJEAAAA", "AAAAEEEAAAA",
                            "AAAAEEEAAAA", "AAAAEEEAAAA", "AAABGGGBAAA", "AAABGGGBAAA", "AAABGGGBAAA", "AAAAHHHAAAA",
                            "AAAEEEEEAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "ABAAAAAAABA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AAAABBBAAAA", "AAAAAAAAAAA", "AAAABBBAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAABAAAAA", "AAAAABAAAAA", "AAAABBBAAAA", "AAAABIBAAAA", "AAAABBBAAAA", "AAAAABAAAAA",
                            "AAAAEEEAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AABAAAAABAA", "AABAAAAABAA", "AABAAAAABAA",
                            "AABAAAAABAA", "AABAAAAABAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA",
                            "AAAAABAAAAA")
                    .aisle("AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAABAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAABAAABAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAABAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .aisle("AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAABAAAAA", "AAAABBBAAAA", "AAAABBBAAAA",
                            "AAAABBBAAAA", "AAAAABAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA", "AAAAAAAAAAA",
                            "AAAAAAAAAAA")
                    .where("J", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(SoGCasings.SPACE_RESISTANT_ORBITAL_CASING.get()))
                    .where("F", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("G", Predicates.blocks(SoGCasings.HIGHLY_SUPERCONDUCTING_COIL_BLOCK.get()))
                    .where("H", Predicates.blocks(SoGCasings.ORBITAL_PIPE_CASING.get()))
                    .where("I", Predicates.blocks(SoGActiveCasings.ORBITAL_SOLAR_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.ORBITAL_SPACE_CONTAINMENT_CASING.get())
                            .setMinGlobalLimited(70)
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/orbital_space_containment_casing"),
                    GTCEu.id("soggtaddon:block/gui/machine_controller/solar_alloy_forge"))
            .register();

    public static void init() {}
}
