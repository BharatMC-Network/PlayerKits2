package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CustomCommandManager {

    private final BharatCore plugin;
    private File file;
    private FileConfiguration config;

    public CustomCommandManager(BharatCore plugin) {
        this.plugin = plugin;
        load();
    }

    public void load() {
        if (file == null) {
            file = new File(plugin.getDataFolder(), "custom_commands.yml");
        }
        plugin.getConfigManager().autoMerge("custom_commands.yml", file);
        config = YamlConfiguration.loadConfiguration(file);
        registerAll();
    }

    private void registerAll() {
        ConfigurationSection section = config.getConfigurationSection("commands");
        if (section == null) return;

        for (String key : section.getKeys(false)) {
            ConfigurationSection cmdSection = section.getConfigurationSection(key);
            if (cmdSection == null) continue;

            String commandName = key.toLowerCase();
            List<String> aliases = cmdSection.getStringList("aliases");
            String permission = cmdSection.getString("permission", "");
            List<String> messages = cmdSection.getStringList("messages");

            if (messages.isEmpty()) continue;

            // Register the command
            plugin.registerCommand(commandName, (sender, command, label, args) -> {
                if (!(sender instanceof Player)) {
                    CC.send(sender, "<error>This command can only be executed by players.");
                    return true;
                }

                Player player = (Player) sender;
                if (!permission.isEmpty() && !player.hasPermission(permission)) {
                    CC.send(player, plugin.getConfig().getString("messages.no-permission", "<error>I'm sorry, but you do not have permission to perform this command. Please contact the server administrators if you believe that this is in error."));
                    return true;
                }

                for (String msg : messages) {
                    CC.send(player, msg);
                }
                return true;
            }, aliases.toArray(new String[0]));
        }
    }
}
