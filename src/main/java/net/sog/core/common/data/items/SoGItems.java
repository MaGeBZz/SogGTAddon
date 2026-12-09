package net.sog.core.common.data.items;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.sog.core.common.data.helper.GlowingItemHelper;
import net.sog.core.common.registry.SoGRegistration;

import com.tterrag.registrate.util.entry.ItemEntry;

import java.util.HashMap;
import java.util.Map;

import static net.sog.core.sogcore.SOG_CREATIVE_TAB;

public class SoGItems {

    private static final Map<ResourceLocation, String> ITEM_TOOLTIPS = new HashMap<>();

    static {
        SoGRegistration.REGISTRATE
                .creativeModeTab(() -> SOG_CREATIVE_TAB);
    }

    private static ItemEntry<Item> registerItem(
                                                String id,
                                                String lang,
                                                String texture) {
        return SoGRegistration.REGISTRATE
                .item(id, Item::new)
                .lang(lang)
                .model((ctx, provider) -> provider.generated(
                        ctx::getEntry,
                        ResourceLocation.parse(texture)))
                .register();
    }

    private static ItemEntry<Item> registerItemWithTooltip(
                                                           String id,
                                                           String lang,
                                                           String texture,
                                                           String tooltip) {
        ITEM_TOOLTIPS.put(
                new ResourceLocation("soggtaddon", id),
                tooltip);

        return registerItem(id, lang, texture);
    }

    private static ItemEntry<Item> registerItemWithGlow(
                                                        String id,
                                                        String lang,
                                                        String texture) {
        return SoGRegistration.REGISTRATE
                .<Item>item(id, GlowingItemHelper::new)
                .lang(lang)
                .model((ctx, provider) -> provider.generated(
                        ctx::getEntry,
                        ResourceLocation.parse(texture)))
                .register();
    }

    private static ItemEntry<Item> registerItemWithGlowAndTooltip(
                                                                  String id,
                                                                  String lang,
                                                                  String texture,
                                                                  String tooltip) {
        ITEM_TOOLTIPS.put(
                new ResourceLocation("soggtaddon", id),
                tooltip);

        return SoGRegistration.REGISTRATE
                .<Item>item(id, GlowingItemHelper::new)
                .lang(lang)
                .model((ctx, provider) -> provider.generated(
                        ctx::getEntry,
                        ResourceLocation.parse(texture)))
                .register();
    }

    public static String getTooltip(ResourceLocation itemId) {
        return ITEM_TOOLTIPS.get(itemId);
    }

    // region registerItem
    public static final ItemEntry<Item> TESLA_CRYSTAL_CLUSTER_PRIMITIVE = registerItem(
            "primitive_tesla_crystal_cluster",
            "Primitive Tesla Crystal Cluster",
            "soggtaddon:item/primitive_tesla_crystal_cluster");

    public static final ItemEntry<Item> ULV_UNIVERSAL_CIRCUIT = registerItem(
            "ulv_universal_circuit",
            "ULV Universal Circuit",
            "soggtaddon:item/universal_circuit/ulv_universal_circuit");

    public static final ItemEntry<Item> LV_UNIVERSAL_CIRCUIT = registerItem(
            "lv_universal_circuit",
            "LV Universal Circuit",
            "soggtaddon:item/universal_circuit/lv_universal_circuit");

    public static final ItemEntry<Item> MV_UNIVERSAL_CIRCUIT = registerItem(
            "mv_universal_circuit",
            "MV Universal Circuit",
            "soggtaddon:item/universal_circuit/mv_universal_circuit");

    public static final ItemEntry<Item> HV_UNIVERSAL_CIRCUIT = registerItem(
            "hv_universal_circuit",
            "HV Universal Circuit",
            "soggtaddon:item/universal_circuit/hv_universal_circuit");

    public static final ItemEntry<Item> EV_UNIVERSAL_CIRCUIT = registerItem(
            "ev_universal_circuit",
            "EV Universal Circuit",
            "soggtaddon:item/universal_circuit/ev_universal_circuit");

    public static final ItemEntry<Item> IV_UNIVERSAL_CIRCUIT = registerItem(
            "iv_universal_circuit",
            "IV Universal Circuit",
            "soggtaddon:item/universal_circuit/iv_universal_circuit");

    public static final ItemEntry<Item> LUV_UNIVERSAL_CIRCUIT = registerItem(
            "luv_universal_circuit",
            "LuV Universal Circuit",
            "soggtaddon:item/universal_circuit/luv_universal_circuit");

    public static final ItemEntry<Item> ZPM_UNIVERSAL_CIRCUIT = registerItem(
            "zpm_universal_circuit",
            "ZPM Universal Circuit",
            "soggtaddon:item/universal_circuit/zpm_universal_circuit");

    public static final ItemEntry<Item> UV_UNIVERSAL_CIRCUIT = registerItem(
            "uv_universal_circuit",
            "UV Universal Circuit",
            "soggtaddon:item/universal_circuit/uv_universal_circuit");

    public static final ItemEntry<Item> UHV_UNIVERSAL_CIRCUIT = registerItem(
            "uhv_universal_circuit",
            "UHV Universal Circuit",
            "soggtaddon:item/universal_circuit/uhv_universal_circuit");

