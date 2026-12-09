package net.sog.core.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import com.mojang.blaze3d.vertex.PoseStack;

public class MultiblockErrorHighlightRenderer {

    private static final long FADE_WINDOW_MS = 10_000;
    private static final float RED = 1.0F, GREEN = 0.15F, BLUE = 0.15F, ALPHA = 1.0F;

    private static BlockPos highlightedPos;
    private static long lastRefreshMs;

    public static void highlight(BlockPos pos) {
        highlightedPos = pos;
        lastRefreshMs = System.currentTimeMillis();
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;
        if (highlightedPos == null || System.currentTimeMillis() - lastRefreshMs > FADE_WINDOW_MS) return;

        Vec3 cam = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();

        poseStack.pushPose();

        LevelRenderer.renderLineBox(poseStack, bufferSource.getBuffer(ModRenderTypes.MULTIBLOCK_ERROR_LINES),
                new AABB(highlightedPos).move(-cam.x, -cam.y, -cam.z), RED, GREEN, BLUE, ALPHA);
        bufferSource.endBatch(ModRenderTypes.MULTIBLOCK_ERROR_LINES);
        poseStack.popPose();
    }
}
