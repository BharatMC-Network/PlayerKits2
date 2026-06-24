package dev.strafbefehl.BharatHub.command.commands;

import cl.bgmp.minecraft.util.commands.CommandContext;
import cl.bgmp.minecraft.util.commands.annotations.Command;
import cl.bgmp.minecraft.util.commands.exceptions.CommandException;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.Permissions;
import dev.strafbefehl.BharatHub.command.CommandManager;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.inventory.AbstractInventory;
import dev.strafbefehl.BharatHub.inventory.InventoryManager;
import dev.strafbefehl.BharatHub.module.ModuleManager;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarItem;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarManager;
import dev.strafbefehl.BharatHub.module.modules.world.LobbySpawn;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DeluxeHubCommand {

	private final DeluxeHubPlugin plugin;

	public DeluxeHubCommand(DeluxeHubPlugin plugin) {
		this.plugin = plugin;
	}

	@Command(aliases = { "BharatHub", "dhub", "deluxehub" }, desc = "View plugin information")
	public void main(final CommandContext args, final CommandSender sender) throws CommandException {

		PluginDescriptionFile pdfFile = plugin.getDescription();

		/*
		 * Command: help
		 * Description: displays help message
		 */
		if (args.argsLength() == 0 || args.getString(0).equalsIgnoreCase("help")) {

			if (!sender.hasPermission(Permissions.COMMAND_DELUXEHUB_HELP.getPermission())) {
				sender.sendMessage(TextUtil.color("&8&l> &7Server is running &dBharatHub &ev" + pdfFile.getVersion()
						+ " &7Maintained by &6BharatMC"));
				return;
			}

			sender.sendMessage("");
			sender.sendMessage(TextUtil.color("&d&lBharatHub " + "&fv" + plugin.getDescription().getVersion()));
			sender.sendMessage(TextUtil.color("&7Maintained by: &fBharatMC"));
			sender.sendMessage(TextUtil.color("&7Contributor: &fdeathbot159"));
			sender.sendMessage("");
			sender.sendMessage(
					TextUtil.color(" &d/deluxehub info &8- &7&oDisplays information about the current config"));
			sender.sendMessage(TextUtil.color(" &d/deluxehub scoreboard &8- &7&oToggle the scoreboard"));
			sender.sendMessage(TextUtil.color(" &d/deluxehub open <menu> &8- &7&oOpen a custom menu"));
			sender.sendMessage(TextUtil.color(" &d/deluxehub hologram &8- &7&oView the hologram help"));
			sender.sendMessage("");
			sender.sendMessage(TextUtil.color("  &d/vanish &8- &7&oToggle vanish mode"));
			sender.sendMessage(TextUtil.color("  &d/fly &8- &7&oToggle flight mode"));
			sender.sendMessage(TextUtil.color("  &d/setlobby &8- &7&oSet the spawn location"));
			sender.sendMessage(TextUtil.color("  &d/lobby &8- &7&oTeleport to the spawn location"));
			sender.sendMessage(TextUtil.color("  &d/gamemode <gamemode> &8- &7&oSet your gamemode"));
			sender.sendMessage(TextUtil.color("  &d/gmc &8- &7&oGo into creative mode"));
			sender.sendMessage(TextUtil.color("  &d/gms &8- &7&oGo into survival mode"));
			sender.sendMessage(TextUtil.color("  &d/gma &8- &7&oGo into adventure mode"));
			sender.sendMessage(TextUtil.color("  &d/gmsp &8- &7&oGo into spectator mode"));
			sender.sendMessage(TextUtil.color("  &d/clearchat &8- &7&oClear global chat"));
			sender.sendMessage(TextUtil.color("  &d/lockchat &8- &7&oLock/unlock global chat"));
			sender.sendMessage(TextUtil.color("  &d/build &8- &7&oToggle build mode"));
			sender.sendMessage("");
			return;
		}

		/*
		 * Command: reload
		 * Description: reloads the entire plugin
		 */
		else if (args.getString(0).equalsIgnoreCase("reload")) {

			if (!sender.hasPermission(Permissions.COMMAND_DELUXEHUB_RELOAD.getPermission())) {
				Messages.NO_PERMISSION.send(sender);
				return;
			}

			long start = System.currentTimeMillis();
			plugin.reload();
			Messages.CONFIG_RELOAD.send(sender, "%time%", String.valueOf(System.currentTimeMillis() - start));
			int inventories = plugin.getInventoryManager().getInventories().size();
			if (inventories > 0) {
				sender.sendMessage(TextUtil.color("&8- &7Loaded &a" + inventories + "&7 custom menus."));
			}
		}


		/*
		 * Command: info
		 * Description: displays useful information about the configuration
		 */
		else if (args.getString(0).equalsIgnoreCase("info")) {

			if (!sender.hasPermission(Permissions.COMMAND_DELUXEHUB_HELP.getPermission())) {
				Messages.NO_PERMISSION.send(sender);
				return;
			}

			sender.sendMessage("");
			sender.sendMessage(TextUtil.color("&d&lPlugin Information"));
			sender.sendMessage("");

			Location location = ((LobbySpawn) plugin.getModuleManager().getModule(ModuleType.LOBBY)).getLocation();
			sender.sendMessage(
					TextUtil.color("&7Spawn set &8- " + (location != null ? "&ayes" : "&cno &7&o(/setlobby)")));

			sender.sendMessage("");

			ModuleManager moduleManager = plugin.getModuleManager();
			sender.sendMessage(TextUtil.color("&7Disabled Worlds (" + moduleManager.getDisabledWorlds().size()
					+ ") &8- &a" + (String.join(", ", moduleManager.getDisabledWorlds()))));

			InventoryManager inventoryManager = plugin.getInventoryManager();
			sender.sendMessage(TextUtil.color("&7Custom menus (" + inventoryManager.getInventories().size() + ")"
					+ " &8- &a" + (String.join(", ", inventoryManager.getInventories().keySet()))));

			HotbarManager hotbarManager = ((HotbarManager) plugin.getModuleManager()
					.getModule(ModuleType.HOTBAR_ITEMS));
			sender.sendMessage(TextUtil
					.color("&7Hotbar items (" + hotbarManager.getHotbarItems().size() + ")" + " &8- &a" + (hotbarManager
							.getHotbarItems().stream().map(HotbarItem::getKey).collect(Collectors.joining(", ")))));

			CommandManager commandManager = plugin.getCommandManager();
			sender.sendMessage(TextUtil.color("&7Custom commands (" + commandManager.getCustomCommands().size() + ")"
					+ " &8- &a" + (commandManager.getCustomCommands().stream()
							.map(command -> command.getAliases().get(0)).collect(Collectors.joining(", ")))));

			sender.sendMessage("");

			sender.sendMessage(TextUtil.color("&7PlaceholderAPI Hook: "
					+ (plugin.getHookManager().isHookEnabled("PLACEHOLDER_API") ? "&ayes" : "&cno")));
			sender.sendMessage(TextUtil.color("&7HeadDatabase Hook: "
					+ (plugin.getHookManager().isHookEnabled("HEAD_DATABASE") ? "&ayes" : "&cno")));

			sender.sendMessage("");
		}

		/*
		 * Command: build
		 * Description: toggles build mode
		 */
		else if (args.getString(0).equalsIgnoreCase("build")) {
			if (!(sender instanceof Player))
				throw new CommandException("Console cannot toggle build mode");

			if (!sender.hasPermission(Permissions.COMMAND_BUILD_MODE.getPermission())) {
				Messages.NO_PERMISSION.send(sender);
				return;
			}

			plugin.getCommandManager().execute("buildmode", new String[0], sender);
		}

		/*
		 * Command: open
		 * Description: opens a custom menu
		 */
		else if (args.getString(0).equalsIgnoreCase("open")) {
			if (!(sender instanceof Player))
				throw new CommandException("Console cannot open menus");

			if (!sender.hasPermission(Permissions.COMMAND_OPEN_MENUS.getPermission())) {
				Messages.NO_PERMISSION.send(sender);
				return;
			}

			if (args.argsLength() == 1) {
				sender.sendMessage(TextUtil.color("&cUsage: /deluxehub open <menu>"));
				return;
			}

			AbstractInventory inventory = plugin.getInventoryManager().getInventory(args.getString(1));
			if (inventory == null) {
				sender.sendMessage(TextUtil.color("&c" + args.getString(1) + " is not a valid menu ID."));
				return;
			}
			inventory.openInventory((Player) sender);
		}


	}

	public List<String> tabComplete(CommandSender sender, String[] args) {
		List<String> suggestions = new ArrayList<>();
		if (args.length == 1) {
			List<String> subCommands = new ArrayList<>();
			subCommands.add("help");
			subCommands.add("reload");
			subCommands.add("info");
			subCommands.add("build");
			subCommands.add("open");

			for (String sub : subCommands) {
				if (sub.toLowerCase().startsWith(args[0].toLowerCase())) {
					suggestions.add(sub);
				}
			}
		} else if (args.length == 2 && args[0].equalsIgnoreCase("open")) {
			for (String menu : plugin.getInventoryManager().getInventories().keySet()) {
				if (menu.toLowerCase().startsWith(args[1].toLowerCase())) {
					suggestions.add(menu);
				}
			}
		}
		return suggestions;
	}
}
