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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.minecraft.world.item.DyeColor;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.common.data.materials.SoGMaterials;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class HyperAssembler {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition HYPER_ASSEMBLER = REGISTRATE
            .multiblock("hyper_assembler", WorkableElectricMultiblockMachine::new)
            .langValue("Hyper Assembler")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.HYPER_CIRCUIT_ASSEMBLING_RECIPES,
                    GTRecipeTypes.ASSEMBLER_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_PERFECT_SUBTICK,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(SoGCasings.ETERNITY_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("##BBBBB##", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "##BBBBB##")
                    .aisle("#BBBBBBB#", "#C#DDD#C#", "#C#FFF#C#", "#C#FHF#C#", "#C#FHF#C#", "#C#FHF#C#", "#C#FHF#C#",
                            "#C#FHF#C#", "#C#FFF#C#", "#C#DDD#C#", "#BBBBBBB#")
                    .aisle("BBBBBBBBB", "##D###D##", "##FGGGF##", "##FGGGF##", "##FGGGF##", "##FGGGF##", "##FGGGF##",
                            "##FGGGF##", "##FGGGF##", "##D###D##", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "#D#DDD#D#", "#FG###GF#", "#FG###GF#", "#FG###GF#", "#FG###GF#", "#FG###GF#",
                            "#FG###GF#", "#FG###GF#", "#D#DDD#D#", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "#D#DDD#D#", "#FG#E#GF#", "#HG#E#GH#", "#HG#E#GH#", "#HG#E#GH#", "#HG#E#GH#",
                            "#HG#E#GH#", "#FG#E#GF#", "#D#DDD#D#", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "#D#DDD#D#", "#FG###GF#", "#FG###GF#", "#FG###GF#", "#FG###GF#", "#FG###GF#",
                            "#FG###GF#", "#FG###GF#", "#D#DDD#D#", "BBBBBBBBB")
                    .aisle("BBBBBBBBB", "##D###D##", "##FGGGF##", "##FGGGF##", "##FGGGF##", "##FGGGF##", "##FGGGF##",
                            "##FGGGF##", "##FGGGF##", "##D###D##", "BBBBBBBBB")
                    .aisle("#BBBBBBB#", "#C#DDD#C#", "#C#FKF#C#", "#C#FHF#C#", "#C#FHF#C#", "#C#FHF#C#", "#C#FHF#C#",
                            "#C#FHF#C#", "#C#FFF#C#", "#C#DDD#C#", "#BBBBBBB#")
                    .aisle("##BBBBB##", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "##BBBBB##")
                    .where('#', Predicates.any())
                    .where('K', Predicates.controller(Predicates.blocks(definition.get())))
                    .where('B', Predicates.blocks(SoGCasings.HIGHLY_REINFORCED_RADIOACTIVE_CASING.get()))
                    .where('D', Predicates.blocks(SoGCasings.STELLAR_POWERED_CASING.get()))
                    .where('E', Predicates.blocks(SoGCasings.TRANSCENDENTAL_SPACETIME_CASING.get()))
                    .where('G', Predicates.lampsByColor(DyeColor.WHITE))
                    .where('H', Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.Eternity)))
                    .where('C', Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            SoGMaterials.PureCosmicMatter)))
                    .where('F', Predicates.blocks(SoGCasings.ETERNITY_CASING.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE))
                            .or(Predicates.abilities(
                                    PartAbility.EXPORT_ITEMS,
                                    PartAbility.EXPORT_FLUIDS,
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.IMPORT_FLUIDS,
                                    PartAbility.INPUT_LASER,
                                    PartAbility.INPUT_ENERGY,
                                    PartAbility.PARALLEL_HATCH)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("soggtaddon:block/casings/eternity_casing"),
                    GTCEu.id("gtceu:block/machines/assembler"))
            .register();

    public static void init() {}
}
