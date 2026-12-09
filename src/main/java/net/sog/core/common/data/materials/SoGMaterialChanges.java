package net.sog.core.common.data.materials;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.DustProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.IngotProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.WireProperties;

import java.util.List;

import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static net.sog.core.common.data.SoGNewMaterialFlags.*;

public class SoGMaterialChanges {

    private static final List<Material> NANITE_MATERIALS = List.of(
            // SoG Materials
            SoGMaterials.CosmicNeutronium,

            // GTM Materials
            Aluminium,
            Americium,
            Copper,
            Cupronickel,
            Darmstadtium,
            Electrum,
            Europium,
            Gold,
            HSSS,
            Iron,
            Kanthal,
            NaquadahAlloy,
            Neodymium,
            Neutronium,
            NiobiumTitanium,
            RedAlloy,
            RhodiumPlatedPalladium,
            StainlessSteel,
            Steel,
            Tin,
            Titanium,
            Tritanium,
            Tungsten,
            TungstenSteel,
            VanadiumGallium,
            WroughtIron);

    public static void modifyMaterials() {
        for (Material material : NANITE_MATERIALS) {
            material.addFlags(
                    SOG_GENERATE_NANITES,
                    SOG_GENERATE_ULTRADENSE_PLATE);
        }

        Americium.addFlags(
                MaterialFlags.GENERATE_GEAR,
                MaterialFlags.GENERATE_SMALL_GEAR);
        Americium.setProperty(
                PropertyKey.WIRE,
                new WireProperties(GTValues.V[GTValues.UV], 4, 1, false));
        Californium.setProperty(
                PropertyKey.DUST, new DustProperty());
        Neutronium.setMaterialIconSet(
                MaterialIconSet.RADIOACTIVE);
        Neutronium.addFlags(
                MaterialFlags.GENERATE_FINE_WIRE,
                MaterialFlags.GENERATE_FOIL,
                MaterialFlags.GENERATE_RING,
                MaterialFlags.GENERATE_ROUND,
                MaterialFlags.GENERATE_GEAR,
                MaterialFlags.GENERATE_SMALL_GEAR,
                MaterialFlags.GENERATE_BOLT_SCREW,
                MaterialFlags.GENERATE_DENSE);
        Nihonium.setProperty(
                PropertyKey.DUST, new DustProperty());
        Nihonium.setProperty(
                PropertyKey.INGOT, new IngotProperty());
        PolyvinylButyral.addFlags(
                MaterialFlags.GENERATE_FOIL);
        Ruridit.setProperty(
                PropertyKey.WIRE,
                new WireProperties(GTValues.V[GTValues.LuV], 4, 1, false));
        Spessartine.addFlags(
                MaterialFlags.GENERATE_LENS);
        StainlessSteel.addFlags(
                MaterialFlags.GENERATE_DENSE);
        Thallium.setProperty(
                PropertyKey.DUST, new DustProperty());
        Thallium.setProperty(
                PropertyKey.INGOT, new IngotProperty());
        VanadiumGallium.addFlags(
                MaterialFlags.GENERATE_GEAR,
                MaterialFlags.GENERATE_SMALL_GEAR);
    }
}
