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

public class BloodAltarT4 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition BLOOD_ALTAR_T4 = REGISTRATE
            .multiblock("blood_altar_t4", WorkableElectricMultiblockMachine::new)
            .langValue("Blood Altar T4")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.BLOOD_ALTAR_T4_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_LuV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("GAAAAAG", "GLBLBLG", "G#####G", "GWW#WWG", "B#####B", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .aisle("PAAAAAP", "L#G#G#L", "##G#G##", "W#####W", "#######", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .aisle("PAABAAP", "BG###GB", "#G###G#", "WG###GW", "##G#G##", "###G###", "###G###", "#######",
                            "#######", "#######", "#######")
                    .aisle("PABABAP", "L##Z##L", "#######", "#######", "#######", "##G#G##", "##G#G##", "###G###",
                            "###G###", "###G###", "###H###")
                    .aisle("PAABAAP", "BG###GB", "#G###G#", "WG###GW", "##G#G##", "###G###", "###G###", "#######",
                            "#######", "#######", "#######")
                    .aisle("PAAAAAP", "L#G#G#L", "##G#G##", "W#####W", "#######", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .aisle("GAAAAAG", "GLOKNLG", "G#####G", "GWW#WWG", "B#####B", "#######", "#######", "#######",
                            "#######", "#######", "#######")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("B", Predicates.lampsByColor(DyeColor.RED))
                    .where("H", Predicates.lampsByColor(DyeColor.CYAN))
                    .where("L", blocks("bloodmagic:largebloodstonebrick"))
                    .where("P", blocks("bloodmagic:stonetilepath"))
                    .where("Z", blocks("bloodmagic:altar"))
                    .where("G", blocks("bloodmagic:dungeon_metal"))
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
