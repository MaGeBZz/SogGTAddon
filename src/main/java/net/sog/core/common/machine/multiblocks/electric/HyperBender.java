package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperBender {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_BENDER = REGISTRATE
            .multiblock("hyper_bender", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Bender")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    GTRecipeTypes.BENDER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBBBBBBBB", "BCCCCCCCCCCB", "BCCCCCCCCCCB", "BCCCCCCCCCCB", "BBBBBBBBBBBB")
                    .aisle("BCCCCCCCCCCB", "CDDDCDDDDDDC", "CEEECFFFFFFC", "CDDDCDDDDDDC", "BGGGBCCCCCCB")
                    .aisle("BCCCCCCCCCCB", "CDDDCDDDDDDC", "CEEECFFFFFFC", "CDDDCDDDDDDC", "BGGGBCCCCCCB")
                    .aisle("BCCCCCCCCCCB", "CDDDCDDDDDDC", "CEEECFHHHHFC", "CDDDCDDDDDDC", "BGGGBCCCCCCB")
                    .aisle("BBBBBBBBBBBB", "BCCCBCCCCCCB", "BCICBCGGGGCB", "BCCCBCCCCCCB", "BBBBBBBBBBBB")
                    .where("I", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("B", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("D", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("F", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("G", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("H", Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_GEARBOX.get()))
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
                    GTCEu.id("gtceu:block/machines/bender"))
            .register();

    public static void init() {}
}
