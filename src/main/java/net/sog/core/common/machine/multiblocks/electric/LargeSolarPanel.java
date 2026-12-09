package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMachines;

import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeSolarPanel {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_SOLAR_PANEL = REGISTRATE
            .multiblock("large_solar_panel", WorkableElectricMultiblockMachine::new)
            .langValue("Large Solar Panel")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.LARGE_SOLAR_PANEL_RECIPES)
            .noRecipeModifier()
            .regressWhenWaiting(false)
            .appearanceBlock(GTBlocks.MACHINE_CASING_HV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#BBB#", "#CCC#", "#####")
                    .aisle("CCCCC", "B###B", "CTTTC", "#TOT#")
                    .aisle("CCCCC", "B###B", "COOOC", "#TOT#")
                    .aisle("CCCCC", "B###B", "CTTTC", "#TOT#")
                    .aisle("#CKC#", "#CCC#", "#CCC#", "#####")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('#', Predicates.any())
                    .where('B', Predicates.blocks(GTBlocks.CLEANROOM_GLASS.get()))
                    .where('O', Predicates.blocks(Blocks.BLUE_STAINED_GLASS))
                    .where('T', Predicates.blocks(Blocks.LIGHT_BLUE_STAINED_GLASS))
                    .where('C', Predicates.blocks(GTBlocks.CASING_STAINLESS_CLEAN.get())
                            .or(Predicates.abilities(PartAbility.OUTPUT_ENERGY))
                            .or(Predicates.blocks(GTMachines.ITEM_IMPORT_BUS[GTValues.ULV].getBlock())))
                    .build())
            .workableCasingModel(
                    GTCEu.id("block/casings/solid/machine_casing_clean_stainless_steel"),
                    GTCEu.id("block/multiblock/hpca"))
            .register();

    public static void init() {}
}
