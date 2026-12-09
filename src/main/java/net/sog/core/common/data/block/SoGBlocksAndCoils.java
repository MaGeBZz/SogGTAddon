package net.sog.core.common.data.block;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.common.block.CoilBlock;
import com.gregtechceu.gtceu.common.data.models.GTModels;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.utils.FormattingUtil;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.data.block.SoGBlocksCoils.CoilType;

import com.tterrag.registrate.util.entry.BlockEntry;
import org.jetbrains.annotations.UnknownNullability;

import static net.sog.core.common.data.helper.SoGBlockBuilders.createRandomBlocks;
import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;
import static net.sog.core.sogcore.SOG_CREATIVE_TAB;

public class SoGBlocksAndCoils {

    static {
        REGISTRATE.creativeModeTab(() -> SOG_CREATIVE_TAB);
    }

    public static final BlockEntry<Block> DIMENSIONAL_ORBITAL_FUSION_MODULE = createRandomBlocks(
            "dimensional_orbital_fusion_module",
            "Dimensional Orbital Fusion Module");

    public static final BlockEntry<Block> DIMENSIONAL_ORBITAL_MINING_MODULE = createRandomBlocks(
            "dimensional_orbital_mining_module",
            "Dimensional Orbital Mining Module");

    public static final BlockEntry<Block> DIMENSIONAL_ORBITAL_PUMPING_MODULE = createRandomBlocks(
            "dimensional_orbital_pumping_module",
            "Dimensional Orbital Pumping Module");

    public static final BlockEntry<Block> INTERSTELLAR_FUSION_MODULE = createRandomBlocks(
            "interstellar_fusion_module",
            "Interstellar Fusion Module");

    public static final BlockEntry<Block> INTERSTELLAR_MINING_MODULE = createRandomBlocks(
            "interstellar_mining_module",
            "Interstellar Mining Module");

    public static final BlockEntry<Block> INTERSTELLAR_PUMPING_MODULE = createRandomBlocks(
            "interstellar_pumping_module",
            "Interstellar Pumping Module");

    public static final BlockEntry<Block> DIMENSIONAL_PUMPING_MODULE = createRandomBlocks(
            "dimensional_pumping_module",
            "Dimensional Pumping Module");

    public static final BlockEntry<Block> CHEMICAL_MODULE_TWO = createRandomBlocks(
            "chemical_module_two",
            "Chemical Module II");

    public static final BlockEntry<Block> CHEMICAL_MODULE_FIVE = createRandomBlocks(
            "chemical_module_five",
            "Chemical Module V");

    public static final BlockEntry<Block> CHEMICAL_MODULE_FOUR = createRandomBlocks(
            "chemical_module_four",
            "Chemical Module IV");

    public static final BlockEntry<Block> CHEMICAL_MODULE_ONE = createRandomBlocks(
            "chemical_module_one",
            "Chemical Module I");

    public static final BlockEntry<Block> CHEMICAL_MODULE_SEVEN = createRandomBlocks(
            "chemical_module_seven",
            "Chemical Module VII");

    public static final BlockEntry<Block> CHEMICAL_MODULE_SIX = createRandomBlocks(
            "chemical_module_six",
            "Chemical Module VI");

    public static final BlockEntry<Block> CHEMICAL_MODULE_THREE = createRandomBlocks(
            "chemical_module_three",
            "Chemical Module III");

    public static final BlockEntry<Block> COSMIC_PROJECTOR_MODULE = createRandomBlocks(
            "cosmic_projector_module",
            "Cosmic Projector Module");

    public static final BlockEntry<Block> DRILLING_PROJECTOR_MODULE = createRandomBlocks(
            "drilling_projector_module",
            "Drilling Projector Module");

    public static final BlockEntry<Block> FUSION_PROJECTOR_MODULE = createRandomBlocks(
            "fusion_projector_module",
            "Fusion Projector Module");

    public static final BlockEntry<Block> PUMPING_PROJECTOR_MODULE = createRandomBlocks(
            "pumping_projector_module",
            "Pumping Projector Module");

    public static final BlockEntry<Block> COMPRESSED_INDUSTRIAL_TNT = createRandomBlocks(
            "compressed_industrial_tnt",
            "Compressed Industrial TNT");

    public static final BlockEntry<Block> DOUBLE_COMPRESSED_INDUSTRIAL_TNT = createRandomBlocks(
            "double_compressed_industrial_tnt",
            "Double-Compressed Industrial TNT");

    public static final BlockEntry<Block> TRIPLE_COMPRESSED_INDUSTRIAL_TNT = createRandomBlocks(
            "triple_compressed_industrial_tnt",
            "Triple-Compressed Industrial TNT");

    public static final BlockEntry<CoilBlock> ATOMIC_ALLOY_COIL_BLOCK = createCoilBlock(
            CoilType.ATOMIC_ALLOY);

    public static final BlockEntry<CoilBlock> RESONANT_ESSENCE_COIL_BLOCK = createCoilBlock(
            CoilType.RESONANT_ESSENCE);

    public static final BlockEntry<CoilBlock> AWAKENED_DRACONIUM_COIL_BLOCK = createCoilBlock(
            CoilType.AWAKENED_DRACONIUM);

    public static final BlockEntry<CoilBlock> INFINITY_COIL_BLOCK = createCoilBlock(
            CoilType.INFINITY);

    public static final BlockEntry<CoilBlock> CHRONO_INFINITY_ALLOY_COIL_BLOCK = createCoilBlock(
            CoilType.CHRONO_INFINITY_ALLOY, "Chrono-Infinity Alloy Coil Block");

    private static BlockEntry<CoilBlock> createCoilBlock(SoGBlocksCoils.@UnknownNullability CoilType coilType) {
        return createCoilBlock(coilType,
                FormattingUtil.toEnglishName("%s_coil_block".formatted(coilType.getName())));
    }

    private static BlockEntry<CoilBlock> createCoilBlock(SoGBlocksCoils.@UnknownNullability CoilType coilType,
                                                         String langName) {
        var coilBlock = REGISTRATE
                .block("%s_coil_block".formatted(coilType.getName()), p -> new CoilBlock(p, coilType))
                .lang(langName)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(p -> p.isValidSpawn((state, level, pos, ent) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(GTModels.createCoilModel(coilType))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
        GTCEuAPI.HEATING_COILS.put(coilType, coilBlock);
        return coilBlock;
    }

    public static void init() {}
}
