package net.sog.core.mixin.gtm_changes;

import com.gregtechceu.gtceu.common.block.BatteryBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = BatteryBlock.BatteryPartType.class, remap = false)
public abstract class UHVUltimateCapacitorCapacity {

    private static final long UHV_ULTIMATE_CAPACITOR_CAPACITY = 250_000_000_000L;

    @ModifyConstant(
                    method = "<clinit>",
                    constant = @Constant(longValue = Long.MAX_VALUE),
                    require = 1)
    private static long sog$changeUhvUltimateBatteryCapacity(long original) {
        return UHV_ULTIMATE_CAPACITOR_CAPACITY;
    }
}
