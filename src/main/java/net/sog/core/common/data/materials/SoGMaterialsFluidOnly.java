package net.sog.core.common.data.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.FluidState;
import com.gregtechceu.gtceu.common.data.GTElements;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.sog.core.sogcore;

public class SoGMaterialsFluidOnly {

    public static Material DiphenylSulfone;
    public static Material DilutedDiphenylSulfone;
    public static Material Lutidine;
    public static Material CarbonDisulfide;
    public static Material Chloropyridine;
    public static Material PhosphorusTrichloride;
    public static Material PXylene;
    public static Material MXylene;
    public static Material OXylene;
    public static Material PureTrichlorosilane;
    public static Material PhosphorusOxychloride;
    public static Material Plasticizer;
    public static Material Hydrazobenzene;
    public static Material SiliconTetrachloride;
    public static Material Diiminosuccinonitrile;
    public static Material Pyrazine;
    public static Material Xylose;
    public static Material Furfural;
    public static Material HydroquinoneSolution;
    public static Material Butanediol;
    public static Material TetraethylOrthosilicate;
    public static Material Butyrolactone;
    public static Material Pyrrolidone;
    public static Material NMethylPyrrolidone;
    public static Material PyrazineDicarbonylDichloride;
    public static Material PyrophosphoricAcid;
    public static Material Fluorobenzene;
    public static Material Phosgene;
    public static Material TriphosphoricAcid;
    public static Material TetraphosphoricAcid;
    public static Material AcetoneCyanohydrin;
    public static Material PureNaquadriaFuel;
    public static Material MetaStableHyperEnrichedThoriumFuel;
    public static Material NaquadriaFuelMK2;
    public static Material NaquadriaFuelMK3;
    public static Material StabilizedEnrichedThoriumFuel;
    public static Material SBREmulsion;
    public static Material DeepWater;
    public static Material FilteredDeepWater;
    public static Material SiliconePrepolymer;
    public static Material TetrapropylammoniumBromideSolution;
    public static Material PyridineSulfateSolution;
    public static Material DiacetylBenzidine;
    public static Material DinitroDiacetylBenzidine;
    public static Material SupercriticalCarbonDioxide;
    public static Material DinitroBenzidine;
    public static Material PolyethylenePeroxideMixture;
    public static Material TetramethylthiuramdisulfideSolution;
    public static Material MercuryVapor;
    public static Material LiquidNitrogen;
    public static Material CondensedStarMatter;
    public static Material SuperfluidHelium;
    public static Material KeroseneBasedHeatingFluid;
    public static Material HeavyBenzene;
    public static Material AntioxidantComplex;
    public static Material PlasmaCrackedCoalTar;
    public static Material PyridineBases;
    public static Material CocoaOil;
    public static Material PrecursorSuspension;
    public static Material PrecursorThermalBlend;
    public static Material PlasmaCrackedLightFuel;
    public static Material PlasmaCrackedNaphtha;
    public static Material PlasmaCrackedHeavyFuel;
    public static Material BacterialDNA;
    public static Material MycenaHypsizyga;
    public static Material StropharicHypoxylon;
    public static Material RawBacterialDNA;
    public static Material OvergrownBacterialDNA;
    public static Material PanaeolusCyanescens;
    public static Material StreptomycesCoelicolor;
    public static Material PCRITS1ITS2;
    public static Material PentoseEnrichedBiomass;
    public static Material StreptomycesPeucetius;
    public static Material TaqPolymerase;
    public static Material Doxorubicin;
    public static Material Phage;
    public static Material Bacterium;
    public static Material AcidicVenusResidue;
    public static Material ResonantEssenceResidue;
    public static Material TriplatiriumSulfate;
    public static Material IonImplantedNanothermalFluid;
    public static Material PCBCoolantMk2;
    public static Material OverheatedBlaze;
    public static Material ExcitedBlazeConcentrate;
    public static Material SpatialFlux;
    public static Material StabilizedSpatialFlux;
    public static Material TemporalFluxMixture;
    public static Material StabilizedTemporalFluxMixture;
    public static Material TimeLoopedFlux;
    public static Material ReverseTemporalFlux;
    public static Material PCBCoolantMk3;
    public static Material CryogenicNeutronFlow;
    public static Material ProcessedTriplatiriumSulfate;
    public static Material TrisulfateSlurry;
    public static Material CleanedTrisulfateSlurry;
    public static Material TrisulfateSolution;
    public static Material PureTrisulfateSolution;
    public static Material TrisulfateWaste;
    public static Material CaliforniumSulfate;
    public static Material ProcessedCaliforniumSulfate;
    public static Material VeryUnstableHyperEnrichedThoriumFuel;
    public static Material HotMetaStableHyperEnrichedThoriumFuel;
    public static Material NaquadriaFuelMixtureMK2;
    public static Material HighPurityKerosene;
    public static Material WaxFreeHighPurityKerosene;
    public static Material DegenerateGluonCondensate;
    public static Material NaquadriaFuelMixtureMK3;
    public static Material NaquadriaMK1FuelWaste;
    public static Material NaquadriaMK2FuelWaste;
    public static Material MoltenSpaceTime;
    public static Material RawCosmicMatter;
    public static Material InfusedCosmicMatter;
    public static Material StabilizedRawCosmicMatter;
    public static Material CryoCompressedRawCosmicMatter;
    public static Material ShiftedCosmicMatterBase;
    public static Material NaquadriaMK3FuelWaste;
    public static Material EnrichedWitchWater;
    public static Material AcidicWitchWaterSolution;
    public static Material NitricWitchWaterSolution;
    public static Material InertLifeEssence;
    public static Material RawLifeEssence;
    public static Material ProcessedLifeEssence;
    public static Material ProcessedNaquadriaSulfate;
    public static Material AcidicProcessedNaquadriaSulfate;
    public static Material AcidicNaquadriaFuelSolution;
    public static Material ImpureNaquadriaFuel;
    public static Material PicolinicAcidSlurry;
    public static Material EnrichedNaquadriaFuelBase;
    public static Material EnrichedCarbonSlurry;
    public static Material PlasmaCrackedCarbonSlurry;
    public static Material EnrichedCarbonSolution;
    public static Material RawCarbonNanotubesSolution;
    public static Material LightlyPlasmaCrackedEnrichedNaquadriaFuelBase;
    public static Material SeverelyPlasmaCrackedEnrichedNaquadriaFuelBase;
    public static Material EnrichedNaquadahFuelWaste;
    public static Material LightNaquadriaFuel;
    public static Material TreatedLightNaquadriaFuel;
    public static Material LightNaquadriaFuelWaste;
    public static Material HeavyNaquadriaFuel;
    public static Material HeavyNaquadriaFuelWaste;
    public static Material TreatedHeavyNaquadriaFuel;
    public static Material SuperDenseNaquadriaFuel;
    public static Material TreatedSuperDenseNaquadriaFuel;
    public static Material SuperDenseHOG;
    public static Material DepletedThoriumFuel;
    public static Material UnstableEnrichedThoriumFuel;
    public static Material MixedXylenes;
    public static Material CobaltPermanganateSolution;
    public static Material TerephthalicAcidSlurry;
    public static Material SyntheticPyridineMixture;
    public static Material LightlyPlasmaCrackedUnstableEnrichedThoriumFuel;
    public static Material SeverelyPlasmaCrackedUnstableEnrichedThoriumFuel;
    public static Material WaterTolueneAzeotrope;
    public static Material UnprocessedNanothermalFluid;
    public static Material ConcentratedHeavyBrine;
    public static Material SuperConcentratedHeavyBrine;
    public static Material AcidifiedHeavyBrine;
    public static Material DepletedHeavyBrine;
    public static Material DemineralizedHeavyBrine;
    public static Material HeavySaltsWaste;
    public static Material SodiumIodideSolution;
    public static Material IodineSuspension;
    public static Material ChloropyridineSolution;
    public static Material HotStabilizedEnrichedThoriumFuel;
    public static Material PentadecanoicAcid;
    public static Material FerulicAcid;
    public static Material GlutamicAcid;
    public static Material ChlorogenicAcid;
    public static Material BiologicalCarrotGoop;
    public static Material LivingBiologicalCarrotGoop;
    public static Material PurifiedBiologicalVegetableGoop;
    public static Material CosmicMatter;
    public static Material NeopreneLatex;
    public static Material Trichlorosilane;
    public static Material Acetylene;
    public static Material Vinylacetylene;
    public static Material Chloroprene;
    public static Material DicumylPeroxide;
    public static Material CumeneHydroperoxide;
    public static Material ThionylChloride;
    public static Material Difluorobenzophenone;
    public static Material BenzenesulfonylChloride;
    public static Material DilutedNMethylPyrrolidone;
    public static Material RawPEEKSolution;
    public static Material Propionaldehyde;
    public static Material PropionicAcid;
    public static Material Propylamine;
    public static Material Isobutyramide;
    public static Material Tripropylamine;
    public static Material HydrogenBromide;
    public static Material Bromopropane;
    public static Material DilutedEthanol;
    public static Material ZSM5Solution;
    public static Material Chlorocyclopentane;
    public static Material Cyclopentadiene;
    public static Material Hexachlorocyclopentadiene;
    public static Material TerephthaloylChloride;
    public static Material PPhenylenediamine;
    public static Material PPhenylenediamineSolution;
    public static Material DegassedKevlarSolution;
    public static Material KevlarPolymerSolution;
    public static Material Triethylaluminium;
    public static Material MetaStableMoltenKevlar;
    public static Material CrudePyridine;
    public static Material OleicAcid;
    public static Material CrudeSyntheticPyridine;
    public static Material Acetaldehyde;
    public static Material DryTechnicalPyridine;
    public static Material TechnicalPyridineMixture;
    public static Material PurePyridine;
    public static Material DiethylEther;
    public static Material TwoSixBischloromagnesiopyridine;
    public static Material DipicolinylDichlorideSolution;
    public static Material DegassedZylonSolution;
    public static Material ZylonPolymerSolution;
    public static Material MetaStableMoltenZylon;
    public static Material TreatedZylonPolymerSolution;
    public static Material SilverNitrateSolution;
    public static Material TachyonCondensate;
    public static Material ExoticParticleSuspension;
    public static Material Sculk;

