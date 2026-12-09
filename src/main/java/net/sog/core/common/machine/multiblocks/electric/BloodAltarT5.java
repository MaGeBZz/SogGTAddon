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

public class BloodAltarT5 {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition BLOOD_ALTAR_T5 = REGISTRATE
            .multiblock("blood_altar_t5", WorkableElectricMultiblockMachine::new)
            .langValue("Blood Altar T5")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.BLOOD_ALTAR_T5_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GTBlocks.MACHINE_CASING_LuV)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("GPPPPPPPG", "GLAAAAALG", "GBAWWWABG", "G#AWWWA#G", "H#AWWWA#H", "##AAAAA##", "#########",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .aisle("PBPLLLPBP", "LG#####GL", "BG#####GB", "#G#####G#", "##G###G##", "##G###G##", "###GGG###",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .aisle("PPLLLLLPP", "A###T###A", "A#######A", "A#######A", "AG#####GA", "AG#####GA", "##G###G##",
                            "##G#G#G##", "##H#G#H##", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .aisle("PLLLLLLLP", "A#######A", "W#######W", "W#######W", "W#######W", "A#######A", "#G#####G#",
                            "#########", "#########", "####G####", "####B####", "####G####", "#########", "#########",
                            "#########", "#########")
                    .aisle("PLLLLLLLP", "A#T#Z#T#A", "W#######W", "W#######W", "W###H###W", "A###G###A", "#G##G##G#",
                            "##G#G#G##", "##G#G#G##", "###G#G###", "###B#B###", "###G#G###", "####G####", "####G####",
                            "####G####", "####H####")
                    .aisle("PLLLLLLLP", "A#######A", "W#######W", "W#######W", "W#######W", "A#######A", "#G#####G#",
                            "#########", "#########", "####G####", "####B####", "####G####", "#########", "#########",
                            "#########", "#########")
                    .aisle("PPLLLLLPP", "A###T###A", "A#######A", "A#######A", "AG#####GA", "AG#####GA", "##G###G##",
                            "##G#G#G##", "##H#G#H##", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .aisle("PBPLLLPBP", "LG#####GL", "BG#####GB", "#G#####G#", "##G###G##", "#G#####G#", "###GGG###",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .aisle("GPPOKNPPG", "GL#####LG", "GB#####BG", "G#######G", "H#######H", "#G#####G#", "#########",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########")
                    .where("K", Predicates.controller(Predicates.blocks(definition.get())))
                    .where("#", Predicates.any())
                    .where("H", Predicates.lampsByColor(DyeColor.CYAN))
                    .where("B", Predicates.lampsByColor(DyeColor.RED))
                    .where("W", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.HSSS)))
                    .where("P", blocks("bloodmagic:stonetilepath"))
                    .where("Z", blocks("bloodmagic:altar"))
                    .where("G", blocks("bloodmagic:dungeon_metal"))
                    .where("T", blocks("bloodmagic:demoncrystallizer"))
                    .where("L", blocks("bloodmagic:largebloodstonebrick"))
                    .where("O", Predicates.abilities(PartAbility.MUFFLER).setExactLimit(1))
                    .where("N", Predicates.abilities(PartAbility.MAINTENANCE))
                    .where("A", Predicates.blocks(GTBlocks.CASING_PALLADIUM_SUBSTATION.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes())))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/voltage/luv/side"),
                    GTCEu.id("gtceu:block/multiblock/fusion_reactor"))
            .register();

    public static void init() {}
}