    public static final ItemEntry<Item> UEV_UNIVERSAL_CIRCUIT = registerItem(
            "uev_universal_circuit",
            "UEV Universal Circuit",
            "soggtaddon:item/universal_circuit/uev_universal_circuit");

    public static final ItemEntry<Item> UIV_UNIVERSAL_CIRCUIT = registerItem(
            "uiv_universal_circuit",
            "UIV Universal Circuit",
            "soggtaddon:item/universal_circuit/uiv_universal_circuit");

    public static final ItemEntry<Item> UXV_UNIVERSAL_CIRCUIT = registerItem(
            "uxv_universal_circuit",
            "UXV Universal Circuit",
            "soggtaddon:item/universal_circuit/uxv_universal_circuit");

    public static final ItemEntry<Item> OPV_UNIVERSAL_CIRCUIT = registerItem(
            "opv_universal_circuit",
            "OpV Universal Circuit",
            "soggtaddon:item/universal_circuit/opv_universal_circuit");

    public static final ItemEntry<Item> HIGHLY_DRACONIZED_ENGRAVED_LAPOTRON_CHIP = registerItem(
            "highly_draconized_engraved_lapotron_chip",
            "Highly-Draconized Engraved Lapotron Chip",
            "soggtaddon:item/highly_draconized_engraved_lapotron_chip");

    public static final ItemEntry<Item> EXTREMELY_ADVANCED_SOC_WAFER = registerItem(
            "extremely_advanced_soc_wafer",
            "EaSoC Wafer",
            "soggtaddon:item/wafers/extremely_advanced_soc_wafer");

    public static final ItemEntry<Item> EXTREMELY_ADVANCED_SOC = registerItem(
            "extremely_advanced_soc",
            "EaSoC",
            "soggtaddon:item/extremely_advanced_soc");

    public static final ItemEntry<Item> MYCENA_HYPSIZYGA_DNA_SAMPLE = registerItem(
            "mycena_hypsizyga_dna_sample",
            "Mycena Hypsizyga DNA Sample",
            "soggtaddon:item/mycena_hypsizyga_dna_sample");

    public static final ItemEntry<Item> END_MINER_MODULE = registerItem(
            "end_miner_module",
            "End Miner Module",
            "soggtaddon:item/end_miner_module");

    public static final ItemEntry<Item> RAD_PRIMARY_RESONANT_PARTICLES = registerItem(
            "rad_primary_resonant_particles",
            "Rad-Primary Resonant Particles",
            "soggtaddon:item/rad_primary_resonant_particles");

    public static final ItemEntry<Item> PRIMAL_RESONANT_CORE = registerItem(
            "primal_resonant_core",
            "Primal Resonant Core",
            "soggtaddon:item/primal_resonant_core");

    public static final ItemEntry<Item> HIGHLY_RESONATIVE_SOC = registerItem(
            "highly_resonative_soc",
            "Highly-Resonative SoC",
            "soggtaddon:item/highly_resonative_soc");

    public static final ItemEntry<Item> GRAVITATIONAL_CONTAINMENT_CELL = registerItem(
            "gravitational_containment_cell",
            "Gravitational Containment Cell",
            "soggtaddon:item/gravitational_containment_cell");

    public static final ItemEntry<Item> GRAVITATIONAL_FLUCTUATION_MODULE = registerItem(
            "gravitational_fluctuation_module",
            "Gravitational Fluctuation Module",
            "soggtaddon:item/gravitational_fluctuation_module");

    public static final ItemEntry<Item> EXOTIC_MATTER = registerItem(
            "exotic_matter",
            "§5Exotic Matter",
            "soggtaddon:item/exotic_matter");

    public static final ItemEntry<Item> STABLE_MATTER = registerItem(
            "stable_matter",
            "Stable Matter",
            "soggtaddon:item/stable_matter");

    public static final ItemEntry<Item> QUANTUM_RESONANT_CORE = registerItem(
            "quantum_resonant_core",
            "Quantum Resonant Core",
            "soggtaddon:item/quantum_resonant_core");

    public static final ItemEntry<Item> STABILIZED_COLLAPSED_SINGULARITY = registerItem(
            "stabilized_collapsed_singularity",
            "Stabilized Collapsed Singularity",
            "soggtaddon:item/stabilized_collapsed_singularity");

    public static final ItemEntry<Item> QUANTUM_STRETCHED_LATTICE = registerItem(
            "quantum_stretched_lattice",
            "Quantum-Stretched Lattice",
            "soggtaddon:item/quantum_stretched_lattice");

    public static final ItemEntry<Item> DECAY_PARTICLES = registerItem(
            "decay_particles",
            "Decay Particles",
            "soggtaddon:item/decay_particles");

    public static final ItemEntry<Item> TEMPORAL_SINGULARITY_CORE = registerItem(
            "temporal_singularity_core",
            "Temporal Singularity Core",
            "soggtaddon:item/temporal_singularity_core");

    public static final ItemEntry<Item> STELLAR_FLUX_BINDER = registerItem(
            "stellar_flux_binder",
            "Stellar Flux Binder",
            "soggtaddon:item/stellar_flux_binder");

