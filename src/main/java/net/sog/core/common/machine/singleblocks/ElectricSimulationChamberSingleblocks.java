package net.sog.core.common.machine.singleblocks;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.SimpleTieredMachine;

import net.sog.core.common.data.SoGRecipeTypes;
import net.sog.core.sogcore;

import static net.sog.core.common.registry.SoGRegistration.REGISTRATE;

public class ElectricSimulationChamberSingleblocks {

    public static final MachineDefinition[] ELECTRIC_SIMULATION_CHAMBER = new MachineDefinition[GTValues.TIER_COUNT];

    static {
        int[] tiers = {
                GTValues.LV, GTValues.MV, GTValues.HV, GTValues.EV, GTValues.IV,
                GTValues.LuV, GTValues.ZPM, GTValues.UV,
                GTValues.UHV, GTValues.UEV, GTValues.UIV, GTValues.UXV
        };

        for (int tier : tiers) {
            String name = GTValues.VN[tier].toLowerCase();

            ELECTRIC_SIMULATION_CHAMBER[tier] = REGISTRATE
                    .machine("electric_simulation_chamber_" + name,
                            holder -> new SimpleTieredMachine(holder, tier,
                                    t -> (t == GTValues.LV ? 8 : t == GTValues.MV ? 12 : 16) * 1000))
                    .tier(tier)
                    .rotationState(RotationState.NON_Y_AXIS)
                    .recipeType(SoGRecipeTypes.ELECTRIC_SIMULATION_CHAMBER_RECIPES)
                    .editableUI(SimpleTieredMachine.EDITABLE_UI_CREATOR.apply(
                            sogcore.id("electric_simulation_chamber"),
                            SoGRecipeTypes.ELECTRIC_SIMULATION_CHAMBER_RECIPES))
                    .langValue("Electric Simulation Chamber " + GTValues.VNF[tier])
                    .workableTieredHullModel(
                            sogcore.id("block/gui/singleblocks/electric_simulation_chamber"))
                    .register();
        }
    }

    public static void init() {}
}
