package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.common.data.GCYMBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.COIL_TRITANIUM;
import static net.sog.core.common.data.block.SoGCasings.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class AtomicMoonMiner {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition ATOMIC_MOON_MINER = REGISTRATE
            .multiblock("atomic_moon_miner", WorkableElectricMultiblockMachine::new)
            .langValue("§5Atomic Moon Miner")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.MOON_MINER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(CASING_ATOMIC)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#BBB#", "#CCC#", "##C##", "##C##", "#####", "#####", "#####", "#####", "#####",
                            "#####")
                    .aisle("CAAAC", "B###B", "C###C", "#A#A#", "#A#A#", "#AAA#", "##A##", "##A##", "#####", "#####",
                            "#####")
                    .aisle("CAAAC", "B###B", "C###C", "C###C", "C###C", "#A#A#", "#A#A#", "#A#A#", "##C##", "##B##",
                            "##C##")
                    .aisle("CAAAC", "B###B", "C###C", "#A#A#", "#A#A#", "#AAA#", "##A##", "##A##", "#####", "#####",
                            "#####")
                    .aisle("#CCC#", "#OKN#", "#CCC#", "##C##", "##C##", "#####", "#####", "#####", "#####", "#####",
                            "#####")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('#', Predicates.any())
                    .where('B', Predicates.blocks(COIL_TRITANIUM.get()))
                    .where('A', Predicates.blocks(NEUTRONIUM_CASING.get()))
                    .where('N', Predicates.abilities(PartAbility.MAINTENANCE))
                    .where('O', Predicates.abilities(PartAbility.MUFFLER))
                    .where('C', Predicates.blocks(CASING_ATOMIC.get())
                            .setMinGlobalLimited(29)
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/implosion_compressor"))
            .register();

    public static void init() {}
}
