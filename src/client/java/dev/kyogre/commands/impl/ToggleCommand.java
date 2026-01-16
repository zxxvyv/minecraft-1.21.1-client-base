package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;

import java.util.List;

public class ToggleCommand implements Command {

    @Override
    public String getName() {
        return "toggle";
    }

    @Override
    public String getDescription() {
        return "Toggles a module on/off";
    }

    @Override
    public List<String> getAliases() {
        return List.of("t");
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            CommandManager.sendMessage("§cUsage: .toggle <module>");
            return;
        }

        String moduleName = args[0];
        Module module = ModuleManager.getModuleByName(moduleName);

        if (module == null) {
            CommandManager.sendMessage("§cModule not found: §f" + moduleName);
            return;
        }

        module.toggle();

        String state = module.isToggled() ? "§aON" : "§cOFF";
        CommandManager.sendMessage("§f" + module.getName() + " §7→ " + state);
    }
}