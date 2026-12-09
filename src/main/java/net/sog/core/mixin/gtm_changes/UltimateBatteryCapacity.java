package net.sog.core.mixin.gtm_changes;

import com.gregtechceu.gtceu.common.data.GTItems;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = GTItems.class, remap = false)
public abstract class UltimateBatteryCapacity {

    private static final long ULTIMATE_BATTERY_CAPACITY = 52_083_333_333L;

    @ModifyConstant(
                    method = "<clinit>",
                    constant = @Constant(longValue = Long.MAX_VALUE),
                    require = 1)
    private static long sog$changeUltimateBatteryCapacity(long original) {
        return ULTIMATE_BATTERY_CAPACITY;
    }
}
