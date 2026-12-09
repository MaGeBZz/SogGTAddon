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
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SuperconductiveStasisField {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SUPERCONDUCTIVE_STASIS_FIELD = REGISTRATE
            .multiblock("superconductive_stasis_field", WorkableElectricMultiblockMachine::new)
            .langValue("Superconductive Stasis Field")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.STASIS_FIELD_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.SUPERCONDUCTIVE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("####CCC####", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "####CCC####")
                    .aisle("##CCCCCCC##", "####EEE####", "####EEE####", "####EEE####", "###########", "###########",
                            "###########", "###########", "###########", "###########", "###########", "####EEE####",
                            "####EEE####", "####EEE####", "##CCCCCCC##")
                    .aisle("#CCCCCCCCC#", "##EEEEEEE##", "##EEEEEEE##", "##EEEEEEE##", "###EEEEE###", "####EEE####",
                            "####EEE####", "####CCC####", "####EEE####", "####EEE####", "###EEEEE###", "##EEEEEEE##",
                            "##EEEEEEE##", "##EEEEEEE##", "#CCCCCCCCC#")
                    .aisle("#CCCCCCCCC#", "##E#####E##", "##E#####E##", "##E#####E##", "##E#####E##", "###E###E###",
                            "###E###E###", "###CCCCC###", "###E###E###", "###E###E###", "##E#####E##", "##E#####E##",
                            "##E#####E##", "##E#####E##", "#CCCCCCCCC#")
                    .aisle("CCCCCCCCCCC", "#EE##A##EE#", "#EE##A##EE#", "#EE##A##EE#", "##E#####E##", "##E#####E##",
                            "##E#####E##", "##CCC#CCC##", "##E#####E##", "##E#####E##", "##E#####E##", "#EE##A##EE#",
                            "#EE##A##EE#", "#EE##A##EE#", "CCCCCCCCCCC")
                    .aisle("CCCCCCCCCCC", "#EE#AAA#EE#", "#EE#AAA#EE#", "#EE#AAA#EE#", "##E##A##E##", "##E##A##E##",
                            "##E##A##E##", "##CC#A#CC##", "##E##A##E##", "##E##A##E##", "##E##A##E##", "#EE#AAA#EE#",
                            "#EE#AAA#EE#", "#EE#AAA#EE#", "CCCCCCCCCCC")
                    .aisle("CCCCCCCCCCC", "#EE##A##EE#", "#EE##A##EE#", "#EE##A##EE#", "##E#####E##", "##E#####E##",
                            "##E#####E##", "##CCC#CCC##", "##E#####E##", "##E#####E##", "##E#####E##", "#EE##A##EE#",
                            "#EE##A##EE#", "#EE##A##EE#", "CCCCCCCCCCC")
                    .aisle("#CCCCCCCCC#", "##E#####E##", "##E#####E##", "##E#####E##", "##E#####E##", "###E###E###",
                            "###E###E###", "###CCCCC###", "###E###E###", "###E###E###", "##E#####E##", "##E#####E##",
                            "##E#####E##", "##E#####E##", "#CCCCCCCCC#")
                    .aisle("#CCCCCCCCC#", "##EEEEEEE##", "##EEEEEEE##", "##EEEEEEE##", "###EEEEE###", "####EEE####",
                            "####EEE####", "####CCC####", "####EEE####", "####EEE####", "###EEEEE###", "##EEEEEEE##",
                            "##EEEEEEE##", "##EEEEEEE##", "#CCCCCCCCC#")
                    .aisle("##CCCCCCC##", "####EEE####", "####EEE####", "####EEE####", "###########", "###########",
                            "###########", "###########", "###########", "###########", "###########", "####EEE####",
                            "####EEE####", "####EEE####", "##CCCCCCC##")
                    .aisle("####CKC####", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "###########", "###########", "###########", "###########",
                            "###########", "###########", "####CCC####")
                    .where('K', Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where('#', Predicates.any())
                    .where('A', blocks("antiblocksrechiseled:bright_white"))
                    .where('E', Predicates.blocks(SoGTransparentBlocks.CONDUCTIVE_GLASS.get()))
                    .where('C', Predicates.blocks(SoGCasings.SUPERCONDUCTIVE_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/superconductive_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
