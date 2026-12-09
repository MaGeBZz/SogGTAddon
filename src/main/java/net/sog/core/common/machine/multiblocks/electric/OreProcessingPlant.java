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

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class OreProcessingPlant {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition ORE_PROCESSING_PLANT = REGISTRATE
            .multiblock("ore_processing_plant", WorkableElectricMultiblockMachine::new)
            .langValue("Ore Processing Plant")
            .rotationState(RotationState.ALL)
            .recipeTypes(SoGRecipeTypes.ORE_PROCESSING_PLANT_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.HIGH_POWER_MACERATION_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#C#C#", "#C#C#", "#CCC#", "CCCCC", "#CCC#")
                    .aisle("CCCCC", "CBCBC", "CBBBC", "CBBBC", "COOOC")
                    .aisle("#CCC#", "#CBC#", "CBBBC", "CBBBC", "COOOC")
                    .aisle("CCCCC", "CBCBC", "CBBBC", "CBBBC", "COOOC")
                    .aisle("#C#C#", "#C#C#", "#CCC#", "CCKCC", "#CCC#")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("O", air())
                    .where("B", Predicates.blocks(SoGCasings.HIGH_POWER_CRUSHING_WHEELS.get()))
                    .where("C", Predicates.blocks(SoGCasings.HIGH_POWER_MACERATION_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE,
                                    PartAbility.PARALLEL_HATCH))
                            .or(Predicates.abilities(PartAbility.INPUT_LASER)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/high_power_maceration_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
