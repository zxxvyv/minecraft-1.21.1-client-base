package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;

import java.util.List;

public class ListCommand implements Command {

    @Override
    public String getName() {
        return "list";
    }

    @Override
    public String getDescription() {
        return "Lists all modules and their status";
    }

    @Override
    public List<String> getAliases() {
        return List.of("l", "mods", "modules");
    }

    @Override
    public void execute(String[] args) {
        StringBuilder list = new StringBuilder("(" + ModuleManager.getAllModules().size() + ")");

        try {
            for (Module module : ModuleManager.getAllModules()) {
                if (module == null) continue;

                String name = module.getName() != null ? module.getName() : "NULL";
                String status = module.isToggled() ? "§aON" : "§cOFF";
                list.append("\n§f").append(name).append(" §8[").append(status).append("§8]");
            }
        } catch (Exception e) {
            list.append("§cError listing modules!\n");
            e.printStackTrace();
        }

        CommandManager.sendMessage(list.toString());
    }
}