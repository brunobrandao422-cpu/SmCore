package com.semideia.smcore.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.semideia.smcore.SmCore;
import com.semideia.smcore.network.SmVfxPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Client-only queue and first custom world-space VFX renderer. */
@EventBusSubscriber(modid = SmCore.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class SmVfxClientEffects {
    private static final List<ActiveEffect> ACTIVE = new ArrayList<>();

    private SmVfxClientEffects() { }

    public static void enqueue(SmVfxPayload payload) {
        ACTIVE.add(new ActiveEffect(payload));
        while (ACTIVE.size() > 64) ACTIVE.remove(0);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Iterator<ActiveEffect> iterator = ACTIVE.iterator();
        while (iterator.hasNext()) {
            ActiveEffect effect = iterator.next();
            effect.age++;
            if (effect.age >= effect.payload.durationTicks()) iterator.remove();
        }
        if (Minecraft.getInstance().level == null) ACTIVE.clear();
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES || ACTIVE.isEmpty()) return;
        PoseStack poseStack = event.getPoseStack();
        if (poseStack == null) return;

        Vec3 camera = event.getCamera().getPosition();
        poseStack.pushPose();
        poseStack.translate(-camera.x, -camera.y, -camera.z);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        BufferBuilder buffer = Tesselator.getInstance().begin(
                VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR);
        Matrix4f matrix = poseStack.last().pose();

        for (ActiveEffect active : ACTIVE) {
            SmVfxPayload payload = active.payload;
            double distance = camera.distanceToSqr(payload.x(), payload.y(), payload.z());
            if (distance > 128.0 * 128.0) continue;

            float progress = Math.min(1.0F, (float) active.age / payload.durationTicks());
            float pulse = 0.94F + 0.06F * (float) Math.sin((active.age + event.getPartialTick().getGameTimeDeltaPartialTick(false)) * 0.22F);
            float radius = payload.radius() * pulse;
            int alpha = Math.max(0, Math.min(255, Math.round(((payload.argb() >>> 24) & 0xFF) * (1.0F - progress))));
            int color = (alpha << 24) | (payload.argb() & 0x00FFFFFF);
            drawRing(buffer, matrix, payload.x(), payload.y() + 0.035, payload.z(), radius, payload.segments(), color);
            drawRing(buffer, matrix, payload.x(), payload.y() + 0.055, payload.z(), radius * 0.72, payload.segments(), color);
            drawTicks(buffer, matrix, payload.x(), payload.y() + 0.045, payload.z(), radius, payload.segments(), color);
        }

        BufferUploader.drawWithShader(buffer.buildOrThrow());
        RenderSystem.disableBlend();
        poseStack.popPose();
    }

    private static void drawRing(BufferBuilder buffer, Matrix4f matrix, double x, double y, double z,
                                 double radius, int segments, int color) {
        for (int i = 0; i < segments; i++) {
            double a0 = Math.PI * 2.0 * i / segments;
            double a1 = Math.PI * 2.0 * (i + 1) / segments;
            vertex(buffer, matrix, x + Math.cos(a0) * radius, y, z + Math.sin(a0) * radius, color);
            vertex(buffer, matrix, x + Math.cos(a1) * radius, y, z + Math.sin(a1) * radius, color);
        }
    }

    private static void drawTicks(BufferBuilder buffer, Matrix4f matrix, double x, double y, double z,
                                  double radius, int segments, int color) {
        for (int i = 0; i < segments; i += 4) {
            double angle = Math.PI * 2.0 * i / segments;
            double inner = radius * 0.82;
            vertex(buffer, matrix, x + Math.cos(angle) * inner, y, z + Math.sin(angle) * inner, color);
            vertex(buffer, matrix, x + Math.cos(angle) * radius, y, z + Math.sin(angle) * radius, color);
        }
    }

    private static void vertex(BufferBuilder buffer, Matrix4f matrix,
                               double x, double y, double z, int color) {
        buffer.addVertex(matrix, (float) x, (float) y, (float) z).setColor(color);
    }

    private static final class ActiveEffect {
        private final SmVfxPayload payload;
        private int age;
        private ActiveEffect(SmVfxPayload payload) { this.payload = payload; }
    }
}
