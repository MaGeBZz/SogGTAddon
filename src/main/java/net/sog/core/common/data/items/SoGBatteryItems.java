package net.sog.core.common.data.items;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.item.component.ElectricStats;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ModelFile;
import net.sog.core.common.registry.SoGRegistration;
import net.sog.core.sogcore;

import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;

public class SoGBatteryItems {

    static {
        SoGRegistration.REGISTRATE.creativeModeTab(() -> sogcore.SOG_CREATIVE_TAB);
    }

    public static final ResourceLocation BATTERY_PREDICATE = sogcore.id("battery");

    public static final TagKey<Item> UEV_BATTERIES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("gtceu", "batteries/uev"));
    public static final TagKey<Item> UIV_BATTERIES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("gtceu", "batteries/uiv"));
    public static final TagKey<Item> UXV_BATTERIES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("gtceu", "batteries/uxv"));
    public static final TagKey<Item> OpV_BATTERIES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("gtceu", "batteries/opv"));
    public static final TagKey<Item> MAX_BATTERIES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("gtceu", "batteries/max"));

    private static NonNullBiConsumer<DataGenContext<Item, ComponentItem>, RegistrateItemModelProvider> batteryModel(String name) {
        return (ctx, prov) -> {
            String base = "item/battery/" + name;
            var root = prov.generated(ctx::getEntry, prov.modLoc(base + "/1"));
            for (int i = 0; i < 8; i++) {
                prov.getBuilder(base + "/" + i)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", prov.modLoc(base + "/" + (i + 1)));
                root = root.override()
                        .predicate(BATTERY_PREDICATE, i / 100f)
                        .model(new ModelFile.UncheckedModelFile(prov.modLoc(base + "/" + i)))
                        .end();
            }
        };
    }

    private static ItemEntry<ComponentItem> createBattery(String name, String displayName, long capacity, int tier,
                                                          TagKey<Item> batteryTag) {
        return SoGRegistration.REGISTRATE
                .item(name, ComponentItem::create)
                .lang(displayName)
                .model(batteryModel(name))
                .onRegister(item -> {
                    if (GTCEu.isClientSide()) {
                        ItemProperties.register(item, BATTERY_PREDICATE,
                                (stack, level, entity, seed) -> ElectricStats.getStoredPredicate(stack));
                    }
                })
                .onRegister(item -> item.attachComponents(ElectricStats.createRechargeableBattery(capacity, tier)))
                .tag(batteryTag)
                .register();
    }

    // ULV - UHV Batteries

    public static final ItemEntry<ComponentItem> BATTERY_MAXED_ULV = createBattery(
            "ulv_battery_maxed",
            "Simple §8ULV§r SoG Battery",
            150_000L,
            GTValues.ULV,
            CustomTags.ULV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_LV = createBattery(
            "lv_battery_maxed",
            "Simple §7LV§r SoG Battery",
            600_000L,
            GTValues.LV,
            CustomTags.LV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_MV = createBattery(
            "mv_battery_maxed",
            "Simple §bMV§r SoG Battery",
            2_100_000L,
            GTValues.MV,
            CustomTags.MV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_HV = createBattery(
            "hv_battery_maxed",
            "Simple §6HV§r SoG Battery",
            28_800_000L,
            GTValues.HV,
            CustomTags.HV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_EV = createBattery(
            "ev_battery_maxed",
            "Simple §5EV§r SoG Battery",
            112_500_000L,
            GTValues.EV,
            CustomTags.EV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_IV = createBattery(
            "iv_battery_maxed",
            "Advanced §9IV§r SoG Battery",
            600_000_000L,
            GTValues.IV,
            CustomTags.IV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_LUV = createBattery(
            "luv_battery_maxed",
            "Advanced §dLuV§r SoG Battery",
            2_400_000_000L,
            GTValues.LuV,
            CustomTags.LuV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_ZPM = createBattery(
            "zpm_battery_maxed",
            "Advanced §cZPM§r SoG Battery",
            9_600_000_000L,
            GTValues.ZPM,
            CustomTags.ZPM_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_UV = createBattery(
            "uv_battery_maxed",
            "Advanced §3UV§r SoG Battery",
            38_400_000_000L,
            GTValues.UV, CustomTags.UV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_UHV = createBattery(
            "uhv_battery_maxed",
            "Advanced §4UHV§r SoG Battery",
            208_333_333_333L,
            GTValues.UHV,
            CustomTags.UHV_BATTERIES);

    // UEV - OpV Batteries

    public static final ItemEntry<ComponentItem> BATTERY_MAXED_UEV = createBattery(
            "uev_battery_maxed",
            "Highly-Advanced §aUEV§r SoG Battery",
            5_208_333_333_333L,
            GTValues.UEV,
            UEV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MID_UEV = createBattery(
            "uev_battery_mid",
            "Primitive §aUEV§r SoG Battery",
            1_302_083_333_333L,
            GTValues.UEV,
            UEV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_UIV = createBattery(
            "uiv_battery_maxed",
            "Highly-Advanced §2UIV§r SoG Battery",
            130_208_333_333_333L,
            GTValues.UIV,
            UIV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MID_UIV = createBattery(
            "uiv_battery_mid",
            "Primitive §2UIV§r SoG Battery",
            32_552_083_333_333L,
            GTValues.UIV,
            UIV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_UXV = createBattery(
            "uxv_battery_maxed",
            "Highly-Advanced §eUXV§r SoG Battery",
            3_255_208_333_333_333L,
            GTValues.UXV,
            UXV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MID_UXV = createBattery(
            "uxv_battery_mid",
            "Primitive §eUXV§r SoG Battery",
            813_802_083_333_333L,
            GTValues.UXV,
            UXV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_OPV = createBattery(
            "opv_battery_maxed",
            "Highly-Advanced §9§lOpV§r SoG Battery",
            81_380_208_333_333_333L,
            GTValues.OpV,
            OpV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MID_OPV = createBattery(
            "opv_battery_mid",
            "Primitive §9§lOpV§r SoG Battery",
            20_345_052_083_333_333L,
            GTValues.OpV,
            OpV_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MAXED_MAX = createBattery(
            "max_battery_maxed",
            "Highly-Advanced §c§lMAX§r SoG Battery",
            1_921_535_840_178_078_292L,
            GTValues.MAX,
            MAX_BATTERIES);
    public static final ItemEntry<ComponentItem> BATTERY_MID_MAX = createBattery(
            "max_battery_mid",
            "Primitive §c§lMAX§r SoG Battery",
            480_384_001_919_519_573L,
            GTValues.MAX,
            MAX_BATTERIES);

    public static void init() {}
}
