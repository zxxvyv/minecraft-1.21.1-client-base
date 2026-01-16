package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;

import java.util.List;

public class PingCommand implements Command {

    @Override
    public String getName() {
        return "ping";
    }

    @Override
    public String getDescription() {
        return "Pong";
    }

    @Override
    public List<String> getAliases() {
        return List.of("p");
    }

    @Override
    public void execute(String[] args) {
        CommandManager.sendMessage("§fpong");
    }
}