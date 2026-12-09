package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class TeslaTower {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition TESLA_TOWER = REGISTRATE
            .multiblock("tesla_tower", WorkableElectricMultiblockMachine::new)
            .langValue("Tesla Tower")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.TESLA_TOWER_RECIPES)
            .recipeModifiers()
            .appearanceBlock(GTBlocks.CASING_TUNGSTENSTEEL_ROBUST)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###CRC###", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########")
                    .aisle("#CCTTTCC#", "####C####", "####C####", "#########", "#########", "#########", "#########",
                            "#########", "#########", "####T####", "####T####", "#########", "#########", "#########",
                            "#########", "#########", "#########")
                    .aisle("#CTCCCTC#", "##C###C##", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "#########", "####T####", "###TTT###", "###YTY###",
                            "###YYY###", "####Y####", "#########")
                    .aisle("CTCCCCCTC", "#########", "####U####", "#########", "###UUU###", "#########", "####U####",
                            "#########", "###UUU###", "#########", "####U####", "#########", "##TCCCT##", "##Y#P#Y##",
                            "##Y###Y##", "###Y#Y###", "####Y####")
                    .aisle("LTCCCCCTO", "#C##P##C#", "#C#UPU#C#", "####P####", "###UPU###", "####P####", "###UPU###",
                            "####P####", "###UPU###", "#T##P##T#", "#T#UPU#T#", "##T#P#T##", "##TCCCT##", "##TPPPT##",
                            "##Y#P#Y##", "##Y###Y##", "###YYY###")
                    .aisle("CTCCCCCTC", "#########", "####U####", "#########", "###UUU###", "#########", "####U####",
                            "#########", "###UUU###", "#########", "####U####", "#########", "##TCCCT##", "##Y#P#Y##",
                            "##Y###Y##", "###Y#Y###", "####Y####")
                    .aisle("#CTCCCTC#", "##C###C##", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "#########", "####T####", "###TTT###", "###YTY###",
                            "###YYY###", "####Y####", "#########")
                    .aisle("#CCTTTCC#", "####C####", "####C####", "#########", "#########", "#########", "#########",
                            "#########", "#########", "####T####", "####T####", "#########", "#########", "#########",
                            "#########", "#########", "#########")
                    .aisle("###CKC###", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########", "#########", "#########", "#########", "#########",
                            "#########", "#########", "#########")
                    .where("K", Predicates.controller(Predicates.blocks(definition.getBlock())))
                    .where("#", Predicates.any())
                    .where("T", Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_PIPE.get()))
                    .where("U", Predicates.blocks(GTBlocks.CASING_HSSE_STURDY.get()))
                    .where("Y", Predicates.blocks(GTBlocks.CASING_LAMINATED_GLASS.get()))
                    .where("P", Predicates.blocks(SoGCasings.MACHINE_CASING_PIPE_OSMIRIDIUM.get()))
                    .where("L", Predicates.abilities(PartAbility.MAINTENANCE))
                    .where("O", Predicates.abilities(PartAbility.MUFFLER))
                    .where("C", Predicates.blocks(GTBlocks.CASING_TUNGSTENSTEEL_ROBUST.get())
                            .or(Predicates.abilities(
                                    PartAbility.IMPORT_ITEMS,
                                    PartAbility.EXPORT_ITEMS)))
                    .where("R", Predicates.abilities(
                            PartAbility.OUTPUT_ENERGY,
                            PartAbility.SUBSTATION_OUTPUT_ENERGY,
                            PartAbility.OUTPUT_LASER))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/solid/machine_casing_robust_tungstensteel"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_plasma_turbine"))
            .register();

    public static void init() {}
}
