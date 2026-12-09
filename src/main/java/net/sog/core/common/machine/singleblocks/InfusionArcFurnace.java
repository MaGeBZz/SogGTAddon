package net.sog.core.common.machine.singleblocks;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.SimpleTieredMachine;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class InfusionArcFurnace {

    public static final MachineDefinition[] INFUSION_ARC_FURNACE = new MachineDefinition[GTValues.TIER_COUNT];

    static {
        int[] tiers = {
                GTValues.LV, GTValues.MV, GTValues.HV, GTValues.EV, GTValues.IV,
                GTValues.LuV, GTValues.ZPM, GTValues.UV,
                GTValues.UHV, GTValues.UEV, GTValues.UIV, GTValues.UXV
        };

        for (int tier : tiers) {
            String name = GTValues.VN[tier].toLowerCase();

            INFUSION_ARC_FURNACE[tier] = REGISTRATE
                    .machine("infusion_arc_furnace_" + name,
                            holder -> new SimpleTieredMachine(holder, tier,
                                    t -> (t == GTValues.LV ? 8 : t == GTValues.MV ? 12 : 16) * 1000))
                    .tier(tier)
                    .rotationState(RotationState.NON_Y_AXIS)
                    .recipeType(SoGRecipeTypes.INFUSION_ARC_SMELTING_RECIPES)
                    .editableUI(SimpleTieredMachine.EDITABLE_UI_CREATOR.apply(
                            sogcore.id("infusion_arc_furnace"),
                            SoGRecipeTypes.INFUSION_ARC_SMELTING_RECIPES))
                    .langValue("Infusion Arc Furnace " + GTValues.VNF[tier])
                    .workableTieredHullModel(
                            sogcore.id("block/gui/singleblocks/infusion_arc_furnace"))
                    .register();
        }
    }

    public static void init() {}
}
