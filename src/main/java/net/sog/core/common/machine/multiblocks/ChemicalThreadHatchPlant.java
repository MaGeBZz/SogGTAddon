package net.sog.core.common.machine.multiblocks;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.SoGRecipeModifiers;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.helper.ThreadHatchCoilMachine;
import net.sog.core.common.machine.threadhatches.ThreadHatch;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ChemicalThreadHatchPlant {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CHEMICAL_PLANT = REGISTRATE
            .multiblock("chemical_thread_hatch_plant", ThreadHatchCoilMachine::new)
            .langValue("Chemical Thread Hatch Plant")
            .rotationState(RotationState.ALL)
            .recipeTypes(GTRecipeTypes.CHEMICAL_RECIPES, GTRecipeTypes.LARGE_CHEMICAL_RECIPES,
                    SoGRecipeTypes.CHEMICAL_PLANT_RECIPES)
            .recipeModifiers(GTRecipeModifiers.PARALLEL_HATCH, SoGRecipeModifiers::chemicalPlantOverclock)
            .appearanceBlock(GTBlocks.CASING_PTFE_INERT)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("X   X", "XXXXX", "X   X", "XXXXX", "X   X")
                    .aisle("XXXXX", "XCCCX", "XPPPX", "XCCCX", "XXXXX")
                    .aisle("X   X", "XPPPX", "XCCCX", "XPPPX", "X   X")
                    .aisle("XXXXX", "XCCCX", "XPPPX", "XCCCX", "XXXXX")
                    .aisle("X   X", "SXXXX", "X   X", "XXXXX", "X   X")
                    .where('S', controller(blocks(definition.getBlock())))
                    .where(' ', any())
                    .where('C', heatingCoils())
                    .where('P', blocks(GTBlocks.CASING_POLYTETRAFLUOROETHYLENE_PIPE.get()))
                    .where('X', blocks(GTBlocks.CASING_PTFE_INERT.get()).setMinGlobalLimited(40)
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2)
                                    .setMinGlobalLimited(1))
                            .or(autoAbilities(true, false, true))
                            .or(abilities(ThreadHatch.ABILITY).setMaxGlobalLimited(1)))
                    .build())

            .workableCasingModel(
                    GTCEu.id("block/casings/solid/machine_casing_inert_ptfe"),
                    GTCEu.id("block/multiblock/large_chemical_reactor"))
            .register();

    public static void init() {}
}
