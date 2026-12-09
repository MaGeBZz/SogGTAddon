package net.sog.core.common.data.block;

import net.minecraft.world.level.block.Block;
import net.sog.core.common.registry.SoGRegistration;

import com.tterrag.registrate.util.entry.BlockEntry;

import static net.sog.core.common.data.helper.SoGBlockBuilders.createGlassBlock;
import static net.sog.core.sogcore.SOG_CREATIVE_TAB;

public class SoGTransparentBlocks {

    static {
        SoGRegistration.REGISTRATE.creativeModeTab(() -> SOG_CREATIVE_TAB);
    }

    public static final BlockEntry<Block> REINFORCED_FUSION_GLASS = createGlassBlock(
            "reinforced_fusion_glass",
            "Reinforced Fusion Glass",
            "block/transparent/reinforced_fusion_glass");

    public static final BlockEntry<Block> ATOMIC_ALLOY_PLATED_GLASS = createGlassBlock(
            "atomic_alloy_plated_glass",
            "Atomic Alloy-Plated Glass",
            "block/transparent/atomic_alloy_plated_glass");

    public static final BlockEntry<Block> CONDUCTIVE_GLASS = createGlassBlock(
            "conductive_glass",
            "Conductive Glass",
            "block/transparent/conductive_glass");

    public static final BlockEntry<Block> PEEK_REINFORCED_GLASS = createGlassBlock(
            "peek_reinforced_glass",
            "PEEK-Reinforced Glass",
            "block/transparent/peek_reinforced_glass");

    public static void init() {}
}
