package net.sog.core.common.machine.multiblocks.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.common.data.block.SoGBlocksAndCoils;
import net.sog.core.common.data.block.SoGCasings;
import net.sog.core.sogcore;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.sog.core.common.data.helper.MultiblockPredicateHelper.blocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SubAtomicalCompressor {

    static {
        REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final MultiblockMachineDefinition SUB_ATOMICAL_COMPRESSOR = REGISTRATE
            .multiblock("sub_atomical_compressor", WorkableElectricMultiblockMachine::new)
            .langValue("Sub-Atomical Compressor")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeTypes(
                    SoGRecipeTypes.SUB_ATOMICAL_COMPRESSOR_RECIPES)
            .recipeModifiers(
                    GTRecipeModifiers.PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT,
                    GTRecipeModifiers.BATCH_MODE)
            .appearanceBlock(GCYMBlocks.CASING_ATOMIC)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("###AAAAAAA###", "#############", "#############", "#############", "#############",
                            "#############", "#############", "#############", "#############", "###AAAAAAA###")
                    .aisle("##AABBBBBAA##", "###C#####C###", "###C#####C###", "###C#####C###", "###C#####C###",
                            "###C#####C###", "###C#####C###", "###C#####C###", "###C#####C###", "##AABBBBBAA##")
                    .aisle("#ABB#####BBA#", "####GCCCG####", "#############", "#############", "#############",
                            "#############", "#############", "#############", "####GCCCG####", "#ABB#####BBA#")
                    .aisle("#ABGBBBBBGBA#", "#C#G#####G#C#", "#C#########C#", "#C#########C#", "#C#########C#",
                            "#C#########C#", "#C#########C#", "#C#########C#", "#C#G#####G#C#", "#ABGBBBBBGBA#")
                    .aisle("AB#BAAAAAB#BA", "##G#GGGGG#G##", "####GRRRG####", "####GRRRG####", "####GRRRG####",
                            "####GRRRG####", "####GRRRG####", "####GRRRG####", "##G#GGGGG#G##", "AB#BAAAAAB#BA")
                    .aisle("AB#BAAAAAB#BA", "##C#G###G#C##", "####R###R####", "####R###R####", "####R###R####",
                            "####R###R####", "####R###R####", "####R###R####", "##C#G###G#C##", "AB#BAAAAAB#BA")
                    .aisle("AB#BAAAAAB#BA", "##C#G#Y#G#C##", "####R#T#R####", "####R#T#R####", "####R#T#R####",
                            "####R#T#R####", "####R#T#R####", "####R#T#R####", "##C#G#Y#G#C##", "AB#BAAAAAB#BA")
                    .aisle("AB#BAAAAAB#BA", "##C#G###G#C##", "####R###R####", "####R###R####", "####R###R####",
                            "####R###R####", "####R###R####", "####R###R####", "##C#G###G#C##", "AB#BAAAAAB#BA")
                    .aisle("AB#BAAAAAB#BA", "##G#GGGGG#G##", "####GRRRG####", "####GRRRG####", "####GRRRG####",
                            "####GRRRG####", "####GRRRG####", "####GRRRG####", "##G#GGGGG#G##", "AB#BAAAAAB#BA")
                    .aisle("#ABGBBBBBGBA#", "#C#G#####G#C#", "#C#########C#", "#C#########C#", "#C#########C#",
                            "#C#########C#", "#C#########C#", "#C#########C#", "#C#G#####G#C#", "#ABGBBBBBGBA#")
                    .aisle("#ABB#####BBA#", "####GCCCG####", "#############", "#############", "#############",
                            "#############", "#############", "#############", "####GCCCG####", "#ABB#####BBA#")
                    .aisle("##AABBBBBAA##", "###C#####C###", "###C#####C###", "###C#####C###", "###C#####C###",
                            "###C#####C###", "###C#####C###", "###C#####C###", "###C#####C###", "##AABBBBBAA##")
                    .aisle("###AALOMAA###", "#############", "#############", "#############", "#############",
                            "#############", "#############", "#############", "#############", "###AAAAAAA###")
                    .where("O", controller(Predicates.blocks(definition.getBlock())))
                    .where("#", any())
                    .where("B", Predicates.blocks(SoGBlocksAndCoils.ATOMIC_ALLOY_COIL_BLOCK.get()))
                    .where("G", Predicates.blocks(SoGCasings.NEUTRONATE_ENRICHED_ATOMIC_CASING.get()))
                    .where("C", Predicates.blocks(GCYMBlocks.CASING_NONCONDUCTING.get()))
                    .where("R", Predicates.blocks(GTBlocks.FUSION_GLASS.get()))
                    .where("Y", blocks("draconicevolution:particle_generator"))
                    .where("T", blocks("draconicevolution:energy_core_stabilizer"))
                    .where("M", Predicates.abilities(
                            PartAbility.MAINTENANCE))
                    .where("L", Predicates.abilities(
                            PartAbility.MUFFLER)
                            .setExactLimit(1))
                    .where("A", Predicates.blocks(GCYMBlocks.CASING_ATOMIC.get())
                            .or(Predicates.autoAbilities(definition.getRecipeTypes()))
                            .or(Predicates.abilities(
                                    PartAbility.PARALLEL_HATCH)
                                    .setMaxGlobalLimited(1)))
                    .build())
            .workableCasingModel(
                    GTCEu.id("gtceu:block/casings/gcym/atomic_casing"),
                    GTCEu.id("gtceu:block/multiblock/generator/large_steam_turbine"))
            .register();

    public static void init() {}
}
