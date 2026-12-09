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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class DimensionalMiner {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition DIMENSIONAL_MINER = REGISTRATE
            .multiblock("dimensional_miner", WorkableElectricMultiblockMachine::new)
            .langValue("Dimensional Miner")
            .rotationState(RotationState.ALL)
            .recipeTypes(SoGRecipeTypes.DIMENSIONAL_MINER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCC", "#E#", "#E#", "#E#", "###", "###", "###")
                    .aisle("CCC", "ECE", "ECE", "ECE", "#E#", "#E#", "#E#")
                    .aisle("CKC", "#E#", "#E#", "#E#", "###", "###", "###")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, SoGMaterials.Eternity)))
                    .where("C", Predicates.blocks(SoGCasings.ETERNITY_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/eternity_casing"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
