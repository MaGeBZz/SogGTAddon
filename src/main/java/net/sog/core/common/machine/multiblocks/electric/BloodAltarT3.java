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

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class BloodAltarT3 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition BLOOD_ALTAR_T3 = REGISTRATE
            .multiblock("blood_altar_t3", WorkableElectricMultiblockMachine::new)
            .langValue("Blood Altar T3")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.BLOOD_ALTAR_T3_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_LuV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("LAAAAAL", "LAAAAAL", "LPP#PPL", "B#####B", "WWW#WWW")
                    .aisle("AWWWWWA", "A#####A", "P#####P", "#######", "W#####W")
                    .aisle("AWWWWWA", "A#####A", "P#####P", "#######", "W#####W")
                    .aisle("AWWWWWA", "A##Z##A", "#######", "#######", "#######")
                    .aisle("AWWWWWA", "A#####A", "P#####P", "#######", "W#####W")
                    .aisle("AWWWWWA", "A#####A", "P#####P", "#######", "W#####W")
                    .aisle("LAAAAAL", "LAOKNAL", "LPP#PPL", "B#####B", "WWW#WWW")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.lampsByColor(DyeColor.RED))
                    .where("L", blocks("bloodmagic:largebloodstonebrick"))
                    .where("P", blocks("bloodmagic:stonetilepath"))
                    .where("Z", blocks("bloodmagic:altar"))
                    .where("W", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.HSSS)))
                    .where("O", Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .where("N", Predicates.abilities(
                            PartAbility.MAINTENANCE))
                    .where("A", Predicates.blocks(GTBlocks.CASING_PALLADIUM_SUBSTATION.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/luv/side"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
