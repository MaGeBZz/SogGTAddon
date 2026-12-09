package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.minecraft.world.level.block.Block;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class DraconiumAssemblyLine {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition DRACONIUM_ASSEMBLY_LINE = REGISTRATE
            .multiblock("draconium_assembly_line", WorkableElectricMultiblockMachine::new)
            .langValue("Draconium Assembly Line")
            .rotationState(RotationState.ALL)
            .recipeTypes(GTRecipeTypes.ASSEMBLY_LINE_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.DRACONIC_ASSEMBLY_LINE_GRATING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBBBBBBBBBBBBB", "CCCCCCCCCCCCCCCCC", "CCCCCCCCCCCCCCCCC", "CCCCCCCCCCCCCCCCC",
                            "DDDDDDDDDDDDDDDDD", "AAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBBBBBBBBBBBBB", "FFFFFFFFFFFFFFFFF", "GGGGGGGGGGGGGGGGG", "FFFFFFFFFFFFFFFFF",
                            "HHHHHHHHHHHHHHHHH", "IIIIIIIIIIIIIIIII")
                    .aisle("BBBBBBBBBBBBBBBBB", "GGGGGGGGGGGGGGGGG", "JJJJJJJJJJJJJJJJJ", "GGGGGGGGGGGGGGGGG",
                            "HHHHHHHHHHHHHHHHH", "IIIIIIIIIIIIIIIII")
                    .aisle("BBBBBBBBBBBBBBBBB", "FFFFFFFFFFFFFFFFF", "GGGGGGGGGGGGGGGGG", "FFFFFFFFFFFFFFFFF",
                            "HHHHHHHHHHHHHHHHH", "IIIIIIIIIIIIIIIII")
                    .aisle("BBBBBBBBBBBBBBBBB", "CCCCCCCCCCCCCCCCC", "CCCCCCCCCCCCCCCCC", "CCCCCCCCCCCCCCCCC",
                            "DDDDDDDDDDDDDDDLK", "AAAAAAAAAAAAAAAAA")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("A", any())
                    .where("C", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("B", Predicates.blocks(SoGCasings.QUANTUM_CASING.get()))
                    .where("F", Predicates.blocks(SoGCasings.DRACONIC_ASSEMBLY_CONTROL_CASING.get()))
                    .where("G", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("H", Predicates.blocks(SoGCasings.DRACONIC_ASSEMBLY_LINE_CASING.get()))
                    .where("I", Predicates.blocks(SoGCasings.DRACONIUM_MACHINE_CASING.get()))
                    .where("J", Predicates.blocks(SoGCasings.FUSION_COIL_BLOCK_MK_II.get()))
                    .where("D", Predicates.blocks(SoGCasings.DRACONIC_ASSEMBLY_LINE_GRATING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(
                                    PartAbility.INPUT_ENERGY)
                                    .setMaxGlobalLimited(1)))
                    .where("L", Predicates.blocks(SoGCasings.DRACONIC_ASSEMBLY_LINE_GRATING.get())
                            .or(Predicates.blocks(
                                    PartAbility.PARALLEL_HATCH
                                            .getBlocks(GTValues.IV, GTValues.LuV, GTValues.ZPM)
                                            .toArray(Block[]::new))))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/draconic_assembly_line_grating"),
                    GTCEu.id("gtceu:block/multiblock/assembly_line"))
            .register();

    public static void init() {}
}
