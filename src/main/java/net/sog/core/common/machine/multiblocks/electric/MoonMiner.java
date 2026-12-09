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
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class MoonMiner {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition MOONMINER = REGISTRATE
            .multiblock("moon_miner", WorkableElectricMultiblockMachine::new)
            .langValue("Moon Miner")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(SoGRecipeTypes.MOON_MINER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_HV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("#CCC#", "#BBB#", "#CCC#", "##C##", "##C##", "#####", "#####", "#####", "#####", "#####",
                            "#####")
                    .aisle("CAAAC", "B###B", "C###C", "#A#A#", "#A#A#", "#AAA#", "##A##", "##A##", "#####", "#####",
                            "#####")
                    .aisle("CAAAC", "B###B", "C###C", "C###C", "C###C", "#A#A#", "#A#A#", "#A#A#", "##C##", "##B##",
                            "##C##")
                    .aisle("CAAAC", "B###B", "C###C", "#A#A#", "#A#A#", "#AAA#", "##A##", "##A##", "#####", "#####",
                            "#####")
                    .aisle("#CCC#", "#OKN#", "#CCC#", "##C##", "##C##", "#####", "#####", "#####", "#####", "#####",
                            "#####")
                    .where("K", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("B", Predicates.blocks(GTBlocks.COIL_KANTHAL.get()))
                    .where("A",
                            Predicates.blocks(ChemicalHelper.getBlock(TagPrefix.frameGt, GTMaterials.StainlessSteel)))
                    .where("O", Predicates.abilities(PartAbility.MUFFLER).setExactLimit(1))
                    .where("N", Predicates.abilities(PartAbility.MAINTENANCE))
                    .where("C", Predicates.blocks(GTBlocks.CASING_STAINLESS_CLEAN.get())
                            .setMinGlobalLimited(29)
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/hv/side"),
                    GTCEu.id("gtceu:block/multiblock/implosion_compressor"))
            .register();

    public static void init() {}
}
