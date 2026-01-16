package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;

import java.util.List;

public class HelpCommand implements Command {

    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "help";
    }

    @Override
    public List<String> getAliases() {
        return List.of("h");
    }

    @Override
    public void execute(String[] args) {
        CommandManager.sendMessage("§bavaliable §fcommands:\n.help\n.bind\n.toggle\n.settings\n.ping");
    }
}