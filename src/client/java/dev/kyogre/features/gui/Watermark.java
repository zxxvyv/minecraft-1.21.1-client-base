package dev.kyogre.features.gui;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;   // ← add this import

public class Watermark {

    public static void init() {
        HudRenderCallback.EVENT.register((DrawContext context, RenderTickCounter tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();

            String text = "§1Kyogre §fv1.0";
            context.drawTextWithShadow(
                    mc.textRenderer,
                    text,
                    5,
                    5,
                    0xFFFFFF
            );
        });
    }
}