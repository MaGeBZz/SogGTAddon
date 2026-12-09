package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.machine.multiblock.electric.FusionReactorMachine;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class FusionReactorMK4 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition UEV_FUSION_REACTOR = REGISTRATE
            .multiblock("fusion_reactor_mk4", holder -> new FusionReactorMachine(holder, GTValues.UEV))
            .langValue("Fusion Reactor Computer MK IV")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    GTRecipeTypes.FUSION_RECIPES)
            .noRecipeModifier()
            .appearanceBlock(SoGCasings.FUSION_MACHINE_CASING_MK_IV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###############", "######CBC######", "###############")
                    .aisle("######CCC######", "####BB###BB####", "######CCC######")
                    .aisle("####CC###CC####", "###E##CBC##E###", "####CC###CC####")
                    .aisle("###C#######C###", "##EAEBCACBEAE##", "###C#######C###")
                    .aisle("##C#########C##", "#B#E##C#C##E#B#", "##C#########C##")
                    .aisle("##C###CCC###C##", "#B#B##BBB##B#B#", "##C###CCC###C##")
                    .aisle("#C###C##CC###C#", "C#CCCB###BCCC#C", "#C###CC##C###C#")
                    .aisle("#C###C#C#C###C#", "B#BA#B#B#B#AB#B", "#C###C#C#C###C#")
                    .aisle("#C###CC##C###C#", "C#CCCB###BCCC#C", "#C###C##CC###C#")
                    .aisle("##C###CCC###C##", "#B#B##BBB##B#B#", "##C###CCC###C##")
                    .aisle("##C#########C##", "#B#E##C#C##E#B#", "##C#########C##")
                    .aisle("###C#######C###", "##EAEBCACBEAE##", "###C#######C###")
                    .aisle("####CC###CC####", "###E##CBC##E###", "####CC###CC####")
                    .aisle("######CCC######", "####BB###BB####", "######CCC######")
                    .aisle("###############", "######CKC######", "###############")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("E", Predicates.blocks(GTMachines.ENERGY_INPUT_HATCH[GTValues.UEV].getBlock())
                            .setPreviewCount(16))
                    .where("B", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get())
                            .or(Predicates.blocks(SoGCasings.FUSION_MACHINE_CASING_MK_IV.get())))
                    .where("A", Predicates.blocks(SoGCasings.FUSION_COIL_BLOCK_MK_II.get()))
                    .where("C", Predicates.blocks(SoGCasings.FUSION_MACHINE_CASING_MK_IV.get())
                            .setMinGlobalLimited(115)
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS)
                                    .setMinGlobalLimited(2))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS)
                                    .setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(PartAbility.COMPUTATION_DATA_RECEPTION)
                                    .setExactLimit(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/fusion_casing_mk4"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
