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
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.block.SoGCasings.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class CryogenicCentrifuge {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CRYOGENIC_CENTRIFUGE = REGISTRATE
            .multiblock("cryogenic_centrifuge", WorkableElectricMultiblockMachine::new)
            .langValue("Cryogenic Centrifuge")
            .rotationState(RotationState.ALL)
            .recipeTypes(SoGRecipeTypes.CRYOGENIC_CENTRIFUGE_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(SoGCasings.CRYOGENIC_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "OCCCO", "OCCCO", "OCCCO", "#CCC#", "#####")
                    .aisle("CCCCC", "C###C", "C###C", "C###C", "CCCCC", "##O##")
                    .aisle("CCCCC", "C###C", "C###C", "C###C", "CCCCC", "#OOO#")
                    .aisle("CCCCC", "C###C", "C###C", "C###C", "CCCCC", "##O##")
                    .aisle("#CCC#", "OCCCO", "OCKCO", "OCCCO", "#CCC#", "#####")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("O", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, GTMaterials.Europium)))
                    .where("C", Predicates.blocks(CRYOGENIC_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/cryogenic_casing"),
                    GTCEu.id("gtceu:block/machines/centrifuge"))
            .register();

    public static void init() {}
}
