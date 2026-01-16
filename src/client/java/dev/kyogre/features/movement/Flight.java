package dev.kyogre.features.movement;

import dev.kyogre.module.Category;
import dev.kyogre.module.Module;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class Flight extends Module {

    // Settings
    private double speed = 0.4;

    public Flight() {
        super("Flight", "just a fly", Category.MOVEMENT, GLFW.GLFW_KEY_F);
    }

    // Getter & Setter for speed
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = Math.max(0.1, Math.min(speed, 5.0));
    }

    @Override
    public void onDisable() {
        if (mc.player == null) return;
        mc.player.setVelocity(Vec3d.ZERO);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;

        mc.player.setOnGround(false);

        Vec3d velocity = Vec3d.ZERO;

        if (mc.options.forwardKey.isPressed()) {
            velocity = velocity.add(getForwardVector(speed));
        }
        if (mc.options.backKey.isPressed()) {
            velocity = velocity.add(getForwardVector(-speed));
        }

        if (mc.options.leftKey.isPressed()) {
            velocity = velocity.add(getStrafeVector(-speed));
        }
        if (mc.options.rightKey.isPressed()) {
            velocity = velocity.add(getStrafeVector(speed));
        }

        if (mc.options.jumpKey.isPressed()) {
            velocity = velocity.add(0, speed, 0);
        }
        if (mc.options.sneakKey.isPressed()) {
            velocity = velocity.add(0, -speed, 0);
        }

        mc.player.setVelocity(velocity);
    }

    private Vec3d getForwardVector(double speed) {
        float yaw = mc.player.getYaw();
        return new Vec3d(
                -Math.sin(Math.toRadians(yaw)) * speed,
                0,
                Math.cos(Math.toRadians(yaw)) * speed
        );
    }

    private Vec3d getStrafeVector(double speed) {
        float yaw = mc.player.getYaw() + 90;
        return new Vec3d(
                -Math.sin(Math.toRadians(yaw)) * speed,
                0,
                Math.cos(Math.toRadians(yaw)) * speed
        );
    }
}