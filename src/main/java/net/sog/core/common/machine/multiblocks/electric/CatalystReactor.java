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
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.block.SoGCasings.KEVLAR_AIR_INTAKE_HATCH;
import static net.sog.core.common.data.block.SoGCasings.KEVLAR_CASING;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class CatalystReactor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition CATALYST_REACTOR = REGISTRATE
            .multiblock("catalyst_reactor", WorkableElectricMultiblockMachine::new)
            .langValue("Catalyst Reactor")
            .rotationState(RotationState.ALL)
            .recipeTypes(SoGRecipeTypes.CATALYST_REACTOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.KEVLAR_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("CCCCCCCCC", "CBBBBBBBC", "CBBBBBBBC", "CBBBBBBBC", "CCCCCCCCC")
                    .aisle("CCCCCCCCC", "A#######A", "A#######A", "A#######A", "CCCCCCCCC")
                    .aisle("CCCCCCCCC", "A#######A", "AOOOOOOOA", "A#######A", "CCCCCCCCC")
                    .aisle("CCCCCCCCC", "A#######A", "A#######A", "A#######A", "CCCCCCCCC")
                    .aisle("CCCCKCCCC", "CBBBBBBBC", "CBBBBBBBC", "CBBBBBBBC", "CCCCCCCCC")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("O", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, SoGMaterials.Infinity)))
                    .where("B", Predicates.blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where("A", Predicates.blocks(KEVLAR_AIR_INTAKE_HATCH.get()))
                    .where("C", Predicates.blocks(KEVLAR_CASING.get())
                            .setMinGlobalLimited(29)
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/kevlar_casing"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
