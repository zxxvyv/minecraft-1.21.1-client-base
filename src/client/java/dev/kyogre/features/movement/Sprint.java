package dev.kyogre.features.movement;

import dev.kyogre.module.Category;
import dev.kyogre.module.Module;
import org.lwjgl.glfw.GLFW;

public class Sprint extends Module {

    public Sprint() {
        super("Sprint", "Sprint for you!", Category.MOVEMENT, GLFW.GLFW_KEY_C);
    }

    @Override
    public void onEnable() {

    }

    @Override
    public void onDisable() {
        mc.player.setSprinting(false);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;

        if(mc.player.input.movementForward > 0 && !mc.player.isSneaking() && mc.player.getHungerManager().getFoodLevel() > 6 ) {
            mc.player.setSprinting(true);
        }
    }
}
