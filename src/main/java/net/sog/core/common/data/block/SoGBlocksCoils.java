package net.sog.core.common.data.block;

import com.gregtechceu.gtceu.api.block.ActiveBlock;
import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.sog.core.common.data.materials.SoGMaterials;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class SoGBlocksCoils extends ActiveBlock {

    public ICoilType coilType;

    public SoGBlocksCoils(Properties properties, ICoilType coilType) {
        super(properties);
        this.coilType = coilType;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip,
                                TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        if (GTUtil.isShiftDown()) {
            int coilTier = coilType.getTier();
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_heat", coilType.getCoilTemperature()));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_smelter"));
            tooltip.add(
                    Component.translatable("block.gtceu.wire_coil.tooltip_parallel_smelter", coilType.getLevel() * 32));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_energy_smelter",
                    Math.max(1, (4 * coilType.getLevel() * 32 / (8 * coilType.getEnergyDiscount())))));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_pyro"));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_speed_pyro",
                    coilTier == 0 ? 75 : 50 * (coilTier + 1)));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_cracking"));
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_energy_cracking", 100 - 10 * coilTier));
        } else {
            tooltip.add(Component.translatable("block.gtceu.wire_coil.tooltip_extended_info"));
        }
    }

    public enum CoilType implements StringRepresentable, ICoilType {

        ATOMIC_ALLOY(
                "atomic_alloy",
                12500,
                32,
                32,
                9,
                () -> SoGMaterials.AtomicAlloy,
                new ResourceLocation(
                        "soggtaddon",
                        "block/coils/atomic_alloy/atomic_alloy_coil")),

        RESONANT_ESSENCE(
                "resonant_essence",
                13500,
                64,
                64,
                10,
                () -> SoGMaterials.ResonantEssence,
                new ResourceLocation(
                        "soggtaddon",
                        "block/coils/resonant_essence/resonant_essence_coil")),

        AWAKENED_DRACONIUM(
                "awakened_draconium",
                15500,
                128,
                128,
                11,
                () -> SoGMaterials.AwakenedDraconium,
                new ResourceLocation(
                        "soggtaddon",
                        "block/coils/awakened_draconium/awakened_draconium_coil")),

        INFINITY(
                "infinity",
                17950,
                1024,
                1024,
                12,
                () -> SoGMaterials.Infinity,
                new ResourceLocation(
                        "soggtaddon",
                        "block/coils/infinity/infinity_coil")),

        CHRONO_INFINITY_ALLOY(
                "chrono_infinity_alloy",
                19590,
                2048,
                2048,
                99,
                () -> SoGMaterials.ChronoInfinityAlloy,
                new ResourceLocation(
                        "soggtaddon",
                        "block/coils/chrono_infinity_alloy/chrono_infinity_alloy_coil"));

        @NotNull
        @Getter
        private final String name;
        @Getter
        private final int coilTemperature;

        @Getter
        private final int level;
        @Getter
        private final int energyDiscount;
        private final int tier;
        @NotNull
        private final Supplier<Material> material;
        @NotNull
        @Getter
        private final ResourceLocation texture;

        CoilType(String name, int coilTemperature, int level, int energyDiscount, int tier,
                 Supplier<Material> material, ResourceLocation texture) {
            this.name = name;
            this.coilTemperature = coilTemperature;
            this.level = level;
            this.energyDiscount = energyDiscount;
            this.tier = tier;
            this.material = material;
            this.texture = texture;
        }

        @NotNull
        @Override
        public Material getMaterial() {
            Material resolved = material.get();
            return resolved == null ? GTMaterials.NULL : resolved;
        }

        @Override
        public int getTier() {
            return this.tier;
        }

        @NotNull
        @Override
        public String toString() {
            return getName();
        }

        @Override
        @NotNull
        public String getSerializedName() {
            return name;
        }
    }
}
