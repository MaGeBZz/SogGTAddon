package net.sog.core.common.data.materials;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.BlastProperty;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.FluidState;
import com.gregtechceu.gtceu.common.data.GTElements;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.sog.core.sogcore;

public class SoGMaterials {

    public static Material Infinity;
    public static Material StarMatter;
    public static Material CrystalMatrix;
    public static Material SpaceTime;
    public static Material InfinityCatalyst;
    public static Material AtomicAlloy;
    public static Material CosmicNeutronium;
    public static Material Universium;
    public static Material StellarMatterPlasma;
    public static Material PureCosmicMatter;
    public static Material Eternity;
    public static Material ChronoInfinityAlloy;
    public static Material SolarEclipseAlloy;
    public static Material SolarRadiationAlloy;
    public static Material ProtoMatter;
    public static Material ResonantEssence;
    public static Material Teslarium;
    public static Material Kaemite;
    public static Material Hypoxylon;
    public static Material Antimatter;
    public static Material CosmicTungsten;
    public static Material CosmicTitanium;
    public static Material CosmicIridium;
    public static Material CosmicOsmium;
    public static Material Draconium;
    public static Material AwakenedDraconium;
    public static Material Chaos;
    public static Material Chronon;
    public static Material SynchronizedChronon;
    public static Material CleanedCalifornium;
    public static Material Triplatirium235;
    public static Material HeavyDutyAlloy;
    public static Material ModifiedHeavyDutyAlloy;
    public static Material AdvancedHeavyDutyAlloy;
    public static Material CosmicDutyAlloy;
    public static Material MixedAlloy;
    public static Material EnergizedSuperconductor;
    public static Material HSCSuperconductor;
    public static Material PlatiumSuperconductor;
    public static Material TilrunumSuperconductor;
    public static Material CrystalSuperconductor;
    public static Material Californite;
    public static Material StabilizedIridium;
    public static Material MagneticStabilizedIridium;
    public static Material ResonantNaquadah;
    public static Material NeutronicChromite;
    public static Material RadiumInfusedLead;
    public static Material Neoprene;
    public static Material RawNeoprene;
    public static Material XLPE;
    public static Material PEEK;
    public static Material CarbonNanotubes;
    public static Material Kevlar;
    public static Material Zylon;
    public static Material SodiumAcetate;
    public static Material CalciumCarbide;
    public static Material CuprousChloride;
    public static Material ThermalTreatedXLPE;
    public static Material AntimonyPentafluoride;
    public static Material AluminiumChloride;
    public static Material BenzenesulfonicAcid;
    public static Material PurifiedDifluorobenzophenone;
    public static Material IronSulfate;
    public static Material Hydroquinone;
    public static Material Butynediol;
    public static Material Butenediol;
    public static Material RawPEEK;
    public static Material CarbonNanotubesDopedAluminiumChloride;
    public static Material WetCarbonNanotubes;
    public static Material IodideLoadedResin;
    public static Material Alumina;
    public static Material CobaltAluminaCatalyst;
    public static Material ActivatedCobaltAluminaCatalyst;
    public static Material NickelBromide;
    public static Material ManganeseSulfate;
    public static Material ManganeseCarbonate;
    public static Material ManganeseAcetate;
    public static Material SodiumCyanide;
    public static Material HydrazineSulfate;
    public static Material AzoIsobutyronitrile;
    public static Material CrudeTetrapropylammoniumBromide;
    public static Material TetrapropylammoniumBromide;
    public static Material SodiumAluminate;
    public static Material ZSM5;
    public static Material SodiumHypochlorite;
    public static Material Endosulfate;
    public static Material BariumChloride;
    public static Material PotassiumManganate;
    public static Material BariumManganate;
    public static Material BariumPermanganate;
    public static Material BariumSulfate;
    public static Material CobaltSulfate;
    public static Material CobaltPermanganate;
    public static Material CrudeTerephthalicAcid;
    public static Material TerephthalicAcid;
    public static Material CopperSulfate;
    public static Material HydroAmmoniaCopperChromate;
    public static Material AmmoniumSulfate;
    public static Material CopperChromite;
    public static Material PNitroaniline;
    public static Material SodiumDimethyldithiocarbamate;
    public static Material Tetramethylthiuramdisulfide;
    public static Material StearicAcid;
    public static Material Picoline;
    public static Material Dichloropyridine;
    public static Material MagnesiumPyridineTwoSixDicarboxylate;
    public static Material PotassiumPermanganate;
    public static Material PotassiumDipicolinate;
    public static Material PicolinicAcid;
    public static Material DipicolinicAcid;
    public static Material PhosphorusPentachloride;
    public static Material DipicolinylDichloride;
    public static Material FumaricAcid;
    public static Material PyrazineDicarboxylicAcid;
    public static Material NanoDiamond;
    public static Material ActivatedNanoDiamond;
    public static Material NanoReinforcedSilver;
    public static Material SodiumIodide;
    public static Material SodiumIodate;
    public static Material ThalliumIodide;
    public static Material ThalliumDopedSodiumIodine;
    public static Material AromaticByproduct;
    public static Material ParaffinWax;
    public static Material FluoropolymerSolution;
    public static Material ThermalConductivityAdditive;
    public static Material RefinedThermalBlend;
    public static Material QuantumActivatedThermalBlend;
    public static Material AnnihilationResidue;
    public static Material TemporallyChargedSilicon;
    public static Material ExoticCondensate;
    public static Material RefinedExoticCondensate;
    public static Material WitchSteel;

