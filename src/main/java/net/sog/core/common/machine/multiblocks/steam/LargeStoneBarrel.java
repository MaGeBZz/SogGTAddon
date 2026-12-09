package net.sog.core.common.machine.multiblocks.steam;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.MultiblockShapeInfo;
import com.gregtechceu.gtceu.api.pattern.Predicates;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.uis.LargeStoneBarrelMachine;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeModifiers.*;
import static net.sog.core.common.data.block.SoGCasings.IRON_REINFORCED_STONE_CASING;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class LargeStoneBarrel {

    public static final MultiblockMachineDefinition LARGE_STONE_BARREL = REGISTRATE
            .multiblock("large_stone_barrel", LargeStoneBarrelMachine::new)
            .rotationState(RotationState.ALL)
            .recipeType(SoGRecipeTypes.LARGE_STONE_BARREL_RECIPES)
            .recipeModifiers(OC_NON_PERFECT_SUBTICK, BATCH_MODE)
            .appearanceBlock(IRON_REINFORCED_STONE_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("DDD", "DDD", "DDD", "DDD")
                    .aisle("DDD", "D D", "D D", "D D")
                    .aisle("DDD", "DCD", "DDD", "DDD")
                    .where('C', controller(blocks(definition.getBlock())))
                    .where(' ', Predicates.air())
                    .where('D', Predicates.blocks(IRON_REINFORCED_STONE_CASING.get())
                            .or(abilities(PartAbility.IMPORT_ITEMS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.EXPORT_ITEMS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.IMPORT_FLUIDS).setMaxGlobalLimited(2))
                            .or(abilities(PartAbility.EXPORT_FLUIDS).setMaxGlobalLimited(2)))
                    .build())

            .shapeInfo(definition -> MultiblockShapeInfo.builder()
                    .aisle("BBB", "DEF", "BGB", "BBB")
                    .aisle("BBB", "BAB", "BAB", "BAB")
                    .aisle("BBB", "BBB", "BBB", "BBB")
                    .where('E', LargeStoneBarrel.LARGE_STONE_BARREL, Direction.NORTH)
                    .where('A', Blocks.AIR)
                    .where('B', IRON_REINFORCED_STONE_CASING.get())
                    .where('F', PartAbility.IMPORT_ITEMS.getAllBlocks().iterator().next())
                    .where('D', PartAbility.EXPORT_ITEMS.getAllBlocks().iterator().next())
                    .where('G', PartAbility.IMPORT_FLUIDS.getAllBlocks().iterator().next())
                    .build())

            .workableCasingModel(GTCEu.id("soggtaddon:block/casings/iron_reinforced_stone_casing"),
                    GTCEu.id("block/machines/brewery"))
            .register();

    public static void init() {}
}
