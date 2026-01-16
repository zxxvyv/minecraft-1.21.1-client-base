package dev.kyogre;

import dev.kyogre.commands.CommandManager;
import dev.kyogre.commands.impl.*;
import dev.kyogre.features.gui.Arraylist;
import dev.kyogre.features.gui.Watermark;
import dev.kyogre.module.KeyManager;
import dev.kyogre.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class KyogreClient implements ClientModInitializer {
	public static ModuleManager modManager;
	public static KeyManager keyManager;

	@Override
	public void onInitializeClient() {
		modManager = new ModuleManager();
		keyManager = new KeyManager();

		Watermark.init();
		Arraylist.init();

		CommandManager.register(new ToggleCommand());
		CommandManager.register(new ListCommand());
		CommandManager.register(new BindCommand());
		CommandManager.register(new PingCommand());
		CommandManager.register(new HelpCommand());
		CommandManager.register(new SettingsCommand());

		ClientSendMessageEvents.ALLOW_CHAT.register(message -> {
			return !CommandManager.dispatch(message);
		});

		//moduleManager + keyManager
		HudRenderCallback.EVENT.register((context, tickDelta) -> modManager.onRender());
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			modManager.onTick(keyManager);
		});
	}
}