    public static void register() {
        Sculk = new Material.Builder(sogcore.id("sculk"))
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .register();

        ExoticParticleSuspension = new Material.Builder(sogcore.id("exotic_particle_suspension"))
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TachyonCondensate = new Material.Builder(sogcore.id("tachyon_condensate"))
                .liquid(10)
                .color(0xb519ad)
                .formula("T", true)
                .register();

        SilverNitrateSolution = new Material.Builder(sogcore.id("silver_nitrate_solution"))
                .langValue("Silver-Nitrate Solution")
                .liquid(483)
                .color(0xc1ced6)
                .components(
                        GTMaterials.Silver, 1,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 3)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TreatedZylonPolymerSolution = new Material.Builder(sogcore.id("treated_zylon_polymer_solution"))
                .langValue("Treated-Zylon Polymer Solution")
                .liquid(444)
                .color(0xc2a634)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        MetaStableMoltenZylon = new Material.Builder(sogcore.id("meta_stable_molten_zylon"))
                .langValue("Meta-Stable Molten Zylon")
                .liquid(666)
                .color(0xd1af24)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        ZylonPolymerSolution = new Material.Builder(sogcore.id("zylon_polymer_solution"))
                .liquid(453)
                .color(0x7B1FA2)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DegassedZylonSolution = new Material.Builder(sogcore.id("degassed_zylon_solution"))
                .liquid(429)
                .color(0xc96ef0)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DipicolinylDichlorideSolution = new Material.Builder(sogcore.id("dipicolinyl_dichloride_solution"))
                .liquid()
                .color(0xbf9c71)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TwoSixBischloromagnesiopyridine = new Material.Builder(sogcore.id("2_6_bischloromagnesiopyridine"))
                .langValue("2-6-Bischloromagnesiopyridine")
                .liquid()
                .color(0xF0E68C)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 3,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Magnesium, 2,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DiethylEther = new Material.Builder(sogcore.id("diethyl_ether"))
                .liquid()
                .color(0xb8420b)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        PurePyridine = new Material.Builder(sogcore.id("pure_pyridine"))
                .liquid(388)
                .color(0x9E9E9E)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TechnicalPyridineMixture = new Material.Builder(sogcore.id("technical_pyridine_mixture"))
                .liquid(473)
                .color(0xFFECB3)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DryTechnicalPyridine = new Material.Builder(sogcore.id("dry_technical_pyridine"))
                .liquid(393)
                .color(0xBCAAA4)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Acetaldehyde = new Material.Builder(sogcore.id("acetaldehyde"))
                .gas(297)
                .color(0x9e4c4c)
                .components(
                        GTMaterials.Carbon, 2,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        CrudeSyntheticPyridine = new Material.Builder(sogcore.id("crude_synthetic_pyridine"))
                .liquid(383)
                .color(0xcfc7bc)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        OleicAcid = new Material.Builder(sogcore.id("oleic_acid"))
                .liquid()
                .color(0xb8c991)
                .components(
                        GTMaterials.Carbon, 18,
                        GTMaterials.Hydrogen, 34,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        CrudePyridine = new Material.Builder(sogcore.id("crude_pyridine"))
                .liquid(383)
                .color(0xE0E0E0)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        MetaStableMoltenKevlar = new Material.Builder(sogcore.id("meta_stable_molten_kevlar"))
                .langValue("Meta-Stable Molten Kevlar")
                .liquid(666)
                .color(0xd6d93d)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Triethylaluminium = new Material.Builder(sogcore.id("triethylaluminium"))
                .liquid(390)
                .color(0x807745)
                .components(
                        GTMaterials.Aluminium, 1,
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 15)
                .formula("Al(C₂H₅)₃", true)
                .register();

        KevlarPolymerSolution = new Material.Builder(sogcore.id("kevlar_polymer_solution"))
                .liquid(278)
                .color(0x7B1FA2)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DegassedKevlarSolution = new Material.Builder(sogcore.id("degassed_kevlar_solution"))
                .liquid(273)
                .color(0x7B1FA2)
                .components(
                        GTMaterials.Carbon, 14,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        PPhenylenediamineSolution = new Material.Builder(sogcore.id("p_phenylenediamine_solution"))
                .langValue("P-Phenylenediamine Solution")
                .liquid(413)
                .color(0x4A148C)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Nitrogen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        PPhenylenediamine = new Material.Builder(sogcore.id("p_phenylenediamine"))
                .langValue("P-Phenylenediamine")
                .liquid(413)
                .color(0x5409b0)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Nitrogen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        TerephthaloylChloride = new Material.Builder(sogcore.id("terephthaloyl_chloride"))
                .liquid(536)
                .color(0xFFF59D)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Hexachlorocyclopentadiene = new Material.Builder(sogcore.id("hexachlorocyclopentadiene"))
                .liquid(305)
                .color(0xe9eb7f)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Chlorine, 6)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Cyclopentadiene = new Material.Builder(sogcore.id("cyclopentadiene"))
                .liquid(312)
                .color(0xFFF8DC)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 6)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Chlorocyclopentane = new Material.Builder(sogcore.id("chlorocyclopentane"))
                .liquid(305)
                .color(0x804541)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 2,
                        GTMaterials.Chlorine, 8)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        ZSM5Solution = new Material.Builder(sogcore.id("zsm_5_solution"))
                .langValue("ZSM-5 Solution")
                .liquid(325)
                .color(0x66853e)
                .formula("Na₁₈Al₁₈Si₇₄O₁₉₂·16H₂O", true)
                .register();

        DilutedEthanol = new Material.Builder(sogcore.id("diluted_ethanol"))
                .liquid(325)
                .color(0xab7055)
                .components(
                        GTMaterials.Carbon, 2,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Bromopropane = new Material.Builder(sogcore.id("bromopropane"))
                .liquid(344)
                .color(0xFFCC80)
                .components(
                        GTMaterials.Carbon, 3,
                        GTMaterials.Hydrogen, 7,
                        GTMaterials.Bromine, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        HydrogenBromide = new Material.Builder(sogcore.id("hydrogen_bromide"))
                .gas(206)
                .color(0xeb823d)
                .components(
                        GTMaterials.Hydrogen, 1,
                        GTMaterials.Bromine, 1)
                .register();

        Tripropylamine = new Material.Builder(sogcore.id("tripropylamine"))
                .liquid(403)
                .color(0xF3E5F5)
                .components(
                        GTMaterials.Carbon, 9,
                        GTMaterials.Hydrogen, 21,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Isobutyramide = new Material.Builder(sogcore.id("isobutyramide"))
                .liquid(367)
                .color(0xe0ebb7)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 14,
                        GTMaterials.Nitrogen, 4)
                .formula("((CH₃)₂C(CN))₂N₂H₂", true)
                .register();

        Propylamine = new Material.Builder(sogcore.id("propylamine"))
                .liquid(321)
                .color(0xE1F5FE)
                .components(
                        GTMaterials.Carbon, 3,
                        GTMaterials.Hydrogen, 9,
                        GTMaterials.Nitrogen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        PropionicAcid = new Material.Builder(sogcore.id("propionic_acid"))
                .liquid(414)
                .color(0xF5F5F5)
                .components(
                        GTMaterials.Carbon, 3,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        Propionaldehyde = new Material.Builder(sogcore.id("propionaldehyde"))
                .liquid(322)
                .color(0xFFECB3)
                .components(
                        GTMaterials.Carbon, 3,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        RawPEEKSolution = new Material.Builder(sogcore.id("raw_peek_solution"))
                .langValue("Raw PEEK Solution")
                .liquid(593)
                .color(0x382a1f)
                .components(
                        GTMaterials.Carbon, 19,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Oxygen, 3)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        DilutedNMethylPyrrolidone = new Material.Builder(sogcore.id("diluted_n_methyl_pyrrolidone"))
                .langValue("Diluted N-Methyl Pyrrolidone")
                .liquid(249)
                .color(0xc0c299)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 9,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        BenzenesulfonylChloride = new Material.Builder(sogcore.id("benzenesulfonyl_chloride"))
                .liquid(291)
                .color(0xffff7a)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Chlorine, 1,
                        GTMaterials.Oxygen, 2,
                        GTMaterials.Sulfur, 1)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        Difluorobenzophenone = new Material.Builder(sogcore.id("difluorobenzophenone"))
                .liquid(593)
                .color(0xFFFF00)
                .components(
                        GTMaterials.Carbon, 13,
                        GTMaterials.Hydrogen, 8,
                        GTMaterials.Fluorine, 2,
                        GTMaterials.Oxygen, 1)
                .flags(
                        MaterialFlags.DISABLE_DECOMPOSITION)
                .register();

        ThionylChloride = new Material.Builder(sogcore.id("thionyl_chloride"))
                .liquid(349)
                .color(0xFFFFE0)
                .components(
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 1,
                        GTMaterials.Chlorine, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        CumeneHydroperoxide = new Material.Builder(sogcore.id("cumene_hydroperoxide"))
                .liquid(388)
                .color(0xFFF59D)
                .components(
                        GTMaterials.Carbon, 9,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        DicumylPeroxide = new Material.Builder(sogcore.id("dicumyl_peroxide"))
                .liquid(353)
                .color(0xF5F5F5)
                .components(
                        GTMaterials.Carbon, 18,
                        GTMaterials.Hydrogen, 22,
                        GTMaterials.Oxygen, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        Chloroprene = new Material.Builder(sogcore.id("chloroprene"))
                .liquid(332)
                .color(0xFFCC80)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Chlorine, 1)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        Vinylacetylene = new Material.Builder(sogcore.id("vinylacetylene"))
                .liquid(273)
                .color(0xFFAB91)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 4)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        Acetylene = new Material.Builder(sogcore.id("acetylene"))
                .gas(467)
                .color(0xabaaa7)
                .components(
                        GTMaterials.Carbon, 2,
                        GTMaterials.Hydrogen, 2)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        Trichlorosilane = new Material.Builder(sogcore.id("trichlorosilane"))
                .liquid(305)
                .color(0xF5F5F5)
                .components(
                        GTMaterials.Silicon, 1,
                        GTMaterials.Hydrogen, 1,
                        GTMaterials.Chlorine, 3)
                .flags(
                        MaterialFlags.DECOMPOSITION_BY_ELECTROLYZING)
                .register();

        NeopreneLatex = new Material.Builder(sogcore.id("neoprene_latex"))
                .liquid(313)
                .color(0xc2b17e)
                .register();

        CosmicMatter = new Material.Builder(sogcore.id("cosmic_matter"))
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .element(SoGElements.CosmicMatter)
                .register();

        DiphenylSulfone = new Material.Builder(sogcore.id("diphenyl_sulfone"))
                .liquid(428)
                .color(0xF5F5F5)
                .components(
                        GTMaterials.Carbon, 12,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Sulfur, 1,
                        GTMaterials.Oxygen, 2)
                .formula("(C₆H₅)₂SO₂", true)
                .register();

        DilutedDiphenylSulfone = new Material.Builder(sogcore.id("diluted_diphenyl_sulfone"))
                .liquid(428)
                .color(0xc7c5c5)
                .register();

        Lutidine = new Material.Builder(sogcore.id("lutidine"))
                .liquid(388)
                .color(0xa8bd66)
                .components(
                        GTMaterials.Carbon, 7,
                        GTMaterials.Hydrogen, 9,
                        GTMaterials.Nitrogen, 1)
                .register();

        CarbonDisulfide = new Material.Builder(sogcore.id("carbon_disulfide"))
                .liquid(318)
                .color(0xe0d077)
                .components(
                        GTMaterials.Carbon, 1,
                        GTMaterials.Sulfur, 2)
                .register();

        Chloropyridine = new Material.Builder(sogcore.id("chloropyridine"))
                .liquid(388)
                .color(0xd2ff1c)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Chlorine, 1,
                        GTMaterials.Nitrogen, 1)
                .register();

        PhosphorusTrichloride = new Material.Builder(sogcore.id("phosphorus_trichloride"))
                .liquid(340)
                .color(0xcf923e)
                .components(
                        GTMaterials.Phosphorus, 1,
                        GTMaterials.Chlorine, 3)
                .register();

        PXylene = new Material.Builder(sogcore.id("p_xylene"))
                .langValue("p-Xylene")
                .liquid(325)
                .color(0xfffcd9)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 10)
                .register();

        MXylene = new Material.Builder(sogcore.id("m_xylene"))
                .langValue("m-Xylene")
                .liquid(325)
                .color(0xfffcd9)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 10)
                .register();

        OXylene = new Material.Builder(sogcore.id("o_xylene"))
                .langValue("o-Xylene")
                .liquid(325)
                .color(0xfffcd9)
                .components(
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 10)
                .register();

        PureTrichlorosilane = new Material.Builder(sogcore.id("pure_trichlorosilane"))
                .liquid(305)
                .color(0xFFFFFF)
                .components(
                        GTMaterials.Silicon, 1,
                        GTMaterials.Hydrogen, 1,
                        GTMaterials.Chlorine, 3)
                .register();

        PhosphorusOxychloride = new Material.Builder(sogcore.id("phosphorus_oxychloride"))
                .liquid(370)
                .color(0xbae340)
                .components(
                        GTMaterials.Phosphorus, 1,
                        GTMaterials.Oxygen, 1,
                        GTMaterials.Chlorine, 3)
                .register();

        Plasticizer = new Material.Builder(sogcore.id("plasticizer"))
                .liquid(393)
                .color(0xFFF59D)
                .components(
                        GTMaterials.Carbon, 12,
                        GTMaterials.Hydrogen, 22,
                        GTMaterials.Oxygen, 4)
                .register();

        Hydrazobenzene = new Material.Builder(sogcore.id("hydrazobenzene"))
                .liquid(399)
                .color(0xFFD700)
                .components(
                        GTMaterials.Carbon, 12,
                        GTMaterials.Hydrogen, 12,
                        GTMaterials.Nitrogen, 2)
                .register();

        SiliconTetrachloride = new Material.Builder(sogcore.id("silicon_tetrachloride"))
                .liquid(330)
                .color(0x9d82b8)
                .components(
                        GTMaterials.Silicon, 1,
                        GTMaterials.Chlorine, 4)
                .register();

        Diiminosuccinonitrile = new Material.Builder(sogcore.id("diiminosuccinonitrile"))
                .liquid()
                .color(0x37496b)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 2,
                        GTMaterials.Nitrogen, 4)
                .register();

        Pyrazine = new Material.Builder(sogcore.id("pyrazine"))
                .liquid(327)
                .color(0x657799)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Nitrogen, 2)
                .register();

        Xylose = new Material.Builder(sogcore.id("xylose"))
                .liquid()
                .color(0x82c282)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Oxygen, 5)
                .register();

