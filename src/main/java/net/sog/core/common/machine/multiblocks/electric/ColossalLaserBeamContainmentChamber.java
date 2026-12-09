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

import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ColossalLaserBeamContainmentChamber {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition COLOSSAL_LASER_BEAM_CONTAINMENT_CHAMBER = REGISTRATE
            .multiblock("colossal_laser_beam_containment_chamber", WorkableElectricMultiblockMachine::new)
            .langValue("Colossal Laser Beam Containment Chamber")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.LASER_BEAM_CONTAINMENT_CHAMBER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ULTRA_REFLECTIVE_LASER_COOLING_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("ABBBAAAACCCCCCCCC", "ABDBAAAACCCCCCCCC", "ABDBAAAAEAAAAAAAE", "ABBBAAAAEAAAAAAAE",
                            "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE",
                            "AAAAAAAAEAAAAAAAE", "AAAAAAAACCCCCCCCC", "AAAAAAAACCCCCCCCC")
                    .aisle("BBBBBAAACCCCCCCCC", "BFGFBAAACHHHHHHHC", "BFFFBAAAACCCCCCCA", "BBFBBAAAACIJIJICA",
                            "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA",
                            "AAFAAAAAACCCCCCCA", "AAFFFFFFCCCCCCCCC", "AAAAAAAACCCCCCCCC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFGFJAAAACKCKCKCA", "BFGFBAAAAILIMINIA",
                            "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA",
                            "AFGFFFFFFCICICICA", "AFGGGGGGCCICICICC", "AAFFFFFFCCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFFFJAAAACKCKCKCA", "BBFBBAAAAILIMINIA",
                            "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA",
                            "AAFAAAAAACICICICA", "AAFFFFFFCCICICICC", "AAAAAAAACCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFFFJAAAACKCKCKCA", "BBBBBAAAAILIMINIA",
                            "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA",
                            "AAAAAAAAACICICICA", "AAAAAAAACCICICICC", "AAAAAAAACCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFFFJAAAACKCKCKCA", "BBBBBAAAAILIMINIA",
                            "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA", "AAAAAAAAAILIMINIA",
                            "AAAAAAAAACICICICA", "AAAAAAAACCICICICC", "AAAAAAAACCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFFFJAAAACKCKCKCA", "BBFBBAAAAILIMINIA",
                            "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA", "AAFAAAAAAILIMINIA",
                            "AAFAAAAAACICICICA", "AAFFFFFFCCICICICC", "AAAAAAAACCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "JFGFJAAACHHHHHHHC", "JFGFJAAAACKCKCKCA", "BFGFBAAAAILIMINIA",
                            "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA", "AFGFAAAAAILIMINIA",
                            "AFGFFFFFFCICICICA", "AFGGGGGGCCICICICC", "AAFFFFFFCCICICICC")
                    .aisle("BBBBBAAACCCCCCCCC", "BFFFBAAACHHHHHHHC", "BFFFBAAAACCCCCCCA", "BBFBBAAAACIJIJICA",
                            "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA", "AAFAAAAAACIJIJICA",
                            "AAFAAAAAACCCCCCCA", "AAFFFFFFCCCCCCCCC", "AAAAAAAACCCCCCCCC")
                    .aisle("ABBBAAAACCCCCCCCC", "ABJBAAAACCCCZCCCC", "ABJBAAAAEAAAAAAAE", "ABBBAAAAEAAAAAAAE",
                            "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE", "AAAAAAAAEAAAAAAAE",
                            "AAAAAAAAEAAAAAAAE", "AAAAAAAACCCCCCCCC", "AAAAAAAACCCCCCCCC")
                    .where("Z", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(GTBlocks.HIGH_POWER_CASING.get()))
                    .where("D", Predicates.abilities(PartAbility.INPUT_LASER).setExactLimit(2))
                    .where("E", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.StellarMatterPlasma)))
                    .where("F", Predicates.blocks(SoGCasings.ETERNITY_FUSION_MACHINE_CASING.get()))
                    .where("G", Predicates.blocks(SoGCasings.ETERNITY_FUSION_COIL_BLOCK.get()))
                    .where("H", Predicates.blocks(Blocks.NETHERITE_BLOCK))
                    .where("I", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("J", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("K", Predicates.blocks(Blocks.BEACON))
                    .where("L", blocks("connectedglass:borderless_glass_red"))
                    .where("M", blocks("connectedglass:borderless_glass_lime"))
                    .where("N", blocks("connectedglass:borderless_glass_blue"))
                    .where("C", Predicates.blocks(SoGCasings.ULTRA_REFLECTIVE_LASER_COOLING_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)
                                    .setMaxGlobalLimited(1))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/ultra_reflective_laser_cooling_casing"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
