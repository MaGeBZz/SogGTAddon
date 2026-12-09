package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class TectonicalPlateAccelerator {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition TECTONIC_PLATE_ACCELERATOR = REGISTRATE
            .multiblock("tectonic_plate_accelerator", WorkableElectricMultiblockMachine::new)
            .langValue("Tectonic Plate Accelerator")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.TECTONICAL_PLATE_ACCELERATOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_IV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCCCC", "CGGGGGC", "CGGGGGC", "CGGGGGC", "CCCCCCC")
                    .aisle("CCCCCCC", "CIIPMMC", "CIIPMMC", "CIIPMMC", "CCCCCCC")
                    .aisle("CCCCCCC", "CIIRMMC", "CIIRMMC", "CIIRMMC", "CCCCCCC")
                    .aisle("CCCKCCC", "CGGGGGC", "CGGGGGC", "CGGGGGC", "CCCCCCC")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("G", Predicates.blocks(GTBlocks.CASING_LAMINATED_GLASS.get()))
                    .where("P", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("I", Predicates.blocks(Blocks.BLUE_ICE))
                    .where("M", Predicates.blocks(Blocks.MAGMA_BLOCK))
                    .where("R", Predicates.blocks(GTBlocks.RED_GRANITE.get()))
                    .where("C", Predicates.blocks(GTBlocks.CASING_INVAR_HEATPROOF.get())
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/solid/machine_casing_heatproof"),
                    GTCEu.id("gtceu:block/machines/rock_crusher"))
            .register();

    public static void init() {}
}