    public static final ItemEntry<Item> CHRONON_SHARD = registerItem(
            "chronon_shard",
            "Chronon Shard",
            "soggtaddon:item/chronon_shard");

    public static final ItemEntry<Item> UHV_VOLTAGE_COIL = registerItem(
            "voltage_coil_uhv",
            "UHV Voltage Coil",
            "soggtaddon:item/voltage_coil_uhv");

    public static final ItemEntry<Item> UEV_VOLTAGE_COIL = registerItem(
            "voltage_coil_uev",
            "UEV Voltage Coil",
            "soggtaddon:item/voltage_coil_uev");

    public static final ItemEntry<Item> UIV_VOLTAGE_COIL = registerItem(
            "voltage_coil_uiv",
            "UIV Voltage Coil",
            "soggtaddon:item/voltage_coil_uiv");

    public static final ItemEntry<Item> UXV_VOLTAGE_COIL = registerItem(
            "voltage_coil_uxv",
            "UXV Voltage Coil",
            "soggtaddon:item/voltage_coil_uxv");

    public static final ItemEntry<Item> OPV_VOLTAGE_COIL = registerItem(
            "voltage_coil_opv",
            "OpV Voltage Coil",
            "soggtaddon:item/voltage_coil_opv");

    public static final ItemEntry<Item> MAX_VOLTAGE_COIL = registerItem(
            "voltage_coil_max",
            "MAX Voltage Coil",
            "soggtaddon:item/voltage_coil_max");

    public static final ItemEntry<Item> HIGHLY_RESONATIVE_CIRCUIT_BOARD = registerItem(
            "highly_resonative_circuit_board",
            "Highly-Resonative Circuit Board",
            "soggtaddon:item/circuit_boards/highly_resonative_circuit_board");

    public static final ItemEntry<Item> HIGHLY_RESONATIVE_PRINTED_CIRCUIT_BOARD = registerItem(
            "highly_resonative_printed_circuit_board",
            "Highly-Resonative Printed Circuit Board",
            "soggtaddon:item/circuit_boards/highly_resonative_printed_circuit_board");

    public static final ItemEntry<Item> DRAGON_INFUSED_NEURO_PROCESSING_UNIT = registerItem(
            "dragon_infused_neuro_processing_unit",
            "Dragon-Infused Neuro Processing Unit",
            "soggtaddon:item/dragon_infused_neuro_processing_unit");

    public static final ItemEntry<Item> FILTER_FRAME = registerItem(
            "filter_frame",
            "Filter Frame",
            "soggtaddon:item/filter_frame");

    public static final ItemEntry<Item> CARBON_NANOTUBES_FILTER = registerItem(
            "carbon_nanotubes_filter",
            "Carbon Nanotubes Filter",
            "soggtaddon:item/carbon_nanotubes_filter");

    public static final ItemEntry<Item> DAMAGED_CARBON_NANOTUBES_FILTER = registerItem(
            "damaged_carbon_nanotubes_filter",
            "Damaged Carbon Nanotubes Filter",
            "soggtaddon:item/damaged_carbon_nanotubes_filter");

    public static final ItemEntry<Item> KEVLAR_FIBERS = registerItem(
            "kevlar_fibers",
            "Kevlar Fibers",
            "soggtaddon:item/kevlar_fibers");

    public static final ItemEntry<Item> WET_KEVLAR_FIBERS = registerItem(
            "wet_kevlar_fibers",
            "Wet Kevlar Fibers",
            "soggtaddon:item/wet_kevlar_fibers");

    public static final ItemEntry<Item> TREATED_KEVLAR_FIBERS = registerItem(
            "treated_kevlar_fibers",
            "Treated Kevlar Fibers",
            "soggtaddon:item/treated_kevlar_fibers");

    public static final ItemEntry<Item> SAPPHIRE_BOULE = registerItem(
            "sapphire_boule",
            "Sapphire Boule",
            "soggtaddon:item/boules/sapphire_boule");

    public static final ItemEntry<Item> SAPPHIRE_WAFER = registerItem(
            "sapphire_wafer",
            "Sapphire Wafer",
            "soggtaddon:item/wafers/sapphire_wafer");

    public static final ItemEntry<Item> PERFECTLY_POLISHED_SAPPHIRE_WAFER = registerItem(
            "perfectly_polished_sapphire_wafer",
            "Perfectly-Polished Sapphire Wafer",
            "soggtaddon:item/wafers/perfectly_polished_sapphire_wafer");

    public static final ItemEntry<Item> SILVER_DOPED_SAPPHIRE_WAFER = registerItem(
            "silver_doped_sapphire_wafer",
            "Silver-Doped Sapphire Wafer",
            "soggtaddon:item/wafers/silver_doped_sapphire_wafer");

    public static final ItemEntry<Item> QUANTUM_CELL_COMPONENT = registerItem(
            "quantum_cell_component",
            "Quantum Cell Component",
            "soggtaddon:item/quantum_cell_component");

