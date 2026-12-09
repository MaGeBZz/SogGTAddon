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
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ChaoticFusionInjector {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CHAOTIC_FUSION_INJECTOR = REGISTRATE
            .multiblock("chaotic_fusion_injector", WorkableElectricMultiblockMachine::new)
            .langValue("Chaotic Fusion Injector")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.BASIC_INJECTOR_RECIPES,
                    SoGRecipeTypes.WYVERN_INJECTOR_RECIPES,
                    SoGRecipeTypes.DRACONIC_INJECTOR_RECIPES,
                    SoGRecipeTypes.CHAOTIC_INJECTOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCCCC#", "###C###", "###C###", "###C###", "###C###", "###C###", "###C###", "#CCCCC#")
                    .aisle("CCCCCCC", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "CCCCCCC")
                    .aisle("CCCCCCC", "###E###", "#######", "#######", "#######", "#######", "###E###", "CCCCCCC")
                    .aisle("CCCECCC", "CEEEEEC", "CE#Y#EC", "CE#Y#EC", "CE#Y#EC", "CE#Y#EC", "CEEEEEC", "CCCECCC")
                    .aisle("CCCCCCC", "###E###", "#######", "#######", "#######", "#######", "###E###", "CCCCCCC")
                    .aisle("CCCCCCC", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "#Y#E#Y#", "CCCCCCC")
                    .aisle("#CCKCC#", "###C###", "###C###", "###C###", "###C###", "###C###", "###C###", "#CCCCC#")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where('#', Predicates.any())
                    .where("Y", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            SoGMaterials.Chaos)))
                    .where("E", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("C", Predicates.blocks(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.PARALLEL_HATCH))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE,
                                    PartAbility.MUFFLER))
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY)
                                    .setExactLimit(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/highly_reinforced_radioactive_casing"),
                    GTCEu.id("gtceu:block/multiblock/power_substation"))
            .register();

    public static void init() {}
}
