package net.sog.core.common.data.block;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.machine.multiblock.IBatteryData;
import com.gregtechceu.gtceu.common.block.BatteryBlock;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.sog.core.common.registry.SoGRegistration;
import net.sog.core.datagen.models.SoGModels;

import com.tterrag.registrate.util.entry.BlockEntry;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;
import static net.sog.core.sogcore.SOG_CREATIVE_TAB;

public class SoGBlocksBattery {

    static {
        SoGRegistration.REGISTRATE.creativeModeTab(() -> SOG_CREATIVE_TAB);
    }

    private static BlockEntry<BatteryBlock> createAddonBatteryBlock(IBatteryData batteryData, String displayName) {
        var batteryBlock = REGISTRATE.block(batteryData.getBatteryName(),
                p -> new BatteryBlock(p, batteryData))
                .lang(displayName)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(p -> p.isValidSpawn((state, level, pos, entityType) -> false))
                .blockstate(SoGModels.createBatteryBlockModel(batteryData))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();

        GTCEuAPI.PSS_BATTERIES.put(batteryData, batteryBlock);
        return batteryBlock;
    }

    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_ULV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.ULV_ULTIMATE,
            "SoG §8ULV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_LV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.LV_ULTIMATE,
            "SoG §7LV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_MV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.MV_ULTIMATE,
            "SoG §bMV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_HV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.HV_ULTIMATE,
            "SoG §6HV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_EV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.EV_ULTIMATE,
            "SoG §5EV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_IV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.IV_ULTIMATE,
            "SoG §9IV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_LUV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.LUV_ULTIMATE,
            "SoG §dLuV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_ZPM = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.ZPM_ULTIMATE,
            "SoG §cZPM§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UV_ULTIMATE,
            "SoG §3UV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UHV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UHV_ULTIMATE,
            "SoG §4UHV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UEV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UEV_ULTIMATE,
            "SoG §aUEV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UEV_MID = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UEV_MID,
            "Primitive SoG §aUEV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UIV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UIV_ULTIMATE,
            "SoG §2UIV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UIV_MID = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UIV_MID,
            "Primitive SoG §2UIV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UXV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UXV_ULTIMATE,
            "SoG §eUXV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_UXV_MID = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.UXV_MID,
            "Primitive SoG §eUXV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_OPV = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.OPV_ULTIMATE,
            "SoG §9§lOpV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_OPV_MID = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.OPV_MID,
            "Primitive SoG §9§lOpV§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_MAX = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.MAX_ULTIMATE,
            "SoG §c§lMAX§r Capacitor");
    public static final BlockEntry<BatteryBlock> BATTERY_ULTIMATE_MAX_MID = createAddonBatteryBlock(
            SoGBatteryBlock.BatteryPartType.MAX_MID,
            "Primitive SoG §c§lMAX§r Capacitor");

    public static void init() {}
}
