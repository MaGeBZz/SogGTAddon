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

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeBacterialVat {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition LARGE_BACTERIAL_VAT = REGISTRATE
            .multiblock("large_bacterial_vat", WorkableElectricMultiblockMachine::new)
            .langValue("Large Bacterial Vat")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.LARGE_BACTERIAL_VAT_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.PLASTCRETE)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAAAA", "CCCCCCC", "CCCCCCC", "CCCCCCC", "AAAAAAA")
                    .aisle("ATTTTTA", "C#####C", "C#####C", "C#####C", "ATTTTTA")
                    .aisle("ATTTTTA", "T#####T", "T#####T", "T#####T", "ATTTTTA")
                    .aisle("ATTTTTA", "C#####C", "C#####C", "C#####C", "ATTTTTA")
                    .aisle("AAAKAAA", "CCCCCCC", "CCCCCCC", "CCCCCCC", "AAAAAAA")
                    .where('K', controller(Predicates.blocks(definition.getBlock())))
                    .where('#', air())
                    .where('T', Predicates.blocks(GTBlocks.FILTER_CASING_STERILE.get()))
                    .where('C', Predicates.blocks(GTBlocks.CLEANROOM_GLASS.get()))
                    .where('A', Predicates.blocks(GTBlocks.PLASTCRETE.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/cleanroom/plascrete"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
