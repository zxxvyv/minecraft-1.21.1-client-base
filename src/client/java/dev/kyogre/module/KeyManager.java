package dev.kyogre.module;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class KeyManager {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private boolean[] keysPressed = new boolean[GLFW.GLFW_KEY_LAST];

    public void checkKeys(ModuleManager moduleManager) {
        long windowHandle = mc.getWindow().getHandle();

        for (Module module : moduleManager.getAllModules()) {
            int keyCode = module.getKeyCode();
            if (GLFW.glfwGetKey(windowHandle, keyCode) == GLFW.GLFW_PRESS) {
                if (!keysPressed[keyCode]) {
                    module.toggle();
                    keysPressed[keyCode] = true;
                }
            } else {
                keysPressed[keyCode] = false;
            }
        }
    }
}
