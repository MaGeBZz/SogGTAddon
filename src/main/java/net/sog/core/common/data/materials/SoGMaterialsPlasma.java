package net.sog.core.common.data.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.FluidState;
import com.gregtechceu.gtceu.common.data.GTElements;

import net.sog.core.sogcore;

public class SoGMaterialsPlasma {

    public static Material HyperIonizedHeliumPlasma;
    public static Material TungstenPlasma;
    public static Material Plutonium239Plasma;
    public static Material IridiumPlasma;
    public static Material OsmiumPlasma;
    public static Material HydrogenPlasma;
    public static Material NeonPlasma;
    public static Material NaquadriaMK1Plasma;
    public static Material NaquadriaMk2Plasma;
    public static Material NaquadriaMk3Plasma;
    public static Material ThoriumPlasma;
    public static Material HyperchargedNebularPlasma;
    public static Material HighEntropyNeptuniumPlasma;
    public static Material SupercriticalCaliforniumPlasma;
    public static Material HyperchargedOganessonPlasma;
    public static Material HyperchargedNihoniumPlasma;
    public static Material StabilizedNaquadriaPlasma;
    public static Material AstralFluxPlasma;
    public static Material NeutronFluxPlasma;
    public static Material CrudeAstralFluxPlasma;
    public static Material ReactableFissionedMatterPlasma;
    public static Material DecayStabilizedPlasma;
    public static Material PlasmaTemperedCosmicMatterBasePlasma;
    public static Material HyperDenseCosmicMatterBasePlasma;
    public static Material RefinedCosmicMatterPlasma;
    public static Material QuarkGluonPlasma;
    public static Material AstralSpaceTimePlasma;

    public static void register() {
        HyperIonizedHeliumPlasma = new Material.Builder(sogcore.id("hyper_ionized_helium"))
                .langValue("Hyper-Ionized Helium")
                .plasma()
                .color(0xfff2ab)
                .formula("He⁺", true)
                .register();

        TungstenPlasma = new Material.Builder(sogcore.id("tungsten"))
                .plasma()
                .color(0x1f1d1d)
                .element(GTElements.W)
                .register();

        Plutonium239Plasma = new Material.Builder(sogcore.id("plutonium_239"))
                .langValue("Plutonium 239")
                .plasma()
                .color(0xff0000)
                .element(GTElements.Pu239)
                .register();

        IridiumPlasma = new Material.Builder(sogcore.id("iridium"))
                .plasma()
                .color(0x45f7e0)
                .element(GTElements.Ir)
                .register();

        OsmiumPlasma = new Material.Builder(sogcore.id("osmium"))
                .plasma()
                .color(0x132ec2)
                .element(GTElements.Os)
                .register();

        HydrogenPlasma = new Material.Builder(sogcore.id("hydrogen"))
                .plasma()
                .color(0x0a1afa)
                .element(GTElements.H)
                .register();

        NeonPlasma = new Material.Builder(sogcore.id("neon"))
                .plasma()
                .color(0xffc7cb)
                .element(GTElements.Ne)
                .register();

        NaquadriaMK1Plasma = new Material.Builder(sogcore.id("naquadria_mk1"))
                .langValue("Naquadria MK1")
                .plasma()
                .color(0x426148)
                .element(GTElements.Nq2)
                .register();

        NaquadriaMk2Plasma = new Material.Builder(sogcore.id("naquadria_mk2"))
                .langValue("Naquadria MK2")
                .plasma()
                .color(0x5e8866)
                .element(GTElements.Nq2)
                .register();

        NaquadriaMk3Plasma = new Material.Builder(sogcore.id("naquadria_mk3"))
                .langValue("Naquadria MK3")
                .plasma()
                .color(0x87bf92)
                .element(GTElements.Nq2)
                .register();

        ThoriumPlasma = new Material.Builder(sogcore.id("thorium"))
                .plasma()
                .color(0x09170c)
                .element(GTElements.Th)
                .register();

        HyperchargedNebularPlasma = new Material.Builder(sogcore.id("hypercharged_nebular"))
                .plasma()
                .color(0x1c03fc)
                .register();

        HighEntropyNeptuniumPlasma = new Material.Builder(sogcore.id("high_entropy_neptunium"))
                .langValue("High-Entropy Neptunium")
                .plasma()
                .color(0x03a1fc)
                .element(GTElements.Np)
                .register();

        SupercriticalCaliforniumPlasma = new Material.Builder(sogcore.id("supercritical_californium"))
                .plasma()
                .color(0xffffff)
                .element(GTElements.Cf)
                .register();

        HyperchargedOganessonPlasma = new Material.Builder(sogcore.id("hypercharged_oganesson"))
                .plasma()
                .color(0xa39672)
                .element(GTElements.Og)
                .register();

        HyperchargedNihoniumPlasma = new Material.Builder(sogcore.id("hypercharged_nihonium"))
                .plasma()
                .color(0x84a1e8)
                .element(GTElements.Nh)
                .register();

        StabilizedNaquadriaPlasma = new Material.Builder(sogcore.id("stabilized_naquadria"))
                .plasma(5000)
                .color(0x43b574)
                .element(GTElements.Nq2)
                .register();

        AstralFluxPlasma = new Material.Builder(sogcore.id("astral_flux"))
                .plasma()
                .color(0x4000ff)
                .element(SoGElements.AstralFlux)
                .register();

        NeutronFluxPlasma = new Material.Builder(sogcore.id("neutron_flux"))
                .plasma()
                .color(0xdefff7)
                .register();

        CrudeAstralFluxPlasma = new Material.Builder(sogcore.id("crude_astral_flux"))
                .plasma()
                .color(0x2c00ad)
                .register();

        ReactableFissionedMatterPlasma = new Material.Builder(sogcore.id("reactable_fissioned_matter"))
                .plasma()
                .color(0x270a4d)
                .register();

        DecayStabilizedPlasma = new Material.Builder(sogcore.id("decay_stabilized"))
                .langValue("Decay-Stabilized")
                .plasma()
                .color(0x23195e)
                .register();

        PlasmaTemperedCosmicMatterBasePlasma = new Material.Builder(sogcore.id("plasma_tempered_cosmic_matter_base"))
                .langValue("Plasma-Tempered Cosmic Matter Base")
                .plasma()
                .color(0x060040)
                .register();

        HyperDenseCosmicMatterBasePlasma = new Material.Builder(sogcore.id("hyper_dense_cosmic_matter_base"))
                .langValue("Hyper-Dense Cosmic Matter Base")
                .plasma()
                .color(0x020012)
                .register();

        RefinedCosmicMatterPlasma = new Material.Builder(sogcore.id("refined_cosmic_matter"))
                .plasma()
                .color(0x1c00ff)
                .register();

        QuarkGluonPlasma = new Material.Builder(sogcore.id("quark_gluon"))
                .langValue("Quark-Gluon")
                .plasma()
                .color(0xc7cdcdd)
                .register();

        AstralSpaceTimePlasma = new Material.Builder(sogcore.id("astral_spacetime"))
                .langValue("Astral SpaceTime")
                .plasma(new FluidBuilder().state(FluidState.PLASMA).customStill())
                // .components(
                // SoGMaterialsPlasma.AstralFlux, 1,
                // SoGElements.SpaceTime, 1
                // )
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();
    }
}