    public static void register() {
        WitchSteel = new Material.Builder(sogcore.id("witch_steel"))
                .ingot().liquid()
                .color(0xA855F7)
                .secondaryColor(0x6325B8)
                .iconSet(MaterialIconSet.SHINY)
                .blastTemp(1650, BlastProperty.GasTier.LOW, 32, 200)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE)
                .register();

        Infinity = new Material.Builder(sogcore.id("infinity"))
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.Infinity)
                .iconSet(SoGMaterialIconSets.Infinity)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE)
                .register();

        StarMatter = new Material.Builder(sogcore.id("star_matter"))
                .ingot().liquid()
                .color(0x0059ff)
                .element(SoGElements.StarMatter)
                .cableProperties(GTValues.V[GTValues.IV], 128, 0, true)
                .register();

        CrystalMatrix = new Material.Builder(sogcore.id("crystal_matrix"))
                .ingot().liquid()
                .color(0x66ffff)
                .element(SoGElements.CrystalMatrix)
                .iconSet(MaterialIconSet.SHINY)
                .cableProperties(GTValues.V[GTValues.UHV], 512, 0, true)
                .fluidPipeProperties(100000, 64000, true, true, true, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR)
                .register();

        SpaceTime = new Material.Builder(sogcore.id("spacetime"))
                .langValue("SpaceTime")
                .ingot()
                .color(0xffffff)
                .element(SoGElements.SpaceTime)
                .iconSet(SoGMaterialIconSets.SpaceTime)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.PHOSPHORESCENT)
                .register();

        InfinityCatalyst = new Material.Builder(sogcore.id("infinity_catalyst"))
                .dust()
                .color(0xffffff)
                .ore(1, 1, false)
                .element(SoGElements.Infinity)
                .iconSet(SoGMaterialIconSets.InfinityCatalyst)
                .register();

        AtomicAlloy = new Material.Builder(sogcore.id("atomic_alloy"))
                .ingot()
                .color(0x513499)
                .components(
                        GTMaterials.Californium, 14,
                        GTMaterials.Uranium235, 1,
                        // Is Uranium 238 = normal Uranium?
                        GTMaterials.Uranium238, 1,
                        GTMaterials.Platinum, 3,
                        GTMaterials.Duranium, 1)
                .formula("Cf₇(Tr₂₃₅(U₂₃₅UPt₃Dr))₀.₅₀", true)
                .iconSet(MaterialIconSet.BRIGHT)
                .blastTemp(10800)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.NO_SMELTING)
                .register();

        CosmicNeutronium = new Material.Builder(sogcore.id("cosmic_neutronium"))
                .ingot().liquid()
                .color(0x161616)
                .ore(1, 1, false)
                .element(SoGElements.CosmicNeutronium)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 2097152, 2400)
                .cableProperties(GTValues.V[GTValues.UIV], 256, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_SPRING_SMALL)
                .register();

        Universium = new Material.Builder(sogcore.id("universium"))
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.Universium)
                .iconSet(SoGMaterialIconSets.Universium)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        StellarMatterPlasma = new Material.Builder(sogcore.id("stellar_matter_plasma"))
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.StellarMatterPlasma)
                .iconSet(SoGMaterialIconSets.StellarMatterPlasma)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        PureCosmicMatter = new Material.Builder(sogcore.id("pure_cosmic_matter"))
                .ingot()
                .color(0xffffff)
                .element(SoGElements.PureCosmicMatter)
                .iconSet(SoGMaterialIconSets.PureCosmicMatter)
                .cableProperties(GTValues.V[GTValues.OpV], 256, 32, false)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        Eternity = new Material.Builder(sogcore.id("eternity"))
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.Eternity)
                .iconSet(SoGMaterialIconSets.Eternity)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        ChronoInfinityAlloy = new Material.Builder(sogcore.id("chrono_infinity_alloy"))
                .langValue("Chrono-Infinity Alloy")
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.ChronoInfinityAlloy)
                .iconSet(SoGMaterialIconSets.ChronoInfinityAlloy)
                .blastTemp(17000, BlastProperty.GasTier.HIGHEST, 536870912, 1800)
                .cableProperties(GTValues.V[GTValues.MAX], 9001, 0, true)
                .flags(
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_SPRING_SMALL,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        SolarEclipseAlloy = new Material.Builder(sogcore.id("solar_eclipse_alloy"))
                .langValue("Solar-Eclipse Alloy")
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .element(SoGElements.SolarEclipseAlloy)
                .iconSet(SoGMaterialIconSets.SolarEclipseAlloy)
                .blastTemp(13500, BlastProperty.GasTier.HIGHEST, 1966080, 3400)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        SolarRadiationAlloy = new Material.Builder(sogcore.id("solar_radiation_alloy"))
                .langValue("Solar-Radiation Alloy")
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .element(SoGElements.SolarRadiationAlloy)
                .iconSet(SoGMaterialIconSets.SolarRadiationAlloy)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        ProtoMatter = new Material.Builder(sogcore.id("proto_matter"))
                .ingot()
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .element(SoGElements.ProtoMatter)
                .iconSet(SoGMaterialIconSets.ProtoMatter)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        ResonantEssence = new Material.Builder(sogcore.id("resonant_essence"))
                .ingot().liquid()
                .color(0x8ceb34)
                .ore(1, 1, false)
                .element(SoGElements.ResonantEssence)
                .iconSet(MaterialIconSet.BRIGHT)
                .blastTemp(12000)
                .cableProperties(GTValues.V[GTValues.UEV], 512, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW)
                .register();

        Teslarium = new Material.Builder(sogcore.id("teslarium"))
                .ingot()
                .color(0x4800bd)
                .element(SoGElements.Teslarium)
                .iconSet(MaterialIconSet.SHINY)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE)
                .register();

        Kaemite = new Material.Builder(sogcore.id("kaemite"))
                .ingot().liquid()
                .color(0x00cfff)
                .ore(1, 1, false)
                .element(SoGElements.Kaemite)
                .iconSet(MaterialIconSet.METALLIC)
                .cableProperties(GTValues.V[GTValues.UEV], 128, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        Hypoxylon = new Material.Builder(sogcore.id("hypoxylon"))
                .ingot().liquid()
                .color(0x7c65fc)
                .element(SoGElements.Hypoxylon)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.UXV], 256, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.NO_ORE_SMELTING)
                .register();

        Antimatter = new Material.Builder(sogcore.id("antimatter"))
                .ingot().liquid()
                .color(0x8f34eb)
                .element(SoGElements.Antimatter)
                .iconSet(MaterialIconSet.METALLIC)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR)
                .register();

        CosmicTungsten = new Material.Builder(sogcore.id("cosmic_tungsten"))
                .ingot().liquid()
                .color(0x04011c)
                .ore(1, 1, false)
                .element(SoGElements.CosmicTungsten)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 8388608, 900)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_ROUND)
                .register();

        CosmicTitanium = new Material.Builder(sogcore.id("cosmic_titanium"))
                .ingot().liquid()
                .color(0x3d0245)
                .ore(1, 1, false)
                .element(SoGElements.CosmicTitanium)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 8388608, 900)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_LONG_ROD)
                .register();

        CosmicIridium = new Material.Builder(sogcore.id("cosmic_iridium"))
                .ingot().liquid()
                .color(0x016646)
                .ore(1, 1, false)
                .element(SoGElements.CosmicIridium)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 33554432, 900)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_LONG_ROD)
                .register();

        CosmicOsmium = new Material.Builder(sogcore.id("cosmic_osmium"))
                .ingot().liquid()
                .color(0x023e45)
                .ore(1, 1, false)
                .element(SoGElements.CosmicOsmium)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 8388608, 900)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND)
                .register();

        Draconium = new Material.Builder(sogcore.id("draconium"))
                .ingot().liquid()
                .color(0x7A42AE)
                .ore(1, 1, false)
                .element(SoGElements.Draconium)
                .iconSet(MaterialIconSet.METALLIC)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 2097152, 200)
                .cableProperties(GTValues.V[GTValues.UEV], 8, 4, false)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_LENS,
                        MaterialFlags.GENERATE_ROUND)
                .register();

        AwakenedDraconium = new Material.Builder(sogcore.id("awakened_draconium"))
                .ingot().liquid()
                .color(0xFF6A00)
                .ore(1, 1, false)
                .element(SoGElements.AwakenedDraconium)
                .iconSet(MaterialIconSet.SHINY)
                .blastTemp(15000, BlastProperty.GasTier.HIGHEST, 134217728, 3400)
                .cableProperties(GTValues.V[GTValues.UIV], 32, 4, false)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_SPRING_SMALL)
                .register();

        Chaos = new Material.Builder(sogcore.id("chaos"))
                .gem().liquid()
                .color(0x010005)
                .ore(1, 1, false)
                .element(SoGElements.Chaos)
                .iconSet(MaterialIconSet.DULL)
                .cableProperties(GTValues.V[GTValues.UIV], 512, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_LENS,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_SMALL_GEAR)
                .register();

        Chronon = new Material.Builder(sogcore.id("chronon"))
                .gem()
                .color(0x9be8e3)
                .ore(1, 1, false)
                .element(SoGElements.Chronon)
                .iconSet(MaterialIconSet.OPAL)
                .register();

        SynchronizedChronon = new Material.Builder(sogcore.id("synchronized_chronon"))
                .gem()
                .color(0x4de8de)
                .element(SoGElements.SynchronizedChronon)
                .formula("Cn⇄")
                .iconSet(MaterialIconSet.OPAL)
                .flags(
                        MaterialFlags.GENERATE_LENS)
                .register();

        CleanedCalifornium = new Material.Builder(sogcore.id("cleaned_californium"))
                .ingot()
                .color(0xa3b2c9)
                .element(GTElements.Cf)
                .flags(
                        MaterialFlags.GENERATE_PLATE)
                .register();

        Triplatirium235 = new Material.Builder(sogcore.id("triplatirium_235"))
                .langValue("Triplatirium-235")
                .ingot().liquid()
                .color(0x47ffaf)
                .components(
                        GTMaterials.Uranium235, 1,
                        GTMaterials.Uranium238, 1,
                        GTMaterials.Platinum, 3,
                        GTMaterials.Duranium, 1)
                .element(SoGElements.Triplatirium235)
                .formula("(Tr₂₃₅(U₂₃₅UPt₃Dr))", true)
                .iconSet(MaterialIconSet.METALLIC)
                .blastTemp(10800)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_CENTRIFUGING,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.NO_SMELTING)
                .register();

        HeavyDutyAlloy = new Material.Builder(sogcore.id("heavy_duty_alloy"))
                .langValue("Heavy-Duty Alloy")
                .ingot()
                .color(0x333e47)
                .iconSet(MaterialIconSet.METALLIC)
                .blastTemp(10000)
                .cableProperties(GTValues.V[GTValues.EV], 32, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.NO_SMELTING)
                .register();

        ModifiedHeavyDutyAlloy = new Material.Builder(sogcore.id("modified_heavy_duty_alloy"))
                .langValue("Modified Heavy-Duty Alloy")
                .ingot()
                .color(0xfbff00)
                .iconSet(MaterialIconSet.METALLIC)
                .blastTemp(10000)
                .cableProperties(GTValues.V[GTValues.LuV], 256, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.NO_SMELTING)
                .register();

        AdvancedHeavyDutyAlloy = new Material.Builder(sogcore.id("advanced_heavy_duty_alloy"))
                .langValue("Advanced Heavy-Duty Alloy")
                .ingot()
                .color(0xb2a7d4)
                .iconSet(MaterialIconSet.METALLIC)
                .blastTemp(10000)
                .cableProperties(GTValues.V[GTValues.UHV], 256, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.NO_SMELTING)
                .register();

        CosmicDutyAlloy = new Material.Builder(sogcore.id("cosmic_duty_alloy"))
                .langValue("Cosmic-Duty Alloy")
                .ingot().liquid()
                .color(0x17e0ff)
                .iconSet(MaterialIconSet.METALLIC)
                .cableProperties(GTValues.V[GTValues.OpV], 2048, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_SPRING_SMALL,
                        MaterialFlags.GENERATE_ROTOR)
                .register();

        MixedAlloy = new Material.Builder(sogcore.id("mixed_alloy"))
                .ingot()
                .color(0xe8c492)
                .iconSet(MaterialIconSet.METALLIC)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE)
                .register();

        EnergizedSuperconductor = new Material.Builder(sogcore.id("energized_superconductor"))
                .ingot()
                .color(0xffa600)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.LV], 4, 0, true)
                .register();

        HSCSuperconductor = new Material.Builder(sogcore.id("hsc_superconductor"))
                .langValue("HSC Superconductor")
                .ingot()
                .color(0x3f403d)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.MV], 8, 0, true)
                .register();

        PlatiumSuperconductor = new Material.Builder(sogcore.id("platium_superconductor"))
                .ingot()
                .color(0xff0000)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.HV], 16, 0, true)
                .register();

        TilrunumSuperconductor = new Material.Builder(sogcore.id("tilrunum_superconductor"))
                .ingot()
                .color(0xd1dced)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.EV], 32, 0, true)
                .register();

        CrystalSuperconductor = new Material.Builder(sogcore.id("crystal_superconductor"))
                .ingot()
                .color(0x6200ff)
                .iconSet(MaterialIconSet.BRIGHT)
                .cableProperties(GTValues.V[GTValues.ZPM], 256, 0, true)
                .register();

        Californite = new Material.Builder(sogcore.id("californite"))
                .ingot().liquid()
                .color(0xa0b0bd)
                .secondaryColor(0x232020)
                .components(
                        GTMaterials.Californium, 19,
                        GTMaterials.Silicon, 1,
                        GTMaterials.Iridium, 152,
                        GTMaterials.Osmium, 64,
                        GTMaterials.Chromium, 448,
                        GTMaterials.Neutronium, 288,
                        GTMaterials.Lead, 48,
                        GTMaterials.Platinum, 16,
                        GTMaterials.Radon, 8)
                .formula("Cf₁₉(Si(Ir₁₉Os₈(Nc(Cr₇Nt₄)₈)(PbR(Pb₆Pt₂Rn₁))₁)₈)", true)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_DENSE)
                .register();

        StabilizedIridium = new Material.Builder(sogcore.id("stabilized_iridium"))
                .ingot().liquid()
                .color(0x9deafa)
                .secondaryColor(0x232020)
                .components(
                        GTMaterials.Iridium, 19,
                        GTMaterials.Osmium, 8,
                        GTMaterials.Chromium, 56,
                        GTMaterials.Neutronium, 36,
                        GTMaterials.Lead, 6,
                        GTMaterials.Platinum, 2,
                        GTMaterials.Radon, 1)
                .formula("Ir₁₉Os₈(Nc(Cr₇Nt₄)₈)(PbR(Pb₆Pt₂Rn))₁)", true)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(13000, BlastProperty.GasTier.HIGHEST, 2097152, 200)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.GENERATE_GEAR)
                .register();

        MagneticStabilizedIridium = new Material.Builder(sogcore.id("magnetic_stabilized_iridium"))
                .ingot().dust()
                .color(0x9deafa)
                .secondaryColor(0x232020)
                .formula("Ir₁₉Os₈(Nc(Cr₇Nt₄)₈)(PbR(Pb₆Pt₂Rn))₁)", true)
                .iconSet(MaterialIconSet.MAGNETIC)
                .flags(
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_LONG_ROD,
                        MaterialFlags.IS_MAGNETIC)
                .register();

        ResonantNaquadah = new Material.Builder(sogcore.id("resonant_naquadah"))
                .ingot().liquid()
                .color(0x2b3d2d)
                .ore(1, 1, false)
                .element(SoGElements.ResonantNaquadah)
                .iconSet(MaterialIconSet.SHINY)
                .blastTemp(9100)
                .cableProperties(GTValues.V[GTValues.UV], 256, 0, true)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_SPRING_SMALL,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.NO_ORE_SMELTING)
                .register();

        NeutronicChromite = new Material.Builder(sogcore.id("neutronic_chromite"))
                .ingot()
                .formula("Nc(Cr₇Nt₄)", true)
                .color(0xf5c6da).secondaryColor(0x232020)
                .iconSet(MaterialIconSet.RADIOACTIVE)
                .blastTemp(10500, BlastProperty.GasTier.HIGHEST, 524288, 900)
                .components(
                        GTMaterials.Chromium, 7,
                        GTMaterials.Neutronium, 4)
                .flags(
                        MaterialFlags.GENERATE_PLATE)
                .register();

        RadiumInfusedLead = new Material.Builder(sogcore.id("radium_infused_lead"))
                .langValue("Radium-Infused Lead")
                .ingot()
                .components(
                        GTMaterials.Lead, 6,
                        GTMaterials.Platinum, 2,
                        GTMaterials.Radon, 1)
                .formula("PbR(Pb₆Pt₂Rn)", true)
                .color(0x52303e)
                .iconSet(MaterialIconSet.SHINY)
                .blastTemp(3500, BlastProperty.GasTier.HIGHEST, 2048, 900)
                .flags(
                        MaterialFlags.GENERATE_PLATE)
                .register();

        Neoprene = new Material.Builder(sogcore.id("neoprene"))
                .liquid(313).ingot().polymer()
                .color(0xFFECB3)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Chlorine, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.NO_SMELTING)
                .iconSet(MaterialIconSet.BRIGHT)
                .register();

        RawNeoprene = new Material.Builder(sogcore.id("raw_neoprene"))
                .dust()
                .color(0xFFECB3)
                .register();

        XLPE = new Material.Builder(sogcore.id("xlpe"))
                .langValue("XLPE")
                .liquid(408).ingot().polymer()
                .color(0xebeae8)
                .components(
                        GTMaterials.Carbon, 2,
                        GTMaterials.Hydrogen, 4)
                .formula("(C₂H₄)↔", true)
                .iconSet(MaterialIconSet.BRIGHT)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_RING)
                .register();

        PEEK = new Material.Builder(sogcore.id("peek"))
                .langValue("PEEK")
                .liquid(408).ingot().polymer()
                .color(0x382e27)
                .components(
                        GTMaterials.Carbon, 19,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Oxygen, 3)
                .iconSet(MaterialIconSet.BRIGHT)
                .fluidPipeProperties(
                        616, 50000, true, true, true, false)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        CarbonNanotubes = new Material.Builder(sogcore.id("carbon_nanotubes"))
                .ingot()
                .color(0x050505)
                .components(
                        GTMaterials.Carbon, 64)
                .formula("C⁺", true)
                .iconSet(MaterialIconSet.BRIGHT)
                .flags(
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_FINE_WIRE)
                .register();

        Kevlar = new Material.Builder(sogcore.id("kevlar"))
                .ingot()
                .color(0xd7d952)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .iconSet(MaterialIconSet.DULL)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_FINE_WIRE)
                .register();

        Zylon = new Material.Builder(sogcore.id("zylon"))
                .ingot()
                .color(0xd1a72a)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .iconSet(MaterialIconSet.BRIGHT)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.NO_SMELTING,
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.GENERATE_RING,
                        MaterialFlags.GENERATE_FRAME,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_FINE_WIRE)
                .register();

        SodiumAcetate = new Material.Builder(sogcore.id("sodium_acetate"))
                .dust()
                .color(0xDEDEDE)
                .components(
                        GTMaterials.Carbon, 2,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Sodium, 1,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        CalciumCarbide = new Material.Builder(sogcore.id("calcium_carbide"))
                .dust()
                .color(0x6b6a66)
                .components(
                        GTMaterials.Calcium, 1,
                        GTMaterials.Carbon, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        CuprousChloride = new Material.Builder(sogcore.id("cuprous_chloride"))
                .dust()
                .color(0x4A3C78)
                .components(
                        GTMaterials.Copper, 1,
                        GTMaterials.Chlorine, 1)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        ThermalTreatedXLPE = new Material.Builder(sogcore.id("thermal_treated_xlpe"))
                .langValue("Thermal-Treated XLPE")
                .ingot()
                .color(0xE0E0E0)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION,
                        MaterialFlags.GENERATE_PLATE)
                .register();

        AntimonyPentafluoride = new Material.Builder(sogcore.id("antimony_pentafluoride"))
                .dust()
                .color(0xE6E6FA)
                .components(
                        GTMaterials.Antimony, 1,
                        GTMaterials.Fluorine, 5)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        AluminiumChloride = new Material.Builder(sogcore.id("aluminium_chloride"))
                .dust()
                .color(0xE6E6FA)
                .components(
                        GTMaterials.Aluminium, 1,
                        GTMaterials.Chlorine, 3)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        BenzenesulfonicAcid = new Material.Builder(sogcore.id("benzenesulfonic_acid"))
                .dust()
                .color(0xE6E6FA)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 3,
                        GTMaterials.Sulfur, 1)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        PurifiedDifluorobenzophenone = new Material.Builder(sogcore.id("purified_difluorobenzophenone"))
                .dust()
                .color(0xFFEB3B)
                .components(
                        GTMaterials.Carbon, 13,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Fluorine, 2,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        IronSulfate = new Material.Builder(sogcore.id("iron_sulfate"))
                .dust()
                .color(0x94d490)
                .components(
                        GTMaterials.Iron, 1,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        Hydroquinone = new Material.Builder(sogcore.id("hydroquinone"))
                .dust()
                .color(0xed6db1)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 2)
                .register();

        Butynediol = new Material.Builder(sogcore.id("butynediol"))
                .dust()
                .color(0xd2dec5)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 2)
                .flags(MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Butenediol = new Material.Builder(sogcore.id("butenediol"))
                .dust()
                .color(0xa8b59a)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Oxygen, 2)
                .register();

        RawPEEK = new Material.Builder(sogcore.id("raw_peek"))
                .langValue("Raw PEEK")
                .dust()
                .color(0x382a1f)
                .components(
                        GTMaterials.Carbon, 19,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Oxygen, 3)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        CarbonNanotubesDopedAluminiumChloride = new Material.Builder(
                sogcore.id("carbon_nanotubes_doped_aluminium_chloride"))
                .langValue("Carbon Nanotubes-Doped Aluminium Chloride")
                .dust()
                .color(0x48666e)
                .secondaryColor(0x0e1112)
                .register();

        WetCarbonNanotubes = new Material.Builder(sogcore.id("wet_carbon_nanotubes"))
                .dust()
                .color(0x0f0f0f)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_FOIL,
                        MaterialFlags.DISABLE_MATERIAL_RECIPES)
                .register();

        IodideLoadedResin = new Material.Builder(sogcore.id("iodide_loaded_resin"))
                .langValue("Iodide-Loaded Resin")
                .ingot()
                .color(0x87752e)
                .flags(MaterialFlags.GENERATE_PLATE)
                .register();

        Alumina = new Material.Builder(sogcore.id("alumina"))
                .dust()
                .color(0xb4c6cf)
                .components(
                        GTMaterials.Aluminium, 2,
                        GTMaterials.Oxygen, 3)
                .register();

        CobaltAluminaCatalyst = new Material.Builder(sogcore.id("cobalt_alumina_catalyst"))
                .dust()
                .color(0x1152a8)
                .components(
                        GTMaterials.Aluminium, 2,
                        GTMaterials.Oxygen, 4,
                        GTMaterials.Cobalt, 1)
                .formula("CoO·Al₂O₃", true)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        ActivatedCobaltAluminaCatalyst = new Material.Builder(sogcore.id("activated_cobalt_alumina_catalyst"))
                .dust()
                .color(0x4a7f96)
                .components(
                        GTMaterials.Aluminium, 2,
                        GTMaterials.Oxygen, 4,
                        GTMaterials.Cobalt, 1)
                .formula("CoO·Al₂O₃", true)
                .register();

        NickelBromide = new Material.Builder(sogcore.id("nickel_bromide"))
                .dust()
                .color(0x2F4F4F)
                .components(
                        GTMaterials.Nickel, 5,
                        GTMaterials.Boron, 2)
                .register();

        ManganeseSulfate = new Material.Builder(sogcore.id("manganese_sulfate"))
                .dust()
                .color(0xbda0bb)
                .components(
                        GTMaterials.Manganese, 1,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        ManganeseCarbonate = new Material.Builder(sogcore.id("manganese_carbonate"))
                .dust()
                .color(0xD3D3D3)
                .components(
                        GTMaterials.Manganese, 1,
                        GTMaterials.Carbon, 1,
                        GTMaterials.Oxygen, 3)
                .register();

        ManganeseAcetate = new Material.Builder(sogcore.id("manganese_acetate"))
                .dust()
                .color(0x2F4F4F)
                .components(
                        GTMaterials.Manganese, 1,
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 3)
                .register();

        SodiumCyanide = new Material.Builder(sogcore.id("sodium_cyanide"))
                .dust()
                .color(0xe8e8e8)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Carbon, 1,
                        GTMaterials.Nitrogen, 1)
                .register();

        HydrazineSulfate = new Material.Builder(sogcore.id("hydrazine_sulfate"))
                .dust()
                .color(0xf0f0f0)
                .components(
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        AzoIsobutyronitrile = new Material.Builder(sogcore.id("azo_isobutyronitrile"))
                .langValue("Azo-Isobutyronitrile")
                .dust()
                .color(0xd0d1cd)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Nitrogen, 4)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        CrudeTetrapropylammoniumBromide = new Material.Builder(sogcore.id("crude_tetrapropylammonium_bromide"))
                .dust()
                .color(0xFFF59D)
                .components(
                        GTMaterials.Carbon, 12,
                        GTMaterials.Hydrogen, 28,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Bromine, 1)
                .formula("(C₃H₇)₄NBr", true)
                .register();

        TetrapropylammoniumBromide = new Material.Builder(sogcore.id("tetrapropylammonium_bromide"))
                .dust()
                .color(0xe0d255)
                .register();

        SodiumAluminate = new Material.Builder(sogcore.id("sodium_aluminate"))
                .dust()
                .color(0xf7f5bc)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Aluminium, 1,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        ZSM5 = new Material.Builder(sogcore.id("zsm_5"))
                .langValue("ZSM-5")
                .dust()
                .color(0x61961b)
                .formula("Na₁₈Al₁₈Si₇₄O₁₉₂·16H₂O", true)
                .register();

        SodiumHypochlorite = new Material.Builder(sogcore.id("sodium_hypochlorite"))
                .dust()
                .color(0xdedad1)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Oxygen, 1,
                        GTMaterials.Chlorine, 1)
                .register();

        Endosulfate = new Material.Builder(sogcore.id("endosulfate"))
                .dust()
                .color(0x4a391d)
                .components(
                        GTMaterials.Carbon, 9,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Chlorine, 6,
                        GTMaterials.Oxygen, 3,
                        GTMaterials.Sulfur, 1)
                .register();

        BariumChloride = new Material.Builder(sogcore.id("barium_chloride"))
                .dust()
                .color(0xededed)
                .components(
                        GTMaterials.Barium, 1,
                        GTMaterials.Chlorine, 2)
                .register();

        PotassiumManganate = new Material.Builder(sogcore.id("potassium_manganate"))
                .dust()
                .color(0x16a850)
                .components(
                        GTMaterials.Potassium, 2,
                        GTMaterials.Manganese, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        BariumManganate = new Material.Builder(sogcore.id("barium_manganate"))
                .dust()
                .color(0x004D40)
                .components(
                        GTMaterials.Barium, 1,
                        GTMaterials.Manganese, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        BariumPermanganate = new Material.Builder(sogcore.id("barium_permanganate"))
                .dust()
                .color(0x4B0082)
                .components(
                        GTMaterials.Barium, 1,
                        GTMaterials.Manganese, 2,
                        GTMaterials.Oxygen, 8)
                .register();

        BariumSulfate = new Material.Builder(sogcore.id("barium_sulfate"))
                .dust()
                .color(0xcbccc2)
                .components(
                        GTMaterials.Barium, 1,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        CobaltSulfate = new Material.Builder(sogcore.id("cobalt_sulfate"))
                .dust()
                .color(0x2F4F4F)
                .components(
                        GTMaterials.Cobalt, 1,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        CobaltPermanganate = new Material.Builder(sogcore.id("cobalt_permanganate"))
                .dust()
                .color(0x8B008B)
                .components(
                        GTMaterials.Cobalt, 1,
                        GTMaterials.Manganese, 2,
                        GTMaterials.Oxygen, 8)
                .register();

        CrudeTerephthalicAcid = new Material.Builder(sogcore.id("crude_terephthalic_acid"))
                .dust()
                .color(0xecf5e6)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 4)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TerephthalicAcid = new Material.Builder(sogcore.id("terephthalic_acid"))
                .dust()
                .color(0xF5F5F5)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 4)
                .register();

        CopperSulfate = new Material.Builder(sogcore.id("copper_sulfate"))
                .dust()
                .color(0x2828d1)
                .components(
                        GTMaterials.Copper, 1,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        HydroAmmoniaCopperChromate = new Material.Builder(sogcore.id("hydro_ammonia_copper_chromate"))
                .langValue("Hydro-Ammonia Copper Chromate")
                .dust()
                .color(0x228B22)
                .components(
                        GTMaterials.Copper, 1,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Oxygen, 5,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Chromium, 1)
                .formula("Cu(OH)NH₄CrO₄", true)
                .register();

        AmmoniumSulfate = new Material.Builder(sogcore.id("ammonium_sulfate"))
                .dust()
                .color(0xc9c9f2)
                .components(
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        CopperChromite = new Material.Builder(sogcore.id("copper_chromite"))
                .dust()
                .color(0xd4af5f)
                .components(
                        GTMaterials.Copper, 2,
                        GTMaterials.Chromium, 2,
                        GTMaterials.Oxygen, 5)
                .register();

        PNitroaniline = new Material.Builder(sogcore.id("p_nitroaniline"))
                .langValue("P-Nitroaniline")
                .dust()
                .color(0xd4af5f)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        SodiumDimethyldithiocarbamate = new Material.Builder(sogcore.id("sodium_dimethyldithiocarbamate"))
                .dust()
                .color(0xf5e484)
                .components(
                        GTMaterials.Carbon, 3,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Sulfur, 2,
                        GTMaterials.Sodium, 1)
                .formula("(CH₃)₂NCS₂Na", true)
                .register();

        Tetramethylthiuramdisulfide = new Material.Builder(sogcore.id("tetramethylthiuramdisulfide"))
                .dust()
                .color(0xe8cf41)
                .formula("(CH₃)₄(NCS₂)₂", true)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Sulfur, 4)
                .register();

        StearicAcid = new Material.Builder(sogcore.id("stearic_acid"))
                .dust()
                .color(0xdbce9c)
                .components(
                        GTMaterials.Carbon, 18,
                        GTMaterials.Hydrogen, 36,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Picoline = new Material.Builder(sogcore.id("picoline"))
                .dust()
                .color(0xa8d15c)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 7,
                        GTMaterials.Nitrogen, 1)
                .register();

        Dichloropyridine = new Material.Builder(sogcore.id("dichloropyridine"))
                .dust()
                .color(0xbdafa6)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        MagnesiumPyridineTwoSixDicarboxylate = new Material.Builder(sogcore.id("magnesium_pyridine_2_6_dicarboxylate"))
                .langValue("Magnesium Pyridine 2-6-Dicarboxylate")
                .dust()
                .color(0xc7c4a9)
                .components(
                        GTMaterials.Carbon, 7,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Magnesium, 1,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 4)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        PotassiumPermanganate = new Material.Builder(sogcore.id("potassium_permanganate"))
                .dust()
                .color(0xda12a)
                .components(
                        GTMaterials.Potassium, 1,
                        GTMaterials.Manganese, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        PotassiumDipicolinate = new Material.Builder(sogcore.id("potassium_dipicolinate"))
                .dust()
                .color(0x6b898c)
                .components(
                        GTMaterials.Carbon, 7,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Potassium, 2,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        PicolinicAcid = new Material.Builder(sogcore.id("picolinic_acid"))
                .dust()
                .color(0xb354c7)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 2)
                .register();

        DipicolinicAcid = new Material.Builder(sogcore.id("dipicolinic_acid"))
                .dust()
                .color(0xf5f5f5)
                .components(
                        GTMaterials.Carbon, 7,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 4)
                .register();

        PhosphorusPentachloride = new Material.Builder(sogcore.id("phosphorus_pentachloride"))
                .dust()
                .color(0xcee38f)
                .components(
                        GTMaterials.Phosphorus, 1,
                        GTMaterials.Chlorine, 5)
                .register();

        DipicolinylDichloride = new Material.Builder(sogcore.id("dipicolinyl_dichloride"))
                .dust()
                .color(0xdbbf9c)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 2)
                .register();

        FumaricAcid = new Material.Builder(sogcore.id("fumaric_acid"))
                .dust()
                .color(0xccd1a1)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Oxygen, 4)
                .register();

        PyrazineDicarboxylicAcid = new Material.Builder(sogcore.id("pyrazine_dicarboxylic_acid"))
                .dust()
                .color(0x82c282)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 4)
                .register();

        NanoDiamond = new Material.Builder(sogcore.id("nano_diamond"))
                .langValue("Nano-Diamond")
                .gem()
                .color(0xc2eced)
                .iconSet(MaterialIconSet.DIAMOND)
                .element(GTElements.C)
                .formula("C⁺⁺")
                .register();

        ActivatedNanoDiamond = new Material.Builder(sogcore.id("activated_nano_diamond"))
                .langValue("Activated Nano-Diamond")
                .dust()
                .color(0x59fbff)
                .iconSet(MaterialIconSet.DIAMOND)
                .element(GTElements.C)
                .formula("C⁺⁺")
                .register();

        NanoReinforcedSilver = new Material.Builder(sogcore.id("nano_reinforced_silver"))
                .langValue("Nano-Reinforced Silver")
                .dust()
                .color(0xa3a29d)
                .iconSet(MaterialIconSet.SHINY)
                .element(GTElements.Ag)
                .formula("Ag⁺")
                .register();

        SodiumIodide = new Material.Builder(sogcore.id("sodium_iodide"))
                .dust()
                .color(0x634c8a)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Iodine, 1)
                .register();

        SodiumIodate = new Material.Builder(sogcore.id("sodium_iodate"))
                .dust()
                .color(0x857999)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Iodine, 1,
                        GTMaterials.Oxygen, 3)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        ThalliumIodide = new Material.Builder(sogcore.id("thallium_iodide"))
                .dust()
                .color(0xfcf03d)
                .components(
                        GTMaterials.Thallium, 1,
                        GTMaterials.Iodine, 1)
                .register();

        ThalliumDopedSodiumIodine = new Material.Builder(sogcore.id("thallium_doped_sodium_iodine"))
                .langValue("Thallium-Doped Sodium Iodine")
                .gem()
                .color(0x585163)
                .components(
                        GTMaterials.Sodium, 1,
                        GTMaterials.Iodine, 1,
                        GTMaterials.Thallium, 1)
                .formula("NaI(Tl)", true)
                .flags(
                        MaterialFlags.GENERATE_LENS,
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        AromaticByproduct = new Material.Builder(sogcore.id("aromatic_byproduct"))
                .dust()
                .color(0x4d047a)
                .register();

        ParaffinWax = new Material.Builder(sogcore.id("paraffin_wax"))
                .dust()
                .color(0xf7dc99)
                .register();

        FluoropolymerSolution = new Material.Builder(sogcore.id("fluoropolymer_solution"))
                .dust()
                .color(0x646969)
                .register();

        ThermalConductivityAdditive = new Material.Builder(sogcore.id("thermal_conductivity_additive"))
                .langValue("Thermal-Conductivity Additive")
                .dust()
                .color(0x878701)
                .register();

        RefinedThermalBlend = new Material.Builder(sogcore.id("refined_thermal_blend"))
                .dust()
                .color(0x9c6e41)
                .register();

        QuantumActivatedThermalBlend = new Material.Builder(sogcore.id("quantum_activated_thermal_blend"))
                .langValue("Quantum-Activated Thermal Blend")
                .dust()
                .color(0xb8821f)
                .register();

        AnnihilationResidue = new Material.Builder(sogcore.id("annihilation_residue"))
                .dust()
                .color(0x4b0794)
                .register();

        TemporallyChargedSilicon = new Material.Builder(sogcore.id("temporally_charged_silicon"))
                .langValue("Temporally-Charged Silicon")
                .ingot()
                .blastTemp(17000, BlastProperty.GasTier.HIGHEST, 134217728, 900)
                .color(0xbdbbbb)
                .flags(
                        MaterialFlags.GENERATE_PLATE,
                        MaterialFlags.GENERATE_ROD,
                        MaterialFlags.GENERATE_GEAR,
                        MaterialFlags.GENERATE_FINE_WIRE,
                        MaterialFlags.GENERATE_DENSE,
                        MaterialFlags.GENERATE_ROTOR,
                        MaterialFlags.GENERATE_BOLT_SCREW,
                        MaterialFlags.GENERATE_SMALL_GEAR,
                        MaterialFlags.GENERATE_ROUND,
                        MaterialFlags.GENERATE_SPRING,
                        MaterialFlags.GENERATE_FRAME)
                .register();

        ExoticCondensate = new Material.Builder(sogcore.id("exotic_condensate"))
                .dust()
                .color(0x3b0aff)
                .register();

        RefinedExoticCondensate = new Material.Builder(sogcore.id("refined_exotic_condensate"))
                .dust()
                .color(0x3503fc)
                .register();
    }
}
