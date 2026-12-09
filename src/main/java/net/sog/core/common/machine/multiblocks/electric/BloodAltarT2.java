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

import net.minecraft.world.item.DyeColor;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class BloodAltarT2 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition BLOOD_ALTAR_T2 = REGISTRATE
            .multiblock("blood_altar_t2", WorkableElectricMultiblockMachine::new)
            .langValue("Blood Altar T2")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.BLOOD_ALTAR_T2_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_LuV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BCCCB", "AAAAA", "W#A#W", "WW#WW")
                    .aisle("CAAAC", "A###A", "#####", "W###W")
                    .aisle("CAAAC", "A###A", "A#Z#A", "#####")
                    .aisle("CAAAC", "A###A", "#####", "W###W")
                    .aisle("BCCCB", "AOKNA", "W#A#W", "WW#WW")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.lampsByColor(DyeColor.RED))
                    .where("C", Predicates.blocks(GTBlocks.COIL_HSSG.get()))
                    .where("Z", Predicates.blocks(GTBlocks.MACHINE_CASING_LuV.get()))
                    .where("O", Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .where("N", Predicates.abilities(
                            PartAbility.MAINTENANCE))
                    .where("W", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.HSSS)))
                    .where("A", Predicates.blocks(GTBlocks.CASING_PALLADIUM_SUBSTATION.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/luv/side"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
