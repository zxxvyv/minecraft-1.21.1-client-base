package dev.kyogre.features.gui;

import dev.kyogre.module.ModuleManager;
import dev.kyogre.module.Module;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Arraylist {

    private static final Map<String, Float> animationMap = new HashMap<>();

    private static final int BACKGROUND_COLOR   = 0x80000000;
    private static final int TEXT_COLOR         = 0xFFFFFFFF;

    private static final int TEXT_PADDING_X     = 5;
    private static final int TEXT_PADDING_Y     = 1;
    private static final int MODULE_GAP         = 0;

    private static final int SCREEN_MARGIN_RIGHT = 0;
    private static final int SCREEN_MARGIN_TOP   = 0;

    private static final int RAINBOW_WIDTH      = 2;
    private static final int RAINBOW_OFFSET     = 0;
    private static final float RAINBOW_SPEED    = 4000f;

    public static void init() {
        HudRenderCallback.EVENT.register((DrawContext context, RenderTickCounter tickCounter) -> {
            float delta = tickCounter.getTickDelta(false);
            MinecraftClient mc = MinecraftClient.getInstance();

            if (mc.player == null || mc.world == null) return;

            int screenWidth = mc.getWindow().getScaledWidth();
            long time = System.currentTimeMillis();

            List<Module> enabled = ModuleManager.getAllModules().stream()
                    .filter(Module::isToggled)
                    .sorted((a, b) -> Integer.compare(
                            mc.textRenderer.getWidth(b.getName()),
                            mc.textRenderer.getWidth(a.getName())))
                    .toList();

            int currentY = SCREEN_MARGIN_TOP;

            for (Module module : enabled) {
                String name = module.getName();
                int textWidth = mc.textRenderer.getWidth(name);

                float anim = animationMap.getOrDefault(name, 0.0f);
                anim = Math.min(anim + 0.10f * delta * 60f, 1.0f);
                animationMap.put(name, anim);

                int finalX = screenWidth - textWidth - TEXT_PADDING_X - SCREEN_MARGIN_RIGHT;
                int startX = screenWidth + 20;
                int renderX = (int) (startX + (finalX - startX) * anim);

                int bgX      = renderX - TEXT_PADDING_X;
                int offsetX      = 2;
                int bgY      = currentY;
                int bgWidth  = textWidth + TEXT_PADDING_X * 2;
                int bgHeight = mc.textRenderer.fontHeight + TEXT_PADDING_Y * 2;

                if (bgX + bgWidth > screenWidth) {
                    bgWidth = screenWidth - bgX;
                }

                context.fill(bgX + offsetX, bgY, bgX + bgWidth, bgY + bgHeight, BACKGROUND_COLOR);

                context.drawTextWithShadow(mc.textRenderer, name, renderX, currentY + TEXT_PADDING_Y, TEXT_COLOR);

                int barX = screenWidth - RAINBOW_WIDTH - RAINBOW_OFFSET;
                int barY = currentY;
                int barHeight = bgHeight;

                for (int i = 0; i < barHeight; i++) {
                    float hue = ((time % 5000) / 5000f + (i * 0.008f)) % 1.0f;
                    int rgb = hsbToRgb(hue, 1.0f, 1.0f);
                    int color = 0xFF000000 | rgb; // full opacity

                    context.fill(barX, barY + i, barX + RAINBOW_WIDTH, barY + i + 1, color);
                }

                currentY += bgHeight + MODULE_GAP;
            }

            animationMap.keySet().removeIf(key ->
                    enabled.stream().noneMatch(m -> m.getName().equals(key))
            );
        });
    }

    private static int hsbToRgb(float hue, float saturation, float brightness) {
        if (saturation == 0f) {
            int v = (int) (brightness * 255 + 0.5f);
            return (v << 16) | (v << 8) | v;
        }

        float h = hue * 6f;
        int i = (int) Math.floor(h);
        float f = h - i;
        float p = brightness * (1f - saturation);
        float q = brightness * (1f - saturation * f);
        float t = brightness * (1f - saturation * (1f - f));

        return switch (i) {
            case 0 -> ((int)(brightness * 255) << 16) | ((int)(t * 255) << 8) | (int)(p * 255);
            case 1 -> ((int)(q * 255) << 16) | ((int)(brightness * 255) << 8) | (int)(p * 255);
            case 2 -> ((int)(p * 255) << 16) | ((int)(brightness * 255) << 8) | (int)(t * 255);
            case 3 -> ((int)(p * 255) << 16) | ((int)(q * 255) << 8) | (int)(brightness * 255);
            case 4 -> ((int)(t * 255) << 16) | ((int)(p * 255) << 8) | (int)(brightness * 255);
            default -> ((int)(brightness * 255) << 16) | ((int)(p * 255) << 8) | (int)(q * 255);
        };
    }
}