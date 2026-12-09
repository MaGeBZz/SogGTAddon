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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperMixer {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_MIXER = REGISTRATE
            .multiblock("hyper_mixer", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Mixer")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(GTRecipeTypes.MIXER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("ABBBBBBBA", "ABCCCCCBA", "ABCCCCCBA", "ABCCCCCBA", "ABCCCCCBA", "ABCCCCCBA", "ABCCCCCBA",
                            "ABCCCCCBA", "ABCCCCCBA", "ABCCCCCBA", "ABBBBBBBA", "AAAADAAAA", "AAAAAAAAA")
                    .aisle("BCCCCCCCB", "BAAFGFAAB", "BGAFAFAGB", "BAAFGFAAB", "BGAFAFAGB", "BAAFGFAAB", "BAAAAAAAB",
                            "BAAAAAAAB", "BAAAAAAAB", "BAAAAAAAB", "BFFFFFFFB", "ADDDDDDDA", "AAAAAAAAA")
                    .aisle("BCCCCCCCB", "CAAFGFAAC", "CAGFAFGAC", "CAAFGFAAC", "CAGFAFGAC", "CAAFGFAAC", "CAAHHHAAC",
                            "CAAHHHAAC", "CAAHHHAAC", "CAAHHHAAC", "BFAHHHAFB", "ADAHDHADA", "AAAAAAAAA")
                    .aisle("BCCCCCCCB", "CFFGIGFFC", "CFFGGGFFC", "CFFGIGFFC", "CFFGGGFFC", "CFFGIGFFC", "CAHHIHHAC",
                            "CAHHIHHAC", "CAHHIHHAC", "CAHHIHHAC", "BFHHIHHFB", "ADHHIHHDA", "AAAAJAAAA")
                    .aisle("BCCCCCCCB", "CGGIIIGGC", "CAAGKGAAC", "CGGIKIGGC", "CAAGKGAAC", "CGGIKIGGC", "CAHIKIHAC",
                            "CAHIKIHAC", "CAHIKIHAC", "CAHIKIHAC", "BFHIKIHFB", "DDDIKIDDD", "AAAJJJAAA")
                    .aisle("BCCCCCCCB", "CFFGIGFFC", "CFFGGGFFC", "CFFGIGFFC", "CFFGGGFFC", "CFFGIGFFC", "CAHHIHHAC",
                            "CAHHIHHAC", "CAHHIHHAC", "CAHHIHHAC", "BFHHIHHFB", "ADHHIHHDA", "AAAAJAAAA")
                    .aisle("BCCCCCCCB", "CAAFGFAAC", "CAGFAFGAC", "CAAFGFAAC", "CAGFAFGAC", "CAAFGFAAC", "CAAHHHAAC",
                            "CAAHHHAAC", "CAAHHHAAC", "CAAHHHAAC", "BFAHHHAFB", "ADAHDHADA", "AAAAAAAAA")
                    .aisle("BCCCCCCCB", "BAAFGFAAB", "BGAFAFAGB", "BAAFGFAAB", "BGAFAFAGB", "BAAFGFAAB", "BAAAAAAAB",
                            "BAAAAAAAB", "BAAAAAAAB", "BAAAAAAAB", "BFFFFFFFB", "ADDDDDDDA", "AAAAAAAAA")
                    .aisle("ABBBBBBBA", "ABCBLBCBA", "ABCBBBCBA", "ABCMNMCBA", "ABCMNMCBA", "ABCMNMCBA", "ABCMNMCBA",
                            "ABCMNMCBA", "ABCMNMCBA", "ABCMNMCBA", "ABBBBBBBA", "AAAADAAAA", "AAAAAAAAA")
                    .where("L", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("D", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Eternity)))
                    .where("F", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("G", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_PEEK.get()))
                    .where("H", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("I", Predicates.blocks(GTBlocks.CASING_TITANIUM_GEARBOX.get()))
                    .where("J", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("K", Predicates.blocks(GTBlocks.CASING_STAINLESS_STEEL_GEARBOX.get()))
                    .where("M", Predicates.blocks(GTBlocks.CASING_EXTREME_ENGINE_INTAKE.get()))
                    .where("N", Predicates.blocks(GTBlocks.FIREBOX_TUNGSTENSTEEL.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_REACTION_SAFE.get())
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
                    GTCEu.id("gtceu:block/machines/mixer"))
            .register();

    public static void init() {}
}
