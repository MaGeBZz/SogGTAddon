package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.machines.GTAEMachines;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class UniversalProcessorPrinter {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition UNIVERSAL_PROCESSOR_PRINTER = REGISTRATE
            .multiblock("universal_processor_printer", WorkableElectricMultiblockMachine::new)
            .langValue("Universal Processor Printer")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.UNIVERSAL_PROCESSOR_PRINTER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT_SUBTICK)
            .appearanceBlock(SoGCasings.NEUTRONIUM_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCCC", "GGGGGG", "FFFFFF", "######")
                    .aisle("OBBBBB", "AAAAAA", "HHHHHH", "CCCCCC")
                    .aisle("CCCCCC", "GGGGGG", "FFFFUK", "######")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("G", Predicates.blocks(GTBlocks.CLEANROOM_GLASS.get()))
                    .where("F", Predicates.blocks(GTBlocks.FILTER_CASING_STERILE.get()))
                    .where("A", Predicates.blocks(GTBlocks.CASING_ASSEMBLY_LINE.get()))
                    .where("O", Predicates.abilities(PartAbility.EXPORT_ITEMS))
                    .where("U", Predicates.blocks(GTMachines.ITEM_IMPORT_BUS[GTValues.ULV].getBlock()))
                    .where("B", Predicates.blocks(GTAEMachines.STOCKING_IMPORT_BUS_ME.get())
                            .or(Predicates.blocks(GTMachines.ITEM_IMPORT_BUS[GTValues.ULV].getBlock())))
                    .where("H", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Hypoxylon)))
                    .where("C", Predicates.blocks(SoGCasings.NEUTRONIUM_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/neutronium_casing"),
                    GTCEu.id("gtceu:block/multiblock/assembly_line"))
            .register();

    public static void init() {}
}
