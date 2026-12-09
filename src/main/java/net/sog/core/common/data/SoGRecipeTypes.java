package net.sog.core.common.data;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture;

import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.*;

public class SoGRecipeTypes {

    public static GTRecipeType HIGH_ENERGY_COLLIDER_RECIPES;
    public static GTRecipeType LARGE_BARREL_RECIPES;
    public static GTRecipeType LARGE_STONE_BARREL_RECIPES;
    public static GTRecipeType EXTREME_CRACKING_UNIT_RECIPES;
    public static GTRecipeType EVAPORATION_POOL_RECIPES;
    public static GTRecipeType PLASMA_MIXER_RECIPES;
    public static GTRecipeType ORE_PROCESSING_PLANT_RECIPES;
    public static GTRecipeType DIMENSIONAL_MATTER_EXTRACTOR_RECIPES;
    public static GTRecipeType CRYOGENIC_CENTRIFUGE_RECIPES;
    public static GTRecipeType CATALYST_REACTOR_RECIPES;
    public static GTRecipeType SUB_ATOMICAL_COMPRESSOR_RECIPES;
    public static GTRecipeType DIMENSIONAL_MINER_RECIPES;
    public static GTRecipeType HIGH_PRESSURE_REACTOR_RECIPES;
    public static GTRecipeType MOON_MINER_RECIPES;
    public static GTRecipeType DISTILLATION_FACILITY_RECIPES;
    public static GTRecipeType ORBITAL_PUMP_RECIPES;
    public static GTRecipeType ORBITAL_MINER_RECIPES;
    public static GTRecipeType RADIATION_CHAMBER_RECIPES;
    public static GTRecipeType STAR_EXTRACTOR_RECIPES;
    public static GTRecipeType STAR_CONDENSER_RECIPES;
    public static GTRecipeType SUPERCRITICAL_VIBRATION_SHIFTER_RECIPES;
    public static GTRecipeType TECTONICAL_PLATE_ACCELERATOR_RECIPES;
    public static GTRecipeType QUANTUM_ENTANGLEMENT_DECRYPTER_RECIPES;
    public static GTRecipeType QUANTUM_ENTANGLEMENT_ENCRYPTER_RECIPES;
    public static GTRecipeType CHAOTIC_SINGULARITY_REACTOR_RECIPES;
    public static GTRecipeType TESLA_TOWER_RECIPES;
    public static GTRecipeType XL_PLASMA_TURBINE_RECIPES;
    public static GTRecipeType ETERNITY_FUSION_REACTOR_RECIPES;
    public static GTRecipeType NEBULAR_PLASMA_NEXUS_RECIPES;
    public static GTRecipeType QUANTUM_COOLING_CHAMBER_RECIPES;
    public static GTRecipeType ELECTRIC_SIMULATION_CHAMBER_RECIPES;
    public static GTRecipeType STASIS_PHASE_SHIFTER_RECIPES;
    public static GTRecipeType STASIS_FIELD_RECIPES;
    public static GTRecipeType BIO_LAB_RECIPES;
    public static GTRecipeType LARGE_BACTERIAL_VAT_RECIPES;
    public static GTRecipeType ETERNITY_RECURSION_ENGINE_RECIPES;
    public static GTRecipeType LARGE_SYNCHROTRON_SWITCHER_RECIPES;
    public static GTRecipeType QUANTUM_SPACE_PROJECTOR_RECIPES;
    public static GTRecipeType LARGE_SOLAR_PANEL_RECIPES;
    public static GTRecipeType DEHYDRATION_UNIT_RECIPES;
    public static GTRecipeType POLYMERIZATION_CHAMBER_RECIPES;
    public static GTRecipeType EXTRACTINATOR_RECIPES;
    public static GTRecipeType INFUSION_ARC_SMELTING_RECIPES;
    public static GTRecipeType GREENHOUSE_RECIPES;
    public static GTRecipeType HEXA_GRAVITATIONAL_IMPLOSION_RECIPES;
    public static GTRecipeType CIRCUIT_ASSEMBLY_LINE_RECIPES;
    public static GTRecipeType COMPONENT_ASSEMBLY_LINE_RECIPES;
    public static GTRecipeType LASER_BEAM_CONTAINMENT_CHAMBER_RECIPES;
    public static GTRecipeType LASER_SYNCHRONIZER_CHILLER_RECIPES;
    public static GTRecipeType SINGULARITY_REACTOR_RECIPES;
    public static GTRecipeType NAQUADAH_REACTOR_MK1_RECIPES;
    public static GTRecipeType NAQUADAH_REACTOR_MK2_RECIPES;
    public static GTRecipeType HYPER_BIO_LAB_RECIPES;
    public static GTRecipeType HYPER_CIRCUIT_ASSEMBLING_RECIPES;
    public static GTRecipeType HYPER_COMPONENT_ASSEMBLING_RECIPES;
    public static GTRecipeType SOLAR_FORGING_RECIPES;
    public static GTRecipeType SOLAR_ALLOY_SMELTING_RECIPES;
    public static GTRecipeType HYPER_CRYSTALLIZATION_CHAMBER_RECIPES;
    public static GTRecipeType ATOMIC_FORGE_RECIPES;
    public static GTRecipeType ATOMIC_MELTING_MODULE_RECIPES;
    public static GTRecipeType ADVANCED_ORE_PROCESSING_PLANT_RECIPES;
    public static GTRecipeType FUSION_REACTOR_MK5_RECIPES;
    public static GTRecipeType BLACKHOLE_HOLDER_RECIPES;
    public static GTRecipeType MEGA_OREPROC_RECIPES;
    public static GTRecipeType CHEMICAL_PLANT_RECIPES;
    public static GTRecipeType UNIVERSAL_PROCESSOR_PRINTER_RECIPES;
    public static GTRecipeType QUANTUM_STATION_RECIPES;
    public static GTRecipeType BLOOD_ALTAR_T2_RECIPES;
    public static GTRecipeType BLOOD_ALTAR_T3_RECIPES;
    public static GTRecipeType BLOOD_ALTAR_T4_RECIPES;
    public static GTRecipeType BLOOD_ALTAR_T5_RECIPES;
    public static GTRecipeType BLOOD_ALTAR_T6_RECIPES;
    public static GTRecipeType BASIC_INJECTOR_RECIPES;
    public static GTRecipeType WYVERN_INJECTOR_RECIPES;
    public static GTRecipeType DRACONIC_INJECTOR_RECIPES;
    public static GTRecipeType CHAOTIC_INJECTOR_RECIPES;

