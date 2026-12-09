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
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class StarExtractor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition STAR_EXTRACTOR = REGISTRATE
            .multiblock("star_extractor", WorkableElectricMultiblockMachine::new)
            .langValue("Star Extractor")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.STAR_EXTRACTOR_RECIPES)
            .appearanceBlock(GTBlocks.MACHINE_CASING_IV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCCCC", "CBBBBBC", "CBBBBBC", "CBBBBBC", "CBBBBBC", "CBBBBBC", "CCCCCCC")
                    .aisle("CCCCCCC", "BAAAAAB", "B#####B", "B#####B", "C#####C", "BAAAAAB", "CCCCCCC")
                    .aisle("CCCCCCC", "BAWWWAB", "B#FFF#B", "B#FFF#B", "C#FFF#C", "BAWWWAB", "CCCCCCC")
                    .aisle("CCCCCCC", "BAWWWAB", "B#FFF#B", "B#F#F#B", "C#FFF#C", "BAWWWAB", "CCCCCCC")
                    .aisle("CCCCCCC", "BAWWWAB", "B#FFF#B", "B#FFF#B", "C#FFF#C", "BAWWWAB", "CCCCCCC")
                    .aisle("CCCCCCC", "BAAAAAB", "B#####B", "B#####B", "C#####C", "BAAAAAB", "CCCCCCC")
                    .aisle("CCCCCCC", "CBOKNBC", "CBBBBBC", "CBBBBBC", "CBBBBBC", "CBBBBBC", "CCCCCCC")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.air())
                    .where("B", Predicates.blocks(GTBlocks.CASING_LAMINATED_GLASS.get()))
                    .where("A", Predicates.blocks(GTBlocks.FIREBOX_TUNGSTENSTEEL.get()))
                    .where("N", Predicates.abilities(PartAbility.MAINTENANCE))
                    .where("W", Predicates.blocks(GTBlocks.COIL_RTMALLOY.get()))
                    .where("F", Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_TURBINE.get()))
                    .where("C", Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_ROBUST.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .where("O", Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/iv/side"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
