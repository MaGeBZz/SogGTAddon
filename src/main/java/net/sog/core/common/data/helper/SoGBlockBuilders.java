package net.sog.core.common.data.helper;

import com.gregtechceu.gtceu.api.block.ActiveBlock;
import com.gregtechceu.gtceu.common.data.models.GTModels;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class SoGBlockBuilders {

    public static BlockEntry<Block> createCasingBlocks(String id, String ingameName) {
        return REGISTRATE.block(id, Block::new)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .lang(ingameName)
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.getEntry(),
                        prov.models().cubeAll(ctx.getName(),
                                prov.modLoc("block/casings/" + id))))
                .simpleItem()
                .register();
    }

    public static BlockEntry<Block> createRandomBlocks(String id, String ingameName) {
        return REGISTRATE.block(id, Block::new)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .lang(ingameName)
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.getEntry(),
                        prov.models().cubeAll(ctx.getName(),
                                prov.modLoc("block/" + id))))
                .simpleItem()
                .register();
    }

    public static BlockEntry<ActiveBlock> createActiveCasing(String id, String ingameName, String texturePath) {
        return REGISTRATE.block(id, ActiveBlock::new)
                .addLayer(() -> RenderType::cutoutMipped)
                .lang(ingameName)
                .blockstate((ctx, prov) -> prov.simpleBlock(
                        ctx.get(),
                        prov.models().cubeAll(
                                ctx.getName(),
                                prov.modLoc(texturePath))))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
    }

    public static BlockEntry<Block> createGlassBlock(String name, String ingameName, String texturePath) {
        NonNullFunction<BlockBehaviour.Properties, Block> supplier = GlassBlock::new;
        return REGISTRATE.block(name, supplier)
                .initialProperties(() -> Blocks.GLASS)
                .lang(ingameName)
                .properties(p -> p.isValidSpawn((s, l, p2, e) -> false))
                .addLayer(() -> RenderType::translucent)
                .exBlockstate(GTModels.cubeAllModel(new ResourceLocation("soggtaddon", texturePath)))
                .item(BlockItem::new).build().register();
    }
}
