package net.sog.core.common.machine.threadhatches;

import com.gregtechceu.gtceu.api.capability.recipe.EURecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.capability.recipe.RecipeCapability;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.ActionResult;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.recipe.content.Content;
import com.gregtechceu.gtceu.api.registry.GTRegistries;

import net.minecraft.resources.ResourceLocation;

import it.unimi.dsi.fastutil.objects.Object2IntMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ThreadSystem {

    public static final int MAX_THREADS = 32;

    private ThreadSystem() {}

    public static ThreadHatchPartMachine findHatch(IMultiController controller) {
        for (var part : controller.getParts()) {
            if (part instanceof ThreadHatchPartMachine hatch) {
                return hatch;
            }
        }
        return null;
    }

    public static ThreadSlot[] newSlots() {
        ThreadSlot[] slots = new ThreadSlot[MAX_THREADS];
        for (int i = 0; i < MAX_THREADS; i++) {
            slots[i] = new ThreadSlot();
        }
        return slots;
    }

    public static long tick(IRecipeLogicMachine machine, RecipeLogic context, ThreadSlot[] slots, int capacity) {
        if (slots.length != MAX_THREADS) {
            throw new IllegalArgumentException("Expected " + MAX_THREADS + " thread slots, got " + slots.length);
        }
        int cappedCapacity = Math.min(Math.max(capacity, 0), MAX_THREADS);

        ThreadSlot costliest = null;
        long costliestEU = -1;
        for (ThreadSlot slot : slots) {
            if (slot.recipe == null) continue;
            slot.ready = RecipeHelper.checkConditions(slot.recipe, context).isSuccess() &&
                    matchTickRecipeExcludingEU(machine, slot).isSuccess();
            if (slot.ready) {
                long eu = RecipeHelper.getRealEUt(slot.recipe).getTotalEU();
                if (eu > costliestEU) {
                    costliestEU = eu;
                    costliest = slot;
                }
            }
        }

        boolean canAfford = costliest == null || chargeSharedEU(machine, costliest.recipe).isSuccess();
        boolean working = costliest != null && canAfford && machine.onWorking();
        long chargedEUt = working ? costliestEU : 0;

        for (ThreadSlot slot : slots) {
            if (slot.recipe == null) continue;

            boolean advanced = false;
            if (slot.ready && working) {
                if (handleTickRecipeIOExcludingEU(machine, slot, IO.IN).isSuccess() &&
                        handleTickRecipeIOExcludingEU(machine, slot, IO.OUT).isSuccess()) {
                    slot.progress++;
                    advanced = true;
                }
            }
            if (!advanced && slot.progress > 0 && machine.regressWhenWaiting()) {
                slot.progress = 1;
            }

            if (slot.progress >= slot.duration) {
                machine.afterWorking();
                RecipeHelper.handleRecipeIO(machine, slot.recipe, IO.OUT, slot.chanceCaches);
                slot.clear();
            }
        }

        for (int i = 0; i < cappedCapacity; i++) {
            if (slots[i].recipe == null) {
                tryStartInto(machine, context, slots, i);
            }
        }
        return chargedEUt;
    }

    static Map<RecipeCapability<?>, List<Content>> withoutEU(Map<RecipeCapability<?>, List<Content>> contents) {
        if (!contents.containsKey(EURecipeCapability.CAP)) return contents;
        Map<RecipeCapability<?>, List<Content>> copy = new HashMap<>(contents);
        copy.remove(EURecipeCapability.CAP);
        return copy;
    }

    private static ActionResult matchTickRecipeExcludingEU(IRecipeLogicMachine machine, ThreadSlot slot) {
        if (!slot.recipe.hasTick()) return ActionResult.SUCCESS;
        var result = RecipeHelper.handleRecipe(machine, slot.recipe, IO.IN, slot.tickInputsNoEU,
                Collections.emptyMap(), true, true);
        if (!result.isSuccess()) return result;
        return RecipeHelper.handleRecipe(machine, slot.recipe, IO.OUT, slot.tickOutputsNoEU,
                Collections.emptyMap(), true, true);
    }

    private static ActionResult handleTickRecipeIOExcludingEU(IRecipeLogicMachine machine, ThreadSlot slot, IO io) {
        Map<RecipeCapability<?>, List<Content>> contents = io == IO.IN ? slot.tickInputsNoEU : slot.tickOutputsNoEU;
        return RecipeHelper.handleRecipe(machine, slot.recipe, io, contents, slot.chanceCaches, true, false);
    }

    private static ActionResult chargeSharedEU(IRecipeLogicMachine machine, GTRecipe representative) {
        List<Content> euContent = representative.tickInputs.get(EURecipeCapability.CAP);
        if (euContent == null) return ActionResult.SUCCESS;
        Map<RecipeCapability<?>, List<Content>> euOnly = Map.of(EURecipeCapability.CAP, euContent);
        return RecipeHelper.handleRecipe(machine, representative, IO.IN, euOnly, Collections.emptyMap(), true,
                false);
    }

    private static void tryStartInto(IRecipeLogicMachine machine, RecipeLogic context, ThreadSlot[] slots, int i) {
        Iterator<GTRecipe> candidates = machine.getRecipeType().searchRecipe(machine,
                candidate -> !isRecipeActive(slots, candidate.id));
        while (candidates.hasNext()) {
            GTRecipe candidate = candidates.next();
            if (candidate == null) continue;

            GTRecipe modified = machine.fullModifyRecipe(candidate);
            if (modified == null) continue;
            if (!RecipeHelper.checkConditions(modified, context).isSuccess()) continue;
            if (!RecipeHelper.matchContents(machine, modified).isSuccess()) continue;
            if (!machine.beforeWorking(modified)) continue;

            var freshChanceCaches = makeChanceCaches();
            if (!RecipeHelper.handleRecipeIO(machine, modified, IO.IN, freshChanceCaches).isSuccess()) continue;

            slots[i].start(modified, freshChanceCaches);
            return;
        }
    }

    private static boolean isRecipeActive(ThreadSlot[] slots, ResourceLocation id) {
        for (ThreadSlot slot : slots) {
            if (slot.recipe != null && slot.recipe.id.equals(id)) return true;
        }
        return false;
    }

    static Map<RecipeCapability<?>, Object2IntMap<?>> makeChanceCaches() {
        Map<RecipeCapability<?>, Object2IntMap<?>> map = new IdentityHashMap<>();
        for (RecipeCapability<?> cap : GTRegistries.RECIPE_CAPABILITIES.values()) {
            map.put(cap, cap.makeChanceCache());
        }
        return map;
    }
}
