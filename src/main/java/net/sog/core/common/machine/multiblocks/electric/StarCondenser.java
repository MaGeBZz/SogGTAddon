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
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.minecraft.world.item.DyeColor;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class StarCondenser {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition STAR_CONDENSER = REGISTRATE
            .multiblock("star_condenser", WorkableElectricMultiblockMachine::new)
            .langValue("Star Condenser")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.STAR_CONDENSER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_UV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCC", "#A#", "#A#", "#A#", "###", "###", "###")
                    .aisle("CCC", "ABA", "ABA", "ABA", "#A#", "#A#", "#A#")
                    .aisle("CKC", "#A#", "#A#", "#A#", "###", "###", "###")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.lampsByColor(DyeColor.PURPLE))
                    .where("A", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, SoGMaterials.AtomicAlloy)))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_ATOMIC.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
