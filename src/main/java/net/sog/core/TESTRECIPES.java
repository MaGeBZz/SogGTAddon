package net.sog.core;

import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.minecraft.data.recipes.FinishedRecipe;
import net.sog.core.common.data.SoGRecipeTypes;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.*;
import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static net.sog.core.common.data.helper.RecipeHelper.*;
import static net.sog.core.common.data.materials.SoGMaterialsFluidOnly.*;
import static net.sog.core.common.data.materials.SoGMaterialsPlasma.*;

public class TESTRECIPES {

    public static void init(Consumer<FinishedRecipe> provider) {
        SoGRecipeTypes.INFUSION_ARC_SMELTING_RECIPES.recipeBuilder("infusion_arc_test897828237")
                .inputItems(item("gtceu:steel_ingot", 1))
                .outputItems(item("minecraft:iron_ingot", 1))
                .duration(20 * 50)
                .EUt(VA[HV])
                .save(provider);

        SoGRecipeTypes.HIGH_ENERGY_COLLIDER_RECIPES.recipeBuilder("test_barrel1")
                .inputItems(item("gtceu:steel_ingot", 32))
                .outputItems(item("minecraft:iron_ingot", 34))
                .duration(20 * 5)
                .EUt(VA[LuV])
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("test_wire_conversion")
                .inputItems(wireFine, Copper, 1500)
                .outputItems(cableGtHex, AnnealedCopper, 15375)
                .duration(20 * 10)
                .EUt(-VA[LuV])
                .save(provider);

        GTRecipeTypes.BLAST_RECIPES.recipeBuilder("ebf_coil_testus")
                .inputItems(wireFine, Copper, 1500)
                .outputItems(cableGtHex, AnnealedCopper, 15375)
                .blastFurnaceTemp(12600)
                .circuitMeta(3)
                .duration(20 * 10)
                .EUt(VA[LuV])
                .save(provider);

        SoGRecipeTypes.LARGE_BARREL_RECIPES.recipeBuilder("test_barrel2")
                .inputItems(item("gtceu:steel_ingot", 1))
                .outputItems(item("minecraft:iron_ingot", 2))
                .duration(20 * 5)
                .save(provider);

        SoGRecipeTypes.LARGE_BARREL_RECIPES.recipeBuilder("test_barrel2fluid")
                .inputFluids(Creosote.getFluid(1000))
                .inputItems(item("minecraft:copper_ingot", 1))
                .outputFluids(Creosote.getFluid(2000))
                .outputItems(item("minecraft:iron_ingot", 2))
                .duration(20 * 5)
                .save(provider);

        SoGRecipeTypes.LARGE_BARREL_RECIPES.recipeBuilder("test_barrel3fluid")
                .inputFluids(Creosote.getFluid(1000))
                .inputItems(item("minecraft:gold_ingot", 1))
                .outputFluids(Creosote.getFluid(1000))
                .outputItems(item("minecraft:iron_ingot", 4))
                .circuitMeta(2)
                .duration(20 * 5)
                .save(provider);

        GTRecipeTypes.BLAST_RECIPES.recipeBuilder("ebftest1")
                .inputItems(item("minecraft:gold_ingot", 1))
                .outputItems(item("gtceu:steel_ingot", 1))
                .circuitMeta(7)
                .blastFurnaceTemp(12600)
                .duration(20 * 5)
                .EUt(VA[LuV])
                .save(provider);

        GTRecipeTypes.BLAST_RECIPES.recipeBuilder("ebftest2")
                .inputItems(item("minecraft:copper_ingot", 1))
                .outputItems(item("minecraft:iron_ingot", 4))
                .circuitMeta(8)
                .blastFurnaceTemp(13600)
                .duration(20 * 5)
                .EUt(VA[LuV])
                .save(provider);

        GTRecipeTypes.BLAST_RECIPES.recipeBuilder("ebftest3")
                .inputItems(item("gtceu:steel_ingot", 1))
                .outputItems(item("minecraft:copper_ingot", 1))
                .circuitMeta(9)
                .blastFurnaceTemp(15600)
                .duration(20 * 5)
                .EUt(VA[LuV])
                .save(provider);

        SoGRecipeTypes.EXTREME_CRACKING_UNIT_RECIPES.recipeBuilder("ecutest1")
                .inputItems(item("gtceu:neutron_reflector", 1))
                .inputFluids(
                        EnrichedCarbonSlurry.getFluid(10000),
                        ThoriumPlasma.getFluid(5000))
                .outputFluids(
                        PlasmaCrackedCarbonSlurry.getFluid(5000))
                .duration(20 * 15)
                .EUt(VA[UEV])
                .save(provider);
    }
}
