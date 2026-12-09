package net.sog.core.common.machine.singleblocks;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.SimpleTieredMachine;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ElectricExtractinator {

    public static final MachineDefinition[] ELECTRIC_EXTRACTINATOR = new MachineDefinition[GTValues.TIER_COUNT];

    static {
        int[] tiers = {
                GTValues.MV, GTValues.HV, GTValues.EV, GTValues.IV,
                GTValues.LuV, GTValues.ZPM, GTValues.UV,
                GTValues.UHV, GTValues.UEV, GTValues.UIV, GTValues.UXV
        };

        for (int tier : tiers) {
            String name = GTValues.VN[tier].toLowerCase();

            ELECTRIC_EXTRACTINATOR[tier] = REGISTRATE
                    .machine("electric_extractinator_" + name,
                            holder -> new SimpleTieredMachine(holder, tier,
                                    t -> (t <= GTValues.MV ? 3 : t == GTValues.HV ? 4 : t == GTValues.EV ? 6 : 8) *
                                            1000))
                    .tier(tier)
                    .rotationState(RotationState.NON_Y_AXIS)
                    .recipeType(SoGRecipeTypes.EXTRACTINATOR_RECIPES)
                    .editableUI(SimpleTieredMachine.EDITABLE_UI_CREATOR.apply(
                            sogcore.id("electric_extractinator"),
                            SoGRecipeTypes.EXTRACTINATOR_RECIPES))
                    .langValue("Electric Extractinator " + GTValues.VNF[tier])
                    .workableTieredHullModel(
                            sogcore.id("block/gui/singleblocks/electric_extractinator"))
                    .register();
        }
    }

    public static void init() {}
}