    public static final ItemEntry<Item> DIGITAL_SINGULARITY_CELL_COMPONENT = registerItem(
            "digital_singularity_cell_component",
            "Digital Singularity Cell Component",
            "soggtaddon:item/digital_singularity_cell_component");

    public static final ItemEntry<Item> DISORDERED_COSMIC_STRINGS = registerItem(
            "disordered_cosmic_strings",
            "Disordered Cosmic Strings",
            "soggtaddon:item/disordered_cosmic_strings");

    public static final ItemEntry<Item> LV_CIRCUIT_BLUEPRINT = registerItem(
            "lv_circuit_blueprint",
            "LV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/lv_circuit_blueprint");

    public static final ItemEntry<Item> MV_CIRCUIT_BLUEPRINT = registerItem(
            "mv_circuit_blueprint",
            "MV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/mv_circuit_blueprint");

    public static final ItemEntry<Item> HV_CIRCUIT_BLUEPRINT = registerItem(
            "hv_circuit_blueprint",
            "HV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/hv_circuit_blueprint");

    public static final ItemEntry<Item> EV_CIRCUIT_BLUEPRINT = registerItem(
            "ev_circuit_blueprint",
            "EV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/ev_circuit_blueprint");

    public static final ItemEntry<Item> IV_CIRCUIT_BLUEPRINT = registerItem(
            "iv_circuit_blueprint",
            "IV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/iv_circuit_blueprint");

    public static final ItemEntry<Item> LUV_CIRCUIT_BLUEPRINT = registerItem(
            "luv_circuit_blueprint",
            "LuV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/luv_circuit_blueprint");

    public static final ItemEntry<Item> ZPM_CIRCUIT_BLUEPRINT = registerItem(
            "zpm_circuit_blueprint",
            "ZPM Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/zpm_circuit_blueprint");

    public static final ItemEntry<Item> UV_CIRCUIT_BLUEPRINT = registerItem(
            "uv_circuit_blueprint",
            "UV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/uv_circuit_blueprint");

    public static final ItemEntry<Item> UHV_CIRCUIT_BLUEPRINT = registerItem(
            "uhv_circuit_blueprint",
            "UHV Circuit Blueprint",
            "soggtaddon:item/circuit_blueprint/uhv_circuit_blueprint");

    public static final ItemEntry<Item> ATOMICALLY_COMPRESSED_NEUTRONIUM_CREDIT = registerItem(
            "atomically_compressed_neutronium_credit",
            "Atomically-Compressed Neutronium Credit",
            "soggtaddon:item/atomically_compressed_neutronium_credit");

    public static final ItemEntry<Item> COMPLEX_SMD_CAPACITOR = registerItem(
            "complex_smd_capacitor",
            "Complex SMD Capacitor",
            "soggtaddon:item/smds/complex_smd_capacitor");

    public static final ItemEntry<Item> COMPLEX_SMD_DIODE = registerItem(
            "complex_smd_diode",
            "Complex SMD Diode",
            "soggtaddon:item/smds/complex_smd_diode");

    public static final ItemEntry<Item> COMPLEX_SMD_INDUCTOR = registerItem(
            "complex_smd_inductor",
            "Complex SMD Inductor",
            "soggtaddon:item/smds/complex_smd_inductor");

    public static final ItemEntry<Item> COMPLEX_SMD_RESISTOR = registerItem(
            "complex_smd_resistor",
            "Complex SMD Resistor",
            "soggtaddon:item/smds/complex_smd_resistor");

    public static final ItemEntry<Item> COMPLEX_SMD_TRANSISTOR = registerItem(
            "complex_smd_transistor",
            "Complex SMD Transistor",
            "soggtaddon:item/smds/complex_smd_transistor");

    public static final ItemEntry<Item> COSMIC_CIRCUIT_BOARD = registerItem(
            "cosmic_circuit_board",
            "Cosmic Circuit Board",
            "soggtaddon:item/circuit_boards/cosmic_circuit_board");

    public static final ItemEntry<Item> COSMIC_PRINTED_CIRCUIT_BOARD = registerItem(
            "cosmic_printed_circuit_board",
            "Cosmic Printed Circuit Board",
            "soggtaddon:item/circuit_boards/cosmic_printed_circuit_board");

    public static final ItemEntry<Item> DRACONIC_CIRCUIT_BOARD = registerItem(
            "draconic_circuit_board",
            "Draconic Circuit Board",
            "soggtaddon:item/circuit_boards/draconic_circuit_board");

    public static final ItemEntry<Item> DRACONIC_PRINTED_CIRCUIT_BOARD = registerItem(
            "draconic_printed_circuit_board",
            "Draconic Printed Circuit Board",
            "soggtaddon:item/circuit_boards/draconic_printed_circuit_board");

    public static final ItemEntry<Item> CHRONO_INFINITY_PRINTED_CIRCUIT_BOARD = registerItem(
            "chrono_infinity_printed_circuit_board",
            "Chrono-Infinity Printed Circuit Board",
            "soggtaddon:item/circuit_boards/chrono_infinity_printed_circuit_board");

    public static final ItemEntry<Item> DIMENSIONAL_CIRCUIT_BOARD = registerItem(
            "dimensional_circuit_board",
            "Dimensional Circuit Board",
            "soggtaddon:item/circuit_boards/dimensional_circuit_board");

