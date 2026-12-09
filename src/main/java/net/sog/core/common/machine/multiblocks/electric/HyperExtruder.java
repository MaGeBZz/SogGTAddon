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
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperExtruder {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_EXTRUDER = REGISTRATE
            .multiblock("hyper_extruder", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Extruder")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    GTRecipeTypes.EXTRUDER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAABBBBBBB", "AAAABCCCCCB", "AAAABCCCCCB", "AAAABCCCCCB", "AAAABBBBBBB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCCCCCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("AAAABCCCCCB", "AAAACCDDDCC", "AAAACCEEECC", "AAAACCDDDCC", "AAAABCFFFCB")
                    .aisle("BBBBBCCCCCB", "BCCCBCDDDCC", "BCCCBCEEECC", "BCCCBCDDDCC", "BBBBBCFFFCB")
                    .aisle("BCCCCCCCCCB", "CEEECCDDDCC", "CGGGCCEEECC", "CEEECCDDDCC", "BCCCCCFFFCB")
                    .aisle("BCCCCCCCCCB", "CEEECCDDDCC", "CGGGCCEEECC", "CEEECCDDDCC", "BCCCCCFFFCB")
                    .aisle("BCCCCCCCCCB", "CEEECCDDDCC", "CGGGCCEEECC", "CEEECCDDDCC", "BCCCCCCCCCB")
                    .aisle("BBBBBBBBBBB", "BCHCCCCCCCB", "BCCCCCCCCCB", "BCCCCCCCCCB", "BBBBBBBBBBB")
                    .where("H", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("D", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("F", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("G", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_STRESS_PROOF.get())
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
                    GTCEu.id("soggtaddon:block/casings/eternity_casing"),
                    GTCEu.id("gtceu:block/machines/extruder"))
            .register();

    public static void init() {}
}
