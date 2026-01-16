package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BindCommand implements Command {

    private static final Map<String, Integer> KEY_ALIASES = new HashMap<>();

    static {
        for (char c = 'a'; c <= 'z'; c++) {
            KEY_ALIASES.put(String.valueOf(c), GLFW.GLFW_KEY_A + (c - 'a'));
        }

        for (int i = 0; i <= 9; i++) {
            KEY_ALIASES.put(String.valueOf(i), GLFW.GLFW_KEY_0 + i);
        }

        KEY_ALIASES.put("space",     GLFW.GLFW_KEY_SPACE);
        KEY_ALIASES.put("tab",       GLFW.GLFW_KEY_TAB);
        KEY_ALIASES.put("enter",     GLFW.GLFW_KEY_ENTER);
        KEY_ALIASES.put("escape",    GLFW.GLFW_KEY_ESCAPE);
        KEY_ALIASES.put("esc",       GLFW.GLFW_KEY_ESCAPE);
        KEY_ALIASES.put("backspace", GLFW.GLFW_KEY_BACKSPACE);
        KEY_ALIASES.put("delete",    GLFW.GLFW_KEY_DELETE);
        KEY_ALIASES.put("insert",    GLFW.GLFW_KEY_INSERT);

        KEY_ALIASES.put("lshift",    GLFW.GLFW_KEY_LEFT_SHIFT);
        KEY_ALIASES.put("rshift",    GLFW.GLFW_KEY_RIGHT_SHIFT);
        KEY_ALIASES.put("lctrl",     GLFW.GLFW_KEY_LEFT_CONTROL);
        KEY_ALIASES.put("rctrl",     GLFW.GLFW_KEY_RIGHT_CONTROL);
        KEY_ALIASES.put("lalt",      GLFW.GLFW_KEY_LEFT_ALT);
        KEY_ALIASES.put("ralt",      GLFW.GLFW_KEY_RIGHT_ALT);

        KEY_ALIASES.put("up",        GLFW.GLFW_KEY_UP);
        KEY_ALIASES.put("down",      GLFW.GLFW_KEY_DOWN);
        KEY_ALIASES.put("left",      GLFW.GLFW_KEY_LEFT);
        KEY_ALIASES.put("right",     GLFW.GLFW_KEY_RIGHT);

        for (int i = 1; i <= 12; i++) {
            KEY_ALIASES.put("f" + i, GLFW.GLFW_KEY_F1 + (i - 1));
        }

        KEY_ALIASES.put("capslock",  GLFW.GLFW_KEY_CAPS_LOCK);
        KEY_ALIASES.put("home",      GLFW.GLFW_KEY_HOME);
        KEY_ALIASES.put("end",       GLFW.GLFW_KEY_END);
        KEY_ALIASES.put("pgup",      GLFW.GLFW_KEY_PAGE_UP);
        KEY_ALIASES.put("pgdown",    GLFW.GLFW_KEY_PAGE_DOWN);
    }

    @Override
    public String getName() {
        return "bind";
    }

    @Override
    public String getDescription() {
        return "Binds or unbinds a key to a module (use names like f, space, rshift)";
    }

    @Override
    public List<String> getAliases() {
        return List.of("b");
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            CommandManager.sendMessage("§cUsage: .bind <module> [key/none]");
            return;
        }

        String search = args[0].toLowerCase();
        Module target = null;

        for (Module m : ModuleManager.getAllModules()) {
            if (m.getName().toLowerCase().contains(search)) {
                target = m;
                break;
            }
        }

        if (target == null) {
            CommandManager.sendMessage("§cModule not found: §f" + args[0]);
            return;
        }

        if (args.length == 1) {
            CommandManager.sendMessage("§f" + target.getName() + " §7is bound to §b" + target.getBindName());
            return;
        }

        String input = args[1].toLowerCase().trim();

        if (input.equals("none") || input.equals("unbind") || input.equals("remove") || input.equals("unbound")) {
            target.setKeyCode(GLFW.GLFW_KEY_UNKNOWN);
            CommandManager.sendMessage("§cUnbound §f" + target.getName());
            return;
        }

        Integer keyCode = KEY_ALIASES.get(input);

        if (keyCode == null) {
            try {
                keyCode = Integer.parseInt(input);
            } catch (NumberFormatException ignored) {}
        }

        if (keyCode == null || keyCode < 0 || keyCode > GLFW.GLFW_KEY_LAST) {
            CommandManager.sendMessage("§cInvalid key! Try: f, space, rshift, lctrl, 82, etc.");
            return;
        }

        target.setKeyCode(keyCode);
        String niceName = target.getBindName();
        CommandManager.sendMessage("§aBound §f" + target.getName() + " §ato §b" + niceName);
    }
}