    public static final ItemEntry<Item> DIMENSIONAL_PRINTED_CIRCUIT_BOARD = registerItem(
            "dimensional_printed_circuit_board",
            "Dimensional Printed Circuit Board",
            "soggtaddon:item/circuit_boards/dimensional_printed_circuit_board");

    public static final ItemEntry<Item> ANTIMATTER_BOULE = registerItem(
            "antimatter_boule",
            "Antimatter-Doped Monocrystalline Silicon Boule",
            "soggtaddon:item/boules/antimatter_boule");

    public static final ItemEntry<Item> ANTIMATTER_WAFER = registerItem(
            "antimatter_wafer",
            "Antimatter Wafer",
            "soggtaddon:item/wafers/antimatter_wafer");

    public static final ItemEntry<Item> REACTIVE_BLEND = registerItem(
            "reactive_blend",
            "Reactive Blend",
            "soggtaddon:item/reactive_blend");

    public static final ItemEntry<Item> REACTIVE_CHAOS_DUST = registerItem(
            "reactive_chaos_dust",
            "Reactive Chaos Dust",
            "soggtaddon:item/reactive_chaos_dust");

    public static final ItemEntry<Item> REACTIVE_CHAOS_WASTE = registerItem(
            "reactive_chaos_waste",
            "Reactive Chaos Waste",
            "soggtaddon:item/reactive_chaos_waste");

    public static final ItemEntry<Item> CONDENSED_HYDROGEN_BALL = registerItem(
            "condensed_hydrogen_ball",
            "Condensed Hydrogen Ball",
            "soggtaddon:item/particles/condensed_hydrogen_ball");

    public static final ItemEntry<Item> GRAVITON = registerItem(
            "graviton",
            "Graviton",
            "soggtaddon:item/particles/graviton");

    public static final ItemEntry<Item> PHOTON = registerItem(
            "photon",
            "Photon",
            "soggtaddon:item/particles/photon");

    public static final ItemEntry<Item> QUARKS = registerItem(
            "quarks",
            "Quarks",
            "soggtaddon:item/particles/quarks");

    public static final ItemEntry<Item> STRANGE_QUARKS = registerItem(
            "strange_quarks",
            "Strange Quarks",
            "soggtaddon:item/particles/strange_quarks");

    public static final ItemEntry<Item> TACHYON = registerItem(
            "tachyon",
            "Tachyon",
            "soggtaddon:item/particles/tachyon");

    public static final ItemEntry<Item> TAU_NEUTRINO = registerItem(
            "tau_neutrino",
            "Tau Neutrino",
            "soggtaddon:item/particles/tau_neutrino");

    public static final ItemEntry<Item> COSMIC_NEUTRONIUM_HEAVY_PLATING = registerItem(
            "cosmic_neutronium_heavy_plating",
            "Cosmic Neutronium Heavy Plating",
            "soggtaddon:item/heavy_plating/cosmic_neutronium_heavy_plating");

    public static final ItemEntry<Item> AWAKENED_DRACONIUM_HEAVY_PLATING = registerItem(
            "awakened_draconium_heavy_plating",
            "Awakened Draconium Heavy Plating",
            "soggtaddon:item/heavy_plating/awakened_draconium_heavy_plating");

    public static final ItemEntry<Item> DRACONIUM_HEAVY_PLATING = registerItem(
            "draconium_heavy_plating",
            "Draconium Heavy Plating",
            "soggtaddon:item/heavy_plating/draconium_heavy_plating");

    public static final ItemEntry<Item> NEUTRONIUM_HEAVY_PLATING = registerItem(
            "neutronium_heavy_plating",
            "Neutronium Heavy Plating",
            "soggtaddon:item/heavy_plating/neutronium_heavy_plating");

    public static final ItemEntry<Item> INFINITY_HEAVY_PLATING = registerItem(
            "infinity_heavy_plating",
            "Infinity Heavy Plating",
            "soggtaddon:item/heavy_plating/infinity_heavy_plating");

    public static final ItemEntry<Item> CHAOS_HEAVY_PLATING = registerItem(
            "chaos_heavy_plating",
            "Chaos Heavy Plating",
            "soggtaddon:item/heavy_plating/chaos_heavy_plating");

    public static final ItemEntry<Item> CALIFORNITE_HEAVY_PLATING = registerItem(
            "californite_heavy_plating",
            "Californite Heavy Plating",
            "soggtaddon:item/heavy_plating/californite_heavy_plating");

    public static final ItemEntry<Item> SPACETIME_HEAVY_PLATING = registerItem(
            "spacetime_heavy_plating",
            "SpaceTime Heavy Plating",
            "soggtaddon:item/heavy_plating/spacetime_heavy_plating");

    public static final ItemEntry<Item> ETERNITY_HEAVY_PLATING = registerItem(
            "eternity_heavy_plating",
            "Eternity Heavy Plating",
            "soggtaddon:item/heavy_plating/eternity_heavy_plating");