    public static void init() {
        CHAOTIC_INJECTOR_RECIPES = register("chaotic_injector", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 4, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        DRACONIC_INJECTOR_RECIPES = register("draconic_injector", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 4, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        WYVERN_INJECTOR_RECIPES = register("wyvern_injector", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 4, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        BASIC_INJECTOR_RECIPES = register("basic_injector", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 4, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        BLOOD_ALTAR_T6_RECIPES = register("blood_altar_t6", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 30, 1, 5)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        BLOOD_ALTAR_T5_RECIPES = register("blood_altar_t5", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 4, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        BLOOD_ALTAR_T4_RECIPES = register("blood_altar_t4", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 4, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        BLOOD_ALTAR_T3_RECIPES = register("blood_altar_t3", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 4, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        BLOOD_ALTAR_T2_RECIPES = register("blood_altar_t2", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 4, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        QUANTUM_STATION_RECIPES = register("quantum_station", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 2, 2, 2)
                .setSlotOverlay(false, false, GuiTextures.SOLIDIFIER_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        UNIVERSAL_PROCESSOR_PRINTER_RECIPES = register("universal_processor_printer", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(9, 1, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_CIRCUIT_ASSEMBLER, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ASSEMBLER);

        CHEMICAL_PLANT_RECIPES = register("chemical_plant", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 7, 8, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        MEGA_OREPROC_RECIPES = register("mega_oreproc", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 8, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MACERATOR);

        BLACKHOLE_HOLDER_RECIPES = register("blackhole_holder", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        FUSION_REACTOR_MK5_RECIPES = register("fusion_reactor_mk5", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(0, 0, 2, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_FUSION, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        ADVANCED_ORE_PROCESSING_PLANT_RECIPES = register("advanced_ore_processing_plant", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 8, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MACERATOR);

        ATOMIC_MELTING_MODULE_RECIPES = register("atomic_melting_module", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 2, 4, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH)
                .setHasResearchSlot(true);

        ATOMIC_FORGE_RECIPES = register("atomic_forge", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(15, 6, 4, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH)
                .setHasResearchSlot(true);

        HYPER_CRYSTALLIZATION_CHAMBER_RECIPES = register("hyper_crystallization_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 2, 1, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        SOLAR_ALLOY_SMELTING_RECIPES = register("solar_alloy_smelting", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(9, 9, 9, 9)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ARC);

        SOLAR_FORGING_RECIPES = register("solar_forging", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(9, 9, 9, 9)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ARC);

        HYPER_COMPONENT_ASSEMBLING_RECIPES = register("hyper_component_assembling", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(9, 1, 9, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ASSEMBLER);

        HIGH_ENERGY_COLLIDER_RECIPES = register("high_energy_collider", MULTIBLOCK)
                .setMaxIOSize(4, 2, 8, 4)
                .setSlotOverlay(false, false, GuiTextures.BOX_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_COMPRESS, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(SoGSounds.COLLIDER)
                .setEUIO(IO.IN);

        LARGE_BARREL_RECIPES = register("large_barrel", MULTIBLOCK)
                .setMaxIOSize(3, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.CHEMICAL);

        LARGE_STONE_BARREL_RECIPES = register("large_stone_barrel", MULTIBLOCK)
                .setMaxIOSize(3, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.CHEMICAL);

        EXTREME_CRACKING_UNIT_RECIPES = register("extreme_cracking_unit", MULTIBLOCK)
                .setMaxIOSize(3, 0, 2, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH)
                .setEUIO(IO.IN);

        EVAPORATION_POOL_RECIPES = register("evaporation_pool", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(1, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        PLASMA_MIXER_RECIPES = register("plasma_mixer", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 4, 2, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MIXER);

        ORE_PROCESSING_PLANT_RECIPES = register("ore_processing_plant", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 8, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MACERATOR);

        DIMENSIONAL_MATTER_EXTRACTOR_RECIPES = register("dimensional_matter_extractor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 2, 1, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        CRYOGENIC_CENTRIFUGE_RECIPES = register("cryogenic_centrifuge", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MIXER);

        CATALYST_REACTOR_RECIPES = register("catalyst_reactor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MIXER);

        SUB_ATOMICAL_COMPRESSOR_RECIPES = register("sub_atomical_compressor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(20, 6, 4, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH)
                .setHasResearchSlot(true);

        DIMENSIONAL_MINER_RECIPES = register("dimensional_miner", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 5, 2, 3)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        HIGH_PRESSURE_REACTOR_RECIPES = register("high_pressure_reactor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(6, 2, 5, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        MOON_MINER_RECIPES = register("moon_miner", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 4, 1, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        DISTILLATION_FACILITY_RECIPES = register("distillation_facility", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(6, 3, 6, 18)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MACERATOR);

        ORBITAL_PUMP_RECIPES = register("orbital_pump", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 0, 0, 36)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ARC);

        ORBITAL_MINER_RECIPES = register("orbital_miner", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 36, 0, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ARC);

        RADIATION_CHAMBER_RECIPES = register("radiation_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        STAR_EXTRACTOR_RECIPES = register("star_extractor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 4, 1, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        STAR_CONDENSER_RECIPES = register("star_condenser", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(1, 0, 0, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        SUPERCRITICAL_VIBRATION_SHIFTER_RECIPES = register("supercritical_vibration_shifter", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 4, 2, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        TECTONICAL_PLATE_ACCELERATOR_RECIPES = register("tectonical_plate_accelerator", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 2, 0, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.MACERATOR);

        QUANTUM_ENTANGLEMENT_DECRYPTER_RECIPES = register("quantum_entanglement_decrypter", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 2, 0, 0)
                .setSlotOverlay(false, false, GuiTextures.SOLIDIFIER_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        QUANTUM_ENTANGLEMENT_ENCRYPTER_RECIPES = register("quantum_entanglement_encrypter", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 2, 4, 0)
                .setSlotOverlay(false, false, GuiTextures.SOLIDIFIER_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        CHAOTIC_SINGULARITY_REACTOR_RECIPES = register("chaotic_singularity_reactor", MULTIBLOCK)
                .setEUIO(IO.OUT)
                .setMaxIOSize(1, 1, 0, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        TESLA_TOWER_RECIPES = register("tesla_tower", MULTIBLOCK)
                .setEUIO(IO.OUT)
                .setMaxIOSize(2, 2, 0, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.TURBINE);

        XL_PLASMA_TURBINE_RECIPES = register("xl_plasma_turbine", MULTIBLOCK)
                .setEUIO(IO.OUT)
                .setMaxIOSize(2, 0, 1, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.TURBINE);

        ETERNITY_FUSION_REACTOR_RECIPES = register("eternity_fusion_reactor", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(0, 0, 2, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_FUSION, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        NEBULAR_PLASMA_NEXUS_RECIPES = register("nebular_plasma_nexus", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        QUANTUM_COOLING_CHAMBER_RECIPES = register("quantum_cooling_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        ELECTRIC_SIMULATION_CHAMBER_RECIPES = register("electric_simulation_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 9, 0, 0)
                .setSlotOverlay(false, false, GuiTextures.COMPRESSOR_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ELECTROLYZER);

        STASIS_PHASE_SHIFTER_RECIPES = register("stasis_phase_shifter", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        STASIS_FIELD_RECIPES = register("stasis_field", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(0, 0, 1, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        BIO_LAB_RECIPES = register("bio_lab", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        LARGE_BACTERIAL_VAT_RECIPES = register("large_bacterial_vat", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 2, 3, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        ETERNITY_RECURSION_ENGINE_RECIPES = register("eternity_recursion_engine", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(5, 5, 4, 4)
                .setProgressBar(GuiTextures.PROGRESS_BAR_FUSION, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        LARGE_SYNCHROTRON_SWITCHER_RECIPES = register("large_synchrotron_switcher", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 8, 8, 8)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        QUANTUM_SPACE_PROJECTOR_RECIPES = register("quantum_space_projector", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(8, 25, 2, 8)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COMPUTATION);

        LARGE_SOLAR_PANEL_RECIPES = register("large_solar_panel", GENERATOR)
                .setEUIO(IO.OUT)
                .setMaxIOSize(3, 0, 0, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.COOLING);

        DEHYDRATION_UNIT_RECIPES = register("dehydration_unit", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 2, 2, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.CHEMICAL);

        POLYMERIZATION_CHAMBER_RECIPES = register("polymerization_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 2, 5, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.CHEMICAL);

        EXTRACTINATOR_RECIPES = register("extractinator", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(2, 8, 1, 2)
                .setSlotOverlay(false, false, GuiTextures.COMPRESSOR_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ELECTROLYZER);

        INFUSION_ARC_SMELTING_RECIPES = register("infusion_arc_smelting", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 6, 3, 3)
                .setSlotOverlay(false, false, GuiTextures.COMPRESSOR_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARC_FURNACE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ARC);

        GREENHOUSE_RECIPES = register("greenhouse", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 6, 1, 0)
                .setSlotOverlay(false, false, GuiTextures.COMPRESSOR_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        HEXA_GRAVITATIONAL_IMPLOSION_RECIPES = register("hexa_gravitational_implosion", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(4, 4, 2, 4)
                .setSlotOverlay(false, false, GuiTextures.COMPRESSOR_OVERLAY)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        CIRCUIT_ASSEMBLY_LINE_RECIPES = register("circuit_assembly_line", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 1, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ASSEMBLER);

        COMPONENT_ASSEMBLY_LINE_RECIPES = register("component_assembly_line", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(16, 1, 4, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ASSEMBLER);

        LASER_BEAM_CONTAINMENT_CHAMBER_RECIPES = register("laser_beam_containment_chamber", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(6, 3, 2, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        LASER_SYNCHRONIZER_CHILLER_RECIPES = register("laser_synchronizer_chiller", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 0, 5, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        SINGULARITY_REACTOR_RECIPES = register("singularity_reactor", GENERATOR)
                .setEUIO(IO.OUT)
                .setMaxIOSize(0, 0, 2, 0)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.REPLICATOR);

        NAQUADAH_REACTOR_MK1_RECIPES = register("naquadah_reactor_mk1", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(0, 0, 3, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        NAQUADAH_REACTOR_MK2_RECIPES = register("naquadah_reactor_mk2", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(0, 0, 3, 1)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        HYPER_BIO_LAB_RECIPES = register("hyper_bio_lab", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(3, 2, 3, 2)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.BATH);

        HYPER_CIRCUIT_ASSEMBLING_RECIPES = register("hyper_circuit_assembling", MULTIBLOCK)
                .setEUIO(IO.IN)
                .setMaxIOSize(18, 18, 18, 18)
                .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
                .setSound(GTSoundEntries.ASSEMBLER);
    }
}
