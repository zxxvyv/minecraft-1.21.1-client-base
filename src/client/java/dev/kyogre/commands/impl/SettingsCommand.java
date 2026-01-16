package dev.kyogre.commands.impl;

import dev.kyogre.commands.Command;
import dev.kyogre.commands.CommandManager;
import dev.kyogre.features.movement.Flight;
import dev.kyogre.module.Module;
import dev.kyogre.module.ModuleManager;

import java.util.List;

public class SettingsCommand implements Command {

    @Override
    public String getName() {
        return "settings";
    }

    @Override
    public String getDescription() {
        return "Configure module settings";
    }

    @Override
    public List<String> getAliases() {
        return List.of("set", "cfg");
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            CommandManager.sendMessage("§cUsage: .settings <module> [list|setting value]");
            return;
        }

        String moduleName = args[0].toLowerCase();
        Module module = findModule(moduleName);

        if (module == null) {
            CommandManager.sendMessage("§cModule not found: " + args[0]);
            return;
        }

        if (args.length == 1) {
            sendCurrentSettings(module);
            return;
        }

        String subCommand = args[1].toLowerCase();

        if (subCommand.equals("list")) {
            sendSettingsList(module);
            return;
        }

        if (args.length < 3) {
            CommandManager.sendMessage("§cMissing value. Usage: .settings " + module.getName() + " <setting> <value>");
            return;
        }

        String setting = args[1].toLowerCase();
        String valueStr = args[2];

        if (module instanceof Flight) {
            handleFlightSetting((Flight) module, setting, valueStr);
        } else {
            CommandManager.sendMessage("§cThis module has no configurable settings yet.");
        }
    }

    private void handleFlightSetting(Flight flight, String setting, String valueStr) {
        if (setting.equals("speed")) {
            try {
                double newSpeed = Double.parseDouble(valueStr);
                flight.setSpeed(newSpeed);
                CommandManager.sendMessage("§aSet §fFlight §7speed §ato §b" + flight.getSpeed());
            } catch (NumberFormatException e) {
                CommandManager.sendMessage("§cInvalid number: " + valueStr);
            }
        } else {
            CommandManager.sendMessage("§cUnknown setting: " + setting);
            CommandManager.sendMessage("§7Available: speed");
        }
    }

    private void sendCurrentSettings(Module module) {
        if (module instanceof Flight flight) {
            CommandManager.sendMessage("§f" + module.getName() + " §7settings:");
            CommandManager.sendMessage(" §7• §fspeed: §b" + flight.getSpeed());
        } else {
            CommandManager.sendMessage("§f" + module.getName() + " §7has no configurable settings.");
        }
    }

    private void sendSettingsList(Module module) {
        if (module instanceof Flight) {
            CommandManager.sendMessage("§fFlight §7settings:");
            CommandManager.sendMessage(" §7• §fspeed §8(double, 0.1 - 5.0)");
        } else {
            CommandManager.sendMessage("§f" + module.getName() + " §7has no configurable settings.");
        }
    }

    private Module findModule(String name) {
        String lower = name.toLowerCase();
        for (Module m : ModuleManager.getAllModules()) {
            if (m.getName().toLowerCase().contains(lower)) {
                return m;
            }
        }
        return null;
    }
}