package net.sog.core.common.machine.threadhatches;

import com.gregtechceu.gtceu.api.capability.recipe.RecipeCapability;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.content.Content;

import it.unimi.dsi.fastutil.objects.Object2IntMap;

import java.util.List;
import java.util.Map;

public final class ThreadSlot {

    public GTRecipe recipe;
    public int progress;
    public int duration;

    Map<RecipeCapability<?>, Object2IntMap<?>> chanceCaches;
    Map<RecipeCapability<?>, List<Content>> tickInputsNoEU;
    Map<RecipeCapability<?>, List<Content>> tickOutputsNoEU;
    boolean ready;

    void start(GTRecipe recipe, Map<RecipeCapability<?>, Object2IntMap<?>> chanceCaches) {
        this.recipe = recipe;
        this.progress = 0;
        this.duration = recipe.duration;
        this.chanceCaches = chanceCaches;
        this.tickInputsNoEU = ThreadSystem.withoutEU(recipe.tickInputs);
        this.tickOutputsNoEU = ThreadSystem.withoutEU(recipe.tickOutputs);
        this.ready = false;
    }

    public void restore(GTRecipe recipe, int progress, int duration) {
        this.recipe = recipe;
        this.progress = progress;
        this.duration = duration;
        this.chanceCaches = ThreadSystem.makeChanceCaches();
        this.tickInputsNoEU = ThreadSystem.withoutEU(recipe.tickInputs);
        this.tickOutputsNoEU = ThreadSystem.withoutEU(recipe.tickOutputs);
        this.ready = false;
    }

    void clear() {
        recipe = null;
        progress = 0;
        duration = 0;
        chanceCaches = null;
        tickInputsNoEU = null;
        tickOutputsNoEU = null;
        ready = false;
    }
}
