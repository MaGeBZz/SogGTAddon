package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class FusionReactorMK5 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition FUSION_REACTOR_MK5 = REGISTRATE
            .multiblock("fusion_reactor_mk5", WorkableElectricMultiblockMachine::new)
            .langValue("Fusion Reactor Computer MK V")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.FUSION_REACTOR_MK5_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.FUSION_MACHINE_CASING_MK_V)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAAAAAAAAAAAAAAAAAA", "AAAAAAABBBBBBBAAAAAAA", "AAAAAAAAAAAAAAAAAAAAA")
                    .aisle("AAAAAAABBBBBBBAAAAAAA", "AAAAABBDDDDDDDBBAAAAA", "AAAAAAABBBBBBBAAAAAAA")
                    .aisle("AAAAABBAAAAAAABBAAAAA", "AAAABDDBBBEBBBDDBAAAA", "AAAAABBAAAAAAABBAAAAA")
                    .aisle("AAAABAAAAAAAAAAABAAAA", "AAABDBBAAAAAAABBDBAAA", "AAAABAAAAAAAAAAABAAAA")
                    .aisle("AAABAAAAAAAAAAAAABAAA", "AABDBAAAAAAAAAAABDBAA", "AAABAAAAAAAAAAAAABAAA")
                    .aisle("AABAAAAAAAAAAAAAAABAA", "ABDBAAAAAAAAAAAAABDBA", "AABAAAAAAAAAAAAAAABAA")
                    .aisle("AABAAAAAAAAAAAAAAABAA", "ABDBAAAAAAAAAAAAABDBA", "AABAAAAAAAAAAAAAAABAA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("ABAAAAAAAAAAAAAAAAABA", "BDBAAAAAAAAAAAAAAABDB", "ABAAAAAAAAAAAAAAAAABA")
                    .aisle("AABAAAAAAAAAAAAAAABAA", "ABDBAAAAAAAAAAAAABDBA", "AABAAAAAAAAAAAAAAABAA")
                    .aisle("AABAAAAAAAAAAAAAAABAA", "ABDBAAAAAAAAAAAAABDBA", "AABAAAAAAAAAAAAAAABAA")
                    .aisle("AAABAAAAAAAAAAAAABAAA", "AABDBAAAAAAAAAAABDBAA", "AAABAAAAAAAAAAAAABAAA")
                    .aisle("AAAABAAAAAAAAAAABAAAA", "AAABDBBAAAAAAABBDBAAA", "AAAABAAAAAAAAAAABAAAA")
                    .aisle("AAAAABBAAAAAAABBAAAAA", "AAAABDDBBBBBBBDDBAAAA", "AAAAABBAAAAAAABBAAAAA")
                    .aisle("AAAAAAABBBBBBBAAAAAAA", "AAAAABBDDDDDDDBBAAAAA", "AAAAAAABBBBBBBAAAAAAA")
                    .aisle("AAAAAAAAAAAAAAAAAAAAA", "AAAAAAABBBBBBBAAAAAAA", "AAAAAAAAAAAAAAAAAAAAA")
                    .where("E", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("D", Predicates.blocks(SoGCasings.FUSION_COIL_BLOCK_MK_III.get()))
                    .where("B", Predicates.blocks(SoGCasings.FUSION_MACHINE_CASING_MK_V.get())
                            .setMinGlobalLimited(200)
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/fusion_machine_casing_mk_v"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
