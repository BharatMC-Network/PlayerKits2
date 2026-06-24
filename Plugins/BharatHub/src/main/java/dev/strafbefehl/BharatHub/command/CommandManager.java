package dev.strafbefehl.BharatHub.command;

import cl.bgmp.bukkit.util.BukkitCommandsManager;
import cl.bgmp.bukkit.util.CommandsManagerRegistration;
import cl.bgmp.minecraft.util.commands.CommandsManager;
import cl.bgmp.minecraft.util.commands.exceptions.CommandException;
import cl.bgmp.minecraft.util.commands.injection.SimpleInjector;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.command.commands.*;
import dev.strafbefehl.BharatHub.command.commands.gamemode.*;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CommandManager extends Module {

	private final DeluxeHubPlugin plugin;
	private final FileConfiguration config;
	private final List<CustomCommand> customCommands;
	private boolean acfRegistered = false;
	private CommandsManager commands;
	private CommandsManagerRegistration commandRegistry;

	public CommandManager(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.COMMAND_MANAGER);
		this.plugin = plugin;
		this.config = plugin.getConfigManager().getFile(ConfigType.COMMANDS).getConfig();
		this.customCommands = new ArrayList<>();
	}

	@Override
	public void onEnable() {
		if (commandRegistry != null) commandRegistry.unregisterCommands();

		commands = new BukkitCommandsManager();
		commandRegistry = new CommandsManagerRegistration(plugin, commands);
		commands.setInjector(new SimpleInjector(plugin));

		commandRegistry.register(DeluxeHubCommand.class);

		if (config.getConfigurationSection("commands") != null) {
			for (String command : config.getConfigurationSection("commands").getKeys(false)) {
				if (!config.getBoolean("commands." + command + ".enabled")) continue;

				registerCommand(command, config.getStringList("commands." + command + ".aliases").toArray(new String[0]));
			}
		}

		reloadCustomCommands();
		acfRegistered = true;
	}

	public void execute(String cmd, String[] args, CommandSender sender) throws CommandException {
		commands.execute(cmd, args, sender, sender);
	}

	public List<String> getSuggestions(String cmd, String[] args, CommandSender sender) {
		if (cmd.equalsIgnoreCase("bharathub") || cmd.equalsIgnoreCase("dhub") || cmd.equalsIgnoreCase("deluxehub")) {
			return new DeluxeHubCommand(plugin).tabComplete(sender, args);
		}
		
		if (cmd.equalsIgnoreCase("gamemode") || cmd.equalsIgnoreCase("gm")) {
			return new GamemodeCommand(plugin).tabComplete(sender, args);
		}
		
		try {
			// return commands.getSuggestions(cmd, args, sender);
			return new ArrayList<>();
		} catch (Exception e) {
			return new ArrayList<>();
		}
	}

	public void reloadCustomCommands() {
		if (!customCommands.isEmpty()) customCommands.clear();
		if (!config.isSet("custom_commands")) return;

		for (String entry : config.getConfigurationSection("custom_commands").getKeys(false)) {

			CustomCommand customCommand = new CustomCommand(entry, config.getStringList("custom_commands." + entry + ".actions"));

			if (config.contains("custom_commands." + entry + ".aliases")) {
				customCommand.addAliases(config.getStringList("custom_commands." + entry + ".aliases"));
			}

			if (config.contains("custom_commands." + entry + ".permission")) {
				customCommand.setPermission(config.getString("custom_commands." + entry + ".permission"));
			}

			customCommands.add(customCommand);
		}
	}


	private void registerCommand(String cmd, String[] aliases) {
		switch (cmd.toUpperCase()) {
			case "GAMEMODE":
				commandRegistry.register(GamemodeCommand.class, aliases);
				break;
			case "GMS":
				commandRegistry.register(SurvivalCommand.class, aliases);
				break;
			case "GMC":
				commandRegistry.register(CreativeCommand.class, aliases);
				break;
			case "GMA":
				commandRegistry.register(AdventureCommand.class, aliases);
				break;
			case "GMSP":
				commandRegistry.register(SpectatorCommand.class, aliases);
				break;
			case "FLY":
				if (!acfRegistered) plugin.getPaperCommandManager().registerCommand(new FlyCommand(plugin));
				break;
			case "SETLOBBY":
				commandRegistry.register(SetLobbyCommand.class, aliases);
				break;
			case "LOBBY":
				commandRegistry.register(LobbyCommand.class, aliases);
				break;
			case "BUILDMODE":
				commandRegistry.register(BuildModeCommand.class, aliases);
				break;
			case "PARKOUR":
				if (!acfRegistered) plugin.getPaperCommandManager().registerCommand(new ParkourCommand(plugin));
				break;
			case "SETPARKOURSPAWN":
				if (!acfRegistered) plugin.getPaperCommandManager().registerCommand(new SetParkourSpawnCommand(plugin));
				break;
		}
	}

	@Override
	public void onDisable() {
		if (commandRegistry != null) commandRegistry.unregisterCommands();
	}

	public void reload() {
		onEnable();
	}

	public List<CustomCommand> getCustomCommands() {
		return customCommands;
	}
}

