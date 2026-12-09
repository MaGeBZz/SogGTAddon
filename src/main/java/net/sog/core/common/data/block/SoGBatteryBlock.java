package net.sog.core.common.data.block;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.machine.multiblock.IBatteryData;
import com.gregtechceu.gtceu.utils.FormattingUtil;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import lombok.Getter;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SoGBatteryBlock extends Block {

    @Getter
    private final IBatteryData data;

    public SoGBatteryBlock(BlockBehaviour.Properties properties, IBatteryData data) {
        super(properties);
        this.data = data;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip,
                                TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        if (this.data.getTier() == -1) {
            tooltip.add(Component.translatable("block.gtceu.substation_capacitor.tooltip_empty"));
        } else {
            tooltip.add(Component.translatable("block.gtceu.substation_capacitor.tooltip_filled",
                    FormattingUtil.formatNumbers(this.data.getCapacity())));
        }
    }

    @MethodsReturnNonnullByDefault
    public enum BatteryPartType implements StringRepresentable, IBatteryData {

        ULV_ULTIMATE(
                "ulv_battery_block_maxed",
                GTValues.ULV,
                900_000L),
        LV_ULTIMATE(
                "lv_battery_block_maxed",
                GTValues.LV,
                3_600_000L),
        MV_ULTIMATE(
                "mv_battery_block_maxed",
                GTValues.MV,
                12_600_000L),
        HV_ULTIMATE(
                "hv_battery_block_maxed",
                GTValues.HV,
                172_800_000L),
        EV_ULTIMATE(
                "ev_battery_block_maxed",
                GTValues.EV,
                675_000_000L),
        IV_ULTIMATE(
                "iv_battery_block_maxed",
                GTValues.IV,
                3_600_000_000L),
        LUV_ULTIMATE(
                "luv_battery_block_maxed",
                GTValues.LuV,
                14_400_000_000L),
        ZPM_ULTIMATE(
                "zpm_battery_block_maxed",
                GTValues.ZPM,
                57_600_000_000L),
        UV_ULTIMATE(
                "uv_battery_block_maxed",
                GTValues.UV,
                184_320_000_000L),
        UHV_ULTIMATE(
                "uhv_battery_block_maxed",
                GTValues.UHV,
                1_000_000_000_000L),
        UEV_ULTIMATE(
                "uev_battery_block_maxed",
                GTValues.UEV,
                25_000_000_000_000L),
        UEV_MID(
                "uev_battery_block_mid",
                GTValues.UEV,
                6_250_000_000_000L),
        UIV_ULTIMATE(
                "uiv_battery_block_maxed",
                GTValues.UIV,
                625_000_000_000_000L),
        UIV_MID(
                "uiv_battery_block_mid",
                GTValues.UIV,
                156_250_000_000_000L),
        UXV_ULTIMATE(
                "uxv_battery_block_maxed",
                GTValues.UXV,
                15_625_000_000_000_000L),
        UXV_MID(
                "uxv_battery_block_mid",
                GTValues.UXV,
                3_906_250_000_000_000L),
        OPV_ULTIMATE(
                "opv_battery_block_maxed",
                GTValues.OpV,
                390_625_000_000_000_000L),
        OPV_MID(
                "opv_battery_block_mid",
                GTValues.OpV,
                97_656_250_000_000_000L),
        MAX_ULTIMATE(
                "max_battery_block_maxed",
                GTValues.MAX,
                Long.MAX_VALUE),
        MAX_MID(
                "max_battery_block_mid",
                GTValues.MAX,
                Long.MAX_VALUE / 4),
                ;

        private final int tier;
        private final long capacity;
        private final String batteryName;

        BatteryPartType() {
            this.batteryName = "";
            this.tier = -1;
            this.capacity = 0;
        }

        BatteryPartType(String batteryName, int tier, long capacity) {
            this.batteryName = batteryName;
            this.tier = tier;
            this.capacity = capacity;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public long getCapacity() {
            return capacity;
        }

        @Override
        public String getBatteryName() {
            return batteryName;
        }

        @Override
        public String getSerializedName() {
            return getBatteryName();
        }
    }
}
