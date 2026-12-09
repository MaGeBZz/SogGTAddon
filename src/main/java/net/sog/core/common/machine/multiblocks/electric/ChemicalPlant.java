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

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ChemicalPlant {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CHEMICAL_PLANT = REGISTRATE
            .multiblock("chemical_plant", WorkableElectricMultiblockMachine::new)
            .langValue("Chemical Plant")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.CHEMICAL_PLANT_RECIPES,
                    GTRecipeTypes.LARGE_CHEMICAL_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.CASING_PTFE_INERT)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("##AAA##", "##CCC##", "##CCC##", "##CCC##", "##CCC##", "##CCC##", "##AAA##")
                    .aisle("#AAAAA#", "#CDDDC#", "#CFFFC#", "#CDDDC#", "#CFFFC#", "#CDDDC#", "#AAAAA#")
                    .aisle("AAAAAAA", "CDEEEDC", "CFEEEFC", "CDEEEDC", "CFEEEFC", "CDEEEDC", "AAAAAAA")
                    .aisle("AAAAAAA", "CDEEEDC", "CFEEEFC", "CDEEEDC", "CFEEEFC", "CDEEEDC", "AAAAAAA")
                    .aisle("AAAAAAA", "CDEEEDC", "CFEEEFC", "CDEEEDC", "CFEEEFC", "CDEEEDC", "AAAAAAA")
                    .aisle("#AAAAA#", "#CDDDC#", "#CFFFC#", "#CDDDC#", "#CFFFC#", "#CDDDC#", "#AAAAA#")
                    .aisle("##AKA##", "##CCC##", "##CCC##", "##CCC##", "##CCC##", "##CCC##", "##AAA##")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("C", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("D", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("E", Predicates.blocks(GTBlocks.SUPERCONDUCTING_COIL.get()))
                    .where("F", Predicates.blocks(GTBlocks.CASING_GRATE.get()))
                    .where("A", Predicates.blocks(GTBlocks.CASING_PTFE_INERT.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE))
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
                    GTCEu.id("gtceu:block/casings/solid/machine_casing_inert_ptfe"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