    public static final ItemEntry<Item> QUANTUM_DATA_MODULE = registerItem(
            "quantum_data_module",
            "Quantum Data Module",
            "soggtaddon:item/quantum_data_module");
    // endregion
    // region registerItemWithTooltip
    public static final ItemEntry<Item> COSMIC_DATA = registerItemWithTooltip(
            "cosmic_data",
            "COSMIC Data",
            "soggtaddon:item/data/cosmic_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> ELEMENTARY_DATA = registerItemWithTooltip(
            "elementary_data",
            "ELEMENTARY Data",
            "soggtaddon:item/data/elementary_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> ETERNITY_DATA = registerItemWithTooltip(
            "eternity_data",
            "ETERNITY Data",
            "soggtaddon:item/data/eternity_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> PLASMA_DATA = registerItemWithTooltip(
            "plasma_data",
            "PLASMA Data",
            "soggtaddon:item/data/plasma_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> SINGULARITY_DATA = registerItemWithTooltip(
            "singularity_data",
            "SINGULARITY Data",
            "soggtaddon:item/data/singularity_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> SPACETIME_DATA = registerItemWithTooltip(
            "spacetime_data",
            "SPACETIME Data",
            "soggtaddon:item/data/spacetime_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> UNIVERSE_DATA = registerItemWithTooltip(
            "universe_data",
            "UNIVERSE Data",
            "soggtaddon:item/data/universe_data",
            "§7Encrypted Data");

    public static final ItemEntry<Item> CONDENSED_STAR_MATTER = registerItemWithTooltip(
            "condensed_star_matter",
            "Condensed Star Matter",
            "soggtaddon:item/condensed_star_matter",
            "Matter of gods");

    public static final ItemEntry<Item> QUANTUM_ENERGY_CAPSULE = registerItemWithTooltip(
            "quantum_energy_capsule",
            "Quantum Energy Capsule",
            "soggtaddon:item/quantum_energy_capsule",
            "Not safe for work");

    public static final ItemEntry<Item> ATOMICALLY_COMPRESSED_BLACK_HOLE = registerItemWithTooltip(
            "atomically_compressed_black_hole",
            "Atomically-Compressed Black Hole",
            "soggtaddon:item/atomically_compressed_black_hole",
            "§0Hold with caution. Maintains an Event Horizon");

    public static final ItemEntry<Item> FALLEN_SINGULARITY = registerItemWithTooltip(
            "fallen_singularity",
            "Fallen Singularity",
            "soggtaddon:item/fallen_singularity",
            "§cNot-Stabilized Collapsed Singularity");

    public static final ItemEntry<Item> WATCH_OF_FLOWING_TIME = registerItemWithTooltip(
            "watch_of_flowing_time",
            "Watch of Flowing Time",
            "soggtaddon:item/watch_of_flowing_time",
            "§5A tool to count every second in eternity");

    public static final ItemEntry<Item> ULTRA_STABLE_COSMIC_STRINGS = registerItemWithTooltip(
            "ultra_stable_cosmic_strings",
            "Ultra-Stable Cosmic Strings",
            "soggtaddon:item/ultra_stable_cosmic_strings",
            "Turns out string theory might be a bit more correct than we though");

    public static final ItemEntry<Item> FABRIC_OF_REALITY = registerItemWithTooltip(
            "fabric_of_reality",
            "Fabric of Reality",
            "soggtaddon:item/fabric_of_reality",
            "The line between sufficiently advanced science and magic is non-existant");

    public static final ItemEntry<Item> RESONANT_PROCESSOR = registerItemWithTooltip(
            "resonant_processor",
            "Resonant Processor",
            "soggtaddon:item/circuits/resonant_processor",
            "§2ZPM-Tier Circuit");

    public static final ItemEntry<Item> RESONANT_PROCESSOR_ASSEMBLY = registerItemWithTooltip(
            "resonant_processor_assembly",
            "Resonant Processor Assembly",
            "soggtaddon:item/circuits/resonant_processor_assembly",
            "§2UV-Tier Circuit");

    public static final ItemEntry<Item> RESONANT_PROCESSOR_COMPUTER = registerItemWithTooltip(
            "resonant_processor_computer",
            "Resonant Processor Computer",
            "soggtaddon:item/circuits/resonant_processor_computer",
            "§2UHV-Tier Circuit");

    public static final ItemEntry<Item> RESONANT_PROCESSOR_MAINFRAME = registerItemWithTooltip(
            "resonant_processor_mainframe",
            "Resonant Processor Mainframe",
            "soggtaddon:item/circuits/resonant_processor_mainframe",
            "§2UEV-Tier Circuit");

    public static final ItemEntry<Item> INFUSED_REACTIVE_CHAOS_PELLET = registerItemWithTooltip(
            "infused_reactive_chaos_pellet",
            "Infused Reactive Chaos Pellet",
            "soggtaddon:item/infused_reactive_chaos_pellet",
            "Produces 1 MAX+4 AMP on the Chaotic Singularity Reactor");

    public static final ItemEntry<Item> REACTIVE_CHAOS_PELLET = registerItemWithTooltip(
            "reactive_chaos_pellet",
            "Reactive Chaos Pellet",
            "soggtaddon:item/reactive_chaos_pellet",
            "Produces 1 MAX+1 AMP on the Chaotic Singularity Reactor");

