package net.sog.core.common.blocks;

import com.gregtechceu.gtceu.api.block.ActiveBlock;

import net.sog.core.common.data.helper.SoGBlockBuilders;

import com.tterrag.registrate.util.entry.BlockEntry;

public class SoGActiveCasings {

    public static BlockEntry<ActiveBlock> STEEL_CRUSHING_WHEELS;
    public static BlockEntry<ActiveBlock> ULTIMATE_ENGINE_INTAKE_CASING;
    public static BlockEntry<ActiveBlock> ORBITAL_SOLAR_CASING;

    public static void init() {
        STEEL_CRUSHING_WHEELS = SoGBlockBuilders.createActiveCasing(
                "steel_crushing_wheels",
                "Steel Crushing Wheels",
                "block/active_casings/steel_crushing_wheels");

        ULTIMATE_ENGINE_INTAKE_CASING = SoGBlockBuilders.createActiveCasing(
                "ultimate_engine_intake_casing",
                "Ultimate Engine Intake Casing",
                "block/active_casings/machine_casing_ultimate_engine_intake");

        ORBITAL_SOLAR_CASING = SoGBlockBuilders.createActiveCasing(
                "orbital_solar_casing",
                "Orbital Solar Casing",
                "block/active_casings/orbital_solar_casing");
    }
}
