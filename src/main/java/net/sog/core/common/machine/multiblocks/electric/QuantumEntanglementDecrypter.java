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
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class QuantumEntanglementDecrypter {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition QUANTUM_ENTANGLEMENT_DECRYPTER = REGISTRATE
            .multiblock("quantum_entanglement_decrypter", WorkableElectricMultiblockMachine::new)
            .langValue("Quantum Entanglement Decrypter")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.QUANTUM_ENTANGLEMENT_DECRYPTER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCC", "D###D", "D###D", "D###D", "D###D", "D###D", "CCCCC")
                    .aisle("CCCCC", "#ABA#", "#ABA#", "#ABA#", "#ABA#", "#ABA#", "CCCCC")
                    .aisle("CCCCC", "#BFB#", "#BFB#", "#BFB#", "#BFB#", "#BFB#", "CCCCC")
                    .aisle("CCCCC", "#ABA#", "#ABA#", "#ABA#", "#ABA#", "#ABA#", "CCCCC")
                    .aisle("CCKCC", "D###D", "D###D", "D###D", "D###D", "D###D", "CCCCC")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("D",
                            Predicates
                                    .blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, SoGMaterials.AwakenedDraconium)))
                    .where("F", blocks("advanced_ae:quantum_alloy_block"))
                    .where("A", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("C", Predicates.blocks(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/highly_reinforced_radioactive_casing"),
                    GTCEu.id("gtceu:block/multiblock/hpca"))
            .register();

    public static void init() {}
}
