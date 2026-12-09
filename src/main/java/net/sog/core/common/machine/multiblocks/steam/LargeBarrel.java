package net.sog.core.common.machine.multiblocks.steam;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;
import net.sog.core.uis.LargeBarrelMachine;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeModifiers.*;
import static net.sog.core.common.data.block.SoGCasings.TREATED_WOOD_CASING;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeBarrel {

    public static final MultiblockMachineDefinition LARGE_BARREL = REGISTRATE
            .multiblock("large_barrel", LargeBarrelMachine::new)
            .rotationState(RotationState.ALL)
            .recipeType(SoGRecipeTypes.LARGE_BARREL_RECIPES)
            .recipeModifiers(OC_NON_PERFECT_SUBTICK, BATCH_MODE)
            .appearanceBlock(TREATED_WOOD_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("BAB", "CCC", "CCC", "CCC", "CCC")
                    .aisle("AAA", "CCC", "CAC", "CAC", "CAC")
                    .aisle("BAB", "CCC", "CDC", "CCC", "CCC")
                    .where("D", controller(blocks(definition.getBlock())))
                    .where("A", Predicates.any())
                    .where("B", Predicates.blocks(ChemicalHelper.getBlock(
                            TagPrefix.frameGt,
                            GTMaterials.TreatedWood)))
                    .where("C", Predicates.blocks(TREATED_WOOD_CASING.get())
                            .or(abilities(PartAbility.IMPORT_ITEMS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.EXPORT_ITEMS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.IMPORT_FLUIDS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.EXPORT_FLUIDS).setMaxGlobalLimited(2)))
                    .build())

            .workableCasingModel(sogcore.id("block/casings/treated_wood_casing"),
                    GTCEu.id("block/machines/brewery"))
            .register();

    public static void init() {}
}