        Furfural = new Material.Builder(sogcore.id("furfural"))
                .liquid(400)
                .color(0x706754)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Oxygen, 2)
                .register();

        HydroquinoneSolution = new Material.Builder(sogcore.id("hydroquinone_solution"))
                .liquid(333)
                .color(0x880E4F)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 2)
                .register();

        Butanediol = new Material.Builder(sogcore.id("butanediol"))
                .liquid(293)
                .color(0xa8b59a)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 10,
                        GTMaterials.Oxygen, 2)
                .register();

        TetraethylOrthosilicate = new Material.Builder(sogcore.id("tetraethyl_orthosilicate"))
                .liquid(334)
                .color(0x9bccb3)
                .components(
                        GTMaterials.Silicon, 1,
                        GTMaterials.Carbon, 8,
                        GTMaterials.Hydrogen, 20,
                        GTMaterials.Oxygen, 4)
                .register();

        Butyrolactone = new Material.Builder(sogcore.id("butyrolactone"))
                .liquid(229)
                .color(0xe8edcc)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Oxygen, 2)
                .register();

        Pyrrolidone = new Material.Builder(sogcore.id("pyrrolidone"))
                .liquid(298)
                .color(0xe4f5a9)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 7,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 1)
                .register();

        NMethylPyrrolidone = new Material.Builder(sogcore.id("n_methyl_pyrrolidone"))
                .langValue("N-Methyl Pyrrolidone")
                .liquid(249)
                .color(0xf1f743)
                .components(
                        GTMaterials.Carbon, 5,
                        GTMaterials.Hydrogen, 9,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 1)
                .register();

        PyrazineDicarbonylDichloride = new Material.Builder(sogcore.id("pyrazine_dicarbonyl_dichloride"))
                .liquid()
                .color(0x82c282)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 2,
                        GTMaterials.Chlorine, 2,
                        GTMaterials.Nitrogen, 2,
                        GTMaterials.Oxygen, 2)
                .register();

        PyrophosphoricAcid = new Material.Builder(sogcore.id("pyrophosphoric_acid"))
                .liquid(313)
                .color(0xd5de35)
                .components(
                        GTMaterials.Hydrogen, 4,
                        GTMaterials.Phosphorus, 2,
                        GTMaterials.Oxygen, 7)
                .register();

        Fluorobenzene = new Material.Builder(sogcore.id("fluorobenzene"))
                .liquid(358)
                .color(0xFFFF00)
                .components(
                        GTMaterials.Carbon, 6,
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Fluorine, 1)
                .register();

        Phosgene = new Material.Builder(sogcore.id("phosgene"))
                .liquid(280)
                .color(0xE6E6FA)
                .components(
                        GTMaterials.Carbon, 1,
                        GTMaterials.Oxygen, 1,
                        GTMaterials.Chlorine, 2)
                .register();

        TriphosphoricAcid = new Material.Builder(sogcore.id("triphosphoric_acid"))
                .liquid(313)
                .color(0xfafa3e)
                .components(
                        GTMaterials.Hydrogen, 5,
                        GTMaterials.Phosphorus, 3,
                        GTMaterials.Oxygen, 10)
                .register();

        TetraphosphoricAcid = new Material.Builder(sogcore.id("tetraphosphoric_acid"))
                .liquid(313)
                .color(0xecf719)
                .components(
                        GTMaterials.Hydrogen, 6,
                        GTMaterials.Phosphorus, 4,
                        GTMaterials.Oxygen, 13)
                .register();

        AcetoneCyanohydrin = new Material.Builder(sogcore.id("acetone_cyanohydrin"))
                .liquid(367)
                .color(0xe0ebb7)
                .components(
                        GTMaterials.Carbon, 4,
                        GTMaterials.Hydrogen, 7,
                        GTMaterials.Nitrogen, 1,
                        GTMaterials.Oxygen, 1)
                .register();

        PureNaquadriaFuel = new Material.Builder(sogcore.id("pure_naquadria_fuel"))
                .liquid()
                .color(0x426148)
                .formula("*Nq↔*", true)
                .register();

        MetaStableHyperEnrichedThoriumFuel = new Material.Builder(sogcore.id("meta_stable_hyper_enriched_thorium_fuel"))
                .langValue("Meta-Stable Hyper-Enriched Thorium Fuel")
                .liquid()
                .color(0x16250d)
                .formula("*Th↔*", true)
                .register();

        NaquadriaFuelMK2 = new Material.Builder(sogcore.id("naquadria_fuel_mk2"))
                .langValue("Naquadria Fuel MK2")
                .liquid()
                .color(0x1c4525)
                .formula("*Nq↔*", true)
                .register();

        NaquadriaFuelMK3 = new Material.Builder(sogcore.id("naquadria_fuel_mk3"))
                .langValue("Naquadria Fuel MK3")
                .liquid()
                .color(0x063e13)
                .formula("*Nq↔*", true)
                .register();

        StabilizedEnrichedThoriumFuel = new Material.Builder(sogcore.id("stabilized_enriched_thorium_fuel"))
                .liquid()
                .color(0x253f17)
                .formula("*Th↔*", true)
                .register();

        SBREmulsion = new Material.Builder(sogcore.id("sbr_emulsion"))
                .langValue("SBR Emulsion")
                .liquid(353)
                .color(0xFFECB3)
                .formula("C₆H₆·C₄H₆", true)
                .register();

        DeepWater = new Material.Builder(sogcore.id("deep_water"))
                .liquid(300)
                .color(0x01076e)
                .formula("H₂O?", true)
                .register();

        FilteredDeepWater = new Material.Builder(sogcore.id("filtered_deep_water"))
                .liquid(300)
                .color(0x0e17a1)
                .formula("H₂O?", true)
                .register();

        SiliconePrepolymer = new Material.Builder(sogcore.id("silicone_prepolymer"))
                .liquid(473)
                .color(0xEEEEEE)
                .formula("(C₂H₆OSi)ₙ", true)
                .register();

        TetrapropylammoniumBromideSolution = new Material.Builder(sogcore.id("tetrapropylammonium_bromide_solution"))
                .liquid(344)
                .color(0x99914e)
                .formula("(C₃H₇)₄NBr", true)
                .register();

        PyridineSulfateSolution = new Material.Builder(sogcore.id("pyridine_sulfate_solution"))
                .liquid(333)
                .color(0xF5F5F5)
                .formula("C₅H₅N·H₂SO₄", true)
                .register();

        DiacetylBenzidine = new Material.Builder(sogcore.id("diacetyl_benzidine"))
                .liquid(533)
                .color(0xF5F5DC)
                .formula("(C₂H₄NO)₂(C₆H₄)₂", true)
                .register();

        DinitroDiacetylBenzidine = new Material.Builder(sogcore.id("dinitro_diacetyl_benzidine"))
                .liquid(518)
                .color(0xDAA520)
                .formula("(C₂H₄NO)₂(C₆H₃)₂(NO₂)₂", true)
                .register();

        SupercriticalCarbonDioxide = new Material.Builder(sogcore.id("supercritical_carbon_dioxide"))
                .liquid()
                .color(0xaed6d6)
                .formula("CO₂↔", true)
                .register();

        DinitroBenzidine = new Material.Builder(sogcore.id("dinitro_benzidine"))
                .liquid(523)
                .color(0x9C640C)
                .formula("(NH₂)₂(C₆H₃)₂(NO₂)₂", true)
                .register();

        PolyethylenePeroxideMixture = new Material.Builder(sogcore.id("polyethylene_peroxide_mixture"))
                .liquid(473)
                .color(0xE0E0E0)
                .formula("C₂H₄·C₁₈H₂₂O₂", true)
                .register();

        TetramethylthiuramdisulfideSolution = new Material.Builder(sogcore.id("tetramethylthiuramdisulfide_solution"))
                .liquid()
                .color(0xd6c565)
                .formula("(CH₃)₄(NCS₂)₂·H₂O", true)
                .register();

        MercuryVapor = new Material.Builder(sogcore.id("mercury_vapor"))
                .liquid()
                .color(0xd7d7db)
                .element(GTElements.Hg)
                .register();

        LiquidNitrogen = new Material.Builder(sogcore.id("liquid_nitrogen"))
                .liquid()
                .color(0x42d0d0)
                .element(GTElements.N)
                .register();

        CondensedStarMatter = new Material.Builder(sogcore.id("condensed_star_matter"))
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .element(SoGElements.CondensedStarMatter)
                .color(0xffffff)
                .register();

        SuperfluidHelium = new Material.Builder(sogcore.id("superfluid_helium"))
                .liquid(4)
                .color(0xe9edc2)
                .element(GTElements.He3)
                .register();

        KeroseneBasedHeatingFluid = new Material.Builder(sogcore.id("kerosene_based_heating_fluid"))
                .langValue("Kerosene-Based Heating Fluid")
                .liquid()
                .color(0xf5e967)
                .register();

        HeavyBenzene = new Material.Builder(sogcore.id("heavy_benzene"))
                .liquid()
                .color(0x0f0f0f)
                .register();

        AntioxidantComplex = new Material.Builder(sogcore.id("antioxidant_complex"))
                .liquid()
                .color(0x96473b)
                .register();

        PlasmaCrackedCoalTar = new Material.Builder(sogcore.id("plasma_cracked_coal_tar"))
                .langValue("Plasma-Cracked Coal Tar")
                .liquid(323)
                .color(0x1f1f1f)
                .register();

        PyridineBases = new Material.Builder(sogcore.id("pyridine_bases"))
                .liquid(373)
                .color(0xF5F5F5)
                .register();

        CocoaOil = new Material.Builder(sogcore.id("cocoa_oil"))
                .liquid()
                .color(0x40250f)
                .register();

        PrecursorSuspension = new Material.Builder(sogcore.id("precursor_suspension"))
                .liquid()
                .color(0x995f56)
                .register();

        PrecursorThermalBlend = new Material.Builder(sogcore.id("precursor_thermal_blend"))
                .liquid()
                .color(0x998756)
                .register();

        PlasmaCrackedLightFuel = new Material.Builder(sogcore.id("plasma_cracked_light_fuel"))
                .langValue("Plasma-Cracked Light Fuel")
                .liquid(325)
                .color(0xd6c30f)
                .register();

        PlasmaCrackedNaphtha = new Material.Builder(sogcore.id("plasma_cracked_naphtha"))
                .langValue("Plasma-Cracked Naphtha")
                .liquid(325)
                .color(0xd9cf75)
                .register();

        PlasmaCrackedHeavyFuel = new Material.Builder(sogcore.id("plasma_cracked_heavy_fuel"))
                .langValue("Plasma-Cracked Heavy Fuel")
                .liquid(325)
                .color(0xfcf6bb)
                .register();

        BacterialDNA = new Material.Builder(sogcore.id("bacterial_dna"))
                .langValue("Bacterial DNA")
                .liquid()
                .color(0xff0066)
                .register();

        MycenaHypsizyga = new Material.Builder(sogcore.id("mycena_hypsizyga"))
                .liquid()
                .color(0x00ff11)
                .register();

        StropharicHypoxylon = new Material.Builder(sogcore.id("stropharic_hypoxylon"))
                .liquid()
                .color(0x7a64f5)
                .register();

        RawBacterialDNA = new Material.Builder(sogcore.id("raw_bacterial_dna"))
                .langValue("Raw Bacterial DNA")
                .liquid()
                .color(0xf595eb)
                .register();

        OvergrownBacterialDNA = new Material.Builder(sogcore.id("overgrown_bacterial_dna"))
                .langValue("Overgrown Bacterial DNA")
                .liquid()
                .color(0x95f5d0)
                .register();

        PanaeolusCyanescens = new Material.Builder(sogcore.id("panaeolus_cyanescens"))
                .liquid()
                .color(0x3a5963)
                .register();

        StreptomycesCoelicolor = new Material.Builder(sogcore.id("streptomyces_coelicolor"))
                .liquid()
                .color(0x3a6353)
                .register();

        PCRITS1ITS2 = new Material.Builder(sogcore.id("pcr_its1_its2"))
                .langValue("PCR ITS1/ITS2")
                .liquid()
                .color(0xdb393e)
                .register();

        PentoseEnrichedBiomass = new Material.Builder(sogcore.id("pentose_enriched_biomass"))
                .langValue("Pentose-Enriched Biomass")
                .liquid()
                .color(0x5c4612)
                .register();

        StreptomycesPeucetius = new Material.Builder(sogcore.id("streptomyces_peucetius"))
                .liquid()
                .color(0xdb3962)
                .register();

        TaqPolymerase = new Material.Builder(sogcore.id("taq_polymerase"))
                .liquid()
                .color(0x082b06)
                .register();

        Doxorubicin = new Material.Builder(sogcore.id("doxorubicin"))
                .liquid()
                .color(0x062b18)
                .register();

        Phage = new Material.Builder(sogcore.id("phage"))
                .liquid()
                .color(0x148f50)
                .register();

        Bacterium = new Material.Builder(sogcore.id("bacterium"))
                .liquid()
                .color(0xe310b9)
                .register();

        AcidicVenusResidue = new Material.Builder(sogcore.id("acidic_venus_residue"))
                .liquid()
                .color(0x944e09)
                .register();

        ResonantEssenceResidue = new Material.Builder(sogcore.id("resonant_essence_residue"))
                .liquid()
                .color(0x099409)
                .register();

        TriplatiriumSulfate = new Material.Builder(sogcore.id("triplatirium_sulfate"))
                .liquid()
                .color(0xbff52a)
                .register();

        IonImplantedNanothermalFluid = new Material.Builder(sogcore.id("ion_implanted_nanothermal_fluid"))
                .langValue("Ion-Implanted Nanothermal Fluid")
                .liquid(3)
                .color(0x44dba6)
                .register();

        PCBCoolantMk2 = new Material.Builder(sogcore.id("pcb_coolant_mk2"))
                .langValue("PCB Coolant MK2")
                .liquid(2)
                .color(0x400bb3)
                .register();

        OverheatedBlaze = new Material.Builder(sogcore.id("overheated_blaze"))
                .liquid(6000)
                .color(0xdbad14)
                .register();

        ExcitedBlazeConcentrate = new Material.Builder(sogcore.id("excited_blaze_concentrate"))
                .liquid(8000)
                .color(0xe6b000)
                .register();

        SpatialFlux = new Material.Builder(sogcore.id("spatial_flux"))
                .liquid(6)
                .color(0x530691)
                .register();

        StabilizedSpatialFlux = new Material.Builder(sogcore.id("stabilized_spatial_flux"))
                .liquid(6)
                .color(0x903ad6)
                .register();

        TemporalFluxMixture = new Material.Builder(sogcore.id("temporal_flux_mixture"))
                .liquid(5)
                .color(0x34bfed)
                .register();

        StabilizedTemporalFluxMixture = new Material.Builder(sogcore.id("stabilized_temporal_flux_mixture"))
                .liquid(3)
                .color(0xd4f4ff)
                .register();

        TimeLoopedFlux = new Material.Builder(sogcore.id("time_looped_flux"))
                .langValue("Time-Looped Flux")
                .liquid(2)
                .color(0xeda8ec)
                .register();

        ReverseTemporalFlux = new Material.Builder(sogcore.id("reverse_temporal_flux"))
                .liquid(2)
                .color(0x9ade8a)
                .register();

        PCBCoolantMk3 = new Material.Builder(sogcore.id("pcb_coolant_mk3"))
                .langValue("PCB Coolant MK3")
                .liquid(1)
                .color(0xdb5a96)
                .register();

        CryogenicNeutronFlow = new Material.Builder(sogcore.id("cryogenic_neutron_flow"))
                .liquid()
                .color(0x00fff7)
                .register();

        ProcessedTriplatiriumSulfate = new Material.Builder(sogcore.id("processed_triplatirium_sulfate"))
                .liquid()
                .color(0x97ba38)
                .register();

        TrisulfateSlurry = new Material.Builder(sogcore.id("trisulfate_slurry"))
                .liquid()
                .color(0xbaa238)
                .register();

        CleanedTrisulfateSlurry = new Material.Builder(sogcore.id("cleaned_trisulfate_slurry"))
                .liquid()
                .color(0xcfbd70)
                .register();

        TrisulfateSolution = new Material.Builder(sogcore.id("trisulfate_solution"))
                .liquid()
                .color(0xa9ccc7)
                .register();

        PureTrisulfateSolution = new Material.Builder(sogcore.id("pure_trisulfate_solution"))
                .liquid()
                .color(0xc3e3de)
                .register();

        TrisulfateWaste = new Material.Builder(sogcore.id("trisulfate_waste"))
                .liquid()
                .color(0x303635)
                .register();

        CaliforniumSulfate = new Material.Builder(sogcore.id("californium_sulfate"))
                .liquid()
                .color(0x99997c)
                .register();

        ProcessedCaliforniumSulfate = new Material.Builder(sogcore.id("processed_californium_sulfate"))
                .liquid()
                .color(0x7c8799)
                .register();

        VeryUnstableHyperEnrichedThoriumFuel = new Material.Builder(
                sogcore.id("very_unstable_hyper_enriched_thorium_fuel"))
                .langValue("Very Unstable Hyper-Enriched Thorium Fuel")
                .liquid()
                .color(0x132e04)
                .register();

        HotMetaStableHyperEnrichedThoriumFuel = new Material.Builder(
                sogcore.id("hot_meta_stable_hyper_enriched_thorium_fuel"))
                .langValue("Hot Meta-Stable Hyper-Enriched Thorium Fuel")
                .liquid()
                .color(0x234d0b)
                .register();

        NaquadriaFuelMixtureMK2 = new Material.Builder(sogcore.id("naquadria_fuel_mixture_mk2"))
                .langValue("Naquadria Fuel Mixture MK2")
                .liquid()
                .color(0x4fad63)
                .register();

        HighPurityKerosene = new Material.Builder(sogcore.id("high_purity_kerosene"))
                .langValue("High-Purity Kerosene")
                .liquid()
                .color(0xe6daba)
                .register();

        WaxFreeHighPurityKerosene = new Material.Builder(sogcore.id("wax_free_high_purity_kerosene"))
                .langValue("Wax-Free High-Purity Kerosene")
                .liquid()
                .color(0xe8e0cc)
                .register();

        DegenerateGluonCondensate = new Material.Builder(sogcore.id("degenerate_gluon_condensate"))
                .liquid()
                .color(0xf7d0ed)
                .register();

        NaquadriaFuelMixtureMK3 = new Material.Builder(sogcore.id("naquadria_fuel_mixture_mk3"))
                .langValue("Naquadria Fuel Mixture MK3")
                .liquid()
                .color(0x348045)
                .register();

        NaquadriaMK1FuelWaste = new Material.Builder(sogcore.id("naquadria_mk1_fuel_waste"))
                .langValue("Naquadria MK1 Fuel Waste")
                .liquid()
                .color(0x2f4332)
                .register();

        NaquadriaMK2FuelWaste = new Material.Builder(sogcore.id("naquadria_mk2_fuel_waste"))
                .langValue("Naquadria MK2 Fuel Waste")
                .liquid()
                .color(0x2f4934)
                .register();

        MoltenSpaceTime = new Material.Builder(sogcore.id("molten_spacetime"))
                .langValue("Molten SpaceTime")
                .liquid(new FluidBuilder().state(FluidState.LIQUID).customStill())
                .color(0xffffff)
                .register();

        RawCosmicMatter = new Material.Builder(sogcore.id("raw_cosmic_matter"))
                .gas()
                .color(0x000000)
                .register();

        InfusedCosmicMatter = new Material.Builder(sogcore.id("infused_cosmic_matter"))
                .gas()
                .color(0xaeabff)
                .register();

        StabilizedRawCosmicMatter = new Material.Builder(sogcore.id("stabilized_raw_cosmic_matter"))
                .gas()
                .color(0x14004f)
                .register();

        CryoCompressedRawCosmicMatter = new Material.Builder(sogcore.id("cryo_compressed_raw_cosmic_matter"))
                .langValue("Cryo-Compressed Raw Cosmic Matter")
                .gas()
                .color(0x00224f)
                .register();

        ShiftedCosmicMatterBase = new Material.Builder(sogcore.id("shifted_cosmic_matter_base"))
                .gas()
                .color(0x020078)
                .register();

        NaquadriaMK3FuelWaste = new Material.Builder(sogcore.id("naquadria_mk3_fuel_waste"))
                .langValue("Naquadria MK3 Fuel Waste")
                .liquid()
                .color(0x769377)
                .register();

        EnrichedWitchWater = new Material.Builder(sogcore.id("enriched_witch_water"))
                .liquid()
                .color(0x6d0994)
                .register();

        AcidicWitchWaterSolution = new Material.Builder(sogcore.id("acidic_witch_water_solution"))
                .liquid()
                .color(0x8458d1)
                .register();

        NitricWitchWaterSolution = new Material.Builder(sogcore.id("nitric_witch_water_solution"))
                .liquid()
                .color(0xb5129d)
                .register();

        InertLifeEssence = new Material.Builder(sogcore.id("inert_life_essence"))
                .liquid()
                .color(0xe0bcc3)
                .register();

        RawLifeEssence = new Material.Builder(sogcore.id("raw_life_essence"))
                .liquid()
                .color(0xa8979a)
                .register();

        ProcessedLifeEssence = new Material.Builder(sogcore.id("processed_life_essence"))
                .liquid()
                .color(0xff7878)
                .register();

        ProcessedNaquadriaSulfate = new Material.Builder(sogcore.id("processed_naquadria_sulfate"))
                .liquid()
                .color(0x82ff82)
                .register();

        AcidicProcessedNaquadriaSulfate = new Material.Builder(sogcore.id("acidic_processed_naquadria_sulfate"))
                .liquid()
                .color(0xc5ff82)
                .register();

        AcidicNaquadriaFuelSolution = new Material.Builder(sogcore.id("acidic_naquadria_fuel_solution"))
                .liquid()
                .color(0xc5ff82)
                .register();

        ImpureNaquadriaFuel = new Material.Builder(sogcore.id("impure_naquadria_fuel"))
                .liquid()
                .color(0x6d9c76)
                .register();

        PicolinicAcidSlurry = new Material.Builder(sogcore.id("picolinic_acid_slurry"))
                .liquid()
                .color(0x8e5999)
                .register();

        EnrichedNaquadriaFuelBase = new Material.Builder(sogcore.id("enriched_naquadria_fuel_base"))
                .liquid()
                .color(0x4d8258)
                .register();

        EnrichedCarbonSlurry = new Material.Builder(sogcore.id("enriched_carbon_slurry"))
                .liquid(4600)
                .color(0x050505)
                .register();

        PlasmaCrackedCarbonSlurry = new Material.Builder(sogcore.id("plasma_cracked_carbon_slurry"))
                .langValue("Plasma-Cracked Carbon Slurry")
                .liquid(5000)
                .color(0x171717)
                .register();

        EnrichedCarbonSolution = new Material.Builder(sogcore.id("enriched_carbon_solution"))
                .liquid(1250)
                .color(0x242323)
                .register();

        RawCarbonNanotubesSolution = new Material.Builder(sogcore.id("raw_carbon_nanotubes_solution"))
                .liquid()
                .color(0x0d0d0d)
                .register();

        LightlyPlasmaCrackedEnrichedNaquadriaFuelBase = new Material.Builder(
                sogcore.id("lightly_plasma_cracked_enriched_naquadria_fuel_base"))
                .langValue("Lightly Plasma-Cracked Enriched Naquadria Fuel Base")
                .liquid()
                .color(0x378e49)
                .register();

        SeverelyPlasmaCrackedEnrichedNaquadriaFuelBase = new Material.Builder(
                sogcore.id("severely_plasma_cracked_enriched_naquadria_fuel_base"))
                .langValue("Severely Plasma-Cracked Enriched Naquadria Fuel Base")
                .liquid()
                .color(0x426148)
                .register();

        EnrichedNaquadahFuelWaste = new Material.Builder(sogcore.id("enriched_naquadah_fuel_waste"))
                .liquid()
                .color(0x61a870)
                .register();

        LightNaquadriaFuel = new Material.Builder(sogcore.id("light_naquadria_fuel"))
                .liquid()
                .color(0x6cd482)
                .register();

        TreatedLightNaquadriaFuel = new Material.Builder(sogcore.id("treated_light_naquadria_fuel"))
                .liquid()
                .color(0x72e389)
                .register();

        LightNaquadriaFuelWaste = new Material.Builder(sogcore.id("light_naquadria_fuel_waste"))
                .liquid()
                .color(0x72b27f)
                .register();

        HeavyNaquadriaFuel = new Material.Builder(sogcore.id("heavy_naquadria_fuel"))
                .liquid()
                .color(0x4f7958)
                .register();

        HeavyNaquadriaFuelWaste = new Material.Builder(sogcore.id("heavy_naquadria_fuel_waste"))
                .liquid()
                .color(0x415846)
                .register();

        TreatedHeavyNaquadriaFuel = new Material.Builder(sogcore.id("treated_heavy_naquadria_fuel"))
                .liquid()
                .color(0x6daa7a)
                .register();

        SuperDenseNaquadriaFuel = new Material.Builder(sogcore.id("super_dense_naquadria_fuel"))
                .langValue("Super-Dense Naquadria Fuel")
                .liquid()
                .color(0x224e2c)
                .register();

        TreatedSuperDenseNaquadriaFuel = new Material.Builder(sogcore.id("treated_super_dense_naquadria_fuel"))
                .langValue("Treated Super-Dense Naquadria Fuel")
                .liquid()
                .color(0x2d703c)
                .register();

        SuperDenseHOG = new Material.Builder(sogcore.id("super_dense_hog"))
                .langValue("Super-Dense HOG")
                .liquid()
                .color(0x9b792f)
                .register();

        DepletedThoriumFuel = new Material.Builder(sogcore.id("depleted_thorium_fuel"))
                .liquid()
                .color(0x9b792f)
                .register();

        UnstableEnrichedThoriumFuel = new Material.Builder(sogcore.id("unstable_enriched_thorium_fuel"))
                .liquid()
                .color(0x2c4022)
                .register();

        MixedXylenes = new Material.Builder(sogcore.id("mixed_xylenes"))
                .liquid(325)
                .color(0xf2f1e6)
                .register();

        CobaltPermanganateSolution = new Material.Builder(sogcore.id("cobalt_permanganate_solution"))
                .liquid()
                .color(0x8B008B)
                .register();

        TerephthalicAcidSlurry = new Material.Builder(sogcore.id("terephthalic_acid_slurry"))
                .liquid(468)
                .color(0xcbf7ad)
                .register();

        SyntheticPyridineMixture = new Material.Builder(sogcore.id("synthetic_pyridine_mixture"))
                .liquid(354)
                .color(0xbf8d49)
                .register();

        LightlyPlasmaCrackedUnstableEnrichedThoriumFuel = new Material.Builder(
                sogcore.id("lightly_plasma_cracked_unstable_enriched_thorium_fuel"))
                .langValue("Lightly Plasma-Cracked Unstable Enriched Thorium Fuel")
                .liquid()
                .color(0x2d5519)
                .register();

        SeverelyPlasmaCrackedUnstableEnrichedThoriumFuel = new Material.Builder(
                sogcore.id("severely_plasma_cracked_unstable_enriched_thorium_fuel"))
                .langValue("Severely Plasma-Cracked Unstable Enriched Thorium Fuel")
                .liquid()
                .color(0x153007)
                .register();

        WaterTolueneAzeotrope = new Material.Builder(sogcore.id("water_toluene_azeotrope"))
                .langValue("Water-Toluene Azeotrope")
                .liquid(393)
                .color(0x5e2b2b)
                .register();

        UnprocessedNanothermalFluid = new Material.Builder(sogcore.id("unprocessed_nanothermal_fluid"))
                .liquid(3)
                .color(0xb2e349)
                .register();

        ConcentratedHeavyBrine = new Material.Builder(sogcore.id("concentrated_heavy_brine"))
                .liquid(293)
                .color(0x63230a)
                .register();

        SuperConcentratedHeavyBrine = new Material.Builder(sogcore.id("super_concentrated_heavy_brine"))
                .langValue("Super-Concentrated Heavy Brine")
                .liquid(274)
                .color(0x63230a)
                .register();

        AcidifiedHeavyBrine = new Material.Builder(sogcore.id("acidified_heavy_brine"))
                .liquid(293)
                .color(0xbd4e24)
                .register();

        DepletedHeavyBrine = new Material.Builder(sogcore.id("depleted_heavy_brine"))
                .liquid(293)
                .color(0x52372d)
                .register();

        DemineralizedHeavyBrine = new Material.Builder(sogcore.id("demineralized_heavy_brine"))
                .liquid(293)
                .color(0x362b28)
                .register();

        HeavySaltsWaste = new Material.Builder(sogcore.id("heavy_salts_waste"))
                .liquid(293)
                .color(0x262b09)
                .register();

        SodiumIodideSolution = new Material.Builder(sogcore.id("sodium_iodide_solution"))
                .liquid(293)
                .color(0x3a0f96)
                .register();

        IodineSuspension = new Material.Builder(sogcore.id("iodine_suspension"))
                .liquid(293)
                .color(0x3f2675)
                .register();

        ChloropyridineSolution = new Material.Builder(sogcore.id("chloropyridine_solution"))
                .liquid(388)
                .color(0x867e8c)
                .register();

        HotStabilizedEnrichedThoriumFuel = new Material.Builder(sogcore.id("hot_stabilized_enriched_thorium_fuel"))
                .liquid()
                .color(0x1b350e)
                .register();

        PentadecanoicAcid = new Material.Builder(sogcore.id("pentadecanoic_acid"))
                .fluid()
                .color(0xd3d3d3)
                .register();

        FerulicAcid = new Material.Builder(sogcore.id("ferulic_acid"))
                .fluid()
                .color(0xffffff)
                .register();

        GlutamicAcid = new Material.Builder(sogcore.id("glutamic_acid"))
                .fluid()
                .color(0xffffff)
                .register();

        ChlorogenicAcid = new Material.Builder(sogcore.id("chlorogenic_acid"))
                .fluid()
                .color(0xf9defd)
                .register();

        BiologicalCarrotGoop = new Material.Builder(sogcore.id("biological_carrot_goop"))
                .fluid()
                .color(0xffd580)
                .register();

        LivingBiologicalCarrotGoop = new Material.Builder(sogcore.id("living_biological_carrot_goop"))
                .fluid()
                .color(0xffd580)
                .register();

        PurifiedBiologicalVegetableGoop = new Material.Builder(sogcore.id("purified_biological_vegetable_goop"))
                .fluid()
                .color(0xd3d3d3)
                .register();
    }
}
