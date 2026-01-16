package dev.kyogre.commands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandManager {

    private static final Map<String, Command> commands = new HashMap<>();
    private static final String PREFIX = ".";

    public static void register(Command command) {
        String name = command.getName().toLowerCase();
        commands.put(name, command);

        for (String alias : command.getAliases()) {
            commands.put(alias.toLowerCase(), command);
        }
    }

    public static boolean dispatch(String message) {
        if (!message.startsWith(PREFIX)) {
            return false;
        }

        String noPrefix = message.substring(PREFIX.length()).trim();
        if (noPrefix.isEmpty()) {
            return true;
        }

        String[] parts = noPrefix.split("\\s+");
        String cmdName = parts[0].toLowerCase();

        Command cmd = commands.get(cmdName);
        if (cmd == null) {
            sendMessage("§cUnknown command: §f" + cmdName);
            return true;
        }

        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        try {
            cmd.execute(args);
        } catch (Exception e) {
            sendMessage("§cError: §f" + e.getMessage());
        }

        return true;
    }

    public static void sendMessage(String text) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal(text), false);
        }
    }

    public static List<Command> getAllCommands() {
        return new ArrayList<>(commands.values());
    }
}