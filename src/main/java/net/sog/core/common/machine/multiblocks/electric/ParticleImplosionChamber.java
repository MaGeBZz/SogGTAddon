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

import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ParticleImplosionChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition PARTICLE_IMPLOSION_CHAMBER = REGISTRATE
            .multiblock("particle_implosion_chamber", WorkableElectricMultiblockMachine::new)
            .langValue("Particle Implosion Chamber")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(GTRecipeTypes.IMPLOSION_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UHV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("AAAAA", "AAAAA", "AAAAA", "AAAAA", "AAAAA")
                    .aisle("AAAAA", "ABBBA", "ABBBA", "ABBBA", "AAAAA")
                    .aisle("AAAAA", "A###A", "A###A", "A###A", "AAAAA")
                    .aisle("AAOAA", "CCCCC", "CCCCC", "CCCCC", "AAAAA")
                    .where("O", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("B", Predicates.blocks(GTBlocks.FIREBOX_TITANIUM.get()))
                    .where("C", Predicates.blocks(SoGTransparentBlocks.ATOMIC_ALLOY_PLATED_GLASS.get()))
                    .where("A", Predicates.blocks(GCYMBlocks.CASING_ATOMIC.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/implosion_compressor"))
            .register();

    public static void init() {}
}