    public static final ItemEntry<Item> TESLA_COIL_MK1 = registerItemWithTooltip(
            "tesla_coil_mk1",
            "Tesla Coil MK I",
            "soggtaddon:item/tesla_coils/tesla_coil_mk1",
            "Will produce 1A UV with the Tesla Tower");

    public static final ItemEntry<Item> TESLA_COIL_MK2 = registerItemWithTooltip(
            "tesla_coil_mk2",
            "Tesla Coil MK II",
            "soggtaddon:item/tesla_coils/tesla_coil_mk2",
            "Will produce 1A UEV with the Tesla Tower");

    public static final ItemEntry<Item> TESLA_COIL_MK3 = registerItemWithTooltip(
            "tesla_coil_mk3",
            "Tesla Coil MK III",
            "soggtaddon:item/tesla_coils/tesla_coil_mk3",
            "Will produce 1A UXV with the Tesla Tower");

    public static final ItemEntry<Item> CHRONO_INFINITY_PROCESSOR = registerItemWithTooltip(
            "chrono_infinity_processor",
            "Chrono-Infinity Processor",
            "soggtaddon:item/circuits/chrono_infinity_processor",
            "§bUEV-Tier Circuit");

    public static final ItemEntry<Item> CHRONO_INFINITY_PROCESSOR_ASSEMBLY = registerItemWithTooltip(
            "chrono_infinity_processor_assembly",
            "Chrono-Infinity Processor Assembly",
            "soggtaddon:item/circuits/chrono_infinity_processor_assembly",
            "§bUIV-Tier Circuit");

    public static final ItemEntry<Item> CHRONO_INFINITY_PROCESSOR_COMPUTER = registerItemWithTooltip(
            "chrono_infinity_processor_computer",
            "Chrono-Infinity Processor Computer",
            "soggtaddon:item/circuits/chrono_infinity_processor_computer",
            "§bUXV-Tier Circuit");

    public static final ItemEntry<Item> CHRONO_INFINITY_PROCESSOR_MAINFRAME = registerItemWithTooltip(
            "chrono_infinity_processor_mainframe",
            "Chrono-Infinity Processor Mainframe",
            "soggtaddon:item/circuits/chrono_infinity_processor_mainframe",
            "§bOPV-Tier Circuit");

    public static final ItemEntry<Item> DIMENSIONAL_PROCESSOR = registerItemWithTooltip(
            "dimensional_processor",
            "Dimensional Processor",
            "soggtaddon:item/circuits/dimensional_processor",
            "§f§lUIV-Tier Circuit");

    public static final ItemEntry<Item> DIMENSIONAL_PROCESSOR_ASSEMBLY = registerItemWithTooltip(
            "dimensional_processor_assembly",
            "Dimensional Processor Assembly",
            "soggtaddon:item/circuits/dimensional_processor_assembly",
            "§f§lUXV-Tier Circuit");

    public static final ItemEntry<Item> DIMENSIONAL_PROCESSOR_COMPUTER = registerItemWithTooltip(
            "dimensional_processor_computer",
            "Dimensional Processor Computer",
            "soggtaddon:item/circuits/dimensional_processor_computer",
            "§f§lOPV-Tier Circuit");

    public static final ItemEntry<Item> DIMENSIONAL_PROCESSOR_MAINFRAME = registerItemWithTooltip(
            "dimensional_processor_mainframe",
            "Dimensional Processor Mainframe",
            "soggtaddon:item/circuits/dimensional_processor_mainframe",
            "§f§lMAX-Tier Circuit");

    public static final ItemEntry<Item> DRAGON_PROCESSOR = registerItemWithTooltip(
            "dragon_processor",
            "Dragon Processor",
            "soggtaddon:item/circuits/dragon_processor",
            "§5UV-Tier Circuit");

    public static final ItemEntry<Item> DRAGON_PROCESSOR_ASSEMBLY = registerItemWithTooltip(
            "dragon_processor_assembly",
            "Dragon Processor Assembly",
            "soggtaddon:item/circuits/dragon_processor_assembly",
            "§5UHV-Tier Circuit");

    public static final ItemEntry<Item> DRAGON_PROCESSOR_COMPUTER = registerItemWithTooltip(
            "dragon_processor_computer",
            "Dragon Processor Computer",
            "soggtaddon:item/circuits/dragon_processor_computer",
            "§5UEV-Tier Circuit");

    public static final ItemEntry<Item> DRAGON_PROCESSOR_MAINFRAME = registerItemWithTooltip(
            "dragon_processor_mainframe",
            "Dragon Processor Mainframe",
            "soggtaddon:item/circuits/dragon_processor_mainframe",
            "§5UIV-Tier Circuit");

    public static final ItemEntry<Item> COSMIC_PROCESSOR = registerItemWithTooltip(
            "cosmic_processor",
            "Cosmic Processor",
            "soggtaddon:item/circuits/cosmic_processor",
            "§0UHV-Tier Circuit");

