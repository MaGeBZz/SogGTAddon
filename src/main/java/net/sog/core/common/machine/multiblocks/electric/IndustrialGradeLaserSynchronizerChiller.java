package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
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
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.minecraft.world.item.DyeColor;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.block.SoGTransparentBlocks;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class IndustrialGradeLaserSynchronizerChiller {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition INDUSTRIAL_GRADE_LASER_SYNCHRONIZER_CHILLER = REGISTRATE
            .multiblock("industrial_grade_laser_synchronizer_chiller", WorkableElectricMultiblockMachine::new)
            .langValue("Industrial Grade Laser Synchronizer Chiller")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.LASER_SYNCHRONIZER_CHILLER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ULTRA_REFLECTIVE_LASER_COOLING_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BBBBBAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "BBBBBAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABFBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG",
                            "AIFIBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG", "AIFIBDDDDDJAJAAAAABAAAAAJAJAAAAAGAEHEAG",
                            "AIFIBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG", "ABFBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAEHEAG",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEEE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "AILIBDDDDDBBBHBHBHBHBHBHBBBAAAAAAEKFKEA", "AZMMMMMMMMBBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "AILIBDDDDDBBBHBHBHBHBHBHBBBAAAAAAEKFKEA", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAAEKFKEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEKFKEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEEE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAAAGA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAAAGA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAEKKNOKE",
                            "AIIIBAAAAABBNNNNNNNNNNNNBBBAAAAAEKKNKKE", "AIIIBDDDDDBBDDDDDDDDDDDDBBBDDDDDEKKNKKE",
                            "AIIIBAAAAABBNNNNNNNNNNNNBBBAAAAAEKKNKKE", "ABIBBAAAAABBBHBHBHBHBHBHBBBAAAAAEKKNKKE",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAEKKNKKE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEKKNKKE",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEKPKKE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEPEEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEPEEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPPPAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAEONQNFH",
                            "AILIBDDDDDBBDDDDDDDDDDDDBBBDDDDDEONQNFH", "AZRRRRRRRRBBOOOOOOOOOOOOOOOOOOOOOONQNFH",
                            "AILIBDDDDDBBDDDDDDDDDDDDBBBDDDDDEONQNFH", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAEONQNFH",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAEONQNFH", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEONQNFH",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEPQPFE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEPQPEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPQPAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPQPAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEPQPEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPQPAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPPPAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAEKONOKE",
                            "AIIIBAAAAABBNNNNNNNNNNNNBBBAAAAAEKKNKKE", "AIIIBDDDDDBBDDDDDDDDDDDDBBBDDDDDEKKNKKE",
                            "AIIIBAAAAABBNNNNNNNNNNNNBBBAAAAAEKKNKKE", "ABIBBAAAAABBBHBHBHBHBHBHBBBAAAAAEKKNKKE",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAEKKNKKE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEKKNKKE",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEKPKEE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEPEEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEPEEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPPPAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "AILIBDDDDDBBBHBHBHBHBHBHBBBAAAAAAEKFKEA", "AZSSSSSSSSBBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "AILIBDDDDDBBBHBHBHBHBHBHBBBAAAAAAEKFKEA", "ABBBBAAAAABBBHBHBHBHBHBHBBBAAAAAAEKFKEA",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAAEKFKEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEKFKEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEEE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAAAGA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAAAGA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBAAAAABABAAAAABAAAAABABAAAAAEEEEEEE", "ABFBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG",
                            "AIFIBAAAAABABAAAABBBAAAABABAAAAAGAEHEAG", "AIFIBDDDDDBABAAABBTBBAAABABAAAAAGAEHEAG",
                            "AIFIBAAAAABABAAAABBBAAAABABAAAAAGAEHEAG", "ABFBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG",
                            "BBBBBAAAAABABAAAAABAAAAABABAAAAAGAEHEAG", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAEHEAG",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEEEEEEE", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .aisle("BBBBBAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "CBDBCAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "BBBBBAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                            "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA")
                    .where("T", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("A", Predicates.any())
                    .where("F", Predicates.air())
                    .where("C", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.StellarMatterPlasma)))
                    .where("D", Predicates.blocks(SoGTransparentBlocks.REINFORCED_FUSION_GLASS.get()))
                    .where("E", Predicates.blocks(SoGCasings.SUPERCRITICAL_NEUTRONIUM_CASING.get()))
                    .where("G", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Universium)))
                    .where("H", Predicates.blocks(SoGTransparentBlocks.CONDUCTIVE_GLASS.get()))
                    .where("I", Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where("K", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("L", Predicates.blocks(GTBlocks.BATTERY_ULTIMATE_UHV.get()))
                    .where("N", Predicates.blocks(SoGCasings.HIGHLY_SUPERCONDUCTING_COIL_BLOCK.get()))
                    .where("P", Predicates.blocks(SoGCasings.LARGE_PRECISION_CASING.get()))
                    .where("Q", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("O", Predicates.lampsByColor(DyeColor.WHITE))
                    .where("M", Predicates.lampsByColor(DyeColor.RED))
                    .where("R", Predicates.lampsByColor(DyeColor.LIME))
                    .where("S", Predicates.lampsByColor(DyeColor.BLUE))
                    .where("Z", Predicates.blocks(GTMachines.ITEM_IMPORT_BUS[GTValues.ULV].getBlock()))
                    .where("J", Predicates.abilities(PartAbility.INPUT_LASER).setExactLimit(4))
                    .where("B", Predicates.blocks(SoGCasings.ULTRA_REFLECTIVE_LASER_COOLING_CASING.get())
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(
                                    PartAbility.MAINTENANCE)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/ultra_reflective_laser_cooling_casing"),
                    GTCEu.id("gtceu:block/machines/forming_press"))
            .register();

    public static void init() {}
}
