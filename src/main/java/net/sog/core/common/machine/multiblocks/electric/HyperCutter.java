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
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperCutter {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_CUTTER = REGISTRATE
            .multiblock("hyper_cutter", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Cutter")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    GTRecipeTypes.CUTTER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("ABA", "BBB", "ABA")
                    .aisle("CCC", "CCC", "CCC")
                    .aisle("CCC", "CDC", "CCC")
                    .aisle("CCC", "CKC", "CCC")
                    .where('A', Predicates.any())
                    .where('K', Predicates.controller(Predicates.blocks(definition.get())))
                    .where('B', Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Eternity)))
                    .where('D', Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where('C', Predicates.blocks(SoGCasings.ETERNITY_CASING.get())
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
                                    PartAbility.PARALLEL_HATCH,
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/eternity_casing"),
                    GTCEu.id("gtceu:block/machines/cutter"))
            .register();

    public static void init() {}
}
