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

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class BioLab {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition BIO_LAB = REGISTRATE
            .multiblock("bio_lab", WorkableElectricMultiblockMachine::new)
            .langValue("Bio Lab")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.BIO_LAB_RECIPES,
                    SoGRecipeTypes.LARGE_BACTERIAL_VAT_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAA", "ATTTA", "ATTTA", "ATTTA", "AAAAA")
                    .aisle("AFBFA", "C###C", "C###C", "C###C", "ATTTA")
                    .aisle("ABBBA", "L#F#L", "L#F#L", "L#F#L", "ATTTA")
                    .aisle("AFBFA", "C###C", "C###C", "C###C", "ATTTA")
                    .aisle("AAKAA", "CCCCC", "CCCCC", "CCCCC", "AAAAA")
                    .where('K', controller(Predicates.blocks(definition.getBlock())))
                    .where('#', air())
                    .where('B', Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where('F', Predicates.blocks(HERMETIC_CASING_UHV.get()))
                    .where('L', Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where('T', Predicates.blocks(FILTER_CASING_STERILE.get()))
                    .where('C', Predicates.blocks(CLEANROOM_GLASS.get()))
                    .where('A', Predicates.blocks(PLASTCRETE.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/cleanroom/plascrete"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
