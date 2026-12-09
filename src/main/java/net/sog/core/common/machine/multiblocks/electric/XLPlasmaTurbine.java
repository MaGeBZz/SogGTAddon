package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class XLPlasmaTurbine {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition XL_PLASMA_TURBINE = REGISTRATE
            .multiblock("xl_plasma_turbine", WorkableElectricMultiblockMachine::new)
            .langValue("XL Plasma Turbine")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.XL_PLASMA_TURBINE_RECIPES)
            .recipeModifiers()
            .appearanceBlock(SoGCasings.NAQUADRIA_TURBINE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#CCC#", "#CLC#", "#CCC#", "#COC#", "#CCC#", "#CCC#")
                    .aisle("CCCCC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CCCCC")
                    .aisle("CCCCC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CCYCC")
                    .aisle("CCCCC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CTTTC", "CCCCC")
                    .aisle("#CKC#", "#CCC#", "#CCC#", "#CCC#", "#CCC#", "#CCC#", "#CCC#")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("T", Predicates.blocks(GTBlocks.COIL_NAQUADAH.get()))
                    .where("L", Predicates.abilities(PartAbility.MAINTENANCE))
                    .where("O", Predicates.abilities(PartAbility.MUFFLER))
                    .where("C", Predicates.blocks(SoGCasings.NAQUADRIA_TURBINE_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS)))
                    .where("Y", Predicates.abilities(
                            PartAbility.OUTPUT_ENERGY,
                            PartAbility.SUBSTATION_OUTPUT_ENERGY,
                            PartAbility.OUTPUT_LASER))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/naquadria_turbine_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
