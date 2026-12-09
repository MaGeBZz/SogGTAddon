package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperLaserEngraver {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_LASER_ENGRAVER = REGISTRATE
            .multiblock("hyper_laser_engraver", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Laser Engraver")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    GTRecipeTypes.LASER_ENGRAVER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBBBBB", "BCCCCCCCB", "BCCDDDCCB", "BCCDDDCCB", "BCCDDDCCB", "BCCCCCCCB", "BBBBBBBBB")
                    .aisle("BCCCCCCCB", "CEEAAAEEC", "CEAAAAAEC", "CEAAAAAEC", "CEAAAAAEC", "CEEAAAEEC", "BFFFBFFFB")
                    .aisle("BCCCCCCCB", "CEAAAAAEC", "CAAAAAAAC", "CAAAAAAAC", "CAAAAAAAC", "CEAAAAAEC", "BFGGBGGFB")
                    .aisle("BCCCCCCCB", "CAAAAAAAC", "HAAAAAAAH", "HAAAAAAAH", "HAAAAAAAH", "CAAIIIAAC", "BFGBBBGFB")
                    .aisle("BCCCCCCCB", "CAAAAAAAC", "HAAAAAAAH", "HAAAAAAAH", "HAAAAAAAH", "CAAIIIAAC", "BBBBBBBBB")
                    .aisle("BCCCCCCCB", "CAAAAAAAC", "HAAAAAAAH", "HAAAAAAAH", "HAAAAAAAH", "CAAIIIAAC", "BFGBBBGFB")
                    .aisle("BCCCCCCCB", "CEAAAAAEC", "CAAAAAAAC", "CAAAAAAAC", "CAAAAAAAC", "CEAAAAAEC", "BFGGBGGFB")
                    .aisle("BCCCCCCCB", "CEEAAAEEC", "CEAAAAAEC", "CEAAAAAEC", "CEAAAAAEC", "CEEAAAEEC", "BFFFBFFFB")
                    .aisle("BBBBBBBBB", "BCCCJCCCB", "BCCHHHCCB", "BCCHHHCCB", "BCCHHHCCB", "BCCCCCCCB", "BBBBBBBBB")
                    .where("J", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(SoGCasings.SEMI_STABLE_CASING.get()))
                    .where("D", Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where("E", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("F", Predicates.blocks(GTBlocks.FILTER_CASING_STERILE.get()))
                    .where("G", Predicates.blocks(SoGCasings.ETERNITY_CASING.get()))
                    .where("H", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("I", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_LASER_SAFE_ENGRAVING.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.PARALLEL_HATCH,
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/eternity_casing"),
                    GTCEu.id("gtceu:block/machines/laser_engraver"))
            .register();

    public static void init() {}
}
