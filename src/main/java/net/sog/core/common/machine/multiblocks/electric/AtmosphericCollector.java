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

import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class AtmosphericCollector {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition ATMOSPHERIC_COLLECTOR = REGISTRATE
            .multiblock("atmospheric_collector", WorkableElectricMultiblockMachine::new)
            .langValue("Atmospheric Collector")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(GTRecipeTypes.GAS_COLLECTOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#CDC#", "#CDC#", "#CCC#", "##C##", "#####")
                    .aisle("CABAC", "C###C", "C###C", "C###C", "#DDD#", "##D##")
                    .aisle("CBBBC", "D###D", "D###D", "C###C", "CDDDC", "#DDD#")
                    .aisle("CABAC", "C###C", "C###C", "C###C", "#DDD#", "##D##")
                    .aisle("#CKC#", "#CDC#", "#CDC#", "#CCC#", "##C##", "#####")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("B", Predicates.blocks(GTBlocks.CASING_ASSEMBLY_LINE.get()))
                    .where("D", Predicates.blocks(GTBlocks.CASING_LAMINATED_GLASS.get()))
                    .where("A", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_WATERTIGHT.get())
                            .or(Predicates.abilities(PartAbility.PARALLEL_HATCH))
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .where("#", Predicates.any())
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/watertight_casing"),
                    GTCEu.id("gtceu:block/machines/gas_collector"))
            .register();

    public static void init() {}
}
