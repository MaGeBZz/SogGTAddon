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
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.minecraft.world.item.DyeColor;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.controller;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class XLRadiationChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition XL_RADIATION_CHAMBER = REGISTRATE
            .multiblock("xl_radiation_chamber", WorkableElectricMultiblockMachine::new)
            .langValue("XL Radiation Chamber")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.RADIATION_CHAMBER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GCYMBlocks.CASING_ATOMIC)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBAAABBB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BBBAAABBB")
                    .aisle("BBBBBBBBB", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBBBBBBBB")
                    .aisle("ABBBBBBBA", "AAABBBAAA", "AAAECEAAA", "AAAECEAAA", "AAAECEAAA", "AAABBBAAA", "ABBBBBBBA")
                    .aisle("ABBBBBBBA", "AAABBBAAA", "AAACGCAAA", "AAACGCAAA", "AAACGCAAA", "AAABBBAAA", "ABBBBBBBA")
                    .aisle("ABBBBBBBA", "AAABKBAAA", "AAAECEAAA", "AAAECEAAA", "AAAECEAAA", "AAABBBAAA", "ABBBBBBBA")
                    .aisle("BBBBBBBBB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBAAAAABB", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "CDBAAABDC", "BBBBBBBBB")
                    .aisle("BBBAAABBB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BCBAAABCB", "BBBAAABBB")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("A", Predicates.any())
                    .where("C", Predicates.blocks(SoGTransparentBlocks.ATOMIC_ALLOY_PLATED_GLASS.get()))
                    .where("G", Predicates.lampsByColor(DyeColor.MAGENTA))
                    .where("D", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.block,
                            GTMaterials.Plutonium241)))
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.AtomicAlloy)))
                    .where("B", Predicates.blocks(GCYMBlocks.CASING_ATOMIC.get())
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setExactLimit(1))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
