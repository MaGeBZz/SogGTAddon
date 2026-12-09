package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.CoilWorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeDehydrationUnit {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_DEHYDRATION_UNIT = REGISTRATE
            .multiblock("large_dehydration_unit", CoilWorkableElectricMultiblockMachine::new)
            .langValue("Large Dehydration Unit")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.DEHYDRATION_UNIT_RECIPES,
                    GTRecipeTypes.PYROLYSE_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers::pyrolyseOvenOverclock)
            .appearanceBlock(GTBlocks.CASING_STAINLESS_CLEAN)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBBBBB", "BGGGGGGGB", "BGGGGGGGB", "BGGGGGGGB", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "HVVVVVVVH", "DVDDDDDVD", "HVVVVVVVH", "BGGGGGGGB")
                    .aisle("BBBBBBBBB", "DVDDDDDVD", "DPPPPPPPM", "DVDDDDDVD", "BGGGGGGGB")
                    .aisle("BBBBBBBBB", "HVVVVVVVH", "DVDDDDDVD", "HVVVVVVVH", "BGGGGGGGB")
                    .aisle("BBBBKBBBB", "BGGGGGGGB", "BGGGGGGGB", "BGGGGGGGB", "BBBBBBBBB")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('G', Predicates.blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where('H', Predicates.blocks(GTBlocks.HERMETIC_CASING_HV.get()))
                    .where('D', Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where('P', Predicates.blocks(GTBlocks.CASING_TITANIUM_PIPE.get()))
                    .where('V', Predicates.heatingCoils())
                    .where('M', Predicates.abilities(PartAbility.MUFFLER).setExactLimit(1))
                    .where('B', Predicates.blocks(GTBlocks.CASING_STAINLESS_CLEAN.get())
                            .setMinGlobalLimited(15)
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("block/casings/solid/machine_casing_clean_stainless_steel"),
                    GTCEu.id("block/multiblock/cracking_unit"))
            .register();

    public static void init() {}
}
