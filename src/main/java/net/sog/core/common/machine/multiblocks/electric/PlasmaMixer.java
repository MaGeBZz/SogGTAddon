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
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class PlasmaMixer {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition PLASMA_MIXER = REGISTRATE
            .multiblock("plasma_mixer", WorkableElectricMultiblockMachine::new)
            .langValue("Plasma Mixer")
            .rotationState(RotationState.ALL)
            .recipeTypes(
                    SoGRecipeTypes.PLASMA_MIXER_RECIPES)
            .noRecipeModifier()
            .appearanceBlock(SoGCasings.SEMI_STABLE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####",
                            "#CCC#", "#PPP#", "#CCC#")
                    .aisle("#CCC#", "#CCC#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#CCC#",
                            "COOOC", "PAAAP", "CCCCC")
                    .aisle("#CCC#", "CCCCC", "PCECP", "PCECP", "PCECP", "PCECP", "PCECP", "PCECP", "PCECP", "CCCCC",
                            "COOOC", "PAJAP", "CCHCC")
                    .aisle("#CCC#", "#CCC#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#C#C#", "#CCC#",
                            "COOOC", "PAAAP", "CCCCC")
                    .aisle("#CKC#", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####",
                            "#CCC#", "#PPP#", "#CCC#")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("P", Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, GTMaterials.Neutronium)))
                    .where("H", Predicates.blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where("A", blocks("antiblocksrechiseled:bright_white"))
                    .where("E", Predicates.blocks(GCYMBlocks.ELECTROLYTIC_CELL.get()))
                    .where("J", blocks("minecraft:beacon"))
                    .where("O", blocks("minecraft:iron_block"))
                    .where("C", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/semi_stable_casing"),
                    GTCEu.id("gtceu:block/machines/replicator"))
            .register();

    public static void init() {}
}
