package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SingularityReactor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SINGULARITY_REACTOR = REGISTRATE
            .multiblock("singularity_reactor", WorkableElectricMultiblockMachine::new)
            .langValue("Singularity Reactor")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.SINGULARITY_REACTOR_RECIPES)
            .generator(true)
            .noRecipeModifier()
            .regressWhenWaiting(false)
            .appearanceBlock(SoGCasings.QUANTUM_FIELD_STABILIZATION_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("####CCC####", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "###########", "###########", "####CCC####")
                    .aisle("##CCCCCCC##", "####B#B####", "####B#B####", "###########", "###########", "###########",
                            "###########", "###########", "####B#B####", "####B#B####", "##CCCCCCC##")
                    .aisle("#CCCCCCCCC#", "##B#####B##", "##B#####B##", "##B#####B##", "##B#####B##", "##B#BBB#B##",
                            "##B#####B##", "##B#####B##", "##B#####B##", "##B#####B##", "#CCCCCCCCC#")
                    .aisle("#CCCCCCCCC#", "####BBB####", "####AAA####", "####AAA####", "####AAA####", "###BAAAB###",
                            "####AAA####", "####AAA####", "####AAA####", "####BBB####", "#CCCCCCCCC#")
                    .aisle("CCCCCCCCCCC", "#B#B###B#B#", "#B#A###A#B#", "###A###A###", "###A###A###", "##BA###AB##",
                            "###A###A###", "###A###A###", "#B#A###A#B#", "#B#B###B#B#", "CCCCCCCCCCC")
                    .aisle("CCCCCCCCCCC", "###B###B###", "###A###A###", "###A###A###", "###A###A###", "##BA###AB##",
                            "###A###A###", "###A###A###", "###A###A###", "###B###B###", "CCCCCYCCCCC")
                    .aisle("CCCCCCCCCCC", "#B#B###B#B#", "#B#A###A#B#", "###A###A###", "###A###A###", "##BA###AB##",
                            "###A###A###", "###A###A###", "#B#A###A#B#", "#B#B###B#B#", "CCCCCCCCCCC")
                    .aisle("#CCCCCCCCC#", "####BBB####", "####AAA####", "####AAA####", "####AAA####", "###BAAAB###",
                            "####AAA####", "####AAA####", "####AAA####", "####BBB####", "#CCCCCCCCC#")
                    .aisle("#CCCCCCCCC#", "##B#####B##", "##B#####B##", "##B#####B##", "##B#####B##", "##B#BBB#B##",
                            "##B#####B##", "##B#####B##", "##B#####B##", "##B#####B##", "#CCCCCCCCC#")
                    .aisle("##CCCCCCC##", "####B#B####", "####B#B####", "###########", "###########", "###########",
                            "###########", "###########", "####B#B####", "####B#B####", "##CCCCCCC##")
                    .aisle("####CKC####", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "###########", "###########", "####CCC####")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where('#', Predicates.any())
                    .where('A', Predicates.blocks(SoGCasings.ULTRA_DENSE_COLLIDER_CASING.get()))
                    .where('B', Predicates.blocks(SoGCasings.HIGH_ENERGY_COLLIDER_CASING.get()))
                    .where("C", Predicates.blocks(SoGCasings.QUANTUM_FIELD_STABILIZATION_CASING.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.OUTPUT_ENERGY))
                            .or(Predicates.abilities(PartAbility.SUBSTATION_OUTPUT_ENERGY))
                            .or(Predicates.abilities(PartAbility.OUTPUT_LASER)))
                    .where('Y', Predicates.abilities(PartAbility.OUTPUT_ENERGY)
                            .or(Predicates.abilities(PartAbility.SUBSTATION_OUTPUT_ENERGY))
                            .or(Predicates.abilities(PartAbility.OUTPUT_LASER)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/quantum_field_stabilization_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
