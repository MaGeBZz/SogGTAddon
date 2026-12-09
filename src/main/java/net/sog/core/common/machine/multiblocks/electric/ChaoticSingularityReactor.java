package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.block.SoGCasings.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ChaoticSingularityReactor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CHAOTIC_SINGULARITY_REACTOR = REGISTRATE
            .multiblock("chaotic_singularity_reactor", WorkableElectricMultiblockMachine::new)
            .langValue("Chaotic Singularity Reactor")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.CHAOTIC_SINGULARITY_REACTOR_RECIPES)
            .recipeModifiers()
            .appearanceBlock(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING)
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
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("A", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.block, SoGMaterials.Chaos)))
                    .where("B", Predicates.blocks(STELLAR_POWERED_CASING.get()))
                    .where("C", Predicates.blocks(HIGHLY_REINFORCED_RADIOACTIVE_CASING.get())
                            .or(abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.IMPORT_ITEMS)))
                    .where("Y", abilities(
                            PartAbility.OUTPUT_ENERGY,
                            PartAbility.SUBSTATION_OUTPUT_ENERGY,
                            PartAbility.OUTPUT_LASER))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/highly_reinforced_radioactive_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
