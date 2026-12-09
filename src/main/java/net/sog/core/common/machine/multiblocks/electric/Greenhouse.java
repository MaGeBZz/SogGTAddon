package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.common.data.GCYMBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.*;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class Greenhouse {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition GREENHOUSE = REGISTRATE
            .multiblock("greenhouse", WorkableElectricMultiblockMachine::new)
            .langValue("Greenhouse")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.GREENHOUSE_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE,
                    GTRecipeModifiers.PARALLEL_HATCH)
            .appearanceBlock(CASING_STEEL_SOLID)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("##COC##", "##GAG##", "##GAG##", "##GAG##", "##GAG##", "##CCC##")
                    .aisle("#CFFFC#", "#C###C#", "#G###G#", "#G###G#", "#G###G#", "#CGGGC#")
                    .aisle("CFFFFFC", "G#####G", "G#####G", "G#####G", "G#####G", "CGGGGGC")
                    .aisle("CFFZFFC", "A#####A", "A#####A", "A#####A", "A#####A", "CGGGGGC")
                    .aisle("CFFFFFC", "G#####G", "G#####G", "G#####G", "G#####G", "CGGGGGC")
                    .aisle("#CFFFC#", "#G###G#", "#G###G#", "#G###G#", "#G###G#", "#CGGGC#")
                    .aisle("##ANA##", "##AKA##", "##GAG##", "##GAG##", "##GAG##", "##CCC##")
                    .where('K', Predicates.controller(Predicates.blocks(definition.get())))
                    .where('#', Predicates.any())
                    .where('G', Predicates.blocks(CASING_TEMPERED_GLASS.get()))
                    .where('C', Predicates.blocks(STEEL_HULL.get()))
                    .where('N', Predicates.abilities(PartAbility.MAINTENANCE))
                    .where('Z', Predicates.lampsByColor(DyeColor.YELLOW))
                    .where('F', Predicates.blocks(Blocks.MOSS_BLOCK)
                            .or(Predicates.blocks(Blocks.DIRT))
                            .or(Predicates.blocks(Blocks.GRASS_BLOCK)))
                    .where('O', Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .where('A', Predicates.blocks(GTBlocks.CASING_STEEL_SOLID.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/solid/machine_casing_solid_steel"),
                    GTCEu.id("gtceu:block/multiblock/implosion_compressor"))
            .register();

    public static void init() {}
}
