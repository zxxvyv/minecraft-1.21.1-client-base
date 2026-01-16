package dev.kyogre.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import org.lwjgl.glfw.GLFW;

public class Module {
    public String name;
    public String description;
    public Category category;
    public boolean toggled;
    public int keyCode;
    public MinecraftClient mc;

    public Module(String name, String description, Category category, int keyCode) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.keyCode = keyCode;
        this.mc = MinecraftClient.getInstance();
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onUpdate() {}

    public void toggle() {
        this.toggled = !this.toggled;
        if (this.toggled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isToggled() {
        return toggled;
    }

    public void setToggled(boolean toggled) {
        this.toggled = toggled;
    }

    public void onRender() {
        if (this.isToggled()) {
            renderLogic();
        }
    }

    public String getBindName() {
        if (keyCode == GLFW.GLFW_KEY_UNKNOWN || keyCode <= 0) {
            return "None";
        }
        InputUtil.Key key = InputUtil.fromKeyCode(keyCode, -1);
        String translated = key.getTranslationKey();
        if (translated.startsWith("key.keyboard.")) {
            return translated.substring(13).toUpperCase();
        }
        return translated; // fallback
    }

    public void setKeyCode(int newKey) {  // better name than setBind for your style
        this.keyCode = newKey;
    }

    private void renderLogic() {}

    public void onWorldRender(MatrixStack matrices, float tickDelta) {}

}