    public static final ItemEntry<Item> COSMIC_PROCESSOR_ASSEMBLY = registerItemWithTooltip(
            "cosmic_processor_assembly",
            "Cosmic Processor Assembly",
            "soggtaddon:item/circuits/cosmic_processor_assembly",
            "§0UEV-Tier Circuit");

    public static final ItemEntry<Item> COSMIC_PROCESSOR_COMPUTER = registerItemWithTooltip(
            "cosmic_processor_computer",
            "Cosmic Processor Computer",
            "soggtaddon:item/circuits/cosmic_processor_computer",
            "§0UIV-Tier Circuit");

    public static final ItemEntry<Item> COSMIC_PROCESSOR_MAINFRAME = registerItemWithTooltip(
            "cosmic_processor_mainframe",
            "Cosmic Processor Mainframe",
            "soggtaddon:item/circuits/cosmic_processor_mainframe",
            "§0UXV-Tier Circuit");
    // endregion
    // region registerItemWithGlow
    public static final ItemEntry<Item> EXTRUDER_MOLD_STAR = registerItemWithGlow(
            "extruder_mold_star",
            "Extruder Mold (Star)",
            "soggtaddon:item/extruder_mold_star");

    public static final ItemEntry<Item> RED_LASER_FLUX_EMITTER = registerItemWithGlow(
            "red_laser_flux_emitter",
            "§4Red Laser Flux Emitter",
            "soggtaddon:item/red_laser_flux_emitter");

    public static final ItemEntry<Item> BLUE_LASER_FLUX_EMITTER = registerItemWithGlow(
            "blue_laser_flux_emitter",
            "§1Blue Laser Flux Emitter",
            "soggtaddon:item/blue_laser_flux_emitter");

    public static final ItemEntry<Item> GREEN_LASER_FLUX_EMITTER = registerItemWithGlow(
            "green_laser_flux_emitter",
            "§aGreen Laser Flux Emitter",
            "soggtaddon:item/green_laser_flux_emitter");

    public static final ItemEntry<Item> ULTRA_REFLECTIVE_SAPPHIRE_WAFER = registerItemWithGlow(
            "ultra_reflective_sapphire_wafer",
            "Ultra-Reflective Sapphire Wafer",
            "soggtaddon:item/wafers/ultra_reflective_sapphire_wafer");

    public static final ItemEntry<Item> MULTI_SPECTRAL_MONOCHROME_MIRROR = registerItemWithGlow(
            "multi_spectral_monochrome_mirror",
            "Multi-Spectral Monochrome Mirror",
            "soggtaddon:item/multi_spectral_monochrome_mirror");

    public static final ItemEntry<Item> SPACETIME_DISTORTING_ULTIMATE_MIRROR = registerItemWithGlow(
            "spacetime_distorting_ultimate_mirror",
            "SpaceTime-Distorting Ultimate Mirror",
            "soggtaddon:item/spacetime_distorting_ultimate_mirror");

    public static final ItemEntry<Item> RED_SPECTRE_ULTIMATE_MIRROR = registerItemWithGlow(
            "red_spectre_ultimate_mirror",
            "§4Red Spectre Ultimate Mirror",
            "soggtaddon:item/red_spectre_ultimate_mirror");

    public static final ItemEntry<Item> BLUE_SPECTRE_ULTIMATE_MIRROR = registerItemWithGlow(
            "blue_spectre_ultimate_mirror",
            "§1Blue Spectre Ultimate Mirror",
            "soggtaddon:item/blue_spectre_ultimate_mirror");

    public static final ItemEntry<Item> GREEN_SPECTRE_ULTIMATE_MIRROR = registerItemWithGlow(
            "green_spectre_ultimate_mirror",
            "§aGreen Spectre Ultimate Mirror",
            "soggtaddon:item/green_spectre_ultimate_mirror");

    public static final ItemEntry<Item> LASER_CONTAINMENT_CELL_RED = registerItemWithGlow(
            "laser_containment_cell_red",
            "§4Red Laser Flux Containment Capsule",
            "soggtaddon:item/laser_containment_cell_red");

    public static final ItemEntry<Item> LASER_CONTAINMENT_CELL_BLUE = registerItemWithGlow(
            "laser_containment_cell_blue",
            "§1Blue Laser Flux Containment Capsule",
            "soggtaddon:item/laser_containment_cell_blue");

    public static final ItemEntry<Item> LASER_CONTAINMENT_CELL_GREEN = registerItemWithGlow(
            "laser_containment_cell_green",
            "§aGreen Laser Flux Containment Capsule",
            "soggtaddon:item/laser_containment_cell_green");

    public static final ItemEntry<Item> ENERGIZED_QUANTUM_ANOMALY = registerItemWithGlow(
            "energized_quantum_anomaly",
            "Energized Quantum Anomaly",
            "soggtaddon:item/energized_quantum_anomaly");
    // endregion
    // region registerItemWithGlowAndTooltip
    public static final ItemEntry<Item> QUANTUM_ANOMALY = registerItemWithGlowAndTooltip(
            "quantum_anomaly",
            "Quantum Anomaly",
            "soggtaddon:item/quantum_anomaly",
            "Not safe for work");
    // endregion

    public static void init() {}
}
